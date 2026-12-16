package WV;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class QB implements Iterator {
    public int a;
    public final /* synthetic */ RB b;

    public QB(RB rb) {
        this.b = rb;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2 = this.a;
        MediaCodecInfo[] mediaCodecInfoArr = this.b.a;
        if (mediaCodecInfoArr != null) {
            i = mediaCodecInfoArr.length;
        } else {
            try {
                i = MediaCodecList.getCodecCount();
            } catch (RuntimeException unused) {
                i = 0;
            }
        }
        if (i2 >= i) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i;
        int i2 = this.a;
        RB rb = this.b;
        MediaCodecInfo[] mediaCodecInfoArr = rb.a;
        if (mediaCodecInfoArr != null) {
            i = mediaCodecInfoArr.length;
        } else {
            try {
                i = MediaCodecList.getCodecCount();
            } catch (RuntimeException unused) {
                i = 0;
            }
        }
        if (i2 != i) {
            int i3 = this.a;
            this.a = i3 + 1;
            MediaCodecInfo[] mediaCodecInfoArr2 = rb.a;
            if (mediaCodecInfoArr2 != null) {
                return mediaCodecInfoArr2[i3];
            }
            return MediaCodecList.getCodecInfoAt(i3);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
