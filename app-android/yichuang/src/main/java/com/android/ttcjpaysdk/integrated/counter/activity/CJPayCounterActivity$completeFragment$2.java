package com.android.ttcjpaysdk.integrated.counter.activity;

import com.android.ttcjpaysdk.integrated.counter.fragment.CJPayCompleteFragment;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: CJPayCounterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/android/ttcjpaysdk/integrated/counter/fragment/CJPayCompleteFragment;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class CJPayCounterActivity$completeFragment$2 extends m implements Function0<CJPayCompleteFragment> {
    final /* synthetic */ CJPayCounterActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJPayCounterActivity$completeFragment$2(CJPayCounterActivity cJPayCounterActivity) {
        super(0);
        this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity, CJPayCounterActivity.class, "com.byted.broadcast.lite");
    }

    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final CJPayCompleteFragment m22invoke() {
        CJPayCompleteFragment.ActionListener actionListener;
        CJPayCompleteFragment cJPayCompleteFragment = new CJPayCompleteFragment();
        cJPayCompleteFragment.setShareData(CJPayCounterActivity.access$getShareData$p(this.this$0));
        actionListener = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).completeActionListener;
        cJPayCompleteFragment.setActionListener(actionListener);
        return cJPayCompleteFragment;
    }
}
