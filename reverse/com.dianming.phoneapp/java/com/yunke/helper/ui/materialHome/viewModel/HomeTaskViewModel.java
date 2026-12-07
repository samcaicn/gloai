package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeTaskViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int g = 8;
    private int a;
    private int b;
    private final com.yunke.helper.utils.MutableLiveDataStatus c;
    private final com.yunke.helper.utils.MutableLiveDataStatus d;
    private int e;
    private int f;

    static HomeTaskViewModel()
    {
        return;
    }

    public HomeTaskViewModel()
    {
        this.a = 1;
        this.b = 10;
        this.c = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.d = new com.yunke.helper.utils.MutableLiveDataStatus();
        return;
    }

    public static final synthetic void a(com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel p0, com.yunke.entity.YunkeDataEntity p1, String p2)
    {
        p0.o(p1, p2);
        return;
    }

    public static synthetic void l(com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel p0, boolean p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        p0.k(p1, p2);
        return;
    }

    private final void o(com.yunke.entity.YunkeDataEntity p7, String p8)
    {
        String v0 = com.yunke.common.utils.e.r();
        if (p7.getData() != null) {
            String v1_8 = ((com.yunke.entity.YunkeListEntity) p7.getData()).getDataDataList();
            if ((v1_8 != null) && ((!v1_8.isEmpty()) && ((!android.text.TextUtils.isEmpty(p8)) && (kotlin.jvm.internal.Intrinsics.areEqual(p8, v0))))) {
                String v1_4 = com.yunke.login.l0.C().userId;
                if (v1_4 == null) {
                    v1_4 = "";
                }
                java.util.Iterator v7_3 = ((com.yunke.entity.YunkeListEntity) p7.getData()).getDataDataList();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "body.data.dataDataList");
                java.util.Iterator v7_4 = v7_3.iterator();
                while (v7_4.hasNext()) {
                    String v2_3 = ((com.yunke.common.net.entity.TaskEntity) v7_4.next());
                    if ((com.yunke.util.TaskAutoManager.a.h().contains(v2_3.getTaskType())) && ((kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getTaskStatus(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getDoStatus(), "3")))) {
                        String v4_3 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "mContext");
                        StringBuilder v3_9 = com.yunke.repository.db.AppDB.Companion.get(v4_3).getPendingTasksDao();
                        String v4_4 = v2_3.getTaskKey();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "it.taskKey");
                        if (v3_9.getPendingTasks(v1_4, v4_4) == null) {
                            String v2_4 = com.yunke.util.GsonUtils.a.d(v2_3);
                            StringBuilder v3_13 = new StringBuilder();
                            v3_13.append("---列表获取到一条新数据");
                            v3_13.append(p8);
                            v3_13.append("---");
                            v3_13.append(v0);
                            v3_13.append("--");
                            v3_13.append(v2_4);
                            com.yunke.util.j.d(v3_13.toString());
                        }
                    }
                }
            }
        }
        return;
    }

    public final int b(int p3, int p4)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        v0.set(1, p3);
        v0.set(2, (p4 - 1));
        return v0.getActualMaximum(5);
    }

    public final java.util.List c()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.entity.TaskMultiEntity v1_2 = this.d();
        boolean v2_0 = ((String) v1_2.get("sns"));
        String v3 = "0";
        if ((!v2_0) || ((v2_0.length() == 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "2")))) {
            if (!v2_0) {
                v2_0 = "0";
            }
            v0_1.add(this.n(v2_0));
        }
        com.yunke.helper.entity.TaskMultiEntity v1_1 = ((String) v1_2.get("add"));
        if ((v1_1 != null) && ((v1_1.length() != 0) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_1, "2")))) {
            return v0_1;
        } else {
            if (v1_1 != null) {
                v3 = v1_1;
            }
            v0_1.add(this.m(v3));
            return v0_1;
        }
    }

    public final java.util.HashMap d()
    {
        java.util.HashMap v0_1 = new java.util.HashMap();
        String v1_3 = com.yunke.common.utils.b0.h("key_home_default_task", "");
        if (android.text.TextUtils.isEmpty(v1_3)) {
            v0_1.put("sns", "0");
            v0_1.put("add", "0");
            return v0_1;
        } else {
            java.util.HashMap v0_4 = new com.google.gson.Gson().fromJson(v1_3, new com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel$getDefaultTask$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "Gson().fromJson<HashMap<…ring, String>>() {}.type)");
            return ((java.util.HashMap) v0_4);
        }
    }

    public final int e()
    {
        return this.f;
    }

    public final void f(int p7, int p8)
    {
        this.e = p7;
        this.f = p8;
        String v0_1 = new StringBuilder();
        v0_1.append(p7);
        v0_1.append("-");
        v0_1.append(p8);
        String v0_2 = v0_1.toString();
        com.yunke.common.net.g v2 = com.yunke.common.net.d.with();
        com.yunke.common.net.request.CalendarDateBody v3_1 = new com.yunke.common.net.request.CalendarDateBody();
        String v4_1 = new StringBuilder();
        v4_1.append(v0_2);
        v4_1.append("-01");
        com.yunke.common.net.request.CalendarDateBody v3_2 = v3_1.startDate(v4_1.toString());
        retrofit2.Call v7_1 = this.b(p7, p8);
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel$getTaskCalendar$1 v8_2 = new StringBuilder();
        v8_2.append(v0_2);
        v8_2.append("-");
        v8_2.append(v7_1);
        v2.V(v3_2.endDate(v8_2.toString())).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel$getTaskCalendar$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus g()
    {
        return this.d;
    }

    public final int getPageNum()
    {
        return this.a;
    }

    public final int getPageSize()
    {
        return this.b;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus h()
    {
        return this.c;
    }

    public final int i()
    {
        return this.e;
    }

    public final boolean j(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "mCreateTime");
        String v0_1 = this.d();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>{ kotlin.collections.TypeAliasesKt.HashMap<kotlin.String, kotlin.String> }");
        String v2_1 = v0_1.values();
        StringBuilder v3_0 = new StringBuilder();
        v3_0.append("---defaultEntity----");
        v3_0.append(v2_1);
        com.yunke.util.LogUtils.a.c(v3_0.toString());
        if (((!com.blankj.utilcode.util.p1.J0(com.yunke.material.common.utils.a.A(p6))) || (v0_1.size() != 0)) && ((v0_1.size() >= 2) && (!v0_1.values().contains("0")))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void k(boolean p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "createTime");
        com.yunke.util.LogUtils.a.c("-------------Joe  =loadTaskData");
        if (p3 == null) {
            this.a = (this.a + 1);
        } else {
            this.a = 1;
        }
        this.c.setStart();
        com.yunke.common.net.d.with().b0(new com.yunke.common.net.request.TaskNewBody().isPageAble(Integer.valueOf(1)).queryStatus(0).doStatus(0).pageNum(Integer.valueOf(this.a)).pageSize(Integer.valueOf(this.b)).createTimeStart(p4).createTimeEnd(p4)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel$loadTaskData$1(this, p4));
        return;
    }

    public final com.yunke.helper.entity.TaskMultiEntity m(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "status");
        com.yunke.helper.entity.TaskMultiEntity v0_2 = new com.yunke.helper.entity.TaskMultiEntity();
        v0_2.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.a.e());
        com.yunke.common.net.entity.TaskEntity v1_3 = new com.yunke.common.net.entity.TaskEntity();
        com.yunke.common.net.entity.AddFriendItemEntity v2_0 = "3";
        v1_3.setTaskType("3");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p6, "0")) {
            v2_0 = "2";
        }
        v1_3.setDoStatus(v2_0);
        v1_3.setTaskStatus("1");
        v1_3.setDefault(1);
        v1_3.setSearchType(1);
        v1_3.setTaskQuan(1);
        v1_3.setDoneQuan((kotlin.jvm.internal.Intrinsics.areEqual(p6, "0") ^ 1));
        java.util.ArrayList v6_4 = new java.util.ArrayList();
        com.yunke.common.net.entity.AddFriendItemEntity v2_4 = new com.yunke.common.net.entity.AddFriendItemEntity();
        v2_4.setMessage("");
        v2_4.setRemark("微小助客服");
        v2_4.setFriendKey("18410921521");
        v6_4.add(v2_4);
        v1_3.setAddFriendInfo(v6_4);
        v0_2.setTaskEntity(v1_3);
        return v0_2;
    }

    public final com.yunke.helper.entity.TaskMultiEntity n(String p5)
    {
        int v5_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "status");
        com.yunke.helper.entity.TaskMultiEntity v0_2 = new com.yunke.helper.entity.TaskMultiEntity();
        v0_2.setType(com.yunke.helper.ui.materialHome.TaskTypeUtil.a.f());
        com.yunke.common.net.entity.TaskEntity v1_3 = new com.yunke.common.net.entity.TaskEntity();
        v1_3.setType(2);
        v1_3.setTaskType("1");
        v1_3.setRemark("这是一条演示给好友/群聊发送的消息内容，可以创建多条内容，按顺序自动发送给好友/群聊；发送内容可以包含文字、图片、视频。\n可以点击右下角新建按钮，创建属于自己的群发消息素材分享给好友/群聊吧");
        v1_3.setContent("https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_def1.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_def2.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_def3.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_def4.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_def5.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_task_defa6.png");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "0")) {
            v5_2 = "3";
        } else {
            v5_2 = "2";
        }
        v1_3.setDoStatus(v5_2);
        v1_3.setTaskStatus("1");
        v1_3.setDefault(1);
        v0_2.setTaskEntity(v1_3);
        return v0_2;
    }

    public final void p(int p1)
    {
        this.f = p1;
        return;
    }

    public final void q(int p1)
    {
        this.e = p1;
        return;
    }

    public final void setPageNum(int p1)
    {
        this.a = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.b = p1;
        return;
    }
}
