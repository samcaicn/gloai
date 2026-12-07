package com.yunke.helper.script.sendMsg;
public final class WechatSendGrowToOnlyMsg {
    public static final com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg a;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState b;
    private static java.util.List c;
    private static java.util.List d;
    private static java.util.List e;
    private static java.util.List f;
    private static boolean g;
    private static String h;
    private static final java.util.Map i;
    private static String j;
    public static final int k;

    static WechatSendGrowToOnlyMsg()
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg();
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.b = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d = new java.util.ArrayList();
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.e = new java.util.ArrayList();
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.f = new java.util.ArrayList();
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.h = "";
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.i = new java.util.LinkedHashMap();
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.j = "";
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.k = 8;
        return;
    }

    private WechatSendGrowToOnlyMsg()
    {
        return;
    }

    private final boolean A(java.util.List p8, java.util.List p9, int p10)
    {
        if ((!p8.isEmpty()) && (!p9.isEmpty())) {
            if (p10 != 1) {
                if (!p8.isEmpty()) {
                    java.util.Iterator v8_1 = p8.iterator();
                    while (v8_1.hasNext()) {
                        String v10_4 = ((String) v8_1.next());
                        if (!p9.isEmpty()) {
                            java.util.Iterator v2_1 = p9.iterator();
                            while (v2_1.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v10_4, ((String) v2_1.next()))) {
                                    return 1;
                                }
                            }
                        }
                    }
                } else {
                    return 0;
                }
            } else {
                if (!p8.isEmpty()) {
                    java.util.Iterator v8_2 = p8.iterator();
                    while (v8_2.hasNext()) {
                        String v10_8 = ((String) v8_2.next());
                        if (!p9.isEmpty()) {
                            java.util.Iterator v2_3 = p9.iterator();
                            while (v2_3.hasNext()) {
                                boolean v3_6 = ((String) v2_3.next());
                                if ((kotlin.text.StringsKt.contains$default(v10_8, v3_6, 0, 2, 0)) || (kotlin.text.StringsKt.contains$default(v3_6, v10_8, 0, 2, 0))) {
                                    return 1;
                                }
                            }
                        }
                    }
                    return 0;
                } else {
                    return 0;
                }
            }
        }
        return 0;
    }

    static synthetic boolean B(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, java.util.List p1, java.util.List p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.A(p1, p2, p3);
    }

    public static synthetic Object B0(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, int p1, com.yunke.common.net.entity.TaskEntity p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        return p0.A0(p1, p2, p3);
    }

    private final void C(String p5)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            StringBuilder v1_9 = com.yunke.common.utils.b0.h("key_all_grow_only_send_massage_cache", "");
            if (!android.text.TextUtils.isEmpty(v1_9)) {
                new java.util.HashMap();
                StringBuilder v1_0 = new com.google.gson.Gson().fromJson(v1_9, new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$clearSendPersonCache$1().getType());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "Gson().fromJson(string, …g?, String?>?>() {}.type)");
                StringBuilder v1_2 = ((java.util.Map) v1_0);
                if (!v1_2.containsKey(p5)) {
                    String v0_2 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v1_4 = new StringBuilder();
                    v1_4.append("clearSendPersonCache: taskKey=");
                    v1_4.append(p5);
                    v1_4.append("不存在于缓存中");
                    com.yunke.util.j.a(v0_2, v1_4.toString());
                    return;
                } else {
                    v1_2.remove(p5);
                    com.yunke.common.utils.b0.s("key_all_grow_only_send_massage_cache", new com.google.gson.Gson().toJson(v1_2));
                    String v0_4 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v1_8 = new StringBuilder();
                    v1_8.append("clearSendPersonCache: 已清理taskKey=");
                    v1_8.append(p5);
                    v1_8.append("的缓存数据");
                    com.yunke.util.j.a(v0_4, v1_8.toString());
                    return;
                }
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "clearSendPersonCache: 缓存为空，无需清理");
                return;
            }
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "clearSendPersonCache: taskKey为空，跳过清理");
            return;
        }
    }

    private final java.util.ArrayList E(com.yunke.common.net.entity.TaskEntity p9)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (!p9.getMaterial().getMsgs().isEmpty()) {
            String v9_3 = p9.getMaterial().getMsgs().iterator();
            while (v9_3.hasNext()) {
                String v1_13 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v9_3.next());
                String v2_4 = v1_13.getContent();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "contentModel.content");
                if (!kotlin.text.StringsKt.startsWith$default(v2_4, "http://", 0, 2, 0)) {
                    String v2_6 = v1_13.getContent();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "contentModel.content");
                    if (!kotlin.text.StringsKt.startsWith$default(v2_6, "https://", 0, 2, 0)) {
                        String v2_9 = com.yunke.helper.script.Script.a.n();
                        String v1_15 = v1_13.getContent();
                        String v3_16 = new StringBuilder();
                        v3_16.append("跳过本地资源: ");
                        v3_16.append(v1_15);
                        com.yunke.util.j.a(v2_9, v3_16.toString());
                    }
                }
                String v2_10 = v1_13.getType();
                if (v2_10 != null) {
                    String v2_12;
                    switch (v2_10.hashCode()) {
                        case 50:
                            if (v2_10.equals("2")) {
                                v2_12 = "image";
                            }
                            break;
                        case 51:
                            if (v2_10.equals("3")) {
                                v2_12 = "video";
                            }
                            break;
                        case 52:
                        default:
                            break;
                        case 53:
                            if (v2_10.equals("5")) {
                                v2_12 = "file";
                            }
                            break;
                        case 54:
                            if (v2_10.equals("6")) {
                                v2_12 = "voice";
                            }
                            break;
                    }
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_13.getType(), "4")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_13.getType(), "5"))) {
                        v0_1.add(new com.yunke.common.net.entity.DownloadModel(v1_13.getContent(), v2_12, "", "money_material"));
                        String v3_5 = com.yunke.helper.script.Script.a.n();
                        String v1_0 = v1_13.getContent();
                        String v4_2 = new StringBuilder();
                        v4_2.append("添加媒体下载: URL=");
                        v4_2.append(v1_0);
                        v4_2.append(", 类型=");
                        v4_2.append(v2_12);
                        com.yunke.util.j.a(v3_5, v4_2.toString());
                    } else {
                        String v3_8;
                        if (!android.text.TextUtils.isEmpty(v1_13.getDesc())) {
                            v3_8 = v1_13.getDesc();
                        } else {
                            v3_8 = com.yunke.helper.script.aggregateChat.AggregateChatScript.a.e(v1_13.getContent());
                        }
                        v0_1.add(new com.yunke.common.net.entity.DownloadModel(v1_13.getContent(), v2_12, v3_8, "money_material"));
                        String v4_7 = com.yunke.helper.script.Script.a.n();
                        String v1_2 = v1_13.getContent();
                        StringBuilder v6_2 = new StringBuilder();
                        v6_2.append("添加文件下载: URL=");
                        v6_2.append(v1_2);
                        v6_2.append(", 类型=");
                        v6_2.append(v2_12);
                        v6_2.append(", 文件名=");
                        v6_2.append(v3_8);
                        com.yunke.util.j.a(v4_7, v6_2.toString());
                    }
                }
                String v2_1 = com.yunke.helper.script.Script.a.n();
                String v1_6 = v1_13.getType();
                String v3_11 = new StringBuilder();
                v3_11.append("跳过不支持的类型: ");
                v3_11.append(v1_6);
                com.yunke.util.j.a(v2_1, v3_11.toString());
            }
            String v9_7 = com.yunke.helper.script.Script.a.n();
            String v1_9 = v0_1.size();
            String v2_3 = new StringBuilder();
            v2_3.append("创建下载模型完成，总数: ");
            v2_3.append(v1_9);
            com.yunke.util.j.a(v9_7, v2_3.toString());
            return v0_1;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "内容列表为空，返回空的下载列表");
            return v0_1;
        }
    }

    private final Object F(long p3, kotlin.coroutines.Continuation p5)
    {
        if (p3 != 0) {
            kotlin.Unit v3_2 = kotlinx.coroutines.DelayKt.delay(p3, p5);
            if (v3_2 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v3_2;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    static synthetic Object G(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, long p1, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        return p0.F(p1, p3);
    }

    private final Object I(kotlin.coroutines.Continuation p7)
    {
        Object v0_3;
        if (!(p7 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$c)) {
            v0_3 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$c(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$c) p7);
            int v1_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$c) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$c) p7).c = (v1_3 - -2147483648);
            }
        }
        java.util.Iterator v7_1 = v0_3.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.c;
        boolean v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        java.util.Iterator v7_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v3_0), 0, v3_0, 0);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            Object v0_8;
            java.util.Iterator v7_9 = v7_8.iterator();
            if (v7_9.hasNext()) {
                v0_8 = v7_9.next();
                if (v7_9.hasNext()) {
                    int v2_6 = ((com.yunke.rpa.uni.UiObject) v0_8).l().bottom;
                    do {
                        boolean v3_2 = v7_9.next();
                        int v4_4 = ((com.yunke.rpa.uni.UiObject) v3_2).l().bottom;
                        if (v2_6 < v4_4) {
                            v0_8 = v3_2;
                            v2_6 = v4_4;
                        }
                    } while(v7_9.hasNext());
                }
            } else {
                v0_8 = 0;
            }
            Object v0_9 = ((com.yunke.rpa.uni.UiObject) v0_8);
            if (v0_9 != null) {
                return v0_9;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object J(String p24, com.yunke.common.net.entity.TaskEntity p25, int p26, kotlin.coroutines.Continuation p27)
    {
        int v1_1;
        int v2_0;
        if (!(p27 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$d)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$d(this, p27);
        } else {
            v1_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$d) p27);
            int v2_15 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$d) p27).l;
            if ((v2_15 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$d) p27).l = (v2_15 - -2147483648);
                v2_0 = this;
            }
        }
        Object v8_5;
        int v7_4;
        int v7_5;
        int v14_2;
        int v16_0;
        boolean v10_8;
        String v9_0;
        int v1_2;
        boolean v10_9;
        int v14_5;
        int v14_6;
        String v9_2;
        int v13_2;
        int v1_5;
        boolean v11_0;
        int v7_12;
        String v9_5;
        int v13_5;
        String v12_2;
        String v4_0;
        boolean v11_2;
        String v9_6;
        String v4_1;
        int v2_7;
        Object v0_1;
        int v13_7;
        String v12_6;
        String v15_2;
        Object v0_5;
        boolean v10_1;
        boolean v11_8;
        String v15_4;
        int v7_2;
        boolean v10_3;
        Object v0_2 = v1_1.j;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v8_0 = 0;
        switch (v1_1.l) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_1 = p24;
                v4_1 = p26;
                v7_5 = v1_1;
                v10_3 = v2_0.p0();
                v1_2 = p25;
                v7_5.a = v10_3;
                v7_5.b = v0_1;
                v7_5.c = v1_2;
                v7_5.d = v8_0;
                v7_5.e = v8_0;
                v7_5.f = v8_0;
                v7_5.g = v4_1;
                v7_5.l = 1;
                String v9_4 = v10_3.I(v7_5);
                if (v9_4 != v3_0) {
                    v9_2 = v0_1;
                    v0_2 = v9_4;
                    v7_4 = v1_2;
                    v1_1 = v7_5;
                    Object v0_3 = ((com.yunke.rpa.uni.UiObject) v0_2);
                    if (v0_3 != null) {
                        String v12_4 = v0_3.p();
                        if (v12_4 != null) {
                            v13_2 = v7_4;
                            v14_2 = v9_2;
                            v15_2 = v10_3;
                            v7_2 = v12_4;
                            v12_2 = v0_3;
                            v9_0 = v4_1;
                            v4_0 = 0;
                            if (v4_0 < v7_2) {
                                Object v0_4 = v12_2.o(v4_0);
                                if (v0_4 != null) {
                                    if (v0_4.isVisibleToUser()) {
                                        boolean v11_6;
                                        boolean v10_6 = com.yunke.helper.accessibility.n.N(v0_4.unwrap(), com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG);
                                        if (!v10_6) {
                                            v11_6 = v8_0;
                                        } else {
                                            v11_6 = v10_6.getText();
                                        }
                                        if ((!v10_6) || (!v11_6)) {
                                            v0_5 = v8_0;
                                            if (v4_0 != (v7_2 - 1)) {
                                                v2_7 = 1;
                                                v4_0 += v2_7;
                                                v8_0 = v0_5;
                                            } else {
                                                if (v15_2.v0(v12_2)) {
                                                    v7_5 = v1_1;
                                                    v4_1 = v9_0;
                                                    v1_2 = v13_2;
                                                    v10_3 = v15_2;
                                                } else {
                                                    return "到底了";
                                                }
                                            }
                                        } else {
                                            boolean v10_7 = v11_6.toString();
                                            v1_1.a = v15_2;
                                            v1_1.b = v14_2;
                                            v1_1.c = v13_2;
                                            v1_1.d = v12_2;
                                            v1_1.e = v0_4;
                                            v1_1.f = v11_6;
                                            v1_1.g = v9_0;
                                            v1_1.h = v7_2;
                                            v1_1.i = v4_0;
                                            v1_1.l = 2;
                                            Object v8_2 = v15_2.g0(v10_7, v1_1);
                                            if (v8_2 != v3_0) {
                                                v10_1 = v11_6;
                                                v11_2 = v0_4;
                                                v0_2 = v8_2;
                                                if (!((Boolean) v0_2).booleanValue()) {
                                                    if (!v15_2.X(v10_1.toString())) {
                                                        Object v0_10 = v10_1.toString();
                                                        v1_1.a = v15_2;
                                                        v1_1.b = v14_2;
                                                        v1_1.c = v13_2;
                                                        v1_1.d = v12_2;
                                                        v1_1.e = v11_2;
                                                        v1_1.f = v10_1;
                                                        v1_1.g = v9_0;
                                                        v1_1.h = v7_2;
                                                        v1_1.i = v4_0;
                                                        v1_1.l = 3;
                                                        if (v15_2.r0(v0_10, v1_1) != v3_0) {
                                                            v16_0 = v11_2;
                                                            v11_0 = v10_1;
                                                            v10_8 = v9_0;
                                                            v9_6 = v7_2;
                                                            if ((!v16_0.isClickable()) || (!v16_0.isEnabled())) {
                                                                v1_1.a = v15_2;
                                                                v1_1.b = v14_2;
                                                                v1_1.c = v13_2;
                                                                v1_1.d = v12_2;
                                                                v1_1.e = v11_0;
                                                                v1_1.f = 0;
                                                                v1_1.g = v10_8;
                                                                v1_1.h = v9_6;
                                                                v1_1.i = v4_0;
                                                                v1_1.l = 4;
                                                                com.yunke.helper.script.Script v19 = v1_1;
                                                                if (com.yunke.rpa.uni.UiObject.B(v16_0, 0, 0, v19, 3, 0) != v3_0) {
                                                                    v1_1 = v19;
                                                                    Object v0_18 = com.yunke.helper.script.Script.a.n();
                                                                    int v7_7 = new StringBuilder();
                                                                    v7_7.append("点击了列表");
                                                                    v7_7.append(v11_0);
                                                                    com.yunke.util.j.a(v0_18, v7_7.toString());
                                                                    v1_1.a = v15_2;
                                                                    v1_1.b = v14_2;
                                                                    v1_1.c = v13_2;
                                                                    v1_1.d = v12_2;
                                                                    v1_1.e = v11_0;
                                                                    v1_1.f = 0;
                                                                    v1_1.g = v10_8;
                                                                    v1_1.h = v9_6;
                                                                    v1_1.i = v4_0;
                                                                    v1_1.l = 5;
                                                                    if (v15_2.F(1000, v1_1) != v3_0) {
                                                                        Object v0_22 = v11_0.toString();
                                                                        v1_1.a = v15_2;
                                                                        v1_1.b = v14_2;
                                                                        v1_1.c = v13_2;
                                                                        v1_1.d = v12_2;
                                                                        v1_1.e = 0;
                                                                        v1_1.g = v10_8;
                                                                        v1_1.h = v9_6;
                                                                        v1_1.i = v4_0;
                                                                        v1_1.l = 6;
                                                                        v0_2 = v15_2.y0(v13_2, v10_8, v0_22, v1_1);
                                                                        if (v0_2 != v3_0) {
                                                                            v7_12 = v14_2;
                                                                            v8_5 = v15_2;
                                                                            v14_5 = v12_2;
                                                                            v15_4 = v13_2;
                                                                            int v13_6 = v10_8;
                                                                            boolean v10_10 = v1_1;
                                                                            int v1_4 = v9_6;
                                                                            Object v0_23 = ((String) v0_2);
                                                                            if ((android.text.TextUtils.isEmpty(v0_23)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_23, "没找到发消息"))) {
                                                                                v10_10.a = v8_5;
                                                                                v10_10.b = v7_12;
                                                                                v10_10.c = v15_4;
                                                                                v10_10.d = v14_5;
                                                                                v10_10.g = v13_6;
                                                                                v10_10.h = v1_4;
                                                                                v10_10.i = v4_0;
                                                                                v10_10.l = 7;
                                                                                int v16_1 = v8_5;
                                                                                Object v0_26 = v7_12;
                                                                                int v7_14 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.getTodayPendingXcxTasks$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE, 0, "SOURCE_CODE_SEND_GROW_TO_ONLY_FRIENDS", v10_10, 1, 0);
                                                                                if (v7_14 != v3_0) {
                                                                                    v13_7 = v10_10;
                                                                                    v10_9 = v13_6;
                                                                                    v9_5 = v1_4;
                                                                                    v11_8 = v14_5;
                                                                                    v12_6 = v15_4;
                                                                                    v14_6 = v16_1;
                                                                                    v1_5 = v0_26;
                                                                                    v0_2 = v7_14;
                                                                                    Object v0_27 = ((java.util.List) v0_2);
                                                                                    int v7_15 = com.yunke.helper.script.Script.a;
                                                                                    Object v8_7 = v7_15.n();
                                                                                    String v15_5 = v0_27.size();
                                                                                    java.util.List v24_1 = v0_27;
                                                                                    Object v0_29 = new StringBuilder();
                                                                                    v0_29.append("检查小程序任务数: ");
                                                                                    v0_29.append(v15_5);
                                                                                    com.yunke.util.j.a(v8_7, v0_29.toString());
                                                                                    if ((v24_1.isEmpty()) || (v24_1.size() < 9)) {
                                                                                        v0_5 = 0;
                                                                                        v13_7.a = v14_6;
                                                                                        v13_7.b = v1_5;
                                                                                        v13_7.c = v12_6;
                                                                                        v13_7.d = v11_8;
                                                                                        v13_7.g = v10_9;
                                                                                        v13_7.h = v9_5;
                                                                                        v13_7.i = v4_0;
                                                                                        v13_7.l = 9;
                                                                                        if (v14_6.c0(v1_5, v13_7) != v3_0) {
                                                                                            v13_5 = v1_5;
                                                                                            v1_1 = v13_7;
                                                                                            if (v4_0 != (v9_5 - 1)) {
                                                                                                v7_2 = v9_5;
                                                                                                v9_0 = v10_9;
                                                                                                v15_2 = v14_6;
                                                                                                v2_7 = 1;
                                                                                                v14_2 = v13_5;
                                                                                                v13_2 = v12_6;
                                                                                                v12_2 = v11_8;
                                                                                            } else {
                                                                                                if (v14_6.v0(v11_8)) {
                                                                                                    v7_5 = v1_1;
                                                                                                    v4_1 = v10_9;
                                                                                                    v1_2 = v12_6;
                                                                                                    v10_3 = v14_6;
                                                                                                    v14_2 = v13_5;
                                                                                                } else {
                                                                                                    return "到底了";
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            return v3_0;
                                                                                        }
                                                                                    } else {
                                                                                        Object v0_33 = v7_15.n();
                                                                                        int v1_6 = v24_1.size();
                                                                                        int v2_10 = new StringBuilder();
                                                                                        v2_10.append("检测到小程序任务数>=9，准备执行批量发送，当前任务数: ");
                                                                                        v2_10.append(v1_6);
                                                                                        com.yunke.util.j.a(v0_33, v2_10.toString());
                                                                                        v13_7.a = 0;
                                                                                        v13_7.b = 0;
                                                                                        v13_7.c = 0;
                                                                                        v13_7.d = 0;
                                                                                        v13_7.l = 8;
                                                                                        v0_2 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.checkAndExecuteXcxTasks(0, 9, 9, 0, "SOURCE_CODE_SEND_GROW_TO_ONLY_FRIENDS", v13_7);
                                                                                        if (v0_2 != v3_0) {
                                                                                            Object v0_36 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) v0_2);
                                                                                            int v1_9 = com.yunke.helper.script.Script.a.n();
                                                                                            int v2_12 = new StringBuilder();
                                                                                            v2_12.append("小程序任务执行完成，返回结果: ");
                                                                                            v2_12.append(v0_36);
                                                                                            v2_12.append("，准备返回\'重新进入\'");
                                                                                            com.yunke.util.j.a(v1_9, v2_12.toString());
                                                                                            return "重新进入";
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return "重新进入";
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                v16_0.s();
                                                            }
                                                        }
                                                    } else {
                                                        if (v4_0 != (v7_2 - 1)) {
                                                            v0_5 = 0;
                                                        } else {
                                                            if (v15_2.v0(v12_2)) {
                                                                v7_5 = v1_1;
                                                                v4_1 = v9_0;
                                                                v1_2 = v13_2;
                                                                v10_3 = v15_2;
                                                                v0_5 = 0;
                                                            } else {
                                                                return "到底了";
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    v0_5 = 0;
                                                }
                                            }
                                        }
                                    } else {
                                        if (v4_0 == (v7_2 - 1)) {
                                            if (v15_2.v0(v12_2)) {
                                                v0_5 = v8_0;
                                                v7_5 = v1_1;
                                                v4_1 = v9_0;
                                                v1_2 = v13_2;
                                                v10_3 = v15_2;
                                            } else {
                                                return "到底了";
                                            }
                                        }
                                    }
                                } else {
                                    if (v4_0 == (v7_2 - 1)) {
                                        if (!v15_2.v0(v12_2)) {
                                            return "到底了";
                                        }
                                    }
                                }
                                v0_5 = v8_0;
                            }
                        } else {
                            return "没找到";
                        }
                    } else {
                        return "没找到";
                    }
                } else {
                    return v3_0;
                }
            case 1:
                v4_1 = v1_1.g;
                v7_4 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                v9_2 = ((String) v1_1.b);
                v10_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 2:
                v4_0 = v1_1.i;
                v7_2 = v1_1.h;
                v9_0 = v1_1.g;
                v10_1 = ((CharSequence) v1_1.f);
                v11_2 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v12_2 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                v14_2 = ((String) v1_1.b);
                v15_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 3:
                v4_0 = v1_1.i;
                v9_6 = v1_1.h;
                v10_8 = v1_1.g;
                v11_0 = ((CharSequence) v1_1.f);
                String v12_1 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                int v13_1 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                int v14_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                String v15_1 = ((String) v1_1.b);
                int v7_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v16_0 = v12_1;
                v12_2 = v13_1;
                v13_2 = v14_1;
                v14_2 = v15_1;
                v15_2 = v7_1;
                break;
            case 4:
                v4_0 = v1_1.i;
                v9_6 = v1_1.h;
                v10_8 = v1_1.g;
                v11_0 = ((CharSequence) v1_1.e);
                v12_2 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                v14_2 = ((String) v1_1.b);
                v15_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 5:
                v4_0 = v1_1.i;
                v9_6 = v1_1.h;
                v10_8 = v1_1.g;
                v11_0 = ((CharSequence) v1_1.e);
                v12_2 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                v14_2 = ((String) v1_1.b);
                v15_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 6:
                v4_0 = v1_1.i;
                v9_6 = v1_1.h;
                v10_8 = v1_1.g;
                boolean v11_14 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                String v12_12 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                int v13_11 = ((String) v1_1.b);
                int v14_9 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v15_4 = v12_12;
                v7_12 = v13_11;
                v8_5 = v14_9;
                v14_5 = v11_14;
                break;
            case 7:
                v4_0 = v1_1.i;
                v9_5 = v1_1.h;
                v10_9 = v1_1.g;
                v11_8 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v12_6 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                int v13_9 = ((String) v1_1.b);
                v14_6 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v13_7 = v1_1;
                v1_5 = v13_9;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_36 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) v0_2);
                v1_9 = com.yunke.helper.script.Script.a.n();
                v2_12 = new StringBuilder();
                v2_12.append("小程序任务执行完成，返回结果: ");
                v2_12.append(v0_36);
                v2_12.append("，准备返回\'重新进入\'");
                com.yunke.util.j.a(v1_9, v2_12.toString());
                return "重新进入";
            case 9:
                v4_0 = v1_1.i;
                v9_5 = v1_1.h;
                v10_9 = v1_1.g;
                v11_8 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v12_6 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                v13_5 = ((String) v1_1.b);
                v14_6 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_5 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v8_0 = v0_5;
        v0_1 = v14_2;
    }

    static synthetic Object K(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, com.yunke.common.net.entity.TaskEntity p2, int p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.J(p1, p2, p3, p4);
    }

    public static synthetic Object K0(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.J0(p1, p2, p3);
    }

    public static synthetic Object M(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, java.util.List p1, com.yunke.common.net.entity.TaskEntity p2, int p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        return p0.L(p1, p2, p3, p4);
    }

    public static synthetic Object M0(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, String p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.L0(p1, p2, p3, p4);
    }

    private final Object N0(String p12, com.yunke.repository.db.table.AppInstanceModel p13, com.yunke.common.net.entity.TaskEntity p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$r v0_2;
        if (!(p15 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$r)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$r(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$r) p15);
            Object v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$r) p15).h;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$r) p15).h = (v1_2 - -2147483648);
            }
        }
        String v14_2;
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v2_1;
        com.yunke.repository.db.table.AppInstanceModel v13_2;
        int v12_1;
        Object v15_36;
        Object v15_27;
        Object v15_1 = v0_2.f;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_1);
                v0_2.a = this;
                v0_2.b = p12;
                v0_2.c = p13;
                v0_2.d = p14;
                v0_2.h = 1;
                if (this.o0(v0_2) != v1_1) {
                    v2_1 = this;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), p12);
                    if (!android.text.TextUtils.isEmpty(p12)) {
                        if (p13 == null) {
                            v12_1 = 0;
                        } else {
                            v12_1 = p13.getIndex();
                        }
                        Object v15_5 = kotlinx.coroutines.Dispatchers.getMain();
                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$s v8_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$s(v12_1, 0);
                        v0_2.a = v2_1;
                        v0_2.b = p13;
                        v0_2.c = p14;
                        v0_2.d = 0;
                        v0_2.e = v12_1;
                        v0_2.h = 2;
                        if (kotlinx.coroutines.BuildersKt.withContext(v15_5, v8_1, v0_2) != v1_1) {
                            v14_2 = p13;
                            v13_2 = p14;
                            v0_2.a = v2_1;
                            v0_2.b = v14_2;
                            v0_2.c = v13_2;
                            v0_2.e = v12_1;
                            v0_2.h = 3;
                            v15_1 = com.yunke.helper.script.util.WechatScriptUtil.a.a0(v0_2);
                            if (v15_1 != v1_1) {
                                if (((Boolean) v15_1).booleanValue()) {
                                    v0_2.a = v2_1;
                                    v0_2.b = v14_2;
                                    v0_2.c = v13_2;
                                    v0_2.e = v12_1;
                                    v0_2.h = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(3000, v0_2) != v1_1) {
                                        v0_2.a = v2_1;
                                        v0_2.b = v14_2;
                                        v0_2.c = v13_2;
                                        v0_2.e = v12_1;
                                        v0_2.h = 6;
                                        if (v2_1.e0(1, v0_2) != v1_1) {
                                            v0_2.a = v2_1;
                                            v0_2.b = v14_2;
                                            v0_2.c = v13_2;
                                            v0_2.e = v12_1;
                                            v0_2.h = 7;
                                            if (v2_1.U0(v14_2, v0_2) != v1_1) {
                                                v0_2.a = v2_1;
                                                v0_2.b = v14_2;
                                                v0_2.c = v13_2;
                                                v0_2.e = v12_1;
                                                v0_2.h = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                                    v0_2.a = v2_1;
                                                    v0_2.b = v14_2;
                                                    v0_2.c = v13_2;
                                                    v0_2.e = v12_1;
                                                    v0_2.h = 9;
                                                    v15_1 = com.yunke.helper.script.util.WechatScriptUtil.a.L(v0_2);
                                                    if (v15_1 != v1_1) {
                                                        Object v15_19 = ((kotlin.Pair) v15_1);
                                                        String v4_3 = ((String) v15_19.component1());
                                                        v15_19.component2();
                                                        if (v4_3.length() != 0) {
                                                            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.h = v4_3;
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_2.getIsCondition(), "1")) {
                                                                v0_2.a = v2_1;
                                                                v0_2.b = v14_2;
                                                                v0_2.c = v13_2;
                                                                v0_2.e = v12_1;
                                                                v0_2.h = 13;
                                                                if (v2_1.D(v0_2) != v1_1) {
                                                                    v0_2.a = v2_1;
                                                                    v0_2.b = v14_2;
                                                                    v0_2.c = v13_2;
                                                                    v0_2.e = v12_1;
                                                                    v0_2.h = 14;
                                                                    v15_1 = v2_1.S0(v12_1, v13_2, v0_2);
                                                                    if (v15_1 != v1_1) {
                                                                        v15_27 = ((String) v15_1);
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v15_27, "重新进入")) {
                                                                            return v15_27;
                                                                        } else {
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "重新进入---标签");
                                                                            v0_2.a = v2_1;
                                                                            v0_2.b = v14_2;
                                                                            v0_2.c = v13_2;
                                                                            v0_2.e = v12_1;
                                                                            v0_2.h = 15;
                                                                            if (v2_1.U0(v14_2, v0_2) != v1_1) {
                                                                                v0_2.a = v2_1;
                                                                                v0_2.b = v14_2;
                                                                                v0_2.c = v13_2;
                                                                                v0_2.e = v12_1;
                                                                                v0_2.h = 16;
                                                                                if (v2_1.D(v0_2) != v1_1) {
                                                                                    v0_2.a = v2_1;
                                                                                    v0_2.b = v14_2;
                                                                                    v0_2.c = v13_2;
                                                                                    v0_2.e = v12_1;
                                                                                    v0_2.h = 17;
                                                                                    v15_1 = v2_1.S0(v12_1, v13_2, v0_2);
                                                                                    if (v15_1 != v1_1) {
                                                                                        v15_27 = ((String) v15_1);
                                                                                    } else {
                                                                                        return v1_1;
                                                                                    }
                                                                                } else {
                                                                                    return v1_1;
                                                                                }
                                                                            } else {
                                                                                return v1_1;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v1_1;
                                                                    }
                                                                } else {
                                                                    return v1_1;
                                                                }
                                                            } else {
                                                                v0_2.a = v2_1;
                                                                v0_2.b = v14_2;
                                                                v0_2.c = v13_2;
                                                                v0_2.e = v12_1;
                                                                v0_2.h = 10;
                                                                v15_1 = v2_1.A0(v12_1, v13_2, v0_2);
                                                                if (v15_1 != v1_1) {
                                                                    v15_36 = ((String) v15_1);
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v15_36, "重新进入")) {
                                                                        return v15_36;
                                                                    } else {
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "重新进入---全部");
                                                                        v0_2.a = v2_1;
                                                                        v0_2.b = v14_2;
                                                                        v0_2.c = v13_2;
                                                                        v0_2.e = v12_1;
                                                                        v0_2.h = 11;
                                                                        if (v2_1.U0(v14_2, v0_2) != v1_1) {
                                                                            v0_2.a = v2_1;
                                                                            v0_2.b = v14_2;
                                                                            v0_2.c = v13_2;
                                                                            v0_2.e = v12_1;
                                                                            v0_2.h = 12;
                                                                            v15_1 = v2_1.A0(v12_1, v13_2, v0_2);
                                                                            if (v15_1 != v1_1) {
                                                                                v15_36 = ((String) v15_1);
                                                                            } else {
                                                                                return v1_1;
                                                                            }
                                                                        } else {
                                                                            return v1_1;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v1_1;
                                                                }
                                                            }
                                                        } else {
                                                            return "获取登录信息失败";
                                                        }
                                                    } else {
                                                        return v1_1;
                                                    }
                                                } else {
                                                    return v1_1;
                                                }
                                            } else {
                                                return v1_1;
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                } else {
                                    com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                    com.yunke.rpa.api.By.a.U();
                                    v0_2.a = 0;
                                    v0_2.b = 0;
                                    v0_2.c = 0;
                                    v0_2.h = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                return v1_1;
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        return "没有需要发送的内容";
                    }
                } else {
                    return v1_1;
                }
            case 1:
                p14 = ((com.yunke.common.net.entity.TaskEntity) v0_2.d);
                p13 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                p12 = ((String) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 2:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 3:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 5:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 6:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 7:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 8:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 9:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 10:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 11:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 12:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 13:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 14:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 15:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 16:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 17:
                v12_1 = v0_2.e;
                v13_2 = ((com.yunke.common.net.entity.TaskEntity) v0_2.c);
                v14_2 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "没有登录";
    }

    static synthetic Object O0(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.common.net.entity.TaskEntity p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.N0(p1, p2, p3, p4);
    }

    private final String P(String p5)
    {
        if ((kotlin.text.StringsKt.startsWith$default(p5, "http://", 0, 2, 0)) || (kotlin.text.StringsKt.startsWith$default(p5, "https://", 0, 2, 0))) {
            String v0_3 = ((String) com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.i.get(p5));
            if (v0_3 != null) {
                return v0_3;
            }
        }
        return p5;
    }

    private final Object P0(kotlin.coroutines.Continuation p15)
    {
        String v0_5;
        if (!(p15 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$t)) {
            v0_5 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$t(this, p15);
        } else {
            v0_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$t) p15);
            Object v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$t) p15).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$t) p15).e = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v10_1;
        com.yunke.helper.script.util.WeworkScriptUtil v2_12;
        Object v15_1;
        int v5_1;
        com.yunke.helper.script.util.WeworkScriptUtil v2_11;
        Object v15_4 = v0_5.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_5.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                v10_1 = this;
                v15_1 = 0;
                com.yunke.helper.script.util.WeworkScriptUtil v2_17 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录").w0(1);
                v0_5.a = v10_1;
                v0_5.b = v15_1;
                v0_5.e = 1;
                com.yunke.helper.script.util.WeworkScriptUtil v2_18 = v2_17.l0(1000, v0_5);
                if (v2_18 != v1_1) {
                    v2_12 = v15_1;
                    v15_4 = v2_18;
                    if (((com.yunke.rpa.uni.UiObject) v15_4) == null) {
                        com.yunke.rpa.api.By.a.f();
                        v0_5.a = v10_1;
                        v0_5.b = v2_12;
                        v0_5.e = 5;
                        if (v10_1.F(1000, v0_5) != v1_1) {
                            v2_11 = (v2_12 + 1);
                            Object v15_31 = com.yunke.helper.script.Script.a.n();
                            int v11_1 = new StringBuilder();
                            v11_1.append("toBackMainAll返回index");
                            v11_1.append(v2_11);
                            com.yunke.util.j.a(v15_31, v11_1.toString());
                            v0_5.a = v10_1;
                            v0_5.b = v2_11;
                            v0_5.e = 6;
                            v15_4 = com.yunke.helper.script.util.WechatScriptUtil.a.e0(v0_5);
                            if (v15_4 != v1_1) {
                                if (!((Boolean) v15_4).booleanValue()) {
                                    if (v2_11 < 10) {
                                        v15_1 = v2_11;
                                    } else {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    }
                                } else {
                                    v0_5.a = v10_1;
                                    v0_5.e = 7;
                                    v15_4 = com.yunke.helper.script.util.WeworkScriptUtil.a.I("通讯录", v0_5);
                                    if (v15_4 != v1_1) {
                                        if (((com.yunke.rpa.uni.UiObject) v15_4) != null) {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                        } else {
                                            Object v15_8 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录");
                                            v0_5.a = 0;
                                            v0_5.e = 8;
                                            v15_4 = v15_8.l0(1000, v0_5);
                                            if (v15_4 != v1_1) {
                                                int v5_0 = v0_5;
                                                com.yunke.helper.script.util.WeworkScriptUtil v2_3 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                                if (v2_3 == null) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "toBackMainAll点击底部");
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                } else {
                                                    v5_0.e = 9;
                                                    if (com.yunke.rpa.uni.UiObject.B(v2_3, 0, 0, v5_0, 3, 0) != v1_1) {
                                                    } else {
                                                        return v1_1;
                                                    }
                                                }
                                            } else {
                                                return v1_1;
                                            }
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                return v1_1;
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回到了通讯录");
                        v0_5.a = 0;
                        v0_5.e = 2;
                        v15_4 = com.yunke.helper.script.util.WeworkScriptUtil.a.I("通讯录", v0_5);
                        if (v15_4 != v1_1) {
                            int v6_1 = v0_5;
                            if (((com.yunke.rpa.uni.UiObject) v15_4) != null) {
                            } else {
                                v6_1.e = 3;
                                v15_4 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "通讯录", 0, v6_1, 2, 0);
                                if (v15_4 != v1_1) {
                                    v5_1 = v6_1;
                                    com.yunke.helper.script.util.WeworkScriptUtil v2_9 = ((com.yunke.rpa.uni.UiObject) v15_4);
                                    if (v2_9 == null) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "返回到了通讯录,但是没在通讯录列表，点击下");
                                    } else {
                                        v5_1.e = 4;
                                        if (com.yunke.rpa.uni.UiObject.B(v2_9, 0, 0, v5_1, 3, 0) != v1_1) {
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            case 1:
                v2_12 = v0_5.b;
                v10_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_4);
                v5_1 = v0_5;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 5:
                v2_12 = v0_5.b;
                v10_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                v2_11 = v0_5.b;
                v10_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    private final Object Q0(String p40, com.yunke.common.net.entity.TaskEntity p41, int p42, com.yunke.rpa.uni.UiObject p43, kotlin.coroutines.Continuation p44)
    {
        int v3_1;
        if (!(p44 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$u)) {
            v3_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$u(this, p44);
        } else {
            v3_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$u) p44);
            String v4_50 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$u) p44).i;
            if ((v4_50 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$u) p44).i = (v4_50 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$u v7_0 = v3_1;
        Object v1_5;
        String v11_13;
        String v4_22;
        String v4_4;
        long v5_4;
        String v12_6;
        String v0_1;
        String v10_8;
        String v8_0;
        Object v1_7;
        long v5_5;
        String v37_0;
        String v11_16;
        String v4_25;
        long v5_25;
        String v13_6;
        String v0_3;
        String v12_9;
        String v0_4;
        String v4_8;
        Object v1_10;
        String v2_9;
        long v5_3;
        String v10_12;
        Object v1_11;
        String v4_28;
        String v0_6;
        String v4_10;
        long v5_10;
        String v13_9;
        String v4_47;
        String v12_12;
        String v11_2;
        String v10_15;
        String v8_7;
        String v11_4;
        String v4_13;
        int v6_0;
        String v2_15;
        String v4_15;
        long v5_15;
        String v10_18;
        String v4_34;
        String v9_6;
        String v12_0;
        String v10_2;
        String v2_0;
        int v14_0;
        long v5_18;
        int v3_4;
        String v11_10;
        String v4_2;
        int v14_1;
        String v13_0;
        String v10_4;
        String v4_19;
        String v2_2;
        String v2_22;
        String v2_1 = v7_0.g;
        int v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7_0.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_1);
                v7_0.a = this;
                v7_0.b = p40;
                v7_0.c = p41;
                v4_22 = p43;
                v7_0.d = p43;
                v7_0.f = p42;
                v7_0.i = 1;
                String v11_18 = this.i0(p41, v7_0);
                if (v11_18 != v3_2) {
                    v10_18 = p41;
                    v1_5 = p42;
                    v11_16 = p40;
                    v2_1 = v11_18;
                    v12_12 = this;
                    if (((Boolean) v2_1).booleanValue()) {
                        v7_0.a = v12_12;
                        v7_0.b = v11_16;
                        v7_0.c = v10_18;
                        v7_0.d = v4_22;
                        v7_0.f = v1_5;
                        v7_0.i = 2;
                        v2_1 = v12_12.W(v7_0);
                        if (v2_1 != v3_2) {
                            String v2_8 = ((String) v2_1);
                            v7_0.a = v12_12;
                            v7_0.b = v11_16;
                            v7_0.c = v10_18;
                            v7_0.d = v4_22;
                            v7_0.e = v2_8;
                            v7_0.f = v1_5;
                            v7_0.i = 3;
                            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$u v27_0 = v7_0;
                            com.yunke.rpa.uni.UiObject v30_0 = v4_22;
                            int v33 = 1000;
                            int v35_0 = v10_18;
                            String v36 = v11_16;
                            String v37_1 = v12_12;
                            v0_3 = 1;
                            String v4_29 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "发消息", 0, 0, 0, 1000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_0, 2096110, 0);
                            v7_0 = v27_0;
                            if (v4_29 != v3_2) {
                                v4_10 = v2_8;
                                v2_1 = v4_29;
                                v10_8 = v30_0;
                                v11_2 = v35_0;
                                v12_0 = v36;
                                v13_0 = v37_1;
                                v2_9 = ((String) v2_1);
                                if (android.text.TextUtils.isEmpty(v2_9)) {
                                    v5_10 = v1_5;
                                    v0_1 = 1000;
                                    if (android.text.TextUtils.isEmpty(v2_9)) {
                                        v0_4 = 0;
                                        v1_11 = v5_10;
                                        v5_18 = v11_2;
                                        v8_7 = v12_0;
                                        v9_6 = v13_0;
                                        if (android.text.TextUtils.isEmpty(v2_9)) {
                                            v7_0.a = v9_6;
                                            v7_0.b = v8_7;
                                            v7_0.c = v5_18;
                                            v7_0.d = v4_10;
                                            v7_0.e = v0_4;
                                            v7_0.f = v1_11;
                                            v7_0.i = 14;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v7_0) != v3_2) {
                                                int v6_18 = v1_11;
                                                Object v1_12 = v8_7;
                                                String v8_18 = v4_10;
                                                String v4_51 = v9_6;
                                                String v2_27 = new StringBuilder();
                                                v2_27.append("---当前好友微信号");
                                                v2_27.append(v8_18);
                                                v2_27.append("---备注昵称--");
                                                v2_27.append(v1_12);
                                                com.yunke.util.j.d(v2_27.toString());
                                                v7_0.a = v4_51;
                                                v7_0.b = v1_12;
                                                v7_0.c = v5_18;
                                                v7_0.d = v0_4;
                                                v7_0.i = 15;
                                                String v9_15 = v7_0;
                                                com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$u v7_4 = v1_12;
                                                v2_1 = v4_51.w0(v5_18, v6_18, v7_4, v8_18, v9_15);
                                                v7_0 = v9_15;
                                                if (v2_1 != v3_2) {
                                                    v1_10 = v5_18;
                                                    v5_15 = v4_51;
                                                    v4_34 = v7_4;
                                                    String v2_30 = ((String) v2_1);
                                                    if (!android.text.TextUtils.isEmpty(v2_30)) {
                                                        return v2_30;
                                                    } else {
                                                        v7_0.a = v5_15;
                                                        v7_0.b = v4_34;
                                                        v7_0.c = v1_10;
                                                        v7_0.d = v2_30;
                                                        v7_0.i = 16;
                                                        if (v5_15.F(0, v7_0) != v3_2) {
                                                            v4_28 = v1_10;
                                                            v1_7 = v2_30;
                                                            v2_15 = v4_34;
                                                            v7_0.a = v5_15;
                                                            v7_0.b = v4_28;
                                                            v7_0.c = v1_7;
                                                            v7_0.d = v0_4;
                                                            v7_0.i = 17;
                                                            if (v5_15.s0(v2_15, v7_0) != v3_2) {
                                                                v3_4 = v4_28;
                                                                v4_25 = v5_15;
                                                                if (!android.text.TextUtils.isEmpty(v3_4.getTaskKey())) {
                                                                    String v0_11 = v3_4.getTaskKey();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "taskModel.taskKey");
                                                                    v4_25.t0(v0_11);
                                                                }
                                                                return v1_7;
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return "没找到发消息";
                                        }
                                    } else {
                                        String v2_20 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录");
                                        v7_0.a = v13_0;
                                        v7_0.b = v12_0;
                                        v7_0.c = v11_2;
                                        v7_0.d = v10_8;
                                        v7_0.e = v4_10;
                                        v7_0.f = v5_10;
                                        v7_0.i = 8;
                                        String v2_21 = v2_20.l0(v0_1, v7_0);
                                        if (v2_21 != v3_2) {
                                            v4_8 = v2_21;
                                            v2_0 = v5_10;
                                            v5_4 = v10_8;
                                            v10_2 = v4_10;
                                            if (((com.yunke.rpa.uni.UiObject) v4_8) == null) {
                                                v14_0 = 0;
                                                String v4_40 = com.yunke.rpa.api.By.a.R0(v12_0).w0(1);
                                                v7_0.a = v13_0;
                                                v7_0.b = v12_0;
                                                v7_0.c = v11_2;
                                                v7_0.d = v10_2;
                                                v7_0.e = 0;
                                                v7_0.f = v2_0;
                                                v7_0.i = 10;
                                                v4_2 = v4_40.l0(v0_1, v7_0);
                                                if (v4_2 != v3_2) {
                                                    String v4_41 = ((com.yunke.rpa.uni.UiObject) v4_2);
                                                    if (v4_41 == null) {
                                                        v4_4 = v10_2;
                                                        v5_3 = v11_2;
                                                        v10_4 = v12_0;
                                                        v11_4 = v13_0;
                                                        v7_0.a = v11_4;
                                                        v7_0.b = v10_4;
                                                        v7_0.c = v5_3;
                                                        v7_0.d = v4_4;
                                                        v7_0.f = v2_0;
                                                        v7_0.i = 12;
                                                        if (v11_4.F(v0_1, v7_0) != v3_2) {
                                                            v1_11 = v2_0;
                                                            v0_6 = v4_4;
                                                            v2_22 = v5_3;
                                                            v4_47 = v10_4;
                                                            v5_25 = v11_4;
                                                            v7_0.a = v5_25;
                                                            v7_0.b = v4_47;
                                                            v7_0.c = v2_22;
                                                            v7_0.d = v0_6;
                                                            v7_0.f = v1_11;
                                                            v7_0.i = 13;
                                                            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$u v27_2 = v7_0;
                                                            com.yunke.rpa.uni.UiObject v30_2 = v4_47;
                                                            String v31_2 = v5_25;
                                                            int v33_1 = v0_6;
                                                            v0_4 = v14_0;
                                                            String v4_49 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "发消息", 0, 0, 0, 1000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_2, 2096110, 0);
                                                            v7_0 = v27_2;
                                                            if (v4_49 != v3_2) {
                                                                v5_18 = v2_22;
                                                                v2_1 = v4_49;
                                                                v8_7 = v30_2;
                                                                v9_6 = v31_2;
                                                                v4_10 = v33_1;
                                                                v2_9 = ((String) v2_1);
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        v7_0.a = v13_0;
                                                        v7_0.b = v12_0;
                                                        v7_0.c = v11_2;
                                                        v7_0.d = v10_2;
                                                        v7_0.f = v2_0;
                                                        v7_0.i = 11;
                                                        if (com.yunke.rpa.uni.UiObject.B(v4_41, 0, 0, v7_0, 3, 0) != v3_2) {
                                                            v4_4 = v10_2;
                                                            v5_3 = v11_2;
                                                            v10_4 = v12_0;
                                                            v11_4 = v13_0;
                                                            int v6_11 = com.yunke.helper.script.Script.a.n();
                                                            String v8_11 = new StringBuilder();
                                                            v8_11.append("再次点击列表1");
                                                            v8_11.append(v10_4);
                                                            com.yunke.util.j.a(v6_11, v8_11.toString());
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                                v7_0.a = v13_0;
                                                v7_0.b = v12_0;
                                                v7_0.c = v11_2;
                                                v7_0.d = v10_2;
                                                v14_0 = 0;
                                                v7_0.e = 0;
                                                v7_0.f = v2_0;
                                                v7_0.i = 9;
                                                if (com.yunke.rpa.uni.UiObject.B(v5_4, 0, 0, v7_0, 3, 0) != v3_2) {
                                                    v4_4 = v10_2;
                                                    v5_3 = v11_2;
                                                    v10_4 = v12_0;
                                                    v11_4 = v13_0;
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "再次点击列表11");
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                    String v2_12 = com.yunke.rpa.api.By.a.R0(v12_0).w0(v0_3);
                                    v7_0.a = v13_0;
                                    v7_0.b = v12_0;
                                    v7_0.c = v11_2;
                                    v7_0.d = v10_8;
                                    v7_0.e = v4_10;
                                    v7_0.f = v1_5;
                                    v7_0.i = 4;
                                    v14_1 = 1000;
                                    v2_1 = v2_12.l0(1000, v7_0);
                                    if (v2_1 != v3_2) {
                                        v10_15 = v4_10;
                                        v4_19 = v13_0;
                                        v13_9 = v12_0;
                                        v12_9 = v11_2;
                                        v11_13 = v10_8;
                                        String v2_13 = ((com.yunke.rpa.uni.UiObject) v2_1);
                                        if (v2_13 == null) {
                                            v7_0.a = v4_19;
                                            v7_0.b = v13_9;
                                            v7_0.c = v12_9;
                                            v7_0.d = v11_13;
                                            v7_0.e = v10_15;
                                            v7_0.f = v1_5;
                                            v7_0.i = 6;
                                            if (v4_19.F(v14_1, v7_0) != v3_2) {
                                                v8_0 = v4_19;
                                                v2_2 = v10_15;
                                                v4_13 = v11_13;
                                                v5_5 = v12_9;
                                                v6_0 = v13_9;
                                                String v9_3 = com.yunke.helper.script.Script.a.n();
                                                String v10_23 = new StringBuilder();
                                                v10_23.append("再次点击列表");
                                                v10_23.append(v6_0);
                                                com.yunke.util.j.a(v9_3, v10_23.toString());
                                                v7_0.a = v8_0;
                                                v7_0.b = v6_0;
                                                v7_0.c = v5_5;
                                                v7_0.d = v4_13;
                                                v7_0.e = v2_2;
                                                v7_0.f = v1_5;
                                                v7_0.i = 7;
                                                com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$u v27_1 = v7_0;
                                                com.yunke.rpa.uni.UiObject v30_1 = v5_5;
                                                String v31_1 = v6_0;
                                                int v32_0 = v8_0;
                                                int v35_1 = v4_13;
                                                v37_0 = v1_5;
                                                v0_1 = v14_1;
                                                String v4_35 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "发消息", 0, 0, 0, 1000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_1, 2096110, 0);
                                                v7_0 = v27_1;
                                                if (v4_35 != v3_2) {
                                                    v4_10 = v2_2;
                                                    v2_1 = v4_35;
                                                    v11_2 = v30_1;
                                                    v12_0 = v31_1;
                                                    v13_0 = v32_0;
                                                    v10_8 = v35_1;
                                                    v2_9 = ((String) v2_1);
                                                    v5_10 = v37_0;
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            v7_0.a = v4_19;
                                            v7_0.b = v13_9;
                                            v7_0.c = v12_9;
                                            v7_0.d = v11_13;
                                            v7_0.e = v10_15;
                                            v7_0.f = v1_5;
                                            v7_0.i = 5;
                                            if (com.yunke.rpa.uni.UiObject.B(v2_13, 0, 0, v7_0, 3, 0) != v3_2) {
                                                v4_15 = v10_15;
                                                v10_12 = v11_13;
                                                v11_10 = v12_9;
                                                v12_6 = v13_9;
                                                v13_6 = v4_19;
                                                v10_15 = v4_15;
                                                v4_19 = v13_6;
                                                v13_9 = v12_6;
                                                v12_9 = v11_10;
                                                v11_13 = v10_12;
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        return "没有需要的标签";
                    }
                } else {
                }
            case 1:
                v1_5 = v7_0.f;
                v4_22 = ((com.yunke.rpa.uni.UiObject) v7_0.d);
                v10_18 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                v11_16 = ((String) v7_0.b);
                v12_12 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 2:
                v1_5 = v7_0.f;
                v4_22 = ((com.yunke.rpa.uni.UiObject) v7_0.d);
                v10_18 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                v11_16 = ((String) v7_0.b);
                v12_12 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            case 3:
                v1_5 = v7_0.f;
                v4_10 = ((String) v7_0.e);
                v10_8 = ((com.yunke.rpa.uni.UiObject) v7_0.d);
                v11_2 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                v12_0 = ((String) v7_0.b);
                v13_0 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v0_3 = 1;
                break;
            case 4:
                v1_5 = v7_0.f;
                String v4_18 = ((String) v7_0.e);
                String v10_14 = ((com.yunke.rpa.uni.UiObject) v7_0.d);
                String v11_12 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                String v12_8 = ((String) v7_0.b);
                String v13_8 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v10_15 = v4_18;
                v4_19 = v13_8;
                v13_9 = v12_8;
                v12_9 = v11_12;
                v11_13 = v10_14;
                v14_1 = 1000;
                break;
            case 5:
                v1_5 = v7_0.f;
                v4_15 = ((String) v7_0.e);
                v10_12 = ((com.yunke.rpa.uni.UiObject) v7_0.d);
                v11_10 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                v12_6 = ((String) v7_0.b);
                v13_6 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v14_1 = 1000;
                break;
            case 6:
                v1_5 = v7_0.f;
                String v4_12 = ((String) v7_0.e);
                String v10_10 = ((com.yunke.rpa.uni.UiObject) v7_0.d);
                String v11_8 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                String v12_4 = ((String) v7_0.b);
                String v13_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_2 = v4_12;
                v14_1 = 1000;
                v4_13 = v10_10;
                v5_5 = v11_8;
                v6_0 = v12_4;
                v8_0 = v13_4;
                break;
            case 7:
                Object v1_4 = v7_0.f;
                v4_10 = ((String) v7_0.e);
                v10_8 = ((com.yunke.rpa.uni.UiObject) v7_0.d);
                v11_2 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                v12_0 = ((String) v7_0.b);
                v13_0 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v37_0 = v1_4;
                v0_1 = 1000;
                break;
            case 8:
                Object v1_3 = v7_0.f;
                String v4_7 = ((String) v7_0.e);
                String v10_6 = ((com.yunke.rpa.uni.UiObject) v7_0.d);
                v11_2 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                v12_0 = ((String) v7_0.b);
                v13_0 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v5_4 = v10_6;
                v10_2 = v4_7;
                v4_8 = v2_1;
                v2_0 = v1_3;
                v0_1 = 1000;
                break;
            case 9:
                Object v1_2 = v7_0.f;
                v4_4 = ((String) v7_0.d);
                v5_3 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                v10_4 = ((String) v7_0.b);
                v11_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = v1_2;
                v14_0 = 0;
                v0_1 = 1000;
                break;
            case 10:
                Object v1_1 = v7_0.f;
                String v4_1 = ((String) v7_0.d);
                long v5_1 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                String v10_1 = ((String) v7_0.b);
                String v11_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v14_0 = 0;
                v12_0 = v10_1;
                v13_0 = v11_1;
                v10_2 = v4_1;
                v11_2 = v5_1;
                v4_2 = v2_1;
                v2_0 = v1_1;
                v0_1 = 1000;
                break;
            case 11:
                Object v1_16 = v7_0.f;
                v4_4 = ((String) v7_0.d);
                v5_3 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                v10_4 = ((String) v7_0.b);
                v11_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_0 = v1_16;
                v14_0 = 0;
                v0_1 = 1000;
                break;
            case 12:
                v1_11 = v7_0.f;
                String v4_53 = ((String) v7_0.d);
                long v5_29 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                String v8_22 = ((String) v7_0.b);
                String v9_17 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v0_6 = v4_53;
                v2_22 = v5_29;
                v14_0 = 0;
                v4_47 = v8_22;
                v5_25 = v9_17;
                break;
            case 13:
                v1_11 = v7_0.f;
                v4_10 = ((String) v7_0.d);
                v5_18 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                v8_7 = ((String) v7_0.b);
                v9_6 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v0_4 = 0;
                break;
            case 14:
                v1_11 = v7_0.f;
                v4_10 = ((String) v7_0.d);
                v5_18 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                v8_7 = ((String) v7_0.b);
                v9_6 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v0_4 = 0;
                break;
            case 15:
                v1_10 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                v4_34 = ((String) v7_0.b);
                v5_15 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v0_4 = 0;
                break;
            case 16:
                v1_7 = ((String) v7_0.d);
                v4_28 = ((com.yunke.common.net.entity.TaskEntity) v7_0.c);
                long v5_11 = ((String) v7_0.b);
                String v8_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v2_15 = v5_11;
                v0_4 = 0;
                v5_15 = v8_4;
                break;
            case 17:
                v1_7 = ((String) v7_0.c);
                v3_4 = ((com.yunke.common.net.entity.TaskEntity) v7_0.b);
                v4_25 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v2_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }

    static synthetic Object R0(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p6, String p7, com.yunke.common.net.entity.TaskEntity p8, int p9, com.yunke.rpa.uni.UiObject p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 4) != 0) {
            p9 = 0;
        }
        return p6.Q0(p7, p8, p9, p10, p11);
    }

    private final java.util.List T(String p2)
    {
        if (!com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.e.isEmpty()) {
            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d.removeAll(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.e);
        }
        return com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d;
    }

    public static synthetic Object T0(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, int p1, com.yunke.common.net.entity.TaskEntity p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = 0;
        }
        return p0.S0(p1, p2, p3);
    }

    private final Object W(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$f)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$f(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$f) p7);
            Object v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$f) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$f) p7).c = (v1_2 - -2147483648);
            }
        }
        String v7_3;
        String v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            com.yunke.util.j.d("--getWxid--");
            v7_3 = b3.e.h();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "friendWxid");
            if (v7_3.length() == 0) {
                com.yunke.util.j.d("--当前微信号重新获取--");
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                    v7_3 = b3.e.h();
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "friendWxid");
        return v7_3;
    }

    private final boolean X(String p4)
    {
        if (!com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d.isEmpty()) {
            java.util.Iterator v0_3 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d;
            if ((v0_3 == null) || (!v0_3.isEmpty())) {
                java.util.Iterator v0_1 = v0_3.iterator();
                while (v0_1.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_1.next()), p4)) {
                        return 1;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object Z(java.util.List p5, String p6, com.yunke.common.net.entity.TaskEntity p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v0_3;
        if (!(p8 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$g)) {
            v0_3 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$g(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$g) p8);
            int v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$g) p8).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$g) p8).g = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v0_2;
        boolean v8_1 = v0_3.e;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.g;
        int v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_3.a = this;
            v0_3.b = p5;
            v0_3.c = p6;
            v0_3.d = p7;
            v0_3.g = 1;
            v8_1 = this.h0(p6, v0_3);
            if (v8_1 != v1_1) {
                v0_2 = this;
            } else {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = ((com.yunke.common.net.entity.TaskEntity) v0_3.d);
                p6 = ((String) v0_3.c);
                p5 = ((java.util.List) v0_3.b);
                v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
            }
        }
        if (!((Boolean) v8_1).booleanValue()) {
            java.util.List v6_3 = kotlin.collections.CollectionsKt.listOf(p6);
            if (p7.getSearchType() == 1) {
                v3_0 = 0;
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_2.A(v6_3, p5, v3_0));
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public static final synthetic Object a(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.z(p1);
    }

    private final Object a0(int p5, kotlin.coroutines.Continuation p6)
    {
        int v0 = 1;
        if ((!com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.c.isEmpty()) || (p5 != null)) {
            if (com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.c.size() < p5) {
                v0 = 0;
            }
            String v6_2 = com.yunke.helper.script.Script.a.n();
            int v1_1 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.c.size();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("开始位置");
            v2_1.append(v0);
            v2_1.append("---");
            v2_1.append(p5);
            v2_1.append("---");
            v2_1.append(v1_1);
            com.yunke.util.j.a(v6_2, v2_1.toString());
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    public static final synthetic void b(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1)
    {
        p0.C(p1);
        return;
    }

    static synthetic Object b0(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, int p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.a0(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.F(p1, p3);
    }

    private final Object c0(String p18, kotlin.coroutines.Continuation p19)
    {
        String v1_1;
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v2_0;
        if (!(p19 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$h)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$h(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$h) p19);
            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v2_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$h) p19).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$h) p19).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.rpa.uni.UiObject v4_3;
        com.yunke.rpa.uni.UiObject v11_0;
        com.yunke.rpa.uni.UiObject v11_8;
        com.yunke.rpa.uni.UiObject v0_15;
        com.yunke.rpa.uni.UiObject v4_1;
        com.yunke.rpa.uni.UiObject v0_7;
        com.yunke.rpa.uni.UiObject v12_3;
        com.yunke.rpa.uni.UiObject v4_11;
        com.yunke.rpa.uni.UiObject v13_1;
        com.yunke.rpa.uni.UiObject v0_1 = v1_1.e;
        String v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        CharSequence v6_4 = 1000;
        int v8_1 = 500;
        int v10 = 1;
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_15 = p18;
                v4_3 = v2_0;
                v1_1.a = v4_3;
                v1_1.b = v0_15;
                v1_1.g = v10;
                if (v4_3.F(v6_4, v1_1) != v3_0) {
                    v11_8 = v4_3;
                    v4_11 = v0_15;
                    com.yunke.rpa.uni.UiObject v0_25 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("移出").w0(v10);
                    v1_1.a = v11_8;
                    v1_1.b = v4_11;
                    v1_1.g = 2;
                    v0_1 = v0_25.l0(v8_1, v1_1);
                    if (v0_1 != v3_0) {
                        com.yunke.rpa.uni.UiObject v0_26 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        com.yunke.rpa.uni.UiObject v12_1 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("添加").w0(v10);
                        v1_1.a = v11_8;
                        v1_1.b = v4_11;
                        v1_1.c = v0_26;
                        v1_1.g = 3;
                        com.yunke.rpa.uni.UiObject v12_2 = v12_1.l0(v8_1, v1_1);
                        if (v12_2 != v3_0) {
                            v13_1 = v11_8;
                            v11_0 = v0_26;
                            v0_1 = v12_2;
                            v12_3 = v4_11;
                            v4_1 = ((com.yunke.rpa.uni.UiObject) v0_1);
                            if (v12_3.length() >= 10) {
                                com.yunke.rpa.uni.UiObject v0_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0(v12_3).w0(v10);
                                v1_1.a = v13_1;
                                v1_1.b = v12_3;
                                v1_1.c = v11_0;
                                v1_1.d = v4_1;
                                v1_1.g = 5;
                                v0_1 = v0_6.l0(v8_1, v1_1);
                                if (v0_1 != v3_0) {
                                    v0_7 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                    int v8_0;
                                    com.yunke.helper.script.Script v14_3 = com.yunke.helper.script.Script.a;
                                    String v15_1 = v14_3.n();
                                    if (v11_0 != null) {
                                        v8_0 = 0;
                                    } else {
                                        v8_0 = v10;
                                    }
                                    int v9;
                                    if (v4_1 != null) {
                                        v9 = 0;
                                    } else {
                                        v9 = v10;
                                    }
                                    if (v0_7 != null) {
                                        v10 = 0;
                                    }
                                    CharSequence v6_1 = new StringBuilder();
                                    v6_1.append("isLabItemPage---");
                                    v6_1.append(v8_0);
                                    v6_1.append(v9);
                                    v6_1.append(v10);
                                    com.yunke.util.j.a(v15_1, v6_1.toString());
                                    CharSequence v6_3 = 0;
                                    if (((v11_0 == null) || (v4_1 == null)) && (v0_7 == null)) {
                                        com.yunke.rpa.api.By.a.f();
                                        v1_1.a = v13_1;
                                        v1_1.b = v12_3;
                                        v1_1.c = 0;
                                        v1_1.d = 0;
                                        v1_1.g = 6;
                                        v6_4 = 1000;
                                        if (v13_1.F(1000, v1_1) != v3_0) {
                                            v0_15 = v12_3;
                                            v4_3 = v13_1;
                                            v8_1 = 500;
                                            v10 = 1;
                                        } else {
                                        }
                                    } else {
                                        String v1_2 = v14_3.n();
                                        if (v0_7 != null) {
                                            v6_3 = v0_7.getText();
                                        }
                                        com.yunke.rpa.uni.UiObject v0_17 = new StringBuilder();
                                        v0_17.append("isLabItemPage1---");
                                        v0_17.append(v6_3);
                                        com.yunke.util.j.a(v1_2, v0_17.toString());
                                        return kotlin.Unit.INSTANCE;
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.rpa.uni.UiObject v0_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v12_3).w0(v10);
                                v1_1.a = v13_1;
                                v1_1.b = v12_3;
                                v1_1.c = v11_0;
                                v1_1.d = v4_1;
                                v1_1.g = 4;
                                v0_1 = v0_11.l0(v8_1, v1_1);
                                if (v0_1 != v3_0) {
                                    v0_7 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                v4_11 = ((String) v1_1.b);
                v11_8 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v4_11 = ((String) v1_1.b);
                v11_8 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                com.yunke.rpa.uni.UiObject v4_9 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                com.yunke.rpa.uni.UiObject v11_6 = ((String) v1_1.b);
                com.yunke.rpa.uni.UiObject v12_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = v12_7;
                v12_3 = v11_6;
                v11_0 = v4_9;
                break;
            case 4:
                v4_1 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v11_0 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_3 = ((String) v1_1.b);
                v13_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v4_1 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v11_0 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_3 = ((String) v1_1.b);
                v13_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                com.yunke.rpa.uni.UiObject v4_5 = ((String) v1_1.b);
                com.yunke.rpa.uni.UiObject v11_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_15 = v4_5;
                v4_3 = v11_2;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public static final synthetic Object d(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.I(p1);
    }

    private final Object d0(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$i)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$i(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$i) p11);
            Object v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$i) p11).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$i) p11).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v2_1;
        com.yunke.rpa.api.By v11_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v2_1 = this;
            v0_2.a = v2_1;
            v0_2.d = 1;
            if (v2_1.F(1000, v0_2) != v1_1) {
                com.yunke.rpa.api.By v11_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("通讯录标签").w0(1);
                v0_2.a = v2_1;
                v0_2.d = 2;
                v11_1 = v11_9.l0(1000, v0_2);
                if (v11_1 != v1_1) {
                    if (((com.yunke.rpa.uni.UiObject) v11_1) == null) {
                        v0_2.a = v2_1;
                        v0_2.d = 3;
                        v11_1 = com.yunke.helper.script.util.WechatScriptUtil.a.e0(v0_2);
                        if (v11_1 == v1_1) {
                            return v1_1;
                        } else {
                            if (!((Boolean) v11_1).booleanValue()) {
                                com.yunke.rpa.api.By.a.f();
                            } else {
                                v0_2.a = 0;
                                v0_2.d = 4;
                                if (v2_1.D(v0_2) == v1_1) {
                                    return v1_1;
                                }
                            }
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v11_1);
                } else {
                    if (v2_0 == 3) {
                        v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v11_1);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v11_1);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object e(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, com.yunke.common.net.entity.TaskEntity p2, int p3, kotlin.coroutines.Continuation p4)
    {
        return p0.J(p1, p2, p3, p4);
    }

    public static final synthetic Object f(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.W(p1);
    }

    public static synthetic Object f0(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, boolean p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.e0(p1, p2);
    }

    public static final synthetic Object g(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, java.util.List p1, String p2, com.yunke.common.net.entity.TaskEntity p3, kotlin.coroutines.Continuation p4)
    {
        return p0.Z(p1, p2, p3, p4);
    }

    private final Object g0(String p3, kotlin.coroutines.Continuation p4)
    {
        int v0 = 0;
        if (!com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.c.isEmpty()) {
            java.util.Iterator v4_3 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.c;
            if ((v4_3 == null) || (!v4_3.isEmpty())) {
                java.util.Iterator v4_1 = v4_3.iterator();
                while (v4_1.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v4_1.next()), p3)) {
                        v0 = 1;
                        break;
                    }
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public static final synthetic Object h(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, int p1, kotlin.coroutines.Continuation p2)
    {
        return p0.a0(p1, p2);
    }

    private final Object h0(String p3, kotlin.coroutines.Continuation p4)
    {
        int v0 = 0;
        if (!com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.f.isEmpty()) {
            java.util.Iterator v4_3 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.f;
            if ((v4_3 == null) || (!v4_3.isEmpty())) {
                java.util.Iterator v4_1 = v4_3.iterator();
                while (v4_1.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v4_1.next()), p3)) {
                        v0 = 1;
                        break;
                    }
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public static final synthetic Object i(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.c0(p1, p2);
    }

    private final Object i0(com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final synthetic Object j(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.d0(p1);
    }

    private final Object j0(kotlin.coroutines.Continuation p7)
    {
        Boolean v7_3 = d3.c.h(com.yunke.helper.UiApp.mContext);
        if ((v7_3 != null) && (kotlin.text.StringsKt.contains$default(v7_3, "com.tencent.mm", 0, 2, 0))) {
            Boolean v7_2 = d3.c.d(com.yunke.helper.UiApp.mContext);
            String v1_1 = com.yunke.helper.script.Script.a.n();
            String v4_1 = new StringBuilder();
            v4_1.append("getTopComp==");
            v4_1.append(v7_2);
            com.yunke.util.j.a(v1_1, v4_1.toString());
            if (v7_2 != null) {
                Boolean v7_4 = v7_2.getClassName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "topComp.className");
                if (kotlin.text.StringsKt.contains$default(v7_4, "com.tencent.mm.ui.LauncherUI", 0, 2, 0)) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public static final synthetic Object k(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.g0(p1, p2);
    }

    private final java.util.List k0(String p8)
    {
        if (!android.text.TextUtils.isEmpty(p8)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p8);
            java.util.ArrayList v8_1 = kotlin.text.StringsKt.split$default(p8, new String[] {","}), 0, 0, 6, 0);
            java.util.Iterator v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_1, 10));
            java.util.ArrayList v8_2 = v8_1.iterator();
            while (v8_2.hasNext()) {
                v0_2.add(kotlin.text.StringsKt.trim(((String) v8_2.next())).toString());
            }
            java.util.ArrayList v8_4 = new java.util.ArrayList();
            java.util.Iterator v0_3 = v0_2.iterator();
            while (v0_3.hasNext()) {
                Object v1_5 = v0_3.next();
                if (!android.text.TextUtils.isEmpty(((String) v1_5))) {
                    v8_4.add(v1_5);
                }
            }
            return v8_4;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public static final synthetic Object l(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.h0(p1, p2);
    }

    private final Object l0(String p19, kotlin.coroutines.Continuation p20)
    {
        if (com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.g) {
            android.app.Application v0_3 = kotlin.collections.CollectionsKt.toMutableList(this.T(p19));
            if ((v0_3 != null) && (!v0_3.isEmpty())) {
                android.content.Intent v1_1 = new android.content.Intent();
                v1_1.putExtra("type", 66);
                Class v3_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                v3_2.setType("task_send_friend");
                v3_2.setAssId(p19);
                kotlin.Unit v4_4 = k3.d.A(System.currentTimeMillis());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "timestampToLocalizedDate…stem.currentTimeMillis())");
                v3_2.setStartTime(v4_4);
                kotlin.Unit v4_5 = k3.d.A(System.currentTimeMillis());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "timestampToLocalizedDate…stem.currentTimeMillis())");
                v3_2.setEndTime(v4_5);
                v1_1.putExtra("body", com.yunke.util.GsonUtils.a.d(v3_2));
                v1_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
                com.yunke.helper.UiApp.mContext.startService(v1_1);
                return kotlin.Unit.INSTANCE;
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public static final synthetic Object m(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, com.yunke.common.net.entity.TaskEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.i0(p1, p2);
    }

    private final Object m0(String p13, boolean p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$k v0_2;
        if (!(p15 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$k)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$k(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$k) p15);
            Object v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$k) p15).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$k) p15).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v2_1;
        StringBuilder v15_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            v0_2.a = this;
            v0_2.b = p13;
            v0_2.c = p14;
            v0_2.f = 1;
            if (this.l0(p13, v0_2) != v1_1) {
                v2_1 = this;
                int v7_2;
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送完成准备进行下一步");
                StringBuilder v15_15 = new kotlin.jvm.internal.Ref$ObjectRef();
                v15_15.element = "";
                String v3_7 = new kotlin.jvm.internal.Ref$IntRef();
                String v5_4 = kotlin.collections.CollectionsKt.toMutableList(v2_1.T(p13));
                String v6_2 = com.yunke.helper.script.Script.a.n();
                int v7_0 = v5_4.size();
                int v8_1 = new StringBuilder();
                v8_1.append("完成发送好友数量postName");
                v8_1.append(v7_0);
                com.yunke.util.j.a(v6_2, v8_1.toString());
                if (p14 != null) {
                    v7_2 = 3;
                } else {
                    v7_2 = 2;
                }
                if ((!v5_4.isEmpty()) && (v5_4.size() != 0)) {
                    com.yunke.common.net.request.TaskCompleteBody v14_9 = new StringBuilder();
                    int v8_4 = v5_4.iterator();
                    while (v8_4.hasNext()) {
                        v14_9.append(((String) v8_4.next()));
                        v14_9.append("|&|");
                    }
                    com.yunke.common.net.request.TaskCompleteBody v14_10 = v14_9.toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_10, "sb.toString()");
                    v15_15.element = v14_10;
                    if (kotlin.text.StringsKt.endsWith$default(v14_10, "|&|", 0, 2, 0)) {
                        com.yunke.common.net.request.TaskCompleteBody v14_12 = v15_15.element;
                        com.yunke.common.net.request.TaskCompleteBody v14_16 = ((String) v14_12).substring(0, (((String) v14_12).length() - 3));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_16, "this as java.lang.String…ing(startIndex, endIndex)");
                        v15_15.element = v14_16;
                    }
                    v3_7.element = v5_4.size();
                    com.yunke.common.net.request.TaskCompleteBody v14_3 = new com.yunke.common.net.request.TaskCompleteBody();
                    v14_3.setUserId(com.yunke.common.i.d().getUserId());
                    v14_3.setTaskKey(p13);
                    v14_3.setDoStatus(v7_2);
                    v14_3.setRemark(((String) v15_15.element));
                    v14_3.setNum(v3_7.element);
                } else {
                    if (p14 != null) {
                        v14_3 = new com.yunke.common.net.request.TaskCompleteBody();
                        v14_3.setUserId(com.yunke.common.i.d().getUserId());
                        v14_3.setTaskKey(p13);
                        v14_3.setDoStatus(v7_2);
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
                try {
                    com.yunke.common.net.d.with().O0(v14_3).enqueue(new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$pushName$4());
                } catch (int v13_6) {
                    StringBuilder v15_7 = com.yunke.helper.script.Script.a.n();
                    int v13_7 = v13_6.getMessage();
                    String v3_1 = new StringBuilder();
                    v3_1.append("pushName 请求异常: ");
                    v3_1.append(v13_7);
                    com.yunke.util.j.c(v15_7, v3_1.toString());
                }
                int v13_10 = com.yunke.helper.script.Script.a.n();
                com.yunke.common.net.request.TaskCompleteBody v14_5 = com.yunke.util.GsonUtils.a.d(v14_3);
                StringBuilder v15_10 = new StringBuilder();
                v15_10.append("上传数据===$");
                v15_10.append(v14_5);
                com.yunke.util.j.a(v13_10, v15_10.toString());
                v0_2.a = 0;
                v0_2.b = 0;
                v0_2.f = 2;
                if (v2_1.F(200, v0_2) == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                p14 = v0_2.c;
                p13 = ((String) v0_2.b);
                v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v15_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object n(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j0(p1);
    }

    private final void n0(String p5, boolean p6)
    {
        if (!android.text.TextUtils.isEmpty(p5)) {
            String v6_8;
            if (p6 != null) {
                v6_8 = 3;
            } else {
                v6_8 = -1;
            }
            String v0_3 = new com.yunke.common.net.request.TaskCompleteBody();
            v0_3.setUserId(com.yunke.common.i.d().getUserId());
            v0_3.setTaskKey(p5);
            v0_3.setDoStatus(v6_8);
            try {
                com.yunke.common.net.d.with().O0(v0_3).enqueue(new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$pushResult$1());
            } catch (String v6_3) {
                StringBuilder v1_4 = com.yunke.helper.script.Script.a.n();
                String v6_4 = v6_3.getMessage();
                String v2_1 = new StringBuilder();
                v2_1.append("pushResult 请求异常: ");
                v2_1.append(v6_4);
                com.yunke.util.j.c(v1_4, v2_1.toString());
            }
            String v6_7 = com.yunke.helper.script.Script.a.n();
            String v0_1 = com.yunke.util.GsonUtils.a.d(v0_3);
            StringBuilder v1_7 = new StringBuilder();
            v1_7.append("上传数据---");
            v1_7.append(v0_1);
            v1_7.append(p5);
            com.yunke.util.j.a(v6_7, v1_7.toString());
        }
        return;
    }

    public static final synthetic Object o(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.l0(p1, p2);
    }

    private final Object o0(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object p(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.m0(p1, p2, p3);
    }

    private final void p0()
    {
        com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.b);
        return;
    }

    public static final synthetic Object q(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.o0(p1);
    }

    private final void q0(String p7, String p8, String p9, String p10, String p11)
    {
        com.yunke.repository.model.FriendSendRecordModel v0_1 = new com.yunke.repository.model.FriendSendRecordModel(p7, p8, p9, p10, p11);
        retrofit2.Call v7_5 = com.yunke.util.GsonUtils.a.d(v0_1);
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$saveFriendSendRecord$1 v8_2 = new StringBuilder();
        v8_2.append("----saveFriendSendRecord--");
        v8_2.append(v7_5);
        com.yunke.util.j.d(v8_2.toString());
        com.yunke.common.net.d.with().v1(v0_1).enqueue(new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$saveFriendSendRecord$1());
        return;
    }

    public static final synthetic Object r(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.r0(p1, p2);
    }

    private final Object r0(String p2, kotlin.coroutines.Continuation p3)
    {
        java.util.List v3_0 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.c;
        if ((v3_0 == null) || (!v3_0.isEmpty())) {
            java.util.List v3_2 = v3_0.iterator();
            while (v3_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v3_2.next()), p2)) {
                }
            }
            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.c.add(p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object s(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.s0(p1, p2);
    }

    private final Object s0(String p2, kotlin.coroutines.Continuation p3)
    {
        java.util.List v3_0 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d;
        if ((v3_0 == null) || (!v3_0.isEmpty())) {
            java.util.List v3_2 = v3_0.iterator();
            while (v3_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v3_2.next()), p2)) {
                }
            }
            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d.add(p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object t(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u0(p1);
    }

    private final void t0(String p6)
    {
        if ((!android.text.TextUtils.isEmpty(p6)) && (!com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d.isEmpty())) {
            int v1_0 = com.yunke.common.utils.b0.h("key_all_grow_only_send_massage_cache", "");
            StringBuilder v2_1 = new java.util.HashMap();
            if (!android.text.TextUtils.isEmpty(v1_0)) {
                int v1_2 = new com.google.gson.Gson().fromJson(v1_0, new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$saveSendPersonCache$1().getType());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "Gson().fromJson(string, …g?, String?>?>() {}.type)");
                v2_1 = ((java.util.Map) v1_2);
            }
            int v1_6;
            int v1_4 = ((String) v2_1.get(p6));
            if (android.text.TextUtils.isEmpty(v1_4)) {
                v1_6 = new com.yunke.common.net.entity.OperationCacheEntity();
            } else {
                v1_6 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v1_4, com.yunke.common.net.entity.OperationCacheEntity));
            }
            String v3_7 = v1_6.getmSendList();
            if (v3_7 == null) {
                v3_7 = new java.util.ArrayList();
            }
            String v3_11 = kotlin.collections.CollectionsKt.toMutableList(kotlin.collections.CollectionsKt.distinct(kotlin.collections.CollectionsKt.plus(v3_7, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d)));
            v1_6.setmSendList(v3_11);
            v2_1.put(p6, new com.google.gson.Gson().toJson(v1_6));
            com.yunke.common.utils.b0.s("key_all_grow_only_send_massage_cache", new com.google.gson.Gson().toJson(v2_1));
            String v0_5 = com.yunke.helper.script.Script.a.n();
            int v1_17 = v3_11.size();
            StringBuilder v2_8 = new StringBuilder();
            v2_8.append("saveSendPersonCache: 已保存taskKey=");
            v2_8.append(p6);
            v2_8.append("，发送人数=");
            v2_8.append(v1_17);
            com.yunke.util.j.a(v0_5, v2_8.toString());
            return;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "saveSendPersonCache: taskKey为空或发送列表为空，跳过保存");
            return;
        }
    }

    public static final synthetic Object u(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, com.yunke.common.net.entity.TaskEntity p1, int p2, String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        return p0.w0(p1, p2, p3, p4, p5);
    }

    private final Object u0(kotlin.coroutines.Continuation p10)
    {
        int v4 = ((int) (((double) com.blankj.utilcode.util.g1.c()) * 4605380978949069210));
        com.yunke.rpa.api.By.a.G0(((int) (((double) (com.blankj.utilcode.util.g1.d() / 10)) * 4620974692658839552)), v4, 100, v4, 1000);
        return kotlin.Unit.INSTANCE;
    }

    public static final synthetic Object v(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, com.yunke.common.net.entity.TaskEntity p1, int p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.y0(p1, p2, p3, p4);
    }

    private final boolean v0(com.yunke.rpa.uni.UiObject p4)
    {
        p4.C0();
        int v4_2 = (com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.m(p4, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.b) ^ 1);
        com.yunke.rpa.api.By.a.P0(1800);
        return v4_2;
    }

    public static final synthetic Object w(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.common.net.entity.TaskEntity p3, kotlin.coroutines.Continuation p4)
    {
        return p0.N0(p1, p2, p3, p4);
    }

    private final Object w0(com.yunke.common.net.entity.TaskEntity p45, int p46, String p47, String p48, kotlin.coroutines.Continuation p49)
    {
        long v2_0;
        int v1_4;
        if (!(p49 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$l)) {
            v2_0 = this;
            v1_4 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$l(this, p49);
        } else {
            v1_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$l) p49);
            long v2_40 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$l) p49).r;
            if ((v2_40 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$l) p49).r = (v2_40 - -2147483648);
                v2_0 = this;
            }
        }
        com.yunke.helper.utils.WindowConsoleLogUtils v0_149;
        int v4_6;
        Object v7_5;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_5;
        int v4_7;
        Object v7_6;
        long v2_1;
        com.yunke.helper.script.util.WechatChattingManager v11_9;
        Object v7_7;
        int v4_9;
        long v2_3;
        int v4_10;
        long v2_4;
        int v4_11;
        long v2_5;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_11;
        int v4_13;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_12;
        int v12_51;
        Object v7_15;
        com.yunke.helper.script.util.WechatChattingManager v11_18;
        int v1_1;
        Object v7_17;
        com.yunke.helper.script.util.WechatChattingManager v5_1;
        com.yunke.helper.script.util.WechatChattingManager v5_2;
        Object v7_18;
        int v1_2;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_18;
        Object v7_19;
        int v1_3;
        int v3_31;
        com.yunke.helper.script.util.WechatChattingManager v5_0;
        Object v7_20;
        long v2_14;
        int v1_5;
        long v24_32;
        int v3_33;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_21;
        int v1_6;
        int v13_0;
        long v2_17;
        long v2_18;
        int v3_35;
        int v1_8;
        int v13_1;
        int v1_9;
        long v2_19;
        int v13_2;
        int v3_37;
        int v1_10;
        com.yunke.helper.script.util.WechatChattingManager v5_10;
        long v2_20;
        com.yunke.helper.script.util.WechatChattingManager v5_11;
        int v1_11;
        long v2_21;
        int v13_4;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_27;
        long v2_22;
        long v14_38;
        int v3_40;
        long v2_23;
        int v13_6;
        int v13_7;
        com.yunke.helper.script.util.WechatChattingManager v5_14;
        com.yunke.helper.script.util.WechatChattingManager v5_15;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_30;
        com.yunke.helper.script.util.WechatChattingManager v9_7;
        com.yunke.helper.script.util.WechatChattingManager v9_8;
        int v15_0;
        long v2_26;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_31;
        com.yunke.helper.script.util.WechatChattingManager v11_34;
        int v15_1;
        int v13_11;
        int v1_18;
        int v15_2;
        long v2_29;
        int v15_3;
        com.yunke.helper.script.util.WechatChattingManager v5_19;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_35;
        long v2_31;
        Object v7_37;
        int v1_21;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_36;
        int v15_5;
        com.yunke.helper.script.util.WechatChattingManager v5_21;
        com.yunke.helper.script.util.WechatChattingManager v45_1;
        long v2_32;
        int v15_6;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_37;
        long v2_33;
        int v1_23;
        int v15_7;
        int v12_2;
        com.yunke.helper.script.util.WechatChattingManager v45_3;
        Object v7_39;
        long v6_0;
        int v1_24;
        long v2_34;
        com.yunke.helper.script.util.WechatChattingManager v9_16;
        int v12_3;
        com.yunke.helper.script.util.WechatChattingManager v9_17;
        int v15_9;
        long v6_1;
        long v6_2;
        String v25_9;
        int v15_10;
        int v12_5;
        int v15_12;
        com.yunke.helper.script.util.WechatChattingManager v9_21;
        long v8_0;
        long v6_5;
        long v10_0;
        long v10_1;
        long v8_1;
        long v6_6;
        int v12_9;
        com.yunke.helper.script.util.WechatChattingManager v9_23;
        long v10_3;
        int v12_11;
        long v2_42;
        long v10_4;
        long v6_10;
        int v12_13;
        long v10_6;
        long v6_11;
        int v12_14;
        com.yunke.helper.script.util.WechatChattingManager v9_28;
        long v6_12;
        long v10_7;
        long v6_13;
        long v10_8;
        int v12_16;
        com.yunke.helper.script.util.WechatChattingManager v9_29;
        long v10_9;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_53;
        int v12_17;
        long v10_10;
        int v12_18;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_54;
        long v10_12;
        int v12_21;
        long v10_14;
        int v12_22;
        long v6_19;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_60;
        long v14_0;
        long v8_17;
        long v6_22;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_133;
        int v3_0;
        com.yunke.common.net.entity.MaterialMsgsEntity v33_0;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_63;
        long v14_3;
        long v8_20;
        com.yunke.common.net.entity.MaterialMsgsEntity v33_1;
        String v34_1;
        long v14_4;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_67;
        long v14_6;
        long v14_7;
        int v3_7;
        com.yunke.helper.script.util.WechatChattingManager v11_0;
        int v3_8;
        String v34_0;
        int v15_38;
        int v4_0;
        long v8_26;
        int v12_34;
        long v24_11;
        long v14_10;
        com.yunke.helper.script.util.WechatChattingManager v11_2;
        Object v7_0;
        int v4_1;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_72;
        long v14_11;
        int v3_11;
        int v4_2;
        int v4_3;
        int v16_0;
        long v8_29;
        com.yunke.helper.script.util.WechatChattingManager v11_4;
        long v14_13;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1;
        long v8_30;
        int v16_1;
        long v14_14;
        long v8_31;
        int v4_5;
        int v3_14;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_2;
        int v3_15;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_32 = v1_4.p;
        int v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v7_1 = "current.content";
        com.yunke.helper.script.util.WechatChattingManager v9_4 = "";
        switch (v1_4.r) {
            case 0:
                v16_0 = 1;
                kotlin.ResultKt.throwOnFailure(v0_32);
                com.yunke.helper.utils.WindowConsoleLogUtils v0_140 = p45.getMaterial().getMsgs();
                if ((v0_140 != null) && (!v0_140.isEmpty())) {
                    v0_1 = p45;
                    v45_1 = p45.getMaterial().getMsgs();
                    v4_0 = p47;
                    v5_0 = p48;
                    v10_1 = v1_4;
                    v6_0 = v2_0;
                    v12_2 = 1;
                    v8_1 = 0;
                    v11_0 = 0;
                    v13_0 = 0;
                    v14_0 = 0;
                    v15_0 = 0;
                    v1_1 = p46;
                    if (v15_0 >= v45_1.size()) {
                        long v2_46 = v45_1;
                        v8_0 = v3_2;
                        v33_1 = v9_4;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_46, "sendList");
                        v5_19 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_46, 10));
                        long v2_47 = v2_46.iterator();
                        while (v2_47.hasNext()) {
                            int v3_50;
                            int v3_49 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_47.next());
                            com.yunke.helper.script.util.WechatChattingManager v11_38 = new com.yunke.common.net.entity.ContentModel(0, 0, 0, 0, 15, 0);
                            long v6_27 = v3_49.getType();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_27, "repoModel.type");
                            v11_38.setType(v6_27);
                            long v6_28 = v3_49.getContent();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_28, "repoModel.content");
                            v11_38.setContent(v6_28);
                            if (!android.text.TextUtils.isEmpty(v3_49.getDesc())) {
                                v3_50 = v3_49.getDesc();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_50, "repoModel.desc");
                            } else {
                                v3_50 = v33_1;
                            }
                            v11_38.setDesc(v3_50);
                            v5_19.add(v11_38);
                        }
                        v10_1.a = v0_1;
                        v10_1.b = v4_0;
                        v10_1.c = v5_19;
                        v10_1.d = 0;
                        v10_1.e = 0;
                        v10_1.f = 0;
                        v10_1.g = v1_1;
                        v10_1.r = 20;
                        if (com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE.getNonXcxContentList(v5_19, v10_1) != v8_0) {
                            v7_39 = v0_1;
                            v6_19 = v4_0;
                            v4_11 = v1_1;
                            v1_4 = v10_1;
                            v1_4.a = v7_39;
                            v1_4.b = v6_19;
                            v1_4.c = 0;
                            v1_4.g = v4_11;
                            v1_4.r = 21;
                            v0_32 = com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE.getXcxSendList(v5_19, v1_4);
                            if (v0_32 != v8_0) {
                                v10_14 = v6_19;
                                v16_1 = v7_39;
                                int v17_0 = v4_11;
                                com.yunke.helper.script.util.WechatChattingManager v11_36 = ((java.util.List) v0_32);
                                if (v11_36.isEmpty()) {
                                } else {
                                    v1_4.a = 0;
                                    v1_4.b = 0;
                                    v1_4.r = 22;
                                    if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.saveXcxSendTask$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE, v10_14, v11_36, 0, 0, 0, 0, v16_1, v17_0, "SOURCE_CODE_SEND_GROW_TO_ONLY_FRIENDS", v1_4, 60, 0) != v8_0) {
                                    } else {
                                        return v8_0;
                                    }
                                }
                            } else {
                                return v8_0;
                            }
                        } else {
                            return v8_0;
                        }
                    } else {
                        int v3_9;
                        long v2_51 = v45_1;
                        v33_0 = v9_4;
                        v9_29 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_51.get(v15_0));
                        v34_0 = v7_1;
                        Object v7_42 = v9_29.getType();
                        if (v7_42 == null) {
                            v8_0 = v3_2;
                            v3_9 = v8_1;
                            v9_8 = v34_0;
                            int v21 = 2;
                        } else {
                            com.yunke.helper.script.util.WechatChattingManager v11_5;
                            long v24_7;
                            com.yunke.helper.script.util.WechatChattingManager v11_6;
                            long v35_1;
                            int v12_7;
                            long v35_3 = v3_2;
                            switch (v7_42.hashCode()) {
                                case 49:
                                    v3_9 = v8_1;
                                    v8_0 = v35_3;
                                    v21 = 2;
                                    v35_1 = v11_0;
                                    v11_5 = v9_29;
                                    if (v7_42.equals("1")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                        Object v7_35 = v11_5.getContent();
                                        v9_28 = v34_0;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_35, v9_28);
                                        v10_1.a = v6_0;
                                        v10_1.b = v0_1;
                                        v10_1.c = v4_0;
                                        v10_1.d = v5_0;
                                        v10_1.e = v2_51;
                                        v10_1.f = 0;
                                        v10_1.g = v1_1;
                                        v10_1.h = v15_0;
                                        v10_1.i = v14_0;
                                        v10_1.j = v13_0;
                                        com.yunke.helper.script.util.WechatChattingManager v11_17 = v35_1;
                                        v10_1.k = v11_17;
                                        v10_1.l = v3_9;
                                        v10_1.r = v16_0;
                                        Object v7_36 = com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v7_35, 0, 0, 0, 0, v10_1, 30, 0);
                                        if (v7_36 != v8_0) {
                                            v14_14 = v0_1;
                                            v0_72 = v7_36;
                                            v7_37 = v10_1;
                                            v10_12 = v1_1;
                                            v1_24 = v11_17;
                                            v11_18 = v2_51;
                                            v2_34 = v14_0;
                                            v6_13 = v3_9;
                                            v3_40 = v6_0;
                                            v5_15 = v4_0;
                                            v4_10 = v5_0;
                                            v12_2 = ((Boolean) v0_72).booleanValue();
                                            v16_0 = 1;
                                            v15_0++;
                                            if ((v2_34 != 0) || (v12_2 == 0)) {
                                                v5_0 = v4_10;
                                                v4_0 = v5_15;
                                                v3_2 = v8_0;
                                                v45_1 = v11_18;
                                                v11_0 = v1_24;
                                                v8_1 = v6_13;
                                                v1_1 = v10_12;
                                                v6_0 = v3_40;
                                                v10_1 = v7_37;
                                                v7_1 = v9_28;
                                                v0_1 = v14_14;
                                                v9_4 = v33_0;
                                                v14_0 = v2_34;
                                            } else {
                                                if ((v1_24 != 0) || (com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.h.length() <= 0)) {
                                                    v5_0 = v4_10;
                                                    v4_0 = v5_15;
                                                    v3_2 = v8_0;
                                                    v45_1 = v11_18;
                                                    v11_0 = v1_24;
                                                    v8_1 = v6_13;
                                                    v1_1 = v10_12;
                                                    v6_0 = v3_40;
                                                    v10_1 = v7_37;
                                                    v7_1 = v9_28;
                                                    v0_1 = v14_14;
                                                    v14_0 = 1;
                                                    v9_4 = v33_0;
                                                } else {
                                                    int v1_25 = v14_14.getTaskKey();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_25, "taskModel.taskKey");
                                                    long v2_35 = com.blankj.utilcode.util.p1.Q0(System.currentTimeMillis());
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_35, "millis2String(System.currentTimeMillis())");
                                                    v5_0 = v4_10;
                                                    v4_0 = v5_15;
                                                    v3_2 = v8_0;
                                                    v1_1 = v10_12;
                                                    v45_1 = v11_18;
                                                    v11_0 = 1;
                                                    v8_1 = v6_13;
                                                    v10_1 = v7_37;
                                                    v7_1 = v9_28;
                                                    v9_4 = v33_0;
                                                    v6_0 = v3_40.q0(v1_25, v2_35, com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.h, v4_10, v5_15);
                                                    v0_1 = v14_14;
                                                    v14_0 = 1;
                                                }
                                            }
                                        }
                                    } else {
                                        v9_8 = v34_0;
                                        v11_0 = v35_1;
                                    }
                                case 50:
                                    v24_7 = v12_2;
                                    v9_8 = v34_0;
                                    v12_7 = v8_1;
                                    v8_0 = v35_3;
                                    v35_1 = v11_0;
                                    v11_6 = "2";
                                    if (v7_42.equals("2")) {
                                        v34_1 = v9_8;
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                        Object v7_13 = v16_0;
                                        while(true) {
                                            com.yunke.helper.script.util.WechatChattingManager v9_10 = (v15_0 + v7_13);
                                            com.yunke.helper.script.util.WechatChattingManager v45_5 = v8_0;
                                            if ((v9_10 >= v2_51.size()) || (v7_13 >= 5)) {
                                                break;
                                            }
                                            long v8_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_51.get(v9_10));
                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v8_6.getType(), v11_6)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v8_6.getType(), "3"))) {
                                                break;
                                            }
                                            v7_13++;
                                            v8_0 = v45_5;
                                        }
                                        long v8_9 = com.yunke.helper.script.Script.a;
                                        com.yunke.helper.script.util.WechatChattingManager v9_13 = v8_9.n();
                                        com.yunke.helper.script.util.WechatChattingManager v11_8 = new StringBuilder();
                                        com.yunke.helper.script.Script v46_3 = v8_9;
                                        v11_8.append("准备发送图片/视频，起始索引: ");
                                        v11_8.append(v13_0);
                                        v11_8.append(", 数量: ");
                                        v11_8.append(v7_13);
                                        com.yunke.util.j.c(v9_13, v11_8.toString());
                                        if (v12_7 == 0) {
                                            v11_9 = v45_5;
                                            Object v47_1 = v7_13;
                                            com.yunke.helper.script.util.WechatChattingManager v45_6 = v12_7;
                                            long v8_13 = v35_1;
                                            v10_1.a = v6_0;
                                            v10_1.b = v0_1;
                                            v10_1.c = v4_0;
                                            v10_1.d = v5_0;
                                            v10_1.e = v2_51;
                                            v10_1.f = 0;
                                            v10_1.g = v1_1;
                                            v10_1.h = v15_0;
                                            v10_1.i = v14_0;
                                            v10_1.j = v13_0;
                                            v12_9 = v24_7;
                                            v10_1.k = v12_9;
                                            v10_1.l = v8_13;
                                            int v3_10 = v45_6;
                                            v10_1.m = v3_10;
                                            v10_1.n = v7_13;
                                            v10_1.r = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v10_1) != v11_9) {
                                                v9_16 = v3_10;
                                                v7_15 = v4_0;
                                                v3_11 = v1_1;
                                                v4_3 = v2_51;
                                                v2_17 = v47_1;
                                                v1_8 = v0_1;
                                                v0_18 = v6_0;
                                                v6_2 = v10_1;
                                                v10_4 = v35_1;
                                                v6_2.a = v0_18;
                                                v6_2.b = v1_8;
                                                v6_2.c = v7_15;
                                                v6_2.d = v5_0;
                                                v6_2.e = v4_3;
                                                v6_2.g = v3_11;
                                                v6_2.h = v15_0;
                                                v6_2.i = v14_0;
                                                v6_2.j = v13_0;
                                                v6_2.k = v12_9;
                                                v6_2.l = v10_4;
                                                v6_2.m = v9_16;
                                                v6_2.n = v2_17;
                                                long v24_9 = v0_18;
                                                v6_2.r = 9;
                                                com.yunke.helper.utils.WindowConsoleLogUtils v0_20 = v4_3;
                                                String v25_4 = v5_0;
                                                int v26_2 = v7_15;
                                                int v27_2 = v3_11;
                                                int v3_13 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v6_2, 2, 0);
                                                if (v3_13 != v11_9) {
                                                    v7_17 = v0_20;
                                                    v0_21 = v3_13;
                                                    v4_5 = v9_16;
                                                    v5_10 = v10_4;
                                                    v8_17 = v14_0;
                                                    v10_6 = v15_0;
                                                    v14_6 = v25_4;
                                                    v15_5 = v26_2;
                                                    v3_14 = v27_2;
                                                    v9_17 = v1_8;
                                                    v1_9 = v24_9;
                                                    if (!((Boolean) v0_21).booleanValue()) {
                                                        v6_0 = v1_9;
                                                        v1_1 = v3_14;
                                                        v3_15 = v6_2;
                                                        v7_18 = v2_17;
                                                        v2_18 = v4_5;
                                                        v4_0 = v15_5;
                                                        v15_6 = v8_17;
                                                        v24_11 = v13_0;
                                                        v13_7 = v7_17;
                                                        v12_11 = v5_10;
                                                        v5_0 = v14_6;
                                                        v14_7 = v12_9;
                                                        v0_27 = v9_17;
                                                        long v10_11 = (v10_6 + v7_18);
                                                        Object v7_31 = (v24_11 + v7_18);
                                                        long v8_32 = com.yunke.helper.script.Script.a.n();
                                                        com.yunke.helper.script.util.WechatChattingManager v9_25 = new StringBuilder();
                                                        com.yunke.helper.script.util.WechatChattingManager v45_12 = v0_27;
                                                        v9_25.append("图片/视频发送完成，下次起始索引: ");
                                                        v9_25.append(v7_31);
                                                        com.yunke.util.j.c(v8_32, v9_25.toString());
                                                        if ((v15_6 != 0) || (v14_7 == 0)) {
                                                            v10_1 = v3_15;
                                                            v3_2 = v11_9;
                                                            v11_0 = v12_11;
                                                            v12_2 = v14_7;
                                                            v14_0 = v15_6;
                                                            v15_0 = v10_11;
                                                            v0_1 = v45_12;
                                                            v8_1 = v2_18;
                                                            v45_1 = v13_7;
                                                            v9_4 = v33_0;
                                                            v13_0 = v7_31;
                                                        } else {
                                                            v0_1 = v45_12;
                                                            v8_1 = v2_18;
                                                            v15_0 = v10_11;
                                                            v45_1 = v13_7;
                                                            v9_4 = v33_0;
                                                            v10_1 = v3_15;
                                                            v13_0 = v7_31;
                                                            v3_2 = v11_9;
                                                            v11_0 = v12_11;
                                                            v12_2 = v14_7;
                                                            v14_0 = v16_0;
                                                        }
                                                        v7_1 = v34_1;
                                                    } else {
                                                        v6_2.a = v1_9;
                                                        v6_2.b = v9_17;
                                                        v6_2.c = v15_5;
                                                        v6_2.d = v14_6;
                                                        v6_2.e = v7_17;
                                                        v6_2.g = v3_14;
                                                        v6_2.h = v10_6;
                                                        v6_2.i = v8_17;
                                                        v6_2.j = v13_0;
                                                        v6_2.k = v5_10;
                                                        v6_2.l = v4_5;
                                                        v6_2.m = v2_17;
                                                        v6_2.r = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v6_2) != v11_9) {
                                                            v0_30 = v2_17;
                                                            v12_13 = v7_17;
                                                            v2_19 = v8_17;
                                                            v7_19 = v9_17;
                                                            v6_2.a = v1_9;
                                                            v6_2.b = v7_19;
                                                            v6_2.c = v15_5;
                                                            v6_2.d = v14_6;
                                                            v6_2.e = v12_13;
                                                            v6_2.g = v3_14;
                                                            v6_2.h = v10_6;
                                                            v6_2.i = v2_19;
                                                            v6_2.j = v13_0;
                                                            v6_2.k = v5_10;
                                                            v6_2.l = v4_5;
                                                            v6_2.m = v0_30;
                                                            v6_2.r = 11;
                                                            boolean v37 = v0_30;
                                                            com.yunke.common.net.entity.TaskEntity v40 = v6_2;
                                                            int v36 = v13_0;
                                                            v0_31 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v36, v37, 0, 0, v40, 12, 0);
                                                            if (v0_31 != v11_9) {
                                                                v15_7 = v7_19;
                                                                v7_20 = v15_5;
                                                                v6_5 = v10_6;
                                                                v13_7 = v12_13;
                                                                v8_20 = v36;
                                                                v10_7 = v2_19;
                                                                v12_14 = v3_14;
                                                                v2_20 = v37;
                                                                v3_15 = v40;
                                                                com.yunke.helper.utils.WindowConsoleLogUtils v0_33;
                                                                if (v0_31 != null) {
                                                                    v0_33 = 0;
                                                                } else {
                                                                    v0_33 = v16_0;
                                                                }
                                                                v3_15.a = v1_9;
                                                                v3_15.b = v15_7;
                                                                v3_15.c = v7_20;
                                                                v3_15.d = v14_6;
                                                                v3_15.e = v13_7;
                                                                v3_15.g = v12_14;
                                                                v3_15.h = v6_5;
                                                                v3_15.i = v10_7;
                                                                v3_15.j = v8_20;
                                                                v3_15.k = v0_33;
                                                                v3_15.l = v5_10;
                                                                v3_15.m = v4_5;
                                                                v3_15.n = v2_20;
                                                                v3_15.r = 12;
                                                                v24_11 = v8_20;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v3_15) != v11_9) {
                                                                    v0_35 = v2_20;
                                                                    v2_21 = v6_5;
                                                                    v6_6 = v0_33;
                                                                    v7_18 = v0_35;
                                                                    v0_27 = v15_7;
                                                                    v15_6 = v10_7;
                                                                    v10_6 = v2_21;
                                                                    v2_18 = v4_5;
                                                                    v4_0 = v7_20;
                                                                    v6_0 = v1_9;
                                                                    v1_1 = v12_14;
                                                                    v12_11 = v5_10;
                                                                    v5_0 = v14_6;
                                                                    v14_7 = v6_6;
                                                                } else {
                                                                    v8_0 = v11_9;
                                                                    return v8_0;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            int v3_17;
                                            long v8_23 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v2_51.get(v15_0));
                                            com.yunke.helper.script.util.WechatChattingManager v9_19 = v8_23.getContent();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_19, "currentContent.content");
                                            com.yunke.helper.script.util.WechatChattingManager v9_20 = v6_0.P(v9_19);
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_23.getType(), "3")) {
                                                v3_17 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.c;
                                            } else {
                                                v3_17 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.e;
                                            }
                                            long v8_25;
                                            com.yunke.helper.script.util.WechatChattingManager v45_7;
                                            com.yunke.helper.script.util.WechatChattingManager v11_14 = v46_3.n();
                                            long v8_24 = v8_23.getType();
                                            long v24_13 = v3_17;
                                            int v3_19 = new StringBuilder();
                                            Object v47_2 = v7_13;
                                            v3_19.append("快速发送模式，文件路径: ");
                                            v3_19.append(v9_20);
                                            v3_19.append(", 类型: ");
                                            v3_19.append(v8_24);
                                            com.yunke.util.j.a(v11_14, v3_19.toString());
                                            if (android.text.TextUtils.isEmpty(v9_20)) {
                                                v11_9 = v45_5;
                                                v45_7 = v12_7;
                                                v8_25 = v35_1;
                                                com.yunke.util.j.c(v46_3.n(), "文件路径为空，将使用常规方式发送");
                                            } else {
                                                if (!new java.io.File(v9_20).exists()) {
                                                    v11_9 = v45_5;
                                                    v8_25 = v35_1;
                                                    int v3_26 = v46_3.n();
                                                    Object v7_25 = new StringBuilder();
                                                    v45_7 = v12_7;
                                                    v7_25.append("本地文件不存在，将使用常规方式发送: ");
                                                    v7_25.append(v9_20);
                                                    com.yunke.util.j.c(v3_26, v7_25.toString());
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("文件不存在，降级为常规发送");
                                                } else {
                                                    v10_1.a = v6_0;
                                                    v10_1.b = v0_1;
                                                    v10_1.c = v4_0;
                                                    v10_1.d = v5_0;
                                                    v10_1.e = v2_51;
                                                    v10_1.f = v9_20;
                                                    v10_1.g = v1_1;
                                                    v10_1.h = v15_0;
                                                    v10_1.i = v14_0;
                                                    v10_1.j = v13_0;
                                                    long v8_27 = v35_1;
                                                    v10_1.k = v8_27;
                                                    v10_1.l = v12_7;
                                                    v7_18 = v47_2;
                                                    v10_1.m = v7_18;
                                                    v10_1.r = 2;
                                                    int v3_30 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.fastSendImageOrVideo(v9_20, v24_13, v10_1);
                                                    v11_9 = v45_5;
                                                    if (v3_30 != v11_9) {
                                                        v1_11 = v0_1;
                                                        v0_37 = v3_30;
                                                        v3_31 = v2_51;
                                                        v2_23 = v1_1;
                                                        v9_21 = v4_0;
                                                        v4_6 = v12_7;
                                                        v12_17 = v9_20;
                                                        v14_10 = v5_0;
                                                        v5_11 = v8_27;
                                                        v8_26 = v14_0;
                                                        com.yunke.helper.script.Script v46_4;
                                                        Object v47_3;
                                                        com.yunke.helper.script.util.WechatChattingManager v45_8;
                                                        com.yunke.helper.utils.WindowConsoleLogUtils v0_39 = ((Boolean) v0_37).booleanValue();
                                                        if (v0_39 == null) {
                                                            v45_8 = v0_39;
                                                            v46_4 = v1_11;
                                                            v47_3 = v2_23;
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "快速发送失败，将使用常规方式发送");
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("快速发送失败，降级为常规发送");
                                                        } else {
                                                            v45_8 = v0_39;
                                                            com.yunke.helper.utils.WindowConsoleLogUtils v0_44 = com.yunke.helper.script.Script.a.n();
                                                            v46_4 = v1_11;
                                                            int v1_15 = new StringBuilder();
                                                            v47_3 = v2_23;
                                                            v1_15.append("快速发送图片/视频成功: ");
                                                            v1_15.append(v12_17);
                                                            com.yunke.util.j.a(v0_44, v1_15.toString());
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("快速发送图片/视频成功");
                                                        }
                                                        v0_36 = v45_8;
                                                        v2_22 = v47_3;
                                                        v12_16 = v3_31;
                                                        v1_10 = v10_1;
                                                        v10_6 = v15_0;
                                                        v15_9 = v46_4;
                                                        if (v0_36 != null) {
                                                            v3_15 = v1_10;
                                                            v2_18 = v4_6;
                                                            v4_0 = v9_21;
                                                            v24_11 = v13_0;
                                                            v0_27 = v15_9;
                                                            v1_1 = v2_22;
                                                            v15_6 = v8_26;
                                                            v13_7 = v12_16;
                                                            v12_11 = v5_11;
                                                            v5_0 = v14_10;
                                                            v14_7 = v16_0;
                                                        } else {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "开始常规发送图片/视频");
                                                            v1_10.a = v6_0;
                                                            v1_10.b = v15_9;
                                                            v1_10.c = v9_21;
                                                            v1_10.d = v14_10;
                                                            v1_10.e = v12_16;
                                                            v1_10.f = 0;
                                                            v1_10.g = v2_22;
                                                            v1_10.h = v10_6;
                                                            v1_10.i = v8_26;
                                                            v1_10.j = v13_0;
                                                            v1_10.k = v5_11;
                                                            v1_10.l = v4_6;
                                                            v1_10.m = v7_18;
                                                            v1_10.r = 3;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_10) != v11_9) {
                                                                v0_53 = v6_0;
                                                                v2_26 = v9_21;
                                                                v3_33 = v15_9;
                                                                v15_10 = v12_16;
                                                                v12_18 = v10_6;
                                                                v10_8 = v8_26;
                                                                v8_29 = v4_6;
                                                                v4_7 = v1_10;
                                                                v1_18 = v14_10;
                                                                v14_11 = v2_22;
                                                                com.yunke.helper.script.util.WechatChattingManager v9_22 = v5_11;
                                                                v4_7.a = v0_53;
                                                                v4_7.b = v3_33;
                                                                v4_7.c = v2_26;
                                                                v4_7.d = v1_18;
                                                                v4_7.e = v15_10;
                                                                v4_7.g = v14_11;
                                                                v4_7.h = v12_18;
                                                                v4_7.i = v10_8;
                                                                v4_7.j = v13_0;
                                                                v4_7.k = v9_22;
                                                                v4_7.l = v8_29;
                                                                v4_7.m = v7_18;
                                                                v4_7.r = 4;
                                                                long v24_16 = v3_33;
                                                                String v25_7 = v1_18;
                                                                int v26_3 = v2_26;
                                                                int v1_20 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v4_7, 2, 0);
                                                                if (v1_20 != v11_9) {
                                                                    v1_21 = v0_53;
                                                                    v0_54 = v1_20;
                                                                    v5_14 = v9_22;
                                                                    v6_10 = v13_0;
                                                                    v3_35 = v24_16;
                                                                    v13_11 = v25_7;
                                                                    v2_29 = v26_3;
                                                                    if (!((Boolean) v0_54).booleanValue()) {
                                                                        v9_23 = v1_21;
                                                                        v12_11 = v5_14;
                                                                        v5_0 = v13_11;
                                                                        v13_7 = v15_10;
                                                                        v15_6 = v10_8;
                                                                        v10_6 = v12_18;
                                                                        v0_27 = v3_35;
                                                                        v3_15 = v4_7;
                                                                        v2_18 = v8_29;
                                                                        v1_1 = v14_11;
                                                                        v4_0 = v2_29;
                                                                        v14_7 = 0;
                                                                        v24_11 = v6_10;
                                                                        v6_0 = v9_23;
                                                                    } else {
                                                                        v4_7.a = v1_21;
                                                                        v4_7.b = v3_35;
                                                                        v4_7.c = v2_29;
                                                                        v4_7.d = v13_11;
                                                                        v4_7.e = v15_10;
                                                                        v4_7.g = v14_11;
                                                                        v4_7.h = v12_18;
                                                                        v4_7.i = v10_8;
                                                                        v4_7.j = v6_10;
                                                                        v4_7.k = v5_14;
                                                                        v4_7.l = v8_29;
                                                                        v4_7.m = v7_18;
                                                                        v4_7.r = 5;
                                                                        v9_23 = v1_21;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v4_7) != v11_9) {
                                                                            v1_4 = v4_7;
                                                                            v0_60 = v7_18;
                                                                            v4_9 = v8_29;
                                                                            v8_30 = v10_8;
                                                                            v10_9 = v12_18;
                                                                            v12_21 = v15_10;
                                                                            v2_31 = v2_29;
                                                                            v15_12 = v3_35;
                                                                            v1_4.a = v9_23;
                                                                            v1_4.b = v15_12;
                                                                            v1_4.c = v2_31;
                                                                            v1_4.d = v13_11;
                                                                            v1_4.e = v12_21;
                                                                            v1_4.g = v14_11;
                                                                            v1_4.h = v10_9;
                                                                            v1_4.i = v8_30;
                                                                            v1_4.j = v6_10;
                                                                            v1_4.k = v5_14;
                                                                            v1_4.l = v4_9;
                                                                            v1_4.m = v0_60;
                                                                            v1_4.r = 6;
                                                                            int v27_3 = v0_60;
                                                                            long v30_1 = v1_4;
                                                                            int v26_4 = v6_10;
                                                                            v0_63 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v26_4, v27_3, 0, 0, v30_1, 12, 0);
                                                                            if (v0_63 != v11_9) {
                                                                                v13_7 = v12_21;
                                                                                v12_22 = v14_11;
                                                                                v14_13 = v13_11;
                                                                                v6_11 = v2_31;
                                                                                v3_37 = v10_9;
                                                                                v1_23 = v27_3;
                                                                                v2_32 = v30_1;
                                                                                v10_10 = v8_30;
                                                                                v8_31 = v26_4;
                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v0_65;
                                                                                if (v0_63 != null) {
                                                                                    v0_65 = 0;
                                                                                } else {
                                                                                    v0_65 = v16_0;
                                                                                }
                                                                                v2_32.a = v9_23;
                                                                                v2_32.b = v15_12;
                                                                                v2_32.c = v6_11;
                                                                                v2_32.d = v14_13;
                                                                                v2_32.e = v13_7;
                                                                                v2_32.g = v12_22;
                                                                                v2_32.h = v3_37;
                                                                                v2_32.i = v10_10;
                                                                                v2_32.j = v8_31;
                                                                                v2_32.k = v0_65;
                                                                                v2_32.l = v5_14;
                                                                                v2_32.m = v4_9;
                                                                                v2_32.n = v1_23;
                                                                                v2_32.r = 7;
                                                                                v25_9 = v3_37;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v2_32) != v11_9) {
                                                                                    v1_4 = v2_32;
                                                                                    v2_33 = v6_11;
                                                                                    v0_67 = v1_23;
                                                                                    v6_12 = v0_65;
                                                                                    v4_0 = v2_33;
                                                                                    v2_18 = v4_9;
                                                                                    v7_18 = v0_67;
                                                                                    v3_15 = v1_4;
                                                                                    v24_11 = v8_31;
                                                                                    v1_1 = v12_22;
                                                                                    v0_27 = v15_12;
                                                                                    v12_11 = v5_14;
                                                                                    v15_6 = v10_10;
                                                                                    v5_0 = v14_13;
                                                                                    v10_6 = v25_9;
                                                                                    v14_7 = v6_12;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        v15_0++;
                                                        v8_1 = v3_9;
                                                        v3_2 = v8_0;
                                                        v45_1 = v2_51;
                                                        v7_1 = v9_8;
                                                    }
                                                }
                                            }
                                            v14_10 = v5_0;
                                            v5_11 = v8_25;
                                            v8_26 = v14_0;
                                            v7_18 = v47_2;
                                            v12_16 = v2_51;
                                            v9_21 = v4_0;
                                            v4_6 = v45_7;
                                            v2_22 = v1_1;
                                            v1_10 = v10_1;
                                            v10_6 = v15_0;
                                            v15_9 = v0_1;
                                            v0_36 = 0;
                                        }
                                    } else {
                                        v3_9 = v12_7;
                                        v12_2 = v24_7;
                                        v11_0 = v35_1;
                                    }
                                case 51:
                                    v24_7 = v12_2;
                                    v9_8 = v34_0;
                                    v12_7 = v8_1;
                                    v8_0 = v35_3;
                                    v35_1 = v11_0;
                                    if (v7_42.equals("3")) {
                                        v11_6 = "2";
                                    }
                                    break;
                                case 52:
                                    v3_9 = v8_1;
                                    v24_7 = v12_2;
                                    v8_0 = v35_3;
                                    v35_1 = v11_0;
                                    v11_5 = v9_29;
                                    v9_8 = v34_0;
                                    if (v7_42.equals("4")) {
                                        v34_0 = v9_8;
                                        v21 = 2;
                                    }
                                    break;
                                case 53:
                                    com.yunke.helper.script.Script v46_1 = v8_1;
                                    v8_0 = v35_3;
                                    if (v7_42.equals("5")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                        v10_1.a = v6_0;
                                        v10_1.b = v0_1;
                                        v10_1.c = v4_0;
                                        v10_1.d = v5_0;
                                        v10_1.e = v2_51;
                                        v10_1.f = v9_29;
                                        v10_1.g = v1_1;
                                        v10_1.h = v15_0;
                                        v10_1.i = v14_0;
                                        v10_1.j = v13_0;
                                        v10_1.k = v12_2;
                                        v10_1.l = v11_0;
                                        v3_8 = v46_1;
                                        v10_1.m = v3_8;
                                        v10_1.r = 13;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v10_1) != v8_0) {
                                            v7_5 = v1_1;
                                            v11_2 = v5_0;
                                            v12_3 = v10_1;
                                            v5_1 = v12_2;
                                            v1_2 = v0_1;
                                            v10_0 = v2_51;
                                            v0_2 = v6_0;
                                            v6_1 = v13_0;
                                            v2_3 = v14_0;
                                            v13_2 = v4_0;
                                            v4_2 = v11_0;
                                            v12_3.a = v0_2;
                                            v12_3.b = v1_2;
                                            v12_3.c = v13_2;
                                            v12_3.d = v11_2;
                                            v12_3.e = v10_0;
                                            v12_3.f = v9_29;
                                            v12_3.g = v7_5;
                                            v12_3.h = v15_0;
                                            v12_3.i = v2_3;
                                            v12_3.j = v6_1;
                                            v12_3.k = v5_1;
                                            v12_3.l = v4_2;
                                            v12_3.m = v3_8;
                                            long v24_1 = v0_2;
                                            v12_3.r = 14;
                                            com.yunke.helper.utils.WindowConsoleLogUtils v0_4 = v10_0;
                                            String v25_0 = v11_2;
                                            int v26_0 = v13_2;
                                            int v27_0 = v9_29;
                                            com.yunke.helper.script.util.WechatChattingManager v9_6 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v12_3, 2, 0);
                                            if (v9_6 != v8_0) {
                                                v13_4 = v0_4;
                                                v11_4 = v7_5;
                                                v0_5 = v9_6;
                                                v10_3 = v15_0;
                                                v14_3 = v25_0;
                                                v15_1 = v26_0;
                                                v9_7 = v27_0;
                                                v7_6 = v2_3;
                                                v2_4 = v1_2;
                                                v1_5 = v24_1;
                                                if (!((Boolean) v0_5).booleanValue()) {
                                                    v9_8 = v34_0;
                                                    v2_5 = v5_1;
                                                    v1_1 = v11_4;
                                                    v5_0 = v14_3;
                                                    v0_1 = v2_4;
                                                    v11_0 = v4_2;
                                                    v14_0 = v7_6;
                                                    v4_0 = v15_1;
                                                    v7_7 = v6_1;
                                                    v6_0 = v1_5;
                                                    v15_0 = (v10_3 + 1);
                                                    v8_1 = v3_8;
                                                    v3_2 = v8_0;
                                                    v10_1 = v12_3;
                                                    v45_1 = v13_4;
                                                    v12_2 = v2_5;
                                                    v13_0 = v7_7;
                                                } else {
                                                    v12_3.a = v1_5;
                                                    v12_3.b = v2_4;
                                                    v12_3.c = v15_1;
                                                    v12_3.d = v14_3;
                                                    v12_3.e = v13_4;
                                                    v12_3.f = v9_7;
                                                    v12_3.g = v11_4;
                                                    v12_3.h = v10_3;
                                                    v12_3.i = v7_6;
                                                    v12_3.j = v6_1;
                                                    v12_3.k = v5_1;
                                                    v12_3.l = v4_2;
                                                    v12_3.m = v3_8;
                                                    v12_3.r = 15;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v12_3) != v8_0) {
                                                        v0_11 = v1_5;
                                                        v1_6 = v2_4;
                                                        long v2_11;
                                                        long v2_7 = v9_7.getContent();
                                                        com.yunke.helper.script.util.WechatChattingManager v45_2 = v9_7;
                                                        v9_8 = v34_0;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, v9_8);
                                                        com.yunke.helper.script.Script v46_2 = v5_1;
                                                        int v27_1 = com.yunke.helper.script.aggregateChat.AggregateChatScript.a.e(v0_11.P(v2_7));
                                                        if (!android.text.TextUtils.isEmpty(v45_2.getDesc())) {
                                                            v2_11 = v45_2.getDesc();
                                                        } else {
                                                            v2_11 = v27_1;
                                                        }
                                                        if (android.text.TextUtils.isEmpty(v2_11)) {
                                                            v5_2 = v46_2;
                                                            if ((v7_6 != null) || (v5_2 == null)) {
                                                                v2_5 = v5_2;
                                                                v5_0 = v14_3;
                                                                v14_0 = v7_6;
                                                                v7_7 = v6_1;
                                                            } else {
                                                                v2_5 = v5_2;
                                                                v7_7 = v6_1;
                                                                v5_0 = v14_3;
                                                                v14_0 = v16_0;
                                                            }
                                                            v6_0 = v0_11;
                                                            v0_1 = v1_6;
                                                            v1_1 = v11_4;
                                                            v11_0 = v4_2;
                                                            v4_0 = v15_1;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "name");
                                                            v12_3.a = v0_11;
                                                            v12_3.b = v1_6;
                                                            v12_3.c = v15_1;
                                                            v12_3.d = v14_3;
                                                            v12_3.e = v13_4;
                                                            v12_3.f = 0;
                                                            v12_3.g = v11_4;
                                                            v12_3.h = v10_3;
                                                            v12_3.i = v7_6;
                                                            v12_3.j = v6_1;
                                                            v12_3.k = v4_2;
                                                            v12_3.l = v3_8;
                                                            v12_3.r = 16;
                                                            long v30_0 = v12_3;
                                                            long v2_13 = com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v2_11, 0, v27_1, 0, 0, v30_0, 26, 0);
                                                            if (v2_13 != v8_0) {
                                                                v12_5 = v13_4;
                                                                v13_6 = v14_3;
                                                                v14_4 = v15_1;
                                                                v15_2 = v0_11;
                                                                v0_12 = v2_13;
                                                                v2_14 = v1_6;
                                                                v1_4 = v30_0;
                                                                v5_2 = ((Boolean) v0_12).booleanValue();
                                                                v1_4.a = v15_2;
                                                                v1_4.b = v2_14;
                                                                v1_4.c = v14_4;
                                                                v1_4.d = v13_6;
                                                                v1_4.e = v12_5;
                                                                v1_4.g = v11_4;
                                                                v1_4.h = v10_3;
                                                                v1_4.i = v7_6;
                                                                v1_4.j = v6_1;
                                                                v1_4.o = v5_2;
                                                                v1_4.k = v4_2;
                                                                v1_4.l = v3_8;
                                                                v1_4.r = 17;
                                                                v45_3 = v3_8;
                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_4) != v8_0) {
                                                                    v0_11 = v15_2;
                                                                    v15_3 = v2_14;
                                                                    v3_8 = v45_3;
                                                                    v1_6 = v15_3;
                                                                    v15_1 = v14_4;
                                                                    v14_3 = v13_6;
                                                                    v13_4 = v12_5;
                                                                    v12_3 = v1_4;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        v3_9 = v46_1;
                                    }
                                    break;
                                case 54:
                                    if (v7_42.equals("6")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送语音内容...");
                                        v10_1.a = v6_0;
                                        v10_1.b = v0_1;
                                        v10_1.c = v4_0;
                                        v10_1.d = v5_0;
                                        v10_1.e = v2_51;
                                        v10_1.f = v9_29;
                                        v10_1.g = v1_1;
                                        v10_1.h = v15_0;
                                        v10_1.i = v14_0;
                                        v10_1.j = v13_0;
                                        v10_1.k = v12_2;
                                        v10_1.l = v11_0;
                                        v10_1.m = v8_1;
                                        v10_1.r = 18;
                                        v8_0 = v35_3;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v10_1) != v8_0) {
                                            v7_0 = v2_51;
                                            v3_7 = v11_0;
                                            v2_1 = v14_0;
                                            v11_34 = v1_1;
                                            v14_38 = v5_0;
                                            v5_21 = v12_2;
                                            v1_3 = v0_1;
                                            v0_149 = v6_0;
                                            v12_51 = v9_29;
                                            v6_22 = v13_0;
                                            v13_1 = v15_0;
                                            v15_38 = v4_0;
                                            v4_1 = v8_1;
                                            com.yunke.helper.script.util.WechatChattingManager v45_32 = com.yunke.helper.script.Script.a;
                                            com.yunke.helper.script.util.WechatChattingManager v9_34 = v45_32.n();
                                            com.yunke.helper.script.Script v46_14 = v12_51;
                                            int v12_52 = v46_14.getContent();
                                            long v35_4 = v8_0;
                                            long v8_47 = new StringBuilder();
                                            long v24_40 = v4_1;
                                            v8_47.append("发送语音内容");
                                            v8_47.append(v12_52);
                                            com.yunke.util.j.c(v9_34, v8_47.toString());
                                            int v4_22 = com.yunke.helper.script.wechat.WechatSendMoneyScript.a;
                                            long v8_48 = v46_14.getContent();
                                            if (v8_48 == 0) {
                                                v8_48 = v33_0;
                                            }
                                            long v8_50 = com.yunke.helper.script.wechat.WechatSendMoneyScript.h(v4_22, v0_149.P(v8_48), 0, 2, 0);
                                            if (v8_50 == 0) {
                                                v8_0 = v35_4;
                                                v4_13 = v24_40;
                                                v3_0 = v3_7;
                                                v0_133 = v0_149;
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音内容获取失败");
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "语音内容获取失败");
                                                v6_0 = v0_133;
                                                v0_1 = v1_3;
                                                v1_1 = v11_34;
                                                v11_0 = v3_0;
                                                v12_2 = v5_21;
                                                v5_0 = v14_38;
                                                v14_0 = v2_1;
                                                v4_0 = v15_38;
                                                v15_0 = (v13_1 + 1);
                                                v13_0 = v6_22;
                                                v45_1 = v7_0;
                                                v3_2 = v8_0;
                                                v9_4 = v33_0;
                                                v7_1 = v34_0;
                                                v8_1 = v4_13;
                                            } else {
                                                com.yunke.helper.script.Script v46_15 = v8_50;
                                                long v8_51 = com.yunke.common.utils.m.s(v46_15);
                                                int v12_54 = v45_32.n();
                                                Object v47_4 = v4_22;
                                                int v4_25 = new StringBuilder();
                                                String v25_11 = v3_7;
                                                v4_25.append("---当前语音时长--");
                                                v4_25.append(v8_51);
                                                com.yunke.util.j.c(v12_54, v4_25.toString());
                                                if (v8_51 <= 0) {
                                                    int v3_64 = v24_40;
                                                    int v4_26 = v25_11;
                                                    v8_0 = v35_4;
                                                    long v24_42 = v0_149;
                                                    com.yunke.util.j.c(v45_32.n(), "语音时长太短");
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音时长太短");
                                                    v24_32 = kotlin.Unit.INSTANCE;
                                                    v0_133 = v24_42;
                                                    v4_13 = v3_64;
                                                    v3_0 = v4_26;
                                                    if (v24_32 != 0) {
                                                    }
                                                } else {
                                                    v10_1.a = v0_149;
                                                    v10_1.b = v1_3;
                                                    v10_1.c = v15_38;
                                                    v10_1.d = v14_38;
                                                    v10_1.e = v7_0;
                                                    v10_1.f = 0;
                                                    v10_1.g = v11_34;
                                                    v10_1.h = v13_1;
                                                    v10_1.i = v2_1;
                                                    v10_1.j = v6_22;
                                                    v10_1.k = v5_21;
                                                    int v4_27 = v25_11;
                                                    v10_1.l = v4_27;
                                                    int v3_65 = v24_40;
                                                    v10_1.m = v3_65;
                                                    v10_1.r = 19;
                                                    long v24_43 = v0_149;
                                                    com.yunke.helper.utils.WindowConsoleLogUtils v0_159 = v47_4.q(v46_15, v8_51, v10_1);
                                                    v8_0 = v35_4;
                                                    if (v0_159 != v8_0) {
                                                        v24_32 = v0_159;
                                                        v0_133 = v24_43;
                                                        v12_34 = v2_1;
                                                        v2_42 = v4_27;
                                                        v4_13 = v3_65;
                                                        v3_0 = v2_42;
                                                        v2_1 = v12_34;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                    }
                                    break;
                            }
                            v3_9 = v8_1;
                            v9_8 = v34_0;
                            v8_0 = v35_3;
                        }
                    }
                } else {
                    return "没有内容";
                }
            case 1:
                long v24_35 = v0_32;
                com.yunke.helper.utils.WindowConsoleLogUtils v0_138 = v1_4.l;
                int v4_16 = v1_4.k;
                com.yunke.helper.script.util.WechatChattingManager v5_22 = v1_4.j;
                long v6_26 = v1_4.i;
                long v8_44 = v1_4.h;
                v10_12 = v1_4.g;
                v11_18 = ((java.util.List) v1_4.e);
                int v12_44 = ((String) v1_4.d);
                int v13_34 = ((String) v1_4.c);
                v14_14 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                int v15_37 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v24_35);
                v8_0 = v3_2;
                v3_40 = v15_37;
                v15_0 = v8_44;
                v13_0 = v5_22;
                v5_15 = v13_34;
                v2_34 = v6_26;
                v33_0 = "";
                v21 = 2;
                v6_13 = v0_138;
                v9_28 = "current.content";
                v0_72 = v24_35;
                v7_37 = v1_4;
                v1_24 = v4_16;
                v4_10 = v12_44;
                break;
            case 2:
                long v24_34 = v0_32;
                v16_0 = 1;
                v4_6 = v1_4.l;
                v5_11 = v1_4.k;
                long v6_25 = v1_4.j;
                v8_26 = v1_4.i;
                long v10_23 = v1_4.h;
                com.yunke.helper.script.util.WechatChattingManager v11_32 = v1_4.g;
                v12_17 = ((String) v1_4.f);
                int v13_32 = ((java.util.List) v1_4.e);
                v14_10 = ((String) v1_4.d);
                int v15_35 = ((String) v1_4.c);
                com.yunke.helper.script.util.WechatChattingManager v45_30 = v1_4.m;
                com.yunke.helper.script.Script v46_12 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                com.yunke.helper.utils.WindowConsoleLogUtils v0_137 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v24_34);
                v34_1 = "current.content";
                v33_0 = "";
                v2_23 = v11_32;
                v9_21 = v15_35;
                v7_18 = v45_30;
                v11_9 = v3_2;
                v15_0 = v10_23;
                v3_31 = v13_32;
                v10_1 = v1_4;
                v13_0 = v6_25;
                v1_11 = v46_12;
                v6_0 = v0_137;
                v0_37 = v24_34;
                break;
            case 3:
                v16_0 = 1;
                int v4_15 = v1_4.l;
                v5_11 = v1_4.k;
                long v6_24 = v1_4.j;
                long v8_43 = v1_4.i;
                long v10_22 = v1_4.h;
                com.yunke.helper.script.util.WechatChattingManager v11_31 = v1_4.g;
                int v12_41 = ((java.util.List) v1_4.e);
                int v13_30 = ((String) v1_4.d);
                long v14_35 = ((String) v1_4.c);
                int v15_33 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                com.yunke.helper.script.util.WechatChattingManager v45_28 = v1_4.m;
                v0_53 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v34_1 = "current.content";
                v33_0 = "";
                v2_26 = v14_35;
                v7_18 = v45_28;
                v14_11 = v11_31;
                v11_9 = v3_2;
                v3_33 = v15_33;
                v15_10 = v12_41;
                v12_18 = v10_22;
                v10_8 = v8_43;
                v8_29 = v4_15;
                v4_7 = v1_4;
                v1_18 = v13_30;
                v13_0 = v6_24;
                break;
            case 4:
                long v24_31 = v0_32;
                v16_0 = 1;
                int v4_14 = v1_4.l;
                v5_14 = v1_4.k;
                v6_10 = v1_4.j;
                long v8_42 = v1_4.i;
                long v10_21 = v1_4.h;
                com.yunke.helper.script.util.WechatChattingManager v11_29 = v1_4.g;
                int v12_39 = ((java.util.List) v1_4.e);
                v13_11 = ((String) v1_4.d);
                long v14_33 = ((String) v1_4.c);
                int v15_31 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                com.yunke.helper.script.util.WechatChattingManager v45_27 = v1_4.m;
                com.yunke.helper.utils.WindowConsoleLogUtils v0_126 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v24_31);
                v34_1 = "current.content";
                v33_0 = "";
                v2_29 = v14_33;
                v7_18 = v45_27;
                v14_11 = v11_29;
                v11_9 = v3_2;
                v3_35 = v15_31;
                v15_10 = v12_39;
                v12_18 = v10_21;
                v10_8 = v8_42;
                v8_29 = v4_14;
                v4_7 = v1_4;
                v1_21 = v0_126;
                v0_54 = v24_31;
                break;
            case 5:
                v16_0 = 1;
                v4_9 = v1_4.l;
                v5_14 = v1_4.k;
                v6_10 = v1_4.j;
                v8_30 = v1_4.i;
                v10_9 = v1_4.h;
                com.yunke.helper.script.util.WechatChattingManager v11_27 = v1_4.g;
                v12_21 = ((java.util.List) v1_4.e);
                v13_11 = ((String) v1_4.d);
                long v14_31 = ((String) v1_4.c);
                v15_12 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                com.yunke.helper.script.util.WechatChattingManager v45_26 = v1_4.m;
                com.yunke.helper.utils.WindowConsoleLogUtils v0_123 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v34_1 = "current.content";
                v33_0 = "";
                v2_31 = v14_31;
                v9_23 = v0_123;
                v14_11 = v11_27;
                v0_60 = v45_26;
                v11_9 = v3_2;
                break;
            case 6:
                long v24_29 = v0_32;
                v16_0 = 1;
                v4_9 = v1_4.l;
                v5_14 = v1_4.k;
                long v6_23 = v1_4.j;
                long v8_40 = v1_4.i;
                long v10_18 = v1_4.h;
                com.yunke.helper.script.util.WechatChattingManager v11_26 = v1_4.g;
                int v12_36 = ((java.util.List) v1_4.e);
                int v13_26 = ((String) v1_4.d);
                long v14_29 = ((String) v1_4.c);
                v15_12 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                com.yunke.helper.script.util.WechatChattingManager v45_25 = v1_4.m;
                com.yunke.helper.utils.WindowConsoleLogUtils v0_120 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v24_29);
                v11_9 = v3_2;
                v3_37 = v10_18;
                v10_10 = v8_40;
                v8_31 = v6_23;
                v6_11 = v14_29;
                v14_13 = v13_26;
                v13_7 = v12_36;
                v12_22 = v11_26;
                v2_32 = v1_4;
                v34_1 = "current.content";
                v33_0 = "";
                v1_23 = v45_25;
                v9_23 = v0_120;
                v0_63 = v24_29;
                break;
            case 7:
                v16_0 = 1;
                v4_9 = v1_4.m;
                v5_14 = v1_4.l;
                v6_12 = v1_4.k;
                v8_31 = v1_4.j;
                v10_10 = v1_4.i;
                com.yunke.helper.script.util.WechatChattingManager v11_25 = v1_4.h;
                v12_22 = v1_4.g;
                v13_7 = ((java.util.List) v1_4.e);
                v14_13 = ((String) v1_4.d);
                int v15_25 = ((String) v1_4.c);
                com.yunke.helper.script.util.WechatChattingManager v45_24 = v1_4.n;
                com.yunke.helper.script.Script v46_11 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                com.yunke.helper.utils.WindowConsoleLogUtils v0_117 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v34_1 = "current.content";
                v33_0 = "";
                v25_9 = v11_25;
                v2_33 = v15_25;
                v15_12 = v46_11;
                v9_23 = v0_117;
                v11_9 = v3_2;
                v0_67 = v45_24;
                break;
            case 8:
                v16_0 = 1;
                int v4_12 = v1_4.m;
                com.yunke.helper.script.util.WechatChattingManager v5_20 = v1_4.l;
                long v6_21 = v1_4.k;
                long v8_39 = v1_4.j;
                long v10_17 = v1_4.i;
                com.yunke.helper.script.util.WechatChattingManager v11_24 = v1_4.h;
                int v12_33 = v1_4.g;
                int v13_23 = ((java.util.List) v1_4.e);
                long v14_25 = ((String) v1_4.d);
                int v15_23 = ((String) v1_4.c);
                com.yunke.helper.script.util.WechatChattingManager v45_23 = v1_4.n;
                com.yunke.helper.script.Script v46_10 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                v0_18 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v10_4 = v5_20;
                v5_0 = v14_25;
                v14_0 = v10_17;
                v2_17 = v45_23;
                v34_1 = "current.content";
                v33_0 = "";
                v7_15 = v15_23;
                v9_16 = v4_12;
                v15_0 = v11_24;
                v4_3 = v13_23;
                v11_9 = v3_2;
                v13_0 = v8_39;
                v3_11 = v12_33;
                v12_9 = v6_21;
                v6_2 = v1_4;
                v1_8 = v46_10;
                break;
            case 9:
                long v24_26 = v0_32;
                v16_0 = 1;
                v4_5 = v1_4.m;
                v5_10 = v1_4.l;
                long v6_20 = v1_4.k;
                long v8_38 = v1_4.j;
                long v10_16 = v1_4.i;
                com.yunke.helper.script.util.WechatChattingManager v11_23 = v1_4.h;
                int v12_32 = v1_4.g;
                int v13_21 = ((java.util.List) v1_4.e);
                v14_6 = ((String) v1_4.d);
                v15_5 = ((String) v1_4.c);
                com.yunke.helper.script.util.WechatChattingManager v45_22 = v1_4.n;
                com.yunke.helper.script.Script v46_9 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                com.yunke.helper.utils.WindowConsoleLogUtils v0_108 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v24_26);
                v2_17 = v45_22;
                v34_1 = "current.content";
                v33_0 = "";
                v7_17 = v13_21;
                v9_17 = v46_9;
                v13_0 = v8_38;
                v8_17 = v10_16;
                v10_6 = v11_23;
                v11_9 = v3_2;
                v3_14 = v12_32;
                v12_9 = v6_20;
                v6_2 = v1_4;
                v1_9 = v0_108;
                v0_21 = v24_26;
                break;
            case 10:
                v16_0 = 1;
                v4_5 = v1_4.l;
                v5_10 = v1_4.k;
                long v6_17 = v1_4.j;
                long v8_37 = v1_4.i;
                v10_6 = v1_4.h;
                com.yunke.helper.script.util.WechatChattingManager v11_22 = v1_4.g;
                v12_13 = ((java.util.List) v1_4.e);
                int v13_19 = ((String) v1_4.d);
                long v14_22 = ((String) v1_4.c);
                int v15_20 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                com.yunke.helper.script.util.WechatChattingManager v45_21 = v1_4.m;
                com.yunke.helper.utils.WindowConsoleLogUtils v0_103 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v11_9 = v3_2;
                v3_14 = v11_22;
                v34_1 = "current.content";
                v2_19 = v8_37;
                v33_0 = "";
                v7_19 = v15_20;
                int v18 = 5;
                v15_5 = v14_22;
                v14_6 = v13_19;
                v13_0 = v6_17;
                v6_2 = v1_4;
                v1_9 = v0_103;
                v0_30 = v45_21;
                break;
            case 11:
                long v24_24 = v0_32;
                v16_0 = 1;
                v4_5 = v1_4.l;
                v5_10 = v1_4.k;
                long v6_16 = v1_4.j;
                long v8_36 = v1_4.i;
                long v10_15 = v1_4.h;
                com.yunke.helper.script.util.WechatChattingManager v11_21 = v1_4.g;
                int v12_30 = ((java.util.List) v1_4.e);
                int v13_17 = ((String) v1_4.d);
                long v14_20 = ((String) v1_4.c);
                v15_7 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                com.yunke.helper.script.util.WechatChattingManager v45_20 = v1_4.m;
                com.yunke.helper.utils.WindowConsoleLogUtils v0_100 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v24_24);
                v8_20 = v6_16;
                v6_5 = v10_15;
                v10_7 = v8_36;
                v2_20 = v45_20;
                v34_1 = "current.content";
                v33_0 = "";
                v7_20 = v14_20;
                v14_6 = v13_17;
                v13_7 = v12_30;
                v12_14 = v11_21;
                v11_9 = v3_2;
                v3_15 = v1_4;
                v1_9 = v0_100;
                v0_31 = v24_24;
                break;
            case 12:
                v16_0 = 1;
                v4_5 = v1_4.m;
                v5_10 = v1_4.l;
                v6_6 = v1_4.k;
                long v8_35 = v1_4.j;
                v10_7 = v1_4.i;
                com.yunke.helper.script.util.WechatChattingManager v11_20 = v1_4.h;
                v12_14 = v1_4.g;
                v13_7 = ((java.util.List) v1_4.e);
                v14_6 = ((String) v1_4.d);
                int v15_17 = ((String) v1_4.c);
                com.yunke.helper.script.util.WechatChattingManager v45_19 = v1_4.n;
                com.yunke.helper.script.Script v46_8 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                com.yunke.helper.utils.WindowConsoleLogUtils v0_97 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v34_1 = "current.content";
                v24_11 = v8_35;
                v33_0 = "";
                v2_21 = v11_20;
                v7_20 = v15_17;
                v18 = 5;
                v15_7 = v46_8;
                v11_9 = v3_2;
                v3_15 = v1_4;
                v1_9 = v0_97;
                v0_35 = v45_19;
                break;
            case 13:
                v16_0 = 1;
                v4_2 = v1_4.l;
                v5_1 = v1_4.k;
                v6_1 = v1_4.j;
                long v8_34 = v1_4.i;
                long v10_13 = v1_4.h;
                com.yunke.helper.script.util.WechatChattingManager v11_19 = v1_4.g;
                int v12_28 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_4.f);
                int v13_14 = ((java.util.List) v1_4.e);
                long v14_17 = ((String) v1_4.d);
                int v15_15 = ((String) v1_4.c);
                com.yunke.helper.script.util.WechatChattingManager v45_18 = v1_4.m;
                com.yunke.helper.script.Script v46_7 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v15_0 = v10_13;
                v10_0 = v13_14;
                v13_2 = v15_15;
                v34_0 = "current.content";
                v2_3 = v8_34;
                v33_0 = "";
                v7_5 = v11_19;
                v9_29 = v12_28;
                v11_2 = v14_17;
                v12_3 = v1_4;
                v8_0 = v3_2;
                v3_8 = v45_18;
                v1_2 = v46_7;
                break;
            case 14:
                long v24_21 = v0_32;
                v16_0 = 1;
                v4_2 = v1_4.l;
                v5_1 = v1_4.k;
                v6_1 = v1_4.j;
                long v8_33 = v1_4.i;
                v10_3 = v1_4.h;
                v11_4 = v1_4.g;
                int v12_26 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_4.f);
                v13_4 = ((java.util.List) v1_4.e);
                v14_3 = ((String) v1_4.d);
                v15_1 = ((String) v1_4.c);
                com.yunke.helper.script.util.WechatChattingManager v45_17 = v1_4.m;
                com.yunke.helper.script.Script v46_6 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                com.yunke.helper.utils.WindowConsoleLogUtils v0_88 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v24_21);
                v2_4 = v46_6;
                v34_0 = "current.content";
                v7_6 = v8_33;
                v33_0 = "";
                v9_7 = v12_26;
                v12_3 = v1_4;
                v8_0 = v3_2;
                v3_8 = v45_17;
                v1_5 = v0_88;
                v0_5 = v24_21;
                break;
            case 15:
                v16_0 = 1;
                v4_2 = v1_4.l;
                v5_1 = v1_4.k;
                v6_1 = v1_4.j;
                long v8_28 = v1_4.i;
                v10_3 = v1_4.h;
                v11_4 = v1_4.g;
                int v12_20 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_4.f);
                v13_4 = ((java.util.List) v1_4.e);
                v14_3 = ((String) v1_4.d);
                v15_1 = ((String) v1_4.c);
                com.yunke.helper.script.util.WechatChattingManager v45_11 = v1_4.m;
                com.yunke.helper.script.Script v46_5 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                v0_11 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v34_0 = "current.content";
                v7_6 = v8_28;
                v33_0 = "";
                v9_7 = v12_20;
                v12_3 = v1_4;
                v8_0 = v3_2;
                v3_8 = v45_11;
                v1_6 = v46_5;
                break;
            case 16:
                long v24_8 = v0_32;
                v16_0 = 1;
                com.yunke.helper.utils.WindowConsoleLogUtils v0_17 = v1_4.l;
                v4_2 = v1_4.k;
                com.yunke.helper.script.util.WechatChattingManager v5_8 = v1_4.j;
                long v6_3 = v1_4.i;
                long v8_15 = v1_4.h;
                long v10_5 = v1_4.g;
                com.yunke.helper.script.util.WechatChattingManager v11_11 = ((java.util.List) v1_4.e);
                int v12_12 = ((String) v1_4.d);
                int v13_9 = ((String) v1_4.c);
                long v14_9 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                v15_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v24_8);
                v33_0 = "";
                v2_14 = v14_9;
                v9_8 = "current.content";
                v14_4 = v13_9;
                v7_6 = v6_3;
                v13_6 = v12_12;
                v6_1 = v5_8;
                v12_5 = v11_11;
                v11_4 = v10_5;
                v10_3 = v8_15;
                v8_0 = v3_2;
                v3_8 = v0_17;
                v0_12 = v24_8;
                break;
            case 17:
                v16_0 = 1;
                v4_2 = v1_4.k;
                v5_2 = v1_4.o;
                v6_1 = v1_4.j;
                long v8_2 = v1_4.i;
                v10_3 = v1_4.h;
                v11_4 = v1_4.g;
                v12_5 = ((java.util.List) v1_4.e);
                v13_6 = ((String) v1_4.d);
                v14_4 = ((String) v1_4.c);
                v15_3 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                v45_3 = v1_4.l;
                v0_11 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v33_0 = "";
                v9_8 = "current.content";
                v7_6 = v8_2;
                v8_0 = v3_2;
                break;
            case 18:
                v16_0 = 1;
                int v4_19 = v1_4.l;
                v5_21 = v1_4.k;
                v6_22 = v1_4.j;
                long v8_45 = v1_4.i;
                long v10_24 = v1_4.h;
                v11_34 = v1_4.g;
                v12_51 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_4.f);
                int v13_38 = ((java.util.List) v1_4.e);
                v14_38 = ((String) v1_4.d);
                v15_38 = ((String) v1_4.c);
                com.yunke.helper.script.util.WechatChattingManager v45_33 = v1_4.m;
                com.yunke.helper.script.Script v46_16 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                v0_149 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v34_0 = "current.content";
                v2_1 = v8_45;
                v33_0 = "";
                v7_0 = v13_38;
                v8_0 = v3_2;
                v3_7 = v4_19;
                v13_1 = v10_24;
                v4_1 = v45_33;
                v10_1 = v1_4;
                v1_3 = v46_16;
                break;
            case 19:
                v4_13 = v1_4.m;
                v16_0 = 1;
                long v14_26 = v1_4.l;
                v5_21 = v1_4.k;
                v6_22 = v1_4.j;
                v12_34 = v1_4.i;
                v13_1 = v1_4.h;
                long v8_41 = v1_4.g;
                int v15_28 = ((java.util.List) v1_4.e);
                long v10_20 = ((String) v1_4.d);
                com.yunke.helper.script.util.WechatChattingManager v11_30 = ((String) v1_4.c);
                v24_32 = v0_32;
                com.yunke.helper.script.util.WechatChattingManager v45_29 = ((com.yunke.common.net.entity.TaskEntity) v1_4.b);
                v0_133 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v24_32);
                v34_0 = "current.content";
                v33_0 = "";
                v2_42 = v14_26;
                v7_0 = v15_28;
                v14_38 = v10_20;
                v15_38 = v11_30;
                v10_1 = v1_4;
                v11_34 = v8_41;
                v1_3 = v45_29;
                v8_0 = v3_2;
                break;
            case 20:
                v4_11 = v1_4.g;
                v5_19 = ((java.util.List) v1_4.c);
                v6_19 = ((String) v1_4.b);
                v7_39 = ((com.yunke.common.net.entity.TaskEntity) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v8_0 = v3_2;
                v33_1 = "";
                break;
            case 21:
                v4_11 = v1_4.g;
                com.yunke.helper.script.util.WechatChattingManager v5_17 = ((String) v1_4.b);
                long v6_15 = ((com.yunke.common.net.entity.TaskEntity) v1_4.a);
                kotlin.ResultKt.throwOnFailure(v0_32);
                v8_0 = v3_2;
                v10_14 = v5_17;
                v16_1 = v6_15;
                v33_1 = "";
                break;
            case 22:
                kotlin.ResultKt.throwOnFailure(v0_32);
                v33_1 = "";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v33_1;
    }

    public static final synthetic Object x(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.P0(p1);
    }

    static synthetic Object x0(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p6, com.yunke.common.net.entity.TaskEntity p7, int p8, String p9, String p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        return p6.w0(p7, p8, p9, p10, p11);
    }

    public static final synthetic Object y(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, String p1, com.yunke.common.net.entity.TaskEntity p2, int p3, com.yunke.rpa.uni.UiObject p4, kotlin.coroutines.Continuation p5)
    {
        return p0.Q0(p1, p2, p3, p4, p5);
    }

    private final Object y0(com.yunke.common.net.entity.TaskEntity p19, int p20, String p21, kotlin.coroutines.Continuation p22)
    {
        int v2_1;
        if (!(p22 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m)) {
            v2_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m) p22);
            String v3_18 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m) p22).j;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m) p22).j = (v3_18 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m v6_0 = v2_1;
        String v3_10;
        Object v1_5;
        String v3_13;
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m v8_5;
        String v3_14;
        int v2_5;
        String v7_1;
        void v13_1;
        int v5_0;
        String v7_2;
        int v5_1;
        int v5_3;
        int v14_0;
        int v14_1;
        int v5_5;
        String v7_0;
        int v4_3;
        String v3_6;
        String v3_7;
        long v15_0;
        int v4_6;
        String v3_8;
        Object v1_2 = v6_0.h;
        int v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.j) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                Object v1_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                v1_1.element = "";
                String v3_3 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发消息").w0(1);
                v6_0.a = this;
                v5_0 = p19;
                v6_0.b = p19;
                v7_0 = p21;
                v6_0.c = p21;
                v6_0.d = v1_1;
                v6_0.g = p20;
                v6_0.j = 1;
                String v3_5 = v3_3.l0(1000, v6_0);
                if (v3_5 != v2_2) {
                    v14_0 = this;
                    v4_3 = v1_1;
                    v1_2 = v3_5;
                    v3_6 = p20;
                    Object v1_3 = ((com.yunke.rpa.uni.UiObject) v1_2);
                    if (v1_3 == null) {
                        v5_1 = v3_6;
                        v3_7 = v7_0;
                        v7_1 = v5_0;
                        v1_5 = 0;
                        if (v1_5 != null) {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备开始发消息");
                            Object v1_13 = ((String) v4_3.element);
                            v6_0.a = v14_0;
                            v6_0.b = v7_1;
                            v6_0.c = v3_7;
                            v6_0.d = 0;
                            v6_0.j = 5;
                            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m v8_7 = v6_0;
                            v4_6 = v7_1;
                            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m v6_1 = v3_7;
                            String v3_12 = v14_0;
                            v1_2 = v3_12.w0(v4_6, v5_1, v6_1, v1_13, v8_7);
                            v6_0 = v8_7;
                            if (v1_2 != v2_2) {
                                v5_5 = v3_12;
                                v3_13 = v6_1;
                                if (!android.text.TextUtils.isEmpty(((String) v1_2))) {
                                } else {
                                    v6_0.a = v5_5;
                                    v6_0.b = v4_6;
                                    v6_0.c = v3_13;
                                    v6_0.j = 6;
                                    if (v5_5.F(0, v6_0) != v2_2) {
                                        Object v1_18 = v3_13;
                                        v3_14 = v5_5;
                                        v6_0.a = v3_14;
                                        v6_0.b = v4_6;
                                        v6_0.c = 0;
                                        v6_0.j = 7;
                                        if (v3_14.s0(v1_18, v6_0) != v2_2) {
                                            v2_5 = v4_6;
                                            if (android.text.TextUtils.isEmpty(v2_5.getTaskKey())) {
                                            } else {
                                                Object v1_22 = v2_5.getTaskKey();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_22, "taskModel.taskKey");
                                                v3_14.t0(v1_22);
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return "没找到发消息";
                        }
                    } else {
                        v6_0.a = v14_0;
                        v6_0.b = v5_0;
                        v6_0.c = v7_0;
                        v6_0.d = v4_3;
                        v6_0.e = v1_3;
                        v6_0.f = v4_3;
                        v6_0.g = v3_6;
                        v6_0.j = 2;
                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m v8_2 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a.W(v6_0);
                        if (v8_2 != v2_2) {
                            v13_1 = v3_6;
                            v15_0 = v7_0;
                            v7_2 = v14_0;
                            v3_8 = v1_3;
                            v14_1 = v4_3;
                            v1_2 = v8_2;
                            v4_3.element = v1_2;
                            v6_0.a = v7_2;
                            v6_0.b = v5_0;
                            v6_0.c = v15_0;
                            v6_0.d = v14_1;
                            v6_0.e = 0;
                            v6_0.f = 0;
                            v6_0.g = v13_1;
                            v6_0.j = 3;
                            if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6_0, 3, 0) != v2_2) {
                                v7_1 = v5_0;
                                v3_10 = v13_1;
                                v4_3 = v14_1;
                                v5_3 = v15_0;
                                v8_5 = v7_2;
                                v6_0.a = v8_5;
                                v6_0.b = v7_1;
                                v6_0.c = v5_3;
                                v6_0.d = v4_3;
                                v6_0.g = v3_10;
                                v6_0.j = 4;
                                if (com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.a.F(1000, v6_0) != v2_2) {
                                    v1_5 = kotlin.Unit.INSTANCE;
                                    v5_1 = v3_10;
                                    v3_7 = v5_3;
                                    v14_0 = v8_5;
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_6 = v6_0.g;
                v4_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.d);
                int v5_15 = ((String) v6_0.c);
                String v7_11 = ((com.yunke.common.net.entity.TaskEntity) v6_0.b);
                com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m v8_13 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_0 = v5_15;
                v5_0 = v7_11;
                v14_0 = v8_13;
                break;
            case 2:
                String v3_19 = v6_0.g;
                v4_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.f);
                int v5_12 = ((com.yunke.rpa.uni.UiObject) v6_0.e);
                String v7_9 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.d);
                com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$m v8_11 = ((String) v6_0.c);
                void v13_4 = ((com.yunke.common.net.entity.TaskEntity) v6_0.b);
                int v14_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v13_1 = v3_19;
                v3_8 = v5_12;
                v5_0 = v13_4;
                v14_1 = v7_9;
                v7_2 = v14_4;
                v15_0 = v8_11;
                break;
            case 3:
                v3_10 = v6_0.g;
                v4_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.d);
                v5_3 = ((String) v6_0.c);
                v7_1 = ((com.yunke.common.net.entity.TaskEntity) v6_0.b);
                v8_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 4:
                v3_10 = v6_0.g;
                v4_3 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.d);
                v5_3 = ((String) v6_0.c);
                v7_1 = ((com.yunke.common.net.entity.TaskEntity) v6_0.b);
                v8_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 5:
                v3_13 = ((String) v6_0.c);
                v4_6 = ((com.yunke.common.net.entity.TaskEntity) v6_0.b);
                v5_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 6:
                v3_13 = ((String) v6_0.c);
                v4_6 = ((com.yunke.common.net.entity.TaskEntity) v6_0.b);
                v5_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 7:
                v2_5 = ((com.yunke.common.net.entity.TaskEntity) v6_0.b);
                v3_14 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "";
    }

    private final Object z(kotlin.coroutines.Continuation p3)
    {
        Boolean v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            com.yunke.util.j.a(v3_0.n(), "任务被用户主动中断");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    static synthetic Object z0(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg p0, com.yunke.common.net.entity.TaskEntity p1, int p2, String p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.y0(p1, p2, p3, p4);
    }

    public final Object A0(int p27, com.yunke.common.net.entity.TaskEntity p28, kotlin.coroutines.Continuation p29)
    {
        com.yunke.rpa.uni.UiObject v1_1;
        void v2_0;
        if (!(p29 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$n)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$n(this, p29);
        } else {
            v1_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$n) p29);
            void v2_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$n) p29).m;
            if ((v2_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$n) p29).m = (v2_3 - -2147483648);
                v2_0 = this;
            }
        }
        String v4_0;
        com.yunke.rpa.uni.UiObject v11_8;
        String v4_1;
        com.yunke.rpa.uni.UiObject v14_2;
        com.yunke.rpa.uni.UiObject v12_7;
        com.yunke.rpa.uni.UiObject v6_15;
        String v4_3;
        com.yunke.rpa.uni.UiObject v12_9;
        String v4_4;
        com.yunke.rpa.uni.UiObject v14_5;
        Object v0_13;
        com.yunke.rpa.uni.UiObject v6_0;
        int v15_1;
        com.yunke.rpa.uni.UiObject v12_10;
        com.yunke.rpa.uni.UiObject v12_12;
        com.yunke.rpa.uni.UiObject v6_2;
        com.yunke.rpa.uni.UiObject v11_15;
        int v9_1;
        com.yunke.rpa.uni.UiObject v14_10;
        int v10_2;
        boolean v13_18;
        com.yunke.rpa.uni.UiObject v1_2;
        int v9_2;
        int v9_21;
        com.yunke.rpa.uni.UiObject v1_3;
        boolean v13_1;
        Object v0_1;
        String v5_0;
        int v10_4;
        boolean v13_20;
        com.yunke.rpa.uni.UiObject v1_4;
        int v9_4;
        String v5_1;
        com.yunke.rpa.uni.UiObject v11_1;
        com.yunke.rpa.uni.UiObject v6_8;
        int v15_9;
        boolean v13_3;
        String v5_2;
        Object v0_3;
        com.yunke.rpa.uni.UiObject v1_6;
        com.yunke.rpa.uni.UiObject v12_2;
        int v9_6;
        String v5_3;
        com.yunke.rpa.uni.UiObject v14_15;
        boolean v13_5;
        String v5_4;
        com.yunke.rpa.uni.UiObject v11_4;
        int v15_12;
        String v5_5;
        com.yunke.rpa.uni.UiObject v12_5;
        boolean v13_7;
        com.yunke.rpa.uni.UiObject v11_6;
        int v10_10;
        boolean v13_8;
        int v15_14;
        Object v0_2 = v1_1.k;
        StringBuilder v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v1_1.m) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_3 = p27;
                v4_3 = v1_1;
                v5_3 = v2_0.p0();
                v6_0 = 0;
                v1_4 = p28;
                v4_3.a = v5_3;
                v4_3.b = v1_4;
                v4_3.c = 0;
                v4_3.d = 0;
                v4_3.e = 0;
                v4_3.f = 0;
                v4_3.g = v0_3;
                v4_3.h = v6_0;
                v4_3.m = 1;
                int v9_13 = v5_3.I(v4_3);
                if (v9_13 != v3_0) {
                    v5_2 = v0_3;
                    v0_2 = v9_13;
                    v9_4 = v5_3;
                    v6_2 = v1_4;
                    v1_1 = v4_3;
                    v4_1 = v6_0;
                    if (((com.yunke.rpa.uni.UiObject) v0_2) != null) {
                        v1_1.a = v9_4;
                        v1_1.b = v6_2;
                        v1_1.g = v5_2;
                        v1_1.h = v4_1;
                        v1_1.m = 5;
                        v0_2 = v9_4.I(v1_1);
                        if (v0_2 != v3_0) {
                            v0_13 = ((com.yunke.rpa.uni.UiObject) v0_2);
                            if (v0_13 != null) {
                                v10_10 = v0_13.p();
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送消息");
                                v14_5 = v6_2;
                                v15_1 = v9_4;
                                v9_2 = v5_2;
                                v5_4 = 0;
                                if (v5_4 >= v10_10) {
                                    int v17 = 1;
                                } else {
                                    v12_7 = v0_13.o(v5_4);
                                    if (v12_7 != null) {
                                        if (v12_7.isVisibleToUser()) {
                                            com.yunke.rpa.uni.UiObject v6_13;
                                            com.yunke.rpa.uni.UiObject v6_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView");
                                            com.yunke.rpa.uni.UiObject v11_14 = com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_14, "ID_FROM_BOOK_FRIENG");
                                            v11_6 = v12_7.N(v6_11.V(v11_14));
                                            if (v11_6 == null) {
                                                v6_13 = 0;
                                            } else {
                                                v6_13 = v11_6.getText();
                                            }
                                            com.yunke.rpa.uni.UiObject v6_14 = String.valueOf(v6_13);
                                            if ((v11_6 != null) && ((!android.text.TextUtils.isEmpty(v6_14)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v6_14, "null")))) {
                                                if (android.text.TextUtils.isEmpty(v6_14)) {
                                                    int v18 = 0;
                                                    if (v5_4 != (v10_10 - 1)) {
                                                        v5_4++;
                                                    } else {
                                                        if (v15_1.v0(v0_13)) {
                                                            v6_0 = v4_1;
                                                            v0_3 = v9_2;
                                                            v5_3 = v15_1;
                                                        } else {
                                                            return "";
                                                        }
                                                    }
                                                } else {
                                                    v1_1.a = v15_1;
                                                    v1_1.b = v14_5;
                                                    v1_1.c = v0_13;
                                                    v1_1.d = v12_7;
                                                    v1_1.e = v11_6;
                                                    v1_1.f = v6_14;
                                                    v1_1.g = v9_2;
                                                    v1_1.h = v4_1;
                                                    v1_1.i = v10_10;
                                                    v1_1.j = v5_4;
                                                    v1_1.m = 6;
                                                    boolean v13_16 = v15_1.g0(v6_14, v1_1);
                                                    if (v13_16 != v3_0) {
                                                        v13_5 = v0_13;
                                                        v0_2 = v13_16;
                                                        v6_0 = v4_1;
                                                        v4_0 = v5_4;
                                                        v5_1 = v10_10;
                                                        v10_4 = v6_14;
                                                        if ((!((Boolean) v0_2).booleanValue()) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v10_4, "微信团队")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v10_4, "文件传输助手")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v10_4, "已停用的微信用户"))))) {
                                                            if (!v15_1.X(v10_4)) {
                                                                v1_1.a = v15_1;
                                                                v1_1.b = v14_5;
                                                                v1_1.c = v13_5;
                                                                v1_1.d = v12_7;
                                                                v1_1.e = v11_6;
                                                                v1_1.f = v10_4;
                                                                v1_1.g = v9_2;
                                                                v1_1.h = v6_0;
                                                                v1_1.i = v5_1;
                                                                v1_1.j = v4_0;
                                                                v1_1.m = 7;
                                                                if (v15_1.r0(v10_4, v1_1) != v3_0) {
                                                                    Object v0_25 = v12_7;
                                                                    com.yunke.rpa.uni.UiObject v12_13 = v11_6;
                                                                    com.yunke.rpa.uni.UiObject v11_16 = v10_4;
                                                                    int v10_11 = v15_1;
                                                                    int v15_10 = v14_5;
                                                                    v1_1.a = v10_11;
                                                                    v1_1.b = v15_10;
                                                                    v1_1.c = v13_5;
                                                                    v1_1.d = v0_25;
                                                                    v1_1.e = v12_13;
                                                                    v1_1.f = v11_16;
                                                                    v1_1.g = v9_2;
                                                                    v1_1.h = v6_0;
                                                                    v1_1.i = v5_1;
                                                                    v1_1.j = v4_0;
                                                                    v1_1.m = 8;
                                                                    com.yunke.rpa.uni.UiObject v14_14 = v10_11.a0(v6_0, v1_1);
                                                                    if (v14_14 != v3_0) {
                                                                        v13_3 = v0_25;
                                                                        v0_2 = v14_14;
                                                                        v14_5 = v15_10;
                                                                        v15_1 = v10_11;
                                                                        v10_2 = v12_13;
                                                                        v12_5 = v1_1;
                                                                        v1_2 = v9_2;
                                                                        v9_1 = v11_16;
                                                                        v11_4 = v13_5;
                                                                        if (((Boolean) v0_2).booleanValue()) {
                                                                            v12_5.a = v15_1;
                                                                            v12_5.b = v14_5;
                                                                            v12_5.c = v11_4;
                                                                            v12_5.d = v13_3;
                                                                            v12_5.e = v9_1;
                                                                            v12_5.f = 0;
                                                                            v12_5.g = v1_2;
                                                                            v12_5.h = v6_0;
                                                                            v12_5.i = v5_1;
                                                                            v12_5.j = v4_0;
                                                                            v12_5.m = 9;
                                                                            if (com.yunke.rpa.uni.UiObject.B(v10_2, 0, 0, v12_5, 3, 0) != v3_0) {
                                                                                v12_2 = v1_2;
                                                                                v1_1 = v12_5;
                                                                                v11_1 = v9_1;
                                                                                v0_1 = v5_1;
                                                                                v13_1 = v11_4;
                                                                                v14_2 = v13_3;
                                                                                v5_0 = v14_5;
                                                                                v9_21 = v15_1;
                                                                                v1_1.a = v9_21;
                                                                                v1_1.b = v5_0;
                                                                                v1_1.c = v13_1;
                                                                                v1_1.d = v14_2;
                                                                                v1_1.e = v11_1;
                                                                                v1_1.g = v12_2;
                                                                                v1_1.h = v6_0;
                                                                                v1_1.i = v0_1;
                                                                                v1_1.j = v4_0;
                                                                                v1_1.m = 10;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                                                    v4_4 = v4_0;
                                                                                    v5_5 = v5_0;
                                                                                    v15_14 = v13_1;
                                                                                    v13_20 = v11_1;
                                                                                    v11_15 = v6_0;
                                                                                    v6_15 = v0_1;
                                                                                    int v23_0 = v14_2;
                                                                                    Object v0_32 = com.yunke.helper.script.Script.a.n();
                                                                                    int v10_16 = new StringBuilder();
                                                                                    v10_16.append("点击的好友---");
                                                                                    v10_16.append(v13_20);
                                                                                    com.yunke.util.j.a(v0_32, v10_16.toString());
                                                                                    int v20_1 = v13_20.toString();
                                                                                    v1_1.a = v9_21;
                                                                                    v1_1.b = v5_5;
                                                                                    v1_1.c = v15_14;
                                                                                    v1_1.d = 0;
                                                                                    v1_1.e = 0;
                                                                                    v1_1.g = v12_2;
                                                                                    v1_1.h = v11_15;
                                                                                    v1_1.i = v6_15;
                                                                                    v1_1.j = v4_4;
                                                                                    v1_1.m = 11;
                                                                                    int v24_0 = v1_1;
                                                                                    String v21_1 = v5_5;
                                                                                    com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager v19_1 = v9_21;
                                                                                    String v22_0 = v12_2;
                                                                                    v0_2 = v19_1.Q0(v20_1, v21_1, v22_0, v23_0, v24_0);
                                                                                    if (v0_2 != v3_0) {
                                                                                        v13_18 = v15_14;
                                                                                        v15_12 = v19_1;
                                                                                        v14_15 = v21_1;
                                                                                        v12_12 = v22_0;
                                                                                        v1_1 = v24_0;
                                                                                        Object v0_35 = ((String) v0_2);
                                                                                        if ((android.text.TextUtils.isEmpty(v0_35)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_35, "没找到发消息"))) {
                                                                                            v1_1.a = v15_12;
                                                                                            v1_1.b = v14_15;
                                                                                            v1_1.c = v13_18;
                                                                                            v1_1.g = v12_12;
                                                                                            v1_1.h = v11_15;
                                                                                            v1_1.i = v6_15;
                                                                                            v1_1.j = v4_4;
                                                                                            v1_1.m = 12;
                                                                                            if (v15_12.F(2000, v1_1) != v3_0) {
                                                                                                v1_1.a = v15_12;
                                                                                                v1_1.b = v14_15;
                                                                                                v1_1.c = v13_18;
                                                                                                v1_1.g = v12_12;
                                                                                                v1_1.h = v11_15;
                                                                                                v1_1.i = v6_15;
                                                                                                v1_1.j = v4_4;
                                                                                                v1_1.m = 13;
                                                                                                v0_2 = v15_12.P0(v1_1);
                                                                                                if (v0_2 != v3_0) {
                                                                                                    if (((Boolean) v0_2).booleanValue()) {
                                                                                                        v1_1.a = v15_12;
                                                                                                        v1_1.b = v14_15;
                                                                                                        v1_1.c = v13_18;
                                                                                                        v1_1.g = v12_12;
                                                                                                        v1_1.h = v11_15;
                                                                                                        v1_1.i = v6_15;
                                                                                                        v1_1.j = v4_4;
                                                                                                        v1_1.m = 14;
                                                                                                        if (v15_12.F(1000, v1_1) != v3_0) {
                                                                                                            v11_8 = v6_15;
                                                                                                            v6_8 = v15_12;
                                                                                                            int v15_16 = v14_15;
                                                                                                            v14_10 = v13_18;
                                                                                                            v13_8 = v12_12;
                                                                                                            v12_10 = v11_15;
                                                                                                            v1_1.a = v6_8;
                                                                                                            v1_1.b = v15_16;
                                                                                                            v1_1.c = v14_10;
                                                                                                            v1_1.g = v13_8;
                                                                                                            v1_1.h = v12_10;
                                                                                                            v1_1.i = v11_8;
                                                                                                            v1_1.j = v4_4;
                                                                                                            v1_1.m = 15;
                                                                                                            String v22_1 = v1_1;
                                                                                                            v0_2 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.getTodayPendingXcxTasks$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE, 0, "SOURCE_CODE_SEND_GROW_TO_ONLY_FRIENDS", v22_1, 1, 0);
                                                                                                            if (v0_2 != v3_0) {
                                                                                                                v1_6 = v15_16;
                                                                                                                v15_9 = v22_1;
                                                                                                                Object v0_45 = ((java.util.List) v0_2);
                                                                                                                String v5_8 = com.yunke.helper.script.Script.a;
                                                                                                                int v9_24 = v5_8.n();
                                                                                                                int v10_18 = v0_45.size();
                                                                                                                java.util.List v27_1 = v0_45;
                                                                                                                Object v0_47 = new StringBuilder();
                                                                                                                com.yunke.rpa.uni.UiObject v28_1 = v1_6;
                                                                                                                v0_47.append("检查小程序任务数: ");
                                                                                                                v0_47.append(v10_18);
                                                                                                                com.yunke.util.j.a(v9_24, v0_47.toString());
                                                                                                                if ((v27_1.isEmpty()) || (v27_1.size() < 9)) {
                                                                                                                    com.yunke.util.j.a(v5_8.n(), "下一个发送");
                                                                                                                    if (v4_4 != (v11_8 - 1)) {
                                                                                                                        v5_4 = v4_4;
                                                                                                                        v10_10 = v11_8;
                                                                                                                        v4_1 = v12_10;
                                                                                                                        v9_2 = v13_8;
                                                                                                                        v0_13 = v14_10;
                                                                                                                        v1_1 = v15_9;
                                                                                                                        v14_5 = v28_1;
                                                                                                                        v15_1 = v6_8;
                                                                                                                    } else {
                                                                                                                        if (v6_8.v0(v14_10)) {
                                                                                                                            v1_4 = v28_1;
                                                                                                                            v5_3 = v6_8;
                                                                                                                            v6_0 = v12_10;
                                                                                                                            v0_3 = v13_8;
                                                                                                                            v4_3 = v15_9;
                                                                                                                        } else {
                                                                                                                            com.yunke.util.j.a(v5_8.n(), "到底了，没有更多了");
                                                                                                                            return "";
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    Object v0_53 = v5_8.n();
                                                                                                                    com.yunke.rpa.uni.UiObject v1_12 = v27_1.size();
                                                                                                                    String v4_8 = new StringBuilder();
                                                                                                                    v4_8.append("检测到小程序任务数>=9，准备执行批量发送，当前任务数: ");
                                                                                                                    v4_8.append(v1_12);
                                                                                                                    com.yunke.util.j.a(v0_53, v4_8.toString());
                                                                                                                    v15_9.a = 0;
                                                                                                                    v15_9.b = 0;
                                                                                                                    v15_9.c = 0;
                                                                                                                    v15_9.m = 16;
                                                                                                                    v0_2 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.checkAndExecuteXcxTasks(0, 9, 9, 0, "SOURCE_CODE_SEND_GROW_TO_ONLY_FRIENDS", v15_9);
                                                                                                                    if (v0_2 != v3_0) {
                                                                                                                        Object v0_56 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) v0_2);
                                                                                                                        com.yunke.rpa.uni.UiObject v1_15 = com.yunke.helper.script.Script.a.n();
                                                                                                                        StringBuilder v3_3 = new StringBuilder();
                                                                                                                        v3_3.append("小程序任务执行完成，返回结果: ");
                                                                                                                        v3_3.append(v0_56);
                                                                                                                        v3_3.append("，准备返回\'重新进入\'");
                                                                                                                        com.yunke.util.j.a(v1_15, v3_3.toString());
                                                                                                                        return "重新进入";
                                                                                                                    } else {
                                                                                                                        return v3_0;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        return "重新进入";
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            return "重新进入";
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            if (v4_0 != (v5_1 - 1)) {
                                                                                v9_2 = v1_2;
                                                                                v10_10 = v5_1;
                                                                                v0_13 = v11_4;
                                                                                v1_1 = v12_5;
                                                                                v17 = 1;
                                                                                v5_4 = v4_0;
                                                                                v4_1 = v6_0;
                                                                            } else {
                                                                                if (v15_1.v0(v11_4)) {
                                                                                    v0_3 = v1_2;
                                                                                    v4_3 = v12_5;
                                                                                    v1_4 = v14_5;
                                                                                    v5_3 = v15_1;
                                                                                    v17 = 1;
                                                                                } else {
                                                                                    return "";
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                if (v4_0 != (v5_1 - 1)) {
                                                                    v10_10 = v5_1;
                                                                    v0_13 = v13_5;
                                                                } else {
                                                                    if (v15_1.v0(v13_5)) {
                                                                        v4_3 = v1_1;
                                                                        v0_3 = v9_2;
                                                                    } else {
                                                                        return "";
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            int v16 = 9;
                                                            v0_13 = v13_5;
                                                            v10_10 = v5_1;
                                                            v5_4 = v4_0;
                                                            v4_1 = v6_0;
                                                        }
                                                    }
                                                }
                                            } else {
                                                v18 = 0;
                                                if (v5_4 != (v10_10 - 1)) {
                                                } else {
                                                    if (v15_1.v0(v0_13)) {
                                                        v6_0 = v4_1;
                                                        v0_3 = v9_2;
                                                        v5_3 = v15_1;
                                                    } else {
                                                        return "";
                                                    }
                                                }
                                            }
                                        } else {
                                            if (v5_4 == (v10_10 - 1)) {
                                                if (v15_1.v0(v0_13)) {
                                                } else {
                                                    return "";
                                                }
                                            }
                                        }
                                    } else {
                                        if (v5_4 == (v10_10 - 1)) {
                                            if (v15_1.v0(v0_13)) {
                                            } else {
                                                return "";
                                            }
                                        }
                                    }
                                    v18 = 0;
                                }
                            } else {
                                return "没找到列表";
                            }
                        } else {
                            return v3_0;
                        }
                    } else {
                        v1_1.a = v9_4;
                        v1_1.b = v6_2;
                        v1_1.g = v5_2;
                        v1_1.h = v4_1;
                        v1_1.m = 2;
                        v0_2 = com.yunke.helper.script.util.WeworkScriptUtil.a.I("通讯录", v1_1);
                        if (v0_2 != v3_0) {
                            v13_7 = v1_1;
                            v1_3 = v9_4;
                            if (((com.yunke.rpa.uni.UiObject) v0_2) != null) {
                                v9_4 = v1_3;
                                v1_1 = v13_7;
                            } else {
                                v13_7.a = v1_3;
                                v13_7.b = v6_2;
                                v13_7.g = v5_2;
                                v13_7.h = v4_1;
                                v13_7.m = 3;
                                v0_2 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "通讯录", 0, v13_7, 2, 0);
                                if (v0_2 != v3_0) {
                                    v12_9 = v13_7;
                                    int v9_16 = ((com.yunke.rpa.uni.UiObject) v0_2);
                                    if (v9_16 == 0) {
                                        v13_7 = v12_9;
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没在通讯录列表，点击下");
                                    } else {
                                        v12_9.a = v1_3;
                                        v12_9.b = v6_2;
                                        v12_9.g = v5_2;
                                        v12_9.h = v4_1;
                                        v12_9.m = 4;
                                        if (com.yunke.rpa.uni.UiObject.B(v9_16, 0, 0, v12_9, 3, 0) != v3_0) {
                                            v9_6 = v1_3;
                                            v1_1 = v12_9;
                                            v13_7 = v1_1;
                                            v1_3 = v9_6;
                                        } else {
                                            return v3_0;
                                        }
                                    }
                                } else {
                                    return v3_0;
                                }
                            }
                        } else {
                            return v3_0;
                        }
                    }
                } else {
                    return v3_0;
                }
            case 1:
                v4_1 = v1_1.h;
                v5_2 = v1_1.g;
                v6_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v9_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 2:
                v4_1 = v1_1.h;
                v5_2 = v1_1.g;
                v6_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v9_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 3:
                v4_1 = v1_1.h;
                v5_2 = v1_1.g;
                v6_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v9_8 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v12_9 = v1_1;
                v1_3 = v9_8;
                break;
            case 4:
                v4_1 = v1_1.h;
                v5_2 = v1_1.g;
                v6_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v9_6 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 5:
                v4_1 = v1_1.h;
                v5_2 = v1_1.g;
                v6_2 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v9_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 6:
                v4_0 = v1_1.j;
                v5_1 = v1_1.i;
                v6_0 = v1_1.h;
                v9_2 = v1_1.g;
                v10_4 = ((String) v1_1.f);
                v11_6 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v12_7 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v13_5 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v14_5 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 7:
                v4_0 = v1_1.j;
                v5_1 = v1_1.i;
                v6_0 = v1_1.h;
                v9_2 = v1_1.g;
                v10_4 = ((String) v1_1.f);
                v11_6 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v12_7 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v13_5 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v14_5 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 8:
                v4_0 = v1_1.j;
                v5_1 = v1_1.i;
                v6_0 = v1_1.h;
                int v9_0 = v1_1.g;
                com.yunke.rpa.uni.UiObject v11_3 = ((String) v1_1.f);
                com.yunke.rpa.uni.UiObject v12_4 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v13_3 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                com.yunke.rpa.uni.UiObject v14_4 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                int v15_3 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                int v10_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v12_5 = v1_1;
                v1_2 = v9_0;
                v9_1 = v11_3;
                v11_4 = v14_4;
                v14_5 = v15_3;
                v15_1 = v10_1;
                v10_2 = v12_4;
                break;
            case 9:
                v4_0 = v1_1.j;
                String v5_11 = v1_1.i;
                v6_0 = v1_1.h;
                int v9_28 = v1_1.g;
                v11_1 = ((String) v1_1.e);
                com.yunke.rpa.uni.UiObject v12_1 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v13_1 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                com.yunke.rpa.uni.UiObject v14_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_1 = v5_11;
                v5_0 = v14_1;
                v14_2 = v12_1;
                v12_2 = v9_28;
                break;
            case 10:
                v4_4 = v1_1.j;
                v6_15 = v1_1.i;
                v11_15 = v1_1.h;
                v12_2 = v1_1.g;
                v13_20 = ((String) v1_1.e);
                v14_2 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v15_14 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v5_5 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v9_21 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 11:
                v4_4 = v1_1.j;
                v6_15 = v1_1.i;
                v11_15 = v1_1.h;
                v12_12 = v1_1.g;
                v13_18 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v14_15 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_12 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 12:
                v4_4 = v1_1.j;
                v6_15 = v1_1.i;
                v11_15 = v1_1.h;
                v12_12 = v1_1.g;
                v13_18 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v14_15 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_12 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 13:
                v4_4 = v1_1.j;
                v6_15 = v1_1.i;
                v11_15 = v1_1.h;
                v12_12 = v1_1.g;
                v13_18 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v14_15 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_12 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 14:
                v4_4 = v1_1.j;
                v6_15 = v1_1.i;
                v11_15 = v1_1.h;
                v12_12 = v1_1.g;
                v13_18 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v14_15 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v15_12 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                break;
            case 15:
                v4_4 = v1_1.j;
                v11_8 = v1_1.i;
                v12_10 = v1_1.h;
                v13_8 = v1_1.g;
                v14_10 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                int v15_8 = ((com.yunke.common.net.entity.TaskEntity) v1_1.b);
                v6_8 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_2);
                v15_9 = v1_1;
                v1_6 = v15_8;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v0_2);
                v0_56 = ((com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager$XcxTaskExecutionResult) v0_2);
                v1_15 = com.yunke.helper.script.Script.a.n();
                v3_3 = new StringBuilder();
                v3_3.append("小程序任务执行完成，返回结果: ");
                v3_3.append(v0_56);
                v3_3.append("，准备返回\'重新进入\'");
                com.yunke.util.j.a(v1_15, v3_3.toString());
                return "重新进入";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v4_3 = v1_1;
        v1_4 = v14_5;
    }

    public final void C0(boolean p1)
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.g = p1;
        return;
    }

    public final Object D(kotlin.coroutines.Continuation p38)
    {
        StringBuilder v2_1;
        if (!(p38 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$a)) {
            v2_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$a(this, p38);
        } else {
            v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$a) p38);
            com.yunke.helper.script.aiimg.ByAi v3_13 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$a) p38).d;
            if ((v3_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$a) p38).d = (v3_13 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$a v6_0 = v2_1;
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$a v7_0;
        com.yunke.helper.script.aiimg.ByAi v3_10;
        com.yunke.helper.script.aiimg.ByAi v3_6;
        com.yunke.helper.script.aiimg.ByAi v3_4;
        com.yunke.helper.script.aiimg.ByAi v12_1;
        Object v1_8 = v6_0.b;
        StringBuilder v2_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_8);
                v6_0.a = this;
                v6_0.d = 1;
                if (this.F(2000, v6_0) != v2_5) {
                    v3_10 = this;
                    v6_0.a = v3_10;
                    v6_0.d = 2;
                    v1_8 = com.yunke.helper.script.util.WeworkScriptUtil.a.I("通讯录", v6_0);
                    if (v1_8 != v2_5) {
                        v12_1 = v3_10;
                        if (((com.yunke.rpa.uni.UiObject) v1_8) != null) {
                            v7_0 = v6_0;
                            v3_4 = v12_1;
                            v7_0.a = v3_4;
                            v7_0.d = 5;
                            if (v3_4.F(1000, v7_0) != v2_5) {
                                Object v1_2 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "标签", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097146, 0);
                                if (android.text.TextUtils.isEmpty(v1_2)) {
                                    v7_0.a = 0;
                                    v7_0.d = 6;
                                    if (v3_4.F(1000, v7_0) != v2_5) {
                                        return "";
                                    } else {
                                    }
                                } else {
                                    StringBuilder v2_3 = new StringBuilder();
                                    v2_3.append("没找到标签按钮");
                                    v2_3.append(v1_2);
                                    return v2_3.toString();
                                }
                            } else {
                            }
                        } else {
                            v6_0.a = v12_1;
                            v6_0.d = 3;
                            v7_0 = v6_0;
                            v1_8 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "通讯录", 0, v7_0, 2, 0);
                            if (v1_8 != v2_5) {
                                com.yunke.helper.script.aiimg.ByAi v3_16 = ((com.yunke.rpa.uni.UiObject) v1_8);
                                if (v3_16 == null) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没在通讯录列表，点击下");
                                } else {
                                    v7_0.a = v12_1;
                                    v7_0.d = 4;
                                    com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$a v6_1 = v7_0;
                                    v7_0 = v6_1;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_16, 0, 0, v6_1, 3, 0) != v2_5) {
                                        v3_6 = v12_1;
                                        v12_1 = v3_6;
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                v3_10 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 2:
                v3_10 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                break;
            case 3:
                com.yunke.helper.script.aiimg.ByAi v3_8 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v12_1 = v3_8;
                v7_0 = v6_0;
                break;
            case 4:
                v3_6 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v7_0 = v6_0;
                break;
            case 5:
                v3_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v7_0 = v6_0;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_8);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_5;
    }

    public final void D0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.j = p2;
        return;
    }

    public final void E0(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.f = p2;
        return;
    }

    public final void F0(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.c = p2;
        return;
    }

    public final void G0(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.h = p2;
        return;
    }

    public final Object H(com.yunke.common.net.entity.TaskEntity p7, kotlin.coroutines.Continuation p8)
    {
        String v0_11;
        if (!(p8 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$b)) {
            v0_11 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$b(this, p8);
        } else {
            v0_11 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$b) p8);
            String v1_6 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$b) p8).c;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$b) p8).c = (v1_6 - -2147483648);
            }
        }
        String v8_4 = v0_11.a;
        String v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_6 = v0_11.c;
        if (v2_6 == null) {
            kotlin.ResultKt.throwOnFailure(v8_4);
            if (!p7.getMaterial().getMsgs().isEmpty()) {
                Boolean v7_2 = this.E(p7);
                if (!v7_2.isEmpty()) {
                    String v8_10 = com.yunke.helper.script.Script.a.n();
                    String v2_7 = v7_2.size();
                    String v4_2 = new StringBuilder();
                    v4_2.append("开始下载资源，总数: ");
                    v4_2.append(v2_7);
                    com.yunke.util.j.a(v8_10, v4_2.toString());
                    v0_11.c = 1;
                    v8_4 = com.yunke.helper.ui.task.TaskDataUtils.a.m(v7_2, v0_11);
                    if (v8_4 == v1_4) {
                        return v1_4;
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有需要下载的资源");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            } else {
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "素材列表为空，直接返回成功");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            if (v2_6 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_4);
            }
        }
        String v8_15 = ((kotlin.Pair) v8_4);
        Boolean v7_13 = ((Boolean) v8_15.component1()).booleanValue();
        String v8_17 = ((java.util.ArrayList) v8_15.component2());
        String v0_14 = com.yunke.helper.script.Script.a.n();
        String v1_7 = v8_17.size();
        String v2_11 = new StringBuilder();
        v2_11.append("下载完成，成功: ");
        v2_11.append(v7_13);
        v2_11.append(", 下载资源数: ");
        v2_11.append(v1_7);
        com.yunke.util.j.a(v0_14, v2_11.toString());
        if ((v7_13 != null) && (!v8_17.isEmpty())) {
            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.i.clear();
            String v8_1 = v8_17.iterator();
            while (v8_1.hasNext()) {
                String v0_7 = ((com.yunke.common.net.entity.DownloadModel) v8_1.next());
                String v1_3 = v0_7.getUrl();
                String v0_8 = v0_7.getCopyFilePath();
                if ((!android.text.TextUtils.isEmpty(v1_3)) && (!android.text.TextUtils.isEmpty(v0_8))) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "url");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "localPath");
                    com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.i.put(v1_3, v0_8);
                    String v2_5 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v3_3 = new StringBuilder();
                    v3_3.append("保存映射: URL=");
                    v3_3.append(v1_3);
                    v3_3.append(" -> 本地路径=");
                    v3_3.append(v0_8);
                    com.yunke.util.j.a(v2_5, v3_3.toString());
                }
            }
            String v8_3 = com.yunke.helper.script.Script.a.n();
            String v0_4 = com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.i.size();
            String v1_2 = new StringBuilder();
            v1_2.append("URL映射保存完成，总数: ");
            v1_2.append(v0_4);
            com.yunke.util.j.a(v8_3, v1_2.toString());
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_13);
    }

    public final void H0(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.e = p2;
        return;
    }

    public final void I0(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d = p2;
        return;
    }

    public final Object J0(String p18, com.yunke.repository.db.table.AppInstanceModel p19, kotlin.coroutines.Continuation p20)
    {
        int v3_1;
        Throwable v0_0 = p18;
        if (!(p20 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$o)) {
            v3_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$o(this, p20);
        } else {
            v3_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$o) p20);
            int v4_11 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$o) p20).g;
            if ((v4_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$o) p20).g = (v4_11 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$o v10 = v3_1;
        try {
            int v7_0;
            StringBuilder v6_13;
            int v4_5;
            int v3_7;
            int v2_15;
            int v4_7;
            int v2_11;
            int v1_8;
            StringBuilder v6_12;
            int v2_12 = v10.e;
            int v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int v5_0 = "";
            switch (v10.g) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v2_12);
                    if (com.yunke.helper.util.g.P()) {
                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.e.clear();
                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d.clear();
                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.c.clear();
                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.f.clear();
                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.j = "";
                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.h = "";
                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.g = com.yunke.util.TaskAutoManager.a.k();
                        if (!android.text.TextUtils.isEmpty(p18)) {
                            v2_11 = ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(p18, com.yunke.common.net.entity.TaskEntity));
                            if (v2_11 != 0) {
                                int v4_3 = v2_11.getMaterial().getMsgs();
                                if ((v4_3 != 0) && (!v4_3.isEmpty())) {
                                    v10.a = this;
                                    v10.b = p18;
                                    v4_5 = p19;
                                    v10.c = p19;
                                    v10.d = v2_11;
                                    v10.g = 1;
                                    if (this.H(v2_11, v10) != v3_2) {
                                        v7_0 = this;
                                        if (!android.text.TextUtils.isEmpty(v2_11.getTaskKey())) {
                                            StringBuilder v6_5 = v2_11.getTaskKey();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "model.taskKey");
                                            StringBuilder v6_6 = v7_0.U(v6_5);
                                            if (!v6_6.isEmpty()) {
                                                Integer v8_3 = com.yunke.helper.script.Script.a.n();
                                                String v9_0 = v2_11.getTaskKey();
                                                StringBuilder v6_7 = v6_6.size();
                                                StringBuilder v15_1 = new StringBuilder();
                                                v15_1.append("从缓存中加载已发送人员，taskKey=");
                                                v15_1.append(v9_0);
                                                v15_1.append("，人数=");
                                                v15_1.append(v6_7);
                                                com.yunke.util.j.a(v8_3, v15_1.toString());
                                            }
                                        }
                                        int v1_5 = com.yunke.helper.script.Script.a.n();
                                        StringBuilder v6_9 = new StringBuilder();
                                        v6_9.append("任务实体，model==");
                                        v6_9.append(v0_0);
                                        com.yunke.util.j.a(v1_5, v6_9.toString());
                                        v10.a = v7_0;
                                        v10.b = v0_0;
                                        v10.c = v4_5;
                                        v10.d = v2_11;
                                        v10.g = 2;
                                        if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.cleanExpiredTasks(v10) != v3_2) {
                                            v6_12 = v0_0;
                                            v1_8 = v4_5;
                                            v4_7 = v2_11;
                                            try {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "model");
                                                v10.a = v7_0;
                                                v10.b = v1_8;
                                                v10.c = v4_7;
                                                v10.d = "";
                                                v10.g = 3;
                                                v2_12 = v7_0.N0(v6_12, v1_8, v4_7, v10);
                                            } catch (Throwable v0_3) {
                                                v6_13 = v1_8;
                                                int v1_12 = com.yunke.helper.script.Script.a;
                                                int v2_16 = v1_12.n();
                                                Throwable v0_9 = v0_3.getMessage();
                                                Integer v8_8 = new StringBuilder();
                                                v8_8.append("任务执行过程中发生异常: ");
                                                v8_8.append(v0_9);
                                                com.yunke.util.j.c(v2_16, v8_8.toString());
                                                if (android.text.TextUtils.isEmpty(v5_0)) {
                                                    v5_0 = "执行失败";
                                                }
                                                try {
                                                    Throwable v0_24 = v1_12.n();
                                                    int v1_17 = new StringBuilder();
                                                    v1_17.append("开始执行 startTaskItem，type=");
                                                    v1_17.append(v5_0);
                                                    com.yunke.util.j.a(v0_24, v1_17.toString());
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "model");
                                                    v10.a = v5_0;
                                                    v10.b = 0;
                                                    v10.c = 0;
                                                    v10.d = 0;
                                                    v10.g = 7;
                                                } catch (Throwable v0_27) {
                                                    v3_7 = v5_0;
                                                    int v1_21 = com.yunke.helper.script.Script.a.n();
                                                    Throwable v0_31 = v0_27.getMessage();
                                                    int v2_24 = new StringBuilder();
                                                    v2_24.append("任务清理过程中发生异常: ");
                                                    v2_24.append(v0_31);
                                                    com.yunke.util.j.c(v1_21, v2_24.toString());
                                                }
                                                if (v7_0.L0(v4_7, v6_13, v5_0, v10) != v3_2) {
                                                    v3_7 = v5_0;
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "任务结束end");
                                                } else {
                                                    return v3_2;
                                                }
                                            } catch (Throwable v0_2) {
                                                v6_13 = v1_8;
                                                int v1_13 = v0_2;
                                                try {
                                                    Throwable v0_14 = com.yunke.helper.script.Script.a.n();
                                                    int v2_18 = new StringBuilder();
                                                    v2_18.append("开始执行 startTaskItem，type=");
                                                    v2_18.append(v5_0);
                                                    com.yunke.util.j.a(v0_14, v2_18.toString());
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "model");
                                                    v10.a = v1_13;
                                                    v10.b = 0;
                                                    v10.c = 0;
                                                    v10.d = 0;
                                                    v10.g = 8;
                                                } catch (Throwable v0_17) {
                                                    int v3_4 = v1_13;
                                                    int v1_15 = com.yunke.helper.script.Script.a.n();
                                                    Throwable v0_20 = v0_17.getMessage();
                                                    int v2_22 = new StringBuilder();
                                                    v2_22.append("任务清理过程中发生异常: ");
                                                    v2_22.append(v0_20);
                                                    com.yunke.util.j.c(v1_15, v2_22.toString());
                                                    throw v3_4;
                                                }
                                                if (v7_0.L0(v4_7, v6_13, v5_0, v10) != v3_2) {
                                                    v3_4 = v1_13;
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "任务结束end");
                                                } else {
                                                    return v3_2;
                                                }
                                            }
                                            if (v2_12 != v3_2) {
                                                v6_13 = v1_8;
                                                int v1_10 = ((String) v2_12);
                                                try {
                                                    v10.a = v7_0;
                                                    v10.b = v6_13;
                                                    v10.c = v4_7;
                                                    v10.d = v1_10;
                                                    v10.g = 4;
                                                } catch (Throwable v0_3) {
                                                    v5_0 = v1_10;
                                                } catch (Throwable v0_2) {
                                                    v5_0 = v1_10;
                                                }
                                                if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1500, v10) != v3_2) {
                                                    v2_15 = v1_10;
                                                    int v1_11 = v4_7;
                                                    StringBuilder v15_2 = v6_13;
                                                    int v4_8 = v7_0;
                                                    try {
                                                        int v5_1;
                                                        if (v15_2 == null) {
                                                            v5_1 = 0;
                                                            Integer v8_6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v5_1);
                                                            v10.a = v4_8;
                                                            v10.b = v15_2;
                                                            v10.c = v1_11;
                                                            v10.d = v2_15;
                                                            v10.g = 5;
                                                            int v16 = v4_8;
                                                            v4_8 = com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE;
                                                            try {
                                                                if (v4_8.checkAndExecuteXcxTasks(1, 9, 9, v8_6, "SOURCE_CODE_SEND_GROW_TO_ONLY_FRIENDS", v10) != v3_2) {
                                                                    v4_7 = v1_11;
                                                                    v6_13 = v15_2;
                                                                    v7_0 = v16;
                                                                    try {
                                                                        Throwable v0_33 = com.yunke.helper.script.Script.a.n();
                                                                        int v1_23 = new StringBuilder();
                                                                        v1_23.append("开始执行 startTaskItem，type=");
                                                                        v1_23.append(v2_15);
                                                                        com.yunke.util.j.a(v0_33, v1_23.toString());
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "model");
                                                                        v10.a = v2_15;
                                                                        v10.b = 0;
                                                                        v10.c = 0;
                                                                        v10.d = 0;
                                                                        v10.g = 6;
                                                                    } catch (Throwable v0_36) {
                                                                        v3_7 = v2_15;
                                                                        v1_21 = com.yunke.helper.script.Script.a.n();
                                                                        v0_31 = v0_36.getMessage();
                                                                        v2_24 = new StringBuilder();
                                                                    }
                                                                    if (v7_0.L0(v4_7, v6_13, v2_15, v10) != v3_2) {
                                                                        v3_7 = v2_15;
                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "任务结束end");
                                                                    } else {
                                                                        return v3_2;
                                                                    }
                                                                }
                                                            } catch (Throwable v0_3) {
                                                            } catch (Throwable v0_2) {
                                                                v4_7 = v1_11;
                                                                v5_0 = v2_15;
                                                                v6_13 = v15_2;
                                                                v7_0 = v16;
                                                            }
                                                        } else {
                                                            try {
                                                                v5_1 = v15_2.getIndex();
                                                            } catch (Throwable v0_3) {
                                                                v5_0 = v2_15;
                                                                v7_0 = v4_8;
                                                                v6_13 = v15_2;
                                                                v4_7 = v1_11;
                                                            } catch (Throwable v0_2) {
                                                                v5_0 = v2_15;
                                                                v7_0 = v4_8;
                                                                v6_13 = v15_2;
                                                                v4_7 = v1_11;
                                                            }
                                                        }
                                                    } catch (Throwable v0_3) {
                                                        v16 = v4_8;
                                                    } catch (Throwable v0_2) {
                                                        v16 = v4_8;
                                                    }
                                                    v4_7 = v1_11;
                                                    v5_0 = v2_15;
                                                    v6_13 = v15_2;
                                                    v7_0 = v16;
                                                } else {
                                                    return v3_2;
                                                }
                                            } else {
                                                return v3_2;
                                            }
                                        } else {
                                            return v3_2;
                                        }
                                    } else {
                                        return v3_2;
                                    }
                                } else {
                                    int v1_28 = new StringBuilder();
                                    v1_28.append("发送内容为空");
                                    v1_28.append(p18);
                                    return v1_28.toString();
                                }
                            } else {
                                int v2_28 = new StringBuilder();
                                v2_28.append("没有配置内容");
                                v2_28.append(p18);
                                return v2_28.toString();
                            }
                        } else {
                            return "没有配置内容";
                        }
                    } else {
                        com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                        return "当前系统不适配，请联系管理员";
                    }
                case 1:
                    Throwable v0_59 = ((com.yunke.common.net.entity.TaskEntity) v10.d);
                    v4_5 = ((com.yunke.repository.db.table.AppInstanceModel) v10.c);
                    StringBuilder v6_21 = ((String) v10.b);
                    v7_0 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v10.a);
                    kotlin.ResultKt.throwOnFailure(v2_12);
                    v2_11 = v0_59;
                    v0_0 = v6_21;
                    break;
                case 2:
                    Throwable v0_57 = ((com.yunke.common.net.entity.TaskEntity) v10.d);
                    int v4_14 = ((com.yunke.repository.db.table.AppInstanceModel) v10.c);
                    v6_12 = ((String) v10.b);
                    v7_0 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v10.a);
                    kotlin.ResultKt.throwOnFailure(v2_12);
                    v1_8 = v4_14;
                    v4_7 = v0_57;
                    break;
                case 3:
                    v5_0 = ((String) v10.d);
                    v4_7 = ((com.yunke.common.net.entity.TaskEntity) v10.c);
                    v6_13 = ((com.yunke.repository.db.table.AppInstanceModel) v10.b);
                    v7_0 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v10.a);
                    kotlin.ResultKt.throwOnFailure(v2_12);
                    break;
                case 4:
                    v5_0 = ((String) v10.d);
                    v4_7 = ((com.yunke.common.net.entity.TaskEntity) v10.c);
                    v6_13 = ((com.yunke.repository.db.table.AppInstanceModel) v10.b);
                    v7_0 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v10.a);
                    kotlin.ResultKt.throwOnFailure(v2_12);
                    v2_15 = v5_0;
                    break;
                case 5:
                    v5_0 = ((String) v10.d);
                    v4_7 = ((com.yunke.common.net.entity.TaskEntity) v10.c);
                    v6_13 = ((com.yunke.repository.db.table.AppInstanceModel) v10.b);
                    v7_0 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v10.a);
                    kotlin.ResultKt.throwOnFailure(v2_12);
                    v2_15 = v5_0;
                    break;
                case 6:
                    v3_7 = ((String) v10.a);
                    kotlin.ResultKt.throwOnFailure(v2_12);
                    break;
                case 7:
                    v3_7 = ((String) v10.a);
                    kotlin.ResultKt.throwOnFailure(v2_12);
                    break;
                case 8:
                    v3_4 = ((Throwable) v10.a);
                    kotlin.ResultKt.throwOnFailure(v2_12);
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Throwable v0_3) {
        } catch (Throwable v0_2) {
        } catch (Throwable v0_36) {
        } catch (Throwable v0_27) {
        } catch (Throwable v0_17) {
        }
        return v3_7;
    }

    public final Object L(java.util.List p19, com.yunke.common.net.entity.TaskEntity p20, int p21, kotlin.coroutines.Continuation p22)
    {
        void v2_0;
        com.yunke.rpa.uni.UiObject v1_1;
        if (!(p22 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$e)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$e(this, p22);
        } else {
            v1_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$e) p22);
            void v2_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$e) p22).l;
            if ((v2_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$e) p22).l = (v2_3 - -2147483648);
                v2_0 = this;
            }
        }
        int v15_0;
        boolean v0_3;
        int v6_1;
        int v15_2;
        int v6_3;
        int v12_1;
        int v6_4;
        String v9_1;
        int v6_5;
        com.yunke.rpa.uni.UiObject v1_2;
        int v12_3;
        int v14_0;
        int v12_4;
        int v11_3;
        String v7_1;
        int v14_3;
        String v7_3;
        int v11_6;
        String v7_4;
        int v11_8;
        int v4_0;
        int v13_0;
        int v4_2;
        int v13_3;
        boolean v0_4 = v1_1.j;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v10_3 = 0;
        switch (v1_1.l) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_4);
                void v2_1 = v2_0.p0();
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送消息");
                v0_3 = p19;
                v4_0 = p21;
                v6_3 = v1_1;
                v7_3 = v2_1;
                v1_2 = p20;
                com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.j = "";
                v6_3.a = v7_3;
                v6_3.b = v0_3;
                v6_3.c = v1_2;
                v6_3.d = v10_3;
                v6_3.e = v10_3;
                v6_3.f = v10_3;
                v6_3.g = v4_0;
                v6_3.l = 1;
                if (v7_3.F(1000, v6_3) != v3_0) {
                    v6_1 = v1_2;
                    v1_1 = v6_3;
                    v9_1 = v7_3;
                    v7_1 = v0_3;
                    v1_1.a = v9_1;
                    v1_1.b = v7_1;
                    v1_1.c = v6_1;
                    v1_1.g = v4_0;
                    v1_1.l = 2;
                    v0_4 = v9_1.I(v1_1);
                    if (v0_4 != v3_0) {
                        boolean v0_6 = ((com.yunke.rpa.uni.UiObject) v0_4);
                        if (v0_6) {
                            v13_0 = v0_6;
                            v14_0 = v6_1;
                            v15_0 = v7_1;
                            v6_4 = v0_6.p();
                            v7_4 = v4_0;
                            v4_2 = 0;
                            if (v4_2 >= v6_4) {
                            } else {
                                v12_1 = v13_0.o(v4_2);
                                if (v12_1 != 0) {
                                    if (v12_1.isVisibleToUser()) {
                                        boolean v0_9 = com.yunke.helper.accessibility.n.N(v12_1.unwrap(), com.yunke.helper.util.WechatUI.ID_SON_LABLE);
                                        if (!v0_9) {
                                            v11_3 = v10_3;
                                        } else {
                                            v11_3 = v0_9.getText();
                                        }
                                        if ((v0_9) && (v11_3 != 0)) {
                                            boolean v0_10 = v11_3.toString();
                                            v1_1.a = v9_1;
                                            v1_1.b = v15_0;
                                            v1_1.c = v14_0;
                                            v1_1.d = v13_0;
                                            v1_1.e = v12_1;
                                            v1_1.f = v11_3;
                                            v1_1.g = v7_4;
                                            v1_1.h = v6_4;
                                            v1_1.i = v4_2;
                                            v1_1.l = 3;
                                            v0_4 = v9_1.Z(v15_0, v0_10, v14_0, v1_1);
                                            if (v0_4 != v3_0) {
                                                int v12_2 = v1_1;
                                                com.yunke.rpa.uni.UiObject v1_3 = v9_1;
                                                String v9_6 = v12_1;
                                                int v10_2 = v13_0;
                                                int v13_1 = v15_0;
                                                int v15_1 = v11_3;
                                                int v11_4 = v14_0;
                                                if (!((Boolean) v0_4).booleanValue()) {
                                                    boolean v0_13 = v10_2;
                                                    int v17_0 = v11_4;
                                                    int v16_0 = v13_1;
                                                    String v9_8 = com.yunke.helper.script.Script.a.n();
                                                    int v10_5 = new StringBuilder();
                                                    v10_5.append("不符合");
                                                    v10_5.append(v15_1);
                                                    com.yunke.util.j.a(v9_8, v10_5.toString());
                                                    v13_0 = v0_13;
                                                    v9_1 = v1_3;
                                                    v1_1 = v12_2;
                                                    v15_0 = v16_0;
                                                    v14_0 = v17_0;
                                                    if (v4_2 != (v6_4 - 1)) {
                                                        v4_2++;
                                                        v10_3 = 0;
                                                    } else {
                                                        if (v9_1.v0(v13_0)) {
                                                        } else {
                                                            return "";
                                                        }
                                                    }
                                                } else {
                                                    v12_2.a = v1_3;
                                                    v12_2.b = v13_1;
                                                    v12_2.c = v11_4;
                                                    v12_2.d = v10_2;
                                                    v12_2.e = v15_1;
                                                    v12_2.f = 0;
                                                    v12_2.g = v7_4;
                                                    v12_2.h = v6_4;
                                                    v12_2.i = v4_2;
                                                    v12_2.l = 4;
                                                    if (com.yunke.rpa.uni.UiObject.w(v9_6, 0, 0, v12_2, 3, 0) != v3_0) {
                                                        v11_8 = v15_1;
                                                        v14_3 = v13_1;
                                                        v13_3 = v11_4;
                                                        v15_2 = v1_3;
                                                        v1_1 = v12_2;
                                                        v12_4 = v10_2;
                                                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.j = v11_8.toString();
                                                        v1_1.a = v15_2;
                                                        v1_1.b = v14_3;
                                                        v1_1.c = v13_3;
                                                        v1_1.d = v12_4;
                                                        v1_1.e = 0;
                                                        v1_1.g = v7_4;
                                                        v1_1.h = v6_4;
                                                        v1_1.i = v4_2;
                                                        v1_1.l = 5;
                                                        if (v15_2.F(1000, v1_1) != v3_0) {
                                                            boolean v0_21 = com.yunke.helper.script.Script.a.n();
                                                            int v10_11 = new StringBuilder();
                                                            v10_11.append("点击了标签列表");
                                                            v10_11.append(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.j);
                                                            com.yunke.util.j.a(v0_21, v10_11.toString());
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入了列表");
                                                            v1_1.a = v15_2;
                                                            v1_1.b = v14_3;
                                                            v1_1.c = v13_3;
                                                            v1_1.d = v12_4;
                                                            v1_1.g = v7_4;
                                                            v1_1.h = v6_4;
                                                            v1_1.i = v4_2;
                                                            v1_1.l = 6;
                                                            v0_4 = v15_2.J(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.j, v13_3, v7_4, v1_1);
                                                            if (v0_4 != v3_0) {
                                                                v11_6 = v6_4;
                                                                v6_5 = v15_2;
                                                                v15_0 = v14_3;
                                                                v14_0 = v13_3;
                                                                v13_0 = v12_4;
                                                                v12_3 = v7_4;
                                                                boolean v0_25 = ((String) v0_4);
                                                                String v7_6 = com.yunke.helper.script.Script.a.n();
                                                                String v9_15 = new StringBuilder();
                                                                v9_15.append("backMsg===");
                                                                v9_15.append(v0_25);
                                                                com.yunke.util.j.a(v7_6, v9_15.toString());
                                                                if ((android.text.TextUtils.isEmpty(v0_25)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_25, "重新进入"))) {
                                                                    if ((!android.text.TextUtils.isEmpty(v0_25)) && ((kotlin.jvm.internal.Intrinsics.areEqual(v0_25, "没找到")) || (kotlin.jvm.internal.Intrinsics.areEqual(v0_25, "到底了")))) {
                                                                        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.f.add(com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.j);
                                                                    }
                                                                    v1_1.a = v6_5;
                                                                    v1_1.b = v15_0;
                                                                    v1_1.c = v14_0;
                                                                    v1_1.d = v13_0;
                                                                    v1_1.g = v12_3;
                                                                    v1_1.h = v11_6;
                                                                    v1_1.i = v4_2;
                                                                    v1_1.l = 7;
                                                                    if (v6_5.d0(v1_1) != v3_0) {
                                                                        v9_1 = v6_5;
                                                                        v6_4 = v11_6;
                                                                        v7_4 = v12_3;
                                                                    } else {
                                                                        return v3_0;
                                                                    }
                                                                } else {
                                                                    return v0_25;
                                                                }
                                                            } else {
                                                                return v3_0;
                                                            }
                                                        } else {
                                                            return v3_0;
                                                        }
                                                    } else {
                                                        return v3_0;
                                                    }
                                                }
                                            } else {
                                                return v3_0;
                                            }
                                        } else {
                                            if (v4_2 != (v6_4 - 1)) {
                                            } else {
                                                if (v9_1.v0(v13_0)) {
                                                } else {
                                                    return "";
                                                }
                                            }
                                        }
                                    } else {
                                        if (v4_2 != (v6_4 - 1)) {
                                        } else {
                                            if (v9_1.v0(v13_0)) {
                                            } else {
                                                return "";
                                            }
                                        }
                                    }
                                } else {
                                    if (v4_2 != (v6_4 - 1)) {
                                    } else {
                                        if (v9_1.v0(v13_0)) {
                                        } else {
                                            return "";
                                        }
                                    }
                                }
                            }
                        } else {
                            return "没找到";
                        }
                    } else {
                        return v3_0;
                    }
                } else {
                    return v3_0;
                }
            case 1:
                v4_0 = v1_1.g;
                v6_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                v7_1 = ((java.util.List) v1_1.b);
                v9_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 2:
                v4_0 = v1_1.g;
                v6_1 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                v7_1 = ((java.util.List) v1_1.b);
                v9_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 3:
                v4_2 = v1_1.i;
                v6_4 = v1_1.h;
                v7_4 = v1_1.g;
                v11_3 = ((CharSequence) v1_1.f);
                v12_1 = ((com.yunke.rpa.uni.UiObject) v1_1.e);
                v13_0 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v14_0 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                v15_0 = ((java.util.List) v1_1.b);
                v9_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 4:
                v4_2 = v1_1.i;
                v6_4 = v1_1.h;
                v7_4 = v1_1.g;
                v11_8 = ((CharSequence) v1_1.e);
                v12_4 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v13_3 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                v14_3 = ((java.util.List) v1_1.b);
                v15_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            case 5:
                v4_2 = v1_1.i;
                v6_4 = v1_1.h;
                v7_4 = v1_1.g;
                int v11_13 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                int v12_8 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                int v13_8 = ((java.util.List) v1_1.b);
                int v14_8 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v15_2 = v14_8;
                v14_3 = v13_8;
                v13_3 = v12_8;
                v12_4 = v11_13;
                break;
            case 6:
                v4_2 = v1_1.i;
                int v6_7 = v1_1.h;
                v7_4 = v1_1.g;
                int v11_11 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                int v12_6 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                int v13_6 = ((java.util.List) v1_1.b);
                int v14_6 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                v15_0 = v13_6;
                v13_0 = v11_11;
                v11_6 = v6_7;
                v6_5 = v14_6;
                v14_0 = v12_6;
                break;
            case 7:
                v4_2 = v1_1.i;
                v11_6 = v1_1.h;
                v12_3 = v1_1.g;
                v13_0 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v14_0 = ((com.yunke.common.net.entity.TaskEntity) v1_1.c);
                v15_0 = ((java.util.List) v1_1.b);
                v6_5 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v6_3 = v1_1;
        v4_0 = v7_4;
        v7_3 = v9_1;
        v1_2 = v14_0;
        v0_3 = v15_0;
        v10_3 = 0;
    }

    public final Object L0(com.yunke.common.net.entity.TaskEntity p9, com.yunke.repository.db.table.AppInstanceModel p10, String p11, kotlin.coroutines.Continuation p12)
    {
        Object v10_7;
        if (!(p12 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$p)) {
            v10_7 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$p(this, p12);
        } else {
            v10_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$p) p12);
            String v0_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$p) p12).f;
            if ((v0_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$p) p12).f = (v0_3 - -2147483648);
            }
        }
        String v9_1;
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$q v1_4;
        kotlinx.coroutines.NonCancellable v12_2 = v10_7.d;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$q v1_2 = v10_7.f;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(v12_2);
                try {
                    kotlinx.coroutines.NonCancellable v12_5 = p9.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_5, "model.taskKey");
                    com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$q v1_3 = android.text.TextUtils.isEmpty(p11);
                    v10_7.a = this;
                    v10_7.b = p9;
                    v10_7.c = p11;
                    v10_7.f = 1;
                } catch (kotlinx.coroutines.NonCancellable v12_7) {
                    v1_4 = this;
                    String v4_2 = com.yunke.helper.script.Script.a.n();
                    kotlinx.coroutines.NonCancellable v12_8 = v12_7.getMessage();
                    StringBuilder v5_1 = new StringBuilder();
                    v5_1.append("pushName 执行异常: ");
                    v5_1.append(v12_8);
                    com.yunke.util.j.c(v4_2, v5_1.toString());
                    if (!android.text.TextUtils.isEmpty(p11)) {
                        try {
                            kotlinx.coroutines.NonCancellable v12_11 = p9.getTaskKey();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_11, "model.taskKey");
                            v1_4.n0(v12_11, android.text.TextUtils.isEmpty(p11));
                        } catch (kotlinx.coroutines.NonCancellable v12_12) {
                            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$q v1_8 = com.yunke.helper.script.Script.a.n();
                            kotlinx.coroutines.NonCancellable v12_13 = v12_12.getMessage();
                            int v2_5 = new StringBuilder();
                            v2_5.append("pushResult 执行异常: ");
                            v2_5.append(v12_13);
                            com.yunke.util.j.c(v1_8, v2_5.toString());
                        }
                    }
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "任务结束，准备提交日志");
                    v9_1 = p11;
                    com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$q v1_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$q(p11, p9, 0);
                    v10_7.a = p11;
                    v10_7.b = 0;
                    v10_7.c = 0;
                    v10_7.f = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.NonCancellable.INSTANCE, v1_1, v10_7) == v0_2) {
                        return v0_2;
                    }
                }
                if (this.m0(v12_5, v1_3, v10_7) != v0_2) {
                    v1_4 = this;
                }
            } else {
                if (v1_2 == 1) {
                    p11 = ((String) v10_7.c);
                    p9 = ((com.yunke.common.net.entity.TaskEntity) v10_7.b);
                    v1_4 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v10_7.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v12_2);
                    } catch (kotlinx.coroutines.NonCancellable v12_7) {
                    }
                } else {
                    if (v1_2 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v9_1 = ((String) v10_7.a);
                        kotlin.ResultKt.throwOnFailure(v12_2);
                    }
                }
            }
        } catch (Object v10_3) {
            IllegalStateException v11_3 = com.yunke.helper.script.Script.a.n();
            Object v10_4 = v10_3.getMessage();
            kotlinx.coroutines.NonCancellable v12_4 = new StringBuilder();
            v12_4.append("清理操作过程中发生异常: ");
            v12_4.append(v10_4);
            com.yunke.util.j.c(v11_3, v12_4.toString());
        }
        return v9_1;
    }

    public final String N()
    {
        return com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.j;
    }

    public final java.util.List O()
    {
        return com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.f;
    }

    public final java.util.List Q()
    {
        return com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.c;
    }

    public final String R()
    {
        return com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.h;
    }

    public final java.util.List S()
    {
        return com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.e;
    }

    public final Object S0(int p5, com.yunke.common.net.entity.TaskEntity p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$v v0_2;
        if (!(p7 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$v)) {
            v0_2 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$v(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$v) p7);
            Object v1_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$v) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$v) p7).c = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_0 = v0_2.c;
        if (!v2_0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            String v7_3 = this.k0(p6.getCondition());
            if (!v7_3.isEmpty()) {
                v0_2.c = 1;
                v7_1 = this.L(v7_3, p6, p5, v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            } else {
                String v5_1 = p6.getCondition();
                StringBuilder v6_2 = new StringBuilder();
                v6_2.append("没有标签内容");
                v6_2.append(v5_1);
                return v6_2.toString();
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        return ((String) v7_1);
    }

    public final java.util.List U(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskKey");
        if (!android.text.TextUtils.isEmpty(p6)) {
            String v0_14 = com.yunke.common.utils.b0.h("key_all_grow_only_send_massage_cache", "");
            if (!android.text.TextUtils.isEmpty(v0_14)) {
                new java.util.HashMap();
                String v0_2 = new com.google.gson.Gson().fromJson(v0_14, new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$getSendPersonCache$1().getType());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "Gson().fromJson(string, …g?, String?>?>() {}.type)");
                String v0_5 = ((String) ((java.util.Map) v0_2).get(p6));
                if (!android.text.TextUtils.isEmpty(v0_5)) {
                    String v0_9 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_5, com.yunke.common.net.entity.OperationCacheEntity)).getmSendList();
                    if ((v0_9 != null) && (!v0_9.isEmpty())) {
                        String v1_13 = com.yunke.helper.script.Script.a.n();
                        String v2_5 = v0_9.size();
                        StringBuilder v3_1 = new StringBuilder();
                        v3_1.append("getSendPersonCache: 从缓存中读取到");
                        v3_1.append(v2_5);
                        v3_1.append("个已发送人员，taskKey=");
                        v3_1.append(p6);
                        com.yunke.util.j.a(v1_13, v3_1.toString());
                        return v0_9;
                    }
                }
                String v0_11 = com.yunke.helper.script.Script.a.n();
                String v1_10 = new StringBuilder();
                v1_10.append("getSendPersonCache: taskKey=");
                v1_10.append(p6);
                v1_10.append("在缓存中不存在或列表为空");
                com.yunke.util.j.a(v0_11, v1_10.toString());
                return kotlin.collections.CollectionsKt.emptyList();
            } else {
                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getSendPersonCache: 缓存为空，返回空列表");
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getSendPersonCache: taskKey为空，返回空列表");
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final Object U0(com.yunke.repository.db.table.AppInstanceModel p29, kotlin.coroutines.Continuation p30)
    {
        StringBuilder v1_1;
        if (!(p30 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$w)) {
            v1_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$w(this, p30);
        } else {
            v1_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$w) p30);
            com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v2_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$w) p30).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$w) p30).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.repository.model.ScreenQueryRegion v6_0 = v1_1;
        String v3_4;
        String v0_11 = v6_0.b;
        StringBuilder v1_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.d) {
            case 0:
                String v0_19;
                kotlin.ResultKt.throwOnFailure(v0_11);
                if (p29 == null) {
                    v0_19 = 0;
                } else {
                    v0_19 = p29.getIndex();
                }
                int v4_4 = v0_19;
                v6_0.d = 1;
                v0_11 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v4_4, 0, v6_0, 2, 0);
                if (v0_11 != v1_7) {
                    if (((Boolean) v0_11).booleanValue()) {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入首页");
                        String v3_11 = com.yunke.rpa.api.By.a.y(com.yunke.helper.accessibility.n.n0(1));
                        if (v3_11 == null) {
                            String v0_31 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录");
                            v6_0.d = 3;
                            v0_11 = v0_31.l0(1000, v6_0);
                            if (v0_11 != v1_7) {
                                v3_4 = ((com.yunke.rpa.uni.UiObject) v0_11);
                                if (v3_4 == null) {
                                    String v0_1 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "通讯录", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2097114, 0);
                                    if (android.text.TextUtils.isEmpty(v0_1)) {
                                        return "";
                                    } else {
                                        StringBuilder v1_4 = new StringBuilder();
                                        v1_4.append("没找到通讯录");
                                        v1_4.append(v0_1);
                                        return v1_4.toString();
                                    }
                                } else {
                                    v6_0.a = v3_4;
                                    v6_0.d = 4;
                                    if (com.yunke.rpa.uni.UiObject.B(v3_4, 0, 0, v6_0, 3, 0) != v1_7) {
                                        v6_0.a = v3_4;
                                        v6_0.d = 5;
                                        if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(300, v6_0) != v1_7) {
                                            v6_0.a = 0;
                                            v6_0.d = 6;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_4, 0, 0, v6_0, 3, 0) != v1_7) {
                                                v6_0.d = 7;
                                                if (com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript.a.d0(1000, v6_0) != v1_7) {
                                                    return "";
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                            v6_0.d = 2;
                            if (com.yunke.rpa.uni.UiObject.B(v3_11, 0, 0, v6_0, 3, 0) != v1_7) {
                            } else {
                            }
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                        return "没有找到主页面";
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 4:
                v3_4 = ((com.yunke.rpa.uni.UiObject) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 5:
                v3_4 = ((com.yunke.rpa.uni.UiObject) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_11);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_11);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_7;
    }

    public final java.util.List V()
    {
        return com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.d;
    }

    public final boolean Y()
    {
        return com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg.g;
    }

    public final Object e0(boolean p33, kotlin.coroutines.Continuation p34)
    {
        String v2_1;
        if (!(p34 instanceof com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$j)) {
            v2_1 = new com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$j(this, p34);
        } else {
            v2_1 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$j) p34);
            Object v3_2 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$j) p34).d;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg$j) p34).d = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v4_7;
        com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg v4_3;
        Boolean v1_17 = v2_1.b;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_17);
                if (!p33) {
                    if (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.LauncherUI")) {
                        v2_1.a = this;
                        v2_1.d = 9;
                        v1_17 = this.j0(v2_1);
                        if (v1_17 != v3_1) {
                            v4_7 = this;
                            if (!((Boolean) v1_17).booleanValue()) {
                                Boolean v1_61 = com.yunke.helper.script.aiimg.ByAi.findTextBase$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, "需要点击“我”按钮，然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, 2094938, 0);
                                if ((v1_61 != null) && (v1_61.length() != 0)) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                } else {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "top主页面");
                                v2_1.a = v4_7;
                                v2_1.d = 10;
                                if (v4_7.u0(v2_1) != v3_1) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "top滑动1");
                                    v2_1.a = v4_7;
                                    v2_1.d = 11;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                        v2_1.a = v4_7;
                                        v2_1.d = 12;
                                        if (v4_7.u0(v2_1) != v3_1) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "top滑动2");
                                            v2_1.a = v4_7;
                                            v2_1.d = 13;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                v2_1.a = 0;
                                                v2_1.d = 14;
                                                if (v4_7.u0(v2_1) != v3_1) {
                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "top滑动3");
                                                    v2_1.d = 15;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                    } else {
                                                        return v3_1;
                                                    }
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            return v3_1;
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            }
                        } else {
                            return v3_1;
                        }
                    } else {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "主页面");
                        v2_1.a = this;
                        v2_1.d = 3;
                        if (this.u0(v2_1) != v3_1) {
                            v4_3 = this;
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滑动1");
                            v2_1.a = v4_3;
                            v2_1.d = 4;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                v2_1.a = v4_3;
                                v2_1.d = 5;
                                if (v4_3.u0(v2_1) != v3_1) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滑动2");
                                    v2_1.a = v4_3;
                                    v2_1.d = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                        v2_1.a = 0;
                                        v2_1.d = 7;
                                        if (v4_3.u0(v2_1) != v3_1) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滑动3");
                                            v2_1.d = 8;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            } else {
                                                return v3_1;
                                            }
                                        } else {
                                            return v3_1;
                                        }
                                    } else {
                                        return v3_1;
                                    }
                                } else {
                                    return v3_1;
                                }
                            } else {
                                return v3_1;
                            }
                        } else {
                            return v3_1;
                        }
                    }
                } else {
                    v2_1.d = 1;
                    if (this.u0(v2_1) != v3_1) {
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "滑动");
                        v2_1.d = 2;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                        } else {
                            return v3_1;
                        }
                    } else {
                        return v3_1;
                    }
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 3:
                v4_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 4:
                v4_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 5:
                v4_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 6:
                v4_3 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_17);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            case 9:
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 10:
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 11:
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 12:
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 13:
                v4_7 = ((com.yunke.helper.script.sendMsg.WechatSendGrowToOnlyMsg) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_17);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_17);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }
}
