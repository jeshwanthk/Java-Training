//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class NumberCount {
    public static void main(String[] args) {
        System.out.println("Hello World");
        int num=12334343,count=0;
        String s= String.valueOf(num);
        int digit=3;
        char c = (char)(digit+'0');
        for(int i=0;i< s.length();i++){
            if(s.charAt(i)== c){
                count++;
            }
        }
        System.out.println(count);
    }
}