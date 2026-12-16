package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ll, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0297Ll extends AbstractC2197xh {
    public long b;
    public boolean c;
    public R3 d;

    public final void m() {
        long j = this.b - 4294967296L;
        this.b = j;
        if (j <= 0 && this.c) {
            shutdown();
        }
    }

    public abstract Thread n();

    public final void s(boolean z) {
        long j;
        long j2 = this.b;
        if (z) {
            j = 4294967296L;
        } else {
            j = 1;
        }
        this.b = j + j2;
        if (!z) {
            this.c = true;
        }
    }

    public abstract void shutdown();

    public final boolean t() {
        Object removeFirst;
        R3 r3 = this.d;
        if (r3 == null) {
            return false;
        }
        if (r3.isEmpty()) {
            removeFirst = null;
        } else {
            removeFirst = r3.removeFirst();
        }
        AbstractC0789bk abstractC0789bk = (AbstractC0789bk) removeFirst;
        if (abstractC0789bk == null) {
            return false;
        }
        abstractC0789bk.run();
        return true;
    }
}
