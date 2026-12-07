package com.yunke.helper.script.whatsApp;
public final class WhatsAppGetNewNotificationScript {
    public static final com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript a;
    private static java.util.List b;
    private static com.yunke.repository.model.TiktokSendActionModel c;
    private static boolean d;
    public static final int e;

    static WhatsAppGetNewNotificationScript()
    {
        com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.a = new com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript();
        com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.b = new java.util.ArrayList();
        com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.e = 8;
        return;
    }

    private WhatsAppGetNewNotificationScript()
    {
        return;
    }

    private final void a(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p5, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p6)
    {
        int v0_0 = p5.getUnreads();
        if ((v0_0 == 0) || (!v0_0.isEmpty())) {
            int v0_4 = v0_0.iterator();
            while (v0_4.hasNext()) {
                boolean v1_1 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v0_4.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getContent(), p6.getContent())) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getTime(), p6.getTime()))) {
                    return;
                }
            }
        }
        int v0_2 = com.yunke.helper.script.Script.a.n();
        boolean v1_4 = p6.getContent();
        String v2_4 = new StringBuilder();
        v2_4.append("-----addComment---");
        v2_4.append(v1_4);
        com.yunke.util.j.c(v0_2, v2_4.toString());
        p5.getUnreads().add(0, p6);
        return;
    }

    private final void b(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p5)
    {
        java.util.List v0_0 = com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.b;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.List v0_4 = v0_0.iterator();
            while (v0_4.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v0_4.next()).getThirdFriendId(), p5.getThirdFriendId())) {
                    return;
                }
            }
        }
        java.util.List v0_2 = com.yunke.helper.script.Script.a.n();
        boolean v1_4 = p5.getThirdFriendId();
        String v2_2 = new StringBuilder();
        v2_2.append("-----addHistoryModel---");
        v2_2.append(v1_4);
        com.yunke.util.j.c(v0_2, v2_2.toString());
        com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.b.add(p5);
        return;
    }

    public static synthetic int d(com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript p0, android.graphics.Rect p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.c(p1, p2);
    }

    private final boolean m()
    {
        if (!com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.b.isEmpty()) {
            com.yunke.helper.autoTask.AiTaskAutoUtil v2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.b.size() >= v2.h0()) {
                boolean v0_2 = new java.util.ArrayList();
                v0_2.addAll(com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.b);
                com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.b.clear();
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, v0_2, 0, 2, 0);
                com.yunke.rpa.api.By.a.P0(5000);
                boolean v0_6 = v2.E1("message_reply_whatsapp");
                if (v0_6) {
                    com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.d = 1;
                }
                return v0_6;
            }
        }
        return 0;
    }

    public static synthetic Object p(com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.o(p1, p2);
    }

    public final int c(android.graphics.Rect p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rect");
        int v4_4 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("Button").h(0, (p4.top - p5), com.blankj.utilcode.util.g1.i(), (p4.bottom + p5)), 0, 1, 0);
        if (v4_4 == 0) {
            return 0;
        } else {
            return v4_4.size();
        }
    }

    public final Object e(int p33, kotlin.coroutines.Continuation p34)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v3 = p33;
        int v4_0 = -1;
        String v5 = 0;
        while (v3 > 0) {
            boolean v6_0 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
            if ((v6_0) && (v6_0.getChildCount() != 0)) {
                int v7_2 = (v6_0.getChildCount() - 1);
                while ((-1 < v7_2) && (v3 != 0)) {
                    String v9_10 = com.yunke.helper.accessibility.n.N(v6_0.getChild(v7_2), com.yunke.helper.script.util.WhatsAppUtil.a.c());
                    if (v9_10 != null) {
                        String v10_18;
                        if (com.yunke.rpa.uni.util.AccessibilityNodeInfoHelper.a.a(v9_10).left >= 100) {
                            v10_18 = 0;
                        } else {
                            v10_18 = 1;
                        }
                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v13_2;
                        String v11_7 = com.yunke.helper.script.Script.a;
                        String v12_3 = v11_7.n();
                        if (v10_18 == null) {
                            v13_2 = "自己";
                        } else {
                            v13_2 = "客户";
                        }
                        int v14_2 = new StringBuilder();
                        v14_2.append("-----当前消息是---");
                        v14_2.append(v13_2);
                        v14_2.append(" 发的");
                        com.yunke.util.j.c(v12_3, v14_2.toString());
                        if (v10_18 == null) {
                            break;
                        }
                        String v9_11 = com.yunke.helper.accessibility.n.F(v9_10, "android.widget.TextView");
                        if (v9_11.size() < 2) {
                            com.yunke.util.j.c(v11_7.n(), "--当前消息太少--");
                        } else {
                            String v10_4;
                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v13_1 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                            String v10_3 = ((android.view.accessibility.AccessibilityNodeInfo) v9_11.get(0)).getText();
                            String v11_0 = 0;
                            if (v10_3 == null) {
                                v10_4 = 0;
                            } else {
                                v10_4 = v10_3.toString();
                            }
                            String v12_0 = "";
                            if (v10_4 == null) {
                                v10_4 = "";
                            }
                            v13_1.setContent(v10_4);
                            String v9_2 = ((android.view.accessibility.AccessibilityNodeInfo) v9_11.get(1)).getText();
                            if (v9_2 != null) {
                                v11_0 = v9_2.toString();
                            }
                            if (v11_0 != null) {
                                v12_0 = v11_0;
                            }
                            v13_1.setTime(v12_0);
                            if (!v0_1.isEmpty()) {
                                String v9_4 = v0_1.iterator();
                                while (v9_4.hasNext()) {
                                    String v10_7 = ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v9_4.next());
                                    if ((kotlin.jvm.internal.Intrinsics.areEqual(v10_7.getContent(), v13_1.getContent())) && (kotlin.jvm.internal.Intrinsics.areEqual(v10_7.getTime(), v13_1.getTime()))) {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--当前消息重复，不去添加--");
                                        v7_2--;
                                    }
                                }
                            }
                            v0_1.add(v13_1);
                            v3--;
                            String v9_8 = com.yunke.helper.script.Script.a.n();
                            String v10_11 = v0_1.size();
                            String v11_5 = new StringBuilder();
                            v11_5.append("--modelList.add--size---");
                            v11_5.append(v10_11);
                            com.yunke.util.j.c(v9_8, v11_5.toString());
                        }
                    }
                }
                if (v4_0 != v0_1.size()) {
                    v5 = 0;
                } else {
                    v5++;
                    int v4_2 = com.yunke.helper.script.Script.a.n();
                    int v7_5 = new StringBuilder();
                    v7_5.append("---没有新数据，连续无新增次数：");
                    v7_5.append(v5);
                    v7_5.append("---");
                    com.yunke.util.j.c(v4_2, v7_5.toString());
                }
                v4_0 = v0_1.size();
                if (v5 < 3) {
                    if (!com.yunke.helper.accessibility.n.F1(v6_0)) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---无法继续滑动，终止获取---");
                        return v0_1;
                    }
                } else {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---连续3次无新增数据，终止获取---");
                    return v0_1;
                }
            } else {
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---ListView 未找到，终止获取---");
                break;
            }
        }
        return v0_1;
    }

    public final Object f(kotlin.coroutines.Continuation p19)
    {
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$a)) {
            v1_1 = new com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$a(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$a) p19);
            String v2_30 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$a) p19).g;
            if ((v2_30 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$a) p19).g = (v2_30 - -2147483648);
            }
        }
        int v6_0 = v1_1;
        android.graphics.Rect v14_4;
        String v0_26;
        android.graphics.Rect v8_5;
        String v3_9;
        String v2_14;
        String v3_28;
        String v3_10;
        String v1_13;
        android.graphics.Rect v15_2;
        String v3_13;
        android.graphics.Rect v8_9;
        android.graphics.Rect v16;
        int v12_1;
        StringBuilder v4_2;
        String v3_35;
        String v5_11;
        android.graphics.Rect v13_0;
        String v0_2;
        StringBuilder v4_24;
        int v6_2;
        String v3_21;
        String v0_3 = v6_0.e;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v6_0.g = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v1_2) {
                    StringBuilder v4_1 = com.yunke.rpa.api.By.a.q("ImageView").v(com.yunke.helper.script.util.WhatsAppUtil.a.r());
                    v6_0.g = 2;
                    v16 = "";
                    v4_2 = v4_1.l0(2000, v6_0);
                    if (v4_2 != v1_2) {
                        StringBuilder v4_3 = ((com.yunke.rpa.uni.UiObject) v4_2);
                        if (v4_3 != null) {
                            String v5_2 = com.yunke.helper.script.Script.a;
                            com.yunke.util.j.c(v5_2.n(), "----啦啦啦1111-----");
                            StringBuilder v4_4 = v4_3.l();
                            StringBuilder v4_8 = com.yunke.rpa.api.By.a.n(0, v4_4.top, v4_4.left, v4_4.bottom).m("TextView").P(-1);
                            if (v4_8 != null) {
                                com.yunke.util.j.c(v5_2.n(), "----姓名查找成功-----");
                                v6_0.g = 3;
                                v0_2 = 0;
                                v14_4 = 1000;
                                if (com.yunke.rpa.uni.UiObject.B(v4_8, 0, 0, v6_0, 2, 0) != v1_2) {
                                    v6_0.g = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(v14_4, v6_0) != v1_2) {
                                        com.yunke.rpa.api.By.a.F0();
                                        v6_0.g = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(v14_4, v6_0) != v1_2) {
                                            String v3_8 = com.yunke.rpa.api.By.a.z(com.yunke.helper.script.util.WhatsAppUtil.a.E());
                                            v6_0.g = 6;
                                            v3_9 = v3_8.l0(v14_4, v6_0);
                                            if (v3_9 != v1_2) {
                                                v3_10 = ((com.yunke.rpa.uni.UiObject) v3_9);
                                                if (v3_10 != null) {
                                                    if (v3_10 == null) {
                                                        v13_0 = v16;
                                                        String v1_3 = com.yunke.helper.script.Script.a;
                                                        com.yunke.util.j.c(v1_3.n(), "查找头像失败---");
                                                        String v0_5 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("ImageView"), 0, 1, 0);
                                                        if (v0_5 == null) {
                                                        } else {
                                                            String v1_4 = v1_3.n();
                                                            String v2_3 = v0_5.size();
                                                            String v3_19 = new StringBuilder();
                                                            v3_19.append("list---");
                                                            v3_19.append(v2_3);
                                                            com.yunke.util.j.c(v1_4, v3_19.toString());
                                                            String v0_6 = v0_5.iterator();
                                                            while (v0_6.hasNext()) {
                                                                String v1_7 = ((com.yunke.rpa.uni.UiObject) v0_6.next());
                                                                String v2_6 = com.yunke.helper.script.Script.a.n();
                                                                String v3_20 = v1_7.getViewIdResourceName();
                                                                String v1_8 = v1_7.F();
                                                                if (v1_8 == null) {
                                                                    v1_8 = "desc为空";
                                                                }
                                                                StringBuilder v4_20 = new StringBuilder();
                                                                v4_20.append("uiObject---");
                                                                v4_20.append(v3_20);
                                                                v4_20.append("---");
                                                                v4_20.append(v1_8);
                                                                com.yunke.util.j.c(v2_6, v4_20.toString());
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---查找头像成功--");
                                                        v4_24 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                        String v5_10 = com.yunke.rpa.api.By.a.z(com.yunke.helper.script.util.WhatsAppUtil.a.J()).m("Button");
                                                        v6_0.a = v4_24;
                                                        v6_0.b = v3_10;
                                                        v6_0.c = v4_24;
                                                        v6_0.g = 8;
                                                        v5_11 = v5_10.l0(v14_4, v6_0);
                                                        if (v5_11 != v1_2) {
                                                            v8_5 = v3_10;
                                                            v3_21 = v4_24;
                                                            v3_21.element = v5_11;
                                                            if (v4_24.element != null) {
                                                                v12_1 = v4_24;
                                                                if (v12_1.element == null) {
                                                                    v13_0 = v16;
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "没有找到关键Button");
                                                                } else {
                                                                    String v3_30 = com.yunke.helper.script.Script.a;
                                                                    StringBuilder v4_26 = v3_30.n();
                                                                    String v5_18 = ((com.yunke.rpa.uni.UiObject) v12_1.element).F();
                                                                    int v7_6 = new StringBuilder();
                                                                    v7_6.append("---buttonObject.desc()--");
                                                                    v7_6.append(v5_18);
                                                                    com.yunke.util.j.c(v4_26, v7_6.toString());
                                                                    android.graphics.Rect v14_7 = v8_5.l();
                                                                    v15_2 = ((com.yunke.rpa.uni.UiObject) v12_1.element).l();
                                                                    StringBuilder v4_30 = new kotlin.jvm.internal.Ref$IntRef();
                                                                    String v5_20 = com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.a;
                                                                    String v2_7 = com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.d(v5_20, v15_2, 0, 2, v0_2);
                                                                    v4_30.element = v2_7;
                                                                    if (v2_7 < 3) {
                                                                        String v2_8 = v3_30.n();
                                                                        int v7_9 = v4_30.element;
                                                                        String v0_10 = new StringBuilder();
                                                                        v0_10.append("----getBottomViewCount--1111---");
                                                                        v0_10.append(v7_9);
                                                                        com.yunke.util.j.c(v2_8, v0_10.toString());
                                                                        v4_30.element = v5_20.c(v15_2, 20);
                                                                    }
                                                                    String v0_14 = v3_30.n();
                                                                    String v2_9 = v4_30.element;
                                                                    String v5_22 = new StringBuilder();
                                                                    v5_22.append("----getBottomViewCount--2222---");
                                                                    v5_22.append(v2_9);
                                                                    com.yunke.util.j.c(v0_14, v5_22.toString());
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(String.valueOf(((com.yunke.rpa.uni.UiObject) v12_1.element).F()), com.yunke.helper.script.util.WhatsAppUtil.a.M())) {
                                                                        com.yunke.util.j.c(v3_30.n(), "---当前不是商业账户，去查看数量是否正确");
                                                                        if (v4_30.element < 3) {
                                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("当前不是好友类型，不去获取");
                                                                            String v0_47 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("Button"), 0, 1, 0);
                                                                            if (v0_47 != null) {
                                                                                String v1_26 = v3_30.n();
                                                                                String v2_36 = v0_47.size();
                                                                                String v3_48 = new StringBuilder();
                                                                                v3_48.append("ButtonList---");
                                                                                v3_48.append(v2_36);
                                                                                com.yunke.util.j.c(v1_26, v3_48.toString());
                                                                                String v0_48 = v0_47.iterator();
                                                                                while (v0_48.hasNext()) {
                                                                                    String v1_29 = ((com.yunke.rpa.uni.UiObject) v0_48.next());
                                                                                    String v2_39 = com.yunke.helper.script.Script.a.n();
                                                                                    String v3_49 = v1_29.getViewIdResourceName();
                                                                                    String v1_30 = v1_29.F();
                                                                                    if (v1_30 == null) {
                                                                                        v1_30 = "desc为空";
                                                                                    }
                                                                                    StringBuilder v4_42 = new StringBuilder();
                                                                                    v4_42.append("Button--uiObject---");
                                                                                    v4_42.append(v3_49);
                                                                                    v4_42.append("---");
                                                                                    v4_42.append(v1_30);
                                                                                    com.yunke.util.j.c(v2_39, v4_42.toString());
                                                                                }
                                                                            }
                                                                            return new kotlin.Pair(v16, v16);
                                                                        }
                                                                    }
                                                                    v13_0 = v16;
                                                                    v2_14 = 1;
                                                                    String v3_34 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                                                                    v6_0.a = v12_1;
                                                                    v6_0.b = v14_7;
                                                                    v6_0.c = v15_2;
                                                                    v6_0.d = v4_30;
                                                                    v6_0.g = 10;
                                                                    String v9_1 = v4_30;
                                                                    v0_26 = 0;
                                                                    v3_35 = com.yunke.rpa.uni.BySelector.m0(v3_34, 0, v6_0, 1, 0);
                                                                    if (v3_35 != v1_2) {
                                                                        v1_13 = v9_1;
                                                                        v6_2 = v12_1;
                                                                        v8_9 = v14_7;
                                                                        if (((com.yunke.rpa.uni.UiObject) v3_35) != null) {
                                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前还有输入框---");
                                                                        }
                                                                        String v3_43 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("TextView").h(v0_26, v8_9.bottom, com.blankj.utilcode.util.g1.i(), v15_2.top).w0(v2_14), v0_26, v2_14, 0);
                                                                        if (v3_43 == null) {
                                                                        } else {
                                                                            StringBuilder v4_35 = v3_43.iterator();
                                                                            while (v4_35.hasNext()) {
                                                                                String v5_26 = ((com.yunke.rpa.uni.UiObject) v4_35.next());
                                                                                int v7_17 = com.yunke.helper.script.Script.a.n();
                                                                                String v5_27 = v5_26.getText();
                                                                                android.graphics.Rect v8_14 = new StringBuilder();
                                                                                v8_14.append("---tv----");
                                                                                v8_14.append(v5_27);
                                                                                com.yunke.util.j.c(v7_17, v8_14.toString());
                                                                            }
                                                                            if (v3_43.size() < 2) {
                                                                                String v1_14 = com.yunke.helper.script.Script.a;
                                                                                com.yunke.util.j.c(v1_14.n(), "获取到的数组不足2---");
                                                                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.rpa.uni.UiObject) v6_2.element).F(), com.yunke.helper.script.util.WhatsAppUtil.a.M())) || (v3_43.isEmpty())) {
                                                                                } else {
                                                                                    com.yunke.util.j.c(v1_14.n(), "share---000---");
                                                                                    return new kotlin.Pair(String.valueOf(((com.yunke.rpa.uni.UiObject) v3_43.get(v0_26)).getText()), String.valueOf(((com.yunke.rpa.uni.UiObject) v3_43.get(v0_26)).getText()));
                                                                                }
                                                                            } else {
                                                                                if (v1_13.element > 3) {
                                                                                    return new kotlin.Pair(String.valueOf(((com.yunke.rpa.uni.UiObject) v3_43.get(v0_26)).getText()), String.valueOf(((com.yunke.rpa.uni.UiObject) v3_43.get(v0_26)).getText()));
                                                                                } else {
                                                                                    return new kotlin.Pair(String.valueOf(((com.yunke.rpa.uni.UiObject) v3_43.get(v0_26)).getText()), String.valueOf(((com.yunke.rpa.uni.UiObject) v3_43.get(v2_14)).getText()));
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        return v1_2;
                                                                    }
                                                                }
                                                            } else {
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前可能是商业账户--");
                                                                String v3_27 = com.yunke.rpa.api.By.a.z(com.yunke.helper.script.util.WhatsAppUtil.a.M()).m("Button");
                                                                v6_0.a = v4_24;
                                                                v6_0.b = v8_5;
                                                                v6_0.c = v4_24;
                                                                v6_0.g = 9;
                                                                v3_28 = v3_27.l0(v14_4, v6_0);
                                                                if (v3_28 != v1_2) {
                                                                    v12_1 = v4_24;
                                                                    v4_24.element = v3_28;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    String v3_12 = com.yunke.rpa.api.By.a.z(com.yunke.helper.script.util.WhatsAppUtil.a.F());
                                                    v6_0.g = 7;
                                                    v3_13 = v3_12.l0(v14_4, v6_0);
                                                    if (v3_13 != v1_2) {
                                                        v3_10 = ((com.yunke.rpa.uni.UiObject) v3_13);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        v13_0 = v16;
                    } else {
                        return v1_2;
                    }
                } else {
                    return v1_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_3);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v4_2 = v0_3;
                v16 = "";
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v16 = "";
                v0_2 = 0;
                v14_4 = 1000;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v16 = "";
                v0_2 = 0;
                v14_4 = 1000;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v16 = "";
                v0_2 = 0;
                v14_4 = 1000;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v3_9 = v0_3;
                v16 = "";
                v0_2 = 0;
                v14_4 = 1000;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_3);
                v3_13 = v0_3;
                v16 = "";
                v0_2 = 0;
                v14_4 = 1000;
                break;
            case 8:
                v3_21 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v8_5 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                int v12_4 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v5_11 = v0_3;
                v4_24 = v12_4;
                v16 = "";
                v0_2 = 0;
                v14_4 = 1000;
                break;
            case 9:
                String v3_45 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.c);
                v8_5 = ((com.yunke.rpa.uni.UiObject) v6_0.b);
                v12_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v4_24 = v3_45;
                v16 = "";
                v3_28 = v0_3;
                v0_2 = 0;
                break;
            case 10:
                v1_13 = ((kotlin.jvm.internal.Ref$IntRef) v6_0.d);
                String v3_32 = ((android.graphics.Rect) v6_0.c);
                v8_9 = ((android.graphics.Rect) v6_0.b);
                v6_2 = ((kotlin.jvm.internal.Ref$ObjectRef) v6_0.a);
                kotlin.ResultKt.throwOnFailure(v0_3);
                v2_14 = 1;
                v13_0 = "";
                v15_2 = v3_32;
                v3_35 = v0_3;
                v0_26 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("好友信息获取失败");
        return new kotlin.Pair(v13_0, v13_0);
    }

    public final com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel g(String p23, String p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "id");
        com.yunke.repository.model.TiktokSendActionModel v4 = 0;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v3_0 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        v3_0.setType("message_reply_whatsapp");
        String v2_2 = com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.c;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
            v2_2 = 0;
        }
        v3_0.setThirdUserId(v2_2.getId());
        String v2_4 = com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.c;
        if (v2_4 != null) {
            v4 = v2_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
        }
        v3_0.setThirdUserNickName(v4.getName());
        v3_0.setThirdFriendId(p24);
        v3_0.setThirdFriendNickName(p23);
        return v3_0;
    }

    public final Object h(kotlin.coroutines.Continuation p11)
    {
        CharSequence v0_5;
        if (!(p11 instanceof com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$b)) {
            v0_5 = new com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$b(this, p11);
        } else {
            v0_5 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$b) p11);
            String v1_11 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$b) p11).d;
            if ((v1_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$b) p11).d = (v1_11 - -2147483648);
            }
        }
        CharSequence v0_6;
        int v4_0 = v0_5;
        Integer v11_10 = v4_0.b;
        CharSequence v0_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_8 = v4_0.d;
        int v9 = 1;
        if (v1_8 == null) {
            kotlin.ResultKt.throwOnFailure(v11_10);
            v4_0.d = 1;
            v11_10 = this.i(v4_0);
            if (v11_10 != v0_3) {
                String v1_10 = ((com.yunke.rpa.uni.UiObject) v11_10);
                if (v1_10 != null) {
                    Integer v11_14 = com.yunke.helper.script.Script.a.n();
                    int v2_1 = v1_10.F();
                    int v3_1 = new StringBuilder();
                    v3_1.append("---desc---");
                    v3_1.append(v2_1);
                    com.yunke.util.j.c(v11_14, v3_1.toString());
                    v4_0.a = v1_10;
                    v4_0.d = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_10, 0, 0, v4_0, 2, 0) != v0_3) {
                        v0_6 = v1_10;
                    } else {
                        return v0_3;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                }
            }
        } else {
            if (v1_8 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_10);
            } else {
                if (v1_8 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_6 = ((com.yunke.rpa.uni.UiObject) v4_0.a);
                    kotlin.ResultKt.throwOnFailure(v11_10);
                }
            }
        }
        Integer v11_19 = v0_6.F();
        if (v11_19 != null) {
            CharSequence v0_9 = v11_19.toString();
            if (v0_9 != null) {
                Integer v11_21 = kotlin.text.StringsKt.split$default(v0_9, new String[] {","}), 0, 0, 6, 0);
                CharSequence v0_12 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_21, 10));
                Integer v11_22 = v11_21.iterator();
                while (v11_22.hasNext()) {
                    v0_12.add(kotlin.text.StringsKt.trim(((String) v11_22.next())).toString());
                }
                if ((v0_12.size() <= 1) || ((((CharSequence) v0_12.get(1)).length() <= 0) || (!kotlin.text.StringsKt.contains$default(((CharSequence) v0_12.get(1)), com.yunke.helper.script.util.WhatsAppUtil.a.z(), 0, 2, 0)))) {
                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                } else {
                    Integer v11_7 = kotlin.text.Regex.find$default(new kotlin.text.Regex("(\\d+)"), ((CharSequence) v0_12.get(1)), 0, 2, 0);
                    if (v11_7 != null) {
                        Integer v11_8 = v11_7.getValue();
                        if (v11_8 != null) {
                            Integer v11_9 = kotlin.text.StringsKt.toIntOrNull(v11_8);
                            if (v11_9 != null) {
                                v9 = v11_9.intValue();
                            }
                        }
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(v9);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
    }

    public final Object i(kotlin.coroutines.Continuation p8)
    {
        String v0_3;
        if (!(p8 instanceof com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$c)) {
            v0_3 = new com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$c(this, p8);
        } else {
            v0_3 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$c) p8);
            Object v1_2 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$c) p8).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$c) p8).e = (v1_2 - -2147483648);
            }
        }
        int v4;
        int v2_1;
        Object v8_1 = v0_3.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v2_1 = 0;
            v4 = 3;
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v2_1 = v0_3.b;
                v4 = v0_3.a;
                kotlin.ResultKt.throwOnFailure(v8_1);
                v2_1++;
            }
        }
        if (v2_1 >= v4) {
            return 0;
        } else {
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----开始获取getNewView---");
            Object v8_12 = com.yunke.rpa.api.By.a.A(com.yunke.helper.script.util.WhatsAppUtil.a.z()).m("android.widget.FrameLayout").w0(1).P(-1);
            if (v8_12 == null) {
                v0_3.a = v4;
                v0_3.b = v2_1;
                v0_3.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_3) != v1_1) {
                } else {
                    return v1_1;
                }
            } else {
                return v8_12;
            }
        }
    }

    public final Object j(kotlin.coroutines.Continuation p24)
    {
        String v1_1;
        com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript v2_0;
        if (!(p24 instanceof com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$d)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$d(this, p24);
        } else {
            v1_1 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$d) p24);
            com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript v2_2 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$d) p24).h;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$d) p24).h = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        Object v15_0;
        String v14_0;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_52;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_16;
        void v5_6;
        Object v15_4;
        void v5_8;
        void v5_9;
        int v12_10;
        int v12_11;
        String v14_7;
        void v5_12;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_4;
        int v4_0;
        String v14_10;
        String v14_11;
        int v4_2;
        void v5_0;
        int v12_1;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_5 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v6_3 = 1000;
        int v8_0 = 2;
        long v9_0 = 500;
        switch (v1_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----getUnreadFriend--");
                v0_4 = new kotlin.jvm.internal.Ref$BooleanRef();
                v0_4.element = 1;
                v4_2 = v2_0;
                v5_6 = 0;
                if (v4_2.m()) {
                    v0_4.element = 0;
                }
                v1_1.a = v4_2;
                v1_1.b = v0_4;
                v1_1.e = v5_6;
                v1_1.h = 1;
                int v12_9 = com.yunke.helper.script.util.WhatsAppUtil.a.a(v1_1);
                if (v12_9 != v3_0) {
                    v5_0 = v0_4;
                    v0_5 = v12_9;
                    v12_1 = v4_2;
                    v4_0 = v5_6;
                    if (!((Boolean) v0_5).booleanValue()) {
                        v4_0++;
                        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_9 = com.yunke.helper.script.Script.a.n();
                        long v6_1 = new StringBuilder();
                        v6_1.append("----点击首页失败---finalCount---");
                        v6_1.append(v4_0);
                        com.yunke.util.j.c(v0_9, v6_1.toString());
                        v14_0 = v5_0;
                        v15_0 = v12_1;
                        v1_1.a = v15_0;
                        v1_1.b = v14_0;
                        v1_1.c = 0;
                        v1_1.d = 0;
                        v1_1.e = v4_0;
                        v1_1.h = 14;
                        if (com.yunke.helper.script.util.WhatsAppUtil.a.T(0, v1_1) != v3_0) {
                            v5_6 = v4_0;
                            v0_4 = v14_0;
                            v4_2 = v15_0;
                            if ((v0_4.element) && ((com.yunke.helper.script.Script.a.v()) && (v5_6 < 10))) {
                                v6_3 = 1000;
                                v8_0 = 2;
                                v9_0 = 500;
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入搜索界面成功，准备查找未读内容");
                        v1_1.a = v12_1;
                        v1_1.b = v5_0;
                        v1_1.e = v4_0;
                        v1_1.h = v8_0;
                        if (kotlinx.coroutines.DelayKt.delay(v9_0, v1_1) != v3_0) {
                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_15 = com.yunke.rpa.api.By.a.q("Button").n0(com.yunke.helper.script.util.WhatsAppUtil.a.N());
                            v1_1.a = v12_1;
                            v1_1.b = v5_0;
                            v1_1.e = v4_0;
                            v1_1.h = 3;
                            v0_5 = v0_15.l0(v6_3, v1_1);
                            if (v0_5 != v3_0) {
                                com.yunke.rpa.uni.UiObject v16_1 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                if (v16_1 == null) {
                                    v0_16 = 0;
                                    if (v0_16 == null) {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "未找到未读按钮");
                                        v5_0.element = 0;
                                    }
                                    v1_1.a = v12_1;
                                    v1_1.b = v5_0;
                                    v1_1.e = v4_0;
                                    v1_1.h = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(v6_3, v1_1) != v3_0) {
                                        v1_1.a = v12_1;
                                        v1_1.b = v5_0;
                                        v1_1.e = v4_0;
                                        v1_1.h = 6;
                                        v0_5 = v12_1.k(v1_1);
                                        if (v0_5 != v3_0) {
                                            v14_7 = v12_1;
                                            v12_10 = v5_0;
                                            v5_8 = ((kotlin.Pair) v0_5);
                                            if ((v5_8.getFirst() == null) || (((Number) v5_8.getSecond()).intValue() <= 0)) {
                                                String v19_1 = v1_1;
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("没有新消息了，准备结束");
                                                v12_10.element = 0;
                                                v15_0 = v14_7;
                                                v1_1 = v19_1;
                                                v14_0 = v12_10;
                                            } else {
                                                com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_31 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                Object v15_1 = v5_8.getSecond();
                                                long v6_5 = new StringBuilder();
                                                v6_5.append("当前好友有--");
                                                v6_5.append(v15_1);
                                                v6_5.append("--条消息");
                                                v0_31.f(v6_5.toString());
                                                com.yunke.rpa.uni.UiObject v16_3 = ((com.yunke.rpa.uni.UiObject) v5_8.getFirst());
                                                if (v16_3 == null) {
                                                    v1_1.a = v14_7;
                                                    v1_1.b = v12_10;
                                                    v1_1.c = v5_8;
                                                    v1_1.e = v4_0;
                                                    v1_1.h = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(100, v1_1) != v3_0) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取好友信息");
                                                        v1_1.a = v14_7;
                                                        v1_1.b = v12_10;
                                                        v1_1.c = v5_8;
                                                        v1_1.e = v4_0;
                                                        v1_1.h = 9;
                                                        v0_5 = v14_7.f(v1_1);
                                                        if (v0_5 != v3_0) {
                                                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_40 = ((kotlin.Pair) v0_5);
                                                            com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, v8_0, 0);
                                                            v1_1.a = v14_7;
                                                            v1_1.b = v12_10;
                                                            v1_1.c = v5_8;
                                                            v1_1.d = v0_40;
                                                            v1_1.e = v4_0;
                                                            v1_1.h = 10;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                                v15_0 = v14_7;
                                                                v14_0 = v12_10;
                                                                v12_11 = v5_8;
                                                                v5_9 = v0_40;
                                                                if (android.text.TextUtils.isEmpty(((CharSequence) v5_9.getFirst()))) {
                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("----当前好友信息获取异常，放弃数据---");
                                                                } else {
                                                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_47 = com.yunke.helper.script.Script.a.n();
                                                                    long v6_13 = v5_9.getFirst();
                                                                    void v7_4 = v5_9.getSecond();
                                                                    int v8_2 = new StringBuilder();
                                                                    v8_2.append("----获取到的好友信息---");
                                                                    v8_2.append(v6_13);
                                                                    v8_2.append("----");
                                                                    v8_2.append(v7_4);
                                                                    com.yunke.util.j.c(v0_47, v8_2.toString());
                                                                    v1_1.a = v15_0;
                                                                    v1_1.b = v14_0;
                                                                    v1_1.c = v12_11;
                                                                    v1_1.d = v5_9;
                                                                    v1_1.e = v4_0;
                                                                    v1_1.h = 11;
                                                                    if (com.yunke.helper.script.util.WhatsAppUtil.V(com.yunke.helper.script.util.WhatsAppUtil.a, 0, v1_1, 1, 0) != v3_0) {
                                                                        v1_1.a = v15_0;
                                                                        v1_1.b = v14_0;
                                                                        v1_1.c = v12_11;
                                                                        v1_1.d = v5_9;
                                                                        v1_1.e = v4_0;
                                                                        v1_1.h = 12;
                                                                        if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v3_0) {
                                                                            v0_52 = v5_9;
                                                                            v5_12 = v15_0;
                                                                            v15_4 = v14_0;
                                                                            v14_11 = v12_11;
                                                                            int v8_4 = new kotlin.jvm.internal.Ref$ObjectRef();
                                                                            v8_4.element = v5_12.g(((String) v0_52.getFirst()), ((String) v0_52.getSecond()));
                                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备获取内容");
                                                                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_60 = ((Number) v14_11.getSecond()).intValue();
                                                                            v1_1.a = v5_12;
                                                                            v1_1.b = v15_4;
                                                                            v1_1.c = v8_4;
                                                                            v1_1.d = 0;
                                                                            v1_1.e = v4_0;
                                                                            v1_1.h = 13;
                                                                            v0_5 = v5_12.e(v0_60, v1_1);
                                                                            if (v0_5 != v3_0) {
                                                                                v14_10 = v8_4;
                                                                                com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_61 = ((java.util.List) v0_5);
                                                                                int v8_5 = com.yunke.helper.script.Script.a;
                                                                                long v9_7 = v8_5.n();
                                                                                String v10_1 = com.yunke.util.GsonUtils.a.d(v0_61);
                                                                                int v12_13 = new StringBuilder();
                                                                                v12_13.append("----获取到的内容---");
                                                                                v12_13.append(v10_1);
                                                                                com.yunke.util.j.c(v9_7, v12_13.toString());
                                                                                if (v0_61.isEmpty()) {
                                                                                    com.yunke.util.j.c(v8_5.n(), "数据过少----");
                                                                                } else {
                                                                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v0_63 = v0_61.iterator();
                                                                                    while (v0_63.hasNext()) {
                                                                                        com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.a.a(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v14_10.element), ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v0_63.next()));
                                                                                    }
                                                                                    if (((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v14_10.element).getUnreads().size() > 0) {
                                                                                        v5_12 = v5_12.b(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v14_10.element));
                                                                                    }
                                                                                }
                                                                                v14_0 = v15_4;
                                                                                v15_0 = v5_12;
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
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    v1_1.a = v14_7;
                                                    v1_1.b = v12_10;
                                                    v1_1.c = v5_8;
                                                    v1_1.e = v4_0;
                                                    v1_1.h = 7;
                                                    String v19_2 = v1_1;
                                                    if (com.yunke.rpa.uni.UiObject.B(v16_3, 0, 0, v19_2, 2, 0) != v3_0) {
                                                        v1_1 = v19_2;
                                                    } else {
                                                    }
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    v1_1.a = v12_1;
                                    v1_1.b = v5_0;
                                    v1_1.e = v4_0;
                                    v1_1.h = 4;
                                    String v19_0 = v1_1;
                                    if (com.yunke.rpa.uni.UiObject.B(v16_1, 0, 0, v19_0, 2, 0) != v3_0) {
                                        v1_1 = v19_0;
                                        v0_16 = kotlin.Unit.INSTANCE;
                                    } else {
                                    }
                                }
                            } else {
                            }
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                v4_0 = v1_1.e;
                v5_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v12_1 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 2:
                v4_0 = v1_1.e;
                v5_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v12_1 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 3:
                v4_0 = v1_1.e;
                v5_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v12_1 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 4:
                v4_0 = v1_1.e;
                v5_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v12_1 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 5:
                v4_0 = v1_1.e;
                v5_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v12_1 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 6:
                v4_0 = v1_1.e;
                v5_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v12_1 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 7:
                v4_0 = v1_1.e;
                v5_8 = ((kotlin.Pair) v1_1.c);
                v12_10 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v14_7 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 8:
                v4_0 = v1_1.e;
                v5_8 = ((kotlin.Pair) v1_1.c);
                v12_10 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v14_7 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 9:
                v4_0 = v1_1.e;
                v5_8 = ((kotlin.Pair) v1_1.c);
                v12_10 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v14_7 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 10:
                v4_0 = v1_1.e;
                v5_9 = ((kotlin.Pair) v1_1.d);
                v12_11 = ((kotlin.Pair) v1_1.c);
                v14_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v15_0 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 11:
                v4_0 = v1_1.e;
                v5_9 = ((kotlin.Pair) v1_1.d);
                v12_11 = ((kotlin.Pair) v1_1.c);
                v14_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v15_0 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 12:
                v4_0 = v1_1.e;
                void v5_14 = ((kotlin.Pair) v1_1.d);
                v14_11 = ((kotlin.Pair) v1_1.c);
                v15_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                int v12_15 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_52 = v5_14;
                v5_12 = v12_15;
                break;
            case 13:
                v4_0 = v1_1.e;
                v14_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v15_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v5_12 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            case 14:
                v4_0 = v1_1.e;
                v14_0 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v15_0 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object k(kotlin.coroutines.Continuation p17)
    {
        Integer v1_1;
        if (!(p17 instanceof com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$e)) {
            v1_1 = new com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$e(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$e) p17);
            com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript v2_2 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$e) p17).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$e) p17).c = (v2_2 - -2147483648);
            }
        }
        kotlin.Pair v0_1 = v1_1.a;
        Integer v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_0 = v1_1.c;
        if (v4_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----getUnreadMessage--");
            v1_1.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v3_0) {
                kotlin.Pair v0_9 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                v1_1.c = 2;
                v0_1 = v0_9.l0(1000, v1_1);
                if (v0_1 == v3_0) {
                    return v3_0;
                }
            }
        } else {
            if (v4_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v0_1);
                }
            }
        }
        kotlin.Pair v0_12 = ((com.yunke.rpa.uni.UiObject) v0_1);
        if (v0_12 != null) {
            int v4_4 = com.yunke.helper.script.Script.a.n();
            int v7_3 = v0_12.getChildCount();
            com.yunke.rpa.uni.UiObject v8_1 = new StringBuilder();
            v8_1.append("----列表child--");
            v8_1.append(v7_3);
            com.yunke.util.j.c(v4_4, v8_1.toString());
            int v4_6 = v0_12.getChildCount();
            int v7_0 = 0;
            while (v7_0 < v4_6) {
                com.yunke.rpa.uni.UiObject v8_2 = v0_12.o(v7_0);
                if (v8_2 != null) {
                    String v10_6 = com.yunke.helper.script.util.WhatsAppUtil.a;
                    Integer v9_17 = v8_2.N(com.yunke.rpa.api.By.a.A(v10_6.O()).w0(1));
                    if (v9_17 != null) {
                        Integer v9_3;
                        Integer v11_15 = v9_17.getText();
                        if ((v11_15 != null) && (v11_15.length() != 0)) {
                            String v10_0 = com.yunke.helper.script.Script.a.n();
                            Integer v11_0 = v9_17.getText();
                            String v12_1 = new StringBuilder();
                            v12_1.append("----count--text--");
                            v12_1.append(v11_0);
                            com.yunke.util.j.c(v10_0, v12_1.toString());
                            Integer v9_2 = kotlin.text.StringsKt.toIntOrNull(String.valueOf(v9_17.getText()));
                            if (v9_2 == null) {
                                v9_3 = 0;
                            } else {
                                v9_3 = v9_2.intValue();
                            }
                        } else {
                            Integer v11_2 = v10_6;
                            String v10_1 = v9_17.F();
                            String v12_3 = com.yunke.helper.script.Script.a.n();
                            Integer v9_4 = v9_17.F();
                            if (v9_4 == null) {
                                v9_4 = "";
                            }
                            StringBuilder v13_1 = v11_2.O();
                            char v14_1 = new StringBuilder();
                            v14_1.append("----count--desc--");
                            v14_1.append(v9_4);
                            v14_1.append("-------");
                            v14_1.append(v13_1);
                            com.yunke.util.j.c(v12_3, v14_1.toString());
                            if ((v10_1 == null) || ((v10_1.length() == 0) || (!kotlin.text.StringsKt.contains$default(v10_1, v11_2.O(), 0, 2, 0)))) {
                            } else {
                                String v10_2 = v10_1.substring(0, kotlin.text.StringsKt.lastIndexOf$default(v10_1, v11_2.O(), 0, 0, 6, 0));
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "this as java.lang.String…ing(startIndex, endIndex)");
                                Integer v11_7 = new StringBuilder();
                                String v12_5 = v10_2.length();
                                StringBuilder v13_3 = 0;
                                while (v13_3 < v12_5) {
                                    char v14_4 = ((char) v10_2.charAt(v13_3));
                                    if (Character.isDigit(((char) v14_4))) {
                                        v11_7.append(v14_4);
                                    }
                                    v13_3++;
                                }
                                Integer v11_10;
                                String v10_3 = v11_7.toString();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "filterTo(StringBuilder(), predicate).toString()");
                                Integer v11_9 = kotlin.text.StringsKt.toIntOrNull(v10_3);
                                if (v11_9 == null) {
                                    v11_10 = 0;
                                } else {
                                    v11_10 = v11_9.intValue();
                                }
                                String v12_7 = com.yunke.helper.script.Script.a.n();
                                StringBuilder v13_5 = new StringBuilder();
                                v13_5.append("----count--desc--");
                                v13_5.append(v10_3);
                                v13_5.append("--");
                                v13_5.append(v11_10);
                                v13_5.append("--");
                                com.yunke.util.j.c(v12_7, v13_5.toString());
                                v9_3 = v11_10;
                            }
                        }
                        String v10_5 = com.yunke.helper.script.Script.a.n();
                        Integer v11_12 = new StringBuilder();
                        v11_12.append("----当前用户有新消息---");
                        v11_12.append(v9_3);
                        com.yunke.util.j.c(v10_5, v11_12.toString());
                        if (v9_3 > null) {
                            return new kotlin.Pair(v8_2, kotlin.coroutines.jvm.internal.Boxing.boxInt(v9_3));
                        }
                    }
                }
                v7_0++;
            }
        }
        return new kotlin.Pair(0, kotlin.coroutines.jvm.internal.Boxing.boxInt(0));
    }

    public final boolean l()
    {
        return com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.d;
    }

    public final void n(boolean p1)
    {
        com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.d = p1;
        return;
    }

    public final Object o(com.yunke.repository.db.table.AppInstanceModel p14, kotlin.coroutines.Continuation p15)
    {
        java.util.List v0_4;
        if (!(p15 instanceof com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$f)) {
            v0_4 = new com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$f(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$f) p15);
            String v1_3 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$f) p15).f;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$f) p15).f = (v1_3 - -2147483648);
            }
        }
        String v14_1;
        String v2_7;
        String v2_4;
        int v3_4;
        int v15_3 = v0_4.d;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_4.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_3);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----准备开始获取私信---");
                com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.d = 0;
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WHATSAPP_GET_MSG");
                com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.b.clear();
                v0_4.a = this;
                v0_4.b = p14;
                v0_4.f = 1;
                if (kotlinx.coroutines.DelayKt.delay(500, v0_4) != v1_1) {
                    v2_7 = this;
                    int v15_26 = kotlinx.coroutines.Dispatchers.getMain();
                    com.yunke.repository.model.TiktokSendActionModel v7_10 = new com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript$g(0);
                    v0_4.a = v2_7;
                    v0_4.b = p14;
                    v0_4.f = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v15_26, v7_10, v0_4) != v1_1) {
                        v0_4.a = v2_7;
                        v0_4.b = p14;
                        v0_4.f = 3;
                        if (com.yunke.helper.script.util.WhatsAppUtil.a.R(v0_4) != v1_1) {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----当前已经到达WhatsApp，准备返回首页---");
                            v0_4.a = v2_7;
                            v0_4.b = p14;
                            v0_4.f = 4;
                            v15_3 = com.yunke.helper.script.util.WhatsAppUtil.a.T(1, v0_4);
                            if (v15_3 != v1_1) {
                                if (((Boolean) v15_3).booleanValue()) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在获取中，请勿操作");
                                    v0_4.a = v2_7;
                                    v0_4.b = p14;
                                    v0_4.f = 5;
                                    v15_3 = v2_7.h(v0_4);
                                    if (v15_3 != v1_1) {
                                        int v15_10 = ((Number) v15_3).intValue();
                                        int v3_2 = com.yunke.helper.script.Script.a.n();
                                        com.yunke.repository.model.TiktokSendActionModel v7_3 = new StringBuilder();
                                        v7_3.append("---获取到的数量--");
                                        v7_3.append(v15_10);
                                        com.yunke.util.j.c(v3_2, v7_3.toString());
                                        if (v15_10 <= 0) {
                                        } else {
                                            v0_4.a = v2_7;
                                            v0_4.b = p14;
                                            v0_4.f = 6;
                                            v15_3 = com.yunke.helper.script.util.WhatsAppUtil.a.s(v0_4);
                                            if (v15_3 != v1_1) {
                                                v3_4 = v2_7;
                                                int v15_12 = ((String) v15_3);
                                                com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                v0_4.a = v3_4;
                                                v0_4.b = p14;
                                                v0_4.c = v15_12;
                                                v0_4.f = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v0_4) != v1_1) {
                                                    v2_4 = p14;
                                                    v14_1 = v15_12;
                                                    if (!android.text.TextUtils.isEmpty(v14_1)) {
                                                        com.yunke.repository.model.TiktokSendActionModel v7_7 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
                                                        com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.c = v7_7;
                                                        v7_7.setId(v14_1);
                                                        int v15_14 = com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.c;
                                                        if (v15_14 == 0) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                            v15_14 = 0;
                                                        }
                                                        v15_14.setName(v14_1);
                                                        v0_4.a = v2_4;
                                                        v0_4.b = 0;
                                                        v0_4.c = 0;
                                                        v0_4.f = 8;
                                                        if (v3_4.j(v0_4) != v1_1) {
                                                            p14 = v2_4;
                                                            if (com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.b.isEmpty()) {
                                                            } else {
                                                                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.b, 0, 2, 0);
                                                            }
                                                        } else {
                                                            return v1_1;
                                                        }
                                                    } else {
                                                        return "获取个人信息失败";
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
                                    return "返回首页失败";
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
            case 1:
                p14 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_7 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 2:
                p14 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_7 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 3:
                p14 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_7 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 4:
                p14 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_7 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 5:
                p14 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_7 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 6:
                p14 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_7 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 7:
                v14_1 = ((String) v0_4.c);
                v2_4 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v3_4 = ((com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            case 8:
                p14 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v15_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.whatsApp.WhatsAppGetNewNotificationScript.d, "whatsapp", p14);
        return "";
    }
}
