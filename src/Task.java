
public class Task {
	
	String title;
	String deadline;
	int priority;
	
	Task(String title, String deadline, int priority){
		
		this.title = title;
		this.deadline = deadline;
		this.priority = priority;
		
	}
	
	  void showTask() { 
          System.out.println("【タスク】" + title + " /  締め切り: " + deadline   
              + " /  優先度: " + priority); 
	  }
	  
	  Task(){
		  
		  title = "未設定";
		  deadline = "未定";
		  priority = -1;
		  System.out.println("※未設定のタスクを作成しました");
		  
	  }

}
