package com.bytedance.android.livesdk.ability;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.ability.ILiveBasicAbility;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LiveBasicAbility.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/ability/LiveBasicAbility;", "Lcom/bytedance/android/livesdkapi/ability/ILiveBasicAbility;", "()V", "liveCoreService", "Lcom/bytedance/android/livesdk/ability/ILiveCoreService;", "getLiveCoreService", "()Lcom/bytedance/android/livesdk/ability/ILiveCoreService;", "setLiveCoreService", "(Lcom/bytedance/android/livesdk/ability/ILiveCoreService;)V", "livePlayerService", "Lcom/bytedance/android/livesdk/ability/ILivePlayerService;", "getLivePlayerService", "()Lcom/bytedance/android/livesdk/ability/ILivePlayerService;", "setLivePlayerService", "(Lcom/bytedance/android/livesdk/ability/ILivePlayerService;)V", "setupLiveCoreSDKEnv", "", "setupLivePlayerSDKEnv", "live-basic-ability_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveBasicAbility implements ILiveBasicAbility {
    private ILiveCoreService liveCoreService;
    private ILivePlayerService livePlayerService;

    public LiveBasicAbility() {
        e.a((Class<IService>) ILiveBasicAbility.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    public final ILiveCoreService getLiveCoreService() {
        return this.liveCoreService;
    }

    public final void setLiveCoreService(ILiveCoreService iLiveCoreService) {
        this.liveCoreService = (ILiveCoreService) ZeusTransformUtils.wrapperContextForParams(iLiveCoreService, ILiveCoreService.class, "com.byted.broadcast.lite");
    }

    public final ILivePlayerService getLivePlayerService() {
        return this.livePlayerService;
    }

    public final void setLivePlayerService(ILivePlayerService iLivePlayerService) {
        this.livePlayerService = (ILivePlayerService) ZeusTransformUtils.wrapperContextForParams(iLivePlayerService, ILivePlayerService.class, "com.byted.broadcast.lite");
    }

    public void setupLiveCoreSDKEnv() {
        ILiveCoreService iLiveCoreService = (ILiveCoreService) ZeusTransformUtils.preCheckCast(e.a(ILiveCoreService.class), ILiveCoreService.class, "com.byted.broadcast.lite");
        this.liveCoreService = iLiveCoreService;
        if (iLiveCoreService != null) {
            iLiveCoreService.setupLiveCoreSDKEnv();
        }
    }

    public void setupLivePlayerSDKEnv() {
        ILivePlayerService iLivePlayerService = (ILivePlayerService) ZeusTransformUtils.preCheckCast(e.a(ILivePlayerService.class), ILivePlayerService.class, "com.byted.broadcast.lite");
        this.livePlayerService = iLivePlayerService;
        if (iLivePlayerService != null) {
            iLivePlayerService.setupLivePlayerSDKEnv();
        }
    }
}
