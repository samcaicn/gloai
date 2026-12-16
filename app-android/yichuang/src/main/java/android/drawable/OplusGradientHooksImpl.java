package android.drawable;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.oplus.util.OplusRoundRectUtil;
import com.oplus.view.OplusSmoothRoundedManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusGradientHooksImpl implements IOplusGradientHooks {
    private final boolean mIsSmoothOn = OplusSmoothRoundedManager.isSmoothRadiusOn();

    @Override // android.drawable.IOplusGradientHooks
    public void drawRoundRect(boolean smoothRound, Canvas canvas, RectF rect, float rad, boolean haveStroke, Paint fillPaint, Paint strokePaint) {
        if (!smoothRound) {
            canvas.drawRoundRect(rect, rad, rad, fillPaint);
        } else {
            Path path = OplusRoundRectUtil.getInstance().getPath(rect, rad);
            canvas.drawPath(path, fillPaint);
        }
        if (haveStroke) {
            if (!smoothRound) {
                canvas.drawRoundRect(rect, rad, rad, strokePaint);
            } else {
                Path path2 = OplusRoundRectUtil.getInstance().getPath(rect, rad);
                canvas.drawPath(path2, strokePaint);
            }
        }
    }

    @Override // android.drawable.IOplusGradientHooks
    public void drawRoundRect(boolean smoothRound, boolean isSmooth, Canvas canvas, RectF rect, float rad, float weight, boolean haveStroke, Paint fillPaint, Paint strokePaint) {
        if (!smoothRound) {
            if (this.mIsSmoothOn && isSmooth) {
                canvas.getWrapper().getExtImpl().drawSmoothRoundRect(rect.left, rect.top, rect.right, rect.bottom, rad, rad, fillPaint, weight);
            } else {
                canvas.drawRoundRect(rect, rad, rad, fillPaint);
            }
        } else {
            Path path = OplusRoundRectUtil.getInstance().getPath(rect, rad);
            canvas.drawPath(path, fillPaint);
        }
        if (haveStroke) {
            if (!smoothRound) {
                if (this.mIsSmoothOn && isSmooth) {
                    canvas.getWrapper().getExtImpl().drawSmoothRoundRect(rect.left, rect.top, rect.right, rect.bottom, rad, rad, strokePaint, weight);
                    return;
                } else {
                    canvas.drawRoundRect(rect, rad, rad, strokePaint);
                    return;
                }
            }
            Path path2 = OplusRoundRectUtil.getInstance().getPath(rect, rad);
            canvas.drawPath(path2, strokePaint);
        }
    }
}
