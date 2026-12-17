package com.bytedance.android.livesdk.floatview;

import android.os.SystemClock;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: VideoFloatWindowViewLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u0000 +2\u00020\u0001:\u0001+B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J4\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0015\u001a\u0004\u0018\u00010\bJ\b\u0010\u0016\u001a\u00020\u0017H\u0002J(\u0010\u0018\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u0017J\u001e\u0010\u001a\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u001b\u001a\u00020\u000eJ\u001e\u0010\u001c\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u001e\u0010\u001d\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u001e\u001a\u00020\u000eJ(\u0010\u001f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u0017J\u0006\u0010 \u001a\u00020\u000eJ\u0006\u0010!\u001a\u00020\u000eJ&\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u00172\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010$\u001a\u00020\u000eJ\u001e\u0010%\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u0006\u0010&\u001a\u00020\u000eJ\u0006\u0010'\u001a\u00020\u000eJ\u0006\u0010(\u001a\u00020\u000eJ\u0010\u0010)\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowViewLogger;", "", "type", "", "(I)V", "mLastBackgroundTime", "", "mRequestPage", "", "mRoomMuteStartTime", "mRoomStartTime", "mTotalStoppedTime", "mType", "floatWindowViewMob", "", "eventName", "entity", "Lcom/bytedance/android/livesdkapi/model/InnerContextEntity;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "additionObj", "getRequestPage", "isLiveChatGuest", "", "logFloatRoomDuration", "isVertical", "logFloatRoomEndShow", "logFloatRoomMuteClose", "logFloatRoomMuteDuration", "logFloatRoomMuteOpen", "logFloatRoomMuteStart", "logFloatRoomPlay", "logFloatRoomReturn", "logFloatRoomStart", "logFloatWindowClose", "isAuto", "logFloatWindowMove", "logLiveShow", "logRoomBackground", "logRoomForeground", "reset", "setRequestPage", "requestPage", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.floatview.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoFloatWindowViewLogger {
    public static final a a = new a(null);
    private long b = -1;
    private long c = -1;
    private long d = -1;
    private long e;
    private String f;
    private String g;

    /* compiled from: VideoFloatWindowViewLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/floatview/VideoFloatWindowViewLogger$Companion;", "", "()V", "TYPE_IN", "", "TYPE_OUT", "checkNotInRoomWindow", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.floatview.n$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final boolean a(Room room) {
            if (room != null) {
                long id = room.getId();
                IService a = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
                kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
                Room currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom();
                if (currentRoom == null || id != currentRoom.getId()) {
                    return true;
                }
            }
            return false;
        }
    }

    public VideoFloatWindowViewLogger(int i) {
        this.f = "out";
        if (i == 1) {
            this.f = "in";
        } else {
            this.f = "out";
        }
    }

    public final void a(String str) {
        this.g = str;
    }

    /* renamed from: a, reason: from getter */
    public final String getG() {
        return this.g;
    }

    public final void b() {
        if (this.b == -1) {
            return;
        }
        this.d = SystemClock.elapsedRealtime();
    }

    public final void c() {
        if (this.d == -1) {
            return;
        }
        this.e += SystemClock.elapsedRealtime() - this.d;
    }

    public final void d() {
        this.b = SystemClock.elapsedRealtime();
    }

    public final void e() {
        this.c = SystemClock.elapsedRealtime();
    }

    public final void a(InnerContextEntity innerContextEntity, Room room) {
        if (a.a(room)) {
            a(this, "live_show", innerContextEntity, room, null, 8, null);
        }
    }

    public final void a(InnerContextEntity innerContextEntity, Room room, boolean z) {
        if (a.a(room)) {
            a(this, "mini_window_live_play", innerContextEntity, room, null, 8, null);
            return;
        }
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 8) || com.bytedance.android.live.liveinteract.api.l.b(linkMode, 32)) {
            hashMap.put("interact_function", "chat_room");
            if (i()) {
                hashMap.put("user_type", "connection_user");
            } else {
                hashMap.put("user_type", "live_user");
            }
        }
        hashMap.put("room_orientation", z ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        a2.a("mini_window_live_play", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n(this.f, this.g), Room.class});
    }

    public final void b(InnerContextEntity innerContextEntity, Room room) {
        if (a.a(room)) {
            a(this, "mini_window_silent", innerContextEntity, room, null, 8, null);
            return;
        }
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 8) || com.bytedance.android.live.liveinteract.api.l.b(linkMode, 32)) {
            hashMap.put("interact_function", "chat_room");
            if (i()) {
                hashMap.put("user_type", "connection_user");
            } else {
                hashMap.put("user_type", "live_user");
            }
        }
        a2.a("mini_window_silent", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n(this.f, this.g), Room.class});
    }

    public final void f() {
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 8) || com.bytedance.android.live.liveinteract.api.l.b(linkMode, 32)) {
            hashMap.put("interact_function", "chat_room");
            if (i()) {
                hashMap.put("user_type", "connection_user");
            } else {
                hashMap.put("user_type", "live_user");
            }
        }
        a2.a("livesdk_mini_window_silent_close", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n(this.f, this.g), Room.class});
    }

    public final void b(InnerContextEntity innerContextEntity, Room room, boolean z) {
        if (this.b == -1) {
            return;
        }
        long elapsedRealtime = (SystemClock.elapsedRealtime() - this.b) - this.e;
        this.b = -1L;
        if (a.a(room)) {
            a("mini_window_live_duration", innerContextEntity, room, new com.bytedance.android.livesdk.log.model.l(elapsedRealtime));
            return;
        }
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 8) || com.bytedance.android.live.liveinteract.api.l.b(linkMode, 32)) {
            hashMap.put("interact_function", "chat_room");
            if (i()) {
                hashMap.put("user_type", "connection_user");
            } else {
                hashMap.put("user_type", "live_user");
            }
        }
        hashMap.put("room_orientation", z ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        a2.a("mini_window_live_duration", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.log.model.l(elapsedRealtime), new com.bytedance.android.livesdk.u.c.n(this.f, this.g), Room.class});
    }

    public final void c(InnerContextEntity innerContextEntity, Room room) {
        if (this.c == -1) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.c;
        this.c = -1L;
        if (a.a(room)) {
            a("mini_window_silent_live_duration", innerContextEntity, room, new com.bytedance.android.livesdk.log.model.l(elapsedRealtime));
            return;
        }
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 8) || com.bytedance.android.live.liveinteract.api.l.b(linkMode, 32)) {
            hashMap.put("interact_function", "chat_room");
            if (i()) {
                hashMap.put("user_type", "connection_user");
            } else {
                hashMap.put("user_type", "live_user");
            }
        }
        a2.a("mini_window_silent_live_duration", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.log.model.l(elapsedRealtime), new com.bytedance.android.livesdk.u.c.n(this.f, this.g), Room.class});
    }

    public final void d(InnerContextEntity innerContextEntity, Room room) {
        if (a.a(room)) {
            a(this, "mini_window_finish_show", innerContextEntity, room, null, 8, null);
        } else {
            com.bytedance.android.livesdk.log.h.a().a("mini_window_finish_show", (Map) null, new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n(this.f, this.g), Room.class});
        }
    }

    public final void g() {
        com.bytedance.android.livesdk.log.h.a().a("mini_window_back_to_app", (Map) null, new Object[]{new s().b("live_view").a("live_detail"), new com.bytedance.android.livesdk.u.c.n(this.f, this.g), Room.class});
    }

    public static /* synthetic */ void a(VideoFloatWindowViewLogger videoFloatWindowViewLogger, boolean z, InnerContextEntity innerContextEntity, Room room, int i, Object obj) {
        if ((i & 2) != 0) {
            innerContextEntity = (InnerContextEntity) ZeusTransformUtils.preCheckCast((Object) null, InnerContextEntity.class, "com.byted.broadcast.lite");
        }
        if ((i & 4) != 0) {
            room = (Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite");
        }
        videoFloatWindowViewLogger.a(z, innerContextEntity, room);
    }

    public final void a(boolean z, InnerContextEntity innerContextEntity, Room room) {
        if (a.a(room)) {
            a(this, "livesdk_mini_window_close", innerContextEntity, room, null, 8, null);
            return;
        }
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        HashMap hashMap = new HashMap();
        hashMap.put("is_auto", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 8) || com.bytedance.android.live.liveinteract.api.l.b(linkMode, 32)) {
            hashMap.put("interact_function", "chat_room");
            if (i()) {
                hashMap.put("user_type", "connection_user");
            } else {
                hashMap.put("user_type", "live_user");
            }
        }
        a2.a("livesdk_mini_window_close", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new s().b("live_view").a("live_detail").g("click"), new com.bytedance.android.livesdk.u.c.n(this.f, this.g), Room.class});
    }

    public final void h() {
        this.b = -1L;
        this.c = -1L;
        this.d = -1L;
        this.e = 0L;
    }

    private final boolean i() {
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

    static /* synthetic */ void a(VideoFloatWindowViewLogger videoFloatWindowViewLogger, String str, InnerContextEntity innerContextEntity, Room room, Object obj, int i, Object obj2) {
        if ((i & 2) != 0) {
            innerContextEntity = (InnerContextEntity) ZeusTransformUtils.preCheckCast((Object) null, InnerContextEntity.class, "com.byted.broadcast.lite");
        }
        if ((i & 4) != 0) {
            room = (Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite");
        }
        if ((i & 8) != 0) {
            obj = null;
        }
        videoFloatWindowViewLogger.a(str, innerContextEntity, room, obj);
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
        a2.a(str, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{new com.bytedance.android.livesdk.u.c.n(this.f, this.g), room, obj});
    }
}
