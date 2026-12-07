package com.yunke.helper.script.privateMessag;
public final class AjkGetPrivateMessagesScript {
    public static final com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript a;
    private static java.util.List b;
    private static java.util.List c;
    private static boolean d;
    public static final int e;

    static AjkGetPrivateMessagesScript()
    {
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.a = new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript();
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.b = new java.util.ArrayList();
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.c = new java.util.ArrayList();
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.e = 8;
        return;
    }

    private AjkGetPrivateMessagesScript()
    {
        return;
    }

    private final void a(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p5, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p6)
    {
        int v0_0 = p5.getUnreads();
        if ((v0_0 == 0) || (!v0_0.isEmpty())) {
            int v0_4 = v0_0.iterator();
            while (v0_4.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v0_4.next()).getContent(), p6.getContent())) {
                    return;
                }
            }
        }
        int v0_2 = com.yunke.helper.script.Script.a.n();
        boolean v1_4 = p6.getContent();
        String v2_2 = new StringBuilder();
        v2_2.append("-----addComment---");
        v2_2.append(v1_4);
        com.yunke.util.j.c(v0_2, v2_2.toString());
        p5.getUnreads().add(0, p6);
        return;
    }

    private final void b(com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel p5)
    {
        java.util.List v0_0 = com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.c;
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
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.c.add(p5);
        return;
    }

    private final boolean n()
    {
        if (!com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.c.isEmpty()) {
            com.yunke.helper.autoTask.AiTaskAutoUtil v2 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
            if (com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.c.size() >= v2.h0()) {
                boolean v0_2 = new java.util.ArrayList();
                v0_2.addAll(com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.c);
                com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.c.clear();
                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, v0_2, 0, 2, 0);
                com.yunke.rpa.api.By.a.P0(5000);
                boolean v0_6 = v2.E1("message_reply_whatsapp");
                if (v0_6) {
                    com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.d = 1;
                }
                return v0_6;
            }
        }
        return 0;
    }

    public static synthetic Object q(com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.p(p1, p2);
    }

    public final Object c(kotlin.coroutines.Continuation p13)
    {
        String v0_3;
        if (!(p13 instanceof com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$a)) {
            v0_3 = new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$a(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$a) p13);
            String v1_5 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$a) p13).f;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$a) p13).f = (v1_5 - -2147483648);
            }
        }
        int v2_6;
        String v1_12;
        int v3_4;
        String v1_9;
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$a v4 = v0_3;
        Object v13_4 = v4.d;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v4.f;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v13_4);
            Object v13_6 = com.yunke.helper.accessibility.n.O("com.anjuke.android.newbroker:id/tagChoiceRecyclerView");
            if ((v13_6 != null) && (v13_6.getChildCount() > 2)) {
                Object v13_7 = v13_6.getChild(1);
                if (v13_7 != null) {
                    int v2_1;
                    String v1_4 = com.yunke.helper.script.Script.a.n();
                    if (com.yunke.helper.accessibility.n.N(v13_7, "com.anjuke.android.newbroker:id/tagSelectedLineTextView") == null) {
                        v2_1 = 0;
                    } else {
                        v2_1 = 1;
                    }
                    int v3_1 = new StringBuilder();
                    v3_1.append("--child()hhhhhhh--");
                    v3_1.append(v2_1);
                    com.yunke.util.j.c(v1_4, v3_1.toString());
                    String v1_7 = com.yunke.rpa.api.By.a.y(v13_7);
                    if (v1_7 != null) {
                        v4.a = v13_7;
                        v4.f = 1;
                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 2, 0) == v0_1) {
                            return v0_1;
                        }
                    }
                    v1_9 = v13_7;
                    v4.a = v1_9;
                    v4.f = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                        v3_4 = v1_9;
                        v2_6 = 3;
                        v1_12 = 0;
                        if (v1_12 < v2_6) {
                            long v5_1;
                            Object v13_13 = com.yunke.helper.script.Script.a.n();
                            if (com.yunke.helper.accessibility.n.N(v3_4, "com.anjuke.android.newbroker:id/tagSelectedLineTextView") == null) {
                                v5_1 = 0;
                            } else {
                                v5_1 = 1;
                            }
                            StringBuilder v6_1 = new StringBuilder();
                            v6_1.append("--child()hhhhhhh--222--");
                            v6_1.append(v5_1);
                            com.yunke.util.j.c(v13_13, v6_1.toString());
                            if (com.yunke.helper.accessibility.n.N(v3_4, "com.anjuke.android.newbroker:id/tagSelectedLineTextView") == null) {
                                v4.a = v3_4;
                                v4.b = v2_6;
                                v4.c = v1_12;
                                v4.f = 3;
                                if (kotlinx.coroutines.DelayKt.delay(3000, v4) == v0_1) {
                                    return v0_1;
                                } else {
                                    v1_12++;
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                v1_9 = ((android.view.accessibility.AccessibilityNodeInfo) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
            } else {
                if (v1_1 == 2) {
                    v1_9 = ((android.view.accessibility.AccessibilityNodeInfo) v4.a);
                    kotlin.ResultKt.throwOnFailure(v13_4);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_12 = v4.c;
                        v2_6 = v4.b;
                        v3_4 = ((android.view.accessibility.AccessibilityNodeInfo) v4.a);
                        kotlin.ResultKt.throwOnFailure(v13_4);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final Object d(String p9, kotlin.coroutines.Continuation p10)
    {
        Object v0_3;
        if (!(p10 instanceof com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$b)) {
            v0_3 = new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$b(this, p10);
        } else {
            v0_3 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$b) p10);
            com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$b) p10).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$b) p10).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$b v4 = v0_3;
        String v10_1 = v4.a;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        int v7 = 1;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v9_1 = com.yunke.rpa.api.By.a.q("TextView").n0(p9);
            v4.c = 1;
            v10_1 = v9_1.l0(1000, v4);
            if (v10_1 != v0_1) {
                com.yunke.rpa.uni.UiObject v1_4 = ((com.yunke.rpa.uni.UiObject) v10_1);
                if (v1_4 == null) {
                    v7 = 0;
                } else {
                    v4.c = 2;
                    if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v4, 2, 0) == v0_1) {
                        return v0_1;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7);
    }

    public final Object e(int p38, kotlin.coroutines.Continuation p39)
    {
        String v2_0;
        String v1_1;
        if (!(p39 instanceof com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$c)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$c(this, p39);
        } else {
            v1_1 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$c) p39);
            String v2_27 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$c) p39).h;
            if ((v2_27 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$c) p39).h = (v2_27 - -2147483648);
                v2_0 = this;
            }
        }
        String v0_4;
        java.util.List v10_0;
        int v9;
        kotlin.jvm.internal.Ref$IntRef v11_0;
        StringBuilder v4_4;
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript v12_0;
        String v0_11 = v1_1.f;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v4_0 = v1_1.h;
        String v7_0 = -1;
        StringBuilder v8_0 = 1;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_11);
            String v0_29 = new kotlin.jvm.internal.Ref$IntRef();
            v0_29.element = p38;
            v11_0 = v0_29;
            v12_0 = v2_0;
            v10_0 = new java.util.ArrayList();
            v9 = -1;
            v4_4 = 0;
            while (v11_0.element > 0) {
                v0_4 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
                if (v0_4 == null) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---ListView 未找到，重新获取---");
                    v1_1.a = v12_0;
                    v1_1.b = v11_0;
                    v1_1.c = v10_0;
                    v1_1.d = v9;
                    v1_1.e = v4_4;
                    v1_1.h = v8_0;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) == v3_0) {
                        return v3_0;
                    } else {
                        v0_4 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
                        if ((v0_4 != null) && (v0_4.getChildCount() != 0)) {
                            int v13_2 = (v0_4.getChildCount() - v8_0);
                            while (v7_0 < v13_2) {
                                kotlin.jvm.internal.Ref$ObjectRef v15_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                                int v39_1 = v7_0;
                                v15_1.element = "";
                                if ((v11_0.element == 0) || (v10_0.size() >= 5)) {
                                    int v38_2 = v0_4;
                                    int v17_2 = v1_1;
                                } else {
                                    int v17_0;
                                    String v7_1 = com.yunke.helper.script.Script.a;
                                    String v14_0 = v7_1.n();
                                    int v16_0 = v8_0;
                                    StringBuilder v8_2 = new StringBuilder();
                                    v8_2.append("---index--");
                                    v8_2.append(v13_2);
                                    com.yunke.util.j.c(v14_0, v8_2.toString());
                                    String v6_3 = v0_4.getChild(v13_2);
                                    StringBuilder v8_4 = com.yunke.helper.accessibility.n.N(v6_3, "com.anjuke.android.newbroker:id/right_head");
                                    String v14_1 = v7_1.n();
                                    if (v8_4 != null) {
                                        v17_0 = "自己";
                                    } else {
                                        v17_0 = "客户";
                                    }
                                    int v38_1 = v0_4;
                                    String v0_12 = v17_0;
                                    int v17_1 = v1_1;
                                    String v1_5 = new StringBuilder();
                                    v1_5.append("---当前是");
                                    v1_5.append(v0_12);
                                    v1_5.append("发的 ");
                                    com.yunke.util.j.c(v14_1, v1_5.toString());
                                    if (v8_4 == null) {
                                        String v0_17;
                                        if (com.yunke.helper.accessibility.n.U(v6_3, "android.widget.ImageView", "_head") == null) {
                                            v0_17 = 0;
                                        } else {
                                            String v0_21;
                                            com.yunke.util.j.c(v7_1.n(), "---当前Item头像正常--- ");
                                            String v0_20 = com.yunke.helper.accessibility.n.N(v6_3, "com.anjuke.android.newbroker:id/text_message");
                                            if (v0_20 == null) {
                                                v0_21 = 0;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_20, "findNodeInfosById(child,…iptUtil.AJK_TEXT_MESSAGE)");
                                                String v2_8 = v7_1.n();
                                                StringBuilder v8_5 = v0_20.getText();
                                                String v14_3 = new StringBuilder();
                                                v14_3.append("----message--");
                                                v14_3.append(v8_5);
                                                com.yunke.util.j.c(v2_8, v14_3.toString());
                                                String v1_9 = v0_20.getText();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "message.text");
                                                if (v1_9.length() > 0) {
                                                    v15_1.element = v0_20.getText().toString();
                                                }
                                                v0_21 = kotlin.Unit.INSTANCE;
                                            }
                                            if (v0_21 == null) {
                                                com.yunke.util.j.c(v7_1.n(), "---当前Item没有文本内容，下一个--- ");
                                            }
                                            String v1_15;
                                            String v0_26 = com.yunke.helper.accessibility.n.N(v6_3, "com.anjuke.android.newbroker:id/ll_housing_all");
                                            if (v0_26 == null) {
                                                v1_15 = 0;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_26, "findNodeInfosById(child,…ptUtil.AJK_CHATTING_CARD)");
                                                com.yunke.util.j.c(v7_1.n(), "----当前存在卡片----22222");
                                                String v0_28 = com.yunke.helper.accessibility.n.D(v0_26, "android.widget.TextView");
                                                if (v0_28 == null) {
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_28, "findNodeInfoListByClassN…android.widget.TextView\")");
                                                    String v2_11 = v0_28.size();
                                                    String v6_5 = new StringBuilder();
                                                    v6_5.append("---list---");
                                                    v6_5.append(v2_11);
                                                    com.yunke.util.LogUtils.a.c(v6_5.toString());
                                                    String v1_19 = new StringBuilder();
                                                    String v0_30 = v0_28.iterator();
                                                    while (v0_30.hasNext()) {
                                                        String v2_24 = ((android.view.accessibility.AccessibilityNodeInfo) v0_30.next());
                                                        String v7_4 = v2_24.getText();
                                                        StringBuilder v8_7 = new StringBuilder();
                                                        v8_7.append("---accessibilityNodeInfo---");
                                                        v8_7.append(v7_4);
                                                        com.yunke.util.LogUtils.a.c(v8_7.toString());
                                                        String v2_25 = v2_24.getText();
                                                        if (v2_25 != null) {
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_25, "text");
                                                            if (kotlin.text.StringsKt.isBlank(v2_25)) {
                                                                v2_25 = 0;
                                                            }
                                                            if (v2_25 != null) {
                                                                v1_19.append(v2_25);
                                                                v1_19.append(",");
                                                            }
                                                        }
                                                    }
                                                    String v0_32 = new StringBuilder();
                                                    v0_32.append("卡片：");
                                                    v0_32.append(v1_19);
                                                    v15_1.element = v0_32.toString();
                                                    v1_15 = kotlin.Unit.INSTANCE;
                                                }
                                            }
                                            if (v1_15 == null) {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前Item没有卡片内容，下一个--- ");
                                            }
                                            if (((CharSequence) v15_1.element).length() > 0) {
                                                String v0_39 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
                                                v0_39.setContent(((String) v15_1.element));
                                                if (!v10_0.isEmpty()) {
                                                    String v1_25 = v10_0.iterator();
                                                    while (v1_25.hasNext()) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v1_25.next()).getContent(), v0_39.getContent())) {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--当前消息重复，不去添加--");
                                                        }
                                                        v0_17 = kotlin.Unit.INSTANCE;
                                                        if (v0_17 == null) {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前Item不存在头像，下一个--- ");
                                                        }
                                                        v13_2--;
                                                        v0_4 = v38_1;
                                                        v7_0 = v39_1;
                                                        v8_0 = v16_0;
                                                        v1_1 = v17_1;
                                                    }
                                                }
                                                v10_0.add(0, v0_39);
                                                v11_0.element = (v11_0.element - 1);
                                                String v0_45 = com.yunke.helper.script.Script.a.n();
                                                String v2_20 = v10_0.size();
                                                String v6_8 = new StringBuilder();
                                                v6_8.append("--modelList.add--size---");
                                                v6_8.append(v2_20);
                                                com.yunke.util.j.c(v0_45, v6_8.toString());
                                            }
                                        }
                                    } else {
                                        com.yunke.util.j.c(v7_1.n(), "---到自己发的了，直接结束获取 ");
                                        return v10_0;
                                    }
                                }
                                int v16_1 = v8_0;
                                if ((v11_0.element == 0) || (v10_0.size() >= 5)) {
                                    return v10_0;
                                } else {
                                    if (v9 != v10_0.size()) {
                                        v4_4 = 0;
                                    } else {
                                        v4_4++;
                                        String v0_57 = com.yunke.helper.script.Script.a.n();
                                        String v2_29 = new StringBuilder();
                                        v2_29.append("---没有新数据，连续无新增次数：");
                                        v2_29.append(v4_4);
                                        v2_29.append("---");
                                        com.yunke.util.j.c(v0_57, v2_29.toString());
                                    }
                                    v9 = v10_0.size();
                                    if (v4_4 < 3) {
                                        String v0_2 = com.yunke.helper.script.Script.a;
                                        com.yunke.util.j.c(v0_2.n(), "---本页获取完成，统一获取下。");
                                        com.yunke.helper.script.util.AjkScriptUtil.a.b();
                                        if (com.yunke.helper.accessibility.n.F1(v38_2)) {
                                            v7_0 = v39_1;
                                            v8_0 = v16_1;
                                            v1_1 = v17_2;
                                        } else {
                                            com.yunke.util.j.c(v0_2.n(), "---无法继续滑动，终止获取---终止之前在获取一下");
                                            return v10_0;
                                        }
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---连续3次无新增数据，终止获取---");
                                        return v10_0;
                                    }
                                }
                            }
                            v38_2 = v0_4;
                            v17_2 = v1_1;
                            v39_1 = v7_0;
                        } else {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---ListView 未找到，终止获取---");
                            break;
                        }
                    }
                }
            }
        } else {
            if (v4_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v4_4 = v1_1.e;
                v9 = v1_1.d;
                v10_0 = ((java.util.List) v1_1.c);
                v11_0 = ((kotlin.jvm.internal.Ref$IntRef) v1_1.b);
                v12_0 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_11);
            }
        }
        return v10_0;
    }

    public final com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel f()
    {
        String v0_1 = new StringBuilder();
        String v1_4 = com.yunke.helper.accessibility.n.O("com.anjuke.android.newbroker:id/topCustomerMainView");
        if (v1_4 != null) {
            com.yunke.util.LogUtils.a.c("----当前存在客户偏好----");
            String v1_0 = com.yunke.helper.accessibility.n.D(v1_4, "android.widget.TextView");
            if (v1_0 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "findNodeInfoListByClassN…android.widget.TextView\")");
                String v1_1 = v1_0.iterator();
                while (v1_1.hasNext()) {
                    String v3_7 = ((android.view.accessibility.AccessibilityNodeInfo) v1_1.next()).getText();
                    if (v3_7 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "text");
                        if ((kotlin.text.StringsKt.isBlank(v3_7)) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_7, "详情"))) {
                            v3_7 = 0;
                        }
                        if (v3_7 != null) {
                            String v5_2 = new StringBuilder();
                            v5_2.append("---客户偏好accessibilityNodeInfo---");
                            v5_2.append(v3_7);
                            com.yunke.util.LogUtils.a.c(v5_2.toString());
                            v0_1.append(v3_7);
                            v0_1.append(" ");
                        }
                    }
                }
            }
        }
        if (v0_1.length() <= 0) {
            return 0;
        } else {
            String v3_4 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
            String v0_2 = v0_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "messageBuilder.toString()");
            v3_4.setContent(v0_2);
            return v3_4;
        }
    }

    public final com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel g(String p23, String p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "id");
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v3_0 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        v3_0.setType("message_reply_ajkm");
        v3_0.setThirdUserId("移动经纪人");
        v3_0.setThirdUserNickName("移动经纪人");
        v3_0.setThirdFriendId(p24);
        v3_0.setThirdFriendNickName(p23);
        return v3_0;
    }

    public final Object h(kotlin.coroutines.Continuation p19)
    {
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript v2_0;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_1;
        if (!(p19 instanceof com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$d)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$d(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$d) p19);
            com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript v2_2 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$d) p19).g;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$d) p19).g = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        boolean v14_1;
        int v11_1;
        int v11_12;
        Object v12_5;
        void v0_10;
        Object v13_3;
        int v4_0;
        void v0_3;
        int v11_4;
        void v0_29;
        int v11_0;
        int v11_10;
        void v0_26;
        Object v12_3;
        int v4_2;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_2;
        void v0_1 = v1_1.e;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v8_6 = 1;
        kotlin.Unit v10_1 = 0;
        switch (v1_1.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_29 = new kotlin.jvm.internal.Ref$BooleanRef();
                v0_29.element = 1;
                v4_2 = v2_0;
                v11_12 = 0;
                if (v4_2.n()) {
                    v0_29.element = v10_1;
                }
                v1_1.a = v4_2;
                v1_1.b = v0_29;
                v1_1.d = v11_12;
                v1_1.g = v8_6;
                Object v12_0 = v4_2.i(v1_1);
                if (v12_0 != v3_0) {
                    v11_0 = v4_2;
                    v4_0 = v11_12;
                    v14_1 = v1_1;
                    v1_2 = v0_29;
                    v0_1 = v12_0;
                    void v0_2 = ((kotlin.Pair) v0_1);
                    Object v12_2 = ((com.yunke.rpa.uni.UiObject) v0_2.getFirst());
                    if (v12_2 == null) {
                        v11_1 = v1_2;
                        v12_3 = v11_0;
                        v0_3 = 0;
                        if (v0_3 != 0) {
                            v0_26 = 0;
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("没有新消息了，准备结束");
                            v0_26 = 0;
                            v11_1.element = 0;
                        }
                        v14_1.a = v12_3;
                        v14_1.b = v11_1;
                        v14_1.c = 0;
                        v14_1.d = v4_0;
                        v14_1.g = 8;
                        if (com.yunke.helper.script.util.AjkScriptUtil.a.d(v14_1) != v3_0) {
                            v1_1 = v14_1;
                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v8_10 = v4_0;
                            v4_2 = v12_3;
                            if ((v11_1.element) && ((com.yunke.helper.script.Script.a.v()) && (v8_10 < 10))) {
                                v10_1 = v0_26;
                                v0_29 = v11_1;
                                v11_12 = v8_10;
                                v8_6 = 1;
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                        }
                    } else {
                        v14_1.a = v11_0;
                        v14_1.b = v1_2;
                        v14_1.c = v0_2;
                        v14_1.d = v4_0;
                        v14_1.g = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v12_2, 0, 0, v14_1, 2, 0) != v3_0) {
                            v11_4 = v0_2;
                            v12_5 = v1_2;
                            v1_1 = v14_1;
                            v13_3 = v11_0;
                            v1_1.a = v13_3;
                            v1_1.b = v12_5;
                            v1_1.c = v11_4;
                            v1_1.d = v4_0;
                            v1_1.g = 3;
                            if (kotlinx.coroutines.DelayKt.delay(3000, v1_1) != v3_0) {
                                void v0_7 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                boolean v14_3 = v11_4.getSecond();
                                int v15_3 = new StringBuilder();
                                v15_3.append("准备获取");
                                v15_3.append(v14_3);
                                v15_3.append("好友私信内容");
                                v0_7.f(v15_3.toString());
                                void v0_9 = new kotlin.jvm.internal.Ref$ObjectRef();
                                com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v8_3 = com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.a;
                                v0_9.element = v8_3.g(((String) v11_4.getSecond()), ((String) v11_4.getSecond()));
                                com.yunke.helper.script.util.AjkScriptUtil.a.b();
                                v1_1.a = v13_3;
                                v1_1.b = v12_5;
                                v1_1.c = v0_9;
                                v1_1.d = v4_0;
                                v1_1.g = 4;
                                com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v8_4 = v8_3.e(5, v1_1);
                                if (v8_4 != v3_0) {
                                    v11_10 = v0_9;
                                    v0_1 = v8_4;
                                    v0_10 = ((java.util.List) v0_1);
                                    com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v8_5 = com.yunke.helper.script.Script.a;
                                    boolean v14_6 = v8_5.n();
                                    int v15_5 = com.yunke.util.GsonUtils.a.d(v0_10);
                                    void v5_1 = new StringBuilder();
                                    v5_1.append("----获取到的内容---");
                                    v5_1.append(v15_5);
                                    com.yunke.util.j.c(v14_6, v5_1.toString());
                                    if (!v0_10.isEmpty()) {
                                        v14_1 = v1_1;
                                        if (v0_10.isEmpty()) {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "重复获取还是数据过少----");
                                        } else {
                                            com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel v1_5 = com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.a;
                                            void v5_6 = v1_5.f();
                                            if (v5_6 != 0) {
                                                v1_5.a(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v11_10.element), v5_6);
                                            }
                                            void v0_20 = v0_10.iterator();
                                            while (v0_20.hasNext()) {
                                                com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.a.a(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v11_10.element), ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel) v0_20.next()));
                                            }
                                            if (((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v11_10.element).getUnreads().size() > 0) {
                                                com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.a.b(((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v11_10.element));
                                            }
                                        }
                                        v0_3 = kotlin.Unit.INSTANCE;
                                        v11_1 = v12_5;
                                        v12_3 = v13_3;
                                    } else {
                                        com.yunke.util.j.c(v8_5.n(), "数据过少----，可能卡顿了，再次获取一遍");
                                        v1_1.a = v13_3;
                                        v1_1.b = v12_5;
                                        v1_1.c = v11_10;
                                        v1_1.d = v4_0;
                                        v1_1.g = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                            void v0_14 = com.yunke.helper.accessibility.n.I("android.widget.ListView");
                                            if (v0_14 == 0) {
                                                v1_1.a = v13_3;
                                                v1_1.b = v12_5;
                                                v1_1.c = v11_10;
                                                v1_1.d = v4_0;
                                                v1_1.g = 7;
                                                v0_1 = com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.a.e(5, v1_1);
                                                if (v0_1 != v3_0) {
                                                    v0_10 = ((java.util.List) v0_1);
                                                } else {
                                                }
                                            } else {
                                                com.yunke.helper.accessibility.n.G1(v0_14);
                                                v1_1.a = v13_3;
                                                v1_1.b = v12_5;
                                                v1_1.c = v11_10;
                                                v1_1.d = v4_0;
                                                v1_1.g = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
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
                        }
                    }
                } else {
                }
            case 1:
                v4_0 = v1_1.d;
                int v11_20 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                Object v12_14 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v14_1 = v1_1;
                v1_2 = v11_20;
                v11_0 = v12_14;
                break;
            case 2:
                v4_0 = v1_1.d;
                v11_4 = ((kotlin.Pair) v1_1.c);
                v12_5 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v13_3 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v4_0 = v1_1.d;
                v11_4 = ((kotlin.Pair) v1_1.c);
                v12_5 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v13_3 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v4_0 = v1_1.d;
                v11_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v12_5 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v13_3 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v4_0 = v1_1.d;
                v11_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v12_5 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v13_3 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                v4_0 = v1_1.d;
                v11_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v12_5 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v13_3 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                v4_0 = v1_1.d;
                v11_10 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v12_5 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v13_3 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                v4_0 = v1_1.d;
                v11_1 = ((kotlin.jvm.internal.Ref$BooleanRef) v1_1.b);
                v12_3 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_26 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_0;
    }

    public final Object i(kotlin.coroutines.Continuation p9)
    {
        String v0_6;
        if (!(p9 instanceof com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$e)) {
            v0_6 = new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$e(this, p9);
        } else {
            v0_6 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$e) p9);
            int v1_3 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$e) p9).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$e) p9).c = (v1_3 - -2147483648);
            }
        }
        kotlin.Pair v9_3 = v0_6.a;
        int v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_0 = v0_6.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_3);
            v0_6.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_6) != v1_2) {
                kotlin.Pair v9_9 = com.yunke.rpa.api.By.a.X("com.anjuke.android.newbroker:id/talkListView").m("androidx.recyclerview.widget.RecyclerView").w0(1);
                v0_6.c = 2;
                v9_3 = v9_9.l0(2000, v0_6);
                if (v9_3 == v1_2) {
                    return v1_2;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_3);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_3);
                }
            }
        }
        kotlin.Pair v9_12 = ((com.yunke.rpa.uni.UiObject) v9_3);
        if (v9_12 != null) {
            String v0_9 = com.yunke.helper.script.Script.a.n();
            int v1_4 = v9_12.getChildCount();
            com.yunke.rpa.uni.UiObject v2_6 = new StringBuilder();
            v2_6.append("----列表child--");
            v2_6.append(v1_4);
            com.yunke.util.j.c(v0_9, v2_6.toString());
            String v0_10 = v9_12.getChildCount();
            int v1_1 = 0;
            while (v1_1 < v0_10) {
                com.yunke.rpa.uni.UiObject v2_7 = v9_12.o(v1_1);
                if (v2_7 != null) {
                    com.yunke.rpa.uni.UiObject v3_6 = v2_7.N(com.yunke.rpa.api.By.a.q("TextView").W("_name"));
                    if (v3_6 != null) {
                        boolean v4_7 = com.yunke.helper.script.Script.a.n();
                        String v5_3 = v3_6.getText();
                        StringBuilder v6_1 = new StringBuilder();
                        v6_1.append("--item.text.toString()--");
                        v6_1.append(v5_3);
                        com.yunke.util.j.c(v4_7, v6_1.toString());
                        boolean v4_8 = v3_6.getText();
                        if ((v4_8) && ((v4_8.length() != 0) && (!com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.b.contains(String.valueOf(v3_6.getText()))))) {
                            com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.b.add(String.valueOf(v3_6.getText()));
                            return new kotlin.Pair(v2_7, String.valueOf(v3_6.getText()));
                        }
                    }
                }
                v1_1++;
            }
        }
        return new kotlin.Pair(0, "");
    }

    public final void j()
    {
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.b.clear();
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.c.clear();
        return;
    }

    public final Object k(kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$f)) {
            v2_1 = new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$f(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$f) p19);
            com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript v3_17 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$f) p19).d;
            if ((v3_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$f) p19).d = (v3_17 - -2147483648);
            }
        }
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$f v6_1 = v2_1;
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript v3_12;
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript v3_15;
        int v11_1;
        Boolean v1_32;
        Boolean v1_2 = v6_1.b;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v13 = 0;
        switch (v6_1.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6_1.a = this;
                v6_1.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v6_1) != v2_3) {
                    v3_15 = this;
                    Boolean v1_31 = com.yunke.rpa.api.By.a.R0("筛选").m("TextView");
                    v6_1.a = v3_15;
                    v6_1.d = 2;
                    v1_2 = v1_31.l0(2000, v6_1);
                    if (v1_2 != v2_3) {
                        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript v15 = v3_15;
                        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript v3_19 = ((com.yunke.rpa.uni.UiObject) v1_2);
                        if (v3_19 == null) {
                            v11_1 = 1000;
                            v1_32 = 0;
                            v3_12 = v15;
                            if (v1_32 != null) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--isNewMessage--111");
                                v6_1.a = v3_12;
                                v6_1.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(v11_1, v6_1) != v2_3) {
                                    v6_1.a = 0;
                                    v6_1.d = 5;
                                    v1_2 = v3_12.c(v6_1);
                                    if (v1_2 != v2_3) {
                                        if (!((Boolean) v1_2).booleanValue()) {
                                        } else {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--isNewMessage--222");
                                            v6_1.d = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(v11_1, v6_1) != v2_3) {
                                                String v4_0 = (com.blankj.utilcode.util.g1.i() / 2);
                                                int v5_0 = (com.blankj.utilcode.util.g1.g() / 2);
                                                v6_1.d = 7;
                                                int v8_0 = v6_1;
                                                v6_1 = v8_0;
                                                if (com.yunke.rpa.api.By.R(com.yunke.rpa.api.By.a, v4_0, v5_0, 0, 0, v8_0, 8, 0) != v2_3) {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "--isNewMessage--333");
                                                    v6_1.d = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(v11_1, v6_1) != v2_3) {
                                                        Boolean v1_20 = com.yunke.rpa.api.By.a.X("com.anjuke.android.newbroker:id/talkListView").m("androidx.recyclerview.widget.RecyclerView").w0(1);
                                                        v6_1.d = 9;
                                                        v1_2 = v1_20.l0(2000, v6_1);
                                                        if (v1_2 != v2_3) {
                                                            Boolean v1_21 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                            if (v1_21 == null) {
                                                            } else {
                                                                String v2_4 = com.yunke.helper.script.Script.a.n();
                                                                com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript v3_8 = v1_21.getChildCount();
                                                                String v4_2 = new StringBuilder();
                                                                v4_2.append("----iiii---");
                                                                v4_2.append(v3_8);
                                                                com.yunke.util.j.c(v2_4, v4_2.toString());
                                                                if (v1_21.getChildCount() > 0) {
                                                                    v13 = 1;
                                                                }
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13);
                                                            }
                                                        } else {
                                                            return v2_3;
                                                        }
                                                    } else {
                                                        return v2_3;
                                                    }
                                                } else {
                                                    return v2_3;
                                                }
                                            } else {
                                                return v2_3;
                                            }
                                        }
                                    } else {
                                        return v2_3;
                                    }
                                } else {
                                    return v2_3;
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        } else {
                            v6_1.a = v15;
                            v6_1.d = 3;
                            v11_1 = 1000;
                            if (com.yunke.rpa.uni.UiObject.B(v3_19, 0, 0, v6_1, 2, 0) != v2_3) {
                                v3_12 = v15;
                                v1_32 = kotlin.Unit.INSTANCE;
                            } else {
                                return v2_3;
                            }
                        }
                    } else {
                        return v2_3;
                    }
                } else {
                    return v2_3;
                }
            case 1:
                v3_15 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 2:
                v3_15 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_12 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_1 = 1000;
                break;
            case 4:
                v3_12 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v6_1.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_1 = 1000;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_1 = 1000;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_1 = 1000;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v11_1 = 1000;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final boolean l()
    {
        return com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.d;
    }

    public final Object m(kotlin.coroutines.Continuation p8)
    {
        String v0_2;
        if (!(p8 instanceof com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$g)) {
            v0_2 = new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$g(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$g) p8);
            Object v1_2 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$g) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$g) p8).c = (v1_2 - -2147483648);
            }
        }
        String v8_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                String v8_3 = kotlinx.coroutines.Dispatchers.getMain();
                long v2_2 = new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$h(0);
                v0_2.c = 2;
                if (kotlinx.coroutines.BuildersKt.withContext(v8_3, v2_2, v0_2) != v1_1) {
                    v0_2.c = 3;
                    if (kotlinx.coroutines.DelayKt.delay(3000, v0_2) == v1_1) {
                        return v1_1;
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 == 2) {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v8_1);
                    }
                }
            }
        }
        return "";
    }

    public final void o(boolean p1)
    {
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.d = p1;
        return;
    }

    public final Object p(com.yunke.repository.db.table.AppInstanceModel p10, kotlin.coroutines.Continuation p11)
    {
        boolean v0_4;
        if (!(p11 instanceof com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$i)) {
            v0_4 = new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$i(this, p11);
        } else {
            v0_4 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$i) p11);
            String v1_3 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$i) p11).e;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$i) p11).e = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript v2_2;
        com.yunke.helper.autoTask.AiTaskAutoUtil v11_5 = v0_4.c;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_5);
                com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.d = 0;
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_AJK_GET_MSG");
                v0_4.a = this;
                v0_4.b = p10;
                v0_4.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_4) != v1_1) {
                    v2_2 = this;
                    com.yunke.helper.autoTask.AiTaskAutoUtil v11_23 = kotlinx.coroutines.Dispatchers.getMain();
                    String v8_2 = new com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript$j(0);
                    v0_4.a = v2_2;
                    v0_4.b = p10;
                    v0_4.e = 2;
                    if (kotlinx.coroutines.BuildersKt.withContext(v11_23, v8_2, v0_4) != v1_1) {
                        v0_4.a = v2_2;
                        v0_4.b = p10;
                        v0_4.e = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_4) != v1_1) {
                            v0_4.a = v2_2;
                            v0_4.b = p10;
                            v0_4.e = 4;
                            v11_5 = com.yunke.helper.script.util.AjkScriptUtil.a.d(v0_4);
                            if (v11_5 != v1_1) {
                                if (((Boolean) v11_5).booleanValue()) {
                                    v2_2.j();
                                    v0_4.a = v2_2;
                                    v0_4.b = p10;
                                    v0_4.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(800, v0_4) != v1_1) {
                                        v0_4.a = v2_2;
                                        v0_4.b = p10;
                                        v0_4.e = 6;
                                        v11_5 = v2_2.d("微聊", v0_4);
                                        if (v11_5 != v1_1) {
                                            if (((Boolean) v11_5).booleanValue()) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("到达消息界面，准备查找未读消息");
                                                v0_4.a = v2_2;
                                                v0_4.b = p10;
                                                v0_4.e = 7;
                                                v11_5 = v2_2.k(v0_4);
                                                if (v11_5 != v1_1) {
                                                    com.yunke.helper.autoTask.AiTaskAutoUtil v11_12 = ((Boolean) v11_5).booleanValue();
                                                    String v4_3 = com.yunke.helper.script.Script.a.n();
                                                    String v5_1 = new StringBuilder();
                                                    v5_1.append("---当前是否有新消息---");
                                                    v5_1.append(v11_12);
                                                    com.yunke.util.j.c(v4_3, v5_1.toString());
                                                    if (v11_12 != null) {
                                                        v0_4.a = p10;
                                                        v0_4.b = 0;
                                                        v0_4.e = 8;
                                                        if (v2_2.h(v0_4) != v1_1) {
                                                            if (!com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.c.isEmpty()) {
                                                                com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.w(com.yunke.helper.script.sendprivatemsg.SendPrivateMsgUtil.a, com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.c, 0, 2, 0);
                                                            }
                                                            com.yunke.helper.autoTask.AiTaskAutoUtil.a.D1(com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript.d, "ajk", p10);
                                                            return "";
                                                        } else {
                                                        }
                                                    } else {
                                                        return "暂无新消息";
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return "到达消息界面失败";
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return "返回首页失败";
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_2 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 2:
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_2 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 3:
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_2 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 4:
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_2 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 5:
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_2 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 6:
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_2 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 7:
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.b);
                v2_2 = ((com.yunke.helper.script.privateMessag.AjkGetPrivateMessagesScript) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            case 8:
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v11_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }
}
