package com.bytedance.android.live.liveinteract.multianchor.ui;

import android.content.Context;
import android.net.Uri;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.multianchor.g.m;
import com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorPkDataContext;
import com.bytedance.android.live.liveinteract.multianchor.pk.ui.MultiPkScoreView;
import com.bytedance.android.live.liveinteract.multianchor.pk.widget.MultiAnchorPkWidget;
import com.bytedance.android.live.liveinteract.widget.widget.PKLastBattleResultLayout;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.user.b;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.live.datacontext.IMutableNullable;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableTransformer;
import io.reactivex.Observer;
import io.reactivex.SingleConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: MultiAnchorWindow.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\\MultiAnchorWindow\n\u0002\u0010\t\n\u0002\b\u0011\u0018\u0000 \u0089\u00012\u00020\u0001:\u0004\u0089\u0001\u008a\u0001B+\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010W\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010OJ\u0018\u0010Z\u001a\u00020X2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020*H\u0002J\b\u0010^\u001a\u0004\u0018\u00010\u0007J\b\u0010_\u001a\u0004\u0018\u00010\u0007J\b\u0010`\u001a\u00020*H\u0002J\b\u0010a\u001a\u00020*H\u0002J\b\u0010b\u001a\u00020XH\u0002J\b\u0010c\u001a\u00020XH\u0014J\u001e\u0010d\u001a\u00020X2\u0006\u0010e\u001a\u00020*2\u0006\u0010f\u001a\u00020>2\u0006\u0010g\u001a\u00020>J<\u0010h\u001a\u00020X2\b\u0010i\u001a\u0004\u0018\u00010\t2\u0006\u0010j\u001a\u00020\u00072\"\u0010k\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*0lj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*`mJ\u000e\u0010n\u001a\u00020X2\u0006\u0010o\u001a\u00020>J>\u0010p\u001a\u00020X2\u0006\u0010[\u001a\u00020\\2\b\u0010i\u001a\u0004\u0018\u00010\t2\"\u0010k\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*0lj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*`mH\u0002J\u000e\u0010q\u001a\u00020X2\u0006\u0010o\u001a\u00020*J\u0015\u0010r\u001a\u00020X2\b\u0010s\u001a\u0004\u0018\u00010>¢\u0006\u0002\u0010CJ\b\u0010t\u001a\u00020XH\u0002J\u000e\u0010u\u001a\u00020X2\u0006\u0010v\u001a\u00020>J\u0010\u0010w\u001a\u00020X2\u0006\u0010Z\u001a\u00020*H\u0002J\u000e\u0010x\u001a\u00020X2\u0006\u0010y\u001a\u00020zJ\u000e\u0010{\u001a\u00020X2\u0006\u0010|\u001a\u00020*J\u001e\u0010}\u001a\u00020X2\u0006\u0010~\u001a\u00020>2\b\u0010\u007f\u001a\u0004\u0018\u00010>¢\u0006\u0003\u0010\u0080\u0001J\u0019\u0010\u0081\u0001\u001a\u00020X2\u0007\u0010\u0082\u0001\u001a\u00020\u00072\u0007\u0010\u0083\u0001\u001a\u00020>J\u000f\u0010\u0084\u0001\u001a\u00020X2\u0006\u0010v\u001a\u00020>J\u0018\u0010\u0085\u0001\u001a\u00020X2\u0007\u0010\u0086\u0001\u001a\u00020*2\u0006\u0010v\u001a\u00020>J>\u0010\u0087\u0001\u001a\u00020X2\b\u0010i\u001a\u0004\u0018\u00010\t2\u0007\u0010\u0088\u0001\u001a\u00020>2\"\u0010k\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*0lj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020*`mR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\MultiAnchorWindow\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0010\u0010(\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010/\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010?\u001a\u0004\u0018\u00010>X\u0086\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u000e\u0010E\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010G\u001a\u0004\u0018\u00010HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u000e\u0010M\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010OX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010Q\u001a\u0004\u0018\u00010RX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006\u008b\u0001"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "interactId", "", "linkUserInfo", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "(Landroid/content/Context;Lcom/bytedance/ies/sdk/widgets/DataCenter;Ljava/lang/String;Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;)V", "anchorLinkUser", "getAnchorLinkUser", "()Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "setAnchorLinkUser", "(Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;)V", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "listener", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow$MultiAnchorMuteListener;", "getListener", "()Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow$MultiAnchorMuteListener;", "setListener", "(Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow$MultiAnchorMuteListener;)V", "mAvatar", "Lcom/bytedance/android/live/core/widget/HSImageView;", "mBackground", "Landroid/view/View;", "mCover", "mDataCenter", "mDisposable", "Lio/reactivex/disposables/Disposable;", "getMDisposable", "()Lio/reactivex/disposables/Disposable;", "setMDisposable", "(Lio/reactivex/disposables/Disposable;)V", "mInteractId", "mIsAnchor", "", "getMIsAnchor", "()Z", "setMIsAnchor", "(Z)V", "mIsMuted", "mIvFollow", "Landroid/widget/ImageView;", "mLastResultLayout", "Lcom/bytedance/android/live/liveinteract/widget/widget/PKLastBattleResultLayout;", "mLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mMute", "mMuteCheckDialog", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/PkMuteCheckDialogFragment;", "mNickName", "Landroid/widget/TextView;", "mPauseView", "Lcom/bytedance/android/livesdk/common/AnchorPauseTipsView;", "mPkRole", "", "mPosition", "getMPosition", "()Ljava/lang/Integer;", "setMPosition", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "mScoreView", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/ui/MultiPkScoreView;", "mSeiRegion", "Lcom/bytedance/android/livesdkapi/model/SeiRegion;", "getMSeiRegion", "()Lcom/bytedance/android/livesdkapi/model/SeiRegion;", "setMSeiRegion", "(Lcom/bytedance/android/livesdkapi/model/SeiRegion;)V", "mSpaceMute", "mSurfaceView", "Landroid/view/SurfaceView;", "mViewFollow", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "addSurfaceView", "", "surfaceView", "follow", "user", "Lcom/bytedance/android/live/base/model/user/User;", "isAnchor", "getInteractId", "getUid", "isAnchorOrAdmin", "isPadOptimizeV2", "logClick", "onDetachedFromWindow", "onLayoutEvent", "portrait", "index", "windowSize", "queryUserFollowStatus", "info", "userId", "userFollowStatusMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "setCoverVisible", "visible", "setFollowStatus", "setLastBattleVisible", "setRole", "pkRole", "showRankPanel", "updateAvatar", "size", "updateFollow", "updateLeftTime", "leftTime", "", "updateMuteStates", "isMute", "updatePkState", "pkState", "pkResult", "(ILjava/lang/Integer;)V", "updateScore", "scoreText", "rank", "updateSize", "updateState", "isForeGround", "updateUserInfo", "anchorSize", "Companion", "MultiAnchorMuteListener", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MultiAnchorWindow extends FrameLayout {
    private com.bytedance.android.live.liveinteract.chatroom.chatroom.d A;
    private HashMap D;
    public b a;
    private SurfaceView c;
    private com.bytedance.android.live.liveinteract.multianchor.g.e d;
    private String e;
    private Disposable MultiAnchorWindow;
    private CompositeDisposable g;
    private boolean h;
    private TextView i;
    private HSImageView j;
    private com.bytedance.ies.sdk.widgets.a k;
    private AnchorPauseTipsView l;
    private View m;
    private View n;
    private ImageView o;
    private View p;
    private HSImageView q;
    private View r;
    private MultiPkScoreView s;
    private boolean t;
    private int u;
    private PKLastBattleResultLayout v;
    private ConstraintLayout w;
    private Room x;
    private SeiRegion y;
    private Integer z;
    public static final a b = new a(null);
    private static final int B = ZeusTransformUtils.mapRes(R.drawable.ttlive_pk_no_mute_icon, "drawable", "ttlive_pk_no_mute_icon");
    private static final int C = ZeusTransformUtils.mapRes(R.drawable.ttlive_pk_mute_icon, "drawable", "ttlive_pk_mute_icon");

    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow$MultiAnchorMuteListener;", "", "onMuteStateChanged", "", "interactId", "", "isMute", "", "toUserId", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a(String str, boolean z, String str2);
    }

    public View c(int i2) {
        if (this.D == null) {
            this.D = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.D.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.D.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "followPair", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T> implements Consumer<FollowPair> {
        public static final c a = new c();

        c() {
        }

        public final void a(FollowPair followPair) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
            if (!ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                th = null;
            }
            com.bytedance.android.live.base.c_.b bVar = (com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(MultiAnchorWindow.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bVar.c());
            } else {
                com.bytedance.android.live.uikit.c.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(MultiAnchorWindow.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.string.ttlive_live_follow_failed, "string", "ttlive_live_follow_failed"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/base/model/user/User;", "response", "Lcom/bytedance/android/live/network/response/BaseResponse;", "Lcom/bytedance/android/live/base/model/user/User$UserExtra;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T, R> implements Function<T, R> {
        public static final e a = new e();

        e() {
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
    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "iUser", "Lcom/bytedance/android/live/base/model/user/User;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$MultiAnchorWindow */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class MultiAnchorWindow<T> implements Consumer<User> {
        final /* synthetic */ com.bytedance.android.live.liveinteract.multianchor.g.e b;
        final /* synthetic */ HashMap c;

        MultiAnchorWindow(com.bytedance.android.live.liveinteract.multianchor.g.e eVar, HashMap hashMap) {
            this.b = eVar;
            this.c = hashMap;
        }

        public /* synthetic */ void accept(Object obj) {
            a((User) ZeusTransformUtils.preCheckCast(obj, User.class, "com.byted.broadcast.lite"));
        }

        public final void a(User user) {
            MultiAnchorWindow multiAnchorWindow = MultiAnchorWindow.this;
            User from = User.from((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(user, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(from, "User.from(iUser)");
            multiAnchorWindow.a(from, this.b, (HashMap<String, Boolean>) this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        public static final g a = new g();

        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements Consumer<Long> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            if (MultiAnchorWindow.this.m != null) {
                MultiAnchorWindow.this.m.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "followPair", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k<T> implements Consumer<FollowPair> {
        final /* synthetic */ HashMap b;
        final /* synthetic */ User c;

        k(HashMap hashMap, User user) {
            this.b = hashMap;
            this.c = user;
        }

        public /* synthetic */ void accept(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }

        public final void a(FollowPair followPair) {
            kotlin.jvm.internal.l.d(followPair, "followPair");
            MultiAnchorWindow.this.b(followPair.followStatus > 0);
            Map map = (Map) ZeusTransformUtils.preCheckCast(this.b, Map.class, "com.byted.broadcast.lite");
            String id = this.c.getId();
            kotlin.jvm.internal.l.b(id, "user.id");
            map.put(id, Boolean.valueOf(followPair.followStatus > 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l<T> implements Consumer<Throwable> {
        public static final l a = new l();

        l() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: getAnchorLinkUser, reason: from getter */
    public final com.bytedance.android.live.liveinteract.multianchor.g.e getD() {
        return this.d;
    }

    public final void setAnchorLinkUser(com.bytedance.android.live.liveinteract.multianchor.g.e eVar) {
        this.d = eVar;
    }

    /* renamed from: getMDisposable, reason: from getter */
    public final Disposable getF() {
        return this.MultiAnchorWindow;
    }

    public final void setMDisposable(Disposable disposable) {
        this.MultiAnchorWindow = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
    }

    /* renamed from: getCompositeDisposable, reason: from getter */
    public final CompositeDisposable getG() {
        return this.g;
    }

    public final void setCompositeDisposable(CompositeDisposable compositeDisposable) {
        kotlin.jvm.internal.l.d(compositeDisposable, "<set-?>");
        this.g = compositeDisposable;
    }

    /* renamed from: getMIsAnchor, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    public final void setMIsAnchor(boolean z) {
        this.h = z;
    }

    /* renamed from: getRoom, reason: from getter */
    public final Room getX() {
        return this.x;
    }

    public final void setRoom(Room room) {
        this.x = room;
    }

    /* renamed from: getMSeiRegion, reason: from getter */
    public final SeiRegion getY() {
        return this.y;
    }

    public final void setMSeiRegion(SeiRegion seiRegion) {
        this.y = seiRegion;
    }

    /* renamed from: getMPosition, reason: from getter */
    public final Integer getZ() {
        return this.z;
    }

    public final void setMPosition(Integer num) {
        this.z = num;
    }

    public final b getListener() {
        b bVar = this.a;
        if (bVar == null) {
            kotlin.jvm.internal.l.c("listener");
        }
        return bVar;
    }

    public final void setListener(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(bVar2, "<set-?>");
        this.a = bVar2;
    }

    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow$Companion;", "", "()V", "MUTE_DRAWABLE", "", "NO_MUTE_DRAWABLE", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0248  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MultiAnchorWindow(android.content.Context r8, final com.bytedance.ies.sdk.widgets.a r9, java.lang.String r10, com.bytedance.android.live.liveinteract.multianchor.g.e r11) {
        /*
            Method dump skipped, instructions count: 617
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow.<init>(android.content.Context, com.bytedance.ies.sdk.widgets.a, java.lang.String, com.bytedance.android.live.liveinteract.multianchor.g.e):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        String str;
        User a2;
        String realNickName;
        String idStr;
        User a3;
        if (m.a(this.u)) {
            return;
        }
        d();
        Uri.Builder appendQueryParameter = Uri.parse(MultiAnchorPkWidget.a.a()).buildUpon().appendQueryParameter("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().c));
        com.bytedance.android.live.liveinteract.multianchor.g.e eVar = this.d;
        String str2 = "";
        if (eVar == null || (a3 = eVar.a()) == null || (str = a3.getIdStr()) == null) {
            str = "";
        }
        Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter("anchor_id", str);
        boolean e2 = e();
        String str3 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
        Uri.Builder appendQueryParameter3 = appendQueryParameter2.appendQueryParameter("is_admin", e2 ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        Room room = this.x;
        if (room != null && (idStr = room.getIdStr()) != null) {
            str3 = idStr;
        }
        Uri.Builder appendQueryParameter4 = appendQueryParameter3.appendQueryParameter(DefaultLivePlayerActivity.ROOM_ID, str3).appendQueryParameter("from_mult_pk", IHostAction.IBeautyValueChangeService.GENDER_FEMALE).appendQueryParameter("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
        com.bytedance.android.live.liveinteract.multianchor.g.e eVar2 = this.d;
        if (eVar2 != null && (a2 = eVar2.a()) != null && (realNickName = a2.getRealNickName()) != null) {
            str2 = realNickName;
        }
        Uri.Builder appendQueryParameter5 = appendQueryParameter4.appendQueryParameter("mult_anchor_name", str2);
        int e3 = (int) an.e(an.b());
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        String uri = appendQueryParameter5.build().toString();
        kotlin.jvm.internal.l.b(uri, "builder.build().toString()");
        LiveDialogFragment liveDialogFragment = (LiveDialogFragment) ZeusTransformUtils.preCheckCast(iBrowserService.buildWebDialog(uri).c(e3).d((e3 / 16) * 15).a(8, 8, 0, 0).g(80).i(true).a(), LiveDialogFragment.class, "com.byted.broadcast.lite");
        LiveDialogFragment.Companion companion = LiveDialogFragment.INSTANCE;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            throw new u("null cannot be cast to non-null type android.support.v4.app.FragmentActivity");
        }
        companion.a((FragmentActivity) ZeusTransformUtils.preCheckCast(context, FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) ZeusTransformUtils.preCheckCast(liveDialogFragment, DialogFragment.class, "com.byted.broadcast.lite"));
    }

    private final void d() {
        Object obj;
        User a2;
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().c));
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.multianchor.g.e eVar = this.d;
        if (eVar == null || (a2 = eVar.a()) == null || (obj = a2.getId()) == null) {
            obj = 0L;
        }
        map.put("click_user_id", obj.toString());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().d));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_anchor", this.h ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
        com.bytedance.android.livesdk.log.h.a().a("livesdk_pk_gift_list_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{this.x, s.class});
    }

    private final boolean e() {
        com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic….java).user().currentUser");
        com.bytedance.android.live.base.model.user.k userAttr = a2.getUserAttr();
        if (userAttr == null) {
            return false;
        }
        if (userAttr.b()) {
            return true;
        }
        User user = (User) ZeusTransformUtils.preCheckCast(this.k.b("data_user_in_room", new User()), User.class, "com.byted.broadcast.lite");
        if ((user != null ? user.getUserAttr() : null) != null) {
            com.bytedance.android.live.base.model.user.k userAttr2 = user.getUserAttr();
            kotlin.jvm.internal.l.b(userAttr2, "userInRoom.userAttr");
            if (userAttr2.b()) {
                return true;
            }
        }
        return this.h;
    }

    public final void a(int i2, Integer num) {
        MultiPkScoreView multiPkScoreView;
        this.s.setPkState(i2);
        if (i2 == com.bytedance.android.live.liveinteract.multianchor.pk.j.b() || i2 == com.bytedance.android.live.liveinteract.multianchor.pk.j.c()) {
            MultiPkScoreView multiPkScoreView2 = this.s;
            if (multiPkScoreView2 != null) {
                ay.c((View) ZeusTransformUtils.preCheckCast(multiPkScoreView2, View.class, "com.byted.broadcast.lite"));
            }
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.pk_result, "id", "pk_result")), ImageView.class, "com.byted.broadcast.lite");
            if (imageView != null) {
                ay.b((View) ZeusTransformUtils.preCheckCast(imageView, View.class, "com.byted.broadcast.lite"));
            }
            if (i2 != com.bytedance.android.live.liveinteract.multianchor.pk.j.c() || (multiPkScoreView = this.s) == null) {
                return;
            }
            multiPkScoreView.a(num != null ? num.intValue() : MultiAnchorPkDataContext.b.d());
            return;
        }
        MultiPkScoreView multiPkScoreView3 = this.s;
        if (multiPkScoreView3 != null) {
            multiPkScoreView3.a();
        }
        MultiPkScoreView multiPkScoreView4 = this.s;
        if (multiPkScoreView4 != null) {
            ay.b((View) ZeusTransformUtils.preCheckCast(multiPkScoreView4, View.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.pk_result, "id", "pk_result")), ImageView.class, "com.byted.broadcast.lite");
        if (imageView2 != null) {
            ay.b((View) ZeusTransformUtils.preCheckCast(imageView2, View.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(long j2) {
        MultiPkScoreView multiPkScoreView = this.s;
        if (multiPkScoreView != null) {
            multiPkScoreView.a(j2);
        }
    }

    public final void a(String str, int i2) {
        kotlin.jvm.internal.l.d(str, "scoreText");
        MultiPkScoreView multiPkScoreView = this.s;
        if (multiPkScoreView != null) {
            multiPkScoreView.a(str, i2);
        }
    }

    public final void setRole(Integer pkRole) {
        this.u = pkRole != null ? pkRole.intValue() : 0;
        MultiPkScoreView multiPkScoreView = this.s;
        if (multiPkScoreView != null) {
            multiPkScoreView.setRole(pkRole != null ? pkRole.intValue() : 0);
        }
    }

    public final void a(com.bytedance.android.live.liveinteract.multianchor.g.e eVar, int i2, HashMap<String, Boolean> hashMap) {
        User a2;
        String id;
        User a3;
        User a4;
        x<Boolean> g2;
        User a5;
        User a6;
        kotlin.jvm.internal.l.d(hashMap, "userFollowStatusMap");
        this.d = eVar;
        ImageModel imageModel = null;
        if (this.h) {
            String id2 = (eVar == null || (a6 = eVar.a()) == null) ? null : a6.getId();
            if (!kotlin.jvm.internal.l.a(id2, this.x != null ? r7.getOwnerUserId() : null)) {
                SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_MULTI_LINKER_MUTE_ENABLE;
                kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LI…_MULTI_LINKER_MUTE_ENABLE");
                Object value = settingKey.getValue();
                kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.LI…_LINKER_MUTE_ENABLE.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    this.r.setVisibility(0);
                }
            }
            this.r.setVisibility(8);
        }
        if (eVar == null || eVar.c() != 0) {
            setRole(eVar != null ? Integer.valueOf(eVar.c()) : null);
        }
        IService a7 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a7, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a7, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (kotlin.jvm.internal.l.a((eVar == null || (a5 = eVar.a()) == null) ? null : a5.getId(), currentRoom != null ? currentRoom.getOwnerUserId() : null)) {
            setClickable(false);
            UIUtils.setViewVisibility(this.n, 4);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.i, View.class, "com.byted.broadcast.lite"), 4);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.j, View.class, "com.byted.broadcast.lite"), 4);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.o, View.class, "com.byted.broadcast.lite"), 8);
            UIUtils.setViewVisibility(this.p, 8);
            PKLastBattleResultLayout pKLastBattleResultLayout = this.v;
            if (pKLastBattleResultLayout != null) {
                View view = (View) ZeusTransformUtils.preCheckCast(pKLastBattleResultLayout, View.class, "com.byted.broadcast.lite");
                MultiAnchorPkDataContext context = MultiAnchorPkDataContext.b.getContext();
                ay.a(view, kotlin.jvm.internal.l.a((context == null || (g2 = context.g()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(g2.a(), Boolean.class, "com.byted.broadcast.lite"), true));
            }
        } else {
            setClickable(true);
            UIUtils.setViewVisibility(this.n, 0);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.i, View.class, "com.byted.broadcast.lite"), 0);
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.j, View.class, "com.byted.broadcast.lite"), 0);
            PKLastBattleResultLayout pKLastBattleResultLayout2 = this.v;
            if (pKLastBattleResultLayout2 != null) {
                ay.a((View) ZeusTransformUtils.preCheckCast(pKLastBattleResultLayout2, View.class, "com.byted.broadcast.lite"), false);
            }
            if (i2 >= 3) {
                UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.j, View.class, "com.byted.broadcast.lite"), 8);
            }
            if (eVar != null && (a2 = eVar.a()) != null && (id = a2.getId()) != null) {
                if (hashMap.containsKey(id)) {
                    b(kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(hashMap.get(id), Boolean.class, "com.byted.broadcast.lite"), true));
                } else {
                    a(eVar, id, hashMap);
                }
            }
        }
        TextView textView = this.i;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast((eVar == null || (a4 = eVar.a()) == null) ? null : a4.getRealNickName(), CharSequence.class, "com.byted.broadcast.lite"));
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(this.j, ImageView.class, "com.byted.broadcast.lite");
        if (eVar != null && (a3 = eVar.a()) != null) {
            imageModel = a3.getAvatarThumb();
        }
        com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, imageModel, ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
    }

    public final void a(com.bytedance.android.live.liveinteract.multianchor.g.e eVar, String str, HashMap<String, Boolean> hashMap) {
        kotlin.jvm.internal.l.d(str, "userId");
        kotlin.jvm.internal.l.d(hashMap, "userFollowStatusMap");
        ((ac) ZeusTransformUtils.preCheckCast(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b(str).map((Function) ZeusTransformUtils.preCheckCast(e.a, Function.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as((SingleConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new MultiAnchorWindow(eVar, hashMap), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(g.a, Consumer.class, "com.byted.broadcast.lite"));
    }

    public final void a(boolean z) {
        User a2;
        IService a3 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        com.bytedance.android.live.liveinteract.multianchor.g.e eVar = this.d;
        if (kotlin.jvm.internal.l.a((eVar == null || (a2 = eVar.a()) == null) ? null : a2.getId(), currentRoom != null ? currentRoom.getOwnerUserId() : null)) {
            this.r.setVisibility(8);
        } else if (z) {
            this.q.setImageResource(C);
            this.r.setVisibility(0);
        } else {
            this.r.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(User user, com.bytedance.android.live.liveinteract.multianchor.g.e eVar, HashMap<String, Boolean> hashMap) {
        if (user.isVcdContentAuthorized() && user.isVcdRelationAuthorized()) {
            b(user.isFollowing());
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String id = user.getId();
            kotlin.jvm.internal.l.b(id, "user.id");
            map.put(id, Boolean.valueOf(user.isFollowing()));
            this.o.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new i(user), View.OnClickListener.class, "com.byted.broadcast.lite"));
            this.p.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new j(user), View.OnClickListener.class, "com.byted.broadcast.lite"));
            this.g.add(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().c(user.getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new k(hashMap, user), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(l.a, Consumer.class, "com.byted.broadcast.lite")));
            return;
        }
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String id2 = user.getId();
        kotlin.jvm.internal.l.b(id2, "user.id");
        map2.put(id2, Boolean.valueOf(user.isFollowing()));
        this.o.setVisibility(8);
        this.p.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements View.OnClickListener {
        final /* synthetic */ User b;

        i(User user) {
            this.b = user;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MultiAnchorWindow multiAnchorWindow = MultiAnchorWindow.this;
            multiAnchorWindow.a(this.b, multiAnchorWindow.getH());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindow.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j implements View.OnClickListener {
        final /* synthetic */ User b;

        j(User user) {
            this.b = user;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MultiAnchorWindow multiAnchorWindow = MultiAnchorWindow.this;
            multiAnchorWindow.a(this.b, multiAnchorWindow.getH());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        if (z) {
            this.o.setVisibility(8);
            this.p.setVisibility(8);
        } else {
            this.o.setVisibility(0);
            this.p.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(User user, boolean z) {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("to_user_id", user.getId().toString());
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        String linkConnectionType = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getLinkConnectionType();
        kotlin.jvm.internal.l.b(linkConnectionType, "ServiceManager.getServic….java).linkConnectionType");
        map.put("connection_type", linkConnectionType);
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        String linkAnchorCount = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkAnchorCount();
        kotlin.jvm.internal.l.b(linkAnchorCount, "ServiceManager.getServic…ass.java).linkAnchorCount");
        map2.put("anchor_cnt", linkAnchorCount);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_follow", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class, p.class, com.bytedance.android.livesdk.log.model.u.class, com.bytedance.android.livesdk.log.model.j.a(), com.bytedance.android.livesdk.u.c.m.class});
        HashMap hashMap2 = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("follow_anchor_id", user.getId().toString());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("follow_identity", z ? "anchor" : "audience");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("pk_time", String.valueOf(com.bytedance.android.live.linkpk.c.h().j));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("pk_id", String.valueOf(com.bytedance.android.live.linkpk.c.h().d));
        com.bytedance.android.livesdk.log.h a4 = com.bytedance.android.livesdk.log.h.a();
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
        kotlin.jvm.internal.l.b(h2, "LinkCrossRoomDataHolder.inst()");
        a4.a("livesdk_connection_counterpart_follow", map3, new Object[]{h2.k(), Room.class, s.class});
        if (!((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_login_dialog_2_1_follow, "string", "ttlive_core_login_dialog_2_1_follow"))).setFromType(-1).setEnterFrom("pk").setSource("guest").build()).subscribe((Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), Observer.class, "com.byted.broadcast.lite"));
        } else {
            this.g.add(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a(((b.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.user.m.a().a(user.getId()), b.a.class, "com.byted.broadcast.lite")).c()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite")));
        }
    }

    public final void a(int i2) {
        User a2;
        IService a3 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (i2 == 2) {
            com.bytedance.android.live.liveinteract.multianchor.g.e eVar = this.d;
            if (!kotlin.jvm.internal.l.a((eVar == null || (a2 = eVar.a()) == null) ? null : a2.getId(), currentRoom != null ? currentRoom.getOwnerUserId() : null)) {
                this.j.setVisibility(0);
                return;
            }
        }
        this.j.setVisibility(8);
    }

    public final void a(boolean z, int i2) {
        b(i2);
        a(i2);
        if (z) {
            AnchorPauseTipsView anchorPauseTipsView = this.l;
            if (anchorPauseTipsView != null) {
                anchorPauseTipsView.setVisibility(4);
                return;
            }
            return;
        }
        AnchorPauseTipsView anchorPauseTipsView2 = this.l;
        if (anchorPauseTipsView2 != null) {
            anchorPauseTipsView2.setVisibility(0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003c, code lost:
    
        if (kotlin.jvm.internal.l.a((r5 == null || (r5 = r5.a()) == null) ? null : r5.getId(), r0 != null ? r0.getOwnerUserId() : null) != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r5) {
        /*
            r4 = this;
            java.lang.Class<com.bytedance.android.live.room.m> r0 = com.bytedance.android.live.room.m.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.m.e.a(r0)
            java.lang.String r1 = "ServiceManager.getServic…IRoomService::class.java)"
            kotlin.jvm.internal.l.b(r0, r1)
            java.lang.Class<com.bytedance.android.live.room.m> r1 = com.bytedance.android.live.room.m.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.bytedance.android.live.room.m r0 = (com.bytedance.android.live.room.m) r0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.getCurrentRoom()
            r1 = 16
            r2 = 2
            if (r5 == r2) goto L59
            r2 = 4
            if (r5 >= r2) goto L3f
            com.bytedance.android.live.liveinteract.multianchor.g.e r5 = r4.d
            r2 = 0
            if (r5 == 0) goto L31
            com.bytedance.android.live.base.model.user.User r5 = r5.a()
            if (r5 == 0) goto L31
            java.lang.String r5 = r5.getId()
            goto L32
        L31:
            r5 = r2
        L32:
            if (r0 == 0) goto L38
            java.lang.String r2 = r0.getOwnerUserId()
        L38:
            boolean r5 = kotlin.jvm.internal.l.a(r5, r2)
            if (r5 == 0) goto L3f
            goto L59
        L3f:
            com.bytedance.android.livesdk.common.AnchorPauseTipsView r5 = r4.l
            int r0 = com.bytedance.android.live.core.utils.ay.b(r1)
            r2 = 13
            int r2 = com.bytedance.android.live.core.utils.ay.b(r2)
            int r1 = com.bytedance.android.live.core.utils.ay.b(r1)
            r3 = 32
            int r3 = com.bytedance.android.live.core.utils.ay.b(r3)
            r5.setPadding(r0, r2, r1, r3)
            goto L72
        L59:
            com.bytedance.android.livesdk.common.AnchorPauseTipsView r5 = r4.l
            int r0 = com.bytedance.android.live.core.utils.ay.b(r1)
            r2 = 56
            int r2 = com.bytedance.android.live.core.utils.ay.b(r2)
            int r1 = com.bytedance.android.live.core.utils.ay.b(r1)
            r3 = 72
            int r3 = com.bytedance.android.live.core.utils.ay.b(r3)
            r5.setPadding(r0, r2, r1, r3)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow.b(int):void");
    }

    public final void a(SurfaceView surfaceView) {
        if (surfaceView == null) {
            return;
        }
        removeView((View) ZeusTransformUtils.preCheckCast(this.c, View.class, "com.byted.broadcast.lite"));
        ViewParent parent = surfaceView.getParent();
        if (parent != null && ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).removeView((View) ZeusTransformUtils.preCheckCast(surfaceView, View.class, "com.byted.broadcast.lite"));
        }
        surfaceView.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        this.c = surfaceView;
        addView((View) ZeusTransformUtils.preCheckCast(surfaceView, View.class, "com.byted.broadcast.lite"), 0);
    }

    public final void setCoverVisible(int visible) {
        if (visible == 0) {
            if (this.MultiAnchorWindow == null) {
                this.m.setVisibility(visible);
                this.MultiAnchorWindow = Observable.timer(5L, TimeUnit.SECONDS).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        this.m.setVisibility(visible);
        Disposable disposable = this.MultiAnchorWindow;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.MultiAnchorWindow;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.g.clear();
    }

    public final String getUid() {
        User a2;
        com.bytedance.android.live.liveinteract.multianchor.g.e eVar = this.d;
        if (eVar == null || (a2 = eVar.a()) == null) {
            return null;
        }
        return a2.getId();
    }

    /* renamed from: getInteractId, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void a(boolean z, int i2, int i3) {
        MultiAnchorWindow();
    }

    private final boolean MultiAnchorWindow() {
        return PadConfigUtils.b() && !this.h;
    }

    public final void setLastBattleVisible(boolean visible) {
        PKLastBattleResultLayout pKLastBattleResultLayout;
        PKLastBattleResultLayout pKLastBattleResultLayout2 = this.v;
        if (pKLastBattleResultLayout2 != null) {
            ay.a((View) ZeusTransformUtils.preCheckCast(pKLastBattleResultLayout2, View.class, "com.byted.broadcast.lite"), visible);
        }
        if (!visible || (pKLastBattleResultLayout = this.v) == null) {
            return;
        }
        pKLastBattleResultLayout.a();
    }
}
