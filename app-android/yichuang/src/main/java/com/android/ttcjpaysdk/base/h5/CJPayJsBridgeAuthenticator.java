package com.android.ttcjpaysdk.base.h5;

import com.bytedance.sdk.bridge.f;
import com.bytedance.sdk.bridge.js.spec.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayJsBridgeAuthenticator implements b {
    public /* synthetic */ boolean auth(Object obj, f fVar) {
        return auth((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), fVar);
    }

    public boolean auth(String str, f fVar) {
        return CJPayJsDomainUtils.isWhiteUrl(str);
    }
}
