package com.yunke.helper.task.data;
public class m0 {
    private static java.util.HashMap a;
    private static java.util.HashMap b;
    private static java.util.List c;
    private static String d;
    private static String e;
    private static boolean f;
    private static boolean g;
    private static Long h;
    private static int i;
    private static boolean j;
    private static String k;
    private static com.yunke.common.net.entity.SnsContentReplyEntity l;

    public m0()
    {
        return;
    }

    public static void A()
    {
        if (!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.m0.e)) {
            com.yunke.helper.a0.n().p().B(com.yunke.helper.a0.n().p().a(), "3", com.yunke.helper.task.data.m0.e);
            return;
        } else {
            com.yunke.util.j.d("主动拉数据，但是没有iD");
            com.yunke.helper.task.TaskId.stop();
            return;
        }
    }

    public static void B()
    {
        if ((!"loading".equals(com.yunke.helper.task.data.m0.d)) && (!com.yunke.helper.task.data.m0.j)) {
            com.yunke.helper.task.data.m0.d = "loading";
            com.yunke.helper.a0.n().p().c0("正在分析中，分析时会重复进入，请勿操作。");
            String v0_2 = com.yunke.helper.task.data.m0.g();
            if (v0_2.size() <= 0) {
                com.yunke.util.j.d("当前没数据，直接结束的，不用去上传");
                com.yunke.helper.task.TaskId.stop("暂无数据");
            } else {
                com.yunke.helper.a0.n().p().u(com.yunke.helper.a0.n().p().a(), com.yunke.util.GsonUtils.a.d(v0_2));
                com.yunke.helper.task.data.m0.F();
                return;
            }
        }
        return;
    }

    public static void C(int p2)
    {
        com.yunke.helper.task.data.m0.a = new java.util.HashMap();
        com.yunke.helper.task.data.m0.d = "";
        com.yunke.helper.task.data.m0.e = "";
        com.yunke.helper.task.data.m0.h = Long.valueOf(0);
        com.yunke.helper.task.data.m0.g = 0;
        com.yunke.helper.task.data.m0.f = 0;
        com.yunke.helper.task.data.m0.i = p2;
        com.yunke.helper.task.data.m0.j = 0;
        com.yunke.helper.task.data.m0.c = new java.util.ArrayList();
        return;
    }

    public static void D(java.util.HashMap p2)
    {
        com.yunke.util.h v0_1 = new java.util.HashMap();
        com.yunke.helper.task.data.m0.b = v0_1;
        v0_1.putAll(p2);
        com.yunke.helper.task.data.m0.d = "send";
        com.yunke.helper.task.data.m0.j = 1;
        com.yunke.helper.task.data.m0.e = "";
        com.yunke.helper.task.data.m0.g = 0;
        com.yunke.helper.task.data.m0.k = "";
        com.yunke.helper.task.data.m0.l = 0;
        com.yunke.helper.task.data.m0.f = 0;
        if (!p2.isEmpty()) {
            com.yunke.helper.a0.n().p().c0("正在执行，请勿操作。");
            com.yunke.helper.task.data.m0.F();
            com.yunke.helper.task.data.m0.m(com.yunke.helper.task.data.m0.d, new com.yunke.util.h(), 0);
            com.yunke.helper.task.data.m0.c = new java.util.ArrayList();
            return;
        } else {
            com.yunke.helper.task.TaskId.stop("当前暂无互动内容");
            return;
        }
    }

    public static void E()
    {
        com.yunke.helper.w0.h(500);
        long v0_2 = com.blankj.utilcode.util.g1.g();
        com.yunke.helper.accessibility.n.i1((com.blankj.utilcode.util.g1.i() / 2), (v0_2 / 3), (v0_2 + -300));
        com.yunke.helper.w0.h(5000);
        return;
    }

    public static void F()
    {
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            com.yunke.util.j.d("--ActionSnsContent-----scrollTop");
            if (((!"loading".equals(com.yunke.helper.task.data.m0.q())) && ((!"send".equals(com.yunke.helper.task.data.m0.q())) || (!com.yunke.helper.task.data.m0.x()))) && ((!android.text.TextUtils.isEmpty(com.yunke.helper.task.data.m0.q())) || (!com.yunke.helper.task.data.m0.x()))) {
                if (com.yunke.rpa.api.By.a.A("我的头像,再点一次可以进入我的相册").P(50) != null) {
                    com.yunke.util.j.d("--当前已经是顶部了");
                    com.yunke.helper.task.data.m0.E();
                    com.yunke.helper.task.data.m0.H(1);
                    return;
                } else {
                    com.yunke.util.j.d("--ActionSnsContent-----scrollTop---111");
                    String v0_15 = com.yunke.helper.task.data.m0.p();
                    if (v0_15 != null) {
                        if (!v0_15.z0()) {
                            com.yunke.util.j.d("--ActionSnsContent-----scrollTop---333");
                            com.yunke.helper.task.data.m0.H(1);
                        } else {
                            com.yunke.helper.w0.h(1300);
                            com.yunke.util.j.d("--ActionSnsContent-----scrollTop---222");
                            com.yunke.helper.task.data.m0.F();
                            return;
                        }
                    }
                }
            } else {
                com.yunke.util.j.d("--ActionSnsContent-----rrrrrrrp");
                return;
            }
        }
        return;
    }

    public static void G(String p2)
    {
        com.yunke.helper.task.data.m0.e = p2;
        com.yunke.helper.task.data.m0.h = Long.valueOf(System.currentTimeMillis());
        return;
    }

    public static void H(boolean p0)
    {
        com.yunke.helper.task.data.m0.f = p0;
        return;
    }

    public static void I(boolean p0)
    {
        com.yunke.helper.task.data.m0.g = p0;
        return;
    }

    public static synthetic boolean a(com.yunke.common.net.entity.SnsContentReplyEntity p1)
    {
        return p1.getOtherId().equals(com.yunke.helper.task.data.m0.l.getOtherId());
    }

    public static synthetic boolean b(String p1, com.yunke.common.net.entity.SnsContentReplyEntity p2)
    {
        if (!p1.equals(p2.getContent())) {
            return 0;
        } else {
            com.yunke.helper.task.data.m0.l = p2;
            int v1_6 = new StringBuilder();
            v1_6.append("---当前朋友圈内容存在，这个是要回复的entity: ");
            v1_6.append(com.yunke.util.GsonUtils.a.d(com.yunke.helper.task.data.m0.l));
            com.yunke.util.j.d(v1_6.toString());
            return 1;
        }
    }

    public static boolean c(String p5, String p6, String p7)
    {
        if ((!android.text.TextUtils.isEmpty(p5)) && (!android.text.TextUtils.isEmpty(p6))) {
            if (com.yunke.helper.task.data.m0.a.values().size() < com.yunke.helper.task.data.m0.i) {
                if (!com.yunke.helper.task.data.m0.c.contains(p5)) {
                    com.yunke.helper.task.data.m0.c.add(p5);
                    String v0_6 = new StringBuilder();
                    v0_6.append(p5);
                    v0_6.append(p6);
                    String v0_8 = com.blankj.utilcode.util.f0.V(v0_6.toString());
                    com.yunke.common.net.request.AiSnsContentsBody v2_1 = com.yunke.helper.task.data.m0.u(v0_8);
                    Object vtmp12 = com.yunke.helper.task.data.m0.a.get(v0_8);
                    if ((v2_1 != null) || (((com.yunke.common.net.request.AiSnsContentsBody) vtmp12) != null)) {
                        com.yunke.util.j.d("当前存在，过滤掉");
                    } else {
                        com.yunke.common.net.request.AiSnsContentsBody v2_3 = new StringBuilder();
                        v2_3.append("添加---remark: ");
                        v2_3.append(p5);
                        com.yunke.util.j.d(v2_3.toString());
                        com.yunke.common.net.request.AiSnsContentsBody v2_6 = new StringBuilder();
                        v2_6.append("添加---content: ");
                        v2_6.append(p6);
                        com.yunke.util.j.d(v2_6.toString());
                        com.yunke.common.net.request.AiSnsContentsBody v2_9 = new StringBuilder();
                        v2_9.append("添加---md5ToString: ");
                        v2_9.append(v0_8);
                        com.yunke.util.j.d(v2_9.toString());
                        com.yunke.common.net.request.AiSnsContentsBody v2_12 = new com.yunke.common.net.request.AiSnsContentsBody();
                        v2_12.setWxNickName(p5);
                        v2_12.setContent(p6);
                        v2_12.setSendTime(p7);
                        v2_12.setOtherId(v0_8);
                        com.yunke.helper.task.data.m0.a.put(v0_8, v2_12);
                        com.yunke.helper.task.data.m0.a.values().size();
                        com.yunke.helper.task.data.m0.a.size();
                        int v5_7 = new StringBuilder();
                        v5_7.append("当前已经获取的数量");
                        v5_7.append(com.yunke.helper.task.data.m0.a.size());
                        com.yunke.util.j.d(v5_7.toString());
                        if (com.yunke.helper.task.data.m0.a.values().size() < com.yunke.helper.task.data.m0.i) {
                            return 0;
                        } else {
                            return 1;
                        }
                    }
                } else {
                    return 0;
                }
            } else {
                return 1;
            }
        }
        return 0;
    }

    public static void d()
    {
        com.yunke.helper.w0.h(2000);
        String v0_4 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_2 = v0_4.A("朋友圈个人相册").P(50);
        if (v1_2 == null) {
            com.yunke.helper.task.data.m0.d();
            return;
        } else {
            if (v0_4.q("android.widget.TextView").n0("音视频通话").P(50) != null) {
                v1_2.q0();
                com.yunke.helper.task.data.m0.I(0);
                return;
            } else {
                com.yunke.util.j.d("--说明这个人是自己，直接返回--");
                if (com.yunke.helper.task.data.m0.e() == 0) {
                    com.yunke.util.j.d("总的数据都没了，直接结束吧");
                    com.yunke.helper.task.TaskId.stop();
                }
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
    }

    public static int e()
    {
        com.yunke.helper.task.data.m0.b.remove(com.yunke.helper.task.data.m0.k);
        com.yunke.helper.task.data.m0.k = "";
        com.yunke.helper.task.data.m0.l = 0;
        int v0_4 = com.yunke.helper.task.data.m0.b.size();
        String v1_2 = new StringBuilder();
        v1_2.append("---删除之后的总数剩余：");
        v1_2.append(v0_4);
        com.yunke.util.j.d(v1_2.toString());
        return v0_4;
    }

    public static int f()
    {
        int v0_3 = ((java.util.List) com.yunke.helper.task.data.m0.b.get(com.yunke.helper.task.data.m0.k));
        if (v0_3 == 0) {
            return 0;
        } else {
            String v1_9 = new StringBuilder();
            v1_9.append("---删除的回复数据---");
            v1_9.append(com.yunke.util.GsonUtils.a.d(com.yunke.helper.task.data.m0.l));
            com.yunke.util.j.d(v1_9.toString());
            v0_3.removeIf(new com.yunke.helper.task.data.k0());
            com.yunke.helper.task.data.m0.l = 0;
            int v0_1 = v0_3.size();
            String v1_6 = new StringBuilder();
            v1_6.append("----删除这个数据后，这个人还剩下的回复内容条数---");
            v1_6.append(v0_1);
            com.yunke.util.j.d(v1_6.toString());
            return v0_1;
        }
    }

    public static java.util.List g()
    {
        return new java.util.ArrayList(com.yunke.helper.task.data.m0.a.values());
    }

    public static com.yunke.common.net.entity.SnsContentReplyEntity h()
    {
        return com.yunke.helper.task.data.m0.l;
    }

    public static String i()
    {
        return com.yunke.helper.task.data.m0.e;
    }

    public static Boolean j(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if (p2 != null) {
            if ((com.yunke.helper.accessibility.n.t(p2, "android.widget.ImageView") == null) && (!com.yunke.helper.accessibility.n.F0(p2, "android.widget.ImageView").booleanValue())) {
                Boolean v2_1 = 0;
            } else {
                v2_1 = 1;
            }
            return Boolean.valueOf(v2_1);
        } else {
            return Boolean.FALSE;
        }
    }

    public static int k()
    {
        int v0_2 = ((java.util.ArrayList) com.yunke.helper.task.data.m0.b.get(com.yunke.helper.task.data.m0.k));
        if (v0_2 != 0) {
            return v0_2.size();
        } else {
            return 0;
        }
    }

    public static int l()
    {
        return com.yunke.helper.task.data.m0.b.size();
    }

    public static void m(String p11, com.yunke.util.h p12, int p13)
    {
        long v0_1 = new StringBuilder();
        v0_1.append("---getSnsContent---type");
        v0_1.append(p11);
        v0_1.append("----isSend--");
        v0_1.append(com.yunke.helper.task.data.m0.j);
        com.yunke.util.j.d(v0_1.toString());
        if (com.yunke.helper.task.TaskId.get().mCurrentId > 0) {
            if (((!"send".equals(p11)) && (!com.yunke.helper.task.data.m0.j)) || (com.yunke.helper.task.data.m0.l() > 0)) {
                int v1_6 = com.yunke.helper.task.data.m0.n();
                if ((v1_6 != 0) && (com.yunke.helper.task.TaskId.get().mCurrentId > 0)) {
                    p12.b = "";
                    int v3 = 0;
                    while (v3 < (v1_6.getChildCount() - 1)) {
                        String v4_11 = v1_6.getChild(v3);
                        if (v4_11 != null) {
                            String v6_8 = com.yunke.helper.accessibility.n.N(v4_11, com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG);
                            String v7_2 = com.yunke.helper.accessibility.n.N(v4_11, com.yunke.helper.util.WechatUI.ID_USER_SNS_TEXT);
                            String v8 = com.yunke.helper.accessibility.n.g0(v6_8);
                            String v7_3 = com.yunke.helper.accessibility.n.g0(v7_2);
                            p12.b = v8;
                            if (!android.text.TextUtils.isEmpty(v8)) {
                                boolean v9_2 = com.yunke.helper.accessibility.n.N(v4_11, com.yunke.helper.util.WechatUI.ID_COMMENTS_PUSH);
                                if ((!v9_2) || (!com.yunke.helper.task.data.m0.j(v9_2).booleanValue())) {
                                    String v6_9 = com.yunke.helper.task.data.m0.o(v4_11);
                                    if (!com.yunke.helper.task.data.m0.t(v6_9)) {
                                        boolean v9_7 = new StringBuilder();
                                        v9_7.append("--当前内容昵称：");
                                        v9_7.append(v8);
                                        com.yunke.util.j.d(v9_7.toString());
                                        if (!"send".equals(p11)) {
                                            if (!android.text.TextUtils.isEmpty(v7_3)) {
                                                if (!com.yunke.helper.task.data.m0.c(v8, v7_3, v6_9)) {
                                                    com.yunke.helper.w0.h(300);
                                                } else {
                                                    com.yunke.util.j.d("--当前到达上限，直接结束。\"");
                                                    com.yunke.helper.task.data.m0.B();
                                                    return;
                                                }
                                            }
                                        } else {
                                            if (com.yunke.helper.task.data.m0.v(v8)) {
                                                String v6_2 = new StringBuilder();
                                                v6_2.append("这个人有待回复内容，去点击头像回复----i----");
                                                v6_2.append(v3);
                                                com.yunke.util.j.d(v6_2.toString());
                                                if ((v3 > 1) || (p13 > 2)) {
                                                    boolean v5_0 = com.yunke.rpa.api.By.a;
                                                    String v4_2 = v5_0.y(v4_11);
                                                    if (v4_2 == null) {
                                                        com.yunke.util.j.d("child有问题，点击不到头像");
                                                    } else {
                                                        com.yunke.util.j.d("uiObject != null");
                                                        String v4_4 = v4_2.N(v5_0.z("头像"));
                                                        if ((v4_4 == null) || (!v4_4.isVisibleToUser())) {
                                                            com.yunke.util.j.d("---当前头像控件不存在啊");
                                                        } else {
                                                            String v11_3 = new StringBuilder();
                                                            v11_3.append("headView.isVisibleToUser()----");
                                                            v11_3.append(v4_4.isVisibleToUser());
                                                            com.yunke.util.j.d(v11_3.toString());
                                                            v4_4.q0();
                                                            com.yunke.helper.task.data.m0.d();
                                                            return;
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.util.j.d("在上面，往下滑动重新去获取");
                                                    long v0_6 = com.blankj.utilcode.util.g1.i();
                                                    int v1_1 = (com.blankj.utilcode.util.g1.g() / 2);
                                                    com.yunke.helper.accessibility.n.i1((v0_6 / 2), v1_1, (v1_1 + 500));
                                                    int v13_1 = (p13 + 1);
                                                    com.yunke.helper.w0.h(1300);
                                                    com.yunke.helper.task.data.m0.m(p11, p12, v13_1);
                                                    return;
                                                }
                                            }
                                        }
                                    } else {
                                        if (!"send".equals(p11)) {
                                            com.yunke.util.j.d("--当前到达了指定天数，直接结束");
                                            com.yunke.helper.task.data.m0.B();
                                            return;
                                        } else {
                                            com.yunke.util.j.d("--当前到达了指定天数，还有剩余人没回复，可能删除了，直接结束---");
                                            com.yunke.helper.task.TaskId.stop();
                                            return;
                                        }
                                    }
                                } else {
                                    String v4_7 = new StringBuilder();
                                    v4_7.append("--是自己发的，直接跳过--发送内容：");
                                    v4_7.append(v6_8);
                                    com.yunke.util.j.d(v4_7.toString());
                                }
                            }
                        }
                        v3++;
                    }
                    if ((com.yunke.helper.task.TaskId.get().mCurrentId <= 0) || (!p12.c())) {
                        com.yunke.helper.task.data.m0.z(0, p12);
                    } else {
                        com.yunke.helper.accessibility.n.z0(v1_6);
                        com.yunke.helper.w0.h(1500);
                        com.yunke.helper.task.data.m0.m(p11, p12, 0);
                        return;
                    }
                }
                return;
            } else {
                com.yunke.util.j.d("--当前是回复数据，已经没有数据回复了，结束掉");
                com.yunke.helper.task.TaskId.stop();
                return;
            }
        } else {
            return;
        }
    }

    private static android.view.accessibility.AccessibilityNodeInfo n()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
        if (v0_1 == null) {
            v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SNS_RECYCLERVIEW_8033);
        }
        return v0_1;
    }

    private static String o(android.view.accessibility.AccessibilityNodeInfo p3)
    {
        com.yunke.rpa.uni.BySelector v0_0 = com.yunke.rpa.api.By.a;
        String v3_1 = v0_0.y(p3);
        if (v3_1 != null) {
            com.yunke.rpa.uni.UiObject v1_0 = v3_1.N(v0_0.T0("分钟前").m("android.widget.TextView"));
            if (v1_0 == null) {
                v1_0 = v3_1.N(v0_0.T0("小时前").m("android.widget.TextView"));
            }
            if (v1_0 == null) {
                v1_0 = v3_1.N(v0_0.T0("天前").m("android.widget.TextView"));
            }
            if (v1_0 == null) {
                v1_0 = v3_1.N(v0_0.R0("昨天").m("android.widget.TextView"));
            }
            if (v1_0 != null) {
                return v1_0.Q0();
            }
        }
        return "";
    }

    private static com.yunke.rpa.uni.UiObject p()
    {
        com.yunke.rpa.uni.UiObject v0_1 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WechatUI.ID_AUTOMATIC_PRAISE_LIST_VIEW);
        if (v0_1 == null) {
            v0_1 = com.yunke.rpa.api.By.E(com.yunke.helper.util.WechatUI.ID_SNS_RECYCLERVIEW_8033);
        }
        return v0_1;
    }

    public static String q()
    {
        return com.yunke.helper.task.data.m0.d;
    }

    public static boolean r(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            if (p3.contains("天")) {
                try {
                    int v3_1 = p3.substring(0, p3.indexOf("天"));
                } catch (Exception) {
                    return 0;
                }
                if (android.text.TextUtils.isEmpty(v3_1)) {
                    return 0;
                } else {
                    if (!"昨".equals(v3_1)) {
                        if (Integer.parseInt(v3_1) <= 14) {
                            return 0;
                        } else {
                            return 1;
                        }
                    } else {
                        return 0;
                    }
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean s(String p2)
    {
        java.util.stream.Stream v0_2 = ((java.util.List) com.yunke.helper.task.data.m0.b.get(com.yunke.helper.task.data.m0.k));
        if ((v0_2 == null) || (!v0_2.stream().anyMatch(new com.yunke.helper.task.data.l0(p2)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean t(String p8)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            boolean v0_4 = com.yunke.common.utils.b0.e("key_ai_sns_date", 3);
            if (v0_4) {
                if (v0_4 < 30) {
                    if (p8.contains("天")) {
                        try {
                            if (v0_4 < 30) {
                                int v8_1 = p8.substring(0, p8.indexOf("天"));
                                if (!android.text.TextUtils.isEmpty(v8_1)) {
                                    if (!"昨".equals(v8_1)) {
                                        if (Integer.parseInt(v8_1) > v0_4) {
                                            return 1;
                                        }
                                    } else {
                                    }
                                }
                            }
                        } catch (Exception) {
                        }
                        return 0;
                    } else {
                        return 0;
                    }
                } else {
                    if ((!p8.contains("月")) && (!p8.contains("年"))) {
                        try {
                            if (p8.contains("天")) {
                                int v8_3 = p8.substring(0, p8.indexOf("天"));
                                if (!android.text.TextUtils.isEmpty(v8_3)) {
                                    if (!"昨".equals(v8_3)) {
                                        if (Integer.parseInt(v8_3) > v0_4) {
                                            return 1;
                                        }
                                    } else {
                                    }
                                }
                            }
                        } catch (Exception) {
                        }
                        return 0;
                    } else {
                        return 1;
                    }
                }
            } else {
                if ((!p8.contains("天")) && ((!p8.contains("月")) && (!p8.contains("年")))) {
                    return 0;
                } else {
                    return 1;
                }
            }
        } else {
            return 0;
        }
    }

    public static boolean u(String p3)
    {
        if (com.yunke.repository.db.AppDB.Companion.get(com.yunke.helper.a0.n().p().a()).getAiSnsInteractionDao().selectAiSnsInteractionModel(com.yunke.common.i.d().getUserId(), p3) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean v(String p3)
    {
        int v1;
        String v0_3 = ((java.util.List) com.yunke.helper.task.data.m0.b.get(p3));
        if (v0_3 == null) {
            v1 = 0;
        } else {
            v1 = 1;
        }
        if (v1 != 0) {
            com.yunke.helper.task.data.m0.k = p3;
            String v3_1 = new StringBuilder();
            v3_1.append("-----当前存在这个人，这是所有数据---");
            v3_1.append(com.yunke.util.GsonUtils.a.d(v0_3));
            com.yunke.util.j.d(v3_1.toString());
        }
        return v1;
    }

    public static boolean w()
    {
        System.currentTimeMillis();
        if ((!"loading".equals(com.yunke.helper.task.data.m0.d)) || ((com.yunke.helper.task.data.m0.h.longValue() <= 0) || ((System.currentTimeMillis() - com.yunke.helper.task.data.m0.h.longValue()) < 180000))) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean x()
    {
        return com.yunke.helper.task.data.m0.f;
    }

    public static boolean y()
    {
        return com.yunke.helper.task.data.m0.g;
    }

    public static void z(boolean p3, com.yunke.util.h p4)
    {
        if (com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("正在加载...").P(100) == null) {
            if (p3 != null) {
                com.yunke.helper.w0.h(300);
                com.yunke.helper.task.data.m0.m(com.yunke.helper.task.data.m0.q(), p4, 0);
                return;
            } else {
                com.yunke.helper.task.data.m0.B();
                return;
            }
        } else {
            com.yunke.helper.w0.h(2000);
            com.yunke.helper.task.data.m0.z(1, p4);
            return;
        }
    }
}
