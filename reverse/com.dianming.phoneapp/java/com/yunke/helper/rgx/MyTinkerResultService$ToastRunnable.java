package com.yunke.helper.rgx;
 class MyTinkerResultService$ToastRunnable implements java.lang.Runnable {
    private final ref.WeakReference contextRef;
    private final String message;

    MyTinkerResultService$ToastRunnable(android.content.Context p2, String p3)
    {
        this.contextRef = new ref.WeakReference(p2);
        this.message = p3;
        return;
    }

    public void run()
    {
        android.content.Context v0_2 = ((android.content.Context) this.contextRef.get());
        if (v0_2 != null) {
            com.yunke.common.util.a.a(v0_2, this.message);
        }
        return;
    }
}
