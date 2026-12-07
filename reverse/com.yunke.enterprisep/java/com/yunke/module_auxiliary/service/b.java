package com.yunke.module_auxiliary.service;
public final synthetic class b implements androidx.lifecycle.Observer {
    public final synthetic int a;

    public synthetic b(int p1)
    {
        this.a = p1;
        return;
    }

    public final void onChanged(Object p2)
    {
        switch (this.a) {
            case 0:
                com.yunke.module_auxiliary.service.CallingService.p(((Boolean) p2));
                return;
            default:
                com.yunke.module_auxiliary.service.CallingService.e(((String) p2));
                return;
        }
    }
}
