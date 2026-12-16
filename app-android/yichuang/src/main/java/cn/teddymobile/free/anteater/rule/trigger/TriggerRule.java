package cn.teddymobile.free.anteater.rule.trigger;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface TriggerRule {
    boolean fitAction(String str, View view);

    void loadFromJSON(JSONObject jSONObject) throws JSONException;
}
