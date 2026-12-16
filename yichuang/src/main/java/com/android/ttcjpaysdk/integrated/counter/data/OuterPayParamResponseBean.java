package com.android.ttcjpaysdk.integrated.counter.data;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.json.CJPayObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: OuterPayParamResponseBean.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bR\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/data/OuterPayParamResponseBean;", "Lcom/android/ttcjpaysdk/base/json/CJPayObject;", "()V", "code", "", NotificationCompat.CATEGORY_MESSAGE, "params", "getRequestParams", "", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OuterPayParamResponseBean implements CJPayObject {
    public String code = "";
    public String params = "";
    public String msg = "";

    public final Map<String, String> getRequestParams() {
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.params, CharSequence.class, "com.byted.broadcast.lite"))) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.params);
        Iterator<String> keys = jSONObject.keys();
        Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            l.b(str, "key");
            String optString = jSONObject.optString(str);
            l.b(optString, "optString(key)");
            map.put(str, optString);
        }
        return map;
    }
}
