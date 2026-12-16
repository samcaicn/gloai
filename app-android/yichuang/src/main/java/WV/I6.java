package WV;

import android.view.KeyEvent;
import org.chromium.android_webview.AwContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class I6 implements InterfaceC1764qv {
    public final /* synthetic */ AwContents a;

    public I6(AwContents awContents) {
        this.a = awContents;
    }

    @Override // WV.InterfaceC1764qv
    public final void b(KeyEvent keyEvent) {
        String str = AwContents.C0;
        if (keyEvent.getAction() == 0) {
            switch (keyEvent.getKeyCode()) {
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    this.a.A.m(true);
                    return;
                default:
                    return;
            }
        }
    }
}
