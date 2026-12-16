package WV;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RB implements Iterable {
    public final MediaCodecInfo[] a;

    public RB() {
        try {
            this.a = new MediaCodecList(1).getCodecInfos();
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new QB(this);
    }
}
