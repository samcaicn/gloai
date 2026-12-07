package com.yunke.enterprisep.service.export;
 class YkExportApi$3 implements java.lang.Runnable {
    final synthetic android.content.Context val$context;
    final synthetic boolean val$onlyOnce;
    final synthetic String val$pkgName;

    public YkExportApi$3(android.content.Context p1, String p2, boolean p3)
    {
        this.val$context = p1;
        this.val$pkgName = p2;
        this.val$onlyOnce = p3;
        return;
    }

    public void run()
    {
        com.yunke.enterprisep.service.export.YkExportApi.a(this.val$context, this.val$pkgName, this.val$onlyOnce);
        return;
    }
}
