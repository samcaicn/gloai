package com.bytedance.android.livesdk.player.monitor;

import com.bytedance.android.livesdk.player.LivePlayerAppLogger;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.LivePlayerSpmLogger;
import com.bytedance.android.livesdk.player.log.LivePlayerUniformLogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerALogger;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.log.ILivePlayerAppLogger;
import com.bytedance.android.livesdkapi.log.ILivePlayerExceptionLogger;
import com.bytedance.android.livesdkapi.log.ILivePlayerLogger;
import com.bytedance.android.livesdkapi.log.ILivePlayerUniformLogger;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LivePlayerLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0019H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\n\u0010\u0013\u001a\u0004\u0018\u00010\u001dH\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u001eH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/player/monitor/LivePlayerLogger;", "Lcom/bytedance/android/livesdkapi/log/ILivePlayerLogger;", "client", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;)V", "alogger", "Lcom/bytedance/android/livesdkapi/host/ILivePlayerALogger;", "appLogger", "Lcom/bytedance/android/livesdk/player/LivePlayerAppLogger;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/livesdkapi/model/PlayerMonitorConfig;", "exceptionLogger", "Lcom/bytedance/android/livesdk/player/monitor/LivePlayerExceptionLogger;", "paramsAssembler", "Lcom/bytedance/android/livesdk/player/monitor/LivePlayerLoggerAssembler;", "getParamsAssembler", "()Lcom/bytedance/android/livesdk/player/monitor/LivePlayerLoggerAssembler;", "spmLogger", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;", "uniformLogger", "Lcom/bytedance/android/livesdk/player/log/LivePlayerUniformLogger;", "getUniformLogger", "()Lcom/bytedance/android/livesdk/player/log/LivePlayerUniformLogger;", "vqosLogger", "Lcom/bytedance/android/livesdk/player/monitor/LivePlayerVqosLogger;", "Lcom/bytedance/android/livesdkapi/log/ILivePlayerAppLogger;", "Lcom/bytedance/android/livesdkapi/log/ILivePlayerExceptionLogger;", Api.KEY_LAUNCH, "", "Lcom/bytedance/android/livesdkapi/log/ILivePlayerUniformLogger;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVqosLogger;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.monitor.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerLogger implements ILivePlayerLogger {
    private final PlayerMonitorConfig a;
    private final LivePlayerAppLogger b;
    private final LivePlayerVqosLogger c;
    private final ILivePlayerSpmLogger d;
    private final LivePlayerExceptionLogger e;
    private final ILivePlayerALogger f;
    private final LivePlayerUniformLogger g;
    private final LivePlayerLoggerAssembler h;

    public LivePlayerLogger(LivePlayerClient livePlayerClient) {
        ILivePlayerHostService hostService;
        l.e(livePlayerClient, "client");
        PlayerMonitorConfig playerMonitorConfig = (PlayerMonitorConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class), PlayerMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = playerMonitorConfig;
        this.b = playerMonitorConfig.getEnableAppLog() ? new LivePlayerAppLogger(new WeakReference(livePlayerClient)) : null;
        this.c = playerMonitorConfig.getEnableVqosLogger() ? new LivePlayerVqosLogger(new WeakReference(livePlayerClient)) : null;
        this.d = playerMonitorConfig.getEnableSpmLoggerLogger() ? (ILivePlayerSpmLogger) ZeusTransformUtils.preCheckCast(new LivePlayerSpmLogger(livePlayerClient), ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        this.e = playerMonitorConfig.getEnableExceptionLogger() ? new LivePlayerExceptionLogger(livePlayerClient) : null;
        this.f = (!playerMonitorConfig.getEnableALogger() || (hostService = LivePlayerService.INSTANCE.hostService()) == null) ? null : hostService.alog();
        this.g = playerMonitorConfig.getEnableUniformLogger() ? new LivePlayerUniformLogger(livePlayerClient) : null;
        this.h = new LivePlayerLoggerAssembler(livePlayerClient);
    }

    /* renamed from: a, reason: from getter */
    public final LivePlayerUniformLogger getG() {
        return this.g;
    }

    /* renamed from: b, reason: from getter */
    public final LivePlayerLoggerAssembler getH() {
        return this.h;
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLogger
    public void launch() {
        LivePlayerExceptionLogger livePlayerExceptionLogger = this.e;
        if (livePlayerExceptionLogger != null) {
            livePlayerExceptionLogger.launch();
        }
        LivePlayerAppLogger livePlayerAppLogger = this.b;
        if (livePlayerAppLogger != null) {
            livePlayerAppLogger.launch();
        }
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLogger
    public ILivePlayerAppLogger appLogger() {
        return (ILivePlayerAppLogger) ZeusTransformUtils.preCheckCast(this.b, ILivePlayerAppLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLogger
    public ILivePlayerVqosLogger vqosLogger() {
        return (ILivePlayerVqosLogger) ZeusTransformUtils.preCheckCast(this.c, ILivePlayerVqosLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLogger
    /* renamed from: spmLogger, reason: from getter */
    public ILivePlayerSpmLogger getD() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLogger
    /* renamed from: alogger, reason: from getter */
    public ILivePlayerALogger getF() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLogger
    public ILivePlayerExceptionLogger exceptionLogger() {
        return (ILivePlayerExceptionLogger) ZeusTransformUtils.preCheckCast(this.e, ILivePlayerExceptionLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerLogger
    public ILivePlayerUniformLogger uniformLogger() {
        return (ILivePlayerUniformLogger) ZeusTransformUtils.preCheckCast(this.g, ILivePlayerUniformLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
