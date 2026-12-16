package com.ss.optimizer.live.sdk.dns;

import android.text.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DnsUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    public static String a(String str, e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(str) || eVar2 == null) {
            return null;
        }
        String a = eVar2.a(str);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return a;
    }
}
