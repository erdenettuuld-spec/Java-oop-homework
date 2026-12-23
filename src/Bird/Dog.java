package Bird;


	public class Dog extends Animal {

	    public Dog(String name) {
	        super(name);
	    }

	    @Override
	    public void makeSound() {
	        System.out.println(name + ": Хав хав!");
	    }

	    public void fetch() {
	        System.out.println(name + " бөмбөг авчирлаа");
	    }
	}


	