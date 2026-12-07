package com.yunke.helper.script.sendprivatemsg;
public final class XHSScriptSendPrivateMsgNew {
    public static final com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew a;
    private static String b;
    private static java.util.List c;
    private static java.util.List d;
    private static int e;
    public static final int f;

    static XHSScriptSendPrivateMsgNew()
    {
        com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.a = new com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew();
        com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.b = "";
        com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.c = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.d = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.f = 8;
        return;
    }

    private XHSScriptSendPrivateMsgNew()
    {
        return;
    }

    private final boolean A()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        com.yunke.rpa.uni.UiObject v0_6 = com.yunke.rpa.api.By.a;
        boolean v1_2 = v0_6.z("首页").m("android.view.ViewGroup").w0(1).P(200);
        if (v1_2) {
            if ((!v1_2.isClickable()) || (!v1_2.isEnabled())) {
                com.yunke.rpa.uni.UiObject.s0(v1_2, 0, 0, 2, 0);
            } else {
                com.yunke.rpa.uni.UiObject.u(v1_2, 0, 0, 2, 0);
            }
            v0_6.P0(1000);
            com.yunke.rpa.uni.UiObject v0_5 = v0_6.q("android.widget.Button").v("搜索").w0(1).P(2000);
            if (v0_5 != null) {
                if ((!v0_5.isClickable()) || (!v0_5.isEnabled())) {
                    com.yunke.rpa.uni.UiObject.s0(v0_5, 0, 0, 2, 0);
                } else {
                    com.yunke.rpa.uni.UiObject.u(v0_5, 0, 0, 2, 0);
                }
                return 1;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final String a()
    {
        if (!this.c()) {
            String v0_1 = com.yunke.rpa.api.By.a;
            int v1_0 = v0_1.q("android.widget.EditText").w0(1).P(2000);
            if (v1_0 != 0) {
                long v4_2 = ((com.yunke.repository.model.TokerExecuteUserModel) com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.d.get(0));
                com.yunke.helper.script.Script v6 = com.yunke.helper.script.Script.a;
                com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew v7_0 = v6.n();
                String v8_1 = new StringBuilder();
                v8_1.append("查询内容");
                v8_1.append(v4_2);
                com.yunke.util.j.a(v7_0, v8_1.toString());
                v1_0.K0(v4_2.getThirdUserId(), 0);
                v0_1.P0(2000);
                if (this.i(5, "android.widget.Button", "搜索")) {
                    long v4_5 = this.g();
                    if (v4_5 != 0) {
                        String v5_1 = v6.n();
                        com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew v7_2 = new StringBuilder();
                        v7_2.append("getHorizontalScrollView未找到---");
                        v7_2.append(v4_5);
                        com.yunke.util.j.a(v5_1, v7_2.toString());
                        v0_1.P0(1000);
                        com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew v7_3 = com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.a;
                        if (!v7_3.i(5, "android.widget.Button", "搜索")) {
                            com.yunke.util.j.a(v6.n(), "搜索---11---111");
                        }
                        v0_1.P0(1000);
                        String v0_2 = v7_3.g();
                        if (v0_2 != null) {
                            int v1_6 = v6.n();
                            String v2_5 = new StringBuilder();
                            v2_5.append("getHorizontalScrollView未找到22222---");
                            v2_5.append(v0_2);
                            com.yunke.util.j.a(v1_6, v2_5.toString());
                            if ((!v7_3.i(3, "android.widget.TextView", "用户")) && (!v7_3.i(3, "android.widget.TextView", "账号"))) {
                                return "找不到用户";
                            }
                        }
                    }
                    com.yunke.util.j.a(v6.n(), "addEditViewMsg----正常，准备下一步");
                    return 0;
                } else {
                    return "未找到搜索框";
                }
            } else {
                return "暂未找到输入框";
            }
        } else {
            return "任务中断";
        }
    }

    private final boolean b(String p10)
    {
        if ((!this.c()) && (p10 != null)) {
            com.yunke.rpa.api.By v0_1 = com.yunke.rpa.api.By.a;
            int v2_1 = v0_1.q("android.widget.EditText").w0(1).P(2000);
            if (v2_1 != 0) {
                com.yunke.rpa.uni.UiObject v10_6;
                kotlin.Unit v6_1 = com.yunke.helper.script.Script.a.n();
                com.yunke.rpa.uni.BySelector v7_1 = new StringBuilder();
                v7_1.append("查询内容");
                v7_1.append(p10);
                com.yunke.util.j.a(v6_1, v7_1.toString());
                v2_1.K0(p10, 0);
                v0_1.P0(2000);
                com.yunke.rpa.uni.UiObject v10_5 = v0_1.q("android.widget.Button").n0("搜索").w0(1).P(1000);
                kotlin.Unit v6_2 = 0;
                if (v10_5 == null) {
                    v10_6 = 0;
                } else {
                    com.yunke.rpa.uni.UiObject.u(v10_5, 0, 0, 2, 0);
                    v0_1.P0(1000);
                    v10_6 = kotlin.Unit.INSTANCE;
                }
                if (v10_6 != null) {
                    com.yunke.rpa.uni.UiObject v10_10 = v0_1.q("android.widget.HorizontalScrollView").w0(1).P(1000);
                    if (v10_10 != null) {
                        com.yunke.rpa.uni.UiObject v10_11 = v10_10.N(v0_1.q("android.widget.TextView").n0("用户").w0(1));
                        if (v10_11 != null) {
                            com.yunke.rpa.uni.UiObject.s0(v10_11, 0, 0, 2, 0);
                            v0_1.P0(1000);
                            v6_2 = kotlin.Unit.INSTANCE;
                        }
                        if (v6_2 != null) {
                            v6_2 = kotlin.Unit.INSTANCE;
                        } else {
                            return 0;
                        }
                    }
                    if (v6_2 != null) {
                        return 1;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean c()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.e;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.e = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final boolean d(int p21)
    {
        int v11_6;
        boolean v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(2000);
        int v3_0 = v0_0.q("TextView").n0("全部").P(1000);
        int v7_2 = com.yunke.helper.script.Script.a;
        int v8_0 = v7_2.n();
        if (v3_0 == 0) {
            v11_6 = 0;
        } else {
            v11_6 = 1;
        }
        int v12_5 = new StringBuilder();
        v12_5.append("全部");
        v12_5.append(v11_6);
        com.yunke.util.j.a(v8_0, v12_5.toString());
        if (v3_0 != 0) {
            com.yunke.rpa.uni.UiObject.s0(v3_0, 0, 0, 2, 0);
            v0_0.P0(2000);
            this.k();
            v0_0.P0(1000);
        }
        if (!this.c()) {
            int v3_9;
            com.yunke.rpa.uni.UiObject v1_1 = v0_0.q("androidx.viewpager.widget.ViewPager").w0(1).P(2000);
            int v2_1 = v7_2.n();
            if (v1_1 != null) {
                v3_9 = 0;
            } else {
                v3_9 = 1;
            }
            int v11_8 = new StringBuilder();
            v11_8.append("vpNode");
            v11_8.append(v3_9);
            com.yunke.util.j.a(v2_1, v11_8.toString());
            if (v1_1 != null) {
                boolean v0_4 = v1_1.N(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                if (v0_4) {
                    com.yunke.rpa.uni.UiObject v1_2 = v0_4.p();
                    int v2_3 = v7_2.n();
                    int v3_13 = new StringBuilder();
                    v3_13.append("recyclerView");
                    v3_13.append(0);
                    v3_13.append("---size");
                    v3_13.append(v1_2);
                    com.yunke.util.j.a(v2_3, v3_13.toString());
                    if (v1_2 != null) {
                        if (p21 <= v1_2) {
                            v1_2 = p21;
                        }
                        int v2_0 = 0;
                        while (v2_0 < v1_2) {
                            int v3_1 = v0_4.o(v2_0);
                            if (v3_1 != 0) {
                                com.yunke.rpa.api.By v13 = com.yunke.rpa.api.By.a;
                                com.yunke.rpa.api.By.t0(v13, (v3_1.l().right - ((v3_1.l().right - v3_1.l().left) / 25)), (v3_1.l().top + ((v3_1.l().bottom - v3_1.l().top) / 25)), 0, 0, 8, 0);
                                v13.P0(1000);
                                v2_0++;
                            } else {
                                return 0;
                            }
                        }
                        String v6_0;
                        boolean v0_5 = com.yunke.rpa.api.By.a;
                        com.yunke.rpa.uni.UiObject v1_6 = v0_5.S0("发送").w0(1).P(3000);
                        String v5_2 = com.yunke.helper.script.Script.a.n();
                        if (v1_6 != null) {
                            v6_0 = 0;
                        } else {
                            v6_0 = 1;
                        }
                        com.yunke.util.j.a(v5_2, String.valueOf(v6_0));
                        if (v1_6 == null) {
                            com.yunke.rpa.api.By.h(v0_5, 0, 0, 2, 0);
                        } else {
                            com.yunke.rpa.uni.UiObject.s0(v1_6, 0, 0, 2, 0);
                            v0_5.P0(3000);
                        }
                        if (!this.c()) {
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final boolean e(com.yunke.rpa.uni.UiObject p13, String p14, com.yunke.repository.db.table.AggregateChatModel p15)
    {
        com.yunke.helper.script.Script v0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0.n(), "-----clickItemAndSendMessage----");
        com.yunke.rpa.uni.UiObject.s0(p13, 0, 0, 2, 0);
        com.yunke.util.j.a(v0.n(), "点击item");
        if (!this.c()) {
            String v13_3 = com.yunke.rpa.api.By.a;
            v13_3.P0(2000);
            String v6_3 = v13_3.R0("关注").w0(1).P(1000);
            if (v6_3 != null) {
                com.yunke.util.j.a(v0.n(), "点击了关注");
                com.yunke.rpa.uni.UiObject.u(v6_3, 0, 0, 2, 0);
                v13_3.P0(1000);
                if (v13_3.q("android.widget.TextView").n0("不再提醒").P(2000) != null) {
                    com.yunke.rpa.api.By.h(v13_3, 0, 0, 2, 0);
                    v13_3.P0(1000);
                    com.yunke.util.j.a(v0.n(), "不再提醒");
                }
            }
            String v6_7;
            String v4_4 = this.j();
            String v5 = v0.n();
            if (v4_4 != null) {
                v6_7 = 0;
            } else {
                v6_7 = 1;
            }
            com.yunke.util.j.a(v5, String.valueOf(v6_7));
            if (v4_4 != null) {
                com.yunke.rpa.uni.UiObject.u(v4_4, 0, 0, 2, 0);
                v13_3.P0(1000);
                if (!this.u(p14)) {
                    return 0;
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("私信发送完成");
                    com.yunke.util.j.a(v0.n(), "私信发送完成");
                    this.f(p15);
                    this.p(p15);
                    return 1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final java.util.List h(java.util.List p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            com.yunke.repository.db.model.MsgContent v1_0 = ((com.yunke.repository.db.model.MsgContent) v5_1.next());
            if ((!android.text.TextUtils.isEmpty(v1_0.getAnswer())) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_0.getAnswerType(), "1"))) {
                v0_1.add(v1_0);
            }
        }
        return v0_1;
    }

    private final com.yunke.rpa.uni.UiObject j()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_3 = v0_0.q("android.widget.TextView").w0(1).n0("私信").P(3000);
        if (v1_3 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--111");
            v1_3 = v0_0.q("android.widget.ImageView").w0(1).v("发消息").P(1000);
        }
        if (v1_3 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--222");
            v1_3 = v0_0.q("android.widget.ImageView").w0(1).v("发私信").P(1000);
        }
        if (v1_3 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--333");
            v1_3 = v0_0.q("android.widget.Button").w0(1).n0("发私信").P(1000);
        }
        if (v1_3 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--444");
            v1_3 = v0_0.R0("发消息").w0(1).P(1000);
        }
        if (v1_3 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--555");
            v1_3 = v0_0.R0("发私信").w0(1).P(1000);
        }
        if (v1_3 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--666");
            v1_3 = v0_0.R0("私信").w0(1).P(1000);
        }
        if (v1_3 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--777");
            v1_3 = v0_0.z("发消息").w0(1).P(1000);
        }
        if (v1_3 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--888");
            v1_3 = v0_0.z("发私信").w0(1).P(1000);
        }
        if (v1_3 == null) {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--999");
            v1_3 = v0_0.z("私信").w0(1).P(1000);
        }
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---getSendView--101010");
        return v1_3;
    }

    private final boolean k()
    {
        int v1_0 = 0;
        while (v1_0 < 5) {
            int v9;
            com.yunke.rpa.api.By v2_2 = com.yunke.rpa.api.By.a;
            long v6_0 = com.yunke.common.b.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "getSaveDownFile()");
            long v6_3 = v2_2.R0(v6_0).m("TextView").P(1000);
            String v7_4 = com.yunke.helper.script.Script.a.n();
            String v8_0 = com.yunke.common.b.b();
            if (v6_3 != 0) {
                v9 = 0;
            } else {
                v9 = 1;
            }
            StringBuilder v10_1 = new StringBuilder();
            v10_1.append(v8_0);
            v10_1.append(v9);
            com.yunke.util.j.a(v7_4, v10_1.toString());
            if (v6_3 != 0) {
                com.yunke.rpa.uni.UiObject.s0(v6_3, 0, 0, 2, 0);
                int v1_1 = 1;
            } else {
                this.s();
                v2_2.P0(1500);
                v1_0++;
            }
            if (v1_1 == 0) {
                com.yunke.rpa.api.By v2_1 = com.yunke.rpa.api.By.a;
                com.yunke.rpa.api.By.h(v2_1, 0, 0, 2, 0);
                com.yunke.rpa.api.By.Q0(v2_1, 0, 1, 0);
            }
            return v1_1;
        }
        v1_1 = 0;
    }

    private final com.yunke.rpa.uni.UiObject l(String p7)
    {
        String v0_4 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.V0("小红书号"), 0, 1, 0);
        if (v0_4 != null) {
            String v0_1 = v0_4.iterator();
            while (v0_1.hasNext()) {
                com.yunke.rpa.uni.UiObject v2_2 = ((com.yunke.rpa.uni.UiObject) v0_1.next());
                if ((v2_2.Q0().length() > 0) && (kotlin.text.StringsKt.endsWith$default(v2_2.Q0(), p7, 0, 2, 0))) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "当前可以匹配到，直接当做正确");
                    return v2_2;
                }
            }
        }
        return 0;
    }

    private final void m()
    {
        com.yunke.helper.script.util.WeworkScriptUtil v0 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        v0.l();
        com.yunke.rpa.api.By.a.P0(2000);
        v0.s();
        return;
    }

    private final boolean n(com.yunke.repository.db.table.AggregateChatModel p11, String p12, com.yunke.repository.model.TokerExecuteUserModel p13)
    {
        if (!android.text.TextUtils.isEmpty(p13.getNickName())) {
            int v2 = 1;
            if (com.yunke.helper.script.XhsExtensionGuestScript.v0(com.yunke.helper.script.XhsExtensionGuestScript.a, 0, 1, 0)) {
                com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew v0_2 = com.yunke.rpa.api.By.a;
                long v4_4 = v0_2.q("android.view.ViewGroup").z("消息").w0(1).P(1000);
                if (v4_4 != 0) {
                    com.yunke.rpa.uni.UiObject.s0(v4_4, 0, 0, 2, 0);
                    v0_2.P0(1000);
                    long v4_9 = com.yunke.rpa.uni.BySelector.G(v0_2.n((com.blankj.utilcode.util.g1.d() / 2), 0, com.blankj.utilcode.util.g1.d(), (com.blankj.utilcode.util.g1.c() / 5)).m("android.widget.ImageView"), 0, 1, 0);
                    if ((v4_9 != 0) && (!v4_9.isEmpty())) {
                        com.yunke.rpa.uni.UiObject.s0(((com.yunke.rpa.uni.UiObject) v4_9.get(0)), 0, 0, 2, 0);
                        v0_2.P0(1000);
                        long v4_15 = v0_2.q("android.widget.EditText").w0(1).P(2000);
                        if (v4_15 != 0) {
                            String v5_4 = com.yunke.helper.script.Script.a.n();
                            String v6_0 = p13.getNickName();
                            StringBuilder v7_2 = new StringBuilder();
                            v7_2.append("查询内容");
                            v7_2.append(v6_0);
                            com.yunke.util.j.a(v5_4, v7_2.toString());
                            v4_15.K0(p13.getNickName(), 0);
                            v0_2.P0(1500);
                            com.yunke.rpa.uni.UiObject v13_4 = com.yunke.rpa.uni.BySelector.Q(v0_2.q("android.widget.TextView").n0(p13.getNickName()).w0(v2), 0, v2, 0);
                            if (v13_4 != null) {
                                return com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.a.e(v13_4, p12, p11);
                            }
                        } else {
                            return 0;
                        }
                    }
                    return 0;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean o(com.yunke.repository.db.table.AggregateChatModel p17, String p18)
    {
        com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew v3_12 = com.yunke.rpa.api.By.a;
        int v5_6 = 1;
        String v4_1 = v3_12.q("androidx.viewpager.widget.ViewPager").w0(1).P(3000);
        if (v4_1 != null) {
            int v6_7;
            if (v3_12.V0("小红书号").P(100) == null) {
                v6_7 = 0;
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "当前存在小红书账号");
                v6_7 = kotlin.Unit.INSTANCE;
            }
            if (v6_7 == 0) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "当前不存在小红书账号，休息一下");
                v3_12.P0(2000);
            }
            int v6_12 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v6_12.n(), "start--000");
            java.util.ArrayList v10_0 = v4_1.I(v3_12.q("androidx.recyclerview.widget.RecyclerView").w0(1));
            int v11_9 = v6_12.n();
            boolean v12_8 = v10_0.size();
            String v13_5 = new StringBuilder();
            v13_5.append("start--111---rvViewList--");
            v13_5.append(v12_8);
            com.yunke.util.j.a(v11_9, v13_5.toString());
            if (v10_0.isEmpty()) {
                com.yunke.util.j.a(v6_12.n(), "start--111---rvViewList.isEmpty()");
                v3_12.P0(500);
                v4_1.refresh();
                v3_12.P0(500);
                v10_0 = v4_1.I(v3_12.q("androidx.recyclerview.widget.RecyclerView").w0(1));
                int v8_19 = v6_12.n();
                int v11_12 = v10_0.size();
                boolean v12_11 = new StringBuilder();
                v12_11.append("start--222---rvViewList--");
                v12_11.append(v11_12);
                com.yunke.util.j.a(v8_19, v12_11.toString());
                if (v10_0.isEmpty()) {
                    com.yunke.util.j.a(v6_12.n(), "查找失败，直接用小红书账号查找");
                    int v8_0 = p17.getCusWxId();
                    if (v8_0 == 0) {
                        v8_0 = "";
                    }
                    int v8_1 = this.l(v8_0);
                    if (v8_1 != 0) {
                        com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew v3_8 = v8_1.u0();
                        if ((!v8_1.isClickable()) && ((v3_8 != null) && (v3_8.isClickable()))) {
                            com.yunke.util.j.a(v6_12.n(), "如果当前tv不能被点击，那么传递他的父布局");
                            v8_1 = v3_8;
                        }
                        return com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.a.e(v8_1, p18, p17);
                    }
                }
            }
            if (v10_0.isEmpty()) {
                v10_0 = v4_1.I(v3_12.q("android.widget.ScrollView").w0(1));
                com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew v3_2 = v6_12.n();
                String v4_0 = v10_0.size();
                int v8_5 = new StringBuilder();
                v8_5.append("小红书号查找失败，使用ScrollView------");
                v8_5.append(v4_0);
                com.yunke.util.j.a(v3_2, v8_5.toString());
            }
            com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew v3_5;
            if (v10_0.size() != 1) {
                if (v10_0.size() <= 1) {
                    v3_5 = 0;
                } else {
                    v3_5 = ((com.yunke.rpa.uni.UiObject) v10_0.get(1));
                }
            } else {
                v3_5 = ((com.yunke.rpa.uni.UiObject) v10_0.get(0));
            }
            com.yunke.util.j.a(v6_12.n(), "start--222");
            if (v3_5 != null) {
                com.yunke.util.j.a(v6_12.n(), "start--333");
                String v4_5 = v3_5.p();
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备查询好友");
                int v6_5 = 0;
                while (v6_5 < v4_5) {
                    if (!this.c()) {
                        int v8_10 = v3_5.o(v6_5);
                        if (v8_10 != 0) {
                            java.util.ArrayList v10_2 = new java.util.ArrayList();
                            int v11_4 = v8_10.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(v5_6));
                            boolean v12_1 = v11_4.size();
                            String v13_0 = 0;
                            while (v13_0 < v12_1) {
                                v10_2.add(((com.yunke.rpa.uni.UiObject) v11_4.get(v13_0)).Q0());
                                v13_0++;
                            }
                            if (v10_2.size() != 0) {
                                int v11_8;
                                if (!v10_2.isEmpty()) {
                                    int v11_7 = v10_2.iterator();
                                    while (v11_7.hasNext()) {
                                        boolean v12_4 = ((String) v11_7.next());
                                        String v13_1 = p17.getCusWxId();
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v13_1);
                                        if (kotlin.text.StringsKt.contains$default(v12_4, v13_1, 0, 2, 0)) {
                                            v11_8 = v5_6;
                                        }
                                    }
                                    v11_8 = 0;
                                }
                                boolean v12_7 = kotlin.collections.CollectionsKt.contains(v10_2, p17.getCusNickName());
                                String v13_3 = com.yunke.helper.script.Script.a.n();
                                int v14_1 = p17.getCusWxId();
                                StringBuilder v15_1 = new StringBuilder();
                                v15_1.append("TextView");
                                v15_1.append(v10_2);
                                v15_1.append("--");
                                v15_1.append(v11_8);
                                v15_1.append("---");
                                v15_1.append(v12_7);
                                v15_1.append("-");
                                v15_1.append(v14_1);
                                com.yunke.util.j.a(v13_3, v15_1.toString());
                                if ((v11_8 != 0) && (v12_7)) {
                                    return this.e(v8_10, p18, p17);
                                } else {
                                    if (v6_5 == (v4_5 - 1)) {
                                        break;
                                    }
                                }
                            } else {
                                if (v6_5 == (v4_5 - 1)) {
                                    break;
                                }
                            }
                        }
                        v6_5++;
                        v5_6 = 1;
                    } else {
                        return 0;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            v3_12.P0(1000);
            boolean v1_5 = v3_12.V0("小红书号").P(100);
            if (v1_5) {
                String v2_2 = com.yunke.helper.script.Script.a.n();
                boolean v1_6 = v1_5.getText();
                com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew v3_11 = new StringBuilder();
                v3_11.append("当前存在小红书账号-----");
                v3_11.append(v1_6);
                com.yunke.util.j.a(v2_2, v3_11.toString());
            }
            return 0;
        }
    }

    private final boolean q(String p5, com.yunke.repository.db.table.AggregateChatModel p6)
    {
        if (!this.c()) {
            if (com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.d.size() != 0) {
                String v0_2 = ((com.yunke.repository.model.TokerExecuteUserModel) com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.d.get(0));
                long v2_0 = this.a();
                if (v2_0 == 0) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "1111---2222---3333---4444");
                    com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.d.remove(v0_2);
                    com.yunke.rpa.api.By.a.P0(1000);
                    boolean v1_5 = this.o(p6, p5);
                    if (v1_5) {
                        return v1_5;
                    } else {
                        return this.n(p6, p5, v0_2);
                    }
                } else {
                    boolean v5_3 = com.yunke.helper.script.Script.a.n();
                    String v6_2 = new StringBuilder();
                    v6_2.append("搜索页面没找到----");
                    v6_2.append(v2_0);
                    com.yunke.util.j.a(v5_3, v6_2.toString());
                    com.yunke.helper.util.f.a("搜索页面没找到");
                    return 0;
                }
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有好友了");
                return 1;
            }
        } else {
            return 0;
        }
    }

    private final void r()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final void s()
    {
        com.yunke.rpa.api.By.M0(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
        return;
    }

    private final boolean t(String p12, java.util.List p13)
    {
        String v12_1 = new java.util.ArrayList();
        v12_1.addAll(p13);
        String v13_21 = com.yunke.helper.script.Script.a.n();
        String v0_7 = new StringBuilder();
        v0_7.append("发送内容");
        v0_7.append(v12_1);
        com.yunke.util.j.a(v13_21, v0_7.toString());
        while(true) {
            String v13_5 = com.yunke.rpa.api.By.a;
            com.yunke.rpa.api.By.Q0(v13_5, 0, 1, 0);
            if (v12_1.size() != 0) {
                String v1_11 = ((com.yunke.repository.db.model.MsgContent) v12_1.get(0));
                v12_1.remove(v1_11);
                if (!android.text.TextUtils.isEmpty(v1_11.getAnswer())) {
                    String v7_0;
                    String v4_6 = v13_5.q("EditText").w0(1).P(3000);
                    int v5_6 = com.yunke.helper.script.Script.a;
                    int v6_0 = v5_6.n();
                    if (v4_6 == null) {
                        v7_0 = 0;
                    } else {
                        v7_0 = 1;
                    }
                    boolean v8_4 = new StringBuilder();
                    v8_4.append("checkContacts eitNode =");
                    v8_4.append(v7_0);
                    v8_4.append(" ");
                    com.yunke.util.j.a(v6_0, v8_4.toString());
                    if (v4_6 != null) {
                        com.yunke.rpa.uni.UiObject.s0(v4_6, 0, 0, 2, 0);
                        v13_5.P0(1000);
                        v4_6.K0(String.valueOf(v1_11.getAnswer()), 0);
                        v13_5.P0(1000);
                        com.yunke.rpa.api.By.h(v13_5, 0, 0, 2, 0);
                        v13_5.P0(1000);
                        String v1_18 = v13_5.q("TextView").n0("发送").r(1).F(2000);
                        if (v1_18 != null) {
                            String v1_1;
                            if (v1_18.size() <= 1) {
                                v1_1 = ((com.yunke.rpa.uni.UiObject) v1_18.get(0));
                            } else {
                                String v1_0;
                                String v13_24 = v1_18.iterator();
                                if (v13_24.hasNext()) {
                                    v1_0 = v13_24.next();
                                    if (v13_24.hasNext()) {
                                        int v5_1 = ((com.yunke.rpa.uni.UiObject) v1_0).l().bottom;
                                        do {
                                            boolean v8_0 = v13_24.next();
                                            int v9_3 = ((com.yunke.rpa.uni.UiObject) v8_0).l().bottom;
                                            if (v5_1 < v9_3) {
                                                v1_0 = v8_0;
                                                v5_1 = v9_3;
                                            }
                                        } while(v13_24.hasNext());
                                    }
                                } else {
                                    v1_0 = 0;
                                }
                                v1_1 = ((com.yunke.rpa.uni.UiObject) v1_0);
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到多个发送按钮，选择最下面的按钮");
                            }
                            if (!this.c()) {
                                if (v1_1 == null) {
                                    v1_1 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1).P(2000);
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "checkContacts eitNode 777 ");
                                }
                                if (v1_1 == null) {
                                    v1_1 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发送").r(1).w0(1).P(2000);
                                }
                                if (v1_1 != null) {
                                    if (!this.c()) {
                                        String v13_11 = com.yunke.helper.script.Script.a;
                                        com.yunke.util.j.a(v13_11.n(), "checkContacts eitNode 888 ");
                                        if ((v1_1.isClickable()) && (v1_1.isEnabled())) {
                                            break;
                                        }
                                        com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
                                        com.yunke.util.j.a(v13_11.n(), "sendNode oldClicks=");
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    String v12_4 = com.yunke.helper.script.Script.a.n();
                                    String v13_15 = new StringBuilder();
                                    v13_15.append("privateLetterSendNode =");
                                    v13_15.append(0);
                                    v13_15.append(" ");
                                    com.yunke.util.j.a(v12_4, v13_15.toString());
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            com.yunke.rpa.api.By.h(v13_5, 0, 0, 2, 0);
                            String v12_5 = v5_6.n();
                            String v13_18 = new StringBuilder();
                            v13_18.append("发送私信 =");
                            v13_18.append(1);
                            v13_18.append(" ");
                            com.yunke.util.j.a(v12_5, v13_18.toString());
                            return 0;
                        }
                    } else {
                        com.yunke.rpa.api.By.h(v13_5, 0, 0, 2, 0);
                        return 0;
                    }
                } else {
                    return 1;
                }
            } else {
                return 1;
            }
        }
        com.yunke.rpa.uni.UiObject.u(v1_1, 0, 0, 2, 0);
        com.yunke.util.j.a(v13_11.n(), "sendNode click=");
    }

    private final boolean u(String p10)
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        v0.P0(1000);
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送私信内容");
        long v1_1 = this.h(com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.c);
        int v2_2 = (com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.c.size() - v1_1.size());
        boolean v3_2 = com.yunke.helper.script.Script.a.n();
        long v4_1 = com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.c.size();
        int v5 = v1_1.size();
        int v6_1 = new StringBuilder();
        v6_1.append("size===");
        v6_1.append(v4_1);
        v6_1.append("---");
        v6_1.append(v5);
        com.yunke.util.j.a(v3_2, v6_1.toString());
        if ((v1_1.isEmpty()) || (this.t(p10, v1_1))) {
            if (v2_2 > 0) {
                if (this.v(p10, v2_2)) {
                    v0.P0(5000);
                } else {
                    return 0;
                }
            }
            com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
            v0.P0(2000);
            return 1;
        } else {
            com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
            v0.P0(2000);
            return 0;
        }
    }

    private final boolean v(String p16, int p17)
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        v0.P0(1500);
        com.yunke.rpa.uni.UiObject v1_4 = v0.q("android.widget.TextView").n0("相册").P(2000);
        if (v1_4 == null) {
            com.yunke.rpa.uni.UiObject v1_17 = v0.q("android.widget.EditText").w0(1).P(1000);
            if (v1_17 != null) {
                int v2_9 = com.yunke.rpa.uni.BySelector.G(v0.n(v1_17.l().right, v1_17.l().top, com.blankj.utilcode.util.g1.d(), v1_17.l().bottom).m("android.widget.ImageView"), 0, 1, 0);
                if (v2_9 != 0) {
                    com.yunke.rpa.uni.UiObject v1_19 = com.yunke.helper.script.Script.a.n();
                    String v3_13 = v2_9.size();
                    StringBuilder v4_11 = new StringBuilder();
                    v4_11.append(v3_13);
                    v4_11.append("-------imageview点击");
                    com.yunke.util.j.a(v1_19, v4_11.toString());
                    com.yunke.rpa.uni.UiObject.s0(((com.yunke.rpa.uni.UiObject) v2_9.get((v2_9.size() - 1))), 0, 0, 2, 0);
                } else {
                    int v2_12 = (v1_17.l().top + ((v1_17.l().bottom - v1_17.l().top) / 2));
                    String v3_21 = com.yunke.common.utils.e0.b(com.yunke.helper.UiApp.mContext);
                    com.yunke.rpa.uni.UiObject v1_30 = ((v3_21 - ((v3_21 - v1_17.l().right) / 2)) - 10);
                    com.yunke.rpa.api.By.t0(v0, v1_30, v2_12, 0, 0, 8, 0);
                    String v3_25 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v4_16 = new StringBuilder();
                    v4_16.append("x=");
                    v4_16.append(v1_30);
                    v4_16.append("---y=");
                    v4_16.append(v2_12);
                    com.yunke.util.j.a(v3_25, v4_16.toString());
                }
            }
            v0.P0(2000);
            v1_4 = v0.q("android.widget.TextView").n0("相册").P(2000);
            if (v1_4 == null) {
                return 0;
            }
        }
        com.yunke.rpa.uni.UiObject v1_8 = (v1_4.l().left + ((v1_4.l().right - v1_4.l().left) / 2));
        int v2_3 = (v1_4.l().top - ((v1_4.l().bottom - v1_4.l().top) * 2));
        com.yunke.rpa.api.By.t0(v0, v1_8, v2_3, 0, 0, 8, 0);
        String v3_9 = com.yunke.helper.script.Script.a.n();
        StringBuilder v4_8 = new StringBuilder();
        v4_8.append("x==");
        v4_8.append(v1_8);
        v4_8.append("-----y==");
        v4_8.append(v2_3);
        v4_8.append("--");
        com.yunke.util.j.a(v3_9, v4_8.toString());
        if (!this.d(p17)) {
            com.yunke.rpa.api.By.h(v0, 0, 0, 2, 0);
        }
        return 1;
    }

    public static synthetic boolean x(com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew p0, String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.w(p1, p2, p3);
    }

    public static synthetic boolean z(com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew p0, String p1, com.yunke.repository.db.table.AggregateChatModel p2, com.yunke.repository.db.table.AppInstanceModel p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.y(p1, p2, p3);
    }

    public final void B(com.yunke.repository.db.table.AggregateChatModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        p4.setFailuresNumber((p4.getFailuresNumber() + 1));
        android.app.Application v1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "mContext");
        com.yunke.helper.service.PrivateSendMessageUtil.a.k(v1, p4);
        return;
    }

    public final void f(com.yunke.repository.db.table.AggregateChatModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        if (!android.text.TextUtils.isEmpty(p4.getId())) {
            android.app.Application v1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "mContext");
            String v4_1 = p4.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
            com.yunke.helper.service.PrivateSendMessageUtil.a.a(v1, v4_1);
            return;
        } else {
            return;
        }
    }

    public final String g()
    {
        String v0_1;
        String v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_4 = v0_0.q("android.widget.HorizontalScrollView").w0(1).P(3000);
        if (v1_4 == null) {
            v0_1 = 0;
        } else {
            String v5_4;
            String v5_3 = v1_4.N(v0_0.q("android.widget.TextView").n0("用户").w0(1));
            if (v5_3 == null) {
                v5_4 = 0;
            } else {
                com.yunke.rpa.uni.UiObject.s0(v5_3, 0, 0, 2, 0);
                v0_0.P0(1000);
                v5_4 = kotlin.Unit.INSTANCE;
            }
            if (v5_4 == null) {
                String v0_2;
                com.yunke.rpa.uni.UiObject v1_2 = v1_4.N(v0_0.q("android.widget.TextView").n0("账号").w0(1));
                if (v1_2 == null) {
                    v0_2 = 0;
                } else {
                    com.yunke.rpa.uni.UiObject.s0(v1_2, 0, 0, 2, 0);
                    v0_0.P0(1000);
                    v0_2 = kotlin.Unit.INSTANCE;
                }
                if (v0_2 == null) {
                    return "未找到用户按钮";
                }
            }
            v0_1 = kotlin.Unit.INSTANCE;
        }
        if (v0_1 != null) {
            return 0;
        } else {
            return "未找到HorizontalScrollView";
        }
    }

    public final boolean i(int p7, String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "clazz");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "text");
        int v1 = 0;
        while (v1 < p7) {
            com.yunke.rpa.uni.UiObject v2_4 = com.yunke.rpa.api.By.a;
            v2_4.P0(500);
            com.yunke.rpa.uni.UiObject v2_3 = v2_4.q(p8).n0(p9).w0(1).P(500);
            if (v2_3 == null) {
                v1++;
            } else {
                com.yunke.rpa.uni.UiObject.s0(v2_3, 0, 0, 2, 0);
                return 1;
            }
        }
        return 0;
    }

    public final void p(com.yunke.repository.db.table.AggregateChatModel p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "model");
        if ((com.yunke.util.TaskAutoManager.a.k()) && (!android.text.TextUtils.isEmpty(p20.getLogId()))) {
            android.content.Intent v2_1 = new android.content.Intent();
            v2_1.putExtra("type", 66);
            com.yunke.common.net.entity.PostAutoTaskLogModel v4_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v4_2.setType("message_reply_xhs");
            v4_2.setId(p20.getLogId());
            v4_2.setAssId(p20.getLogId());
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_5 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v4_2.setStartTime(v5_5);
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil v5_6 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v4_2.setEndTime(v5_6);
            android.app.Application v0_1 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.q(p20);
            if (v0_1 != null) {
                v4_2.setCustomers(kotlin.collections.CollectionsKt.listOf(v0_1));
            }
            v2_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v4_2));
            v2_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v2_1);
        }
        return;
    }

    public final boolean w(String p7, com.yunke.repository.db.table.AggregateChatModel p8, com.yunke.repository.db.table.AppInstanceModel p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskConfig");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        this.r();
        String v0_5 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_5.n(), p7);
        String v1_0 = com.yunke.helper.service.PrivateSendMessageUtil.a.h(p8);
        if (v1_0 != null) {
            com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.c.addAll(v1_0);
        }
        if (!com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.c.isEmpty()) {
            if (com.blankj.utilcode.util.h.R("com.xingin.xhs")) {
                if (!this.c()) {
                    com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.b = p8.getLogId();
                    if (p9 == null) {
                        String v3_0 = com.yunke.helper.UiApp.mContext;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "mContext");
                        com.yunke.helper.script.util.XhsScriptUtil.a.i(v3_0);
                        com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.a("小红书", 0);
                        this.m();
                    }
                    String v9_7 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                    v9_7.a().f("启动小红书中...");
                    int v4_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "mContext");
                    String v1_9 = com.yunke.helper.utils.AppUtils.a.l(v4_1);
                    String v3_4 = v0_5.n();
                    int v4_3 = new StringBuilder();
                    v4_3.append("appVersion:");
                    v4_3.append(v1_9);
                    com.yunke.util.j.a(v3_4, v4_3.toString());
                    String v3_5 = v9_7.a();
                    int v4_6 = new StringBuilder();
                    v4_6.append("已装版本：小红书V");
                    v4_6.append(v1_9);
                    v3_5.f(v4_6.toString());
                    String v1_12 = com.yunke.helper.script.util.WeworkScriptUtil.a;
                    v1_12.l();
                    if (!this.c()) {
                        com.yunke.rpa.api.By.a.P0(3000);
                        if (!this.c()) {
                            if (com.yunke.helper.script.XhsExtensionGuestScript.v0(com.yunke.helper.script.XhsExtensionGuestScript.a, 0, 1, 0)) {
                                if (!this.c()) {
                                    v9_7.a().f("进入首页...");
                                    if (!this.c()) {
                                        v1_12.s();
                                        if ((this.A()) || (this.A())) {
                                            if (!this.c()) {
                                                boolean v7_1 = this.q(p7, p8);
                                                String v9_3 = v0_5.n();
                                                String v0_2 = new StringBuilder();
                                                v0_2.append("私信发送");
                                                v0_2.append(v7_1);
                                                com.yunke.util.j.a(v9_3, v0_2.toString());
                                                if (!v7_1) {
                                                    this.B(p8);
                                                    return v7_1;
                                                } else {
                                                    this.f(p8);
                                                    return v7_1;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            this.B(p8);
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装小红书");
                this.f(p8);
                return 0;
            }
        } else {
            this.f(p8);
            return 0;
        }
    }

    public final boolean y(String p18, com.yunke.repository.db.table.AggregateChatModel p19, com.yunke.repository.db.table.AppInstanceModel p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "taskConfig");
        if (p19 != null) {
            boolean v4_1;
            if (!android.text.TextUtils.isEmpty(p19.getCusWxId())) {
                v4_1 = p19.getCusWxId();
            } else {
                v4_1 = "";
            }
            String v6_1;
            if (!android.text.TextUtils.isEmpty(v4_1)) {
                v6_1 = v4_1;
            } else {
                v6_1 = p19.getCusNickName();
            }
            if ((!android.text.TextUtils.isEmpty(v6_1)) && (!android.text.TextUtils.isEmpty(v4_1))) {
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_XHS_SEND_MSG");
                com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.b = "";
                com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.c.clear();
                com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.d.clear();
                com.yunke.repository.model.TokerExecuteUserModel v5_2 = new com.yunke.repository.model.TokerExecuteUserModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
                if (!android.text.TextUtils.isEmpty(p19.getCusNickName())) {
                    v5_2.setNickName(String.valueOf(p19.getCusNickName()));
                }
                if (!android.text.TextUtils.isEmpty(p19.getCusWxId())) {
                    v5_2.setThirdUserId(String.valueOf(p19.getCusWxId()));
                }
                com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.d.add(v5_2);
                if (!com.yunke.helper.script.sendprivatemsg.XHSScriptSendPrivateMsgNew.d.isEmpty()) {
                    boolean v1_1 = this.w(p18, p19, p20);
                    if (!v1_1) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "页面没找到");
                        com.yunke.helper.util.f.a("没找到");
                    }
                    return v1_1;
                } else {
                    this.f(p19);
                    return 0;
                }
            } else {
                this.f(p19);
                return 0;
            }
        } else {
            return 0;
        }
    }
}
