package m.a.a.a;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;

/* compiled from: DrawHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class b {
    public static Paint a = null;
    public static RectF b = null;
    public static boolean c = true;
    public static boolean d = true;

    static {
        Paint paint = new Paint();
        a = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        a.setColor(0);
        b = new RectF();
    }

    public static void a(Canvas canvas) {
        if (c) {
            if (d) {
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                return;
            } else {
                canvas.drawColor(0);
                return;
            }
        }
        b.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        b(canvas, b);
    }

    public static void b(Canvas canvas, RectF rectF) {
        if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
            return;
        }
        canvas.drawRect(rectF, a);
    }

    public static void c(boolean z, boolean z2) {
        c = z;
        d = z2;
    }
}
