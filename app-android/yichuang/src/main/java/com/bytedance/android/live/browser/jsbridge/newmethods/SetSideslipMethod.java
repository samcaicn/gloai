package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.container.ILiveHybridActivityContainer;
import com.bytedance.android.live.container.ILiveHybridContainer;
import com.bytedance.android.live.container.ILiveHybridFragmentContainer;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: SetSideslipMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0096\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/SetSideslipMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lorg/json/JSONObject;", "", "container", "Lcom/bytedance/android/live/container/ILiveHybridContainer;", "(Lcom/bytedance/android/live/container/ILiveHybridContainer;)V", "getContainer", "()Lcom/bytedance/android/live/container/ILiveHybridContainer;", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.bi, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SetSideslipMethod extends com.bytedance.ies.web.jsbridge2.f<JSONObject, Object> {

    /* renamed from: a, reason: collision with root package name */
    private final ILiveHybridContainer f2937a;

    public SetSideslipMethod(ILiveHybridContainer iLiveHybridContainer) {
        this.f2937a = (ILiveHybridContainer) ZeusTransformUtils.wrapperContextForParams(iLiveHybridContainer, ILiveHybridContainer.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        String optString;
        kotlin.jvm.internal.l.d(jSONObject, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        ILiveHybridContainer iLiveHybridContainer = this.f2937a;
        if (ZeusTransformUtils.instanceOf(iLiveHybridContainer, ILiveHybridFragmentContainer.class)) {
            String optString2 = jSONObject.optString("forbid_right_back", "");
            if (optString2 == null) {
                return null;
            }
            int hashCode = optString2.hashCode();
            if (hashCode == 48) {
                if (!optString2.equals("0")) {
                    return null;
                }
                ((ILiveHybridFragmentContainer) ZeusTransformUtils.preCheckCast(this.f2937a, ILiveHybridFragmentContainer.class, "com.byted.broadcast.lite")).a(true);
                return null;
            }
            if (hashCode != 49 || !optString2.equals("1")) {
                return null;
            }
            ((ILiveHybridFragmentContainer) ZeusTransformUtils.preCheckCast(this.f2937a, ILiveHybridFragmentContainer.class, "com.byted.broadcast.lite")).a(false);
            return null;
        }
        if (!ZeusTransformUtils.instanceOf(iLiveHybridContainer, ILiveHybridActivityContainer.class) || (optString = jSONObject.optString("forbid_right_back", "")) == null) {
            return null;
        }
        int hashCode2 = optString.hashCode();
        if (hashCode2 == 48) {
            if (!optString.equals("0")) {
                return null;
            }
            ((ILiveHybridActivityContainer) ZeusTransformUtils.preCheckCast(this.f2937a, ILiveHybridActivityContainer.class, "com.byted.broadcast.lite")).a(true);
            return null;
        }
        if (hashCode2 != 49 || !optString.equals("1")) {
            return null;
        }
        ((ILiveHybridActivityContainer) ZeusTransformUtils.preCheckCast(this.f2937a, ILiveHybridActivityContainer.class, "com.byted.broadcast.lite")).a(false);
        return null;
    }
}
