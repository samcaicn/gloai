package com.bytedance.android.live.core.utils;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* compiled from: AnimatorUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00020\u0005\"\u00020\u0006\u001a-\u0010\u0007\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\t*\u0002H\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\r\u001a-\u0010\u000e\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\t*\u0002H\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\r\u001a-\u0010\u000f\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\t*\u0002H\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\r¨\u0006\u0010"}, d2 = {"scaleAnimatorOf", "Landroid/animation/AnimatorSet;", "target", "Landroid/view/View;", "values", "", "", "doOnComplete", "T", "Landroid/animation/Animator;", "callback", "Lkotlin/Function1;", "", "(Landroid/animation/Animator;Lkotlin/jvm/functions/Function1;)Landroid/animation/Animator;", "doOnEnd", "doOnStart", "livecore_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class c {

    /* compiled from: AnimatorUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/core/utils/AnimatorUtilsKt$doOnStart$1", "Lcom/bytedance/android/live/core/utils/BaseAnimatorListener;", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "livecore_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends BaseAnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f3645a;

        b(Function1 function1) {
            this.f3645a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            this.f3645a.invoke(animation);
        }
    }

    public static final <T extends Animator> T a(T t, Function1<? super Animator, kotlin.ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(t, "$this$doOnStart");
        kotlin.jvm.internal.l.d(function12, "callback");
        t.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(function12), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        return t;
    }

    /* compiled from: AnimatorUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/core/utils/AnimatorUtilsKt$doOnEnd$1", "Lcom/bytedance/android/live/core/utils/BaseAnimatorListener;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livecore_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends BaseAnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f3644a;

        a(Function1 function1) {
            this.f3644a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            this.f3644a.invoke(animation);
        }
    }

    public static final <T extends Animator> T b(T t, Function1<? super Animator, kotlin.ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(t, "$this$doOnEnd");
        kotlin.jvm.internal.l.d(function12, "callback");
        t.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new a(function12), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        return t;
    }

    public static final AnimatorSet a(View view, float... fArr) {
        kotlin.jvm.internal.l.d(view, "target");
        kotlin.jvm.internal.l.d(fArr, "values");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat(view, "scaleX", Arrays.copyOf(fArr, fArr.length)), Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat(view, "scaleY", Arrays.copyOf(fArr, fArr.length)), Animator.class, "com.byted.broadcast.lite"));
        return animatorSet;
    }
}
