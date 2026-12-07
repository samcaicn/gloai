package com.yunke.helper;
public class o0 {

    public o0()
    {
        return;
    }

    public static boolean a(String p8)
    {
        if (!com.yunke.helper.o0.e()) {
            if (!android.text.TextUtils.isEmpty(p8)) {
                if ((com.yunke.common.i.d() == null) || ((com.yunke.helper.o0.d()) || (com.yunke.common.utils.b0.n()))) {
                    String v0_6 = com.yunke.util.FunctionalFrequencyUtil.a;
                    com.yunke.repository.entity.FunctionalFrequencyType v3_4 = v0_6.h(com.yunke.helper.a0.n().p().a(), p8);
                    int v4_5 = new StringBuilder();
                    v4_5.append("当前微信号：");
                    v4_5.append(p8);
                    v4_5.append("主动添加好友今日剩余：");
                    v4_5.append(v3_4);
                    com.yunke.util.j.c("RealmStatistic", v4_5.toString());
                    if (v3_4 > null) {
                        com.yunke.repository.entity.FunctionalFrequencyType v3_8 = v0_6.u(com.yunke.helper.a0.n().p().a(), new com.yunke.helper.i0());
                        int v4_9 = com.yunke.util.TaskAutoManager.a;
                        if ((!v4_9.k()) && (!v4_9.l())) {
                            int v4_14 = v0_6.j(com.yunke.helper.a0.n().p().a(), p8);
                            StringBuilder v7_4 = new StringBuilder();
                            v7_4.append("当前微信号：");
                            v7_4.append(p8);
                            v7_4.append("主动添加好友每小时剩余：");
                            v7_4.append(v4_14);
                            com.yunke.util.j.c("RealmStatistic", v7_4.toString());
                            if (v4_14 > 0) {
                                if (com.yunke.helper.task.TaskId.assertTaskId(1)) {
                                    if (com.yunke.helper.task.data.b.o > 0) {
                                        com.yunke.helper.task.data.b.c();
                                    } else {
                                        com.yunke.helper.task.TaskId.stop();
                                        return 0;
                                    }
                                }
                                if (com.yunke.helper.task.TaskId.assertTaskId(50)) {
                                    if (com.yunke.helper.action.SayHelloMem.r > 0) {
                                        com.yunke.helper.action.SayHelloMem.f();
                                        com.yunke.helper.task.data.n.e();
                                    } else {
                                        com.yunke.helper.task.TaskId.stop();
                                        return 0;
                                    }
                                }
                                v0_6.d(com.yunke.helper.a0.n().p().a(), p8, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND);
                            } else {
                                com.yunke.helper.task.TaskId.stop(String.format("您已达到 主动添加好友 每小时最多限制：%s 次", new Object[] {Integer.valueOf(v3_8)})));
                                return 0;
                            }
                        } else {
                            int v4_3 = v0_6.f(com.yunke.helper.a0.n().p().a(), p8);
                            StringBuilder v7_1 = new StringBuilder();
                            v7_1.append("当前微信号：");
                            v7_1.append(p8);
                            v7_1.append("主动添加好友批次剩余：");
                            v7_1.append(v4_3);
                            com.yunke.util.j.c("RealmStatistic", v7_1.toString());
                            if (v4_3 > 0) {
                                v0_6.a(com.yunke.helper.a0.n().p().a(), p8, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND);
                            } else {
                                v0_6.z(com.yunke.helper.a0.n().p().a(), com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND);
                                com.yunke.helper.task.TaskId.stop(String.format("您已达到 主动添加好友 每批次最多限制：%s 次", new Object[] {Integer.valueOf(v3_8)})));
                                return 0;
                            }
                        }
                        return 1;
                    } else {
                        com.yunke.helper.task.TaskId.stop(String.format("您已达到 主动添加好友 每天最多限制：%s 次", new Object[] {Integer.valueOf(v0_6.u(com.yunke.helper.a0.n().p().a(), new com.yunke.helper.h0()))})));
                        com.yunke.helper.a0.n().p().R("3", "1");
                        return 0;
                    }
                } else {
                    com.yunke.helper.task.TaskId.get();
                    int vtmp30 = com.yunke.helper.task.data.n.j();
                    if (com.yunke.helper.task.TaskId.get().mExperienceCount <= com.yunke.helper.task.data.n.j()) {
                        com.yunke.helper.task.TaskId.stop("今天的免费体验次数已经达到上限，开通会员可享受更多次数");
                        return 0;
                    } else {
                        return 1;
                    }
                }
            } else {
                com.yunke.helper.task.TaskId.stop("获取微信号失败");
                return 0;
            }
        } else {
            return 1;
        }
    }

    public static boolean b(String p8)
    {
        if (!com.yunke.helper.o0.e()) {
            if (!android.text.TextUtils.isEmpty(p8)) {
                String v0_5 = com.yunke.util.FunctionalFrequencyUtil.a;
                com.yunke.repository.entity.FunctionalFrequencyType v3_4 = v0_5.u(com.yunke.helper.a0.n().p().a(), new com.yunke.helper.g0());
                String v4_2 = com.yunke.util.TaskAutoManager.a;
                if ((!v4_2.k()) && (!v4_2.l())) {
                    com.yunke.repository.entity.FunctionalFrequencyType v3_8 = v0_5.l(com.yunke.helper.a0.n().p().a(), p8);
                    String v4_5 = new StringBuilder();
                    v4_5.append("当前微信号：");
                    v4_5.append(p8);
                    v4_5.append("主动搜索好友当前小时剩余：");
                    v4_5.append(v3_8);
                    com.yunke.util.j.c("RealmStatistic", v4_5.toString());
                    if (v3_8 > null) {
                        v0_5.e(com.yunke.helper.a0.n().p().a(), p8);
                    } else {
                        com.yunke.helper.task.TaskId.stop(String.format("您已达到 主动搜索好友 每小时最多限制：%s 次", new Object[] {Integer.valueOf(v0_5.u(com.yunke.helper.a0.n().p().a(), new com.yunke.helper.g0()))})));
                        com.yunke.helper.a0.n().p().R("3", "1");
                        return 0;
                    }
                } else {
                    String v4_10 = v0_5.g(com.yunke.helper.a0.n().p().a(), p8);
                    String v5_3 = new StringBuilder();
                    v5_3.append("当前微信号：");
                    v5_3.append(p8);
                    v5_3.append("搜索好友批次剩余：");
                    v5_3.append(v4_10);
                    com.yunke.util.j.c("RealmStatistic", v5_3.toString());
                    if (v4_10 > null) {
                        v0_5.b(com.yunke.helper.a0.n().p().a(), p8, com.yunke.repository.entity.FunctionalFrequencyType.ADD_FRIEND);
                    } else {
                        com.yunke.helper.task.TaskId.stop(String.format("您已达到 主动搜索好友 每批次最多限制：%s 次", new Object[] {Integer.valueOf(v3_4)})));
                        return 0;
                    }
                }
                return 1;
            } else {
                com.yunke.helper.task.TaskId.stop("获取微信号失败");
                return 0;
            }
        } else {
            return 1;
        }
    }

    public static boolean c(String p7)
    {
        if (!com.yunke.helper.o0.e()) {
            if (!android.text.TextUtils.isEmpty(p7)) {
                String v0_3 = com.yunke.util.FunctionalFrequencyUtil.a;
                com.yunke.repository.entity.FunctionalFrequencyType v3_3 = v0_3.m(com.yunke.helper.a0.n().p().a(), p7);
                int v4_3 = v0_3.n(com.yunke.helper.a0.n().p().a(), p7);
                String v5_1 = new StringBuilder();
                v5_1.append("当前微信号：");
                v5_1.append(p7);
                v5_1.append("关联好友今日剩余：");
                v5_1.append(v3_3);
                v5_1.append("   小时剩余 ");
                v5_1.append(v4_3);
                com.yunke.util.j.c("RealmStatistic", v5_1.toString());
                if ((v4_3 > 0) && (v3_3 > null)) {
                    v0_3.d(com.yunke.helper.a0.n().p().a(), p7, com.yunke.repository.entity.FunctionalFrequencyType.ASS_FRIEND);
                    return 1;
                } else {
                    com.yunke.helper.task.TaskId.get().mBreak = 1;
                    com.yunke.helper.task.TaskId.get().mTaskWaiting = 0;
                    if (v4_3 > 0) {
                        com.yunke.helper.task.TaskId.stop(String.format("您已达到 关联好友每天最多限制：%s 条", new Object[] {Integer.valueOf(v0_3.u(com.yunke.helper.a0.n().p().a(), new com.yunke.helper.l0()))})));
                    } else {
                        com.yunke.helper.task.TaskId.stop(String.format("您已达到 关联好友每小时最多：%s 条", new Object[] {Integer.valueOf(v0_3.u(com.yunke.helper.a0.n().p().a(), new com.yunke.helper.m0()))})));
                    }
                    return 0;
                }
            } else {
                com.yunke.helper.task.TaskId.stop("获取微信号失败");
                return 0;
            }
        } else {
            return 1;
        }
    }

    private static boolean d()
    {
        return (android.text.TextUtils.isEmpty(com.yunke.common.i.d().getUserCompanyId()) ^ 1);
    }

    public static boolean e()
    {
        if ((com.yunke.helper.o0.d()) || ((!com.yunke.common.utils.b0.n()) || (com.yunke.common.utils.b0.f("key_frequency_switch", 0) <= 0))) {
            int v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        String v1_1 = new StringBuilder();
        v1_1.append("当前是否是激进模式");
        v1_1.append(v0_2);
        com.yunke.util.j.c("RealmStatistic", v1_1.toString());
        return v0_2;
    }

    public static boolean f(String p7)
    {
        if (!com.yunke.helper.o0.e()) {
            if (!android.text.TextUtils.isEmpty(p7)) {
                if ((com.yunke.common.i.d() == null) || ((com.yunke.helper.o0.d()) || (com.yunke.common.utils.b0.n()))) {
                    String v0_5 = com.yunke.util.FunctionalFrequencyUtil.a;
                    com.yunke.repository.entity.FunctionalFrequencyType v3_3 = v0_5.p(com.yunke.helper.a0.n().p().a(), p7);
                    int v4_3 = v0_5.v(com.yunke.helper.a0.n().p().a(), p7);
                    String v5_1 = new StringBuilder();
                    v5_1.append("当前微信号：");
                    v5_1.append(p7);
                    v5_1.append("发消息今日剩余：");
                    v5_1.append(v3_3);
                    v5_1.append("   小时剩余 ");
                    v5_1.append(v4_3);
                    com.yunke.util.j.c("RealmStatistic", v5_1.toString());
                    if (v4_3 > 0) {
                        if (v3_3 > null) {
                            v0_5.d(com.yunke.helper.a0.n().p().a(), p7, com.yunke.repository.entity.FunctionalFrequencyType.BATCH_MSG);
                            return 1;
                        } else {
                            com.yunke.helper.task.TaskId.stop(String.format("您已达到 每天最多限制：%s 条", new Object[] {Integer.valueOf(v0_5.u(com.yunke.helper.a0.n().p().a(), new com.yunke.helper.l0()))})));
                            com.yunke.helper.a0.n().p().R("3", "1");
                            return 0;
                        }
                    } else {
                        com.yunke.helper.task.TaskId.stop(String.format("您已达到 每小时最多限制：%s 条", new Object[] {Integer.valueOf(v0_5.u(com.yunke.helper.a0.n().p().a(), new com.yunke.helper.k0()))})));
                        return 0;
                    }
                } else {
                    com.yunke.helper.task.TaskId.get();
                    int vtmp29 = com.yunke.helper.task.data.n.j();
                    if (com.yunke.helper.task.TaskId.get().mExperienceCount <= com.yunke.helper.task.data.n.j()) {
                        com.yunke.helper.task.TaskId.stop("今天的免费体验次数已经达到上限，开通会员可享受更多次数");
                        return 0;
                    } else {
                        return 1;
                    }
                }
            } else {
                com.yunke.helper.task.TaskId.stop("获取微信号失败");
                return 0;
            }
        } else {
            return 1;
        }
    }

    public static boolean g()
    {
        if (!com.yunke.helper.o0.e()) {
            int v0_2 = com.yunke.util.FunctionalFrequencyUtil.a;
            android.content.Context v2_1 = v0_2.u(com.yunke.helper.a0.n().p().a(), new com.yunke.helper.n0());
            com.yunke.repository.entity.FunctionalFrequencyType v4 = com.yunke.repository.entity.FunctionalFrequencyType.SNS_LIKE;
            if (v0_2.w(com.yunke.helper.a0.n().p().a(), v4.name()) > 0) {
                v0_2.d(com.yunke.helper.a0.n().p().a(), v4.name(), v4);
                return 1;
            } else {
                com.yunke.helper.task.TaskId.stop(String.format("您已达到 每天最多限制：%s 条", new Object[] {Integer.valueOf(v2_1)})));
                return 0;
            }
        } else {
            return 1;
        }
    }

    public static void h(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.util.FunctionalFrequencyUtil.a.d(com.yunke.helper.a0.n().p().a(), p3, com.yunke.repository.entity.FunctionalFrequencyType.BATCH_MSG);
            return;
        } else {
            com.yunke.helper.task.TaskId.stop("获取微信号失败");
            return;
        }
    }

    public static boolean i(String p1)
    {
        return com.yunke.helper.o0.j(1, p1);
    }

    public static boolean j(boolean p7, String p8)
    {
        if (!com.yunke.helper.o0.e()) {
            if (!android.text.TextUtils.isEmpty(p8)) {
                com.yunke.util.FunctionalFrequencyUtil v0_2 = com.yunke.util.FunctionalFrequencyUtil.a;
                int v3_3 = v0_2.o(com.yunke.helper.a0.n().p().a(), p8);
                int v4_3 = v0_2.u(com.yunke.helper.a0.n().p().a(), new com.yunke.helper.j0());
                String v5_3 = new StringBuilder();
                v5_3.append("当前微信号：");
                v5_3.append(p8);
                v5_3.append("被动添加好友总数：");
                v5_3.append(v4_3);
                v5_3.append("   今日剩余 ");
                v5_3.append(v3_3);
                com.yunke.util.j.c("RealmStatistic", v5_3.toString());
                if (v3_3 > 0) {
                    if ((p7 == null) || (com.yunke.helper.task.data.b.o > 0)) {
                        if (p7 != null) {
                            com.yunke.helper.task.data.b.c();
                        }
                        v0_2.d(com.yunke.helper.a0.n().p().a(), p8, com.yunke.repository.entity.FunctionalFrequencyType.AUTO_VERIFY);
                        return 1;
                    } else {
                        com.yunke.helper.task.TaskId.stop();
                        return 0;
                    }
                } else {
                    if (p7 != null) {
                        com.yunke.helper.task.TaskId.stop(String.format("您已达到 被动添加好友 每天最多限制：%s 次", new Object[] {Integer.valueOf(v4_3)})));
                        return 0;
                    } else {
                        return 0;
                    }
                }
            } else {
                if (p7 != null) {
                    com.yunke.helper.task.TaskId.stop("获取微信号失败");
                }
                return 0;
            }
        } else {
            return 1;
        }
    }
}
