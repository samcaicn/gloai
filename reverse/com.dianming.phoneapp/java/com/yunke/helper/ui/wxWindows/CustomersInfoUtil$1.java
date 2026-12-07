package com.yunke.helper.ui.wxWindows;
 class CustomersInfoUtil$1 extends com.yunke.net.a {
    final synthetic int a;

    CustomersInfoUtil$1(int p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.ui.wxWindows.CustomersInfoUtil.h(this.a);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p1, Throwable p2)
    {
        super.onFailure(p1, p2);
        com.yunke.helper.ui.wxWindows.CustomersInfoUtil.h(this.a);
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        com.yunke.util.GsonUtils.a.d(p2);
        if (p2.getData() == null) {
            com.yunke.helper.ui.wxWindows.CustomersInfoUtil.h(this.a);
            return;
        } else {
            com.yunke.helper.a0.n().p().e0();
            com.yunke.helper.ui.wxWindows.CustomersInfoUtil.d(com.yunke.helper.ui.wxWindows.CustomersInfoUtil.c(((com.yunke.common.net.entity.ContactInfoEntity) p2.getData())), this.a);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
