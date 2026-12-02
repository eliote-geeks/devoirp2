package construction.abstractFactory;

public class Client {
    public static void main(String[] args) {
        IProduitFactory f1 = new ProduitFactory1();
        System.out.println("Utilisation de la fabrique 1");
        ProduitA a1 = f1.getProduitA();
        ProduitB b1 = f1.getProduitB();
        a1.methodeA();
        b1.methodeB();
        IProduitFactory f2 = new ProduitFactory2();
        System.out.println("Utilisation de la fabrique 2");
        ProduitA a2 = f2.getProduitA();
        ProduitB b2 = f2.getProduitB();
        a2.methodeA();
        b2.methodeB();
        IProduitFactory f3 = new ProduitFactory3();
        System.out.println("Utilisation de la fabrique 3");
        ProduitA a3 = f3.getProduitA();
        ProduitB b3 = f3.getProduitB();
        a3.methodeA();
        b3.methodeB();
    }
}
