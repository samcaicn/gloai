package com.apmplus.sdk.event;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.framwork.core.apm.SDKMonitor;
import com.bytedance.framwork.core.apm.SDKMonitorUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SDKEventManager {

    /* renamed from: a, reason: collision with root package name */
    private static final SDKEventManager f923a = new SDKEventManager();

    public static SDKEventManager getInstance() {
        return f923a;
    }

    private SDKEventManager() {
    }

    public static void init(SDKEventInitConfig sDKEventInitConfig) {
        if (sDKEventInitConfig == null && TextUtils.isEmpty(sDKEventInitConfig.getAid())) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("aid", sDKEventInitConfig.getAid());
            jSONObject.put("host_aid", sDKEventInitConfig.getHostAid());
            jSONObject.put("channel", sDKEventInitConfig.getChannel());
            jSONObject.put("app_version", sDKEventInitConfig.getAppVersion());
            jSONObject.put("version_code", sDKEventInitConfig.getUpdateVersionCode());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SDKMonitorUtils.setConfigUrl(sDKEventInitConfig.getAid(), sDKEventInitConfig.getEventRequestUrls());
        SDKMonitorUtils.setDefaultReportUrl(sDKEventInitConfig.getAid(), sDKEventInitConfig.getEventUploadUrls());
        SDKMonitorUtils.initMonitor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(sDKEventInitConfig.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), sDKEventInitConfig.getAid(), sDKEventInitConfig.getToken(), jSONObject, sDKEventInitConfig.isDebug(), false, new SDKMonitor.IGetExtendParams() { // from class: com.apmplus.sdk.event.SDKEventManager.1
            public Map<String, String> getCommonParams() {
                return null;
            }

            public String getSessionId() {
                return null;
            }
        }, sDKEventInitConfig.getDynamicParams());
    }

    public static SDKMonitor getSDKMonitor(String str) {
        return SDKMonitorUtils.getInstance(str);
    }
}
