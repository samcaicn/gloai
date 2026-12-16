package f.r.a.p;

import android.content.Context;
import android.graphics.Bitmap;
import android.provider.MediaStore;

/* compiled from: ScreenshotUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b0 {
    public static String a(Context context, Bitmap bitmap) {
        try {
            return MediaStore.Images.Media.insertImage(context.getContentResolver(), bitmap, "Screenshot_" + System.currentTimeMillis(), (String) null);
        } catch (Exception unused) {
            return null;
        }
    }
}
