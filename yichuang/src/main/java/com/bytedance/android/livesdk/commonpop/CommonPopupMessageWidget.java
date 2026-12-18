package com.bytedance.android.livesdk.commonpop;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.lynx.api.ILiveLynxComponent;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ToolbarClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.viewmodel.CommonPopupModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.k;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CommonPopupMessageWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 @2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002@AB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0012H\u0002J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0010H\u0002J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\nH\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0012\u0010\u001a\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0010H\u0002J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020!H\u0002J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\"H\u0002J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020#H\u0002J\u0012\u0010$\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\u001d\u0010'\u001a\u00020\u00122\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)H\u0016¢\u0006\u0002\u0010+J\u001d\u0010,\u001a\u00020\u00122\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)H\u0016¢\u0006\u0002\u0010+J\b\u0010-\u001a\u00020\u0012H\u0016J \u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0019H\u0002J\b\u00104\u001a\u00020\u0012H\u0002J*\u00105\u001a\u00020\u0012\"\u0004\b\u0000\u001062\f\u00107\u001a\b\u0012\u0004\u0012\u0002H6082\f\u00109\u001a\b\u0012\u0004\u0012\u0002H60:H\u0003J\b\u0010;\u001a\u00020\u0012H\u0002J\u0010\u0010<\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0010H\u0002J\u0010\u0010=\u001a\u00020\u00122\u0006\u0010>\u001a\u000202H\u0016J\u0010\u0010?\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0010H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/bytedance/android/livesdk/commonpop/CommonPopupMessageWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Lcom/bytedance/android/livesdk/commonpop/ICommonPopupMessageView;", "Lcom/bytedance/common/utility/collection/WeakHandler$IHandler;", "()V", "handler", "Lcom/bytedance/common/utility/collection/WeakHandler;", "hybridComponent", "Lcom/bytedance/android/live/hybrid/IHybridComponent;", "isLynxMode", "", "isShowing", "mCommonPopupPresenter", "Lcom/bytedance/android/livesdk/commonpop/CommonPopupPresenter;", "showQueue", "Ljava/util/LinkedList;", "Lcom/bytedance/android/livesdk/commonpop/CommonPopupMessageWidget$ShowItem;", "addDebugBadge", "", "dismiss", "dispatch", "enqueue", "showItem", "flingView", "getLayoutId", "", "handleMsg", "msg", "Landroid/os/Message;", "initHybridComponent", "onEvent", "event", "Lcom/bytedance/android/livesdk/chatroom/event/ClearScreenEvent;", "Lcom/bytedance/android/livesdk/chatroom/event/ToolbarClearScreenEvent;", "Lcom/bytedance/android/livesdk/commonpop/CommonPopupAction;", "Lcom/bytedance/android/livesdk/commonpop/CommonPopupEvent;", "onHybridViewPageFinished", "hybridView", "Landroid/view/View;", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "optInt", "uri", "Landroid/net/Uri;", "key", "", "fallback", "registerMethod", "registerRxBus", "T", "clazz", "Ljava/lang/Class;", "consumer", "Lio/reactivex/functions/Consumer;", "releaseHybrid", "show", "showPopupDialog", "scheme", "showPopupWebView", "Companion", "ShowItem", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommonPopupMessageWidget extends LiveRecyclableWidget implements com.bytedance.android.livesdk.commonpop.d, WeakHandler.IHandler {
    public static final a a = new a(null);
    private com.bytedance.android.livesdk.commonpop.c b;
    private com.bytedance.android.live.hybrid.IHybridComponent c;
    private boolean d;
    private boolean f;
    private LinkedList<ShowItem> e = new LinkedList<>();
    private WeakHandler g = new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(this, WeakHandler.IHandler.class, "com.byted.broadcast.lite"));

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    /* compiled from: CommonPopupMessageWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/livesdk/commonpop/CommonPopupEvent;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<CommonPopupEvent> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((CommonPopupEvent) ZeusTransformUtils.preCheckCast(obj, CommonPopupEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(CommonPopupEvent commonPopupEvent) {
            l.d(commonPopupEvent, "event");
            CommonPopupMessageWidget.this.a(commonPopupEvent);
        }
    }

    /* compiled from: CommonPopupMessageWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/livesdk/chatroom/event/ToolbarClearScreenEvent;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<ToolbarClearScreenEvent> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((ToolbarClearScreenEvent) ZeusTransformUtils.preCheckCast(obj, ToolbarClearScreenEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(ToolbarClearScreenEvent toolbarClearScreenEvent) {
            l.d(toolbarClearScreenEvent, "event");
            CommonPopupMessageWidget.this.a(toolbarClearScreenEvent);
        }
    }

    /* compiled from: CommonPopupMessageWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/livesdk/chatroom/event/ClearScreenEvent;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<com.bytedance.android.livesdk.chatroom.event.f> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.livesdk.chatroom.event.f) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.chatroom.event.f.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.chatroom.event.f fVar) {
            l.d(fVar, "event");
            CommonPopupMessageWidget.this.a(fVar);
        }
    }

    /* compiled from: CommonPopupMessageWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "event", "Lcom/bytedance/android/livesdk/commonpop/CommonPopupAction;", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h<T> implements Consumer<CommonPopupAction> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((CommonPopupAction) ZeusTransformUtils.preCheckCast(obj, CommonPopupAction.class, "com.byted.broadcast.lite"));
        }

        public final void a(CommonPopupAction commonPopupAction) {
            l.d(commonPopupAction, "event");
            CommonPopupMessageWidget.this.a(commonPopupAction);
        }
    }

    @Override // com.bytedance.android.livesdk.commonpop.d
    public void a(String str) {
        l.d(str, "scheme");
        ((m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, "com.byted.broadcast.lite")).actionHandler().handle((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str);
    }

    private final void a(ShowItem showItem) {
        View c2;
        this.f = true;
        b(showItem);
        View view = this.contentView;
        l.b(view, "contentView");
        view.setVisibility(4);
        com.bytedance.android.live.hybrid.IHybridComponent aVar = this.c;
        if (aVar != null && (c2 = aVar.c()) != null) {
            c2.setVisibility(4);
        }
        String url = showItem.getUrl();
        com.bytedance.android.live.hybrid.IHybridComponent aVar2 = this.c;
        if (ZeusTransformUtils.instanceOf(aVar2 != null ? aVar2.c() : null, WebView.class)) {
            url = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).appendCommonParams(url);
        }
        com.bytedance.android.live.hybrid.IHybridComponent aVar3 = this.c;
        if (aVar3 == null) {
            l.a();
        }
        aVar3.a(url);
        Message obtainMessage = this.g.obtainMessage(1);
        this.g.removeCallbacksAndMessages((Object) null);
        this.g.sendMessageDelayed(obtainMessage, showItem.getDuration() * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view) {
        w<CommonPopupModel> y;
        CommonPopupModel commonPopupModel;
        if (!isViewValid() || view == null) {
            return;
        }
        View view2 = this.contentView;
        l.b(view2, "contentView");
        view2.setVisibility(0);
        view.setVisibility(0);
        if (com.bytedance.android.live.m.e.a(IGiftService.class) != null) {
            ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).toggleVideoGiftView(false);
        }
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(Integer.valueOf(this.dataCenter.hashCode()), RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext == null || (y = roomContext.y()) == null || (commonPopupModel = (CommonPopupModel) ZeusTransformUtils.preCheckCast(y.a(), CommonPopupModel.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        commonPopupModel.a(true);
    }

    private final void b(ShowItem showItem) {
        if (this.c != null && showItem.getLynxEnabled() != this.d) {
            f();
        }
        if (showItem.getLynxEnabled()) {
            if (this.c == null) {
                IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
                Context context = this.context;
                if (context != null) {
                    this.c = (com.bytedance.android.live.hybrid.IHybridComponent) ZeusTransformUtils.preCheckCast(iBrowserService.createLynxComponent((Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, "com.byted.broadcast.lite"), -1, showItem.getUrl(), showItem.getLoadTaro(), x.a, (com.bytedance.android.live.browser.LynxCallback) ZeusTransformUtils.preCheckCast(new c(showItem), com.bytedance.android.live.browser.LynxCallback.class, "com.byted.broadcast.lite")), com.bytedance.android.live.hybrid.IHybridComponent.class, "com.byted.broadcast.lite");
                    c();
                } else {
                    throw new u("null cannot be cast to non-null type android.app.Activity");
                }
            }
            this.d = true;
        }
        if (this.c == null) {
            IBrowserService iBrowserService2 = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
            Context context2 = this.context;
            if (context2 != null) {
                this.c = (com.bytedance.android.live.hybrid.IHybridComponent) ZeusTransformUtils.preCheckCast(iBrowserService2.createWebViewRecord((Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, "com.byted.broadcast.lite"), (IBrowserService.d) ZeusTransformUtils.preCheckCast(new d(), IBrowserService.d.class, "com.byted.broadcast.lite")), com.bytedance.android.live.hybrid.IHybridComponent.class, "com.byted.broadcast.lite");
                c();
            } else {
                throw new u("null cannot be cast to non-null type android.app.Activity");
            }
        }
        com.bytedance.android.live.hybrid.IHybridComponent aVar = this.c;
        if (aVar == null) {
            l.a();
        }
        if (ZeusTransformUtils.instanceOf(aVar.c(), WebView.class)) {
            if (Build.VERSION.SDK_INT <= 19) {
                com.bytedance.android.live.hybrid.IHybridComponent aVar2 = this.c;
                if (aVar2 == null) {
                    l.a();
                }
                aVar2.c().setLayerType(1, null);
            }
            com.bytedance.android.live.hybrid.IHybridComponent aVar3 = this.c;
            if (aVar3 == null) {
                l.a();
            }
            aVar3.c().setBackgroundColor(0);
            com.bytedance.android.live.hybrid.IHybridComponent aVar4 = this.c;
            if (aVar4 == null) {
                l.a();
            }
            aVar4.c().setVisibility(4);
        }
        com.bytedance.android.live.hybrid.IHybridComponent aVar5 = this.c;
        if (aVar5 == null) {
            l.a();
        }
        if (aVar5.c().getParent() == null) {
            com.bytedance.android.live.hybrid.IHybridComponent aVar6 = this.c;
            if (aVar6 == null) {
                l.a();
            }
            aVar6.c().setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, -1), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            View view = this.contentView;
            if (view == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.hybrid.IHybridComponent aVar7 = this.c;
            if (aVar7 == null) {
                l.a();
            }
            viewGroup.addView(aVar7.c(), 0);
            if (k.a()) {
                d();
            }
        }
    }

    /* compiled from: CommonPopupMessageWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/commonpop/CommonPopupMessageWidget$initHybridComponent$1", "Lcom/bytedance/android/live/browser/LynxCallback;", "onFallback", "", "onRuntimeReady", "lynxView", "Landroid/view/View;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends com.bytedance.android.live.browser.LynxCallback {
        final /* synthetic */ ShowItem b;

        c(ShowItem showItem) {
            this.b = showItem;
        }

        public void a() {
            CommonPopupMessageWidget.this.c(this.b);
        }

        public void c(View view) {
            l.d(view, "lynxView");
            CommonPopupMessageWidget.this.a(view);
        }
    }

    /* compiled from: CommonPopupMessageWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/livesdk/commonpop/CommonPopupMessageWidget$initHybridComponent$2", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "onPageFinished", "", "webView", "Landroid/webkit/WebView;", IHostAction.BUNDLE_URL, "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements IBrowserService.d {
        d() {
        }

        public void onPageFinished(WebView webView, String url) {
            l.d(webView, "webView");
            l.d(url, IHostAction.BUNDLE_URL);
            CommonPopupMessageWidget.this.a((View) ZeusTransformUtils.preCheckCast(webView, View.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: CommonPopupMessageWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001J\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0096\u0002¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/commonpop/CommonPopupMessageWidget$registerMethod$1", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "", "invoke", "p0", "p1", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i extends com.bytedance.ies.web.jsbridge2.f<Object, Object> {
        i() {
        }

        public Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
            l.d(obj, "p0");
            l.d(gVar, "p1");
            CommonPopupMessageWidget.this.j();
            return null;
        }
    }

    private final void c() {
        com.bytedance.android.live.hybrid.IHybridComponent aVar = this.c;
        if (aVar != null) {
            aVar.a("close", (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(new i(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
        }
    }

    private final void d() {
        Class<CharSequence> cls;
        String str;
        TextView textView = new TextView(this.context);
        if (ZeusTransformUtils.instanceOf(this.c, ILiveLynxComponent.class)) {
            cls = CharSequence.class;
            str = "lynx";
        } else {
            cls = CharSequence.class;
            str = "h5";
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, cls, "com.byted.broadcast.lite"));
        textView.setBackgroundColor(-16711936);
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        View view = this.contentView;
        if (view == null) {
            throw new u("null cannot be cast to non-null type android.widget.FrameLayout");
        }
        ((FrameLayout) ZeusTransformUtils.preCheckCast(view, FrameLayout.class, "com.byted.broadcast.lite")).addView((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(ShowItem showItem) {
        f();
        showItem.a(false);
        b(showItem);
    }

    public void a(Object[] objArr) {
        this.b = new com.bytedance.android.livesdk.commonpop.c();
    }

    public void b(Object[] objArr) {
        com.bytedance.android.livesdk.commonpop.c cVar = this.b;
        if (cVar == null) {
            l.a();
        }
        cVar.a2((com.bytedance.android.livesdk.commonpop.d) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.livesdk.commonpop.d.class, "com.byted.broadcast.lite"));
        a(CommonPopupEvent.class, (Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
        a(ToolbarClearScreenEvent.class, (Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"));
        a(com.bytedance.android.livesdk.chatroom.event.f.class, (Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite"));
        a(CommonPopupAction.class, (Consumer) ZeusTransformUtils.preCheckCast(new h(), Consumer.class, "com.byted.broadcast.lite"));
        View view = this.contentView;
        l.b(view, "contentView");
        view.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonPopupAction commonPopupAction) {
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(CommonPopupEvent commonPopupEvent) {
        String queryParameter = commonPopupEvent.getA().getQueryParameter(IHostAction.BUNDLE_URL);
        if (queryParameter != null) {
            if ((((CharSequence) ZeusTransformUtils.preCheckCast(queryParameter, CharSequence.class, "com.byted.broadcast.lite")).length() > 0 ? queryParameter : null) != null) {
                String queryParameter2 = commonPopupEvent.getA().getQueryParameter("duration");
                if (queryParameter2 == null) {
                    queryParameter2 = "10";
                }
                d(new ShowItem(queryParameter, Integer.parseInt(queryParameter2), commonPopupEvent.getB(), a(commonPopupEvent.getA(), "load_taro", 1)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ToolbarClearScreenEvent toolbarClearScreenEvent) {
        a(toolbarClearScreenEvent.getA());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.chatroom.event.f fVar) {
        a(fVar.a);
    }

    private final void a(boolean z) {
        float f2;
        if (z) {
            View view = this.contentView;
            l.b(view, "contentView");
            f2 = view.getWidth();
        } else {
            f2 = 0.0f;
        }
        this.contentView.animate().x(f2).setDuration(200L).setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.widget.d(), TimeInterpolator.class, "com.byted.broadcast.lite")).start();
    }

    private final void d(ShowItem showItem) {
        this.e.push(showItem);
        e();
    }

    private final void e() {
        if (!(!((Collection) ZeusTransformUtils.preCheckCast(this.e, Collection.class, "com.byted.broadcast.lite")).isEmpty()) || this.f) {
            return;
        }
        ShowItem poll = this.e.poll();
        l.b(poll, "showQueue.poll()");
        a((ShowItem) ZeusTransformUtils.preCheckCast(poll, ShowItem.class, "com.byted.broadcast.lite"));
    }

    public void a_() {
        com.bytedance.android.livesdk.commonpop.c cVar = this.b;
        if (cVar == null) {
            l.a();
        }
        cVar.detachView();
        f();
        this.e.clear();
        this.f = false;
        this.d = false;
        this.g.removeCallbacksAndMessages((Object) null);
        View view = this.contentView;
        l.b(view, "contentView");
        view.setVisibility(0);
        View view2 = this.contentView;
        l.b(view2, "contentView");
        view2.setTranslationX(0.0f);
    }

    private final void f() {
        View view = this.contentView;
        if (view == null) {
            throw new u("null cannot be cast to non-null type android.view.ViewGroup");
        }
        ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).removeAllViews();
        com.bytedance.android.live.hybrid.IHybridComponent aVar = this.c;
        if (aVar != null) {
            aVar.e();
        }
        this.c = (com.bytedance.android.live.hybrid.IHybridComponent) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.hybrid.IHybridComponent.class, "com.byted.broadcast.lite");
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_common_popup_widget, "layout", "ttlive_common_popup_widget");
    }

    private final <T> void a(Class<T> cls, Consumer<T> consumer) {
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a((Class) cls).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: CommonPopupMessageWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\r\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/commonpop/CommonPopupMessageWidget$ShowItem;", "", IHostAction.BUNDLE_URL, "", "duration", "", "lynxEnabled", "", "loadTaro", "(Ljava/lang/String;IZZ)V", "getDuration", "()I", "getLoadTaro", "()Z", "getLynxEnabled", "setLynxEnabled", "(Z)V", "getUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.commonpop.CommonPopupMessageWidget$b, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final /* data */ class ShowItem {

        /* renamed from: a, reason: from toString */
        private final String url;

        /* renamed from: b, reason: from toString */
        private final int duration;

        /* renamed from: c, reason: from toString */
        private boolean lynxEnabled;

        /* renamed from: d, reason: from toString */
        private final boolean loadTaro;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, ShowItem.class)) {
                return false;
            }
            ShowItem showItem = (ShowItem) ZeusTransformUtils.preCheckCast(other, ShowItem.class, "com.byted.broadcast.lite");
            return l.a(this.url, showItem.url) && this.duration == showItem.duration && this.lynxEnabled == showItem.lynxEnabled && this.loadTaro == showItem.loadTaro;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            String str = this.url;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.duration) * 31;
            boolean z = this.lynxEnabled;
            int i = z;
            if (z != 0) {
                i = 1;
            }
            int i2 = (hashCode + i) * 31;
            boolean z2 = this.loadTaro;
            return i2 + (z2 ? 1 : z2 ? 1 : 0);
        }

        public String toString() {
            return "ShowItem(url=" + this.url + ", duration=" + this.duration + ", lynxEnabled=" + this.lynxEnabled + ", loadTaro=" + this.loadTaro + ")";
        }

        public ShowItem(String str, int i, boolean z, boolean z2) {
            l.d(str, IHostAction.BUNDLE_URL);
            this.url = str;
            this.duration = i;
            this.lynxEnabled = z;
            this.loadTaro = z2;
        }

        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final void a(boolean z) {
            this.lynxEnabled = z;
        }

        /* renamed from: b, reason: from getter */
        public final int getDuration() {
            return this.duration;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getLynxEnabled() {
            return this.lynxEnabled;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getLoadTaro() {
            return this.loadTaro;
        }
    }

    /* compiled from: CommonPopupMessageWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/livesdk/commonpop/CommonPopupMessageWidget$Companion;", "", "()V", "TIME_OVER", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        w<CommonPopupModel> y;
        CommonPopupModel commonPopupModel;
        View c2;
        this.f = false;
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(8);
        }
        com.bytedance.android.live.hybrid.IHybridComponent aVar = this.c;
        if (aVar != null && (c2 = aVar.c()) != null) {
            c2.setVisibility(8);
        }
        f();
        if (this.e.isEmpty()) {
            if (com.bytedance.android.live.m.e.a(IGiftService.class) != null) {
                ((IGiftService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftService.class), IGiftService.class, "com.byted.broadcast.lite")).toggleVideoGiftView(true);
            }
            RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(Integer.valueOf(this.dataCenter.hashCode()), RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
            if (roomContext != null && (y = roomContext.y()) != null && (commonPopupModel = (CommonPopupModel) ZeusTransformUtils.preCheckCast(y.a(), CommonPopupModel.class, "com.byted.broadcast.lite")) != null) {
                commonPopupModel.a(false);
            }
        }
        e();
    }

    public void handleMsg(Message msg) {
        if (msg == null || msg.what != 1) {
            return;
        }
        j();
    }

    private final boolean a(Uri uri, String str, int i2) {
        try {
            String queryParameter = uri.getQueryParameter(str);
            i2 = queryParameter != null ? Integer.parseInt(queryParameter) : 0;
        } catch (Exception unused) {
        }
        return i2 == 1;
    }
}
