package com.yunke.helper.script.wework;
public final class WeworkTaskAddFriend {
    public static final com.yunke.helper.script.wework.WeworkTaskAddFriend a;
    public static final int b;

    static WeworkTaskAddFriend()
    {
        com.yunke.helper.script.wework.WeworkTaskAddFriend.a = new com.yunke.helper.script.wework.WeworkTaskAddFriend();
        return;
    }

    private WeworkTaskAddFriend()
    {
        return;
    }

    private final void d()
    {
        if (!this.f()) {
            String v0_2 = com.yunke.rpa.api.By.a;
            v0_2.P0(1000);
            if (v0_2.q("TextView").n0("对方同时使用微信和企业微信").S() != null) {
                com.yunke.util.j.d("对方同时使用微信和企业微信");
                v0_2.g(0, 1);
                v0_2.P0(1000);
            }
            com.yunke.util.j.d("重新添加");
            this.l();
            return;
        } else {
            return;
        }
    }

    private final void e(String p23)
    {
        if (!this.f()) {
            com.yunke.util.j.d("inputAddMessage");
            com.yunke.rpa.api.By v2_2 = com.yunke.rpa.api.By.a;
            int v9 = 0;
            if (v2_2.q("TextView").n0("发消息").P(100) == null) {
                if (v2_2.q("EditText").P(100) == null) {
                    v2_2.P0(3000);
                }
                String v4_5 = v2_2.q("EditText").P(100);
                if ((p23 != null) && ((p23.length() != 0) && (v4_5 != null))) {
                    v4_5.L0(p23, 0, 1);
                    v2_2.P0(1500);
                }
                String v1_12 = v2_2.q("TextView").n0("发送添加邀请").P(100);
                if (v1_12 == null) {
                    v1_12 = v2_2.q("TextView").n0("发送申请").P(100);
                }
                if (v1_12 == null) {
                    com.yunke.util.j.d("添加异常---没有添加按钮");
                    com.yunke.helper.task.TaskId.stop("添加异常结束");
                    return;
                } else {
                    com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---发送添加邀请---");
                    v1_12.r0(0, 1);
                    if (c3.a.d() != null) {
                        com.yunke.helper.a0$i v13_2 = com.yunke.helper.a0.n().p();
                        String v1_21 = c3.a.d().getAddFriendId();
                        if (v1_21 != null) {
                            v9 = v1_21.intValue();
                        }
                        String v16_1;
                        Integer v15_1 = Integer.valueOf(v9);
                        String v1_23 = c3.a.d().getFriendKey();
                        if (v1_23 != null) {
                            v16_1 = v1_23;
                        } else {
                            v16_1 = "";
                        }
                        String v17_1;
                        String v1_25 = c3.a.d().getSecurityFriendKey();
                        if (v1_25 != null) {
                            v17_1 = v1_25;
                        } else {
                            v17_1 = "";
                        }
                        v13_2.V(com.yunke.helper.task.TaskId.get().mTaskKey, v15_1, v16_1, v17_1, "3", c3.a.f(), "", "");
                    }
                    this.m("执行成功");
                    c3.a.j(1);
                    v2_2.P0(1500);
                    this.h(1).i();
                    return;
                }
            } else {
                if (c3.a.d() != null) {
                    long v10_0 = com.yunke.helper.a0.n().p();
                    String v1_5 = c3.a.d().getAddFriendId();
                    if (v1_5 != null) {
                        v9 = v1_5.intValue();
                    }
                    com.yunke.helper.a0$i v13_0;
                    Integer v12_0 = Integer.valueOf(v9);
                    String v1_7 = c3.a.d().getFriendKey();
                    if (v1_7 != null) {
                        v13_0 = v1_7;
                    } else {
                        v13_0 = "";
                    }
                    Integer v14_0;
                    String v1_9 = c3.a.d().getSecurityFriendKey();
                    if (v1_9 != null) {
                        v14_0 = v1_9;
                    } else {
                        v14_0 = "";
                    }
                    v10_0.V(com.yunke.helper.task.TaskId.get().mTaskKey, v12_0, v13_0, v14_0, "4", c3.a.f(), "", "");
                }
                this.m("执行成功");
                com.yunke.helper.accessibility.n.L0();
                v2_2.P0(500);
                this.d();
                return;
            }
        } else {
            return;
        }
    }

    private final void g()
    {
        if (!this.f()) {
            com.yunke.util.j.d("loadingAdd");
            com.yunke.rpa.api.By v0_2 = com.yunke.rpa.api.By.a;
            if (v0_2.q("TextView").n0("查找中").P(1000) == null) {
                String v2_6;
                com.yunke.util.j.d("loadingAdd--11111");
                String v2_5 = v0_2.q("TextView").r0("网络查找手机").P(100);
                if (v2_5 == null) {
                    v2_6 = 0;
                } else {
                    v2_5.r0(0, 1);
                    com.yunke.helper.script.wework.WeworkTaskAddFriend.a.g();
                    v2_6 = kotlin.Unit.INSTANCE;
                }
                if (v2_6 == null) {
                    String v2_10 = v0_2.q("TextView").n0("该用户不存在").P(50);
                    String v1_4 = v0_2.q("TextView").n0("操作异常，暂无法使用").P(50);
                    if ((v2_10 == null) && (v1_4 == null)) {
                        this.a();
                        return;
                    } else {
                        com.yunke.util.j.d("查找异常，上传数据");
                        if (c3.a.d() != null) {
                            String v1_12;
                            com.yunke.helper.a0$i v5_2 = com.yunke.helper.a0.n().p();
                            String v1_11 = c3.a.d().getAddFriendId();
                            if (v1_11 != null) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "AddFriendMem.getEntity().addFriendId ?: 0");
                                v1_12 = v1_11.intValue();
                            } else {
                                v1_12 = 0;
                            }
                            Integer v7_2 = Integer.valueOf(v1_12);
                            String v1_14 = c3.a.d().getFriendKey();
                            if (v1_14 != null) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "AddFriendMem.getEntity().friendKey ?: \"\"");
                            } else {
                                v1_14 = "";
                            }
                            String v9_2 = c3.a.d().getSecurityFriendKey();
                            if (v9_2 != null) {
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "AddFriendMem.getEntity().securityFriendKey ?: \"\"");
                            } else {
                                v9_2 = "";
                            }
                            String v2_12;
                            if (v2_10 == null) {
                                v2_12 = "5";
                            } else {
                                v2_12 = "1";
                            }
                            v5_2.V(com.yunke.helper.task.TaskId.get().mTaskKey, v7_2, v1_14, v9_2, v2_12, c3.a.f(), "", "");
                        }
                        this.m("当前数据无效");
                        v0_2.g(0, 1);
                        this.l();
                    }
                }
            } else {
                com.yunke.util.j.d("loading != null");
                v0_2.P0(1000);
                this.g();
                return;
            }
        }
        return;
    }

    private final void h(int p7)
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        boolean v4_0 = 0;
        int v1_1 = com.yunke.rpa.uni.BySelector.G(v0.n(0, 0, 150, 300).m("TextView"), 0, 1, 0);
        if (v1_1 != 0) {
            v4_0 = Integer.valueOf(v1_1.size());
        }
        long v3_2 = new StringBuilder();
        v3_2.append("---find---");
        v3_2.append(v4_0);
        v3_2.append("----count---");
        v3_2.append(p7);
        com.yunke.util.j.d(v3_2.toString());
        if ((v1_1 == 0) || ((v1_1.isEmpty()) || ((v1_1.size() != 1) || (p7 >= 20)))) {
            com.yunke.util.j.d("还在发送中");
            if (p7 < 20) {
                v0.P0(1000);
                this.h((p7 + 1));
                return;
            } else {
                com.yunke.util.j.d("次数达到上限，当做发送成功");
                return;
            }
        } else {
            com.yunke.util.j.d("成功发送了");
            return;
        }
    }

    private final void l()
    {
        com.yunke.rpa.api.By v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("---searchPhone--");
        if (!this.f()) {
            int v1_11 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v2_5 = v1_11.q("EditText").P(1000);
            if (v2_5 == null) {
                v2_5 = v1_11.q("android.widget.SearchView").w("搜索框").P(1000);
            }
            if (v2_5 == null) {
                com.yunke.util.j.c("wxz", "111111-----");
                com.yunke.helper.task.TaskId.stop();
                return;
            } else {
                com.yunke.util.j.c("wxz", "当前输入框界面");
                int v6_3 = c3.a.e();
                c3.a.j(0);
                c3.a.k(0);
                if ((v6_3 == 0) || (android.text.TextUtils.isEmpty(v6_3.getFriendKey()))) {
                    com.yunke.helper.script.util.WeworkScriptUtil.U(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 1, 0);
                    v1_11.P0(2000);
                    com.yunke.util.j.c("wxz", "22222-----");
                    com.yunke.helper.task.TaskId.stop();
                    return;
                } else {
                    int v1_9 = v6_3.getFriendKey();
                    int v11_5 = new StringBuilder();
                    v11_5.append("--entity--");
                    v11_5.append(v1_9);
                    v0_0.c(v11_5.toString());
                    this.o();
                    com.yunke.rpa.api.By v0_5 = v6_3.getFriendKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "entity.friendKey");
                    int v1_14 = (v0_5.length() - 1);
                    int v6_1 = 0;
                    int v11_1 = 0;
                    while (v6_1 <= v1_14) {
                        int v12_1;
                        if (v11_1 != 0) {
                            v12_1 = v1_14;
                        } else {
                            v12_1 = v6_1;
                        }
                        int v12_4;
                        if (kotlin.jvm.internal.Intrinsics.compare(v0_5.charAt(v12_1), 32) > 0) {
                            v12_4 = 0;
                        } else {
                            v12_4 = 1;
                        }
                        if (v11_1 != 0) {
                            if (v12_4 == 0) {
                                break;
                            }
                            v1_14--;
                        } else {
                            if (v12_4 != 0) {
                                v6_1++;
                            } else {
                                v11_1 = 1;
                            }
                        }
                    }
                    com.yunke.rpa.api.By v0_7 = v0_5.subSequence(v6_1, (v1_14 + 1)).toString();
                    int v1_17 = new StringBuilder();
                    v1_17.append("trim:  ");
                    v1_17.append(v0_7);
                    com.yunke.util.j.d(v1_17.toString());
                    v2_5.L0(v0_7, 0, 1);
                    com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
                    v0_1.P0(1500);
                    com.yunke.rpa.uni.UiObject v2_2 = v0_1.q("TextView").r0("网络查找手机").P(100);
                    if (v2_2 == null) {
                        v0_1.P0(2000);
                        v2_2 = v0_1.q("TextView").r0("网络查找手机").P(100);
                    }
                    if (v2_2 == null) {
                        v0_1.P0(2000);
                        v2_2 = v0_1.q("TextView").r0("网络查找手机").P(100);
                    }
                    if (v2_2 == null) {
                        com.yunke.util.j.c("wxz", "找不到网络查找手机/邮箱");
                        v0_1.g(0, 1);
                        v0_1.P0(1000);
                        this.b();
                        this.l();
                        return;
                    } else {
                        com.yunke.util.j.d("textView != null");
                        com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---网络查找手机/邮箱---");
                        v2_2.r0(0, 1);
                        v0_1.P0(1000);
                        this.g();
                        return;
                    }
                }
            }
        } else {
            return;
        }
    }

    private final void n()
    {
        if (!this.f()) {
            long v0_20 = c3.a.d().getRemark();
            boolean v1_3 = "";
            if (v0_20 == 0) {
                v0_20 = "";
            }
            String v2_3 = c3.a.d().getFriendCompany();
            if (v2_3 == null) {
                v2_3 = "";
            }
            String v3_1 = c3.a.d().getFriendPhone();
            if (v3_1 == null) {
                v3_1 = "";
            }
            com.yunke.rpa.api.By v4_1 = c3.a.d().getDetail();
            if (v4_1 != null) {
                v1_3 = v4_1;
            }
            if ((!android.text.TextUtils.isEmpty(v0_20)) || ((!android.text.TextUtils.isEmpty(v2_3)) || ((!android.text.TextUtils.isEmpty(v3_1)) || (!android.text.TextUtils.isEmpty(v1_3))))) {
                com.yunke.rpa.api.By v4_6 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.uni.UiObject v10_2 = v4_6.q("TextView").n0("设置备注和描述").P(100);
                if (v10_2 == null) {
                    v10_2 = v4_6.q("TextView").n0("描述").P(100);
                }
                if (v10_2 == null) {
                    com.yunke.util.j.d("没有找到备注和描述");
                } else {
                    v10_2.r0(0, 1);
                }
            }
            com.yunke.rpa.api.By v4_10 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.uni.UiObject v10_6 = v4_10.q("TextView").n0("备注名").P(100);
            com.yunke.rpa.uni.UiObject v11_4 = v4_10.q("TextView").n0("企业").P(100);
            com.yunke.rpa.uni.UiObject v12_3 = v4_10.q("TextView").n0("名片或相关图片").P(100);
            com.yunke.rpa.uni.UiObject v13_3 = v4_10.q("TextView").n0("添加电话号码").P(100);
            if (v13_3 == null) {
                v13_3 = v4_10.R0("添加电话号码").P(100);
            }
            if ((v10_6 != null) && (!android.text.TextUtils.isEmpty(v0_20))) {
                com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.x(v10_6, "android.widget.EditText"), v0_20);
                v4_10.P0(1500);
            }
            if ((v11_4 != null) && (!android.text.TextUtils.isEmpty(v2_3))) {
                com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.x(v11_4, "android.widget.EditText"), v2_3);
                v4_10.P0(1500);
            }
            long v0_3;
            if (v13_3 == null) {
                v0_3 = 0;
            } else {
                v0_3 = 1;
            }
            String v2_2 = new StringBuilder();
            v2_2.append("---电话---");
            v2_2.append(v0_3);
            v2_2.append("------");
            v2_2.append(v3_1);
            com.yunke.util.j.d(v2_2.toString());
            if ((v13_3 != null) && (!android.text.TextUtils.isEmpty(v3_1))) {
                com.yunke.util.j.d("---电话---11111");
                long v0_8 = com.yunke.helper.accessibility.n.v(v13_3, "android.widget.EditText");
                com.yunke.util.j.d("---电话---22222---");
                if ((v0_8 == 0) || (!android.text.TextUtils.equals(v0_8.getText(), v3_1))) {
                    com.yunke.util.j.d("---电话---33333---");
                    v13_3.L0(v3_1, 0, 1);
                    v4_10.P0(1500);
                }
                com.yunke.util.j.d("---电话---44444---");
            }
            if ((v12_3 != null) && (!android.text.TextUtils.isEmpty(v1_3))) {
                com.yunke.helper.accessibility.n.C1(com.yunke.helper.accessibility.n.v(v12_3, "android.widget.EditText"), v1_3);
                v4_10.P0(1500);
            }
            long v0_17 = v4_10.q("TextView").n0("保存").P(100);
            if ((v0_17 == 0) || (!v0_17.isClickable())) {
                com.yunke.helper.accessibility.n.L0();
            } else {
                v0_17.r0(0, 1);
            }
            c3.a.k(1);
            v4_10.P0(1000);
            this.i();
            return;
        } else {
            return;
        }
    }

    private final void o()
    {
        if (kotlin.jvm.internal.Intrinsics.areEqual("1", c3.a.c())) {
            com.yunke.util.j.d("开启遮挡哦哦哦哦哦哦");
            if (com.yunke.helper.a0.n().p().W("function_cover_phone_jd")) {
                com.yunke.util.j.d("遮挡已经启动");
            } else {
                com.yunke.util.j.d("zh遮挡没有启动");
                com.yunke.helper.a0.n().p().T(1);
                com.yunke.rpa.api.By.a.P0(500);
                return;
            }
        }
        return;
    }

    public final void a()
    {
        if (!this.f()) {
            com.yunke.util.j.d("clickAddFriendBtn");
            if (!com.yunke.helper.task.wework.b.E()) {
                if (!com.yunke.helper.task.wework.b.H()) {
                    com.yunke.util.j.d("---clickAddFriendBtn--异常结束");
                    com.yunke.helper.task.TaskId.stop("异常结束");
                    return;
                } else {
                    com.yunke.util.j.d("对方同时使用微信和企业微信");
                    com.yunke.rpa.api.By v2 = com.yunke.rpa.api.By.a;
                    boolean v0_6 = v2.q("TextView").n0("对方同时使用微信和企业微信").P(100);
                    if (v0_6) {
                        com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---对方同时使用微信和企业微信---");
                        v2.P0(1500);
                        com.yunke.util.j.d("点击notice 下面的第一个 item");
                        long v3_7 = new android.graphics.Rect();
                        v0_6.getBoundsInScreen(v3_7);
                        v2.s0((v3_7.left + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 50)), (v3_7.bottom + com.yunke.common.utils.e0.a(com.yunke.helper.a0.n().p().a(), 80)), 0, 1);
                        v2.P0(1000);
                        if (com.yunke.helper.task.wework.b.E()) {
                            com.yunke.util.j.d("当前个人信息界面");
                            this.i();
                        }
                    }
                }
            } else {
                com.yunke.util.j.d("当前个人信息界面");
                this.i();
                return;
            }
        }
        return;
    }

    public final boolean b()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_1 = v0.q("TextView").n0("搜索客户手机号添加").P(1000);
        if (v2_1 == null) {
            v2_1 = v0.q("TextView").n0("搜索手机号添加").P(1000);
        }
        if (v2_1 == null) {
            return 0;
        } else {
            com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---搜索客户手机号添加---");
            v2_1.r0(0, 1);
            v0.P0(1500);
            return 1;
        }
    }

    public final boolean c()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        v0.P0(1000);
        com.yunke.rpa.uni.UiObject v3_2 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        String v4_3 = v3_2.w("消息");
        if (v4_3 != null) {
            v4_3.r0(0, 1);
        }
        com.yunke.rpa.uni.UiObject v3_1;
        v0.P0(2000);
        com.yunke.rpa.uni.UiObject v3_0 = v3_2.J();
        if (v3_0 == null) {
            v3_1 = 0;
        } else {
            v3_0.r0(0, 1);
            v3_1 = kotlin.Unit.INSTANCE;
        }
        if (v3_1 != null) {
            v0.P0(1000);
            long v1_3 = v0.q("ListView").P(100);
            if (v1_3 != 0) {
                com.yunke.rpa.uni.UiObject v3_5 = v1_3.N(v0.q("TextView").r0("添加"));
                if (v3_5 == null) {
                    com.yunke.util.j.c("wxz", "viewOne == null--加微信");
                    v3_5 = v1_3.N(v0.q("TextView").n0("加微信"));
                }
                if (v3_5 != null) {
                    com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---添加---");
                    v3_5.r0(0, 1);
                    v0.P0(1500);
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final boolean f()
    {
        if (!com.yunke.helper.script.Script.a.h()) {
            return 0;
        } else {
            com.yunke.helper.task.TaskId.get().mBreak = 1;
            return 1;
        }
    }

    public final void i()
    {
        if (!this.f()) {
            com.yunke.util.j.d("personalInformation");
            int v5 = 0;
            if (!c3.a.g()) {
                String v1_5 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.uni.UiObject v7_2 = v1_5.q("TextView").n0("对方无外部联系人权限，无法添加到通讯录").P(100);
                String v10_2 = v1_5.q("TextView").n0("对方已离职，无法添加").P(100);
                String v11_3 = v1_5.q("TextView").n0("操作异常，暂无法使用").P(100);
                com.yunke.rpa.uni.UiObject v12_0 = "";
                if ((v7_2 == null) && ((v10_2 == null) && (v11_3 == null))) {
                    com.yunke.rpa.uni.UiObject v7_4 = c3.a.d().getRemark();
                    if (v7_4 == null) {
                        v7_4 = "";
                    }
                    String v10_4 = c3.a.d().getFriendCompany();
                    if (v10_4 == null) {
                        v10_4 = "";
                    }
                    String v11_5 = c3.a.d().getFriendPhone();
                    if (v11_5 == null) {
                        v11_5 = "";
                    }
                    com.yunke.helper.a0$i v13_3 = c3.a.d().getDetail();
                    if (v13_3 == null) {
                        v13_3 = "";
                    }
                    if (((!android.text.TextUtils.isEmpty(v7_4)) || ((!android.text.TextUtils.isEmpty(v10_4)) || ((!android.text.TextUtils.isEmpty(v11_5)) || (!android.text.TextUtils.isEmpty(v13_3))))) && (!c3.a.h())) {
                        com.yunke.util.j.d("设置备注和描述");
                        com.yunke.rpa.uni.UiObject v7_12 = v1_5.q("TextView").n0("设置备注和描述").P(100);
                        if (v7_12 == null) {
                            v7_12 = v1_5.q("TextView").n0("描述").P(100);
                        }
                        if (v7_12 != null) {
                            v7_12.r0(0, 1);
                            v1_5.P0(1000);
                            this.n();
                            return;
                        }
                    }
                    com.yunke.util.j.d("----添加----");
                    String v2_1 = v1_5.q("TextView").n0("添加为联系人").P(100);
                    if (v2_1 == null) {
                        if (v1_5.q("TextView").n0("发消息").P(100) != null) {
                            com.yunke.helper.a0$i v13_0 = com.yunke.helper.a0.n().p();
                            String v1_7 = c3.a.d().getAddFriendId();
                            if (v1_7 != null) {
                                v5 = v1_7.intValue();
                            }
                            String v16_0;
                            Integer v15_0 = Integer.valueOf(v5);
                            String v1_9 = c3.a.d().getFriendKey();
                            if (v1_9 != null) {
                                v16_0 = v1_9;
                            } else {
                                v16_0 = "";
                            }
                            String v17_0;
                            String v1_11 = c3.a.d().getSecurityFriendKey();
                            if (v1_11 != null) {
                                v17_0 = v1_11;
                            } else {
                                v17_0 = "";
                            }
                            v13_0.V(com.yunke.helper.task.TaskId.get().mTaskKey, v15_0, v16_0, v17_0, "2", c3.a.f(), "", "");
                            this.m("执行成功，当前已是好友");
                            com.yunke.helper.accessibility.n.L0();
                            this.d();
                        }
                    } else {
                        com.yunke.util.j.d("添加为联系人");
                        com.yunke.util.j.c("wxz", "--WeWorkAddFriendUtil---添加为联系人---");
                        v2_1.r0(0, 1);
                        v1_5.P0(1500);
                        String v1_14 = c3.a.d().getMessage();
                        if (v1_14 != null) {
                            v12_0 = v1_14;
                        }
                        this.e(v12_0).j();
                        return;
                    }
                } else {
                    com.yunke.util.j.d("FFFF异常");
                    if (c3.a.d() != null) {
                        com.yunke.helper.a0$i v13_1 = com.yunke.helper.a0.n().p();
                        String v2_9 = c3.a.d().getAddFriendId();
                        if (v2_9 != null) {
                            v5 = v2_9.intValue();
                        }
                        String v16_1;
                        Integer v15_1 = Integer.valueOf(v5);
                        String v2_11 = c3.a.d().getFriendKey();
                        if (v2_11 != null) {
                            v16_1 = v2_11;
                        } else {
                            v16_1 = "";
                        }
                        String v17_1;
                        String v2_13 = c3.a.d().getSecurityFriendKey();
                        if (v2_13 != null) {
                            v17_1 = v2_13;
                        } else {
                            v17_1 = "";
                        }
                        v13_1.V(com.yunke.helper.task.TaskId.get().mTaskKey, v15_1, v16_1, v17_1, "5", c3.a.f(), "", "");
                    }
                    this.m("当前数据无效");
                    com.yunke.helper.accessibility.n.L0();
                    v1_5.P0(500);
                    com.yunke.helper.accessibility.n.L0();
                    this.d();
                    return;
                }
            } else {
                com.yunke.util.j.d("添加完返回出来的，直接返回");
                String v1_17 = com.yunke.rpa.api.By.a;
                v1_17.P0(1000);
                v1_17.g(0, 1);
                this.d();
                return;
            }
        }
        return;
    }

    public final void j()
    {
        return;
    }

    public final void k()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", c3.a.c())) {
            com.yunke.helper.utils.WindowConsoleLogUtils v0_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            String v1_0 = c3.a.a();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("本次操作将执行");
            v2_1.append(v1_0);
            v2_1.append("个数据");
            v0_3.f(v2_1.toString());
            return;
        } else {
            return;
        }
    }

    public final void m(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "message");
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", c3.a.c())) {
            com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.script.Script.a.n();
            com.yunke.helper.utils.WindowConsoleLogUtils v1_0 = c3.a.b();
            String v3_1 = new StringBuilder();
            v3_1.append("--ss--");
            v3_1.append(v1_0);
            v3_1.append("---message--");
            v3_1.append(p6);
            com.yunke.util.j.c(v0_1, v3_1.toString());
            com.yunke.helper.utils.WindowConsoleLogUtils v0_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
            v0_3.a().i("", ((int) c3.a.b()));
            v0_3.a().f(p6);
            return;
        } else {
            return;
        }
    }

    public final String p()
    {
        com.yunke.helper.task.TaskId.get().mBreak = 0;
        com.yunke.util.j.d("startAdd");
        com.yunke.helper.script.util.WeworkScriptUtil.a0(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 1, 0);
        if (!this.f()) {
            String v2_0 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
            boolean v0_3 = com.yunke.helper.utils.AppUtils.a.k(v2_0);
            String v2_2 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append("已装版本：企业微信V");
            v3_2.append(v0_3);
            com.yunke.util.j.a(v2_2, v3_2.toString());
            if (this.c()) {
                if (this.b()) {
                    this.k();
                    this.l();
                } else {
                    return "";
                }
            }
            return "";
        } else {
            return "";
        }
    }
}
