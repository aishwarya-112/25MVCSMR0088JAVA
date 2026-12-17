package week1.programs;
class ChatBhandar{
    int puri;
    int cutlet;

    void puriMaking(){
        System.out.println(puri);
    }
    void cutletMaking(){
        System.out.println(cutlet);
    }
}

public class obj_panipuri {
    public static void main(String[] args) {
        ChatBhandar obj = new ChatBhandar();
        obj.puri = 10;
        obj.cutlet = 5;
        obj.puriMaking();
        obj.cutletMaking();
    }
}
