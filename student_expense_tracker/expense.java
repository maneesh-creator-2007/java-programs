import java.util.*;
import java.io.*;
class expense{
	/*to make the variables encapsulate*/
		private String date;
		private int id;
		private double amount;
		private String catogory;
		private String description;
		expense(String da,int i,double a,String c,String d){
			date=da;
			id=i;
			amount=a;
			catogory=c;
			description=d;
			}
			
			/*for displaying the expenses*/
	void display_expense(){
		
		System.out.println(date+"| "+id+"|"+amount+"|"+catogory+"|"+description);
		}
		String getDate(){
			return date;
			}
		/*this is to access the private or encaptulated variables*/
		double getAmount(){
					return amount;
					}
					
					/*to make the total of the expenses*/
		static double total_expenses(ArrayList<expense> ex){
			double total=0;
			for(expense e:ex){
				total=total+e.getAmount();
				}
				System.out.println("The totol expense is:"+total);
				
				return total;
			}
			
			/*adding the expenses*/
	static void add_expences(Scanner sc,ArrayList<expense> ex){
		boolean exist=true;
		int id=0;
		double amount=0;
		System.out.println("Enter the date(dd/mm/yy):");
		String date=sc.nextLine();
		while(exist){
			exist =false;
		System.out.println("Enter the id:");
		int check_id=sc.nextInt();
		if(check_id<=0){
			exist=true;
			}
		for(expense e:ex){
		if(check_id==e.getId()){
			exist=true;
			break;
			}
		}
		
		if(exist){
			System.out.println("This id is already exist or the id entered id a negative number.so please select another id.");
		}
		if(!exist){
			id =check_id;
			}
	}
		exist=true;
		while(exist){
			exist=false;
		System.out.println("Enter the amount spend:");
		double check_amount=sc.nextDouble();
		sc.nextLine();
		if(check_amount<=0){
			exist=true;
			}
		if(exist){
			System.out.println("enter a valid amount.");
			}
		if(!exist){
			amount=check_amount;
			}
	}
		System.out.println("Enter the category");
		String catogory=sc.nextLine();
		System.out.println("Enter the description:");
		String description=sc.nextLine();
		System.out.println("=========================================");
		expense e=new expense(date,id,amount,catogory,description);
		ex.add(e);
		try{
		FileWriter fw=new FileWriter("expense.txt",true);
		String data=e.getDate()+","+e.getId()+","+e.getAmount()+","+e.getCatogory()+","+e.getDescription();
		fw.write(data+"\n");
		fw.close();
	}
	catch (Exception exc){
		System.out.println("There is an IO error");
		}
		}
		String getDescription(){
			return description;
			}
		/*to access the category which is public*/
		
		String getCatogory(){
			return catogory;
			}
			
		static String search_catogory(Scanner sc){
			System.out.println("Enter the catogory to search:");
			String searchedcatogory=sc.nextLine();
			return searchedcatogory;
			}
			
			static void searched_catogory(ArrayList<expense> ex,String searchedcatogory){
				boolean found=false;
				for(expense e:ex){
					if(searchedcatogory.equals(e.getCatogory())){
						found=true;
						e.display_expense();
						}
				}
				if (found==false){
					System.out.println("No expenses found in this category.");
					}
				
				}
				
					
		static String search_date(Scanner sc){
			System.out.println("Enter the date to search:");
			String searcheddate=sc.nextLine();
			return searcheddate;
			}
			
			static void searched_date(ArrayList<expense> ex,String searcheddate){
				boolean found=false;
				for(expense e:ex){
					if(searcheddate.equals(e.getDate())){
						found=true;
						e.display_expense();
						}
				}
				if (found==false){
					System.out.println("No expenses found in this date.");
					}
				
				}
				
				int getId(){
					return id;
					}
					static int delete_expense(Scanner sc){
							
						System.out.println("enter the id to delete:");
						int deleting_id=sc.nextInt();
						return deleting_id;
						}
					static void deleteing_expense(ArrayList<expense> ex,int deleting_id){
						Iterator<expense> it=ex.iterator();
						boolean found=false;
						while(it.hasNext()){
							expense checking_id=it.next();
							if(deleting_id==checking_id.getId()){
								found=true;
								it.remove();
								break;
								}
							}
							
								if(found==false){
									System.out.println("the id is not found.");
									}
								if(found==true){
									System.out.println("The expense deleted sucessfully");
									try{
										FileWriter fw=new FileWriter("expense.txt",false);
										for (expense e:ex){
											String data = e.getDate()+","+e.getId() + "," + e.getAmount() + ","+ e.getCatogory() + "," + e.getDescription();
											fw.write(data+"\n");
											}
											fw.close();
										}
										catch(IOException exc){
											System.out.println("error occured.");
											}
									}
						}
public static void main(String[]args){
		/*ex.add(new expense(id,amount,category,description));*/
	Scanner sc=new Scanner(System.in);
	ArrayList<expense> ex=new ArrayList<>();
	File f=new File("expense.txt");
	try{
	boolean action=f.createNewFile();
	BufferedReader br=new BufferedReader(new FileReader("expense.txt"));
	String data;
	while((data=br.readLine())!=null){
		String[] parts=data.split(",");
		String date=parts[0];
		int id=Integer.parseInt(parts[1]);
		double amount=Double.parseDouble(parts[2]);
		String catogory=parts[3];
		String description=parts[4];
		expense e=new expense(date,id,amount,catogory,description);
		ex.add(e);
		}
		br.close();
	}
	catch (IOException e) {
    System.out.println("File error: " + e.getMessage());
}
	int ch;
	System.out.println("==============================================");
	System.out.println("          PERSONAL EXPENSE TRACKER");
	System.out.println("==============================================");
	System.out.println("\n");
	System.out.println("1.Add expense.");
	System.out.println("2.View all expenses.");
	System.out.println("3.View total expenses.");
	System.out.println("4.Search by catogory.");
	System.out.println("5.Delete expense.");
	System.out.println("6.search by date.");
	System.out.println("7.Exit");
	while(true){
	System.out.println("Enter your choice:");
	ch=sc.nextInt();
	sc.nextLine();
	if(ch<=0||ch>7){
		System.out.println("You have choosen an invalid choice.");
		}

	else if(ch==1){
		add_expences(sc,ex);
	}
	else if(ch==2){
		System.out.println("===============================");
		System.out.println("date    |id|amount|category|description");
		for(expense e:ex){
		e.display_expense();
	}
		System.out.println("===============================");
	
		}
		
	else if(ch==3){
		System.out.println("===============================");
		expense.total_expenses(ex);
	}
	
	else if(ch==4){
		String value=search_catogory(sc);
		
		searched_catogory(ex,value);
		}
		else if(ch==5){
			int num=delete_expense(sc);
			deleteing_expense(ex,num);
			}
			else if(ch==6){
		String value=search_date(sc);
		
		searched_date(ex,value);
		}
	else if(ch==7){
		break;
		}
	}
	
}
}
