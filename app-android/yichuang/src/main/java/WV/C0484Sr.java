package WV;

import android.content.Context;
import android.util.SparseIntArray;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Sr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0484Sr {
    public final SparseIntArray a;
    public final C0458Rr b;

    public C0484Sr() {
        C0458Rr c0458Rr = C0458Rr.d;
        this.a = new SparseIntArray();
        this.b = c0458Rr;
    }

    public final int a(Context context, A2 a2) {
        int i;
        a2.getClass();
        int b = a2.b();
        synchronized (this.a) {
            i = this.a.get(b, -1);
        }
        if (i != -1) {
            return i;
        }
        synchronized (this.a) {
            int i2 = 0;
            while (true) {
                try {
                    if (i2 < this.a.size()) {
                        int keyAt = this.a.keyAt(i2);
                        if (keyAt > b && this.a.get(keyAt) == 0) {
                            i = 0;
                            break;
                        }
                        i2++;
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i == -1) {
                i = this.b.b(context, b);
            }
            this.a.put(b, i);
        }
        return i;
    }
}
