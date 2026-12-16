package com.bytedance.android.livesdk.player;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerBusiness;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerBusinessManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.GameReportHelper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* compiled from: PlayerBusinessManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J'\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\b\b\u0000\u0010\f*\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u0007H\u0016¢\u0006\u0002\u0010\u000eJ-\u0010\u000f\u001a\u00020\u0010\"\b\b\u0000\u0010\f*\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\f0\u00072\u0006\u0010\u000b\u001a\u0002H\fH\u0016¢\u0006\u0002\u0010\u0011R$\u0010\u0005\u001a\u0018\u0012\u000e\u0012\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/player/PlayerBusinessManager;", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusinessManager;", "client", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;)V", "businessMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusiness;", "getClient", "()Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "business", "T", "type", "(Ljava/lang/Class;)Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusiness;", GameReportHelper.REGISTER, "", "(Ljava/lang/Class;Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerBusiness;)V", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.z, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PlayerBusinessManager implements IPlayerBusinessManager {
    private final ConcurrentHashMap<Class<? extends IPlayerBusiness>, IPlayerBusiness> a;
    private final LivePlayerClient b;

    public PlayerBusinessManager(LivePlayerClient livePlayerClient) {
        kotlin.jvm.internal.l.e(livePlayerClient, "client");
        this.b = livePlayerClient;
        this.a = new ConcurrentHashMap<>();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerBusinessManager
    public <T extends IPlayerBusiness> void register(Class<T> type, T business) {
        IPlayerBusiness iPlayerBusiness = (IPlayerBusiness) ZeusTransformUtils.wrapperContextForParams(business, IPlayerBusiness.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.e(type, "type");
        kotlin.jvm.internal.l.e(iPlayerBusiness, "business");
        ((Map) ZeusTransformUtils.preCheckCast(this.a, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(type, iPlayerBusiness);
        iPlayerBusiness.init((ILivePlayerClient) ZeusTransformUtils.preCheckCast(this.b, ILivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerBusinessManager
    public <T extends IPlayerBusiness> T business(Class<T> type) {
        kotlin.jvm.internal.l.e(type, "type");
        IPlayerBusiness iPlayerBusiness = this.a.get(type);
        if (!ZeusTransformUtils.instanceOf(iPlayerBusiness, IPlayerBusiness.class)) {
            iPlayerBusiness = null;
        }
        return (T) ZeusTransformUtils.preCheckCast(iPlayerBusiness, IPlayerBusiness.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
