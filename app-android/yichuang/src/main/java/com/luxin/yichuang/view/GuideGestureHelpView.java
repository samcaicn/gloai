package com.luxin.yichuang.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.luxin.yichuang.R;
import com.meicam.sdk.NvsMakeupEffectInfo;
import glide.r_.a.r.c;
import glide.w_.a.m.a;
import glide.w_.a.m.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class GuideGestureHelpView extends RelativeLayout {
    public c a;
    public float b;

    @BindView(R.id.ll_left)
    public LinearLayout llLeft;

    @BindView(R.id.ll_right)
    public LinearLayout llRight;

    public GuideGestureHelpView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        if (action == 0) {
            this.b = motionEvent.getX();
            motionEvent.getY();
        } else if (action == 1 || action == 3) {
            a.b("aaae", "onTouchEvent_MotionEvent.ACTION_DOWN");
            if (Math.abs(this.b - motionEvent.getX()) > 10.0f) {
                if (this.b < motionEvent.getX()) {
                    if (this.llLeft.getVisibility() == 0) {
                        b.f("请按箭头指示向左滑动");
                    }
                    if (this.a != null && this.llRight.getVisibility() == 0) {
                        this.llLeft.setVisibility(0);
                        this.llRight.setVisibility(8);
                        this.a.a(2);
                        setVisibility(8);
                    }
                } else {
                    if (this.llRight.getVisibility() == 0) {
                        b.f("请按箭头指示向右滑动");
                    }
                    if (this.a != null && this.llLeft.getVisibility() == 0) {
                        this.llLeft.setVisibility(8);
                        this.llRight.setVisibility(0);
                        this.a.a(1);
                    }
                }
                a.b("aaae", "if (Math.abs(startY - event.getY()) > 10) {");
            }
        }
        return true;
    }

    public void setOnLeftOrRightCallback(c cVar) {
        this.a = cVar;
    }

    public GuideGestureHelpView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public GuideGestureHelpView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ButterKnife.bind(this, LayoutInflater.from(context).inflate(R.layout.view_guide_gesture_help, (ViewGroup) this, true));
    }
}
