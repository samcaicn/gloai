package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.container.ILiveHybridContainer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: GetContainerIdMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0094\u0002J\b\u0010\u000e\u001a\u00020\nH\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/GetContainerIdMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "", "container", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "(Lcom/bytedance/android/live/container/ILiveHybridContainer;)V", "getContainer", "()Lcom/bytedance/android/live/container/ILiveHybridContainer;", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.ac, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GetContainerIdMethod extends com.bytedance.ies.web.jsbridge2.e<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final ILiveHybridContainer f2876a;

    public void onTerminate() {
    }

    public GetContainerIdMethod(ILiveHybridContainer iLiveHybridContainer) {
        this.f2876a = (ILiveHybridContainer) ZeusTransformUtils.wrapperContextForParams(iLiveHybridContainer, ILiveHybridContainer.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) {
        String str;
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        JSONObject jSONObject2 = new JSONObject();
        ILiveHybridContainer iLiveHybridContainer = this.f2876a;
        if (iLiveHybridContainer == null || (str = iLiveHybridContainer.i()) == null) {
            str = "";
        }
        jSONObject2.put("containerID", str);
        finishWithResult(jSONObject2);
    }
}
