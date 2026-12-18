package com.bytedance.android.livesdk.slideuptip;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.slideuptip.SlideTaskManager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SubscriberJsEvent;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: SlideTaskWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\f\u0018\u0000 '2\u00020\u0001:\u0001'B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u0016\u001a\u00020\bH\u0002J\b\u0010\u0017\u001a\u00020\bH\u0002J\u001f\u0010\u0018\u001a\u00020\u00192\u0010\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00192\u0010\u0010\u001a\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001c\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001dJ\b\u0010\u001f\u001a\u00020\u0019H\u0016J\b\u0010 \u001a\u00020\u0019H\u0002J\u0006\u0010!\u001a\u00020\u0019J\u0006\u0010\"\u001a\u00020\u0019J\b\u0010#\u001a\u00020\u0019H\u0002J\b\u0010$\u001a\u00020\bH\u0002J\b\u0010%\u001a\u00020\bH\u0002J\b\u0010&\u001a\u00020\u0019H\u0002R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/slideuptip/SlideTaskWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "interceptorList", "", "Lcom/bytedance/android/livesdk/callback/CloseRoomInterceptor;", "(Ljava/util/List;)V", "closeRoomInterceptor", "enableShowGuide", "", "enableShowRemain", "guideTaskStartTime", "", "hasShownCSJBoxCutTimeGuide", "hasShownRemainDialog", "jsEventDisposable", "Lio/reactivex/disposables/Disposable;", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mainHandler$delegate", "Lkotlin/Lazy;", "checkCanShowSlideCutTimeTaskGuide", "checkCanShowSlideTaskGuide", "onInit", "", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "postShowSlideUpTips", "prepareCloseRoomInterceptor", "removeCloseRoomInterceptor", "showSlideCutTimeTipsIfNeeded", "showSlideTaskGuideRemainDialog", "showSlideTaskRemainDialog", "showSlideUpTipsIfNeeded", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SlideTaskWidget extends LiveRecyclableWidget {
    public static final a a = new a(null);
    private boolean b;
    private boolean c;
    private boolean d;
    private final g e;
    private Disposable f;
    private com.bytedance.android.livesdk.l.a g;
    private long h;
    private boolean i;
    private final List<com.bytedance.android.livesdk.l.a> j;

    private final Handler d() {
        return (Handler) ZeusTransformUtils.preCheckCast(this.e.a(), Handler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: SlideTaskWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", Api.KEY_V1, "Lcom/bytedance/android/livesdkapi/model/SubscriberJsEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e<T> implements Consumer<SubscriberJsEvent> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((SubscriberJsEvent) ZeusTransformUtils.preCheckCast(obj, SubscriberJsEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(SubscriberJsEvent subscriberJsEvent) {
            Map<String, Object> params = subscriberJsEvent.getParams();
            boolean a = l.a(params != null ? params.get("showGuide") : null, 1);
            if (SlideTaskWidget.this.b != a) {
                SlideTaskWidget.this.b = a;
                SlideTaskWidget.this.h = System.currentTimeMillis();
                SlideTaskWidget.this.e();
            }
            SlideTaskWidget slideTaskWidget = SlideTaskWidget.this;
            Map<String, Object> params2 = subscriberJsEvent.getParams();
            slideTaskWidget.c = l.a(params2 != null ? params2.get("showRemain") : null, 1);
        }
    }

    public SlideTaskWidget(List<com.bytedance.android.livesdk.l.a> list) {
        List<com.bytedance.android.livesdk.l.a> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(list2, "interceptorList");
        this.j = list2;
        this.e = h.a((Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.g = (com.bytedance.android.livesdk.l.a) ZeusTransformUtils.preCheckCast(new b(), com.bytedance.android.livesdk.l.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.h = Long.MAX_VALUE;
    }

    /* compiled from: SlideTaskWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/Handler;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends m implements Function0<Handler> {
        public static final c a = new c();

        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: SlideTaskWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Ljava/lang/Runnable;", "kotlin.jvm.PlatformType", "skippingToOtherRoom", "intercept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b implements com.bytedance.android.livesdk.l.a {
        b() {
        }

        public final boolean intercept(Runnable runnable, boolean z) {
            if (z) {
                return false;
            }
            if (SlideTaskWidget.this.l()) {
                return true;
            }
            return SlideTaskWidget.this.f();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a(Object[] objArr) {
        SlideTaskManager.CSJBoxCutTimeConfig f2;
        if (this.i || (f2 = SlideTaskManager.a.f()) == null) {
            return;
        }
        d().postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new d(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), f2.getSlideDelayShowTime() * 1000);
    }

    /* compiled from: SlideTaskWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "com/bytedance/android/livesdk/slideuptip/SlideTaskWidget$onInit$1$1"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SlideTaskWidget.this.k();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void b(Object[] objArr) {
        Observable registerJsEventSubscriber;
        Observable observeOn;
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = (iBrowserService == null || (registerJsEventSubscriber = iBrowserService.registerJsEventSubscriber("webcast_saas_glideTask_msg")) == null || (observeOn = registerJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) == null) ? null : observeOn.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        b();
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.f;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.f = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        this.b = false;
        this.c = false;
        this.d = false;
        this.h = Long.MAX_VALUE;
        c();
        d().removeCallbacksAndMessages("SlideTaskManager.token");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        d().removeCallbacksAndMessages("SlideTaskManager.token");
        if (m()) {
            long k = SlideTaskManager.a.k();
            if (k <= 1) {
                j();
            } else {
                d().postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new f(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "SlideTaskManager.token", k);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SlideTaskWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SlideTaskWidget.this.j();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean f() {
        if (!this.b || SlideTaskManager.a.a()) {
            return false;
        }
        SettingKey settingKey = LiveConfigSettingKeys.GLIDE_TASK_GUIDE_STYLE;
        l.b(settingKey, "LiveConfigSettingKeys.GLIDE_TASK_GUIDE_STYLE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (num == null || num.intValue() != 1 || System.currentTimeMillis() - this.h < SlideTaskManager.a.k()) {
            return false;
        }
        SettingKey settingKey2 = LiveConfigSettingKeys.GLIDE_TASK_GUIDE_SCHEMA;
        l.b(settingKey2, "LiveConfigSettingKeys.GLIDE_TASK_GUIDE_SCHEMA");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            return false;
        }
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrentRoom();
        if (currentRoom != null && currentRoom.isMediaRoom()) {
            return false;
        }
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.bx;
        l.b(cVar, "LivePluginProperties.GLIDE_TASK_GUIDE_SHOW_COUNT");
        Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (l.a(num2.intValue(), SlideTaskManager.a.l()) >= 0) {
            return false;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SettingKey settingKey3 = LiveConfigSettingKeys.GLIDE_TASK_GUIDE_SCHEMA;
            l.b(settingKey3, "LiveConfigSettingKeys.GLIDE_TASK_GUIDE_SCHEMA");
            liveService.handleSchema(context, Uri.parse((String) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.bx;
        l.b(cVar2, "LivePluginProperties.GLIDE_TASK_GUIDE_SHOW_COUNT");
        cVar2.setValue(Integer.valueOf(num2.intValue() + 1));
        SlideTaskManager.a.a(true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (m()) {
            com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
            l.b(aVar, "dataCenter");
            if (com.bytedance.android.live.core.utils.l.a(aVar, false, 1, (Object) null)) {
                com.bytedance.android.livesdk.b a2 = com.bytedance.android.livesdk.b_.a();
                l.b(a2, "DialogAndTipManager.getInstance()");
                if (!a2.d() && SlideTaskManager.a.i()) {
                    com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.bx;
                    l.b(cVar, "LivePluginProperties.GLIDE_TASK_GUIDE_SHOW_COUNT");
                    Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.bx;
                    l.b(cVar2, "LivePluginProperties.GLIDE_TASK_GUIDE_SHOW_COUNT");
                    cVar2.setValue(Integer.valueOf(num.intValue() + 1));
                    SlideTaskManager.a.a(true);
                    SlideTaskManager.a.a("tobsdk_livesdk_slide_task_guide_show");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        if (n()) {
            if (this.dataCenter != null) {
                com.bytedance.ies.sdk.widgets.a aVar = this.dataCenter;
                l.b(aVar, "dataCenter");
                if (!com.bytedance.android.live.core.utils.l.a(aVar, false, 1, (Object) null)) {
                    return;
                }
            }
            SlideTaskManager.a.b("tobsdk_livesdk_minus_time_hit");
            com.bytedance.android.livesdk.b a2 = com.bytedance.android.livesdk.b_.a();
            l.b(a2, "DialogAndTipManager.getInstance()");
            if (!a2.d() && SlideTaskManager.a.g()) {
                this.i = true;
                com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.bz;
                l.b(cVar, "LivePluginProperties.SLI…CUT_TIME_GUIDE_SHOW_COUNT");
                cVar.setValue(Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() + 1));
                SlideTaskManager.a.b("tobsdk_livesdk_slide_cut_time_guide_show");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean l() {
        if (!this.c || this.d) {
            return false;
        }
        SettingKey settingKey = LiveConfigSettingKeys.GLIDE_TASK_REMAIN_SCHEMA;
        l.b(settingKey, "LiveConfigSettingKeys.GLIDE_TASK_REMAIN_SCHEMA");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(settingKey.getValue(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            return false;
        }
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrentRoom();
        if (currentRoom != null && currentRoom.isMediaRoom()) {
            return false;
        }
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.by;
        l.b(cVar, "LivePluginProperties.GLIDE_TASK_REMAIN_SHOW_COUNT");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (l.a(num.intValue(), SlideTaskManager.a.m()) >= 0) {
            return false;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SettingKey settingKey2 = LiveConfigSettingKeys.GLIDE_TASK_REMAIN_SCHEMA;
            l.b(settingKey2, "LiveConfigSettingKeys.GLIDE_TASK_REMAIN_SCHEMA");
            liveService.handleSchema(context, Uri.parse((String) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
        com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.by;
        l.b(cVar2, "LivePluginProperties.GLIDE_TASK_REMAIN_SHOW_COUNT");
        cVar2.setValue(Integer.valueOf(num.intValue() + 1));
        this.d = true;
        return true;
    }

    private final boolean m() {
        if (!this.b || SlideTaskManager.a.a() || SlideTaskManager.a.b()) {
            return false;
        }
        SettingKey settingKey = LiveConfigSettingKeys.GLIDE_TASK_GUIDE_STYLE;
        l.b(settingKey, "LiveConfigSettingKeys.GLIDE_TASK_GUIDE_STYLE");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (num == null || num.intValue() != 2) {
            return false;
        }
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrentRoom();
        if (currentRoom != null && currentRoom.isMediaRoom()) {
            return false;
        }
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.bx;
        l.b(cVar, "LivePluginProperties.GLIDE_TASK_GUIDE_SHOW_COUNT");
        return l.a(((Number) ZeusTransformUtils.preCheckCast(cVar.getValue(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), SlideTaskManager.a.l()) < 0;
    }

    private final boolean n() {
        IService a2 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.live.room.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCurrentRoom();
        if (currentRoom != null && currentRoom.isMediaRoom()) {
            return false;
        }
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.bz;
        l.b(cVar, "LivePluginProperties.SLI…CUT_TIME_GUIDE_SHOW_COUNT");
        return l.a(((Number) ZeusTransformUtils.preCheckCast(cVar.getValue(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), 0) > 0;
    }

    public final void b() {
        if (this.j.contains(this.g)) {
            return;
        }
        this.j.add(0, this.g);
    }

    public final void c() {
        this.j.remove(this.g);
    }

    /* compiled from: SlideTaskWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/livesdk/slideuptip/SlideTaskWidget$Companion;", "", "()V", "DELAY_TASK_TOKEN", "", "RETAIN_GUIDE_STYLE", "", "SLIDE_GUIDE_STYLE", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
