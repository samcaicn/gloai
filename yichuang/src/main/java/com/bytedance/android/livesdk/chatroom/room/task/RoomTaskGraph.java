package com.bytedance.android.livesdk.chatroom.room.task;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTask;
import com.bytedance.android.livesdkapi.roomplayer.IRoomTaskGraph;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: RoomTaskGraph.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001f\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u000f\"\u00020\u000b¢\u0006\u0002\u0010\u0010J,\u0010\u0011\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\"\u0010\b\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/room/task/RoomTaskGraph;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTaskGraph;", "()V", "isDestroyed", "", "()Z", "setDestroyed", "(Z)V", "taskMap", "", "Ljava/lang/Class;", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "addTask", "", "task", "", "([Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;)V", "start", "extra", "", "", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.room.task.j, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoomTaskGraph implements IRoomTaskGraph {
    private final Map<Class<? extends IRoomTask>, IRoomTask> a = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    private boolean b;

    /* renamed from: isDestroyed, reason: from getter */
    public boolean getB() {
        return this.b;
    }

    public void setDestroyed(boolean z) {
        this.b = z;
    }

    public void start(Class<? extends IRoomTask> task, Map<String, ? extends Object> extra) {
        IRoomTask iRoomTask;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(extra, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(task, "task");
        kotlin.jvm.internal.l.d(map, "extra");
        if (this.a.containsKey(task) && (iRoomTask = (IRoomTask) ZeusTransformUtils.preCheckCast(this.a.get(task), IRoomTask.class, "com.byted.broadcast.lite")) != null) {
            iRoomTask.process(map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(IRoomTask... iRoomTaskArr) {
        kotlin.jvm.internal.l.d(iRoomTaskArr, "task");
        for (IRoomTask iRoomTask : iRoomTaskArr) {
            this.a.put(iRoomTask.getClass(), iRoomTask);
            iRoomTask.setTaskGraph((IRoomTaskGraph) ZeusTransformUtils.preCheckCast(this, IRoomTaskGraph.class, "com.byted.broadcast.lite"));
        }
    }
}
