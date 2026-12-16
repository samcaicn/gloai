package o;

import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import io.netty.util.internal.StringUtil;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: HttpUrl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class z {

    /* renamed from: j, reason: collision with root package name */
    public static final char[] f448j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final List<String> f449f;

    /* renamed from: g, reason: collision with root package name */
    @Nullable
    public final List<String> f450g;

    /* renamed from: h, reason: collision with root package name */
    @Nullable
    public final String f451h;

    /* renamed from: i, reason: collision with root package name */
    public final String f452i;

    /* compiled from: HttpUrl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a {

        @Nullable
        public String a;

        @Nullable
        public String d;

        /* renamed from: f, reason: collision with root package name */
        public final List<String> f453f;

        /* renamed from: g, reason: collision with root package name */
        @Nullable
        public List<String> f454g;

        /* renamed from: h, reason: collision with root package name */
        @Nullable
        public String f455h;
        public String b = "";
        public String c = "";
        public int e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f453f = arrayList;
            arrayList.add("");
        }

        @Nullable
        public static String d(String str, int i2, int i3) {
            return o.l0.e.c(z.t(str, i2, i3, false));
        }

        public static int k(String str, int i2, int i3) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(z.a(str, i2, i3, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }

        public static int o(String str, int i2, int i3) {
            while (i2 < i3) {
                char charAt = str.charAt(i2);
                if (charAt == ':') {
                    return i2;
                }
                if (charAt != '[') {
                    i2++;
                }
                do {
                    i2++;
                    if (i2 < i3) {
                    }
                    i2++;
                } while (str.charAt(i2) != ']');
                i2++;
            }
            return i3;
        }

        public static int t(String str, int i2, int i3) {
            if (i3 - i2 < 2) {
                return -1;
            }
            char charAt = str.charAt(i2);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i2++;
                    if (i2 >= i3) {
                        break;
                    }
                    char charAt2 = str.charAt(i2);
                    if (charAt2 < 'a' || charAt2 > 'z') {
                        if (charAt2 < 'A' || charAt2 > 'Z') {
                            if (charAt2 < '0' || charAt2 > '9') {
                                if (charAt2 != '+' && charAt2 != '-' && charAt2 != '.') {
                                    if (charAt2 == ':') {
                                        return i2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public static int u(String str, int i2, int i3) {
            int i4 = 0;
            while (i2 < i3) {
                char charAt = str.charAt(i2);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i4++;
                i2++;
            }
            return i4;
        }

        public a a(String str, @Nullable String str2) {
            Objects.requireNonNull(str, "encodedName == null");
            if (this.f454g == null) {
                this.f454g = new ArrayList();
            }
            this.f454g.add(z.b(str, " \"'<>#&=", true, false, true, true));
            this.f454g.add(str2 != null ? z.b(str2, " \"'<>#&=", true, false, true, true) : null);
            return this;
        }

        public a b(String str, @Nullable String str2) {
            Objects.requireNonNull(str, "name == null");
            if (this.f454g == null) {
                this.f454g = new ArrayList();
            }
            this.f454g.add(z.b(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
            this.f454g.add(str2 != null ? z.b(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true) : null);
            return this;
        }

        public z c() {
            if (this.a != null) {
                if (this.d != null) {
                    return new z(this);
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        public int e() {
            int i2 = this.e;
            return i2 != -1 ? i2 : z.e(this.a);
        }

        public a f(@Nullable String str) {
            this.f454g = str != null ? z.A(z.b(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public a g(String str) {
            Objects.requireNonNull(str, "host == null");
            String d = d(str, 0, str.length());
            if (d != null) {
                this.d = d;
                return this;
            }
            throw new IllegalArgumentException("unexpected host: " + str);
        }

        public final boolean h(String str) {
            return str.equals(DefaultDnsRecordDecoder.ROOT) || str.equalsIgnoreCase("%2e");
        }

        public final boolean i(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        public a j(@Nullable z zVar, String str) {
            int n2;
            int i2;
            int F = o.l0.e.F(str, 0, str.length());
            int G = o.l0.e.G(str, F, str.length());
            int t2 = t(str, F, G);
            if (t2 != -1) {
                if (str.regionMatches(true, F, "https:", 0, 6)) {
                    this.a = "https";
                    F += 6;
                } else if (str.regionMatches(true, F, "http:", 0, 5)) {
                    this.a = "http";
                    F += 5;
                } else {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str.substring(0, t2) + "'");
                }
            } else if (zVar != null) {
                this.a = zVar.a;
            } else {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            int u = u(str, F, G);
            char c = '?';
            char c2 = '#';
            if (u < 2 && zVar != null && zVar.a.equals(this.a)) {
                this.b = zVar.k();
                this.c = zVar.g();
                this.d = zVar.d;
                this.e = zVar.e;
                this.f453f.clear();
                this.f453f.addAll(zVar.i());
                if (F == G || str.charAt(F) == '#') {
                    f(zVar.j());
                }
            } else {
                int i3 = F + u;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    n2 = o.l0.e.n(str, i3, G, "@/\\?#");
                    char charAt = n2 != G ? str.charAt(n2) : (char) 65535;
                    if (charAt == 65535 || charAt == c2 || charAt == '/' || charAt == '\\' || charAt == c) {
                        break;
                    }
                    if (charAt == '@') {
                        if (!z) {
                            int m2 = o.l0.e.m(str, i3, n2, ':');
                            i2 = n2;
                            String a = z.a(str, i3, m2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                a = this.b + "%40" + a;
                            }
                            this.b = a;
                            if (m2 != i2) {
                                this.c = z.a(str, m2 + 1, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i2 = n2;
                            this.c += "%40" + z.a(str, i3, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i3 = i2 + 1;
                    }
                    c = '?';
                    c2 = '#';
                }
                int o2 = o(str, i3, n2);
                int i4 = o2 + 1;
                if (i4 < n2) {
                    this.d = d(str, i3, o2);
                    int k2 = k(str, i4, n2);
                    this.e = k2;
                    if (k2 == -1) {
                        throw new IllegalArgumentException("Invalid URL port: \"" + str.substring(i4, n2) + StringUtil.DOUBLE_QUOTE);
                    }
                } else {
                    this.d = d(str, i3, o2);
                    this.e = z.e(this.a);
                }
                if (this.d == null) {
                    throw new IllegalArgumentException("Invalid URL host: \"" + str.substring(i3, o2) + StringUtil.DOUBLE_QUOTE);
                }
                F = n2;
            }
            int n3 = o.l0.e.n(str, F, G, "?#");
            r(str, F, n3);
            if (n3 < G && str.charAt(n3) == '?') {
                int m3 = o.l0.e.m(str, n3, G, '#');
                this.f454g = z.A(z.a(str, n3 + 1, m3, " \"'<>#", true, false, true, true, null));
                n3 = m3;
            }
            if (n3 < G && str.charAt(n3) == '#') {
                this.f455h = z.a(str, 1 + n3, G, "", true, false, false, false, null);
            }
            return this;
        }

        public a l(String str) {
            Objects.requireNonNull(str, "password == null");
            this.c = z.b(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        public final void m() {
            if (this.f453f.remove(r0.size() - 1).isEmpty() && !this.f453f.isEmpty()) {
                this.f453f.set(r0.size() - 1, "");
            } else {
                this.f453f.add("");
            }
        }

        public a n(int i2) {
            if (i2 > 0 && i2 <= 65535) {
                this.e = i2;
                return this;
            }
            throw new IllegalArgumentException("unexpected port: " + i2);
        }

        public final void p(String str, int i2, int i3, boolean z, boolean z2) {
            String a = z.a(str, i2, i3, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (h(a)) {
                return;
            }
            if (i(a)) {
                m();
                return;
            }
            if (this.f453f.get(r11.size() - 1).isEmpty()) {
                this.f453f.set(r11.size() - 1, a);
            } else {
                this.f453f.add(a);
            }
            if (z) {
                this.f453f.add("");
            }
        }

        public a q() {
            int size = this.f453f.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.f453f.set(i2, z.b(this.f453f.get(i2), "[]", true, true, false, true));
            }
            List<String> list = this.f454g;
            if (list != null) {
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    String str = this.f454g.get(i3);
                    if (str != null) {
                        this.f454g.set(i3, z.b(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.f455h;
            if (str2 != null) {
                this.f455h = z.b(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        public final void r(String str, int i2, int i3) {
            if (i2 == i3) {
                return;
            }
            char charAt = str.charAt(i2);
            if (charAt != '/' && charAt != '\\') {
                List<String> list = this.f453f;
                list.set(list.size() - 1, "");
            } else {
                this.f453f.clear();
                this.f453f.add("");
                i2++;
            }
            while (true) {
                int i4 = i2;
                if (i4 >= i3) {
                    return;
                }
                i2 = o.l0.e.n(str, i4, i3, "/\\");
                boolean z = i2 < i3;
                p(str, i4, i2, z, true);
                if (z) {
                    i2++;
                }
            }
        }

        public a s(String str) {
            Objects.requireNonNull(str, "scheme == null");
            if (str.equalsIgnoreCase("http")) {
                this.a = "http";
            } else if (str.equalsIgnoreCase("https")) {
                this.a = "https";
            } else {
                throw new IllegalArgumentException("unexpected scheme: " + str);
            }
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            String str = this.a;
            if (str != null) {
                sb.append(str);
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (!this.b.isEmpty() || !this.c.isEmpty()) {
                sb.append(this.b);
                if (!this.c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.c);
                }
                sb.append('@');
            }
            String str2 = this.d;
            if (str2 != null) {
                if (str2.indexOf(58) != -1) {
                    sb.append('[');
                    sb.append(this.d);
                    sb.append(']');
                } else {
                    sb.append(this.d);
                }
            }
            if (this.e != -1 || this.a != null) {
                int e = e();
                String str3 = this.a;
                if (str3 == null || e != z.e(str3)) {
                    sb.append(':');
                    sb.append(e);
                }
            }
            z.s(sb, this.f453f);
            if (this.f454g != null) {
                sb.append('?');
                z.o(sb, this.f454g);
            }
            if (this.f455h != null) {
                sb.append('#');
                sb.append(this.f455h);
            }
            return sb.toString();
        }

        public a v(String str) {
            Objects.requireNonNull(str, "username == null");
            this.b = z.b(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }
    }

    public z(a aVar) {
        this.a = aVar.a;
        this.b = u(aVar.b, false);
        this.c = u(aVar.c, false);
        this.d = aVar.d;
        this.e = aVar.e();
        this.f449f = v(aVar.f453f, false);
        List<String> list = aVar.f454g;
        this.f450g = list != null ? v(list, true) : null;
        String str = aVar.f455h;
        this.f451h = str != null ? u(str, false) : null;
        this.f452i = aVar.toString();
    }

    public static List<String> A(String str) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 <= str.length()) {
            int indexOf = str.indexOf(38, i2);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i2);
            if (indexOf2 != -1 && indexOf2 <= indexOf) {
                arrayList.add(str.substring(i2, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            } else {
                arrayList.add(str.substring(i2, indexOf));
                arrayList.add(null);
            }
            i2 = indexOf + 1;
        }
        return arrayList;
    }

    public static String a(String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
        int i4 = i2;
        while (i4 < i3) {
            int codePointAt = str.codePointAt(i4);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || x(str, i4, i3)))) && (codePointAt != 43 || !z3))) {
                    i4 += Character.charCount(codePointAt);
                }
            }
            p.c cVar = new p.c();
            cVar.w0(str, i2, i4);
            d(cVar, str, i4, i3, str2, z, z2, z3, z4, charset);
            return cVar.b0();
        }
        return str.substring(i2, i3);
    }

    public static String b(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }

    public static String c(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    public static void d(p.c cVar, String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
        p.c cVar2 = null;
        while (i2 < i3) {
            int codePointAt = str.codePointAt(i2);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt == 43 && z3) {
                    cVar.v0(z ? "+" : "%2B");
                } else if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || !z4) && str2.indexOf(codePointAt) == -1 && (codePointAt != 37 || (z && (!z2 || x(str, i2, i3)))))) {
                    cVar.x0(codePointAt);
                } else {
                    if (cVar2 == null) {
                        cVar2 = new p.c();
                    }
                    if (charset != null && !charset.equals(StandardCharsets.UTF_8)) {
                        cVar2.t0(str, i2, Character.charCount(codePointAt) + i2, charset);
                    } else {
                        cVar2.x0(codePointAt);
                    }
                    while (!cVar2.m()) {
                        int readByte = cVar2.readByte() & 255;
                        cVar.l0(37);
                        char[] cArr = f448j;
                        cVar.l0(cArr[(readByte >> 4) & 15]);
                        cVar.l0(cArr[readByte & 15]);
                    }
                }
            }
            i2 += Character.charCount(codePointAt);
        }
    }

    public static int e(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static z l(String str) {
        a aVar = new a();
        aVar.j(null, str);
        return aVar.c();
    }

    public static void o(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2 += 2) {
            String str = list.get(i2);
            String str2 = list.get(i2 + 1);
            if (i2 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public static void s(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append(list.get(i2));
        }
    }

    public static String t(String str, int i2, int i3, boolean z) {
        for (int i4 = i2; i4 < i3; i4++) {
            char charAt = str.charAt(i4);
            if (charAt == '%' || (charAt == '+' && z)) {
                p.c cVar = new p.c();
                cVar.w0(str, i2, i4);
                w(cVar, str, i4, i3, z);
                return cVar.b0();
            }
        }
        return str.substring(i2, i3);
    }

    public static String u(String str, boolean z) {
        return t(str, 0, str.length(), z);
    }

    public static void w(p.c cVar, String str, int i2, int i3, boolean z) {
        int i4;
        while (i2 < i3) {
            int codePointAt = str.codePointAt(i2);
            if (codePointAt == 37 && (i4 = i2 + 2) < i3) {
                int j2 = o.l0.e.j(str.charAt(i2 + 1));
                int j3 = o.l0.e.j(str.charAt(i4));
                if (j2 != -1 && j3 != -1) {
                    cVar.l0((j2 << 4) + j3);
                    i2 = i4;
                }
                cVar.x0(codePointAt);
            } else {
                if (codePointAt == 43 && z) {
                    cVar.l0(32);
                }
                cVar.x0(codePointAt);
            }
            i2 += Character.charCount(codePointAt);
        }
    }

    public static boolean x(String str, int i2, int i3) {
        int i4 = i2 + 2;
        return i4 < i3 && str.charAt(i2) == '%' && o.l0.e.j(str.charAt(i2 + 1)) != -1 && o.l0.e.j(str.charAt(i4)) != -1;
    }

    public String B() {
        a q2 = q("/...");
        q2.v("");
        q2.l("");
        return q2.c().toString();
    }

    @Nullable
    public z C(String str) {
        a q2 = q(str);
        if (q2 != null) {
            return q2.c();
        }
        return null;
    }

    public String D() {
        return this.a;
    }

    public URI E() {
        a p2 = p();
        p2.q();
        String aVar = p2.toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e) {
            try {
                return URI.create(aVar.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e);
            }
        }
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof z) && ((z) obj).f452i.equals(this.f452i);
    }

    @Nullable
    public String f() {
        if (this.f451h == null) {
            return null;
        }
        return this.f452i.substring(this.f452i.indexOf(35) + 1);
    }

    public String g() {
        if (this.c.isEmpty()) {
            return "";
        }
        return this.f452i.substring(this.f452i.indexOf(58, this.a.length() + 3) + 1, this.f452i.indexOf(64));
    }

    public String h() {
        int indexOf = this.f452i.indexOf(47, this.a.length() + 3);
        String str = this.f452i;
        return this.f452i.substring(indexOf, o.l0.e.n(str, indexOf, str.length(), "?#"));
    }

    public int hashCode() {
        return this.f452i.hashCode();
    }

    public List<String> i() {
        int indexOf = this.f452i.indexOf(47, this.a.length() + 3);
        String str = this.f452i;
        int n2 = o.l0.e.n(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < n2) {
            int i2 = indexOf + 1;
            int m2 = o.l0.e.m(this.f452i, i2, n2, '/');
            arrayList.add(this.f452i.substring(i2, m2));
            indexOf = m2;
        }
        return arrayList;
    }

    @Nullable
    public String j() {
        if (this.f450g == null) {
            return null;
        }
        int indexOf = this.f452i.indexOf(63) + 1;
        String str = this.f452i;
        return this.f452i.substring(indexOf, o.l0.e.m(str, indexOf, str.length(), '#'));
    }

    public String k() {
        if (this.b.isEmpty()) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.f452i;
        return this.f452i.substring(length, o.l0.e.n(str, length, str.length(), ":@"));
    }

    public String m() {
        return this.d;
    }

    public boolean n() {
        return this.a.equals("https");
    }

    public a p() {
        a aVar = new a();
        aVar.a = this.a;
        aVar.b = k();
        aVar.c = g();
        aVar.d = this.d;
        aVar.e = this.e != e(this.a) ? this.e : -1;
        aVar.f453f.clear();
        aVar.f453f.addAll(i());
        aVar.f(j());
        aVar.f455h = f();
        return aVar;
    }

    @Nullable
    public a q(String str) {
        try {
            a aVar = new a();
            aVar.j(this, str);
            return aVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public List<String> r() {
        return this.f449f;
    }

    public String toString() {
        return this.f452i;
    }

    public final List<String> v(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            String str = list.get(i2);
            arrayList.add(str != null ? u(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int y() {
        return this.e;
    }

    @Nullable
    public String z() {
        if (this.f450g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        o(sb, this.f450g);
        return sb.toString();
    }
}
