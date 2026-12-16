package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.luxin.yichuang.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DragAndZoomView extends View implements View.OnTouchListener {
    public Bitmap a;

    public DragAndZoomView(Context context) {
        super(context);
    }

    public final void a() {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = ((BitmapDrawable) getResources().getDrawable(R.drawable.demo_icon_bailiang6)).getBitmap();
        this.a = bitmap;
        canvas.drawBitmap(bitmap, new Matrix(), new Paint());
        getLayoutParams().width = this.a.getWidth();
        getLayoutParams().height = this.a.getHeight();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return false;
    }

    public DragAndZoomView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DragAndZoomView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }
}
