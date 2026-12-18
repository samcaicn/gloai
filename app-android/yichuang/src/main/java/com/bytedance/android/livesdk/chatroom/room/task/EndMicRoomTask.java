package com.bytedance.android.livesdk.chatroom.room.task;

import android.os.Bundle;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: EndMicRoomTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001c\u0010\u000b\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/EndMicRoomTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "getSession", "()Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "jumpToBottomRoom", "", "roomId", "", "process", "extra", "", "", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class EndMicRoomTask extends IRoomTask {
    private final RoomSession a;

    public EndMicRoomTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.a = roomSession;
    }

    public void process(Map<String, ? extends Object> extra) {
        Room m;
        OfficialChannelInfo officialChannelInfo;
        Room m2;
        OfficialChannelInfo officialChannelInfo2;
        Room m3;
        OfficialChannelInfo officialChannelInfo3;
        Room m4;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(map, "extra");
        Object obj = map.get("key_show_end_page");
        Long l = null;
        if (!ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            obj = null;
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite");
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService != null && iMicRoomService.isLoyalAudience()) {
            com.bytedance.android.live.core.b_.a.e("EndMicRoomTask", "mic room: loyal audience end room");
            getTaskGraph().start(EndRoomTask.class, ak.a(t.a("key_end_reason", new EndReason.LIVE_END_NO_INTERCEPT(bool != null ? bool.booleanValue() : true))));
            return;
        }
        RoomSession roomSession = this.a;
        if (((roomSession == null || (m4 = roomSession.getM()) == null) ? null : m4.officialChannelInfo) != null) {
            RoomSession roomSession2 = this.a;
            long j = 0;
            if (roomSession2 == null || (m3 = roomSession2.getM()) == null || (officialChannelInfo3 = m3.officialChannelInfo) == null || officialChannelInfo3.backupRoomId != 0) {
                RoomSession roomSession3 = this.a;
                if (roomSession3 != null && (m2 = roomSession3.getM()) != null && (officialChannelInfo2 = m2.officialChannelInfo) != null) {
                    j = officialChannelInfo2.backupRoomId;
                }
                a(j);
                return;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("mic room: backup room id = ");
        RoomSession roomSession4 = this.a;
        if (roomSession4 != null && (m = roomSession4.getM()) != null && (officialChannelInfo = m.officialChannelInfo) != null) {
            l = Long.valueOf(officialChannelInfo.backupRoomId);
        }
        sb.append(l);
        com.bytedance.android.live.core.b_.a.e("EndMicRoomTask", sb.toString());
        getTaskGraph().start(EndRoomTask.class, ak.a(t.a("key_end_reason", new EndReason.LIVE_END_NO_INTERCEPT(bool != null ? bool.booleanValue() : true))));
    }

    private final void a(long j) {
        com.bytedance.android.live.liveinteract.api.e interactAudienceService;
        if (j == 0) {
            return;
        }
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(s.class);
        kotlin.jvm.internal.l.b(a, FileUtils.FILTER);
        String str = a.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite") : "";
        String str2 = a.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("enter_method"), String.class, "com.byted.broadcast.lite") : "";
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", str);
        bundle.putString("enter_method", str2);
        JumpToOtherRoomEvent jumpToOtherRoomEvent = new JumpToOtherRoomEvent(j, "live_detail", bundle);
        jumpToOtherRoomEvent.jumpSource = "jump_source_mic_room";
        jumpToOtherRoomEvent.sameRoomRefresh = true;
        IInteractService iInteractService = (IInteractService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.user.f user = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user();
        com.bytedance.android.live.base.model.user.h a2 = user != null ? user.a() : null;
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…java).user()?.currentUser");
        if (iInteractService != null && (interactAudienceService = iInteractService.getInteractAudienceService()) != null) {
            User user2 = (User) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a2, User.class) ? a2 : null, User.class, "com.byted.broadcast.lite");
            if (user2 != null && iInteractService.isMicRoomHost(user2.getId()) && interactAudienceService.a(false, user2)) {
                IInteractService.micRoomHostStateMap.put("is_host_auto_apply", Integer.valueOf(com.bytedance.android.live.liveinteract.api.FeedbackDialogListener.a.a.a().g));
            }
        }
        com.bytedance.android.livesdk.ak.a.a().a(jumpToOtherRoomEvent);
    }
}
