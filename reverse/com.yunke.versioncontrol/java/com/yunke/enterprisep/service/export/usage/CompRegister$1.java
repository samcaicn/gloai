package com.yunke.enterprisep.service.export.usage;
 class CompRegister$1 extends com.yunke.enterprise.service.common.aidl.CommonMessenger {

    public CompRegister$1()
    {
        return;
    }

    public void handle(android.os.Bundle p5)
    {
        super.handle(p5);
        com.yunke.enterprisep.service.export.usage.CompRegister.f(((android.content.ComponentName) p5.getParcelable("extra_parcelable_1")));
        com.yunke.enterprisep.service.export.usage.CompRegister.e(((android.content.ComponentName) p5.getParcelable("extra_parcelable_2")));
        Throwable v0_2 = com.yunke.enterprisep.service.export.usage.CompRegister.a().iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.enterprisep.service.export.YkCompObserver$InnerCompObserver) v0_2.next()).onChange(com.yunke.enterprisep.service.export.usage.CompRegister.d(), com.yunke.enterprisep.service.export.usage.CompRegister.c());
        }
        return;
    }
}
