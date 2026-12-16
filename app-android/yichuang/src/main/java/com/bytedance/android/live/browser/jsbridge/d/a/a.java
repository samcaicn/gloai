package com.bytedance.android.live.browser.jsbridge.d.a;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import com.bytedance.ies.web.a.h;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: CustomOpenLiveMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends com.bytedance.android.live.browser.jsbridge.d.b {

    /* renamed from: b, reason: collision with root package name */
    private DialogFragment f2562b;

    public a(WeakReference<Context> weakReference, DialogFragment dialogFragment) {
        super(weakReference);
        this.f2562b = dialogFragment;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.d.b
    public void call(h hVar, JSONObject jSONObject) throws Exception {
        super.call(hVar, jSONObject);
        if (TextUtils.equals(hVar.d.optString("type"), "gift_panel")) {
            this.f2562b.dismissAllowingStateLoss();
        }
    }
}
