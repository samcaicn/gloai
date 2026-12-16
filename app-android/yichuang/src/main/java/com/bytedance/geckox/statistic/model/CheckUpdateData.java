package com.bytedance.geckox.statistic.model;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CheckUpdateData {
    public String apiVersion;
    public int errCode;
    public String errorMsg;
    public int httpStatus;
    public String logId;
    public int syncTaskId;
    public int reqType = 1;
    public int isIntercept = 0;

    public static String getLogId(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 != null && !map2.isEmpty()) {
            String str = (String) ZeusTransformUtils.preCheckCast(map2.get("x-tt-logid"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            String str2 = (String) ZeusTransformUtils.preCheckCast(map2.get("X-Tt-Logid"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            String str3 = (String) ZeusTransformUtils.preCheckCast(map2.get("X-TT-LOGID"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str3)) {
                return str3;
            }
        }
        return "";
    }
}
