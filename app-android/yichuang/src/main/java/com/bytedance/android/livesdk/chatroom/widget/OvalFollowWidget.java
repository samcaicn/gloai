package com.bytedance.android.livesdk.chatroom.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.a.c;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.event.ab;
import com.bytedance.android.livesdk.chatroom.event.bf;
import com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoFansWidgetV2;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.fans.JoinFansGuideHelper;
import com.bytedance.android.livesdk.fansclub.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.FansclubStatisticMessage;
import com.bytedance.android.livesdk.message.model.RankListAwardMessage;
import com.bytedance.android.livesdk.message.model.am;
import com.bytedance.android.livesdk.message.model.ao;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdk.user.e;
import com.bytedance.android.livesdk.utils.ar;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.facebook.drawee.d.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.ObservableTransformer;
import io.reactivex.SingleConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: OvalFollowWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0013\u0018\u0000 w2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001wB\u0005¢\u0006\u0002\u0010\u0005J\b\u0010K\u001a\u00020LH\u0002J\b\u0010M\u001a\u00020\u0007H\u0002J\b\u0010N\u001a\u00020\tH\u0016J\b\u0010O\u001a\u00020\u0007H\u0002J\b\u0010P\u001a\u00020LH\u0002J\u0012\u0010Q\u001a\u00020L2\b\u0010R\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010S\u001a\u00020L2\b\u0010T\u001a\u0004\u0018\u00010UH\u0016J\u0012\u0010V\u001a\u00020L2\b\u0010T\u001a\u0004\u0018\u00010WH\u0016J\u0012\u0010X\u001a\u00020L2\b\u0010T\u001a\u0004\u0018\u00010YH\u0016J\u0012\u0010Z\u001a\u00020L2\b\u0010T\u001a\u0004\u0018\u00010[H\u0016J\u0012\u0010\\\u001a\u00020L2\b\u0010T\u001a\u0004\u0018\u00010]H\u0016J\u0012\u0010^\u001a\u00020L2\b\u0010T\u001a\u0004\u0018\u00010[H\u0016J\u0012\u0010_\u001a\u00020L2\b\u0010`\u001a\u0004\u0018\u00010aH\u0002J\u001f\u0010b\u001a\u00020L2\u0010\u0010c\u001a\f\u0012\u0006\b\u0001\u0012\u00020e\u0018\u00010dH\u0016¢\u0006\u0002\u0010fJ\u0012\u0010g\u001a\u00020L2\b\u0010T\u001a\u0004\u0018\u00010[H\u0016J\u001f\u0010h\u001a\u00020L2\u0010\u0010c\u001a\f\u0012\u0006\b\u0001\u0012\u00020e\u0018\u00010dH\u0016¢\u0006\u0002\u0010fJ\b\u0010i\u001a\u00020LH\u0016J\b\u0010j\u001a\u00020LH\u0002J\b\u0010k\u001a\u00020LH\u0002J\b\u0010l\u001a\u00020LH\u0014J\u0010\u0010m\u001a\u00020L2\u0006\u0010n\u001a\u00020\u0010H\u0002J\b\u0010o\u001a\u00020LH\u0002J\u0012\u0010p\u001a\u00020L2\b\u0010q\u001a\u0004\u0018\u00010JH\u0014J\b\u0010r\u001a\u00020LH\u0002J\b\u0010s\u001a\u00020LH\u0002J\b\u0010t\u001a\u00020LH\u0014J\b\u0010u\u001a\u00020LH\u0002J\f\u0010v\u001a\u00020L*\u00020\u0000H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R#\u0010\u001a\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b\u001d\u0010\u001eR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b#\u0010$R#\u0010&\u001a\n \u001c*\u0004\u0018\u00010'0'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0019\u001a\u0004\b(\u0010)R#\u0010+\u001a\n \u001c*\u0004\u0018\u00010,0,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\u0019\u001a\u0004\b-\u0010.R#\u00100\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\u0019\u001a\u0004\b1\u0010\u001eR\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R#\u00105\u001a\n \u001c*\u0004\u0018\u000106068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u0019\u001a\u0004\b7\u00108R#\u0010:\u001a\n \u001c*\u0004\u0018\u00010;0;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u0019\u001a\u0004\b<\u0010=R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010A\u001a\n \u001c*\u0004\u0018\u00010B0B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\u0019\u001a\u0004\bC\u0010DR\u000e\u0010F\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020HX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006x"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/OvalFollowWidget;", "Lcom/bytedance/android/livesdk/chatroom/widget/BaseUserInfoWidget;", "Lcom/bytedance/android/livesdk/fansclub/FansClubMessagePresenter$IView;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "clickHere", "", "fansStatus", "", "hasClickFollow", "isJoinedFansClub", "mActivity", "Landroidx/fragment/app/FragmentActivity;", "mAutoFollowByJoinFans", "mEnterLiveSource", "", "mFansAnimClickListener", "Landroid/view/View$OnClickListener;", "mFansClickListener", "mFansClubPresenter", "Lcom/bytedance/android/livesdk/fansclub/FansClubMessagePresenter;", "getMFansClubPresenter", "()Lcom/bytedance/android/livesdk/fansclub/FansClubMessagePresenter;", "mFansClubPresenter$delegate", "Lkotlin/Lazy;", "mFansIcon", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "getMFansIcon", "()Landroid/widget/ImageView;", "mFansIcon$delegate", "mFansSubWidgetV2", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2;", "mFollowAniPath", "getMFollowAniPath", "()Ljava/lang/String;", "mFollowAniPath$delegate", "mFollowLayout", "Landroid/widget/FrameLayout;", "getMFollowLayout", "()Landroid/widget/FrameLayout;", "mFollowLayout$delegate", "mFollowProgress", "Landroid/widget/ProgressBar;", "getMFollowProgress", "()Landroid/widget/ProgressBar;", "mFollowProgress$delegate", "mFollowView", "getMFollowView", "mFollowView$delegate", "mGuideView", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView;", "mMediaFollowAnimator", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getMMediaFollowAnimator", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "mMediaFollowAnimator$delegate", "mSPHelper", "Lcom/bytedance/ies/utility/SharedPrefHelper;", "getMSPHelper", "()Lcom/bytedance/ies/utility/SharedPrefHelper;", "mSPHelper$delegate", "mUserCenter", "Lcom/bytedance/android/livesdk/user/IUserCenter;", "mUserHead", "Lcom/bytedance/android/livesdk/widget/VHeadView;", "getMUserHead", "()Lcom/bytedance/android/livesdk/widget/VHeadView;", "mUserHead$delegate", "shouldShowTipsAnimation", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "userInRoom", "Lcom/bytedance/android/live/base/model/user/User;", "adaptUiForMediaAndMicRoom", "", "canShowFansTip", "getLayoutId", "isMicRoom", "logOnWannaFollow", "onChanged", "kvData", "onFansClubGuide", "message", "Lcom/bytedance/android/livesdk/message/model/FansclubGuideMessage;", "onFansClubMessage", "Lcom/bytedance/android/livesdk/message/model/FansclubStatisticMessage;", "onFansClubReviewFinish", "Lcom/bytedance/android/livesdk/message/model/FansclubReviewMessage;", "onFansLevelUp", "Lcom/bytedance/android/livesdk/message/model/FansclubMessage;", "onFansRankListAward", "Lcom/bytedance/android/livesdk/message/model/RankListAwardMessage;", "onFansRenew", "onFollowStateChange", "followPair", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onJoinFansClub", "onLoad", "onUnload", "playMediaFollowSuccessAnimator", "prepareFansSubWidget", "showAnchorProfile", "showFansEntryDialog", "requestPage", "showFansIcon", "updateHead", "owner", "updateUiOnFollowCanceled", "updateUiOnFollowSuccess", "updateUserInfo", "wannaFollow", "sendFollowRequest", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OvalFollowWidget extends BaseUserInfoWidget implements Observer<com.bytedance.ies.sdk.widgets.d>, b.a {
    private LiveRoomUserInfoFansWidgetV2 j;
    private int m;
    private boolean n;
    private User o;
    private com.bytedance.android.livesdk.user.f q;
    private String r;
    private FragmentActivity s;
    private boolean t;
    private boolean w;
    private boolean x;
    private com.bytedance.android.live.core.widget.a.c y;
    public static final a b = new a(null);
    private static final String A = A;
    private static final String A = A;
    private final kotlin.g c = kotlin.h.a(kotlin.k.c, (Function0) ZeusTransformUtils.preCheckCast(new l(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g d = kotlin.h.a(kotlin.k.c, (Function0) ZeusTransformUtils.preCheckCast(new g(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g e = kotlin.h.a(kotlin.k.c, (Function0) ZeusTransformUtils.preCheckCast(new i(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g f = kotlin.h.a(kotlin.k.c, (Function0) ZeusTransformUtils.preCheckCast(new h(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g g = kotlin.h.a(kotlin.k.c, (Function0) ZeusTransformUtils.preCheckCast(new e(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g h = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new j(), Function0.class, "com.byted.broadcast.lite"));
    private final kotlin.g i = kotlin.h.a(kotlin.k.c, (Function0) ZeusTransformUtils.preCheckCast(new k(), Function0.class, "com.byted.broadcast.lite"));
    private View.OnClickListener k = (View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite");
    private View.OnClickListener l = (View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite");
    private final CompositeDisposable p = new CompositeDisposable();
    private final kotlin.g u = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, "com.byted.broadcast.lite"));
    private boolean v = true;
    private final kotlin.g z = kotlin.h.a(kotlin.k.c, (Function0) ZeusTransformUtils.preCheckCast(f.a, Function0.class, "com.byted.broadcast.lite"));

    private final VHeadView e() {
        return (VHeadView) ZeusTransformUtils.preCheckCast(this.c.a(), VHeadView.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FrameLayout f() {
        return (FrameLayout) ZeusTransformUtils.preCheckCast(this.d.a(), FrameLayout.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView j() {
        return (ImageView) ZeusTransformUtils.preCheckCast(this.e.a(), ImageView.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProgressBar k() {
        return (ProgressBar) ZeusTransformUtils.preCheckCast(this.f.a(), ProgressBar.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView l() {
        return (ImageView) ZeusTransformUtils.preCheckCast(this.g.a(), ImageView.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HSImageView m() {
        return (HSImageView) ZeusTransformUtils.preCheckCast(this.h.a(), HSImageView.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.ies.e.a n() {
        return (com.bytedance.ies.e.a) ZeusTransformUtils.preCheckCast(this.i.a(), com.bytedance.ies.e.a.class, "com.byted.broadcast.lite");
    }

    private final com.bytedance.android.livesdk.fansclub.b o() {
        return (com.bytedance.android.livesdk.fansclub.b) ZeusTransformUtils.preCheckCast(this.u.a(), com.bytedance.android.livesdk.fansclub.b.class, "com.byted.broadcast.lite");
    }

    private final String p() {
        return (String) ZeusTransformUtils.preCheckCast(this.z.a(), String.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(FansclubStatisticMessage fansclubStatisticMessage) {
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(RankListAwardMessage rankListAwardMessage) {
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(am amVar) {
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(ao aoVar) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/base/model/user/User;", "response", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/live/base/model/user/User$UserExtra;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m<T, R> implements Function<T, R> {
        public static final m a = new m();

        m() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.b.class, "com.byted.broadcast.lite"));
        }

        public final User a(com.bytedance.android.live.network.response.b<User, User.b> bVar) {
            kotlin.jvm.internal.l.d(bVar, "response");
            return (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "iuser", "Lcom/bytedance/android/live/base/model/user/User;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n<T> implements Consumer<User> {
        n() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((User) ZeusTransformUtils.preCheckCast(obj, User.class, "com.byted.broadcast.lite"));
        }

        public final void a(User user) {
            if (OvalFollowWidget.this.isViewValid()) {
                User from = User.from((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(user, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
                Room room = (Room) ZeusTransformUtils.preCheckCast(OvalFollowWidget.this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
                if (room == null) {
                    kotlin.jvm.internal.l.a();
                }
                User owner = room.getOwner();
                kotlin.jvm.internal.l.b(owner, "room!!.owner");
                kotlin.jvm.internal.l.b(from, "user");
                owner.setFollowInfo(from.getFollowInfo());
                if (from.isFollowing()) {
                    FrameLayout f = OvalFollowWidget.this.f();
                    kotlin.jvm.internal.l.b(f, "mFollowLayout");
                    f.setVisibility(8);
                    OvalFollowWidget.this.B();
                    return;
                }
                if (OvalFollowWidget.this.w) {
                    OvalFollowWidget.this.D();
                    return;
                }
                ImageView j = OvalFollowWidget.this.j();
                kotlin.jvm.internal.l.b(j, "mFollowView");
                j.setVisibility(0);
                ProgressBar k = OvalFollowWidget.this.k();
                kotlin.jvm.internal.l.b(k, "mFollowProgress");
                k.setVisibility(8);
                FrameLayout f2 = OvalFollowWidget.this.f();
                kotlin.jvm.internal.l.b(f2, "mFollowLayout");
                f2.setVisibility(0);
                ImageView l = OvalFollowWidget.this.l();
                kotlin.jvm.internal.l.b(l, "mFansIcon");
                l.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o<T> implements Consumer<Throwable> {
        public static final o a = new o();

        o() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "pair", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class r<T> implements Consumer<FollowPair> {
        r() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }

        public final void a(FollowPair followPair) {
            if (OvalFollowWidget.this.isViewValid()) {
                FrameLayout f = OvalFollowWidget.this.f();
                kotlin.jvm.internal.l.b(f, "mFollowLayout");
                if (f.getVisibility() != 8 || followPair == null || followPair.getFollowStatus() != 0) {
                    FrameLayout f2 = OvalFollowWidget.this.f();
                    kotlin.jvm.internal.l.b(f2, "mFollowLayout");
                    if (f2.getVisibility() == 0 && followPair != null && followPair.getFollowStatus() != 0) {
                        Object onFollowStatusChange = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).onFollowStatusChange();
                        if (ZeusTransformUtils.instanceOf(onFollowStatusChange, PublishSubject.class)) {
                            ((PublishSubject) ZeusTransformUtils.preCheckCast(onFollowStatusChange, PublishSubject.class, "com.byted.broadcast.lite")).onNext(true);
                        }
                    }
                } else {
                    Object onFollowStatusChange2 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).onFollowStatusChange();
                    if (ZeusTransformUtils.instanceOf(onFollowStatusChange2, PublishSubject.class)) {
                        ((PublishSubject) ZeusTransformUtils.preCheckCast(onFollowStatusChange2, PublishSubject.class, "com.byted.broadcast.lite")).onNext(false);
                    }
                }
                OvalFollowWidget.this.a(followPair);
            }
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "obj", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class s<T> implements Consumer<Throwable> {
        public static final s a = new s();

        s() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "obj");
            th.printStackTrace();
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "<name for destructuring parameter 0>", "Lcom/bytedance/android/live/browser/jsbridge/event/ShowFansClubGuideEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class t<T> implements Consumer<com.bytedance.android.live.browser.jsbridge.event.x> {
        t() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.browser.jsbridge.event.x) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.browser.jsbridge.event.x.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.browser.jsbridge.event.x xVar) {
            String c = xVar.c();
            String d = xVar.d();
            com.bytedance.android.live.c.a aVar = (com.bytedance.android.live.c.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c.a.class), com.bytedance.android.live.c.a.class, "com.byted.broadcast.lite");
            Room room = OvalFollowWidget.this.a;
            kotlin.jvm.internal.l.b(room, "mRoom");
            long id = room.getId();
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(d, CharSequence.class, "com.byted.broadcast.lite"))) {
                d = "join_fans_club";
            }
            aVar.insertFakeFanClubPushMessage(id, c, d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/live/base/model/user/User;", "Lcom/bytedance/android/live/base/model/user/User$UserExtra;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class y<T> implements Consumer<com.bytedance.android.live.network.response.b<User, User.b>> {
        final /* synthetic */ String b;

        y(String str) {
            this.b = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.b<User, User.b> bVar) {
            FansClubMember fansClub;
            FansClubData data;
            kotlin.jvm.internal.l.d(bVar, "response");
            OvalFollowWidget.this.o = (User) ZeusTransformUtils.preCheckCast(bVar.data, User.class, "com.byted.broadcast.lite");
            OvalFollowWidget.this.n = false;
            User user = OvalFollowWidget.this.o;
            if (user != null && (fansClub = user.getFansClub()) != null && (data = fansClub.getData()) != null) {
                String str = data.anchorId;
                Room room = OvalFollowWidget.this.a;
                kotlin.jvm.internal.l.b(room, "mRoom");
                if (kotlin.jvm.internal.l.a(str, room.getOwnerUserId())) {
                    OvalFollowWidget.this.n = true;
                    OvalFollowWidget.this.m = data.userFansClubStatus;
                }
            }
            if (OvalFollowWidget.this.a == null || OvalFollowWidget.this.dataCenter == null) {
                return;
            }
            com.bytedance.ies.sdk.widgets.a aVar = OvalFollowWidget.this.dataCenter;
            SettingKey<String> settingKey = LiveSettingKeys.LIVE_FANS_GROUP_URL;
            kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_FANS_GROUP_URL");
            Object b = aVar.b("data_fans_club_audience_url", settingKey.getValue());
            kotlin.jvm.internal.l.b(b, "dataCenter.get(\n        …IVE_FANS_GROUP_URL.value)");
            Uri parse = Uri.parse((String) ZeusTransformUtils.preCheckCast(b, String.class, "com.byted.broadcast.lite"));
            com.bytedance.android.live.network.impl.utils.f a = com.bytedance.android.live.network.impl.utils.f.a();
            kotlin.jvm.internal.l.b(a, "TrialBroadcastHelper.getInstance()");
            boolean b2 = a.b();
            String str2 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
            if (b2) {
                parse = parse.buildUpon().appendQueryParameter("from_mock_room", IHostAction.IBeautyValueChangeService.GENDER_FEMALE).build();
            }
            com.bytedance.android.live.c.a aVar2 = (com.bytedance.android.live.c.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.c.a.class), com.bytedance.android.live.c.a.class, "com.byted.broadcast.lite");
            Context context = OvalFollowWidget.this.context;
            String uri = parse.toString();
            Room room2 = OvalFollowWidget.this.a;
            kotlin.jvm.internal.l.b(room2, "mRoom");
            long id = room2.getId();
            Room room3 = OvalFollowWidget.this.a;
            kotlin.jvm.internal.l.b(room3, "mRoom");
            aVar2.showFansEntranceDialogForDH(context, uri, id, room3.getOwnerUserId(), OvalFollowWidget.this.n, true, this.b, OvalFollowWidget.this.r, "top", com.bytedance.android.livesdk.utils.r.f(OvalFollowWidget.this.dataCenter));
            HashMap hashMap = new HashMap();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Room room4 = OvalFollowWidget.this.a;
            kotlin.jvm.internal.l.b(room4, "mRoom");
            String ownerUserId = room4.getOwnerUserId();
            kotlin.jvm.internal.l.b(ownerUserId, "mRoom.ownerUserId");
            map.put("anchor_id", ownerUserId);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Room room5 = OvalFollowWidget.this.a;
            kotlin.jvm.internal.l.b(room5, "mRoom");
            map2.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room5.getId()));
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            if (!OvalFollowWidget.this.n) {
                str2 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            map3.put("is_fans", str2);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("fans_status", String.valueOf(OvalFollowWidget.this.m));
            com.bytedance.android.livesdk.u.h.a().a("livesdk_fans_club_entrance_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class z<T> implements Consumer<Throwable> {
        public static final z a = new z();

        z() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/OvalFollowWidget$Companion;", "", "()V", "WEBP_PREFIX", "", "getWEBP_PREFIX", "()Ljava/lang/String;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final String a() {
            return OvalFollowWidget.A;
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/widget/VHeadView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class l extends kotlin.jvm.internal.m implements Function0<VHeadView> {
        l() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final VHeadView invoke() {
            return (VHeadView) ZeusTransformUtils.preCheckCast(OvalFollowWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), VHeadView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/FrameLayout;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends kotlin.jvm.internal.m implements Function0<FrameLayout> {
        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FrameLayout invoke() {
            return (FrameLayout) ZeusTransformUtils.preCheckCast(OvalFollowWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.follow_layout, "id", "follow_layout")), FrameLayout.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends kotlin.jvm.internal.m implements Function0<ImageView> {
        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ImageView invoke() {
            return (ImageView) ZeusTransformUtils.preCheckCast(OvalFollowWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.follow_icon, "id", "follow_icon")), ImageView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/ProgressBar;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function0<ProgressBar> {
        h() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ProgressBar invoke() {
            return (ProgressBar) ZeusTransformUtils.preCheckCast(OvalFollowWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.follow_progress, "id", "follow_progress")), ProgressBar.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends kotlin.jvm.internal.m implements Function0<ImageView> {
        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ImageView invoke() {
            return (ImageView) ZeusTransformUtils.preCheckCast(OvalFollowWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.fans_icon, "id", "fans_icon")), ImageView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/core/widget/HSImageView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j extends kotlin.jvm.internal.m implements Function0<HSImageView> {
        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HSImageView invoke() {
            return (HSImageView) ZeusTransformUtils.preCheckCast(OvalFollowWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_animator, "id", "media_follow_animator")), HSImageView.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/utility/SharedPrefHelper;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k extends kotlin.jvm.internal.m implements Function0<com.bytedance.ies.e.a> {
        k() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.ies.e.a invoke() {
            return com.bytedance.ies.e.a.a(OvalFollowWidget.this.context, "live_fans_club_tips");
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OvalFollowWidget.this.a("fans_club_button");
            com.bytedance.android.livesdk.u.h.a().a("livesdk_fans_club_audience_open", new Object[0]);
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OvalFollowWidget.this.a("fans_club_anima");
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/fansclub/FansClubMessagePresenter;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<com.bytedance.android.livesdk.fansclub.b> {
        public static final d a = new d();

        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.livesdk.fansclub.b invoke() {
            return new com.bytedance.android.livesdk.fansclub.b();
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<String> {
        public static final f a = new f();

        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return OvalFollowWidget.b.a() + ZeusTransformUtils.mapRes(R.drawable.ttlive_media_right_bottom_follow_success, "drawable", "ttlive_media_right_bottom_follow_success");
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_module_oval_follow_widget, "layout", "ttlive_module_oval_follow_widget");
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class p implements View.OnClickListener {
        p() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OvalFollowWidget.this.c();
        }
    }

    public void a(Object[] objArr) {
        e().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new p(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        j().setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new q(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class q implements View.OnClickListener {
        q() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OvalFollowWidget.this.v = true;
            if (JoinFansGuideHelper.a.b()) {
                OvalFollowWidget.this.dataCenter.a("data_user_follow_sate", 32);
            }
            OvalFollowWidget.this.t = true;
            OvalFollowWidget.this.D();
        }
    }

    public void b(Object[] objArr) {
        this.a = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.r = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_enter_live_source"), String.class, "com.byted.broadcast.lite");
        this.q = (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_user_center"), com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
        x();
        Room room = this.a;
        a(room != null ? room.getOwner() : null);
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_success, "id", "media_follow_success"));
        kotlin.jvm.internal.l.b(findViewById, "findViewById<ImageView>(R.id.media_follow_success)");
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite")).setVisibility(8);
        q();
        ImageView j2 = j();
        kotlin.jvm.internal.l.b(j2, "mFollowView");
        j2.setVisibility(0);
        FrameLayout f2 = f();
        kotlin.jvm.internal.l.b(f2, "mFollowLayout");
        f2.setVisibility(0);
        ProgressBar k2 = k();
        kotlin.jvm.internal.l.b(k2, "mFollowProgress");
        k2.setVisibility(8);
        o().a2((b.a) ZeusTransformUtils.preCheckCast(this, b.a.class, "com.byted.broadcast.lite"));
        CompositeDisposable compositeDisposable = this.p;
        com.bytedance.android.livesdk.user.f fVar = this.q;
        if (fVar == null) {
            kotlin.jvm.internal.l.a();
        }
        Room room2 = this.a;
        kotlin.jvm.internal.l.b(room2, "mRoom");
        User owner = room2.getOwner();
        kotlin.jvm.internal.l.b(owner, "mRoom.owner");
        compositeDisposable.add(fVar.c(owner.getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new r(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(s.a, Consumer.class, "com.byted.broadcast.lite")));
        this.p.add(((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.browser.jsbridge.event.x.class).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new t(), Consumer.class, "com.byted.broadcast.lite")));
        b();
        this.dataCenter.a("data_user_in_room", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    private final void q() {
        if (this.a != null) {
            if (!F()) {
                Room room = this.a;
                kotlin.jvm.internal.l.b(room, "mRoom");
                if (!room.isMediaRoom()) {
                    return;
                }
            }
            this.contentView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_oval_follow_transparent, "drawable", "ttlive_bg_live_oval_follow_transparent"));
            View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.media_background, "id", "media_background"));
            kotlin.jvm.internal.l.b(findViewById, "findViewById<ImageView>(R.id.media_background)");
            ((ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite")).setAlpha(1.0f);
            if (this.a != null) {
                Room room2 = this.a;
                kotlin.jvm.internal.l.b(room2, "mRoom");
                User owner = room2.getOwner();
                kotlin.jvm.internal.l.b(owner, "mRoom.owner");
                if (owner.isFollowing()) {
                    HSImageView m2 = m();
                    kotlin.jvm.internal.l.b(m2, "mMediaFollowAnimator");
                    m2.setVisibility(8);
                    View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_success, "id", "media_follow_success"));
                    kotlin.jvm.internal.l.b(findViewById2, "findViewById<ImageView>(R.id.media_follow_success)");
                    ((ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite")).setVisibility(0);
                    View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.media_background, "id", "media_background"));
                    kotlin.jvm.internal.l.b(findViewById3, "findViewById<ImageView>(R.id.media_background)");
                    ((ImageView) ZeusTransformUtils.preCheckCast(findViewById3, ImageView.class, "com.byted.broadcast.lite")).setAlpha(0.0f);
                    View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.follow_success_background, "id", "follow_success_background"));
                    kotlin.jvm.internal.l.b(findViewById4, "findViewById<ImageView>(…ollow_success_background)");
                    ((ImageView) ZeusTransformUtils.preCheckCast(findViewById4, ImageView.class, "com.byted.broadcast.lite")).setAlpha(1.0f);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.BaseUserInfoWidget
    public void b() {
        super.b();
        Room room = this.a;
        kotlin.jvm.internal.l.b(room, "mRoom");
        User owner = room.getOwner();
        if (owner == null || !owner.isFollowing()) {
            return;
        }
        if (!F()) {
            Room room2 = this.a;
            kotlin.jvm.internal.l.b(room2, "mRoom");
            if (!room2.isMediaRoom()) {
                FrameLayout f2 = f();
                kotlin.jvm.internal.l.b(f2, "mFollowLayout");
                f2.setVisibility(8);
                return;
            }
        }
        ImageView j2 = j();
        kotlin.jvm.internal.l.b(j2, "mFollowView");
        j2.setVisibility(8);
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (this.isViewValid || dVar == null) {
            return;
        }
        String a2 = dVar.a();
        kotlin.jvm.internal.l.b(a2, "kvData.key");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            return;
        }
        String a3 = dVar.a();
        int hashCode = a3.hashCode();
        if (hashCode != -1741164106) {
            if (hashCode == 506917167 && a3.equals("data_login_event")) {
                ab abVar = (ab) ZeusTransformUtils.preCheckCast(dVar.b(), ab.class, "com.byted.broadcast.lite");
                if (abVar == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (abVar.a) {
                    com.bytedance.android.livesdk.user.f g2 = TTLiveSDKContext.getHostService().g();
                    Room room = this.a;
                    kotlin.jvm.internal.l.b(room, "mRoom");
                    User owner = room.getOwner();
                    kotlin.jvm.internal.l.b(owner, "mRoom.owner");
                    ((ac) ZeusTransformUtils.preCheckCast(g2.b(owner.getId()).observeOn(AndroidSchedulers.mainThread()).map((Function) ZeusTransformUtils.preCheckCast(m.a, Function.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDispose(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new n(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(o.a, Consumer.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            return;
        }
        if (a3.equals("data_user_in_room")) {
            Object b2 = dVar.b();
            if (ZeusTransformUtils.instanceOf(b2, User.class)) {
                this.o = (User) ZeusTransformUtils.preCheckCast(b2, User.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(b2, User.class)) {
                User user = this.o;
                if (user == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (user.getFansClub() != null) {
                    User user2 = this.o;
                    if (user2 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    FansClubMember fansClub = user2.getFansClub();
                    kotlin.jvm.internal.l.b(fansClub, "userInRoom!!.fansClub");
                    if (fansClub.getData() != null) {
                        User user3 = this.o;
                        if (user3 == null) {
                            kotlin.jvm.internal.l.a();
                        }
                        FansClubMember fansClub2 = user3.getFansClub();
                        kotlin.jvm.internal.l.b(fansClub2, "userInRoom!!.fansClub");
                        String str = fansClub2.getData().anchorId;
                        Room room2 = this.a;
                        kotlin.jvm.internal.l.b(room2, "mRoom");
                        if (kotlin.jvm.internal.l.a(str, room2.getOwnerUserId())) {
                            this.n = true;
                            User user4 = this.o;
                            if (user4 == null) {
                                kotlin.jvm.internal.l.a();
                            }
                            FansClubMember fansClub3 = user4.getFansClub();
                            kotlin.jvm.internal.l.b(fansClub3, "userInRoom!!.fansClub");
                            this.m = fansClub3.getData().userFansClubStatus;
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.BaseUserInfoWidget
    public void a(User user) {
        e().setVAble(false);
        com.bytedance.android.livesdk.chatroom.utils.l.b((ImageView) ZeusTransformUtils.preCheckCast(e(), ImageView.class, "com.byted.broadcast.lite"), user != null ? user.getAvatarThumb() : null, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
    }

    private final void x() {
        if (this.a != null) {
            if (F()) {
                return;
            }
            Room room = this.a;
            kotlin.jvm.internal.l.b(room, "mRoom");
            if (room.isMediaRoom()) {
                return;
            }
        }
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = new LiveRoomUserInfoFansWidgetV2(true);
        this.j = liveRoomUserInfoFansWidgetV2;
        if (liveRoomUserInfoFansWidgetV2 != null) {
            liveRoomUserInfoFansWidgetV2.a((LiveRoomUserInfoFansWidgetV2.c) ZeusTransformUtils.preCheckCast(new v(), LiveRoomUserInfoFansWidgetV2.c.class, "com.byted.broadcast.lite"));
        }
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV22 = this.j;
        if (liveRoomUserInfoFansWidgetV22 != null) {
            liveRoomUserInfoFansWidgetV22.a((LiveRoomUserInfoFansWidgetV2.d) ZeusTransformUtils.preCheckCast(new w(), LiveRoomUserInfoFansWidgetV2.d.class, "com.byted.broadcast.lite"));
        }
        enableSubWidgetManager();
        this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.fans_container, "id", "fans_container"), (Widget) ZeusTransformUtils.preCheckCast(this.j, Widget.class, "com.byted.broadcast.lite"), false);
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV23 = this.j;
        if (liveRoomUserInfoFansWidgetV23 != null) {
            liveRoomUserInfoFansWidgetV23.a(this.k, this.l);
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/OvalFollowWidget$prepareFansSubWidget$1", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateBackground;", "onState", "", "active", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class v implements LiveRoomUserInfoFansWidgetV2.c {
        v() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoFansWidgetV2.c
        public void a(int i) {
            if (i == 0) {
                OvalFollowWidget.this.contentView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_oval_follow_grey, "drawable", "ttlive_bg_live_oval_follow_grey"));
            } else if (i == 1) {
                OvalFollowWidget.this.contentView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_oval_follow_yellow, "drawable", "ttlive_bg_live_oval_follow_yellow"));
            } else {
                OvalFollowWidget.this.contentView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_oval_follow_red, "drawable", "ttlive_bg_live_oval_follow_red"));
            }
            HSImageView m = OvalFollowWidget.this.m();
            kotlin.jvm.internal.l.b(m, "mMediaFollowAnimator");
            m.setVisibility(8);
            View findViewById = OvalFollowWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_success, "id", "media_follow_success"));
            kotlin.jvm.internal.l.b(findViewById, "findViewById<ImageView>(R.id.media_follow_success)");
            ((ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite")).setVisibility(8);
            View findViewById2 = OvalFollowWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.media_background, "id", "media_background"));
            kotlin.jvm.internal.l.b(findViewById2, "findViewById<ImageView>(R.id.media_background)");
            ((ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite")).setAlpha(0.0f);
            View findViewById3 = OvalFollowWidget.this.findViewById(ZeusTransformUtils.mapRes(R.id.follow_success_background, "id", "follow_success_background"));
            kotlin.jvm.internal.l.b(findViewById3, "findViewById<ImageView>(…ollow_success_background)");
            ((ImageView) ZeusTransformUtils.preCheckCast(findViewById3, ImageView.class, "com.byted.broadcast.lite")).setAlpha(0.0f);
            if (OvalFollowWidget.this.a != null) {
                if (!OvalFollowWidget.this.F()) {
                    Room room = OvalFollowWidget.this.a;
                    kotlin.jvm.internal.l.b(room, "mRoom");
                    if (!room.isMediaRoom()) {
                        return;
                    }
                }
                OvalFollowWidget.this.contentView.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_oval_follow_transparent, "drawable", "ttlive_bg_live_oval_follow_transparent"));
            }
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/OvalFollowWidget$prepareFansSubWidget$2", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateGuideAction;", "onGuide", "", "type", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class w implements LiveRoomUserInfoFansWidgetV2.d {
        w() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoFansWidgetV2.d
        public void a(int i) {
            com.bytedance.android.live.core.widget.a.c cVar = OvalFollowWidget.this.y;
            if (cVar != null) {
                cVar.f();
            }
            int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_join_fans_club_tips, "string", "ttlive_live_join_fans_club_tips");
            if (i == 2) {
                mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_active_fans_state_tips, "string", "ttlive_live_active_fans_state_tips");
            }
            Context context = OvalFollowWidget.this.context;
            if (context != null) {
                c.a aVar = new c.a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
                aVar.b(true);
                String string = OvalFollowWidget.this.context.getString(mapRes);
                kotlin.jvm.internal.l.b(string, "context.getString(resId)");
                aVar.a(string);
                aVar.a(3000L);
                aVar.a(false);
                aVar.b(9.0f);
                aVar.a(bs.b(OvalFollowWidget.this.context, 120.0f));
                aVar.b((int) bs.b(OvalFollowWidget.this.context, 19.0f));
                aVar.c(an.b(ZeusTransformUtils.mapRes(R.color.black, "color", "black")));
                aVar.a(an.b(ZeusTransformUtils.mapRes(R.color.ttlive_more_anchor_img_round, "color", "ttlive_more_anchor_img_round")));
                aVar.c(true);
                OvalFollowWidget.this.y = aVar.F();
                ViewGroup viewGroup = OvalFollowWidget.this.containerView;
                if (viewGroup != null) {
                    viewGroup.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new a(), Runnable.class, "com.byted.broadcast.lite"), 200L);
                    return;
                }
                return;
            }
            throw new kotlin.u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
        }

        /* compiled from: OvalFollowWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.bytedance.android.live.core.widget.a.c cVar = OvalFollowWidget.this.y;
                if (cVar != null) {
                    cVar.b();
                }
                com.bytedance.android.live.core.widget.a.c cVar2 = OvalFollowWidget.this.y;
                if (cVar2 != null) {
                    int e = cVar2.e();
                    ViewGroup viewGroup = OvalFollowWidget.this.containerView;
                    if (viewGroup != null) {
                        int measuredWidth = (e - (viewGroup.getMeasuredWidth() + an.a(6.0f))) * (-1);
                        com.bytedance.android.live.core.widget.a.c cVar3 = OvalFollowWidget.this.y;
                        if (cVar3 != null) {
                            cVar3.a((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite"), 48, e * 1.0f, measuredWidth);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        this.dataCenter.a("cmd_show_fans_club_dialog", new com.bytedance.android.livesdk.chatroom.model.j());
        com.bytedance.android.livesdk.user.f g2 = TTLiveSDKContext.getHostService().g();
        com.bytedance.android.livesdk.user.f g3 = TTLiveSDKContext.getHostService().g();
        kotlin.jvm.internal.l.b(g3, "TTLiveSDKContext.getHostService().user()");
        String b2 = g3.b();
        com.bytedance.android.livesdk.user.f g4 = TTLiveSDKContext.getHostService().g();
        kotlin.jvm.internal.l.b(g4, "TTLiveSDKContext.getHostService().user()");
        String c2 = g4.c();
        Room room = this.a;
        kotlin.jvm.internal.l.b(room, "mRoom");
        long id = room.getId();
        Room room2 = this.a;
        kotlin.jvm.internal.l.b(room2, "mRoom");
        String ownerUserId = room2.getOwnerUserId();
        Room room3 = this.a;
        kotlin.jvm.internal.l.b(room3, "mRoom");
        ((ac) ZeusTransformUtils.preCheckCast(g2.a(b2, c2, id, ownerUserId, room3.getOwnerUnionId()).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(autoDispose(), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new y(str), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(z.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(com.bytedance.android.livesdk.message.model.an anVar) {
        this.n = true;
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.j;
        if (liveRoomUserInfoFansWidgetV2 != null) {
            liveRoomUserInfoFansWidgetV2.a(anVar);
        }
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void b(com.bytedance.android.livesdk.message.model.an anVar) {
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.j;
        if (liveRoomUserInfoFansWidgetV2 != null) {
            liveRoomUserInfoFansWidgetV2.b(anVar);
        }
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void c(com.bytedance.android.livesdk.message.model.an anVar) {
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.j;
        if (liveRoomUserInfoFansWidgetV2 != null) {
            liveRoomUserInfoFansWidgetV2.c(anVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FollowPair followPair) {
        if (this.isViewValid) {
            Integer valueOf = followPair != null ? Integer.valueOf(followPair.followStatus) : null;
            if (valueOf == null) {
                kotlin.jvm.internal.l.a();
            }
            int intValue = ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue();
            Room room = this.a;
            kotlin.jvm.internal.l.b(room, "mRoom");
            room.getOwner().setFollowStatus(intValue);
            if (intValue == 0) {
                A();
            } else {
                y();
            }
        }
    }

    private final void y() {
        FansClubMember fansClub;
        Room room = this.a;
        kotlin.jvm.internal.l.b(room, "mRoom");
        if (room.isMediaRoom() || F()) {
            ImageView j2 = j();
            kotlin.jvm.internal.l.b(j2, "mFollowView");
            j2.setVisibility(8);
            ProgressBar k2 = k();
            kotlin.jvm.internal.l.b(k2, "mFollowProgress");
            k2.setVisibility(8);
            z();
            return;
        }
        ProgressBar k3 = k();
        kotlin.jvm.internal.l.b(k3, "mFollowProgress");
        k3.setVisibility(8);
        FrameLayout f2 = f();
        kotlin.jvm.internal.l.b(f2, "mFollowLayout");
        f2.setVisibility(8);
        B();
        User user = (User) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_user_in_room"), User.class, "com.byted.broadcast.lite");
        boolean z2 = true;
        if (user != null && (fansClub = user.getFansClub()) != null) {
            FansClubData data = FansClubData.isValid(fansClub.getData()) ? fansClub.getData() : (FansClubData) ZeusTransformUtils.preCheckCast(fansClub.getPreferData().get(1), FansClubData.class, "com.byted.broadcast.lite");
            if (FansClubData.isValid(data)) {
                Integer valueOf = data != null ? Integer.valueOf(data.level) : null;
                if (valueOf == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (valueOf.intValue() > 0) {
                    z2 = false;
                }
            }
        }
        if (z2 && this.v && C()) {
            this.v = false;
        }
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/OvalFollowWidget$playMediaFollowSuccessAnimator$listener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFinalImageSet", "", "id", "", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class u extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        u() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).c();
                ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).a((com.facebook.fresco.animation.b.b) ZeusTransformUtils.preCheckCast(new a(), com.facebook.fresco.animation.b.b.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: OvalFollowWidget.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/OvalFollowWidget$playMediaFollowSuccessAnimator$listener$1$onFinalImageSet$1", "Lcom/facebook/fresco/animation/drawable/BaseAnimationListener;", "lastFrame", "", "onAnimationFrame", "", "drawable2", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "frameNumber", "onAnimationStart", "onAnimationStop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends com.facebook.fresco.animation.b.c {
            private int a;

            public void onAnimationFrame(com.facebook.fresco.animation.b.a aVar, int i) {
            }

            public void onAnimationStop(com.facebook.fresco.animation.b.a aVar) {
            }

            a() {
            }

            public void onAnimationStart(com.facebook.fresco.animation.b.a aVar) {
                this.a = -1;
            }
        }
    }

    private final void z() {
        u uVar = new u();
        com.facebook.drawee.backends.pipeline.e a2 = com.facebook.drawee.backends.pipeline.c.a();
        a2.a(p());
        a2.a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(uVar, com.facebook.drawee.b.e.class, "com.byted.broadcast.lite"));
        a2.c(true);
        com.facebook.drawee.b.a j2 = a2.j();
        HSImageView m2 = m();
        kotlin.jvm.internal.l.b(m2, "mMediaFollowAnimator");
        com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(m2.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(aVar, "mMediaFollowAnimator.hierarchy");
        aVar.a(q.b.g);
        HSImageView m3 = m();
        kotlin.jvm.internal.l.b(m3, "mMediaFollowAnimator");
        m3.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        HSImageView m4 = m();
        kotlin.jvm.internal.l.b(m4, "mMediaFollowAnimator");
        m4.setVisibility(0);
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.media_background, "id", "media_background")), ImageView.class, "com.byted.broadcast.lite");
        ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.follow_success_background, "id", "follow_success_background")), ImageView.class, "com.byted.broadcast.lite");
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
        ofFloat.setDuration(150L);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(imageView2, "alpha", 0.0f, 1.0f);
        ofFloat2.setDuration(150L);
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.start();
    }

    private final void A() {
        Room room = this.a;
        kotlin.jvm.internal.l.b(room, "mRoom");
        if (room.isMediaRoom() || F()) {
            View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.media_background, "id", "media_background"));
            kotlin.jvm.internal.l.b(findViewById, "findViewById<ImageView>(R.id.media_background)");
            ((ImageView) ZeusTransformUtils.preCheckCast(findViewById, ImageView.class, "com.byted.broadcast.lite")).setAlpha(1.0f);
            View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.follow_success_background, "id", "follow_success_background"));
            kotlin.jvm.internal.l.b(findViewById2, "findViewById<ImageView>(…ollow_success_background)");
            ((ImageView) ZeusTransformUtils.preCheckCast(findViewById2, ImageView.class, "com.byted.broadcast.lite")).setAlpha(0.0f);
        }
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.media_follow_success, "id", "media_follow_success"));
        kotlin.jvm.internal.l.b(findViewById3, "findViewById<ImageView>(R.id.media_follow_success)");
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById3, ImageView.class, "com.byted.broadcast.lite")).setVisibility(8);
        HSImageView m2 = m();
        kotlin.jvm.internal.l.b(m2, "mMediaFollowAnimator");
        m2.setVisibility(8);
        FrameLayout f2 = f();
        kotlin.jvm.internal.l.b(f2, "mFollowLayout");
        f2.setVisibility(0);
        ImageView j2 = j();
        kotlin.jvm.internal.l.b(j2, "mFollowView");
        j2.setVisibility(0);
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.j;
        if (liveRoomUserInfoFansWidgetV2 != null) {
            liveRoomUserInfoFansWidgetV2.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B() {
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.j;
        if (liveRoomUserInfoFansWidgetV2 != null) {
            liveRoomUserInfoFansWidgetV2.f();
        }
    }

    private final boolean C() {
        OvalFollowWidget ovalFollowWidget = (OvalFollowWidget) ZeusTransformUtils.preCheckCast(this, OvalFollowWidget.class, "com.byted.broadcast.lite");
        com.bytedance.ies.e.a n2 = ovalFollowWidget.n();
        Room room = ovalFollowWidget.a;
        kotlin.jvm.internal.l.b(room, "mRoom");
        User owner = room.getOwner();
        kotlin.jvm.internal.l.b(owner, "mRoom.owner");
        if (n2.a(owner.getId(), 0) == 1 || ovalFollowWidget.l() == null) {
            return false;
        }
        com.bytedance.ies.e.a n3 = ovalFollowWidget.n();
        Room room2 = ovalFollowWidget.a;
        kotlin.jvm.internal.l.b(room2, "mRoom");
        User owner2 = room2.getOwner();
        kotlin.jvm.internal.l.b(owner2, "mRoom.owner");
        n3.b(owner2.getId(), 1);
        return true;
    }

    public void a_() {
        LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2 = this.j;
        if (liveRoomUserInfoFansWidgetV2 != null) {
            if (liveRoomUserInfoFansWidgetV2 != null) {
                liveRoomUserInfoFansWidgetV2.a_();
            }
            this.j = (LiveRoomUserInfoFansWidgetV2) ZeusTransformUtils.preCheckCast((Object) null, LiveRoomUserInfoFansWidgetV2.class, "com.byted.broadcast.lite");
        }
        try {
            if (this.containerView != null) {
                VHeadView e2 = e();
                e2.setImageDrawable((Drawable) null);
                e2.setBackground((Drawable) ZeusTransformUtils.preCheckCast((Object) null, Drawable.class, "com.byted.broadcast.lite"));
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        HSImageView m2 = m();
        kotlin.jvm.internal.l.b(m2, "mMediaFollowAnimator");
        m2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast((Object) null, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        this.p.clear();
        this.w = false;
        this.o = (User) ZeusTransformUtils.preCheckCast((Object) null, User.class, "com.byted.broadcast.lite");
        o().detachView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        if (this.isViewValid) {
            com.bytedance.android.livesdk.user.f g2 = TTLiveSDKContext.getHostService().g();
            kotlin.jvm.internal.l.b(g2, "TTLiveSDKContext.getHostService().user()");
            if (!g2.d()) {
                this.w = true;
                TTLiveSDKContext.getHostService().g().a(this.context, LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setEnterFrom("live_detail").setActionType("follow").setSource("follow").setFromType(1).build()).subscribe((io.reactivex.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), io.reactivex.Observer.class, "com.byted.broadcast.lite"));
                return;
            }
            FragmentActivity fragmentActivity = this.s;
            if (fragmentActivity != null) {
                IHostApp c2 = TTLiveSDKContext.getHostService().c();
                Context context = this.context;
                kotlin.jvm.internal.l.b(context, "context");
                c2.checkAndShowGuide(fragmentActivity, "live", ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_push_dialog_tips_live, "string", "ttlive_push_dialog_tips_live")));
            }
            o(this);
            ImageView j2 = j();
            kotlin.jvm.internal.l.b(j2, "mFollowView");
            j2.setVisibility(8);
            if (this.x && (JoinFansGuideHelper.a.a() || JoinFansGuideHelper.a.b())) {
                FrameLayout f2 = f();
                kotlin.jvm.internal.l.b(f2, "mFollowLayout");
                f2.setVisibility(4);
            } else {
                ProgressBar k2 = k();
                kotlin.jvm.internal.l.b(k2, "mFollowProgress");
                k2.setVisibility(0);
            }
            if (this.t) {
                E();
            }
            if (this.dataCenter == null || F()) {
                return;
            }
            this.dataCenter.a("cmd_wanna_follow_anchor", new bf());
        }
    }

    private final void o(OvalFollowWidget ovalFollowWidget) {
        com.bytedance.android.livesdk.user.f g2 = TTLiveSDKContext.getHostService().g();
        e.c cVar = new e.c();
        Room room = ovalFollowWidget.a;
        kotlin.jvm.internal.l.b(room, "mRoom");
        User owner = room.getOwner();
        kotlin.jvm.internal.l.b(owner, "mRoom.owner");
        b.a aVar = (b.a) ZeusTransformUtils.preCheckCast(cVar.a(owner.getId()), b.a.class, "com.byted.broadcast.lite");
        Room room2 = ovalFollowWidget.a;
        kotlin.jvm.internal.l.b(room2, "mRoom");
        e.c cVar2 = (e.c) ZeusTransformUtils.preCheckCast(((e.c) ZeusTransformUtils.preCheckCast(((e.c) ZeusTransformUtils.preCheckCast(aVar.c(room2.getRequestId()), e.c.class, "com.byted.broadcast.lite")).d(ovalFollowWidget.r), e.c.class, "com.byted.broadcast.lite")).e("live"), e.c.class, "com.byted.broadcast.lite");
        Room room3 = ovalFollowWidget.a;
        kotlin.jvm.internal.l.b(room3, "mRoom");
        g2.a(((e.c) ZeusTransformUtils.preCheckCast(((e.c) ZeusTransformUtils.preCheckCast(((e.c) ZeusTransformUtils.preCheckCast(((e.c) ZeusTransformUtils.preCheckCast(cVar2.a(room3.getId()), e.c.class, "com.byted.broadcast.lite")).a((Activity) ZeusTransformUtils.preCheckCast(ovalFollowWidget.s, Activity.class, "com.byted.broadcast.lite")), e.c.class, "com.byted.broadcast.lite")).f("live_detail"), e.c.class, "com.byted.broadcast.lite")).g("follow"), e.c.class, "com.byted.broadcast.lite")).d()).observeOn(AndroidSchedulers.mainThread()).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(ovalFollowWidget.getAutoUnbindTransformer(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((io.reactivex.Observer) ZeusTransformUtils.preCheckCast(new x(), io.reactivex.Observer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: OvalFollowWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/OvalFollowWidget$sendFollowRequest$1", "Lio/reactivex/Observer;", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "onComplete", "", "onError", "e", "", "onNext", "pair", "onSubscribe", "d", "Lio/reactivex/disposables/Disposable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class x implements io.reactivex.Observer<FollowPair> {
        public void onComplete() {
        }

        public void onSubscribe(Disposable d) {
            kotlin.jvm.internal.l.d((Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, "com.byted.broadcast.lite"), "d");
        }

        x() {
        }

        public /* synthetic */ void onNext(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }

        public void a(FollowPair followPair) {
            kotlin.jvm.internal.l.d(followPair, "pair");
            OvalFollowWidget.this.a(followPair);
        }

        public void onError(Throwable e) {
            kotlin.jvm.internal.l.d(e, "e");
            if (OvalFollowWidget.this.isViewValid()) {
                ImageView j = OvalFollowWidget.this.j();
                kotlin.jvm.internal.l.b(j, "mFollowView");
                j.setVisibility(0);
                OvalFollowWidget.this.k().setVisibility(8);
                com.bytedance.android.live.core.utils.o.a(OvalFollowWidget.this.context, e);
            }
        }
    }

    private final void E() {
        try {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("growth_deepevent", String.valueOf(1));
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            IService a2 = com.bytedance.android.live.m.e.a(IBroadcastService.class);
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…dcastService::class.java)");
            map.put("is_gaming", ((IBroadcastService) ZeusTransformUtils.preCheckCast(a2, IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            ar arVar = ar.a;
            Room room = this.a;
            kotlin.jvm.internal.l.b(room, "mRoom");
            map2.put("live_type", arVar.a(room.getStreamType()));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "right_bottom");
            hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(ar.a.a(this.a), Map.class, "com.byted.broadcast.lite"));
            if (this.a.getAutoCover() != 0) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("cover_type", this.a.getAutoCover() == 1 ? "autocover" : "other");
            }
            com.bytedance.android.livesdk.u.h a3 = com.bytedance.android.livesdk.u.h.a();
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Room room2 = this.a;
            kotlin.jvm.internal.l.b(room2, "mRoom");
            User owner = room2.getOwner();
            kotlin.jvm.internal.l.b(owner, "mRoom.owner");
            a3.a("livesdk_follow", map3, new Object[]{com.bytedance.android.livesdk.u.c.p.class, new com.bytedance.android.livesdk.u.c.e("live", owner.getId()), new com.bytedance.android.livesdk.u.c.s().b("live_interact").a("live_detail"), Room.class, com.bytedance.android.livesdk.u.c.u.class});
            this.t = false;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.BaseUserInfoWidget
    public void c() {
        OfficialChannelInfo officialChannelInfo;
        User user = null;
        if (F()) {
            Room room = this.a;
            if (room != null && (officialChannelInfo = room.officialChannelInfo) != null) {
                user = officialChannelInfo.channelUser;
            }
        } else {
            Room room2 = this.a;
            if (room2 != null) {
                user = room2.getOwner();
            }
        }
        if (user != null) {
            UserProfileEvent userProfileEvent = new UserProfileEvent(user.getId());
            userProfileEvent.mSource = UserProfileEvent.SOURCE_ANCHOR_AVATAR;
            userProfileEvent.setClickUserPosition(UserProfileEvent.POSITION_OPEN_TOP_LEFT_ANCHOR);
            userProfileEvent.setReportType(UserProfileEvent.DATA_TYPE_CARD_ANCHOR);
            com.bytedance.android.livesdk.ak.a.a().a(userProfileEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean F() {
        if (this.a != null) {
            return ((IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite")).isMicRoom(this.a);
        }
        return false;
    }
}
