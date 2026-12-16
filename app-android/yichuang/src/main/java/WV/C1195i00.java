package WV;

import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import org.chromium.android_webview.AwContentsClientBridge;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.i00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1195i00 implements JsResult.ResultReceiver {
    public final C1191hy a;
    public final C1191hy b;
    public final JsPromptResult c = new JsPromptResult(this);

    public C1195i00(C1191hy c1191hy) {
        this.a = c1191hy;
    }

    public final void onJsResultComplete(JsResult jsResult) {
        if (this.a != null) {
            if (this.c.getResult()) {
                final C1191hy c1191hy = this.a;
                final String stringResult = this.c.getStringResult();
                c1191hy.getClass();
                PostTask.d(7, new Runnable() { // from class: WV.fy
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1191hy c1191hy2 = C1191hy.this;
                        AwContentsClientBridge awContentsClientBridge = c1191hy2.a;
                        if (awContentsClientBridge != null) {
                            long j = awContentsClientBridge.c;
                            if (j != 0) {
                                J.N.VIJOO(0, c1191hy2.b, j, awContentsClientBridge, stringResult);
                            }
                        }
                        c1191hy2.a = null;
                    }
                });
                return;
            }
            this.a.a();
            return;
        }
        if (this.c.getResult()) {
            final C1191hy c1191hy2 = this.b;
            c1191hy2.getClass();
            final String str = null;
            PostTask.d(7, new Runnable() { // from class: WV.fy
                @Override // java.lang.Runnable
                public final void run() {
                    C1191hy c1191hy22 = C1191hy.this;
                    AwContentsClientBridge awContentsClientBridge = c1191hy22.a;
                    if (awContentsClientBridge != null) {
                        long j = awContentsClientBridge.c;
                        if (j != 0) {
                            J.N.VIJOO(0, c1191hy22.b, j, awContentsClientBridge, str);
                        }
                    }
                    c1191hy22.a = null;
                }
            });
            return;
        }
        this.b.a();
    }

    public C1195i00(C1191hy c1191hy, int i) {
        this.b = c1191hy;
    }
}
