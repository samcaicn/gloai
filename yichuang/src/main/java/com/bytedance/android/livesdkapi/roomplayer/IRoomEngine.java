package com.bytedance.android.livesdkapi.roomplayer;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: IRoomEngine.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\tH&J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\tH&J\b\u0010\u0018\u001a\u00020\tH&J\b\u0010\u0019\u001a\u00020\tH&J\b\u0010\u001a\u001a\u00020\tH&J\u0012\u0010\u001b\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH&R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdkapi/roomplayer/IRoomEngine;", "Lcom/bytedance/android/live/base/IService;", "playerClient", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "getPlayerClient", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;", "setPlayerClient", "(Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerClient;)V", "addLifecycleObserver", "", "observer", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomLifecycleObserver;", "index", "", "addTask", "task", "Lcom/bytedance/android/livesdkapi/roomplayer/IRoomTask;", "destroy", "endRoom", "reason", "Lcom/bytedance/android/livesdkapi/roomplayer/EndReason;", PlayerMonitorEvent.LEVEL_ERROR, "Lcom/bytedance/android/livesdkapi/roomplayer/RoomError;", "enterRoom", "fetchRoomStateForInteract", "prePullStream", "startInteraction", "startPullStream", "inBackground", "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IRoomEngine extends IService {
    void addLifecycleObserver(IRoomLifecycleObserver observer);

    void addLifecycleObserver(IRoomLifecycleObserver observer, int index);

    void addTask(IRoomTask task);

    void destroy();

    void endRoom(EndReason reason);

    void endRoom(RoomError error);

    void enterRoom();

    void fetchRoomStateForInteract();

    ILivePlayerClient getPlayerClient();

    void prePullStream();

    void setPlayerClient(ILivePlayerClient iLivePlayerClient);

    void startInteraction();

    void startPullStream(boolean inBackground);

    /* compiled from: IRoomEngine.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void startPullStream$default(IRoomEngine iRoomEngine, boolean z, int i, Object obj) {
            IRoomEngine iRoomEngine2 = (IRoomEngine) ZeusTransformUtils.wrapperContextForParams(iRoomEngine, IRoomEngine.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startPullStream");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            iRoomEngine2.startPullStream(z);
        }
    }
}
