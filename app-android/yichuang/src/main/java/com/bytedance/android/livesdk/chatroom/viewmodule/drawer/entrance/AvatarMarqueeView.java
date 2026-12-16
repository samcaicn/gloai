package com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.facebook.drawee.e.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.x;

/* compiled from: AvatarMarqueeView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u0017\u001a\u00020\u00182\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015J\b\u0010\u001a\u001a\u00020\u000eH\u0002J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\u0018\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0014J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u0018H\u0002J\u0006\u0010\"\u001a\u00020\u0018J\u000e\u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\u0013R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/AvatarMarqueeView;", "Landroid/widget/RelativeLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mAnimatorSet", "Landroid/animation/AnimatorSet;", "mAvatarIndex", "mAvatarSize", "mAvatarView1", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mAvatarView2", "mAvatarView3", "mAvatarView4", "mIsNeedToStop", "", "mUrlList", "", "", "bindUrls", "", "urlList", "buildAvatarView", "doStartAnim", "getChildDrawingOrder", "childCount", "i", "getCustomPathInterpolator", "Landroid/view/animation/Interpolator;", "resetViews", "startAnim", "stopAnim", "isForceStop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AvatarMarqueeView extends RelativeLayout {
    private HSImageView a;
    private HSImageView b;
    private HSImageView c;
    private HSImageView d;
    private int e;
    private AnimatorSet f;
    private boolean g;
    private List<String> h;
    private int i;

    public AvatarMarqueeView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int childCount, int i) {
        return (childCount - i) - 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AvatarMarqueeView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            com.bytedance.android.live.core.widget.HSImageView r3 = r2.c()
            r2.a = r3
            com.bytedance.android.live.core.widget.HSImageView r3 = r2.c()
            r2.b = r3
            com.bytedance.android.live.core.widget.HSImageView r3 = r2.c()
            r2.c = r3
            com.bytedance.android.live.core.widget.HSImageView r3 = r2.c()
            r2.d = r3
            r3 = 16
            int r3 = com.bytedance.android.live.core.utils.ay.b(r3)
            r2.e = r3
            r3 = 1
            r2.setChildrenDrawingOrderEnabled(r3)
            com.bytedance.android.live.core.widget.HSImageView r3 = r2.a
            java.lang.Class<android.view.View> r4 = android.view.View.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.view.View r3 = (android.view.View) r3
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            int r5 = r2.e
            r4.<init>(r5, r5)
            r5 = 9
            int r5 = com.bytedance.android.live.core.utils.ay.b(r5)
            r4.leftMargin = r5
            java.lang.Class<android.view.ViewGroup$LayoutParams> r5 = android.view.ViewGroup.LayoutParams.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.view.ViewGroup$LayoutParams r4 = (android.view.ViewGroup.LayoutParams) r4
            r2.addView(r3, r4)
            com.bytedance.android.live.core.widget.HSImageView r3 = r2.b
            java.lang.Class<android.view.View> r4 = android.view.View.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.view.View r3 = (android.view.View) r3
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            int r5 = r2.e
            r4.<init>(r5, r5)
            r5 = 18
            int r5 = com.bytedance.android.live.core.utils.ay.b(r5)
            r4.leftMargin = r5
            java.lang.Class<android.view.ViewGroup$LayoutParams> r5 = android.view.ViewGroup.LayoutParams.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.view.ViewGroup$LayoutParams r4 = (android.view.ViewGroup.LayoutParams) r4
            r2.addView(r3, r4)
            com.bytedance.android.live.core.widget.HSImageView r3 = r2.c
            java.lang.Class<android.view.View> r4 = android.view.View.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.view.View r3 = (android.view.View) r3
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            int r5 = r2.e
            r4.<init>(r5, r5)
            r5 = 27
            int r5 = com.bytedance.android.live.core.utils.ay.b(r5)
            r4.leftMargin = r5
            java.lang.Class<android.view.ViewGroup$LayoutParams> r5 = android.view.ViewGroup.LayoutParams.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.view.ViewGroup$LayoutParams r4 = (android.view.ViewGroup.LayoutParams) r4
            r2.addView(r3, r4)
            com.bytedance.android.live.core.widget.HSImageView r3 = r2.d
            java.lang.Class<android.view.View> r4 = android.view.View.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            android.view.View r3 = (android.view.View) r3
            android.widget.RelativeLayout$LayoutParams r4 = new android.widget.RelativeLayout$LayoutParams
            int r5 = r2.e
            r4.<init>(r5, r5)
            r5 = 36
            int r5 = com.bytedance.android.live.core.utils.ay.b(r5)
            r4.leftMargin = r5
            java.lang.Class<android.view.ViewGroup$LayoutParams> r5 = android.view.ViewGroup.LayoutParams.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.view.ViewGroup$LayoutParams r4 = (android.view.ViewGroup.LayoutParams) r4
            r2.addView(r3, r4)
            com.bytedance.android.live.core.widget.HSImageView r3 = r2.d
            r4 = 0
            r3.setAlpha(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.AvatarMarqueeView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ AvatarMarqueeView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    public final void a(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.h = list2;
        if (list2 == null || list2.size() < 3) {
            return;
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(this.a, ImageView.class, "com.byted.broadcast.lite");
        ImageModel genBy = ImageModel.genBy((String) ZeusTransformUtils.preCheckCast(list2.get(this.i % list2.size()), String.class, "com.byted.broadcast.lite"));
        int i = this.e;
        l.b(imageView, genBy, i, i, ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
        ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(this.b, ImageView.class, "com.byted.broadcast.lite");
        ImageModel genBy2 = ImageModel.genBy((String) ZeusTransformUtils.preCheckCast(list2.get((this.i + 1) % list2.size()), String.class, "com.byted.broadcast.lite"));
        int i2 = this.e;
        l.b(imageView2, genBy2, i2, i2, ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
        ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(this.c, ImageView.class, "com.byted.broadcast.lite");
        ImageModel genBy3 = ImageModel.genBy((String) ZeusTransformUtils.preCheckCast(list2.get((this.i + 2) % list2.size()), String.class, "com.byted.broadcast.lite"));
        int i3 = this.e;
        l.b(imageView3, genBy3, i3, i3, ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
        ImageView imageView4 = (ImageView) ZeusTransformUtils.preCheckCast(this.d, ImageView.class, "com.byted.broadcast.lite");
        ImageModel genBy4 = ImageModel.genBy((String) ZeusTransformUtils.preCheckCast(list2.get((this.i + 3) % list2.size()), String.class, "com.byted.broadcast.lite"));
        int i4 = this.e;
        l.b(imageView4, genBy4, i4, i4, ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
    }

    public final void a() {
        this.g = false;
        b();
    }

    public final void a(boolean z) {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.g = true;
        if (z) {
            AnimatorSet animatorSet = this.f;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        if (this.g) {
            return;
        }
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        int b2 = ay.b(9);
        float x = this.b.getX() - this.a.getX();
        float x2 = this.c.getX() - this.b.getX();
        float x3 = this.d.getX() - this.c.getX();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(450L);
        kotlin.jvm.internal.l.b(duration, "anim1");
        duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(getCustomPathInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        duration.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(b2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(450L);
        kotlin.jvm.internal.l.b(duration2, "anim2");
        duration2.setStartDelay(150L);
        duration2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(getCustomPathInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        duration2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(x, x2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        ValueAnimator duration3 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(450L);
        kotlin.jvm.internal.l.b(duration3, "anim3");
        duration3.setStartDelay(300L);
        duration3.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(getCustomPathInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        duration3.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new d(x3), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether((Animator) ZeusTransformUtils.preCheckCast(duration, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(duration2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(duration3, Animator.class, "com.byted.broadcast.lite"));
        animatorSet2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new a(duration, duration2, duration3), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        animatorSet2.start();
        this.f = animatorSet2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AvatarMarqueeView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int b;

        b(int i) {
            this.b = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            Float f = (Float) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(animatedValue, Float.class) ? animatedValue : null, Float.class, "com.byted.broadcast.lite");
            if (f != null) {
                float floatValue = ((Number) ZeusTransformUtils.preCheckCast(f, Number.class, "com.byted.broadcast.lite")).floatValue();
                AvatarMarqueeView.this.a.setAlpha(1 - floatValue);
                AvatarMarqueeView.this.a.setTranslationX((-this.b) * floatValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AvatarMarqueeView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ float b;
        final /* synthetic */ float c;

        c(float f, float f2) {
            this.b = f;
            this.c = f2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            Float f = (Float) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(animatedValue, Float.class) ? animatedValue : null, Float.class, "com.byted.broadcast.lite");
            if (f != null) {
                float floatValue = ((Number) ZeusTransformUtils.preCheckCast(f, Number.class, "com.byted.broadcast.lite")).floatValue();
                AvatarMarqueeView.this.b.setTranslationX((-this.b) * floatValue);
                AvatarMarqueeView.this.c.setTranslationX((-this.c) * floatValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AvatarMarqueeView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ float b;

        d(float f) {
            this.b = f;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            Float f = (Float) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(animatedValue, Float.class) ? animatedValue : null, Float.class, "com.byted.broadcast.lite");
            if (f != null) {
                float floatValue = ((Number) ZeusTransformUtils.preCheckCast(f, Number.class, "com.byted.broadcast.lite")).floatValue();
                AvatarMarqueeView.this.d.setAlpha(floatValue);
                AvatarMarqueeView.this.d.setTranslationX((-this.b) * floatValue);
            }
        }
    }

    /* compiled from: AvatarMarqueeView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/AvatarMarqueeView$doStartAnim$4$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ ValueAnimator b;
        final /* synthetic */ ValueAnimator c;
        final /* synthetic */ ValueAnimator d;

        /* compiled from: AvatarMarqueeView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/AvatarMarqueeView$doStartAnim$4$1$onAnimationEnd$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.AvatarMarqueeView$a$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final /* synthetic */ class AnonymousClass1 extends j implements Function0<ab> {
            AnonymousClass1(AvatarMarqueeView avatarMarqueeView) {
                super(0, avatarMarqueeView);
            }

            public final String getName() {
                return "doStartAnim";
            }

            public final kotlin.c.d getOwner() {
                return x.b(AvatarMarqueeView.class);
            }

            public final String getSignature() {
                return "doStartAnim()V";
            }

            public /* synthetic */ Object invoke() {
                a();
                return ab.a;
            }

            public final void a() {
                ((AvatarMarqueeView) ZeusTransformUtils.preCheckCast(this.receiver, AvatarMarqueeView.class, "com.byted.broadcast.lite")).b();
            }
        }

        a(ValueAnimator valueAnimator, ValueAnimator valueAnimator2, ValueAnimator valueAnimator3) {
            this.b = valueAnimator;
            this.c = valueAnimator2;
            this.d = valueAnimator3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            AvatarMarqueeView.this.i++;
            AvatarMarqueeView.this.d();
            Handler handler = AvatarMarqueeView.this.getHandler();
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            AvatarMarqueeView avatarMarqueeView = AvatarMarqueeView.this;
            avatarMarqueeView.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance.a((Function0) ZeusTransformUtils.preCheckCast(new AnonymousClass1(avatarMarqueeView), Function0.class, "com.byted.broadcast.lite")), Runnable.class, "com.byted.broadcast.lite"), 2000L);
        }
    }

    private final HSImageView c() {
        HSImageView hSImageView = new HSImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        hSImageView.setHierarchy((com.facebook.drawee.g.b) ZeusTransformUtils.preCheckCast(new com.facebook.drawee.e.b(ZeusTransformUtils.getResources(hSImageView, "com.byted.broadcast.lite")).a(e.b(this.e)).b(ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty")).r(), com.facebook.drawee.g.b.class, "com.byted.broadcast.lite"));
        return hSImageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        this.a.setAlpha(1.0f);
        this.b.setAlpha(1.0f);
        this.c.setAlpha(1.0f);
        this.d.setAlpha(0.0f);
        this.a.setTranslationX(0.0f);
        this.b.setTranslationX(0.0f);
        this.c.setTranslationX(0.0f);
        this.d.setTranslationX(0.0f);
        a(this.h);
    }

    private final Interpolator getCustomPathInterpolator() {
        Interpolator create = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
        kotlin.jvm.internal.l.b(create, "PathInterpolatorCompat.c…ate(0.42f, 0f, 0.58f, 1f)");
        return create;
    }
}
