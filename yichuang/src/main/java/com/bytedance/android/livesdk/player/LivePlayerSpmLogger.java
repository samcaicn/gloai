package com.bytedance.android.livesdk.player;

import android.util.Log;
import com.bytedance.android.live.player.utils.PlayerALogger;
import com.bytedance.android.livesdk.player.monitor.LivePlayerLogger;
import com.bytedance.android.livesdk.player.monitor.LivePlayerLoggerAssembler;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;

/* compiled from: LivePlayerSpmLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J@\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u0010\u0011\u001a\u00020\fH\u0016JH\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0010H\u0016J@\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u0010\u0011\u001a\u00020\fH\u0016J@\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u0010\u0011\u001a\u00020\fH\u0016J@\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u0010\u0011\u001a\u00020\fH\u0016J@\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u0010\u0011\u001a\u00020\fH\u0016J@\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u0010\u0011\u001a\u00020\fH\u0016Jl\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0015j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010`\u00172\u0006\u0010 \u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u0010\"\u001a\u00020\u0010H\u0002J<\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00160\u0015j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016`\u00172\u0006\u0010 \u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0010H\u0002JP\u0010$\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00102&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u0010%\u001a\u00020\fH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/player/LivePlayerSpmLogger;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;", "client", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;)V", "getClient", "()Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "loggerConfig", "Lcom/bytedance/android/livesdkapi/model/PlayerMonitorConfig;", "spmConfig", "Lcom/bytedance/android/livesdkapi/model/PlayerSpmLoggerConfig;", "isSimpleLog", "", "logAudio", "", "msg", "", "simple", "logCallStack", "logLifeCycle", "extras", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "logPlayerClient", "subTag", "logPlayerClientEventHub", "logPlayerException", "logPlayerMonitor", "logPlayerView", "logPlayerWidget", "reportComplexSpm", "spm", "logSuffix", "threadInfo", "reportSimpleSpm", "reportSpm", "simpleLog", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LivePlayerSpmLogger implements ILivePlayerSpmLogger {
    private final LivePlayerClient client;
    private final PlayerMonitorConfig loggerConfig;
    private final PlayerSpmLoggerConfig spmConfig;

    public LivePlayerSpmLogger(LivePlayerClient livePlayerClient) {
        kotlin.jvm.internal.l.e(livePlayerClient, "client");
        this.client = livePlayerClient;
        this.spmConfig = (PlayerSpmLoggerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class), PlayerSpmLoggerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.loggerConfig = (PlayerMonitorConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class), PlayerMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final LivePlayerClient getClient() {
        return this.client;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerClient(String msg, HashMap<String, Object> extras, boolean simple, String subTag) {
        String str;
        kotlin.jvm.internal.l.e(msg, "msg");
        kotlin.jvm.internal.l.e(subTag, "subTag");
        StringBuilder sb = new StringBuilder();
        sb.append("player_player_client");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(subTag, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
            str = '_' + subTag;
        } else {
            str = "";
        }
        sb.append(str);
        reportSpm("a100.b9000.a600", msg, sb.toString(), extras, simple);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logLifeCycle(String msg, HashMap<String, Object> extras, boolean simple) {
        kotlin.jvm.internal.l.e(msg, "msg");
        reportSpm("a100.b9000.a200", msg, "player_lifecycle", extras, simple);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerClientEventHub(String msg, HashMap<String, Object> extras, boolean simple) {
        kotlin.jvm.internal.l.e(msg, "msg");
        reportSpm("a100.b9000.a300", msg, "player_event_hub", extras, simple);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerView(String msg, HashMap<String, Object> extras, boolean simple) {
        kotlin.jvm.internal.l.e(msg, "msg");
        reportSpm("a100.b9000.a400", msg, "player_player_view", extras, simple);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerWidget(String msg, HashMap<String, Object> extras, boolean simple) {
        kotlin.jvm.internal.l.e(msg, "msg");
        reportSpm("a100.b9000.a500", msg, "player_player_widget", extras, simple);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerMonitor(String msg, HashMap<String, Object> extras, boolean simple) {
        kotlin.jvm.internal.l.e(msg, "msg");
        reportSpm("a100.b9000.a900", msg, "player_player_monitor", extras, simple);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerException(String msg, HashMap<String, Object> extras, boolean simple) {
        kotlin.jvm.internal.l.e(msg, "msg");
        reportSpm("a100.b9000.a1000", msg, "player_player_exception", extras, simple);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logAudio(String msg, boolean simple) {
        kotlin.jvm.internal.l.e(msg, "msg");
        reportSpm("a100.b9000.a700", msg, "player_player_audio", null, simple);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logCallStack(String msg) {
        ILivePlayerHostService hostService;
        kotlin.jvm.internal.l.e(msg, "msg");
        if (((PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPrintCallStack() && (hostService = LivePlayerService.INSTANCE.hostService()) != null && hostService.isLocalTest()) {
            ILivePlayerSpmLogger.DefaultImpls.logPlayerClient$default(this, msg + " call stacktrace : " + Log.getStackTraceString(new Throwable()), null, true, null, 10, null);
        }
    }

    private final void reportSpm(String spm, String msg, String logSuffix, HashMap<String, Object> extras, boolean simpleLog) {
        ExecutorService executorService;
        ExecutorService executorService2;
        try {
            if (isSimpleLog() || simpleLog) {
                executorService = q.a;
                executorService.submit((Runnable) ZeusTransformUtils.preCheckCast(new a(spm, msg, logSuffix), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                StringBuilder sb = new StringBuilder();
                Thread currentThread = Thread.currentThread();
                kotlin.jvm.internal.l.c(currentThread, "Thread.currentThread()");
                sb.append(currentThread.getName());
                sb.append(':');
                Thread currentThread2 = Thread.currentThread();
                kotlin.jvm.internal.l.c(currentThread2, "Thread.currentThread()");
                sb.append(currentThread2.getId());
                String sb2 = sb.toString();
                executorService2 = q.a;
                executorService2.submit((Runnable) ZeusTransformUtils.preCheckCast(new b(spm, msg, logSuffix, extras, sb2), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerSpmLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements Runnable {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        a(String str, String str2, String str3) {
            this.b = str;
            this.c = str2;
            this.d = str3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LivePlayerSpmLogger.this.reportSimpleSpm(this.b, this.c, this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LivePlayerSpmLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Runnable {
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ HashMap e;
        final /* synthetic */ String f;

        b(String str, String str2, String str3, HashMap hashMap, String str4) {
            this.b = str;
            this.c = str2;
            this.d = str3;
            this.e = hashMap;
            this.f = str4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LivePlayerSpmLogger.this.reportComplexSpm(this.b, this.c, this.d, this.e, this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, String> reportComplexSpm(String spm, String msg, String logSuffix, HashMap<String, Object> extras, String threadInfo) {
        LivePlayerLogger livePlayerLogger;
        LivePlayerLoggerAssembler h;
        HashMap<String, String> assembleFullParams;
        LivePlayerClient livePlayerClient = this.client;
        if (!ZeusTransformUtils.instanceOf(livePlayerClient, LivePlayerClient.class)) {
            livePlayerClient = null;
        }
        if (livePlayerClient != null && (livePlayerLogger = livePlayerClient.getLivePlayerLogger()) != null && (h = livePlayerLogger.getH()) != null && (assembleFullParams = h.assembleFullParams()) != null) {
            Spm a2 = Spm.INSTANCE.a(spm);
            Objects.requireNonNull(assembleFullParams, "null cannot be cast to non-null type kotlin.collections.HashMap<kotlin.String, kotlin.Any> /* = java.util.HashMap<kotlin.String, kotlin.Any> */");
            Spm aliasAppend = a2.args((Map) ZeusTransformUtils.preCheckCast(assembleFullParams, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).aliasAppend(msg);
            Map map = (Map) ZeusTransformUtils.preCheckCast(extras, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!(map == null || map.isEmpty())) {
                aliasAppend.addArgs((Map) ZeusTransformUtils.preCheckCast(extras, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (this.spmConfig.getUseSpmLog()) {
                com.bytedance.android.logsdk.format.a.a(aliasAppend, logSuffix);
            } else {
                PlayerALogger.d("ttlive_logger_" + logSuffix, aliasAppend.log());
            }
            return assembleFullParams;
        }
        return new HashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, Object> reportSimpleSpm(String spm, String msg, String logSuffix) {
        LivePlayerLogger livePlayerLogger;
        LivePlayerLoggerAssembler h;
        HashMap<String, String> assembleBaseParams;
        LivePlayerClient livePlayerClient = this.client;
        if (!ZeusTransformUtils.instanceOf(livePlayerClient, LivePlayerClient.class)) {
            livePlayerClient = null;
        }
        if (livePlayerClient != null && (livePlayerLogger = livePlayerClient.getLivePlayerLogger()) != null && (h = livePlayerLogger.getH()) != null && (assembleBaseParams = h.assembleBaseParams()) != null) {
            Spm a2 = Spm.INSTANCE.a(spm);
            Objects.requireNonNull(assembleBaseParams, "null cannot be cast to non-null type kotlin.collections.HashMap<kotlin.String, kotlin.Any> /* = java.util.HashMap<kotlin.String, kotlin.Any> */");
            Spm aliasAppend = a2.args((Map) ZeusTransformUtils.preCheckCast(assembleBaseParams, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).aliasAppend(msg);
            if (this.spmConfig.getUseSpmLog()) {
                com.bytedance.android.logsdk.format.a.a(aliasAppend, logSuffix);
            } else {
                PlayerALogger.d("ttlive_logger_" + logSuffix, aliasAppend.log());
            }
        }
        return new HashMap<>();
    }

    private final boolean isSimpleLog() {
        return this.spmConfig.getSimpleLog();
    }
}
