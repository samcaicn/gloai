package com.luxin.yichuang.view;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RotatableFrameLayout extends FrameLayout {
    public Matrix a;
    public Matrix b;
    public float[] c;
    public boolean d;

    public RotatableFrameLayout(Context context) {
        super(context);
        this.a = new Matrix();
        this.b = new Matrix();
        this.c = new float[2];
        this.d = false;
        a();
    }

    public final void a() {
        setClickable(true);
    }

    public final MotionEvent b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int pointerCount = motionEvent.getPointerCount();
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i = 0; i < pointerCount; i++) {
            pointerPropertiesArr[i] = new MotionEvent.PointerProperties();
            pointerCoordsArr[i] = new MotionEvent.PointerCoords();
            motionEvent.getPointerProperties(i, pointerPropertiesArr[i]);
            motionEvent.getPointerCoords(i, pointerCoordsArr[i]);
            float[] fArr = this.c;
            fArr[0] = pointerCoordsArr[i].x;
            fArr[1] = pointerCoordsArr[i].y;
            this.b.mapPoints(fArr);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i];
            float[] fArr2 = this.c;
            pointerCoords.x = fArr2[0];
            pointerCoordsArr[i].y = fArr2[1];
        }
        return MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), action, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
    }

    public final void c() {
        this.a.reset();
        this.d = false;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            float pivotX = getPivotX();
            float pivotY = getPivotY();
            this.a.postTranslate(-pivotX, -pivotY);
            this.a.postRotate(rotation);
            this.a.postTranslate(pivotX, pivotY);
            this.a.invert(this.b);
            this.d = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        c();
        if (!this.d) {
            return super.dispatchTouchEvent(motionEvent);
        }
        MotionEvent b = b(motionEvent);
        if (b != null) {
            boolean dispatchTouchEvent = super.dispatchTouchEvent(b);
            b.recycle();
            return dispatchTouchEvent;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public RotatableFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Matrix();
        this.b = new Matrix();
        this.c = new float[2];
        this.d = false;
        a();
    }

    public RotatableFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Matrix();
        this.b = new Matrix();
        this.c = new float[2];
        this.d = false;
        a();
    }
}
