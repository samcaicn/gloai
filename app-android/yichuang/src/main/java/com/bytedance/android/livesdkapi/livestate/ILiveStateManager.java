package com.bytedance.android.livesdkapi.livestate;

import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.livesdkapi.model.UserLiveStatusModel;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ILiveStateManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u001bJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J!\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0010\u001a\u00020\u0003H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH&J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0005H&J \u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0018\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH&¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdkapi/livestate/ILiveStateManager;", "", "cancelLoop", "", Api.KEY_ENCRYPT_RESP_KEY, "", "checkRoomStatus", "request", "Lcom/bytedance/android/livesdkapi/livestate/LiveStateRequest;", "getRoomIdFromCache", "", "sceneId", Api.KEY_UID, "(JLjava/lang/String;)Ljava/lang/Long;", "getUserLiveStatusFromCache", "Lcom/bytedance/android/livesdkapi/model/UserLiveStatusModel;", "removeAllCache", "removeCache", "userId", "runInLoop", "owner", "Landroidx/lifecycle/LifecycleRegistry;", "provider", "Lcom/bytedance/android/livesdkapi/livestate/IDataProvider;", "setCachePeriod", "scene", "time", "Scene", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveStateManager {
    void cancelLoop(String key);

    void checkRoomStatus(LiveStateRequest request);

    Long getRoomIdFromCache(long sceneId, String uid);

    UserLiveStatusModel getUserLiveStatusFromCache(long sceneId, String uid);

    void removeAllCache();

    void removeCache(long sceneId);

    void removeCache(long sceneId, String userId);

    void runInLoop(String key, LifecycleRegistry owner, IDataProvider provider);

    void setCachePeriod(long scene, long time);

    /* compiled from: ILiveStateManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdkapi/livestate/ILiveStateManager$Scene;", "", "scene", "", "(Ljava/lang/String;IJ)V", "getScene", "()J", "ToutiaoMicroSquare", "ToutiaoMicroAd", "LiveHead", "Unknow", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum Scene {
        ToutiaoMicroSquare(2),
        ToutiaoMicroAd(4),
        LiveHead(3),
        Unknow(183);

        private final long scene;

        public static Scene valueOf(String str) {
            return (Scene) ZeusTransformUtils.preCheckCast(Enum.valueOf(Scene.class, str), Scene.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        Scene(long j) {
            this.scene = j;
        }

        public final long getScene() {
            return this.scene;
        }
    }
}
