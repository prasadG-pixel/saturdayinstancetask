package instancess;

public class App {
	
	String appName;
	int usageCount;
	
	public void openApp() {
		usageCount++;	
	}
	
	public void display() {
		System.out.println("App Name:" + appName);
		System.out.println("Usage Count:" + usageCount);
	}
	
	
	public static void main(String[] args) {
		App obj=new App();
		obj.appName="Temple Run";
		obj.openApp();
		obj.openApp();
		obj.display();
	}

}
