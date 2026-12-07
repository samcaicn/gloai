package com.yunke.helper.accessibility;
final class QiweiMsgControl$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.accessibility.QiweiMsgControl b;
    int c;

    QiweiMsgControl$b(com.yunke.helper.accessibility.QiweiMsgControl p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.accessibility.QiweiMsgControl.s(this.b, 0, this);
    }
}
