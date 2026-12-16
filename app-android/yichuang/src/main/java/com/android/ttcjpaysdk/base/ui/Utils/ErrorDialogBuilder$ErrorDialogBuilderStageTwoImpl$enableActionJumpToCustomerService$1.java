package com.android.ttcjpaysdk.base.ui.Utils;

import android.content.Context;
import android.view.View;
import com.android.ttcjpaysdk.base.ui.Utils.ErrorDialogBuilder;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ErrorDialogBuilder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl$enableActionJumpToCustomerService$1 extends m implements Function1<View, ab> {
    final /* synthetic */ ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ErrorDialogBuilder$ErrorDialogBuilderStageTwoImpl$enableActionJumpToCustomerService$1(ErrorDialogBuilder.ErrorDialogBuilderStageTwoImpl errorDialogBuilderStageTwoImpl) {
        super(1);
        this.this$0 = errorDialogBuilderStageTwoImpl;
    }

    public /* synthetic */ Object invoke(Object obj) {
        invoke((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
        return ab.a;
    }

    public final void invoke(View view) {
        l.d(view, "it");
        ErrorDialogUtil.goCustomerService((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.getActivity(this.this$0, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.this$0.getHostInfo());
    }
}
