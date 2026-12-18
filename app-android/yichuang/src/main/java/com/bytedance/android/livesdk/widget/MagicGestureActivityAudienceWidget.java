package com.bytedance.android.livesdk.widget;

import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.MotionEvent;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: MagicGestureActivityAudienceWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u000b\u0018\u0000 32\u00020\u0001:\u000234B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0013H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002J \u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000eH\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0013H\u0002J\u000e\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0013H\u0002J\u0010\u0010%\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0013H\u0002J\u0006\u0010&\u001a\u00020\u0010J\u001f\u0010'\u001a\u00020\u00102\u0010\u0010(\u001a\f\u0012\u0006\b\u0001\u0012\u00020*\u0018\u00010)H\u0016¢\u0006\u0002\u0010+J\u001f\u0010,\u001a\u00020\u00102\u0010\u0010(\u001a\f\u0012\u0006\b\u0001\u0012\u00020*\u0018\u00010)H\u0016¢\u0006\u0002\u0010+J\b\u0010-\u001a\u00020\u0010H\u0016J\u001e\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u000eJ\u0010\u00101\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u0006H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/bytedance/android/livesdk/widget/MagicGestureActivityAudienceWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "()V", "clearMagicClickRectSubscriber", "Lio/reactivex/disposables/Disposable;", "effectId", "", "mGestureDetectLayout", "Lcom/bytedance/android/livesdk/widget/GestureDetectLayout;", "mMagicClickRect", "Landroid/graphics/Rect;", "mMagicGestureData", "Lcom/bytedance/android/livesdk/widget/MagicGestureActivityAudienceWidget$MagicGestureActivityData;", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "autoClearMagicClickRect", "", "clearMagicClickRect", "getLinkMicVideoHeight", "", "getLinkMicVideoMarginTop", "getLinkMicVideoWidth", "getMultiLinkVideoHeight", "getMultiLinkVideoMarginTop", "getMultiLinkVideoWidth", "initMagicValue", "magicJson", "Lorg/json/JSONObject;", "mGestureDetectLayoutTemp", "room", "isFullVideo", "", "linkMode", "isMagicClick", "e", "Landroid/view/MotionEvent;", "isMultiAnchorLink", "isVideoInteract", "magicActivity", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "processMagicData", "sei", "gestureDetectLayout", "reportLog", "eventName", "Companion", "MagicGestureActivityData", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MagicGestureActivityAudienceWidget extends LiveRecyclableWidget {
    public static final a a = new a(null);
    private Rect b;
    private GestureDetectLayout c;
    private Room d;
    private final b e = new b();
    private String f;
    private Disposable g;

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a(Object[] objArr) {
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void b(Object[] objArr) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MagicGestureActivityAudienceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Consumer<Long> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Long l) {
            com.bytedance.android.live.core.b_.a.e("MagicGestureActivityAudienceWidget", "autoClearMagicClickRect is running ");
            MagicGestureActivityAudienceWidget.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MagicGestureActivityAudienceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            com.bytedance.android.live.core.b_.a.e("MagicGestureActivityAudienceWidget", th.getMessage());
        }
    }

    /* compiled from: MagicGestureActivityAudienceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/widget/MagicGestureActivityAudienceWidget$Companion;", "", "()V", "CLEAR_MAGIC_CLICK_RECT_DURATION", "", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.LiveRecyclableWidget
    public void a_() {
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x01ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01af A[Catch: Exception -> 0x01d0, TryCatch #0 {Exception -> 0x01d0, blocks: (B:3:0x0013, B:5:0x0020, B:7:0x0040, B:9:0x0072, B:12:0x007a, B:14:0x0080, B:16:0x0085, B:18:0x0091, B:19:0x0094, B:21:0x00a6, B:23:0x00b0, B:24:0x00b3, B:25:0x0193, B:29:0x01af, B:33:0x0101, B:35:0x0107, B:37:0x0112, B:39:0x011d, B:40:0x0126, B:41:0x0122, B:42:0x0117, B:43:0x010c, B:44:0x01c0, B:46:0x01c9, B:47:0x01cc), top: B:2:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.lang.String r8, com.bytedance.android.livesdk.widget.GestureDetectLayout r9, com.bytedance.android.livesdkapi.depend.model.live.Room r10) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.MagicGestureActivityAudienceWidget.a(java.lang.String, com.bytedance.android.livesdk.widget.GestureDetectLayout, com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    private final void c() {
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = Observable.timer(6000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        com.bytedance.android.live.core.b_.a.e("MagicGestureActivityAudienceWidget", "clearMagicClickRect is running ");
        this.b = (Rect) ZeusTransformUtils.preCheckCast((Object) null, Rect.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final boolean a(int i) {
        return com.bytedance.android.live.liveinteract.api.l.b(i, 4);
    }

    private final boolean b(int i) {
        if (com.bytedance.android.live.liveinteract.api.l.b(i, 64)) {
            IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
            if (((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getMultiAnchorLinkNum() == 2) {
                return true;
            }
        }
        return false;
    }

    private final boolean c(int i) {
        return i == 0 || com.bytedance.android.live.liveinteract.api.l.b(i, 2);
    }

    public final boolean a(MotionEvent motionEvent) {
        kotlin.jvm.internal.l.d(motionEvent, "e");
        Rect rect = this.b;
        if (rect != null) {
            return rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return false;
    }

    public final void b() {
        com.bytedance.android.live.core.b_.a.e("MagicGestureActivityAudienceWidget", "magicActivity is running ");
        if (this.e.getB() == 1 || this.e.getB() == 2) {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                liveService.handleSchema((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Uri.parse(this.e.getA()));
            }
            a("livesdk_activity_gesture_click");
        }
    }

    private final int e() {
        com.bytedance.android.live.liveinteract.api.f linkCrossRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).linkCrossRoomWidget();
        kotlin.jvm.internal.l.b(linkCrossRoomWidget, "ServiceManager.getServic…va).linkCrossRoomWidget()");
        return linkCrossRoomWidget.a();
    }

    private final int f() {
        com.bytedance.android.live.liveinteract.api.f linkCrossRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).linkCrossRoomWidget();
        kotlin.jvm.internal.l.b(linkCrossRoomWidget, "ServiceManager.getServic…va).linkCrossRoomWidget()");
        return linkCrossRoomWidget.b();
    }

    private final int j() {
        com.bytedance.android.live.liveinteract.api.f linkCrossRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).linkCrossRoomWidget();
        kotlin.jvm.internal.l.b(linkCrossRoomWidget, "ServiceManager.getServic…va).linkCrossRoomWidget()");
        return linkCrossRoomWidget.c();
    }

    private final int k() {
        com.bytedance.android.live.liveinteract.api.g multiAnchorLinkRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).multiAnchorLinkRoomWidget();
        kotlin.jvm.internal.l.b(multiAnchorLinkRoomWidget, "ServiceManager.getServic…ltiAnchorLinkRoomWidget()");
        return multiAnchorLinkRoomWidget.a();
    }

    private final int l() {
        com.bytedance.android.live.liveinteract.api.g multiAnchorLinkRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).multiAnchorLinkRoomWidget();
        kotlin.jvm.internal.l.b(multiAnchorLinkRoomWidget, "ServiceManager.getServic…ltiAnchorLinkRoomWidget()");
        return multiAnchorLinkRoomWidget.b();
    }

    private final int m() {
        com.bytedance.android.live.liveinteract.api.g multiAnchorLinkRoomWidget = ((IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).multiAnchorLinkRoomWidget();
        kotlin.jvm.internal.l.b(multiAnchorLinkRoomWidget, "ServiceManager.getServic…ltiAnchorLinkRoomWidget()");
        return multiAnchorLinkRoomWidget.c();
    }

    private final void a(JSONObject jSONObject, GestureDetectLayout gestureDetectLayout, Room room) {
        b bVar = this.e;
        String optString = jSONObject.optString("effect_id");
        kotlin.jvm.internal.l.b(optString, "magicJson.optString(\"effect_id\")");
        bVar.b(optString);
        this.e.a(jSONObject.optInt("action_type"));
        b bVar2 = this.e;
        String optString2 = jSONObject.optString("action_schema");
        kotlin.jvm.internal.l.b(optString2, "magicJson.optString(\"action_schema\")");
        bVar2.a(optString2);
        this.e.a(jSONObject.optDouble("point_x", 0.0d));
        this.e.b(jSONObject.optDouble("point_y", 0.0d));
        this.e.b(jSONObject.optInt("radius", 0));
        this.e.a(jSONObject.optLong("anchor_id"));
        this.c = gestureDetectLayout;
        this.d = room;
    }

    private final void a(String str) {
        com.bytedance.android.live.base.model.user.h author;
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        map.put(Api.KEY_USER_ID, ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b().toString());
        Room room = this.d;
        map.put("anchor_id", String.valueOf((room == null || (author = room.author()) == null) ? null : author.getId()));
        Room room2 = this.d;
        map.put(IPerformanceManager.Params.room_id, String.valueOf(room2 != null ? Long.valueOf(room2.getId()) : null));
        map.put("gesture_id", this.e.getF());
        com.bytedance.android.livesdk.log.h.a().a(str, map, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MagicGestureActivityAudienceWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR\u001a\u0010!\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014¨\u0006$"}, d2 = {"Lcom/bytedance/android/livesdk/widget/MagicGestureActivityAudienceWidget$MagicGestureActivityData;", "", "()V", "anchorId", "", "getAnchorId", "()J", "setAnchorId", "(J)V", "mActionSchema", "", "getMActionSchema", "()Ljava/lang/String;", "setMActionSchema", "(Ljava/lang/String;)V", "mActionType", "", "getMActionType", "()I", "setMActionType", "(I)V", "mGestureId", "getMGestureId", "setMGestureId", "mPointX", "", "getMPointX", "()D", "setMPointX", "(D)V", "mPointY", "getMPointY", "setMPointY", "mRadius", "getMRadius", "setMRadius", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b {
        private int b;
        private double c;
        private double d;
        private int e;
        private long g;
        private String a = "";
        private String f = "";

        /* renamed from: a, reason: from getter */
        public final String getA() {
            return this.a;
        }

        public final void a(String str) {
            kotlin.jvm.internal.l.d(str, "<set-?>");
            this.a = str;
        }

        public final void a(int i) {
            this.b = i;
        }

        /* renamed from: b, reason: from getter */
        public final int getB() {
            return this.b;
        }

        public final void a(double d) {
            this.c = d;
        }

        /* renamed from: c, reason: from getter */
        public final double getC() {
            return this.c;
        }

        public final void b(double d) {
            this.d = d;
        }

        /* renamed from: d, reason: from getter */
        public final double getD() {
            return this.d;
        }

        public final void b(int i) {
            this.e = i;
        }

        /* renamed from: e, reason: from getter */
        public final int getE() {
            return this.e;
        }

        public final void b(String str) {
            kotlin.jvm.internal.l.d(str, "<set-?>");
            this.f = str;
        }

        /* renamed from: f, reason: from getter */
        public final String getF() {
            return this.f;
        }

        public final void a(long j) {
            this.g = j;
        }
    }
}
