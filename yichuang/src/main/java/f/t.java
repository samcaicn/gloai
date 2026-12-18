package f;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: HttpUrl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    private static final char[] f1584d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    final String a;
    final String b;
    final int c;

    /* renamed from: e, reason: collision with root package name */
    private final String f1585e;

    /* renamed from: f, reason: collision with root package name */
    private final String f1586f;

    /* renamed from: g, reason: collision with root package name */
    private final List<String> f1587g;

    @Nullable
    private final List<String> h;

    @Nullable
    private final String i;
    private final String j;

    t(a aVar) {
        this.a = aVar.a;
        this.f1585e = a(aVar.b, false);
        this.f1586f = a(aVar.c, false);
        this.b = aVar.f1588d;
        this.c = aVar.a();
        this.f1587g = a(aVar.f1590f, false);
        this.h = aVar.f1591g != null ? a(aVar.f1591g, true) : null;
        this.i = aVar.h != null ? a(aVar.h, false) : null;
        this.j = aVar.toString();
    }

    public URI a() {
        String aVar = m().b().toString();
        try {
            return new URI(aVar);
        } catch (URISyntaxException e2) {
            try {
                return URI.create(aVar.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e2);
            }
        }
    }

    public String b() {
        return this.a;
    }

    public boolean c() {
        return this.a.equals("https");
    }

    public String d() {
        if (this.f1585e.isEmpty()) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.j;
        return this.j.substring(length, f.a_.c_.a(str, length, str.length(), ":@"));
    }

    public String e() {
        if (this.f1586f.isEmpty()) {
            return "";
        }
        return this.j.substring(this.j.indexOf(58, this.a.length() + 3) + 1, this.j.indexOf(64));
    }

    public String f() {
        return this.b;
    }

    public int g() {
        return this.c;
    }

    public static int a(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public String h() {
        int indexOf = this.j.indexOf(47, this.a.length() + 3);
        String str = this.j;
        return this.j.substring(indexOf, f.a_.c_.a(str, indexOf, str.length(), "?#"));
    }

    static void a(StringBuilder sb, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append((String) ZeusTransformUtils.preCheckCast(list2.get(i), String.class, "com.byted.broadcast.lite"));
        }
    }

    public List<String> i() {
        int indexOf = this.j.indexOf(47, this.a.length() + 3);
        String str = this.j;
        int a2 = f.a_.c_.a(str, indexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (indexOf < a2) {
            int i = indexOf + 1;
            int a3 = f.a_.c_.a(this.j, i, a2, '/');
            arrayList.add(this.j.substring(i, a3));
            indexOf = a3;
        }
        return arrayList;
    }

    @Nullable
    public String j() {
        if (this.h == null) {
            return null;
        }
        int indexOf = this.j.indexOf(63) + 1;
        String str = this.j;
        return this.j.substring(indexOf, f.a_.c_.a(str, indexOf, str.length(), '#'));
    }

    static void b(StringBuilder sb, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int size = list2.size();
        for (int i = 0; i < size; i += 2) {
            String str = (String) ZeusTransformUtils.preCheckCast(list2.get(i), String.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(list2.get(i + 1), String.class, "com.byted.broadcast.lite");
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    static List<String> b(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int indexOf = str.indexOf(38, i);
            if (indexOf == -1) {
                indexOf = str.length();
            }
            int indexOf2 = str.indexOf(61, i);
            if (indexOf2 == -1 || indexOf2 > indexOf) {
                arrayList.add(str.substring(i, indexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, indexOf2));
                arrayList.add(str.substring(indexOf2 + 1, indexOf));
            }
            i = indexOf + 1;
        }
        return arrayList;
    }

    @Nullable
    public String query() {
        if (this.h == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        b(sb, this.h);
        return sb.toString();
    }

    @Nullable
    public String k() {
        if (this.i == null) {
            return null;
        }
        return this.j.substring(this.j.indexOf(35) + 1);
    }

    public String l() {
        return d("/...").b("").c("").c().toString();
    }

    @Nullable
    public t c(String str) {
        a d2 = d(str);
        if (d2 != null) {
            return d2.c();
        }
        return null;
    }

    public a m() {
        a aVar = new a();
        aVar.a = this.a;
        aVar.b = d();
        aVar.c = e();
        aVar.f1588d = this.b;
        aVar.f1589e = this.c != a(this.a) ? this.c : -1;
        aVar.f1590f.clear();
        aVar.f1590f.addAll(i());
        aVar.e(j());
        aVar.h = k();
        return aVar;
    }

    @Nullable
    public a d(String str) {
        a aVar = new a();
        if (aVar.a(this, str) == a.EnumC0072a.SUCCESS) {
            return aVar;
        }
        return null;
    }

    @Nullable
    public static t e(String str) {
        a aVar = new a();
        if (aVar.a((t) null, str) == a.EnumC0072a.SUCCESS) {
            return aVar.c();
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        return ZeusTransformUtils.instanceOf(obj, t.class) && ((t) ZeusTransformUtils.preCheckCast(obj, t.class, "com.byted.broadcast.lite")).j.equals(this.j);
    }

    public int hashCode() {
        return this.j.hashCode();
    }

    public String toString() {
        return this.j;
    }

    /* compiled from: HttpUrl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {

        @Nullable
        String a;

        /* renamed from: d, reason: collision with root package name */
        @Nullable
        String f1588d;

        /* renamed from: f, reason: collision with root package name */
        final List<String> f1590f;

        /* renamed from: g, reason: collision with root package name */
        @Nullable
        List<String> f1591g;

        @Nullable
        String h;
        String b = "";
        String c = "";

        /* renamed from: e, reason: collision with root package name */
        int f1589e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f1590f = arrayList;
            arrayList.add("");
        }

        public a a(String str) {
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

        public a b(String str) {
            Objects.requireNonNull(str, "username == null");
            this.b = t.a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        public a c(String str) {
            Objects.requireNonNull(str, "password == null");
            this.c = t.a(str, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        public a d(String str) {
            Objects.requireNonNull(str, "host == null");
            String e2 = e(str, 0, str.length());
            if (e2 == null) {
                throw new IllegalArgumentException("unexpected host: " + str);
            }
            this.f1588d = e2;
            return this;
        }

        public a a(int i) {
            if (i <= 0 || i > 65535) {
                throw new IllegalArgumentException("unexpected port: " + i);
            }
            this.f1589e = i;
            return this;
        }

        int a() {
            int i = this.f1589e;
            return i != -1 ? i : t.a(this.a);
        }

        public a query(@Nullable String str) {
            this.f1591g = str != null ? t.b(t.a(str, " \"'<>#", false, false, true, true)) : null;
            return this;
        }

        public a e(@Nullable String str) {
            this.f1591g = str != null ? t.b(t.a(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public a a(String str, @Nullable String str2) {
            Objects.requireNonNull(str, "name == null");
            if (this.f1591g == null) {
                this.f1591g = new ArrayList();
            }
            this.f1591g.add(t.a(str, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true));
            this.f1591g.add(str2 != null ? t.a(str2, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, true) : null);
            return this;
        }

        a b() {
            int size = this.f1590f.size();
            for (int i = 0; i < size; i++) {
                this.f1590f.set(i, t.a((String) ZeusTransformUtils.preCheckCast(this.f1590f.get(i), String.class, "com.byted.broadcast.lite"), "[]", true, true, false, true));
            }
            List<String> list = this.f1591g;
            if (list != null) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = (String) ZeusTransformUtils.preCheckCast(this.f1591g.get(i2), String.class, "com.byted.broadcast.lite");
                    if (str != null) {
                        this.f1591g.set(i2, t.a(str, "\\^`{|}", true, true, true, true));
                    }
                }
            }
            String str2 = this.h;
            if (str2 != null) {
                this.h = t.a(str2, " \"#<>\\^`{|}", true, true, false, false);
            }
            return this;
        }

        public t c() {
            if (this.a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.f1588d == null) {
                throw new IllegalStateException("host == null");
            }
            return new t(this);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("://");
            if (!this.b.isEmpty() || !this.c.isEmpty()) {
                sb.append(this.b);
                if (!this.c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.c);
                }
                sb.append('@');
            }
            if (this.f1588d.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.f1588d);
                sb.append(']');
            } else {
                sb.append(this.f1588d);
            }
            int a = a();
            if (a != t.a(this.a)) {
                sb.append(':');
                sb.append(a);
            }
            t.a(sb, this.f1590f);
            if (this.f1591g != null) {
                sb.append('?');
                t.b(sb, this.f1591g);
            }
            if (this.h != null) {
                sb.append('#');
                sb.append(this.h);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HttpUrl.java */
        /* renamed from: f.t$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        public enum EnumC0072a {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST;

            public static EnumC0072a valueOf(String str) {
                return (EnumC0072a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0072a.class, str), EnumC0072a.class, "com.byted.broadcast.lite");
            }
        }

        EnumC0072a a(@Nullable t tVar, String str) {
            int a;
            int i;
            int a2 = f.a_.c_.a(str, 0, str.length());
            int b = f.a_.c_.b(str, a2, str.length());
            if (b(str, a2, b) != -1) {
                if (str.regionMatches(true, a2, "https:", 0, 6)) {
                    this.a = "https";
                    a2 += 6;
                } else if (str.regionMatches(true, a2, "http:", 0, 5)) {
                    this.a = "http";
                    a2 += 5;
                } else {
                    return EnumC0072a.UNSUPPORTED_SCHEME;
                }
            } else if (tVar != null) {
                this.a = tVar.a;
            } else {
                return EnumC0072a.MISSING_SCHEME;
            }
            int c = c(str, a2, b);
            char c2 = '?';
            char c3 = '#';
            if (c >= 2 || tVar == null || !tVar.a.equals(this.a)) {
                int i2 = a2 + c;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    a = f.a_.c_.a(str, i2, b, "@/\\?#");
                    char charAt = a != b ? str.charAt(a) : (char) 65535;
                    if (charAt == 65535 || charAt == c3 || charAt == '/' || charAt == '\\' || charAt == c2) {
                        break;
                    }
                    if (charAt == '@') {
                        if (!z) {
                            int a3 = f.a_.c_.a(str, i2, a, ':');
                            i = a;
                            String a4 = t.a(str, i2, a3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                a4 = this.b + "%40" + a4;
                            }
                            this.b = a4;
                            if (a3 != i) {
                                this.c = t.a(str, a3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            }
                            z2 = true;
                        } else {
                            i = a;
                            this.c += "%40" + t.a(str, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        }
                        i2 = i + 1;
                    }
                    c2 = '?';
                    c3 = '#';
                }
                int d2 = d(str, i2, a);
                int i3 = d2 + 1;
                if (i3 < a) {
                    this.f1588d = e(str, i2, d2);
                    int f2 = f(str, i3, a);
                    this.f1589e = f2;
                    if (f2 == -1) {
                        return EnumC0072a.INVALID_PORT;
                    }
                } else {
                    this.f1588d = e(str, i2, d2);
                    this.f1589e = t.a(this.a);
                }
                if (this.f1588d == null) {
                    return EnumC0072a.INVALID_HOST;
                }
                a2 = a;
            } else {
                this.b = tVar.d();
                this.c = tVar.e();
                this.f1588d = tVar.b;
                this.f1589e = tVar.c;
                this.f1590f.clear();
                this.f1590f.addAll(tVar.i());
                if (a2 == b || str.charAt(a2) == '#') {
                    e(tVar.j());
                }
            }
            int a5 = f.a_.c_.a(str, a2, b, "?#");
            a(str, a2, a5);
            if (a5 < b && str.charAt(a5) == '?') {
                int a6 = f.a_.c_.a(str, a5, b, '#');
                this.f1591g = t.b(t.a(str, a5 + 1, a6, " \"'<>#", true, false, true, true, null));
                a5 = a6;
            }
            if (a5 < b && str.charAt(a5) == '#') {
                this.h = t.a(str, 1 + a5, b, "", true, false, false, false, null);
            }
            return EnumC0072a.SUCCESS;
        }

        private void a(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char charAt = str.charAt(i);
            if (charAt == '/' || charAt == '\\') {
                this.f1590f.clear();
                this.f1590f.add("");
                i++;
            } else {
                List<String> list = this.f1590f;
                list.set(list.size() - 1, "");
            }
            while (true) {
                int i3 = i;
                if (i3 >= i2) {
                    return;
                }
                i = f.a_.c_.a(str, i3, i2, "/\\");
                boolean z = i < i2;
                a(str, i3, i, z, true);
                if (z) {
                    i++;
                }
            }
        }

        private void a(String str, int i, int i2, boolean z, boolean z2) {
            String a = t.a(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (f(a)) {
                return;
            }
            if (g(a)) {
                d();
                return;
            }
            if (((String) ZeusTransformUtils.preCheckCast(this.f1590f.get(r11.size() - 1), String.class, "com.byted.broadcast.lite")).isEmpty()) {
                this.f1590f.set(r11.size() - 1, a);
            } else {
                this.f1590f.add(a);
            }
            if (z) {
                this.f1590f.add("");
            }
        }

        private boolean f(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean g(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private void d() {
            if (((String) ZeusTransformUtils.preCheckCast(this.f1590f.remove(r0.size() - 1), String.class, "com.byted.broadcast.lite")).isEmpty() && !this.f1590f.isEmpty()) {
                this.f1590f.set(r0.size() - 1, "");
            } else {
                this.f1590f.add("");
            }
        }

        private static int b(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char charAt = str.charAt(i);
            if ((charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char charAt2 = str.charAt(i);
                    if (charAt2 < 'a' || charAt2 > 'z') {
                        if (charAt2 < 'A' || charAt2 > 'Z') {
                            if (charAt2 < '0' || charAt2 > '9') {
                                if (charAt2 != '+' && charAt2 != '-' && charAt2 != '.') {
                                    if (charAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        private static int c(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt != '\\' && charAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        private static int d(String str, int i, int i2) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt == ':') {
                    return i;
                }
                if (charAt != '[') {
                    i++;
                }
                do {
                    i++;
                    if (i < i2) {
                    }
                    i++;
                } while (str.charAt(i) != ']');
                i++;
            }
            return i2;
        }

        private static String e(String str, int i, int i2) {
            return f.a_.c_.a(t.a(str, i, i2, false));
        }

        private static int f(String str, int i, int i2) {
            int parseInt;
            try {
                parseInt = Integer.parseInt(t.a(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (parseInt <= 0 || parseInt > 65535) {
                return -1;
            }
            return parseInt;
        }
    }

    static String a(String str, boolean z) {
        return a(str, 0, str.length(), z);
    }

    private List<String> a(List<String> list, boolean z) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int size = list2.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = (String) ZeusTransformUtils.preCheckCast(list2.get(i), String.class, "com.byted.broadcast.lite");
            arrayList.add(str != null ? a(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static String a(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char charAt = str.charAt(i3);
            if (charAt == '%' || (charAt == '+' && z)) {
                g.c cVar = new g.c();
                cVar.a(str, i, i3);
                a(cVar, str, i3, i2, z);
                return cVar.s();
            }
        }
        return str.substring(i, i2);
    }

    static void a(g.c cVar, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt == 37 && (i3 = i + 2) < i2) {
                int a2 = f.a_.c_.a(str.charAt(i + 1));
                int a3 = f.a_.c_.a(str.charAt(i3));
                if (a2 != -1 && a3 != -1) {
                    cVar.k((a2 << 4) + a3);
                    i = i3;
                }
                cVar.a(codePointAt);
            } else {
                if (codePointAt == 43 && z) {
                    cVar.k(32);
                }
                cVar.a(codePointAt);
            }
            i += Character.charCount(codePointAt);
        }
    }

    static boolean a(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && f.a_.c_.a(str.charAt(i + 1)) != -1 && f.a_.c_.a(str.charAt(i3)) != -1;
    }

    static String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int i3 = i;
        while (i3 < i2) {
            int codePointAt = str.codePointAt(i3);
            if (codePointAt >= 32 && codePointAt != 127 && (codePointAt < 128 || !z4)) {
                if (str2.indexOf(codePointAt) == -1 && ((codePointAt != 37 || (z && (!z2 || a(str, i3, i2)))) && (codePointAt != 43 || !z3))) {
                    i3 += Character.charCount(codePointAt);
                }
            }
            g.c cVar = new g.c();
            cVar.a(str, i, i3);
            a(cVar, str, i3, i2, str2, z, z2, z3, z4, charset);
            return cVar.s();
        }
        return str.substring(i, i2);
    }

    static void a(g.c cVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        g.c cVar2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt == 43 && z3) {
                    cVar.b(z ? "+" : "%2B");
                } else if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && z4) || str2.indexOf(codePointAt) != -1 || (codePointAt == 37 && (!z || (z2 && !a(str, i, i2)))))) {
                    if (cVar2 == null) {
                        cVar2 = new g.c();
                    }
                    if (charset == null || charset.equals(f.a_.c_.f1421e)) {
                        cVar2.a(codePointAt);
                    } else {
                        cVar2.a(str, i, Character.charCount(codePointAt) + i, charset);
                    }
                    while (!cVar2.g()) {
                        int j = cVar2.j() & 255;
                        cVar.k(37);
                        char[] cArr = f1584d;
                        cVar.k((int) cArr[(j >> 4) & 15]);
                        cVar.k((int) cArr[j & 15]);
                    }
                } else {
                    cVar.a(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, charset);
    }

    static String a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
