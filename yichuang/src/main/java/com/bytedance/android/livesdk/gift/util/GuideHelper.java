package com.bytedance.android.livesdk.gift.util;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.u;

/* compiled from: GuideHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/gift/util/GuideHelper;", "", "()V", "animatorSet", "Landroid/animation/AnimatorSet;", "getAnimatorSet", "()Landroid/animation/AnimatorSet;", "setAnimatorSet", "(Landroid/animation/AnimatorSet;)V", "cancelGuide", "", "provideVerticalGuideAnim", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "startGuide", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.gift.c.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class GuideHelper {
    private AnimatorSet a;

    public final void a(RecyclerView recyclerView) {
        l.d(recyclerView, "rv");
        c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.gH;
        l.b(cVar, "LivePluginProperties.GIF…VERTICAL_GUIDE_HAS_SHOWED");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.GIF…AL_GUIDE_HAS_SHOWED.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        AnimatorSet b2 = b(recyclerView);
        c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.gH;
        l.b(cVar2, "LivePluginProperties.GIF…VERTICAL_GUIDE_HAS_SHOWED");
        cVar2.setValue(true);
        b2.start();
        this.a = b2;
    }

    public final void a() {
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    private final AnimatorSet b(RecyclerView recyclerView) {
        w.b bVar = new w.b();
        bVar.a = 0;
        w.b bVar2 = new w.b();
        bVar2.a = 0;
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofInt = ValueAnimator.ofInt(0, ay.b(9));
        ofInt.setDuration(750L);
        ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.4f, 0.8f, 0.74f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(recyclerView, bVar, bVar2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        ValueAnimator ofInt2 = ValueAnimator.ofInt(0, ay.b(-9));
        ofInt2.setDuration(600L);
        ofInt2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
        ofInt2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(recyclerView, bVar, bVar2), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofInt, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofInt2, Animator.class, "com.byted.broadcast.lite"));
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GuideHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/gift/util/GuideHelper$provideVerticalGuideAnim$1$1$1", "com/bytedance/android/livesdk/gift/util/GuideHelper$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.c.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ RecyclerView a;
        final /* synthetic */ w.b b;
        final /* synthetic */ w.b c;

        a(RecyclerView recyclerView, w.b bVar, w.b bVar2) {
            this.a = recyclerView;
            this.b = bVar;
            this.c = bVar2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            RecyclerView recyclerView = this.a;
            l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Int");
            }
            recyclerView.scrollBy(0, ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue() - this.b.a);
            w.b bVar = this.b;
            Object animatedValue2 = valueAnimator.getAnimatedValue();
            if (animatedValue2 == null) {
                throw new u("null cannot be cast to non-null type kotlin.Int");
            }
            bVar.a = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue2, Integer.class, "com.byted.broadcast.lite")).intValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GuideHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/gift/util/GuideHelper$provideVerticalGuideAnim$1$2$1", "com/bytedance/android/livesdk/gift/util/GuideHelper$$special$$inlined$apply$lambda$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.gift.c.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ RecyclerView a;
        final /* synthetic */ w.b b;
        final /* synthetic */ w.b c;

        b(RecyclerView recyclerView, w.b bVar, w.b bVar2) {
            this.a = recyclerView;
            this.b = bVar;
            this.c = bVar2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            RecyclerView recyclerView = this.a;
            l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Int");
            }
            recyclerView.scrollBy(0, ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue() - this.c.a);
            w.b bVar = this.c;
            Object animatedValue2 = valueAnimator.getAnimatedValue();
            if (animatedValue2 == null) {
                throw new u("null cannot be cast to non-null type kotlin.Int");
            }
            bVar.a = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue2, Integer.class, "com.byted.broadcast.lite")).intValue();
        }
    }
}
