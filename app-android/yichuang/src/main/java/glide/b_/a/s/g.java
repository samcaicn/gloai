package glide.b_.a.s;

/* compiled from: Marker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g {

    /* renamed from: d, reason: collision with root package name */
    public static String f728d = "\r";
    public final String a;
    public final float b;

    /* renamed from: c, reason: collision with root package name */
    public final float f729c;

    public g(String str, float f2, float f3) {
        this.a = str;
        this.f729c = f3;
        this.b = f2;
    }

    public boolean a(String str) {
        if (this.a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.a.endsWith(f728d)) {
            String str2 = this.a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
