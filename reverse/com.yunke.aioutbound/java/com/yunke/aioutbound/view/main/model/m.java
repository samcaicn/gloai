package com.yunke.aioutbound.view.main.model;
public final class m extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.view.main.model.ModelSettingViewModel this$0;

    public m(com.yunke.aioutbound.view.main.model.ModelSettingViewModel p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        kotlin.Result v1_2 = this.this$0.l(this);
        if (v1_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Result.box-impl(v1_2);
        } else {
            return v1_2;
        }
    }
}
