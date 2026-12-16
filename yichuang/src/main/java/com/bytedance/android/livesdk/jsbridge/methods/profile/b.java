package com.bytedance.android.livesdk.jsbridge.methods.profile;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.ui.ScreenshotCountDownDialog;
import com.bytedance.android.livesdkapi.commerce.IHostCommerceServiceLive;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* compiled from: EcDirectedSplashMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends f<JSONObject, Object> {
    public /* synthetic */ Object invoke(Object obj, g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, final g gVar) throws Exception {
        com.bytedance.android.livesdk.ao.b.E.setValue(true);
        final Bundle bundle = new Bundle();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            bundle.putString(str, jSONObject.optString(str));
        }
        int optInt = jSONObject.optInt("count_time", 3);
        bundle.putLong("click_time", System.currentTimeMillis());
        ScreenshotCountDownDialog.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), optInt, new Function0() { // from class: com.bytedance.android.livesdk.jsbridge.methods.b.-$$Lambda$b$zXGukHUPv5IjHMf51Kjis58b4Cw
            public final Object invoke() {
                ab a;
                a = b.a(gVar, bundle);
                return a;
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ab a(g gVar, Bundle bundle) {
        ((IHostCommerceServiceLive) ZeusTransformUtils.preCheckCast(e.a(IHostCommerceServiceLive.class), IHostCommerceServiceLive.class, "com.byted.broadcast.lite")).showLiveFlashFragment((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bundle);
        return ab.a;
    }
}
