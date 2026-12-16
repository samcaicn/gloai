package com.bytedance.android.livesdk.chatroom.room;

import com.bytedance.android.livesdk.chatroom.room.task.EndMediaRoomTask;
import com.bytedance.android.livesdk.chatroom.room.task.EndMicRoomTask;
import com.bytedance.android.livesdk.chatroom.room.task.EndRoomTask;
import com.bytedance.android.livesdk.chatroom.room.task.EnterRoomTask;
import com.bytedance.android.livesdk.chatroom.room.task.FetchRoomForInteractTask;
import com.bytedance.android.livesdk.chatroom.room.task.FetchRoomTask;
import com.bytedance.android.livesdk.chatroom.room.task.FetchUserTask;
import com.bytedance.android.livesdk.chatroom.room.task.InitRoomTask;
import com.bytedance.android.livesdk.chatroom.room.task.PullStreamTask;
import com.bytedance.android.livesdk.chatroom.room.task.RoomErrorTask;
import com.bytedance.android.livesdk.chatroom.room.task.RoomPingTask;
import com.bytedance.android.livesdk.chatroom.room.task.RoomTaskGraph;
import com.bytedance.android.livesdk.chatroom.room.task.StartMediaReplayTask;
import com.bytedance.android.livesdk.chatroom.room.task.UpdateRoomTask;
import com.bytedance.android.livesdk.chatroom.room.task.UserInfoSecretTask;
import com.bytedance.android.livesdk.chatroom.ui.StartInteractionTask;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.live.EnterExtra;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.EndReason;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEngine;
import com.bytedance.android.livesdkapi.roomplayer.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTaskGraph;
import com.bytedance.android.livesdkapi.roomplayer.RoomError;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;

/* compiled from: RoomEngine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000*\u0001\u0006\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0016J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0014H\u0016J\b\u0010\"\u001a\u00020\u0014H\u0016J\b\u0010#\u001a\u00020\u0014H\u0016J\b\u0010$\u001a\u00020\u0014H\u0016J\u0010\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020'H\u0016R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/RoomEngine;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEngine;", "session", "Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;", "(Lcom/bytedance/android/livesdk/chatroom/room/RoomSession;)V", "lifecycleObserver", "com/bytedance/android/livesdk/chatroom/room/RoomEngine$lifecycleObserver$1", "Lcom/bytedance/android/livesdk/chatroom/room/RoomEngine$lifecycleObserver$1;", "observers", "", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomLifecycleObserver;", "playerClient", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "getPlayerClient", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "setPlayerClient", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;)V", "taskGraph", "Lcom/bytedance/android/livesdk/chatroom/room/task/RoomTaskGraph;", "addLifecycleObserver", "", "observer", "index", "", "addTask", "task", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "destroy", "endRoom", "reason", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", "error", "Lcom/bytedance/android/livesdkapi/roomplayer/RoomError;", "enterRoom", "fetchRoomStateForInteract", "prePullStream", "startInteraction", "startPullStream", "inBackground", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomEngine implements IRoomEngine {
    private final a lifecycleObserver;
    private final List<IRoomLifecycleObserver> observers;
    private ILivePlayerClient playerClient;
    private final RoomTaskGraph taskGraph;

    public RoomEngine(RoomSession roomSession) {
        l.d(roomSession, "session");
        RoomTaskGraph roomTaskGraph = new RoomTaskGraph();
        this.taskGraph = roomTaskGraph;
        this.observers = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        a aVar = new a();
        this.lifecycleObserver = aVar;
        roomTaskGraph.a((IRoomTask) ZeusTransformUtils.preCheckCast(new InitRoomTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new FetchUserTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new EnterRoomTask(roomSession, (IRoomLifecycleObserver) ZeusTransformUtils.preCheckCast(aVar, IRoomLifecycleObserver.class, "com.byted.broadcast.lite")), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new UpdateRoomTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new UserInfoSecretTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new EndRoomTask(roomSession, (IRoomLifecycleObserver) ZeusTransformUtils.preCheckCast(aVar, IRoomLifecycleObserver.class, "com.byted.broadcast.lite")), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new RoomErrorTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new PullStreamTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new RoomPingTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new EndMediaRoomTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new StartMediaReplayTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new FetchRoomForInteractTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new FetchRoomTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"), (IRoomTask) ZeusTransformUtils.preCheckCast(new EndMicRoomTask(roomSession), IRoomTask.class, "com.byted.broadcast.lite"));
        addLifecycleObserver((IRoomLifecycleObserver) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.room.a.a(roomSession), IRoomLifecycleObserver.class, "com.byted.broadcast.lite"));
        addLifecycleObserver((IRoomLifecycleObserver) ZeusTransformUtils.preCheckCast(roomSession.getK(), IRoomLifecycleObserver.class, "com.byted.broadcast.lite"));
    }

    public ILivePlayerClient getPlayerClient() {
        return this.playerClient;
    }

    public void setPlayerClient(ILivePlayerClient iLivePlayerClient) {
        this.playerClient = (ILivePlayerClient) ZeusTransformUtils.wrapperContextForParams(iLivePlayerClient, ILivePlayerClient.class, "com.byted.broadcast.lite");
    }

    /* compiled from: RoomEngine.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J2\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"com/bytedance/android/livesdk/chatroom/room/RoomEngine$lifecycleObserver$1", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomLifecycleObserver;", "onEnter", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "enterExtra", "Lcom/bytedance/android/livesdkapi/depend/model/live/EnterExtra;", "onExit", "roomId", "", "userId", "", "fromNotification", "", "error", "Lcom/bytedance/android/livesdkapi/roomplayer/RoomError;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements IRoomLifecycleObserver {
        a() {
        }

        public void onEnter(Room room, EnterExtra enterExtra) {
            l.d(room, "room");
            l.d(enterExtra, "enterExtra");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(RoomEngine.this.observers, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IRoomLifecycleObserver) ZeusTransformUtils.preCheckCast(it.next(), IRoomLifecycleObserver.class, "com.byted.broadcast.lite")).onEnter(room, enterExtra);
            }
        }

        public void onExit(long roomId, String userId, boolean fromNotification, Room room, RoomError error) {
            l.d(userId, "userId");
            l.d(error, "error");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(RoomEngine.this.observers, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IRoomLifecycleObserver) ZeusTransformUtils.preCheckCast(it.next(), IRoomLifecycleObserver.class, "com.byted.broadcast.lite")).onExit(roomId, userId, fromNotification, room, error);
            }
        }
    }

    public void addTask(IRoomTask task) {
        l.d(task, "task");
        this.taskGraph.a(task);
    }

    public void enterRoom() {
        IRoomTaskGraph.DefaultImpls.start$default(this.taskGraph, InitRoomTask.class, (Map) null, 2, (Object) null);
    }

    public void endRoom(RoomError error) {
        l.d(error, "error");
        this.taskGraph.start(EndRoomTask.class, ak.a(t.a("key_error", error)));
    }

    public void endRoom(EndReason reason) {
        l.d(reason, "reason");
        RoomTaskGraph roomTaskGraph = this.taskGraph;
        RoomError roomError = new RoomError(-1);
        roomError.setReason(reason);
        roomTaskGraph.start(EndRoomTask.class, ak.a(t.a("key_error", roomError)));
    }

    public void startInteraction() {
        IRoomTaskGraph.DefaultImpls.start$default(this.taskGraph, StartInteractionTask.class, (Map) null, 2, (Object) null);
    }

    public void fetchRoomStateForInteract() {
        IRoomTaskGraph.DefaultImpls.start$default(this.taskGraph, FetchRoomForInteractTask.class, (Map) null, 2, (Object) null);
    }

    public void startPullStream(boolean inBackground) {
        this.taskGraph.start(PullStreamTask.class, ak.a(t.a("key_pull_in_background", Boolean.valueOf(inBackground))));
    }

    public void prePullStream() {
        this.taskGraph.start(PullStreamTask.class, ak.a(t.a("key_pre_pull", true)));
    }

    public void destroy() {
        this.taskGraph.setDestroyed(true);
    }

    public void addLifecycleObserver(IRoomLifecycleObserver observer) {
        IRoomLifecycleObserver iRoomLifecycleObserver = (IRoomLifecycleObserver) ZeusTransformUtils.wrapperContextForParams(observer, IRoomLifecycleObserver.class, "com.byted.broadcast.lite");
        l.d(iRoomLifecycleObserver, "observer");
        this.observers.add(iRoomLifecycleObserver);
    }

    public void addLifecycleObserver(IRoomLifecycleObserver observer, int index) {
        IRoomLifecycleObserver iRoomLifecycleObserver = (IRoomLifecycleObserver) ZeusTransformUtils.wrapperContextForParams(observer, IRoomLifecycleObserver.class, "com.byted.broadcast.lite");
        l.d(iRoomLifecycleObserver, "observer");
        this.observers.add(iRoomLifecycleObserver);
    }
}
