package com.yunke.material.vm;
public final class WindowQuickReplyViewModel$loadMaterialGroupList$1 extends com.yunke.net.a {
    final synthetic com.yunke.material.vm.WindowQuickReplyViewModel a;

    WindowQuickReplyViewModel$loadMaterialGroupList$1(com.yunke.material.vm.WindowQuickReplyViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p4)
    {
        if (p4 == null) {
            this.a.c().setValue(new java.util.ArrayList());
            return;
        } else {
            java.util.ArrayList v0_3 = new java.util.ArrayList();
            v0_3.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(com.yunke.util.GsonUtils.a.d(p4.getData()), new com.yunke.material.vm.WindowQuickReplyViewModel$loadMaterialGroupList$1$onSuccess$1().getType())));
            this.a.c().setValue(v0_3);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
