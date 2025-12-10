import entities.Produto;

void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    Produto p = new Produto();

    System.out.println("Enter product data: ");
    System.out.print("Name: ");
    String name = sc.nextLine();
    System.out.print("Price: ");
    double price = sc.nextDouble();
    System.out.print("Quantity in stock: ");
    int quantity = sc.nextInt();
    Produto produto = new Produto(name, price, quantity);

    produto.setName("Computador");
    System.out.println("Nome atualizado: " +  produto.getName());
    produto.setPrice(1200.00);
    System.out.println("Preco atualizado: " + produto.getPrice());

    System.out.println();

    System.out.println("Product data: " + produto);

    System.out.println();

    System.out.print("Enter the number of products to be added in stock: ");
    quantity = sc.nextInt();

    produto.addProducts(quantity);

    System.out.println();

    System.out.println("Updated data: " + produto);

    System.out.println();

    System.out.print("Enter the number of products to be removed from stock: ");
    quantity = sc.nextInt();
    produto.removeProducts(quantity);

    System.out.println();
    System.out.println("Updated data: " + produto);

    sc.close();
}
