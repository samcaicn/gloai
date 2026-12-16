package com.bytedance.android.monitorV2.forest;

import com.bytedance.android.monitorV2.l.b;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.ResourceReporter;
import com.bytedance.forest.delegates.FetchResultReportDelegate;
import com.bytedance.forest.model.Response;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: ForestMonitorHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/monitorV2/forest/ForestMonitorHelper;", "", "()V", "startMonitor", "", "com.bytedance.android.hybrid.monitor.resourceloader-f"}, k = 1, mv = {1, 1, 15})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ForestMonitorHelper {
    public static final ForestMonitorHelper INSTANCE = new ForestMonitorHelper();

    private ForestMonitorHelper() {
    }

    /* compiled from: ForestMonitorHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JL\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"com/bytedance/android/monitorV2/forest/ForestMonitorHelper$startMonitor$delegate$1", "Lcom/bytedance/forest/delegates/FetchResultReportDelegate;", "onReportResult", "", "eventName", "", "data", "", "", "extra", "response", "Lcom/bytedance/forest/model/Response;", "com.bytedance.android.hybrid.monitor.resourceloader-f"}, k = 1, mv = {1, 1, 15})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a implements FetchResultReportDelegate {
        a() {
        }

        @Override // com.bytedance.forest.delegates.FetchResultReportDelegate
        public void onReportResult(String str, Map<String, ? extends Map<String, ? extends Object>> map, Map<String, ? extends Object> map2, Response response) {
            Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(str, "eventName");
            l.d(map3, "data");
            l.d(map4, "extra");
            l.d(response, "response");
            Object obj = map4.get("rl_container_uuid");
            if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
                obj = null;
            }
            String str2 = (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str2 != null) {
                ContainerStandardApi.a.a(null, str2, str, new JSONObject(map3));
            } else {
                b.c("ForestMonitorHelper", "monitorId is null, skip");
            }
        }
    }

    public final void startMonitor() {
        ResourceReporter.a.a((FetchResultReportDelegate) ZeusTransformUtils.preCheckCast(new a(), FetchResultReportDelegate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
