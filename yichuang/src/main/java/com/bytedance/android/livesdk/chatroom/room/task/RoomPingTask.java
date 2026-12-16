package com.bytedance.android.livesdk.chatroom.room.task;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.detail.LivePingController;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.IRoomPingController;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTaskGraph;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.t;

/* compiled from: RoomPingTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001c\u0010\f\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0002J\b\u0010\u0012\u001a\u00020\bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/RoomPingTask;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "livePingController", "Lcom/bytedance/android/livesdk/chatroom/detail/LivePingController;", "completeEnterRoom", "", "createPingController", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "process", "extra", "", "", "", "start", "stop", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomPingTask extends IRoomTask {
    private LivePingController livePingController;
    private final RoomSession session;

    public RoomPingTask(RoomSession roomSession) {
        kotlin.jvm.internal.l.d(roomSession, "session");
        this.session = roomSession;
    }

    public void process(Map<String, ? extends Object> extra) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(map, "extra");
        Object obj = map.get(RoomPingTaskKt.KEY_STOP_PING);
        if (!ZeusTransformUtils.instanceOf(obj, Boolean.class)) {
            obj = null;
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite");
        if (bool != null ? bool.booleanValue() : false) {
            stop();
        } else {
            start();
        }
    }

    private final void start() {
        Room m = this.session.getM();
        if (m != null) {
            LivePingController createPingController = createPingController(m);
            createPingController.start();
            this.livePingController = createPingController;
        }
    }

    private final void stop() {
        LivePingController livePingController = this.livePingController;
        if (livePingController != null) {
            livePingController.stop();
        }
        this.livePingController = (LivePingController) ZeusTransformUtils.preCheckCast((Object) null, LivePingController.class, "com.byted.broadcast.lite");
    }

    private final LivePingController createPingController(Room room) {
        return new LivePingController(room.getId(), room.getStreamId(), false, (IRoomPingController.PingListener) ZeusTransformUtils.preCheckCast(new IRoomPingController.PingListener() { // from class: com.bytedance.android.livesdk.chatroom.room.task.RoomPingTask$createPingController$1
            public void onIllegal(long roomId, long mosaicStatus) {
            }

            public void onPingError(int errorCode) {
                if (30004 == errorCode) {
                    RoomPingTask.this.getTaskGraph().start(EndRoomTask.class, ak.a(t.a("key_end_reason", EndReason.PING_KICK_OUT.INSTANCE)));
                } else {
                    RoomPingTask.this.getTaskGraph().start(EndRoomTask.class, ak.a(t.a("key_end_reason", new EndReason.LIVE_END(false, 1, (kotlin.jvm.internal.g) null))));
                }
            }

            public boolean onPingCheck() {
                RoomSession roomSession;
                RoomSession roomSession2;
                RoomSession roomSession3;
                RoomSession roomSession4;
                MutableLiveData playing;
                roomSession = RoomPingTask.this.session;
                IRoomEventHub j = roomSession.j();
                if (!kotlin.jvm.internal.l.a((j == null || (playing = j.getPlaying()) == null) ? null : (Boolean) ZeusTransformUtils.preCheckCast(playing.getValue(), Boolean.class, "com.byted.broadcast.lite"), false)) {
                    roomSession2 = RoomPingTask.this.session;
                    Fragment fragment = (Fragment) ZeusTransformUtils.preCheckCast(roomSession2.ac().invoke(), Fragment.class, "com.byted.broadcast.lite");
                    if (fragment != null && !fragment.isResumed()) {
                        roomSession3 = RoomPingTask.this.session;
                        ILivePlayerClient ah = roomSession3.ah();
                        if (ah == null || ah.getAudioLostFocusTime() != -1) {
                            long currentTimeMillis = System.currentTimeMillis();
                            roomSession4 = RoomPingTask.this.session;
                            ILivePlayerClient ah2 = roomSession4.ah();
                            if (currentTimeMillis - (ah2 != null ? ah2.getAudioLostFocusTime() : 0L) > 10000) {
                                RoomPingTask.this.getTaskGraph().start(EndRoomTask.class, ak.a(t.a("key_end_reason", EndReason.PING_LOST_FOCUS.INSTANCE)));
                                return false;
                            }
                        }
                    }
                }
                return true;
            }

            public void onRoomFinished() {
                RoomPingTask.this.getTaskGraph().start(EndRoomTask.class, ak.a(t.a("key_end_reason", new EndReason.LIVE_END(false, 1, (kotlin.jvm.internal.g) null))));
            }

            public void onUserNotInRoom() {
                RoomPingTask.this.completeEnterRoom();
            }
        }, IRoomPingController.PingListener.class, "com.byted.broadcast.lite"));
    }

    public final void completeEnterRoom() {
        com.bytedance.android.livesdk.user.f g = TTLiveSDKContext.getHostService().g();
        kotlin.jvm.internal.l.b(g, "TTLiveSDKContext.getHostService().user()");
        if (!g.d() || this.session.getAl() == 0) {
            return;
        }
        IRoomTaskGraph.DefaultImpls.start$default(getTaskGraph(), EnterRoomTask.class, (Map) null, 2, (Object) null);
    }
}
