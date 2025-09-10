package Loop;

public class W10_02_While_Even10 {
    public static void main(String[] args) {
        
        int count= 2;
        int sum=0;//กำหนดค่าเริ่มต้น
    while(count <=20 ) {
    sum=sum+count;
        if( count <20){
            System.out.print(count+"+");
    }else{ 
    
    System.out.print(count+"="+sum);
    
    }
    count =count+2; //update ค่า count เพื่อให้วนลูปต่อไป
}
}
}

