package glide.h_.a.a.a;

/* compiled from: StringUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class b {
    public static boolean a(String str, String str2) {
        return (b(str) && b(str2)) || (str != null && str.equals(str2));
    }

    public static boolean b(String str) {
        return str == null || str.length() == 0;
    }
}
