package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.AppLogImp2B;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdk.authorize.NewAuthGuideManager;
import com.bytedance.android.livesdk.chatroom.api.GuideApi;
import com.bytedance.android.livesdk.chatroom.model.GuideBarResponseData;
import com.bytedance.android.livesdk.chatroom.model.GuideBarResponseItem;
import com.bytedance.android.livesdk.chatroom.model.GuideBarThresholdConfig;
import com.bytedance.android.livesdk.chatroom.model.IndividualTaskData;
import com.bytedance.android.livesdk.chatroom.ui.al;
import com.bytedance.android.livesdk.coin.IndividualTaskApi;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.user.LoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.LiveWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.w;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: BottomGuideWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 D2\u00020\u00012\u00020\u0002:\u0001DB\u0005¢\u0006\u0002\u0010\u0003J,\u0010\u0019\u001a\u00020\u001a2\"\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0\u001cj\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d`\u001eH\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0012\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020 H\u0002J\n\u0010&\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u001dH\u0002J\u0012\u0010*\u001a\u00020\u001a2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010-\u001a\u00020 H\u0002J\u0010\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u00020\u001aH\u0002J\u0010\u00102\u001a\u00020\u001a2\u0006\u00103\u001a\u00020 H\u0002J\u001f\u00104\u001a\u00020\u001a2\u0010\u00105\u001a\f\u0012\u0006\b\u0001\u0012\u000207\u0018\u000106H\u0016¢\u0006\u0002\u00108J\u001f\u00109\u001a\u00020\u001a2\u0010\u00105\u001a\f\u0012\u0006\b\u0001\u0012\u000207\u0018\u000106H\u0016¢\u0006\u0002\u00108J\b\u0010:\u001a\u00020\u001aH\u0016J\b\u0010;\u001a\u00020\u001aH\u0016J\b\u0010<\u001a\u00020\u001aH\u0016J\u001a\u0010=\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010\u001d2\u0006\u0010?\u001a\u00020\u001dH\u0003J\u0010\u0010@\u001a\u00020\u001a2\u0006\u0010A\u001a\u00020BH\u0002J\b\u0010C\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006E"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomGuideWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/common/utility/collection/WeakHandler$IHandler;", "()V", "button", "Landroid/widget/TextView;", "enterRequestJson", "Lorg/json/JSONObject;", "guideContentView", "Landroid/view/View;", "handler", "Lcom/bytedance/common/utility/collection/WeakHandler;", "lastRoomId", "", "mDispose", "Lio/reactivex/disposables/Disposable;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mTrustAuthDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/RoomCenterDialog;", "mainTextView", "showAnimator", "Landroid/view/ViewPropertyAnimator;", "startTime", "subTextView", "addCommonParams", "", "map", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "checkEcomCoupon", "", "checkGoldCoin", AppLogImp2B.TAG, "Lcom/bytedance/android/live/saas/middleware/applog/IAppLog;", "dismiss", "anim", "getEnterRequestJson", "getLayoutId", "", "getUserType", "handleMsg", "msg", "Landroid/os/Message;", "isLogin", "loadIndividualData", "individualData", "Lcom/bytedance/android/livesdk/chatroom/model/IndividualTaskData;", "logGuidShow", "logGuideClick", "isAgree", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onPause", "onResume", "onUnload", "requestLogin", "toastText", "source", "showGuide", "data", "Lcom/bytedance/android/livesdk/chatroom/model/GuideBarResponseData;", "showIndividualTask", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BottomGuideWidget extends LiveRecyclableWidget implements WeakHandler.IHandler {
    public static final a a = new a(null);
    private TextView b;
    private TextView c;
    private TextView d;
    private View e;
    private Disposable g;
    private Room h;
    private JSONObject i;
    private long j;
    private al k;
    private ViewPropertyAnimator m;
    private WeakHandler f = new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(this, WeakHandler.IHandler.class, "com.byted.broadcast.lite"));
    private long l = -1;

    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/GuideBarResponseData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<GuideBarResponseData>> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<GuideBarResponseData> dVar) {
            BottomGuideWidget bottomGuideWidget = BottomGuideWidget.this;
            GuideBarResponseData guideBarResponseData = dVar.data;
            kotlin.jvm.internal.l.b(guideBarResponseData, "it.data");
            bottomGuideWidget.a((GuideBarResponseData) ZeusTransformUtils.preCheckCast(guideBarResponseData, GuideBarResponseData.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Observer<Boolean> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final void a(Boolean bool) {
            if (kotlin.jvm.internal.l.a(bool, false)) {
                BottomGuideWidget.this.a(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "user", "Lcom/bytedance/android/live/base/model/user/IUser;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/chatroom/viewmodule/BottomGuideWidget$requestLogin$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<com.bytedance.android.live.base.model.user.h> {
        final /* synthetic */ BottomGuideWidget a;
        final /* synthetic */ com.bytedance.android.livesdk.user.f b;
        final /* synthetic */ LoginParams c;

        f(BottomGuideWidget bottomGuideWidget, com.bytedance.android.livesdk.user.f fVar, LoginParams loginParams) {
            com.bytedance.android.livesdk.user.f fVar2 = (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
            this.a = bottomGuideWidget;
            this.b = fVar2;
            this.c = loginParams;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.base.model.user.h) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.h.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.base.model.user.h hVar) {
            this.a.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/chatroom/viewmodule/BottomGuideWidget$requestLogin$1$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g<T> implements Consumer<Throwable> {
        final /* synthetic */ BottomGuideWidget a;
        final /* synthetic */ com.bytedance.android.livesdk.user.f b;
        final /* synthetic */ LoginParams c;

        g(BottomGuideWidget bottomGuideWidget, com.bytedance.android.livesdk.user.f fVar, LoginParams loginParams) {
            com.bytedance.android.livesdk.user.f fVar2 = (com.bytedance.android.livesdk.user.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.bytedance.android.livesdk.user.f.class, "com.byted.broadcast.lite");
            this.a = bottomGuideWidget;
            this.b = fVar2;
            this.c = loginParams;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/chatroom/model/IndividualTaskData;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class m<T> implements Consumer<com.bytedance.android.live.network.response.d<IndividualTaskData>> {
        m() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<IndividualTaskData> dVar) {
            BottomGuideWidget bottomGuideWidget = BottomGuideWidget.this;
            IndividualTaskData individualTaskData = dVar.data;
            kotlin.jvm.internal.l.b(individualTaskData, "it.data");
            bottomGuideWidget.a((IndividualTaskData) ZeusTransformUtils.preCheckCast(individualTaskData, IndividualTaskData.class, "com.byted.broadcast.lite"));
        }
    }

    public static final /* synthetic */ View b(BottomGuideWidget bottomGuideWidget) {
        View view = bottomGuideWidget.e;
        if (view == null) {
            kotlin.jvm.internal.l.c("guideContentView");
        }
        return view;
    }

    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomGuideWidget$Companion;", "", "()V", "COUPON_AUTH_TYPE", "", "TAG", "TIME_OVER", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public void a(Object[] objArr) {
        View findViewById = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_guide_btn, "id", "ttlive_guide_btn"));
        kotlin.jvm.internal.l.b(findViewById, "contentView.findViewById(R.id.ttlive_guide_btn)");
        this.b = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        View findViewById2 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_guide_title, "id", "ttlive_guide_title"));
        kotlin.jvm.internal.l.b(findViewById2, "contentView.findViewById(R.id.ttlive_guide_title)");
        this.c = (TextView) ZeusTransformUtils.preCheckCast(findViewById2, TextView.class, "com.byted.broadcast.lite");
        View findViewById3 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_guide_sub_title, "id", "ttlive_guide_sub_title"));
        kotlin.jvm.internal.l.b(findViewById3, "contentView.findViewById…d.ttlive_guide_sub_title)");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(findViewById3, TextView.class, "com.byted.broadcast.lite");
        View findViewById4 = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_guide_content, "id", "ttlive_guide_content"));
        kotlin.jvm.internal.l.b(findViewById4, "contentView.findViewById….id.ttlive_guide_content)");
        this.e = findViewById4;
    }

    public void b(Object[] objArr) {
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        view.setVisibility(8);
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
        if (room != null) {
            this.h = room;
            if (e()) {
                Log.d("BottomGuideWidget", "已经授权登录，无需再引导");
                d();
                return;
            }
            GuideApi guideApi = (GuideApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(GuideApi.class), GuideApi.class, "com.byted.broadcast.lite");
            Room room2 = this.h;
            if (room2 == null) {
                kotlin.jvm.internal.l.a();
            }
            ((y) ZeusTransformUtils.preCheckCast(guideApi.getGuide(room2.getId()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, "com.byted.broadcast.lite"));
            try {
                ((BottomGuideModel) ZeusTransformUtils.preCheckCast(getViewModel(BottomGuideModel.class), BottomGuideModel.class, "com.byted.broadcast.lite")).a().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer) ZeusTransformUtils.preCheckCast(new e(), Observer.class, "com.byted.broadcast.lite"));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        if (z) {
            View view = this.e;
            if (view == null) {
                kotlin.jvm.internal.l.c("guideContentView");
            }
            view.animate().translationY(an.c(92.0f)).setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.3f, 0.0f, 0.9f, 0.6f), TimeInterpolator.class, "com.byted.broadcast.lite")).setDuration(160L).setListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite")).start();
        } else {
            View view2 = this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            view2.setVisibility(8);
            BottomGuideManager.b(false);
        }
        try {
            Lifecycle lifecycle = getLifecycle();
            kotlin.jvm.internal.l.b(lifecycle, "lifecycle");
            if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                ((BottomGuideModel) ZeusTransformUtils.preCheckCast(getViewModel(BottomGuideModel.class), BottomGuideModel.class, "com.byted.broadcast.lite")).a().setValue((Object) null);
            }
        } catch (Exception e2) {
            com.bytedance.android.live.core.b_.a.b("BottomGuideWidget", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
        }
        this.f.removeCallbacksAndMessages((Object) null);
    }

    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/BottomGuideWidget$dismiss$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            View view = BottomGuideWidget.this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            view.setVisibility(8);
            BottomGuideManager.b(false);
            BottomGuideWidget.this.d();
        }
    }

    private final JSONObject b() {
        JSONObject jSONObject;
        Room room = this.h;
        if (room == null) {
            return null;
        }
        room.getRoomId();
        Room room2 = this.h;
        if (room2 == null || room2.getRoomId() != this.l) {
            this.i = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, "com.byted.broadcast.lite");
        }
        JSONObject jSONObject2 = this.i;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        try {
            String str = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_enter_ecom_live_params", ""), String.class, "com.byted.broadcast.lite");
            jSONObject = TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) ? new JSONObject() : new JSONObject(str);
        } catch (Exception unused) {
        }
        if (!jSONObject.has("enter_request")) {
            return null;
        }
        this.i = jSONObject.getJSONObject("enter_request");
        Room room3 = this.h;
        this.l = room3 != null ? room3.getRoomId() : -1L;
        return this.i;
    }

    private final boolean c() {
        try {
            JSONObject b2 = b();
            return kotlin.jvm.internal.l.a(b2 != null ? b2.optString("auth_type") : null, "4");
        } catch (JSONException e2) {
            com.bytedance.android.live.core.b_.a.b("[parse ecom params error]", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            return false;
        }
    }

    private final boolean a(IAppLog iAppLog) {
        IAppLog iAppLog2 = (IAppLog) ZeusTransformUtils.wrapperContextForParams(iAppLog, IAppLog.class, "com.byted.broadcast.lite");
        if (iAppLog2 != null && iAppLog2.isTob()) {
            try {
                return new JSONObject((String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_live_auth_extra_info", ""), String.class, "com.byted.broadcast.lite")).optLong("auth_reward_gold", 0L) > 0;
            } catch (Throwable th) {
                com.bytedance.android.live.core.b_.a.b("checkGoldCoin", th);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(GuideBarResponseData guideBarResponseData) {
        GuideBarResponseItem guideBarResponseItem;
        Lifecycle lifecycle = getLifecycle();
        kotlin.jvm.internal.l.b(lifecycle, "lifecycle");
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        w.d dVar = new w.d();
        dVar.a = (GuideBarThresholdConfig) ZeusTransformUtils.preCheckCast((Object) null, GuideBarThresholdConfig.class, "com.byted.broadcast.lite");
        w.d dVar2 = new w.d();
        dVar2.a = (GuideBarThresholdConfig) ZeusTransformUtils.preCheckCast((Object) null, GuideBarThresholdConfig.class, "com.byted.broadcast.lite");
        w.d dVar3 = new w.d();
        dVar3.a = (GuideBarResponseItem) ZeusTransformUtils.preCheckCast((Object) null, GuideBarResponseItem.class, "com.byted.broadcast.lite");
        GuideBarResponseItem guideBarResponseItem2 = (GuideBarResponseItem) ZeusTransformUtils.preCheckCast((Object) null, GuideBarResponseItem.class, "com.byted.broadcast.lite");
        GuideBarResponseItem guideBarResponseItem3 = (GuideBarResponseItem) ZeusTransformUtils.preCheckCast((Object) null, GuideBarResponseItem.class, "com.byted.broadcast.lite");
        List<GuideBarResponseItem> a2 = guideBarResponseData.a();
        if (a2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(a2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                GuideBarResponseItem guideBarResponseItem4 = (GuideBarResponseItem) ZeusTransformUtils.preCheckCast(it.next(), GuideBarResponseItem.class, "com.byted.broadcast.lite");
                int b2 = guideBarResponseItem4.getB();
                if (b2 == GuideBarResponseItem.b.OauthConfidenceBar.getI()) {
                    GuideBarThresholdConfig i2 = guideBarResponseItem4.getI();
                    if (i2 == null) {
                        i2 = (GuideBarThresholdConfig) ZeusTransformUtils.preCheckCast(dVar.a, GuideBarThresholdConfig.class, "com.byted.broadcast.lite");
                    }
                    dVar.a = i2;
                } else if (b2 == GuideBarResponseItem.b.JumpNoticeAfterRejectOauth.getI()) {
                    dVar2.a = guideBarResponseItem4.getI();
                } else if (b2 == GuideBarResponseItem.b.SilentOauthGuideBar.getI()) {
                    dVar3.a = guideBarResponseItem4;
                } else if (b2 == GuideBarResponseItem.b.CouponOauthBar.getI()) {
                    guideBarResponseItem2 = guideBarResponseItem4;
                } else if (b2 == GuideBarResponseItem.b.CouponSilenceOauthBar5.getI()) {
                    guideBarResponseItem3 = guideBarResponseItem4;
                }
            }
        }
        IAppLog appLog = BDLiveSdk.appLog();
        boolean a3 = a(appLog);
        if (appLog != null && appLog.isTob() && (c() || a3)) {
            IService a4 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
            kotlin.jvm.internal.l.b(a4, "ServiceManager.getServic…IRoomService::class.java)");
            IEnterConfigManager.a a5 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a();
            if (a5 != null && a5.s()) {
                NewAuthGuideManager newAuthGuideManager = NewAuthGuideManager.b;
                LiveWidget liveWidget = (LiveWidget) ZeusTransformUtils.preCheckCast(this, LiveWidget.class, "com.byted.broadcast.lite");
                JSONObject jSONObject = this.i;
                if (newAuthGuideManager.a(liveWidget, guideBarResponseItem3, jSONObject != null ? jSONObject.optJSONObject("params") : null, a3)) {
                    return;
                }
            }
            NewAuthGuideManager newAuthGuideManager2 = NewAuthGuideManager.b;
            LiveWidget liveWidget2 = (LiveWidget) ZeusTransformUtils.preCheckCast(this, LiveWidget.class, "com.byted.broadcast.lite");
            JSONObject jSONObject2 = this.i;
            if (newAuthGuideManager2.a(liveWidget2, guideBarResponseItem2, jSONObject2 != null ? jSONObject2.optJSONObject("params") : null)) {
                return;
            }
        }
        List<GuideBarResponseItem> a6 = guideBarResponseData.a();
        if (a6 == null || (guideBarResponseItem = (GuideBarResponseItem) ZeusTransformUtils.preCheckCast(s.h(a6), GuideBarResponseItem.class, "com.byted.broadcast.lite")) == null || NewAuthGuideManager.b.a((LiveWidget) ZeusTransformUtils.preCheckCast(this, LiveWidget.class, "com.byted.broadcast.lite"), (GuideBarResponseItem) ZeusTransformUtils.preCheckCast(dVar3.a, GuideBarResponseItem.class, "com.byted.broadcast.lite"), (GuideBarThresholdConfig) ZeusTransformUtils.preCheckCast(dVar2.a, GuideBarThresholdConfig.class, "com.byted.broadcast.lite"))) {
            return;
        }
        IService a7 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a7, "ServiceManager.getServic…IRoomService::class.java)");
        IEnterConfigManager.a a8 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a7, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getEnterConfigManager().a();
        GuideBarThresholdConfig guideBarThresholdConfig = (GuideBarThresholdConfig) ZeusTransformUtils.preCheckCast(dVar.a, GuideBarThresholdConfig.class, "com.byted.broadcast.lite");
        if (guideBarThresholdConfig != null && a8 != null && a8.getF() && NewAuthGuideManager.b.a(guideBarThresholdConfig)) {
            al a9 = new al.a(this.context, 2).c(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_room_center_notice_layout, "layout", "ttlive_dialog_room_center_notice_layout")).a(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_dialog_douyin_icon_top_view, "drawable", "ttlive_dialog_douyin_icon_top_view")), (View.OnClickListener) null).a(true).b(true).a((DialogInterface.OnCancelListener) ZeusTransformUtils.preCheckCast(k.a, DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite")).d(ZeusTransformUtils.mapRes(R.string.ttlive_trust_auth_dialog_title, "string", "ttlive_trust_auth_dialog_title")).e(ZeusTransformUtils.mapRes(R.string.ttlive_trust_auth_dialog_content, "string", "ttlive_trust_auth_dialog_content")).a(ZeusTransformUtils.mapRes(R.string.ttlive_trust_auth_dialog_cancel, "string", "ttlive_trust_auth_dialog_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(l.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b(ZeusTransformUtils.mapRes(R.string.ttlive_trust_auth_dialog_confirm_auth, "string", "ttlive_trust_auth_dialog_confirm_auth"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new h(a8, this, dVar3, dVar2, dVar), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).f(17).a();
            this.k = a9;
            if (a9 != null) {
                a9.show();
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("action_type", "show");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_trust_popup_show", map, new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
            NewAuthGuideManager.b.b();
            return;
        }
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.SAAS_MOCK_AUTH_GUIDE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.SAAS_MOCK_AUTH_GUIDE");
        Object value = settingKey.getValue();
        kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.SAAS_MOCK_AUTH_GUIDE.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            guideBarResponseItem.a(new GuideBarThresholdConfig(Integer.MAX_VALUE, 5L, Integer.MAX_VALUE, 0L, 3L, null, 40, null));
        }
        if (NewAuthGuideManager.b.a((LiveWidget) ZeusTransformUtils.preCheckCast(this, LiveWidget.class, "com.byted.broadcast.lite"), guideBarResponseItem.getI(), (GuideBarThresholdConfig) ZeusTransformUtils.preCheckCast(dVar2.a, GuideBarThresholdConfig.class, "com.byted.broadcast.lite"))) {
            return;
        }
        IAppLog appLog2 = BDLiveSdk.appLog();
        if ((appLog2 == null || !appLog2.isTob()) && BottomGuideManager.a()) {
            if (BottomGuideManager.a.c() >= guideBarResponseItem.getG()) {
                d();
                return;
            }
            if (com.bytedance.android.livesdk.slideuptip.b.a()) {
                d();
                return;
            }
            f();
            BottomGuideManager.a.d();
            BottomGuideManager.b(true);
            BottomGuideManager.a(false);
            View view = this.contentView;
            kotlin.jvm.internal.l.b(view, "contentView");
            view.setVisibility(0);
            View view2 = this.e;
            if (view2 == null) {
                kotlin.jvm.internal.l.c("guideContentView");
            }
            view2.setTranslationY(an.c(92.0f));
            TextView textView = this.c;
            if (textView == null) {
                kotlin.jvm.internal.l.c("mainTextView");
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(guideBarResponseItem.getC(), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView2 = this.d;
            if (textView2 == null) {
                kotlin.jvm.internal.l.c("subTextView");
            }
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(guideBarResponseItem.getD(), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView3 = this.b;
            if (textView3 == null) {
                kotlin.jvm.internal.l.c("button");
            }
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(guideBarResponseItem.getE(), CharSequence.class, "com.byted.broadcast.lite"));
            TextView textView4 = this.b;
            if (textView4 == null) {
                kotlin.jvm.internal.l.c("button");
            }
            textView4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new i(guideBarResponseItem, this, dVar3, dVar2, dVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
            View view3 = this.e;
            if (view3 == null) {
                kotlin.jvm.internal.l.c("guideContentView");
            }
            ViewPropertyAnimator duration = view3.animate().translationY(0.0f).setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new PathInterpolator(0.0f, 0.4f, 0.2f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite")).setListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new j(guideBarResponseItem, this, dVar3, dVar2, dVar), Animator.AnimatorListener.class, "com.byted.broadcast.lite")).setDuration(260L);
            this.m = duration;
            if (duration != null) {
                duration.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class k implements DialogInterface.OnCancelListener {
        public static final k a = new k();

        k() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("button_type", "cancel");
            map.put("action_type", "click");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_trust_popup_click", map, new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class l implements DialogInterface.OnClickListener {
        public static final l a = new l();

        l() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("button_type", "later");
            map.put("action_type", "click");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_trust_popup_click", map, new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007¨\u0006\t"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "", "onClick", "com/bytedance/android/livesdk/chatroom/viewmodule/BottomGuideWidget$showGuide$2$1$3", "com/bytedance/android/livesdk/chatroom/viewmodule/BottomGuideWidget$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements DialogInterface.OnClickListener {
        final /* synthetic */ IEnterConfigManager.a a;
        final /* synthetic */ BottomGuideWidget b;
        final /* synthetic */ w.d c;
        final /* synthetic */ w.d d;
        final /* synthetic */ w.d e;

        h(IEnterConfigManager.a aVar, BottomGuideWidget bottomGuideWidget, w.d dVar, w.d dVar2, w.d dVar3) {
            this.a = (IEnterConfigManager.a) ZeusTransformUtils.wrapperContextForParams(aVar, IEnterConfigManager.a.class, "com.byted.broadcast.lite");
            this.b = bottomGuideWidget;
            this.c = dVar;
            this.d = dVar2;
            this.e = dVar3;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("button_type", "auth_now");
            map.put("action_type", "click");
            com.bytedance.android.livesdk.log.h.a().a("livesdk_trust_popup_click", map, new Object[]{com.bytedance.android.livesdk.log.model.s.class, Room.class});
            this.b.a((String) null, "trust_popup");
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/bytedance/android/livesdk/chatroom/viewmodule/BottomGuideWidget$showGuide$2$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements View.OnClickListener {
        final /* synthetic */ GuideBarResponseItem a;
        final /* synthetic */ BottomGuideWidget b;
        final /* synthetic */ w.d c;
        final /* synthetic */ w.d d;
        final /* synthetic */ w.d e;

        i(GuideBarResponseItem guideBarResponseItem, BottomGuideWidget bottomGuideWidget, w.d dVar, w.d dVar2, w.d dVar3) {
            this.a = guideBarResponseItem;
            this.b = bottomGuideWidget;
            this.c = dVar;
            this.d = dVar2;
            this.e = dVar3;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.a(this.a.getH(), "guide");
            this.b.b(true);
        }
    }

    /* compiled from: BottomGuideWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/BottomGuideWidget$showGuide$2$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends AnimatorListenerAdapter {
        final /* synthetic */ GuideBarResponseItem a;
        final /* synthetic */ BottomGuideWidget b;
        final /* synthetic */ w.d c;
        final /* synthetic */ w.d d;
        final /* synthetic */ w.d e;

        j(GuideBarResponseItem guideBarResponseItem, BottomGuideWidget bottomGuideWidget, w.d dVar, w.d dVar2, w.d dVar3) {
            this.a = guideBarResponseItem;
            this.b = bottomGuideWidget;
            this.c = dVar;
            this.d = dVar2;
            this.e = dVar3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Lifecycle lifecycle = this.b.getLifecycle();
            kotlin.jvm.internal.l.b(lifecycle, "lifecycle");
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                return;
            }
            this.b.contentView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.BottomGuideWidget.j.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    j.this.b.b(false);
                    j.this.b.a(true);
                }
            }, View.OnClickListener.class, "com.byted.broadcast.lite"));
            BottomGuideWidget.b(this.b).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.chatroom.viewmodule.d.a, View.OnClickListener.class, "com.byted.broadcast.lite"));
            if (this.b.context != null) {
                try {
                    BottomGuideModel bottomGuideModel = (BottomGuideModel) ZeusTransformUtils.preCheckCast(this.b.getViewModel(BottomGuideModel.class), BottomGuideModel.class, "com.byted.broadcast.lite");
                    if (bottomGuideModel != null) {
                        bottomGuideModel.a().setValue(true);
                        bottomGuideModel.b().setValue(0L);
                        bottomGuideModel.c().setValue(this.a);
                    }
                } catch (Exception e) {
                    com.bytedance.android.live.core.b_.a.b("BottomGuideWidget", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                }
            }
            this.b.j = System.currentTimeMillis();
            this.b.f.sendMessageDelayed(this.b.f.obtainMessage(1), this.a.getF() * 1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        a(false);
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        if (user.d()) {
            return;
        }
        LoginParams build = LoginParams.a().setFromType(-1).setSource(str2).build();
        Context context = this.context;
        if (context != null) {
            user.a(context, build).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(this, user, build), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new g(this, user, build), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        IndividualTaskApi individualTaskApi = (IndividualTaskApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(IndividualTaskApi.class), IndividualTaskApi.class, "com.byted.broadcast.lite");
        Room room = this.h;
        if (room == null) {
            kotlin.jvm.internal.l.a();
        }
        this.g = individualTaskApi.getIndividualTask(room.getId()).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new m(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(IndividualTaskData individualTaskData) {
        if (individualTaskData.getB() == null || !IndividualTaskManager.a() || IndividualTaskManager.a.c() >= individualTaskData.getA() || com.bytedance.android.livesdk.slideuptip.b.a()) {
            return;
        }
        com.bytedance.android.livesdk.c a2 = com.bytedance.android.livesdk.c_.a();
        kotlin.jvm.internal.l.b(a2, "DialogManager.getInstance()");
        if (a2.d()) {
            return;
        }
        IndividualTaskManager.a.d();
        IndividualTaskManager.b(true);
        IndividualTaskManager.a(false);
        ((com.bytedance.android.livesdk.schema.interfaces.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.schema.interfaces.b.class), com.bytedance.android.livesdk.schema.interfaces.b.class, "com.byted.broadcast.lite")).handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), individualTaskData.getB());
    }

    public void a_() {
        ViewPropertyAnimator viewPropertyAnimator = this.m;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        a(false);
        View view = this.e;
        if (view == null) {
            kotlin.jvm.internal.l.c("guideContentView");
        }
        view.animate().setListener(null);
        this.contentView.setOnClickListener(null);
        View view2 = this.e;
        if (view2 == null) {
            kotlin.jvm.internal.l.c("guideContentView");
        }
        view2.setOnClickListener(null);
        this.f.removeCallbacksAndMessages((Object) null);
        BottomGuideManager.b(false);
        IndividualTaskManager.b(false);
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_bottom_guide_widget, "layout", "ttlive_bottom_guide_widget");
    }

    public void handleMsg(Message msg) {
        if (msg == null || msg.what != 1) {
            return;
        }
        a(true);
    }

    private final boolean e() {
        return ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
    }

    private final void f() {
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_aweme_authorization_guide_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{com.bytedance.android.livesdk.log.model.j.a()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("button_type", z ? "authorization" : "cancel");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_aweme_authorization_guide_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{com.bytedance.android.livesdk.log.model.j.a()});
    }

    private final void a(HashMap<String, String> hashMap) {
        Room room = this.h;
        if (room != null) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String ownerUserId = room.getOwnerUserId();
            kotlin.jvm.internal.l.b(ownerUserId, "it.ownerUserId");
            map.put("anchor_id", ownerUserId);
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String idStr = room.getIdStr();
            kotlin.jvm.internal.l.b(idStr, "it.idStr");
            map2.put(DefaultLivePlayerActivity.ROOM_ID, idStr);
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String requestId = room.getRequestId();
            kotlin.jvm.internal.l.b(requestId, "it.requestId");
            map3.put("request_id", requestId);
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String log_pb = room.getLog_pb();
            kotlin.jvm.internal.l.b(log_pb, "it.log_pb");
            map4.put(DefaultLivePlayerActivity.LOG_PB, log_pb);
        }
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(com.bytedance.android.livesdk.log.model.s.class);
        if (a2 != null) {
            Map map5 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
            if (str == null) {
                str = "";
            }
            map5.put("enter_from_merge", str);
            Map map6 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
            map6.put("enter_method", str2 != null ? str2 : "");
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_type", "click");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_type", j());
    }

    private final String j() {
        return ((IAuthAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite")).hostIsLogin() ? "unlogged" : "unauthorized";
    }

    public void onPause() {
        try {
            if (this.widgetCallback != null && kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(((BottomGuideModel) ZeusTransformUtils.preCheckCast(getViewModel(BottomGuideModel.class), BottomGuideModel.class, "com.byted.broadcast.lite")).a().getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                this.f.removeCallbacksAndMessages((Object) null);
                long currentTimeMillis = System.currentTimeMillis() - this.j;
                Object value = ((BottomGuideModel) ZeusTransformUtils.preCheckCast(getViewModel(BottomGuideModel.class), BottomGuideModel.class, "com.byted.broadcast.lite")).b().getValue();
                if (value == null) {
                    kotlin.jvm.internal.l.a();
                }
                kotlin.jvm.internal.l.b(value, "getViewModel(BottomGuide…s.java).countTime.value!!");
                ((BottomGuideModel) ZeusTransformUtils.preCheckCast(getViewModel(BottomGuideModel.class), BottomGuideModel.class, "com.byted.broadcast.lite")).b().setValue(Long.valueOf(currentTimeMillis + ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).longValue()));
            }
        } catch (Exception e2) {
            com.bytedance.android.live.core.b_.a.b("BottomGuideWidget", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
        }
        super.onPause();
    }

    public void onResume() {
        BottomGuideModel bottomGuideModel;
        try {
            if (this.widgetCallback != null && kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(((BottomGuideModel) ZeusTransformUtils.preCheckCast(getViewModel(BottomGuideModel.class), BottomGuideModel.class, "com.byted.broadcast.lite")).a().getValue(), Boolean.class, "com.byted.broadcast.lite"), true) && (bottomGuideModel = (BottomGuideModel) ZeusTransformUtils.preCheckCast(getViewModel(BottomGuideModel.class), BottomGuideModel.class, "com.byted.broadcast.lite")) != null) {
                Message obtainMessage = this.f.obtainMessage(1);
                Object value = bottomGuideModel.c().getValue();
                if (value == null) {
                    kotlin.jvm.internal.l.a();
                }
                long f2 = ((GuideBarResponseItem) ZeusTransformUtils.preCheckCast(value, GuideBarResponseItem.class, "com.byted.broadcast.lite")).getF() * 1000;
                Object value2 = bottomGuideModel.b().getValue();
                if (value2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                kotlin.jvm.internal.l.b(value2, "countTime.value!!");
                long longValue = f2 - ((Number) ZeusTransformUtils.preCheckCast(value2, Number.class, "com.byted.broadcast.lite")).longValue();
                this.j = System.currentTimeMillis();
                this.f.sendMessageDelayed(obtainMessage, longValue);
            }
        } catch (Exception e2) {
            com.bytedance.android.live.core.b_.a.b("BottomGuideWidget", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
        }
        super.onResume();
    }
}
