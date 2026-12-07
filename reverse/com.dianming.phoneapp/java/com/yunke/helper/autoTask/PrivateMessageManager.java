package com.yunke.helper.autoTask;
public final class PrivateMessageManager {
    public static final int b = 8;
    private final android.content.Context a;

    static PrivateMessageManager()
    {
        return;
    }

    public PrivateMessageManager(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        return;
    }

    public static synthetic void a(String p0)
    {
        com.yunke.helper.autoTask.PrivateMessageManager.c(p0);
        return;
    }

    private static final void c(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$typeStr");
        try {
            com.yunke.util.j.c("AutoTaskQueueService", "executeGetPrivateMsgDetails--主线程");
            com.yunke.helper.autoTask.AiTaskAutoUtil.a.n0(p3, 0);
            return;
        } catch (String v3_3) {
            String v3_1 = v3_3.getMessage();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("执行脚本失败: ");
            v1_2.append(v3_1);
            com.yunke.util.j.c("AutoTaskQueueService", v1_2.toString());
            return;
        }
    }

    private final int e(String p2)
    {
        switch (p2.hashCode()) {
            case -873713414:
                if (p2.equals("tiktok")) {
                    return 1;
                } else {
                }
            case 3432:
                if (p2.equals("ks")) {
                    return 4;
                } else {
                }
            case 3622:
                if (p2.equals("qw")) {
                    return 5;
                } else {
                }
            case 96610:
                if (p2.equals("ajk")) {
                    return 7;
                } else {
                }
            case 114898:
                if (p2.equals("tki")) {
                    return 3;
                } else {
                }
            case 118659:
                if (p2.equals("xhs")) {
                    return 2;
                } else {
                }
            case 1934780818:
                if (p2.equals("whatsapp")) {
                    return 6;
                } else {
                }
            default:
        }
        return 0;
    }

    private final boolean h(String p3, java.util.List p4, boolean p5, kotlin.jvm.functions.Function4 p6)
    {
        if (!com.yunke.helper.autoTask.AiTaskAutoUtil.a.U0()) {
            return 0;
        } else {
            com.yunke.util.j.a("AutoTaskQueueService", "检测到安居客应用开启");
            if (com.yunke.helper.util.g.G("com.anjuke.android.newbroker")) {
                p6.invoke(p3, "ajk", p4, Boolean.valueOf(p5));
            }
            return 1;
        }
    }

    private final void i(String p3, java.util.List p4, boolean p5, kotlin.jvm.functions.Function2 p6, kotlin.jvm.functions.Function4 p7)
    {
        if (!this.n("ajk")) {
            com.yunke.util.j.a("AutoTaskQueueService", "安居客应用未安装");
            p6.invoke(p3, Boolean.valueOf(p5));
            return;
        } else {
            p7.invoke(p3, "ajk", p4, Boolean.valueOf(p5));
            return;
        }
    }

    private final void j(String p11, String p12, java.util.List p13, boolean p14, kotlin.jvm.functions.Function2 p15, kotlin.jvm.functions.Function4 p16)
    {
        String v0_4 = new StringBuilder();
        v0_4.append("处理平台类型: ");
        v0_4.append(p11);
        com.yunke.util.j.a("AutoTaskQueueService", v0_4.toString());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, "wechat")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, "wechatv")) {
                if (!kotlin.text.StringsKt.contains$default(p11, "tiktok", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.contains$default(p11, "xhs", 0, 2, 0)) {
                        if (!kotlin.text.StringsKt.contains$default(p11, "tki", 0, 2, 0)) {
                            if (!kotlin.text.StringsKt.contains$default(p11, "ks", 0, 2, 0)) {
                                if (!kotlin.text.StringsKt.contains$default(p11, "qw", 0, 2, 0)) {
                                    if (!kotlin.text.StringsKt.contains$default(p11, "ajk", 0, 2, 0)) {
                                        if (!kotlin.text.StringsKt.contains$default(p11, "whatsapp", 0, 2, 0)) {
                                            StringBuilder v13_2 = new StringBuilder();
                                            v13_2.append("未识别的平台类型: ");
                                            v13_2.append(p11);
                                            com.yunke.util.j.a("AutoTaskQueueService", v13_2.toString());
                                            p15.invoke(p12, Boolean.valueOf(p14));
                                            return;
                                        } else {
                                            this.m(p12, p13, p14, p15, p16);
                                            return;
                                        }
                                    } else {
                                        this.i(p12, p13, p14, p15, p16);
                                        return;
                                    }
                                } else {
                                    p16.invoke(p12, "qw", p13, Boolean.valueOf(p14));
                                    return;
                                }
                            } else {
                                p16.invoke(p12, "ks", p13, Boolean.valueOf(p14));
                                return;
                            }
                        } else {
                            p16.invoke(p12, "tki", p13, Boolean.valueOf(p14));
                            return;
                        }
                    } else {
                        p16.invoke(p12, "xhs", p13, Boolean.valueOf(p14));
                        return;
                    }
                } else {
                    p16.invoke(p12, "tiktok", p13, Boolean.valueOf(p14));
                    return;
                }
            } else {
                p16.invoke(p12, "wechatv", p13, Boolean.valueOf(p14));
                return;
            }
        } else {
            p16.invoke(p12, "wechat", p13, Boolean.valueOf(p14));
            return;
        }
    }

    private final void k(boolean p1, boolean p2, String p3, java.util.List p4, String p5, boolean p6, kotlin.jvm.functions.Function5 p7, kotlin.jvm.functions.Function0 p8)
    {
        if (p1 == null) {
            p7.invoke(Boolean.valueOf(p2), p3, p4, p5, Boolean.valueOf(p6));
            return;
        } else {
            p8.invoke();
            return;
        }
    }

    private final void l(java.util.List p4, boolean p5)
    {
        com.yunke.helper.autoTask.AiGetAppSettingUtil v0 = com.yunke.helper.autoTask.AiGetAppSettingUtil.a;
        if (v0.E()) {
            com.yunke.util.j.a("AutoTaskQueueService", "处理微信快速接收逻辑");
            if (p5) {
                if (!p5) {
                    if (v0.C()) {
                        com.yunke.util.j.a("AutoTaskQueueService", "处理企微快速接收逻辑");
                        p4.remove("qw");
                    }
                    return;
                } else {
                    boolean v5_1 = com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a.j();
                    if ((v5_1) && (!v5_1.isEmpty())) {
                    }
                }
            }
            p4.remove("wechat");
        }
    }

    private final void m(String p3, java.util.List p4, boolean p5, kotlin.jvm.functions.Function2 p6, kotlin.jvm.functions.Function4 p7)
    {
        if (!this.n("whatsapp")) {
            com.yunke.util.j.a("AutoTaskQueueService", "WhatsApp应用未安装");
            p6.invoke(p3, Boolean.valueOf(p5));
            return;
        } else {
            p7.invoke(p3, "whatsapp", p4, Boolean.valueOf(p5));
            return;
        }
    }

    public final boolean b(String p25, String p26, java.util.List p27, boolean p28, kotlin.jvm.functions.Function5 p29, kotlin.jvm.functions.Function0 p30)
    {
        String v17_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "onNext");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "onComplete");
        com.yunke.util.j.c("AutoTaskQueueService", "executeGetPrivateMsgDetails--执行私信获取---");
        String v5_3 = this.e(p26);
        com.yunke.helper.autoTask.m v14_1 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        android.content.Context v15_1 = v14_1.U0();
        if ((p27.isEmpty()) || (!kotlin.jvm.internal.Intrinsics.areEqual(p26, p27.get((p27.size() - 1))))) {
            v17_1 = 0;
        } else {
            v17_1 = 1;
        }
        StringBuilder v2_14 = new StringBuilder();
        v2_14.append(p26);
        v2_14.append("get_private_msg_details");
        StringBuilder v6_4 = v2_14.toString();
        StringBuilder v2_16 = v14_1;
        Object v3_4 = com.yunke.helper.autoTask.AiTaskAutoUtil.o(v2_16, this.a, p25, v5_3, v6_4, 0, 16, 0);
        com.yunke.util.TaskAutoManager.a.u(1);
        if (!v2_16.J0()) {
            String v4_13 = ((Number) v3_4.getFirst()).intValue();
            if (v4_13 == null) {
                String v0_6 = v17_1;
                StringBuilder v2_18 = v15_1;
                String v5_5 = v2_16.i1(p25, this.a, v6_4);
                String v7_4 = new StringBuilder();
                v7_4.append("executeGetPrivateMsgDetails--");
                v7_4.append(v5_5);
                v7_4.append("---");
                com.yunke.util.j.c("AutoTaskQueueService", v7_4.toString());
                if (v5_5 == null) {
                    this.k(v2_18, v0_6, p25, p27, p26, p28, p29, p30);
                    return 0;
                } else {
                    try {
                        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.autoTask.m(v6_4));
                    } catch (String v0_0) {
                        String v0_1 = v0_0.getMessage();
                        StringBuilder v2_2 = new StringBuilder();
                        v2_2.append("Handler执行失败: ");
                        v2_2.append(v0_1);
                        com.yunke.util.j.c("AutoTaskQueueService", v2_2.toString());
                    }
                    return 1;
                }
            } else {
                if (v4_13 == 1) {
                    this.k(v15_1, v17_1, p25, p27, p26, p28, p29, p30);
                } else {
                    if (v4_13 == 2) {
                        String v0_4 = com.yunke.util.GsonUtils.a;
                        String v4_4 = v0_4.d(v3_4.getThird());
                        String v5_2 = v0_4.d(v3_4.getSecond());
                        StringBuilder v6_2 = new StringBuilder();
                        v6_2.append("executeGetPrivateMsgDetails--当前多开还没执行完--");
                        v6_2.append(v4_4);
                        v6_2.append("----");
                        v6_2.append(v5_2);
                        v6_2.append("-");
                        com.yunke.util.j.c("AutoTaskQueueService", v6_2.toString());
                        v2_16.p();
                        com.yunke.helper.autoTask.AiTaskAutoUtil.I1(v2_16, this.a, v0_4.d(v3_4.getSecond()), v0_4.d(v3_4.getThird()), 0, 0, 0, 56, 0);
                        return 1;
                    }
                }
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void d(java.util.List p8, String p9, boolean p10, boolean p11, kotlin.jvm.functions.Function0 p12, kotlin.jvm.functions.Function2 p13, kotlin.jvm.functions.Function4 p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "list");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "onRestTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "onStartTask");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "onGetPrivateMsg");
        if (!p8.isEmpty()) {
            java.util.ArrayList v3_1 = new java.util.ArrayList();
            v3_1.addAll(p8);
            com.yunke.helper.autoTask.AiAutoDBUtil.a.s();
            p12.invoke();
            if (!this.h(p9, v3_1, p10, p14)) {
                this.l(v3_1, p11);
                Object v8_4 = new StringBuilder();
                v8_4.append("isHasAutoGetWxApp===----isOpenWxRpa===");
                v8_4.append(p11);
                com.yunke.util.j.a("AutoTaskQueueService", v8_4.toString());
                if (!v3_1.isEmpty()) {
                    this.j(((String) v3_1.get(0)), p9, v3_1, p10, p13, p14);
                    return;
                } else {
                    com.yunke.util.j.a("AutoTaskQueueService", "处理后列表为空，开始处理任务");
                    p13.invoke(p9, Boolean.valueOf(p10));
                    return;
                }
            } else {
                return;
            }
        } else {
            com.yunke.util.j.a("AutoTaskQueueService", "平台列表为空，开始处理任务");
            p13.invoke(p9, Boolean.valueOf(p10));
            return;
        }
    }

    public final String f(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "platformType");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "wechat")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, "wechatv")) {
                if (!kotlin.text.StringsKt.contains$default(p5, "tiktok", 0, 2, 0)) {
                    if (!kotlin.text.StringsKt.contains$default(p5, "xhs", 0, 2, 0)) {
                        if (!kotlin.text.StringsKt.contains$default(p5, "tki", 0, 2, 0)) {
                            if (!kotlin.text.StringsKt.contains$default(p5, "ks", 0, 2, 0)) {
                                if (!kotlin.text.StringsKt.contains$default(p5, "qw", 0, 2, 0)) {
                                    if (!kotlin.text.StringsKt.contains$default(p5, "ajk", 0, 2, 0)) {
                                        if (!kotlin.text.StringsKt.contains$default(p5, "whatsapp", 0, 2, 0)) {
                                            return "未知平台";
                                        } else {
                                            return "WhatsApp";
                                        }
                                    } else {
                                        return "安居客";
                                    }
                                } else {
                                    return "企业微信";
                                }
                            } else {
                                return "快手";
                            }
                        } else {
                            return "国际版抖音";
                        }
                    } else {
                        return "小红书";
                    }
                } else {
                    return "抖音";
                }
            } else {
                return "微信视频号";
            }
        } else {
            return "微信";
        }
    }

    public final java.util.List g()
    {
        String v2 = "tiktok";
        String v4 = "tki";
        String v6 = "qw";
        return kotlin.collections.CollectionsKt.listOf(new String[] {"wechat", "whatsapp"}));
    }

    public final boolean n(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "ajk")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "whatsapp")) {
                return 1;
            } else {
                return com.yunke.helper.util.g.G("com.whatsapp");
            }
        } else {
            return com.yunke.helper.util.g.G("com.anjuke.android.newbroker");
        }
    }
}
