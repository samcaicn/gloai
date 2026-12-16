package com.bytedance.android.live.effect.sticker.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: StickerFavoriteImageView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0014B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000bH\u0002R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ANIM_DURATION", "ANIM_SCALE", "", "mListener", "Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteImageView$OnStateChangeListener;", "setOnStateChangeListener", "", "onStateChangeListener", "switchState", "currentAlpha", "Companion", "OnStateChangeListener", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class StickerFavoriteImageView extends AppCompatImageView {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4106a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final float f4107b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4108c;
    private b d;

    /* compiled from: StickerFavoriteImageView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteImageView$OnStateChangeListener;", "", "onAnimationEnd", "", "onStateChange", "state", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a();

        void a(int i);
    }

    public StickerFavoriteImageView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public StickerFavoriteImageView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r3 = 1066024305(0x3f8a3d71, float:1.08)
            r2.f4107b = r3
            r3 = 100
            r2.f4108c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.StickerFavoriteImageView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ StickerFavoriteImageView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: StickerFavoriteImageView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/StickerFavoriteImageView$Companion;", "", "()V", "ANIMATION_END", "", "ANIMATION_MIDDLE", "ANIMATION_START", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a() {
        a(1.0f);
    }

    private final void a(float f) {
        clearAnimation();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "scaleX", 1.0f, this.f4107b);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 1.0f, this.f4107b);
        l.b(ofFloat, "scaleUpX");
        ofFloat.setDuration(this.f4108c);
        l.b(ofFloat2, "scaleUpY");
        ofFloat2.setDuration(this.f4108c);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this, "scaleX", this.f4107b, 0.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this, "scaleY", this.f4107b, 0.0f);
        l.b(ofFloat3, "scaleDownX");
        ofFloat3.setDuration(this.f4108c);
        l.b(ofFloat4, "scaleDownY");
        ofFloat4.setDuration(this.f4108c);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this, "alpha", 0.0f, f);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this, "alpha", f, 0.0f);
        l.b(ofFloat6, "fadeOut");
        ofFloat6.setDuration(this.f4108c);
        l.b(ofFloat5, "fadeIn");
        ofFloat5.setDuration(this.f4108c);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite")).with((Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.play((Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite")).with((Animator) ZeusTransformUtils.preCheckCast(ofFloat4, Animator.class, "com.byted.broadcast.lite")).with((Animator) ZeusTransformUtils.preCheckCast(ofFloat6, Animator.class, "com.byted.broadcast.lite")).after((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"));
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this, "scaleX", 0.0f, this.f4107b);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this, "scaleY", 0.0f, this.f4107b);
        l.b(ofFloat7, "scaleUpXBig");
        ofFloat7.setDuration(this.f4108c);
        l.b(ofFloat8, "scaleUpYBig");
        ofFloat8.setDuration(this.f4108c);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this, "scaleX", this.f4107b, 1.0f);
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this, "scaleY", this.f4107b, 1.0f);
        l.b(ofFloat9, "scaleDownXOrigin");
        ofFloat9.setDuration(this.f4108c);
        ofFloat9.setDuration(this.f4108c);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play((Animator) ZeusTransformUtils.preCheckCast(ofFloat7, Animator.class, "com.byted.broadcast.lite")).with((Animator) ZeusTransformUtils.preCheckCast(ofFloat8, Animator.class, "com.byted.broadcast.lite")).with((Animator) ZeusTransformUtils.preCheckCast(ofFloat5, Animator.class, "com.byted.broadcast.lite"));
        animatorSet2.play((Animator) ZeusTransformUtils.preCheckCast(ofFloat9, Animator.class, "com.byted.broadcast.lite")).with((Animator) ZeusTransformUtils.preCheckCast(ofFloat10, Animator.class, "com.byted.broadcast.lite")).after((Animator) ZeusTransformUtils.preCheckCast(ofFloat7, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(animatorSet2), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        animatorSet2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new d(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        animatorSet.start();
    }

    /* compiled from: StickerFavoriteImageView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/effect/sticker/ui/StickerFavoriteImageView$switchState$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends AnimatorListenerAdapter {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AnimatorSet f4110b;

        c(AnimatorSet animatorSet) {
            this.f4110b = animatorSet;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            l.d(animation, "animation");
            if (StickerFavoriteImageView.this.d != null) {
                b bVar = StickerFavoriteImageView.this.d;
                if (bVar == null) {
                    l.a();
                }
                bVar.a(0);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            l.d(animation, "animation");
            this.f4110b.start();
            if (StickerFavoriteImageView.this.d != null) {
                b bVar = StickerFavoriteImageView.this.d;
                if (bVar == null) {
                    l.a();
                }
                bVar.a(1);
            }
        }
    }

    /* compiled from: StickerFavoriteImageView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/effect/sticker/ui/StickerFavoriteImageView$switchState$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            l.d(animation, "animation");
            if (StickerFavoriteImageView.this.d != null) {
                b bVar = StickerFavoriteImageView.this.d;
                if (bVar == null) {
                    l.a();
                }
                bVar.a();
            }
        }
    }

    public final void setOnStateChangeListener(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "onStateChangeListener");
        this.d = bVar2;
    }
}
