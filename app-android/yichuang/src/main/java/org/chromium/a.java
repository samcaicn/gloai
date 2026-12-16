package org.chromium;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import com.ttnet.org.chromium.net.TTAppInfoProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.CookieHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends TTAppInfoProvider {
    private static a c;
    private TTAppInfoProvider.AppInfo a;
    private Context b;

    private a(Context context) {
        this.b = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    private String a(String str) {
        CookieHandler cookieHandler = CookieHandler.getDefault();
        if (!TextUtils.isEmpty(str) && cookieHandler != null) {
            try {
                Map<String, List<String>> map = cookieHandler.get(URIUtils.createUriWithOutQuery("https://" + str), null);
                if (map != null && map.size() > 0) {
                    Iterator<Map.Entry<String, List<String>>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                        if ("Cookie".equalsIgnoreCase((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")) && !((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite")).isEmpty()) {
                            StringBuilder sb = new StringBuilder();
                            int i = 0;
                            Iterator it2 = ((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite")).iterator();
                            while (it2.hasNext()) {
                                String str2 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite");
                                if (i > 0) {
                                    sb.append("; ");
                                }
                                sb.append(str2);
                                i++;
                            }
                            return sb.toString();
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static a a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a(context2);
                }
            }
        }
        return c;
    }

    @Override // com.ttnet.org.chromium.net.TTAppInfoProvider
    public TTAppInfoProvider.AppInfo getAppInfo() {
        TTAppInfoProvider.AppInfo appInfo;
        String str;
        try {
            synchronized (a.class) {
                if (this.a == null) {
                    this.a = new TTAppInfoProvider.AppInfo();
                }
            }
            this.a.setAppId(CronetAppProviderManager.inst().getAppId());
            this.a.setAppName(CronetAppProviderManager.inst().getAppName());
            this.a.setSdkAppID(CronetAppProviderManager.inst().getSdkAppId());
            this.a.setSdkVersion(CronetAppProviderManager.inst().getSdkVersion());
            this.a.setChannel(CronetAppProviderManager.inst().getChannel());
            this.a.setDeviceId(CronetAppProviderManager.inst().getDeviceId());
            if (d.c(this.b)) {
                appInfo = this.a;
                str = "1";
            } else {
                appInfo = this.a;
                str = "0";
            }
            appInfo.setIsMainProcess(str);
            this.a.setAbi(CronetAppProviderManager.inst().getAbi());
            this.a.setDevicePlatform(CronetAppProviderManager.inst().getDevicePlatform());
            this.a.setDeviceType(CronetAppProviderManager.inst().getDeviceType());
            this.a.setDeviceBrand(CronetAppProviderManager.inst().getDeviceBrand());
            this.a.setDeviceModel(CronetAppProviderManager.inst().getDeviceModel());
            this.a.setNetAccessType(CronetAppProviderManager.inst().getNetAccessType());
            this.a.setOSApi(CronetAppProviderManager.inst().getOSApi());
            this.a.setOSVersion(CronetAppProviderManager.inst().getOSVersion());
            this.a.setUserId(CronetAppProviderManager.inst().getUserId());
            this.a.setVersionCode(CronetAppProviderManager.inst().getVersionCode());
            this.a.setVersionName(CronetAppProviderManager.inst().getVersionName());
            this.a.setUpdateVersionCode(CronetAppProviderManager.inst().getUpdateVersionCode());
            this.a.setManifestVersionCode(CronetAppProviderManager.inst().getManifestVersionCode());
            this.a.setStoreIdc(CronetAppProviderManager.inst().getStoreIdc());
            this.a.setRegion(CronetAppProviderManager.inst().getRegion());
            this.a.setSysRegion(CronetAppProviderManager.inst().getSysRegion());
            this.a.setCarrierRegion(CronetAppProviderManager.inst().getCarrierRegion());
            this.a.setTNCRequestFlags(CronetAppProviderManager.inst().getTNCRequestFlags());
            this.a.setHttpDnsRequestFlags(CronetAppProviderManager.inst().getHttpDnsRequestFlags());
            Map<String, String> getDomainDependHostMap = CronetAppProviderManager.inst().getGetDomainDependHostMap();
            if (getDomainDependHostMap != null && !getDomainDependHostMap.isEmpty()) {
                this.a.setHostFirst((String) ZeusTransformUtils.preCheckCast(getDomainDependHostMap.get("first"), String.class, "com.byted.broadcast.lite"));
                this.a.setHostSecond((String) ZeusTransformUtils.preCheckCast(getDomainDependHostMap.get("second"), String.class, "com.byted.broadcast.lite"));
                this.a.setHostThird((String) ZeusTransformUtils.preCheckCast(getDomainDependHostMap.get("third"), String.class, "com.byted.broadcast.lite"));
                this.a.setDomainHttpDns((String) ZeusTransformUtils.preCheckCast(getDomainDependHostMap.get("httpdns"), String.class, "com.byted.broadcast.lite"));
                this.a.setDomainNetlog((String) ZeusTransformUtils.preCheckCast(getDomainDependHostMap.get("netlog"), String.class, "com.byted.broadcast.lite"));
                this.a.setDomainBoe((String) ZeusTransformUtils.preCheckCast(getDomainDependHostMap.get("boe"), String.class, "com.byted.broadcast.lite"));
            }
            Map<String, String> tNCRequestHeader = CronetAppProviderManager.inst().getTNCRequestHeader();
            String str2 = "";
            if (tNCRequestHeader != null && !tNCRequestHeader.isEmpty()) {
                Iterator<Map.Entry<String, String>> it = tNCRequestHeader.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    str2 = ((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")) + ":" + ((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")) + "\r\n" + str2;
                }
            }
            String a = a((String) ZeusTransformUtils.preCheckCast(getDomainDependHostMap.get("first"), String.class, "com.byted.broadcast.lite"));
            if (!TextUtils.isEmpty(a)) {
                str2 = "Cookie:" + a + "\r\n" + str2;
            }
            this.a.setTNCRequestHeader(str2);
            Map<String, String> tNCRequestQuery = CronetAppProviderManager.inst().getTNCRequestQuery();
            String str3 = "";
            if (tNCRequestQuery != null && !tNCRequestQuery.isEmpty()) {
                Iterator<Map.Entry<String, String>> it2 = tNCRequestQuery.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    str3 = ((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite")) + ":" + ((String) ZeusTransformUtils.preCheckCast(entry2.getValue(), String.class, "com.byted.broadcast.lite")) + "\r\n" + str3;
                }
            }
            this.a.setTNCRequestQuery(str3);
            if (CronetDependManager.inst().loggerDebug()) {
                String str4 = "AppInfo{, mUserId='" + this.a.getUserId() + "', mAppId='" + this.a.getAppId() + "', mOSApi='" + this.a.getOSApi() + "', mDeviceId='" + this.a.getDeviceId() + "', mNetAccessType='" + this.a.getNetAccessType() + "', mVersionCode='" + this.a.getVersionCode() + "', mDeviceType='" + this.a.getDeviceType() + "', mAppName='" + this.a.getAppName() + "', mSdkAppID='" + this.a.getSdkAppID() + "', mSdkVersion='" + this.a.getSdkVersion() + "', mChannel='" + this.a.getChannel() + "', mOSVersion='" + this.a.getOSVersion() + "', mAbi='" + this.a.getAbi() + "', mDevicePlatform='" + this.a.getDevicePlatform() + "', mDeviceBrand='" + this.a.getDeviceBrand() + "', mDeviceModel='" + this.a.getDeviceModel() + "', mVersionName='" + this.a.getVersionName() + "', mUpdateVersionCode='" + this.a.getUpdateVersionCode() + "', mManifestVersionCode='" + this.a.getManifestVersionCode() + "', mHostFirst='" + this.a.getHostFirst() + "', mHostSecond='" + this.a.getHostSecond() + "', mHostThird='" + this.a.getHostThird() + "', mDomainHttpDns='" + this.a.getDomainHttpDns() + "', mDomainNetlog='" + this.a.getDomainNetlog() + "', mDomainBoe='" + this.a.getDomainBoe() + "'}";
                CronetDependManager.inst().loggerD("CronetAppInfoProvider", "get appinfo = " + str4);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this.a;
    }
}
