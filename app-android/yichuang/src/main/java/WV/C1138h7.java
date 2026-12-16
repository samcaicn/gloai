package WV;

import org.chromium.android_webview.AwContentsClientBridge;
import org.chromium.base.Callback;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.h7, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1138h7 implements Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ AwContentsClientBridge b;
    public final /* synthetic */ int c;

    public /* synthetic */ C1138h7(AwContentsClientBridge awContentsClientBridge, int i, int i2) {
        this.a = i2;
        this.b = awContentsClientBridge;
        this.c = i;
    }

    @Override // org.chromium.base.Callback
    /* renamed from: onResult */
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                final R8 r8 = (R8) obj;
                final AwContentsClientBridge awContentsClientBridge = this.b;
                final int i = this.c;
                final int i2 = 1;
                PostTask.d(7, new Runnable() { // from class: WV.l7
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                AwContentsClientBridge awContentsClientBridge2 = awContentsClientBridge;
                                awContentsClientBridge2.getClass();
                                boolean booleanValue = ((Boolean) r8).booleanValue();
                                long j = awContentsClientBridge2.c;
                                if (j != 0) {
                                    J.N.VIJOZ(0, i, j, awContentsClientBridge2, booleanValue);
                                    return;
                                }
                                return;
                            default:
                                AwContentsClientBridge awContentsClientBridge3 = awContentsClientBridge;
                                long j2 = awContentsClientBridge3.c;
                                R8 r82 = (R8) r8;
                                J.N.VIIJOZ(0, r82.a, i, j2, awContentsClientBridge3, r82.b);
                                return;
                        }
                    }
                });
                return;
            default:
                final Boolean bool = (Boolean) obj;
                final AwContentsClientBridge awContentsClientBridge2 = this.b;
                final int i3 = this.c;
                final int i4 = 0;
                PostTask.d(7, new Runnable() { // from class: WV.l7
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i4) {
                            case 0:
                                AwContentsClientBridge awContentsClientBridge22 = awContentsClientBridge2;
                                awContentsClientBridge22.getClass();
                                boolean booleanValue = ((Boolean) bool).booleanValue();
                                long j = awContentsClientBridge22.c;
                                if (j != 0) {
                                    J.N.VIJOZ(0, i3, j, awContentsClientBridge22, booleanValue);
                                    return;
                                }
                                return;
                            default:
                                AwContentsClientBridge awContentsClientBridge3 = awContentsClientBridge2;
                                long j2 = awContentsClientBridge3.c;
                                R8 r82 = (R8) bool;
                                J.N.VIIJOZ(0, r82.a, i3, j2, awContentsClientBridge3, r82.b);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
