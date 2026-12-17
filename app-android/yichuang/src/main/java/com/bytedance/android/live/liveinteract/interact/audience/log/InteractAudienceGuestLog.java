package com.bytedance.android.live.liveinteract.interact.audience.log;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.linkpk.d;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a;
import com.bytedance.android.live.liveinteract.plantform.a.e;
import com.bytedance.android.live.liveinteract.plantform.a.g;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.match.ChatMatchLogger;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdk.chatroom.model.c;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractAudienceGuestLog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u00020\u00042\"\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\t\u001a\u00020\nH\u0002J6\u0010\u000b\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\bH\u0002J\u0016\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u0014\u001a\u00020\u0004J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0007J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0007J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0007J\u0006\u0010\u001b\u001a\u00020\u0004J\u0016\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007J\b\u0010\u001f\u001a\u00020 H\u0002J\u0016\u0010!\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\"\u001a\u00020 J\u000e\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020%J\u0006\u0010&\u001a\u00020\u0004J0\u0010'\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010(\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010$\u001a\u00020%2\u0006\u0010)\u001a\u00020%J\u0006\u0010*\u001a\u00020\u0004J\u0018\u0010+\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\nJ,\u0010,\u001a\u00020\u00042\"\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\bH\u0002J\u000e\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0007J\u0006\u0010/\u001a\u00020\u0004¨\u00060"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/log/InteractAudienceGuestLog;", "", "()V", "addCommonParams", "", "map", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "logParams", "Lcom/bytedance/android/live/liveinteract/interact/audience/log/AudienceLogParams;", "addParamsForMicRoomHost", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "logMap", "applyInteract", "throwable", "Lcom/bytedance/android/live/base/exception/ApiServerException;", "applyResult", "Lcom/bytedance/android/livesdk/chatroom/model/ApplyResult;", "clickAddReason", "clickEditReason", "type", "clickInputError", "reason", "clickLeave", "requestPage", "clickSubmitReason", "clickWindow", "userType", "uid", "isChatRoom", "", "logSwitchCamera", "isCameraOn", "onDestroy", "startTs", "", "onInvited", "onLeave", "overType", "cameraDuration", "onShow", "onStartSuccess", "putGuestConnectionType", "rejectInvite", "refuseType", "showAddReason", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceGuestLog {

    /* renamed from: a, reason: collision with root package name */
    public static final InteractAudienceGuestLog f5494a = new InteractAudienceGuestLog();

    private InteractAudienceGuestLog() {
    }

    public final void a(String str) {
        l.d(str, "requestPage");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "audience");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_connection_type", a.a().g == 1 ? "video" : "audio");
        h.a().a("livesdk_guest_connection_break_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void a(Room room, String str, AudienceLogParams audienceLogParams, long j, long j2) {
        l.d(str, "overType");
        l.d(audienceLogParams, "logParams");
        HashMap<String, String> hashMap = new HashMap<>();
        if (l.a(str, "kick_out")) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("over_type", "anchor");
        } else {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("over_type", "audience");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String str2 = d.h().t;
            if (str2 == null) {
                str2 = "";
            }
            map.put("break_page", str2);
        }
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        long currentTimeMillis = System.currentTimeMillis() - j;
        long j3 = 1000;
        map2.put("duration", String.valueOf(currentTimeMillis / j3));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("camera_duration", String.valueOf(j2 / j3));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("previous_page", b.a.a());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("talk_duration", String.valueOf(audienceLogParams.getH()));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        if (b.a.b()) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_homepage_fresh", "1");
            j.d((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        }
        j.e((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        a(hashMap, audienceLogParams);
        a(room, hashMap);
        h.a().a("livesdk_guest_connection_over", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{room, s.class});
    }

    public final void a(Room room, AudienceLogParams audienceLogParams) {
        l.d(audienceLogParams, "logParams");
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap, audienceLogParams);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_camera_open", a.a().g == 1 ? "1" : "0");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("previous_page", b.a.a());
        if (b.a.b()) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_homepage_fresh", "1");
            j.d((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        }
        j.e((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        a(room, hashMap);
        h.a().a("livesdk_guest_connection_success", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{room, s.class});
    }

    public final void a(c cVar, AudienceLogParams audienceLogParams) {
        l.d(cVar, "applyResult");
        l.d(audienceLogParams, "logParams");
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap, audienceLogParams);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Boolean bool = cVar.e;
        l.b(bool, "applyResult.autoJoin");
        map.put("is_approve_needed", bool.booleanValue() ? "0" : "1");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_connection_type", a.a().g == 2 ? "voice" : "video");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_full", "0");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connect_type", audienceLogParams.getF5492b());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("previous_page", b.a.a());
        if (b.a.b()) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_homepage_fresh", "1");
            j.d((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        }
        j.e((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        h.a().a("livesdk_guest_connection_apply", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void a(com.bytedance.android.live.base.c.b bVar, AudienceLogParams audienceLogParams) {
        l.d(bVar, "throwable");
        l.d(audienceLogParams, "logParams");
        HashMap<String, String> hashMap = new HashMap<>();
        a(hashMap, audienceLogParams);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_connection_type", a.a().g == 2 ? "voice" : "video");
        if (bVar.b() == 31101) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_full", "1");
        } else {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_full", "0");
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connect_type", audienceLogParams.getF5492b());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("previous_page", b.a.a());
        if (b.a.b()) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_homepage_fresh", "1");
            j.d((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        }
        j.e((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        h.a().a("livesdk_guest_connection_apply", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void a() {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "audience");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_connection_type", a.a().g == 1 ? "video" : "audio");
        h.a().a("livesdk_guest_connection_invited", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void b(String str) {
        l.d(str, "refuseType");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "audience");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("refuse_type", str);
        h.a().a("livesdk_guest_refuse_chat_invited", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void a(String str, String str2) {
        l.d(str, "userType");
        l.d(str2, "uid");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "audience");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_type", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_id", str2.toString());
        h.a().a("livesdk_seat_head_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void b() {
        HashMap<String, String> hashMap = new HashMap<>();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", f() ? "radio" : "audience");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connect_type", "apply");
        a(hashMap);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        d h = d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(h.m(), CharSequence.class, "com.byted.broadcast.lite");
        map.put("application_status", charSequence == null || charSequence.length() == 0 ? "null" : "edit");
        h.a().a("livesdk_guest_connection_application_add_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void c() {
        HashMap<String, String> hashMap = new HashMap<>();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", f() ? "radio" : "audience");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connect_type", "apply");
        a(hashMap);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        d h = d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(h.m(), CharSequence.class, "com.byted.broadcast.lite");
        map.put("application_status", charSequence == null || charSequence.length() == 0 ? "null" : "edit");
        h.a().a("livesdk_guest_connection_application_add_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void d() {
        HashMap<String, String> hashMap = new HashMap<>();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", f() ? "radio" : "audience");
        a(hashMap);
        d h = d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(h.m(), CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("button_type", "submit");
        } else {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("button_type", "resubmit");
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connect_type", "apply");
        h.a().a("livesdk_guest_connection_application_submit_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void c(String str) {
        l.d(str, "type");
        HashMap<String, String> hashMap = new HashMap<>();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", f() ? "radio" : "audience");
        a(hashMap);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("selection", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connect_type", "apply");
        h.a().a("livesdk_guest_connection_application_edit_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void d(String str) {
        l.d(str, "reason");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "audience");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_connection_type", a.a().g == 1 ? "video" : "voice");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("toast_reason", str);
        h.a().a("livesdk_guest_connection_application_toast_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void e() {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "audience");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        String str = d.h().r;
        l.b(str, "LinkInRoomDataHolder.inst().connectionButtonFrom");
        map.put("request_page", str);
        h.a().a("livesdk_audience_voice_room_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void a(long j) {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "audience");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
        h.a().a("livesdk_voice_room_watch_duration", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    private final void a(HashMap<String, String> hashMap, AudienceLogParams audienceLogParams) {
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        e a2 = e.b.a();
        map.put("link_cnt", String.valueOf(a2 != null ? a2.g() : 0));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "audience");
        if (l.a(audienceLogParams.getF5492b(), "invite")) {
            audienceLogParams.a(com.bytedance.android.live.liveinteract.plantform.c.a.a);
        }
        int d = audienceLogParams.getD();
        if (d == com.bytedance.android.live.liveinteract.plantform.c.a.b) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "seat");
        } else if (d == com.bytedance.android.live.liveinteract.plantform.c.a.c) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "bottom");
        } else if (d == com.bytedance.android.live.liveinteract.plantform.c.a.d) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "popup");
        } else if (d == 107) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "link_user_invite");
        } else {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", "");
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_approve_needed", audienceLogParams.getF5491a() ? "0" : "1");
        e a3 = e.b.a();
        if (a3 != null && a3.f()) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connect_type", audienceLogParams.getF5492b());
            if (l.a(audienceLogParams.getF5492b(), "invite")) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("from_user_id", audienceLogParams.getF5493c());
                if (l.a(audienceLogParams.getF5493c(), audienceLogParams.getF())) {
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("from_user_type", "anchor");
                } else {
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("from_user_type", "admin");
                }
            }
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_connection_type", a.a().g == 1 ? "video" : "voice");
    }

    public final void a(AudienceLogParams audienceLogParams, boolean z) {
        l.d(audienceLogParams, "logParams");
        HashMap<String, String> hashMap = new HashMap<>();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "audience");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_type", "guest");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("button_type", z ? "off" : "on");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("guest_connection_type", audienceLogParams.getG() == 1 ? "video" : "voice");
        a(hashMap, audienceLogParams);
        h.a().a("livesdk_audience_connection_user_camera_open_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }

    private final boolean f() {
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        return currentScene == 5 || currentScene == 8 || currentScene == 12;
    }

    private final void a(HashMap<String, String> hashMap) {
        String str;
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (f()) {
            str = "live_chat";
        } else {
            str = a.a().g == 1 ? "video" : "voice";
        }
        map.put("guest_connection_type", str);
    }

    private final void a(Room room, HashMap<String, String> hashMap) {
        OfficialChannelInfo officialChannelInfo;
        User user;
        OfficialChannelInfo officialChannelInfo2;
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null) {
            if (iMicRoomService.isMicRoom(room)) {
                g s = g.-CC.s();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_carousel_room_host", s != null && s.p() ? "1" : "0");
                String str = null;
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("carousel_room_id", String.valueOf((room == null || (officialChannelInfo2 = room.officialChannelInfo) == null) ? null : Long.valueOf(officialChannelInfo2.backupRoomId)));
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                if (room != null && (officialChannelInfo = room.officialChannelInfo) != null && (user = officialChannelInfo.channelUser) != null) {
                    str = user.getId();
                }
                map.put("channel_uid", String.valueOf(str));
            }
        }
    }
}
