package com.yunke.home.data;
final class StudioRepository$saveRoomScript$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.home.data.StudioRepository this$0;

    public StudioRepository$saveRoomScript$1(com.yunke.home.data.StudioRepository p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        kotlin.Result v1_2 = this.this$0.q(0, 0, 0, this);
        if (v1_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.Result.box-impl(v1_2);
        } else {
            return v1_2;
        }
    }
}
