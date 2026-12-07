package com.yunke.helper.ui.newMain.repository;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic com.yunke.repository.db.AppDB a;
    public final synthetic com.yunke.repository.db.table.FunctionalFrequencyModel b;

    public synthetic a(com.yunke.repository.db.AppDB p1, com.yunke.repository.db.table.FunctionalFrequencyModel p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.newMain.repository.FunctionSettingRepository$refreshFunctionalFrequency$2.a(this.a, this.b);
        return;
    }
}
