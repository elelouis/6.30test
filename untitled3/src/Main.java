import com.sun.org.apache.xpath.internal.functions.FuncSubstring;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Main {
    public static void main(String[] args) {
        for (int i = 1; i <= 9; i++) {
            for(int j=1;j<=i;j++){
            System.out.print(j+"x"+i+"="+i*j+"    ");
            }
            System.out.println();
        }abc();
    }
    public static void abc(){
        String str="hello,hello,hello";
        String st1= str.substring(0,5);
        String[] st2=str.split(",");
        String st3="";
        System.out.print("原来字符:"+str+"     前五个字符:"+st1+"     逗号分割:"+st2+"    是否为空:");
        if (st3.equals(str))
            System.out.print("空");
        else System.out.print("非空");
    }
}

        scp -r C:\Users\Administrator\IdeaProjects\untitled3  server@192.168.12.165:~/SSD2/6.30test