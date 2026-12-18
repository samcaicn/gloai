package com.android.ttcjpaysdk.base.network.okhttp;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ab;
import glide.e_;
import glide.q_;
import glide.t_;
import glide.v_;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayHSHttpRequest implements CJPayHSINetRequest {
    private Map<String, String> data;
    private e mCall;
    private Map<String, String> mGetParams;
    private Map<String, String> mHeaderParams;
    private JSONObject mJsonData;
    private CJPayHSINetCallback response;
    private String url;

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public aa getRequest() {
        q.a aVar = new q.a();
        Map<String, String> map = this.data;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                aVar.a(str, (String) ZeusTransformUtils.preCheckCast(this.data.get(str), String.class, "com.byted.broadcast.lite"));
            }
        }
        aa.a a2 = new aa.a().a(this.url).a(aVar.a()).a(this);
        Map<String, String> map2 = this.mHeaderParams;
        if (map2 != null && map2.size() > 0) {
            Iterator<Map.Entry<String, String>> it2 = this.mHeaderParams.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a2.b((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
        return a2.c();
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public aa getJSONRequest() {
        v a2 = v.a("application/json; charset=utf-8");
        JSONObject jSONObject = this.mJsonData;
        aa.a a3 = new aa.a().a(this.url).a(ab.create(a2, jSONObject != null ? jSONObject.toString() : "")).a(this);
        Map<String, String> map = this.mHeaderParams;
        if (map != null && map.size() > 0) {
            Iterator<Map.Entry<String, String>> it = this.mHeaderParams.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a3.b((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
        return a3.c();
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public aa requestForGet() {
        t.a m = t.e(this.url).m();
        Map<String, String> map = this.mGetParams;
        if (map != null) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                m.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
        aa.a a2 = new aa.a().a(m.c());
        Map<String, String> map2 = this.mHeaderParams;
        if (map2 != null && map2.size() > 0) {
            Iterator<Map.Entry<String, String>> it2 = this.mHeaderParams.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                a2.b((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry2.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
        return a2.c();
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public void setGetParams(Map<String, String> map) {
        this.mGetParams = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public Map<String, String> getParams() {
        return this.mGetParams;
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public void setHeaderParams(Map<String, String> map) {
        this.mHeaderParams = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public Map<String, String> getHeaderParams() {
        return this.mHeaderParams;
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public Map<String, String> getData() {
        return this.data;
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public void setData(Map<String, String> map) {
        this.data = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public String getUrl() {
        return this.url;
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public void setUrl(String str) {
        this.url = str;
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public CJPayHSINetCallback getResponse() {
        return this.response;
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public void setResponse(CJPayHSINetCallback cJPayHSINetCallback) {
        this.response = cJPayHSINetCallback;
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public void execute(boolean z, boolean z2) {
        CJPayHSHttpProvider.getInstance().addRequest(this, z, z2);
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public void execute(boolean z) {
        execute(z, false);
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public void executeGetRequest() {
        CJPayHSHttpProvider.getInstance().addGetRequest(this);
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public JSONObject getJSONData() {
        return this.mJsonData;
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public void setJSONData(JSONObject jSONObject) {
        this.mJsonData = jSONObject;
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public void setCall(e eVar) {
        this.mCall = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
    }

    @Override // com.android.ttcjpaysdk.base.network.okhttp.CJPayHSINetRequest
    public e getCall() {
        return this.mCall;
    }
}
