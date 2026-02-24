package extends1.super2;

public class ClassC extends ClassB {

    public ClassC() {
        super(10, 20); //ClassB에 기본 생성자가 없으므로 개발자가 직접 super()로 호출해야 함.
        System.out.println("ClassC 생성자");
    }
}
