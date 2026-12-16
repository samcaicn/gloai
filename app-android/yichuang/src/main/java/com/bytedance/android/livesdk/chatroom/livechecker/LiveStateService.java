package com.bytedance.android.livesdk.chatroom.livechecker;

import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.livestate.IDataProvider;
import com.bytedance.android.livesdkapi.livestate.ILiveStateService;
import com.bytedance.android.livesdkapi.livestate.LiveStateRequest;
import com.bytedance.android.livesdkapi.model.UserLiveStatusModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveStateService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J!\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0011\u001a\u00020\u0004H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016J \u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH\u0016¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/livechecker/LiveStateService;", "Lcom/bytedance/android/livesdkapi/livestate/ILiveStateService;", "()V", "cancelLoop", "", "key", "", "checkRoomStatus", "request", "Lcom/bytedance/android/livesdkapi/livestate/LiveStateRequest;", "getRoomIdFromCache", "", "sceneId", "uid", "(JLjava/lang/String;)Ljava/lang/Long;", "getUserLiveStatusFromCache", "Lcom/bytedance/android/livesdkapi/model/UserLiveStatusModel;", "removeAllCache", "removeCache", "userId", "runInLoop", "owner", "Landroidx/lifecycle/LifecycleRegistry;", "provider", "Lcom/bytedance/android/livesdkapi/livestate/IDataProvider;", "setCachePeriod", "scene", "time", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveStateService implements ILiveStateService {
    public LiveStateService() {
        e.a((Class<IService>) ILiveStateService.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    public void checkRoomStatus(LiveStateRequest request) {
        l.d(request, "request");
        LiveStateManager.a.checkRoomStatus(request);
    }

    public void removeCache(long sceneId, String userId) {
        l.d(userId, "userId");
        LiveStateManager.a.removeCache(sceneId, userId);
    }

    public void removeCache(long sceneId) {
        LiveStateManager.a.removeCache(sceneId);
    }

    public void removeAllCache() {
        LiveStateManager.a.removeAllCache();
    }

    public Long getRoomIdFromCache(long sceneId, String uid) {
        return LiveStateManager.a.getRoomIdFromCache(sceneId, uid);
    }

    public void runInLoop(String key, LifecycleRegistry owner, IDataProvider provider) {
        IDataProvider iDataProvider = (IDataProvider) ZeusTransformUtils.wrapperContextForParams(provider, IDataProvider.class, "com.byted.broadcast.lite");
        l.d(key, "key");
        l.d(owner, "owner");
        l.d(iDataProvider, "provider");
        LiveStateManager.a.runInLoop(key, owner, iDataProvider);
    }

    public void cancelLoop(String key) {
        l.d(key, "key");
        LiveStateManager.a.cancelLoop(key);
    }

    public void setCachePeriod(long scene, long time) {
        LiveStateManager.a.setCachePeriod(scene, time);
    }

    public UserLiveStatusModel getUserLiveStatusFromCache(long sceneId, String uid) {
        return LiveStateManager.a.getUserLiveStatusFromCache(sceneId, uid);
    }
}
