package com.android.ttcjpaysdk.base.h5.utils;

import com.android.ttcjpaysdk.base.CJPayCallBackCenter;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ReportUtils {
    public static void uploadLogJSBRegister(String str, String str2, String str3, String str4) {
        JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams(str3, str4);
        try {
            commonLogParams.put("url", str);
            commonLogParams.put("is_register", str2);
            CJPayCallBackCenter.getInstance().onEvent("wallet_rd_jsb_register", commonLogParams);
        } catch (Exception unused) {
        }
    }

    public static void uploadLog(String str, Map<String, String> map, String str2, String str3) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        try {
            JSONObject commonLogParams = CJPayParamsUtils.getCommonLogParams(str2, str3);
            commonLogParams.put("method", str);
            if (map2 != null) {
                commonLogParams.put("params", map2.toString());
            }
            CJPayCallBackCenter.getInstance().onEvent("wallet_rd_jsb_call", commonLogParams);
        } catch (Exception unused) {
        }
    }

    public static void uploadMonitor(String str, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        if (map2 != null) {
            try {
                Iterator it = map2.keySet().iterator();
                while (it.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    jSONObject.put(str2, map2.get(str2));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            CJPayCallBackCenter.getInstance().onMonitor(str, jSONObject);
        }
    }
}
