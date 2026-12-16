package com.oplus.graphics;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.oplus.view.OplusSmoothRoundedManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusCanvas {
    private static final String TAG = "OplusCanvas";
    private final Canvas mCanvas;
    private final boolean mIsSmoothOn = OplusSmoothRoundedManager.isSmoothRadiusOn();

    public OplusCanvas(Canvas canvas) {
        this.mCanvas = canvas;
    }

    public void drawSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, Paint paint, float weight) {
        if (this.mIsSmoothOn) {
            this.mCanvas.getWrapper().getExtImpl().drawSmoothRoundRect(left, top, right, bottom, rx, ry, paint, weight);
        } else {
            this.mCanvas.drawRoundRect(left, top, right, bottom, rx, ry, paint);
        }
    }

    public void drawSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, Paint paint) {
        if (this.mIsSmoothOn) {
            this.mCanvas.getWrapper().getExtImpl().drawSmoothRoundRect(left, top, right, bottom, rx, ry, paint);
        } else {
            this.mCanvas.drawRoundRect(left, top, right, bottom, rx, ry, paint);
        }
    }

    public void drawSmoothRoundRect(RectF rect, float rx, float ry, Paint paint, float weight) {
        drawSmoothRoundRect(rect.left, rect.top, rect.right, rect.bottom, rx, ry, paint, weight);
    }

    public void drawSmoothRoundRect(RectF rect, float rx, float ry, Paint paint) {
        drawSmoothRoundRect(rect.left, rect.top, rect.right, rect.bottom, rx, ry, paint);
    }
}
