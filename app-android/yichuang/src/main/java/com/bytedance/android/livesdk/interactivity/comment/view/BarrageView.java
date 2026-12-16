package com.bytedance.android.livesdk.interactivity.comment.view;

import android.animation.Animator;
import android.content.Context;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.RelativeLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BarrageView extends RelativeLayout {
    View a;
    View b;
    View c;
    View d;
    Animation e;
    private boolean f;
    private boolean g;

    public BarrageView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.f = false;
        this.g = false;
        a();
    }

    private void a() {
        inflate((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), getLayoutId(), this);
        this.a = findViewById(ZeusTransformUtils.mapRes(R.id.danmu_input_layout, "id", "danmu_input_layout"));
        this.b = findViewById(ZeusTransformUtils.mapRes(R.id.danmu_input, "id", "danmu_input"));
        this.c = findViewById(ZeusTransformUtils.mapRes(R.id.danmu_input_loading, "id", "danmu_input_loading"));
        this.d = findViewById(ZeusTransformUtils.mapRes(R.id.danmu_input_loading_back, "id", "danmu_input_loading_back"));
    }

    private int getLayoutId() {
        if (com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            return ZeusTransformUtils.mapRes(R.layout.ttlive_view_barrage_rtl, "layout", "ttlive_view_barrage_rtl");
        }
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_barrage, "layout", "ttlive_view_barrage");
    }

    public View getDanmuContainer() {
        return this.a;
    }

    public View getDanmuInput() {
        return this.b;
    }

    public void a(boolean z) {
        if (this.f || this.g) {
            return;
        }
        if (com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            g(z);
        } else {
            f(z);
        }
    }

    public void b(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
        this.d.setVisibility(z ? 0 : 8);
        this.b.setVisibility(z ? 4 : 0);
        if (z) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            this.e = rotateAnimation;
            rotateAnimation.setRepeatCount(-1);
            this.e.setDuration(400L);
            this.c.startAnimation(this.e);
            return;
        }
        this.c.clearAnimation();
        this.e = null;
    }

    private void f(boolean z) {
        this.b.setSelected(true);
        if (z) {
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.a.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).startTransition(100);
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.b.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).startTransition(100);
            this.b.animate().translationXBy(UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 18.0f)).setDuration(100L).start();
        } else {
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.a.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).startTransition(0);
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.b.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).startTransition(0);
            this.b.setTranslationX(UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 18.0f));
        }
    }

    public void c(boolean z) {
        this.b.setSelected(false);
        if (z) {
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.a.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).reverseTransition(100);
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.b.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).reverseTransition(100);
            this.b.animate().translationXBy(-UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 18.0f)).setDuration(100L).start();
        } else {
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.a.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).reverseTransition(0);
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.b.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).reverseTransition(0);
            this.b.setTranslationX(0.0f);
        }
    }

    private void g(boolean z) {
        this.b.setSelected(true);
        if (z) {
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.a.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).startTransition(100);
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.b.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).startTransition(100);
            this.b.animate().setListener(new Animator.AnimatorListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.view.BarrageView.1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    BarrageView.this.f = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    BarrageView.this.f = false;
                }
            }).translationXBy(UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), -18.0f)).setDuration(100L).start();
        } else {
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.a.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).startTransition(0);
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.b.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).startTransition(0);
            this.b.setTranslationX(UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), -18.0f));
        }
    }

    public void d(boolean z) {
        this.b.setSelected(false);
        if (z) {
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.a.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).reverseTransition(100);
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.b.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).reverseTransition(100);
            this.b.animate().setListener(new Animator.AnimatorListener() { // from class: com.bytedance.android.livesdk.interactivity.comment.view.BarrageView.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    BarrageView.this.g = true;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    BarrageView.this.g = false;
                    BarrageView.this.b.setTranslationX(0.0f);
                }
            }).translationXBy(UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 18.0f)).setDuration(100L).start();
        } else {
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.a.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).reverseTransition(0);
            ((TransitionDrawable) ZeusTransformUtils.preCheckCast(this.b.getBackground(), TransitionDrawable.class, "com.byted.broadcast.lite")).reverseTransition(0);
            this.b.setTranslationX(0.0f);
        }
    }

    public void e(boolean z) {
        if (this.f || this.g) {
            return;
        }
        b(false);
        if (com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            d(z);
        } else {
            c(z);
        }
    }
}
