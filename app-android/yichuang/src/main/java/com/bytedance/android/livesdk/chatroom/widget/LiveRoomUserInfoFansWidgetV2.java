package com.bytedance.android.livesdk.chatroom.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IRoomUserInfoService;
import com.bytedance.android.live.room.fans.IFansResDelegate;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.facebook.drawee.d.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u0086\u00012\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\b\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001B\u000f\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010(H\u0002J\b\u0010Y\u001a\u00020\nH\u0016J\u0012\u0010Z\u001a\u00020W2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0002J\u0006\u0010]\u001a\u00020WJ\b\u0010^\u001a\u00020WH\u0002J\b\u0010_\u001a\u00020\u0006H\u0002J\u0012\u0010`\u001a\u00020W2\b\u0010a\u001a\u0004\u0018\u00010\u0004H\u0016J\u0012\u0010b\u001a\u00020W2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0016J\u0012\u0010c\u001a\u00020W2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0016J\u001d\u0010d\u001a\u00020W2\u000e\u0010e\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010fH\u0016¢\u0006\u0002\u0010hJ\u0012\u0010i\u001a\u00020W2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0016J\u001d\u0010j\u001a\u00020W2\u000e\u0010e\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010fH\u0016¢\u0006\u0002\u0010hJ\b\u0010k\u001a\u00020WH\u0016J\b\u0010l\u001a\u00020WH\u0002J\u0010\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020\u0006H\u0002J\b\u0010o\u001a\u00020WH\u0002J\u0012\u0010p\u001a\u00020W2\b\b\u0002\u0010q\u001a\u00020\u0006H\u0002J\u001a\u0010r\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010(2\u0006\u0010s\u001a\u00020\u0006H\u0002J\u0016\u0010t\u001a\u00020W2\u0006\u0010u\u001a\u0002002\u0006\u0010v\u001a\u000200J\b\u0010w\u001a\u00020WH\u0002J\u0010\u0010x\u001a\u00020W2\u0006\u0010y\u001a\u00020\nH\u0002J\u0006\u0010z\u001a\u00020WJ\u001f\u0010{\u001a\u00020W2\u0006\u0010y\u001a\u00020\n2\b\u0010n\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\u0010|J\u0010\u0010}\u001a\u00020W2\u0006\u0010y\u001a\u00020\nH\u0002J\b\u0010~\u001a\u00020WH\u0002J\u001c\u0010\u007f\u001a\u00020W2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0016J\t\u0010\u0083\u0001\u001a\u00020WH\u0002J\u0019\u0010\u0084\u0001\u001a\u00020W2\b\u0010y\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0003\u0010\u0085\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0010\u0010\fR\"\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010)\u001a\u0004\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u000106X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010A\u001a\u00020B8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020B8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010DR\u0014\u0010G\u001a\u00020B8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010DR\u001b\u0010I\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010\u0012\u001a\u0004\bJ\u0010\fR\u000e\u0010L\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010M\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\u0012\u001a\u0004\bN\u0010\fR\u0014\u0010P\u001a\u00020B8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010DR\u0010\u0010R\u001a\u0004\u0018\u00010SX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010T\u001a\u0004\u0018\u00010UX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u008a\u0001"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdk/fans/ILiveRoomUserInfoFans;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "isNewFollowComp", "", "(Z)V", "()Z", "mAction", "", "getMAction", "()I", "setMAction", "(I)V", "mActiveFansIcon", "getMActiveFansIcon", "mActiveFansIcon$delegate", "Lkotlin/Lazy;", "mAnimatorList", "Ljava/util/ArrayList;", "Landroid/animation/Animator;", "Lkotlin/collections/ArrayList;", "mChangeBgDisposable", "Lio/reactivex/disposables/Disposable;", "mDelegateBackground", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateBackground;", "getMDelegateBackground", "()Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateBackground;", "setMDelegateBackground", "(Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateBackground;)V", "mDelegateGuideAction", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateGuideAction;", "getMDelegateGuideAction", "()Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateGuideAction;", "setMDelegateGuideAction", "(Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateGuideAction;)V", "mDisposableTasks", "Lio/reactivex/disposables/CompositeDisposable;", "mFansClubData", "Lcom/bytedance/android/live/base/model/user/FansClubData;", "mFansIcon", "Lcom/bytedance/android/live/core/widget/HSImageView;", "getMFansIcon", "()Lcom/bytedance/android/live/core/widget/HSImageView;", "setMFansIcon", "(Lcom/bytedance/android/live/core/widget/HSImageView;)V", "mFansIconClick", "Landroid/view/View$OnClickListener;", "getMFansIconClick", "()Landroid/view/View$OnClickListener;", "setMFansIconClick", "(Landroid/view/View$OnClickListener;)V", "mFansIconLayout", "Landroid/widget/RelativeLayout;", "getMFansIconLayout", "()Landroid/widget/RelativeLayout;", "setMFansIconLayout", "(Landroid/widget/RelativeLayout;)V", "mFansIconLevel", "Landroid/widget/TextView;", "getMFansIconLevel", "()Landroid/widget/TextView;", "setMFansIconLevel", "(Landroid/widget/TextView;)V", "mFollowAniPath", "", "getMFollowAniPath", "()Ljava/lang/String;", "mGuideActiveAniPath", "getMGuideActiveAniPath", "mGuideJoinFansClubAniPath", "getMGuideJoinFansClubAniPath", "mInactiveFansIcon", "getMInactiveFansIcon", "mInactiveFansIcon$delegate", "mIsAnchor", "mNoJoinFansIcon", "getMNoJoinFansIcon", "mNoJoinFansIcon$delegate", "mRenewAniPath", "getMRenewAniPath", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mSPHelper", "Lcom/bytedance/ies/utility/SharedPrefHelper;", "changeFansClubState", "", "data", "getLayoutId", "handleFansClubMessage", "message", "Lcom/bytedance/android/livesdk/message/model/FansclubMessage;", "hideLayout", "initFansState", "isShowGuideTip", "onChanged", "t", "onFansLevelUp", "onFansRenew", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onJoinFansClub", "onLoad", "onUnload", "playFollowAnimation", "scheduleChangeBackground", "active", "scheduleShowGuideActiveMedal", "scheduleShowGuideJoinFansClub", "checkLimit", "setFansClubData", "refreshLayout", "setupClickListeners", "fansIconClick", "fansAnimClick", "showActiveFansGuide", "showActiveFansIcon", "level", "showFansIcon", "showFollowAnimator", "(ILjava/lang/Boolean;)V", "showInactiveFansIcon", "showJoinFansClubGuide", "showJoinFansTip", "anchorView", "Landroid/view/View;", "followView", "showNoJoinFansClubIcon", "showRenewFansIcon", "(Ljava/lang/Integer;)V", "Companion", "GuideEvent", "IDelegateBackground", "IDelegateGuideAction", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRoomUserInfoFansWidgetV2 extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private static Integer u = null;
    private static Integer v = null;
    private static Integer w = null;
    private static final int x;
    private static final int y;
    private RelativeLayout b;
    private HSImageView c;
    private TextView d;
    private com.bytedance.ies.e.a e;
    private boolean f;
    private Room g;
    private ArrayList<Animator> h;
    private FansClubData i;
    private final CompositeDisposable j;
    private Disposable k;
    private int l;
    private d m;
    private View.OnClickListener n;
    private final kotlin.g o;
    private final kotlin.g p;
    private final kotlin.g q;
    private c r;
    private final boolean s;
    public static final a a = new a(null);
    private static final String t = t;
    private static final String t = t;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "input", "getInterpolation"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l implements Interpolator {
        public static final l a = new l();

        l() {
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            return (f * f * (-2.0f)) + (2 * f);
        }
    }

    public LiveRoomUserInfoFansWidgetV2() {
        this(false, 1, null);
    }

    private final int o() {
        return ((Number) ZeusTransformUtils.preCheckCast(this.o.a(), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    private final int p() {
        return ((Number) ZeusTransformUtils.preCheckCast(this.p.a(), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    private final int q() {
        return ((Number) ZeusTransformUtils.preCheckCast(this.q.a(), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    public void a(View view, View view2) {
        kotlin.jvm.internal.l.d(view, "anchorView");
        kotlin.jvm.internal.l.d(view2, "followView");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<Long> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LiveRoomUserInfoFansWidgetV2.this.a((Integer) 1);
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function0<Integer> {
        f() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Integer.valueOf(a());
        }

        public final int a() {
            if (LiveRoomUserInfoFansWidgetV2.this.getS()) {
                return ZeusTransformUtils.mapRes(R.drawable.ttlive_user_fansclub_icon_new_comp, "drawable", "ttlive_user_fansclub_icon_new_comp");
            }
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_user_fansclub_v2_icon, "drawable", "ttlive_user_fansclub_v2_icon");
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends kotlin.jvm.internal.m implements Function0<Integer> {
        public static final h a = new h();

        h() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Integer.valueOf(a());
        }

        public final int a() {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_user_fansclub_icon_inactive_v2, "drawable", "ttlive_user_fansclub_icon_inactive_v2");
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends kotlin.jvm.internal.m implements Function0<Integer> {
        i() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Integer.valueOf(a());
        }

        public final int a() {
            if (LiveRoomUserInfoFansWidgetV2.this.getS()) {
                return ZeusTransformUtils.mapRes(R.drawable.ttlive_user_no_join_fans_club_icon_new_comp, "drawable", "ttlive_user_no_join_fans_club_icon_new_comp");
            }
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_user_no_join_fans_club_icon, "drawable", "ttlive_user_no_join_fans_club_icon");
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "t", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$GuideEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k<T> implements Consumer<GuideEvent> {
        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((GuideEvent) ZeusTransformUtils.preCheckCast(obj, GuideEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(GuideEvent guideEvent) {
            int event = guideEvent.getEvent();
            if (event == LiveRoomUserInfoFansWidgetV2.x) {
                LiveRoomUserInfoFansWidgetV2.this.D();
            } else if (event == LiveRoomUserInfoFansWidgetV2.y) {
                LiveRoomUserInfoFansWidgetV2.this.G();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "t", "", "apply", "(Ljava/lang/Long;)Z"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n<T, R> implements Function<T, R> {
        final /* synthetic */ boolean b;

        n(boolean z) {
            this.b = z;
        }

        public /* synthetic */ Object apply(Object obj) {
            return Boolean.valueOf(a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(Long l) {
            kotlin.jvm.internal.l.d(l, "t");
            if (this.b) {
                return LiveRoomUserInfoFansWidgetV2.this.H();
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "show", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class o<T> implements Consumer<Boolean> {
        public static final o a = new o();

        o() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            kotlin.jvm.internal.l.b(bool, "show");
            if (bool.booleanValue()) {
                com.bytedance.android.livesdk.ak.a.a().a(new GuideEvent(LiveRoomUserInfoFansWidgetV2.x));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class p<T> implements Consumer<Throwable> {
        public static final p a = new p();

        p() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            Logger.e(th.getMessage());
        }
    }

    public LiveRoomUserInfoFansWidgetV2(boolean z) {
        this.s = z;
        this.j = new CompositeDisposable();
        this.o = kotlin.h.a(kotlin.k.c, (Function0) ZeusTransformUtils.preCheckCast(new i(), Function0.class, "com.byted.broadcast.lite"));
        this.p = kotlin.h.a(kotlin.k.c, (Function0) ZeusTransformUtils.preCheckCast(new f(), Function0.class, "com.byted.broadcast.lite"));
        this.q = kotlin.h.a(kotlin.k.c, (Function0) ZeusTransformUtils.preCheckCast(h.a, Function0.class, "com.byted.broadcast.lite"));
        this.r = (c) ZeusTransformUtils.preCheckCast(new g(), c.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ LiveRoomUserInfoFansWidgetV2(boolean z, int i2, kotlin.jvm.internal.g gVar) {
        this((i2 & 1) != 0 ? false : z);
    }

    /* renamed from: k, reason: from getter */
    public final boolean getS() {
        return this.s;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R$\u0010\u0010\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR$\u0010\u0013\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u000e\u0010\u0016\u001a\u00020\u0017X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u00020\u0017X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$Companion;", "", "()V", "ABTEST", "", "kotlin.jvm.PlatformType", "getABTEST", "()Ljava/lang/Integer;", "setABTEST", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "ACTION_CLICK", "ACTION_ENTER", "ACTION_NOTING", "EVENT_GUIDE_ACTIVE_MEDAL", "EVENT_GUIDE_JOIN_FANS_CLUB", "MAX_TIP_TIME", "getMAX_TIP_TIME", "setMAX_TIP_TIME", "MOCK_ANIMATOR", "getMOCK_ANIMATOR", "setMOCK_ANIMATOR", "TAG", "", "WEBP_ANI_PREFIX", "getWEBP_ANI_PREFIX", "()Ljava/lang/String;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final Integer a() {
            return LiveRoomUserInfoFansWidgetV2.w;
        }
    }

    static {
        SettingKey<Integer> settingKey = LiveSettingKeys.LIVE_FOLLOW_GUIDE_MAX_LIMIT;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_FOLLOW_GUIDE_MAX_LIMIT");
        u = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
        SettingKey<Integer> settingKey2 = LiveSettingKeys.LIVE_FOLLOW_ANIMATOR_MOCK;
        kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_FOLLOW_ANIMATOR_MOCK");
        v = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
        SettingKey<Integer> settingKey3 = LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN;
        kotlin.jvm.internal.l.b(settingKey3, "LiveSettingKeys.LIVE_FOLLOW_MOVE_DOWN");
        w = (Integer) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), Integer.class, "com.byted.broadcast.lite");
        x = 1;
        y = 2;
    }

    /* renamed from: b, reason: from getter */
    public final RelativeLayout getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final TextView getD() {
        return this.d;
    }

    public final void a(d dVar) {
        this.m = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
    }

    /* renamed from: d, reason: from getter */
    public final View.OnClickListener getN() {
        return this.n;
    }

    private final String x() {
        IRoomUserInfoService iRoomUserInfoService = (IRoomUserInfoService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRoomUserInfoService.class), IRoomUserInfoService.class, "com.byted.broadcast.lite");
        if (iRoomUserInfoService == null) {
            return "";
        }
        IFansResDelegate fansResDelegate = iRoomUserInfoService.getFansResDelegate();
        kotlin.jvm.internal.l.b(fansResDelegate, "roomUserInfoService.getFansResDelegate()");
        boolean z = this.s;
        Integer num = w;
        kotlin.jvm.internal.l.b(num, "ABTEST");
        return fansResDelegate.a(z, num.intValue());
    }

    private final String y() {
        IRoomUserInfoService iRoomUserInfoService = (IRoomUserInfoService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRoomUserInfoService.class), IRoomUserInfoService.class, "com.byted.broadcast.lite");
        if (iRoomUserInfoService == null) {
            return "";
        }
        IFansResDelegate fansResDelegate = iRoomUserInfoService.getFansResDelegate();
        kotlin.jvm.internal.l.b(fansResDelegate, "roomUserInfoService.getFansResDelegate()");
        boolean z = this.s;
        Integer num = w;
        kotlin.jvm.internal.l.b(num, "ABTEST");
        return fansResDelegate.b(z, num.intValue());
    }

    private final String z() {
        IRoomUserInfoService iRoomUserInfoService = (IRoomUserInfoService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRoomUserInfoService.class), IRoomUserInfoService.class, "com.byted.broadcast.lite");
        if (iRoomUserInfoService == null) {
            return "";
        }
        IFansResDelegate fansResDelegate = iRoomUserInfoService.getFansResDelegate();
        kotlin.jvm.internal.l.b(fansResDelegate, "roomUserInfoService.getFansResDelegate()");
        boolean z = this.s;
        Integer num = w;
        kotlin.jvm.internal.l.b(num, "ABTEST");
        return fansResDelegate.c(z, num.intValue());
    }

    private final String A() {
        IRoomUserInfoService iRoomUserInfoService = (IRoomUserInfoService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IRoomUserInfoService.class), IRoomUserInfoService.class, "com.byted.broadcast.lite");
        if (iRoomUserInfoService == null) {
            return "";
        }
        IFansResDelegate fansResDelegate = iRoomUserInfoService.getFansResDelegate();
        kotlin.jvm.internal.l.b(fansResDelegate, "roomUserInfoService.getFansResDelegate()");
        boolean z = this.s;
        Integer num = w;
        kotlin.jvm.internal.l.b(num, "ABTEST");
        return fansResDelegate.d(z, num.intValue());
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$mDelegateBackground$1", "Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateBackground;", "onState", "", "active", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements c {
        g() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoFansWidgetV2.c
        public void a(int i) {
            Integer a;
            Integer a2;
            RelativeLayout b;
            Integer a3 = LiveRoomUserInfoFansWidgetV2.a.a();
            if (a3 != null && a3.intValue() == 2) {
                RelativeLayout b2 = LiveRoomUserInfoFansWidgetV2.this.getB();
                if (b2 != null) {
                    b2.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_user_info_fans_icon_background, "drawable", "ttlive_user_info_fans_icon_background")));
                    return;
                }
                return;
            }
            if (i == 0) {
                Integer a4 = LiveRoomUserInfoFansWidgetV2.a.a();
                if ((a4 != null && a4.intValue() == 4) || ((a = LiveRoomUserInfoFansWidgetV2.a.a()) != null && a.intValue() == 3)) {
                    RelativeLayout b3 = LiveRoomUserInfoFansWidgetV2.this.getB();
                    if (b3 != null) {
                        b3.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_user_info_fans_icon_background_grey, "drawable", "ttlive_user_info_fans_icon_background_grey")));
                        return;
                    }
                    return;
                }
                RelativeLayout b4 = LiveRoomUserInfoFansWidgetV2.this.getB();
                if (b4 != null) {
                    b4.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_user_info_fans_icon_background, "drawable", "ttlive_user_info_fans_icon_background")));
                    return;
                }
                return;
            }
            if (i == 1) {
                Integer a5 = LiveRoomUserInfoFansWidgetV2.a.a();
                if (a5 != null && a5.intValue() == 4) {
                    RelativeLayout b5 = LiveRoomUserInfoFansWidgetV2.this.getB();
                    if (b5 != null) {
                        b5.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_user_info_fans_icon_background_white, "drawable", "ttlive_user_info_fans_icon_background_white")));
                        return;
                    }
                    return;
                }
                RelativeLayout b6 = LiveRoomUserInfoFansWidgetV2.this.getB();
                if (b6 != null) {
                    b6.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_user_info_fans_icon_background_yellow, "drawable", "ttlive_user_info_fans_icon_background_yellow")));
                    return;
                }
                return;
            }
            Integer a6 = LiveRoomUserInfoFansWidgetV2.a.a();
            if ((a6 != null && a6.intValue() == 1) || ((a2 = LiveRoomUserInfoFansWidgetV2.a.a()) != null && a2.intValue() == 3)) {
                RelativeLayout b7 = LiveRoomUserInfoFansWidgetV2.this.getB();
                if (b7 != null) {
                    b7.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_live_follow_red, "drawable", "ttlive_bg_live_follow_red")));
                    return;
                }
                return;
            }
            Integer a7 = LiveRoomUserInfoFansWidgetV2.a.a();
            if (a7 == null || a7.intValue() != 4 || (b = LiveRoomUserInfoFansWidgetV2.this.getB()) == null) {
                return;
            }
            b.setBackground(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_user_info_fans_icon_background_white, "drawable", "ttlive_user_info_fans_icon_background_white")));
        }
    }

    public final void a(c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(cVar2, "<set-?>");
        this.r = cVar2;
    }

    /* renamed from: e, reason: from getter */
    public final c getR() {
        return this.r;
    }

    public int getLayoutId() {
        return this.s ? ZeusTransformUtils.mapRes(R.layout.ttlive_module_live_room_user_info_fans_v1_new_style, "layout", "ttlive_module_live_room_user_info_fans_v1_new_style") : ZeusTransformUtils.mapRes(R.layout.ttlive_module_live_room_user_info_fans_v2, "layout", "ttlive_module_live_room_user_info_fans_v2");
    }

    public void a(Object[] objArr) {
        int i2;
        String str;
        Integer num;
        RelativeLayout relativeLayout;
        RelativeLayout relativeLayout2 = (RelativeLayout) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_icon_layout, "id", "fans_icon_layout")), RelativeLayout.class, "com.byted.broadcast.lite");
        this.b = relativeLayout2;
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new j(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite");
        if (this.f) {
            i2 = R.string.ttlive_live_fans_desc;
            str = "ttlive_live_fans_desc";
        } else {
            i2 = R.string.ttlive_live_fans_club_join;
            str = "ttlive_live_fans_club_join";
        }
        LiveAccessibilityHelper.a(view, an.a(ZeusTransformUtils.mapRes(i2, "string", str)));
        this.c = (HSImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_icon, "id", "fans_icon")), HSImageView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.fans_level, "id", "fans_level")), TextView.class, "com.byted.broadcast.lite");
        Integer num2 = w;
        if ((num2 != null && num2.intValue() == 3) || ((num = w) != null && num.intValue() == 4)) {
            RelativeLayout relativeLayout3 = this.b;
            ViewGroup.LayoutParams layoutParams = relativeLayout3 != null ? relativeLayout3.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.width = an.a(49.0f);
            }
            if (layoutParams != null && (relativeLayout = this.b) != null) {
                relativeLayout.setLayoutParams(layoutParams);
            }
        }
        this.e = com.bytedance.ies.e.a.a(this.context, "live_fans_club_tips_v1");
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View.OnClickListener n = LiveRoomUserInfoFansWidgetV2.this.getN();
            if (n != null) {
                n.onClick(view);
            }
        }
    }

    public void b(Object[] objArr) {
        Boolean bool;
        this.r.a(-1);
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        this.g = aVar != null ? (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite") : null;
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        boolean z = false;
        if (aVar2 != null && (bool = (Boolean) ZeusTransformUtils.preCheckCast(aVar2.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")) != null) {
            z = bool.booleanValue();
        }
        this.f = z;
        B();
        com.bytedance.ies.sdk.widgets.a aVar3 = this.dataCenter;
        if (aVar3 != null) {
            aVar3.a("data_user_follow_sate", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar4 = this.dataCenter;
        if (aVar4 != null) {
            aVar4.a("data_query_user_follow_sate", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        this.l = 16;
        this.j.add(com.bytedance.android.livesdk.ak.a.a().a(GuideEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new k(), Consumer.class, "com.byted.broadcast.lite")));
    }

    private final void B() {
        User owner;
        if (this.s) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            FansClubData fansClubData = aVar != null ? (FansClubData) ZeusTransformUtils.preCheckCast(aVar.b("data_query_user_follow_sate", (Object) null), FansClubData.class, "com.byted.broadcast.lite") : null;
            boolean z = false;
            Room room = this.g;
            if (room != null && (owner = room.getOwner()) != null) {
                z = owner.isFollowing();
            }
            a(fansClubData, z);
        }
    }

    private final void a(FansClubData fansClubData, boolean z) {
        if (z) {
            a(fansClubData);
        }
        this.i = fansClubData;
    }

    public final void a(View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        View.OnClickListener onClickListener3 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
        View.OnClickListener onClickListener4 = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener2, View.OnClickListener.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(onClickListener3, "fansIconClick");
        kotlin.jvm.internal.l.d(onClickListener4, "fansAnimClick");
        this.n = onClickListener3;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f() {
        /*
            r5 = this;
            com.bytedance.android.live.base.model.user.FansClubData r0 = r5.i
            r1 = 0
            if (r0 == 0) goto L11
            int r2 = r0.level
            int r0 = r0.userFansClubStatus
            r3 = 1
            if (r0 != r3) goto Lf
            if (r2 <= 0) goto Lf
            goto L13
        Lf:
            r3 = 2
            goto L12
        L11:
            r2 = 0
        L12:
            r3 = 0
        L13:
            int r0 = r5.l
            r4 = 32
            if (r0 != r4) goto L22
            r5.l = r1
            boolean r0 = r5.s
            if (r0 != 0) goto L22
            r5.C()
        L22:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            r5.a(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoFansWidgetV2.f():void");
    }

    private final void a(FansClubData fansClubData) {
        Integer num = v;
        if (num != null && num.intValue() == 1) {
            b(1);
            F();
            return;
        }
        Integer num2 = v;
        if (num2 != null && num2.intValue() == 2) {
            b(1);
            ((y) ZeusTransformUtils.preCheckCast(Observable.timer(2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
            return;
        }
        if (fansClubData != null) {
            int i2 = fansClubData.level;
            int i3 = fansClubData.userFansClubStatus;
            if (i3 == 1 && i2 > 0) {
                a(i2);
            } else if (i3 == 2) {
                b(i2);
                if (this.l == 16) {
                    this.l = 0;
                    F();
                }
            } else {
                a(0);
            }
            this.i = fansClubData;
            return;
        }
        E();
        if (this.l == 16) {
            this.l = 0;
            a(this, false, 1, null);
        }
    }

    private final void C() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.b, "scaleX", 1.0f, 1.2f);
        kotlin.jvm.internal.l.b(ofFloat, "ObjectAnimator.ofFloat(\n…           1.2f\n        )");
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.b, "scaleY", 1.0f, 1.3f);
        kotlin.jvm.internal.l.b(ofFloat2, "ObjectAnimator.ofFloat(\n…           1.3f\n        )");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast((Interpolator) ZeusTransformUtils.preCheckCast(l.a, Interpolator.class, "com.byted.broadcast.lite"), TimeInterpolator.class, "com.byted.broadcast.lite"));
        animatorSet.start();
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$showFollowAnimator$controllerListener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFailure", "", "id", "", "throwable", "", "onFinalImageSet", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class r extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        final /* synthetic */ int b;
        final /* synthetic */ Boolean c;

        public void onFailure(String id, Throwable throwable) {
        }

        r(int i, Boolean bool) {
            this.b = i;
            this.c = bool;
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$showFollowAnimator$controllerListener$1$onFinalImageSet$1", "Lcom/facebook/fresco/animation/drawable/BaseAnimationListener;", "onAnimationFrame", "", "drawable2", "Lcom/facebook/fresco/animation/drawable/AnimatedDrawable2;", "frameNumber", "", "onAnimationStart", "onAnimationStop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a extends com.facebook.fresco.animation.b.c {
            public void onAnimationFrame(com.facebook.fresco.animation.b.a aVar, int i) {
            }

            a() {
            }

            public void onAnimationStart(com.facebook.fresco.animation.b.a aVar) {
                LiveRoomUserInfoFansWidgetV2.this.a(true);
            }

            public void onAnimationStop(com.facebook.fresco.animation.b.a aVar) {
                if (r.this.b <= 0) {
                    LiveRoomUserInfoFansWidgetV2.this.b(false);
                    return;
                }
                TextView d = LiveRoomUserInfoFansWidgetV2.this.getD();
                if (d != null) {
                    d.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(r.this.b), CharSequence.class, "com.byted.broadcast.lite"));
                }
                Disposable disposable = LiveRoomUserInfoFansWidgetV2.this.k;
                if (disposable != null && !disposable.isDisposed()) {
                    disposable.dispose();
                }
                if (kotlin.jvm.internal.l.a(r.this.c, true)) {
                    LiveRoomUserInfoFansWidgetV2.this.a(r.this.b);
                } else {
                    LiveRoomUserInfoFansWidgetV2.this.b(r.this.b);
                }
            }
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(animatable2, com.facebook.fresco.animation.b.a.class)) {
                ((com.facebook.fresco.animation.b.a) ZeusTransformUtils.preCheckCast(animatable2, com.facebook.fresco.animation.b.a.class, "com.byted.broadcast.lite")).a((com.facebook.fresco.animation.b.b) ZeusTransformUtils.preCheckCast(new a(), com.facebook.fresco.animation.b.b.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void a(int i2, Boolean bool) {
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), 0);
        com.facebook.drawee.b.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(x()).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new r(i2, bool), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(aVar, "it.hierarchy");
            aVar.a(q.b.g);
        }
        HSImageView hSImageView2 = this.c;
        if (hSImageView2 != null) {
            hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        }
        HSImageView hSImageView3 = this.c;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(0);
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$showJoinFansClubGuide$controllerListener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFailure", "", "id", "", "throwable", "", "onFinalImageSet", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class s extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        public void onFailure(String id, Throwable throwable) {
        }

        s() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (animatable2 == null || animatable2.isRunning()) {
                return;
            }
            animatable2.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        com.facebook.drawee.b.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(y()).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new s(), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            hSImageView.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        }
        HSImageView hSImageView2 = this.c;
        if (hSImageView2 != null) {
            com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView2.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(aVar, "it.hierarchy");
            aVar.a(q.b.g);
        }
        HSImageView hSImageView3 = this.c;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(0);
        }
        d dVar = this.m;
        if (dVar != null) {
            dVar.a(1);
        }
    }

    private final void E() {
        com.facebook.drawee.e.a aVar;
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), 0);
        HSImageView hSImageView = this.c;
        if (hSImageView != null && (aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite")) != null) {
            aVar.a(q.b.f);
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.c, o());
        this.r.a(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i2) {
        TextView textView;
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), 0);
        if (i2 > 0 && (textView = this.d) != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i2), CharSequence.class, "com.byted.broadcast.lite"));
        }
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(aVar, "it.hierarchy");
            aVar.a(q.b.f);
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.c, p());
        this.r.a(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i2) {
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), 0);
        TextView textView = this.d;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(i2), CharSequence.class, "com.byted.broadcast.lite"));
        }
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(aVar, "it.hierarchy");
            aVar.a(q.b.f);
        }
        com.bytedance.android.livesdk.chatroom.utils.l.a(this.c, q());
        this.r.a(0);
    }

    private final void F() {
        if (this.s) {
            return;
        }
        com.bytedance.android.livesdk.ak.a.a().a(new GuideEvent(y));
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$showActiveFansGuide$controllerListener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFailure", "", "id", "", "throwable", "", "onFinalImageSet", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class q extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        public void onFailure(String id, Throwable throwable) {
        }

        q() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (animatable2 == null || animatable2.isRunning()) {
                return;
            }
            animatable2.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G() {
        com.facebook.drawee.b.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(z()).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(new q(), com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(aVar, "it.hierarchy");
            aVar.a(q.b.g);
        }
        HSImageView hSImageView2 = this.c;
        if (hSImageView2 != null) {
            hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        }
        HSImageView hSImageView3 = this.c;
        if (hSImageView3 != null) {
            hSImageView3.setVisibility(0);
        }
        d dVar = this.m;
        if (dVar != null) {
            dVar.a(2);
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J&\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$showRenewFansIcon$controllerListener$1", "Lcom/facebook/drawee/controller/BaseControllerListener;", "Lcom/facebook/imagepipeline/image/ImageInfo;", "onFailure", "", "id", "", "throwable", "", "onFinalImageSet", "imageInfo", "animatable", "Landroid/graphics/drawable/Animatable;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class t extends com.facebook.drawee.b.c<com.facebook.imagepipeline.g.f> {
        public void onFailure(String id, Throwable throwable) {
        }

        t() {
        }

        public /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
            a(str, (com.facebook.imagepipeline.g.f) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.f.class, "com.byted.broadcast.lite"), (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite"));
        }

        public void a(String str, com.facebook.imagepipeline.g.f fVar, Animatable animatable) {
            Animatable animatable2 = (Animatable) ZeusTransformUtils.wrapperContextForParams(animatable, Animatable.class, "com.byted.broadcast.lite");
            if (animatable2 == null || animatable2.isRunning()) {
                return;
            }
            LiveRoomUserInfoFansWidgetV2.this.getR().a(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Integer num) {
        t tVar = new t();
        TextView textView = this.d;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(num), CharSequence.class, "com.byted.broadcast.lite"));
        }
        com.facebook.drawee.b.a j2 = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(A()).c(true), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).a((com.facebook.drawee.b.e) ZeusTransformUtils.preCheckCast(tVar, com.facebook.drawee.b.e.class, "com.byted.broadcast.lite")), com.facebook.drawee.backends.pipeline.e.class, "com.byted.broadcast.lite")).j();
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(aVar, "it.hierarchy");
            aVar.a(q.b.g);
        }
        HSImageView hSImageView2 = this.c;
        if (hSImageView2 != null) {
            hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j2, com.facebook.drawee.g.a.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m implements Runnable {
        final /* synthetic */ boolean b;

        m(boolean z) {
            this.b = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.b) {
                LiveRoomUserInfoFansWidgetV2.this.getR().a(1);
            } else {
                LiveRoomUserInfoFansWidgetV2.this.getR().a(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        this.k = AndroidSchedulers.mainThread().scheduleDirect((Runnable) ZeusTransformUtils.preCheckCast(new m(z), Runnable.class, "com.byted.broadcast.lite"), 1L, TimeUnit.SECONDS);
    }

    static /* synthetic */ void a(LiveRoomUserInfoFansWidgetV2 liveRoomUserInfoFansWidgetV2, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        liveRoomUserInfoFansWidgetV2.b(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        if (this.s) {
            return;
        }
        this.j.add(Observable.timer(2L, TimeUnit.SECONDS).map((Function) ZeusTransformUtils.preCheckCast(new n(z), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(o.a, Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(p.a, Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean H() {
        User owner;
        String id;
        Set a2;
        Integer num = v;
        if (num == null || num.intValue() != 0) {
            return true;
        }
        Room room = this.g;
        if (room != null && (owner = room.getOwner()) != null && (id = owner.getId()) != null) {
            com.bytedance.ies.e.a aVar = this.e;
            Long valueOf = aVar != null ? Long.valueOf(aVar.a("time_marker", 0L)) : null;
            if (valueOf != null) {
                if (!at.b(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).longValue())) {
                    com.bytedance.ies.e.a aVar2 = this.e;
                    if (aVar2 != null) {
                        aVar2.a();
                    }
                    com.bytedance.ies.e.a aVar3 = this.e;
                    if (aVar3 != null) {
                        aVar3.a("time_marker", Long.valueOf(System.currentTimeMillis()));
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.add(id.toString());
                    com.bytedance.ies.e.a aVar4 = this.e;
                    if (aVar4 != null) {
                        aVar4.a("anchor_id_marker", hashSet);
                    }
                    com.bytedance.ies.e.a aVar5 = this.e;
                    if (aVar5 != null) {
                        aVar5.c();
                    }
                    return true;
                }
                com.bytedance.ies.e.a aVar6 = this.e;
                if (aVar6 == null || (a2 = aVar6.a("anchor_id_marker", (Set) null)) == null) {
                } else {
                    int size = a2.size();
                    Integer num2 = u;
                    kotlin.jvm.internal.l.b(num2, "MAX_TIP_TIME");
                    if (kotlin.jvm.internal.l.a(size, num2.intValue()) >= 0 || a2.contains(id.toString())) {
                        return false;
                    }
                    a2.add(id.toString());
                    com.bytedance.ies.e.a aVar7 = this.e;
                    if (aVar7 != null) {
                        aVar7.a("anchor_id_marker", a2);
                    }
                    com.bytedance.ies.e.a aVar8 = this.e;
                    if (aVar8 != null) {
                        aVar8.c();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public void a(com.bytedance.android.livesdk.message.model.an anVar) {
        User user;
        FansClubMember fansClub;
        FansClubData data;
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            User user2 = anVar != null ? anVar.c : null;
            com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic….java).user().currentUser");
            if (user2 == null || a2 == null || !kotlin.jvm.internal.l.a(user2.getId(), a2.getId())) {
                return;
            }
            int i2 = (anVar == null || (user = anVar.c) == null || (fansClub = user.getFansClub()) == null || (data = fansClub.getData()) == null) ? 1 : data.level;
            a(i2 > 0 ? i2 : 1);
        }
    }

    public void b(com.bytedance.android.livesdk.message.model.an anVar) {
        d(anVar);
    }

    public void c(com.bytedance.android.livesdk.message.model.an anVar) {
        User user;
        FansClubMember fansClub;
        FansClubData data;
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            User user2 = anVar != null ? anVar.c : null;
            com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic….java).user().currentUser");
            if (user2 == null || a2 == null || !kotlin.jvm.internal.l.a(user2.getId(), a2.getId())) {
                return;
            }
            int i2 = (anVar == null || (user = anVar.c) == null || (fansClub = user.getFansClub()) == null || (data = fansClub.getData()) == null) ? 1 : data.level;
            a(Integer.valueOf(i2 > 0 ? i2 : 1));
        }
    }

    private final void d(com.bytedance.android.livesdk.message.model.an anVar) {
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            User user = anVar != null ? anVar.c : null;
            com.bytedance.android.live.base.model.user.h a2 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic….java).user().currentUser");
            if (user == null || a2 == null || !kotlin.jvm.internal.l.a(user.getId(), a2.getId())) {
                return;
            }
            FansClubMember fansClub = user.getFansClub();
            a(fansClub != null ? fansClub.getData() : null);
        }
    }

    public final void j() {
        UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.b, View.class, "com.byted.broadcast.lite"), 8);
        RelativeLayout relativeLayout = this.b;
        if (relativeLayout != null) {
            relativeLayout.setBackground((Drawable) ZeusTransformUtils.preCheckCast((Object) null, Drawable.class, "com.byted.broadcast.lite"));
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("", CharSequence.class, "com.byted.broadcast.lite"));
        }
        this.r.a(-1);
    }

    public void a_() {
        this.j.clear();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        ArrayList<Animator> arrayList = this.h;
        if (arrayList != null) {
            Iterator<Animator> it = arrayList.iterator();
            while (it.hasNext()) {
                Animator animator = (Animator) ZeusTransformUtils.preCheckCast(it.next(), Animator.class, "com.byted.broadcast.lite");
                animator.cancel();
                animator.removeAllListeners();
            }
            arrayList.clear();
        }
        j();
        this.i = (FansClubData) ZeusTransformUtils.preCheckCast((Object) null, FansClubData.class, "com.byted.broadcast.lite");
        this.l = 0;
        this.n = (View.OnClickListener) ZeusTransformUtils.preCheckCast((Object) null, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        User owner;
        Integer num;
        Boolean bool = null;
        String a2 = dVar != null ? dVar.a() : null;
        if (a2 == null) {
            return;
        }
        int hashCode = a2.hashCode();
        if (hashCode != -139085467) {
            if (hashCode == 1304515214 && a2.equals("data_user_follow_sate") && (num = (Integer) ZeusTransformUtils.preCheckCast(dVar.b(), Integer.class, "com.byted.broadcast.lite")) != null) {
                kotlin.jvm.internal.l.b(num, "it");
                this.l = num.intValue();
                return;
            }
            return;
        }
        if (a2.equals("data_query_user_follow_sate")) {
            FansClubData fansClubData = (FansClubData) ZeusTransformUtils.preCheckCast((Object) null, FansClubData.class, "com.byted.broadcast.lite");
            FansClubData fansClubData2 = (FansClubData) ZeusTransformUtils.preCheckCast(dVar.b(), FansClubData.class, "com.byted.broadcast.lite");
            if (fansClubData2 != null) {
                fansClubData = fansClubData2;
            }
            Room room = this.g;
            if (room != null && (owner = room.getOwner()) != null) {
                bool = Boolean.valueOf(owner.isFollowing());
            }
            if (bool == null) {
                bool = false;
            }
            a(fansClubData, bool.booleanValue());
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateBackground;", "", "onState", "", "active", "", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface c {
        public static final a a = a.a;

        void a(int i);

        /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateBackground$Companion;", "", "()V", "ACTIVE", "", "DEFAULT", "INACTIVE", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a {
            static final /* synthetic */ a a = new a();

            private a() {
            }
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateGuideAction;", "", "onGuide", "", "type", "", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface d {
        public static final a a = a.a;

        void a(int i);

        /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$IDelegateGuideAction$Companion;", "", "()V", "TYPE_ACTIVE_FOLLOW", "", "TYPE_JOIN_FANS", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a {
            static final /* synthetic */ a a = new a();

            private a() {
            }
        }
    }

    /* compiled from: LiveRoomUserInfoFansWidgetV2.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/widget/LiveRoomUserInfoFansWidgetV2$GuideEvent;", "", "event", "", "(I)V", "getEvent", "()I", "setEvent", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.widget.LiveRoomUserInfoFansWidgetV2$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class GuideEvent {

        /* renamed from: a, reason: from toString */
        private int event;

        public GuideEvent() {
            this(0, 1, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (ZeusTransformUtils.instanceOf(other, GuideEvent.class)) {
                return this.event == ((GuideEvent) ZeusTransformUtils.preCheckCast(other, GuideEvent.class, "com.byted.broadcast.lite")).event;
            }
            return false;
        }

        public int hashCode() {
            return this.event;
        }

        public String toString() {
            return "GuideEvent(event=" + this.event + ")";
        }

        public GuideEvent(int i) {
            this.event = i;
        }

        public /* synthetic */ GuideEvent(int i, int i2, kotlin.jvm.internal.g gVar) {
            this((i2 & 1) != 0 ? 0 : i);
        }

        /* renamed from: a, reason: from getter */
        public final int getEvent() {
            return this.event;
        }
    }
}
