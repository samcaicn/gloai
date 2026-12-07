package com.yunke.helper.task.wework;
public class c {

    public c()
    {
        return;
    }

    static bridge synthetic void a(com.yunke.common.net.request.WeworkMessageTaskBody p0)
    {
        com.yunke.helper.task.wework.c.b(p0);
        return;
    }

    private static void b(com.yunke.common.net.request.WeworkMessageTaskBody p5)
    {
        String v0_1 = com.yunke.common.i.d().getUserId();
        com.yunke.repository.db.AppDB$Companion v1 = com.yunke.repository.db.AppDB.Companion;
        if (v1.get(com.yunke.helper.a0.n().p().a()).getTaskTimeoutRetryModel().taskTimeoutRetryQuery(v0_1, "wxz_wechat_message", p5.getTaskId()) != null) {
            com.yunke.util.j.d("---当前数据存在，不重复添加--");
            return;
        } else {
            StringBuilder v2_5 = new com.yunke.repository.db.table.TaskTimeoutRetryModel();
            v2_5.setTaskKey(p5.getTaskId());
            v2_5.setTaskType("wxz_wechat_message");
            v2_5.setUserId(v0_1);
            v2_5.setRetryCount(Integer.valueOf(1));
            v2_5.setTaskCompleteBodyJson(com.yunke.util.GsonUtils.a.d(p5));
            String v0_11 = v1.get(com.yunke.helper.a0.n().p().a()).getTaskTimeoutRetryModel().taskTimeoutRetryInsert(v2_5);
            StringBuilder v2_7 = new StringBuilder();
            v2_7.append("---插入数据库状态： ");
            v2_7.append(v0_11);
            v2_7.append("------idd: ");
            v2_7.append(p5.getTaskId());
            com.yunke.util.j.d(v2_7.toString());
            return;
        }
    }

    public static void c(boolean p2, String p3, String p4)
    {
        retrofit2.Call v2_1;
        com.yunke.common.net.request.WeworkMessageTaskBody v0_1 = new StringBuilder();
        v0_1.append("---status");
        v0_1.append(p2);
        v0_1.append("---result");
        v0_1.append(p3);
        v0_1.append("---id");
        v0_1.append(p4);
        com.yunke.util.j.d(v0_1.toString());
        com.yunke.common.net.request.WeworkMessageTaskBody v0_4 = new com.yunke.common.net.request.WeworkMessageTaskBody();
        v0_4.taskId(p4);
        v0_4.taskResult(p3);
        if (p2 == null) {
            v2_1 = "terminated";
        } else {
            v2_1 = "complete";
        }
        v0_4.taskStatus(v2_1);
        com.yunke.common.net.d.F().f(v0_4).enqueue(new com.yunke.helper.task.wework.c$a(v0_4));
        return;
    }

    private static boolean d(String p3, String p4)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("----searchFriend---");
        v0_1.append(p3);
        com.yunke.util.j.d(v0_1.toString());
        String v0_2 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_ADDRESS_SEARCH);
        if (v0_2 == null) {
            com.yunke.helper.task.wework.b.A(1500);
            v0_2 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_ADDRESS_SEARCH);
        }
        if (v0_2 != null) {
            v0_2.q0();
            com.yunke.helper.task.wework.b.A(1500);
            int v3_1 = com.yunke.helper.task.wework.b.t(p3, p4, "");
            if (v3_1 != 0) {
                v3_1.q0();
                return 1;
            }
        }
        return 0;
    }

    private static void e(String p10, int p11)
    {
        com.yunke.util.j.d("-----sendMessage-----");
        com.yunke.helper.task.wework.b.A(1500);
        com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
        String v4_1 = v2.q("TextView").n0("发消息").P(50);
        if (v4_1 != null) {
            v4_1.q0();
            com.yunke.helper.task.wework.b.A(1500);
        }
        String v4_4 = v2.q("TextView").n0("按住 说话").P(50);
        if (v4_4 != null) {
            com.yunke.util.j.d("-----按住说话----");
            String v4_5 = v4_4.u0();
            if (v4_5 != null) {
                String v4_6 = v4_5.o(0);
                if (v4_6 != null) {
                    v4_6.q0();
                    com.yunke.helper.task.wework.b.A(1000);
                }
            }
        }
        if (!android.text.TextUtils.isEmpty(p10)) {
            String v4_9 = v2.q("android.widget.EditText").P(50);
            if (v4_9 != null) {
                v4_9.q0();
                com.yunke.helper.task.wework.b.A(1500);
            }
            if (v4_9 != null) {
                v4_9.J0(p10);
                com.yunke.helper.task.wework.b.A(1500);
                String v10_6 = v2.q("Button").n0("发送").P(50);
                if (v10_6 == null) {
                    com.yunke.helper.task.wework.c.c(0, "发送消息失败", com.yunke.helper.task.data.u0.g());
                } else {
                    v10_6.q0();
                }
                com.yunke.helper.task.wework.b.A(1500);
            }
        }
        if (p11 <= null) {
            com.yunke.helper.task.wework.c.c(1, "", com.yunke.helper.task.data.u0.g());
            return;
        } else {
            com.yunke.helper.task.wework.b.A(1500);
            String v10_10 = v2.q("android.widget.EditText").P(50);
            if (v10_10 != null) {
                v10_10.q0();
                com.yunke.helper.task.wework.b.A(1500);
            }
            com.yunke.util.j.d("---当前有图片发送-----");
            String v10_13 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WeworkUI.ID_GROUP_ADD_IMAGE);
            if (v10_13 == null) {
                com.yunke.helper.task.wework.c.c(0, "点击相册失败", com.yunke.helper.task.data.u0.g());
                return;
            } else {
                v10_13.q0();
                com.yunke.helper.task.wework.b.A(1500);
                String v10_17 = v2.q("android.widget.GridView").P(50);
                if (v10_17 != null) {
                    String v10_1 = v10_17.N(v2.q("TextView").n0("图片"));
                    if (v10_1 == null) {
                        com.yunke.helper.task.wework.c.c(0, "点击相册失败", com.yunke.helper.task.data.u0.g());
                    } else {
                        v10_1.q0();
                        return;
                    }
                }
                return;
            }
        }
    }

    private static void f(int p8)
    {
        com.yunke.helper.task.wework.b.A(1500);
        if (!com.yunke.helper.task.wework.b.F()) {
            com.yunke.util.j.d("当前不是相册界面");
            return;
        } else {
            com.yunke.rpa.api.By v2_1 = com.yunke.rpa.api.By.a;
            String v3_2 = v2_1.q("TextView").n0("标注").P(50);
            if (v3_2 == null) {
                com.yunke.helper.task.wework.c.c(0, "相册选择失败", com.yunke.helper.task.data.u0.g());
                return;
            } else {
                com.yunke.util.j.d("==11111");
                String v3_3 = v3_2.u0();
                if ((v3_3 != null) && (v3_3.p() > 0)) {
                    com.yunke.util.j.d("==22222");
                    String v3_4 = v3_3.o(0);
                    if (v3_4 == null) {
                        com.yunke.util.j.d("==9999999");
                    } else {
                        String v3_6;
                        com.yunke.util.j.d("==33333");
                        v3_4.q0();
                        if (!com.yunke.helper.task.data.u0.q()) {
                            v3_6 = com.yunke.common.b.b();
                        } else {
                            v3_6 = "所有视频";
                        }
                        com.yunke.helper.task.wework.b.h(v3_6);
                        com.yunke.util.j.d("==44444");
                        com.yunke.helper.task.wework.b.A(1500);
                        com.yunke.helper.task.wework.b.e(p8);
                        com.yunke.util.j.d("==55555");
                        com.yunke.helper.task.wework.b.A(1000);
                        String v8_7 = v2_1.V0("发送").P(50);
                        if (v8_7 == null) {
                            com.yunke.util.j.d("==77777");
                            com.yunke.helper.task.wework.c.c(0, "相册发送失败", com.yunke.helper.task.data.u0.g());
                            return;
                        } else {
                            com.yunke.util.j.d("==66666");
                            v8_7.q0();
                            com.yunke.util.j.d("发送完成破哦哦哦哦哦");
                            if (com.yunke.helper.task.data.u0.q()) {
                                com.yunke.helper.task.wework.b.A(6000);
                            }
                            com.yunke.helper.task.wework.c.c(1, "", com.yunke.helper.task.data.u0.g());
                            return;
                        }
                    }
                }
                return;
            }
        }
    }

    public static void g()
    {
        com.yunke.util.j.d("--WeWorkSendMessageTask----startTask");
        com.yunke.helper.a0.n().p().L(com.yunke.helper.a0.n().p().a(), "", 0);
        com.yunke.helper.task.wework.b.A(1000);
        com.yunke.helper.task.wework.b.a();
        com.yunke.helper.task.wework.b.q();
        if ((android.text.TextUtils.isEmpty(com.yunke.helper.task.data.u0.l())) || (!com.yunke.helper.task.data.u0.p())) {
            String v0_7;
            if (com.yunke.helper.task.data.u0.h() != 1) {
                v0_7 = "消息";
            } else {
                v0_7 = "通讯录";
            }
            int v2_4 = com.yunke.rpa.api.By.a.q("TextView").n0(v0_7).P(100);
            if (v2_4 == 0) {
                com.yunke.util.j.d("找不到工作台");
                String v1_4 = new StringBuilder();
                v1_4.append("找不到");
                v1_4.append(v0_7);
                com.yunke.helper.task.wework.c.c(0, v1_4.toString(), com.yunke.helper.task.data.u0.g());
                return;
            } else {
                v2_4.q0();
                if (!com.yunke.helper.task.wework.c.d(com.yunke.helper.task.data.u0.j(), "-1")) {
                    String v0_12 = "没有找到好友";
                    com.yunke.util.j.d("没有找到好友");
                    if (com.yunke.helper.task.data.u0.h() != 1) {
                        v0_12 = "没有找到群组";
                    }
                    com.yunke.helper.task.wework.c.c(0, v0_12, com.yunke.helper.task.data.u0.g());
                    return;
                } else {
                    com.yunke.util.j.d("找到了好友，去发消息");
                    com.yunke.helper.task.wework.c.e(com.yunke.helper.task.data.u0.e(), com.yunke.helper.task.data.u0.f());
                    com.yunke.helper.task.wework.c.f(com.yunke.helper.task.data.u0.f());
                    return;
                }
            }
        } else {
            com.yunke.helper.task.wework.d.f();
            return;
        }
    }
}
