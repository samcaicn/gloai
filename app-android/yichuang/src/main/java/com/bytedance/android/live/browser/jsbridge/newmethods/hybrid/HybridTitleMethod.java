package com.bytedance.android.live.browser.jsbridge.newmethods.hybrid;

import com.bytedance.android.live.container.ILiveHybridContainer;
import com.bytedance.ies.web.jsbridge2.e;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: HybridTitleMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0094\u0002J\b\u0010\r\u001a\u00020\tH\u0014R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/hybrid/HybridTitleMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lorg/json/JSONObject;", "", "container", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "(Lcom/bytedance/android/live/container/ILiveHybridContainer;)V", "mContainer", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridTitleMethod extends e<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final ILiveHybridContainer f2873a;

    public void onTerminate() {
    }

    public HybridTitleMethod(ILiveHybridContainer iLiveHybridContainer) {
        this.f2873a = (ILiveHybridContainer) ZeusTransformUtils.wrapperContextForParams(iLiveHybridContainer, ILiveHybridContainer.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void invoke(Object obj, g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, g gVar) {
        l.d(jSONObject, "params");
        l.d(gVar, "context");
        String optString = jSONObject.optString("title");
        ILiveHybridContainer iLiveHybridContainer = this.f2873a;
        if (iLiveHybridContainer != null) {
            l.b(optString, "title");
            iLiveHybridContainer.c(optString);
        }
        finishWithResult(null);
    }
}
