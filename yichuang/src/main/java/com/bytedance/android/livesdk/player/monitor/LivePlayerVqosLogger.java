package com.bytedance.android.livesdk.player.monitor;

import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.s;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* compiled from: LivePlayerVqosLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001c\u0010\u000e\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016J$\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\rH\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/player/monitor/LivePlayerVqosLogger;", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerVqosLogger;", "client", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/livesdk/player/LivePlayerClient;", "(Ljava/lang/ref/WeakReference;)V", "getClient", "()Ljava/lang/ref/WeakReference;", "timeFormat", "Ljava/text/SimpleDateFormat;", "asyncSendLiveLog", "", PlayerMonitorEvent.LEVEL_INFO, "Lorg/json/JSONObject;", "asyncSendLiveLogV2", "tag", "", "genReportKeyName", "name", "markStart", "resetMark", "vqosMonitor", "msg", "jsonObject", "extra", "Companion", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* renamed from: com.bytedance.android.livesdk.player.monitor.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LivePlayerVqosLogger implements ILivePlayerVqosLogger {
    public static final a a = new a(null);
    private static final kotlin.g d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    private final SimpleDateFormat b;
    private final WeakReference<LivePlayerClient> c;

    public LivePlayerVqosLogger(WeakReference<LivePlayerClient> weakReference) {
        l.e(weakReference, "client");
        this.c = weakReference;
        this.b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS");
    }

    /* compiled from: LivePlayerVqosLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/player/monitor/LivePlayerVqosLogger$Companion;", "", "()V", "streamTraceLogger", "Lcom/bytedance/android/livesdk/player/LivePlayerStreamTracer;", "getStreamTraceLogger", "()Lcom/bytedance/android/livesdk/player/LivePlayerStreamTracer;", "streamTraceLogger$delegate", "Lkotlin/Lazy;", "live-player-impl_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        public final s a() {
            kotlin.g gVar = LivePlayerVqosLogger.d;
            a aVar = LivePlayerVqosLogger.a;
            return (s) ZeusTransformUtils.preCheckCast(gVar.a(), s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: LivePlayerVqosLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/player/LivePlayerStreamTracer;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* renamed from: com.bytedance.android.livesdk.player.monitor.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function0<s> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s invoke() {
            return new s();
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger
    public void markStart() {
        a.a().markStart();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger
    public void resetMark() {
        a.a().resetMark();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger
    public void asyncSendLiveLog(JSONObject info) {
        a.a().asyncSendLiveLog(info);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger
    public void asyncSendLiveLogV2(JSONObject info, String tag) {
        a.a().asyncSendLiveLogV2(info, tag);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger
    public void vqosMonitor(String msg, JSONObject jsonObject, JSONObject extra) {
        String str;
        LivePlayerLogger livePlayerLogger;
        LivePlayerLoggerAssembler h;
        l.e(msg, "msg");
        PlayerMonitorEvent playerMonitorEvent = new PlayerMonitorEvent(msg, null, null, null, 14, null);
        JSONObject jSONObject = null;
        if (jsonObject == null) {
            LivePlayerClient livePlayerClient = (LivePlayerClient) ZeusTransformUtils.preCheckCast(this.c.get(), LivePlayerClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            jsonObject = (livePlayerClient == null || (livePlayerLogger = livePlayerClient.getLivePlayerLogger()) == null || (h = livePlayerLogger.getH()) == null) ? null : h.assembleFullParamsJson();
        }
        if (jsonObject != null) {
            jsonObject.put("event_key", a(msg));
            Date time = playerMonitorEvent.getTime();
            if (time == null || (str = this.b.format(time)) == null) {
                str = "error time";
            }
            jsonObject.put("livesdk_time", str);
            jsonObject.put("livesdk_log_level", playerMonitorEvent.getLogLevel());
            if (extra != null) {
                Iterator<String> keys = extra.keys();
                l.c(keys, "extra.keys()");
                while (keys.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    jsonObject.put(str2, extra.get(str2));
                }
            }
            HashMap<String, Object> params = playerMonitorEvent.getParams();
            if (params != null) {
                Iterator it = ((Map) ZeusTransformUtils.preCheckCast(params, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    jsonObject.put(a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), a(entry.getValue().toString()));
                }
            }
            jSONObject = jsonObject;
        }
        if (jSONObject != null) {
            asyncSendLiveLogV2(jSONObject, "live_client_monitor_log");
        }
    }

    private final String a(String str) {
        if (n.b(str, "livesdk_", false, 2, (Object) null)) {
            return str;
        }
        return "livesdk_" + str;
    }
}
