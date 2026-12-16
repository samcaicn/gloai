package com.android.ttcjpaysdk.integrated.counter.activity;

import androidx.fragment.app.Fragment;
import com.android.ttcjpaysdk.base.service.ICJPayCombineService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: CJPayCounterActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class CJPayCounterActivity$combinePayFragment$2 extends m implements Function0<Fragment> {
    final /* synthetic */ CJPayCounterActivity this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJPayCounterActivity$combinePayFragment$2(CJPayCounterActivity cJPayCounterActivity) {
        super(0);
        this.this$0 = (CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(cJPayCounterActivity, CJPayCounterActivity.class, "com.byted.broadcast.lite");
    }

    /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Fragment m21invoke() {
        ICJPayCombineService iCJPayCombineService;
        ICJPayCombineService iCJPayCombineService2;
        Fragment fragment;
        iCJPayCombineService = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
        if (iCJPayCombineService != null) {
            iCJPayCombineService.setShareData(CJPayCounterActivity.access$getShareData$p(this.this$0));
        }
        iCJPayCombineService2 = ((CJPayCounterActivity) ZeusTransformUtils.wrapperContextForParams(this.this$0, CJPayCounterActivity.class, "com.byted.broadcast.lite")).combineService;
        return (iCJPayCombineService2 == null || (fragment = iCJPayCombineService2.getFragment()) == null) ? new Fragment() : fragment;
    }
}
