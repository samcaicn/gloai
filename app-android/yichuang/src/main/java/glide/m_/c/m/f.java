package glide.m_.c.m;

import android.graphics.Bitmap;
import com.meicam.sdk.NvsMakeupEffectInfo;

/* compiled from: RGBLuminanceSource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class f extends glide.m_.c.c {
    public final byte[] c;

    public f(Bitmap bitmap) {
        super(bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        this.c = new byte[i];
        for (int i2 = 0; i2 < height; i2++) {
            int i3 = i2 * width;
            for (int i4 = 0; i4 < width; i4++) {
                int i5 = i3 + i4;
                int i6 = iArr[i5];
                int i7 = (i6 >> 16) & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
                int i8 = (i6 >> 8) & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
                int i9 = i6 & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
                if (i7 == i8 && i8 == i9) {
                    this.c[i5] = (byte) i7;
                } else {
                    this.c[i5] = (byte) ((((i7 + i8) + i8) + i9) >> 2);
                }
            }
        }
    }

    @Override // glide.m_.c.c
    public byte[] b() {
        return this.c;
    }

    @Override // glide.m_.c.c
    public byte[] c(int i, byte[] bArr) {
        if (i >= 0 && i < a()) {
            int d = d();
            if (bArr == null || bArr.length < d) {
                bArr = new byte[d];
            }
            System.arraycopy(this.c, i * d, bArr, 0, d);
            return bArr;
        }
        throw new IllegalArgumentException("Requested row is outside the image: " + i);
    }
}
