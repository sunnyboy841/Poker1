public class PokerMain {
    //一副牌
    public static String[] pok1(){
        String []a={"fang","hong","mei","hei"};
        String []pok52=new String[52];
        int k=0;
        for(int i=0;i<4;i++){
            for(int j=1;j<=13;j++){
                pok52[k]=a[i]+j+".jpg";
                k++;
            }
        }
        return pok52;
    }
    //打印
    public static void print(String []a){
        int k=0;
        for(int i=0;i<a.length;i++){
            k++;
            System.out.print(a[i]);
            System.out.print(" ");
            if(k==6){System.out.println("");k=0;}

        }
    }

    //主方法
    public static void main(String args[]){
        //获取一副牌
        String []pok54=pok1();
        //打印
        print(pok54);

    }
}