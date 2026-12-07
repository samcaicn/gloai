package com.yunke.helper.umeng;
 class a$d extends com.yunke.net.a {

    a$d()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p2)
    {
        super.onError(p2);
        com.yunke.common.utils.b0.s("key_new_ww_task_json", 0);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        if ((p3 == null) || (p3.getData() == null)) {
            com.yunke.common.utils.b0.s("key_new_ww_task_json", 0);
            return;
        } else {
            com.yunke.common.utils.b0.s("key_new_ww_task_json", new com.google.gson.Gson().toJson(p3.getData()));
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
