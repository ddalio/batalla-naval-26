package factorymethod;

public class DependentPizzaStore {
 
	public Pizza createPizza(String style, String type) {
		Pizza pizza = null;
		PizzaStore store = null;
		if (style.equals("NY")) {
			store = new NYPizzaStore();
		} else if (style.equals("Chicago")) {
			store = new ChicagoPizzaStore();
		} else if (style.equals("Argentina")) {
			store = new ArgentinaPizzaStore();
		} else {
			System.out.println("Error: invalid type of pizza");
			return null;
		}
		pizza = store.createPizza(type);
		pizza.prepare();
		pizza.bake();
		pizza.cut();
		pizza.box();
		return pizza;
	}
}
