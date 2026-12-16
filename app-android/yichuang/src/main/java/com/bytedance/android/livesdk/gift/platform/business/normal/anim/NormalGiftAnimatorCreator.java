package com.bytedance.android.livesdk.gift.platform.business.normal.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: NormalGiftAnimatorCreator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\"\u0010\u000b\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/normal/anim/NormalGiftAnimatorCreator;", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/anim/INormalGiftAnimatorCreator;", "()V", "getGiftComboAnim", "Landroid/animation/AnimatorSet;", "view", "Landroid/view/View;", "callback", "Lcom/bytedance/android/livesdk/gift/platform/business/normal/anim/NormalGiftAnimationCallback;", "getGiftEntryAnim", "getGiftExitAnim", "prepareView", "", "x", "", "y", "Companion", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NormalGiftAnimatorCreator implements INormalGiftAnimatorCreator {
    public static final a a = new a(null);

    /* compiled from: NormalGiftAnimatorCreator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/normal/anim/NormalGiftAnimatorCreator$Companion;", "", "()V", "COMBO_ANIM_DURATION", "", "ENTRY_ANIM_DURATION", "EXIT_ANIM_DURATION", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.b.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.anim.INormalGiftAnimatorCreator
    public void a(View view, int i, int i2) {
        if (view != null) {
            view.setX(i);
            view.setY(i2);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.anim.INormalGiftAnimatorCreator
    public AnimatorSet a(View view, NormalGiftAnimationCallback normalGiftAnimationCallback) {
        NormalGiftAnimationCallback normalGiftAnimationCallback2 = (NormalGiftAnimationCallback) ZeusTransformUtils.wrapperContextForParams(normalGiftAnimationCallback, NormalGiftAnimationCallback.class, "com.byted.broadcast.lite");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", view != null ? view.getX() : 0.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setDuration(250L);
        if (Build.VERSION.SDK_INT >= 21) {
            animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(normalGiftAnimationCallback2), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        return animatorSet;
    }

    /* compiled from: NormalGiftAnimatorCreator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/normal/anim/NormalGiftAnimatorCreator$getGiftEntryAnim$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.b.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ NormalGiftAnimationCallback a;

        c(NormalGiftAnimationCallback normalGiftAnimationCallback) {
            this.a = (NormalGiftAnimationCallback) ZeusTransformUtils.wrapperContextForParams(normalGiftAnimationCallback, NormalGiftAnimationCallback.class, "com.byted.broadcast.lite");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            NormalGiftAnimationCallback normalGiftAnimationCallback = this.a;
            if (normalGiftAnimationCallback != null) {
                normalGiftAnimationCallback.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            NormalGiftAnimationCallback normalGiftAnimationCallback = this.a;
            if (normalGiftAnimationCallback != null) {
                normalGiftAnimationCallback.b();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.anim.INormalGiftAnimatorCreator
    public AnimatorSet b(View view, NormalGiftAnimationCallback normalGiftAnimationCallback) {
        NormalGiftAnimationCallback normalGiftAnimationCallback2 = (NormalGiftAnimationCallback) ZeusTransformUtils.wrapperContextForParams(normalGiftAnimationCallback, NormalGiftAnimationCallback.class, "com.byted.broadcast.lite");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.35f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.35f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setDuration(250L);
        if (Build.VERSION.SDK_INT >= 21) {
            animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.29f, 0.22f, 0.21f, 1.5f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        }
        animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(normalGiftAnimationCallback2), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        return animatorSet;
    }

    /* compiled from: NormalGiftAnimatorCreator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/normal/anim/NormalGiftAnimatorCreator$getGiftComboAnim$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.b.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ NormalGiftAnimationCallback a;

        b(NormalGiftAnimationCallback normalGiftAnimationCallback) {
            this.a = (NormalGiftAnimationCallback) ZeusTransformUtils.wrapperContextForParams(normalGiftAnimationCallback, NormalGiftAnimationCallback.class, "com.byted.broadcast.lite");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            NormalGiftAnimationCallback normalGiftAnimationCallback = this.a;
            if (normalGiftAnimationCallback != null) {
                normalGiftAnimationCallback.c();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            NormalGiftAnimationCallback normalGiftAnimationCallback = this.a;
            if (normalGiftAnimationCallback != null) {
                normalGiftAnimationCallback.d();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.normal.anim.INormalGiftAnimatorCreator
    public AnimatorSet c(View view, NormalGiftAnimationCallback normalGiftAnimationCallback) {
        NormalGiftAnimationCallback normalGiftAnimationCallback2 = (NormalGiftAnimationCallback) ZeusTransformUtils.wrapperContextForParams(normalGiftAnimationCallback, NormalGiftAnimationCallback.class, "com.byted.broadcast.lite");
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setDuration(250L);
        animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new d(normalGiftAnimationCallback2), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        return animatorSet;
    }

    /* compiled from: NormalGiftAnimatorCreator.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/normal/anim/NormalGiftAnimatorCreator$getGiftExitAnim$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.platform.business.normal.b.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ NormalGiftAnimationCallback a;

        d(NormalGiftAnimationCallback normalGiftAnimationCallback) {
            this.a = (NormalGiftAnimationCallback) ZeusTransformUtils.wrapperContextForParams(normalGiftAnimationCallback, NormalGiftAnimationCallback.class, "com.byted.broadcast.lite");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            NormalGiftAnimationCallback normalGiftAnimationCallback = this.a;
            if (normalGiftAnimationCallback != null) {
                normalGiftAnimationCallback.e();
            }
        }
    }
}
