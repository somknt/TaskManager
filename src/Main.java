
public class Main {

	public static void main(String[] args) {
		
		Task t1 = new Task();
		Task t2 = new Task();
		
		t1.title = "環境データベースⅠ課題";
		t1.deadline = "10月18日";
		t1.priority = 3;
		
		t2.title = "環境プログラミングⅠ課題";
		t2.deadline = "10月30日";
		t2.priority = 1;
		
		Task t3 = new Task("Javaブロンズ資格試験勉強", "12月31日",3);
		Task t4 = new Task("大学祭準備", "10月30日",2);
		
		t1.showTask();
		t2.showTask();
		t3.showTask();
		t4.showTask();
	}

}
