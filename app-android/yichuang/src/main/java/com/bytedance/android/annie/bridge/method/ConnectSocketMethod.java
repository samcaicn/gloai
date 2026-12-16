package com.bytedance.android.annie.bridge.method;

import android.content.Context;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.AbsConnectSocketMethod;
import com.bytedance.android.annie.bridge.method.abs.ConnectSocketParamModel;
import com.bytedance.android.annie.bridge.method.abs.ConnectSocketResultModel;
import com.bytedance.android.annie.websocket.SocketManager;
import com.bytedance.android.annie.websocket.SocketRequest;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: ConnectSocketMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0094\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/ConnectSocketMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/AbsConnectSocketMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/ConnectSocketParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/ConnectSocketResultModel;", "container", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "(Lcom/bytedance/android/annie/api/card/IHybridComponent;)V", "getContainer", "()Lcom/bytedance/android/annie/api/card/IHybridComponent;", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ConnectSocketMethod extends AbsConnectSocketMethod<ConnectSocketParamModel, ConnectSocketResultModel> {

    /* renamed from: a, reason: collision with root package name */
    private final IHybridComponent f1133a;

    public ConnectSocketMethod(IHybridComponent iHybridComponent) {
        this.f1133a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((ConnectSocketParamModel) ZeusTransformUtils.preCheckCast(obj, ConnectSocketParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(ConnectSocketParamModel connectSocketParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(connectSocketParamModel, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(connectSocketParamModel.getF1071a(), CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || kotlin.e.n.a(charSequence))) {
            IHybridComponent iHybridComponent = this.f1133a;
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(iHybridComponent != null ? iHybridComponent.c() : null, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence2 == null || kotlin.e.n.a(charSequence2))) {
                SocketManager a2 = SocketManager.f1610a.a();
                Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(context, "context.context");
                IHybridComponent iHybridComponent2 = this.f1133a;
                if (iHybridComponent2 == null) {
                    kotlin.jvm.internal.l.a();
                }
                String c2 = iHybridComponent2.c();
                String f1071a = connectSocketParamModel.getF1071a();
                if (f1071a == null) {
                    kotlin.jvm.internal.l.a();
                }
                String a3 = a2.a(context, c2, new SocketRequest.RequestTask(f1071a, connectSocketParamModel.getF1072b(), connectSocketParamModel.c()), (SocketRequest.a) ZeusTransformUtils.preCheckCast(new SocketCallback(gVar), SocketRequest.a.class, "com.byted.broadcast.lite"));
                if (a3 != null) {
                    ConnectSocketResultModel connectSocketResultModel = new ConnectSocketResultModel();
                    connectSocketResultModel.a(a3);
                    connectSocketResultModel.a(ConnectSocketResultModel.a.Success);
                    finishWithResult(connectSocketResultModel);
                    return;
                }
                ((ConnectSocketMethod) ZeusTransformUtils.preCheckCast(this, ConnectSocketMethod.class, "com.byted.broadcast.lite")).finishWithFailure();
                return;
            }
        }
        finishWithFailure();
    }
}
