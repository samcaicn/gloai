package l.p;

import kotlin.text.StringsKt__StringsKt;

/* compiled from: StringsJVM.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class l extends k {
    public static final boolean b(String str, String str2, boolean z) {
        l.m.b.f.f(str, "$this$endsWith");
        l.m.b.f.f(str2, "suffix");
        if (!z) {
            return str.endsWith(str2);
        }
        return e(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    public static /* synthetic */ boolean c(String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return b(str, str2, z);
    }

    public static final boolean d(String str, String str2, boolean z) {
        if (str == null) {
            return str2 == null;
        }
        if (!z) {
            return str.equals(str2);
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final boolean e(String str, int i2, String str2, int i3, int i4, boolean z) {
        l.m.b.f.f(str, "$this$regionMatches");
        l.m.b.f.f(str2, "other");
        if (!z) {
            return str.regionMatches(i2, str2, i3, i4);
        }
        return str.regionMatches(z, i2, str2, i3, i4);
    }

    public static final String f(String str, String str2, String str3, boolean z) {
        l.m.b.f.f(str, "$this$replace");
        l.m.b.f.f(str2, "oldValue");
        l.m.b.f.f(str3, "newValue");
        return l.o.f.c(StringsKt__StringsKt.B(str, new String[]{str2}, z, 0, 4, (Object) null), str3, null, null, 0, null, null, 62, null);
    }

    public static /* synthetic */ String g(String str, String str2, String str3, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return f(str, str2, str3, z);
    }

    public static final boolean h(String str, String str2, boolean z) {
        l.m.b.f.f(str, "$this$startsWith");
        l.m.b.f.f(str2, "prefix");
        if (!z) {
            return str.startsWith(str2);
        }
        return e(str, 0, str2, 0, str2.length(), z);
    }

    public static /* synthetic */ boolean i(String str, String str2, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return h(str, str2, z);
    }
}
