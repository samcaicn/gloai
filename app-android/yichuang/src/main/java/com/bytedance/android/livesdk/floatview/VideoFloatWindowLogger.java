package com.bytedance.android.livesdk.floatview;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: VideoFloatWindowLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\f\u001a\u00020\rH\u0002J0\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u0011\u001a\u00020\u0004J\u0006\u0010\u0012\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\u0004J\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006J\u0006\u0010\u0016\u001a\u00020\u0004J\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\u0004J\u0006\u0010\u0019\u001a\u00020\u0004¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowLogger;", "", "()V", "floatWindowMob", "", "eventName", "", "entity", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "additionObj", "isLiveChatGuest", "", "logFloatRoomReturnFull", "type", "requestPage", "logFloatWindowGuideDialogCancel", "logFloatWindowGuideDialogShow", "logFloatWindowMove", "logFloatWindowSettingClose", "logFloatWindowSettingOpen", "logFloatWindowStatus", "logLiveBackground", "logPlaySettingClick", "logPlaySettingShow", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoFloatWindowLogger {
    public static final a a = new a(null);
    private static final kotlin.g b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));

    public static final VideoFloatWindowLogger i() {
        return a.a();
    }

    /* compiled from: VideoFloatWindowLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowLogger$Companion;", "", "()V", "instance", "Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowLogger;", "instance$annotations", "getInstance", "()Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowLogger;", "instance$delegate", "Lkotlin/Lazy;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public final VideoFloatWindowLogger a() {
            kotlin.g gVar = VideoFloatWindowLogger.b;
            a aVar = VideoFloatWindowLogger.a;
            return (VideoFloatWindowLogger) ZeusTransformUtils.preCheckCast(gVar.a(), VideoFloatWindowLogger.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    private VideoFloatWindowLogger() {
    }

    public /* synthetic */ VideoFloatWindowLogger(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: VideoFloatWindowLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowLogger;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<VideoFloatWindowLogger> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final VideoFloatWindowLogger invoke() {
            return new VideoFloatWindowLogger(null);
        }
    }

    public final void a() {
        com.bytedance.android.livesdk.log.h.a().a("mini_window_setting_show", (Map) null, new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n("out", ""), Room.class});
    }

    public final void b() {
        com.bytedance.android.livesdk.log.h.a().a("livesdk_mini_window_setting_click", (Map) null, new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n("out", ""), Room.class});
    }

    public final void c() {
        com.bytedance.android.livesdk.log.h.a().a("mini_window_guide_show", (Map) null, new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n("out", ""), Room.class});
    }

    public final void d() {
        com.bytedance.android.livesdk.log.h.a().a("mini_window_guide_cancel", (Map) null, new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n("out", ""), Room.class});
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "requestPage");
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        hashMap.put("request_page", str);
        a2.a("mini_window_setting_open", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n("out", ""), Room.class});
    }

    public final void e() {
        String str;
        boolean z = VideoFloatWindowHelper.a.a((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) || VideoFloatWindowHelper.a.i();
        if (z) {
            str = "";
        } else {
            str = !com.bytedance.android.livesdk.floatwindow.h.a((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) ? "system" : "";
            kotlin.jvm.internal.l.b(com.bytedance.android.livesdk.ao.b.co, "LivePluginProperties.LIVE_FLOAT_WINDOW_OPEN");
            if (!kotlin.jvm.internal.l.a((Boolean) ZeusTransformUtils.preCheckCast(r6.getValue(), Boolean.class, "com.byted.broadcast.lite"), true)) {
                str = "app";
            }
        }
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        hashMap.put("status", z ? "open" : "close");
        hashMap.put("reason", str);
        a2.a("mini_window_status", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n("out", ""), Room.class});
    }

    public final void b(String str) {
        kotlin.jvm.internal.l.d(str, "requestPage");
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        hashMap.put("request_page", str);
        a2.a("mini_window_setting_close", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n("out", ""), Room.class});
    }

    public final void f() {
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        if (VideoFloatWindowHelper.a.a((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) || VideoFloatWindowHelper.a.j()) {
            hashMap.put("switch_type", "mini_window");
        } else {
            hashMap.put("switch_type", "normal");
        }
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 8) || com.bytedance.android.live.liveinteract.api.l.b(linkMode, 32)) {
            hashMap.put("interact_function", "chat_room");
            if (j()) {
                hashMap.put("user_type", "connection_user");
            } else {
                hashMap.put("user_type", "live_user");
            }
        }
        boolean j = VideoFloatWindowHelper.a.j();
        String str = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        if (j) {
            if (!VideoFloatWindowHelper.a.i()) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            hashMap.put("is_valid", str);
        } else {
            if (!VideoFloatWindowHelper.a.a((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                str = IHostAction.IBeautyValueChangeService.GENDER_MALE;
            }
            hashMap.put("is_valid", str);
        }
        IService a4 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a4, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(ar.a.a(currentRoom), Map.class, "com.byted.broadcast.lite"));
        }
        hashMap.put("network_type", com.bytedance.android.livesdk.log.h.c());
        IService a5 = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a5, "ServiceManager.getServic…IRoomService::class.java)");
        Room currentRoom2 = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a5, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom2 != null) {
            hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(ar.a.a(currentRoom2), Map.class, "com.byted.broadcast.lite"));
        }
        a2.a("live_exit_backgroud", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n("out", ""), Room.class});
    }

    public final void g() {
        com.bytedance.android.livesdk.log.h.a().a("livesdk_mini_window_move", (Map) null, new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n("out", ""), Room.class});
    }

    public static /* synthetic */ void a(VideoFloatWindowLogger videoFloatWindowLogger, String str, String str2, InnerContextEntity innerContextEntity, Room room, int i, Object obj) {
        if ((i & 4) != 0) {
            innerContextEntity = (InnerContextEntity) ZeusTransformUtils.preCheckCast((Object) null, InnerContextEntity.class, "com.byted.broadcast.lite");
        }
        if ((i & 8) != 0) {
            room = (Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite");
        }
        videoFloatWindowLogger.a(str, str2, innerContextEntity, room);
    }

    public final void a(String str, String str2, InnerContextEntity innerContextEntity, Room room) {
        kotlin.jvm.internal.l.d(str, "type");
        if (VideoFloatWindowViewLogger.a.a(room)) {
            a("mini_window_return_full", innerContextEntity, room, new com.bytedance.android.livesdk.u.c.n(str, str2));
            return;
        }
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 8) || com.bytedance.android.live.liveinteract.api.l.b(linkMode, 32)) {
            hashMap.put("interact_function", "chat_room");
            if (j()) {
                hashMap.put("user_type", "connection_user");
            } else {
                hashMap.put("user_type", "live_user");
            }
        }
        a2.a("mini_window_return_full", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n(str, str2), Room.class});
    }

    private final boolean j() {
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        if (!((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getVideoTalkService().a(false, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
            IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
            kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
            if (!((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getAudioTalkService().a(false, ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b())) {
                return false;
            }
        }
        return true;
    }

    private final void a(String str, InnerContextEntity innerContextEntity, Room room, Object obj) {
        HashMap mobParams;
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        hashMap.put("enter_from_merge", "order_center");
        hashMap.put("enter_method", "live_product_card");
        hashMap.put("action_type", "click");
        if (innerContextEntity != null && (mobParams = innerContextEntity.getMobParams()) != null) {
            hashMap.putAll((Map) ZeusTransformUtils.preCheckCast(mobParams, Map.class, "com.byted.broadcast.lite"));
        }
        a2.a(str, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{room, obj});
    }
}
