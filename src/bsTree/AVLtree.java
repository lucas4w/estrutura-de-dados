package bsTree;

public class AVLtree extends BStree {
    public AVLtree(Object root){
        super(root);
    }

    public void inserirAVL(Object key) {
        Node novoNode = add(key);
        if (novoNode == null) return;
        Node node = novoNode.getPai();
        
        while (node != null) {
            int alturaAnterior = node.getHeight();
            atualizarAltura(node);
            
            
            int bf = getBalanceFactor(node);
            
            if (bf > 1) {  // Desbalanceado à esquerda
                if (getBalanceFactor(node.getLeft_child()) < 0) {
                    rotateLeft(node.getLeft_child());
                    System.out.println("performando left-right rotation em "+ node.getElement());
                }
                rotateRight(node);
                node = node.getPai();  // Vai para o pai do nó rotacionado
            } else if (bf < -1) {  // Desbalanceado à direita
                if (getBalanceFactor(node.getRight_child()) > 0) {
                    rotateRight(node.getRight_child());
                     System.out.println("performando right-left rotation em "+ node.getElement());
                }
                rotateLeft(node);
                node = node.getPai();  // Vai para o pai do nó rotacionado
            } else {
                // Sem rotação, só sobe
                node = node.getPai();
            }
            
            // Otimização: se altura não mudou, pode parar
            if (node != null && node.getHeight() == alturaAnterior) {
                break;
            }
        }
    }

    private void atualizarAltura(Node node) {
        int alturaEsquerda = (node.getLeft_child() != null) ? node.getLeft_child().getHeight() : 0;
        int alturaDireita = (node.getRight_child() != null) ? node.getRight_child().getHeight() : 0;
        node.setHeight(1 + Math.max(alturaEsquerda, alturaDireita));
    }

    private int getBalanceFactor(Node node) {
        int alturaEsquerda = (node.getLeft_child() != null) ? node.getLeft_child().getHeight() : 0;
        int alturaDireita = (node.getRight_child() != null) ? node.getRight_child().getHeight() : 0;
        return alturaEsquerda - alturaDireita;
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
    
       
    }
}  
