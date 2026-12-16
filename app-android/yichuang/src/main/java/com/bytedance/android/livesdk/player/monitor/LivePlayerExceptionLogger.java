package com.bytedance.android.livesdk.player.monitor;

import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.log.ILivePlayerExceptionLogger;
import com.bytedance.android.livesdkapi.log.IPlayerBlackScreenMonitor;
import com.bytedance.android.livesdkapi.log.IPlayerStallMonitor;
import com.bytedance.android.livesdkapi.log.IPlayerTrafficMonitor;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LivePlayerExceptionLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u001e\u0010\u0005\u001a\u0012\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u0007\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/player/monitor/LivePlayerExceptionLogger;", "Lcom/bytedance/android/livesdkapi/log/ILivePlayerExceptionLogger;", "client", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;)V", "blackScreenMonitorRef", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/livesdk/player/monitor/PlayerBlackScreenMonitor;", "kotlin.jvm.PlatformType", "stallMonitor", "Lcom/bytedance/android/livesdkapi/log/IPlayerStallMonitor;", "trafficMonitor", "Lcom/bytedance/android/livesdkapi/log/IPlayerTrafficMonitor;", "blackMonitor", "Lcom/bytedance/android/livesdkapi/log/IPlayerBlackScreenMonitor;", "handleDataFromStreamTraceEvent", "", Api.KEY_V1, "Lorg/json/JSONObject;", Api.KEY_LAUNCH, "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.monitor.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerExceptionLogger implements ILivePlayerExceptionLogger {
    private final IPlayerTrafficMonitor a;
    private final IPlayerStallMonitor b;
    private final WeakReference<PlayerBlackScreenMonitor> c;

    public LivePlayerExceptionLogger(LivePlayerClient livePlayerClient) {
        l.e(livePlayerClient, "client");
        this.a = ((PlayerMonitorConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class), PlayerMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableTrafficMonitor() ? (IPlayerTrafficMonitor) ZeusTransformUtils.preCheckCast(new PlayerTrafficMonitor(livePlayerClient), IPlayerTrafficMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        this.b = ((PlayerMonitorConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class), PlayerMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableStallMonitor() ? (IPlayerStallMonitor) ZeusTransformUtils.preCheckCast(new PlayerStallMonitor(livePlayerClient), IPlayerStallMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        this.c = ((PlayerMonitorConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class), PlayerMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnableBlackScreenMonitor() ? new WeakReference<>(new PlayerBlackScreenMonitor(livePlayerClient)) : null;
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerExceptionLogger
    public void launch() {
        PlayerBlackScreenMonitor playerBlackScreenMonitor;
        IPlayerTrafficMonitor iPlayerTrafficMonitor = this.a;
        if (iPlayerTrafficMonitor != null) {
            iPlayerTrafficMonitor.launch();
        }
        WeakReference<PlayerBlackScreenMonitor> weakReference = this.c;
        if (weakReference != null && (playerBlackScreenMonitor = (PlayerBlackScreenMonitor) ZeusTransformUtils.preCheckCast(weakReference.get(), PlayerBlackScreenMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
            playerBlackScreenMonitor.launch();
        }
        IPlayerStallMonitor iPlayerStallMonitor = this.b;
        if (iPlayerStallMonitor != null) {
            iPlayerStallMonitor.launch();
        }
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerExceptionLogger
    public IPlayerBlackScreenMonitor blackMonitor() {
        WeakReference<PlayerBlackScreenMonitor> weakReference = this.c;
        return (IPlayerBlackScreenMonitor) ZeusTransformUtils.preCheckCast(weakReference != null ? (PlayerBlackScreenMonitor) ZeusTransformUtils.preCheckCast(weakReference.get(), PlayerBlackScreenMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, IPlayerBlackScreenMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerExceptionLogger
    /* renamed from: trafficMonitor, reason: from getter */
    public IPlayerTrafficMonitor getA() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerExceptionLogger
    /* renamed from: stallMonitor, reason: from getter */
    public IPlayerStallMonitor getB() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerExceptionLogger
    public void handleDataFromStreamTraceEvent(JSONObject event) {
        l.e(event, Api.KEY_V1);
        IPlayerTrafficMonitor a = getA();
        if (a != null) {
            a.insertDataForTrafficEvent(event);
        }
        IPlayerStallMonitor b = getB();
        if (b != null) {
            b.stallDetectFromStreamTrace(event);
        }
    }
}
