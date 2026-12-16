package com.bytedance.android.annie.bridge;

import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.ies.web.jsbridge2.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function2;

/* compiled from: IMethodInvokeCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JM\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062:\u0010\u0007\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00040\bH\u0096\u0001¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/annie/bridge/MethodInvokeCallbackService;", "Lcom/bytedance/android/annie/bridge/IMethodInvokeCallbackService;", "()V", "setupListener", "", "jsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "block", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "namespace", "methodName", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MethodInvokeCallbackService implements IMethodInvokeCallbackService {

    /* renamed from: a, reason: collision with root package name */
    public static final MethodInvokeCallbackService f1009a = new MethodInvokeCallbackService();

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ IMethodInvokeCallbackService f1010b = (IMethodInvokeCallbackService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IMethodInvokeCallbackService.class), IMethodInvokeCallbackService.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.annie.bridge.IMethodInvokeCallbackService
    public void a(y yVar, Function2<? super String, ? super String, ab> function2) {
        Function2<? super String, ? super String, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(yVar, "jsBridge2");
        kotlin.jvm.internal.l.d(function22, "block");
        this.f1010b.a(yVar, function22);
    }

    private MethodInvokeCallbackService() {
    }
}
