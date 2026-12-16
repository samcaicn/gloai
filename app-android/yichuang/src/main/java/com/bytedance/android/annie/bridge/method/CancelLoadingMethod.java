package com.bytedance.android.annie.bridge.method;

import com.bytedance.android.annie.api.container.HybridFragment;
import kotlin.Metadata;

/* compiled from: CancelLoadingMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0019\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0094\u0002J\b\u0010\u000b\u001a\u00020\u0007H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/CancelLoadingMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Ljava/lang/Object;", "mListener", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "(Lcom/bytedance/android/annie/api/container/HybridFragment;)V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CancelLoadingMethod extends com.bytedance.ies.web.jsbridge2.e<Object, Object> {

    /* renamed from: a, reason: collision with root package name */
    private HybridFragment f1122a;

    public void onTerminate() {
    }

    public CancelLoadingMethod(HybridFragment hybridFragment) {
        kotlin.jvm.internal.l.d(hybridFragment, "mListener");
        this.f1122a = hybridFragment;
    }

    public void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(obj, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        this.f1122a.i();
    }
}
