package com.yunke.lib_call.manage;
public final class a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    boolean Z$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.manage.PBAudioManage this$0;

    public a(com.yunke.lib_call.manage.PBAudioManage p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p9)
    {
        this.result = p9;
        this.label = (this.label | -2147483648);
        return this.this$0.h(0, 0, 0, 0, 0, 0, this);
    }
}
