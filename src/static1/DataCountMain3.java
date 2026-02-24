package static1;

public class DataCountMain3 {

    public static void main(String[] args) {
        Data3 data1 = new Data3("A");
        System.out.println("A count=" + Data3.count);

        Data3 data2 = new Data3("B");
        System.out.println("B count=" + Data3.count);

        Data3 data3 = new Data3("C");
        System.out.println("C count=" + Data3.count);

        //추가
        Data3 data4 = new Data3("D");
        System.out.println(data4.count); //권장 안함, count가 마치 인스턴스 변수처럼 보임

        //클래스를 통한 접근
        System.out.println(Data3.count); //count가 스태틱 변수인 걸 바로 알아차릴 수 있음
    }
}
