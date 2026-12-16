package com.oplus.wrapper.org.json;

import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class JSONObject {
    private final org.json.JSONObject mJSONObject;

    public JSONObject(org.json.JSONObject jsonObject) {
        this.mJSONObject = jsonObject;
    }

    public Set<String> keySet() {
        return this.mJSONObject.keySet();
    }
}
