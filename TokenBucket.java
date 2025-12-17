import java.util.*;

public class TokenBucket {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bucket Capacity: ");
        int bucket = sc.nextInt();

        System.out.print("Enter Token generation rate per cycle: ");
        int rate = sc.nextInt();

        int tokens = 0;
        int cycle = 1;

        System.out.println("Time\tPacketSize\tSent\tRemainingTokens");
        
        while (true) {
            tokens = Math.min(bucket, tokens + rate);   // generate tokens

            System.out.print("Enter packet size for cycle " + cycle + " (0 to stop): ");
            int packet = sc.nextInt();

            if (packet <= 0) {
                System.out.println("Simulation ended.");
                break;
            }

            int sent = Math.min(packet, tokens);  // allowed to send
            tokens -= sent;                       // update remaining

            System.out.println(cycle + "\t" + packet + "\t\t" + sent + "\t" + tokens);

            cycle++;
        }
    }
}
