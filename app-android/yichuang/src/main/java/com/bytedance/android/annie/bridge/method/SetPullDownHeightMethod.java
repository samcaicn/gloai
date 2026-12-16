package com.bytedance.android.annie.bridge.method;

import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.c.dialog.BaseDialogFragment;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: SetPullDownHeightMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0096\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/SetPullDownHeightMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lorg/json/JSONObject;", "", "mDialogFragment", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "(Lcom/bytedance/android/annie/api/container/HybridDialog;)V", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.ac, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SetPullDownHeightMethod extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final HybridDialog f1112a;

    public SetPullDownHeightMethod(HybridDialog hybridDialog) {
        kotlin.jvm.internal.l.d(hybridDialog, "mDialogFragment");
        this.f1112a = hybridDialog;
    }

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        JSONObject optJSONObject = jSONObject.optJSONObject("args");
        int optInt = optJSONObject != null ? optJSONObject.optInt("pull_down_height", 0) : 0;
        HybridDialog hybridDialog = this.f1112a;
        if (!ZeusTransformUtils.instanceOf(hybridDialog, BaseDialogFragment.class)) {
            hybridDialog = null;
        }
        BaseDialogFragment baseDialogFragment = (BaseDialogFragment) ZeusTransformUtils.preCheckCast(hybridDialog, BaseDialogFragment.class, "com.byted.broadcast.lite");
        if (baseDialogFragment != null) {
            baseDialogFragment.d(optInt);
        }
        return null;
    }
}
