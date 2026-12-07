package com.yunke.lib_call.ble;
public final class b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    byte B$0;
    int I$0;
    int I$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.ble.BtDataModeDialog this$0;

    public b(com.yunke.lib_call.ble.BtDataModeDialog p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.lib_call.ble.BtDataModeDialog.c(this.this$0, 0, this);
    }
}
