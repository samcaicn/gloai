package com.yunke.helper.ui.newMain.repository;
final class FunctionSettingRepository$refreshFunctionalFrequency$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.ui.newMain.repository.FunctionSettingRepository b;
    int c;

    FunctionSettingRepository$refreshFunctionalFrequency$1(com.yunke.helper.ui.newMain.repository.FunctionSettingRepository p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return this.b.p(this);
    }
}
