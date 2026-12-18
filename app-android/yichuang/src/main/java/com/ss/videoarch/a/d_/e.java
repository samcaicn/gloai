package com.ss.videoarch.a.d_;

import com.ss.videoarch.a.d_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: NetworkManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class e {

    /* compiled from: NetworkManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    interface a {
        void a(com.ss.videoarch.a.a_.a aVar);

        void a(JSONObject jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(com.ss.videoarch.a.d dVar, String str, String str2, a aVar) {
        com.ss.videoarch.a.a_.a aVar2;
        com.ss.videoarch.a.d dVar2 = (com.ss.videoarch.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.videoarch.a.d_.class, "com.byted.broadcast.lite");
        a aVar3 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (str2 == null) {
            return;
        }
        d.a a2 = dVar2.a(str, str2);
        if (a2 == null) {
            aVar3.a(new com.ss.videoarch.a.a_.a(-100011, "result is null", null));
            return;
        }
        Exception exc = a2.f1290e;
        if (exc == null && a2.a != null) {
            aVar3.a(a2.a);
            return;
        }
        HashMap hashMap = new HashMap();
        if (a2.a != null) {
            hashMap.put("rawResp", a2.a);
        }
        if (ZeusTransformUtils.instanceOf(exc, IOException.class)) {
            hashMap.put("description", "network IO exception");
            aVar2 = new com.ss.videoarch.a.a_.a(-100008, exc.toString(), hashMap);
        } else if (ZeusTransformUtils.instanceOf(exc, JSONException.class)) {
            hashMap.put("description", "parse JSON failure");
            if (a2.b != null) {
                hashMap.put("rowBody", a2.b);
            }
            if (a2.c != null) {
                hashMap.put("responseHeader", a2.c);
            }
            aVar2 = new com.ss.videoarch.a.a_.a(-100000, exc.getMessage(), hashMap);
        } else {
            hashMap.put("description", "response not successful");
            aVar2 = new com.ss.videoarch.a.a_.a(-100004, exc.getMessage(), hashMap);
        }
        aVar3.a(aVar2);
    }
}
