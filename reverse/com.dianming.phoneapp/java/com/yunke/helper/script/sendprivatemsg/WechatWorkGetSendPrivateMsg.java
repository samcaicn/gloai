package com.yunke.helper.script.sendprivatemsg;
public final class WechatWorkGetSendPrivateMsg {
    public static final com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg a;
    private static java.util.List b;
    private static com.yunke.repository.model.TiktokSendActionModel c;
    private static boolean d;
    private static int e;
    private static long f;
    private static boolean g;
    private static boolean h;
    private static int i;
    private static int j;
    public static final int k;

    static WechatWorkGetSendPrivateMsg()
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.a = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg();
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b = new java.util.ArrayList();
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e = 1;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.h = 1;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.k = 8;
        return;
    }

    private WechatWorkGetSendPrivateMsg()
    {
        return;
    }

    private final boolean A(com.yunke.repository.db.table.AppInstanceModel p38)
    {
        String v2_10 = 1;
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入消息列表");
        int v4_14 = 1000;
        com.yunke.rpa.api.By.a.P0(1000);
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.i = 0;
        while (!this.b()) {
            if (!this.F()) {
                com.yunke.rpa.api.By.a.P0(2000);
                if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.h) {
                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.g = v2_10;
                }
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.h = 0;
                if (this.e()) {
                    this.c();
                    String v6_5 = this.i();
                    if (v6_5 != null) {
                        String v7_1 = v6_5.p();
                        int v8_1 = com.yunke.helper.script.Script.a.n();
                        int v11_6 = new StringBuilder();
                        v11_6.append("进入消息列表---");
                        v11_6.append(v7_1);
                        v11_6.append("--");
                        v11_6.append(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.g);
                        v11_6.append("---");
                        v11_6.append(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.h);
                        com.yunke.util.j.a(v8_1, v11_6.toString());
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取未读消息");
                        int v8_2 = 0;
                        while (v8_2 < v7_1) {
                            if (!this.b()) {
                                int v11_2;
                                long v12_15;
                                int v13_3 = v6_5.o(v8_2);
                                if (v13_3 != 0) {
                                    if (v13_3.isVisibleToUser()) {
                                        long v14_15 = com.yunke.helper.script.Script.a;
                                        String v15_15 = v14_15.n();
                                        com.yunke.helper.script.Script v10_13 = new StringBuilder();
                                        v10_13.append("进入消息列表---index---");
                                        v10_13.append(v8_2);
                                        com.yunke.util.j.a(v15_15, v10_13.toString());
                                        com.yunke.helper.script.Script v10_15 = com.yunke.rpa.api.By.a;
                                        if (v13_3.N(v10_15.q("android.widget.RelativeLayout")) != null) {
                                            com.yunke.helper.script.Script v10_18 = v13_3.I(v10_15.q("android.widget.TextView").w0(v2_10));
                                            int v11_12 = v14_15.n();
                                            String v15_16 = v10_18.size();
                                            long v12_0 = new StringBuilder();
                                            v12_0.append("---allTextView--");
                                            v12_0.append(v15_16);
                                            com.yunke.util.j.a(v11_12, v12_0.toString());
                                            if (v10_18.size() >= 4) {
                                                int v4_5 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.h().iterator();
                                                int v11_0 = 0;
                                                com.yunke.repository.db.table.AppInstanceModel v5_1 = 0;
                                                while (v4_5.hasNext()) {
                                                    long v12_2 = v4_5.next();
                                                    if (v11_0 != 0) {
                                                        break;
                                                    }
                                                    long v12_19 = v13_3.N(com.yunke.rpa.api.By.a.X(((String) v12_2)).w0(v2_10));
                                                    if (v12_19 != 0) {
                                                        com.yunke.repository.db.table.AppInstanceModel v5_15 = kotlin.text.StringsKt.toIntOrNull(v12_19.Q0());
                                                        if (v5_15 == null) {
                                                            v11_0 = 0;
                                                        } else {
                                                            v11_0 = v5_15.intValue();
                                                        }
                                                        v5_1 = v12_19.R();
                                                    }
                                                }
                                                int v4_9;
                                                if (v11_0 != 0) {
                                                    v4_9 = 0;
                                                } else {
                                                    int v4_8 = this.h(v13_3, com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.i());
                                                    if (v4_8 == 0) {
                                                    } else {
                                                        com.yunke.repository.db.table.AppInstanceModel v5_3 = kotlin.text.StringsKt.toIntOrNull(v4_8.Q0());
                                                        if (v5_3 == null) {
                                                            v11_0 = v2_10;
                                                        } else {
                                                            v11_0 = v5_3.intValue();
                                                        }
                                                        v5_1 = v4_8.R();
                                                        v4_9 = v2_10;
                                                    }
                                                }
                                                long v12_4 = com.yunke.helper.script.Script.a;
                                                long v14_0 = v12_4.n();
                                                String v15_1 = new StringBuilder();
                                                com.yunke.rpa.uni.UiObject v17 = v2_10;
                                                v15_1.append("---number--");
                                                v15_1.append(v11_0);
                                                com.yunke.util.j.a(v14_0, v15_1.toString());
                                                if (v11_0 == 0) {
                                                    String v2_2 = new kotlin.jvm.functions.Function1[2];
                                                    v2_2[0] = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$d.a;
                                                    v2_2[v17] = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$e.a;
                                                    String v2_5 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.minWithOrNull(v10_18, kotlin.comparisons.ComparisonsKt.compareBy(v2_2)));
                                                    if (v2_5 == null) {
                                                        v5_1 = 0;
                                                    } else {
                                                        v5_1 = v2_5.R();
                                                    }
                                                    String v2_6;
                                                    if (v2_5 == null) {
                                                        v2_6 = 0;
                                                    } else {
                                                        v2_6 = v2_5.Q0();
                                                    }
                                                    int v11_1 = v12_4.n();
                                                    long v14_2 = new StringBuilder();
                                                    v14_2.append("---numberView--");
                                                    v14_2.append(v2_6);
                                                    com.yunke.util.j.a(v11_1, v14_2.toString());
                                                    if (v2_6 != null) {
                                                        String v2_7 = kotlin.text.StringsKt.toIntOrNull(v2_6);
                                                        if (v2_7 != null) {
                                                            v11_0 = v2_7.intValue();
                                                            String v2_11;
                                                            String v2_9 = v12_4.n();
                                                            long v12_6 = new StringBuilder();
                                                            v12_6.append("---number666--");
                                                            v12_6.append(v11_0);
                                                            com.yunke.util.j.a(v2_9, v12_6.toString());
                                                            if (v11_0 <= 0) {
                                                                v2_11 = 0;
                                                            } else {
                                                                v2_11 = v17;
                                                            }
                                                            long v12_10 = this.h(v13_3, com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.a());
                                                            if ((v12_10 == 0) && (v5_1 != null)) {
                                                                long v12_12 = new java.util.ArrayList();
                                                                com.yunke.helper.script.Script v10_0 = v10_18.iterator();
                                                                while (v10_0.hasNext()) {
                                                                    long v14_11 = v10_0.next();
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.rpa.uni.UiObject) v14_11).R(), v5_1)) {
                                                                        v12_12.add(v14_11);
                                                                    }
                                                                }
                                                                com.yunke.repository.db.table.AppInstanceModel v5_7 = new kotlin.jvm.functions.Function1[2];
                                                                v5_7[0] = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$b.a;
                                                                v5_7[v17] = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$c.a;
                                                                v12_10 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.minWithOrNull(v12_12, kotlin.comparisons.ComparisonsKt.compareBy(v5_7)));
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "---nameView11111--");
                                                            }
                                                            com.yunke.repository.db.table.AppInstanceModel v5_12;
                                                            if (v12_10 == 0) {
                                                                v5_12 = 0;
                                                            } else {
                                                                v5_12 = v12_10.Q0();
                                                            }
                                                            if ((v5_12 == null) || (android.text.TextUtils.isEmpty(v5_12))) {
                                                                v2_11 = 0;
                                                            }
                                                            com.yunke.helper.script.Script v10_5 = com.yunke.helper.script.Script.a;
                                                            long v12_14 = v10_5.n();
                                                            long v14_7 = new StringBuilder();
                                                            v14_7.append("进入消息列表---number--");
                                                            v14_7.append(v11_0);
                                                            v14_7.append("---isTo--");
                                                            v14_7.append(v2_11);
                                                            v14_7.append("--name--");
                                                            v14_7.append(v5_12);
                                                            com.yunke.util.j.a(v12_14, v14_7.toString());
                                                            if (v2_11 == null) {
                                                                v11_2 = v17;
                                                                v12_15 = 1000;
                                                            } else {
                                                                if ((!v13_3.isClickable()) || (!v13_3.isEnabled())) {
                                                                    v13_3.r0(0, v17);
                                                                } else {
                                                                    v13_3.t(0, v17);
                                                                }
                                                                com.yunke.util.j.a(v10_5.n(), "点击了消息列表--的子项-");
                                                                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.g = 0;
                                                                String v2_17 = com.yunke.rpa.api.By.a;
                                                                v12_15 = 1000;
                                                                v2_17.P0(1000);
                                                                long v14_9 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                                v14_9.setType("message_reply_qw");
                                                                String v15_7 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
                                                                if (v15_7 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                    v15_7 = 0;
                                                                }
                                                                v14_9.setThirdUserId(v15_7.getId());
                                                                String v15_9 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
                                                                if (v15_9 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                    v15_9 = 0;
                                                                }
                                                                v14_9.setThirdUserNickName(v15_9.getName());
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_12);
                                                                v14_9.setThirdFriendNickName(v5_12);
                                                                v14_9.setRoomNameInfo(v5_12);
                                                                this.N(v11_0, p38, v14_9, v4_9);
                                                                v11_2 = 1;
                                                                com.yunke.rpa.api.By.Q0(v2_17, 0, 1, 0);
                                                            }
                                                            if (com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.g) {
                                                                com.yunke.util.j.a(v10_5.n(), "isEnd");
                                                                return v11_2;
                                                            }
                                                            v8_2 += v11_2;
                                                            v2_10 = v11_2;
                                                            v4_14 = v12_15;
                                                        }
                                                    }
                                                    v11_0 = 0;
                                                }
                                            } else {
                                                if (v8_2 != (v7_1 - 1)) {
                                                    v11_2 = v2_10;
                                                    v12_15 = 1000;
                                                } else {
                                                    com.yunke.util.j.a(v14_15.n(), "111");
                                                    if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.g) {
                                                        int v11_3 = v2_10;
                                                        long v12_20 = 1000;
                                                        com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, v11_3, 0);
                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "获取消息中");
                                                        v2_10 = v11_3;
                                                        v4_14 = v12_20;
                                                    } else {
                                                        return v2_10;
                                                    }
                                                }
                                            }
                                        } else {
                                            if (v8_2 != (v7_1 - 1)) {
                                                v11_2 = v2_10;
                                                v12_15 = v4_14;
                                            } else {
                                                if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.g) {
                                                    String v6_7 = v14_15.n();
                                                    com.yunke.helper.script.Script v10_9 = new StringBuilder();
                                                    v10_9.append("000");
                                                    v10_9.append(v8_2);
                                                    v10_9.append("---");
                                                    v10_9.append(v7_1);
                                                    com.yunke.util.j.a(v6_7, v10_9.toString());
                                                    break;
                                                } else {
                                                    return v2_10;
                                                }
                                            }
                                        }
                                    } else {
                                        if (v8_2 != (v7_1 - 1)) {
                                        } else {
                                            if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.g) {
                                                break;
                                            }
                                            return v2_10;
                                        }
                                    }
                                } else {
                                    if (v8_2 != (v7_1 - 1)) {
                                    } else {
                                        if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.g) {
                                            break;
                                        }
                                        return v2_10;
                                    }
                                }
                            } else {
                                return 0;
                            }
                        }
                        v11_3 = v2_10;
                        v12_20 = v4_14;
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "-----sendMaxMsg---");
                return v2_10;
            }
        }
        return 0;
    }

    static synthetic boolean B(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        return p0.A(p1);
    }

    private final kotlin.Pair C(com.yunke.rpa.uni.UiObject p6, boolean p7, com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a p8)
    {
        if (p7 != null) {
            String v7_6 = com.yunke.helper.script.Script.a.n();
            String v1_5 = p8.d();
            StringBuilder v2_2 = p8.b();
            StringBuilder v3_0 = new StringBuilder();
            v3_0.append("开始处理");
            v3_0.append(v1_5);
            v3_0.append("，类型代码: ");
            v3_0.append(v2_2);
            com.yunke.util.j.a(v7_6, v3_0.toString());
            try {
                return ((kotlin.Pair) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$processMediaFile$1(p8, p6, 0), 1, 0));
            } catch (kotlin.Pair v6_4) {
                String v7_5 = com.yunke.helper.script.Script.a.n();
                String v1_3 = p8.d();
                kotlin.Pair v6_5 = v6_4.getMessage();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append(v1_3);
                v2_1.append("处理异常: ");
                v2_1.append(v6_5);
                com.yunke.util.j.a(v7_5, v2_1.toString());
                return new kotlin.Pair("", p8.e());
            }
        } else {
            return new kotlin.Pair("", "");
        }
    }

    private final void D(String p7)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_0 = System.currentTimeMillis();
        if ((v0_0 - com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.f) > 1000) {
            com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.f = v0_0;
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(p7);
        }
        return;
    }

    private final void E()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("正在执行");
        v2_1.append(v1_2);
        v0_1.j(v2_1.toString());
        return;
    }

    private final boolean F()
    {
        if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b.isEmpty()) {
            com.yunke.helper.autoTask.AiTaskAutoUtil v2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b.size() >= v2.h0()) {
                boolean v0_2 = new java.util.ArrayList();
                v0_2.addAll(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b);
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b.clear();
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.v(v0_2, 0);
                com.yunke.rpa.api.By.a.P0(5000);
                boolean v0_6 = v2.E1("message_reply_qw");
                if (v0_6) {
                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.d = 1;
                }
                return v0_6;
            }
        }
        return 0;
    }

    public static synthetic boolean K(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 1;
        }
        return p0.J(p1, p2, p3);
    }

    private final boolean L(String p6, com.yunke.repository.db.table.AppInstanceModel p7)
    {
        this.E();
        int v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_0.n(), p6);
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b.clear();
        if (!this.b()) {
            if (com.blankj.utilcode.util.h.R("com.tencent.wework")) {
                if (p7 == null) {
                    com.yunke.helper.utils.AppUtils.a.x();
                    com.yunke.rpa.api.By.a.P0(1000);
                }
                com.yunke.helper.script.util.TiktokScriptUtil.a.h();
                int v2_1 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
                int v6_9 = com.yunke.helper.utils.AppUtils.a.k(v2_1);
                int v2_2 = v0_0.n();
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append("appVersion:");
                v3_2.append(v6_9);
                com.yunke.util.j.a(v2_2, v3_2.toString());
                int v2_4 = new StringBuilder();
                v2_4.append("已装版本：企业微信V");
                v2_4.append(v6_9);
                this.D(v2_4.toString());
                if (!this.b()) {
                    com.yunke.rpa.api.By.a.P0(2000);
                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.Z(p7)) {
                        if (!this.b()) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                            int v6_19 = this.j();
                            int v0_1 = v0_0.n();
                            int v2_8 = com.yunke.util.GsonUtils.a.d(v6_19);
                            StringBuilder v3_6 = new StringBuilder();
                            v3_6.append("---获取到的我的信息---");
                            v3_6.append(v2_8);
                            com.yunke.util.j.a(v0_1, v3_6.toString());
                            if (!android.text.TextUtils.isEmpty(v6_19.getName())) {
                                if (!this.b()) {
                                    this.c();
                                    int v6_24 = this.i();
                                    if (v6_24 != 0) {
                                        com.yunke.rpa.uni.UiObject.B0(v6_24, 0, 0, 2, 0);
                                    }
                                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.h = 1;
                                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.g = 0;
                                    this.A(p7);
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
                } else {
                    return 0;
                }
            } else {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未安装企业微信");
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean M(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.L(p1, p2);
    }

    private final boolean N(int p17, com.yunke.repository.db.table.AppInstanceModel p18, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p19, boolean p20)
    {
        String v6_4;
        int v0_13;
        com.yunke.rpa.api.By v7 = com.yunke.rpa.api.By.a;
        v7.P0(2000);
        int v0_8 = v7.q("android.widget.ListView").w0(1).P(1000);
        if ((v0_8 == 0) || (com.yunke.rpa.uni.BySelector.G(v7.n(0, 0, com.blankj.utilcode.util.g1.d(), v0_8.l().top).m("TextView").w0(1), 0, 1, 0) == null)) {
            v6_4 = 0;
            v0_13 = 0;
        } else {
            String v6_14 = v7.X("com.tencent.wework:id/n8v").w0(1).P(1000);
            if (v6_14 == null) {
                com.yunke.helper.accessibility.n.U0(((float) (v0_8.l().right - 5)), ((float) (v0_8.l().top - 5)), Boolean.FALSE, Boolean.TRUE);
            } else {
                v6_14.r0(0, 1);
            }
            String v6_15;
            int v0_30 = com.yunke.helper.script.Script.a.n();
            if (v6_14 == null) {
                v6_15 = 0;
            } else {
                v6_15 = 1;
            }
            boolean v12_11 = new StringBuilder();
            v12_11.append("点击更多按钮");
            v12_11.append(v6_15);
            com.yunke.util.j.a(v0_30, v12_11.toString());
            v7.P0(1000);
            if (v7.R0("查找聊天记录").w0(1).P(1000) == null) {
            } else {
                int v0_1 = v7.R0("查看全部群成员").w0(1).P(500);
                if (v0_1 == 0) {
                    v0_1 = v7.R0("群公告").w0(1).P(500);
                }
                if (v0_1 == 0) {
                    v0_1 = v7.R0("群聊名称").w0(1).P(500);
                }
                if (v0_1 == 0) {
                    v0_1 = v7.R0("群二维码").w0(1).P(500);
                }
                if (v0_1 == 0) {
                    int v0_9 = v7.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(1000);
                    if (v0_9 != 0) {
                        int v0_10;
                        if (v0_9.size() != 1) {
                            if (v0_9.size() <= 1) {
                                v0_10 = 0;
                            } else {
                                v0_10 = ((com.yunke.rpa.uni.UiObject) v0_9.get(1));
                            }
                        } else {
                            v0_10 = ((com.yunke.rpa.uni.UiObject) v0_9.get(0));
                        }
                        if (v0_10 != 0) {
                            if (v0_10.p() > 2) {
                                v0_13 = 2;
                            } else {
                                v0_13 = 1;
                            }
                            if (v0_13 != 2) {
                                v6_4 = 0;
                            } else {
                                String v6_3 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.a;
                                if (!v6_3.y(0)) {
                                } else {
                                    v6_4 = v6_3.x();
                                }
                            }
                            v7.g(0, 1);
                            com.yunke.rpa.api.By.Q0(v7, 0, 1, 0);
                            boolean v12_1;
                            if (v6_4 != null) {
                                v12_1 = v6_4;
                            } else {
                                v12_1 = "";
                            }
                            p19.setMineGroupNickName(v12_1);
                            boolean v12_2 = com.yunke.helper.script.Script.a;
                            com.yunke.util.j.a(v12_2.n(), p19.getThirdFriendNickName());
                            if (!android.text.TextUtils.isEmpty(p19.getThirdFriendNickName())) {
                                String v13_3 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e;
                                if ((v0_13 == v13_3) || (v13_3 == null)) {
                                    String v13_4 = v12_2.n();
                                    String v14_1 = p19.getThirdFriendNickName();
                                    StringBuilder v15_1 = new StringBuilder();
                                    v15_1.append("进入消息列表---historyModel.thirdFriendNickName---");
                                    v15_1.append(v14_1);
                                    v15_1.append("---");
                                    v15_1.append(v0_13);
                                    com.yunke.util.j.a(v13_4, v15_1.toString());
                                    if (v0_13 != 0) {
                                        String v4_4;
                                        if (v0_13 != 1) {
                                            v4_4 = 2;
                                        } else {
                                            v4_4 = 1;
                                        }
                                        p19.setDialogType(v4_4);
                                        com.yunke.rpa.api.By.Q0(v7, 0, 1, 0);
                                        p19.setType("message_reply_qw");
                                        this.k("", p17, p19, v0_13, v6_4, p20);
                                        int v0_17 = v12_2.n();
                                        String v1_4 = p19.getUnreads().size();
                                        String v2_2 = new StringBuilder();
                                        v2_2.append("--historyModel.unreads.size--");
                                        v2_2.append(v1_4);
                                        com.yunke.util.j.a(v0_17, v2_2.toString());
                                        if (p19.getUnreads().size() > 0) {
                                            int v0_21 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                            String v1_6 = p19.getThirdFriendNickName();
                                            String v2_4 = new StringBuilder();
                                            v2_4.append(v1_6);
                                            v2_4.append("获取消息完成");
                                            v0_21.f(v2_4.toString());
                                            int v0_22 = v12_2.n();
                                            String v2_6 = p19.getThirdFriendNickName();
                                            String v4_8 = new StringBuilder();
                                            v4_8.append(v2_6);
                                            v4_8.append("获取消息完成");
                                            com.yunke.util.j.a(v0_22, v4_8.toString());
                                            this.a(p19);
                                            String v1_9 = v12_2.n();
                                            String v2_8 = com.yunke.util.GsonUtils.a.d(p19);
                                            StringBuilder v3_2 = new StringBuilder();
                                            v3_2.append("获取内容实体---");
                                            v3_2.append(v2_8);
                                            com.yunke.util.j.a(v1_9, v3_2.toString());
                                        }
                                    }
                                }
                            }
                            v7.g(0, 1);
                            v7.P0(1500);
                            if (com.yunke.helper.script.util.WeworkScriptUtil.a.w("消息") == null) {
                                v7.g(0, 1);
                                v7.P0(1000);
                            }
                            return 1;
                        }
                    }
                    v0_13 = 0;
                }
            }
        }
    }

    static synthetic boolean O(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg p0, int p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.N(p1, p2, p3, p4);
    }

    private final boolean P()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
        com.yunke.rpa.api.By v0_4 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v1_4 = v0_4.q("android.widget.CheckedTextView").n0("消息").w0(1).P(1000);
        if (v1_4 != null) {
            v1_4.r0(0, 1);
            v0_4.P0(1000);
            return 1;
        } else {
            return 0;
        }
    }

    private final void a(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p5)
    {
        if (p5.getThirdFriendId().length() <= 0) {
            if (p5.getRoomNameInfo().length() <= 0) {
                java.util.List v0_1 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b;
                if ((v0_1 == null) || (!v0_1.isEmpty())) {
                    java.util.List v0_2 = v0_1.iterator();
                    while (v0_2.hasNext()) {
                        int v1_3 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_2.next());
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getThirdFriendNickName(), p5.getThirdFriendNickName())) && ((kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getThirdUserId(), p5.getThirdUserId())) && (v1_3.getThirdFriendNickName().length() > 0))) {
                            return;
                        }
                    }
                }
            } else {
                java.util.List v0_4 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b;
                if ((v0_4 == null) || (!v0_4.isEmpty())) {
                    java.util.List v0_5 = v0_4.iterator();
                    while (v0_5.hasNext()) {
                        int v1_9 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_5.next());
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_9.getRoomNameInfo(), p5.getRoomNameInfo())) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_9.getThirdUserId(), p5.getThirdUserId()))) {
                            return;
                        }
                    }
                }
            }
        } else {
            java.util.List v0_7 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b;
            if ((v0_7 == null) || (!v0_7.isEmpty())) {
                java.util.List v0_8 = v0_7.iterator();
                while (v0_8.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_8.next()).getThirdFriendId(), p5.getThirdFriendId())) {
                        return;
                    }
                }
            }
        }
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b.add(p5);
        return;
    }

    private final boolean b()
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        boolean v1 = v0_0.h();
        if (v1) {
            String v2_1 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.j;
            if (v2_1 == null) {
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.j = (v2_1 + 1);
                com.yunke.util.j.a(v0_0.n(), "任务主动中断");
            }
        }
        return v1;
    }

    private final boolean e()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_3 = com.yunke.helper.script.util.WeworkScriptUtil.a.w("消息");
        if (v0_3 == null) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "-----clickWxHome---false");
            return 0;
        } else {
            int v2_0 = v0_3.u0();
            if (v2_0 != 0) {
                com.yunke.rpa.api.By v4_0 = com.yunke.rpa.api.By.a;
                android.view.accessibility.AccessibilityNodeInfo v0_7 = v4_0.n(v2_0.l().left, v2_0.l().top, v2_0.l().right, v0_3.l().top).m("android.widget.TextView").w0(1).P(1000);
                if (v0_7 == null) {
                    v4_0.w(v2_0.unwrap(), 0, 1);
                    v4_0.w(v2_0.unwrap(), 0, 1);
                } else {
                    int v5_6 = (v0_7.l().left + ((v0_7.l().right - v0_7.l().left) / 2));
                    int v6_2 = (v0_7.l().top + ((v0_7.l().bottom - v0_7.l().top) / 2));
                    v4_0.v0(v5_6, v6_2, 30, 0, 1);
                    v4_0.P0(200);
                    v4_0.v0(v5_6, v6_2, 30, 0, 1);
                }
            } else {
                int v2_9 = com.yunke.rpa.api.By.a;
                v2_9.w(v0_3.unwrap(), 0, 1);
                v2_9.w(v0_3.unwrap(), 0, 1);
            }
            return 1;
        }
    }

    private final int f(String p5)
    {
        String v3_1 = 0;
        int v5_5 = kotlin.text.Regex.find$default(new kotlin.text.Regex("(\\d+)条未读"), p5, 0, 2, 0);
        if (v5_5 != 0) {
            int v5_1 = v5_5.getGroupValues();
            if (v5_1 != 0) {
                v3_1 = ((String) kotlin.collections.CollectionsKt.getOrNull(v5_1, 1));
            }
        }
        if (v3_1 != null) {
            int v5_3 = kotlin.text.StringsKt.toIntOrNull(v3_1);
            if (v5_3 != 0) {
                return v5_3.intValue();
            }
        }
        return 0;
    }

    private final com.yunke.rpa.uni.UiObject g(java.util.List p8)
    {
        if (!p8.isEmpty()) {
            int v2_1;
            com.yunke.rpa.uni.UiObject v1_0 = ((com.yunke.rpa.uni.UiObject) p8.get(0));
            int v2_3 = ((com.yunke.rpa.uni.UiObject) p8.get(0));
            if (v2_3 == 0) {
                v2_1 = 0;
            } else {
                int v2_0 = v2_3.l();
                if (v2_0 == 0) {
                } else {
                    v2_1 = v2_0.bottom;
                }
            }
            int v3 = p8.size();
            int v4 = 1;
            while (v4 < v3) {
                int v6_1;
                com.yunke.rpa.uni.UiObject v5_1 = ((com.yunke.rpa.uni.UiObject) p8.get(v4));
                if (v5_1 == null) {
                    v6_1 = 0;
                } else {
                    int v6_0 = v5_1.l();
                    if (v6_0 == 0) {
                    } else {
                        v6_1 = v6_0.bottom;
                    }
                }
                if (v6_1 > v2_1) {
                    v1_0 = v5_1;
                    v2_1 = v6_1;
                }
                v4++;
            }
            return v1_0;
        } else {
            return 0;
        }
    }

    private final com.yunke.rpa.uni.UiObject h(com.yunke.rpa.uni.UiObject p3, java.util.List p4)
    {
        java.util.Iterator v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            com.yunke.rpa.uni.UiObject v0_2 = p3.N(com.yunke.rpa.api.By.a.X(((String) v4_1.next())).w0(1));
            if (v0_2 != null) {
                return v0_2;
            }
        }
        return 0;
    }

    private final com.yunke.rpa.uni.UiObject i()
    {
        java.util.Iterator v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(2000);
        java.util.Iterator v0_1 = v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v0_1 != null) && (!v0_1.isEmpty())) {
            Object v2_2;
            java.util.Iterator v0_2 = v0_1.iterator();
            if (v0_2.hasNext()) {
                v2_2 = v0_2.next();
                if (v0_2.hasNext()) {
                    int v3_4 = ((com.yunke.rpa.uni.UiObject) v2_2).l().bottom;
                    do {
                        boolean v4_0 = v0_2.next();
                        int v5_3 = ((com.yunke.rpa.uni.UiObject) v4_0).l().bottom;
                        if (v3_4 < v5_3) {
                            v2_2 = v4_0;
                            v3_4 = v5_3;
                        }
                    } while(v0_2.hasNext());
                }
            } else {
                v2_2 = 0;
            }
            Object v2_3 = ((com.yunke.rpa.uni.UiObject) v2_2);
            if (v2_3 != null) {
                return v2_3;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.repository.model.TiktokSendActionModel j()
    {
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
        int v0_2 = com.yunke.helper.script.util.WeworkScriptUtil.a;
        String v1_10 = v0_2.w("我");
        int v9 = 1;
        if (v1_10 != null) {
            int v11_6 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v11_6.n(), "---getMineContent--222");
            v1_10.r0(0, 1);
            String v1_22 = com.yunke.rpa.api.By.a;
            v1_22.P0(2000);
            int v3_3 = com.yunke.rpa.uni.BySelector.Q(v1_22.q("TextView").n0("对外名片"), 0, 1, 0);
            if (v3_3 != 0) {
                com.yunke.util.j.a(v11_6.n(), "---getMineContent--333");
                int v3_4 = v3_3.l();
                int v11_12 = com.yunke.rpa.uni.BySelector.Q(v1_22.q("ImageView").h((com.blankj.utilcode.util.g1.i() / 2), 0, com.blankj.utilcode.util.g1.i(), v3_4.top).w0(v9), 0, v9, 0);
                if (v11_12 != 0) {
                    String v12_9;
                    int v11_13 = v11_12.l();
                    String v12_8 = com.yunke.rpa.uni.BySelector.Q(v1_22.q("TextView").h(0, (v11_13.top - 100), v11_13.left, v11_13.centerX()), 0, 1, 0);
                    String v13_4 = "";
                    if (v12_8 == null) {
                        v12_9 = "";
                    } else {
                        v12_9 = String.valueOf(v12_8.getText());
                    }
                    String v1_25 = com.yunke.rpa.uni.BySelector.Q(v1_22.q("TextView").h(0, v11_13.bottom, v11_13.left, v3_4.top), 0, 1, 0);
                    if (v1_25 != null) {
                        v13_4 = String.valueOf(v1_25.getText());
                    }
                    if ((!android.text.TextUtils.isEmpty(v12_9)) && (!android.text.TextUtils.isEmpty(v13_4))) {
                        String v1_1 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
                        if (v1_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                            v1_1 = 0;
                        }
                        v1_1.setName(v13_4);
                        String v1_2 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
                        if (v1_2 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                            v1_2 = 0;
                        }
                        v1_2.setEnterprise(v12_9);
                    }
                }
            }
            int v0_1 = v0_2.w("消息");
            if (v0_1 != 0) {
                v0_1.r0(0, 1);
            }
        } else {
            com.yunke.rpa.api.By v4_1;
            String v1_3 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v1_3.n(), "---getMineContent--111");
            com.yunke.rpa.api.By v4_0 = v0_2.w("消息");
            if (v4_0 == null) {
                v4_1 = 0;
            } else {
                v4_0.r0(0, 1);
                v4_1 = kotlin.Unit.INSTANCE;
            }
            if (v4_1 != null) {
                String v1_5;
                com.yunke.rpa.api.By v4_2 = com.yunke.rpa.api.By.a;
                v4_2.P0(1500);
                int v2_1 = v4_2.q("androidx.recyclerview.widget.RecyclerView").w0(1).P(2000);
                if (v2_1 == 0) {
                    v1_5 = 0;
                } else {
                    com.yunke.helper.accessibility.n.w1(v2_1, Boolean.FALSE, Boolean.TRUE);
                    v4_2.P0(800);
                    com.yunke.util.j.a(v1_3.n(), "横向滚动");
                    v1_5 = kotlin.Unit.INSTANCE;
                }
                if (v1_5 != null) {
                    if ((v4_2.R0("高级功能").w0(1).P(5000) != null) || (v4_2.R0("设置").w0(1).P(5000) != null)) {
                        int v0_3 = v0_2.C();
                        if (v0_3 != 0) {
                            String v1_17 = ((com.yunke.rpa.uni.UiObject) v0_3.component1());
                            int v0_5 = ((com.yunke.rpa.uni.UiObject) v0_3.component2());
                            if (v0_5 != 0) {
                                int v2_6 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
                                if (v2_6 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                    v2_6 = 0;
                                }
                                v2_6.setId(v0_5.Q0());
                                int v0_7 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
                                if (v0_7 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                    v0_7 = 0;
                                }
                                v0_7.setName(v1_17.Q0());
                            } else {
                                int v0_13 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
                                if (v0_13 != 0) {
                                    return v0_13;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                    return 0;
                                }
                            }
                        }
                        v4_2.g(0, 1);
                    } else {
                        int v0_14 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
                        if (v0_14 != 0) {
                            return v0_14;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                            return 0;
                        }
                    }
                } else {
                    int v0_15 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
                    if (v0_15 != 0) {
                        return v0_15;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                        return 0;
                    }
                }
            } else {
                int v0_16 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
                if (v0_16 != 0) {
                    return v0_16;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                    return 0;
                }
            }
        }
        com.yunke.rpa.api.By.Q0(com.yunke.rpa.api.By.a, 0, 1, 0);
        int v0_10 = com.yunke.helper.script.Script.a.n();
        int v2_7 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
        if (v2_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v2_7 = 0;
        }
        com.yunke.util.j.a(v0_10, com.yunke.util.GsonUtils.a.d(v2_7));
        int v0_12 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.c;
        if (v0_12 != 0) {
            return v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            return 0;
        }
    }

    private final boolean k(String p40, int p41, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p42, int p43, String p44, boolean p45)
    {
        boolean v2_0 = p42;
        StringBuilder v6_0 = p43;
        int v10_24 = 1;
        boolean v1_1 = p41;
        if ((p45 != null) && (p41 == 1)) {
            v1_1 = 10;
        }
        int v11 = v1_1;
        boolean v12_0 = 0;
        int v3_0 = 1;
        boolean v1_0 = 0;
        while(true) {
            com.yunke.rpa.uni.UiObject v13 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(v10_24).P(1000);
            if (v13 != null) {
                int v4_3 = v13.p();
                String v5_11 = com.yunke.helper.script.Script.a.n();
                String v7_9 = new StringBuilder();
                v7_9.append("getPrivateMsgAll---count--");
                v7_9.append(v4_3);
                v7_9.append("---nickName");
                v7_9.append(p44);
                com.yunke.util.j.a(v5_11, v7_9.toString());
                String v14_17 = (v4_3 - v10_24);
                while (-1 < v14_17) {
                    if (!this.b()) {
                        int v4_13 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                        if (!v4_13.j(v2_0, v1_0)) {
                            int v26_1;
                            int v4_10;
                            java.util.List v41_1;
                            int v17_1;
                            int v16_6;
                            String v5_13 = com.yunke.helper.script.Script.a;
                            com.yunke.util.j.a(v5_13.n(), "getPrivateMsgAll---111");
                            int v15_21 = (v1_0 + 1);
                            boolean v1_6 = v13.o(v14_17);
                            if (v1_6) {
                                if (v1_6.isVisibleToUser()) {
                                    String v7_15 = v5_13.n();
                                    int v8_12 = new StringBuilder();
                                    v8_12.append("getPrivateMsgAll---444--index--");
                                    v8_12.append(v14_17);
                                    com.yunke.util.j.a(v7_15, v8_12.toString());
                                    String v7_16 = com.yunke.rpa.api.By.a;
                                    int v16_8 = v10_24;
                                    v41_1 = v3_0;
                                    int v3_37 = kotlin.collections.CollectionsKt.sortedWith(v1_6.I(v7_16.q("android.widget.TextView").w0(v10_24)), new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$getPrivateMsgAll$$inlined$thenByDescending$2(new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$getPrivateMsgAll$$inlined$thenByDescending$1(new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$getPrivateMsgAll$$inlined$compareBy$1())));
                                    if (!v3_37.isEmpty()) {
                                        String v7_6;
                                        com.yunke.helper.script.Script v45_4 = v5_13;
                                        com.yunke.util.j.a(v5_13.n(), "getPrivateMsgAll---666");
                                        String v5_4 = v1_6.I(v7_16.q("ImageView").w0(v16_8));
                                        if ((v5_4.isEmpty()) || (((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v5_4)).l().left >= 200)) {
                                            v7_6 = 0;
                                        } else {
                                            v7_6 = 1;
                                        }
                                        com.yunke.rpa.uni.UiObject v24_1;
                                        int v10_8;
                                        int v10_1 = v45_4.n();
                                        com.yunke.rpa.uni.UiObject v18_0 = v5_4;
                                        String v5_5 = (v5_4.isEmpty() ^ 1);
                                        v17_1 = v15_21;
                                        int v15_1 = new StringBuilder();
                                        v15_1.append("getPrivateMsgAll---imageViewList---");
                                        v15_1.append(v5_5);
                                        v15_1.append("---isLeft---");
                                        v15_1.append(v7_6);
                                        com.yunke.util.j.a(v10_1, v15_1.toString());
                                        String v5_9 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                        int v8_1 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a;
                                        int v10_3 = this.h(v1_6, v8_1.d());
                                        this.h(v1_6, v8_1.e());
                                        int v15_4 = this.h(v1_6, v8_1.c());
                                        com.yunke.rpa.uni.UiObject v20_2 = v8_1;
                                        com.yunke.rpa.uni.UiObject v21_1 = this.h(v1_6, v20_2.g());
                                        com.yunke.rpa.uni.UiObject v20_3 = this.h(v1_6, v20_2.f());
                                        com.yunke.rpa.uni.UiObject v22_1 = v10_3;
                                        if ((v6_0 != 1) || ((!v3_37.isEmpty()) || (v18_0.isEmpty()))) {
                                            v24_1 = v15_4;
                                            if (!v3_37.isEmpty()) {
                                                int v10_10 = this.g(v3_37);
                                                if (v10_10 != 0) {
                                                    boolean v12_1 = v45_4.n();
                                                    int v15_6 = v10_10.Q0();
                                                    String v25_1 = v10_10;
                                                    int v10_12 = new StringBuilder();
                                                    v26_1 = v14_17;
                                                    v10_12.append("getPrivateMsgAll---messageView--");
                                                    v10_12.append(v15_6);
                                                    com.yunke.util.j.a(v12_1, v10_12.toString());
                                                    v10_8 = v25_1.Q0();
                                                    if ((!android.text.TextUtils.isEmpty(v10_8)) && ((v3_37.size() >= 2) && ((kotlin.jvm.internal.Intrinsics.areEqual("转换完成", v10_8)) || (this.p(v10_8))))) {
                                                        v10_8 = ((com.yunke.rpa.uni.UiObject) v3_37.get((v3_37.size() - 2))).Q0();
                                                    }
                                                    boolean v12_7 = v45_4.n();
                                                    String v14_2 = new StringBuilder();
                                                    v14_2.append("getPrivateMsgAll---msgStr222--");
                                                    v14_2.append(v10_8);
                                                    com.yunke.util.j.a(v12_7, v14_2.toString());
                                                } else {
                                                    com.yunke.util.j.a(v45_4.n(), "getPrivateMsgAll---messageView is null");
                                                    if (v14_17 != null) {
                                                        v3_0 = v41_1;
                                                        v26_1 = v14_17;
                                                        v4_10 = 0;
                                                        v16_6 = 1;
                                                        v14_17 = (v26_1 - 1);
                                                        v6_0 = p43;
                                                        v12_0 = v4_10;
                                                        v10_24 = v16_6;
                                                        v1_0 = v17_1;
                                                    } else {
                                                        if (this.z(v13)) {
                                                            v3_0 = v41_1;
                                                            v1_0 = v17_1;
                                                            v4_10 = 0;
                                                            int v16_1 = 1;
                                                            v6_0 = p43;
                                                            v12_0 = v4_10;
                                                            v10_24 = v16_1;
                                                        } else {
                                                            return 1;
                                                        }
                                                    }
                                                }
                                            } else {
                                                boolean v1_25 = v45_4.n();
                                                int v3_30 = new StringBuilder();
                                                v3_30.append("getPrivateMsgAll---555--index--");
                                                v3_30.append(v14_17);
                                                com.yunke.util.j.a(v1_25, v3_30.toString());
                                                if (v14_17 != null) {
                                                } else {
                                                    if (this.z(v13)) {
                                                    } else {
                                                        return 1;
                                                    }
                                                }
                                            }
                                        } else {
                                            v24_1 = v15_4;
                                            if (v18_0.size() == 2) {
                                                v10_8 = "";
                                                v26_1 = v14_17;
                                            }
                                        }
                                        boolean v12_8;
                                        if (v4_13.i(v7_6, v2_0, v11)) {
                                            v12_8 = v41_1;
                                        } else {
                                            v12_8 = 0;
                                        }
                                        int v15_11;
                                        int v4_5 = v45_4.n();
                                        String v14_5 = new StringBuilder();
                                        v14_5.append("getPrivateMsgAll---msgStr--");
                                        v14_5.append(v10_8);
                                        com.yunke.util.j.a(v4_5, v14_5.toString());
                                        int v4_7 = com.yunke.helper.autoTask.AiGetAppSettingUtil.n(com.yunke.helper.autoTask.AiGetAppSettingUtil.a, 0, 1, 0);
                                        boolean v2_2 = v45_4.n();
                                        if (v24_1 != null) {
                                            v15_11 = 0;
                                        } else {
                                            v15_11 = 1;
                                        }
                                        int v3_10;
                                        boolean v2_22;
                                        String v14_9 = new StringBuilder();
                                        String v25_2 = v10_8;
                                        v14_9.append("图片、视频内容");
                                        v14_9.append(v15_11);
                                        com.yunke.util.j.a(v2_2, v14_9.toString());
                                        if ((v18_0.isEmpty()) || ((v18_0.size() != 2) || ((!v3_37.isEmpty()) && ((v3_37.size() != 1) && (v24_1 == null))))) {
                                            v3_10 = "";
                                            v2_22 = 0;
                                            int v15_19;
                                            if (!v2_22) {
                                                int v10_25;
                                                if (v22_1 == null) {
                                                    v10_25 = v25_2;
                                                } else {
                                                    v10_25 = v22_1.Q0();
                                                }
                                                if (this.w(v4_7)) {
                                                    v3_10 = v10_25;
                                                } else {
                                                    v3_10 = "";
                                                }
                                                if ((!android.text.TextUtils.isEmpty(v3_10)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_10, "无内容"))) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---777");
                                                    v4_10 = 0;
                                                    v15_19 = 2;
                                                    if (!kotlin.text.StringsKt.contains$default(v3_10, "现在可以开始聊天了", 0, 2, 0)) {
                                                        if ((kotlin.text.StringsKt.contains$default(v3_10, "你们已成为朋友", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v3_10, "和朋友打个招呼吧", 0, 2, 0)) || ((this.u(v3_10)) || ((kotlin.text.StringsKt.contains$default(v3_10, "回车键发送消息上线啦", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v3_10, "并向你发起聊天", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v3_10, "撤回了一条消息", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v3_10, "你修改群名为", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v3_10, "你邀请微信的", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v3_10, "填写群名称", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v3_10, "此群为外部群", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v3_10, "移出了外部群", 0, 2, 0)) || ((kotlin.jvm.internal.Intrinsics.areEqual(v3_10, "个人名片")) || ((kotlin.text.StringsKt.contains$default(v3_10, "你关注或回复对方之前", 0, 2, 0)) || ((kotlin.text.StringsKt.contains$default(v3_10, "消息发出2分钟后无法撤回", 0, 2, 0)) || (kotlin.text.StringsKt.endsWith$default(v3_10, "加入了外部群", 0, 2, 0)))))))))))))))) {
                                                            v2_0 = p42;
                                                            v16_6 = 1;
                                                            v3_0 = v12_8;
                                                        } else {
                                                            if (kotlin.text.StringsKt.endsWith$default(v3_10, "加入了群聊", 0, 2, 0)) {
                                                                v2_0 = p42;
                                                                v4_10 = 0;
                                                            }
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    v2_0 = p42;
                                                    v4_10 = 0;
                                                    if (v26_1 != 0) {
                                                    } else {
                                                        if (this.z(v13)) {
                                                            v16_1 = 1;
                                                            v3_0 = v12_8;
                                                            v1_0 = v17_1;
                                                        } else {
                                                            return 1;
                                                        }
                                                    }
                                                }
                                            } else {
                                                v5_9.setType("");
                                                v15_19 = 2;
                                            }
                                            if ((v6_0 == v15_19) && (!android.text.TextUtils.isEmpty(p44))) {
                                                boolean v2_69 = new StringBuilder();
                                                v2_69.append("@");
                                                v2_69.append(p44);
                                                if (kotlin.text.StringsKt.contains$default(v3_10, v2_69.toString(), 0, v15_19, 0)) {
                                                    v5_9.setIstoSend("1");
                                                }
                                            }
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---888");
                                            v5_9.setContent(v3_10);
                                            if ((v6_0 == 2) && (v7_6 != null)) {
                                                boolean v1_3 = this.h(v1_6, com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$WwIds.a.b());
                                                if (v1_3) {
                                                    boolean v1_5 = kotlin.collections.CollectionsKt.sortedWith(v1_3.I(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1)), new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$getPrivateMsgAll$lambda$31$$inlined$thenByDescending$2(new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$getPrivateMsgAll$lambda$31$$inlined$thenByDescending$1(new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$getPrivateMsgAll$lambda$31$$inlined$compareBy$1())));
                                                    if (!v1_5.isEmpty()) {
                                                        boolean v2_85 = v1_5.size();
                                                        int v3_20 = 0;
                                                        while (v3_20 < v2_85) {
                                                            int v4_21 = ((com.yunke.rpa.uni.UiObject) v1_5.get(v3_20));
                                                            if (v3_20 == 1) {
                                                                int v4_22;
                                                                String v27_1 = v4_21.Q0();
                                                                if (v27_1 == null) {
                                                                    v4_22 = "";
                                                                } else {
                                                                    v4_22 = kotlin.text.StringsKt.replace$default(v27_1, "＠", "", 0, 4, 0);
                                                                    if (v4_22 == 0) {
                                                                    }
                                                                }
                                                                v5_9.setGroupMemberCompanyName(v4_22);
                                                            } else {
                                                                if (v3_20 == 2) {
                                                                    v5_9.setGroupMemberNickName(v4_21.Q0());
                                                                }
                                                            }
                                                            v3_20++;
                                                        }
                                                    }
                                                }
                                            }
                                            if (v21_1 != null) {
                                                v5_9.setQuoteMessageNickName(kotlin.text.StringsKt.removeSuffix(v21_1.Q0(), "："));
                                            }
                                            if (v20_3 != null) {
                                                v5_9.setQuoteInfo(v20_3.Q0());
                                            }
                                            boolean v1_10 = com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a;
                                            if (!v1_10.k(v7_6, v12_8)) {
                                                v2_0 = p42;
                                                int v3_21 = com.yunke.helper.script.Script.a;
                                                int v4_17 = v3_21.n();
                                                String v5_15 = com.yunke.util.GsonUtils.a.d(p42);
                                                StringBuilder v6_2 = new StringBuilder();
                                                v6_2.append("getPrivateMsgAll---101010----historyModel--");
                                                v6_2.append(v5_15);
                                                com.yunke.util.j.a(v4_17, v6_2.toString());
                                                if (!v1_10.l(p42)) {
                                                    v4_10 = 0;
                                                    if (v26_1 != 0) {
                                                        if (v26_1 != 0) {
                                                        } else {
                                                            boolean v1_16 = com.yunke.helper.script.Script.a;
                                                            com.yunke.util.j.a(v1_16.n(), "getPrivateMsgAll---ss--22");
                                                            if (this.z(v13)) {
                                                            } else {
                                                                com.yunke.util.j.a(v1_16.n(), "getPrivateMsgAll---ss--33");
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.util.j.a(v3_21.n(), "getPrivateMsgAll---ss--221");
                                                        if (this.z(v13)) {
                                                        } else {
                                                            com.yunke.util.j.a(v3_21.n(), "getPrivateMsgAll---ss--331");
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.util.j.a(v3_21.n(), "getPrivateMsgAll---ss--11");
                                                    return 0;
                                                }
                                            } else {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getPrivateMsgAll---999");
                                                v2_0 = p42;
                                                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.b(v1_10, p42, v5_9, 0, 0, v6_0, 12, 0);
                                                v4_10 = 0;
                                            }
                                            return 1;
                                        } else {
                                            int v10_21;
                                            if (v24_1 != null) {
                                                v10_21 = v24_1;
                                            } else {
                                                int v10_23;
                                                boolean v2_7 = v18_0.iterator();
                                                if (v2_7.hasNext()) {
                                                    v10_23 = v2_7.next();
                                                    if (v2_7.hasNext()) {
                                                        String v14_14 = ((com.yunke.rpa.uni.UiObject) v10_23).l().bottom;
                                                        while(true) {
                                                            int v15_13 = v2_7.next();
                                                            com.yunke.helper.script.Script v45_1 = v2_7;
                                                            boolean v2_9 = ((com.yunke.rpa.uni.UiObject) v15_13).l().bottom;
                                                            if (v14_14 < v2_9) {
                                                                v14_14 = v2_9;
                                                                v10_23 = v15_13;
                                                            }
                                                            if (!v45_1.hasNext()) {
                                                                break;
                                                            }
                                                            v2_7 = v45_1;
                                                        }
                                                    }
                                                } else {
                                                    v10_23 = 0;
                                                }
                                                v10_21 = ((com.yunke.rpa.uni.UiObject) v10_23);
                                            }
                                            if (v10_21 != 0) {
                                                boolean v2_13;
                                                int v15_14 = 1;
                                                if (!v3_37.isEmpty()) {
                                                    if (v3_37.size() != 1) {
                                                        if (v24_1 == null) {
                                                            v2_13 = 0;
                                                        } else {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "第三个判断");
                                                            v2_13 = 1;
                                                        }
                                                        v15_14 = 0;
                                                    } else {
                                                        int v3_6;
                                                        boolean v2_19;
                                                        if (((com.yunke.rpa.uni.UiObject) v3_37.get(0)).l().bottom >= v10_21.l().top) {
                                                            v2_19 = 0;
                                                            v3_6 = 1;
                                                        } else {
                                                            v2_19 = 1;
                                                            v3_6 = 0;
                                                        }
                                                        String v14_16 = com.yunke.helper.script.Script.a.n();
                                                        int v15_16 = new StringBuilder();
                                                        com.yunke.helper.script.Script v45_2 = v3_6;
                                                        v15_16.append("第二个判断imageMsg==");
                                                        v15_16.append(v2_19);
                                                        com.yunke.util.j.a(v14_16, v15_16.toString());
                                                        v15_14 = v2_19;
                                                        v2_13 = v45_2;
                                                    }
                                                } else {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "第一个判断");
                                                    v2_13 = 0;
                                                }
                                                if ((v15_14 == 0) && (!v2_13)) {
                                                } else {
                                                    boolean v2_23;
                                                    if (v15_14 == 0) {
                                                        if (!v2_13) {
                                                            v2_23 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.e;
                                                        } else {
                                                            v2_23 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.f;
                                                        }
                                                    } else {
                                                        v2_23 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.e;
                                                    }
                                                    int v3_11 = com.yunke.helper.script.Script.a;
                                                    String v14_18 = v3_11.n();
                                                    int v15_18 = new StringBuilder();
                                                    com.yunke.helper.script.Script v45_3 = v3_11;
                                                    v15_18.append("mediaType===");
                                                    v15_18.append(v2_23);
                                                    v15_18.append("--settingList===");
                                                    v15_18.append(v4_7);
                                                    com.yunke.util.j.a(v14_18, v15_18.toString());
                                                    if ((v12_8) && (this.t(v2_23, v4_7))) {
                                                        boolean v2_24 = this.C(v10_21, v12_8, v2_23);
                                                        v3_10 = ((String) v2_24.component1());
                                                        v5_9.setType(((String) v2_24.component2()));
                                                        if ((v12_8) && (!android.text.TextUtils.isEmpty(v3_10))) {
                                                            v2_22 = 1;
                                                        } else {
                                                            com.yunke.util.j.a(v45_3.n(), "22222222222233333333");
                                                            if (v26_1 != 0) {
                                                            } else {
                                                                if (!this.z(v13)) {
                                                                    return 1;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        boolean v1_20 = v45_3.n();
                                                        boolean v2_94 = v2_23.d();
                                                        int v3_27 = new StringBuilder();
                                                        v3_27.append("isFromLeft==");
                                                        v3_27.append(v12_8);
                                                        v3_27.append("--媒体类型");
                                                        v3_27.append(v2_94);
                                                        v3_27.append("不在接收配置中，跳过处理");
                                                        com.yunke.util.j.a(v1_20, v3_27.toString());
                                                        if (v26_1 != 0) {
                                                        } else {
                                                            if (!this.z(v13)) {
                                                                return 1;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                if (v26_1 != 0) {
                                                } else {
                                                    if (!this.z(v13)) {
                                                        return 1;
                                                    }
                                                }
                                            }
                                            v2_0 = p42;
                                            v4_10 = 0;
                                        }
                                    } else {
                                        boolean v1_27 = v5_13.n();
                                        int v3_33 = new StringBuilder();
                                        v3_33.append("getPrivateMsgAll---555--index--");
                                        v3_33.append(v14_17);
                                        com.yunke.util.j.a(v1_27, v3_33.toString());
                                        if (v14_17 != null) {
                                            v17_1 = v15_21;
                                        } else {
                                            if (this.z(v13)) {
                                                v17_1 = v15_21;
                                            } else {
                                                return v16_8;
                                            }
                                        }
                                    }
                                } else {
                                    boolean v1_29 = v5_13.n();
                                    int v4_27 = new StringBuilder();
                                    v4_27.append("getPrivateMsgAll---333--index--");
                                    v4_27.append(v14_17);
                                    com.yunke.util.j.a(v1_29, v4_27.toString());
                                    if (v14_17 != null) {
                                        v41_1 = v3_0;
                                    } else {
                                        if (this.z(v13)) {
                                            v41_1 = v3_0;
                                        } else {
                                            return v10_24;
                                        }
                                    }
                                }
                            } else {
                                boolean v1_31 = v5_13.n();
                                int v4_30 = new StringBuilder();
                                v4_30.append("getPrivateMsgAll---222--index--");
                                v4_30.append(v14_17);
                                com.yunke.util.j.a(v1_31, v4_30.toString());
                                if (v14_17 != null) {
                                } else {
                                    if (this.z(v13)) {
                                    } else {
                                        return v10_24;
                                    }
                                }
                            }
                        } else {
                            return v10_24;
                        }
                    } else {
                        return v12_0;
                    }
                }
                v16_1 = v10_24;
                v4_10 = v12_0;
            } else {
                return v12_0;
            }
        }
        return v10_24;
    }

    static synthetic boolean l(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg p7, String p8, int p9, com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p10, int p11, String p12, boolean p13, int p14, Object p15)
    {
        if ((p14 & 8) != 0) {
            p11 = 1;
        }
        return p7.k(p8, p9, p10, p11, p12, p13);
    }

    private final com.yunke.rpa.uni.UiObject m()
    {
        com.yunke.rpa.uni.UiObject v0_7 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        if ((v0_7 != null) && (!v0_7.isEmpty())) {
            int v3_1 = v0_7.size();
            if (v3_1 == 1) {
                return ((com.yunke.rpa.uni.UiObject) v0_7.get(0));
            } else {
                if (v3_1 == 2) {
                    return ((com.yunke.rpa.uni.UiObject) v0_7.get(1));
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    private final boolean n(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p9)
    {
        String v0_0 = p9.getThirdFriendNickName();
        if (android.text.TextUtils.isEmpty(p9.getThirdFriendNickName())) {
            int v1_1;
            int v1_0 = com.yunke.rpa.api.By.a;
            int v5_3 = v1_0.X("com.smile.gifmaker:id/navi_title_view").w0(1).P(2000);
            if (v5_3 == 0) {
                v1_1 = 0;
            } else {
                v0_0 = ((com.yunke.rpa.uni.UiObject) v5_3.I(v1_0.q("android.widget.TextView").w0(1)).get(0)).Q0();
                p9.setThirdFriendNickName(v0_0);
                v1_1 = kotlin.Unit.INSTANCE;
            }
            if (v1_1 == 0) {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "title没找到");
                return 1;
            }
        }
        if ((!kotlin.text.StringsKt.contains$default(v0_0, "新增粉丝", 0, 2, 0)) && ((!android.text.TextUtils.isEmpty(p9.getThirdFriendNickName())) && ((!kotlin.text.StringsKt.contains$default(v0_0, "互动消息", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "朋友再看", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(v0_0, "快手平台消息", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v0_0, "购物消息", 0, 2, 0))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean p(String p3)
    {
        return new kotlin.text.Regex("^\\d+(\\.\\d+)?[MKG]+$").matches(p3);
    }

    private final boolean r(java.util.List p10)
    {
        String v0_0 = com.yunke.helper.script.Script.a;
        com.yunke.util.j.a(v0_0.n(), "isLeftTextView--111");
        int v2_1 = 0;
        if (!p10.isEmpty()) {
            com.yunke.util.j.a(v0_0.n(), "isLeftTextView--222");
            String v1_2 = (com.blankj.utilcode.util.g1.i() / 7);
            String v0_1 = v0_0.n();
            int v3_2 = new StringBuilder();
            v3_2.append("isLeftTextView--333--left--");
            v3_2.append(v1_2);
            com.yunke.util.j.a(v0_1, v3_2.toString());
            String v0_2 = p10.size();
            int v3_4 = 0;
            while (v3_4 < v0_2) {
                com.yunke.helper.script.Script v4_1 = com.yunke.helper.script.Script.a;
                int v5_0 = v4_1.n();
                String v6_3 = ((com.yunke.rpa.uni.UiObject) p10.get(v3_4)).l().left;
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append("isLeftTextView--index--");
                v7_1.append(v3_4);
                v7_1.append("---view[index].bounds().left--");
                v7_1.append(v6_3);
                com.yunke.util.j.a(v5_0, v7_1.toString());
                if (((com.yunke.rpa.uni.UiObject) p10.get(v3_4)).l().left >= v1_2) {
                    v3_4++;
                } else {
                    com.yunke.util.j.a(v4_1.n(), "isLeftTextView--444");
                    v2_1 = 1;
                    break;
                }
            }
            String v10_3 = com.yunke.helper.script.Script.a.n();
            String v0_5 = new StringBuilder();
            v0_5.append("isLeftTextView--555---");
            v0_5.append(v2_1);
            com.yunke.util.j.a(v10_3, v0_5.toString());
            return v2_1;
        } else {
            return 0;
        }
    }

    private final boolean s(com.yunke.rpa.uni.UiObject p3)
    {
        if (p3 != 0) {
            if (p3.l().left >= (com.blankj.utilcode.util.g1.i() / 2)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final boolean t(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a p11, String p12)
    {
        if ((p12) && (p12.length() != 0)) {
            if (p11 != com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.f) {
                boolean v12_1 = kotlin.text.StringsKt.split$default(p12, new String[] {","}), 0, 0, 6, 0);
                String v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_1, 10));
                boolean v12_2 = v12_1.iterator();
                while (v12_2.hasNext()) {
                    v0_2.add(kotlin.text.StringsKt.trim(((String) v12_2.next())).toString());
                }
                String v4_1;
                boolean v12_4 = kotlin.collections.CollectionsKt.toSet(v0_2).contains(p11.c());
                String v0_5 = com.yunke.helper.script.Script.a.n();
                String v1_4 = p11.d();
                String v11_1 = p11.c();
                if (!v12_4) {
                    v4_1 = "跳过";
                } else {
                    v4_1 = "允许";
                }
                StringBuilder v5_2 = new StringBuilder();
                v5_2.append("媒体类型检查 - ");
                v5_2.append(v1_4);
                v5_2.append("(");
                v5_2.append(v11_1);
                v5_2.append("): ");
                v5_2.append(v4_1);
                com.yunke.util.j.a(v0_5, v5_2.toString());
                return v12_4;
            } else {
                boolean v12_6 = com.yunke.helper.script.Script.a.n();
                String v1_10 = p11.d();
                String v11_4 = p11.c();
                String v4_3 = new StringBuilder();
                v4_3.append("媒体类型检查 - ");
                v4_3.append(v1_10);
                v4_3.append("(");
                v4_3.append(v11_4);
                v4_3.append("): 企微脚本不采集视频，跳过");
                com.yunke.util.j.a(v12_6, v4_3.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final boolean u(String p3)
    {
        return new kotlin.text.Regex("^\\d+\"$").matches(p3);
    }

    private final boolean w(String p6)
    {
        if ((p6) && (!android.text.TextUtils.isEmpty(p6))) {
            if (!kotlin.text.StringsKt.contains$default(p6, "1", 0, 2, 0)) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    private final String x()
    {
        Object v1_0 = 0;
        do {
            int v2_1 = com.yunke.rpa.api.By.a;
            v2_1.P0(1000);
            boolean v3_6 = v2_1.q("android.widget.TextView").n0("我在本群的昵称").w0(1).P(1000);
            if (v3_6) {
                Object v1_3 = v2_1.q("android.widget.TextView").w0(1).F(2000);
                if (v1_3 != null) {
                    int v2_4 = new java.util.ArrayList();
                    Object v1_4 = v1_3.iterator();
                    while (v1_4.hasNext()) {
                        int v4_0 = v1_4.next();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.rpa.uni.UiObject) v4_0), v3_6)) {
                            v2_4.add(v4_0);
                        }
                    }
                    Object v1_6 = new java.util.ArrayList();
                    int v2_5 = v2_4.iterator();
                    while (v2_5.hasNext()) {
                        int v6_9;
                        int v4_8 = v2_5.next();
                        java.util.Iterator v5_9 = ((com.yunke.rpa.uni.UiObject) v4_8).l();
                        if ((v5_9.top >= v3_6.l().bottom) || (v5_9.bottom <= v3_6.l().top)) {
                            v6_9 = 0;
                        } else {
                            v6_9 = 1;
                        }
                        java.util.Iterator v5_11;
                        if (v5_9.left < v3_6.l().right) {
                            v5_11 = 0;
                        } else {
                            v5_11 = 1;
                        }
                        if ((v6_9 != 0) && (v5_11 != null)) {
                            v1_6.add(v4_8);
                        }
                    }
                    Object v1_8;
                    String v0_1 = v1_6.iterator();
                    if (v0_1.hasNext()) {
                        v1_8 = v0_1.next();
                        if (v0_1.hasNext()) {
                            int v2_10 = ((com.yunke.rpa.uni.UiObject) v1_8).l().left;
                            do {
                                boolean v3_8 = v0_1.next();
                                int v4_7 = ((com.yunke.rpa.uni.UiObject) v3_8).l().left;
                                if (v2_10 > v4_7) {
                                    v1_8 = v3_8;
                                    v2_10 = v4_7;
                                }
                            } while(v0_1.hasNext());
                        }
                    } else {
                        v1_8 = 0;
                    }
                    Object v1_9 = ((com.yunke.rpa.uni.UiObject) v1_8);
                    if (v1_9 == null) {
                        return 0;
                    } else {
                        return v1_9.Q0();
                    }
                } else {
                    return 0;
                }
            } else {
                v2_1.G0((com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4603579539098121011)), (com.blankj.utilcode.util.g1.d() / 2), ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4596373779694328218)), 1500);
                v2_1.P0(2500);
                v1_0++;
            }
        } while(v1_0 < 8);
        return 0;
    }

    private final boolean y(boolean p1)
    {
        return 1;
    }

    public final void G(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.g = p1;
        return;
    }

    public final void H(int p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e = p1;
        return;
    }

    public final void I(boolean p1)
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.d = p1;
        return;
    }

    public final boolean J(String p7, com.yunke.repository.db.table.AppInstanceModel p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "taskConfig");
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.d = 0;
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e = p9;
        boolean v9_10 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a.i();
        if ((v9_10) && (!android.text.TextUtils.isEmpty(v9_10.getMsgType()))) {
            if ((!kotlin.text.StringsKt.contains$default(v9_10.getMsgType(), "1", 0, 2, 0)) || (!kotlin.text.StringsKt.contains$default(v9_10.getMsgType(), "2", 0, 2, 0))) {
                if (!kotlin.text.StringsKt.contains$default(v9_10.getMsgType(), "1", 0, 2, 0)) {
                    if (kotlin.text.StringsKt.contains$default(v9_10.getMsgType(), "2", 0, 2, 0)) {
                        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e = 2;
                    }
                } else {
                    com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e = 1;
                }
            } else {
                com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e = 0;
            }
        }
        com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WE_WORK_GET_MSG");
        boolean v7_1 = this.L(p7, p8);
        if (!com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b.isEmpty()) {
            com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.v(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.b, 0);
        }
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.d, "qw", p8);
        return v7_1;
    }

    public final boolean c()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        v0_0.P0(1500);
        com.yunke.rpa.uni.UiObject v3_1 = this.i();
        if (v3_1 != null) {
            if (v3_1.p() > 0) {
                com.yunke.rpa.uni.UiObject v3_0 = v3_1.o(0);
                if (v3_0 != null) {
                    String v8 = "全部";
                    long v7_2 = v3_0.N(v0_0.q("android.widget.TextView").n0("全部"));
                    if ((v7_2 == 0) || (com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e != 0)) {
                        if (v7_2 == 0) {
                            v7_2 = v3_0.N(v0_0.q("android.widget.TextView").n0("单聊"));
                            if ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e == 1) && (v7_2 != 0)) {
                                return 1;
                            }
                        }
                        if (v7_2 == 0) {
                            v7_2 = v3_0.N(v0_0.q("android.widget.TextView").n0("群聊"));
                            if ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e == 2) && (v7_2 != 0)) {
                                return 1;
                            }
                        }
                        if (v7_2 == 0) {
                            if (v3_0.getChildCount() == 3) {
                                v7_2 = v3_0.o(0);
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到单聊or群聊按钮");
                            }
                            if (v7_2 == 0) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到单聊or群聊按钮");
                                return 0;
                            }
                        }
                        v7_2.r0(0, 1);
                        v0_0.P0(2000);
                        com.yunke.rpa.uni.UiObject v3_4 = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e;
                        if (v3_4 != 2) {
                            if (v3_4 == 1) {
                                v8 = "单聊";
                            }
                        } else {
                            v8 = "群聊";
                        }
                        com.yunke.rpa.uni.UiObject v3_8 = v0_0.q("android.widget.TextView").n0(v8).w0(1).P(1000);
                        if (v3_8 != null) {
                            v3_8.r0(0, 1);
                            v0_0.P0(1500);
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找到切换按钮");
                            return 1;
                        }
                    } else {
                        return 1;
                    }
                } else {
                    return 0;
                }
            }
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有找到单聊or群聊按钮");
            return 0;
        } else {
            return 0;
        }
    }

    public final boolean d()
    {
        String v0_0 = com.yunke.rpa.api.By.a;
        String v1_1 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("androidx.recyclerview.widget.RecyclerView").w0(1), 0, 1, 0);
        if (v1_1 != null) {
            com.yunke.helper.script.Script v7 = com.yunke.helper.script.Script.a;
            com.yunke.util.j.a(v7.n(), "---222---");
            int v8_1 = com.blankj.utilcode.util.g1.i();
            String v0_3 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("TextView").h((v8_1 - (v8_1 / 3)), 0, v8_1, v1_1.l().top), 0, 1, 0);
            if (v0_3 == null) {
                com.yunke.util.j.a(v7.n(), "---333---");
            } else {
                if (v7.v()) {
                    v0_3.r0(0, 1);
                    return 1;
                } else {
                    return 0;
                }
            }
        }
        return 0;
    }

    public final boolean o()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.g;
    }

    public final int q()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.e;
    }

    public final boolean v()
    {
        return com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg.d;
    }

    public final boolean z(com.yunke.rpa.uni.UiObject p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "listView");
        boolean v4_1 = p4.A0(0, 1);
        if (v4_1) {
            com.yunke.rpa.api.By.a.P0(1500);
        }
        String v0_2 = com.yunke.helper.script.Script.a.n();
        String v1_1 = new StringBuilder();
        v1_1.append("index==0----滚动-");
        v1_1.append(v4_1);
        com.yunke.util.j.a(v0_2, v1_1.toString());
        return v4_1;
    }
}
