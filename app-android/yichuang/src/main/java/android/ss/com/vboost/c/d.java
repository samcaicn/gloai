package android.ss.com.vboost.c;

/* compiled from: LevelRegulation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {
    private static final int e = android.ss.com.vboost.f.LEVEL_6.ordinal();

    /* renamed from: a, reason: collision with root package name */
    public int f96a;

    /* renamed from: b, reason: collision with root package name */
    public g f97b;

    /* renamed from: c, reason: collision with root package name */
    public int f98c;
    public android.ss.com.vboost.f d;
    private int f = 1000;
    private int g = e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(int i, int i2, g gVar, android.ss.com.vboost.f fVar) {
        this.f96a = i;
        this.f97b = gVar;
        this.f98c = i2;
        this.d = fVar;
    }

    public boolean a(android.ss.com.vboost.f fVar, int i) {
        return i - this.f98c > this.f && fVar.ordinal() > this.g;
    }
}
