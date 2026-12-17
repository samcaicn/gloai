package com.bytedance.android.live.liveinteract.voicechat.match;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.u.ChatMatchLogger.i;
import com.bytedance.android.livesdk.u.ChatMatchLogger.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: ChatMatchLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\\ChatMatchLogger\u0002\n\u0002\u0010\u000b\n\u0002\\ChatMatchLogger\t\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\\ChatMatchLogger\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\\ChatMatchLogger\\ChatMatchLogger\u0002\u0010\n\u001a\u00020\u000bJ \u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\\ChatMatchLogger\\ChatMatchLogger\u0002\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0011\u001a\u00020\u00062\\ChatMatchLogger\\ChatMatchLogger\u0002\u0010\u0012\u001a\u00020\u000bR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchLogger;", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "logCancel", "", "matchType", "", "cancelType", "isCityMatch", "", "logMatchFail", "failReason", "logMatchShakeSettingSwitch", "status", "logShow", "logStartMatch", "rematch", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ChatMatchLogger {
    public static final a a = new a(null);
    private Room ChatMatchLogger;

    public ChatMatchLogger(Room room) {
        w<Room> a2;
        this.ChatMatchLogger = room;
        if (room == null) {
            RoomContext a3 = RoomContext.a.a(RoomContext.ChatMatchLogger, null, 0L, 3, null);
            this.ChatMatchLogger = (a3 == null || (a2 = a3.a()) == null) ? null : (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite");
        }
    }

    public final void a(String str) {
        q<Boolean> h;
        l.d(str, "matchType");
        HashMap hashMap = new HashMap();
        Room room = this.ChatMatchLogger;
        if (room != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
        }
        IService a2 = e.a(IInteractService.class);
        l.ChatMatchLogger(a2, "ServiceManager.getServic…eractService::class.java)");
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", ChatMatchWidget.ChatMatchLogger.a());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("match_type", str);
        if (a.ChatMatchLogger()) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_homepage_fresh", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        RoomContext a3 = RoomContext.a.a(RoomContext.ChatMatchLogger, null, 0L, 3, null);
        map.put("user_type", (a3 == null || (h = a3.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? "user" : "anchor");
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Room room2 = this.ChatMatchLogger;
        TalkRoomLogUtils.a((Map<String, String>) map2, room2 != null ? room2.getRequestId() : null);
        h.a().a("livesdk_connection_match_icon_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{this.ChatMatchLogger, s.class});
    }

    public final void a(String str, String str2, boolean z) {
        q<Boolean> h;
        l.d(str, "matchType");
        l.d(str2, "cancelType");
        HashMap hashMap = new HashMap();
        Room room = this.ChatMatchLogger;
        if (room != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
        }
        IService a2 = e.a(IInteractService.class);
        l.ChatMatchLogger(a2, "ServiceManager.getServic…eractService::class.java)");
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", ChatMatchWidget.ChatMatchLogger.a());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("match_type", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("cancel_type", str2);
        if (z) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_homepage_fresh", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("match_enter_from", a.c());
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        RoomContext a3 = RoomContext.a.a(RoomContext.ChatMatchLogger, null, 0L, 3, null);
        map.put("user_type", (a3 == null || (h = a3.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? "user" : "anchor");
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Room room2 = this.ChatMatchLogger;
        TalkRoomLogUtils.a((Map<String, String>) map2, room2 != null ? room2.getRequestId() : null);
        h.a().a("livesdk_connection_match_cancel", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{this.ChatMatchLogger, s.class});
    }

    public static /* synthetic */ void a(ChatMatchLogger chatMatchLogger, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        chatMatchLogger.a(z);
    }

    public final void a(boolean z) {
        q<Boolean> h;
        HashMap hashMap = new HashMap();
        Room room = this.ChatMatchLogger;
        if (room != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
        }
        IService a2 = e.a(IInteractService.class);
        l.ChatMatchLogger(a2, "ServiceManager.getServic…eractService::class.java)");
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", ChatMatchWidget.ChatMatchLogger.a());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("match_type", (z ? com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.c : com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.ChatMatchLogger).a());
        if (a.ChatMatchLogger()) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_homepage_fresh", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        RoomContext a3 = RoomContext.a.a(RoomContext.ChatMatchLogger, null, 0L, 3, null);
        map.put("user_type", (a3 == null || (h = a3.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? "user" : "anchor");
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Room room2 = this.ChatMatchLogger;
        TalkRoomLogUtils.a((Map<String, String>) map2, room2 != null ? room2.getRequestId() : null);
        h.a().a("livesdk_connection_match_icon_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{this.ChatMatchLogger, s.class});
    }

    public final void ChatMatchLogger(String str, String str2, boolean z) {
        q<Boolean> h;
        l.d(str, "matchType");
        l.d(str2, "failReason");
        HashMap hashMap = new HashMap();
        Room room = this.ChatMatchLogger;
        if (room != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
        }
        IService a2 = e.a(IInteractService.class);
        l.ChatMatchLogger(a2, "ServiceManager.getServic…eractService::class.java)");
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("fail_reason", str2);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", ChatMatchWidget.ChatMatchLogger.a());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("match_type", str);
        if (z) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_homepage_fresh", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("match_enter_from", a.c());
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        RoomContext a3 = RoomContext.a.a(RoomContext.ChatMatchLogger, null, 0L, 3, null);
        map.put("user_type", (a3 == null || (h = a3.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? "user" : "anchor");
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Room room2 = this.ChatMatchLogger;
        TalkRoomLogUtils.a((Map<String, String>) map2, room2 != null ? room2.getRequestId() : null);
        h.a().a("livesdk_connection_match_fail", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{this.ChatMatchLogger, s.class});
    }

    public final void ChatMatchLogger(boolean z) {
        HashMap hashMap = new HashMap();
        Room room = this.ChatMatchLogger;
        if (room != null) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
        }
        IService a2 = e.a(IInteractService.class);
        l.ChatMatchLogger(a2, "ServiceManager.getServic…eractService::class.java)");
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("switch_status", z ? "on" : "off");
        h.a().a("livesdk_guest_connection_shake_settings", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{this.ChatMatchLogger, s.class});
    }

    /* compiled from: ChatMatchLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\\ChatMatchLogger\u0002\n\u0002\u0010\u000e\n\u0002\\ChatMatchLogger\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\\ChatMatchLogger\n\u0000\n\u0002\u0010\u000b\n\u0002\\ChatMatchLogger\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\ChatMatchLogger\u0003\n\u0002\u0010\t\n\u0000\\ChatMatchLogger\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\\ChatMatchLogger\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0004J!\u0010\\ChatMatchLogger\u001a\u00020\t2\\ChatMatchLogger\u0010\n\u001a\u0004\u0018\u00010\u000b2\\ChatMatchLogger\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0004J\u0006\u0010\u0010\u001a\u00020\rJ$\u0010\u0011\u001a\u00020\u00122\\ChatMatchLogger\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\n\u001a\u00020\u00042\\ChatMatchLogger\\ChatMatchLogger\u0002\u0010\u0015\u001a\u00020\rH\u0007J,\u0010\u0016\u001a\u00020\u00122\\ChatMatchLogger\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\\ChatMatchLogger\\ChatMatchLogger\u0002\u0010\u0015\u001a\u00020\rH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/live/liveinteract/voicechat/match/ChatMatchLogger$Companion;", "", "()V", "HOMEPAGE_REFRESH", "", "LIVE_DETAIL", "LIVE_OUTSIDE", "getMatchEnterFrom", "getMatchType", "Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkMatchType;", "matchType", "", "rematch", "", "(Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/bytedance/android/live/liveinteract/api/chatroom/model/LinkMatchType;", "getPreviousPage", "isFromCityScene", "logMatchApplySuccess", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "isCityMatch", "logMatchResultSuccess", "duration", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public final boolean ChatMatchLogger() {
            return false;
        }

        public final String c() {
            return "live_detail";
        }

        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public static /* synthetic */ void a(a aVar, Room room, String str, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                z = false;
            }
            aVar.a(room, str, z);
        }

        @JvmStatic
        public final void a(Room room, String str, boolean z) {
            q<Boolean> h;
            l.d(str, "matchType");
            HashMap hashMap = new HashMap();
            if (room != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
            }
            IService a = e.a(IInteractService.class);
            l.ChatMatchLogger(a, "ServiceManager.getServic…eractService::class.java)");
            TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", ChatMatchWidget.ChatMatchLogger.a());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("match_type", str);
            if (z) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_homepage_fresh", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("match_enter_from", ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).c());
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            RoomContext a2 = RoomContext.a.a(RoomContext.ChatMatchLogger, null, 0L, 3, null);
            map.put("user_type", (a2 == null || (h = a2.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? "user" : "anchor");
            TalkRoomLogUtils.a((Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), room != null ? room.getRequestId() : null);
            h.a().a("livesdk_connection_match_apply", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{room, s.class});
        }

        @JvmStatic
        public final void a(Room room, String str, long j, boolean z) {
            q<Boolean> h;
            l.d(str, "matchType");
            HashMap hashMap = new HashMap();
            if (room != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", room.isLiveTypeAudio() ? "voice_live" : "video_live");
            }
            IService a = e.a(IInteractService.class);
            l.ChatMatchLogger(a, "ServiceManager.getServic…eractService::class.java)");
            TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", ChatMatchWidget.ChatMatchLogger.a());
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("match_type", str);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf(j));
            if (z) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_homepage_fresh", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
            }
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("match_enter_from", ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).c());
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            RoomContext a2 = RoomContext.a.a(RoomContext.ChatMatchLogger, null, 0L, 3, null);
            map.put("user_type", (a2 == null || (h = a2.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? "user" : "anchor");
            TalkRoomLogUtils.a((Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), room != null ? room.getRequestId() : null);
            h.a().a("livesdk_connection_match_success", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{room, s.class});
        }

        @JvmStatic
        public final com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c a(Integer num, Boolean bool) {
            if (num != null && num.intValue() == 0) {
                return l.a(bool, true) ? com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.c : com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.ChatMatchLogger;
            }
            if (num != null && num.intValue() == 1) {
                return l.a(bool, true) ? com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.e : com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.d;
            }
            return com.bytedance.android.live.liveinteract.api.ChatMatchLogger.c.c.a;
        }

        public final String a() {
            i a = h.a().a(s.class);
            if (a == null || !ZeusTransformUtils.instanceOf(a, t.class)) {
                return "";
            }
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(((t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite")).ChatMatchLogger(), CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || charSequence.length() == 0) {
                return "";
            }
            String ChatMatchLogger = ((t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite")).ChatMatchLogger();
            l.ChatMatchLogger(ChatMatchLogger, "it.previousPage");
            return ChatMatchLogger;
        }
    }
}
