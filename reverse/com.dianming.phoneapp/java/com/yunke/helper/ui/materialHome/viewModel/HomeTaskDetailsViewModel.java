package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeTaskDetailsViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int o = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;
    private final com.yunke.helper.utils.MutableLiveDataStatus b;
    private final com.yunke.helper.utils.MutableLiveDataStatus c;
    private final com.yunke.helper.utils.MutableLiveDataStatus d;
    private final com.yunke.helper.utils.MutableLiveDataStatus e;
    private final com.yunke.helper.utils.MutableLiveDataStatus f;
    private final androidx.lifecycle.MutableLiveData g;
    private final androidx.lifecycle.MutableLiveData h;
    private final androidx.lifecycle.MutableLiveData i;
    private final androidx.lifecycle.MutableLiveData j;
    private final kotlin.Lazy k;
    private final java.util.List l;
    private final java.util.List m;
    private final java.util.List n;

    static HomeTaskDetailsViewModel()
    {
        return;
    }

    public HomeTaskDetailsViewModel()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        androidx.lifecycle.MutableLiveData v0_3 = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.b = v0_3;
        this.c = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.d = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.e = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.f = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = new androidx.lifecycle.MutableLiveData();
        this.i = new androidx.lifecycle.MutableLiveData();
        this.j = new androidx.lifecycle.MutableLiveData();
        this.k = kotlin.LazyKt.lazy(com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel$userId$2.a);
        this.l = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"YkHappyDay", "XZMB_RPA"}));
        this.m = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"Z_yixin123", "Hu_yunke123"}));
        this.n = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"yunkewes", "tankesh9449"}));
        v0_3.setValue(Boolean.valueOf(android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId())));
        androidx.lifecycle.MutableLiveData v0_4 = this.s();
        String v1_30 = com.yunke.login.l0.C().userId;
        if (v1_30 == null) {
            v1_30 = "";
        }
        v0_4.setValue(v1_30);
        return;
    }

    private final String a()
    {
        String v0_2 = com.yunke.common.utils.b0.h("key_wechat_friend_key_gjx", "");
        com.yunke.util.j.a("gjxGetFriendKey1", v0_2);
        if (android.text.TextUtils.isEmpty(v0_2)) {
            String v0_3 = this.n;
            v0_2 = ((String) v0_3.get(kotlin.random.Random.Default.nextInt(v0_3.size())));
            com.yunke.common.utils.b0.s("key_wechat_friend_key_gjx", v0_2);
            com.yunke.util.j.a("gjxGetFriendKey2", v0_2);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "friendKye");
        return v0_2;
    }

    private final String k()
    {
        String v0_2 = com.yunke.common.utils.b0.h("key_wechat_friend_key2", "");
        com.yunke.util.j.a("getFriendKey1", v0_2);
        if (android.text.TextUtils.isEmpty(v0_2)) {
            String v0_3 = this.l;
            v0_2 = ((String) v0_3.get(kotlin.random.Random.Default.nextInt(v0_3.size())));
            com.yunke.common.utils.b0.s("key_wechat_friend_key2", v0_2);
            com.yunke.util.j.a("getFriendKey2", v0_2);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "friendKye");
        return v0_2;
    }

    private final String x()
    {
        String v0_2 = com.yunke.common.utils.b0.h("key_wechat_friend_key_yxz", "");
        com.yunke.util.j.a("yxzGetFriendKey1", v0_2);
        if (android.text.TextUtils.isEmpty(v0_2)) {
            String v0_3 = this.m;
            v0_2 = ((String) v0_3.get(kotlin.random.Random.Default.nextInt(v0_3.size())));
            com.yunke.common.utils.b0.s("key_wechat_friend_key_yxz", v0_2);
            com.yunke.util.j.a("yxzGetFriendKey2", v0_2);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "friendKye");
        return v0_2;
    }

    public final com.yunke.common.net.entity.TaskEntity A(String p4)
    {
        int v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "status");
        com.yunke.common.net.entity.TaskEntity v0_2 = new com.yunke.common.net.entity.TaskEntity();
        v0_2.setTaskType("1");
        v0_2.setTaskKey("default_task");
        v0_2.setType(2);
        v0_2.setRemark("这是一条演示给好友/群聊发送的消息内容，可以创建多条内容，按顺序自动发送给好友/群聊；发送内容可以包含文字、图片、视频。\n可以点击右下角新建按钮，创建属于自己的群发消息素材分享给好友/群聊吧");
        v0_2.setContent("https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_def1.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_def2.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_def3.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_def4.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_def5.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_defa6.png");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, "0")) {
            v4_2 = "3";
        } else {
            v4_2 = "2";
        }
        v0_2.setDoStatus(v4_2);
        v0_2.setTaskStatus("1");
        v0_2.setDefault(1);
        return v0_2;
    }

    public final void B(String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "status");
        com.yunke.util.LogUtils.a.c("---设置默认状态啊啊啊啊--add");
        java.util.HashMap v0_5 = new java.util.HashMap();
        String v1_0 = com.yunke.common.utils.b0.h("key_home_default_task", "");
        if (!android.text.TextUtils.isEmpty(v1_0)) {
            java.util.HashMap v0_4 = new com.google.gson.Gson().fromJson(v1_0, new com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel$setDefaultStatus$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "Gson().fromJson<HashMap<…}.type,\n                )");
            v0_5 = ((java.util.HashMap) v0_4);
        }
        v0_5.put(p5, p6);
        com.yunke.common.utils.b0.s("key_home_default_task", com.yunke.util.GsonUtils.a.d(v0_5));
        return;
    }

    public final void C(String p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskKey");
        com.yunke.common.net.d.witchNewWxz().d(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("source", Integer.valueOf(2)), kotlin.TuplesKt.to("type", Integer.valueOf(p5)), kotlin.TuplesKt.to("taskId", p4)}))).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel$taskConfigInfo$1(this));
        return;
    }

    public final void D(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "key");
        com.yunke.common.net.g v0_4 = com.yunke.helper.script.Script.a.n();
        com.yunke.common.net.request.TaskCompleteBody v1_4 = new StringBuilder();
        v1_4.append("AutoTaskQueueService---key:");
        v1_4.append(p5);
        com.yunke.util.j.c(v0_4, v1_4.toString());
        com.yunke.common.net.d.with().O0(new com.yunke.common.net.request.TaskCompleteBody().userId(p4).taskKey(p5).remark("手动执行任务异常完成").doStatus(3)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel$updateTaskStatus$1());
        return;
    }

    public final java.util.List b()
    {
        return this.n;
    }

    public final java.util.List c()
    {
        return this.l;
    }

    public final java.util.List d()
    {
        return this.m;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus e()
    {
        return this.d;
    }

    public final java.util.HashMap f()
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        String v1_3 = com.yunke.common.utils.b0.h("key_home_default_task", "");
        if (android.text.TextUtils.isEmpty(v1_3)) {
            v0_1.put("sns", "0");
            v0_1.put("add", "0");
            return v0_1;
        } else {
            java.util.HashMap v0_4 = new com.google.gson.Gson().fromJson(v1_3, new com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel$getDefaultTask$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "Gson().fromJson<HashMap<…}.type,\n                )");
            return ((java.util.HashMap) v0_4);
        }
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus g()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.i;
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.h;
    }

    public final void j(com.yunke.repository.model.TiktokTaskConfigModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        p3.setGenerateReply(0);
        if ((p3.getCommentSwitch() != 1) || (p3.getCommentAiSwitch() != 1)) {
            if ((p3.getDirectMsgSwitch() == 1) && (p3.getDirectMsgAiSwitch() == 1)) {
                p3.setGenerateReply(1);
            }
        } else {
            p3.setGenerateReply(1);
        }
        com.yunke.common.net.d.witchNewWxz().v2(p3).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel$getExecuteId$1(this));
        return;
    }

    public final java.util.ArrayList l()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.common.net.entity.AddFriendItemEntity v1_1 = new com.yunke.common.net.entity.AddFriendItemEntity();
        v1_1.setMessage("");
        v1_1.setRemark("微小助客服");
        v1_1.setFriendKey("18410921521");
        v0_1.add(v1_1);
        return v0_1;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus m()
    {
        return this.c;
    }

    public final java.util.ArrayList n()
    {
        String v3_1;
        String v4_0;
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.common.net.entity.AddFriendItemEntity v1_1 = new com.yunke.common.net.entity.AddFriendItemEntity();
        v1_1.setMessage("");
        String v3_2 = com.yunke.util.PackageUtils.a;
        if (!v3_2.a()) {
            if (!v3_2.b()) {
                v3_1 = this.k();
                v4_0 = "微小助客服";
            } else {
                v3_1 = this.x();
                v4_0 = "云小助客服";
            }
        } else {
            v3_1 = this.a();
            v4_0 = "工具箱客服";
        }
        v1_1.setRemark(v4_0);
        com.yunke.common.utils.b0.s("key_wechat_id_config_file_name", "");
        v1_1.setFriendKey(v3_1);
        v0_1.add(v1_1);
        return v0_1;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus o()
    {
        return this.a;
    }

    public final void p(com.yunke.common.net.entity.TaskEntity p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        Integer v0_9 = p11.getTaskStatus();
        long v1_0 = p11.getDoStatus();
        String v3_2 = kotlin.jvm.internal.Intrinsics.areEqual(v0_9, "3");
        long v4_0 = Integer.valueOf(2131100620);
        Integer v5_1 = Integer.valueOf(2131233114);
        String v6 = "已完成";
        if (v3_2 == null) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_9, "6")) {
                if (v1_0 != 0) {
                    int v8 = v1_0.hashCode();
                    if (v8 == 1444) {
                        if (v1_0.equals("-1")) {
                            this.c.setValue("任务中断");
                            this.d.setValue(Integer.valueOf(2131233116));
                            this.e.setValue(Integer.valueOf(2131100595));
                            return;
                        }
                    } else {
                        switch (v8) {
                            case 49:
                                if (v1_0.equals("1")) {
                                    if (System.currentTimeMillis() < com.blankj.utilcode.util.p1.X0(p11.getStartTime())) {
                                        this.c.setValue("未开始");
                                        this.d.setValue(Integer.valueOf(2131233117));
                                        this.e.setValue(Integer.valueOf(2131099999));
                                        return;
                                    } else {
                                        this.c.setValue("未执行");
                                        this.d.setValue(Integer.valueOf(2131233115));
                                        this.e.setValue(Integer.valueOf(2131100721));
                                        return;
                                    }
                                }
                            case 50:
                                if (v1_0.equals("2")) {
                                    this.c.setValue("进行中");
                                    this.d.setValue(Integer.valueOf(2131233110));
                                    this.e.setValue(Integer.valueOf(2131100721));
                                    return;
                                }
                            case 51:
                                if (v1_0.equals("3")) {
                                    this.c.setValue("已完成");
                                    this.d.setValue(v5_1);
                                    this.e.setValue(v4_0);
                                    return;
                                }
                            default:
                        }
                    }
                }
                this.c.setValue("未执行");
                this.d.setValue(Integer.valueOf(2131233115));
                this.e.setValue(Integer.valueOf(2131100721));
                return;
            } else {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "3")) {
                    v6 = "已停止";
                }
                this.c.setValue(v6);
                this.d.setValue(v5_1);
                this.e.setValue(v4_0);
                return;
            }
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "3")) {
                v6 = "已失效";
            }
            this.c.setValue(v6);
            this.d.setValue(v5_1);
            this.e.setValue(v4_0);
            return;
        }
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus q()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData r()
    {
        return this.g;
    }

    public final androidx.lifecycle.MutableLiveData s()
    {
        return ((androidx.lifecycle.MutableLiveData) this.k.getValue());
    }

    public final void t(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "key");
        com.yunke.common.net.d.with().S0(new com.yunke.common.net.request.TaskKeyBody().taskKey(p3)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel$getWakeUpWechatInfo$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData u()
    {
        return this.j;
    }

    public final void v(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskKey");
        com.yunke.util.j.c("小红书配图", "----准备生成调接口----");
        com.yunke.common.net.d.with().v0(new com.yunke.common.net.request.TaskKeyBody().taskKey(p3)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel$getXhsSmart$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus w()
    {
        return this.f;
    }

    public final void y(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskKey");
        com.yunke.util.LogUtils.a.c("-------------Joe  =loadTaskData");
        com.yunke.common.net.d.with().X0(new com.yunke.common.net.request.TaskKeyBody().taskKey(p3)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeTaskDetailsViewModel$loadTaskData$1(this));
        return;
    }

    public final com.yunke.common.net.entity.TaskEntity z(String p4)
    {
        int v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "status");
        com.yunke.common.net.entity.TaskEntity v0_2 = new com.yunke.common.net.entity.TaskEntity();
        v0_2.setTaskType("-2");
        v0_2.setType(2);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, "0")) {
            v2_1 = "3";
        } else {
            v2_1 = "2";
        }
        v0_2.setDoStatus(v2_1);
        v0_2.setTaskStatus("1");
        v0_2.setDefault(1);
        v0_2.setSearchType(1);
        v0_2.setTaskQuan(1);
        v0_2.setDoneQuan((kotlin.jvm.internal.Intrinsics.areEqual(p4, "0") ^ 1));
        v0_2.setAddFriendInfo(this.l());
        return v0_2;
    }
}
