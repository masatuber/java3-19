public class Main {
  public static void main(String[] args) {
    double b = 1.5;
    switch (b) {
      case 1.0:
        System.out.println("A");
        break;
      case 1.5:
        System.out.println("B");
        break;
      case 2.0:
        System.out.println("B");
        break;
    }
  }
  // double型、ブーリアンはだめ、コンパイルエラーになる
}
