package o;

import com.volcengine.zeus.ZeusPluginEventCallback;
import io.netty.handler.codec.dns.DefaultDnsRecordDecoder;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* compiled from: Cookie.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class q {

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f434j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f435k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f436l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f437m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    public final String a;
    public final String b;
    public final long c;
    public final String d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f438f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f439g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f440h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f441i;

    /* compiled from: Cookie.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a {

        @Nullable
        public String a;

        @Nullable
        public String b;

        @Nullable
        public String d;

        /* renamed from: f, reason: collision with root package name */
        public boolean f442f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f443g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f444h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f445i;
        public long c = 253402300799999L;
        public String e = "/";

        public q a() {
            return new q(this);
        }

        public a b(String str) {
            c(str, false);
            return this;
        }

        public final a c(String str, boolean z) {
            Objects.requireNonNull(str, "domain == null");
            String c = o.l0.e.c(str);
            if (c != null) {
                this.d = c;
                this.f445i = z;
                return this;
            }
            throw new IllegalArgumentException("unexpected domain: " + str);
        }

        public a d(String str) {
            Objects.requireNonNull(str, "name == null");
            if (str.trim().equals(str)) {
                this.a = str;
                return this;
            }
            throw new IllegalArgumentException("name is not trimmed");
        }

        public a e(String str) {
            Objects.requireNonNull(str, "value == null");
            if (str.trim().equals(str)) {
                this.b = str;
                return this;
            }
            throw new IllegalArgumentException("value is not trimmed");
        }
    }

    public q(String str, String str2, long j2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = str;
        this.b = str2;
        this.c = j2;
        this.d = str3;
        this.e = str4;
        this.f438f = z;
        this.f439g = z2;
        this.f441i = z3;
        this.f440h = z4;
    }

    public static int a(String str, int i2, int i3, boolean z) {
        while (i2 < i3) {
            char charAt = str.charAt(i2);
            if (((charAt < ' ' && charAt != '\t') || charAt >= 127 || (charAt >= '0' && charAt <= '9') || ((charAt >= 'a' && charAt <= 'z') || ((charAt >= 'A' && charAt <= 'Z') || charAt == ':'))) == (!z)) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static boolean b(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !o.l0.e.L(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f0  */
    @javax.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static o.q d(long r23, o.z r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.q.d(long, o.z, java.lang.String):o.q");
    }

    @Nullable
    public static q e(z zVar, String str) {
        return d(System.currentTimeMillis(), zVar, str);
    }

    public static List<q> f(z zVar, y yVar) {
        List<String> j2 = yVar.j(HttpHeaders.Names.SET_COOKIE);
        int size = j2.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            q e = e(zVar, j2.get(i2));
            if (e != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(e);
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }

    public static String g(String str) {
        if (!str.endsWith(DefaultDnsRecordDecoder.ROOT)) {
            if (str.startsWith(DefaultDnsRecordDecoder.ROOT)) {
                str = str.substring(1);
            }
            String c = o.l0.e.c(str);
            if (c != null) {
                return c;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public static long h(String str, int i2, int i3) {
        int a2 = a(str, i2, i3, false);
        Matcher matcher = f437m.matcher(str);
        int i4 = -1;
        int i5 = -1;
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        while (a2 < i3) {
            int a3 = a(str, a2 + 1, i3, true);
            matcher.region(a2, a3);
            if (i5 == -1 && matcher.usePattern(f437m).matches()) {
                i5 = Integer.parseInt(matcher.group(1));
                i8 = Integer.parseInt(matcher.group(2));
                i9 = Integer.parseInt(matcher.group(3));
            } else if (i6 == -1 && matcher.usePattern(f436l).matches()) {
                i6 = Integer.parseInt(matcher.group(1));
            } else {
                if (i7 == -1) {
                    Pattern pattern = f435k;
                    if (matcher.usePattern(pattern).matches()) {
                        i7 = pattern.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                    }
                }
                if (i4 == -1 && matcher.usePattern(f434j).matches()) {
                    i4 = Integer.parseInt(matcher.group(1));
                }
            }
            a2 = a(str, a3 + 1, i3, false);
        }
        if (i4 >= 70 && i4 <= 99) {
            i4 += 1900;
        }
        if (i4 >= 0 && i4 <= 69) {
            i4 += ZeusPluginEventCallback.EVENT_START_LOAD;
        }
        if (i4 < 1601) {
            throw new IllegalArgumentException();
        }
        if (i7 == -1) {
            throw new IllegalArgumentException();
        }
        if (i6 < 1 || i6 > 31) {
            throw new IllegalArgumentException();
        }
        if (i5 < 0 || i5 > 23) {
            throw new IllegalArgumentException();
        }
        if (i8 < 0 || i8 > 59) {
            throw new IllegalArgumentException();
        }
        if (i9 >= 0 && i9 <= 59) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(o.l0.e.f292h);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i4);
            gregorianCalendar.set(2, i7 - 1);
            gregorianCalendar.set(5, i6);
            gregorianCalendar.set(11, i5);
            gregorianCalendar.set(12, i8);
            gregorianCalendar.set(13, i9);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }
        throw new IllegalArgumentException();
    }

    public static long i(String str) {
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong <= 0) {
                return Long.MIN_VALUE;
            }
            return parseLong;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return str.startsWith("-") ? Long.MIN_VALUE : Long.MAX_VALUE;
            }
            throw e;
        }
    }

    public String c() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return qVar.a.equals(this.a) && qVar.b.equals(this.b) && qVar.d.equals(this.d) && qVar.e.equals(this.e) && qVar.c == this.c && qVar.f438f == this.f438f && qVar.f439g == this.f439g && qVar.f440h == this.f440h && qVar.f441i == this.f441i;
    }

    public int hashCode() {
        int hashCode = (((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        long j2 = this.c;
        return ((((((((hashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (!this.f438f ? 1 : 0)) * 31) + (!this.f439g ? 1 : 0)) * 31) + (!this.f440h ? 1 : 0)) * 31) + (!this.f441i ? 1 : 0);
    }

    public String j(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('=');
        sb.append(this.b);
        if (this.f440h) {
            if (this.c == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(o.l0.i.d.a(new Date(this.c)));
            }
        }
        if (!this.f441i) {
            sb.append("; domain=");
            if (z) {
                sb.append(DefaultDnsRecordDecoder.ROOT);
            }
            sb.append(this.d);
        }
        sb.append("; path=");
        sb.append(this.e);
        if (this.f438f) {
            sb.append("; secure");
        }
        if (this.f439g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }

    public String k() {
        return this.b;
    }

    public String toString() {
        return j(false);
    }

    public q(a aVar) {
        String str = aVar.a;
        Objects.requireNonNull(str, "builder.name == null");
        String str2 = aVar.b;
        Objects.requireNonNull(str2, "builder.value == null");
        String str3 = aVar.d;
        Objects.requireNonNull(str3, "builder.domain == null");
        this.a = str;
        this.b = str2;
        this.c = aVar.c;
        this.d = str3;
        this.e = aVar.e;
        this.f438f = aVar.f442f;
        this.f439g = aVar.f443g;
        this.f440h = aVar.f444h;
        this.f441i = aVar.f445i;
    }
}
