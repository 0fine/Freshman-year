package 栈;

import java.util.Scanner;

public class stack {
	//测试一下ArrayStack是否正确
			//先创建一个ArrayStack对象->表示栈
			ArrayStack stack = new ArrayStack(4);  //定义栈的大小->四个的大小
			String key = "";  //一个空栈
			boolean loop = true; //控制是否退出菜单
			Scanner scanner = new Scanner(System.in); //Scanner得到一个扫描器
			while(loop){
	        	System.out.println("show：表示显示栈");
				System.out.println("exit：退出程序");
				System.out.println("push：表示添加数据到栈（入栈）");
				System.out.println("pop：表示从栈取出数据（出栈）");
				System.out.println("请输入你的选择：");
				key = scanner.next();
				switch(key){
					case"show":
						stack.list();
						break;
					case"push":
						System.out.println("请输入一个数：");
						int value = scanner.nextInt();
						stack.push(value);
						break;
					case"pop":
						try{
							int res = stack.pop();
							System.out.printf("出栈的数据市%d\n",res);
						}catch(Exception e){
							System.out.println(e.getMessage());
						}
						break;
					case"exit":
						scanner.close();  //避免造成文件泄露
						loop = false;
						break;
					default:
						break;
				}
			}
			System.out.println("程序退出~~~");
	    }
	}


	//定义一个ArrayStack 表示栈
	class ArrayStack{
		//定义变量
		private int maxSize;  //栈的大小
		private int[] stack;  //数组，数组模拟栈，数据就放在该数组
		private int top = -1;  //top表示栈顶，初始化为-1
		
		//构造器——构造栈的大小
		public ArrayStack(int maxSize){
			this.maxSize = maxSize;
			stack = new int[this.maxSize];  //数组初始化，这样才能往里放数据
		}


		//栈满
		public boolean isFull(){
			return top == maxSize -1;
		}

		//栈空
		public boolean isEmpty(){
			return  top == -1;
		}

		//入栈-push
		public void push(int value){
			//先判断栈是否满
			if(isFull()){
				System.out.println("栈满");
					return;
			}
			top++;
			stack[top] = value;
		}

		//出栈-pop，将栈顶的数据返回
		public int pop(){
			//先判段栈是否空
			if(isEmpty()){
				//有返回值int，可以直接抛出异常
				throw new RuntimeException("栈空，没有数据~");  
				//抛出异常，本身代表终止方法，无需return
			}
			   int value = stack[top];
			   top--;
			   return value;
		}
		
		//显示栈的情况【遍历栈】，遍历时，需要从栈顶开始显示数据
		public void list(){
			if(isEmpty()){
				System.out.println("栈空，没有数据~~");
					return;
			}
			
			//需要从栈顶开始显示数据
			for(int i = top; i>=0;i--){
				System.out.printf("stack[%d]=%d\n",i,stack[i]);  //格式化数据，索引+值
			}
		}
			   }
			  