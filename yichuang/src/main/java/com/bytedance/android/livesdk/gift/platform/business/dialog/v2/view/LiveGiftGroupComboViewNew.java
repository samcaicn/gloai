package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.GroupWaveAnimationView;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveGiftGroupComboViewNew extends FrameLayout {
    private Context a;
    private LottieAnimationView b;
    private int c;
    private AnimatorSet d;
    private Animator.AnimatorListener e;
    private LottieAnimationView f;
    private GroupWaveAnimationView g;

    static /* synthetic */ void a(LiveGiftGroupComboViewNew liveGiftGroupComboViewNew, Runnable runnable) {
        liveGiftGroupComboViewNew.c((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    public LiveGiftGroupComboViewNew(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveGiftGroupComboViewNew(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r4 = 0
            r2.c = r4
            android.content.Context r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r3, r1)
            r2.a = r3
            r2.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftGroupComboViewNew.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void b() {
        ZeusTransformUtils.inflate(this.a, ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_group_combo_view, "layout", "ttlive_base_gift_group_combo_view"), this, "com.byted.broadcast.lite");
        this.b = (LottieAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.combo_bg, "id", "combo_bg")), LottieAnimationView.class, "com.byted.broadcast.lite");
        this.f = (LottieAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.dot_anim, "id", "dot_anim")), LottieAnimationView.class, "com.byted.broadcast.lite");
        this.g = (GroupWaveAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.wave_anim, "id", "wave_anim")), GroupWaveAnimationView.class, "com.byted.broadcast.lite");
        this.b.setAnimation("ttlive_gift_group_combo_button.json");
        this.f.setAnimation("ttlive_gift_group_dot.json");
        this.b.loop(false);
        this.f.loop(true);
    }

    public void a(Runnable runnable) {
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        this.b.setVisibility(0);
        if (this.c == 0) {
            b(runnable2);
        } else {
            d(new Runnable() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.-$$Lambda$LiveGiftGroupComboViewNew$rMCpmtp9tnUolrZZuKO0duiVO1I
                @Override // java.lang.Runnable
                public final void run() {
                    LiveGiftGroupComboViewNew.this.e(runnable2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Runnable runnable) {
        c((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    private void b(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        c();
        this.c = 1;
        this.d = new AnimatorSet();
        this.d.playTogether(ObjectAnimator.ofFloat(this, "scaleX", 0.9f, 1.1f, 1.0f), ObjectAnimator.ofFloat(this, "scaleY", 0.9f, 1.1f, 1.0f));
        this.d.setDuration(300L);
        if (Build.VERSION.SDK_INT >= 21) {
            this.d.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
        }
        this.d.addListener(new com.bytedance.android.livesdk.gift.platform.core.ui.a(this, runnable2) { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftGroupComboViewNew.1
            final /* synthetic */ Runnable a;
            final /* synthetic */ LiveGiftGroupComboViewNew b;

            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = runnable3;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                LiveGiftGroupComboViewNew.a(this.b, this.a);
            }
        });
        this.d.start();
        this.g.a();
        LottieAnimationView lottieAnimationView = this.f;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            this.f.playAnimation();
        }
    }

    private void c(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        c();
        this.c = 2;
        this.b.setSpeed(1.0f);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener(this, runnable2) { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftGroupComboViewNew.2
            final /* synthetic */ Runnable a;
            final /* synthetic */ LiveGiftGroupComboViewNew b;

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
                this.a.run();
                this.b.g.b();
                this.b.c = 0;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.b.c = 0;
            }
        };
        this.e = animatorListener;
        this.b.addAnimatorListener(animatorListener);
        this.b.playAnimation();
    }

    private void d(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        c();
        this.c = 1;
        this.d = new AnimatorSet();
        this.d.playTogether(ObjectAnimator.ofFloat(this, "scaleX", 1.0f, 0.95f, 1.0f), ObjectAnimator.ofFloat(this, "scaleY", 1.0f, 0.95f, 1.0f));
        this.d.setDuration(200L);
        if (Build.VERSION.SDK_INT >= 21) {
            this.d.setInterpolator(new PathInterpolator(0.42f, 0.0f, 0.58f, 1.0f));
        }
        this.d.addListener(new com.bytedance.android.livesdk.gift.platform.core.ui.a(this, runnable2) { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftGroupComboViewNew.3
            final /* synthetic */ Runnable a;
            final /* synthetic */ LiveGiftGroupComboViewNew b;

            {
                Runnable runnable3 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable2, Runnable.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = runnable3;
            }

            @Override // com.bytedance.android.livesdk.gift.platform.core.ui.a, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.a.run();
            }
        });
        this.d.start();
        this.b.setSpeed(-20.0f);
        this.e = new Animator.AnimatorListener() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.LiveGiftGroupComboViewNew.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        };
        this.g.a();
        this.b.addAnimatorListener(this.e);
    }

    private void c() {
        Animator.AnimatorListener animatorListener;
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.d.removeAllListeners();
            this.d.cancel();
        }
        this.d = null;
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView == null || (animatorListener = this.e) == null) {
            return;
        }
        lottieAnimationView.removeAnimatorListener(animatorListener);
        this.e = null;
    }

    public void a() {
        c();
        LottieAnimationView lottieAnimationView = this.f;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
        }
        GroupWaveAnimationView groupWaveAnimationView = this.g;
        if (groupWaveAnimationView != null) {
            groupWaveAnimationView.b();
        }
        this.c = 0;
    }
}
