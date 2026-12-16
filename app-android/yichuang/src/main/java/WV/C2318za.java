package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.za, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2318za {
    public C2139wn a;
    public RunnableC1692pn b;
    public RunnableC1303ji c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;

    public final void a() {
        if (this.d != 1 && !this.g) {
            this.h = true;
        } else {
            this.a.a(13);
            this.g = false;
        }
    }

    public final void b(int i) {
        int i2 = this.d;
        C2139wn c2139wn = this.a;
        if (i2 == 4) {
            c2139wn.a(Integer.valueOf(this.f));
            return;
        }
        if (i2 == 3) {
            this.b.run();
        } else if (i2 == 2) {
            this.e = 4;
        } else {
            c2139wn.a(Integer.valueOf(i));
        }
    }

    public final void c() {
        if (this.e != 1 && !this.h) {
            this.g = true;
        } else {
            this.a.a(13);
            this.h = false;
        }
    }

    public final void d(int i) {
        this.b = null;
        this.c = null;
        this.d = 1;
        this.e = 1;
        this.h = false;
        this.g = false;
        int c = AbstractC2244yQ.c(i);
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    return;
                }
                this.d = 2;
                this.e = 2;
                return;
            }
            this.e = 2;
            return;
        }
        this.d = 2;
    }
}
