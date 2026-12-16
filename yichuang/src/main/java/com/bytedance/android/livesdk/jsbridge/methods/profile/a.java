package com.bytedance.android.livesdk.jsbridge.methods.profile;

import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.user.h;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AtUserMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends f<com.bytedance.android.livesdk.interactivity.a.a.a, Object> {
    public /* synthetic */ Object invoke(Object obj, g gVar) throws Exception {
        return a((com.bytedance.android.livesdk.interactivity.a.a.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.interactivity.a.a.a.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(com.bytedance.android.livesdk.interactivity.a.a.a aVar, g gVar) throws Exception {
        if (TTLiveSDKContext.getHostService().g().a(h.b)) {
            return null;
        }
        com.bytedance.android.livesdk.ak.a.a().a(aVar);
        return null;
    }
}
