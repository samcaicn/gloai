package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: IRoomTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fH&R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "", "()V", "taskGraph", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTaskGraph;", "getTaskGraph", "()Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTaskGraph;", "setTaskGraph", "(Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTaskGraph;)V", "process", "", "extra", "", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class IRoomTask {
    public IRoomTaskGraph taskGraph;

    public abstract void process(Map<String, ? extends Object> extra);

    public final IRoomTaskGraph getTaskGraph() {
        IRoomTaskGraph iRoomTaskGraph = this.taskGraph;
        if (iRoomTaskGraph == null) {
            l.c("taskGraph");
        }
        return iRoomTaskGraph;
    }

    public final void setTaskGraph(IRoomTaskGraph iRoomTaskGraph) {
        IRoomTaskGraph iRoomTaskGraph2 = (IRoomTaskGraph) ZeusTransformUtils.wrapperContextForParams(iRoomTaskGraph, IRoomTaskGraph.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iRoomTaskGraph2, "<set-?>");
        this.taskGraph = iRoomTaskGraph2;
    }
}
