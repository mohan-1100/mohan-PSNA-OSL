import org.w3c.dom.ls.LSOutput;

class Order{
    public int orderid=20;
    public String orderstatus="things";
    Order(int orderid){
        this.orderid=orderid;
        System.out.println(orderid);
    }
    public Order(){}

    public Order(String orderstatus) {
        this.orderstatus = orderstatus;
        System.out.println(orderstatus);
    }
}
class Main{
    public static void main(String args[]){
        System.out.println("first own java code");
        Order or=new Order(5);
        System.out.println("value of orderid: "+or.orderid);
        Order mm=new Order("nothing");
        System.out.println("value of orderstatus: "+mm.orderstatus);
        Order cc=new Order();
        System.out.println("default value inside the class: "+cc.orderid);
        System.out.println("default valiue inside the cladd: "+cc.orderstatus);

    }
}