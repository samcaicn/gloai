package q.b.e;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import javax.annotation.Nullable;
import jxl.biff.BaseCompoundFile;
import org.jsoup.UncheckedIOException;

/* compiled from: CharacterReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class a {
    public char[] a;
    public Reader b;
    public int c;
    public int d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f541f;

    /* renamed from: g, reason: collision with root package name */
    public int f542g;

    /* renamed from: h, reason: collision with root package name */
    public String[] f543h;

    /* renamed from: i, reason: collision with root package name */
    @Nullable
    public ArrayList<Integer> f544i;

    /* renamed from: j, reason: collision with root package name */
    public int f545j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f546k;

    /* renamed from: l, reason: collision with root package name */
    @Nullable
    public String f547l;

    /* renamed from: m, reason: collision with root package name */
    public int f548m;

    public a(Reader reader, int i2) {
        this.f542g = -1;
        this.f543h = new String[BaseCompoundFile.BIG_BLOCK_SIZE];
        this.f544i = null;
        this.f545j = 1;
        q.b.b.e.k(reader);
        q.b.b.e.d(reader.markSupported());
        this.b = reader;
        this.a = new char[Math.min(i2, 32768)];
        b();
    }

    public static boolean R(char[] cArr, int i2, int i3, String str) {
        if (i3 != str.length()) {
            return false;
        }
        int i4 = 0;
        while (true) {
            int i5 = i3 - 1;
            if (i3 == 0) {
                return true;
            }
            int i6 = i2 + 1;
            int i7 = i4 + 1;
            if (cArr[i2] != str.charAt(i4)) {
                return false;
            }
            i2 = i6;
            i3 = i5;
            i4 = i7;
        }
    }

    public static String c(char[] cArr, String[] strArr, int i2, int i3) {
        if (i3 > 12) {
            return new String(cArr, i2, i3);
        }
        if (i3 < 1) {
            return "";
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            i4 = (i4 * 31) + cArr[i2 + i5];
        }
        int i6 = i4 & 511;
        String str = strArr[i6];
        if (str != null && R(cArr, i2, i3, str)) {
            return str;
        }
        String str2 = new String(cArr, i2, i3);
        strArr[i6] = str2;
        return str2;
    }

    public final int A(int i2) {
        if (!z()) {
            return 0;
        }
        int binarySearch = Collections.binarySearch(this.f544i, Integer.valueOf(i2));
        return binarySearch < -1 ? Math.abs(binarySearch) - 2 : binarySearch;
    }

    public int B() {
        return C(Q());
    }

    public int C(int i2) {
        if (!z()) {
            return 1;
        }
        int A = A(i2);
        if (A == -1) {
            return this.f545j;
        }
        return A + this.f545j + 1;
    }

    public void D() {
        if (this.c - this.e < 1024) {
            this.d = 0;
        }
        b();
        this.f542g = this.e;
    }

    public boolean E(String str) {
        b();
        if (!H(str)) {
            return false;
        }
        this.e += str.length();
        return true;
    }

    public boolean F(String str) {
        if (!M(str)) {
            return false;
        }
        this.e += str.length();
        return true;
    }

    public boolean G(char c) {
        return !x() && this.a[this.e] == c;
    }

    public boolean H(String str) {
        b();
        int length = str.length();
        if (length > this.c - this.e) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != this.a[this.e + i2]) {
                return false;
            }
        }
        return true;
    }

    public boolean I(char... cArr) {
        if (x()) {
            return false;
        }
        b();
        char c = this.a[this.e];
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    public boolean J(char[] cArr) {
        b();
        return !x() && Arrays.binarySearch(cArr, this.a[this.e]) >= 0;
    }

    public boolean K() {
        if (x()) {
            return false;
        }
        char c = this.a[this.e];
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }

    public boolean L() {
        char c;
        return !x() && (c = this.a[this.e]) >= '0' && c <= '9';
    }

    public boolean M(String str) {
        b();
        int length = str.length();
        if (length > this.c - this.e) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            if (Character.toUpperCase(str.charAt(i2)) != Character.toUpperCase(this.a[this.e + i2])) {
                return false;
            }
        }
        return true;
    }

    public boolean N() {
        if (x()) {
            return false;
        }
        char c = this.a[this.e];
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || Character.isLetter(c);
    }

    public int O(char c) {
        b();
        for (int i2 = this.e; i2 < this.c; i2++) {
            if (c == this.a[i2]) {
                return i2 - this.e;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0021, code lost:
    
        r2 = r1 + 1;
        r4 = (r9.length() + r2) - 1;
        r5 = r8.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r1 >= r5) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        if (r4 > r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r5 >= r4) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r9.charAt(r3) != r8.a[r5]) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r5 = r5 + 1;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r5 != r4) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0046, code lost:
    
        return r1 - r8.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0047, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r0 != r8.a[r1]) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (r1 >= r8.c) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
    
        if (r0 == r8.a[r1]) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int P(java.lang.CharSequence r9) {
        /*
            r8 = this;
            r8.b()
            r0 = 0
            char r0 = r9.charAt(r0)
            int r1 = r8.e
        La:
            int r2 = r8.c
            if (r1 >= r2) goto L49
            char[] r2 = r8.a
            char r2 = r2[r1]
            r3 = 1
            if (r0 == r2) goto L21
        L15:
            int r1 = r1 + r3
            int r2 = r8.c
            if (r1 >= r2) goto L21
            char[] r2 = r8.a
            char r2 = r2[r1]
            if (r0 == r2) goto L21
            goto L15
        L21:
            int r2 = r1 + 1
            int r4 = r9.length()
            int r4 = r4 + r2
            int r4 = r4 - r3
            int r5 = r8.c
            if (r1 >= r5) goto L47
            if (r4 > r5) goto L47
            r5 = r2
        L30:
            if (r5 >= r4) goto L41
            char r6 = r9.charAt(r3)
            char[] r7 = r8.a
            char r7 = r7[r5]
            if (r6 != r7) goto L41
            int r5 = r5 + 1
            int r3 = r3 + 1
            goto L30
        L41:
            if (r5 != r4) goto L47
            int r9 = r8.e
            int r1 = r1 - r9
            return r1
        L47:
            r1 = r2
            goto La
        L49:
            r9 = -1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: q.b.e.a.P(java.lang.CharSequence):int");
    }

    public int Q() {
        return this.f541f + this.e;
    }

    public boolean S() {
        return this.f546k;
    }

    public void T() {
        int i2 = this.f542g;
        if (i2 != -1) {
            this.e = i2;
            X();
            return;
        }
        throw new UncheckedIOException(new IOException("Mark invalid"));
    }

    public final void U() {
        if (z()) {
            if (this.f544i.size() > 0) {
                int A = A(this.f541f);
                if (A == -1) {
                    A = 0;
                }
                int intValue = this.f544i.get(A).intValue();
                this.f545j += A;
                this.f544i.clear();
                this.f544i.add(Integer.valueOf(intValue));
            }
            for (int i2 = this.e; i2 < this.c; i2++) {
                if (this.a[i2] == '\n') {
                    this.f544i.add(Integer.valueOf(this.f541f + 1 + i2));
                }
            }
        }
    }

    public void V(boolean z) {
        if (z && this.f544i == null) {
            this.f544i = new ArrayList<>(409);
            U();
        } else {
            if (z) {
                return;
            }
            this.f544i = null;
        }
    }

    public void W() {
        int i2 = this.e;
        if (i2 >= 1) {
            this.e = i2 - 1;
            return;
        }
        throw new UncheckedIOException(new IOException("WTF: No buffer left to unconsume."));
    }

    public void X() {
        this.f542g = -1;
    }

    public void a() {
        this.e++;
    }

    public final void b() {
        int i2;
        int i3;
        boolean z;
        if (this.f546k || (i2 = this.e) < this.d) {
            return;
        }
        int i4 = this.f542g;
        if (i4 != -1) {
            i3 = i2 - i4;
            i2 = i4;
        } else {
            i3 = 0;
        }
        try {
            long j2 = i2;
            long skip = this.b.skip(j2);
            this.b.mark(32768);
            int i5 = 0;
            while (true) {
                z = true;
                if (i5 > 1024) {
                    break;
                }
                Reader reader = this.b;
                char[] cArr = this.a;
                int read = reader.read(cArr, i5, cArr.length - i5);
                if (read == -1) {
                    this.f546k = true;
                }
                if (read <= 0) {
                    break;
                } else {
                    i5 += read;
                }
            }
            this.b.reset();
            if (i5 > 0) {
                if (skip != j2) {
                    z = false;
                }
                q.b.b.e.d(z);
                this.c = i5;
                this.f541f += i2;
                this.e = i3;
                if (this.f542g != -1) {
                    this.f542g = 0;
                }
                this.d = Math.min(i5, 24576);
            }
            U();
            this.f547l = null;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public void d() {
        Reader reader = this.b;
        if (reader == null) {
            return;
        }
        try {
            reader.close();
        } catch (IOException unused) {
        } catch (Throwable th) {
            this.b = null;
            this.a = null;
            this.f543h = null;
            throw th;
        }
        this.b = null;
        this.a = null;
        this.f543h = null;
    }

    public int e() {
        return f(Q());
    }

    public int f(int i2) {
        int A;
        if (z() && (A = A(i2)) != -1) {
            return (i2 - this.f544i.get(A).intValue()) + 1;
        }
        return i2 + 1;
    }

    public char g() {
        b();
        char c = y() ? (char) 65535 : this.a[this.e];
        this.e++;
        return c;
    }

    public String h(boolean z) {
        int i2 = this.e;
        int i3 = this.c;
        char[] cArr = this.a;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            if (c == 0) {
                break;
            }
            if (c != '\"') {
                if (c == '&') {
                    break;
                }
                if (c != '\'') {
                    continue;
                    i4++;
                } else if (z) {
                    break;
                }
            }
            if (!z) {
                break;
            }
            i4++;
        }
        this.e = i4;
        return i4 > i2 ? c(this.a, this.f543h, i2, i4 - i2) : "";
    }

    public String i() {
        int i2 = this.e;
        int i3 = this.c;
        char[] cArr = this.a;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            if (c == 0 || c == '&' || c == '<') {
                break;
            }
            i4++;
        }
        this.e = i4;
        return i4 > i2 ? c(this.a, this.f543h, i2, i4 - i2) : "";
    }

    public String j() {
        int i2;
        char c;
        b();
        int i3 = this.e;
        while (true) {
            i2 = this.e;
            if (i2 >= this.c || (c = this.a[i2]) < '0' || c > '9') {
                break;
            }
            this.e = i2 + 1;
        }
        return c(this.a, this.f543h, i3, i2 - i3);
    }

    public String k() {
        int i2;
        char c;
        b();
        int i3 = this.e;
        while (true) {
            i2 = this.e;
            if (i2 >= this.c || (((c = this.a[i2]) < '0' || c > '9') && ((c < 'A' || c > 'F') && (c < 'a' || c > 'f')))) {
                break;
            }
            this.e = i2 + 1;
        }
        return c(this.a, this.f543h, i3, i2 - i3);
    }

    public String l() {
        char c;
        b();
        int i2 = this.e;
        while (true) {
            int i3 = this.e;
            if (i3 >= this.c || (((c = this.a[i3]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.e++;
        }
        return c(this.a, this.f543h, i2, this.e - i2);
    }

    public String m() {
        char c;
        b();
        int i2 = this.e;
        while (true) {
            int i3 = this.e;
            if (i3 >= this.c || (((c = this.a[i3]) < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !Character.isLetter(c)))) {
                break;
            }
            this.e++;
        }
        while (!y()) {
            char[] cArr = this.a;
            int i4 = this.e;
            char c2 = cArr[i4];
            if (c2 < '0' || c2 > '9') {
                break;
            }
            this.e = i4 + 1;
        }
        return c(this.a, this.f543h, i2, this.e - i2);
    }

    public String n() {
        int i2 = this.e;
        int i3 = this.c;
        char[] cArr = this.a;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            if (c == 0 || c == '<') {
                break;
            }
            i4++;
        }
        this.e = i4;
        return i4 > i2 ? c(this.a, this.f543h, i2, i4 - i2) : "";
    }

    public String o() {
        b();
        int i2 = this.e;
        int i3 = this.c;
        char[] cArr = this.a;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ' || c == '/' || c == '<' || c == '>') {
                break;
            }
            i4++;
        }
        this.e = i4;
        return i4 > i2 ? c(this.a, this.f543h, i2, i4 - i2) : "";
    }

    public String p(char c) {
        int O = O(c);
        if (O != -1) {
            String c2 = c(this.a, this.f543h, this.e, O);
            this.e += O;
            return c2;
        }
        return t();
    }

    public String q(String str) {
        int P = P(str);
        if (P != -1) {
            String c = c(this.a, this.f543h, this.e, P);
            this.e += P;
            return c;
        }
        if (this.c - this.e < str.length()) {
            return t();
        }
        int length = (this.c - str.length()) + 1;
        char[] cArr = this.a;
        String[] strArr = this.f543h;
        int i2 = this.e;
        String c2 = c(cArr, strArr, i2, length - i2);
        this.e = length;
        return c2;
    }

    public String r(char... cArr) {
        b();
        int i2 = this.e;
        int i3 = this.c;
        char[] cArr2 = this.a;
        int i4 = i2;
        loop0: while (i4 < i3) {
            for (char c : cArr) {
                if (cArr2[i4] == c) {
                    break loop0;
                }
            }
            i4++;
        }
        this.e = i4;
        return i4 > i2 ? c(this.a, this.f543h, i2, i4 - i2) : "";
    }

    public String s(char... cArr) {
        b();
        int i2 = this.e;
        int i3 = this.c;
        char[] cArr2 = this.a;
        int i4 = i2;
        while (i4 < i3 && Arrays.binarySearch(cArr, cArr2[i4]) < 0) {
            i4++;
        }
        this.e = i4;
        return i4 > i2 ? c(this.a, this.f543h, i2, i4 - i2) : "";
    }

    public String t() {
        b();
        char[] cArr = this.a;
        String[] strArr = this.f543h;
        int i2 = this.e;
        String c = c(cArr, strArr, i2, this.c - i2);
        this.e = this.c;
        return c;
    }

    public String toString() {
        if (this.c - this.e < 0) {
            return "";
        }
        char[] cArr = this.a;
        int i2 = this.e;
        return new String(cArr, i2, this.c - i2);
    }

    public boolean u(String str) {
        if (str.equals(this.f547l)) {
            int i2 = this.f548m;
            if (i2 == -1) {
                return false;
            }
            if (i2 >= this.e) {
                return true;
            }
        }
        this.f547l = str;
        Locale locale = Locale.ENGLISH;
        int P = P(str.toLowerCase(locale));
        if (P > -1) {
            this.f548m = this.e + P;
            return true;
        }
        int P2 = P(str.toUpperCase(locale));
        boolean z = P2 > -1;
        this.f548m = z ? this.e + P2 : -1;
        return z;
    }

    public char v() {
        b();
        if (y()) {
            return (char) 65535;
        }
        return this.a[this.e];
    }

    public String w() {
        return B() + ":" + e();
    }

    public boolean x() {
        b();
        return this.e >= this.c;
    }

    public final boolean y() {
        return this.e >= this.c;
    }

    public boolean z() {
        return this.f544i != null;
    }

    public a(Reader reader) {
        this(reader, 32768);
    }

    public a(String str) {
        this(new StringReader(str), str.length());
    }
}
