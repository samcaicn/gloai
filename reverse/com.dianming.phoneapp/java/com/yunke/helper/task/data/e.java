package com.yunke.helper.task.data;
public class e {

    public e()
    {
        return;
    }

    static bridge synthetic void a()
    {
        com.yunke.helper.task.data.e.b();
        return;
    }

    private static void b()
    {
        com.yunke.util.j.c("wxz", "121212任务结束 SP没有累积任务的时候就去获取一下任务列表，查找是否还有没有执行的任务 ");
        com.yunke.util.LogUtils.a.c("----------121212任务结束 SP没有累积任务的时候就去获取一下任务列表，查找是否还有没有执行的任务");
        retrofit2.Call v0_3 = com.yunke.common.net.d.with();
        com.yunke.helper.task.data.e$e v1_1 = new com.yunke.common.net.request.TaskNewBody().taskTypeQ("2");
        Integer v2_2 = Integer.valueOf(1);
        v0_3.b0(v1_1.queryStatus(v2_2).pageSize(Integer.valueOf(10)).pageNum(v2_2).isPageAble(v2_2)).enqueue(new com.yunke.helper.task.data.e$e());
        return;
    }

    public static void c(android.content.Context p5)
    {
        if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            com.yunke.util.j.c("wxz", "AutoSendFriendFromWwTaskDataUtils:  任务结束了开始寻找SP缓存的任务");
            com.yunke.helper.task.data.e$c v2_3 = com.yunke.common.utils.b0.h("key_auto_wework_send_friend", "");
            if (!android.text.TextUtils.isEmpty(v2_3)) {
                String v3_3 = new StringBuilder();
                v3_3.append("AutoSendFriendFromWwTaskDataUtils:  SP有数据:  ");
                v3_3.append(com.yunke.util.GsonUtils.a.d(v2_3));
                com.yunke.util.j.c("wxz", v3_3.toString());
                com.yunke.helper.task.data.e$c v2_6 = ((java.util.List) new com.google.gson.Gson().fromJson(v2_3, new com.yunke.helper.task.data.e$b().getType()));
                if (v2_6.size() <= 0) {
                    com.yunke.util.j.c("wxz", "AutoSendFriendFromWwTaskDataUtils:  SP没有数据，没有往下了");
                    com.yunke.common.utils.b0.s("key_auto_wework_send_friend", "");
                    return;
                } else {
                    com.yunke.util.j.c("wxz", "AutoSendFriendFromWwTaskDataUtils:  关闭上个任务执行完毕后的弹窗");
                    java.util.ArrayList v5_5 = com.yunke.util.LogUtils.a;
                    v5_5.c("----------121212关闭上个任务执行完毕后的弹窗");
                    com.yunke.helper.a0.n().p().v0("fl_toast");
                    com.yunke.common.net.entity.TaskEntity v1_5 = com.yunke.helper.task.data.e.e(v2_6);
                    if (v1_5 == null) {
                        v5_5.c("----------121212没有任务满足执行程序了");
                        return;
                    } else {
                        com.yunke.helper.a0.n().p().c0("正在执行下一个自动化任务，请勿操作！");
                        com.yunke.helper.task.data.e$c v2_11 = new StringBuilder();
                        v2_11.append("AutoSendFriendFromWwTaskDataUtils:  准备执行这个任务 ");
                        v2_11.append(new com.google.gson.Gson().toJson(v1_5));
                        com.yunke.util.j.c("wxz", v2_11.toString());
                        v5_5.c("----------121212timeTaskEntity!+null ---------\"+GsonUtils.INSTANCE.toJson(timeTaskEntity)");
                        java.util.ArrayList v5_8 = com.yunke.helper.task.data.e.d(v1_5);
                        if (v5_8.size() <= 0) {
                            com.yunke.helper.task.data.e.f(v1_5);
                            return;
                        } else {
                            android.content.Context v0_7 = com.yunke.common.utils.a.d();
                            java.util.Objects.requireNonNull(v0_7);
                            com.yunke.service.DownloadResourcesService.n(((android.content.Context) v0_7), v5_8, new com.yunke.helper.task.data.e$c(v1_5));
                            return;
                        }
                    }
                }
            } else {
                com.yunke.util.j.c("wxz", "AutoSendFriendFromWwTaskDataUtils:  SP为空，开始获取接口数据");
                com.yunke.helper.task.data.e.b();
                return;
            }
        } else {
            com.yunke.common.net.entity.TaskEntity v1_0 = new StringBuilder();
            v1_0.append("到【设置>辅助功能>无障碍>");
            v1_0.append(com.blankj.utilcode.util.h.l());
            v1_0.append("辅助服务】去开启辅助功能服务。\n如果已开启，请重启手机重试。");
            new com.yunke.view.dialog.SelectOpenServiceDialog(p5, "开启辅助服务", v1_0.toString(), "去开启").e(new com.yunke.helper.task.data.e$a()).show();
            return;
        }
    }

    public static java.util.ArrayList d(com.yunke.common.net.entity.TaskEntity p7)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        String v1_6 = p7.getTaskType();
        v1_6.getClass();
        if (v1_6.equals("12")) {
            if ((p7.getMaterials() == null) || (p7.getMaterials().size() <= 0)) {
                if (p7.getType() != 2) {
                    if (p7.getType() == 3) {
                        v0_1.add(new com.yunke.common.net.entity.DownloadModel(p7.getUrlContent(), "video"));
                    }
                } else {
                    String v7_3 = p7.getPics().iterator();
                    while (v7_3.hasNext()) {
                        v0_1.add(new com.yunke.common.net.entity.DownloadModel(((String) v7_3.next()), "image"));
                    }
                }
            } else {
                String v7_5 = p7.getMaterials().iterator();
                while (v7_5.hasNext()) {
                    String v1_13 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) v7_5.next());
                    if (v1_13.getType() != 2) {
                        if (v1_13.getType() == 3) {
                            v0_1.add(new com.yunke.common.net.entity.DownloadModel(v1_13.getContent(), "video"));
                        }
                    } else {
                        v0_1.add(new com.yunke.common.net.entity.DownloadModel(v1_13.getContent(), "image"));
                    }
                }
            }
        }
        return v0_1;
    }

    public static com.yunke.common.net.entity.TaskEntity e(java.util.List p6)
    {
        String v1_3 = "";
        if (p6.size() <= 0) {
            com.yunke.common.utils.b0.s("key_auto_wework_send_friend", "");
        } else {
            com.google.gson.Gson v0_8 = p6.iterator();
            while (v0_8.hasNext()) {
                com.yunke.common.net.entity.TaskEntity v3_1 = ((com.yunke.common.net.entity.TaskEntity) v0_8.next());
                if (com.yunke.helper.task.data.a1.e(v3_1.getWorkStartTime(), v3_1.getWorkEndTime())) {
                    p6.remove(v3_1);
                    if (p6.size() > 0) {
                        v1_3 = new com.google.gson.Gson().toJson(p6);
                    }
                    com.yunke.common.utils.b0.s("key_auto_wework_send_friend", v1_3);
                    return v3_1;
                }
            }
            com.google.gson.Gson v0_2 = new StringBuilder();
            v0_2.append("所有任务超出执行时间:  ");
            v0_2.append(new com.google.gson.Gson().toJson(p6));
            com.yunke.util.j.c("wxz", v0_2.toString());
            android.widget.Toast.makeText(com.yunke.helper.a0.n().p().a(), "任务超出执行时间", 0).show();
        }
        return 0;
    }

    public static void f(com.yunke.common.net.entity.TaskEntity p3)
    {
        com.yunke.helper.task.TaskId.get().mTaskKey = p3.getTaskKey();
        retrofit2.Call v0_4 = p3.getTaskType();
        v0_4.getClass();
        if (v0_4.equals("12")) {
            com.yunke.common.net.d.with().x(new com.yunke.common.net.request.WeWorkAutoFriendBody().setTaskKey(p3.getTaskKey()).setPageSize(100)).enqueue(new com.yunke.helper.task.data.e$d(p3));
            return;
        } else {
            return;
        }
    }
}
