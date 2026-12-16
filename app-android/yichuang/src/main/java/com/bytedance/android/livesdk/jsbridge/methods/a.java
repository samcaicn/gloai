package com.bytedance.android.livesdk.jsbridge.methods;

import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ApiParamMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends com.bytedance.ies.web.jsbridge2.f<Object, JSONObject> {
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JSONObject invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        JSONObject jSONObject = new JSONObject();
        Map<String, String> commonParams = ((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getCommonParams();
        Iterator<String> it = commonParams.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(commonParams.get(str), String.class, "com.byted.broadcast.lite");
            if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
                jSONObject.put(str, str2);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        Map<String, String> headerMap = ((IHostWebView) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostWebView.class), IHostWebView.class, "com.byted.broadcast.lite")).getHeaderMap("https://hotsoon.snssdk.com");
        if (headerMap != null) {
            Iterator<Map.Entry<String, String>> it2 = headerMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                jSONObject2.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
            }
        }
        jSONObject.put("tt_token", jSONObject2);
        return jSONObject;
    }
}
