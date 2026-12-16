package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.live.browser.container.HybridContainerManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: CloseMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class r extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private DialogFragment f3024a;

    /* renamed from: b, reason: collision with root package name */
    private Activity f3025b;

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public r(DialogFragment dialogFragment) {
        this.f3024a = dialogFragment;
    }

    public r(Activity activity) {
        this.f3025b = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        String optString = jSONObject.optString("containerID");
        if (!TextUtils.isEmpty(optString)) {
            if (!HybridContainerManager.f2404a.b(optString)) {
                terminate("containerID is invalid");
            }
            return null;
        }
        DialogFragment dialogFragment = this.f3024a;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        } else {
            Activity activity = this.f3025b;
            if (activity != null) {
                activity.finish();
            } else {
                terminate();
            }
        }
        return null;
    }
}
