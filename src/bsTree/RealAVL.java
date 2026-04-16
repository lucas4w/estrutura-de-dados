package bsTree;

public class AVL extends BStree{
	Comparador c = new Comparador();
	public AVL(Object root) {
		super(root);
	}
	
	public void insert(Object key) {
		Node novo = add(key);
		
		if (novo == null) return; // chave ja existe
		
		if (super.size() == 1) { // se após adicionar um elemento o tamanho for 1, é a raiz
			super.setRoot(novo);
		}
		else {
			System.out.println("atualizando balance factor após inserir o no..."+ novo );
			atualizaBF(novo,1);
		}
	}
	
	public void remocao(Object key) {
		Node removido = remove(key);
		
		if (removido == null) return; // elemento não encontrado
		
		atualizaBF(removido,-1);		
	}
	
	public void atualizaBF(Node node, int operacao){ // 1 == inserçao, -1 == remoção
		Node pai = node.getPai();

		while (pai != null) {
			if (c.comparar(pai.getElement(),node.getElement()) == -1) {
				pai.setBf(pai.getBf() + 1 * operacao);
			}
			else {
				pai.setBf(pai.getBf() - 1 * operacao);
			}
			
			if (pai.getBf() == 2) {
				if (pai.getLeft_child().getBf() == -1) {
					rotateLeft(pai.getLeft_child());
				}
				rotateRight(pai);
				break;
			}
			else if (pai.getBf() == -2) {
				if (pai.getRight_child().getBf() == 1) {
					rotateRight(pai.getRight_child());
				}
				rotateLeft(pai);
				break;
			}
			if (operacao == 1) {
				if (pai.getBf() == 0)
					break;
			}
			else if (operacao == -1) {
				if (pai.getBf() != 0) 
					break;
			}
			node = pai;
			pai = node.getPai();
		}
	}
	
	public void rotateRight(Node node){
        Node sucessor = node.getLeft_child(); // pega o sucessor  
        Node pai = node.getPai(); // pega o pai de node (pode ser null se for a raiz) 
        Node novoFilho = sucessor.getRight_child(); // pega o filho direito do sucessor (pode ser null)
        
		node.setLeft_child(novoFilho); // dá ao no esquerdo seu novo filho (antigo filho direito do sucessor) 
		if (novoFilho != null)
			novoFilho.setPai(node);

		node.setPai(sucessor); // muda o pai de node
		sucessor.setRight_child(node); // atribui o node ao filho direito do sucessor (pq node > sucessor) 
        sucessor.setPai(pai); // troca o pai do sucessor para o antigo pai de node
		
		if (pai == null){ // se for null então é a raiz
			setRoot(sucessor); // atualiza sucessor para ser a nova raiz
		}
		else { // descobre se node era filho esquerdo ou direito, atualiza referência  
			if (pai.getLeft_child() == node)
				pai.setLeft_child(sucessor);
			else if (pai.getRight_child() == node)
				pai.setRight_child(sucessor);			
		}
		 int newBalNode = node.getBf() - 1 - Math.max(sucessor.getBf(), 0);
		 int newBalSucessor = sucessor.getBf() - 1 + Math.min(newBalNode, 0);
		
		 node.setBf(newBalNode);
		 sucessor.setBf(newBalSucessor);
    }

    public void rotateLeft(Node node){
	   Node sucessor = node.getRight_child();
	   Node pai = node.getPai();
	   Node novoFilho = sucessor.getLeft_child();
	
	   node.setRight_child(novoFilho);
	   if (novoFilho != null)
	        novoFilho.setPai(node);
	
	   node.setPai(sucessor);
	   sucessor.setLeft_child(node);
	   sucessor.setPai(pai);
	   if (pai == null){
	        setRoot(sucessor);
	   }
	   else{
	    if (pai.getLeft_child() == node)
	        pai.setLeft_child(sucessor);
	    else if (pai.getRight_child() == node)
	            pai.setRight_child(sucessor);
	   }
	
	   int newBalNode = node.getBf() + 1 - Math.min(sucessor.getBf(), 0);
	   int newBalSucessor = sucessor.getBf() + 1 + Math.max(newBalNode, 0);
	   
	   node.setBf(newBalNode);
	   sucessor.setBf(newBalSucessor);
    }
    
    public void mostrar(){
        int altura = height(super.root()); 
        int linhas = altura + 1;
        int colunas = (int) Math.pow(2, linhas) - 1;  //numero total de nós (2^linhas) - 1

        Object[][] matriz = new Object[linhas][colunas];
        
        montar(matriz, super.root(), 0, (int) colunas /2); //raiz começa no meio da matriz (colunas/2)
        for (int i = 0; i < linhas; i++){
            for (int j = 0; j < colunas; j++){
                if (matriz[i][j] == null){
                    System.out.print("     ");
                } else {
                    System.out.printf("%5s", matriz[i][j]);
                }
            }
            System.out.println();
        }
    }

    protected void montar(Object[][] matriz, Node n, int linha, int coluna){
        if (n == null){
            return;
        }

        matriz[linha][coluna] = n.getElement() + "[" + n.getBf() + "]"; //coloca o nó na matriz com o fb

        //serve para mostrar onde cada nó vai ser posicionado na arvore, quanto mais desce mais distante fica
        int d = (int) Math.pow(2, matriz.length - linha - 2);

        if (n.getLeft_child() != null) {
            montar(matriz, (Node) n.getLeft_child(), linha + 1, coluna - d);
        }

        if (n.getRight_child() != null) {
            montar(matriz, (Node) n.getRight_child(), linha + 1, coluna + d);
        }

    }
}
