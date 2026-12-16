package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.CountDownTimer;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class CountDownView extends FrameLayout {
    private Animation a;
    private TextView b;
    private TextView c;
    private a d;
    private int e;
    private boolean f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CountDownView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            r3 = 0
            r2.f = r3
            r2.a(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.CountDownView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public void setSubText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.c == null) {
            TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            this.c = textView;
            textView.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_s5, "color", "ttlive_core_hs_s5")));
            this.c.setTextSize(15.0f);
            this.c.setGravity(17);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 20.0f);
            addView(this.c, layoutParams);
        }
        this.c.setVisibility(0);
        this.c.setText(str);
    }

    private void a(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).obtainStyledAttributes((AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), R.styleable.CountDownView, i, 0);
        this.e = obtainStyledAttributes.getInteger(ZeusTransformUtils.mapRes(R.styleable.CountDownView_count_down, "styleable", "CountDownView_count_down"), 4000);
        obtainStyledAttributes.recycle();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.b = textView;
        textView.setTextColor(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_core_hs_s5, "color", "ttlive_core_hs_s5")));
        this.b.setTextSize(60.0f);
        this.b.setGravity(17);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(this.b, layoutParams);
        this.a = AnimationUtils.loadAnimation(context, ZeusTransformUtils.mapRes(R.anim.ttlive_count_down, "anim", "ttlive_count_down"));
    }

    public void setCountDownListener(a aVar) {
        this.d = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void setNeedAccessibility(boolean z) {
        this.f = z;
    }

    public void a() {
        new CountDownTimer(this.e, 1000L) { // from class: com.bytedance.android.livesdk.chatroom.widget.CountDownView.1
            private boolean b = true;

            @Override // android.os.CountDownTimer
            public void onTick(long j) {
                CharSequence text;
                long j2 = j / 1000;
                CountDownView.this.b.setText(String.valueOf(j2));
                if (CountDownView.this.f) {
                    if (this.b) {
                        text = "倒计时" + ((Object) CountDownView.this.b.getText());
                    } else {
                        text = CountDownView.this.b.getText();
                    }
                    this.b = false;
                    CountDownView.this.b.announceForAccessibility(text);
                }
                if (j2 < 2) {
                    CountDownView.this.a.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.CountDownView.1.1
                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation) {
                            CountDownView.this.setVisibility(8);
                        }
                    });
                }
                CountDownView.this.a.reset();
                CountDownView.this.b.startAnimation(CountDownView.this.a);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                CountDownView.this.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.widget.CountDownView.1.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(CountDownView.this.getParent(), ViewGroup.class, "com.byted.broadcast.lite");
                        if (viewGroup != null) {
                            viewGroup.removeView(CountDownView.this);
                        }
                    }
                });
                if (CountDownView.this.d != null) {
                    CountDownView.this.d.a();
                }
            }
        }.start();
    }
}
