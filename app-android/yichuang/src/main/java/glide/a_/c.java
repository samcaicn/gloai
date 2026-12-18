package glide.a_;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.text.format.DateFormat;
import com.google.android.mms.pdu.CharacterSets;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.ab;
import glide.ad;
import glide.t_;
import glide.v_;
import g.e;
import g.f;
import g.s;
import gov.nist.core.Separators;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import java.util.zip.ZipUtils;

/* compiled from: Util.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f75040a;

    /* renamed from: c, reason: collision with root package name */
    public static final ad f75042c;

    /* renamed from: d, reason: collision with root package name */
    public static final ab f75043d;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f75041b = new String[0];

    /* renamed from: i, reason: collision with root package name */
    private static final f f75048i = glide.b("efbbbf");

    /* renamed from: j, reason: collision with root package name */
    private static final f f75049j = glide.b("feff");

    /* renamed from: k, reason: collision with root package name */
    private static final f f75050k = glide.b("fffe");

    /* renamed from: l, reason: collision with root package name */
    private static final f f75051l = glide.b("0000ffff");

    /* renamed from: m, reason: collision with root package name */
    private static final f f75052m = glide.b("ffff0000");

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f75044e = Charset.forName("UTF-8");

    /* renamed from: f, reason: collision with root package name */
    public static final Charset f75045f = Charset.forName("ISO-8859-1");

    /* renamed from: n, reason: collision with root package name */
    private static final Charset f75053n = Charset.forName(CharacterSets.MIMENAME_UTF_16BE);

    /* renamed from: o, reason: collision with root package name */
    private static final Charset f75054o = Charset.forName(CharacterSets.MIMENAME_UTF_16LE);

    /* renamed from: p, reason: collision with root package name */
    private static final Charset f75055p = Charset.forName(CharacterSets.MIMENAME_UTF_32BE);

    /* renamed from: q, reason: collision with root package name */
    private static final Charset f75056q = Charset.forName(CharacterSets.MIMENAME_UTF_32LE);

    /* renamed from: g, reason: collision with root package name */
    public static final TimeZone f75046g = TimeZone.getTimeZone("GMT");

    /* renamed from: h, reason: collision with root package name */
    public static final Comparator<String> f75047h = new Comparator<String>() { // from class: glide.a_.c_.1
        public int a(String str, String str2) {
            return str.compareTo(str2);
        }

        @Override // java.util.Comparator
        public /* synthetic */ int compare(String str, String str2) {
            return a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(str2, String.class, "com.byted.broadcast.lite"));
        }
    };

    /* renamed from: r, reason: collision with root package name */
    private static final Pattern f75057r = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    static {
        byte[] bArr = new byte[0];
        f75040a = bArr;
        f75042c = ad.a(null, bArr);
        f75043d = ab.create((v) null, bArr);
    }

    public static int a(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        char c3 = DateFormat.AM_PM;
        if (c2 < 'a' || c2 > 'f') {
            c3 = 'A';
            if (c2 < 'A' || c2 > 'F') {
                return -1;
            }
        }
        return (c2 - c3) + 10;
    }

    public static int a(String str, int i2, int i3) {
        while (i2 < i3) {
            char charAt = str.charAt(i2);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int a(String str, int i2, int i3, char c2) {
        while (i2 < i3) {
            if (str.charAt(i2) == c2) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int a(String str, int i2, int i3, String str2) {
        while (i2 < i3) {
            if (str2.indexOf(str.charAt(i2)) != -1) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int a(String str, long j2, TimeUnit timeUnit) {
        if (j2 < 0) {
            throw new IllegalArgumentException(str + " < 0");
        }
        Objects.requireNonNull(timeUnit, "unit == null");
        long millis = timeUnit.toMillis(j2);
        if (millis > ZipUtils.UPPER_UNIXTIME_BOUND) {
            throw new IllegalArgumentException(str + " too large.");
        }
        if (millis != 0 || j2 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(str + " too small.");
    }

    public static int a(Comparator<String> comparator, String[] strArr, String str) {
        Comparator comparator2 = (Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite");
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (comparator2.compare(strArr[i2], str) == 0) {
                return i2;
            }
        }
        return -1;
    }

    public static AssertionError a(String str, Exception exc) {
        AssertionError assertionError = new AssertionError((Object) str);
        try {
            assertionError.initCause(exc);
        } catch (IllegalStateException unused) {
        }
        return assertionError;
    }

    public static String a(t tVar, boolean z) {
        String f2;
        if (tVar.f().contains(":")) {
            f2 = NavigationBarInflaterView.SIZE_MOD_START + tVar.f() + NavigationBarInflaterView.SIZE_MOD_END;
        } else {
            f2 = tVar.f();
        }
        if (!z && tVar.g() == t.a(tVar.b())) {
            return f2;
        }
        return f2 + ":" + tVar.g();
    }

    public static String a(String str) {
        if (!str.contains(":")) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty()) {
                    return null;
                }
                if (d(lowerCase)) {
                    return null;
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress d2 = (str.startsWith(NavigationBarInflaterView.SIZE_MOD_START) && str.endsWith(NavigationBarInflaterView.SIZE_MOD_END)) ? d(str, 1, str.length() - 1) : d(str, 0, str.length());
        if (d2 == null) {
            return null;
        }
        byte[] address = d2.getAddress();
        if (address.length == 16) {
            return a(address);
        }
        throw new AssertionError((Object) ("Invalid IPv6 address: '" + str + Separators.QUOTE));
    }

    public static String a(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    private static String a(byte[] bArr) {
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        int i5 = 0;
        while (i4 < bArr.length) {
            int i6 = i4;
            while (i6 < 16 && bArr[i6] == 0 && bArr[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i3 = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        g.c cVar = new g.c();
        while (i2 < bArr.length) {
            if (i2 == i3) {
                cVar.k(58);
                i2 += i5;
                if (i2 == 16) {
                    cVar.k(58);
                }
            } else {
                if (i2 > 0) {
                    cVar.k(58);
                }
                cVar.m(((bArr[i2] & 255) << 8) | (bArr[i2 + 1] & 255));
                i2 += 2;
            }
        }
        return cVar.s();
    }

    public static Charset a(e eVar, Charset charset) throws IOException {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        if (eVar2.a(0L, f75048i)) {
            eVar2.h(r0.g());
            return f75044e;
        }
        if (eVar2.a(0L, f75049j)) {
            eVar2.h(r0.g());
            return f75053n;
        }
        if (eVar2.a(0L, f75050k)) {
            eVar2.h(r0.g());
            return f75054o;
        }
        if (eVar2.a(0L, f75051l)) {
            eVar2.h(r0.g());
            return f75055p;
        }
        if (!eVar2.a(0L, f75052m)) {
            return charset;
        }
        eVar2.h(r0.g());
        return f75056q;
    }

    public static <T> List<T> a(List<T> list) {
        return Collections.unmodifiableList(new ArrayList((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")));
    }

    public static <T> List<T> a(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static ThreadFactory a(final String str, final boolean z) {
        return new ThreadFactory() { // from class: glide.a_.c_.2
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"), String.this);
                thread.setDaemon(z);
                return thread;
            }
        };
    }

    public static void a(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static void a(Closeable closeable) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, "com.byted.broadcast.lite");
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e2) {
                if (!a(e2)) {
                    throw e2;
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean a(s sVar, int i2, TimeUnit timeUnit) {
        try {
            return b((s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, "com.byted.broadcast.lite"), i2, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getF12118b() == null || !assertionError.getF12118b().contains("getsockname failed")) ? false : true;
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private static boolean a(String str, int i2, int i3, byte[] bArr, int i4) {
        int i5 = i4;
        while (i2 < i3) {
            if (i5 == bArr.length) {
                return false;
            }
            if (i5 != i4) {
                if (str.charAt(i2) != '.') {
                    return false;
                }
                i2++;
            }
            int i6 = i2;
            int i7 = 0;
            while (i6 < i3) {
                char charAt = str.charAt(i6);
                if (charAt < '0' || charAt > '9') {
                    break;
                }
                if ((i7 == 0 && i2 != i6) || (i7 = ((i7 * 10) + charAt) - 48) > 255) {
                    return false;
                }
                i6++;
            }
            if (i6 - i2 == 0) {
                return false;
            }
            bArr[i5] = (byte) i7;
            i5++;
            i2 = i6;
        }
        return i5 == i4 + 4;
    }

    public static String[] a(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        Comparator comparator2 = (Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (comparator2.compare(str, strArr2[i2]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i2++;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String[] a(String[] strArr, String str) {
        int length = strArr.length + 1;
        String[] strArr2 = new String[length];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[length - 1] = str;
        return strArr2;
    }

    public static int b(String str) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt <= 31 || charAt >= 127) {
                return i2;
            }
        }
        return -1;
    }

    public static int b(String str, int i2, int i3) {
        for (int i4 = i3 - 1; i4 >= i2; i4--) {
            char charAt = str.charAt(i4);
            if (charAt != '\t' && charAt != '\n' && charAt != '\f' && charAt != '\r' && charAt != ' ') {
                return i4 + 1;
            }
        }
        return i2;
    }

    public static boolean b(s sVar, int i2, TimeUnit timeUnit) throws IOException {
        s sVar2 = (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, "com.byted.broadcast.lite");
        long nanoTime = System.nanoTime();
        long d2 = sVar2.a().aa_() ? sVar2.a().d() - nanoTime : Long.MAX_VALUE;
        sVar2.a().a(Math.min(d2, timeUnit.toNanos(i2)) + nanoTime);
        try {
            g.c cVar = new g.c();
            while (sVar2.a(cVar, 8192L) != -1) {
                cVar.v();
            }
            if (d2 == Long.MAX_VALUE) {
                sVar2.a().f();
            } else {
                sVar2.a().a(nanoTime + d2);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (d2 == Long.MAX_VALUE) {
                sVar2.a().f();
            } else {
                sVar2.a().a(nanoTime + d2);
            }
            return false;
        } catch (Throwable th) {
            if (d2 == Long.MAX_VALUE) {
                sVar2.a().f();
            } else {
                sVar2.a().a(nanoTime + d2);
            }
            throw th;
        }
    }

    public static boolean b(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        Comparator comparator2 = (Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite");
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator2.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String c(String str, int i2, int i3) {
        int a2 = a(str, i2, i3);
        return str.substring(a2, b(str, a2, i3));
    }

    public static boolean c(String str) {
        return f75057r.matcher(str).matches();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    @javax.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.net.InetAddress d(java.lang.String r11, int r12, int r13) {
        /*
            r0 = 16
            byte[] r1 = new byte[r0]
            r2 = -1
            r3 = 0
            r4 = 0
            r5 = -1
            r6 = -1
        L9:
            r7 = 0
            if (r12 >= r13) goto L7a
            if (r4 != r0) goto Lf
            return r7
        Lf:
            int r8 = r12 + 2
            if (r8 > r13) goto L27
            java.lang.String r9 = "::"
            r10 = 2
            boolean r9 = r11.regionMatches(r12, r9, r3, r10)
            if (r9 == 0) goto L27
            if (r5 == r2) goto L1f
            return r7
        L1f:
            int r4 = r4 + 2
            r5 = r4
            if (r8 != r13) goto L25
            goto L7a
        L25:
            r6 = r8
            goto L4b
        L27:
            if (r4 == 0) goto L4a
            java.lang.String r8 = ":"
            r9 = 1
            boolean r8 = r11.regionMatches(r12, r8, r3, r9)
            if (r8 == 0) goto L35
            int r12 = r12 + 1
            goto L4a
        L35:
            java.lang.String r8 = "."
            boolean r12 = r11.regionMatches(r12, r8, r3, r9)
            if (r12 == 0) goto L49
            int r12 = r4 + (-2)
            boolean r11 = a(r11, r6, r13, r1, r12)
            if (r11 != 0) goto L46
            return r7
        L46:
            int r4 = r4 + 2
            goto L7a
        L49:
            return r7
        L4a:
            r6 = r12
        L4b:
            r12 = r6
            r8 = 0
        L4d:
            if (r12 >= r13) goto L60
            char r9 = r11.charAt(r12)
            int r9 = a(r9)
            if (r9 != r2) goto L5a
            goto L60
        L5a:
            int r8 = r8 << 4
            int r8 = r8 + r9
            int r12 = r12 + 1
            goto L4d
        L60:
            int r9 = r12 - r6
            if (r9 == 0) goto L79
            r10 = 4
            if (r9 <= r10) goto L68
            goto L79
        L68:
            int r7 = r4 + 1
            int r9 = r8 >>> 8
            r9 = r9 & 255(0xff, float:3.57E-43)
            byte r9 = (byte) r9
            r1[r4] = r9
            int r4 = r7 + 1
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = (byte) r8
            r1[r7] = r8
            goto L9
        L79:
            return r7
        L7a:
            if (r4 == r0) goto L8b
            if (r5 != r2) goto L7f
            return r7
        L7f:
            int r11 = r4 - r5
            int r12 = 16 - r11
            java.lang.System.arraycopy(r1, r5, r1, r12, r11)
            int r0 = r0 - r4
            int r0 = r0 + r5
            java.util.Arrays.fill(r1, r5, r0, r3)
        L8b:
            java.net.InetAddress r11 = java.net.InetAddress.getByAddress(r1)     // Catch: java.net.UnknownHostException -> L90
            return r11
        L90:
            java.lang.AssertionError r11 = new java.lang.AssertionError
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.a_.c_.d(java.lang.String, int, int):java.net.InetAddress");
    }

    private static boolean d(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            if (charAt <= 31 || charAt >= 127 || " #%/:?@[\\]".indexOf(charAt) != -1) {
                return true;
            }
        }
        return false;
    }
}
