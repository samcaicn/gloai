package com.yunke.material.vm;
public final class WindowQuickReplyViewModel$loadMaterialGroupList$2 extends com.yunke.net.a {
    final synthetic com.yunke.material.vm.WindowQuickReplyViewModel a;

    WindowQuickReplyViewModel$loadMaterialGroupList$2(com.yunke.material.vm.WindowQuickReplyViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p2)
    {
        if ((p2 == null) || (p2.getData() == null)) {
            this.a.c().setValue(new java.util.ArrayList());
            return;
        } else {
            this.a.c().setValue(p2.getData());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
