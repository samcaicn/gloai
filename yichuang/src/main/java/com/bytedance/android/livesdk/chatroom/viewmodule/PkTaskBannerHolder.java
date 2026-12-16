package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.liveinteract.api.BasePkTaskWidget;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: BottomRightBannerContainerWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0012H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\u0010\u0010\u0018\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/PkTaskBannerHolder;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BannerHolder;", "Lcom/bytedance/android/live/liveinteract/api/BasePkTaskWidget;", "parentView", "Landroid/view/ViewGroup;", "stateChangeListener", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/BannerHolder$StateChangeListener;", "(Landroid/view/ViewGroup;Lcom/bytedance/android/livesdk/chatroom/viewmodule/BannerHolder$StateChangeListener;)V", "bannerShowCallback", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/IBannerShowCallback;", "barAlphaAnimator", "Landroid/animation/ObjectAnimator;", "kotlin.jvm.PlatformType", "barContainerView", "Landroid/widget/FrameLayout;", "createHolderView", "Landroid/view/View;", "onAttach", "", "onCollapse", "onDetach", "onExpand", "onHide", "onShow", "setCallback", "setupTranslationDownAnimator", "animator", "Landroid/animation/ValueAnimator;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PkTaskBannerHolder extends BannerHolder<BasePkTaskWidget> {
    private IBannerShowCallback b;
    private final FrameLayout c;
    private final ObjectAnimator d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PkTaskBannerHolder(android.view.ViewGroup r5, com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder.f r6) {
        /*
            r4 = this;
            java.lang.Class<com.bytedance.android.livesdk.chatroom.viewmodule.a$f> r0 = com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder.f.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.livesdk.chatroom.viewmodule.a$f r6 = (com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder.f) r6
            java.lang.String r0 = "parentView"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "stateChangeListener"
            kotlin.jvm.internal.l.d(r6, r0)
            int r0 = com.byted.broadcast.lite.R.id.pk_widget_container
            java.lang.String r2 = "id"
            java.lang.String r3 = "pk_widget_container"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            r4.<init>(r5, r0, r6)
            android.view.View r5 = r4.a()
            int r6 = com.byted.broadcast.lite.R.id.bar_container
            java.lang.String r0 = "bar_container"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r2, r0)
            android.view.View r5 = r5.findViewById(r6)
            java.lang.Class<android.widget.FrameLayout> r6 = android.widget.FrameLayout.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            java.lang.Class<android.widget.FrameLayout> r6 = android.widget.FrameLayout.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r4.c = r5
            r6 = 2
            float[] r6 = new float[r6]
            r6 = {x0080: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            java.lang.String r0 = "alpha"
            android.animation.ObjectAnimator r5 = android.animation.ObjectAnimator.ofFloat(r5, r0, r6)
            r2 = 300(0x12c, double:1.48E-321)
            r5.setDuration(r2)
            r6 = 1054280253(0x3ed70a3d, float:0.42)
            r0 = 0
            r2 = 1058306785(0x3f147ae1, float:0.58)
            r3 = 1065353216(0x3f800000, float:1.0)
            android.view.animation.Interpolator r6 = androidx.core.view.animation.PathInterpolatorCompat.create(r6, r0, r2, r3)
            java.lang.Class<android.animation.TimeInterpolator> r0 = android.animation.TimeInterpolator.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            android.animation.TimeInterpolator r6 = (android.animation.TimeInterpolator) r6
            r5.setInterpolator(r6)
            com.bytedance.android.livesdk.chatroom.viewmodule.n$a r6 = new com.bytedance.android.livesdk.chatroom.viewmodule.n$a
            r6.<init>()
            java.lang.Class<android.animation.Animator$AnimatorListener> r0 = android.animation.Animator.AnimatorListener.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            android.animation.Animator$AnimatorListener r6 = (android.animation.Animator.AnimatorListener) r6
            r5.addListener(r6)
            r4.d = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.PkTaskBannerHolder.<init>(android.view.ViewGroup, com.bytedance.android.livesdk.chatroom.viewmodule.a$f):void");
    }

    public final void a(IBannerShowCallback iBannerShowCallback) {
        this.b = (IBannerShowCallback) ZeusTransformUtils.wrapperContextForParams(iBannerShowCallback, IBannerShowCallback.class, "com.byted.broadcast.lite");
    }

    /* compiled from: BottomRightBannerContainerWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/PkTaskBannerHolder$barAlphaAnimator$1$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "isReverse", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.n$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation, boolean isReverse) {
            if (isReverse) {
                FrameLayout frameLayout = PkTaskBannerHolder.this.c;
                kotlin.jvm.internal.l.b(frameLayout, "barContainerView");
                frameLayout.setVisibility(8);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public View a(ViewGroup viewGroup) {
        kotlin.jvm.internal.l.d(viewGroup, "parentView");
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_banner_holder, "layout", "ttlive_view_pk_banner_holder"), viewGroup, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "LayoutInflater.from(pare…older, parentView, false)");
        return inflate;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void g() {
        BasePkTaskWidget basePkTaskWidget = (BasePkTaskWidget) ZeusTransformUtils.preCheckCast(b(), BasePkTaskWidget.class, "com.byted.broadcast.lite");
        if (basePkTaskWidget != null) {
            basePkTaskWidget.a((IBannerController) ZeusTransformUtils.preCheckCast(this, IBannerController.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void e() {
        this.d.reverse();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void f() {
        this.d.start();
        FrameLayout frameLayout = this.c;
        kotlin.jvm.internal.l.b(frameLayout, "barContainerView");
        frameLayout.setVisibility(0);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void h() {
        this.d.cancel();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void i() {
        IBannerShowCallback iBannerShowCallback = this.b;
        if (iBannerShowCallback != null) {
            iBannerShowCallback.a();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void j() {
        IBannerShowCallback iBannerShowCallback = this.b;
        if (iBannerShowCallback != null) {
            iBannerShowCallback.b();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.BannerHolder
    public void b(ValueAnimator valueAnimator) {
        kotlin.jvm.internal.l.d(valueAnimator, "animator");
        int[] iArr = new int[2];
        ViewGroup.LayoutParams layoutParams = getD().getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        iArr[0] = ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).bottomMargin;
        int i = -getD().getHeight();
        FrameLayout frameLayout = this.c;
        kotlin.jvm.internal.l.b(frameLayout, "barContainerView");
        iArr[1] = i + frameLayout.getHeight();
        valueAnimator.setIntValues(iArr);
    }
}
