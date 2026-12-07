package com.yunke.lib_call.earphone;
public final class EarphoneConnectDialog$onShow$1 implements androidx.lifecycle.DefaultLifecycleObserver {
    public final synthetic com.yunke.lib_call.earphone.EarphoneConnectDialog a;

    public EarphoneConnectDialog$onShow$1(com.yunke.lib_call.earphone.EarphoneConnectDialog p1)
    {
        this.a = p1;
        return;
    }

    public final void onDestroy(androidx.lifecycle.LifecycleOwner p1)
    {
        p1.getClass();
        com.yunke.lib_call.earphone.EarphoneConnectDialog v0_1 = this.a;
        if (v0_1.isShowing()) {
            v0_1.dismiss();
        }
        return;
    }
}
