package WV;

import android.R;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class QU implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ WU c;

    public /* synthetic */ QU(WU wu, int i, int i2) {
        this.a = i2;
        this.b = i;
        this.c = wu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                this.c.d.g(this.b);
                return;
            case 1:
                WebContentsImpl webContentsImpl = this.c.d.f;
                switch (this.b) {
                    case R.id.selectAll:
                        webContentsImpl.u();
                        J.N.VJ(76, webContentsImpl.b);
                        return;
                    case R.id.cut:
                        webContentsImpl.u();
                        J.N.VJ(64, webContentsImpl.b);
                        return;
                    case R.id.copy:
                        webContentsImpl.u();
                        J.N.VJ(63, webContentsImpl.b);
                        return;
                    case R.id.paste:
                        webContentsImpl.u();
                        J.N.VJ(72, webContentsImpl.b);
                        return;
                    default:
                        return;
                }
            default:
                ImeAdapterImpl imeAdapterImpl = this.c.d;
                imeAdapterImpl.getClass();
                int i = this.b;
                if ((i & 1) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if ((i & 2) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (imeAdapterImpl.c()) {
                    J.N.VJOZZ(0, imeAdapterImpl.a, imeAdapterImpl, z, z2);
                }
                imeAdapterImpl.h.c(z, z2, imeAdapterImpl.g.b);
                return;
        }
    }
}
