package bsTree;

public class RB extends BStree {
    public RB(Object root) {
        super(root);
    }

    public void insert(Object key){
        Node newNode = add(key);

        if (newNode == null) return;
        
        if (size() == 1) {
            super.setRoot(newNode);
        }
        else {
            newNode.setRed();; // novo nó é vermelho
            balanceInsert(newNode);
        }
    }

    public void remocao(Object key){
        Node node = search(key, root());
        if (node == null ) return;

        // int qtdFilhos = node.childCount();
        boolean isLeft = node.isLeftChild();
        boolean isRed = node.isRed();

        Node sucessor = remove(key);
       
        if (!isRed && sucessor.isBlack()){
            situacao3(sucessor, isLeft);
        }
        else if (isRed && sucessor.isBlack()){
            sucessor.setRed();
        }
        // System.out.println(qtdFilhos + " " + isRed + " " + key);
        System.out.println("Sucessor: " + sucessor);
         
    }

    public void situacao3(Node node, boolean isLeft){
        Node pai = node.getPai();
        if (pai == null) return;
        Node irmao;
        if (isLeft){
            irmao = pai.getRight_child() != null ?  pai.getRight_child() : null;        }
        else{
            irmao = pai.getLeft_child() != null ? pai.getLeft_child() : null;
        }
        boolean irmaoFilhosNegros = irmao == null || 
            ((irmao.getLeft_child() == null || irmao.getLeft_child().isBlack()) && 
            (irmao.getRight_child() == null || irmao.getRight_child().isBlack()));
            
        if (irmao == null || irmao.isBlack()){
            
            if(pai.isBlack() && irmaoFilhosNegros){
                irmao.setRed();
                // situacao3(pai);
                System.out.println("tudo negro");
            }
            else if (pai.isRed() && irmaoFilhosNegros){
                irmao.setRed();
                pai.setBlack();
                System.out.println("quase tudo negro, so o pai rubro");
            }
            else if (!irmaoFilhosNegros){
                if (isLeft){
                    if (irmao.getRight_child() != null && irmao.getRight_child().isRed()){ // irmao longe rubro 
                        caso4(pai, irmao, true);
                        System.out.println("irmao longe rubro");
                    }
                    else if (irmao.getLeft_child() != null && irmao.getLeft_child().isRed()){ // irmao perto rubro
                        Node sobrinho = irmao.getLeft_child();
                        rotateRight(irmao);
                        irmao.setRed();
                        sobrinho.setBlack();
                        System.out.println("irmao perto rubro");
                        // caso4(pai, irmao, true);
                        
                    }
                }
            }

        }
        else{

        }
    }

    public void caso4(Node pai, Node irmao, boolean left){
        if (left){
            boolean corPai = pai.getCor();
            rotateLeft(pai);
            pai.setBlack();
            irmao.setColor(corPai);
            irmao.getRight_child().setBlack();
        }
    }

    public void balanceInsert(Node node) {
        Node pai = node.getPai();
        Node avo = pai != null ? pai.getPai() : null;
        Node tio = avo != null ? (pai == avo.getLeft_child() ? avo.getRight_child() : avo.getLeft_child()) : null;

        if (pai == null || pai.isBlack()){
            return;
        }
        if (pai.isRed() && avo.isBlack()){
            if ( tio == null || tio.isBlack()){
                rotacao(avo);
            }
            else if (tio.isRed()){
                recolor(node, pai, avo, tio); 
            }
        }
    }

    public void rotacao(Node node){
        if (node.getRight_child() != null && node.getRight_child().isRed()){
            if (node.getRight_child().getLeft_child() != null && node.getRight_child().getLeft_child().isRed())
                rotateRight(node.getRight_child());
            rotateLeft(node);
        }
        else if (node.getLeft_child() != null && node.getLeft_child().isRed()) {
            if (node.getLeft_child().getRight_child() != null && node.getLeft_child().getRight_child().isRed())
                rotateLeft(node.getLeft_child());
            rotateRight(node);
        }
    }

    public void rotateRight(Node node){
        Node sucessor = node.getLeft_child(); 
        Node pai = node.getPai();  
        Node novoFilho = sucessor.getRight_child(); 
        
		node.setLeft_child(novoFilho); 
		if (novoFilho != null)
			novoFilho.setPai(node);

		node.setPai(sucessor);
		sucessor.setRight_child(node); 
        sucessor.setPai(pai);
		
		if (pai == null){ 
			setRoot(sucessor); 
		}
		else {   
			if (pai.getLeft_child() == node)
				pai.setLeft_child(sucessor);
			else if (pai.getRight_child() == node)
				pai.setRight_child(sucessor);			
		}
		sucessor.setBlack();
        node.setRed();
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
        sucessor.setBlack();
        node.setRed();
    }

    public void recolor(Node node, Node pai, Node avo, Node tio){
        if (avo != root())
            avo.setRed();
        tio.setBlack();
        pai.setBlack();
        if  (avo.getPai() != null && avo.getPai().isRed() )
            balanceInsert(avo);
    }

    public void mostrar(){
        int altura = height(super.root()); 
        int linhas = altura + 1;
        int colunas = (int) Math.pow(2, linhas) - 1;  

        Object[][] matriz = new Object[linhas][colunas];
        
        montar(matriz, super.root(), 0, (int) colunas /2); 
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
        matriz[linha][coluna] = n.getElement() + "[" + n.getStringColor() + "]"; 
        int d = (int) Math.pow(2, matriz.length - linha - 2);

        if (n.getLeft_child() != null) {
            montar(matriz, (Node) n.getLeft_child(), linha + 1, coluna - d);
        }

        if (n.getRight_child() != null) {
            montar(matriz, (Node) n.getRight_child(), linha + 1, coluna + d);
        }

    }

    public int blackHeight(Node node) {
        if (node == null) return 1; 

        int leftBlackHeight = blackHeight(node.getLeft_child());
        int rightBlackHeight = blackHeight(node.getRight_child());

        if (leftBlackHeight == 0 || rightBlackHeight == 0 || leftBlackHeight != rightBlackHeight) {
            return 0; 
        }

        return leftBlackHeight + (node.isBlack() ? 1 : 0);
    }

    public boolean isRBTree(Node node) {
        if (node == null) return true;

        if (node.isRed()) {
            if ((node.getLeft_child() != null && node.getLeft_child().isRed()) ||
                (node.getRight_child() != null && node.getRight_child().isRed())) {
                return false; 
            }
        }

        int leftBlackHeight = blackHeight(node.getLeft_child());
        int rightBlackHeight = blackHeight(node.getRight_child());

        if (leftBlackHeight != rightBlackHeight) {
            return false; 
        }

        return isRBTree(node.getLeft_child()) && isRBTree(node.getRight_child());
    }
}
