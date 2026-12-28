import java.nio.file.*;
import java.util.*;

public class Resonance {
    static final int OPEN = 999;

    static int step(int old, int tap) {
        if (old == 0 || Math.abs(tap) > 260) return old;
        if (old == OPEN) return Math.abs(tap) <= 65 ? 0 : tap;
        int next = old + tap;
        if (Math.abs(next) >= Math.abs(old)) return old;
        return Math.abs(next) <= 65 ? 0 : next;
    }

    static void check(boolean ok) {
        if (!ok) throw new AssertionError();
    }

    static int score(int d) {
        return Math.abs(d) > 260 ? 0 : 100 - (Math.abs(d) * 80 + 130) / 260;
    }

    public static void main(String[] args) throws Exception {
        if (args.length > 0) {
            if (args[0].equals("--grid")) {
                var out = new java.io.DataOutputStream(new java.io.BufferedOutputStream(System.out));
                for (int old = -260; old <= 260; old++)
                    for (int tap = -261; tap <= 261; tap++) out.writeShort(step(old, tap));
                out.flush();
                return;
            }
            var lines = Files.readAllLines(Path.of(args[0]));
            check(lines.getFirst().equals("turn,star,from_ms,tap_ms,to_ms,points,source_turn"));
            check(lines.size() > 1 && (lines.size() - 1) % 9 == 0 && lines.size() <= 901);
            int[] phase = new int[9], source = new int[9];
            int last = 0, total = 0, saved = 0;
            for (int j = 1; j < lines.size(); j++) {
                int[] a = Arrays.stream(lines.get(j).split(",", -1)).mapToInt(Integer::parseInt).toArray();
                int i = (j - 1) % 9;
                check(a.length == 7 && a[1] == i + 1 && a[0] > 0);
                if (i == 0) {
                    if (a[0] == 1) {
                        Arrays.fill(phase, OPEN);
                        Arrays.fill(source, 0);
                    } else if (j > 1) check(a[0] == last + 1 && Arrays.stream(phase).anyMatch(x -> x != 0));
                    last = a[0];
                }
                if (j <= 9 && a[0] != 1) {
                    phase[i] = a[2];
                    source[i] = a[6];
                }
                check(last == a[0] && phase[i] == a[2] && source[i] == a[6]);
                check((a[2] == OPEN || Math.abs((long) a[2]) <= 260) && a[3] >= -1400 && a[3] <= 999);
                check(step(a[2], a[3]) == a[4] && score(a[3]) == a[5]);
                if (a[2] != a[4]) {
                    if (a[2] != OPEN) saved += Math.abs(a[2]) - Math.abs(a[4]);
                    source[i] = a[0];
                    phase[i] = a[4];
                }
                total += a[5];
            }
            System.out.printf("PASS %d runs, %d points, %d ms stabilized%n", (lines.size() - 1) / 9, total, saved);
            if (!lines.get(1).startsWith("1,"))
                System.out.println("First incoming state assumed from truncated export.");
            return;
        }
        int incoming = -150;
        int partial = step(incoming, 80);
        int justOutside = step(incoming, 84);
        int onEdge = step(incoming, 85);
        int divergent = step(incoming, -80);
        check(partial == -70 && justOutside == -66 && onEdge == 0 && divergent == incoming);
        System.out.printf("PASS incoming %d | +80 => %d | +84 => %d | +85 => %d | -80 => %d%n",
                incoming, partial, justOutside, onEdge, divergent);
        check(step(-150, 150) == 0 && step(-150, -80) == -150 && step(240, -80) == 160);
        var random = new Random(9);
        long hash = 0;
        for (int old = -260; old <= 260; old++)
            for (int tap = -261; tap <= 261; tap++) {
                int z = step(old, tap);
                check(Math.abs(z) <= Math.abs(old));
                hash = (hash * 31 + z) & 0x7fffffffL;
            }
        int[] sky = new int[9];
        Arrays.fill(sky, OPEN);
        int complete = 0;
        for (int run = 0; run < 10000; run++) {
            for (int i = 0; i < 9; i++) {
                int old = sky[i], z = step(old, random.nextInt(701) - 350);
                check(Math.abs(z) <= Math.abs(old));
                sky[i] = z;
            }
            if (Arrays.stream(sky).allMatch(x -> x == 0)) {
                complete++;
                Arrays.fill(sky, OPEN);
            }
        }
        System.out.printf("PASS phase grid %d | 10000 simulated turns | %d full skies%n", hash, complete);
    }
}
