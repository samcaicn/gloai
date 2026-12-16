package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveGiftComboView extends FrameLayout {
    private Context a;
    private View b;
    private View c;
    private AnimatorSet d;
    private boolean e;
    private long f;

    public LiveGiftComboView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveGiftComboView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            r4 = 3000(0xbb8, double:1.482E-320)
            r2.f = r4
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            r2.a = r3
            r2.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftComboView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a() {
        ZeusTransformUtils.inflate(this.a, ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_combo_view, "layout", "ttlive_base_gift_combo_view"), this, "com.byted.broadcast.lite");
        this.b = findViewById(ZeusTransformUtils.mapRes(R.id.combo_bg, "id", "combo_bg"));
        this.c = findViewById(ZeusTransformUtils.mapRes(R.id.combo_title, "id", "combo_title"));
    }

    public void setCountDownTime(long j) {
        this.f = j;
    }

    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.d.cancel();
            this.d.removeAllListeners();
            this.d = null;
        }
        this.d = new AnimatorSet();
        this.d.playTogether(ObjectAnimator.ofFloat(this.c, "alpha", 0.0f, 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.b, "scaleX", 0.0f, 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.b, "scaleY", 0.0f, 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.b, "alpha", 0.0f, 1.0f).setDuration(200L), ObjectAnimator.ofFloat(this.b, "rotation", 0.0f, 360.0f).setDuration(this.f));
        this.d.addListener(new Animator.AnimatorListener(this, runnable2) { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftComboView.1
            final /* synthetic */ Runnable a;
            final /* synthetic */ LiveGiftComboView b;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = runnable3;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (this.b.e) {
                    return;
                }
                Runnable runnable3 = this.a;
                if (runnable3 != null) {
                    runnable3.run();
                }
                this.b.c.setVisibility(8);
                this.b.b.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.b.e = true;
            }
        });
        this.e = false;
        this.d.start();
        this.c.setVisibility(0);
        this.b.setVisibility(0);
    }

    public void b(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.d.cancel();
            this.d.removeAllListeners();
            this.d = null;
        }
        this.b.setAlpha(1.0f);
        this.c.setAlpha(1.0f);
        this.d = new AnimatorSet();
        this.d.playTogether(ObjectAnimator.ofFloat(this.c, "scaleX", 1.0f, 0.9f, 1.0f).setDuration(133L), ObjectAnimator.ofFloat(this.c, "scaleY", 1.0f, 0.9f, 1.0f).setDuration(133L), ObjectAnimator.ofFloat(this.b, "scaleX", 1.0f, 0.9f, 1.0f).setDuration(133L), ObjectAnimator.ofFloat(this.b, "scaleY", 1.0f, 0.9f, 1.0f).setDuration(133L), ObjectAnimator.ofFloat(this.b, "rotation", 0.0f, 360.0f).setDuration(this.f));
        this.d.addListener(new Animator.AnimatorListener(this, runnable2) { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftComboView.2
            final /* synthetic */ Runnable a;
            final /* synthetic */ LiveGiftComboView b;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = runnable3;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (this.b.e) {
                    return;
                }
                Runnable runnable3 = this.a;
                if (runnable3 != null) {
                    runnable3.run();
                }
                this.b.c.setVisibility(8);
                this.b.b.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.b.e = true;
            }
        });
        this.e = false;
        this.d.start();
        this.c.setVisibility(0);
        this.b.setVisibility(0);
    }
}
