package yu.yu.yu.ab;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class c {
    public final yu.yu.yu.Hx.a a;

    public c(String str) {
        this.a = yu.yu.yu.Hx.a.a(str);
    }

    public void a() {
        this.a.d.b();
    }

    public int a(int i, String str) {
        yu.yu.yu.Hx.a aVar = this.a;
        yu.yu.yu.Hx.b bVar = aVar.d;
        int i2 = aVar.a;
        if (i2 > 0) {
            bVar.a(i2);
        }
        int i3 = aVar.b;
        if (i3 > 0) {
            bVar.b(i3);
        }
        String str2 = aVar.c;
        if (str2 != null) {
            bVar.a(str2);
        }
        for (String str3 : aVar.e.keySet()) {
            bVar.a(str3, aVar.e.get(str3));
        }
        return bVar.a(i, str);
    }
}
