import java.util.*;

public class demo {
    // In-order traversal
    static void inorder(int u, int[] l, int[] r, List<Integer> seq) {
        if (u == -1) return;
        inorder(l[u], l, r, seq);
        seq.add(u);
        inorder(r[u], l, r, seq);
    }

    // Solve function
    public static int solve(int[][] e, int n, int[] g, int M) {
        int[] l = new int[n], r = new int[n];
        Arrays.fill(l, -1);
        Arrays.fill(r, -1);

        // Build tree from edge list
        for (int[] a : e) {
            if (l[a[0]] == -1) l[a[0]] = a[1];
            else r[a[0]] = a[1];
        }

        // In-order traversal
        List<Integer> seq = new ArrayList<>();
        inorder(0, l, r, seq);

        // M is 1-based, so subtract 1
        return g[seq.get(M - 1)];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] s = sc.nextLine().split(";");

        int n = Integer.parseInt(s[0]);
        int[] g = Arrays.stream(s[1].split(" ")).mapToInt(Integer::parseInt).toArray();

        int p = Integer.parseInt(s[2].split(" ")[0]);
        int[][] e = new int[p][2];
        for (int i = 0; i < p; i++) {
            e[i] = Arrays.stream(s[3 + i].split(" ")).mapToInt(Integer::parseInt).toArray();
        }

        int M = Integer.parseInt(s[3 + p]);

        System.out.println(solve(e, n, g, M));
    }
}
