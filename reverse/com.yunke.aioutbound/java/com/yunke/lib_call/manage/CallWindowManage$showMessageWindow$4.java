package com.yunke.lib_call.manage;
public final class CallWindowManage$showMessageWindow$4 implements com.yunke.lib_call.window.MessageWindow$OnMessageListener {
    public final synthetic kotlin.jvm.functions.Function0 a;
    public final synthetic kotlin.jvm.functions.Function0 b;

    public CallWindowManage$showMessageWindow$4(kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void onConfirm()
    {
        j70.t = 0;
        this.a.invoke();
        return;
    }

    public final void onReset()
    {
        j70.t = 0;
        this.b.invoke();
        return;
    }
}
