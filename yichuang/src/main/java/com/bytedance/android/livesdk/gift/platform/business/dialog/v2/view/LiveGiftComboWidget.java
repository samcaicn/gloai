package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.ComboBottomAnimationView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.combo.LiveGiftComboViewNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveGiftComboWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\u0012\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0002J\u001f\u0010\u001a\u001a\u00020\u00142\u0010\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u00142\u0010\u0010\u001b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0002\u0010\u001eJ\b\u0010 \u001a\u00020\u0014H\u0016J\u0016\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0010J\u0016\u0010$\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0010R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftComboWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "_comboView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/LiveGiftComboViewNew;", "_groupHintView", "Lcom/airbnb/lottie/LottieAnimationView;", "comboView", "getComboView", "()Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/LiveGiftComboViewNew;", "groupHintView", "getGroupHintView", "()Lcom/airbnb/lottie/LottieAnimationView;", "mComboBottomAnimationView", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/combo/ComboBottomAnimationView;", "mComboCount", "", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "countHintTime", "", "getLayoutId", "handleState", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "hideComboView", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "showComboView", "x", "y", "showGuideView", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGiftComboWidget extends LiveRecyclableWidget {
    private ComboBottomAnimationView a;
    private int b;
    private final RoomContext c;
    private LiveGiftComboViewNew d;
    private LottieAnimationView e;

    /* compiled from: LiveGiftComboWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/livesdk/gift/platform/business/dialog/v2/viewmodel/GiftStateMachineConfig$State;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<GiftStateMachineConfig.g> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((GiftStateMachineConfig.g) ZeusTransformUtils.preCheckCast(obj, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }

        public final void a(GiftStateMachineConfig.g gVar) {
            LiveGiftComboWidget.a(LiveGiftComboWidget.this, (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
        }
    }

    public LiveGiftComboWidget() {
        com.bytedance.live.datacontext.DataContext a2 = com.bytedance.live.datacontext.DataContexts.a(RoomContext.class);
        this.c = (RoomContext) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a2, RoomContext.class) ? a2 : null, RoomContext.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(LiveGiftComboWidget liveGiftComboWidget, GiftStateMachineConfig.g gVar) {
        liveGiftComboWidget.a((GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite"));
    }

    public final LiveGiftComboViewNew b() {
        if (!u()) {
            return null;
        }
        if (this.d == null) {
            LiveGiftComboViewNew liveGiftComboViewNew = new LiveGiftComboViewNew(this.context);
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.addView((View) ZeusTransformUtils.preCheckCast(liveGiftComboViewNew, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-2, -2), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                viewGroup2.requestLayout();
            }
            this.d = liveGiftComboViewNew;
        }
        return this.d;
    }

    public final LottieAnimationView c() {
        if (!u()) {
            return null;
        }
        if (this.e == null) {
            LottieAnimationView lottieAnimationView = new LottieAnimationView(this.context);
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.addView((View) ZeusTransformUtils.preCheckCast(lottieAnimationView, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(ay.b(80), ay.b(160)), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 != null) {
                viewGroup2.requestLayout();
            }
            this.e = lottieAnimationView;
            if (lottieAnimationView != null) {
                lottieAnimationView.setImageAssetsFolder("images");
            }
            LottieAnimationView lottieAnimationView2 = this.e;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setAnimation("ttlive_gift_group_guide.json");
            }
            LottieAnimationView lottieAnimationView3 = this.e;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setRepeatCount(2);
            }
            LottieAnimationView lottieAnimationView4 = this.e;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.addAnimatorListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new a(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            }
        }
        return this.e;
    }

    /* compiled from: LiveGiftComboWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/gift/platform/business/dialog/v2/view/LiveGiftComboWidget$groupHintView$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            LottieAnimationView lottieAnimationView = LiveGiftComboWidget.this.e;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            super.onAnimationCancel(animation);
            LottieAnimationView lottieAnimationView = LiveGiftComboWidget.this.e;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
        }
    }

    public void a(Object[] objArr) {
        this.a = (ComboBottomAnimationView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.combo_bottom_animation, "id", "combo_bottom_animation")), ComboBottomAnimationView.class, "com.byted.broadcast.lite");
    }

    public void a_() {
        d();
        this.e = (LottieAnimationView) ZeusTransformUtils.preCheckCast((Object) null, LottieAnimationView.class, "com.byted.broadcast.lite");
        ComboBottomAnimationView comboBottomAnimationView = this.a;
        if (comboBottomAnimationView != null) {
            comboBottomAnimationView.a();
        }
    }

    public void b(Object[] objArr) {
        com.bytedance.android.livesdk.gift.util.a.a("GifDialogViewModel", (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite"), false, 8, null);
    }

    private final void a(GiftStateMachineConfig.g gVar) {
        RoomContext roomContext;
        w<Boolean> c;
        GiftStateMachineConfig.g gVar2 = (GiftStateMachineConfig.g) ZeusTransformUtils.wrapperContextForParams(gVar, GiftStateMachineConfig.g.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.b.class) && this.b != ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getB() && (roomContext = this.c) != null && (c = roomContext.c()) != null && ((Boolean) ZeusTransformUtils.preCheckCast(c.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            int b2 = ((GiftStateMachineConfig.a.b) ZeusTransformUtils.preCheckCast(gVar2, GiftStateMachineConfig.a.b.class, "com.byted.broadcast.lite")).getB();
            this.b = b2;
            ComboBottomAnimationView comboBottomAnimationView = this.a;
            if (comboBottomAnimationView != null) {
                comboBottomAnimationView.a(b2);
            }
        }
        if (ZeusTransformUtils.instanceOf(gVar2, GiftStateMachineConfig.a.d.class)) {
            this.b = 0;
            ComboBottomAnimationView comboBottomAnimationView2 = this.a;
            if (comboBottomAnimationView2 != null) {
                comboBottomAnimationView2.a(0);
            }
        }
    }

    public final void a(int i, int i2) {
        LiveGiftComboViewNew b2 = b();
        ViewGroup.LayoutParams layoutParams = b2 != null ? b2.getLayoutParams() : null;
        if (ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = i2 - ay.b(75);
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).leftMargin = i - ay.b(35);
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).rightMargin = ay.b(-35);
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).bottomMargin = ay.b(-75);
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
        LiveGiftComboViewNew b3 = b();
        if (b3 != null) {
            b3.setVisibility(0);
        }
    }

    public final void b(int i, int i2) {
        LottieAnimationView c = c();
        ViewGroup.LayoutParams layoutParams = c != null ? c.getLayoutParams() : null;
        if (ZeusTransformUtils.instanceOf(layoutParams, FrameLayout.LayoutParams.class)) {
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = i2 - ay.b(60);
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).leftMargin = i;
        }
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.requestLayout();
        }
        e();
    }

    private final void d() {
        this.d = (LiveGiftComboViewNew) ZeusTransformUtils.preCheckCast((Object) null, LiveGiftComboViewNew.class, "com.byted.broadcast.lite");
    }

    private final void e() {
        LottieAnimationView c = c();
        if (c != null) {
            c.setVisibility(0);
        }
        LottieAnimationView c2 = c();
        if (c2 != null) {
            c2.playAnimation();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_base_gift_combo_widget, "layout", "ttlive_base_gift_combo_widget");
    }
}
