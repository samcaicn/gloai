package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.depend.LocationResult;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.event.az;
import com.bytedance.android.livesdk.chatroom.event.be;
import com.bytedance.android.livesdk.chatroom.model.i;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.x;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: BottomRightRetainConsultWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bH\u0002J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0006H\u0002J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001cH\u0002J\u001f\u0010\u001d\u001a\u00020\u00102\u0010\u0010\u001e\u001a\f\u0012\u0006\b\u0001\u0012\u00020 \u0018\u00010\u001fH\u0016¢\u0006\u0002\u0010!J\u001f\u0010\"\u001a\u00020\u00102\u0010\u0010\u001e\u001a\f\u0012\u0006\b\u0001\u0012\u00020 \u0018\u00010\u001fH\u0016¢\u0006\u0002\u0010!J\u000e\u0010#\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020$J\b\u0010%\u001a\u00020\u0010H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/BottomRightRetainConsultWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "()V", "height", "", "mBannerInRoomCollection", "Lcom/bytedance/android/livesdk/chatroom/model/BannerInRoomCollection;", "mDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "mWebViewRecord", "Lcom/bytedance/android/live/browser/webview/IWebViewRecord;", "bannerData", "", "collection", "changeLocation", "cardHeight", "getLayoutId", "onChanged", "kvData", "onClear", "onDestroyEvent", "event", "Lcom/bytedance/android/livesdk/event/RetainConsultDestroyEvent;", "onGetEvent", "Lcom/bytedance/android/livesdk/event/GetRetainConsultEvent;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onLoginEvent", "Lcom/bytedance/android/livesdk/chatroom/event/LiveLoginEvent;", "onUnload", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BottomRightRetainConsultWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private com.bytedance.android.live.browser.webview.e a;
    private com.bytedance.android.livesdk.chatroom.model.i b;
    private Room c;
    private final CompositeDisposable d = new CompositeDisposable();
    private int e = 48;

    /* compiled from: BottomRightRetainConsultWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "data", "Lcom/bytedance/android/livesdk/banner/InRoomBannerManager$Data;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/livesdk/chatroom/viewmodule/BottomRightRetainConsultWidget$onLoad$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<InRoomBannerManager.Data> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((InRoomBannerManager.Data) ZeusTransformUtils.preCheckCast(obj, InRoomBannerManager.Data.class, "com.byted.broadcast.lite"));
        }

        public final void a(InRoomBannerManager.Data data) {
            BottomRightRetainConsultWidget.this.a(data.getData());
        }
    }

    /* compiled from: BottomRightRetainConsultWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/livesdk/event/GetRetainConsultEvent;", "Lkotlin/ParameterName;", "name", "event", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class c extends kotlin.jvm.internal.j implements Function1<com.bytedance.android.livesdk.TobGoldBoxHelper.e, ab> {
        c(BottomRightRetainConsultWidget bottomRightRetainConsultWidget) {
            super(1, bottomRightRetainConsultWidget);
        }

        public final String getName() {
            return "onGetEvent";
        }

        public final kotlin.c.d getOwner() {
            return x.b(BottomRightRetainConsultWidget.class);
        }

        public final String getSignature() {
            return "onGetEvent(Lcom/bytedance/android/livesdk/event/GetRetainConsultEvent;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.android.livesdk.TobGoldBoxHelper.e) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.TobGoldBoxHelper.e.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.android.livesdk.TobGoldBoxHelper.e eVar) {
            kotlin.jvm.internal.l.d(eVar, "p1");
            ((BottomRightRetainConsultWidget) ZeusTransformUtils.preCheckCast(this.receiver, BottomRightRetainConsultWidget.class, "com.byted.broadcast.lite")).a(eVar);
        }
    }

    /* compiled from: BottomRightRetainConsultWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/livesdk/event/RetainConsultDestroyEvent;", "Lkotlin/ParameterName;", "name", "event", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class d extends kotlin.jvm.internal.j implements Function1<com.bytedance.android.livesdk.TobGoldBoxHelper.j, ab> {
        d(BottomRightRetainConsultWidget bottomRightRetainConsultWidget) {
            super(1, bottomRightRetainConsultWidget);
        }

        public final String getName() {
            return "onDestroyEvent";
        }

        public final kotlin.c.d getOwner() {
            return x.b(BottomRightRetainConsultWidget.class);
        }

        public final String getSignature() {
            return "onDestroyEvent(Lcom/bytedance/android/livesdk/event/RetainConsultDestroyEvent;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.android.livesdk.TobGoldBoxHelper.j) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.TobGoldBoxHelper.j.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.android.livesdk.TobGoldBoxHelper.j jVar) {
            kotlin.jvm.internal.l.d(jVar, "p1");
            ((BottomRightRetainConsultWidget) ZeusTransformUtils.preCheckCast(this.receiver, BottomRightRetainConsultWidget.class, "com.byted.broadcast.lite")).a(jVar);
        }
    }

    /* compiled from: BottomRightRetainConsultWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0015\u0010\u0002\u001a\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "p1", "Lcom/bytedance/android/livesdk/chatroom/event/LiveLoginEvent;", "Lkotlin/ParameterName;", "name", "event", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final /* synthetic */ class e extends kotlin.jvm.internal.j implements Function1<com.bytedance.android.livesdk.chatroom.event.ab, ab> {
        e(BottomRightRetainConsultWidget bottomRightRetainConsultWidget) {
            super(1, bottomRightRetainConsultWidget);
        }

        public final String getName() {
            return "onLoginEvent";
        }

        public final kotlin.c.d getOwner() {
            return x.b(BottomRightRetainConsultWidget.class);
        }

        public final String getSignature() {
            return "onLoginEvent(Lcom/bytedance/android/livesdk/chatroom/event/LiveLoginEvent;)V";
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((com.bytedance.android.livesdk.chatroom.event.ab) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.chatroom.event.ab.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(com.bytedance.android.livesdk.chatroom.event.ab abVar) {
            kotlin.jvm.internal.l.d(abVar, "p1");
            ((BottomRightRetainConsultWidget) ZeusTransformUtils.preCheckCast(this.receiver, BottomRightRetainConsultWidget.class, "com.byted.broadcast.lite")).a(abVar);
        }
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_bottom_right_banner, "layout", "ttlive_widget_bottom_right_banner");
    }

    /* compiled from: BottomRightRetainConsultWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/BottomRightRetainConsultWidget$onInit$1", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "onReceiveError", "", "webView", "Landroid/webkit/WebView;", IHostAction.BUNDLE_URL, "", "msg", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IBrowserService.c {
        a() {
        }

        public void onReceiveError(WebView webView, String url, String msg) {
            kotlin.jvm.internal.l.d(webView, "webView");
            kotlin.jvm.internal.l.d(url, IHostAction.BUNDLE_URL);
            kotlin.jvm.internal.l.d(msg, "msg");
            com.bytedance.android.live.core.b.a.e("RetainConsult", msg);
        }
    }

    public void a(Object[] objArr) {
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        Context context = this.context;
        if (context == null) {
            throw new u("null cannot be cast to non-null type android.app.Activity");
        }
        this.a = iBrowserService.createWebViewRecord((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), (IBrowserService.d) null, (IBrowserService.c) ZeusTransformUtils.preCheckCast(new a(), IBrowserService.c.class, "com.byted.broadcast.lite"));
        if (Build.VERSION.SDK_INT <= 19) {
            com.bytedance.android.live.browser.webview.e eVar = this.a;
            if (eVar == null) {
                kotlin.jvm.internal.l.c("mWebViewRecord");
            }
            eVar.a().setLayerType(1, null);
        }
        com.bytedance.android.live.browser.webview.e eVar2 = this.a;
        if (eVar2 == null) {
            kotlin.jvm.internal.l.c("mWebViewRecord");
        }
        eVar2.a().setBackgroundColor(0);
        com.bytedance.android.live.browser.webview.e eVar3 = this.a;
        if (eVar3 == null) {
            kotlin.jvm.internal.l.c("mWebViewRecord");
        }
        eVar3.a().setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        View view = this.contentView;
        if (view == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.browser.webview.e eVar4 = this.a;
        if (eVar4 == null) {
            kotlin.jvm.internal.l.c("mWebViewRecord");
        }
        viewGroup.addView((View) ZeusTransformUtils.preCheckCast(eVar4.a(), View.class, "com.byted.broadcast.lite"));
    }

    public void b(Object[] objArr) {
        if (Build.VERSION.SDK_INT <= 23) {
            Object b2 = this.dataCenter.b("data_full_video_button_is_showing", false);
            kotlin.jvm.internal.l.b(b2, "dataCenter.get(WidgetCon…BUTTON_IS_SHOWING, false)");
            if (((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                ViewGroup viewGroup = this.containerView;
                kotlin.jvm.internal.l.b(viewGroup, "containerView");
                viewGroup.setVisibility(8);
                return;
            }
        }
        Object b3 = this.dataCenter.b("data_room", (Object) null);
        kotlin.jvm.internal.l.b(b3, "dataCenter.get<Room>(Wid…Constant.DATA_ROOM, null)");
        Room room = (Room) ZeusTransformUtils.preCheckCast(b3, Room.class, "com.byted.broadcast.lite");
        this.c = room;
        if (room == null) {
            kotlin.jvm.internal.l.c("mRoom");
        }
        if (room == null) {
            return;
        }
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_in_room_banner_manager", (Object) null), InRoomBannerManager.class, "com.byted.broadcast.lite");
        if (inRoomBannerManager != null) {
            Room room2 = this.c;
            if (room2 == null) {
                kotlin.jvm.internal.l.c("mRoom");
            }
            ((y) ZeusTransformUtils.preCheckCast(inRoomBannerManager.a(Long.valueOf(room2.getId())).as((ObservableConverter) ZeusTransformUtils.preCheckCast(autoDispose(), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"));
        }
        a(0);
        this.dataCenter.a("data_bottom_right_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("data_full_video_button_is_showing", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("data_online_changed_list", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.dataCenter.a("data_link_state", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.d.addAll(new Disposable[]{com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.TobGoldBoxHelper.e.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f((Function1) ZeusTransformUtils.preCheckCast(new c((BottomRightRetainConsultWidget) ZeusTransformUtils.preCheckCast(this, BottomRightRetainConsultWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.TobGoldBoxHelper.j.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f((Function1) ZeusTransformUtils.preCheckCast(new d((BottomRightRetainConsultWidget) ZeusTransformUtils.preCheckCast(this, BottomRightRetainConsultWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite")), com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.livesdk.chatroom.event.ab.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f((Function1) ZeusTransformUtils.preCheckCast(new e((BottomRightRetainConsultWidget) ZeusTransformUtils.preCheckCast(this, BottomRightRetainConsultWidget.class, "com.byted.broadcast.lite")), Function1.class, "com.byted.broadcast.lite")), Consumer.class, "com.byted.broadcast.lite"))});
    }

    public void a_() {
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        view.setVisibility(4);
        this.d.clear();
    }

    public void q_() {
        super.q_();
        com.bytedance.android.live.browser.webview.e eVar = this.a;
        if (eVar == null) {
            kotlin.jvm.internal.l.c("mWebViewRecord");
        }
        eVar.e();
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(dVar.a(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        String a2 = dVar.a();
        int hashCode = a2.hashCode();
        if (hashCode == -1397958434) {
            if (a2.equals("data_full_video_button_is_showing") && Build.VERSION.SDK_INT <= 23 && kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                ViewGroup viewGroup = this.containerView;
                kotlin.jvm.internal.l.b(viewGroup, "containerView");
                viewGroup.setVisibility(8);
                return;
            }
            return;
        }
        if (hashCode != 872172481) {
            if (hashCode == 985679695 && a2.equals("data_bottom_right_state")) {
                az azVar = (az) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_bottom_right_state", (Object) null), az.class, "com.byted.broadcast.lite");
                if (azVar != null && azVar.a() && azVar.c() > 0) {
                    a(azVar.c());
                    return;
                } else {
                    a(0);
                    return;
                }
            }
            return;
        }
        if (a2.equals("data_link_state")) {
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(dVar.a(0), Integer.class, "com.byted.broadcast.lite");
            if (num == null) {
                num = 0;
            }
            kotlin.jvm.internal.l.b(num, "kvData.getData(0) ?: 0");
            if (num.intValue() == 0) {
                View view = this.contentView;
                kotlin.jvm.internal.l.b(view, "contentView");
                view.setVisibility(0);
                this.dataCenter.a("data_right_bottom_banner_show", new be(0, true));
                return;
            }
            View view2 = this.contentView;
            kotlin.jvm.internal.l.b(view2, "contentView");
            view2.setVisibility(4);
            this.dataCenter.a("data_right_bottom_banner_show", new be(0, false));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.TobGoldBoxHelper.e eVar) {
        float a2 = eVar.a();
        Context context = this.context;
        kotlin.jvm.internal.l.b(context, "context");
        Resources resources = ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(resources, "context.resources");
        this.e = (int) TypedValue.applyDimension(1, a2, resources.getDisplayMetrics());
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = this.e;
        View view2 = this.contentView;
        kotlin.jvm.internal.l.b(view2, "contentView");
        view2.setLayoutParams(layoutParams);
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        if (((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene() != 0) {
            return;
        }
        View view3 = this.contentView;
        kotlin.jvm.internal.l.b(view3, "contentView");
        view3.setVisibility(0);
        this.dataCenter.a("data_right_bottom_banner_show", new be(0, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.TobGoldBoxHelper.j jVar) {
        this.dataCenter.a("data_right_bottom_banner_show", new be(0, false));
        ViewGroup viewGroup = this.containerView;
        kotlin.jvm.internal.l.b(viewGroup, "containerView");
        viewGroup.setVisibility(8);
        super.onDestroy();
    }

    public final void a(com.bytedance.android.livesdk.chatroom.event.ab abVar) {
        kotlin.jvm.internal.l.d(abVar, "event");
        JSONObject jSONObject = new JSONObject();
        if (abVar.a) {
            jSONObject.put("isLogin", true);
            com.bytedance.android.live.browser.webview.e eVar = this.a;
            if (eVar == null) {
                kotlin.jvm.internal.l.c("mWebViewRecord");
            }
            eVar.a("saasLogin", jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.chatroom.model.i iVar) {
        if (!isViewValid() || iVar == null || iVar.g() == null) {
            if (this.dataCenter != null) {
                this.dataCenter.a("data_right_bottom_banner_show", new be(0, false));
            }
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.containerView, View.class, "com.byted.broadcast.lite"), 8);
            return;
        }
        this.b = iVar;
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        view.setVisibility(4);
        com.bytedance.android.livesdk.chatroom.model.i iVar2 = this.b;
        if (iVar2 == null) {
            kotlin.jvm.internal.l.c("mBannerInRoomCollection");
        }
        i.a g = iVar2.g();
        kotlin.jvm.internal.l.b(g, "mBannerInRoomCollection.retainConsult");
        Uri parse = Uri.parse(g.a());
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        Uri.Builder buildUpon = parse.buildUpon();
        String str = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("series_id", ""), String.class, "com.byted.broadcast.lite");
        String str2 = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("city_name", ""), String.class, "com.byted.broadcast.lite");
        if (iHostContext.hasLocation()) {
            kotlin.jvm.internal.l.b(iHostContext, "hostContext");
            LocationResult currentLocation = iHostContext.getCurrentLocation();
            buildUpon.appendQueryParameter("city_name", String.valueOf(currentLocation != null ? currentLocation.city : null));
        } else {
            buildUpon.appendQueryParameter("city_name", str2);
        }
        Room room = this.c;
        if (room == null) {
            kotlin.jvm.internal.l.c("mRoom");
        }
        Uri.Builder appendQueryParameter = buildUpon.appendQueryParameter("anchor_id", room.ownerOpenId);
        Room room2 = this.c;
        if (room2 == null) {
            kotlin.jvm.internal.l.c("mRoom");
        }
        Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(room2.getId())).appendQueryParameter("series_id", str);
        Room room3 = this.c;
        if (room3 == null) {
            kotlin.jvm.internal.l.c("mRoom");
        }
        Uri.Builder appendQueryParameter3 = appendQueryParameter2.appendQueryParameter("request_id", room3.getRequestId());
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        kotlin.jvm.internal.l.b(a2, "LiveLogger.inst().getFil…ageSourceLog::class.java)");
        appendQueryParameter3.appendQueryParameter("enter_from_method", (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.browser.webview.e eVar = this.a;
        if (eVar == null) {
            kotlin.jvm.internal.l.c("mWebViewRecord");
        }
        String builder = buildUpon.toString();
        kotlin.jvm.internal.l.b(builder, "builder.toString()");
        eVar.a(builder);
    }

    private final void a(int i) {
        View view = this.contentView;
        kotlin.jvm.internal.l.b(view, "contentView");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
        int d2 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_retain_consult_bottom_margin, "dimen", "ttlive_retain_consult_bottom_margin"));
        if (i != 0) {
            d2 = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_padding_retain_consult_mini_app, "dimen", "ttlive_padding_retain_consult_mini_app")) + i;
        }
        layoutParams2.height = this.e;
        layoutParams2.bottomMargin = d2;
        layoutParams2.rightMargin = an.d(ZeusTransformUtils.mapRes(R.dimen.ttlive_retain_consult_right_margin, "dimen", "ttlive_retain_consult_right_margin"));
        View view2 = this.contentView;
        kotlin.jvm.internal.l.b(view2, "contentView");
        view2.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }
}
