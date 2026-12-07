package com.yunke.module_auxiliary.service;
public final synthetic class c implements androidx.lifecycle.Observer {
    public final synthetic int a;
    public final synthetic com.yunke.module_auxiliary.service.CallingService b;

    public synthetic c(com.yunke.module_auxiliary.service.CallingService p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void onChanged(Object p3)
    {
        com.yunke.module_auxiliary.service.CallingService v1 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.module_auxiliary.service.CallingService.C(v1, ((com.yunke.module_auxiliary.http.bean.AnalysisResultBean) p3));
                return;
            case 1:
                com.yunke.module_auxiliary.service.CallingService.s(v1, ((String) p3));
                return;
            case 2:
                com.yunke.module_auxiliary.service.CallingService.j(v1, ((java.util.List) p3));
                return;
            case 3:
                com.yunke.module_auxiliary.service.CallingService.q(v1, ((java.util.List) p3));
                return;
            case 4:
                com.yunke.module_auxiliary.service.CallingService.n(v1, ((String) p3));
                return;
            case 5:
                com.yunke.module_auxiliary.service.CallingService.w(v1, ((String) p3));
                return;
            case 6:
                com.yunke.module_auxiliary.service.CallingService.c(v1, ((Boolean) p3));
                return;
            default:
                com.yunke.module_auxiliary.service.CallingService.d(v1, ((String) p3));
                return;
        }
    }
}
