package com.yunke.enterprisep.service.export;
 class YkExportApi$2 implements java.lang.Runnable {
    final synthetic android.content.Context val$context;
    final synthetic String val$pkgName;

    public YkExportApi$2(android.content.Context p1, String p2)
    {
        this.val$context = p1;
        this.val$pkgName = p2;
        return;
    }

    public void run()
    {
        com.yunke.enterprisep.service.export.YkExportApi.wakeUpPackage(this.val$context, this.val$pkgName, 0);
        return;
    }
}
