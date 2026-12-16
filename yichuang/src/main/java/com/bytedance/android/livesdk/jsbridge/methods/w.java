package com.bytedance.android.livesdk.jsbridge.methods;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: OpenBindPhoneMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class w implements com.bytedance.ies.web.a.d {
    private final WeakReference<Context> a;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(boolean z) {
    }

    public w(WeakReference<Context> weakReference) {
        this.a = weakReference;
    }

    public void call(com.bytedance.ies.web.a.h hVar, JSONObject jSONObject) throws Exception {
        if (ZeusTransformUtils.instanceOf(this.a.get(), Activity.class)) {
            ((IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).startBindPhoneDialogFragment((Activity) ZeusTransformUtils.preCheckCast(this.a.get(), Activity.class, "com.byted.broadcast.lite"), "", "", new OnBindPhoneListener() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$w$MVIvTIJLZvOwYWhgQTtss7Uyh_0
                @Override // com.bytedance.android.livehostapi.foundation.depend.OnBindPhoneListener
                public final void onBindPhone(boolean z) {
                    w.a(z);
                }
            });
            jSONObject.put("code", 1);
        } else {
            jSONObject.put("code", 0);
        }
    }
}
