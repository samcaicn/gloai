package com.bytedance.android.livesdk.chatroom.room.task;

import android.text.TextUtils;
import com.bytedance.android.livesdk.chatroom.detail.a;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTaskGraph;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: FetchUserTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/FetchUserTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "process", "", "extra", "", "", "", "startFetchUserRoom", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FetchUserTask extends IRoomTask {
    private final RoomSession a;

    public FetchUserTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.a = roomSession;
    }

    public void process(Map<String, ? extends Object> extra) {
        kotlin.jvm.internal.l.d((Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite"), "extra");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.a.getAm(), CharSequence.class, "com.byted.broadcast.lite"))) {
            IRoomTaskGraph taskGraph = getTaskGraph();
            RoomError roomError = new RoomError(106);
            roomError.setErrMsg("roomId is 0L");
            taskGraph.start(RoomErrorTask.class, ak.a(t.a("key_error", roomError)));
        }
        a();
    }

    private final void a() {
        if (this.a.getAc() != null) {
            return;
        }
        RoomSession roomSession = this.a;
        com.bytedance.android.livesdk.chatroom.detail.h hVar = new com.bytedance.android.livesdk.chatroom.detail.h((a.InterfaceC0059a) ZeusTransformUtils.preCheckCast(new a(), a.InterfaceC0059a.class, "com.byted.broadcast.lite"), this.a.getAm());
        hVar.a();
        roomSession.a(hVar);
    }

    /* compiled from: FetchUserTask.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/livesdk/chatroom/room/task/FetchUserTask$startFetchUserRoom$1", "Lcom/bytedance/android/livesdk/chatroom/detail/BaseRoomFetcher$FetchListener;", "onFetchFailed", "", "errorCode", "", "errMsg", "", "onFetched", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.room.task.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements a.InterfaceC0059a {
        a() {
        }

        @Override // com.bytedance.android.livesdk.chatroom.detail.a.InterfaceC0059a
        public void a(int i, String str) {
            if (FetchUserTask.this.getTaskGraph().isDestroyed()) {
                return;
            }
            FetchUserTask.this.a.getJ().c().setValue(true);
            IRoomTaskGraph taskGraph = FetchUserTask.this.getTaskGraph();
            RoomError roomError = new RoomError(i);
            roomError.setRoomErrorCode(203);
            roomError.setErrMsg("fetch room by userId failure, errMsg = " + str);
            taskGraph.start(RoomErrorTask.class, ak.a(t.a("key_error", roomError)));
        }

        @Override // com.bytedance.android.livesdk.chatroom.detail.a.InterfaceC0059a
        public void a(Room room) {
            kotlin.jvm.internal.l.d(room, "room");
            if (FetchUserTask.this.getTaskGraph().isDestroyed()) {
                return;
            }
            if (room.getId() != 0 && room.isPullUrlValid() && (room.getStatus() != 4 || room.isMediaRoom())) {
                FetchUserTask.this.a.a(room);
                IRoomTaskGraph.DefaultImpls.start$default(FetchUserTask.this.getTaskGraph(), UpdateRoomTask.class, (Map) null, 2, (Object) null);
                IRoomTaskGraph.DefaultImpls.start$default(FetchUserTask.this.getTaskGraph(), EnterRoomTask.class, (Map) null, 2, (Object) null);
                if (FetchUserTask.this.a.getG()) {
                    return;
                }
                IRoomTaskGraph.DefaultImpls.start$default(FetchUserTask.this.getTaskGraph(), PullStreamTask.class, (Map) null, 2, (Object) null);
                ILivePlayerClient ah = FetchUserTask.this.a.ah();
                if (ah != null) {
                    ah.unmute();
                    return;
                }
                return;
            }
            IRoomTaskGraph taskGraph = FetchUserTask.this.getTaskGraph();
            RoomError roomError = new RoomError(203);
            roomError.setRoomErrorCode(203);
            roomError.setErrMsg("fetch room by userId failure, errMsg = no room");
            taskGraph.start(RoomErrorTask.class, ak.a(t.a("key_error", roomError)));
        }
    }
}
