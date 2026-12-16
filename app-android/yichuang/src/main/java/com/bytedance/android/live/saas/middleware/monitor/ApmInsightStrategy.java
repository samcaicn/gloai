package com.bytedance.android.live.saas.middleware.monitor;

import android.util.Log;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.framwork.core.apm.SDKMonitorUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.d.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: ApmInsightStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u001c\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0002JH\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0016J&\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\u001e\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0016J$\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020#H\u0016J$\u0010$\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020#H\u0016J&\u0010%\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J>\u0010&\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u00042\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010(2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020*\u0018\u00010(H\u0002J0\u0010&\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\b\u0010+\u001a\u0004\u0018\u00010\n2\b\u0010)\u001a\u0004\u0018\u00010\n2\b\u0010,\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010-\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u0004H\u0016J$\u0010-\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020#H\u0016J$\u0010.\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020#H\u0016J$\u0010/\u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010\"\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020#H\u0016JH\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0016J.\u00102\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J$\u00103\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00192\b\u00104\u001a\u0004\u0018\u00010\nH\u0016J\u001e\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002J\u0010\u00107\u001a\u00020\b2\u0006\u00108\u001a\u00020\u0004H\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u00069"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/monitor/ApmInsightStrategy;", "Lcom/bytedance/android/live/saas/middleware/monitor/IMonitorReport;", "()V", "tag", "", "getTag", "()Ljava/lang/String;", "checkDimension", "", "extra", "Lorg/json/JSONObject;", "ensureNotReachHere", "t", "", "msg", "isLocalTest", "", "monitorApiError", "duration", "", "sendTime", "sendUrl", "sendIp", "traceCode", "status", "", "extJson", "monitorCommonLog", "logType", "serviceName", "monitorDebugReal", "value", "monitorDirectOnCount", "type", "key", "", "monitorDirectOnTimer", "monitorDuration", "monitorEvent", "dim", "", "metric", "", "category", "extraLog", "monitorOnCount", "monitorOnStore", "monitorOnTimer", "monitorSLA", "sendDuration", "monitorStatusAndDuration", "monitorStatusRate", "logExtra", "toDimension", "", "warningNotImpl", "name", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ApmInsightStrategy extends IMonitorReport {
    private final String tag = "ApmInsightStrategy";

    public final String getTag() {
        return this.tag;
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorApiError(long duration, long sendTime, String sendUrl, String sendIp, String traceCode, int status, JSONObject extJson) {
        warningNotImpl("monitorApiError");
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorOnCount(String type, String key, float value) {
        warningNotImpl("monitorOnCount");
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorOnCount(String type, String key) {
        warningNotImpl("monitorOnCount");
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorDirectOnCount(String type, String key, float value) {
        warningNotImpl("monitorDirectOnCount");
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorOnStore(String type, String key, float value) {
        warningNotImpl("monitorOnStore");
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorDuration(String serviceName, JSONObject duration, JSONObject extra) {
        if (isLocalTest()) {
            checkDimension(extra);
            if (duration == null) {
                l.a();
            }
            duration.getDouble("duration");
        }
        Map<String, String> dimension = toDimension(extra);
        Double valueOf = duration != null ? Double.valueOf(duration.getDouble("duration")) : null;
        monitorEvent(serviceName, dimension, ak.a(t.a("duration", Double.valueOf(valueOf != null ? valueOf.doubleValue() : 0.0d))));
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorStatusRate(String serviceName, int status, JSONObject logExtra) {
        if (isLocalTest()) {
            checkDimension(logExtra);
        }
        Map<String, String> dimension = toDimension(logExtra);
        dimension.put("status", String.valueOf(status));
        monitorEvent(serviceName, dimension, null);
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorCommonLog(String logType, JSONObject extra) {
        if (isLocalTest()) {
            checkDimension(extra);
        }
        monitorEvent(logType, toDimension(extra), null);
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorCommonLog(String logType, String serviceName, JSONObject extra) {
        if (isLocalTest()) {
            checkDimension(extra);
        }
        Map<String, String> dimension = toDimension(extra);
        if (serviceName == null) {
            serviceName = "";
        }
        dimension.put("service", serviceName);
        monitorEvent(logType, dimension, null);
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorSLA(long sendDuration, long sendTime, String sendUrl, String sendIp, String traceCode, int status, JSONObject extJson) {
        warningNotImpl("monitorSLA");
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorStatusAndDuration(String serviceName, int status, JSONObject duration, JSONObject extra) {
        if (isLocalTest()) {
            checkDimension(extra);
            if (duration == null) {
                l.a();
            }
            duration.getDouble("duration");
        }
        Map<String, String> dimension = toDimension(extra);
        dimension.put("status", String.valueOf(status));
        Double valueOf = duration != null ? Double.valueOf(duration.getDouble("duration")) : null;
        monitorEvent(serviceName, dimension, ak.a(t.a("duration", Double.valueOf(valueOf != null ? valueOf.doubleValue() : 0.0d))));
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorDebugReal(String value, String traceCode) {
        warningNotImpl("monitorDebugReal");
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorDebugReal(String value) {
        warningNotImpl("monitorDebugReal");
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorDirectOnTimer(String type, String key, float value) {
        if (key == null) {
            key = "key";
        }
        monitorEvent(type, null, ak.a(t.a(key, Double.valueOf(value))));
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorOnTimer(String type, String key, float value) {
        warningNotImpl("monitorOnTimer");
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void ensureNotReachHere(Throwable t, String msg) {
        warningNotImpl("ensureNotReachHere");
    }

    @Override // com.bytedance.android.live.saas.middleware.monitor.IMonitorReport
    public void monitorEvent(String serviceName, JSONObject category, JSONObject metric, JSONObject extraLog) {
        SDKMonitorUtils.getInstance(MonitorContext2B.sdkAppId).monitorEvent(serviceName, category, metric, extraLog);
    }

    private final boolean isLocalTest() {
        return l.a(BDLiveSdk.getAppInfo().channel(), "local_test");
    }

    private final void warningNotImpl(String name) {
        if (isLocalTest()) {
            Log.e("tag", "monitorApiError not impl");
        }
    }

    private final void checkDimension(JSONObject extra) {
        boolean z;
        if (extra != null) {
            Iterator<String> keys = extra.keys();
            l.b(keys, "extra.keys()");
            Iterator a = h.a(keys).a();
            while (true) {
                z = false;
                if (!a.hasNext()) {
                    break;
                }
                try {
                    extra.getString((String) ZeusTransformUtils.preCheckCast(a.next(), String.class, "com.byted.broadcast.lite"));
                    z = true;
                } catch (Exception e) {
                    Log.e(this.tag, "error convert", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
                }
                if (!z) {
                    z = true;
                    break;
                }
            }
            if (z) {
                Iterator<String> keys2 = extra.keys();
                l.b(keys2, "extra.keys()");
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("extra must all can convert to string!" + h.a(h.c(h.a(keys2), (Function1) ZeusTransformUtils.preCheckCast(new ApmInsightStrategy$checkDimension$info$1(extra), Function1.class, "com.byted.broadcast.lite")), (CharSequence) ZeusTransformUtils.preCheckCast(",", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)), Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void monitorEvent(String type, Map<String, String> dim, Map<String, Double> metric) {
        SDKMonitorUtils.getInstance(MonitorContext2B.sdkAppId).monitorEvent(type, (Map) ZeusTransformUtils.wrapperContextForParams(dim, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.wrapperContextForParams(metric, Map.class, "com.byted.broadcast.lite"));
    }

    private final Map<String, String> toDimension(JSONObject extra) {
        if (extra == null) {
            return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = extra.keys();
        l.b(keys, "extra.keys()");
        Iterator a = h.a(keys).a();
        while (a.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(a.next(), String.class, "com.byted.broadcast.lite");
            try {
                Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                l.b(str, "it");
                String string = extra.getString(str);
                l.b(string, "extra.getString(it)");
                map.put(str, string);
            } catch (Exception e) {
                Log.e(this.tag, "error convert", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        return (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
    }
}
