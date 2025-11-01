package instancess;

public class Movie {
	String title;
	int likes;
	
	public void like() {
		likes++;
	}
	
	public void displayLikes() {
		System.out.println("Title:" + title);
		System.out.println("Likes Count :" + likes);
	}
	
	public static void main(String[] args) {
		Movie obj=new Movie();
		obj.title="Linked IN Post";
		obj.like();
		obj.displayLikes();
	}
}
