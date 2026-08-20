import org.w3c.dom.ls.LSOutput;

class Order{
    int mohan=1;
    int orderid;
    String orderstatus;
    Order(int orderid){
        this.orderid=orderid;
        System.out.println(orderid);
    }

    public Order(String orderstatus) {
        this.orderstatus = orderstatus;
        System.out.println(orderstatus);
    }
}
class Main{
    public static void main(String args[]){
        System.out.println("first own code");
        Order or=new Order(5);
        System.out.println("value of orderid: "+or.orderid);
        System.out.println(or.mohan);
        Order mm=new Order("nothing");
        System.out.println("value of orderstatus: "+mm.orderstatus);
    }
}