package com.android.ttcjpaysdk.base.service.bean;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class H5SchemeParamBuilder {
    private Context context;
    private JSONObject hostInfo;
    private boolean isFromBanner;
    private String url;
    private int callbackId = -1;
    private Map<String, String> extendParams = new HashMap();

    public Context getContext() {
        return this.context;
    }

    public H5SchemeParamBuilder setContext(Context context) {
        this.context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        return this;
    }

    public String getUrl() {
        return this.url;
    }

    public H5SchemeParamBuilder setUrl(String str) {
        this.url = str;
        return this;
    }

    public H5SchemeParamBuilder setCallbackId(int i) {
        this.callbackId = i;
        return this;
    }

    public int getCallbackId() {
        return this.callbackId;
    }

    public boolean isFromBanner() {
        return this.isFromBanner;
    }

    public H5SchemeParamBuilder setFromBanner(boolean z) {
        this.isFromBanner = z;
        return this;
    }

    public Map<String, String> getExtendParams() {
        return this.extendParams;
    }

    public H5SchemeParamBuilder setExtendParams(Map<String, String> map) {
        this.extendParams = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        return this;
    }

    public JSONObject getHostInfo() {
        return this.hostInfo;
    }

    public H5SchemeParamBuilder setHostInfo(JSONObject jSONObject) {
        this.hostInfo = jSONObject;
        return this;
    }
}
