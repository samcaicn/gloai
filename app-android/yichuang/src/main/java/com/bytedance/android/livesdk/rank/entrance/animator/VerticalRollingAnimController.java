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
import com.bytedance.android.livesdk.rank.entrance.model.VerticalAnimData;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: VerticalRollingAnimController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0015J\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/animator/VerticalRollingAnimController;", "", "()V", "mAnimatorToA", "Landroid/animation/AnimatorSet;", "mAnimatorToB", "mCurrentAnimView", "Lcom/bytedance/android/livesdk/rank/entrance/animator/IVerticalRollingOverView;", "mVerticalRollingViewA", "mVerticalRollingViewB", "getCurrentView", "playAnimationToA", "", "listener", "Landroid/animation/AnimatorListenerAdapter;", "playAnimationToB", "playVerticalAnimationOnce", "animData", "Lcom/bytedance/android/livesdk/rank/entrance/model/VerticalAnimData;", "hideAnimation", "", "Lcom/bytedance/android/livesdk/rank/entrance/animator/IVerticalRollingListener;", "setupRollingAnimView", "animationViewA", "animationViewB", "stopAnimation", "Companion", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.a.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class VerticalRollingAnimController {
    public static final a a = new a(null);
    private IVerticalRollingOverView b;
    private IVerticalRollingOverView c;
    private IVerticalRollingOverView d;
    private AnimatorSet e;
    private AnimatorSet f;

    public static final /* synthetic */ void a(VerticalRollingAnimController verticalRollingAnimController, IVerticalRollingOverView iVerticalRollingOverView) {
        verticalRollingAnimController.d = (IVerticalRollingOverView) ZeusTransformUtils.wrapperContextForParams(iVerticalRollingOverView, IVerticalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: VerticalRollingAnimController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/animator/VerticalRollingAnimController$Companion;", "", "()V", "TRANSLATION_Y_HEIGHT", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.a.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public final void a(IVerticalRollingOverView iVerticalRollingOverView, IVerticalRollingOverView iVerticalRollingOverView2) {
        IVerticalRollingOverView iVerticalRollingOverView3 = (IVerticalRollingOverView) ZeusTransformUtils.wrapperContextForParams(iVerticalRollingOverView, IVerticalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IVerticalRollingOverView iVerticalRollingOverView4 = (IVerticalRollingOverView) ZeusTransformUtils.wrapperContextForParams(iVerticalRollingOverView2, IVerticalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iVerticalRollingOverView3, "animationViewA");
        l.d(iVerticalRollingOverView4, "animationViewB");
        this.b = iVerticalRollingOverView3;
        this.c = iVerticalRollingOverView4;
        this.d = iVerticalRollingOverView3;
    }

    /* renamed from: a, reason: from getter */
    public final IVerticalRollingOverView getD() {
        return this.d;
    }

    public final void a(VerticalAnimData verticalAnimData, boolean z, IVerticalRollingListener iVerticalRollingListener) {
        TextView textView;
        View layout;
        View layout2;
        TextView textView2;
        TextView textView3;
        View layout3;
        View layout4;
        TextView textView4;
        IVerticalRollingListener iVerticalRollingListener2 = (IVerticalRollingListener) ZeusTransformUtils.wrapperContextForParams(iVerticalRollingListener, IVerticalRollingListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(verticalAnimData, "animData");
        l.d(iVerticalRollingListener2, "listener");
        if (verticalAnimData.getTob()) {
            if (z) {
                iVerticalRollingListener2.a(this.c);
                IVerticalRollingOverView iVerticalRollingOverView = this.c;
                if (iVerticalRollingOverView != null && (textView4 = iVerticalRollingOverView.getTextView()) != null) {
                    textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(verticalAnimData.getB().getContent(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                IVerticalRollingOverView iVerticalRollingOverView2 = this.b;
                if (iVerticalRollingOverView2 != null && (layout4 = iVerticalRollingOverView2.getLayout()) != null) {
                    ay.a(layout4);
                }
                IVerticalRollingOverView iVerticalRollingOverView3 = this.c;
                if (iVerticalRollingOverView3 != null && (layout3 = iVerticalRollingOverView3.getLayout()) != null) {
                    ay.c(layout3);
                }
                IVerticalRollingOverView iVerticalRollingOverView4 = this.c;
                if (iVerticalRollingOverView4 != null && (textView3 = iVerticalRollingOverView4.getTextView()) != null) {
                    ay.c((View) ZeusTransformUtils.preCheckCast(textView3, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                iVerticalRollingListener2.b(this.c);
                this.d = this.c;
                return;
            }
            a((AnimatorListenerAdapter) ZeusTransformUtils.preCheckCast(new b(this, iVerticalRollingListener2, verticalAnimData), AnimatorListenerAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return;
        }
        if (z) {
            iVerticalRollingListener2.a(this.b);
            IVerticalRollingOverView iVerticalRollingOverView5 = this.b;
            if (iVerticalRollingOverView5 != null && (textView2 = iVerticalRollingOverView5.getTextView()) != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(verticalAnimData.getB().getContent(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            IVerticalRollingOverView iVerticalRollingOverView6 = this.c;
            if (iVerticalRollingOverView6 != null && (layout2 = iVerticalRollingOverView6.getLayout()) != null) {
                ay.a(layout2);
            }
            IVerticalRollingOverView iVerticalRollingOverView7 = this.b;
            if (iVerticalRollingOverView7 != null && (layout = iVerticalRollingOverView7.getLayout()) != null) {
                ay.c(layout);
            }
            IVerticalRollingOverView iVerticalRollingOverView8 = this.b;
            if (iVerticalRollingOverView8 != null && (textView = iVerticalRollingOverView8.getTextView()) != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            iVerticalRollingListener2.b(this.b);
            this.d = this.b;
            return;
        }
        b((AnimatorListenerAdapter) ZeusTransformUtils.preCheckCast(new c(this, iVerticalRollingListener2, verticalAnimData), AnimatorListenerAdapter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: VerticalRollingAnimController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/rank/entrance/animator/VerticalRollingAnimController$playVerticalAnimationOnce$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.a.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ VerticalRollingAnimController a;
        final /* synthetic */ IVerticalRollingListener b;
        final /* synthetic */ VerticalAnimData c;

        b(VerticalRollingAnimController verticalRollingAnimController, IVerticalRollingListener iVerticalRollingListener, VerticalAnimData verticalAnimData) {
            IVerticalRollingListener iVerticalRollingListener2 = (IVerticalRollingListener) ZeusTransformUtils.wrapperContextForParams(iVerticalRollingListener, IVerticalRollingListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = verticalRollingAnimController;
            this.b = iVerticalRollingListener2;
            this.c = verticalAnimData;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            View layout;
            View layout2;
            TextView textView;
            TextView textView2;
            TextView textView3;
            this.b.a(this.a.c);
            IVerticalRollingOverView iVerticalRollingOverView = this.a.c;
            if (iVerticalRollingOverView != null && (textView3 = iVerticalRollingOverView.getTextView()) != null) {
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.c.getB().getContent(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            IVerticalRollingOverView iVerticalRollingOverView2 = this.a.b;
            if (iVerticalRollingOverView2 != null && (textView2 = iVerticalRollingOverView2.getTextView()) != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textView2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            IVerticalRollingOverView iVerticalRollingOverView3 = this.a.c;
            if (iVerticalRollingOverView3 != null && (textView = iVerticalRollingOverView3.getTextView()) != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            IVerticalRollingOverView iVerticalRollingOverView4 = this.a.b;
            if (iVerticalRollingOverView4 != null && (layout2 = iVerticalRollingOverView4.getLayout()) != null) {
                ay.c(layout2);
            }
            IVerticalRollingOverView iVerticalRollingOverView5 = this.a.c;
            if (iVerticalRollingOverView5 == null || (layout = iVerticalRollingOverView5.getLayout()) == null) {
                return;
            }
            ay.c(layout);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            View layout;
            View layout2;
            this.b.b(this.a.c);
            IVerticalRollingOverView iVerticalRollingOverView = this.a.b;
            if (iVerticalRollingOverView != null && (layout2 = iVerticalRollingOverView.getLayout()) != null) {
                ay.a(layout2);
            }
            IVerticalRollingOverView iVerticalRollingOverView2 = this.a.c;
            if (iVerticalRollingOverView2 != null && (layout = iVerticalRollingOverView2.getLayout()) != null) {
                ay.c(layout);
            }
            VerticalRollingAnimController verticalRollingAnimController = this.a;
            VerticalRollingAnimController.a(verticalRollingAnimController, verticalRollingAnimController.c);
        }
    }

    /* compiled from: VerticalRollingAnimController.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/rank/entrance/animator/VerticalRollingAnimController$playVerticalAnimationOnce$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.a.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ VerticalRollingAnimController a;
        final /* synthetic */ IVerticalRollingListener b;
        final /* synthetic */ VerticalAnimData c;

        c(VerticalRollingAnimController verticalRollingAnimController, IVerticalRollingListener iVerticalRollingListener, VerticalAnimData verticalAnimData) {
            IVerticalRollingListener iVerticalRollingListener2 = (IVerticalRollingListener) ZeusTransformUtils.wrapperContextForParams(iVerticalRollingListener, IVerticalRollingListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = verticalRollingAnimController;
            this.b = iVerticalRollingListener2;
            this.c = verticalAnimData;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            View layout;
            View layout2;
            TextView textView;
            TextView textView2;
            TextView textView3;
            this.b.a(this.a.b);
            IVerticalRollingOverView iVerticalRollingOverView = this.a.b;
            if (iVerticalRollingOverView != null && (textView3 = iVerticalRollingOverView.getTextView()) != null) {
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.c.getB().getContent(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            IVerticalRollingOverView iVerticalRollingOverView2 = this.a.b;
            if (iVerticalRollingOverView2 != null && (textView2 = iVerticalRollingOverView2.getTextView()) != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textView2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            IVerticalRollingOverView iVerticalRollingOverView3 = this.a.c;
            if (iVerticalRollingOverView3 != null && (textView = iVerticalRollingOverView3.getTextView()) != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(textView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            IVerticalRollingOverView iVerticalRollingOverView4 = this.a.b;
            if (iVerticalRollingOverView4 != null && (layout2 = iVerticalRollingOverView4.getLayout()) != null) {
                ay.c(layout2);
            }
            IVerticalRollingOverView iVerticalRollingOverView5 = this.a.c;
            if (iVerticalRollingOverView5 == null || (layout = iVerticalRollingOverView5.getLayout()) == null) {
                return;
            }
            ay.c(layout);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            View layout;
            View layout2;
            this.b.b(this.a.b);
            IVerticalRollingOverView iVerticalRollingOverView = this.a.c;
            if (iVerticalRollingOverView != null && (layout2 = iVerticalRollingOverView.getLayout()) != null) {
                ay.a(layout2);
            }
            IVerticalRollingOverView iVerticalRollingOverView2 = this.a.b;
            if (iVerticalRollingOverView2 != null && (layout = iVerticalRollingOverView2.getLayout()) != null) {
                ay.c(layout);
            }
            VerticalRollingAnimController verticalRollingAnimController = this.a;
            VerticalRollingAnimController.a(verticalRollingAnimController, verticalRollingAnimController.b);
        }
    }

    public final void b() {
        View layout;
        View layout2;
        IVerticalRollingOverView iVerticalRollingOverView = this.b;
        if (iVerticalRollingOverView != null && (layout2 = iVerticalRollingOverView.getLayout()) != null) {
            ay.a(layout2);
        }
        IVerticalRollingOverView iVerticalRollingOverView2 = this.c;
        if (iVerticalRollingOverView2 != null && (layout = iVerticalRollingOverView2.getLayout()) != null) {
            ay.a(layout);
        }
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.e;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.e = (AnimatorSet) ZeusTransformUtils.preCheckCast((Object) null, AnimatorSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AnimatorSet animatorSet3 = this.f;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        AnimatorSet animatorSet4 = this.f;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        this.f = (AnimatorSet) ZeusTransformUtils.preCheckCast((Object) null, AnimatorSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final void a(AnimatorListenerAdapter animatorListenerAdapter) {
        IVerticalRollingOverView iVerticalRollingOverView = this.b;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(iVerticalRollingOverView != null ? iVerticalRollingOverView.getLayout() : null, "alpha", 0.9f, 0.0f);
        IVerticalRollingOverView iVerticalRollingOverView2 = this.b;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(iVerticalRollingOverView2 != null ? iVerticalRollingOverView2.getLayout() : null, "translationY", 0.0f, -an.a(16.0f));
        IVerticalRollingOverView iVerticalRollingOverView3 = this.c;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(iVerticalRollingOverView3 != null ? iVerticalRollingOverView3.getLayout() : null, "alpha", 0.0f, 0.9f);
        IVerticalRollingOverView iVerticalRollingOverView4 = this.c;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(iVerticalRollingOverView4 != null ? iVerticalRollingOverView4.getLayout() : null, "translationY", an.a(16.0f), 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.e = animatorSet;
        if (animatorSet != null) {
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animator) ZeusTransformUtils.preCheckCast(ofFloat4, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        AnimatorSet animatorSet2 = this.e;
        if (animatorSet2 != null) {
            animatorSet2.setDuration(300L);
        }
        AnimatorSet animatorSet3 = this.e;
        if (animatorSet3 != null) {
            animatorSet3.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        AnimatorSet animatorSet4 = this.e;
        if (animatorSet4 != null) {
            animatorSet4.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(animatorListenerAdapter, Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        AnimatorSet animatorSet5 = this.e;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }

    private final void b(AnimatorListenerAdapter animatorListenerAdapter) {
        IVerticalRollingOverView iVerticalRollingOverView = this.c;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(iVerticalRollingOverView != null ? iVerticalRollingOverView.getLayout() : null, "alpha", 0.9f, 0.0f);
        IVerticalRollingOverView iVerticalRollingOverView2 = this.c;
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(iVerticalRollingOverView2 != null ? iVerticalRollingOverView2.getLayout() : null, "translationY", 0.0f, -an.a(16.0f));
        IVerticalRollingOverView iVerticalRollingOverView3 = this.b;
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(iVerticalRollingOverView3 != null ? iVerticalRollingOverView3.getLayout() : null, "alpha", 0.0f, 0.9f);
        IVerticalRollingOverView iVerticalRollingOverView4 = this.b;
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(iVerticalRollingOverView4 != null ? iVerticalRollingOverView4.getLayout() : null, "translationY", an.a(16.0f), 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f = animatorSet;
        if (animatorSet != null) {
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animator) ZeusTransformUtils.preCheckCast(ofFloat4, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        AnimatorSet animatorSet2 = this.f;
        if (animatorSet2 != null) {
            animatorSet2.setDuration(300L);
        }
        AnimatorSet animatorSet3 = this.f;
        if (animatorSet3 != null) {
            animatorSet3.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        AnimatorSet animatorSet4 = this.f;
        if (animatorSet4 != null) {
            animatorSet4.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(animatorListenerAdapter, Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        AnimatorSet animatorSet5 = this.f;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
    }
}
