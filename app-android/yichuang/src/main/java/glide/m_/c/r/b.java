package glide.m_.c.r;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import glide.m_.c.r.e.c;
import glide.m_.c.r.e.f;
import java.util.Map;

/* compiled from: QRCodeWriter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class b {
    public static glide.m_.c.k.b b(f fVar, int i, int i2, int i3) {
        glide.m_.c.r.e.b a = fVar.a();
        if (a != null) {
            int e = a.e();
            int d = a.d();
            int i4 = i3 << 1;
            int i5 = e + i4;
            int i6 = i4 + d;
            int max = Math.max(i, i5);
            int max2 = Math.max(i2, i6);
            int min = Math.min(max / i5, max2 / i6);
            int i7 = (max - (e * min)) / 2;
            int i8 = (max2 - (d * min)) / 2;
            glide.m_.c.k.b bVar = new glide.m_.c.k.b(max, max2);
            int i9 = 0;
            while (i9 < d) {
                int i10 = i7;
                int i11 = 0;
                while (i11 < e) {
                    if (a.b(i11, i9) == 1) {
                        bVar.n(i10, i8, min, min);
                    }
                    i11++;
                    i10 += min;
                }
                i9++;
                i8 += min;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }

    public glide.m_.c.k.b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
        if (!str.isEmpty()) {
            if (barcodeFormat != BarcodeFormat.QR_CODE) {
                throw new IllegalArgumentException("Can only encode QR_CODE, but got " + barcodeFormat);
            }
            if (i >= 0 && i2 >= 0) {
                ErrorCorrectionLevel errorCorrectionLevel = ErrorCorrectionLevel.L;
                int i3 = 4;
                if (map != null) {
                    EncodeHintType encodeHintType = EncodeHintType.ERROR_CORRECTION;
                    if (map.containsKey(encodeHintType)) {
                        errorCorrectionLevel = ErrorCorrectionLevel.valueOf(map.get(encodeHintType).toString());
                    }
                    EncodeHintType encodeHintType2 = EncodeHintType.MARGIN;
                    if (map.containsKey(encodeHintType2)) {
                        i3 = Integer.parseInt(map.get(encodeHintType2).toString());
                    }
                }
                return b(c.n(str, errorCorrectionLevel, map), i, i2, i3);
            }
            throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
