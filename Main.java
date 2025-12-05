import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Message msg = new Message("yahoo!");
        Block blocks = new Block(msg, "0000000000");

        String[] words = {"brooklyn", "message", "glorp", "blocks", "lebron", "spurs", "rockets", "great", "run"};
        Message[] msgs = new Message[words.length];
        for (int i = 0; i < words.length; i ++) {
            msgs[i] = new Message(words[i]);
            Thread.sleep(11);
        }
        Chain.theBlockchain.add(blocks);
        for (int i = 0 ; i < msgs.length; i ++) {
            String pseudo = "";
            String[] temp = Chain.theBlockchain.get(i).hash.split(" : ");
            pseudo = temp[0] + " : " + temp[1] + " : " + temp[2];

            Chain.theBlockchain.add(new Block(msgs[i],pseudo));
        }

    }
}