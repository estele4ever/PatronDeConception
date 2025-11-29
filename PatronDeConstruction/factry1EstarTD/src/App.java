public class App {
     public static void main(String[] args) {
        System.out.println("........... Methode 2: Abstract Factory ...........");
        ProduitFactory ProduitfactoryA=new ProduitFactoryA();
        ProduitFactory ProduitfactoryB=new ProduitFactoryB();
        ProduitFactory ProduitfactoryC=new ProduitFactoryC();
        Produit produit=null;
        // affiche un produit de type A
        produit=ProduitfactoryA.getProduit();
        produit.methodeproduit();
        // affiche un produit de type B    
        produit=ProduitfactoryB.getProduit();
        produit.methodeproduit();
        // affiche un produit de type C
        produit=ProduitfactoryC.getProduit();
        produit.methodeproduit();
    }
    
}
