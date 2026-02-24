package static2;

public class DecoMain1 {

    public static void main(String[] args) {
        String s = "hello java";
        DecoUtil1 utils = new DecoUtil1(); //귀찮게 메서드만 들어있는 객체 생성해서
        String deco = utils.deco(s); // 메서드 불러와야됨

        System.out.println("before: " + s);
        System.out.println("after: " + deco);
    }
}
