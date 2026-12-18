package com.bytedance.android.livesdk.chatroom.end;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.end.c;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.EndingReplayInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.chatroom.model.RecommendedRooms;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdk.utils.UserProfileUtil;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.x;
import kotlin.u;

/* compiled from: LiveEndTitleWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0005¢\u0006\u0002\u0010\u0005J\b\u00108\u001a\u000209H\u0002J\u0012\u0010:\u001a\u0002092\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u0017\u0010;\u001a\u0002092\b\u0010<\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010=J \u0010>\u001a\u00020\u00182\u0006\u0010?\u001a\u00020\u00072\u0006\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020\u0011H\u0002J\b\u0010B\u001a\u0004\u0018\u00010\u0013J\b\u0010C\u001a\u00020\u001dH\u0016J\b\u0010D\u001a\u000209H\u0002J\u0012\u0010E\u001a\u0002092\b\u0010F\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u0010G\u001a\u0002092\u0006\u0010H\u001a\u00020IH\u0002J\b\u0010J\u001a\u000209H\u0002J\u0010\u0010K\u001a\u0002092\u0006\u0010L\u001a\u00020\u0011H\u0002J\b\u0010M\u001a\u000209H\u0002J\u0012\u0010N\u001a\u0002092\b\u0010O\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010P\u001a\u000209H\u0002J\u0012\u0010Q\u001a\u0002092\b\u0010R\u001a\u0004\u0018\u00010SH\u0016J\u0012\u0010T\u001a\u0002092\b\u0010U\u001a\u0004\u0018\u00010VH\u0016J\u001f\u0010W\u001a\u0002092\u0010\u0010X\u001a\f\u0012\u0006\b\u0001\u0012\u00020Z\u0018\u00010YH\u0016¢\u0006\u0002\u0010[J\u001f\u0010\\u001a\u0002092\u0010\u0010X\u001a\f\u0012\u0006\b\u0001\u0012\u00020Z\u0018\u00010YH\u0016¢\u0006\u0002\u0010[J\b\u0010]\u001a\u000209H\u0016J\b\u0010^\u001a\u000209H\u0016J\b\u0010_\u001a\u000209H\u0016J\b\u0010`\u001a\u000209H\u0002J\b\u0010a\u001a\u000209H\u0002J\u0010\u0010b\u001a\u0002092\b\u0010\u001a\u001a\u0004\u0018\u00010\nJ\b\u0010c\u001a\u000209H\u0002J\u0017\u0010d\u001a\u0002092\b\u0010e\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010=R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010(\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010)\u001a\u00020*X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082.¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/end/LiveEndTitleWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdk/chatroom/end/LiveEndFollowHelper$FollowCallBack;", "Lcom/bytedance/android/livesdkapi/base/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "COUNT_DOWN_DELAY", "", "MAX_TIME", "TAG", "", "TRANSLATE_DURATION", "TRANSLATE_Y", "", "anchorPredictionTv", "Landroid/widget/TextView;", "backToMainPage", "", "closeView", "Landroid/view/View;", "currentCountDown", "currentVisible", "Ljava/lang/Boolean;", "disposable", "Lio/reactivex/disposables/Disposable;", "divideView", "enterFrom", "followView", "isContributionShow", "", "isMicRoom", "()Z", "setMicRoom", "(Z)V", "isRankIndexShow", "liveEndInfo", "Lcom/bytedance/android/livesdk/chatroom/model/LiveEndInfo;", "liveEndTitle", "liveEndUserCount", "mIsAnchor", "mIsShowReplayButton", "mLiveEndFollowHelper", "Lcom/bytedance/android/livesdk/chatroom/end/LiveEndFollowHelper;", "reserveButton", "reserveContent", "seeReplayButton", "selfRankContainer", "selfRankTv", "selfTotalScopeTv", "subscriptions", "Lio/reactivex/disposables/CompositeDisposable;", "userAvatarIv", "Lcom/bytedance/android/live/core/widget/HSImageView;", "userCenter", "Lcom/bytedance/android/livesdk/user/IUserCenter;", "userNameTv", "backToMain", "", "bindLiveEndInfo", "continueCountDown", "isScroll", "(Ljava/lang/Boolean;)V", "createCountDownObservable", "countDownTime", "delayTime", "isCountinue", "getBackView", "getLayoutId", "goToProfile", "logExit", "exitType", "logJumpToProfile", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "logReservationClick", "logReservationShow", "isReserved", "logRoomFinish", "onChanged", "t", "onFollowClick", "onFollowFailed", "throwable", "", "onFollowSuccess", "pair", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onStart", "onStop", "onUnload", "resetTitleView", "seeReplay", "setData", "startAnimation", "visibleChange", "isVisible", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveEndTitleWidget extends LiveRecyclableWidget implements c.a, Observer<com.bytedance.ies.sdk.widgets.d> {
    private Disposable A;
    private com.bytedance.android.livesdk.user.f B;
    private CompositeDisposable C;
    private long D;
    private Boolean E;
    private boolean F;
    private boolean G;
    private final String a = "LiveEndTitleWidget";
    private final float b = 26.0f;
    private final long c = 200;
    private final long d = 3000;
    private long e;
    private TextView f;
    private TextView g;
    private View h;
    private Boolean i;
    private Boolean j;
    private HSImageView k;
    private TextView l;
    private TextView m;
    private TextView n;
    private TextView o;
    private View p;
    private View q;
    private View r;
    private TextView s;
    private TextView t;
    private TextView u;
    private LiveEndInfo v;
    private com.bytedance.android.livesdk.chatroom.end.c w;
    private String x;
    private int y;
    private int z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "followPair", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<FollowPair> {
        final /* synthetic */ Room b;
        final /* synthetic */ User c;

        a(Room room, User user) {
            this.b = room;
            this.c = user;
        }

        public /* synthetic */ void accept(Object obj) {
            a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
        
            if (r12.isFollowing() == true) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
        
            r2 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x003b, code lost:
        
            if (r12.getFollowStatus() == 0) goto L24;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void a(com.bytedance.android.livesdkapi.depend.model.follow.FollowPair r12) {
            /*
                Method dump skipped, instructions count: 311
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget.a.a(com.bytedance.android.livesdkapi.depend.model.follow.FollowPair):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T> implements Consumer<Long> {
        final /* synthetic */ boolean b;
        final /* synthetic */ long c;

        b(boolean z, long j) {
            this.b = z;
            this.c = j;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            if (LiveEndTitleWidget.this.isViewValid) {
                if (l != null && l.longValue() == 0 && !this.b) {
                    LiveEndTitleWidget.this.e();
                }
                long j = this.c;
                kotlin.jvm.internal.l.b(l, "it");
                if ((j - l.longValue()) - 1 == -1 && !LiveEndTitleWidget.this.G) {
                    com.bytedance.ies.sdk.widgets.a aVar = LiveEndTitleWidget.this.dataCenter;
                    if (aVar != null) {
                        aVar.a("cmd_live_end_switch_to_next_room", true);
                        return;
                    }
                    return;
                }
                View view = LiveEndTitleWidget.this.contentView;
                kotlin.jvm.internal.l.b(view, "contentView");
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_count_down, "id", "live_end_count_down")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView, "contentView.live_end_count_down");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_end_count_down, "string", "ttlive_live_end_count_down"), new Object[]{Long.valueOf((this.c - l.longValue()) - 1)}), CharSequence.class, "com.byted.broadcast.lite"));
                LiveEndTitleWidget.this.D = this.c - l.longValue();
            }
        }
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<y> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite"));
        }

        public final void a(y yVar) {
            kotlin.jvm.internal.l.b(yVar, "it");
            if (yVar.b() == 41) {
                LiveEndTitleWidget.this.b("gesture");
            }
        }
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lkotlin/ParameterName;", "name", "t", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class h extends kotlin.jvm.internal.j implements Function1<com.bytedance.ies.sdk.widgets.d, ab> {
        h(LiveEndTitleWidget liveEndTitleWidget) {
            super(1, liveEndTitleWidget);
        }

        public final String getName() {
            return "onChanged";
        }

        public final kotlin.c.d getOwner() {
            return x.b(LiveEndTitleWidget.class);
        }

        public final String getSignature() {
            return "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            ((LiveEndTitleWidget) ZeusTransformUtils.preCheckCast(this.receiver, LiveEndTitleWidget.class, "com.byted.broadcast.lite")).a(dVar);
        }
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lkotlin/ParameterName;", "name", "t", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class i extends kotlin.jvm.internal.j implements Function1<com.bytedance.ies.sdk.widgets.d, ab> {
        i(LiveEndTitleWidget liveEndTitleWidget) {
            super(1, liveEndTitleWidget);
        }

        public final String getName() {
            return "onChanged";
        }

        public final kotlin.c.d getOwner() {
            return x.b(LiveEndTitleWidget.class);
        }

        public final String getSignature() {
            return "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            ((LiveEndTitleWidget) ZeusTransformUtils.preCheckCast(this.receiver, LiveEndTitleWidget.class, "com.byted.broadcast.lite")).a(dVar);
        }
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lkotlin/ParameterName;", "name", "t", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class j extends kotlin.jvm.internal.j implements Function1<com.bytedance.ies.sdk.widgets.d, ab> {
        j(LiveEndTitleWidget liveEndTitleWidget) {
            super(1, liveEndTitleWidget);
        }

        public final String getName() {
            return "onChanged";
        }

        public final kotlin.c.d getOwner() {
            return x.b(LiveEndTitleWidget.class);
        }

        public final String getSignature() {
            return "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            ((LiveEndTitleWidget) ZeusTransformUtils.preCheckCast(this.receiver, LiveEndTitleWidget.class, "com.byted.broadcast.lite")).a(dVar);
        }
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lkotlin/ParameterName;", "name", "t", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class k extends kotlin.jvm.internal.j implements Function1<com.bytedance.ies.sdk.widgets.d, ab> {
        k(LiveEndTitleWidget liveEndTitleWidget) {
            super(1, liveEndTitleWidget);
        }

        public final String getName() {
            return "onChanged";
        }

        public final kotlin.c.d getOwner() {
            return x.b(LiveEndTitleWidget.class);
        }

        public final String getSignature() {
            return "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            ((LiveEndTitleWidget) ZeusTransformUtils.preCheckCast(this.receiver, LiveEndTitleWidget.class, "com.byted.broadcast.lite")).a(dVar);
        }
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/ies/sdk/widgets/KVData;", "Lkotlin/ParameterName;", "name", "t", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class m extends kotlin.jvm.internal.j implements Function1<com.bytedance.ies.sdk.widgets.d, ab> {
        m(LiveEndTitleWidget liveEndTitleWidget) {
            super(1, liveEndTitleWidget);
        }

        public final String getName() {
            return "onChanged";
        }

        public final kotlin.c.d getOwner() {
            return x.b(LiveEndTitleWidget.class);
        }

        public final String getSignature() {
            return "onChanged(Lcom/bytedance/ies/sdk/widgets/KVData;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            ((LiveEndTitleWidget) ZeusTransformUtils.preCheckCast(this.receiver, LiveEndTitleWidget.class, "com.byted.broadcast.lite")).a(dVar);
        }
    }

    public LiveEndTitleWidget() {
        SettingKey<Long> settingKey = LiveConfigSettingKeys.LIVE_END_PAGE_COUNT_DOWN;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_END_PAGE_COUNT_DOWN");
        this.e = ((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, "com.byted.broadcast.lite")).longValue() + 1;
        this.i = false;
        this.j = false;
        this.C = new CompositeDisposable();
        this.E = true;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public final void a(boolean z) {
        this.F = z;
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (!this.isViewValid || dVar == null) {
            return;
        }
        String a2 = dVar.a();
        switch (a2.hashCode()) {
            case -2023009157:
                if (a2.equals("data_is_refresh")) {
                    a((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            case -1566261328:
                if (a2.equals("data_live_end_info")) {
                    a((LiveEndInfo) ZeusTransformUtils.preCheckCast(dVar.a((Object) null), LiveEndInfo.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            case 238973229:
                if (a2.equals("data_is_scroll")) {
                    a((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            case 1729548053:
                if (a2.equals("cmd_live_end_fragment_visible")) {
                    Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(false), Boolean.class, "com.byted.broadcast.lite");
                    this.E = bool;
                    b(bool);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void a(Boolean bool) {
        Disposable disposable;
        Disposable disposable2;
        if (kotlin.jvm.internal.l.a(bool, true)) {
            View view = this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_count_down, "id", "live_end_count_down")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "contentView.live_end_count_down");
            if (textView.getVisibility() != 0 || (disposable = this.A) == null) {
                return;
            }
            if (disposable == null) {
                kotlin.jvm.internal.l.a();
            }
            if (disposable.isDisposed() || (disposable2 = this.A) == null) {
                return;
            }
            disposable2.dispose();
            return;
        }
        Disposable disposable3 = this.A;
        if (disposable3 != null && disposable3.isDisposed() && kotlin.jvm.internal.l.a(this.E, true)) {
            this.A = a(this.D, 0L, true);
        }
    }

    public void onStart() {
        super.onStart();
        this.E = true;
        b((Boolean) true);
    }

    public void onStop() {
        super.onStop();
        this.E = false;
        b((Boolean) false);
    }

    private final void b(Boolean bool) {
        Disposable disposable;
        Map a2;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        EndingPageAnchorInfo anchorInfo2;
        Room room2;
        EndingReplayInfo endingReplayInfo;
        if (kotlin.jvm.internal.l.a(bool, false)) {
            Disposable disposable2 = this.A;
            if (disposable2 != null) {
                if (disposable2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (!disposable2.isDisposed()) {
                    Disposable disposable3 = this.A;
                    if (disposable3 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    disposable3.dispose();
                }
            }
            c();
        } else if (kotlin.jvm.internal.l.a(bool, true) && (disposable = this.A) != null) {
            if (disposable == null) {
                kotlin.jvm.internal.l.a();
            }
            if (disposable.isDisposed()) {
                this.A = a(this.e, this.d, false);
            }
        }
        LiveEndInfo liveEndInfo = this.v;
        Object obj = null;
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((liveEndInfo == null || (endingReplayInfo = liveEndInfo.getEndingReplayInfo()) == null) ? null : endingReplayInfo.getReplaySchema(), CharSequence.class, "com.byted.broadcast.lite")) && kotlin.jvm.internal.l.a(bool, true) && kotlin.jvm.internal.l.a(this.j, true)) {
            com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(s.class);
            if (a3 == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.log.filter.PageSourceFilter");
            }
            t tVar = (t) ZeusTransformUtils.preCheckCast(a3, t.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.log.filter.i a4 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("enter_from_merge", "live_end");
            map.put("enter_method", "live_end");
            LiveEndInfo liveEndInfo2 = this.v;
            map.put("anchor_id", (liveEndInfo2 == null || (anchorInfo2 = liveEndInfo2.getAnchorInfo()) == null || (room2 = anchorInfo2.getRoom()) == null) ? null : room2.getOwnerUserId());
            LiveEndInfo liveEndInfo3 = this.v;
            map.put(DefaultLivePlayerActivity.ROOM_ID, (liveEndInfo3 == null || (anchorInfo = liveEndInfo3.getAnchorInfo()) == null || (room = anchorInfo.getRoom()) == null) ? null : String.valueOf(room.getId()));
            map.put("action_type", tVar.a().get("action_type"));
            if (a4 != null && (a2 = a4.a()) != null) {
                obj = a2.get("request_id");
            }
            if (obj == null) {
                throw new u("null cannot be cast to non-null type kotlin.String");
            }
            map.put("request_id", (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_media_live_replay_button_show", map, new Object[]{s.class, com.bytedance.android.livesdk.u.c.c.class, Room.class});
        }
    }

    private final void c() {
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_count_down, "id", "live_end_count_down")), TextView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(textView, "contentView.live_end_count_down");
        if (textView.getVisibility() == 0) {
            View view2 = this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_count_down, "id", "live_end_count_down")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView2, "contentView.live_end_count_down");
            textView2.setVisibility(8);
            View view3 = this.contentView;
            kotlin.jvm.internal.l.b(view3, "contentView");
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_count_down, "id", "live_end_count_down")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView3, "contentView.live_end_count_down");
            textView3.setTranslationY(0.0f);
            View view4 = this.contentView;
            kotlin.jvm.internal.l.b(view4, "contentView");
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_title, "id", "live_end_title")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView4, "contentView.live_end_title");
            textView4.setVisibility(0);
            View view5 = this.contentView;
            kotlin.jvm.internal.l.b(view5, "contentView");
            TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_title, "id", "live_end_title")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView5, "contentView.live_end_title");
            textView5.setAlpha(1.0f);
            View view6 = this.contentView;
            kotlin.jvm.internal.l.b(view6, "contentView");
            TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_title, "id", "live_end_title")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView6, "contentView.live_end_title");
            textView6.setTranslationY(0.0f);
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_layout_live_end_title, "layout", "ttlive_layout_live_end_title");
    }

    public void a(Object[] objArr) {
        this.f = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_title, "id", "live_end_title")), TextView.class, "com.byted.broadcast.lite");
        this.g = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_user_count, "id", "live_end_user_count")), TextView.class, "com.byted.broadcast.lite");
        this.h = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_close, "id", "live_end_close"));
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.user_avatar, "id", "user_avatar"));
        kotlin.jvm.internal.l.b(findViewById, "findViewById(R.id.user_avatar)");
        this.k = (HSImageView) ZeusTransformUtils.preCheckCast(findViewById, HSImageView.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name"));
        kotlin.jvm.internal.l.b(findViewById2, "findViewById(R.id.user_name)");
        this.l = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.anchor_prediction, "id", "anchor_prediction"));
        kotlin.jvm.internal.l.b(findViewById3, "findViewById(R.id.anchor_prediction)");
        this.m = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.self_total_scope, "id", "self_total_scope"));
        kotlin.jvm.internal.l.b(findViewById4, "findViewById(R.id.self_total_scope)");
        this.n = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
        View findViewById5 = findViewById(ZeusTransformUtils.mapRes(R.id.self_rank, "id", "self_rank"));
        kotlin.jvm.internal.l.b(findViewById5, "findViewById(R.id.self_rank)");
        this.o = (TextView) ZeusTransformUtils.preCheckCast(findViewById5, TextView.class, "com.byted.broadcast.lite");
        View findViewById6 = findViewById(ZeusTransformUtils.mapRes(R.id.divider, "id", "divider"));
        kotlin.jvm.internal.l.b(findViewById6, "findViewById(R.id.divider)");
        this.p = findViewById6;
        View findViewById7 = findViewById(ZeusTransformUtils.mapRes(R.id.self_rank_info_container, "id", "self_rank_info_container"));
        kotlin.jvm.internal.l.b(findViewById7, "findViewById(R.id.self_rank_info_container)");
        this.q = findViewById7;
        View findViewById8 = findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow"));
        kotlin.jvm.internal.l.b(findViewById8, "findViewById(R.id.follow)");
        this.r = findViewById8;
        View findViewById9 = findViewById(ZeusTransformUtils.mapRes(R.id.reserve_content, "id", "reserve_content"));
        kotlin.jvm.internal.l.b(findViewById9, "findViewById(R.id.reserve_content)");
        this.s = (TextView) ZeusTransformUtils.preCheckCast(findViewById9, TextView.class, "com.byted.broadcast.lite");
        View findViewById10 = findViewById(ZeusTransformUtils.mapRes(R.id.reserve_button, "id", "reserve_button"));
        kotlin.jvm.internal.l.b(findViewById10, "findViewById(R.id.reserve_button)");
        this.t = (TextView) ZeusTransformUtils.preCheckCast(findViewById10, TextView.class, "com.byted.broadcast.lite");
        View findViewById11 = findViewById(ZeusTransformUtils.mapRes(R.id.see_replay, "id", "see_replay"));
        kotlin.jvm.internal.l.b(findViewById11, "findViewById(R.id.see_replay)");
        this.u = (TextView) ZeusTransformUtils.preCheckCast(findViewById11, TextView.class, "com.byted.broadcast.lite");
        this.G = false;
    }

    public final void a(String str) {
        this.x = str;
    }

    private final void a(LiveEndInfo liveEndInfo) {
        long j2;
        long j3;
        long j4;
        Long rankIndex;
        Long totalScore;
        String ownerUserId;
        User owner;
        Room room;
        Room room2;
        RoomStats stats;
        String str;
        Map a2;
        Room room3;
        Room room4;
        Integer num;
        if (!isViewValid() || liveEndInfo == null) {
            return;
        }
        RecommendedRooms recommendedRooms = liveEndInfo.getRecommendedRooms();
        if ((recommendedRooms != null ? recommendedRooms.a() : null) != null && (!((Collection) ZeusTransformUtils.preCheckCast(liveEndInfo.getRecommendedRooms().a(), Collection.class, "com.byted.broadcast.lite")).isEmpty())) {
            SettingKey<Map<String, Integer>> settingKey = LiveConfigSettingKeys.END_PAGE_COUNTDOWN_CONFIGS;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.END_PAGE_COUNTDOWN_CONFIGS");
            Map map = (Map) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.chatroom.e a3 = com.bytedance.android.livesdk.chatroom.e.a();
            kotlin.jvm.internal.l.b(a3, "LiveOntologyInfoManager.getInstance()");
            String d2 = a3.d();
            if (map != null && (!map.isEmpty()) && map.containsKey(d2) && (num = (Integer) ZeusTransformUtils.preCheckCast(map.get(d2), Integer.class, "com.byted.broadcast.lite")) != null && num.intValue() > 0) {
                this.e = num.intValue() + 1;
            }
            this.A = a(this.e, this.d, false);
        }
        EndingReplayInfo endingReplayInfo = liveEndInfo.getEndingReplayInfo();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(endingReplayInfo != null ? endingReplayInfo.getReplaySchema() : null, CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView textView = this.u;
            if (textView == null) {
                kotlin.jvm.internal.l.c("seeReplayButton");
            }
            textView.setVisibility(0);
            com.bytedance.android.livesdk.log.filter.i a4 = com.bytedance.android.livesdk.log.h.a().a(s.class);
            if (a4 == null) {
                throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.log.filter.PageSourceFilter");
            }
            t tVar = (t) ZeusTransformUtils.preCheckCast(a4, t.class, "com.byted.broadcast.lite");
            com.bytedance.android.livesdk.log.filter.i a5 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map2.put("enter_from_merge", "live_end");
            map2.put("enter_method", "live_end");
            EndingPageAnchorInfo anchorInfo = liveEndInfo.getAnchorInfo();
            map2.put("anchor_id", (anchorInfo == null || (room4 = anchorInfo.getRoom()) == null) ? null : room4.getOwnerUserId());
            EndingPageAnchorInfo anchorInfo2 = liveEndInfo.getAnchorInfo();
            map2.put(DefaultLivePlayerActivity.ROOM_ID, (anchorInfo2 == null || (room3 = anchorInfo2.getRoom()) == null) ? null : String.valueOf(room3.getId()));
            map2.put("action_type", tVar.a().get("action_type"));
            Object obj = (a5 == null || (a2 = a5.a()) == null) ? null : a2.get("request_id");
            if (obj == null) {
                throw new u("null cannot be cast to non-null type kotlin.String");
            }
            map2.put("request_id", (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            com.bytedance.android.livesdk.log.h.a().a("livesdk_media_live_replay_button_show", map2, new Object[]{s.class, com.bytedance.android.livesdk.u.c.c.class, Room.class});
            this.j = true;
        } else {
            TextView textView2 = this.u;
            if (textView2 == null) {
                kotlin.jvm.internal.l.c("seeReplayButton");
            }
            textView2.setVisibility(8);
        }
        this.v = liveEndInfo;
        EndingPageAnchorInfo anchorInfo3 = liveEndInfo.getAnchorInfo();
        if (anchorInfo3 != null && (room2 = anchorInfo3.getRoom()) != null && (stats = room2.getStats()) != null && (str = stats.totalUserStr) != null) {
            TextView textView3 = this.g;
            if (textView3 != null) {
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_end_user_count, "string", "ttlive_live_end_user_count"), new Object[]{str}), CharSequence.class, "com.byted.broadcast.lite"));
            }
            ab abVar = ab.a;
        }
        EndingPageAnchorInfo anchorInfo4 = liveEndInfo.getAnchorInfo();
        if (anchorInfo4 != null && (room = anchorInfo4.getRoom()) != null) {
            User owner2 = this.F ? room.officialChannelInfo.channelUser : room.getOwner();
            if (owner2 == null) {
                return;
            }
            ImageModel avatarThumbByRoomAuth = owner2.getAvatarThumbByRoomAuth(room.getRoomAuthStatus());
            if (avatarThumbByRoomAuth != null) {
                HSImageView hSImageView = this.k;
                if (hSImageView == null) {
                    kotlin.jvm.internal.l.c("userAvatarIv");
                }
                ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(hSImageView, ImageView.class, "com.byted.broadcast.lite");
                HSImageView hSImageView2 = this.k;
                if (hSImageView2 == null) {
                    kotlin.jvm.internal.l.c("userAvatarIv");
                }
                int width = hSImageView2.getWidth();
                HSImageView hSImageView3 = this.k;
                if (hSImageView3 == null) {
                    kotlin.jvm.internal.l.c("userAvatarIv");
                }
                com.bytedance.android.livesdk.chatroom.utils.l.b(imageView, avatarThumbByRoomAuth, width, hSImageView3.getHeight(), ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
            }
            if (owner2.isFollowingByRoomAuth(room.getRoomAuthStatus())) {
                View view = this.contentView;
                kotlin.jvm.internal.l.b(view, "contentView");
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), LottieAnimationView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(lottieAnimationView, "contentView.follow");
                lottieAnimationView.setVisibility(8);
                View view2 = this.contentView;
                kotlin.jvm.internal.l.b(view2, "contentView");
                ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.follow_icon, "id", "follow_icon")), ImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(imageView2, "contentView.follow_icon");
                imageView2.setVisibility(8);
            } else {
                View view3 = this.contentView;
                kotlin.jvm.internal.l.b(view3, "contentView");
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), LottieAnimationView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(lottieAnimationView2, "contentView.follow");
                lottieAnimationView2.setVisibility(0);
                View view4 = this.contentView;
                kotlin.jvm.internal.l.b(view4, "contentView");
                ImageView imageView3 = (ImageView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.follow_icon, "id", "follow_icon")), ImageView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(imageView3, "contentView.follow_icon");
                imageView3.setVisibility(0);
            }
            TextView textView4 = this.l;
            if (textView4 == null) {
                kotlin.jvm.internal.l.c("userNameTv");
            }
            UIUtils.setText(textView4, (CharSequence) ZeusTransformUtils.preCheckCast(owner2.getNickNameByRoomAuth(room.getRoomAuthStatus()), CharSequence.class, "com.byted.broadcast.lite"));
            if (!this.F) {
                TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room.anchorScheduledTimeText, CharSequence.class, "com.byted.broadcast.lite"));
                TextView textView5 = this.m;
                if (textView5 == null) {
                    kotlin.jvm.internal.l.c("anchorPredictionTv");
                }
                textView5.setVisibility(8);
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(room.contentTag, CharSequence.class, "com.byted.broadcast.lite"))) {
                    View view5 = this.contentView;
                    kotlin.jvm.internal.l.b(view5, "contentView");
                    UIUtils.setViewVisibility((TextView) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.room_tag, "id", "room_tag")), TextView.class, "com.byted.broadcast.lite"), 0);
                    View view6 = this.contentView;
                    kotlin.jvm.internal.l.b(view6, "contentView");
                    UIUtils.setText((TextView) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.room_tag, "id", "room_tag")), TextView.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(room.contentTag, CharSequence.class, "com.byted.broadcast.lite"));
                } else {
                    View view7 = this.contentView;
                    kotlin.jvm.internal.l.b(view7, "contentView");
                    UIUtils.setViewVisibility((TextView) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.room_tag, "id", "room_tag")), TextView.class, "com.byted.broadcast.lite"), 8);
                }
            }
            ab abVar2 = ab.a;
        }
        if (this.F) {
            TextView textView6 = this.n;
            if (textView6 == null) {
                kotlin.jvm.internal.l.c("selfTotalScopeTv");
            }
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(textView6, View.class, "com.byted.broadcast.lite"), 8);
            TextView textView7 = this.o;
            if (textView7 == null) {
                kotlin.jvm.internal.l.c("selfRankTv");
            }
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(textView7, View.class, "com.byted.broadcast.lite"), 8);
            View view8 = this.p;
            if (view8 == null) {
                kotlin.jvm.internal.l.c("divideView");
            }
            UIUtils.setViewVisibility(view8, 8);
        } else {
            EndingPageAnchorInfo anchorInfo5 = liveEndInfo.getAnchorInfo();
            if (anchorInfo5 == null || (totalScore = anchorInfo5.getTotalScore()) == null) {
                j2 = 0;
            } else {
                j2 = ((Number) ZeusTransformUtils.preCheckCast(totalScore, Number.class, "com.byted.broadcast.lite")).longValue();
                if (j2 > 0) {
                    TextView textView8 = this.n;
                    if (textView8 == null) {
                        kotlin.jvm.internal.l.c("selfTotalScopeTv");
                    }
                    UIUtils.setText(textView8, (CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_end_self_total_scope, "string", "ttlive_live_end_self_total_scope"), new Object[]{com.bytedance.android.live.core.utils.j.j(j2)}), CharSequence.class, "com.byted.broadcast.lite"));
                    this.y = 1;
                } else {
                    j2 = 0;
                }
                ab abVar3 = ab.a;
            }
            EndingPageAnchorInfo anchorInfo6 = liveEndInfo.getAnchorInfo();
            if (anchorInfo6 == null || (rankIndex = anchorInfo6.getRankIndex()) == null) {
                j3 = 0;
                j4 = 0;
            } else {
                j4 = ((Number) ZeusTransformUtils.preCheckCast(rankIndex, Number.class, "com.byted.broadcast.lite")).longValue();
                long j5 = 3;
                if (1 <= j4 && j5 >= j4) {
                    TextView textView9 = this.o;
                    if (textView9 == null) {
                        kotlin.jvm.internal.l.c("selfRankTv");
                    }
                    UIUtils.setText(textView9, (CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_end_self_rank, "string", "ttlive_live_end_self_rank"), new Object[]{Long.valueOf(j4)}), CharSequence.class, "com.byted.broadcast.lite"));
                    this.z = 1;
                } else {
                    TextView textView10 = this.o;
                    if (textView10 == null) {
                        kotlin.jvm.internal.l.c("selfRankTv");
                    }
                    textView10.setVisibility(8);
                    View view9 = this.p;
                    if (view9 == null) {
                        kotlin.jvm.internal.l.c("divideView");
                    }
                    view9.setVisibility(8);
                    j4 = 0;
                }
                ab abVar4 = ab.a;
                j3 = 0;
            }
            if (j2 == j3 && j4 == j3) {
                View view10 = this.q;
                if (view10 == null) {
                    kotlin.jvm.internal.l.c("selfRankContainer");
                }
                view10.setVisibility(8);
            } else {
                View view11 = this.q;
                if (view11 == null) {
                    kotlin.jvm.internal.l.c("selfRankContainer");
                }
                view11.setVisibility(0);
            }
        }
        d();
        this.C.clear();
        if (this.B != null) {
            EndingPageAnchorInfo anchorInfo7 = liveEndInfo.getAnchorInfo();
            if ((anchorInfo7 != null ? anchorInfo7.getRoom() : null) != null) {
                Room room5 = liveEndInfo.getAnchorInfo().getRoom();
                if (this.F) {
                    User user = liveEndInfo.getAnchorInfo().getRoom().officialChannelInfo.channelUser;
                    kotlin.jvm.internal.l.b(user, "liveEndInfo.anchorInfo.r…alChannelInfo.channelUser");
                    ownerUserId = user.getId();
                } else {
                    ownerUserId = liveEndInfo.getAnchorInfo().getRoom().getOwnerUserId();
                }
                if (this.F) {
                    owner = room5.officialChannelInfo.channelUser;
                } else {
                    owner = room5.getOwner();
                }
                CompositeDisposable compositeDisposable = this.C;
                com.bytedance.android.livesdk.user.f fVar = this.B;
                if (fVar == null) {
                    kotlin.jvm.internal.l.a();
                }
                compositeDisposable.add(fVar.c(ownerUserId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(room5, owner), Consumer.class, "com.byted.broadcast.lite"), com.bytedance.android.live.core.rxutils.j.b()));
            }
        }
    }

    private final void d() {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_contribution_show", String.valueOf(this.y));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_ranklist_show", String.valueOf(this.z));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_finish_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_interact").a("live_detail"), Room.class});
    }

    public void b(Object[] objArr) {
        com.bytedance.android.live.core.utils.DataCenterCommonFields a2;
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        this.i = (aVar == null || (a2 = com.bytedance.android.live.core.utils.l.a(aVar)) == null) ? null : Boolean.valueOf(a2.c());
        if (TTLiveSDKContext.getHostService() != null) {
            this.B = TTLiveSDKContext.getHostService().g();
        }
        View view = this.h;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        LiveAccessibilityHelper.a(this.h, an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_broadcast_close, "string", "ttlive_live_broadcast_close")));
        View view2 = this.contentView;
        kotlin.jvm.internal.l.b(view2, "contentView");
        ((ImageView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.follow_icon, "id", "follow_icon")), ImageView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        HSImageView hSImageView = this.k;
        if (hSImageView == null) {
            kotlin.jvm.internal.l.c("userAvatarIv");
        }
        hSImageView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        TextView textView = this.u;
        if (textView == null) {
            kotlin.jvm.internal.l.c("seeReplayButton");
        }
        textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.a aVar2 = this.dataCenter;
        if (aVar2 != null) {
            aVar2.a("data_is_refresh", (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.end.f((Function1) ZeusTransformUtils.preCheckCast(new h((LiveEndTitleWidget) ZeusTransformUtils.preCheckCast(this, LiveEndTitleWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar3 = this.dataCenter;
        if (aVar3 != null) {
            aVar3.a("data_is_scroll", (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.end.f((Function1) ZeusTransformUtils.preCheckCast(new i((LiveEndTitleWidget) ZeusTransformUtils.preCheckCast(this, LiveEndTitleWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar4 = this.dataCenter;
        if (aVar4 != null) {
            aVar4.a("cmd_live_end_fragment_visible", (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.end.f((Function1) ZeusTransformUtils.preCheckCast(new j((LiveEndTitleWidget) ZeusTransformUtils.preCheckCast(this, LiveEndTitleWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.ies.sdk.widgets.a aVar5 = this.dataCenter;
        if (aVar5 != null) {
            aVar5.b("data_live_end_info", (androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.end.f((Function1) ZeusTransformUtils.preCheckCast(new k((LiveEndTitleWidget) ZeusTransformUtils.preCheckCast(this, LiveEndTitleWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        this.w = new com.bytedance.android.livesdk.chatroom.end.c();
        View view3 = this.contentView;
        kotlin.jvm.internal.l.b(view3, "contentView");
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), LottieAnimationView.class, "com.byted.broadcast.lite")).setAnimation("ttlive_live_end_follow.json");
        View view4 = this.contentView;
        kotlin.jvm.internal.l.b(view4, "contentView");
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), LottieAnimationView.class, "com.byted.broadcast.lite")).addAnimatorListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new l(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(y.class).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveEndTitleWidget.this.l();
        }
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveEndTitleWidget.this.f();
        }
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveEndTitleWidget.this.j();
        }
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveEndTitleWidget.this.k();
        }
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/chatroom/end/LiveEndTitleWidget$onLoad$9", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
        }

        l() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            if (LiveEndTitleWidget.this.isViewValid) {
                View view = LiveEndTitleWidget.this.contentView;
                kotlin.jvm.internal.l.b(view, "contentView");
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), LottieAnimationView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(lottieAnimationView, "contentView.follow");
                if (lottieAnimationView.getVisibility() == 0) {
                    View view2 = LiveEndTitleWidget.this.contentView;
                    kotlin.jvm.internal.l.b(view2, "contentView");
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), LottieAnimationView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(lottieAnimationView2, "contentView.follow");
                    lottieAnimationView2.setVisibility(8);
                    View view3 = LiveEndTitleWidget.this.contentView;
                    kotlin.jvm.internal.l.b(view3, "contentView");
                    ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.follow_icon, "id", "follow_icon")), ImageView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(imageView, "contentView.follow_icon");
                    imageView.setVisibility(8);
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            if (LiveEndTitleWidget.this.isViewValid) {
                View view = LiveEndTitleWidget.this.contentView;
                kotlin.jvm.internal.l.b(view, "contentView");
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), LottieAnimationView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(lottieAnimationView, "contentView.follow");
                if (lottieAnimationView.getVisibility() == 0) {
                    View view2 = LiveEndTitleWidget.this.contentView;
                    kotlin.jvm.internal.l.b(view2, "contentView");
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), LottieAnimationView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(lottieAnimationView2, "contentView.follow");
                    lottieAnimationView2.setVisibility(8);
                    View view3 = LiveEndTitleWidget.this.contentView;
                    kotlin.jvm.internal.l.b(view3, "contentView");
                    ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.follow_icon, "id", "follow_icon")), ImageView.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(imageView, "contentView.follow_icon");
                    imageView.setVisibility(8);
                }
            }
        }
    }

    private final Disposable a(long j2, long j3, boolean z) {
        Disposable a2 = ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.b.a(j3, 1000L, TimeUnit.MILLISECONDS).take(1 + j2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new b(z, j2), Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(a2, "ObservableWapper.interva…me - it\n                }");
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        if (this.isViewValid) {
            View view = this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_count_down, "id", "live_end_count_down")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "contentView.live_end_count_down");
            textView.setVisibility(0);
            View view2 = this.contentView;
            ((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_title, "id", "live_end_title")), TextView.class, "com.byted.broadcast.lite")).animate().translationY(-UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.b)).alpha(0.0f).setDuration(this.c).setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.widget.e(), TimeInterpolator.class, "com.byted.broadcast.lite")).setListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new n(view2, this), Animator.AnimatorListener.class, "com.byted.broadcast.lite")).start();
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_count_down, "id", "live_end_count_down")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView2, "live_end_count_down");
            textView2.setAlpha(0.0f);
            ((TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_count_down, "id", "live_end_count_down")), TextView.class, "com.byted.broadcast.lite")).animate().translationY(-UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.b)).alpha(1.0f).setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.widget.e(), TimeInterpolator.class, "com.byted.broadcast.lite")).setDuration(this.c).start();
        }
    }

    /* compiled from: LiveEndTitleWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/end/LiveEndTitleWidget$startAnimation$1$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class n extends AnimatorListenerAdapter {
        final /* synthetic */ View a;
        final /* synthetic */ LiveEndTitleWidget b;

        n(View view, LiveEndTitleWidget liveEndTitleWidget) {
            this.a = view;
            this.b = liveEndTitleWidget;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.a.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_title, "id", "live_end_title")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "live_end_title");
            textView.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            View view = this.b.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_title, "id", "live_end_title")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "contentView.live_end_title");
            textView.setVisibility(0);
            View view2 = this.b.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_count_down, "id", "live_end_count_down")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView2, "contentView.live_end_count_down");
            textView2.setVisibility(8);
            View view3 = this.b.contentView;
            kotlin.jvm.internal.l.b(view3, "contentView");
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.live_end_title, "id", "live_end_title")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView3, "contentView.live_end_title");
            textView3.setAlpha(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        EndingPageAnchorInfo anchorInfo;
        Room room;
        User owner;
        com.bytedance.android.livesdk.user.f g2 = TTLiveSDKContext.getHostService().g();
        kotlin.jvm.internal.l.b(g2, "TTLiveSDKContext.getHostService().user()");
        if (!g2.d()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("action_type", "follow");
            bundle.putString("source", "live");
            bundle.putString("v1_source", "follow");
            TTLiveSDKContext.getHostService().g().a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), LoginParams.a().setMsg(com.bytedance.android.live.core.setting.c.a()).setImageUrl(com.bytedance.android.live.core.setting.c.b()).setFromType(-1).setEnterFrom("live_detail").setActionType("follow").setSource("live").build()).subscribe((io.reactivex.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.user.g(), io.reactivex.Observer.class, "com.byted.broadcast.lite"));
            return;
        }
        LiveEndInfo liveEndInfo = this.v;
        if (liveEndInfo == null || (anchorInfo = liveEndInfo.getAnchorInfo()) == null || (room = anchorInfo.getRoom()) == null) {
            return;
        }
        if (this.F) {
            owner = room.officialChannelInfo.channelUser;
        } else {
            owner = room.getOwner();
        }
        if (owner != null) {
            com.bytedance.android.livesdk.chatroom.end.c cVar = this.w;
            if (cVar == null) {
                kotlin.jvm.internal.l.c("mLiveEndFollowHelper");
            }
            cVar.a(this.context, owner.getId(), room, this.x, (c.a) ZeusTransformUtils.preCheckCast(this, c.a.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        EndingPageAnchorInfo anchorInfo;
        Room room;
        OfficialChannelInfo officialChannelInfo;
        EndingPageAnchorInfo anchorInfo2;
        EndingPageAnchorInfo anchorInfo3;
        EndingPageAnchorInfo anchorInfo4;
        EndingPageAnchorInfo anchorInfo5;
        Room room2;
        bu buVar = bu.a;
        LiveEndInfo liveEndInfo = this.v;
        User user = null;
        if (bu.a(bu.a, buVar.a((liveEndInfo == null || (anchorInfo5 = liveEndInfo.getAnchorInfo()) == null || (room2 = anchorInfo5.getRoom()) == null) ? null : room2.getOwner()), (String) null, false, 6, (Object) null) == 0) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_end_page_profile_tips, "string", "ttlive_live_end_page_profile_tips"));
            return;
        }
        LiveEndInfo liveEndInfo2 = this.v;
        if (((liveEndInfo2 == null || (anchorInfo4 = liveEndInfo2.getAnchorInfo()) == null) ? null : anchorInfo4.getRoom()) != null) {
            LiveEndInfo liveEndInfo3 = this.v;
            Room room3 = (liveEndInfo3 == null || (anchorInfo3 = liveEndInfo3.getAnchorInfo()) == null) ? null : anchorInfo3.getRoom();
            if (room3 == null) {
                kotlin.jvm.internal.l.a();
            }
            if (room3.getOwner() == null) {
                return;
            }
            LiveEndInfo liveEndInfo4 = this.v;
            Room room4 = (liveEndInfo4 == null || (anchorInfo2 = liveEndInfo4.getAnchorInfo()) == null) ? null : anchorInfo2.getRoom();
            if (this.F) {
                if (room4 != null && (officialChannelInfo = room4.officialChannelInfo) != null) {
                    user = officialChannelInfo.channelUser;
                }
            } else if (room4 != null) {
                user = room4.getOwner();
            }
            LiveEndInfo liveEndInfo5 = this.v;
            if (liveEndInfo5 == null || (anchorInfo = liveEndInfo5.getAnchorInfo()) == null || (room = anchorInfo.getRoom()) == null || user == null) {
                return;
            }
            HashMap hashMap = new HashMap(1);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("log_enter_live_source", this.x);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("sec_user_id", user.getId());
            bu.a.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), user);
            bu buVar2 = bu.a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "getContext()");
            String id = user.getId();
            kotlin.jvm.internal.l.b(id, "owner.id");
            buVar2.a(context, id, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), bu.a(bu.a, bu.a.a(user), (String) null, false, 6, (Object) null));
            a(room);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        Map a2;
        EndingPageAnchorInfo anchorInfo;
        Room room;
        EndingPageAnchorInfo anchorInfo2;
        Room room2;
        EndingReplayInfo endingReplayInfo;
        EndingReplayInfo endingReplayInfo2;
        LiveEndInfo liveEndInfo = this.v;
        Object obj = null;
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((liveEndInfo == null || (endingReplayInfo2 = liveEndInfo.getEndingReplayInfo()) == null) ? null : endingReplayInfo2.getReplaySchema(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        com.bytedance.android.livesdk.schema.interfaces.b i2 = com.bytedance.android.livesdk.al.h.k().i();
        Context context = this.context;
        LiveEndInfo liveEndInfo2 = this.v;
        i2.handle(context, (liveEndInfo2 == null || (endingReplayInfo = liveEndInfo2.getEndingReplayInfo()) == null) ? null : endingReplayInfo.getReplaySchema());
        com.bytedance.android.livesdk.log.filter.i a3 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        if (a3 == null) {
            throw new u("null cannot be cast to non-null type com.bytedance.android.livesdk.log.filter.PageSourceFilter");
        }
        t tVar = (t) ZeusTransformUtils.preCheckCast(a3, t.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.log.filter.i a4 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("enter_from_merge", "live_end");
        map.put("enter_method", "live_end");
        LiveEndInfo liveEndInfo3 = this.v;
        map.put("anchor_id", (liveEndInfo3 == null || (anchorInfo2 = liveEndInfo3.getAnchorInfo()) == null || (room2 = anchorInfo2.getRoom()) == null) ? null : room2.getOwnerUserId());
        LiveEndInfo liveEndInfo4 = this.v;
        map.put(DefaultLivePlayerActivity.ROOM_ID, (liveEndInfo4 == null || (anchorInfo = liveEndInfo4.getAnchorInfo()) == null || (room = anchorInfo.getRoom()) == null) ? null : String.valueOf(room.getId()));
        map.put("action_type", tVar.a().get("action_type"));
        if (a4 != null && (a2 = a4.a()) != null) {
            obj = a2.get("request_id");
        }
        if (obj == null) {
            throw new u("null cannot be cast to non-null type kotlin.String");
        }
        map.put("request_id", (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.log.h.a().a("tobsdk_livesdk_media_live_replay_button_click", map, new Object[]{s.class, com.bytedance.android.livesdk.u.c.c.class, Room.class});
    }

    private final void a(Room room) {
        User owner;
        if (this.F) {
            OfficialChannelInfo officialChannelInfo = room.officialChannelInfo;
            owner = officialChannelInfo != null ? officialChannelInfo.channelUser : null;
        } else {
            owner = room.getOwner();
        }
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(DefaultLivePlayerActivity.ROOM_ID, room.getIdStr());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_id", owner != null ? owner.getIdStr() : "");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_live_end", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from_merge", "live_end");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_method", "live_end");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_enter_personal_detail", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        com.bytedance.android.livesdk.ak.a.a().a(new y(5));
        b("normal");
        this.G = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.String r10) {
        /*
            r9 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.bytedance.android.livesdk.chatroom.model.y r1 = r9.v
            java.lang.String r2 = "com.byted.broadcast.lite"
            if (r1 == 0) goto L79
            com.bytedance.android.livesdk.chatroom.model.m r1 = r1.getAnchorInfo()
            if (r1 == 0) goto L79
            boolean r3 = r9.F
            r4 = 0
            if (r3 == 0) goto L23
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = r1.getRoom()
            if (r3 == 0) goto L2e
            com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo r3 = r3.officialChannelInfo
            if (r3 == 0) goto L2e
            com.bytedance.android.live.base.model.user.User r3 = r3.channelUser
            goto L2f
        L23:
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = r1.getRoom()
            if (r3 == 0) goto L2e
            com.bytedance.android.live.base.model.user.User r3 = r3.getOwner()
            goto L2f
        L2e:
            r3 = r4
        L2f:
            java.lang.Class<java.util.Map> r5 = java.util.Map.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r5, r2)
            java.util.Map r5 = (java.util.Map) r5
            com.bytedance.android.livesdkapi.depend.model.live.Room r6 = r1.getRoom()
            if (r6 == 0) goto L42
            com.bytedance.android.live.base.model.user.User r6 = r6.getOwner()
            goto L43
        L42:
            r6 = r4
        L43:
            java.lang.String r7 = ""
            if (r6 == 0) goto L50
            if (r3 == 0) goto L4e
            java.lang.String r6 = r3.getIdStr()
            goto L51
        L4e:
            r6 = r4
            goto L51
        L50:
            r6 = r7
        L51:
            java.lang.String r8 = "anchor_id"
            r5.put(r8, r6)
            java.lang.Class<java.util.Map> r5 = java.util.Map.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r5, r2)
            java.util.Map r5 = (java.util.Map) r5
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = r1.getRoom()
            if (r1 == 0) goto L69
            com.bytedance.android.live.base.model.user.User r1 = r1.getOwner()
            goto L6a
        L69:
            r1 = r4
        L6a:
            if (r1 == 0) goto L73
            if (r3 == 0) goto L74
            java.lang.String r4 = r3.getIdStr()
            goto L74
        L73:
            r4 = r7
        L74:
            java.lang.String r1 = "room_id"
            r5.put(r1, r4)
        L79:
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r3 = "exit_type"
            r1.put(r3, r10)
            java.lang.Class<java.util.Map> r10 = java.util.Map.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r10, r2)
            java.util.Map r10 = (java.util.Map) r10
            int r1 = r9.y
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "is_contribution_show"
            r10.put(r3, r1)
            java.lang.Class<java.util.Map> r10 = java.util.Map.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r10, r2)
            java.util.Map r10 = (java.util.Map) r10
            int r1 = r9.z
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "is_ranklist_show"
            r10.put(r3, r1)
            com.bytedance.android.livesdk.log.h r10 = com.bytedance.android.livesdk.log.h.a()
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            java.util.Map r0 = (java.util.Map) r0
            r1 = 1
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            java.lang.Class<com.bytedance.android.livesdk.log.model.s> r3 = com.bytedance.android.livesdk.log.model.s.class
            r1[r2] = r3
            java.lang.String r2 = "livesdk_finish_exit"
            r10.a(r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.end.LiveEndTitleWidget.b(java.lang.String):void");
    }

    public void a_() {
        Disposable disposable;
        TextView textView = this.f;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_end_label, "string", "ttlive_live_end_label")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        ((LottieAnimationView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), LottieAnimationView.class, "com.byted.broadcast.lite")).cancelAnimation();
        com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
        if (aVar != null) {
            aVar.a((androidx.lifecycle.Observer) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.end.f((Function1) ZeusTransformUtils.preCheckCast(new m((LiveEndTitleWidget) ZeusTransformUtils.preCheckCast(this, LiveEndTitleWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), androidx.lifecycle.Observer.class, "com.byted.broadcast.lite"));
        }
        Disposable disposable2 = this.A;
        if (disposable2 != null) {
            if (disposable2 == null) {
                kotlin.jvm.internal.l.a();
            }
            if (disposable2.isDisposed() && (disposable = this.A) != null) {
                disposable.dispose();
            }
        }
        this.C.clear();
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.c.a
    public void a(FollowPair followPair) {
        EndingPageAnchorInfo anchorInfo;
        IService a2 = com.bytedance.android.live.m.e.a(IInternalFollowTool.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…alFollowTool::class.java)");
        IInternalFollowTool iInternalFollowTool = (IInternalFollowTool) ZeusTransformUtils.preCheckCast(a2, IInternalFollowTool.class, "com.byted.broadcast.lite");
        LiveEndInfo liveEndInfo = this.v;
        if (iInternalFollowTool.shouldTreatAsFollowed((liveEndInfo == null || (anchorInfo = liveEndInfo.getAnchorInfo()) == null) ? null : anchorInfo.getRoom(), followPair)) {
            View view = this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.follow_icon, "id", "follow_icon")), ImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(imageView, "contentView.follow_icon");
            imageView.setVisibility(8);
            View view2 = this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), LottieAnimationView.class, "com.byted.broadcast.lite")).loop(false);
            View view3 = this.contentView;
            kotlin.jvm.internal.l.b(view3, "contentView");
            ((LottieAnimationView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.follow, "id", "follow")), LottieAnimationView.class, "com.byted.broadcast.lite")).playAnimation();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.c.a
    public void a(Throwable th) {
        if (this.isViewValid) {
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
                com.bytedance.android.live.uikit.c.a.a(this.context, ((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite")).c());
            } else {
                com.bytedance.android.live.uikit.c.a.a(this.context, ZeusTransformUtils.mapRes(R.string.ttlive_live_follow_failed, "string", "ttlive_live_follow_failed"));
            }
        }
    }

    /* renamed from: b, reason: from getter */
    public final View getH() {
        return this.h;
    }
}
