package org.chromium;

import android.util.Pair;
import com.ttnet.org.chromium.base.Reflect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class CronetAppProviderManager {
    private static final String ADAPTER_CLASS_NAME = "com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider";
    private static volatile CronetAppProviderManager sCronetAppProviderManager;
    private Object mCronetAppProviderAdapter;

    private CronetAppProviderManager() {
    }

    private String getStringAttribute(String str) {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            return obj == null ? "" : (String) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call(str).get(), String.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static CronetAppProviderManager inst() {
        if (sCronetAppProviderManager == null) {
            synchronized (CronetAppProviderManager.class) {
                if (sCronetAppProviderManager == null) {
                    sCronetAppProviderManager = new CronetAppProviderManager();
                }
            }
        }
        return sCronetAppProviderManager;
    }

    public void doLoadLibrary(String str) {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("doLoadLibrary", new Class[]{String.class}, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public String getAbi() {
        return getStringAttribute("getAbi");
    }

    public String getAppId() {
        return getStringAttribute("getAppId");
    }

    public String getAppName() {
        return getStringAttribute("getAppName");
    }

    public String getBypassBOEJSON() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return null;
            }
            return (String) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("getBypassBOEJSON").get(), String.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String getCarrierRegion() {
        return getStringAttribute("getCarrierRegion");
    }

    public String getChannel() {
        return getStringAttribute("getChannel");
    }

    public Map<String[], Pair<byte[], byte[]>> getClientOpaqueData() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return null;
            }
            return (Map) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("getClientOpaqueData").get(), Map.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String getCronetSoPath() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return null;
            }
            return (String) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("getCronetSoPath").get(), String.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String getDeviceBrand() {
        return getStringAttribute("getDeviceBrand");
    }

    public String getDeviceId() {
        return getStringAttribute("getDeviceId");
    }

    public String getDeviceModel() {
        return getStringAttribute("getDeviceModel");
    }

    public String getDevicePlatform() {
        return getStringAttribute("getDevicePlatform");
    }

    public String getDeviceType() {
        return getStringAttribute("getDeviceType");
    }

    public String getGetDomainDefaultJSON() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return null;
            }
            return (String) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("getGetDomainDefaultJSON").get(), String.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public Map<String, String> getGetDomainDependHostMap() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            return obj == null ? Collections.emptyMap() : (Map) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("getGetDomainDependHostMap").get(), Map.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return Collections.emptyMap();
        }
    }

    public String getHttpDnsRequestFlags() {
        return getStringAttribute("getHttpDnsRequestFlags");
    }

    public String getManifestVersionCode() {
        return getStringAttribute("getManifestVersionCode");
    }

    public String getNetAccessType() {
        return getStringAttribute("getNetAccessType");
    }

    public String getOSApi() {
        return getStringAttribute("getOSApi");
    }

    public String getOSVersion() {
        return getStringAttribute("getOSVersion");
    }

    public ArrayList<byte[]> getOpaqueData() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return null;
            }
            return (ArrayList) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("getOpaqueData").get(), ArrayList.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public int getProcessFlag() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return 0;
            }
            return ((Integer) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("getProcessFlag").get(), Integer.class, "com.byted.broadcast.lite")).intValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public Map<String, Pair<Integer, Integer>> getQuicHint() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return null;
            }
            return (Map) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("getQuicHint").get(), Map.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String getRegion() {
        return getStringAttribute("getRegion");
    }

    public String getSdkAppId() {
        return getStringAttribute("getSdkAppId");
    }

    public String getSdkVersion() {
        return getStringAttribute("getSdkVersion");
    }

    public String getStoreIdc() {
        return getStringAttribute("getStoreIdc");
    }

    public String getStoreIdcRuleJSON() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return null;
            }
            return (String) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("getStoreIdcRuleJSON").get(), String.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String getSysRegion() {
        return getStringAttribute("getSysRegion");
    }

    public String getTNCRequestFlags() {
        return getStringAttribute("getTNCRequestFlags");
    }

    public Map<String, String> getTNCRequestHeader() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return null;
            }
            return (Map) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("getTNCRequestHeader").get(), Map.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public Map<String, String> getTNCRequestQuery() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return null;
            }
            return (Map) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("getTNCRequestQuery").get(), Map.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String getUpdateVersionCode() {
        return getStringAttribute("getUpdateVersionCode");
    }

    public String getUserId() {
        return getStringAttribute("getUserId");
    }

    public String getVersionCode() {
        return getStringAttribute("getVersionCode");
    }

    public String getVersionName() {
        return getStringAttribute("getVersionName");
    }

    public void handleApiResult(boolean z, String str, String str2, String str3, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, boolean z2, long j11, long j12, String str4, String str5, String str6, int i, int i2, String str7) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "handleApiResult ");
        }
        try {
            if (this.mCronetAppProviderAdapter == null) {
                return;
            }
            Reflect.on(this.mCronetAppProviderAdapter).call("handleApiResult", new Class[]{Boolean.TYPE, String.class, String.class, String.class, Long.TYPE, Long.TYPE, Long.TYPE, Long.TYPE, Long.TYPE, Long.TYPE, Long.TYPE, Long.TYPE, Long.TYPE, Long.TYPE, Boolean.TYPE, Long.TYPE, Long.TYPE, Long.TYPE, String.class, String.class, Exception.class}, Boolean.valueOf(z), str, str2, str3, Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(j5), Long.valueOf(j6), Long.valueOf(j7), Long.valueOf(j8), Long.valueOf(j9), Long.valueOf(j10), Boolean.valueOf(z2), Long.valueOf(j11), Long.valueOf(j12), str4, str5, str6, z ? null : d.a(d.a(i, i2, str7)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean isBOEProxyEnabled() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return false;
            }
            return ((Boolean) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("isBOEProxyEnabled").get(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public boolean isEnableBrotli() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return false;
            }
            return ((Boolean) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("isEnableBrotli").get(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public boolean isEnableHttp2() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return false;
            }
            return ((Boolean) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("isEnableHttp2").get(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public boolean isEnableQuic() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return false;
            }
            return ((Boolean) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("isEnableQuic").get(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public boolean needCustomLoadLibrary() {
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return false;
            }
            return ((Boolean) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("needCustomLoadLibrary").get(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public Map<String, String> onCallToAddSecurityFactor(String str, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onCallToAddSecurityFactor info url = " + str);
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return null;
            }
            return (Map) ZeusTransformUtils.preCheckCast(Reflect.on(obj).call("onCallToAddSecurityFactor", new Class[]{String.class, Map.class}, str, map2).get(), Map.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void onClientIPChanged(String str) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onClientIPChanged ");
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onClientIPChanged", new Class[]{String.class}, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onColdStartFinish() {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onColdStartFinish ");
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onColdStartFinish");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onCronetBootSucceed() {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onCronetBootSucceed ");
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onCronetBootSucceed");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onEffectiveConnectionTypeChanged(int i) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onEffectiveConnectionTypeChanged type = " + i);
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onEffectiveConnectionTypeChanged", new Class[]{Integer.TYPE}, Integer.valueOf(i));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onMappingRequestStatus(String str, int i) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onMappingRequestStatus key = " + str + " status = " + i);
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onMappingRequestStatus", new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onMultiNetworkStateChanged(int i, int i2) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onMultiNetworkStateChanged, prev state = " + i + ", curr state = " + i2);
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onMultiNetworkStateChanged", new Class[]{Integer.TYPE, Integer.TYPE}, Integer.valueOf(i), Integer.valueOf(i2)).get();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onPacketLossComputed(int i, double d2, double d3, double d4, double d5) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onPacketLossComputed protocol = " + i + ", upstreamLossRate = " + d2 + ", upstreamLossRateVariance = " + d3 + ", downstreamLossRate = " + d4 + ", downstreamLossRateVariance = " + d5);
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onPacketLossComputed", new Class[]{Integer.TYPE, Double.TYPE, Double.TYPE, Double.TYPE, Double.TYPE}, Integer.valueOf(i), Double.valueOf(d2), Double.valueOf(d3), Double.valueOf(d4), Double.valueOf(d5));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onRTTOrThroughputEstimatesComputed(int i, int i2, int i3) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onRTTOrThroughputEstimatesComputed httpRtt = " + i + ", transportRttMs = " + i2 + ",downstreamThroughputKbps = " + i3);
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onRTTOrThroughputEstimatesComputed", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onServerConfigUpdated(String str, String str2) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onServerConfigUpdated json = " + str);
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onServerConfigEtagChanged", new Class[]{String.class}, str2);
            Reflect.on(this.mCronetAppProviderAdapter).call("onServerConfigUpdated", new Class[]{String.class}, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onStoreIdcChanged(String str, String str2, String str3) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onStoreIdcChanged ");
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onStoreIdcChanged", new Class[]{String.class, String.class, String.class}, str, str2, str3);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onTNCUpdateFailed(String[] strArr, String str) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onTNCUpdateFailed ");
        }
        try {
            if (this.mCronetAppProviderAdapter != null && strArr != null && strArr.length > 0) {
                ArrayList arrayList = new ArrayList();
                for (String str2 : strArr) {
                    arrayList.add(str2);
                }
                Reflect.on(this.mCronetAppProviderAdapter).call("onTNCUpdateFailed", new Class[]{ArrayList.class, String.class}, arrayList, str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onTTDnsResolveResult(String str, String str2, int i, int i2, int i3, List<String> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onTTDnsResolveResult info uuid = " + str + " host: " + str2);
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onTTDnsResolveResult", new Class[]{String.class, String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE, List.class}, str, str2, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), list2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void onTTNetDetectInfoChanged(String str) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "onTTNetDetectInfoChanged info str = " + str);
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("onTTNetDetectInfoChanged", new Class[]{String.class}, str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void sendAppMonitorEvent(String str, String str2) {
        if (CronetDependManager.inst().loggerDebug()) {
            CronetDependManager.inst().loggerD("CronetAppProviderManager", "Send monitor json = " + str + ", log type =" + str2);
        }
        try {
            Object obj = this.mCronetAppProviderAdapter;
            if (obj == null) {
                return;
            }
            Reflect.on(obj).call("sendAppMonitorEvent", new Class[]{String.class, String.class}, str, str2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setAdapter(Object obj) {
        List a;
        if (obj != null) {
            try {
                Class<?> cls = obj.getClass();
                if (cls != null && (a = d.a(cls)) != null && !a.isEmpty()) {
                    Iterator it = a.iterator();
                    while (it.hasNext()) {
                        if (ADAPTER_CLASS_NAME.equals(((Class) ZeusTransformUtils.preCheckCast(it.next(), Class.class, "com.byted.broadcast.lite")).getName())) {
                            if (CronetDependManager.inst().loggerDebug()) {
                                CronetDependManager.inst().loggerD("CronetAppProviderManager", "inject CronetAppProviderManager success");
                            }
                            this.mCronetAppProviderAdapter = obj;
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
