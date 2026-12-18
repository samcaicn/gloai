package glide;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import gov.nist.core.Separators;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import javax.annotation.Nullable;

/* compiled from: Headers.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    private final String[] f81036a;

    /* compiled from: Headers.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        final List<String> f81037a = new ArrayList(20);

        private void d(String str, String str2) {
            Objects.requireNonNull(str, "name == null");
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                char charAt = str.charAt(i2);
                if (charAt <= ' ' || charAt >= 127) {
                    throw new IllegalArgumentException(glide.a_.c_.a("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i2), str));
                }
            }
            if (str2 == null) {
                throw new NullPointerException("value for name " + str + " == null");
            }
            int length2 = str2.length();
            for (int i3 = 0; i3 < length2; i3++) {
                char charAt2 = str2.charAt(i3);
                if ((charAt2 <= 31 && charAt2 != '\t') || charAt2 >= 127) {
                    throw new IllegalArgumentException(glide.a_.c_.a("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt2), Integer.valueOf(i3), str, str2));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(String str) {
            int indexOf = str.indexOf(":", 1);
            return indexOf != -1 ? b(str.substring(0, indexOf), str.substring(indexOf + 1)) : str.startsWith(":") ? b("", str.substring(1)) : b("", str);
        }

        public a a(String str, String str2) {
            d(str, str2);
            return b(str, str2);
        }

        public s a() {
            return new s(this);
        }

        public a b(String str) {
            int i2 = 0;
            while (i2 < this.f81037a.size()) {
                if (str.equalsIgnoreCase((String) ZeusTransformUtils.preCheckCast(this.f81037a.get(i2), String.class, "com.byted.broadcast.lite"))) {
                    this.f81037a.remove(i2);
                    this.f81037a.remove(i2);
                    i2 -= 2;
                }
                i2 += 2;
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a b(String str, String str2) {
            this.f81037a.add(str);
            this.f81037a.add(str2.trim());
            return this;
        }

        public a c(String str, String str2) {
            d(str, str2);
            b(str);
            b(str, str2);
            return this;
        }
    }

    s(a aVar) {
        this.f81036a = (String[]) aVar.f81037a.toArray(new String[aVar.f81037a.size()]);
    }

    private s(String[] strArr) {
        this.f81036a = strArr;
    }

    public static s a(String... strArr) {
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
            if (str.length() == 0 || str.indexOf(0) != -1 || str2.indexOf(0) != -1) {
                throw new IllegalArgumentException("Unexpected header: " + str + ": " + str2);
            }
        }
        return new s(strArr2);
    }

    private static String a(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public int a() {
        return this.f81036a.length / 2;
    }

    public String a(int i2) {
        return this.f81036a[i2 * 2];
    }

    @Nullable
    public String a(String str) {
        return a(this.f81036a, str);
    }

    public String b(int i2) {
        return this.f81036a[(i2 * 2) + 1];
    }

    public List<String> b(String str) {
        int a2 = a();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < a2; i2++) {
            if (str.equalsIgnoreCase(a(i2))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(b(i2));
            }
        }
        return arrayList != null ? Collections.unmodifiableList(arrayList) : Collections.emptyList();
    }

    public Set<String> b() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int a2 = a();
        for (int i2 = 0; i2 < a2; i2++) {
            treeSet.add(a(i2));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    public long c() {
        String[] strArr = this.f81036a;
        long length = strArr.length * 2;
        for (int i2 = 0; i2 < strArr.length; i2++) {
            length += this.f81036a[i2].length();
        }
        return length;
    }

    public a d() {
        a aVar = new a();
        Collections.addAll(aVar.f81037a, this.f81036a);
        return aVar;
    }

    public Map<String, List<String>> e() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int a2 = a();
        for (int i2 = 0; i2 < a2; i2++) {
            String lowerCase = a(i2).toLowerCase(Locale.US);
            Collection collection = (List) ZeusTransformUtils.preCheckCast(treeMap.get(lowerCase), List.class, "com.byted.broadcast.lite");
            if (collection == null) {
                collection = new ArrayList(2);
                treeMap.put(lowerCase, collection);
            }
            collection.add(b(i2));
        }
        return treeMap;
    }

    public boolean equals(@Nullable Object obj) {
        return ZeusTransformUtils.instanceOf(obj, s.class) && Arrays.equals(((s) ZeusTransformUtils.preCheckCast(obj, s.class, "com.byted.broadcast.lite")).f81036a, this.f81036a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f81036a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int a2 = a();
        for (int i2 = 0; i2 < a2; i2++) {
            sb.append(a(i2));
            sb.append(": ");
            sb.append(b(i2));
            sb.append(Separators.RETURN);
        }
        return sb.toString();
    }
}
