package q.b.e;

/* compiled from: TokenQueue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class g {
    public static final String[] c = {"*|", "|", "_", "-"};
    public static final String[] d = {"-", "_"};
    public String a;
    public int b = 0;

    public g(String str) {
        q.b.b.e.k(str);
        this.a = str;
    }

    public static String u(String str) {
        StringBuilder b = q.b.c.c.b();
        char c2 = 0;
        for (char c3 : str.toCharArray()) {
            if (c3 != '\\') {
                b.append(c3);
            } else if (c2 == '\\') {
                b.append(c3);
                c2 = 0;
            }
            c2 = c3;
        }
        return q.b.c.c.n(b);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007e A[LOOP:0: B:2:0x0009->B:24:0x007e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055 A[EDGE_INSN: B:25:0x0055->B:26:0x0055 BREAK  A[LOOP:0: B:2:0x0009->B:24:0x007e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(char r12, char r13) {
        /*
            r11 = this;
            r0 = -1
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = -1
            r6 = -1
            r7 = 0
            r8 = 0
        L9:
            boolean r9 = r11.k()
            if (r9 == 0) goto L10
            goto L55
        L10:
            char r9 = r11.c()
            r10 = 92
            if (r2 == r10) goto L42
            r10 = 39
            if (r9 != r10) goto L23
            if (r9 == r12) goto L23
            if (r3 != 0) goto L23
            r4 = r4 ^ 1
            goto L2d
        L23:
            r10 = 34
            if (r9 != r10) goto L2d
            if (r9 == r12) goto L2d
            if (r4 != 0) goto L2d
            r3 = r3 ^ 1
        L2d:
            if (r4 != 0) goto L53
            if (r3 != 0) goto L53
            if (r8 == 0) goto L34
            goto L53
        L34:
            if (r9 != r12) goto L3d
            int r7 = r7 + 1
            if (r5 != r0) goto L4d
            int r5 = r11.b
            goto L4d
        L3d:
            if (r9 != r13) goto L4d
            int r7 = r7 + (-1)
            goto L4d
        L42:
            r10 = 81
            if (r9 != r10) goto L48
            r8 = 1
            goto L4d
        L48:
            r10 = 69
            if (r9 != r10) goto L4d
            r8 = 0
        L4d:
            if (r7 <= 0) goto L53
            if (r2 == 0) goto L53
            int r6 = r11.b
        L53:
            if (r7 > 0) goto L7e
        L55:
            if (r6 < 0) goto L5e
            java.lang.String r12 = r11.a
            java.lang.String r12 = r12.substring(r5, r6)
            goto L60
        L5e:
            java.lang.String r12 = ""
        L60:
            if (r7 > 0) goto L63
            return r12
        L63:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r0 = "Did not find balanced marker at '"
            r13.append(r0)
            r13.append(r12)
            java.lang.String r12 = "'"
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            q.b.b.e.a(r12)
            r12 = 0
            throw r12
        L7e:
            r2 = r9
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: q.b.e.g.a(char, char):java.lang.String");
    }

    public String b(String str) {
        String h2 = h(str);
        l(str);
        return h2;
    }

    public char c() {
        String str = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        return str.charAt(i2);
    }

    public void d(String str) {
        if (m(str)) {
            int length = str.length();
            if (length <= t()) {
                this.b += length;
                return;
            }
            throw new IllegalStateException("Queue not long enough to consume sequence");
        }
        throw new IllegalStateException("Queue did not match expected sequence");
    }

    public String e() {
        return g(d);
    }

    public String f() {
        return g(c);
    }

    public final String g(String... strArr) {
        int i2 = this.b;
        boolean z = false;
        while (!k()) {
            if (this.a.charAt(this.b) == '\\' && t() > 1) {
                this.b += 2;
                z = true;
            } else {
                if (!p(strArr)) {
                    break;
                }
                this.b++;
            }
        }
        String substring = this.a.substring(i2, this.b);
        return z ? u(substring) : substring;
    }

    public String h(String str) {
        int indexOf = this.a.indexOf(str, this.b);
        if (indexOf != -1) {
            String substring = this.a.substring(this.b, indexOf);
            this.b += substring.length();
            return substring;
        }
        return s();
    }

    public String i(String... strArr) {
        int i2 = this.b;
        while (!k() && !o(strArr)) {
            this.b++;
        }
        return this.a.substring(i2, this.b);
    }

    public boolean j() {
        boolean z = false;
        while (q()) {
            this.b++;
            z = true;
        }
        return z;
    }

    public boolean k() {
        return t() == 0;
    }

    public boolean l(String str) {
        if (!m(str)) {
            return false;
        }
        this.b += str.length();
        return true;
    }

    public boolean m(String str) {
        return this.a.regionMatches(true, this.b, str, 0, str.length());
    }

    public boolean n(char... cArr) {
        if (k()) {
            return false;
        }
        for (char c2 : cArr) {
            if (this.a.charAt(this.b) == c2) {
                return true;
            }
        }
        return false;
    }

    public boolean o(String... strArr) {
        for (String str : strArr) {
            if (m(str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean p(String... strArr) {
        return r() || o(strArr);
    }

    public boolean q() {
        return !k() && q.b.c.c.i(this.a.charAt(this.b));
    }

    public boolean r() {
        return !k() && Character.isLetterOrDigit(this.a.charAt(this.b));
    }

    public String s() {
        String substring = this.a.substring(this.b);
        this.b = this.a.length();
        return substring;
    }

    public final int t() {
        return this.a.length() - this.b;
    }

    public String toString() {
        return this.a.substring(this.b);
    }
}
