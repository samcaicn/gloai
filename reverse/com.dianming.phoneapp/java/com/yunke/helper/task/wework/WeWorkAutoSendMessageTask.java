package com.yunke.helper.task.wework;
public final class WeWorkAutoSendMessageTask {
    public static final com.yunke.helper.task.wework.WeWorkAutoSendMessageTask a;

    static WeWorkAutoSendMessageTask()
    {
        com.yunke.helper.task.wework.WeWorkAutoSendMessageTask.a = new com.yunke.helper.task.wework.WeWorkAutoSendMessageTask();
        return;
    }

    private WeWorkAutoSendMessageTask()
    {
        return;
    }

    private final void a()
    {
        com.yunke.helper.a0.n().p().c(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a1.m().getQwFriendId(), "1");
        return;
    }

    private final String c(int p3, int p4)
    {
        if (p4 != 1) {
            if (p3 != 1) {
                if (p3 != 2) {
                    return "-1";
                } else {
                    return "2";
                }
            } else {
                return "1";
            }
        } else {
            return "-1";
        }
    }

    private final void d()
    {
        com.yunke.rpa.api.By v0_0 = com.yunke.helper.task.data.a1.k();
        if (com.yunke.helper.task.data.a1.e(v0_0.getWorkStartTime(), v0_0.getWorkEndTime())) {
            com.yunke.rpa.api.By v0_1 = com.yunke.helper.task.data.a1.g();
            if (v0_1 == null) {
                com.yunke.util.j.c("wxz", "WwActionDepartmentSearch: 没有数据了  结束任务");
                com.yunke.helper.w0.i();
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                String v2_0 = v0_1.getFriendPhone();
                String v3 = v0_1.getFriendCompany();
                String v4_0 = v0_1.getFriendAppType();
                String v5_0 = v0_1.getFriendType();
                int v6_1 = new StringBuilder();
                v6_1.append("WwActionDepartmentSearch: friendAppType: ");
                v6_1.append(v4_0);
                com.yunke.util.j.c("wxz", v6_1.toString());
                int v6_4 = new StringBuilder();
                v6_4.append("WwActionDepartmentSearch: friendType:  ");
                v6_4.append(v5_0);
                com.yunke.util.j.c("wxz", v6_4.toString());
                if (android.text.TextUtils.isEmpty(v2_0)) {
                    com.yunke.util.j.c("wxz", "WwActionDepartmentSearch: TextUtils.isEmpty(friendPhone)");
                    com.yunke.helper.a0.n().p().c(com.yunke.helper.task.TaskId.get().mTaskKey, v0_1.getQwFriendId(), "2");
                    this.d();
                    return;
                } else {
                    this.c(v4_0, v5_0);
                    String v4_1 = com.yunke.helper.util.WeworkUI.ID_ADDRESS_SEARCH;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "ID_ADDRESS_SEARCH");
                    String v4_2 = com.yunke.rpa.api.By.G(v4_1, 0, 2, 0);
                    if (v4_2 == null) {
                        com.yunke.helper.task.wework.b.A(1500);
                        String v4_3 = com.yunke.helper.util.WeworkUI.ID_ADDRESS_SEARCH;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "ID_ADDRESS_SEARCH");
                        v4_2 = com.yunke.rpa.api.By.G(v4_3, 0, 2, 0);
                    }
                    if (v4_2 != null) {
                        v4_2.q0();
                        com.yunke.helper.task.wework.b.A(1500);
                        String v2_4 = com.yunke.helper.task.wework.b.v(v2_0, "-1", v3);
                        if (v2_4 == null) {
                            com.yunke.util.j.c("wxz", "WwActionDepartmentSearch: 没有找到");
                            com.yunke.helper.a0.n().p().c(com.yunke.helper.task.TaskId.get().mTaskKey, v0_1.getQwFriendId(), "2");
                            com.yunke.rpa.api.By.a.f();
                            this.d();
                        } else {
                            v2_4.q0();
                            this.e();
                            this.b();
                            return;
                        }
                    }
                    return;
                }
            }
        } else {
            com.yunke.helper.task.data.a1.w(1);
            com.yunke.helper.task.TaskId.stop("当前超出任务时间");
            return;
        }
    }

    private final void e()
    {
        long v0_0 = com.yunke.helper.task.data.a1.l();
        if (v0_0 >= 1) {
            if (v0_0 != 1) {
                if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.a1.k().getRemark())) {
                    com.yunke.helper.task.wework.b.w(com.yunke.helper.task.data.a1.k().getRemark());
                }
                if (com.yunke.helper.task.wework.b.x(1, com.yunke.common.b.b())) {
                    com.yunke.helper.task.wework.b.A(2000);
                }
            } else {
                com.yunke.helper.task.wework.b.w(com.yunke.helper.task.data.a1.k().getContent());
            }
            this.a();
            com.yunke.helper.task.wework.b.d();
        }
        return;
    }

    public final void b()
    {
        void v0_4 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录").P(100);
        if (v0_4 != 0) {
            v0_4.q0();
            com.yunke.helper.task.wework.WeWorkAutoSendMessageTask.a.d();
        }
        return;
    }

    public final void f()
    {
        com.yunke.helper.task.wework.b.a();
        this.b();
        return;
    }
}
