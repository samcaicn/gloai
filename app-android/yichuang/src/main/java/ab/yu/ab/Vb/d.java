package ab.yu.ab.Vb;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class d implements ab.yu.ab.ZP.b {
    private String a;
    private String b;
    private String c;
    private final String d;
    private int e = 3;
    private int f = 10000;
    private int g = 20000;
    private int h = 300;
    private int i = 0;
    private int j = 0;
    private byte[] k = null;
    private ab.yu.ab.ZP.c l;

    private d(String str, boolean z, String str2) {
        this.a = str;
        this.c = str;
        if (z) {
            this.a = ab.yu.ab.z.b.a(str);
        }
        this.d = str2;
    }

    public static ab.yu.ab.ZP.b a(String str, boolean z, String str2) {
        return new d(str, z, str2);
    }

    @Override // ab.yu.ab.ZP.b
    public void b(int i) {
        this.g = i;
    }

    @Override // ab.yu.ab.ZP.b
    public void c(int i) {
        this.e = i;
    }

    @Override // ab.yu.ab.ZP.b
    public void d(int i) {
        this.j = i;
    }

    @Override // ab.yu.ab.ZP.b
    public ab.yu.ab.ZP.c e() {
        return this.l;
    }

    @Override // ab.yu.ab.ZP.b
    public int f() {
        return this.g;
    }

    @Override // ab.yu.ab.ZP.b
    public boolean g() {
        return this.k != null;
    }

    @Override // ab.yu.ab.ZP.b
    public String getUrl() {
        return this.a;
    }

    @Override // ab.yu.ab.ZP.b
    public String getVersion() {
        return this.b;
    }

    @Override // ab.yu.ab.ZP.b
    public int h() {
        return this.j;
    }

    @Override // ab.yu.ab.ZP.b
    public String i() {
        return this.d;
    }

    @Override // ab.yu.ab.ZP.b
    public int j() {
        return this.i;
    }

    @Override // ab.yu.ab.ZP.b
    public void a(int i) {
        this.f = i;
    }

    @Override // ab.yu.ab.ZP.b
    public int b() {
        return this.h;
    }

    @Override // ab.yu.ab.ZP.b
    public byte[] c() {
        return this.k;
    }

    @Override // ab.yu.ab.ZP.b
    public int d() {
        return this.f;
    }

    @Override // ab.yu.ab.ZP.b
    public void a(ab.yu.ab.ZP.c cVar) {
        this.l = cVar;
    }

    @Override // ab.yu.ab.ZP.b
    public int a() {
        return this.e;
    }
}
