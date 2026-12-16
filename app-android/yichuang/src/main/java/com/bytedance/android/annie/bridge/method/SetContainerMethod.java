package com.bytedance.android.annie.bridge.method;

import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.method.abs.AbsSetContainerMethod;
import com.bytedance.android.annie.bridge.method.abs.SetContainerParamModel;
import com.bytedance.android.annie.bridge.method.abs.SetContainerResultModel;
import com.bytedance.android.annie.c.fragment.AnnieFragment;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: SetContainerMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0094\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/SetContainerMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/AbsSetContainerMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/SetContainerParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/SetContainerResultModel;", "fragment", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "(Lcom/bytedance/android/annie/api/container/HybridFragment;)V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.aa, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SetContainerMethod extends AbsSetContainerMethod<SetContainerParamModel, SetContainerResultModel> {

    /* renamed from: a, reason: collision with root package name */
    private final HybridFragment f1014a;

    public SetContainerMethod(HybridFragment hybridFragment) {
        kotlin.jvm.internal.l.d(hybridFragment, "fragment");
        this.f1014a = hybridFragment;
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((SetContainerParamModel) ZeusTransformUtils.preCheckCast(obj, SetContainerParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(SetContainerParamModel setContainerParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(setContainerParamModel, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        if (setContainerParamModel.getF1030a() != null) {
            HybridFragment hybridFragment = this.f1014a;
            if (!ZeusTransformUtils.instanceOf(hybridFragment, AnnieFragment.class)) {
                hybridFragment = null;
            }
            AnnieFragment annieFragment = (AnnieFragment) ZeusTransformUtils.preCheckCast(hybridFragment, AnnieFragment.class, "com.byted.broadcast.lite");
            if (annieFragment != null) {
                annieFragment.d(!kotlin.jvm.internal.l.a(r3.getF1031a(), true));
            }
        }
        SetContainerResultModel setContainerResultModel = new SetContainerResultModel();
        setContainerResultModel.a(SetContainerResultModel.a.Success);
        finishWithResult(setContainerResultModel);
    }
}
