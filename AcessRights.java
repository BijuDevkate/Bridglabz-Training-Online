public class AcessRights {
    public static void main(String[] args) {

        int code = 6;

        if ((code & 1) == 1) {
            System.out.print("View: Yes | ");
        } else {
            System.out.print("View: No | ");
        }

        if ((code & 2) == 2) {
            System.out.print("Edit: Yes | ");
        } else {
            System.out.print("Edit: No | ");
        }

        if ((code & 4) == 4) {
            System.out.println("Delete: Yes");
        } else {
            System.out.println("Delete: No");
        }
    }
}