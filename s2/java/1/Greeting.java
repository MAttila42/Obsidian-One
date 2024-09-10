public class Greeting {
	public static void main(String[] args) {
		String name = System.console().readLine();
		System.console().printf("Hello " + name + "!\n"); // Régi
		System.out.print("Hello " + name + "!\n"); // Új
		System.out.println("Hello " + name + "!"); // Sortöréssel
		System.out.println("-------------------");
		System.out.println("Hello " + args[0] + "!");
	}
}
