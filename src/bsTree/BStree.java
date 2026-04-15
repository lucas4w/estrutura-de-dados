package bsTree;

public class BStree {
	private Node raiz;
	private int tamanho;
	
	public BStree(Object o) {
		Node raiz = new Node(o, null);
		raiz.setLeft_child(null);
		raiz.setRight_child(null);
		this.raiz = raiz;
		tamanho = 1;
	}
	
	public Node remove(Object key){
		Node no = search(key,raiz);
		
		if (no == null || !no.getElement().equals(key)) 
		    return null;
		
		Node removidoFisicamente;

	    if (no.childCount() == 0) {
	        removeFolha(no);
	        removidoFisicamente = no;
	    }
	    else if (no.childCount() == 1) {
	        removePaiDeUm(no);
	        removidoFisicamente = no;
	    }
	    else {
	        removidoFisicamente = removePaiDeDois(no); // agora retorna o sucessor
	    }

	    tamanho--;
	    return removidoFisicamente; // sempre retorna quem saiu da árvore
	}
	
	public int altura(Node v) {
		if (v == raiz || v == null)
			return 0;
		int l = altura(v.getLeft_child());
		int r = altura(v.getRight_child());
		
		return 1+ Math.max(l,r);
	}
	
	public int profundidade(Node v) {
		if (v == raiz)
			return 0;
		return 1 + profundidade(v.getPai());
	}
	
	private Node removePaiDeDois(Node v) {
		Node sucessor = encontraMenor(v.getRight_child());
		System.out.println("v: "+ v);
		v.setElement(sucessor.getElement());
		if (sucessor.childCount() == 1) {
			removePaiDeUm(sucessor);
		}
		else if (sucessor.childCount() == 0) {
			removeFolha(sucessor);
		}
		return sucessor;
	}
	
	private void removePaiDeUm(Node no) {
		Node pai = no.getPai();
		
		Node filho = (hasLeft(no)) ? no.getLeft_child() : no.getRight_child();
		
		if (pai == null)
			raiz = filho;
		else if (pai.getLeft_child() == no)
			pai.setLeft_child(filho);
		else
			pai.setRight_child(filho);
		filho.setPai(pai);
	}
	
	private void removeFolha(Node no) {
		Node pai = no.getPai();
		
		if (pai == null)
			raiz = null;
		else if (pai.getLeft_child() == no)
			pai.setLeft_child(null);
		else
			pai.setRight_child(null);
	}
	
	public Node search(Object k, Node v) {
		if (isExternal(v))
			return v;
		
		int valorNode = (int) v.getElement();
		if ((int) k < (int) valorNode) {
			if (v.getLeft_child() == null)
				return v;
			return search(k,v.getLeft_child());
		}
		else if ((int) k == (int) valorNode)
			return v;
		else {
			if (v.getRight_child() == null)
				return v;
			return search(k,v.getRight_child());
		}
	}
	
	public Node encontraMenor(Node no) {
		if (no == null) 
			return no;
		while (no.getLeft_child() != null)
			no = no.getLeft_child();
		return no;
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
			this.raiz = sucessor; // atualiza sucessor para ser a nova raiz
		}
		else { // descobre se node era filho esquerdo ou direito, atualiza referência  
			if (pai.getLeft_child() == node)
				pai.setLeft_child(sucessor);
			else if (pai.getRight_child() == node)
				pai.setRight_child(sucessor);			
		}
    }
	
	public int height(Node v) {
		if (v == null || isExternal(v)) {
			return 0;
		}
		int l = height(v.getLeft_child());
		int r = height(v.getRight_child());
		
		return 1+Math.max(l, r);
	}
	
	public Node add(Object key){
		Node pai = search(key, raiz);
		
		Node newnode = new Node(key,pai);

		if (pai.getElement().equals(key)) {
			return null;
		}
		
		if ((int) key > (int) pai.getElement()) {
			System.out.println("Adicionando " + key + " como filho de direito de " + pai.getElement() + " pq "+ key + " é maior que " + pai.getElement());
			pai.setRight_child(newnode);
		}
		else {
			pai.setLeft_child(newnode);
			System.out.println("Adicionando " + key + " como filho de esquerdo de " + pai.getElement() + " pq "+ key + " é menor que " + pai.getElement() );
		}	
		tamanho++;
		return newnode;
	}
	
	public void inOrder(Node v) {
		if (v == null)
			return;
		
		if (isInternal(v))
			inOrder(v.getLeft_child());
		System.out.print(v.getElement()+ " ");
		if (isInternal(v))
			inOrder(v.getRight_child());
	}
	
	public void parenthic(Node v) {
		if (v == null)
			return;
		System.out.print(v.getElement()+ " ");
		if (isInternal(v)) {
			parenthic(v.getLeft_child());
			parenthic(v.getRight_child());
		}
	}
	
	public void actualParenthic(Node v) {
		if (v == null)
			return;
		System.out.print(v.getElement());
		if (isInternal(v)) {
			System.out.print("(");
			if (v.getLeft_child() != null) {
				actualParenthic(v.getLeft_child());
				if (v.getRight_child() != null) {
					System.out.print(",");
				}
			}
			actualParenthic(v.getRight_child());
			System.out.print(")");
		}
	}
	
//	25(3(6(5,20)),41(36))
	public Node parent(Node v) {
		return v.getPai();
	}
	
	public Node root() {
		return raiz;
	}
	
	public void setRoot(Node raiz){
		this.raiz = raiz;
	}

	public int size() {
		return tamanho;
	}
	
	public boolean isRoot(Node v) {
		return v==raiz;
	}
	
	public boolean isExternal(Node v) {
		return v.getLeft_child() == null && v.getRight_child() == null;
	}
	
	public boolean isInternal(Node v) {
		return v.getLeft_child() != null || v.getRight_child() != null;
	}
	
	public boolean hasRight(Node v) {
		return v.getRight_child() != null;
	}
	
	public boolean hasLeft(Node v) {
		return v.getLeft_child() != null;
	}
	
	public Node rightChild(Node v) {
		return v.getRight_child();
	}
	
	public Node leftChild(Node v) {
		return v.getLeft_child();
	}
}
