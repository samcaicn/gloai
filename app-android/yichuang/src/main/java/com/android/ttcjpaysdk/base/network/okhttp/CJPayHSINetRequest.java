package com.android.ttcjpaysdk.base.network.okhttp;

import glide.aa;
import glide.e_;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface CJPayHSINetRequest {
    void execute(boolean z);

    void execute(boolean z, boolean z2);

    void executeGetRequest();

    e getCall();

    Map<String, String> getData();

    Map<String, String> getHeaderParams();

    JSONObject getJSONData();

    aa getJSONRequest();

    Map<String, String> getParams();

    aa getRequest();

    CJPayHSINetCallback getResponse();

    String getUrl();

    aa requestForGet();

    void setCall(e eVar);

    void setData(Map<String, String> map);

    void setGetParams(Map<String, String> map);

    void setHeaderParams(Map<String, String> map);

    void setJSONData(JSONObject jSONObject);

    void setResponse(CJPayHSINetCallback cJPayHSINetCallback);

    void setUrl(String str);
}
