package com.faceunity.fulivedemo.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.example.faceunitytest.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class CameraFocus extends AppCompatImageView {
    private static final String TAG = CameraFocus.class.getSimpleName();
    private int mHeight;
    private float mRawX;
    private float mRawY;
    private float mScale;
    private ValueAnimator mSizeAnimator;
    private int mWidth;

    public CameraFocus(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void showCameraFocusLayout(float f2) {
        int i = (int) (this.mRawX - (r0 / 2));
        int i2 = (int) (this.mRawY - (r5 / 2));
        layout(i, i2, ((int) (this.mWidth * f2)) + i, ((int) (this.mHeight * f2)) + i2);
    }

    public void showCameraFocus(float f2, float f3) {
        ValueAnimator valueAnimator = this.mSizeAnimator;
        if (valueAnimator == null) {
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, this.mScale).setDuration(300L);
            this.mSizeAnimator = duration;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.faceunity.fulivedemo.ui.CameraFocus.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    CameraFocus.this.showCameraFocusLayout(((Float) valueAnimator2.getAnimatedValue()).floatValue());
                }
            });
        } else if (valueAnimator.isRunning()) {
            this.mSizeAnimator.end();
        }
        this.mRawX = f2;
        this.mRawY = f3;
        this.mSizeAnimator.start();
    }

    public CameraFocus(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CameraFocus(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.camera_focus);
        int i2 = R.styleable.camera_focus_focus_width;
        Resources resources = context.getResources();
        int i3 = R.dimen.x150;
        this.mWidth = obtainStyledAttributes.getDimensionPixelSize(i2, resources.getDimensionPixelSize(i3));
        this.mHeight = obtainStyledAttributes.getDimensionPixelSize(R.styleable.camera_focus_focus_height, context.getResources().getDimensionPixelSize(i3));
        this.mScale = obtainStyledAttributes.getFloat(R.styleable.camera_focus_focus_scale, 0.666f);
        obtainStyledAttributes.recycle();
    }
}
