package ab.yu.ab.ab;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class a implements b {
    private final b d;
    private int a = -1;
    private int b = -1;
    private String c = null;
    private Map<String, String> e = new HashMap();

    private a(String str) {
        this.d = new c(str);
    }

    public static a b(String str) {
        return new a(str);
    }

    @Override // ab.yu.ab.ab.b
    public void a() {
        this.d.a();
    }

    @Override // ab.yu.ab.ab.b
    public int c() {
        return this.d.c();
    }

    @Override // ab.yu.ab.ab.b
    public int a(int i, String str) {
        return a(this.d, i, str);
    }

    @Override // ab.yu.ab.ab.b
    public InputStream b() {
        return this.d.b();
    }

    @Override // ab.yu.ab.ab.b
    public void a(String str) {
        this.c = str;
    }

    @Override // ab.yu.ab.ab.b
    public void b(int i) {
        this.a = i;
    }

    @Override // ab.yu.ab.ab.b
    public void a(String str, String str2) {
        this.e.put(str, str2);
    }

    @Override // ab.yu.ab.ab.b
    public void a(int i) {
        this.b = i;
    }

    private int a(b bVar, int i, String str) {
        int i2 = this.a;
        if (i2 > 0) {
            bVar.b(i2);
        }
        int i3 = this.b;
        if (i3 > 0) {
            bVar.a(i3);
        }
        String str2 = this.c;
        if (str2 != null) {
            bVar.a(str2);
        }
        for (String str3 : this.e.keySet()) {
            bVar.a(str3, this.e.get(str3));
        }
        return bVar.a(i, str);
    }
}
