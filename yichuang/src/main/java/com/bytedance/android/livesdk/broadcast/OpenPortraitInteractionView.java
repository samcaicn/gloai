package com.bytedance.android.livesdk.broadcast;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.api.IBroadcastCallbackWrapper;
import com.bytedance.android.live.base.api.ILiveOuterBroadcastViewWrapper;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.pushstream.report.IPushStreamReport;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.textmessage.api.ITextMessageService;
import com.bytedance.android.live.textmessage.api.TextWidgetType;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.broadcast.userinfo.BroadcastUserInfoWidget;
import com.bytedance.android.livesdk.broadcast.watchuser.BroadcastWatchUserWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.AnchorFastMatchGuideDialog;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.y;
import com.bytedance.android.livesdk.utils.ba;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;
import kotlin.n;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: OpenPortraitInteractionView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000b\u0018\u0000 c2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\b\u0012\u0004\u0012\u00020\u00060\u0005:\u0001cB\u0017\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010B\u001a\u00020CH\u0002J\u0006\u0010D\u001a\u00020CJ\b\u0010E\u001a\u00020CH\u0002J\b\u0010F\u001a\u00020\u001aH\u0002J\b\u0010G\u001a\u00020HH\u0016J\b\u0010I\u001a\u00020\u001dH\u0016J\u0018\u0010J\u001a\u00020C2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\b\u0010K\u001a\u00020CH\u0002J\b\u0010L\u001a\u00020CH\u0002J\b\u0010M\u001a\u00020!H\u0002J\u0012\u0010N\u001a\u00020C2\b\u0010O\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010P\u001a\u00020CH\u0017J\b\u0010Q\u001a\u00020CH\u0017J\b\u0010R\u001a\u00020CH\u0002J\b\u0010S\u001a\u00020CH\u0017J\b\u0010T\u001a\u00020CH\u0017J\u001a\u0010U\u001a\u00020C2\u0006\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010YH\u0016J\b\u0010Z\u001a\u00020CH\u0016J\u000e\u0010[\u001a\u00020C2\u0006\u0010\\u001a\u00020!J\b\u0010]\u001a\u00020CH\u0002J\b\u0010^\u001a\u00020CH\u0002J\u0010\u0010_\u001a\u00020C2\u0006\u0010`\u001a\u00020\rH\u0002J\u0010\u0010a\u001a\u00020C2\u0006\u0010`\u001a\u00020\rH\u0002J\u0012\u0010b\u001a\u00020C2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010(\u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010-\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b/\u00100R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00107\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010$\"\u0004\b9\u0010&R\u0010\u0010:\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082.¢\u0006\u0002\n\u0000¨\u0006d"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/OpenPortraitInteractionView;", "Landroid/widget/FrameLayout;", "Lcom/bytedance/android/live/base/api/ILiveOuterBroadcastViewWrapper;", "Lcom/bytedance/android/live/pushstream/report/IStatusResultListener;", "Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "context", "Landroid/content/Context;", "cb", "Lcom/bytedance/android/live/base/api/IBroadcastCallbackWrapper;", "(Landroid/content/Context;Lcom/bytedance/android/live/base/api/IBroadcastCallbackWrapper;)V", "avatarUrl", "", "callback", "camType", "config", "Lorg/json/JSONObject;", "getConfig", "()Lorg/json/JSONObject;", "setConfig", "(Lorg/json/JSONObject;)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dataContextRef", "Lkotlin/Pair;", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "Lio/reactivex/disposables/Disposable;", "defaultBgLayout", "Landroid/view/View;", "exitDialog", "Lcom/bytedance/android/livesdk/chatroom/ui/AnchorFastMatchGuideDialog;", "hasSyncGiftList", "", "hideBtn", "getHideBtn", "()Landroid/view/View;", "setHideBtn", "(Landroid/view/View;)V", "hidelick", "isInPlugin", "()Z", "setInPlugin", "(Z)V", "isRoomCreated", "mLifecycleRegistry", "Landroidx/lifecycle/LifecycleRegistry;", "getMLifecycleRegistry", "()Landroid/arch/lifecycle/LifecycleRegistry;", "mLifecycleRegistry$delegate", "Lkotlin/Lazy;", "mPushStreamReporter", "Lcom/bytedance/android/live/pushstream/report/IPushStreamReport;", "messageManager", "Lcom/ss/ugc/live/sdk/message/interfaces/IMessageManager;", "moreBtn", "getMoreBtn", "setMoreBtn", "openRoomId", "outContext", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "textMessageContainerPositionController", "Lcom/bytedance/android/live/textmessage/util/TextMessageContainerPositionController;", "widgetManager", "Lcom/bytedance/ies/sdk/widgets/OuterRecyclableWidgetManager;", "buildCloseDialog", "", "createRoom", "exit", "getDataContext", "getLifecycle", "Landroidx/lifecycle/Lifecycle;", "getView", "initBroadcastView", "initDebugInfo", "initLiveGiftResource", "needNoticeLeft", "onChanged", "p0", "onCreate", "onDestroy", "onFinishBroadcastConfirmClick", "onResume", "onStarted", "onStatusResult", "errorCode", "", "error", "", "onStop", "realShowBroadcastViewBg", "show", "showLiveEndActivity", "startStatusService", "statusServicePause", "source", "statusServiceResume", "updateIcon", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenPortraitInteractionView extends FrameLayout implements LifecycleOwner, Observer<com.bytedance.ies.sdk.widgets.d>, ILiveOuterBroadcastViewWrapper, com.bytedance.android.live.pushstream.report.b {
    public static final a c = new a(null);
    private static OpenPortraitInteractionView x;
    public View a;
    public View b;
    private com.bytedance.ies.sdk.widgets.f d;
    private final Room e;
    private String f;
    private com.bytedance.ies.sdk.widgets.a g;
    private final com.bytedance.android.live.textmessage.util.g h;
    private final n<RoomContext, Disposable> i;
    private boolean j;
    private View k;
    private boolean l;
    private IPushStreamReport m;
    private String n;
    private AnchorFastMatchGuideDialog o;
    private com.ss.ugc.live.b.a.c_.d p;
    private boolean q;
    private JSONObject r;
    private Context s;
    private final kotlin.g t;
    private IBroadcastCallbackWrapper u;
    private boolean v;
    private String w;

    private final LifecycleRegistry getMLifecycleRegistry() {
        return (LifecycleRegistry) ZeusTransformUtils.preCheckCast(this.t.a(), LifecycleRegistry.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: OpenPortraitInteractionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class e extends kotlin.jvm.internal.j implements Function0<RoomContext> {
        public static final e a = new e();

        e() {
            super(0);
        }

        public final String getName() {
            return "<init>";
        }

        public final kotlin.c.d getOwner() {
            return x.b(RoomContext.class);
        }

        public final String getSignature() {
            return "<init>()V";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RoomContext invoke() {
            return new RoomContext();
        }
    }

    public final View getHideBtn() {
        View view = this.a;
        if (view == null) {
            l.c("hideBtn");
        }
        return view;
    }

    public final void setHideBtn(View view) {
        l.d(view, "<set-?>");
        this.a = view;
    }

    public final View getMoreBtn() {
        View view = this.b;
        if (view == null) {
            l.c("moreBtn");
        }
        return view;
    }

    public final void setMoreBtn(View view) {
        l.d(view, "<set-?>");
        this.b = view;
    }

    /* renamed from: getConfig, reason: from getter */
    public final JSONObject getR() {
        return this.r;
    }

    public final void setConfig(JSONObject jSONObject) {
        this.r = jSONObject;
    }

    /* compiled from: OpenPortraitInteractionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/lifecycle/LifecycleRegistry;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class j extends m implements Function0<LifecycleRegistry> {
        j() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LifecycleRegistry invoke() {
            return new LifecycleRegistry((LifecycleOwner) ZeusTransformUtils.preCheckCast(OpenPortraitInteractionView.this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        }
    }

    public final void setInPlugin(boolean z) {
        this.v = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OpenPortraitInteractionView(android.content.Context r5, com.bytedance.android.live.base.api.IBroadcastCallbackWrapper r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<com.bytedance.android.live.base.api.IBroadcastCallbackWrapper> r0 = com.bytedance.android.live.base.api.IBroadcastCallbackWrapper.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.bytedance.android.live.base.api.IBroadcastCallbackWrapper r6 = (com.bytedance.android.live.base.api.IBroadcastCallbackWrapper) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            java.lang.String r0 = "cb"
            kotlin.jvm.internal.l.d(r6, r0)
            r4.<init>(r5)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = new com.bytedance.android.livesdkapi.depend.model.live.Room
            r0.<init>()
            r4.e = r0
            java.lang.String r0 = ""
            r4.f = r0
            com.bytedance.android.live.textmessage.k.g r2 = new com.bytedance.android.live.textmessage.k.g
            r2.<init>()
            r4.h = r2
            com.bytedance.android.livesdk.broadcast.b$e r2 = com.bytedance.android.livesdk.broadcast.OpenPortraitInteractionView.e.a
            java.lang.Class<kotlin.jvm.functions.Function0> r3 = kotlin.jvm.functions.Function0.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            kotlin.n r2 = com.bytedance.live.datacontext.DataContexts.a(r2)
            r4.i = r2
            java.lang.String r2 = "app"
            r4.n = r2
            com.bytedance.android.livesdk.broadcast.b$j r2 = new com.bytedance.android.livesdk.broadcast.b$j
            r2.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r3 = kotlin.jvm.functions.Function0.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r1)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            kotlin.g r2 = kotlin.h.a(r2)
            r4.t = r2
            r4.w = r0
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r5, r1)
            r4.s = r0
            r4.a(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.OpenPortraitInteractionView.<init>(android.content.Context, com.bytedance.android.live.base.api.IBroadcastCallbackWrapper):void");
    }

    private final void a(Context context, IBroadcastCallbackWrapper iBroadcastCallbackWrapper) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.u = (IBroadcastCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iBroadcastCallbackWrapper, IBroadcastCallbackWrapper.class, "com.byted.broadcast.lite");
        Object systemService = context2.getSystemService("layout_inflater");
        if (systemService == null) {
            throw new u("null cannot be cast to non-null type android.view.LayoutInflater");
        }
        ZeusTransformUtils.inflate((LayoutInflater) ZeusTransformUtils.preCheckCast(systemService, LayoutInflater.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.layout.open_broadcast_view_layout, "layout", "open_broadcast_view_layout"), (ViewGroup) ZeusTransformUtils.preCheckCast(this, ViewGroup.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.k = findViewById(ZeusTransformUtils.mapRes(R.id.def_bg_layout, "id", "def_bg_layout"));
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_hide, "id", "broadcast_hide"));
        l.b(findViewById, "findViewById<FrameLayout>(R.id.broadcast_hide)");
        this.a = findViewById;
        if (findViewById == null) {
            l.c("hideBtn");
        }
        findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_more, "id", "broadcast_more"));
        l.b(findViewById2, "findViewById<FrameLayout>(R.id.broadcast_more)");
        this.b = findViewById2;
        if (findViewById2 == null) {
            l.c("moreBtn");
        }
        findViewById2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(this, context2), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.broadcast_close, "id", "broadcast_close")), FrameLayout.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(this, context2), View.OnClickListener.class, "com.byted.broadcast.lite"));
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenPortraitInteractionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            OpenPortraitInteractionView.this.q = true;
            IPushStreamReport iPushStreamReport = OpenPortraitInteractionView.this.m;
            if (iPushStreamReport != null) {
                iPushStreamReport.c();
            }
            OpenPortraitInteractionView.this.setVisibility(8);
            IBroadcastCallbackWrapper iBroadcastCallbackWrapper = OpenPortraitInteractionView.this.u;
            if (iBroadcastCallbackWrapper != null) {
                iBroadcastCallbackWrapper.onHideClick();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenPortraitInteractionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements View.OnClickListener {
        final /* synthetic */ OpenPortraitInteractionView a;
        final /* synthetic */ Context b;

        g(OpenPortraitInteractionView openPortraitInteractionView, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = openPortraitInteractionView;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            IBroadcastCallbackWrapper iBroadcastCallbackWrapper = this.a.u;
            if (iBroadcastCallbackWrapper != null) {
                iBroadcastCallbackWrapper.onMoreClick(this.b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenPortraitInteractionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h implements View.OnClickListener {
        final /* synthetic */ OpenPortraitInteractionView a;
        final /* synthetic */ Context b;

        h(OpenPortraitInteractionView openPortraitInteractionView, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            this.a = openPortraitInteractionView;
            this.b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.i();
            AnchorFastMatchGuideDialog anchorFastMatchGuideDialog = this.a.o;
            if (anchorFastMatchGuideDialog == null) {
                l.a();
            }
            if (anchorFastMatchGuideDialog.isShowing()) {
                return;
            }
            Context context = this.b;
            if (!ZeusTransformUtils.instanceOf(context, Activity.class)) {
                context = null;
            }
            Activity activity = (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite");
            if (activity == null || !(activity.isFinishing() || activity.isDestroyed())) {
                AnchorFastMatchGuideDialog anchorFastMatchGuideDialog2 = this.a.o;
                if (anchorFastMatchGuideDialog2 == null) {
                    l.a();
                }
                anchorFastMatchGuideDialog2.show();
            }
        }
    }

    private final void c() {
        if (com.bytedance.android.livesdk.utils.k.a()) {
            ((FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container")), FrameLayout.class, "com.byted.broadcast.lite")).setOnLongClickListener((View.OnLongClickListener) ZeusTransformUtils.preCheckCast(new i(), View.OnLongClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenPortraitInteractionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i implements View.OnLongClickListener {
        i() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            final View findViewById = OpenPortraitInteractionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.layout_debug_info, "id", "layout_debug_info"));
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(OpenPortraitInteractionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.tv_debug_room_id, "id", "tv_debug_room_id")), TextView.class, "com.byted.broadcast.lite");
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(OpenPortraitInteractionView.this.findViewById(ZeusTransformUtils.mapRes(R.id.tv_debug_sdk_hash, "id", "tv_debug_sdk_hash")), TextView.class, "com.byted.broadcast.lite");
            if (textView != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(String.valueOf(OpenPortraitInteractionView.this.e.getId()), CharSequence.class, "com.byted.broadcast.lite"));
            }
            if (textView2 != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast("82173eb", CharSequence.class, "com.byted.broadcast.lite"));
            }
            if (findViewById != null) {
                findViewById.setOnLongClickListener((View.OnLongClickListener) ZeusTransformUtils.preCheckCast(new View.OnLongClickListener() { // from class: com.bytedance.android.livesdk.broadcast.b.i.1
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        View view3 = findViewById;
                        if (view3 == null) {
                            return true;
                        }
                        view3.setVisibility(8);
                        return true;
                    }
                }, View.OnLongClickListener.class, "com.byted.broadcast.lite"));
            }
            return false;
        }
    }

    public View getView() {
        return (View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        getMLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        if (this.r != null) {
            a();
        }
        e();
    }

    public void onStop() {
        if (this.q) {
            return;
        }
        b("");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        getMLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        IPushStreamReport iPushStreamReport = this.m;
        if (iPushStreamReport != null) {
            iPushStreamReport.b();
        }
        com.ss.ugc.live.b.a.c_.d dVar = this.p;
        if (dVar != null) {
            dVar.a(true);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        getMLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        a("");
        post((Runnable) ZeusTransformUtils.preCheckCast(new k(), Runnable.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: OpenPortraitInteractionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class k implements Runnable {
        k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (OpenPortraitInteractionView.this.getWidth() <= 0 || OpenPortraitInteractionView.this.getHeight() <= 0 || OpenPortraitInteractionView.this.getWidth() >= bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(OpenPortraitInteractionView.this.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                return;
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
            map.put("width", String.valueOf(OpenPortraitInteractionView.this.getWidth()));
            map.put("height", String.valueOf(OpenPortraitInteractionView.this.getHeight()));
            map.put("webcast_app_id", String.valueOf(BDLiveSdk.getAppInfo().appId()));
            map.put("roomid", String.valueOf(OpenPortraitInteractionView.this.e.getId()));
            String str = OpenPortraitInteractionView.this.f;
            if (str == null) {
                str = "";
            }
            map.put("open_room_id", str);
            com.bytedance.android.livesdk.log.h.a().a("tobsdk_livesdk_tob_live_view_change", map, new Object[0]);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStarted() {
        getMLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    public final void a() {
        String str;
        com.bytedance.ies.sdk.widgets.a a2;
        com.bytedance.ies.sdk.widgets.a a3;
        IAppLog appLog;
        if (this.j) {
            return;
        }
        this.j = true;
        JSONObject jSONObject = this.r;
        Long valueOf = jSONObject != null ? Long.valueOf(jSONObject.optLong(DefaultLivePlayerActivity.ROOM_ID)) : null;
        if (valueOf != null) {
            this.e.setId(valueOf.longValue());
            this.e.setIdStr(String.valueOf(valueOf));
        }
        JSONObject jSONObject2 = this.r;
        String optString = jSONObject2 != null ? jSONObject2.optString("open_room_id") : null;
        if (optString != null) {
            this.f = optString;
        }
        JSONObject jSONObject3 = this.r;
        String optString2 = jSONObject3 != null ? jSONObject3.optString("openid") : null;
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString2, CharSequence.class, "com.byted.broadcast.lite")) && (appLog = BDLiveSdk.appLog()) != null) {
            appLog.addCustomHeader("openid", optString2);
        }
        JSONObject jSONObject4 = this.r;
        String optString3 = jSONObject4 != null ? jSONObject4.optString("camtype") : null;
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString3, CharSequence.class, "com.byted.broadcast.lite"))) {
            this.n = optString3;
        }
        JSONObject jSONObject5 = this.r;
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("resume", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(jSONObject5 != null ? jSONObject5.optString("resume") : null, CharSequence.class, "com.byted.broadcast.lite"))) {
            this.e.setTobLiteStatus(1);
        }
        a(this.r);
        IService a4 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a4, "ServiceManager.getServic…IRoomService::class.java)");
        ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).setCurrentRoom(this.e);
        com.bytedance.android.live.base.model.user.h a5 = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a();
        if (!ZeusTransformUtils.instanceOf(a5, User.class)) {
            a5 = null;
        }
        User user = (User) ZeusTransformUtils.preCheckCast(a5, User.class, "com.byted.broadcast.lite");
        if (user != null) {
            this.e.setOwner(user);
            this.e.setOwnerUserId(user.getUserId());
        }
        com.bytedance.ies.sdk.widgets.a aVar = new com.bytedance.ies.sdk.widgets.a();
        this.g = aVar;
        if (aVar != null) {
            aVar.br = (LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite");
        }
        RoomContext dataContext = getDataContext();
        dataContext.a().a(this.e);
        com.bytedance.ies.sdk.widgets.a aVar2 = this.g;
        if (aVar2 != null && (a2 = aVar2.a("data_room", this.e)) != null && (a3 = a2.a("data_room_id", Long.valueOf(this.e.getId()))) != null) {
            a3.a("data_is_portrait", true);
        }
        dataContext.a().a(this.e);
        JSONObject jSONObject6 = this.r;
        if (jSONObject6 == null || (str = jSONObject6.optString("avatar_url")) == null) {
            str = "";
        }
        this.w = str;
        com.bytedance.ies.sdk.widgets.a aVar3 = this.g;
        if (aVar3 != null) {
            aVar3.a("data_broadcast_avatar_url", str);
        }
        com.bytedance.ies.sdk.widgets.a aVar4 = this.g;
        if (aVar4 != null) {
            aVar4.a("data_room", this.e);
        }
        com.bytedance.ies.sdk.widgets.a aVar5 = this.g;
        if (aVar5 != null) {
            aVar5.a("data_is_anchor", true);
        }
        dataContext.h().b(true);
        com.bytedance.android.livesdk.log.filter.i a6 = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        l.b(a6, "LiveLogger.inst().getFilter(Room::class.java)");
        y yVar = (y) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a6, y.class) ? a6 : null, y.class, "com.byted.broadcast.lite");
        if (yVar != null) {
            yVar.a(this.e);
        }
        this.e.setLiteTobBroadcast(true);
        if (this.v) {
            this.e.setTobLiteStatus(1);
        } else {
            this.e.setTobLiteStatus(2);
        }
        com.bytedance.ies.sdk.widgets.f a7 = com.bytedance.ies.sdk.widgets.f.a(this.s, (View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"));
        l.b(a7, "OuterRecyclableWidgetManager.of(outContext, this)");
        this.d = a7;
        if (a7 == null) {
            l.c("widgetManager");
        }
        a7.a((Lifecycle) ZeusTransformUtils.preCheckCast(getMLifecycleRegistry(), Lifecycle.class, "com.byted.broadcast.lite"));
        com.bytedance.ies.sdk.widgets.f fVar = this.d;
        if (fVar == null) {
            l.c("widgetManager");
        }
        fVar.a(this.g);
        com.ss.ugc.live.b.a.c_.d a8 = ba.a(this.e.getId(), true, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.p = a8;
        com.bytedance.ies.sdk.widgets.a aVar6 = this.g;
        if (aVar6 != null) {
            aVar6.a("data_message_manager", a8);
        }
        com.bytedance.ies.sdk.widgets.f fVar2 = this.d;
        if (fVar2 == null) {
            l.c("widgetManager");
        }
        this.h.a((Widget) ZeusTransformUtils.preCheckCast(fVar2.a(ZeusTransformUtils.mapRes(R.id.message_view_container, "id", "message_view_container"), ((ITextMessageService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ITextMessageService.class), ITextMessageService.class, "com.byted.broadcast.lite")).getTextWidget(TextWidgetType.WIDGET_TYPE_BC, this.g)), Widget.class, "com.byted.broadcast.lite"));
        dataContext.i().b(this.p);
        com.ss.ugc.live.b.a.c_.d dVar = this.p;
        if (dVar != null) {
            dVar.a();
        }
        d();
        getDataContext().a(this.g, this.e);
        com.bytedance.ies.sdk.widgets.f fVar3 = this.d;
        if (fVar3 == null) {
            l.c("widgetManager");
        }
        fVar3.a(ZeusTransformUtils.mapRes(R.id.user_info_container, "id", "user_info_container"), BroadcastUserInfoWidget.class);
        com.bytedance.ies.sdk.widgets.f fVar4 = this.d;
        if (fVar4 == null) {
            l.c("widgetManager");
        }
        fVar4.a(ZeusTransformUtils.mapRes(R.id.watch_user_container, "id", "watch_user_container"), BroadcastWatchUserWidget.class);
        com.bytedance.ies.sdk.widgets.a aVar7 = this.g;
        if (aVar7 != null) {
            aVar7.a("cmd_open_lite_broadcast_baned", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    private final void d() {
        if (this.l) {
            return;
        }
        this.l = true;
        if (TTLiveService.getLiveService() != null) {
            TTLiveSDK.initGiftResource();
        }
    }

    private final void a(String str) {
        IPushStreamReport iPushStreamReport = this.m;
        if (iPushStreamReport != null) {
            iPushStreamReport.a(str);
        }
    }

    private final void b(String str) {
        IPushStreamReport iPushStreamReport;
        if (!f() || (iPushStreamReport = this.m) == null) {
            return;
        }
        iPushStreamReport.b(str);
    }

    private final void e() {
        IPushStreamReport streamReporter = ((IPushStreamService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IPushStreamService.class), IPushStreamService.class, "com.byted.broadcast.lite")).getStreamReporter(this.e, (com.bytedance.android.live.pushstream.report.b) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.pushstream.report.b.class, "com.byted.broadcast.lite"));
        this.m = streamReporter;
        if (streamReporter != null) {
            streamReporter.a();
        }
    }

    private final void a(JSONObject jSONObject) {
        boolean z = jSONObject != null && jSONObject.optBoolean("hide_switch", false);
        boolean z2 = jSONObject != null && jSONObject.optBoolean("more_switch", false);
        if (z) {
            View view = this.a;
            if (view == null) {
                l.c("hideBtn");
            }
            view.setVisibility(0);
        } else {
            View view2 = this.a;
            if (view2 == null) {
                l.c("hideBtn");
            }
            view2.setVisibility(8);
        }
        if (z2) {
            View view3 = this.b;
            if (view3 == null) {
                l.c("moreBtn");
            }
            view3.setVisibility(0);
            return;
        }
        View view4 = this.b;
        if (view4 == null) {
            l.c("moreBtn");
        }
        view4.setVisibility(8);
    }

    private final RoomContext getDataContext() {
        return (RoomContext) ZeusTransformUtils.preCheckCast(this.i.a(), RoomContext.class, "com.byted.broadcast.lite");
    }

    private final boolean f() {
        return TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(this.n, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("app", CharSequence.class, "com.byted.broadcast.lite")) || !TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(this.n, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("cam", CharSequence.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        IBroadcastCallbackWrapper iBroadcastCallbackWrapper = this.u;
        if (iBroadcastCallbackWrapper != null) {
            iBroadcastCallbackWrapper.onCloseClick();
        }
        setVisibility(8);
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        this.u = (IBroadcastCallbackWrapper) ZeusTransformUtils.preCheckCast((Object) null, IBroadcastCallbackWrapper.class, "com.byted.broadcast.lite");
        IPushStreamReport iPushStreamReport = this.m;
        if (iPushStreamReport != null) {
            iPushStreamReport.a(1);
        }
        onDestroy();
        c.c();
        j();
        com.bytedance.ies.sdk.widgets.a aVar = this.g;
        if (aVar != null) {
            aVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        if (this.o != null) {
            return;
        }
        this.o = new AnchorFastMatchGuideDialog.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1).a(ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_zero_link_room_close_layout, "layout", "ttlive_dialog_zero_link_room_close_layout")).a((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_zero_link_guide_dialog_title, "string", "ttlive_zero_link_guide_dialog_title")), CharSequence.class, "com.byted.broadcast.lite")).b(17).a(false).a((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_button_cancel, "string", "ttlive_button_cancel")), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(b.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_play_finish, "string", "ttlive_live_play_finish")), CharSequence.class, "com.byted.broadcast.lite"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a((DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(d.a, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenPortraitInteractionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements DialogInterface.OnClickListener {
        public static final b a = new b();

        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            l.d(dialogInterface2, "dialog");
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenPortraitInteractionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            l.d(dialogInterface2, "dialog");
            com.bytedance.android.live.linkpk.c.h().Y = true;
            OpenPortraitInteractionView.this.g();
            dialogInterface2.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenPortraitInteractionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "which", "", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements DialogInterface.OnClickListener {
        public static final d a = new d();

        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
            l.d(dialogInterface2, "dialog");
            com.bytedance.android.live.linkpk.c.h().Y = true;
            IInteractService iInteractService = (IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite");
            IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
            l.b(a2, "ServiceManager.getServic…ava\n                    )");
            iInteractService.triggleFastMatch(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene());
            dialogInterface2.dismiss();
        }
    }

    public Lifecycle getLifecycle() {
        return (Lifecycle) ZeusTransformUtils.preCheckCast(getMLifecycleRegistry(), Lifecycle.class, "com.byted.broadcast.lite");
    }

    public final void a(boolean z) {
        View view = this.k;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    /* compiled from: OpenPortraitInteractionView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\bH\u0007J\b\u0010\u0010\u001a\u00020\bH\u0007J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010\u0014\u001a\u00020\bH\u0007J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/OpenPortraitInteractionView$Companion;", "", "()V", "TAG", "", "currentView", "Lcom/bytedance/android/livesdk/broadcast/OpenPortraitInteractionView;", "clear", "", "createBroadcastView", "Lcom/bytedance/android/live/base/api/ILiveOuterBroadcastViewWrapper;", "context", "Landroid/content/Context;", "cb", "Lcom/bytedance/android/live/base/api/IBroadcastCallbackWrapper;", "exitView", "onAnotherDeviceStartBroadcast", "onCreateViewConfig", "config", "Lorg/json/JSONObject;", "showBroadcastView", "showBroadcastViewBg", "show", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final ILiveOuterBroadcastViewWrapper a(Context context, IBroadcastCallbackWrapper iBroadcastCallbackWrapper) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            IBroadcastCallbackWrapper iBroadcastCallbackWrapper2 = (IBroadcastCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iBroadcastCallbackWrapper, IBroadcastCallbackWrapper.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            l.d(iBroadcastCallbackWrapper2, "cb");
            if (OpenPortraitInteractionView.x == null) {
                OpenPortraitInteractionView.x = new OpenPortraitInteractionView(context2, iBroadcastCallbackWrapper2);
            }
            OpenPortraitInteractionView openPortraitInteractionView = OpenPortraitInteractionView.x;
            if (openPortraitInteractionView == null) {
                l.a();
            }
            return (ILiveOuterBroadcastViewWrapper) ZeusTransformUtils.preCheckCast(openPortraitInteractionView, ILiveOuterBroadcastViewWrapper.class, "com.byted.broadcast.lite");
        }

        @JvmStatic
        public final void a(JSONObject jSONObject) {
            l.d(jSONObject, "config");
            OpenPortraitInteractionView openPortraitInteractionView = OpenPortraitInteractionView.x;
            if (openPortraitInteractionView != null) {
                openPortraitInteractionView.setConfig(jSONObject);
            }
            OpenPortraitInteractionView openPortraitInteractionView2 = OpenPortraitInteractionView.x;
            if (openPortraitInteractionView2 != null) {
                openPortraitInteractionView2.a();
            }
        }

        @JvmStatic
        public final void a() {
            OpenPortraitInteractionView openPortraitInteractionView = OpenPortraitInteractionView.x;
            if (openPortraitInteractionView != null) {
                openPortraitInteractionView.setVisibility(0);
            }
        }

        @JvmStatic
        public final void a(boolean z) {
            OpenPortraitInteractionView openPortraitInteractionView = OpenPortraitInteractionView.x;
            if (openPortraitInteractionView != null) {
                openPortraitInteractionView.a(z);
            }
        }

        @JvmStatic
        public final void b() {
            OpenPortraitInteractionView openPortraitInteractionView = OpenPortraitInteractionView.x;
            if (openPortraitInteractionView != null) {
                IBroadcastCallbackWrapper iBroadcastCallbackWrapper = openPortraitInteractionView.u;
                if (iBroadcastCallbackWrapper != null) {
                    iBroadcastCallbackWrapper.onEvent(1);
                }
                openPortraitInteractionView.setVisibility(8);
                openPortraitInteractionView.h();
            }
        }

        @JvmStatic
        public final void c() {
            OpenPortraitInteractionView.x = (OpenPortraitInteractionView) ZeusTransformUtils.preCheckCast((Object) null, OpenPortraitInteractionView.class, "com.byted.broadcast.lite");
        }

        @JvmStatic
        public final void d() {
            OpenPortraitInteractionView openPortraitInteractionView = OpenPortraitInteractionView.x;
            if (openPortraitInteractionView != null) {
                openPortraitInteractionView.h();
            }
        }
    }

    private final void j() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        IService a2 = com.bytedance.android.live.m.e.a(ILiveSDKService.class);
        l.b(a2, "ServiceManager.getServic…veSDKService::class.java)");
        Intent intent = new Intent(context, (Class<?>) ((ILiveSDKService) ZeusTransformUtils.preCheckCast(a2, ILiveSDKService.class, "com.byted.broadcast.lite")).getLiveBroadcastEndActivity());
        Bundle bundle = new Bundle();
        StringBuilder sb = new StringBuilder();
        SettingKey<String> settingKey = LiveConfigSettingKeys.TOB_OPEN_BROADCAST_FINISH_URL;
        l.b(settingKey, "LiveConfigSettingKeys.TO…OPEN_BROADCAST_FINISH_URL");
        sb.append((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
        sb.append("?is_openlive_lite=1");
        bundle.putString("live_end_finish_url", sb.toString());
        bundle.putString("live_end_room_owner_id", ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
        bundle.putString("live_end_room_id", String.valueOf(this.e.getId()));
        bundle.putString("live_end_anchor_avatar", this.w);
        bundle.putString("live_end_stream_type", com.bytedance.android.livesdk.utils.b.a(this.e.getStreamType()));
        bundle.putBoolean("live_end_in_open_lite_broadcast", true);
        intent.putExtras(bundle);
        if (!ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class)) {
            intent.addFlags(268435456);
        }
        ZeusTransformUtils.startActivity((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), intent, "com.byted.broadcast.lite");
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || !l.a(dVar.a(), "cmd_open_lite_broadcast_baned")) {
            return;
        }
        IBroadcastCallbackWrapper iBroadcastCallbackWrapper = this.u;
        if (iBroadcastCallbackWrapper != null) {
            iBroadcastCallbackWrapper.onEvent(2);
        }
        setVisibility(8);
        h();
    }
}
