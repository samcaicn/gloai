package com.bytedance.android.livesdk.chatroom.viewmodule.drawer.entrance;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.rxutils.autodispose.ab;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.utils.r;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.ILiveParentLoadingView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.LogEvent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.u;

/* compiled from: NewLiveDrawerEntranceWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 E2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001EB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020)H\u0002J\b\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020\u0014H\u0016J\b\u0010.\u001a\u00020)H\u0002J\b\u0010/\u001a\u00020!H\u0002J\b\u00100\u001a\u00020\u0014H\u0002J\u0012\u00101\u001a\u00020)2\b\u00102\u001a\u0004\u0018\u00010\u0003H\u0016J\u001f\u00103\u001a\u00020)2\u0010\u00104\u001a\f\u0012\u0006\b\u0001\u0012\u000206\u0018\u000105H\u0016¢\u0006\u0002\u00107J\u001f\u00108\u001a\u00020)2\u0010\u00104\u001a\f\u0012\u0006\b\u0001\u0012\u000206\u0018\u000105H\u0016¢\u0006\u0002\u00107J\b\u00109\u001a\u00020)H\u0016J\b\u0010:\u001a\u00020)H\u0002J\b\u0010;\u001a\u00020)H\u0002J\b\u0010<\u001a\u00020)H\u0003J\n\u0010=\u001a\u0004\u0018\u00010>H\u0016J\b\u0010?\u001a\u00020)H\u0002J\u001c\u0010@\u001a\u00020)2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060BH\u0002J\b\u0010C\u001a\u00020)H\u0003J\b\u0010D\u001a\u00020)H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "mEntranceAnim", "Lcom/facebook/drawee/view/SimpleDraweeView;", "mEntranceGuideDelayDisposable", "Lio/reactivex/disposables/Disposable;", "mEntranceGuideFadeInAnimSet", "Landroid/animation/AnimatorSet;", "mEntranceGuideFadeOutAnimSet", "mEntranceGuideMarqueeEndDisposable", "mEntranceGuideMarqueeStartDisposable", "mEntranceGuideShowTime", "", "mEntranceIconAnimDisposable", "mEntranceLayout", "Landroid/view/View;", "mEntranceLayoutCollapsedWidth", "", "mEntranceLayoutExpandedWidth", "mEntranceMoreText", "Landroid/widget/TextView;", "mEntranceSwipeDelayDisposable", "mEntranceSwipeLightAnim", "Landroid/animation/ObjectAnimator;", "mEntranceText", "mFirstSearchGuideAnimation", "mFirstSearchView", "mFirstSearchWindow", "Landroid/widget/PopupWindow;", "mIsEndFragment", "", "mMarqueeView", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/AvatarMarqueeView;", "mMarqueeViewMoveInX", "", "mMarqueeViewPlaceHolder", "mSlideLight", "doHideEntranceGuideAnim", "", "doShowSearchGuide", "getCustomPathInterpolator", "Landroid/view/animation/Interpolator;", "getLayoutId", "inflateFirstSearch", "isFirstEnterLive", "measureEntranceLayoutWidth", "onChanged", "kvData", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "resetViews", "showEntrance", "startFirstGuideAnimation", "startShowAnimation", "Landroid/animation/Animator;", "tryShowEntranceGuideAnim", "tryShowEntranceIconAnim", "controller", "Lcom/facebook/drawee/controller/AbstractDraweeController;", "tryShowEntranceSwipeAnim", "tryShowSearchGuide", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class NewLiveDrawerEntranceWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    public static final a a = new a(null);
    private SimpleDraweeView b;
    private TextView c;
    private TextView d;
    private AvatarMarqueeView e;
    private View f;
    private View g;
    private View h;
    private View i;
    private PopupWindow j;
    private AnimatorSet k;
    private AnimatorSet l;
    private Disposable m;
    private Disposable n;
    private Disposable o;
    private Disposable p;
    private Disposable q;
    private ObjectAnimator r;
    private AnimatorSet s;
    private float t = ay.a(16);
    private boolean u;
    private long v;
    private int w;
    private int x;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<NewLiveDrawerEntranceWidget> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((NewLiveDrawerEntranceWidget) ZeusTransformUtils.preCheckCast(obj, NewLiveDrawerEntranceWidget.class, "com.byted.broadcast.lite"));
        }

        public final void a(NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget) {
            NewLiveDrawerEntranceWidget.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<NewLiveDrawerEntranceWidget> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((NewLiveDrawerEntranceWidget) ZeusTransformUtils.preCheckCast(obj, NewLiveDrawerEntranceWidget.class, "com.byted.broadcast.lite"));
        }

        public final void a(NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget) {
            NewLiveDrawerEntranceWidget.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m<T> implements Consumer<NewLiveDrawerEntranceWidget> {
        m() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((NewLiveDrawerEntranceWidget) ZeusTransformUtils.preCheckCast(obj, NewLiveDrawerEntranceWidget.class, "com.byted.broadcast.lite"));
        }

        public final void a(NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget) {
            AvatarMarqueeView avatarMarqueeView = NewLiveDrawerEntranceWidget.this.e;
            if (avatarMarqueeView != null) {
                avatarMarqueeView.a(false);
            }
            NewLiveDrawerEntranceWidget.this.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o<T> implements Consumer<NewLiveDrawerEntranceWidget> {
        o() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((NewLiveDrawerEntranceWidget) ZeusTransformUtils.preCheckCast(obj, NewLiveDrawerEntranceWidget.class, "com.byted.broadcast.lite"));
        }

        public final void a(NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget) {
            com.facebook.drawee.g.a controller;
            Animatable r;
            SimpleDraweeView simpleDraweeView = NewLiveDrawerEntranceWidget.this.b;
            if (simpleDraweeView == null || (controller = simpleDraweeView.getController()) == null || (r = controller.r()) == null) {
                return;
            }
            r.stop();
        }
    }

    public static final /* synthetic */ void a(NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget, Disposable disposable) {
        newLiveDrawerEntranceWidget.n = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget$Companion;", "", "()V", "FIRST_ENTER_LIVE", "", "FL_WEBP_ANIM_PATH", "", "HOMEPAGE_FOLLOW", "HOMEPAGE_REFRESH", "WEBP_ANIM_PATH", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_below_live_drawer_entrance_new, "layout", "ttlive_below_live_drawer_entrance_new");
    }

    public Animator startShowAnimation() {
        if (DrawerGuideUtils.a.d()) {
            return super.startShowAnimation();
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "translationX", ay.a(120), ay.a(120)).setDuration(500L);
        kotlin.jvm.internal.l.b(duration, "ObjectAnimator.ofFloat(c… 120.dp).setDuration(500)");
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(duration, Animator.class, "com.byted.broadcast.lite");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.contentView, "translationX", ay.a(120), 0.0f).setDuration(300L);
        kotlin.jvm.internal.l.b(duration2, "ObjectAnimator.ofFloat(c….dp, 0f).setDuration(300)");
        Animator animator2 = (Animator) ZeusTransformUtils.preCheckCast(duration2, Animator.class, "com.byted.broadcast.lite");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animator, animator2);
        animatorSet.start();
        return (Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite");
    }

    public void a(Object[] objArr) {
        View view = this.contentView;
        this.b = view != null ? (SimpleDraweeView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.entrance_anim, "id", "entrance_anim")), SimpleDraweeView.class, "com.byted.broadcast.lite") : null;
        View view2 = this.contentView;
        this.c = view2 != null ? (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.entrance_text, "id", "entrance_text")), TextView.class, "com.byted.broadcast.lite") : null;
        View view3 = this.contentView;
        this.d = view3 != null ? (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.entrance_text_more, "id", "entrance_text_more")), TextView.class, "com.byted.broadcast.lite") : null;
        View view4 = this.contentView;
        this.e = view4 != null ? (AvatarMarqueeView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.marquee_view, "id", "marquee_view")), AvatarMarqueeView.class, "com.byted.broadcast.lite") : null;
        View view5 = this.contentView;
        this.f = view5 != null ? view5.findViewById(ZeusTransformUtils.mapRes(R.id.marquee_view_placeholder, "id", "marquee_view_placeholder")) : null;
        View view6 = this.contentView;
        this.g = view6 != null ? view6.findViewById(ZeusTransformUtils.mapRes(R.id.entrance_layout, "id", "entrance_layout")) : null;
        View view7 = this.contentView;
        this.h = view7 != null ? view7.findViewById(ZeusTransformUtils.mapRes(R.id.slide_light, "id", "slide_light")) : null;
        boolean z = false;
        if (objArr != null) {
            if ((!(objArr.length == 0)) && ZeusTransformUtils.instanceOf(objArr[0], Boolean.class)) {
                Object obj = objArr[0];
                if (obj == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Boolean");
                }
                z = ((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }
        }
        this.u = z;
    }

    public void b(Object[] objArr) {
        this.dataCenter.a("DATA_DRAWER_LAYOUT_IS_OPEN", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).b("data_keyboard_status_douyin", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.chatroom.e a2 = com.bytedance.android.livesdk.chatroom.e.a();
        kotlin.jvm.internal.l.b(a2, "LiveOntologyInfoManager.getInstance()");
        String reqFrom = a2.getReqFrom();
        if (reqFrom == null) {
            reqFrom = "";
        }
        com.bytedance.android.livesdk.chatroom.e a3 = com.bytedance.android.livesdk.chatroom.e.a();
        kotlin.jvm.internal.l.b(a3, "LiveOntologyInfoManager.getInstance()");
        String title = a3.getTitle();
        this.contentView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(reqFrom, title != null ? title : ""), View.OnClickListener.class, "com.byted.broadcast.lite"));
        c();
    }

    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements View.OnClickListener {
        final /* synthetic */ String b;
        final /* synthetic */ String c;

        f(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str;
            com.bytedance.android.live.base.model.user.h author;
            String id;
            String str2;
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(this.b, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("homepage_follow", CharSequence.class, "com.byted.broadcast.lite"))) {
                com.bytedance.android.livesdk.user.f g = TTLiveSDKContext.getHostService().g();
                kotlin.jvm.internal.l.b(g, "TTLiveSDKContext.getHostService().user()");
                if (!g.d()) {
                    TTLiveSDKContext.getHostService().g().a(NewLiveDrawerEntranceWidget.this.context, LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setSource("live").setFromType(1).build()).subscribe((io.reactivex.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), io.reactivex.Observer.class, "com.byted.broadcast.lite"));
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putString("pull_type", "button");
            bundle.putBoolean("home_refresh", TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.c, CharSequence.class, "com.byted.broadcast.lite")) && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(this.b, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("homepage_fresh", CharSequence.class, "com.byted.broadcast.lite")));
            com.bytedance.android.livesdk.ak.a.a().a(new LogEvent("button"));
            com.bytedance.android.livesdk.drawer.b.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(NewLiveDrawerEntranceWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), true, bundle, NewLiveDrawerEntranceWidget.this.dataCenter);
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.fs;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.HAS_OPEN_DRAWER_BY_CLICK");
            cVar.setValue(true);
            if (NewLiveDrawerEntranceWidget.this.v > 0) {
                HashMap hashMap = new HashMap();
                IService a = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
                kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
                Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                String str3 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                if (currentRoom == null || (str = String.valueOf(currentRoom.getId())) == null) {
                    str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                }
                map.put(DefaultLivePlayerActivity.ROOM_ID, str);
                Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                if (currentRoom != null && (author = currentRoom.author()) != null && (id = author.getId()) != null && (str2 = id.toString()) != null) {
                    str3 = str2;
                }
                map2.put("anchor_id", str3);
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf(System.currentTimeMillis() - NewLiveDrawerEntranceWidget.this.v));
                com.bytedance.android.livesdk.log.h.a().a("livesdk_guide_bubble_after_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
            }
            NewLiveDrawerEntranceWidget.this.b();
        }
    }

    public void a_() {
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        b();
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!isViewValid() || dVar == null) {
            return;
        }
        Object b2 = dVar.b();
        if (!ZeusTransformUtils.instanceOf(b2, Object.class)) {
            b2 = null;
        }
        if (b2 == null) {
            return;
        }
        if (kotlin.jvm.internal.l.a("DATA_DRAWER_LAYOUT_IS_OPEN", dVar.a())) {
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
            if (bool != null ? bool.booleanValue() : false) {
                b();
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.l.a("data_keyboard_status_douyin", dVar.a())) {
            Boolean bool2 = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
            boolean booleanValue = bool2 != null ? bool2.booleanValue() : false;
            if (this.containerView != null) {
                ViewGroup viewGroup = this.containerView;
                kotlin.jvm.internal.l.b(viewGroup, "containerView");
                viewGroup.setVisibility(booleanValue ? 8 : 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        com.facebook.drawee.g.a controller;
        Animatable r;
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.l;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        Disposable disposable = this.m;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.n;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.o;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        Disposable disposable4 = this.p;
        if (disposable4 != null) {
            disposable4.dispose();
        }
        Disposable disposable5 = this.q;
        if (disposable5 != null) {
            disposable5.dispose();
        }
        ObjectAnimator objectAnimator = this.r;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setAlpha(1.0f);
        }
        SimpleDraweeView simpleDraweeView = this.b;
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(0);
        }
        SimpleDraweeView simpleDraweeView2 = this.b;
        if (simpleDraweeView2 != null) {
            simpleDraweeView2.setAlpha(1.0f);
        }
        SimpleDraweeView simpleDraweeView3 = this.b;
        if (simpleDraweeView3 != null && (controller = simpleDraweeView3.getController()) != null && (r = controller.r()) != null) {
            r.stop();
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        AvatarMarqueeView avatarMarqueeView = this.e;
        if (avatarMarqueeView != null) {
            avatarMarqueeView.setVisibility(8);
        }
        AvatarMarqueeView avatarMarqueeView2 = this.e;
        if (avatarMarqueeView2 != null) {
            avatarMarqueeView2.a(true);
        }
        View view = this.f;
        if (view != null) {
            view.setVisibility(8);
        }
        this.v = 0L;
        UIUtils.updateLayoutMargin(this.g, 0, 0, 0, 0);
        AnimatorSet animatorSet3 = this.s;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        View view2 = this.i;
        if (view2 != null) {
            view2.clearAnimation();
        }
        PopupWindow popupWindow = this.j;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    private final void c() {
        com.bytedance.android.livesdk.chatroom.e a2 = com.bytedance.android.livesdk.chatroom.e.a();
        kotlin.jvm.internal.l.b(a2, "LiveOntologyInfoManager.getInstance()");
        String reqFrom = a2.getReqFrom();
        if (reqFrom == null) {
            reqFrom = "";
        }
        com.bytedance.android.livesdk.chatroom.e a3 = com.bytedance.android.livesdk.chatroom.e.a();
        kotlin.jvm.internal.l.b(a3, "LiveOntologyInfoManager.getInstance()");
        String title = a3.getTitle();
        String str = title != null ? title : "";
        String str2 = "asset://com.ss.android.ies.live.sdk/ttlive_drawer_entrance_fl_webp_anim.webp";
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            UIUtils.setText(this.c, (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        } else if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(reqFrom, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("homepage_follow", CharSequence.class, "com.byted.broadcast.lite"))) {
            UIUtils.setText(this.c, (CharSequence) ZeusTransformUtils.preCheckCast("更多关注", CharSequence.class, "com.byted.broadcast.lite"));
        } else if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(reqFrom, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("homepage_fresh", CharSequence.class, "com.byted.broadcast.lite"))) {
            UIUtils.setText(this.c, (CharSequence) ZeusTransformUtils.preCheckCast("更多同城", CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            str2 = "http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_drawer_entrance_webp_anim.webp";
        }
        SimpleDraweeView simpleDraweeView = this.b;
        ViewGroup.LayoutParams layoutParams = simpleDraweeView != null ? simpleDraweeView.getLayoutParams() : null;
        if (layoutParams != null) {
            layoutParams.height = ay.b(kotlin.jvm.internal.l.a("http://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_drawer_entrance_webp_anim.webp", str2) ? 22.0f : 11.3f);
            SimpleDraweeView simpleDraweeView2 = this.b;
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setLayoutParams(layoutParams);
            }
        }
        SimpleDraweeView simpleDraweeView3 = this.b;
        if (simpleDraweeView3 != null) {
            simpleDraweeView3.setVisibility(0);
        }
        com.facebook.drawee.b.a<Object, Object> j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(str2).c(false), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        SimpleDraweeView simpleDraweeView4 = this.b;
        if (simpleDraweeView4 != null) {
            simpleDraweeView4.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        }
        kotlin.jvm.internal.l.b(j2, "controller");
        a(j2);
        if (DrawerGuideUtils.a.d()) {
            this.m = ((y) ZeusTransformUtils.preCheckCast(Observable.just(this).delay(1L, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((ab) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.a_.a(getLifecycle(), Lifecycle.Event.ON_DESTROY), ab.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.rxutils.j.b());
        } else if (!DrawerGuideUtils.a.b()) {
            this.q = ((y) ZeusTransformUtils.preCheckCast(Observable.just(this).delay(5L, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((ab) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.a_.a(getLifecycle(), Lifecycle.Event.ON_DESTROY), ab.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.rxutils.j.b());
        } else {
            j();
        }
    }

    private final void a(com.facebook.drawee.b.a<Object, Object> aVar) {
        if (this.b == null || !n() || DrawerGuideUtils.a.a()) {
            return;
        }
        aVar.a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new n(), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite"));
        this.p = ((y) ZeusTransformUtils.preCheckCast(Observable.just(this).delay(30L, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((ab) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.a_.a(getLifecycle(), Lifecycle.Event.ON_DESTROY), ab.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new o(), Consumer.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.rxutils.j.b());
        DrawerGuideUtils.a.a(true);
    }

    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J$\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget$tryShowEntranceIconAnim$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "", "onFinalImageSet", "", "id", "", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n extends com.facebook.drawee.b.c<Object> {
        n() {
        }

        public void onFinalImageSet(String id, Object imageInfo, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(id, "id");
            if (animatable2 != null) {
                animatable2.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        View view = this.g;
        int width = view != null ? view.getWidth() : 0;
        if (width <= 0) {
            return;
        }
        float a2 = ay.a(64);
        float f2 = width;
        long j2 = ((a2 + f2) * 1000) / 280;
        ObjectAnimator objectAnimator = this.r;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.h, "translationX", -a2, f2);
        this.r = ofFloat;
        if (ofFloat != null) {
            ofFloat.setDuration(j2);
        }
        ObjectAnimator objectAnimator2 = this.r;
        if (objectAnimator2 != null) {
            objectAnimator2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new p(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        ObjectAnimator objectAnimator3 = this.r;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
    }

    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget$tryShowEntranceSwipeAnim$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p extends AnimatorListenerAdapter {
        p() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            View view = NewLiveDrawerEntranceWidget.this.h;
            if (view != null) {
                view.setVisibility(0);
            }
            DrawerGuideUtils.a.b(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            View view = NewLiveDrawerEntranceWidget.this.h;
            if (view != null) {
                view.setVisibility(8);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            View view = NewLiveDrawerEntranceWidget.this.h;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        String str;
        com.bytedance.android.live.base.model.user.h author;
        String id;
        String str2;
        if (com.bytedance.android.livesdk.slideuptip.b.d()) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context, ILiveParentLoadingView.class)) {
            context = null;
        }
        ILiveParentLoadingView iLiveParentLoadingView = (ILiveParentLoadingView) ZeusTransformUtils.preCheckCast(context, ILiveParentLoadingView.class, "com.byted.broadcast.lite");
        if ((iLiveParentLoadingView == null || !iLiveParentLoadingView.isLoadingViewActive()) && !this.u) {
            AnimatorSet animatorSet = this.k;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(100L);
            kotlin.jvm.internal.l.b(duration, "fadeOutAnim");
            duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(p(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            duration.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new j(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            kotlin.jvm.internal.l.b(duration2, "fadeInAnim");
            duration2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(p(), TimeInterpolator.class, "com.byted.broadcast.lite"));
            duration2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new k(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            duration2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new l(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playSequentially((Animator) ZeusTransformUtils.preCheckCast(duration, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(duration2, Animator.class, "com.byted.broadcast.lite"));
            animatorSet2.start();
            this.k = animatorSet2;
            this.o = ((y) ZeusTransformUtils.preCheckCast(Observable.just(this).delay(DrawerGuideUtils.a.f(), TimeUnit.MILLISECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((ab) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.a_.a(getLifecycle(), Lifecycle.Event.ON_DESTROY), ab.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new m(), Consumer.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.rxutils.j.b());
            HashMap hashMap = new HashMap();
            IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
            Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str3 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            if (currentRoom == null || (str = String.valueOf(currentRoom.getId())) == null) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            map.put(DefaultLivePlayerActivity.ROOM_ID, str);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            if (currentRoom != null && (author = currentRoom.author()) != null && (id = author.getId()) != null && (str2 = id.toString()) != null) {
                str3 = str2;
            }
            map2.put("anchor_id", str3);
            com.bytedance.android.livesdk.log.h.a().a("livesdk_guide_bubble_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
            this.v = System.currentTimeMillis();
            DrawerGuideUtils.a.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements ValueAnimator.AnimatorUpdateListener {
        j() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            Float f = (Float) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(animatedValue, Float.class) ? animatedValue : null, Float.class, "com.byted.broadcast.lite");
            if (f != null) {
                float floatValue = ((Number) ZeusTransformUtils.preCheckCast(f, Number.class, "com.byted.broadcast.lite")).floatValue();
                TextView textView = NewLiveDrawerEntranceWidget.this.c;
                if (textView != null) {
                    textView.setAlpha(floatValue);
                }
                SimpleDraweeView simpleDraweeView = NewLiveDrawerEntranceWidget.this.b;
                if (simpleDraweeView != null) {
                    simpleDraweeView.setAlpha(floatValue);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k implements ValueAnimator.AnimatorUpdateListener {
        k() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            Float f = (Float) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(animatedValue, Float.class) ? animatedValue : null, Float.class, "com.byted.broadcast.lite");
            if (f != null) {
                float floatValue = ((Number) ZeusTransformUtils.preCheckCast(f, Number.class, "com.byted.broadcast.lite")).floatValue();
                TextView textView = NewLiveDrawerEntranceWidget.this.d;
                if (textView != null) {
                    textView.setAlpha(floatValue);
                }
                AvatarMarqueeView avatarMarqueeView = NewLiveDrawerEntranceWidget.this.e;
                if (avatarMarqueeView != null) {
                    avatarMarqueeView.setAlpha(floatValue);
                }
                AvatarMarqueeView avatarMarqueeView2 = NewLiveDrawerEntranceWidget.this.e;
                if (avatarMarqueeView2 != null) {
                    avatarMarqueeView2.setTranslationX((1 - floatValue) * NewLiveDrawerEntranceWidget.this.t);
                }
                if (NewLiveDrawerEntranceWidget.this.w <= 0 || NewLiveDrawerEntranceWidget.this.x <= 0) {
                    return;
                }
                UIUtils.updateLayout(NewLiveDrawerEntranceWidget.this.g, (int) (NewLiveDrawerEntranceWidget.this.w + (floatValue * (NewLiveDrawerEntranceWidget.this.x - NewLiveDrawerEntranceWidget.this.w))), -3);
            }
        }
    }

    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget$tryShowEntranceGuideAnim$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l extends AnimatorListenerAdapter {

        /* compiled from: NewLiveDrawerEntranceWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a<T> implements Consumer<NewLiveDrawerEntranceWidget> {
            a() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((NewLiveDrawerEntranceWidget) ZeusTransformUtils.preCheckCast(obj, NewLiveDrawerEntranceWidget.class, "com.byted.broadcast.lite"));
            }

            public final void a(NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget) {
                AvatarMarqueeView avatarMarqueeView = NewLiveDrawerEntranceWidget.this.e;
                if (avatarMarqueeView != null) {
                    avatarMarqueeView.a();
                }
            }
        }

        l() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget = NewLiveDrawerEntranceWidget.this;
            newLiveDrawerEntranceWidget.w = newLiveDrawerEntranceWidget.o();
            TextView textView = NewLiveDrawerEntranceWidget.this.c;
            if (textView != null) {
                textView.setVisibility(8);
            }
            SimpleDraweeView simpleDraweeView = NewLiveDrawerEntranceWidget.this.b;
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(8);
            }
            TextView textView2 = NewLiveDrawerEntranceWidget.this.d;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            AvatarMarqueeView avatarMarqueeView = NewLiveDrawerEntranceWidget.this.e;
            if (avatarMarqueeView != null) {
                avatarMarqueeView.setVisibility(0);
            }
            AvatarMarqueeView avatarMarqueeView2 = NewLiveDrawerEntranceWidget.this.e;
            if (avatarMarqueeView2 != null) {
                List<String> a2 = r.a();
                kotlin.jvm.internal.l.b(a2, "NewFeedStyleUtils.getAvatarList()");
                avatarMarqueeView2.a(s.d((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite"), 3));
            }
            View view = NewLiveDrawerEntranceWidget.this.f;
            if (view != null) {
                view.setVisibility(0);
            }
            UIUtils.updateLayoutMargin(NewLiveDrawerEntranceWidget.this.g, ay.b(6), 0, 0, 0);
            NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget2 = NewLiveDrawerEntranceWidget.this;
            newLiveDrawerEntranceWidget2.x = newLiveDrawerEntranceWidget2.o();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget = NewLiveDrawerEntranceWidget.this;
            NewLiveDrawerEntranceWidget.a(newLiveDrawerEntranceWidget, ((y) ZeusTransformUtils.preCheckCast(Observable.just(newLiveDrawerEntranceWidget).delay(1L, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((ab) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.a_.a(NewLiveDrawerEntranceWidget.this.getLifecycle(), Lifecycle.Event.ON_DESTROY), ab.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.rxutils.j.b()));
            UIUtils.updateLayout(NewLiveDrawerEntranceWidget.this.g, -2, -3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        AnimatorSet animatorSet = this.l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        kotlin.jvm.internal.l.b(duration, "fadeOutAnim");
        duration.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(p(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        duration.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(100L);
        kotlin.jvm.internal.l.b(duration2, "fadeInAnim");
        duration2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(p(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        duration2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        duration2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new d(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially((Animator) ZeusTransformUtils.preCheckCast(duration, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(duration2, Animator.class, "com.byted.broadcast.lite"));
        animatorSet2.start();
        this.k = animatorSet2;
        this.v = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            Float f = (Float) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(animatedValue, Float.class) ? animatedValue : null, Float.class, "com.byted.broadcast.lite");
            if (f != null) {
                float floatValue = ((Number) ZeusTransformUtils.preCheckCast(f, Number.class, "com.byted.broadcast.lite")).floatValue();
                TextView textView = NewLiveDrawerEntranceWidget.this.d;
                if (textView != null) {
                    textView.setAlpha(floatValue);
                }
                AvatarMarqueeView avatarMarqueeView = NewLiveDrawerEntranceWidget.this.e;
                if (avatarMarqueeView != null) {
                    avatarMarqueeView.setAlpha(floatValue);
                }
                AvatarMarqueeView avatarMarqueeView2 = NewLiveDrawerEntranceWidget.this.e;
                if (avatarMarqueeView2 != null) {
                    avatarMarqueeView2.setTranslationX((1 - floatValue) * NewLiveDrawerEntranceWidget.this.t);
                }
                if (NewLiveDrawerEntranceWidget.this.w <= 0 || NewLiveDrawerEntranceWidget.this.x <= 0) {
                    return;
                }
                UIUtils.updateLayout(NewLiveDrawerEntranceWidget.this.g, (int) (NewLiveDrawerEntranceWidget.this.w + (floatValue * (NewLiveDrawerEntranceWidget.this.x - NewLiveDrawerEntranceWidget.this.w))), -3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "anim", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            Object animatedValue = valueAnimator != null ? valueAnimator.getAnimatedValue() : null;
            Float f = (Float) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(animatedValue, Float.class) ? animatedValue : null, Float.class, "com.byted.broadcast.lite");
            if (f != null) {
                float floatValue = ((Number) ZeusTransformUtils.preCheckCast(f, Number.class, "com.byted.broadcast.lite")).floatValue();
                TextView textView = NewLiveDrawerEntranceWidget.this.c;
                if (textView != null) {
                    textView.setAlpha(floatValue);
                }
                SimpleDraweeView simpleDraweeView = NewLiveDrawerEntranceWidget.this.b;
                if (simpleDraweeView != null) {
                    simpleDraweeView.setAlpha(floatValue);
                }
            }
        }
    }

    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget$doHideEntranceGuideAnim$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends AnimatorListenerAdapter {
        d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            TextView textView = NewLiveDrawerEntranceWidget.this.c;
            if (textView != null) {
                textView.setVisibility(0);
            }
            SimpleDraweeView simpleDraweeView = NewLiveDrawerEntranceWidget.this.b;
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(0);
            }
            TextView textView2 = NewLiveDrawerEntranceWidget.this.d;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            AvatarMarqueeView avatarMarqueeView = NewLiveDrawerEntranceWidget.this.e;
            if (avatarMarqueeView != null) {
                avatarMarqueeView.setVisibility(8);
            }
            View view = NewLiveDrawerEntranceWidget.this.f;
            if (view != null) {
                view.setVisibility(8);
            }
            UIUtils.updateLayoutMargin(NewLiveDrawerEntranceWidget.this.g, 0, 0, 0, 0);
            UIUtils.updateLayout(NewLiveDrawerEntranceWidget.this.g, -2, -3);
        }
    }

    private final void j() {
        com.bytedance.android.live.j.a.b bVar;
        if (com.bytedance.android.livesdk.slideuptip.b.d()) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(context, ILiveParentLoadingView.class)) {
            context = null;
        }
        ILiveParentLoadingView iLiveParentLoadingView = (ILiveParentLoadingView) ZeusTransformUtils.preCheckCast(context, ILiveParentLoadingView.class, "com.byted.broadcast.lite");
        if ((iLiveParentLoadingView == null || !iLiveParentLoadingView.isLoadingViewActive()) && !this.u && (bVar = (com.bytedance.android.live.j.a.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.j.a.b.class), com.bytedance.android.live.j.a.b.class, "com.byted.broadcast.lite")) != null && bVar.a()) {
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.livesdk.ao.b.cc;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LAST_FIRST_MORE_SEARCH_GUIDE");
            if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return;
            }
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            ILiveParentLoadingView iLiveParentLoadingView2 = (ILiveParentLoadingView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(context2, ILiveParentLoadingView.class) ? context2 : null, ILiveParentLoadingView.class, "com.byted.broadcast.lite");
            if (iLiveParentLoadingView2 == null || !iLiveParentLoadingView2.isLoadingViewActive()) {
                com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.livesdk.ao.b.cc;
                kotlin.jvm.internal.l.b(cVar2, "LivePluginProperties.LAST_FIRST_MORE_SEARCH_GUIDE");
                cVar2.setValue(true);
                k();
            }
        }
    }

    private final void k() {
        PopupWindow popupWindow = this.j;
        if (popupWindow == null || !popupWindow.isShowing()) {
            l();
            if (this.i != null) {
                m();
            }
        }
    }

    private final void l() {
        if (this.i == null || this.j == null) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_include_first_search_for_dy, "layout", "ttlive_view_include_first_search_for_dy"), this.containerView, false, "com.byted.broadcast.lite");
            this.i = inflate;
            if (inflate != null) {
                inflate.setVisibility(0);
            }
            PopupWindow popupWindow = new PopupWindow(this.i, -2, -2, false);
            this.j = popupWindow;
            if (popupWindow != null) {
                popupWindow.setBackgroundDrawable(null);
            }
            PopupWindow popupWindow2 = this.j;
            if (popupWindow2 != null) {
                popupWindow2.setFocusable(true);
            }
            PopupWindow popupWindow3 = this.j;
            if (popupWindow3 != null) {
                popupWindow3.setOutsideTouchable(true);
            }
            View view = this.i;
            if (view != null) {
                view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PopupWindow popupWindow = NewLiveDrawerEntranceWidget.this.j;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
            View view2 = NewLiveDrawerEntranceWidget.this.i;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            com.bytedance.android.livesdk.ak.a.a().a(new LogEvent("draw"));
            Bundle bundle = new Bundle();
            bundle.putString("pull_type", "draw");
            com.bytedance.android.livesdk.drawer.b.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(NewLiveDrawerEntranceWidget.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), true, bundle, NewLiveDrawerEntranceWidget.this.dataCenter);
        }
    }

    private final void m() {
        AnimatorSet.Builder play;
        AnimatorSet.Builder with;
        if (this.i == null || this.j == null || this.contentView == null) {
            return;
        }
        int b2 = ay.b(-40.0f);
        this.s = new AnimatorSet();
        View view = this.i;
        if (view != null) {
            view.clearAnimation();
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.i, "scaleX", 0.8f, 1.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.i, "scaleY", 0.8f, 1.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.i, "alpha", 0.0f, 1.0f, 1.0f);
        View view2 = this.i;
        if (view2 != null) {
            view2.setPivotX(an.b() - ay.a(66));
        }
        View view3 = this.i;
        if (view3 != null) {
            view3.setPivotY((view3 != null ? view3.getHeight() : 0) / 2);
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.setDuration(300L);
        }
        AnimatorSet animatorSet2 = this.s;
        if (animatorSet2 != null && (play = animatorSet2.play((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"))) != null && (with = play.with((Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"))) != null) {
            with.with((Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"));
        }
        AnimatorSet animatorSet3 = this.s;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
        AnimatorSet animatorSet4 = this.s;
        if (animatorSet4 != null) {
            animatorSet4.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new i(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        }
        try {
            PopupWindow popupWindow = this.j;
            if (popupWindow != null) {
                popupWindow.showAsDropDown(this.contentView, b2, 0);
            }
            View view4 = this.i;
            if (view4 != null) {
                view4.setLayerType(2, null);
            }
        } catch (WindowManager.BadTokenException unused) {
            com.bytedance.android.live.core.b_.a.c("LiveDrawerEntranceWidget.showMoreAnchorGuide", "BadTokenException");
        }
    }

    /* compiled from: NewLiveDrawerEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget$startFirstGuideAnimation$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends AnimatorListenerAdapter {

        /* compiled from: NewLiveDrawerEntranceWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "obj", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/drawer/entrance/NewLiveDrawerEntranceWidget;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a<T> implements Consumer<NewLiveDrawerEntranceWidget> {
            public static final a a = new a();

            a() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((NewLiveDrawerEntranceWidget) ZeusTransformUtils.preCheckCast(obj, NewLiveDrawerEntranceWidget.class, "com.byted.broadcast.lite"));
            }

            public final void a(NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget) {
                kotlin.jvm.internal.l.d(newLiveDrawerEntranceWidget, "obj");
                newLiveDrawerEntranceWidget.b();
            }
        }

        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            super.onAnimationEnd(animation);
            ((y) ZeusTransformUtils.preCheckCast(Observable.just(NewLiveDrawerEntranceWidget.this).delay(7000L, TimeUnit.MILLISECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).as((ObservableConverter) ZeusTransformUtils.preCheckCast(NewLiveDrawerEntranceWidget.this.autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(a.a, Consumer.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.rxutils.j.b());
            View view = NewLiveDrawerEntranceWidget.this.i;
            if (view != null) {
                view.setLayerType(0, null);
            }
        }
    }

    private final boolean n() {
        return com.bytedance.android.livesdk.chatroom.e.c() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int o() {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        View view = this.g;
        if (view != null) {
            view.measure(makeMeasureSpec, makeMeasureSpec);
        }
        View view2 = this.g;
        if (view2 != null) {
            return view2.getMeasuredWidth();
        }
        return 0;
    }

    private final Interpolator p() {
        Interpolator create = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
        kotlin.jvm.internal.l.b(create, "PathInterpolatorCompat.c…ate(0.42f, 0f, 0.58f, 1f)");
        return create;
    }
}
