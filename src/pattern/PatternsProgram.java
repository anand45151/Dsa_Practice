package pattern;

class Patterna {

    public void patternaPractice() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
    }

    public void secondPattern() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < i; j++) {

                System.out.print("*");
            }
            System.out.println();
        }
    }

    public void ThirdPattern() {
        for (int i = 0; i < 5; i++) {

            for (int j = 5; j > i; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public void FourPattern() {
        int n = 6;
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < n - i + 1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }


    }

    public void FivePattern() {
        int n = 10;
        for (int i = 0; i < n; i++) {

            for (int j = 1; j < n - i + 1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public void SixPattern() {
        int n = 1;
        for (int i = 0; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(n + " ");
                n++;
            }
            System.out.println();
        }
    }

    public void SevenPattern() {
        int rows = 4;
        for (int i = 0; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print(" 1 ");
                } else {
                    System.out.print(" 0 ");
                }
            }
            System.out.println();
        }
    }

    public void EightPattern() {
        int rows = 4;
        for (int i = 1; i <= rows; i++) {

            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }

            for (int j = 2; j <= i; j++) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }


}

public class PatternsProgram {
    public static void main(String[] args) {
        Patterna obj = new Patterna();
//        obj.patternaPractice();
//        obj.secondPattern();
        obj.EightPattern();
    }
}
