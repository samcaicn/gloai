package WV;

import org.chromium.android_webview.AwContentsClientBridge;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1191hy {
    public AwContentsClientBridge a;
    public final int b;

    public C1191hy(AwContentsClientBridge awContentsClientBridge, int i) {
        this.a = awContentsClientBridge;
        this.b = i;
    }

    public final void a() {
        PostTask.d(7, new Runnable() { // from class: WV.gy
            @Override // java.lang.Runnable
            public final void run() {
                C1191hy c1191hy = C1191hy.this;
                AwContentsClientBridge awContentsClientBridge = c1191hy.a;
                if (awContentsClientBridge != null) {
                    long j = awContentsClientBridge.c;
                    if (j != 0) {
                        J.N.VIJO(0, c1191hy.b, j, awContentsClientBridge);
                    }
                }
                c1191hy.a = null;
            }
        });
    }
}
