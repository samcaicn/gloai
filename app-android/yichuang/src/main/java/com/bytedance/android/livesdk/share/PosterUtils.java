package com.bytedance.android.livesdk.share;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Environment;
import android.view.View;
import b.b.c;
import com.bytedance.android.live.core.b.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: PosterUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0003J0\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bH\u0002JB\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\bJ\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007J(\u0010\u001d\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0007J&\u0010\u001f\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/livesdk/share/PosterUtils;", "", "()V", "IMAGE_DIR", "", "getIMAGE_DIR", "()Ljava/lang/String;", "INIT_MEASURE_WIDTH", "", "QUALITY", "captureView", "Landroid/graphics/Bitmap;", "view", "Landroid/view/View;", "scale", "", "clipBitmap", "origin", "x", "y", "width", "height", "clipBitmapAndSave", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "name", "getCacheView", "parentView", "getUri", "bitmap", "saveImg", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.an.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PosterUtils {
    public static final PosterUtils a = new PosterUtils();
    private static final String b;

    static {
        StringBuilder sb = new StringBuilder();
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        l.b(externalStorageDirectory, "Environment.getExternalStorageDirectory()");
        sb.append(externalStorageDirectory.getPath());
        sb.append('/');
        sb.append(Environment.DIRECTORY_DCIM);
        sb.append("/Camera/");
        b = sb.toString();
    }

    private PosterUtils() {
    }

    @JvmStatic
    public static final Uri a(Context context, Bitmap bitmap, String str) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (bitmap == null || context2 == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            if (str == null) {
                str = "";
            }
            sb.append(str);
            sb.append('_');
            sb.append(System.currentTimeMillis());
            sb.append(".png");
            Uri a2 = c.a(context2, sb.toString(), "image/png");
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, context2.getContentResolver().openOutputStream(a2));
            return a2;
        } catch (Exception e) {
            a.b("ttlive_poster", "save bitmap failure: " + e.getMessage());
            return null;
        }
    }

    static /* synthetic */ Bitmap a(View view, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 1.0f;
        }
        return a(view, f);
    }

    @JvmStatic
    private static final Bitmap a(View view, float f) {
        if (view != null) {
            try {
                int i = (int) f;
                Bitmap createBitmap = Bitmap.createBitmap(view.getWidth() * i, view.getHeight() * i, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(f, f);
                view.draw(canvas);
                return createBitmap;
            } catch (Exception e) {
                a.b("ttlive_poster", "draw bitmap failure: " + e.getMessage());
            }
        }
        return null;
    }

    private final Bitmap a(Bitmap bitmap, int i, int i2, int i3, int i4) {
        if (i3 > bitmap.getWidth()) {
            i3 = bitmap.getWidth();
        }
        if (i4 > bitmap.getHeight()) {
            i4 = bitmap.getHeight();
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, i, i2, i3, i4);
        l.b(createBitmap, "Bitmap.createBitmap(orig…rigin.height else height)");
        return createBitmap;
    }

    public final Uri a(Context context, String str, View view, int i, int i2, int i3, int i4) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(str, "name");
        try {
            Bitmap a2 = a(view, 0.0f, 2, null);
            if (a2 != null) {
                return a(context2, a.a(a2, i, i2, i3, i4), str);
            }
        } catch (Exception e) {
            a.b("ttlive_poster", "clipBitmapAndSave failure: " + e.getMessage());
        }
        return null;
    }
}
