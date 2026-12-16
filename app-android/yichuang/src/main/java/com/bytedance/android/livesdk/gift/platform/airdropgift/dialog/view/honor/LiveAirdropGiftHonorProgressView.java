package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveAirdropGiftHonorProgressView extends View {
    public float a;
    private GradientDrawable b;
    private GradientDrawable c;
    private GradientDrawable d;
    private ClipDrawable e;
    private float f;
    private float g;
    private ArrayList<ValueAnimator> h;
    private ValueAnimator i;
    private float j;
    private a k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    interface a {
        void callback(float f);
    }

    public LiveAirdropGiftHonorProgressView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.f = 0.0f;
        this.h = new ArrayList<>();
        b();
    }

    private void b() {
        c();
        e();
        d();
    }

    public void setProgressAnimatorFinishCallBack(a aVar) {
        this.k = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    public void a(float f, boolean z) {
        if (z) {
            float f2 = this.a;
            if (f != f2) {
                a(f2, f);
                this.a = Math.min(f, 1.0f);
                postInvalidate();
            }
        }
        this.j = f;
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.h.clear();
        this.a = Math.min(f, 1.0f);
        postInvalidate();
    }

    public void a(float f) {
        float f2 = this.a;
        this.g = f + f2 <= 1.0f ? f + f2 : 1.0f;
        this.f = f;
        postInvalidate();
    }

    public void a() {
        this.f = 0.0f;
        postInvalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        ClipDrawable clipDrawable;
        super.onDraw(canvas);
        this.b.setCornerRadius(getHeight() / 2.0f);
        this.b.setBounds(0, 0, getWidth(), getHeight());
        this.c.setBounds(getHighlightMargin(), getHighlightMargin(), ((int) (getHighlightWidth() * this.j)) + getHighlightMargin(), getHighlightMargin() + getHighlightHeight());
        this.c.setCornerRadius(getHighlightHeight() / 2.0f);
        this.d.setBounds(0, 0, (int) (getWidth() * this.g), getHeight());
        this.d.setCornerRadius(getHeight() / 2.0f);
        ClipDrawable clipDrawable2 = this.e;
        if (clipDrawable2 != null) {
            clipDrawable2.setBounds(getHighlightMargin(), getHighlightMargin(), getHighlightWidth() + getHighlightMargin(), getHighlightMargin() + getHighlightHeight());
            this.e.setLevel((int) (this.g * 10000.0f));
        }
        this.b.draw(canvas);
        if (this.f > 0.0f) {
            if (((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.gift.util.a.c().b(GiftConfigKey.KEY_CORE_HONOR_VIEW_USE_PIC, false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (clipDrawable = this.e) != null) {
                clipDrawable.draw(canvas);
            } else {
                this.d.draw(canvas);
            }
        }
        this.c.draw(canvas);
    }

    private int getHighlightWidth() {
        return getWidth() - (an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_honor_level_progress_highlight_margin, "dimen", "ttlive_gift_honor_level_progress_highlight_margin")) * 2);
    }

    private int getHighlightMargin() {
        return an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_honor_level_progress_highlight_margin, "dimen", "ttlive_gift_honor_level_progress_highlight_margin"));
    }

    private int getHighlightHeight() {
        return an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_honor_level_progress_highlight_height, "dimen", "ttlive_gift_honor_level_progress_highlight_height"));
    }

    private void c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.b = gradientDrawable;
        gradientDrawable.setShape(0);
        this.b.setColor(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_level_honor_progress_background, "color", "ttlive_level_honor_progress_background")));
    }

    private void d() {
        Drawable c = an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_honor_progress_highlight, "drawable", "ttlive_bg_honor_progress_highlight"));
        if (ZeusTransformUtils.instanceOf(c, GradientDrawable.class)) {
            this.c = (GradientDrawable) ZeusTransformUtils.preCheckCast(c, GradientDrawable.class, "com.byted.broadcast.lite");
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.c = gradientDrawable;
        gradientDrawable.setColor(Color.parseColor("#face15"));
        this.c.setShape(0);
    }

    private void e() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.d = gradientDrawable;
        gradientDrawable.setShape(0);
        this.d.setColor(Color.parseColor("#55ffffff"));
        Drawable c = an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_honor_progress_add, "drawable", "ttlive_bg_honor_progress_add"));
        if (ZeusTransformUtils.instanceOf(c, ClipDrawable.class)) {
            this.e = (ClipDrawable) ZeusTransformUtils.preCheckCast(c, ClipDrawable.class, "com.byted.broadcast.lite");
        }
    }

    private void a(float f, final float f2) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
        ofFloat.setDuration(500L);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.-$$Lambda$LiveAirdropGiftHonorProgressView$uKTbXFsjR4XhSaRKy1PS8cISn8k
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LiveAirdropGiftHonorProgressView.this.a(valueAnimator);
            }
        });
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.LiveAirdropGiftHonorProgressView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (LiveAirdropGiftHonorProgressView.this.k != null) {
                    LiveAirdropGiftHonorProgressView.this.k.callback(f2);
                }
                if (LiveAirdropGiftHonorProgressView.this.h.isEmpty()) {
                    return;
                }
                LiveAirdropGiftHonorProgressView liveAirdropGiftHonorProgressView = LiveAirdropGiftHonorProgressView.this;
                liveAirdropGiftHonorProgressView.i = (ValueAnimator) ZeusTransformUtils.preCheckCast(liveAirdropGiftHonorProgressView.h.remove(0), ValueAnimator.class, "com.byted.broadcast.lite");
                LiveAirdropGiftHonorProgressView.this.i.start();
            }
        });
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            this.i = ofFloat;
            ofFloat.start();
        } else {
            this.h.add(ofFloat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        float floatValue = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue();
        this.j = floatValue;
        float f = this.f;
        if (f > 0.0f) {
            this.g = floatValue + f <= 1.0f ? floatValue + f : 1.0f;
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.i.removeAllUpdateListeners();
            this.i.removeAllListeners();
        }
    }
}
