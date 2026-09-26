import React, { useState } from 'react';
import { AlertCircle, RefreshCw } from 'lucide-react';

const TreeVisualizer = () => {
  const [input, setInput] = useState('25(19(1(3(2,4(5(6)))),24),35(38))');
  const [tree, setTree] = useState(null);
  const [error, setError] = useState('');
  const [svgDimensions, setSvgDimensions] = useState({ width: 1000, height: 600 });

  // Parse a árvore da representação em parênteses
  const parseTree = (str) => {
    let index = 0;

    const parse = () => {
      let num = '';
      while (index < str.length && /\d/.test(str[index])) {
        num += str[index];
        index++;
      }

      if (num === '') {
        throw new Error(`Erro: esperava um número em posição ${index}`);
      }

      const node = { value: parseInt(num), children: [] };

      if (index < str.length && str[index] === '(') {
        index++; // pula '('
        
        while (index < str.length && str[index] !== ')') {
          node.children.push(parse());
          
          if (index < str.length && str[index] === ',') {
            index++; // pula ','
          }
        }

        if (index >= str.length || str[index] !== ')') {
          throw new Error(`Erro: parêntese não fechado após ${node.value}`);
        }
        index++; // pula ')'
      }

      return node;
    };

    const result = parse();
    if (index < str.length) {
      throw new Error(`Erro: caracteres não esperados após a árvore: "${str.substring(index)}"`);
    }
    return result;
  };

  // Calcula as dimensões e posições dos nós
  const calculateLayout = (node) => {
    const computeWidth = (n) => {
      if (!n.children || n.children.length === 0) {
        return 100;
      }
      return n.children.reduce((sum, child) => sum + computeWidth(child), 40);
    };

    const layout = (n, x, y, width) => {
      if (!n.children || n.children.length === 0) {
        return {
          ...n,
          x,
          y,
          positions: [],
        };
      }

      const numChildren = n.children.length;
      const childPositions = [];

      // Distribuir filhos: esquerdo à esquerda, direito à direita
      n.children.forEach((child, index) => {
        let childX;
        let childWidth;

        if (numChildren === 1) {
          // Um único filho: coloca embaixo (ligeiramente à direita)
          childX = x + 60;
          childWidth = computeWidth(child);
        } else if (index === 0) {
          // Primeiro filho (esquerdo): coloca à esquerda
          childWidth = computeWidth(child);
          childX = x - width / 2 + childWidth / 2;
        } else if (index === numChildren - 1) {
          // Último filho (direito): coloca à direita
          childWidth = computeWidth(child);
          childX = x + width / 2 - childWidth / 2;
        } else {
          // Filhos do meio: distribui entre esquerdo e direito
          const totalMiddleWidth = n.children.slice(1, -1).reduce((sum, c) => sum + computeWidth(c), 0) + 20 * (numChildren - 2);
          const middleStart = x - totalMiddleWidth / 2;
          let offset = 0;
          for (let i = 1; i < index; i++) {
            offset += computeWidth(n.children[i]) + 20;
          }
          childWidth = computeWidth(child);
          childX = middleStart + offset + childWidth / 2;
        }

        const pos = layout(child, childX, y + 120, childWidth);
        childPositions.push({ ...pos, isLeft: index === 0, position: index });
      });

      return {
        ...n,
        x,
        y,
        positions: childPositions,
      };
    };

    const width = computeWidth(node);
    return layout(node, width / 2 + 150, 50, width);
  };

  const handleVisualize = () => {
    try {
      setError('');
      const parsed = parseTree(input.trim());
      const layouted = calculateLayout(parsed);
      setTree(layouted);

      // Calcula dimensões do SVG
      const maxX = findMaxX(layouted);
      const maxY = findMaxY(layouted);
      setSvgDimensions({ width: maxX + 100, height: maxY + 100 });
    } catch (err) {
      setError(err.message);
      setTree(null);
    }
  };

  const findMaxX = (node) => {
    if (!node) return 0;
    const childMaxX = node.positions ? Math.max(...node.positions.map(findMaxX), node.x + 50) : node.x + 50;
    return Math.max(node.x + 50, childMaxX);
  };

  const findMaxY = (node) => {
    if (!node) return 0;
    const childMaxY = node.positions ? Math.max(...node.positions.map(findMaxY), node.y + 50) : node.y + 50;
    return Math.max(node.y + 50, childMaxY);
  };

  // Renderiza as arestas (linhas) da árvore com cores para esquerda/direita
  const renderEdges = (node) => {
    if (!node || !node.positions || node.positions.length === 0) {
      return [];
    }

    const edges = node.positions.map((child, idx) => {
      const isLeft = idx === 0;
      const isRight = idx === node.positions.length - 1;
      const isOnly = node.positions.length === 1;
      
      // Cores diferentes para esquerda, direita e único
      let strokeColor = '#64748b'; // padrão (cinza)
      let strokeDash = '';
      
      if (isOnly) {
        strokeColor = '#a78bfa'; // roxo para único filho
        strokeDash = '';
      } else if (isLeft) {
        strokeColor = '#f87171'; // vermelho para esquerdo
        strokeDash = '';
      } else if (isRight) {
        strokeColor = '#60a5fa'; // azul para direito
        strokeDash = '';
      } else {
        strokeColor = '#fbbf24'; // amarelo para do meio
        strokeDash = '';
      }
      
      // Criar uma curva suave entre os nós
      const midX = (node.x + child.x) / 2;
      const midY = (node.y + child.y) / 2;
      
      // Deslocar horizontalmente se houver múltiplos filhos
      let offsetX = 0;
      if (!isOnly) {
        offsetX = isLeft ? -30 : (isRight ? 30 : 0);
      }
      
      const pathData = `M ${node.x} ${node.y} Q ${midX + offsetX} ${midY - 20} ${child.x} ${child.y}`;
      
      return (
        <g key={`edge-${node.value}-${child.value}-${idx}`}>
          <path
            d={pathData}
            stroke={strokeColor}
            strokeWidth="2.5"
            fill="none"
            strokeLinecap="round"
          />
          {/* Rótulo na aresta */}
          {!isOnly && (
            <text
              x={midX + offsetX}
              y={midY - 35}
              textAnchor="middle"
              fontSize="11"
              fill={strokeColor}
              fontWeight="bold"
              className="pointer-events-none"
            >
              {isLeft ? '← esq' : isRight ? 'dir →' : '↓ meio'}
            </text>
          )}
        </g>
      );
    });

    const childEdges = node.positions.flatMap((child) => renderEdges(child));
    return [...edges, ...childEdges];
  };

  // Renderiza os nós (círculos) da árvore
  const renderNodes = (node) => {
    if (!node) return [];

    const nodes = [
      <circle
        key={`node-${node.value}`}
        cx={node.x}
        cy={node.y}
        r="25"
        fill="#3b82f6"
        stroke="#1e40af"
        strokeWidth="2"
      />,
      <text
        key={`text-${node.value}`}
        x={node.x}
        y={node.y}
        textAnchor="middle"
        dy="0.3em"
        fill="white"
        fontSize="14"
        fontWeight="bold"
      >
        {node.value}
      </text>,
    ];

    const childNodes = node.positions
      ? node.positions.flatMap((child) => renderNodes(child))
      : [];

    return [...nodes, ...childNodes];
  };

  const handleReset = () => {
    setInput('25(19(1(3(2,4(5(6)))),24),35(38))');
    setTree(null);
    setError('');
  };

  return (
    <div className="min-h-screen bg-gradient-to-br from-slate-900 to-slate-800 p-8">
      <div className="max-w-7xl mx-auto">
        <div className="mb-8">
          <h1 className="text-4xl font-bold text-white mb-2">Visualizador de Árvores</h1>
          <p className="text-slate-300">
            Converta representações em parênteses para gráficos visuais
          </p>
        </div>

        <div className="grid grid-cols-1 lg:grid-cols-3 gap-6">
          {/* Painel de entrada */}
          <div className="lg:col-span-1 space-y-4">
            <div className="bg-slate-800 rounded-lg p-6 border border-slate-700">
              <label className="block text-sm font-semibold text-slate-200 mb-3">
                Notação da Árvore
              </label>
              <textarea
                value={input}
                onChange={(e) => setInput(e.target.value)}
                className="w-full h-32 p-3 bg-slate-700 border border-slate-600 rounded text-white text-sm focus:outline-none focus:border-blue-500 font-mono"
                placeholder="Ex: 25(19(1(3(2,4(5(6)))),24),35(38))"
              />
              
              <p className="text-xs text-slate-400 mt-3 mb-4">
                Formato: <code className="bg-slate-700 px-2 py-1 rounded">valor(filho1,filho2,...)</code>
              </p>

              <div className="flex gap-2">
                <button
                  onClick={handleVisualize}
                  className="flex-1 bg-blue-600 hover:bg-blue-700 text-white font-semibold py-2 px-4 rounded transition"
                >
                  Visualizar
                </button>
                <button
                  onClick={handleReset}
                  className="bg-slate-700 hover:bg-slate-600 text-slate-200 font-semibold py-2 px-4 rounded transition flex items-center gap-2"
                >
                  <RefreshCw size={16} />
                  Reset
                </button>
              </div>

              {error && (
                <div className="mt-4 p-3 bg-red-900 border border-red-700 rounded flex gap-3">
                  <AlertCircle size={18} className="text-red-400 flex-shrink-0 mt-0.5" />
                  <p className="text-sm text-red-200">{error}</p>
                </div>
              )}

              {/* Informações da árvore */}
              {tree && (
                <div className="mt-6 p-4 bg-slate-700 rounded border border-slate-600">
                  <h3 className="text-sm font-semibold text-slate-200 mb-3">Informações</h3>
                  <div className="text-xs text-slate-400 space-y-2 mb-4">
                    <p>
                      <span className="text-slate-300">Raiz:</span> {tree.value}
                    </p>
                    <p>
                      <span className="text-slate-300">Dimensões:</span> {svgDimensions.width} × {svgDimensions.height}
                    </p>
                    <p>
                      <span className="text-slate-300">Filhos da raiz:</span> {tree.positions?.length || 0}
                    </p>
                  </div>
                  
                  <div className="border-t border-slate-600 pt-3">
                    <p className="text-xs font-semibold text-slate-200 mb-2">Legenda de Cores:</p>
                    <div className="space-y-1 text-xs">
                      <div className="flex items-center gap-2">
                        <div className="w-3 h-0.5 bg-red-400" />
                        <span className="text-slate-400">Filho esquerdo</span>
                      </div>
                      <div className="flex items-center gap-2">
                        <div className="w-3 h-0.5 bg-blue-400" />
                        <span className="text-slate-400">Filho direito</span>
                      </div>
                      <div className="flex items-center gap-2">
                        <div className="w-3 h-0.5 bg-yellow-400" />
                        <span className="text-slate-400">Filho do meio</span>
                      </div>
                      <div className="flex items-center gap-2">
                        <div className="w-3 h-0.5 bg-purple-400" />
                        <span className="text-slate-400">Único filho</span>
                      </div>
                    </div>
                  </div>
                </div>
              )}
            </div>
          </div>

          {/* Painel de visualização */}
          <div className="lg:col-span-2">
            {tree ? (
              <div className="bg-slate-800 rounded-lg border border-slate-700 p-4 overflow-auto max-h-[600px]">
                <svg
                  width={svgDimensions.width}
                  height={svgDimensions.height}
                  className="bg-slate-900 rounded border border-slate-700"
                >
                  {/* Renderiza arestas primeiro (para ficarem atrás dos nós) */}
                  {renderEdges(tree)}
                  {/* Renderiza nós por cima */}
                  {renderNodes(tree)}
                </svg>
              </div>
            ) : (
              <div className="bg-slate-800 rounded-lg border border-slate-700 p-8 h-96 flex items-center justify-center">
                <div className="text-center">
                  <p className="text-slate-400 mb-2">Nenhuma árvore visualizada</p>
                  <p className="text-sm text-slate-500">
                    Insira uma notação e clique em "Visualizar" para ver a árvore
                  </p>
                </div>
              </div>
            )}
          </div>
        </div>

        {/* Exemplos */}
        <div className="mt-8 bg-slate-800 rounded-lg p-6 border border-slate-700">
          <h3 className="text-sm font-semibold text-slate-200 mb-4">Exemplos</h3>
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-3">
            {[
              '1',
              '5(3,7)',
              '10(5(3,7),15)',
              '25(19(1(3(2,4(5(6)))),24),35(38))',
            ].map((example) => (
              <button
                key={example}
                onClick={() => {
                  setInput(example);
                  const parsed = parseTree(example);
                  const layouted = calculateLayout(parsed);
                  setTree(layouted);
                  const maxX = findMaxX(layouted);
                  const maxY = findMaxY(layouted);
                  setSvgDimensions({ width: maxX + 100, height: maxY + 100 });
                  setError('');
                }}
                className="text-left p-3 bg-slate-700 hover:bg-slate-600 rounded text-xs text-slate-300 font-mono border border-slate-600 transition"
              >
                <code>{example}</code>
              </button>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
};

export default TreeVisualizer;