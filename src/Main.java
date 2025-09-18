//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
    int BALANCE = 5000;
    double INTREST_RATE = 0.17;
    double monthOneIntrest = BALANCE * INTREST_RATE;
    double monthTwoIntrest = (BALANCE + monthOneIntrest) * INTREST_RATE;

    System.out.println("Your intrest due after month one is $: " + monthOneIntrest);
    System.out.println("Your intrest due after month two is $: " + monthTwoIntrest);



    }
}