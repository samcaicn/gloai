package com.faceunity.fulivedemo.ui.seekbar.internal.drawable;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.NonNull;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class TrackOvalDrawable extends StateDrawable {
    private RectF mRectF;

    public TrackOvalDrawable(@NonNull ColorStateList colorStateList) {
        super(colorStateList);
        this.mRectF = new RectF();
    }

    @Override // com.faceunity.fulivedemo.ui.seekbar.internal.drawable.StateDrawable
    public void doDraw(Canvas canvas, Paint paint) {
        this.mRectF.set(getBounds());
        canvas.drawOval(this.mRectF, paint);
    }
}
