package com.bytedance.android.livesdkapi.util;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextScrollConfigUtils {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class TextSpeed {
        public long perMillis;
        public long perMillisNonHot;
        public long perSize;
        public long perSizeNonHot;
    }

    public static TextSpeed getTextSpeed(String str) {
        TextSpeed textSpeed = new TextSpeed();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                textSpeed.perSize = jSONObject.getLong("hot_count_android");
                textSpeed.perMillis = jSONObject.getLong("hot_duration_android");
                textSpeed.perSizeNonHot = jSONObject.getLong("normal_count_android");
                textSpeed.perMillisNonHot = jSONObject.getLong("normal_duration_android");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return textSpeed;
    }
}
