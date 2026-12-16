package com.bytedance.android.livesdk.gift.fastgift;

import com.bytedance.android.livesdk.u.l;
import com.bytedance.android.livesdk.utils.r;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* compiled from: ECOMLoggerUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static void a(com.bytedance.ies.sdk.widgets.a aVar, String str, HashMap<String, String> hashMap) {
        a(aVar, "live_ad", str, hashMap);
    }

    public static void a(com.bytedance.ies.sdk.widgets.a aVar, String str, String str2, HashMap<String, String> hashMap) {
        if (r.d(aVar)) {
            JSONObject jSONObject = new JSONObject();
            if (hashMap != null && !hashMap.isEmpty()) {
                try {
                    Iterator<String> it = hashMap.keySet().iterator();
                    while (it.hasNext()) {
                        String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                        jSONObject.put(str3, hashMap.get(str3));
                    }
                } catch (Exception unused) {
                }
            }
            ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).logEvent(true, str, str2, l.a.a().a(jSONObject).a(r.f(aVar)).b());
        }
    }
}
