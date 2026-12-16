package com.bytedance.android.livesdk.chatroom.ui.pullrefresh;

import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.view.animation.Animation;
import androidx.appcompat.widget.AppCompatImageView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CircleImageView.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
class a extends AppCompatImageView {
    int a;
    private Animation.AnimationListener b;
    private boolean c;

    private boolean a() {
        return Build.VERSION.SDK_INT >= 21;
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.a * 2), getMeasuredHeight() + (this.a * 2));
    }

    public void a(Animation.AnimationListener animationListener) {
        this.b = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
    }

    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.b;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.b;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    public void setBackgroundColor(int i) {
        if (ZeusTransformUtils.instanceOf(getBackground(), ShapeDrawable.class)) {
            ((ShapeDrawable) ZeusTransformUtils.preCheckCast(getBackground(), ShapeDrawable.class, "com.byted.broadcast.lite")).getPaint().setColor(i);
        }
    }

    public void draw(Canvas canvas) {
        if (this.c) {
            return;
        }
        super.draw(canvas);
    }
}
