package WV;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C4 extends BroadcastReceiver {
    public final /* synthetic */ D4 a;

    public C4(D4 d4) {
        this.a = d4;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0);
        D4 d4 = this.a;
        if (intExtra != 0) {
            if (intExtra != 1) {
                return;
            }
            d4.d = 1;
        } else {
            if (d4.d != 3) {
                d4.f();
            }
            d4.d = 0;
        }
    }
}
