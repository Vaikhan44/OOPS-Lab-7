package BaseDebugging;

public class BaseClass {
	void debug() {
		System.out.println("DEbugging method from baseclass");
	}
}

class ClassA extends BaseClass {}
class ClassB extends BaseClass {}