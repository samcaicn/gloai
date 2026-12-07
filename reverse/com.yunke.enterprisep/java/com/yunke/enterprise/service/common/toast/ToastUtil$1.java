package com.yunke.enterprise.service.common.toast;
 class ToastUtil$1 implements java.lang.Runnable {
    final synthetic android.content.Context val$context;
    final synthetic int val$length;
    final synthetic String val$msg;

    public ToastUtil$1(android.content.Context p1, String p2, int p3)
    {
        this.val$context = p1;
        this.val$msg = p2;
        this.val$length = p3;
        return;
    }

    public void run()
    {
        android.widget.Toast.makeText(this.val$context, this.val$msg, this.val$length).show();
        return;
    }
}
