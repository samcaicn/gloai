package com.yunke.helper.task.data;
 class v0$a extends com.yunke.net.a {

    v0$a()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.task.data.v0.d((com.yunke.helper.task.data.v0.b() - 1));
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
        com.yunke.helper.task.data.v0.d((com.yunke.helper.task.data.v0.b() - 1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if ((p4 != null) && ((p4.getData() != null) && ((((com.yunke.entity.YunkePageListEntity) p4.getData()).getPage() != null) && (((com.yunke.entity.YunkePageListEntity) p4.getData()).getPage().size() > 0)))) {
            java.util.LinkedList v0_9;
            int v2 = 0;
            if (((com.yunke.entity.YunkePageListEntity) p4.getData()).getPage().size() >= 50) {
                v0_9 = 0;
            } else {
                v0_9 = 1;
            }
            com.yunke.helper.task.data.v0.c(v0_9);
            java.util.ArrayList v4_3 = ((com.yunke.entity.YunkePageListEntity) p4.getData()).getPage();
            while (v2 < v4_3.size()) {
                java.util.LinkedList v0_15 = ((com.yunke.common.net.entity.AssociatedEntity) v4_3.get(v2));
                if (v0_15.getPhone() != null) {
                    v0_15.toString();
                } else {
                    v4_3.remove(v2);
                    v0_15.toString();
                }
                v2++;
            }
            if (v4_3.size() <= 0) {
                com.yunke.helper.task.data.v0.e();
            } else {
                com.yunke.helper.task.data.v0.a().addAll(v4_3);
                v4_3.size();
                return;
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
