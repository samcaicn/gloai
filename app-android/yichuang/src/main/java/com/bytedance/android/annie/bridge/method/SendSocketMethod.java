package com.bytedance.android.annie.bridge.method;

import android.util.Base64;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.AbsSendSocketDataMethod;
import com.bytedance.android.annie.bridge.method.abs.SendSocketDataParamModel;
import com.bytedance.android.annie.bridge.method.abs.SendSocketDataResultModel;
import com.bytedance.android.annie.websocket.SocketManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.o;

/* compiled from: SendSocketMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0094\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/SendSocketMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/AbsSendSocketDataMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/SendSocketDataParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/SendSocketDataResultModel;", "container", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "(Lcom/bytedance/android/annie/api/card/IHybridComponent;)V", "getContainer", "()Lcom/bytedance/android/annie/api/card/IHybridComponent;", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.z, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SendSocketMethod extends AbsSendSocketDataMethod<SendSocketDataParamModel, SendSocketDataResultModel> {

    /* renamed from: a, reason: collision with root package name */
    private final IHybridComponent f1246a;

    public SendSocketMethod(IHybridComponent iHybridComponent) {
        this.f1246a = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((SendSocketDataParamModel) ZeusTransformUtils.preCheckCast(obj, SendSocketDataParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(SendSocketDataParamModel sendSocketDataParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        String f1023b;
        Object obj;
        String f1023b2;
        kotlin.jvm.internal.l.d(sendSocketDataParamModel, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        IHybridComponent iHybridComponent = this.f1246a;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(iHybridComponent != null ? iHybridComponent.c() : null, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || kotlin.e.n.a(charSequence))) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(sendSocketDataParamModel.getF1022a(), CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence2 == null || kotlin.e.n.a(charSequence2))) {
                String str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
                byte[] bArr = (byte[]) null;
                String f1024c = sendSocketDataParamModel.getF1024c();
                if (f1024c != null) {
                    int hashCode = f1024c.hashCode();
                    if (hashCode != -1396204209) {
                        if (hashCode == -891985903 && f1024c.equals("string") && (f1023b2 = sendSocketDataParamModel.getF1023b()) != null) {
                            str = f1023b2;
                        }
                    } else if (f1024c.equals("base64") && (f1023b = sendSocketDataParamModel.getF1023b()) != null) {
                        try {
                            o.a aVar = kotlin.o.a;
                            obj = kotlin.o.f(Base64.decode(f1023b, 0));
                        } catch (Throwable th) {
                            o.a aVar2 = kotlin.o.a;
                            obj = kotlin.o.f(kotlin.p.a(th));
                        }
                        bArr = (byte[]) (kotlin.o.b(obj) ? null : obj);
                    }
                }
                if (str != null && (!kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")))) {
                    SocketManager a2 = SocketManager.f1610a.a();
                    IHybridComponent iHybridComponent2 = this.f1246a;
                    if (iHybridComponent2 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    String c2 = iHybridComponent2.c();
                    String f1022a = sendSocketDataParamModel.getF1022a();
                    if (f1022a == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    if (str == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    if (a2.a(c2, f1022a, str) != null) {
                        finishWithFailure();
                        return;
                    }
                } else if (bArr != null) {
                    if (!(bArr.length == 0)) {
                        SocketManager a3 = SocketManager.f1610a.a();
                        IHybridComponent iHybridComponent3 = this.f1246a;
                        if (iHybridComponent3 == null) {
                            kotlin.jvm.internal.l.a();
                        }
                        String c3 = iHybridComponent3.c();
                        String f1022a2 = sendSocketDataParamModel.getF1022a();
                        if (f1022a2 == null) {
                            kotlin.jvm.internal.l.a();
                        }
                        if (bArr == null) {
                            kotlin.jvm.internal.l.a();
                        }
                        if (a3.a(c3, f1022a2, bArr) != null) {
                            finishWithFailure();
                            return;
                        }
                    }
                }
                SendSocketDataResultModel sendSocketDataResultModel = new SendSocketDataResultModel();
                sendSocketDataResultModel.a(SendSocketDataResultModel.a.Success);
                finishWithResult(sendSocketDataResultModel);
                return;
            }
        }
        finishWithFailure();
    }
}
