package com.bytedance.android.livesdk.rank.entrance.animator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.rank.entrance.model.HorizontalAnimData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: HorizontalRollingAnimController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J&\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u0010\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/animator/HorizontalRollingAnimController;", "", "()V", "mAnimator", "Landroid/animation/AnimatorSet;", "playHorizontalAnimation", "", "animationView", "Lcom/bytedance/android/livesdk/rank/entrance/animator/IHorizontalRollingOverView;", "listener", "Landroid/animation/AnimatorListenerAdapter;", "playHorizontalAnimationOnce", "animData", "Lcom/bytedance/android/livesdk/rank/entrance/model/HorizontalAnimData;", "hideAnimation", "", "stopAnimation", "Companion", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class HorizontalRollingAnimController {
    public static final a a = new a(null);
    private AnimatorSet b;

    /* compiled from: HorizontalRollingAnimController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/animator/HorizontalRollingAnimController$Companion;", "", "()V", "TRANSLATION_X", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(IHorizontalRollingOverView iHorizontalRollingOverView, HorizontalAnimData horizontalAnimData, boolean z, AnimatorListenerAdapter animatorListenerAdapter) {
        IHorizontalRollingOverView iHorizontalRollingOverView2 = (IHorizontalRollingOverView) ZeusTransformUtils.wrapperContextForParams(iHorizontalRollingOverView, IHorizontalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iHorizontalRollingOverView2, "animationView");
        l.d(horizontalAnimData, "animData");
        l.d(animatorListenerAdapter, "listener");
        if (z) {
            animatorListenerAdapter.onAnimationStart(null);
            TextView translationView = iHorizontalRollingOverView2.getTranslationView();
            if (translationView != null) {
                translationView.setText((CharSequence) ZeusTransformUtils.preCheckCast(horizontalAnimData.getA().getContent(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            TextView translationView2 = iHorizontalRollingOverView2.getTranslationView();
            if (translationView2 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(translationView2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            animatorListenerAdapter.onAnimationEnd(null);
            return;
        }
        a(iHorizontalRollingOverView2, (AnimatorListenerAdapter) ZeusTransformUtils.preCheckCast(new b(horizontalAnimData, iHorizontalRollingOverView2, animatorListenerAdapter), AnimatorListenerAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: HorizontalRollingAnimController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/rank/entrance/animator/HorizontalRollingAnimController$playHorizontalAnimationOnce$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ HorizontalAnimData a;
        final /* synthetic */ IHorizontalRollingOverView b;
        final /* synthetic */ AnimatorListenerAdapter c;

        b(HorizontalAnimData horizontalAnimData, IHorizontalRollingOverView iHorizontalRollingOverView, AnimatorListenerAdapter animatorListenerAdapter) {
            IHorizontalRollingOverView iHorizontalRollingOverView2 = (IHorizontalRollingOverView) ZeusTransformUtils.wrapperContextForParams(iHorizontalRollingOverView, IHorizontalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = horizontalAnimData;
            this.b = iHorizontalRollingOverView2;
            this.c = animatorListenerAdapter;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            TextView translationView = this.b.getTranslationView();
            if (translationView != null) {
                translationView.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.a.getA().getContent(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            TextView translationView2 = this.b.getTranslationView();
            if (translationView2 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(translationView2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            this.c.onAnimationStart(animation);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            this.c.onAnimationEnd(animation);
        }
    }

    public final void a() {
        AnimatorSet animatorSet = this.b;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.b;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.b = (AnimatorSet) ZeusTransformUtils.preCheckCast((Object) null, AnimatorSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final void a(IHorizontalRollingOverView iHorizontalRollingOverView, AnimatorListenerAdapter animatorListenerAdapter) {
        IHorizontalRollingOverView iHorizontalRollingOverView2 = (IHorizontalRollingOverView) ZeusTransformUtils.wrapperContextForParams(iHorizontalRollingOverView, IHorizontalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(iHorizontalRollingOverView2.getNormalView(), "alpha", 0.9f, 0.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(iHorizontalRollingOverView2.getNormalView(), "translationX", 0.0f, -an.a(11.0f));
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(iHorizontalRollingOverView2.getTranslationView(), "alpha", 0.0f, 0.9f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(iHorizontalRollingOverView2.getTranslationView(), "translationX", an.a(11.0f), 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.b = animatorSet;
        if (animatorSet != null) {
            animatorSet.setDuration(300L);
        }
        AnimatorSet animatorSet2 = this.b;
        if (animatorSet2 != null) {
            animatorSet2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        AnimatorSet animatorSet3 = this.b;
        if (animatorSet3 != null) {
            animatorSet3.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animator) ZeusTransformUtils.preCheckCast(ofFloat4, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        AnimatorSet animatorSet4 = this.b;
        if (animatorSet4 != null) {
            animatorSet4.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(animatorListenerAdapter, Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        AnimatorSet animatorSet5 = this.b;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }
}
