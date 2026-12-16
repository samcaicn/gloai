package WV;

import android.graphics.Canvas;
import android.graphics.Picture;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class H8 extends Picture {
    public long a;

    @Override // android.graphics.Picture
    public final Canvas beginRecording(int i, int i2) {
        throw new IllegalStateException("Unsupported in AwPicture");
    }

    @Override // android.graphics.Picture
    public final void draw(Canvas canvas) {
        J.N.VJOO(5, this.a, this, canvas);
    }

    @Override // android.graphics.Picture
    public final int getHeight() {
        return J.N.IJO(1, this.a, this);
    }

    @Override // android.graphics.Picture
    public final int getWidth() {
        return J.N.IJO(2, this.a, this);
    }

    @Override // android.graphics.Picture
    public final void endRecording() {
    }
}
