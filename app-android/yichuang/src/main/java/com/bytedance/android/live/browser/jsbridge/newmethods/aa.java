package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: GetAuthTokenMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class aa extends com.bytedance.ies.web.jsbridge2.f<Object, JSONObject> {
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JSONObject invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        Map headerMap = ((IHostWebView) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostWebView.class), IHostWebView.class, "com.byted.broadcast.lite")).getHeaderMap("https://hotsoon.snssdk.com");
        if (headerMap == null) {
            return jSONObject;
        }
        Iterator it = headerMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            jSONObject2.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
        }
        jSONObject.put(CJOuterPayManager.KEY_TOKEN, jSONObject2);
        return jSONObject;
    }
}
