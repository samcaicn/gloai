package WV;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.nio.ByteBuffer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0730aq {
    public final C0664Zp a = new Object();
    public Bitmap b = null;

    public final ByteBuffer a() {
        Bitmap bitmap = this.b;
        if (bitmap == null || bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = this.b.getHeight();
        int i = width * height;
        this.b.getPixels(new int[i], 0, width, 0, 0, width, height);
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((Color.blue(r3[i2]) * 0.114f) + (Color.green(r3[i2]) * 0.587f) + (Color.red(r3[i2]) * 0.299f));
        }
        return ByteBuffer.wrap(bArr);
    }
}
