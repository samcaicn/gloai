package com.yunke.helper.umeng;
 class a$b extends com.yunke.net.a {
    final synthetic String a;

    a$b(String p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        com.google.gson.Gson v0_4 = new StringBuilder();
        v0_4.append("小爱添加前请求失败了onError～～～～～  : ");
        v0_4.append(((com.yunke.common.net.entity.TaskEntity) p3.getData()).toString());
        com.yunke.util.j.c("wxz", v0_4.toString());
        new com.google.gson.Gson().toJson(p3.getData());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        super.onFailure(p2, p3);
        String v2_2 = new StringBuilder();
        v2_2.append("小爱添加前请求失败了onFailure～～～～～  : ");
        v2_2.append(p3.getMessage());
        com.yunke.util.j.c("wxz", v2_2.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p13)
    {
        new com.google.gson.Gson().toJson(p13);
        boolean v0_12 = new StringBuilder();
        v0_12.append("推送加好友任务 :    data");
        v0_12.append(((com.yunke.common.net.entity.TaskEntity) p13.getData()).toString());
        com.yunke.util.j.c("wxz", v0_12.toString());
        if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.TaskEntity) p13.getData()).getTaskType())) {
            String v13_4 = ((com.yunke.common.net.entity.TaskEntity) p13.getData());
            if (((!"wx_task_push_do".equals(this.a)) || ("1".equals(v13_4.getImmediateExecute()))) && (("3".equals(v13_4.getTaskType())) && (android.text.TextUtils.equals(v13_4.getTaskTypeQ(), "1")))) {
                java.util.List v4 = v13_4.getAddFriendInfo();
                if ((v4 != null) && (v4.size() > 0)) {
                    com.yunke.helper.task.TaskId.get().mTaskKey = v13_4.getTaskKey();
                    if (android.text.TextUtils.equals(v13_4.getTaskTypeQ(), "1")) {
                        String v13_5;
                        v4.toString();
                        boolean v0_22 = new StringBuilder();
                        v0_22.append("小爱添加前  :   addFriendInfo ");
                        v0_22.append(v4.toString());
                        com.yunke.util.j.c("wxz", v0_22.toString());
                        if (!"xiaoai".equals(this.a)) {
                            v13_5 = v13_4.getCoverPhone();
                        } else {
                            v13_5 = " ";
                        }
                        if (com.yunke.helper.task.m4.l2(0, v4, v13_5, "", com.yunke.helper.utils.k.c(), 0, 0, 1, 1)) {
                            com.yunke.util.j.c("wxz", "小爱准备完毕开始执行！！！  : ");
                        }
                    }
                }
            }
            return;
        } else {
            this.a(new com.yunke.entity.YunkeDataEntity());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
