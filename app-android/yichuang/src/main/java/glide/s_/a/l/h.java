package glide.s_.a.l;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.YuvImage;
import java.io.ByteArrayOutputStream;

/* compiled from: Utils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class h {
    public static int a(Context context, int i) {
        if (d(context)) {
            if (i > 45 && i < 315) {
                if (i >= 135) {
                    return i <= 225 ? 180 : 270;
                }
                return 90;
            }
        }
        if (i > 45 && i < 315) {
            if (i >= 135) {
                return i <= 225 ? 270 : 0;
            }
        }
        return 90;
    }

    public static int b(Context context, int i, int i2, boolean z) {
        int a = a(context, i2);
        return !z ? (i + a) % 360 : ((i - a) + 360) % 360;
    }

    public static Bitmap c(byte[] bArr, int i, int i2) {
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, i, i2), 80, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
    }

    public static boolean d(Context context) {
        return context == null || context.getResources().getConfiguration().orientation == 1;
    }
}
