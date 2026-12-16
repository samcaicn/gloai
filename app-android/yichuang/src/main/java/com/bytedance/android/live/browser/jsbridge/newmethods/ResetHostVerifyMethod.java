package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Activity;
import android.content.Context;
import com.android.ttcjpaysdk.integrated.counter.data.UserInfo;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ResetHostVerifyMethod extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return invoke((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object invoke(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        ((IHostVerify) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostVerify.class), IHostVerify.class, "com.byted.broadcast.lite")).verifyForStartLive((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), 0, UserInfo.PWD_NOT_CHECK_PWD);
        return null;
    }
}
