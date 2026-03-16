package buoi5.baitap;

public class baithuchanh2 {
    public static void main(String[] args) {
        int soLanLap = 1_000_000;

        // 1. String
        String str = "Hello";
        long startString = System.currentTimeMillis();

        for (int i = 0; i < soLanLap; i++) {
            str = str + " World";
        }

        long endString = System.currentTimeMillis();
        System.out.println("Thời gian nối chuỗi với String: " + (endString - startString) + " ms");

        // 2. StringBuilder
        StringBuilder sb = new StringBuilder("Hello");
        long startBuilder = System.currentTimeMillis();

        for (int i = 0; i < soLanLap; i++) {
            sb.append(" World");
        }

        long endBuilder = System.currentTimeMillis();
        System.out.println("Thời gian nối chuỗi với StringBuilder: " + (endBuilder - startBuilder) + " ms");

        // 3. StringBuffer
        StringBuffer sf = new StringBuffer("Hello");
        long startBuffer = System.currentTimeMillis();

        for (int i = 0; i < soLanLap; i++) {
            sf.append(" World");
        }

        long endBuffer = System.currentTimeMillis();
        System.out.println("Thời gian nối chuỗi với StringBuffer: " + (endBuffer - startBuffer) + " ms");
    }
}
