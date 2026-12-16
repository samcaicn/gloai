package com.bytedance.bdinstall.f;

import android.content.Context;
import com.bytedance.bdinstall.ai;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DeviceCategoryLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l extends d {
    private final ai e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, ai aiVar) {
        super(true, true);
        this.e = aiVar;
    }

    @Override // com.bytedance.bdinstall.f.d
    public boolean a(JSONObject jSONObject) throws JSONException, SecurityException {
        try {
            jSONObject.put("device_category", this.e.Z());
            return true;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
