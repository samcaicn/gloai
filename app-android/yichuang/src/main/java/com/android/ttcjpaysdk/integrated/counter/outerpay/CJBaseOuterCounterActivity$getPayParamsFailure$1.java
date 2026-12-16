package com.android.ttcjpaysdk.integrated.counter.outerpay;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: CJBaseOuterCounterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class CJBaseOuterCounterActivity$getPayParamsFailure$1 extends m implements Function0<ab> {
    final /* synthetic */ CJBaseOuterCounterActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJBaseOuterCounterActivity$getPayParamsFailure$1(CJBaseOuterCounterActivity cJBaseOuterCounterActivity) {
        super(0);
        this.this$0 = (CJBaseOuterCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJBaseOuterCounterActivity, CJBaseOuterCounterActivity.class, "com.byted.broadcast.lite");
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        m28invoke();
        return ab.a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m28invoke() {
        CJBaseOuterCounterActivity.notifyDYResult$default(this.this$0, null, 1, null);
    }
}
