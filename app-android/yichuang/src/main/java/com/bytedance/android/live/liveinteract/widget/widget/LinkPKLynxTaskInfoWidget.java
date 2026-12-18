package com.bytedance.android.live.liveinteract.widget.widget;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.LynxCallback;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkCrossRoomWidget;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.BattleSetting;
import com.bytedance.android.livesdkapi.util.KotlinExtsKt;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: LinkPKLynxTaskInfoWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 K2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0003KLMB\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020&H\u0002J\u000e\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020\u0013J\u0010\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020,H\u0002J\u0012\u0010-\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010/\u001a\u00020&H\u0016J\b\u00100\u001a\u00020&H\u0016J\u000e\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020\u0013J\u000e\u00103\u001a\u00020&2\u0006\u0010+\u001a\u00020,J\u000e\u00104\u001a\u00020&2\u0006\u00105\u001a\u00020\u000eJ\u000e\u00106\u001a\u00020&2\u0006\u00105\u001a\u00020\u000eJ\u000e\u00107\u001a\u00020&2\u0006\u00105\u001a\u00020\u000eJ\u0006\u00108\u001a\u00020&J\u0010\u00109\u001a\u00020&2\u0006\u00105\u001a\u00020\u000eH\u0002J\u0010\u0010:\u001a\u00020&2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020&2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010>\u001a\u00020&2\u0006\u00105\u001a\u00020\u000eH\u0002J\u0010\u0010?\u001a\u00020&2\u0006\u00105\u001a\u00020\u000eH\u0002J\b\u0010@\u001a\u00020&H\u0002J\u0010\u0010@\u001a\u00020&2\u0006\u0010A\u001a\u00020BH\u0002J\u0010\u0010C\u001a\u00020&2\u0006\u0010D\u001a\u00020\u001bH\u0002J\u0006\u0010E\u001a\u00020&J\u0010\u0010F\u001a\u00020B2\u0006\u0010A\u001a\u00020\u001dH\u0002J\u0010\u0010G\u001a\u00020\u001b2\u0006\u0010H\u001a\u00020IH\u0002J\u000e\u0010J\u001a\u00020&2\u0006\u0010A\u001a\u00020\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u000e\u0010$\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkPKLynxTaskInfoWidget;", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/LinkCrossRoomWidget$SubWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "content", "Landroid/view/View;", "container", "Landroid/view/ViewGroup;", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "getContainer", "()Landroid/view/ViewGroup;", "getContent", "()Landroid/view/View;", "lynxUrl", "", "kotlin.jvm.PlatformType", "mConsecutiveWinData", "Ljava/util/LinkedList;", "mCurrentType", "", "mData", "mIsHybridReady", "", "mLikeData", "mLynxComponent", "Lcom/bytedance/android/live/hybrid/IHybridComponent;", "mLynxPkState", "Lcom/bytedance/android/live/liveinteract/widget/widget/LinkPKLynxTaskInfoWidget$LynxPkState;", "mPkResult", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkResult;", "mWebViewComponent", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "getMWebViewComponent", "()Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "mWebViewComponent$delegate", "Lkotlin/Lazy;", "punishOptimized", "consumeMessage", "", "fallbackToWebView", "handleContainerVisible", "visible", "handlePunishOptimized", "time", "", "onChanged", "kvData", "onCreate", "onDestroy", "onHybridViewReady", "type", "onTimeCountDown", "refreshConsecutiveWin", "message", "refreshLikeReword", "refreshPKTeamTaskData", "reload", "sendConsecutiveWinData", "sendJsEvent", "data", "Lorg/json/JSONObject;", "sendJsEventWhenPkStage", "sendLikeTriggerData", "sendPKTeamTaskData", "sendPkResultEvent", "pkResult", "Lcom/bytedance/android/live/liveinteract/widget/widget/LinkPKLynxTaskInfoWidget$LynxPkResult;", "sendPkStateEvent", "pkStatus", "sendTeamTaskEndNotification", "trans2LynxPkResult", "trans2LynxPkState", "pkState", "Lcom/bytedance/android/live/linkpk/LinkCrossRoomDataHolder$PkState;", "updatePkResult", "Companion", "LynxPkResult", "LynxPkState", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LinkPKLynxTaskInfoWidget extends LinkCrossRoomWidget.SubWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    public static final a d = new a(null);
    private int e;
    private final String f;
    private com.bytedance.android.live.hybrid.IHybridComponent g;
    private LinkedList<String> h;
    private LinkedList<String> i;
    private LinkedList<String> j;
    private boolean k;
    private c l;
    private c.e m;
    private boolean n;
    private final kotlin.g o;
    private final View p;
    private final ViewGroup q;

    private final com.bytedance.android.live.browser.webview.e c() {
        return (com.bytedance.android.live.browser.webview.e) ZeusTransformUtils.preCheckCast(this.o.a(), com.bytedance.android.live.browser.webview.e.class, "com.byted.broadcast.lite");
    }

    /* renamed from: b, reason: from getter */
    public final ViewGroup getQ() {
        return this.q;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public LinkPKLynxTaskInfoWidget(View view, ViewGroup viewGroup) {
        super(view, viewGroup);
        this.p = view;
        this.q = viewGroup;
        this.e = 1;
        SettingKey<String> settingKey = LiveConfigSettingKeys.LIVE_PK_HYBRID_URL;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_PK_HYBRID_URL");
        this.f = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
        this.h = new LinkedList<>();
        this.i = new LinkedList<>();
        this.j = new LinkedList<>();
        this.o = KotlinExtsKt.mainThreadLazy((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LinkPKLynxTaskInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkPKLynxTaskInfoWidget$Companion;", "", "()V", "H5", "", "LYNX", "TAG", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: LinkPKLynxTaskInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends kotlin.jvm.internal.m implements Function0<com.bytedance.android.live.browser.webview.e> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.bytedance.android.live.browser.webview.e invoke() {
            IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
            Context context = LinkPKLynxTaskInfoWidget.this.context;
            if (context != null) {
                return iBrowserService.createWebViewRecord((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), (IBrowserService.d) ZeusTransformUtils.preCheckCast(new IBrowserService.d() { // from class: com.bytedance.android.live.liveinteract.widget.widget.LinkPKLynxTaskInfoWidget.d.1
                    public void onPageFinished(WebView webView, String url) {
                        ViewGroup q;
                        kotlin.jvm.internal.l.d(webView, "webView");
                        kotlin.jvm.internal.l.d(url, IHostAction.BUNDLE_URL);
                        webView.setBackgroundColor(0);
                        if (webView.getParent() == null && (q = LinkPKLynxTaskInfoWidget.this.getQ()) != null) {
                            q.addView((View) ZeusTransformUtils.preCheckCast(webView, View.class, "com.byted.broadcast.lite"));
                        }
                        LinkPKLynxTaskInfoWidget.this.a(2);
                    }
                }, IBrowserService.d.class, "com.byted.broadcast.lite"));
            }
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
    }

    public void onCreate() {
        super.onCreate();
        this.a.a("data_pk_team_task_over_Line", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite")).a("data_pk_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        String str = this.f;
        kotlin.jvm.internal.l.b(str, "lynxUrl");
        String appendCommonParams = iBrowserService.appendCommonParams(str);
        IBrowserService iBrowserService2 = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        Context context = this.context;
        if (context != null) {
            this.g = (com.bytedance.android.live.hybrid.IHybridComponent) ZeusTransformUtils.preCheckCast(iBrowserService2.createLynxComponent((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), -1, appendCommonParams, false, x.a, (w) ZeusTransformUtils.preCheckCast(new e(), w.class, "com.byted.broadcast.lite")), com.bytedance.android.live.hybrid.IHybridComponent.class, "com.byted.broadcast.lite");
            Logger.i("LinkPKLynxTaskInfoWidget", "load start time = " + SystemClock.elapsedRealtime());
            return;
        }
        throw new u("null cannot be cast to non-null type android.app.Activity");
    }

    /* compiled from: LinkPKLynxTaskInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/widget/widget/LinkPKLynxTaskInfoWidget$onCreate$1", "Lcom/bytedance/android/live/browser/LynxCallback;", "onFallback", "", "onLoadSuccess", "lynxView", "Landroid/view/View;", "onRuntimeReady", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e extends w {
        e() {
        }

        public void a() {
            LinkPKLynxTaskInfoWidget.this.d();
        }

        public void b(View view) {
            kotlin.jvm.internal.l.d(view, "lynxView");
            Logger.i("LinkPKLynxTaskInfoWidget", "load success time = " + SystemClock.elapsedRealtime());
            ViewGroup q = LinkPKLynxTaskInfoWidget.this.getQ();
            if (q == null || q.indexOfChild(view) != -1) {
                return;
            }
            LinkPKLynxTaskInfoWidget.this.getQ().addView(view);
        }

        public void c(View view) {
            kotlin.jvm.internal.l.d(view, "lynxView");
            LinkPKLynxTaskInfoWidget.this.a(1);
            Logger.i("LinkPKLynxTaskInfoWidget", "load runtime ready time = " + SystemClock.elapsedRealtime());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        this.e = 2;
        String queryParameter = Uri.parse(this.f).getQueryParameter("fallback_url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        c().a(com.bytedance.android.livesdk.chatroom.k.b(queryParameter, com.bytedance.android.livesdk.chatroom.k.a()));
    }

    public final void a(int i) {
        this.k = true;
        e();
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
            Context context = this.context;
            String str = this.f;
            kotlin.jvm.internal.l.b(str, "lynxUrl");
            iBrowserService.addHybridDebugTool(context, viewGroup, str, i == 1);
        }
    }

    public final void a() {
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.k = false;
        com.bytedance.android.live.hybrid.IHybridComponent aVar = this.g;
        if (aVar != null) {
            aVar.f();
        }
    }

    public final void b(int i) {
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            viewGroup.setVisibility(i);
        }
    }

    public final void a(long j) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "remain_time");
        jSONObject.put("data", j);
        a(jSONObject);
        b(j);
    }

    private final void b(long j) {
        BattleSetting battleSetting;
        if (((c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite")) != c.f.e || this.n || (battleSetting = com.bytedance.android.live.linkpk.c.h().bn) == null || !battleSetting.needHide(battleSetting.getStatusDisplayDuration(), j)) {
            return;
        }
        com.bytedance.android.live.core.b_.a.e("ttlive_pk", "hide lynx in pk penal state  " + battleSetting);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.n = true;
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "message");
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().b("data_pk_state", c.f.a), c.f.class, "com.byted.broadcast.lite");
        if (fVar == c.f.a || fVar == c.f.f) {
            return;
        }
        if (this.k) {
            d(str);
        } else {
            this.h.offer(str);
        }
    }

    public final void b(String str) {
        kotlin.jvm.internal.l.d(str, "message");
        if (this.k) {
            e(str);
        } else {
            this.i.offer(str);
        }
    }

    public final void c(String str) {
        kotlin.jvm.internal.l.d(str, "message");
        if (this.k) {
            f(str);
        } else {
            this.j.offer(str);
        }
    }

    private final void e() {
        while (!this.h.isEmpty()) {
            String str = (String) ZeusTransformUtils.preCheckCast(this.h.poll(), String.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(str, "message");
            d(str);
        }
        while (!this.i.isEmpty()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(this.i.poll(), String.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(str2, "message");
            e(str2);
        }
        while (!this.j.isEmpty()) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(this.j.poll(), String.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(str3, "message");
            f(str3);
        }
        c cVar = this.l;
        if (cVar != null) {
            a(cVar);
            f();
        }
    }

    private final void d(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "refresh");
        jSONObject.put("data", str);
        jSONObject.put("show_like_reword", this.a.H);
        a(jSONObject);
    }

    private final void e(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "refresh");
        jSONObject.put("data", str);
        jSONObject.put("show_like_reword", true);
        a(jSONObject);
    }

    private final void f(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "consecutive_win");
        jSONObject.put("data", Integer.parseInt(str));
        a(jSONObject);
    }

    /* compiled from: LinkPKLynxTaskInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkPKLynxTaskInfoWidget$LynxPkResult;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", "UNDEFINE", "SUCCESS", "FAILURE", "TIE", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum b {
        UNDEFINE(-1),
        SUCCESS(1),
        FAILURE(2),
        TIE(3);

        private final int f;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }

        b(int i) {
            this.f = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getF() {
            return this.f;
        }
    }

    private final void a(b bVar) {
        if (bVar == b.UNDEFINE) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "pk_result");
        jSONObject.put("data", bVar.getF());
        b(jSONObject);
    }

    /* compiled from: LinkPKLynxTaskInfoWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/widget/widget/LinkPKLynxTaskInfoWidget$LynxPkState;", "", "code", "", "(Ljava/lang/String;II)V", "getCode", "()I", UserProfileEvent.POSITION_NONE, "PK", "PK_SETTLE", "PUNISH", "LINKING", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum c {
        NONE(0),
        PK(1),
        PK_SETTLE(2),
        PUNISH(3),
        LINKING(4);

        private final int g;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
        }

        c(int i) {
            this.g = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getG() {
            return this.g;
        }
    }

    private final void a(c cVar) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "pk_status");
        jSONObject.put("data", cVar.getG());
        b(jSONObject);
    }

    private final void a(JSONObject jSONObject) {
        if (((c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().b("data_pk_state", c.f.a), c.f.class, "com.byted.broadcast.lite")) == c.f.e) {
            return;
        }
        b(jSONObject);
    }

    private final void b(JSONObject jSONObject) {
        com.bytedance.android.live.hybrid.IHybridComponent aVar = this.e == 1 ? this.g : (com.bytedance.android.live.hybrid.IHybridComponent) ZeusTransformUtils.preCheckCast(c(), com.bytedance.android.live.hybrid.IHybridComponent.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            aVar.a("H5_webcastNotification", jSONObject);
        }
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        c.f fVar;
        if ((dVar != null ? dVar.b() : null) == null) {
            return;
        }
        if (kotlin.jvm.internal.l.a(dVar.a(), "data_pk_team_task_over_Line")) {
            Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite");
            if (bool != null) {
                bool.booleanValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "instant_kill");
                jSONObject.put("data", bool.booleanValue());
                a(jSONObject);
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.l.a(dVar.a(), "data_pk_state") || (fVar = (c.f) ZeusTransformUtils.preCheckCast(dVar.b(), c.f.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        c a2 = a(fVar);
        this.l = a2;
        if (this.k && a2 != null) {
            if (a2 == null) {
                kotlin.jvm.internal.l.a();
            }
            a(a2);
            f();
        }
        if (fVar == c.f.b) {
            this.n = false;
        }
    }

    private final void f() {
        c.e eVar;
        if (this.l == c.PUNISH && (eVar = this.m) != null) {
            a(b(eVar));
        }
    }

    private final b b(c.e eVar) {
        int i = j.a[eVar.ordinal()];
        if (i == 1) {
            return b.SUCCESS;
        }
        if (i == 2) {
            return b.FAILURE;
        }
        if (i == 3) {
            return b.TIE;
        }
        return b.UNDEFINE;
    }

    private final c a(c.f fVar) {
        switch (j.b[fVar.ordinal()]) {
            case 1:
                return c.NONE;
            case 2:
                return c.PK;
            case 3:
                return c.PK;
            case 4:
                return c.PK_SETTLE;
            case 5:
                return c.PUNISH;
            case 6:
                return c.LINKING;
            default:
                return c.NONE;
        }
    }

    public void onDestroy() {
        super.onDestroy();
        com.bytedance.android.live.hybrid.IHybridComponent aVar = this.g;
        if (aVar != null) {
            aVar.e();
        }
        c().e();
        this.k = false;
        this.h.clear();
        this.i.clear();
        this.j.clear();
        com.bytedance.android.live.linkpk.c cVar = this.a;
        if (cVar != null) {
            cVar.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        this.l = (c) ZeusTransformUtils.preCheckCast((Object) null, c.class, "com.byted.broadcast.lite");
        this.m = (c.e) ZeusTransformUtils.preCheckCast((Object) null, c.e.class, "com.byted.broadcast.lite");
    }

    public final void a(c.e eVar) {
        kotlin.jvm.internal.l.d(eVar, "pkResult");
        this.m = eVar;
        if (this.k) {
            f();
        }
    }
}
