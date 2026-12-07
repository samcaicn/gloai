package com.yunke.material.vm;
public final class MarketingMaterialViewModel$loadMaterialLabels$1 extends com.yunke.net.a {
    final synthetic com.yunke.material.vm.MarketingMaterialViewModel a;

    MarketingMaterialViewModel$loadMaterialLabels$1(com.yunke.material.vm.MarketingMaterialViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p4)
    {
        if ((p4 == null) || (p4.getData() == null)) {
            this.a.b().setValue(new java.util.ArrayList());
            return;
        } else {
            java.util.ArrayList v0_1 = new java.util.ArrayList();
            v0_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(com.yunke.util.GsonUtils.a.d(p4.getData()), new com.yunke.material.vm.MarketingMaterialViewModel$loadMaterialLabels$1$onSuccess$1().getType())));
            this.a.b().setValue(v0_1);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
