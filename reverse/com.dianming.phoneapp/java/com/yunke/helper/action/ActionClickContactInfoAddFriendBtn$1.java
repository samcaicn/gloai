package com.yunke.helper.action;
 class ActionClickContactInfoAddFriendBtn$1 extends com.yunke.net.a {
    final synthetic boolean a;
    final synthetic String b;

    ActionClickContactInfoAddFriendBtn$1(boolean p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.common.net.entity.SaveRefTaskEntity p10)
    {
        com.yunke.helper.a0$i v2_2;
        super.onError(p10);
        String v0_5 = new StringBuilder();
        v0_5.append("微信关联上传失败。。。。。。。: ");
        String v1_1 = "";
        if (p10 == null) {
            v2_2 = "";
        } else {
            v2_2 = p10.toString();
        }
        v0_5.append(v2_2);
        com.yunke.util.j.c("wxz", v0_5.toString());
        if ((com.yunke.helper.task.TaskId.get().mTaskKey != null) && (this.a)) {
            com.yunke.helper.a0$i v2_1 = com.yunke.helper.a0.n().p();
            String v4 = this.b;
            boolean v7 = com.yunke.helper.task.data.v0.l();
            String v0_9 = new StringBuilder();
            v0_9.append("上传失败接口ERROR");
            v0_9.append(p10);
            if (v0_9.toString() != null) {
                v1_1 = p10.toString();
            }
            v2_1.l(com.yunke.helper.task.TaskId.get().mTaskKey, v4, "2", 0, v7, v1_1);
        }
        return;
    }

    public void b(com.yunke.common.net.entity.SaveRefTaskEntity p10)
    {
        String v4_0;
        String v0_0 = "2";
        boolean v2_7 = new StringBuilder();
        v2_7.append("微信关联上传成功。。。。。。。: ");
        int v3_6 = new com.google.gson.Gson();
        if (p10 == null) {
            v4_0 = "body==null";
        } else {
            v4_0 = p10;
        }
        v2_7.append(v3_6.toJson(v4_0));
        com.yunke.util.j.c("wxz", v2_7.toString());
        if ((com.yunke.helper.task.TaskId.get().mTaskKey != null) && ((this.a) && ((p10 != null) && ((p10.getData() != null) && (!p10.getData().isEmpty()))))) {
            boolean v2_12 = ((com.yunke.common.net.entity.SaveRefResultEntity) p10.getData().get(0)).getRefStatus();
            if ((v2_12) && (!android.text.TextUtils.isEmpty(v2_12))) {
                int v3_4 = -1;
                switch (v2_12.hashCode()) {
                    case 48:
                        if (v2_12.equals("0")) {
                            v3_4 = 0;
                        } else {
                        }
                        break;
                    case 49:
                        if (v2_12.equals("1")) {
                            v3_4 = 1;
                        } else {
                        }
                        break;
                    case 50:
                        if (v2_12.equals("2")) {
                            v3_4 = 2;
                        } else {
                        }
                        break;
                    case 1444:
                        if (v2_12.equals("-1")) {
                            v3_4 = 3;
                        } else {
                        }
                        break;
                    default:
                }
                switch (v3_4) {
                    case 0:
                        break;
                    case 1:
                    case 2:
                        v0_0 = "7";
                        break;
                    case 3:
                        v0_0 = "3";
                        break;
                    default:
                }
            }
            com.yunke.helper.a0.n().p().l(com.yunke.helper.task.TaskId.get().mTaskKey, this.b, v0_0, 0, com.yunke.helper.task.data.v0.l(), ((com.yunke.common.net.entity.SaveRefResultEntity) p10.getData().get(0)).getTaskRemark());
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.SaveRefTaskEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p8, Throwable p9)
    {
        super.onFailure(p8, p9);
        com.yunke.util.j.c("wxz", "微信关联上传网络失败。。。。。。。: ");
        if ((com.yunke.helper.task.TaskId.get().mTaskKey != null) && (this.a)) {
            com.yunke.helper.a0.n().p().l(com.yunke.helper.task.TaskId.get().mTaskKey, this.b, "2", 0, com.yunke.helper.task.data.v0.l(), "上传失败网络异常");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.SaveRefTaskEntity) p1));
        return;
    }
}
