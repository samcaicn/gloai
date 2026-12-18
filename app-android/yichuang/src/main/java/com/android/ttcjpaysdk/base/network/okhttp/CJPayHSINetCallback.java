package com.android.ttcjpaysdk.base.network.okhttp;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ac;
import glide.e_;
import glide.f_;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class CJPayHSINetCallback implements f {
    public static final int NET_ERROR_CODE = -99;
    public static final String NET_ERROR_MESSAGE = "Network error, please try again";

    public abstract void handleFailure(CJPayHSINetRequest cJPayHSINetRequest);

    public abstract void handleResponse(String str, CJPayHSINetRequest cJPayHSINetRequest, ac acVar);

    public void onResponse(e eVar, ac acVar) throws IOException {
        handleResponse(acVar.h().f(), getRequest(acVar.a()), acVar);
    }

    public void onFailure(e eVar, IOException iOException) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        iOException.printStackTrace();
        handleFailure(getRequest(eVar2.a()));
    }

    public CJPayHSINetRequest getRequest(aa aaVar) {
        if (aaVar != null) {
            Object e = aaVar.e();
            if (ZeusTransformUtils.instanceOf(e, CJPayHSINetRequest.class)) {
                return (CJPayHSINetRequest) ZeusTransformUtils.preCheckCast(e, CJPayHSINetRequest.class, "com.byted.broadcast.lite");
            }
        }
        return null;
    }

    public JSONObject getErrorObj() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", -99);
            jSONObject.put("error_msg", NET_ERROR_MESSAGE);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
