package com.bytedance.android.livesdk;

import android.os.Build;
import android.util.Log;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.JvmStatic;
import kotlin.t;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveSDKSlardarLogHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J \u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/LiveSDKSlardarLogHelper;", "", "()V", "logSlardarPVUV", "", "mapToJSONObject", "Lorg/json/JSONObject;", "map", "", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveSDKSlardarLogHelper {
    public static final LiveSDKSlardarLogHelper a = new LiveSDKSlardarLogHelper();

    private LiveSDKSlardarLogHelper() {
    }

    @JvmStatic
    public static final void a() {
        Map<String, String> a2 = ak.a(new kotlin.n[]{t.a("sdk_aid", "1730"), t.a("sdk_version", "2.1.1.4"), t.a("app_version", String.valueOf(2114)), t.a("update_version_code", String.valueOf(21140000)), t.a("os_version", Build.VERSION.RELEASE)});
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog != null) {
            appLog.log("sdk_session_launch", a2);
        }
        if (com.bytedance.android.livesdk.utils.k.a()) {
            Log.i("LiveHostLog", "logV3: sdk_session_launch | content: " + String.valueOf(a.a(a2)));
        }
    }

    private final JSONObject a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null || map2.isEmpty()) {
            return new JSONObject();
        }
        Iterator it = map2.entrySet().iterator();
        JSONObject jSONObject = new JSONObject();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            try {
                jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), entry.getValue());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject;
    }
}
