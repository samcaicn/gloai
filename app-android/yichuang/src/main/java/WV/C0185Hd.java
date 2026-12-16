package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Hd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0185Hd {
    public final C1809rd a;
    public boolean b = false;
    public long c = 1;
    public boolean d = false;
    public int e = 1;

    public C0185Hd(C1809rd c1809rd) {
        this.a = c1809rd;
    }

    public final boolean a() {
        boolean z;
        if (this.b && (this.c == 0 || this.d)) {
            z = true;
        } else {
            z = false;
        }
        if (this.e != 0 || z) {
            return false;
        }
        return true;
    }
}
