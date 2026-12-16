package com.bytedance.android.livesdk.chatroom.room.task;

import com.bytedance.android.livesdk.chatroom.detail.a;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTaskGraph;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: FetchRoomTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/FetchRoomTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "gotoLiveEnd", "", "process", "", "extra", "", "", "", "startFetchRoomState", "scene", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FetchRoomTask extends IRoomTask {
    private boolean a;
    private final RoomSession b;

    public FetchRoomTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.b = roomSession;
    }

    public void process(Map<String, ? extends Object> extra) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(map, "extra");
        Object obj = map.get("key_goto_live_end");
        if (!ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            obj = null;
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite");
        this.a = bool != null ? bool.booleanValue() : false;
        Object obj2 = map.get("key_fetch_scene");
        String str = (String) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(obj2, String.class) ? obj2 : null, String.class, "com.byted.broadcast.lite");
        if (str == null) {
            str = "";
        }
        a(str);
    }

    private final void a(String str) {
        if (this.b.getAb() != null) {
            return;
        }
        this.b.a(new com.bytedance.android.livesdk.chatroom.detail.g((a.InterfaceC0059a) ZeusTransformUtils.preCheckCast(new a(), a.InterfaceC0059a.class, "com.byted.broadcast.lite"), this.b.getAl(), str));
        com.bytedance.android.livesdk.chatroom.detail.g ab = this.b.getAb();
        if (ab != null) {
            ab.a();
        }
    }

    /* compiled from: FetchRoomTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/chatroom/room/task/FetchRoomTask$startFetchRoomState$1", "Lcom/bytedance/android/livesdk/chatroom/detail/BaseRoomFetcher$FetchListener;", "onFetchFailed", "", "errorCode", "", "errMsg", "", "onFetched", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements a.InterfaceC0059a {
        a() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.detail.a.InterfaceC0059a
        public void a(int i, String str) {
            if (!FetchRoomTask.this.getTaskGraph().isDestroyed() && FetchRoomTask.this.b.getM() == null) {
                com.bytedance.android.livesdk.chatroom.detail.g ab = FetchRoomTask.this.b.getAb();
                if (ab != null) {
                    if (ab.e()) {
                        ab = null;
                    }
                    if (ab != null) {
                        ab.d();
                        return;
                    }
                }
                IRoomTaskGraph taskGraph = FetchRoomTask.this.getTaskGraph();
                RoomError roomError = new RoomError(i);
                roomError.setRoomErrorCode(202);
                roomError.setErrMsg("fetch room by roomId failure, errMsg = " + str);
                taskGraph.start(RoomErrorTask.class, ak.a(t.a("key_error", roomError)));
            }
        }

        @Override // com.bytedance.android.livesdk.chatroom.detail.a.InterfaceC0059a
        public void a(Room room) {
            kotlin.jvm.internal.l.d(room, "room");
            if (FetchRoomTask.this.getTaskGraph().isDestroyed()) {
                return;
            }
            FetchRoomTask.this.b.a(room);
            if (FetchRoomTask.this.a) {
                FetchRoomTask.this.getTaskGraph().start(EndRoomTask.class, ak.a(t.a("key_end_reason", new EndReason.LIVE_END(true))));
            }
        }
    }
}
