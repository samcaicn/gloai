package WV;

import android.database.ContentObserver;
import android.os.Handler;
import org.chromium.media.AudioManagerAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class E4 extends ContentObserver {
    public final /* synthetic */ AudioManagerAndroid a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4(AudioManagerAndroid audioManagerAndroid, Handler handler) {
        super(handler);
        this.a = audioManagerAndroid;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        AudioManagerAndroid audioManagerAndroid = this.a;
        boolean z2 = false;
        int streamVolume = audioManagerAndroid.a.getStreamVolume(0);
        long j = audioManagerAndroid.b;
        if (streamVolume == 0) {
            z2 = true;
        }
        J.N.VJOZ(20, j, audioManagerAndroid, z2);
    }
}
