package com.bytedance.android.livesdk.rank.entrance.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.event.bg;
import com.bytedance.android.livesdk.rank.entrance.animator.IAnimListener;
import com.bytedance.android.livesdk.rank.entrance.animator.IVerticalRollingOverView;
import com.bytedance.android.livesdk.rank.entrance.animator.RankAnimatorManager;
import com.bytedance.android.livesdk.rank.entrance.model.IAnimData;
import com.bytedance.android.livesdk.rank.entrance.model.RankEntranceAction;
import com.bytedance.android.livesdk.rank.entrance.model.RankEntranceData;
import com.bytedance.android.livesdk.rank.entrance.model.RankPage;
import com.bytedance.android.livesdk.rank.entrance.repository.GlobalRankEntranceRepository;
import com.bytedance.android.livesdk.rank.entrance.utils.RankEntranceLogger;
import com.bytedance.android.livesdk.rank.entrance.view.RankAnimationViewV3;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: RankEntranceWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \\2\u00020\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004:\u0001\\B\u0005¢\u0006\u0002\u0010\u0006J\u0012\u00103\u001a\u0002042\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0002J\u0010\u00109\u001a\u0002042\u0006\u0010:\u001a\u00020;H\u0002J\u0010\u0010<\u001a\u0002042\u0006\u0010:\u001a\u00020;H\u0002J\b\u0010=\u001a\u000206H\u0016J\u0010\u0010>\u001a\u0002042\u0006\u00107\u001a\u000208H\u0016J\u0010\u0010?\u001a\u0002042\u0006\u00107\u001a\u000208H\u0016J\u0012\u0010@\u001a\u0002042\b\u0010A\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010B\u001a\u0002042\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001f\u0010C\u001a\u0002042\u0010\u0010D\u001a\f\u0012\u0006\b\u0001\u0012\u00020F\u0018\u00010EH\u0016¢\u0006\u0002\u0010GJ\u001f\u0010H\u001a\u0002042\u0010\u0010D\u001a\f\u0012\u0006\b\u0001\u0012\u00020F\u0018\u00010EH\u0016¢\u0006\u0002\u0010GJ\b\u0010I\u001a\u000204H\u0016J\b\u0010J\u001a\u000204H\u0016J\b\u0010K\u001a\u000204H\u0016J\b\u0010L\u001a\u000204H\u0002J\u0010\u0010M\u001a\u0002042\u0006\u00107\u001a\u000208H\u0002J\b\u0010N\u001a\u000204H\u0002J\b\u0010O\u001a\u000204H\u0002J\u0012\u0010P\u001a\u0002042\b\u0010Q\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010R\u001a\u000204H\u0002J\u0010\u0010S\u001a\u0002042\u0006\u0010:\u001a\u00020;H\u0002J \u0010T\u001a\u0002042\u0006\u0010U\u001a\u0002062\u0006\u0010V\u001a\u00020\n2\u0006\u0010W\u001a\u00020XH\u0002J\u0010\u0010Y\u001a\u0002062\u0006\u0010U\u001a\u000206H\u0002J\u0010\u0010Z\u001a\u0002042\u0006\u0010:\u001a\u00020;H\u0002J\u0010\u0010[\u001a\u0002042\u0006\u0010:\u001a\u00020;H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\u001a\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010%\u001a\n \u001c*\u0004\u0018\u00010&0&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b'\u0010(R#\u0010*\u001a\n \u001c*\u0004\u0018\u00010+0+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b,\u0010-R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/widget/RankEntranceWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdk/rank/entrance/animator/IAnimListener;", "Lcom/bytedance/android/livesdk/rank/ISetUtilWrapper;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "action", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceAction;", "hideAnimation", "", "mAnimationViewA", "Lcom/bytedance/android/livesdk/rank/entrance/view/RankAnimationViewV3;", "mAnimationViewB", "mBackToRoomUtilWrapper", "Lcom/bytedance/android/livesdk/rank/IRankUtilWrapper;", "mContentAlpha", "Landroid/animation/Animator;", "mContentWidthAnim", "mEventDisposable", "Lio/reactivex/disposables/Disposable;", "mLoopAlpha", "Landroid/animation/AnimatorSet;", "mLoopAnimDisposable", "mLynxDailyRankDialog", "Landroidx/fragment/app/DialogFragment;", "mRankAnimContainer", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "getMRankAnimContainer", "()Landroid/widget/FrameLayout;", "mRankAnimContainer$delegate", "Lkotlin/Lazy;", "mRankAnimationManager", "Lcom/bytedance/android/livesdk/rank/entrance/animator/RankAnimatorManager;", "mRankEntranceLogger", "Lcom/bytedance/android/livesdk/rank/entrance/utils/RankEntranceLogger;", "mRankIcon", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getMRankIcon", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "mRankIcon$delegate", "mRankText", "Landroid/widget/TextView;", "getMRankText", "()Landroid/widget/TextView;", "mRankText$delegate", "mRepository", "Lcom/bytedance/android/livesdk/rank/entrance/repository/GlobalRankEntranceRepository;", "mRoomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "applyAction", "", "calculateNextAnimContainerWidth", "", "animData", "Lcom/bytedance/android/livesdk/rank/entrance/model/IAnimData;", "changeToLoopMode", "rankEntranceData", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceData;", "changeToStaticMode", "getLayoutId", "onAnimEnd", "onAnimStart", "onChanged", "kvData", "onEntranceAction", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onResume", "onStop", "onUnload", "openDailyRankDialog", "playRankAnimContainerWidthAnim", "resetRankAnimContainer", "resetRankAnimationView", "setRankUtilWrapper", "utilForRank", "setupRankAnimationView", "showContentWithAlpha", "showNativeDailyRankDialog", "openType", "showKtvRank", "timeStamp", "", "transformOpenTypeToNative", "updateLoopModeData", "updateStaticModeText", "Companion", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RankEntranceWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, com.bytedance.android.livesdk.rank.d, IAnimListener {
    public static final a a = new a(null);
    private GlobalRankEntranceRepository b;
    private com.bytedance.android.livesdk.chatroom.i c;
    private RankEntranceLogger d;
    private final kotlin.g e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final kotlin.g f = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final kotlin.g g = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private RankAnimationViewV3 h;
    private RankAnimationViewV3 i;
    private RankAnimatorManager j;
    private Disposable k;
    private Disposable l;
    private Animator m;
    private Animator n;
    private AnimatorSet o;
    private DialogFragment p;
    private com.bytedance.android.livesdk.rank.c q;
    private boolean r;
    private RankEntranceAction s;

    /* JADX INFO: Access modifiers changed from: private */
    public final HSImageView b() {
        return (HSImageView) ZeusTransformUtils.preCheckCast(this.e.a(), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final TextView c() {
        return (TextView) ZeusTransformUtils.preCheckCast(this.f.a(), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout d() {
        return (FrameLayout) ZeusTransformUtils.preCheckCast(this.g.a(), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a(Object[] objArr) {
    }

    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceAction;", "onChanged"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e<T> implements Observer<RankEntranceAction> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((RankEntranceAction) ZeusTransformUtils.preCheckCast(obj, RankEntranceAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(RankEntranceAction rankEntranceAction) {
            RankEntranceWidget.this.a(rankEntranceAction);
        }
    }

    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/WannaSendGiftEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class g<T> implements Consumer<bg> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((bg) ZeusTransformUtils.preCheckCast(obj, bg.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(bg bgVar) {
            DialogFragment dialogFragment = RankEntranceWidget.this.p;
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "integer", "", "invoke", "(Ljava/lang/Integer;)Ljava/lang/Void;"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i extends m implements Function1 {
        final /* synthetic */ int b;
        final /* synthetic */ boolean c;
        final /* synthetic */ long d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(int i, boolean z, long j) {
            super(1);
            this.b = i;
            this.c = z;
            this.d = j;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final Void a(Integer num) {
            RankEntranceWidget.this.a(this.b, this.c, this.d);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/rank/entrance/widget/RankEntranceWidget;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class k<T> implements Consumer<RankEntranceWidget> {
        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((RankEntranceWidget) ZeusTransformUtils.preCheckCast(obj, RankEntranceWidget.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(RankEntranceWidget rankEntranceWidget) {
            RankAnimatorManager rankAnimatorManager = RankEntranceWidget.this.j;
            if (rankAnimatorManager != null) {
                rankAnimatorManager.a(true, 0L);
            }
        }
    }

    public RankEntranceWidget() {
        Disposable disposed = Disposables.disposed();
        kotlin.jvm.internal.l.b(disposed, "Disposables.disposed()");
        this.k = disposed;
        Disposable disposed2 = Disposables.disposed();
        kotlin.jvm.internal.l.b(disposed2, "Disposables.disposed()");
        this.l = disposed2;
    }

    public static final /* synthetic */ void a(RankEntranceWidget rankEntranceWidget, Disposable disposable) {
        rankEntranceWidget.k = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/widget/RankEntranceWidget$Companion;", "", "()V", "TAG", "", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/widget/HSImageView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends m implements Function0<HSImageView> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HSImageView invoke() {
            return (HSImageView) ZeusTransformUtils.preCheckCast(RankEntranceWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.rank_entrance_icon, "id", "rank_entrance_icon")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d extends m implements Function0<TextView> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) ZeusTransformUtils.preCheckCast(RankEntranceWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.rank_entrance_text, "id", "rank_entrance_text")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<FrameLayout> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FrameLayout invoke() {
            return (FrameLayout) ZeusTransformUtils.preCheckCast(RankEntranceWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.rank_animation_container, "id", "rank_animation_container")), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0173  */
    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.lang.Object[] r8) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.rank.entrance.widget.RankEntranceWidget.b(java.lang.Object[]):void");
    }

    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RankEntranceWidget.this.k();
        }
    }

    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/rank/entrance/widget/RankEntranceWidget$onLoad$4", "Lcom/bytedance/android/live/browser/jsbridge/BaseJsBridgeMethodFactory;", "provideStatelessMethods", "", "", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "manager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h extends com.bytedance.android.live.browser.jsbridge.c {
        h() {
        }

        public Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> b(com.bytedance.android.live.browser.jsbridge.d dVar) {
            kotlin.jvm.internal.l.d((com.bytedance.android.live.browser.jsbridge.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.android.live.browser.jsbridge.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "manager");
            Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            map.put("dailyrankGotoLive", new com.bytedance.android.livesdk.rank.entrance.c.a(RankEntranceWidget.this.dataCenter, RankEntranceWidget.this.q));
            map.put("openCart", new com.bytedance.android.livesdk.rank.entrance.c.c(RankEntranceWidget.this.dataCenter));
            map.put("hasCart", new com.bytedance.android.livesdk.rank.entrance.c.b(RankEntranceWidget.this.dataCenter));
            return map;
        }
    }

    private final void e() {
        RankAnimatorManager rankAnimatorManager;
        d().removeAllViews();
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        this.h = new RankAnimationViewV3(context);
        Context context2 = this.context;
        kotlin.jvm.internal.l.b(context2, "context");
        this.i = new RankAnimationViewV3(context2);
        d().addView((View) ZeusTransformUtils.preCheckCast(this.h, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        d().addView((View) ZeusTransformUtils.preCheckCast(this.i, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        RankAnimationViewV3 rankAnimationViewV3 = this.h;
        RankAnimationViewV3 rankAnimationViewV32 = this.i;
        if (rankAnimationViewV3 == null || rankAnimationViewV32 == null || (rankAnimatorManager = this.j) == null) {
            return;
        }
        rankAnimatorManager.a((IVerticalRollingOverView) ZeusTransformUtils.preCheckCast(rankAnimationViewV3, IVerticalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (IVerticalRollingOverView) ZeusTransformUtils.preCheckCast(rankAnimationViewV32, IVerticalRollingOverView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_rank_entrance_v3, "layout", "ttlive_view_rank_entrance_v3");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RankEntranceAction rankEntranceAction) {
        if (rankEntranceAction != null) {
            Logger.d("RankEntranceWidget", "onAction, " + rankEntranceAction);
            if (rankEntranceAction.getData().getHidden() || rankEntranceAction.getData().b() == null) {
                View view = this.contentView;
                kotlin.jvm.internal.l.b(view, "contentView");
                ay.a(view);
                return;
            }
            View view2 = this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            ay.c(view2);
            RankEntranceLogger rankEntranceLogger = this.d;
            if (rankEntranceLogger != null) {
                RankPage b2 = rankEntranceAction.getData().b();
                int rankType = b2 != null ? b2.getRankType() : 0;
                RankPage b3 = rankEntranceAction.getData().b();
                rankEntranceLogger.a(rankType, b3 != null ? b3.getB() : 0, false);
            }
            b(rankEntranceAction);
        }
    }

    private final void b(RankEntranceAction rankEntranceAction) {
        this.s = rankEntranceAction;
        if (rankEntranceAction != null) {
            int i2 = com.bytedance.android.livesdk.rank.entrance.widget.a.a[rankEntranceAction.getAction().ordinal()];
            if (i2 == 1) {
                a(rankEntranceAction.getData());
                return;
            }
            if (i2 == 2) {
                b(rankEntranceAction.getData());
            } else if (i2 == 3) {
                d(rankEntranceAction.getData());
            } else {
                if (i2 != 4) {
                    return;
                }
                c(rankEntranceAction.getData());
            }
        }
    }

    private final void a(RankEntranceData rankEntranceData) {
        f();
        com.bytedance.android.livesdk.chatroom.n.l.a(b(), rankEntranceData.getIcon());
        TextView c2 = c();
        kotlin.jvm.internal.l.b(c2, "mRankText");
        ay.c((View) ZeusTransformUtils.preCheckCast(c2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        b(rankEntranceData);
    }

    private final void b(RankEntranceData rankEntranceData) {
        String content;
        TextView c2 = c();
        kotlin.jvm.internal.l.b(c2, "mRankText");
        RankPage b2 = rankEntranceData.b();
        c2.setText((CharSequence) ((b2 == null || (content = b2.getContent()) == null) ? ZeusTransformUtils.preCheckCast("", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ZeusTransformUtils.preCheckCast(content, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    private final void c(RankEntranceData rankEntranceData) {
        RankAnimatorManager rankAnimatorManager = this.j;
        if (rankAnimatorManager != null) {
            rankAnimatorManager.a(rankEntranceData);
        }
    }

    private final void d(RankEntranceData rankEntranceData) {
        TextView c2 = c();
        if (c2 != null) {
            ay.a((View) ZeusTransformUtils.preCheckCast(c2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        RankAnimatorManager rankAnimatorManager = this.j;
        if (rankAnimatorManager != null) {
            rankAnimatorManager.a(rankEntranceData);
        }
        e();
        e(rankEntranceData);
    }

    private final void e(RankEntranceData rankEntranceData) {
        String str;
        if (this.r) {
            View view = this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            ay.c(view);
            RankAnimationViewV3 rankAnimationViewV3 = this.h;
            if (rankAnimationViewV3 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(rankAnimationViewV3, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            com.bytedance.android.livesdk.chatroom.n.l.a(b(), rankEntranceData.getIcon());
            RankAnimationViewV3 rankAnimationViewV32 = this.h;
            if (rankAnimationViewV32 != null) {
                RankPage b2 = rankEntranceData.b();
                if (b2 == null || (str = b2.getContent()) == null) {
                    str = "";
                }
                rankAnimationViewV32.a(str);
            }
            Observable delay = Observable.just(this).delay(5000L, TimeUnit.MILLISECONDS);
            kotlin.jvm.internal.l.b(delay, "Observable.just(this)\n  …L, TimeUnit.MILLISECONDS)");
            Disposable subscribe = com.bytedance.android.live.core.rxutils.k.b(delay).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            kotlin.jvm.internal.l.b(subscribe, "Observable.just(this)\n  …rue, 0)\n                }");
            this.k = subscribe;
            return;
        }
        Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f), Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.m = animator;
        if (animator != null) {
            animator.setDuration(300L);
        }
        Animator animator2 = this.m;
        if (animator2 != null) {
            animator2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        Animator animator3 = this.m;
        if (animator3 != null) {
            animator3.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new l(rankEntranceData), Animator.AnimatorListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        Animator animator4 = this.m;
        if (animator4 != null) {
            animator4.start();
        }
    }

    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/rank/entrance/widget/RankEntranceWidget$showContentWithAlpha$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "onAnimationStart", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class l extends AnimatorListenerAdapter {
        final /* synthetic */ RankEntranceData b;

        /* compiled from: RankEntranceWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\b\u0004*\u0001\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "com/bytedance/android/livesdk/rank/entrance/widget/RankEntranceWidget$showContentWithAlpha$2", "kotlin.jvm.PlatformType", "accept", "(Lcom/bytedance/android/livesdk/rank/entrance/widget/RankEntranceWidget$showContentWithAlpha$2;)V"}, k = 3, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        static final class a<T> implements Consumer<l> {
            a() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((l) ZeusTransformUtils.preCheckCast(obj, l.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            public final void a(l lVar) {
                RankAnimatorManager rankAnimatorManager = RankEntranceWidget.this.j;
                if (rankAnimatorManager != null) {
                    rankAnimatorManager.a(true, 0L);
                }
            }
        }

        l(RankEntranceData rankEntranceData) {
            this.b = rankEntranceData;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            String str;
            View view = RankEntranceWidget.this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            view.setAlpha(0.0f);
            View view2 = RankEntranceWidget.this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            ay.c(view2);
            RankAnimationViewV3 rankAnimationViewV3 = RankEntranceWidget.this.h;
            if (rankAnimationViewV3 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(rankAnimationViewV3, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            com.bytedance.android.livesdk.chatroom.n.l.a(RankEntranceWidget.this.b(), this.b.getIcon());
            RankAnimationViewV3 rankAnimationViewV32 = RankEntranceWidget.this.h;
            if (rankAnimationViewV32 != null) {
                RankPage b = this.b.b();
                if (b == null || (str = b.getContent()) == null) {
                    str = "";
                }
                rankAnimationViewV32.a(str);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            RankEntranceWidget rankEntranceWidget = RankEntranceWidget.this;
            Observable delay = Observable.just(this).delay(5000L, TimeUnit.MILLISECONDS);
            kotlin.jvm.internal.l.b(delay, "Observable.just(this)\n  …L, TimeUnit.MILLISECONDS)");
            Disposable subscribe = com.bytedance.android.live.core.rxutils.k.b(delay).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            kotlin.jvm.internal.l.b(subscribe, "Observable.just(this)\n  …                        }");
            RankEntranceWidget.a(rankEntranceWidget, subscribe);
        }
    }

    private final void f() {
        RankAnimatorManager rankAnimatorManager = this.j;
        if (rankAnimatorManager != null) {
            rankAnimatorManager.a();
        }
        d().removeAllViews();
        j();
    }

    private final void j() {
        FrameLayout d2 = d();
        kotlin.jvm.internal.l.b(d2, "mRankAnimContainer");
        ViewGroup.LayoutParams layoutParams = d2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
            FrameLayout d3 = d();
            kotlin.jvm.internal.l.b(d3, "mRankAnimContainer");
            d3.setLayoutParams(layoutParams);
        }
    }

    @Override // com.bytedance.android.livesdk.rank.entrance.animator.IAnimListener
    public void a(IAnimData iAnimData) {
        IAnimData iAnimData2 = (IAnimData) ZeusTransformUtils.wrapperContextForParams(iAnimData, IAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(iAnimData2, "animData");
        RankEntranceLogger rankEntranceLogger = this.d;
        if (rankEntranceLogger != null) {
            rankEntranceLogger.a(iAnimData2.getB().getRankType(), iAnimData2.getB().getB(), false);
        }
    }

    @Override // com.bytedance.android.livesdk.rank.entrance.animator.IAnimListener
    public void b(IAnimData iAnimData) {
        IAnimData iAnimData2 = (IAnimData) ZeusTransformUtils.wrapperContextForParams(iAnimData, IAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.d(iAnimData2, "animData");
        c(iAnimData2);
    }

    private final void c(IAnimData iAnimData) {
        IAnimData iAnimData2 = (IAnimData) ZeusTransformUtils.wrapperContextForParams(iAnimData, IAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        FrameLayout d2 = d();
        kotlin.jvm.internal.l.b(d2, "mRankAnimContainer");
        ViewGroup.LayoutParams layoutParams = d2.getLayoutParams();
        FrameLayout d3 = d();
        kotlin.jvm.internal.l.b(d3, "mRankAnimContainer");
        int measuredWidth = d3.getMeasuredWidth();
        if (measuredWidth == 0) {
            return;
        }
        int d4 = d(iAnimData2);
        if (layoutParams != null) {
            if (this.r) {
                layoutParams.width = d4;
                FrameLayout d5 = d();
                kotlin.jvm.internal.l.b(d5, "mRankAnimContainer");
                d5.setLayoutParams(layoutParams);
                return;
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(measuredWidth, d4);
            ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new j(layoutParams, d4, measuredWidth), ValueAnimator.AnimatorUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Animator animator = (Animator) ZeusTransformUtils.preCheckCast(ofInt, Animator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.n = animator;
            if (animator != null) {
                animator.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f), TimeInterpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            Animator animator2 = this.n;
            if (animator2 != null) {
                animator2.setDuration(300L);
            }
            Animator animator3 = this.n;
            if (animator3 != null) {
                animator3.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RankEntranceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/rank/entrance/widget/RankEntranceWidget$playRankAnimContainerWidthAnim$1$1$1", "com/bytedance/android/livesdk/rank/entrance/widget/RankEntranceWidget$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ ViewGroup.LayoutParams b;
        final /* synthetic */ int c;
        final /* synthetic */ int d;

        j(ViewGroup.LayoutParams layoutParams, int i, int i2) {
            this.b = layoutParams;
            this.c = i;
            this.d = i2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = this.b;
            kotlin.jvm.internal.l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue != null) {
                layoutParams.width = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                FrameLayout d = RankEntranceWidget.this.d();
                kotlin.jvm.internal.l.b(d, "mRankAnimContainer");
                d.setLayoutParams(this.b);
                return;
            }
            throw new u("null cannot be cast to non-null type kotlin.Int");
        }
    }

    private final int d(IAnimData iAnimData) {
        IAnimData iAnimData2 = (IAnimData) ZeusTransformUtils.wrapperContextForParams(iAnimData, IAnimData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        RankAnimationViewV3 rankAnimationViewV3 = this.h;
        if (rankAnimationViewV3 != null) {
            return (int) rankAnimationViewV3.getTextView().getPaint().measureText(iAnimData2.getB().getContent());
        }
        return 0;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onStop() {
        super.onStop();
        RankAnimatorManager rankAnimatorManager = this.j;
        if (rankAnimatorManager != null) {
            rankAnimatorManager.b();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onResume() {
        super.onResume();
        RankAnimatorManager rankAnimatorManager = this.j;
        if (rankAnimatorManager != null) {
            rankAnimatorManager.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k() {
        /*
            r19 = this;
            r6 = r19
            com.bytedance.android.livesdk.rank.entrance.a.g r0 = r6.j
            if (r0 == 0) goto Lb
            com.bytedance.android.livesdk.rank.entrance.d.b r0 = r0.getJ()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.lang.String r7 = "com.byted.broadcast.lite"
            r1 = 0
            if (r0 != 0) goto L3c
            com.bytedance.android.livesdk.rank.entrance.e.c r2 = r6.b
            if (r2 == 0) goto L3a
            com.bytedance.ies.sdk.widgets.e r2 = r2.a()
            if (r2 == 0) goto L3a
            java.lang.Object r2 = r2.getValue()
            java.lang.Class<com.bytedance.android.livesdk.rank.entrance.d.c> r3 = com.bytedance.android.livesdk.rank.entrance.model.RankEntranceAction.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r7)
            com.bytedance.android.livesdk.rank.entrance.d.c r2 = (com.bytedance.android.livesdk.rank.entrance.model.RankEntranceAction) r2
            if (r2 == 0) goto L3a
            com.bytedance.android.livesdk.rank.entrance.d.d r2 = r2.getData()
            if (r2 == 0) goto L3a
            com.bytedance.android.livesdk.rank.entrance.d.e r2 = r2.b()
            if (r2 == 0) goto L3a
            int r2 = r2.getRankType()
            goto L44
        L3a:
            r11 = 0
            goto L45
        L3c:
            com.bytedance.android.livesdk.rank.entrance.d.e r2 = r0.getB()
            int r2 = r2.getRankType()
        L44:
            r11 = r2
        L45:
            com.bytedance.android.livesdk.rank.entrance.e.c r2 = r6.b
            if (r2 == 0) goto L69
            com.bytedance.ies.sdk.widgets.e r2 = r2.a()
            if (r2 == 0) goto L69
            java.lang.Object r2 = r2.getValue()
            java.lang.Class<com.bytedance.android.livesdk.rank.entrance.d.c> r3 = com.bytedance.android.livesdk.rank.entrance.model.RankEntranceAction.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r7)
            com.bytedance.android.livesdk.rank.entrance.d.c r2 = (com.bytedance.android.livesdk.rank.entrance.model.RankEntranceAction) r2
            if (r2 == 0) goto L69
            com.bytedance.android.livesdk.rank.entrance.d.d r2 = r2.getData()
            if (r2 == 0) goto L69
            boolean r2 = r2.getDisplayKtv()
            r3 = r2
            goto L6a
        L69:
            r3 = 0
        L6a:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            java.lang.String r4 = "key_rank_entrance_display_ktv"
            kotlin.n r2 = kotlin.t.a(r4, r2)
            java.util.Map r17 = kotlin.collections.ak.a(r2)
            com.bytedance.android.livesdk.rank.entrance.f.b r2 = r6.d
            if (r2 == 0) goto L8d
            if (r0 == 0) goto L89
            com.bytedance.android.livesdk.rank.entrance.d.e r0 = r0.getB()
            if (r0 == 0) goto L89
            int r0 = r0.getB()
            goto L8a
        L89:
            r0 = 0
        L8a:
            r2.b(r11, r0, r1)
        L8d:
            long r15 = java.lang.System.currentTimeMillis()
            java.lang.Class<com.bytedance.android.livesdk.rank.IRankService> r0 = com.bytedance.android.livesdk.rank.IRankService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.m.e.a(r0)
            java.lang.Class<com.bytedance.android.livesdk.rank.IRankService> r1 = com.bytedance.android.livesdk.rank.IRankService.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r7)
            r8 = r0
            com.bytedance.android.livesdk.rank.IRankService r8 = (com.bytedance.android.livesdk.rank.IRankService) r8
            android.content.Context r9 = r6.context
            com.bytedance.ies.sdk.widgets.a r10 = r6.dataCenter
            com.bytedance.ies.sdk.widgets.a r0 = r6.dataCenter
            java.lang.String r1 = "dataCenter"
            kotlin.jvm.internal.l.b(r0, r1)
            com.bytedance.android.live.core.utils.k r0 = com.bytedance.android.live.core.utils.l.a(r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r12 = r0.a()
            com.bytedance.ies.sdk.widgets.a r0 = r6.dataCenter
            kotlin.jvm.internal.l.b(r0, r1)
            com.bytedance.android.live.core.utils.k r0 = com.bytedance.android.live.core.utils.l.a(r0)
            boolean r13 = r0.c()
            com.bytedance.android.livesdk.rank.entrance.widget.RankEntranceWidget$i r4 = new com.bytedance.android.livesdk.rank.entrance.widget.RankEntranceWidget$i
            r0 = r4
            r1 = r19
            r2 = r11
            r14 = r4
            r4 = r15
            r0.<init>(r2, r3, r4)
            java.lang.Class<kotlin.jvm.functions.Function1> r0 = kotlin.jvm.functions.Function1.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r14, r0, r7)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1 = 0
            r14 = r1
            r18 = r0
            r8.showAnnieHourRankDialog(r9, r10, r11, r12, r13, r14, r15, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.rank.entrance.widget.RankEntranceWidget.k():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2, boolean z, long j2) {
        com.bytedance.android.live.core.b.a.e("RankEntranceWidget", "showNativeDailyRankDialog!");
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
        j();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((Observer<com.bytedance.ies.sdk.widgets.d>) ZeusTransformUtils.preCheckCast(this, Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        GlobalRankEntranceRepository globalRankEntranceRepository = this.b;
        if (globalRankEntranceRepository != null) {
            globalRankEntranceRepository.c();
        }
        this.k.dispose();
        this.l.dispose();
        RankAnimatorManager rankAnimatorManager = this.j;
        if (rankAnimatorManager != null) {
            rankAnimatorManager.a();
        }
        Animator animator = this.m;
        if (animator != null) {
            animator.removeAllListeners();
        }
        Animator animator2 = this.m;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animator3 = this.n;
        if (animator3 != null) {
            animator3.removeAllListeners();
        }
        Animator animator4 = this.n;
        if (animator4 != null) {
            animator4.cancel();
        }
        AnimatorSet animatorSet = this.o;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.o;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.j = (RankAnimatorManager) ZeusTransformUtils.preCheckCast((Object) null, RankAnimatorManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdk.rank.d
    public void a(com.bytedance.android.livesdk.rank.c cVar) {
        this.q = (com.bytedance.android.livesdk.rank.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.rank.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        Boolean bool;
        ViewGroup viewGroup;
        if (!kotlin.jvm.internal.l.a("data_keyboard_status_douyin", dVar != null ? dVar.a() : null) || dVar == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (viewGroup = this.containerView) == null) {
            return;
        }
        kotlin.jvm.internal.l.b(bool, "show");
        viewGroup.setVisibility(bool.booleanValue() ? 8 : 0);
    }
}
