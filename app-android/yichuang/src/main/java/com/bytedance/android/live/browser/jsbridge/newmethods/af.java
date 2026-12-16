package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: GetMaixuRoomStatusMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class af extends com.bytedance.ies.web.jsbridge2.f<Object, JSONObject> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r9v1, types: [org.json.JSONObject] */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JSONObject invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        int i;
        ?? r1;
        ?? r2;
        Room currentRoom;
        ?? jSONObject = new JSONObject();
        ILiveRoomService iLiveRoomService = (ILiveRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), ILiveRoomService.class, "com.byted.broadcast.lite");
        ?? r0 = 0;
        r0 = 0;
        int i2 = 0;
        if (iLiveRoomService == null || (currentRoom = iLiveRoomService.getCurrentRoom()) == null) {
            i = 0;
            r1 = 0;
            r2 = 0;
        } else {
            boolean b2 = b(currentRoom);
            boolean a2 = a(currentRoom);
            if (currentRoom.officialChannelInfo != null && currentRoom.officialChannelInfo.backupRoomId == currentRoom.getId()) {
                i2 = 1;
            }
            r1 = a();
            i = i2;
            r0 = b2;
            r2 = a2;
        }
        jSONObject.put("isInMaixuRoom", r0);
        jSONObject.put("iswillNext", r2);
        jSONObject.put("isBackupRoom", i);
        jSONObject.put("isLoyalAudience", r1);
        return jSONObject;
    }

    private boolean a(Room room) {
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService == null) {
            return false;
        }
        return iMicRoomService.willNext(room);
    }

    private boolean a() {
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService == null) {
            return false;
        }
        return iMicRoomService.isLoyalAudience();
    }

    private boolean b(Room room) {
        IMicRoomService iMicRoomService = (IMicRoomService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IMicRoomService.class), IMicRoomService.class, "com.byted.broadcast.lite");
        if (iMicRoomService == null) {
            return false;
        }
        return iMicRoomService.isMicRoom(room);
    }
}
