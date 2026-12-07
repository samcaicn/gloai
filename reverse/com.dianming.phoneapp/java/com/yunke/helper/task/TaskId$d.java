package com.yunke.helper.task;
 class TaskId$d extends com.yunke.net.a {

    TaskId$d()
    {
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        super.onError(p3);
        if (p3 != null) {
            String v0_2 = new StringBuilder();
            v0_2.append("失败");
            v0_2.append(p3.getMessage());
            com.yunke.util.j.a("记录上传", v0_2.toString());
        }
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        com.yunke.util.j.a("记录上传", "成功");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        super.onFailure(p2, p3);
        String v2_2 = new StringBuilder();
        v2_2.append("失败--");
        v2_2.append(p3.getMessage());
        com.yunke.util.j.a("记录上传", v2_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
