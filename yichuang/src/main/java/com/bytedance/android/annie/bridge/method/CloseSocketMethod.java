package com.bytedance.android.annie.bridge.method;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.AbsCloseSocketMethod;
import com.bytedance.android.annie.bridge.method.abs.CloseSocketParamModel;
import com.bytedance.android.annie.bridge.method.abs.CloseSocketResultModel;
import com.bytedance.android.annie.websocket.SocketManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: CloseSocketMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0094\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/CloseSocketMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/AbsCloseSocketMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/CloseSocketParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/CloseSocketResultModel;", "container", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "(Lcom/bytedance/android/annie/api/card/IHybridComponent;)V", "getContainer", "()Lcom/bytedance/android/annie/api/card/IHybridComponent;", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CloseSocketMethod extends AbsCloseSocketMethod<CloseSocketParamModel, CloseSocketResultModel> {

    /* renamed from: a, reason: collision with root package name */
    private final IHybridComponent f1132a;

    public CloseSocketMethod(IHybridComponent iHybridComponent) {
        this.f1132a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((CloseSocketParamModel) ZeusTransformUtils.preCheckCast(obj, CloseSocketParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(CloseSocketParamModel closeSocketParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(closeSocketParamModel, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        IHybridComponent iHybridComponent = this.f1132a;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(iHybridComponent != null ? iHybridComponent.c() : null, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || kotlin.e.n.a(charSequence))) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(closeSocketParamModel.getF1064a(), CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence2 == null || kotlin.e.n.a(charSequence2))) {
                SocketManager a2 = SocketManager.f1610a.a();
                IHybridComponent iHybridComponent2 = this.f1132a;
                if (iHybridComponent2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                String c2 = iHybridComponent2.c();
                String f1064a = closeSocketParamModel.getF1064a();
                if (f1064a == null) {
                    kotlin.jvm.internal.l.a();
                }
                if (a2.a(c2, f1064a) != null) {
                    finishWithFailure();
                    return;
                }
                CloseSocketResultModel closeSocketResultModel = new CloseSocketResultModel();
                closeSocketResultModel.a(CloseSocketResultModel.a.Success);
                finishWithResult(closeSocketResultModel);
                return;
            }
        }
        finishWithFailure();
    }
}
