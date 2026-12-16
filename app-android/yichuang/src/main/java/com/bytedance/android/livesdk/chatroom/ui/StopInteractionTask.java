package com.bytedance.android.livesdk.chatroom.ui;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.room.task.RoomPingTask;
import com.bytedance.android.livesdk.chatroom.room.task.RoomPingTaskKt;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: StopInteractionTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u001c\u0010\b\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/StopInteractionTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "exitIllegalState", "", "hideInteraction", "process", "extra", "", "", "", "stopInteraction", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.ar, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class StopInteractionTask extends IRoomTask {
    private final RoomSession a;

    public StopInteractionTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.a = roomSession;
    }

    public void process(Map<String, ? extends Object> extra) {
        kotlin.jvm.internal.l.d((Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite"), "extra");
        a();
    }

    private final void a() {
        if (this.a.getD() != LiveRoomState.LIVE_STARTED) {
            return;
        }
        b();
        c();
        getTaskGraph().start(RoomPingTask.class, kotlin.collections.ak.a(kotlin.t.a(RoomPingTaskKt.KEY_STOP_PING, true)));
        IService a = com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class);
        kotlin.jvm.internal.l.b(a, "ServiceManager.getServic…IRoomService::class.java)");
        ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(a, com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).setCurrentRoom((Room) ZeusTransformUtils.preCheckCast((Object) null, Room.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.chatroom.bl.e.a().a((Handler) null, this.a.getAl());
        IService a2 = com.bytedance.android.live.m.e.a(IBroadcastService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…dcastService::class.java)");
        ((IBroadcastService) ZeusTransformUtils.preCheckCast(a2, IBroadcastService.class, "com.byted.broadcast.lite")).setPlayingGame(false);
        this.a.b(false);
        this.a.c(false);
        this.a.a(LiveRoomState.PREPARED);
    }

    private final void b() {
        new Handler(Looper.getMainLooper()).removeMessages(28);
        this.a.getJ().i().setValue(true);
    }

    private final void c() {
        ILivePlayerClient ah;
        if (getTaskGraph().isDestroyed() || (ah = this.a.ah()) == null) {
            return;
        }
        ah.unmute();
    }
}
