package com.bytedance.android.livesdk.player.log;

import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.monitor.LivePlayerLogger;
import com.bytedance.android.livesdkapi.log.ILivePlayerLoggerAssembler;
import com.bytedance.android.livesdkapi.log.ILivePlayerUniformLogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: LivePlayerOuterLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J.\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000fH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\fH\u0016J@\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\f2&\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016JH\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\f2&\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\fH\u0016J@\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\f2&\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J@\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\f2&\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J@\u0010 \u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\f2&\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J@\u0010!\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\f2&\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J@\u0010\"\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\f2&\u0010\u0018\u001a\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019j\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/livesdk/player/log/LivePlayerOuterLogger;", "Lcom/bytedance/android/livesdkapi/roomplayer/IPlayerLogger;", "client", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "playerSpmLogger", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerSpmLogger;)V", "getClient", "()Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "feedbackException", "", "exception", "", "exceptionReason", "exceptionExtraParams", "", "logAssembler", "Lcom/bytedance/android/livesdkapi/log/ILivePlayerLoggerAssembler;", "logAudio", "msg", "simple", "", "logCallStack", "logLifeCycle", "extras", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "logPlayerClient", "subTag", "logPlayerClientEventHub", "logPlayerException", "logPlayerMonitor", "logPlayerView", "logPlayerWidget", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerOuterLogger implements IPlayerLogger {
    private final LivePlayerClient a;
    private final ILivePlayerSpmLogger b;

    public LivePlayerOuterLogger(LivePlayerClient livePlayerClient, ILivePlayerSpmLogger iLivePlayerSpmLogger) {
        ILivePlayerSpmLogger iLivePlayerSpmLogger2 = (ILivePlayerSpmLogger) ZeusTransformUtils.wrapperContextForParams(iLivePlayerSpmLogger, ILivePlayerSpmLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(livePlayerClient, "client");
        this.a = livePlayerClient;
        this.b = iLivePlayerSpmLogger2;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerClient(String msg, HashMap<String, Object> extras, boolean simple, String subTag) {
        l.e(msg, "msg");
        l.e(subTag, "subTag");
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.b;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logPlayerClient(msg, extras, simple, subTag);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logLifeCycle(String msg, HashMap<String, Object> extras, boolean simple) {
        l.e(msg, "msg");
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.b;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logLifeCycle(msg, extras, simple);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerClientEventHub(String msg, HashMap<String, Object> extras, boolean simple) {
        l.e(msg, "msg");
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.b;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logPlayerClientEventHub(msg, extras, simple);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerView(String msg, HashMap<String, Object> extras, boolean simple) {
        l.e(msg, "msg");
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.b;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logPlayerView(msg, extras, simple);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerWidget(String msg, HashMap<String, Object> extras, boolean simple) {
        l.e(msg, "msg");
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.b;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logPlayerWidget(msg, extras, simple);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logAudio(String msg, boolean simple) {
        l.e(msg, "msg");
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.b;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logAudio(msg, simple);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerMonitor(String msg, HashMap<String, Object> extras, boolean simple) {
        l.e(msg, "msg");
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.b;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logPlayerMonitor(msg, extras, simple);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logPlayerException(String msg, HashMap<String, Object> extras, boolean simple) {
        l.e(msg, "msg");
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.b;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logPlayerException(msg, extras, simple);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger
    public void logCallStack(String msg) {
        l.e(msg, "msg");
        ILivePlayerSpmLogger iLivePlayerSpmLogger = this.b;
        if (iLivePlayerSpmLogger != null) {
            iLivePlayerSpmLogger.logCallStack(msg);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger
    public void feedbackException(String exception, String exceptionReason, Map<String, String> exceptionExtraParams) {
        ILivePlayerUniformLogger uniformLogger;
        Set entrySet;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(exceptionExtraParams, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(exception, "exception");
        l.e(exceptionReason, "exceptionReason");
        Map b = ak.b(new n[]{t.a("exception_log_type", "feedback")});
        if (map != null && (entrySet = map.entrySet()) != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                b.put(entry.getKey(), entry.getValue());
            }
        }
        LivePlayerLogger livePlayerLogger = this.a.getLivePlayerLogger();
        if (livePlayerLogger == null || (uniformLogger = livePlayerLogger.uniformLogger()) == null) {
            return;
        }
        ILivePlayerUniformLogger.DefaultImpls.logException$default(uniformLogger, exception, exceptionReason, b, false, 8, null);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger
    public ILivePlayerLoggerAssembler logAssembler() {
        LivePlayerLogger livePlayerLogger = this.a.getLivePlayerLogger();
        return (ILivePlayerLoggerAssembler) ZeusTransformUtils.preCheckCast(livePlayerLogger != null ? livePlayerLogger.getH() : null, ILivePlayerLoggerAssembler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
