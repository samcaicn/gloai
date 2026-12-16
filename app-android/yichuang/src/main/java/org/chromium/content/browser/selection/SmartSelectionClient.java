package org.chromium.content.browser.selection;

import J.N;
import WV.C0702aO;
import WV.C1339kG;
import WV.C1403lG;
import WV.InterfaceC1803rX;
import WV.OP;
import WV.PP;
import WV.Q00;
import WV.Q6;
import WV.TP;
import WV.UP;
import android.text.TextUtils;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class SmartSelectionClient implements InterfaceC1803rX {
    public long a;
    public UP b;
    public C0702aO c;
    public final PP d;
    public final C1403lG e = new C1403lG();

    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, WV.PP] */
    public SmartSelectionClient(WebContents webContents) {
        PP pp;
        WindowAndroid O = webContents.O();
        if (O != null && O.d.get() != 0) {
            ?? obj = new Object();
            obj.a = webContents.O();
            Q00 c = Q00.c(webContents);
            pp = obj;
            if (c != null) {
                c.a(new OP(obj));
                pp = obj;
            }
        } else {
            pp = null;
        }
        this.d = pp;
        this.a = N.JOO(10, this, webContents);
    }

    public final void onNativeSideDestroyed(long j) {
        this.a = 0L;
        UP up = this.b;
        TP tp = up.c;
        if (tp != null) {
            tp.a(false);
            up.c = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, WV.PN] */
    public final void onSurroundingTextReceived(int i, String str, int i2, int i3) {
        C1403lG c1403lG = this.e;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        if (!a.hasNext()) {
            if (!TextUtils.isEmpty(str) && i2 >= 0 && i2 < i3 && i3 <= str.length()) {
                if (i != 0) {
                    if (i != 1) {
                        return;
                    }
                    this.b.b(1, str, i2, i3);
                    return;
                }
                this.b.b(0, str, i2, i3);
                return;
            }
            this.c.a(new Object());
            return;
        }
        a.next().getClass();
        throw new ClassCastException();
    }
}
