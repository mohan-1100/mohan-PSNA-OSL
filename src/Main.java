import org.w3c.dom.ls.LSOutput;

class Order{
    public int orderid=20;
    public orderstate orderstatus=orderstate.pending;
    Order(int orderid){
        this.orderid=orderid;
        System.out.println(orderid);
    }
    public Order(){}

    public Order(orderstate orderstatus) {
        this.orderstatus = orderstatus;
        System.out.println(orderstatus);
    }
}
enum orderstate{
    pending,ordered,shipped,canceled,delivered
}
class Main{
    public static void main(String args[]){
        System.out.println("first own java code");
        Order or=new Order(5);
        System.out.println("value of orderid: "+or.orderid);
        Order mm=new Order(orderstate.ordered);
        System.out.println("value of orderstatus: "+mm.orderstatus);
        Order cc=new Order();
        System.out.println("default value inside the class: "+cc.orderid);
        System.out.println("default valiue inside the cladd: "+cc.orderstatus);

    }
}