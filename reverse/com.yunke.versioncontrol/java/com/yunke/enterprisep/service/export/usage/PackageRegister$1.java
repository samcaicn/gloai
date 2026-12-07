package com.yunke.enterprisep.service.export.usage;
 class PackageRegister$1 extends com.yunke.enterprise.service.common.aidl.CommonMessenger {

    public PackageRegister$1()
    {
        return;
    }

    public void handle(android.os.Bundle p5)
    {
        super.handle(p5);
        com.yunke.enterprisep.service.export.usage.PackageRegister.f(p5.getString("extra_string_1"));
        com.yunke.enterprisep.service.export.usage.PackageRegister.e(p5.getString("extra_string_2"));
        Throwable v0_2 = com.yunke.enterprisep.service.export.usage.PackageRegister.a().iterator();
        while (v0_2.hasNext()) {
            ((com.yunke.enterprisep.service.export.YkCompObserver$InnerPackageObserver) v0_2.next()).onChange(com.yunke.enterprisep.service.export.usage.PackageRegister.c(), com.yunke.enterprisep.service.export.usage.PackageRegister.b());
        }
        return;
    }
}
