package com.bytedance.android.livesdk.player.log;

import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.PlayerEventHub;
import com.bytedance.android.livesdk.player.monitor.LivePlayerLogger;
import com.bytedance.android.livesdkapi.log.ILivePlayerAppLogger;
import com.bytedance.android.livesdkapi.log.ILivePlayerUniformLogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerSpmLogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.sdk.widgets.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: LivePlayerUniformLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J6\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/player/log/LivePlayerUniformLogger;", "Lcom/bytedance/android/livesdkapi/log/ILivePlayerUniformLogger;", "client", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Lcom/bytedance/android/livesdk/player/LivePlayerClient;)V", "EXCEPTION_EVENT_KEY_TEA", "", "getEXCEPTION_EVENT_KEY_TEA", "()Ljava/lang/String;", "EXCEPTION_EVENT_KEY_VQOS", "getEXCEPTION_EVENT_KEY_VQOS", "getClient", "()Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "logException", "", "exceptionName", "exceptionReason", "exceptionExtraParams", "", "reportToVqos", "", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerUniformLogger implements ILivePlayerUniformLogger {
    private final String a;
    private final String b;
    private final LivePlayerClient c;

    public LivePlayerUniformLogger(LivePlayerClient livePlayerClient) {
        l.e(livePlayerClient, "client");
        this.c = livePlayerClient;
        this.a = "livesdk_live_player_exception";
        this.b = "live_player_exception";
    }

    @Override // com.bytedance.android.livesdkapi.log.ILivePlayerUniformLogger
    public void logException(String exceptionName, String exceptionReason, Map<String, String> exceptionExtraParams, boolean reportToVqos) {
        e<Map<String, String>> x;
        ILivePlayerSpmLogger d;
        ILivePlayerAppLogger appLogger;
        ILivePlayerVqosLogger vqosLogger;
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(exceptionExtraParams, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.e(exceptionName, "exceptionName");
        l.e(exceptionReason, "exceptionReason");
        this.c.getPlayerContext().v();
        if (reportToVqos) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception_type", exceptionName);
            jSONObject.put("exception_reason", exceptionReason);
            if (map != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), entry.getValue());
                }
            }
            LivePlayerLogger livePlayerLogger = this.c.getLivePlayerLogger();
            if (livePlayerLogger != null && (vqosLogger = livePlayerLogger.vqosLogger()) != null) {
                vqosLogger.vqosMonitor(this.a, null, jSONObject);
            }
        }
        HashMap c = ak.c(new n[]{t.a("exception_type", exceptionName), t.a("exception_reason", exceptionReason)});
        if (map != null) {
            c.putAll(map);
        }
        LivePlayerLogger livePlayerLogger2 = this.c.getLivePlayerLogger();
        if (livePlayerLogger2 != null && (appLogger = livePlayerLogger2.appLogger()) != null) {
            appLogger.teaLog(this.b, (Map) ZeusTransformUtils.preCheckCast(c, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        LivePlayerLogger livePlayerLogger3 = this.c.getLivePlayerLogger();
        if (livePlayerLogger3 != null && (d = livePlayerLogger3.getD()) != null) {
            ILivePlayerSpmLogger.DefaultImpls.logPlayerException$default(d, "[Exception Occurred]: " + exceptionName, !ZeusTransformUtils.instanceOf(c, HashMap.class) ? null : c, false, 4, null);
        }
        IRoomEventHub eventHub = this.c.getEventHub();
        PlayerEventHub playerEventHub = (PlayerEventHub) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(eventHub, PlayerEventHub.class) ? eventHub : null, PlayerEventHub.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (playerEventHub == null || (x = playerEventHub.x()) == null) {
            return;
        }
        x.setValue(c);
    }
}
