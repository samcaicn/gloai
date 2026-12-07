package com.yunke.helper.dialog.loading;
public final synthetic class b implements java.lang.Runnable {
    public final synthetic com.yunke.helper.dialog.loading.WebViewLoadingDialog a;
    public final synthetic android.widget.ImageView b;

    public synthetic b(com.yunke.helper.dialog.loading.WebViewLoadingDialog p1, android.widget.ImageView p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.dialog.loading.WebViewLoadingDialog.X(this.a, this.b);
        return;
    }
}
