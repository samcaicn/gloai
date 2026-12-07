package com.yunke.helper;
 class c0$v extends com.yunke.net.a {
    final synthetic com.yunke.helper.c0 a;

    c0$v(com.yunke.helper.c0 p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p3)
    {
        super.onError(p3);
        p3.getMessage();
        String v0_2 = new StringBuilder();
        v0_2.append("---------onTaskMassageSendFriendPutRemark 请求异常=");
        v0_2.append(p3.getMessage());
        com.yunke.util.j.c("wxz", v0_2.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p2)
    {
        com.yunke.util.j.c("wxz", "---------onTaskMassageSendFriendPutRemark 上传成功");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        super.onFailure(p2, p3);
        p3.getMessage();
        String v2_3 = new StringBuilder();
        v2_3.append("---------onTaskMassageSendFriendPutRemark 网络异常=");
        v2_3.append(p3.getMessage());
        com.yunke.util.j.c("wxz", v2_3.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
