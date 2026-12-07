package com.yunke.lib_call.ble;
public final class a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    long J$0;
    long J$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.lib_call.ble.BleDeviceActivity this$0;

    public a(com.yunke.lib_call.ble.BleDeviceActivity p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return com.yunke.lib_call.ble.BleDeviceActivity.access$waitSnapshotEnd(this.this$0, 0, this);
    }
}
