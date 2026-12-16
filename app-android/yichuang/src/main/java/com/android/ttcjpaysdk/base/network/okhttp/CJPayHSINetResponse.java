package com.android.ttcjpaysdk.base.network.okhttp;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import f.ac;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class CJPayHSINetResponse extends CJPayHSINetCallback {
    public abstract void response(CJPayHSINetRequest cJPayHSINetRequest, JSONObject jSONObject);

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetCallback
    public void handleResponse(String str, CJPayHSINetRequest cJPayHSINetRequest, ac acVar) {
        CJPayHSINetRequest cJPayHSINetRequest2 = (CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest, CJPayHSINetRequest.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str)) {
            handleFailure(cJPayHSINetRequest2);
            return;
        }
        JSONObject jSONObject = null;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (jSONObject == null) {
            handleFailure(cJPayHSINetRequest2);
        } else {
            response(cJPayHSINetRequest2, jSONObject);
        }
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetCallback
    public void handleFailure(CJPayHSINetRequest cJPayHSINetRequest) {
        response((CJPayHSINetRequest) ZeusTransformUtils.wrapperContextForParams(cJPayHSINetRequest, CJPayHSINetRequest.class, "com.byted.broadcast.lite"), getErrorObj());
    }
}
