package ch3_CollectionAndStack;
public class Generic {
    public static void main(String[] args) {
        MsgSender<Character> chrMsg= new MsgSender<Character>('A');
        chrMsg.send();
        MsgSender<String> strMsg=new MsgSender<>("JAVA");
        strMsg.send();
        System.out.println("\"");
        MsgSender<Integer> intMsg=new MsgSender<>(2026);
        intMsg.send();
    }
}
class MsgSender<T>{
    T message;
    public MsgSender(T message) {
        this.message = message;
    }
    public void send(){
        System.out.println("The sennt message is "+message);
    }
}