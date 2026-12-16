package o;

import gov.nist.core.Separators;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;

/* compiled from: Headers.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final String[] f83997a;

    /* compiled from: Headers.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final List<String> f83998a = new ArrayList(20);

        public a a(String str, String str2) {
            y.a(str);
            y.b(str2, str);
            d(str, str2);
            return this;
        }

        public a b(y yVar) {
            int h2 = yVar.h();
            for (int i2 = 0; i2 < h2; i2++) {
                d(yVar.e(i2), yVar.i(i2));
            }
            return this;
        }

        public a c(String str) {
            int indexOf = str.indexOf(":", 1);
            if (indexOf != -1) {
                d(str.substring(0, indexOf), str.substring(indexOf + 1));
                return this;
            }
            if (str.startsWith(":")) {
                d("", str.substring(1));
                return this;
            }
            d("", str);
            return this;
        }

        public a d(String str, String str2) {
            this.f83998a.add(str);
            this.f83998a.add(str2.trim());
            return this;
        }

        public a e(String str, String str2) {
            y.a(str);
            d(str, str2);
            return this;
        }

        public y f() {
            return new y(this);
        }

        @Nullable
        public String g(String str) {
            for (int size = this.f83998a.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.f83998a.get(size))) {
                    return this.f83998a.get(size + 1);
                }
            }
            return null;
        }

        public a h(String str) {
            int i2 = 0;
            while (i2 < this.f83998a.size()) {
                if (str.equalsIgnoreCase(this.f83998a.get(i2))) {
                    this.f83998a.remove(i2);
                    this.f83998a.remove(i2);
                    i2 -= 2;
                }
                i2 += 2;
            }
            return this;
        }

        public a i(String str, String str2) {
            y.a(str);
            y.b(str2, str);
            h(str);
            d(str, str2);
            return this;
        }
    }

    public y(a aVar) {
        List<String> list = aVar.f83998a;
        this.f83997a = (String[]) list.toArray(new String[list.size()]);
    }

    public y(String[] strArr) {
        this.f83997a = strArr;
    }

    public static void a(String str) {
        Objects.requireNonNull(str, "name == null");
        if (str.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt <= ' ' || charAt >= 127) {
                throw new IllegalArgumentException(o.l0.e.p("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i2), str));
            }
        }
    }

    public static void b(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("value for name " + str2 + " == null");
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                throw new IllegalArgumentException(o.l0.e.p("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt), Integer.valueOf(i2), str2, str));
            }
        }
    }

    @Nullable
    public static String d(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public static y g(String... strArr) {
        Objects.requireNonNull(strArr, "namesAndValues == null");
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        for (int i2 = 0; i2 < strArr2.length; i2++) {
            if (strArr2[i2] == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i2] = strArr2[i2].trim();
        }
        for (int i3 = 0; i3 < strArr2.length; i3 += 2) {
            String str = strArr2[i3];
            String str2 = strArr2[i3 + 1];
            a(str);
            b(str2, str);
        }
        return new y(strArr2);
    }

    @Nullable
    public String c(String str) {
        return d(this.f83997a, str);
    }

    public String e(int i2) {
        return this.f83997a[i2 * 2];
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof y) && Arrays.equals(((y) obj).f83997a, this.f83997a);
    }

    public a f() {
        a aVar = new a();
        Collections.addAll(aVar.f83998a, this.f83997a);
        return aVar;
    }

    public int h() {
        return this.f83997a.length / 2;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f83997a);
    }

    public String i(int i2) {
        return this.f83997a[(i2 * 2) + 1];
    }

    public List<String> j(String str) {
        int h2 = h();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < h2; i2++) {
            if (str.equalsIgnoreCase(e(i2))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(i(i2));
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int h2 = h();
        for (int i2 = 0; i2 < h2; i2++) {
            sb.append(e(i2));
            sb.append(": ");
            sb.append(i(i2));
            sb.append(Separators.RETURN);
        }
        return sb.toString();
    }
}
