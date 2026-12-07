package com.yunke.helper.script.wechatTestDeadPowder;
public final class WechatTestDeadPowderMsg {
    public static final com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg a;
    private static final com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState b;
    private static java.util.List c;
    private static java.util.List d;
    private static int e;
    private static java.util.List f;
    private static com.yunke.repository.model.WechatTestDeadPowderModel g;
    private static boolean h;
    private static int i;
    private static int j;
    public static final int k;

    static WechatTestDeadPowderMsg()
    {
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.a = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg();
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.b = new com.yunke.helper.script.sendprivatemsg.GetMsgUtils$ListEdgeState(0, 0, 0, 0, 15, 0);
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c = new java.util.ArrayList();
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.d = new java.util.ArrayList();
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.f = kotlin.collections.CollectionsKt.listOf(new String[] {"A00被删除", "A00被拉黑"}));
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.k = 8;
        return;
    }

    private WechatTestDeadPowderMsg()
    {
        return;
    }

    private final Object A(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$f)) {
            v0_4 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$f(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$f) p13);
            com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v1_10 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$f) p13).d;
            if ((v1_10 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$f) p13).d = (v1_10 - -2147483648);
            }
        }
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$f v4 = v0_4;
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v1_3;
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v11;
        Object v13_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.i = 0;
                Object v13_29 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("我知道了").w0(1);
                v4.a = this;
                v4.d = 1;
                v13_1 = v13_29.l0(1000, v4);
                if (v13_1 != v0_1) {
                    v11 = this;
                    com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v1_15 = ((com.yunke.rpa.uni.UiObject) v13_1);
                    if (v1_15 != null) {
                        v4.a = v11;
                        v4.d = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v1_15, 0, 0, v4, 3, 0) == v0_1) {
                        }
                    }
                    v1_3 = v11;
                    if (com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.i <= 8) {
                        v4.a = v1_3;
                        v4.d = 3;
                        v13_1 = v1_3.u(v4);
                        if (v13_1 != v0_1) {
                            if (!((Boolean) v13_1).booleanValue()) {
                                Object v13_39 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v("该账号已无法使用").w0(1);
                                v4.a = v1_3;
                                v4.d = 4;
                                v13_1 = v13_39.l0(1000, v4);
                                if (v13_1 != v0_1) {
                                    if (((com.yunke.rpa.uni.UiObject) v13_1) == null) {
                                        Object v13_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("音视频通话").w0(1);
                                        v4.a = v1_3;
                                        v4.d = 5;
                                        v13_1 = v13_6.l0(1000, v4);
                                        if (v13_1 != v0_1) {
                                            if (((com.yunke.rpa.uni.UiObject) v13_1) == null) {
                                                Object v13_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("通讯录").w0(1);
                                                v4.a = v1_3;
                                                v4.d = 6;
                                                v13_1 = v13_11.l0(500, v4);
                                                if (v13_1 != v0_1) {
                                                    if (((com.yunke.rpa.uni.UiObject) v13_1) == null) {
                                                        com.yunke.rpa.api.By.a.f();
                                                        v4.a = v1_3;
                                                        v4.d = 7;
                                                        if (kotlinx.coroutines.DelayKt.delay(700, v4) != v0_1) {
                                                            com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.i = (com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.i + 1);
                                                        } else {
                                                        }
                                                    } else {
                                                        return kotlin.Unit.INSTANCE;
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return kotlin.Unit.INSTANCE;
                                            }
                                        } else {
                                        }
                                    } else {
                                        return kotlin.Unit.INSTANCE;
                                    }
                                } else {
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                }
            case 1:
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v1_11 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                v11 = v1_11;
                break;
            case 2:
                v1_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                v1_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                v1_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                v1_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                v1_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 7:
                v1_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v4.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    private final Object B(String p8, kotlin.coroutines.Continuation p9)
    {
        com.yunke.helper.utils.WindowConsoleLogUtils v8_8 = kotlin.text.StringsKt.split$default(p8, new String[] {"，"}), 0, 0, 6, 0);
        String v9_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_8, 10));
        com.yunke.helper.utils.WindowConsoleLogUtils v8_4 = v8_8.iterator();
        while (v8_4.hasNext()) {
            v9_5.add(kotlin.text.StringsKt.trim(((String) v8_4.next())).toString());
        }
        com.yunke.helper.utils.WindowConsoleLogUtils v8_6 = new java.util.ArrayList();
        String v9_6 = v9_5.iterator();
        while (v9_6.hasNext()) {
            int v1_4 = v9_6.next();
            if (((String) v1_4).length() > 0) {
                v8_6.add(v1_4);
            }
        }
        String v9_7 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
        if (v9_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
            v9_7 = 0;
        }
        String v9_10 = kotlin.text.StringsKt.split$default(v9_7.getLabelStr(), new String[] {","}), 0, 0, 6, 0);
        int v1_14 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v9_10, 10));
        String v9_11 = v9_10.iterator();
        while (v9_11.hasNext()) {
            v1_14.add(kotlin.text.StringsKt.trim(((String) v9_11.next())).toString());
        }
        String v9_13 = new java.util.ArrayList();
        String v0_8 = v1_14.iterator();
        while (v0_8.hasNext()) {
            int v1_2 = v0_8.next();
            if (((String) v1_2).length() > 0) {
                v9_13.add(v1_2);
            }
        }
        String v0_10 = com.yunke.helper.script.Script.a.n();
        int v1_16 = com.yunke.util.GsonUtils.a;
        boolean v2_8 = v1_16.d(v8_6);
        int v1_17 = v1_16.d(v9_13);
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append(v2_8);
        v3_3.append("----");
        v3_3.append(v1_17);
        com.yunke.util.j.a(v0_10, v3_3.toString());
        int v1_1 = 0;
        if ((!v8_6.isEmpty()) && (!v9_13.isEmpty())) {
            com.yunke.helper.utils.WindowConsoleLogUtils v8_7 = v8_6.iterator();
            while (v8_7.hasNext()) {
                String v0_16 = ((String) v8_7.next());
                if (v9_13.contains(v0_16)) {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "标签存在");
                    com.yunke.helper.utils.WindowConsoleLogUtils v8_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                    String v9_3 = new StringBuilder();
                    v9_3.append("不检测");
                    v9_3.append(v0_16);
                    v9_3.append("标签");
                    v8_1.f(v9_3.toString());
                    v1_1 = 1;
                    break;
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final Object C(com.yunke.repository.db.table.AppInstanceModel p18, kotlin.coroutines.Continuation p19)
    {
        String v1_1;
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v2_0;
        if (!(p19 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$g)) {
            v2_0 = this;
            v1_1 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$g(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$g) p19);
            com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$g) p19).k;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$g) p19).k = (v2_2 - -2147483648);
                v2_0 = this;
            }
        }
        StringBuilder v11_1;
        int v13_4;
        StringBuilder v11_4;
        java.util.Iterator v12_1;
        StringBuilder v11_6;
        String v10_9;
        Object v0_68;
        java.util.Iterator v12_4;
        java.util.Iterator v12_6;
        Object v0_16;
        String v10_13;
        int v13_12;
        java.util.Iterator v4_15;
        String v9_0;
        String v10_16;
        int v14_1;
        java.util.Iterator v4_0;
        String v9_3;
        StringBuilder v11_15;
        String v10_0;
        java.util.Iterator v4_2;
        Object v0_5;
        int v13_1;
        java.util.Iterator v4_4;
        Object v0_1 = v1_1.i;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v6_0 = 0;
        switch (v1_1.k) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.v(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.b);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入通讯录列表");
                v0_5 = v2_0;
                v1_1.a = v0_5;
                v1_1.b = 0;
                v1_1.c = 0;
                v1_1.d = 0;
                v1_1.e = 0;
                v1_1.k = 1;
                java.util.Iterator v4_13 = v0_5.u(v1_1);
                if (v4_13 != v3_0) {
                    v4_2 = v0_5;
                    v0_1 = v4_13;
                    if (!((Boolean) v0_1).booleanValue()) {
                        v1_1.a = v4_2;
                        v1_1.k = 2;
                        v0_1 = v4_2.w(v1_1);
                        if (v0_1 != v3_0) {
                            if (!((Boolean) v0_1).booleanValue()) {
                                v1_1.a = v4_2;
                                v1_1.k = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1700, v1_1) != v3_0) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入");
                                    v1_1.a = v4_2;
                                    v1_1.k = 4;
                                    v0_1 = v4_2.y(v1_1);
                                    if (v0_1 != v3_0) {
                                        v0_16 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                        if (v0_16 != null) {
                                            v9_0 = v0_16.p();
                                            String v10_6 = com.yunke.helper.script.Script.a.n();
                                            StringBuilder v11_8 = new StringBuilder();
                                            v11_8.append("进入通讯录列表---");
                                            v11_8.append(v9_0);
                                            com.yunke.util.j.a(v10_6, v11_8.toString());
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备开始检测");
                                            v10_9 = v6_0;
                                            if (v10_9 >= v9_0) {
                                                p18 = v6_0;
                                                v0_5 = v4_2;
                                            } else {
                                                v1_1.a = v4_2;
                                                v1_1.b = v0_16;
                                                v1_1.c = 0;
                                                v1_1.d = 0;
                                                v1_1.e = 0;
                                                v1_1.f = v9_0;
                                                v1_1.g = v10_9;
                                                v1_1.k = 5;
                                                StringBuilder v11_12 = v4_2.u(v1_1);
                                                if (v11_12 != v3_0) {
                                                    v13_4 = v0_16;
                                                    v0_1 = v11_12;
                                                    v11_6 = v4_2;
                                                    v4_0 = v10_9;
                                                    if (!((Boolean) v0_1).booleanValue()) {
                                                        v12_4 = v13_4.o(v4_0);
                                                        if (v12_4 != null) {
                                                            if (v12_4.isVisibleToUser()) {
                                                                String v10_11;
                                                                String v10_10 = com.yunke.helper.util.WechatUI.ID_FROM_BOOK_FRIENG;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_10, "ID_FROM_BOOK_FRIENG");
                                                                Object v0_23 = v12_4.N(com.yunke.rpa.api.By.a.X(v10_10).w0(1));
                                                                if (v0_23 == null) {
                                                                    v10_11 = 0;
                                                                } else {
                                                                    v10_11 = v0_23.getText();
                                                                }
                                                                v10_0 = String.valueOf(v10_11);
                                                                v1_1.a = v11_6;
                                                                v1_1.b = v13_4;
                                                                v1_1.c = v12_4;
                                                                v1_1.d = v0_23;
                                                                v1_1.e = v10_0;
                                                                v1_1.f = v9_0;
                                                                v1_1.g = v4_0;
                                                                v1_1.k = 8;
                                                                if (kotlinx.coroutines.DelayKt.delay(300, v1_1) != v3_0) {
                                                                    v14_1 = v11_6;
                                                                    v11_4 = v0_23;
                                                                    Object v0_25 = com.yunke.helper.script.Script.a.n();
                                                                    String v15_1 = new StringBuilder();
                                                                    p18 = v6_0;
                                                                    v15_1.append("进入消息列表---index---");
                                                                    v15_1.append(v4_0);
                                                                    v15_1.append("---");
                                                                    v15_1.append(v10_0);
                                                                    com.yunke.util.j.a(v0_25, v15_1.toString());
                                                                    if ((v11_4 != null) && ((!android.text.TextUtils.isEmpty(v10_0)) && ((!kotlin.jvm.internal.Intrinsics.areEqual("企业微信联系人", v10_0)) && ((!kotlin.jvm.internal.Intrinsics.areEqual("微信团队", v10_0)) && (!kotlin.jvm.internal.Intrinsics.areEqual("文件传输助手", v10_0)))))) {
                                                                        Object v0_33 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.d;
                                                                        if ((v0_33 == null) || (!v0_33.isEmpty())) {
                                                                            Object v0_34 = v0_33.iterator();
                                                                            while (v0_34.hasNext()) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_34.next()), v10_0)) {
                                                                                }
                                                                                if (v4_0 != (v9_0 - 1)) {
                                                                                    v0_16 = v13_4;
                                                                                    v13_1 = v14_1;
                                                                                    v10_9 = (v4_0 + 1);
                                                                                    v6_0 = p18;
                                                                                    v4_2 = v13_1;
                                                                                } else {
                                                                                    v1_1.a = v14_1;
                                                                                    v1_1.b = 0;
                                                                                    v1_1.c = 0;
                                                                                    v1_1.d = 0;
                                                                                    v1_1.e = 0;
                                                                                    v1_1.k = 9;
                                                                                    v0_1 = v14_1.G(v13_4, v1_1);
                                                                                    if (v0_1 != v3_0) {
                                                                                        v4_2 = v14_1;
                                                                                        if (((Boolean) v0_1).booleanValue()) {
                                                                                        } else {
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                        }
                                                                                    } else {
                                                                                        return v3_0;
                                                                                    }
                                                                                }
                                                                                p18 = v6_0;
                                                                                v0_16 = v13_4;
                                                                                v13_1 = v11_6;
                                                                            }
                                                                        }
                                                                        v1_1.a = v14_1;
                                                                        v1_1.b = v13_4;
                                                                        v1_1.c = v12_4;
                                                                        v1_1.d = v10_0;
                                                                        v1_1.e = 0;
                                                                        v1_1.f = v9_0;
                                                                        v1_1.g = v4_0;
                                                                        v1_1.k = 10;
                                                                        v0_1 = v14_1.w(v1_1);
                                                                        if (v0_1 != v3_0) {
                                                                            v11_1 = v12_4;
                                                                            v12_1 = v13_4;
                                                                            v13_1 = v14_1;
                                                                            if (!((Boolean) v0_1).booleanValue()) {
                                                                                Object v0_44 = com.yunke.helper.script.Script.a.n();
                                                                                boolean v6_9 = com.yunke.util.GsonUtils.a.d(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c);
                                                                                int v14_8 = new StringBuilder();
                                                                                v14_8.append("准备查询是否符合");
                                                                                v14_8.append(v10_0);
                                                                                v14_8.append("---");
                                                                                v14_8.append(v6_9);
                                                                                com.yunke.util.j.a(v0_44, v14_8.toString());
                                                                                if (!com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c.isEmpty()) {
                                                                                    Object v0_47 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c;
                                                                                    if ((v0_47 == null) || (!v0_47.isEmpty())) {
                                                                                        Object v0_48 = v0_47.iterator();
                                                                                        while (v0_48.hasNext()) {
                                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_48.next()), v10_0)) {
                                                                                                if (v4_0 != (v9_0 - 1)) {
                                                                                                    v0_16 = v12_1;
                                                                                                } else {
                                                                                                    v1_1.a = v13_1;
                                                                                                    v1_1.b = 0;
                                                                                                    v1_1.c = 0;
                                                                                                    v1_1.d = 0;
                                                                                                    v1_1.k = 21;
                                                                                                    v0_1 = v13_1.G(v12_1, v1_1);
                                                                                                    if (v0_1 != v3_0) {
                                                                                                        v4_2 = v13_1;
                                                                                                        if (((Boolean) v0_1).booleanValue()) {
                                                                                                        } else {
                                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c.add(v10_0);
                                                                                v1_1.a = v13_1;
                                                                                v1_1.b = v12_1;
                                                                                v1_1.c = v11_1;
                                                                                v1_1.d = v10_0;
                                                                                v1_1.f = v9_0;
                                                                                v1_1.g = v4_0;
                                                                                v1_1.k = 11;
                                                                                v0_1 = v13_1.H(v1_1);
                                                                                if (v0_1 != v3_0) {
                                                                                    if (!((Boolean) v0_1).booleanValue()) {
                                                                                        if (v4_0 != (v9_0 - 1)) {
                                                                                        } else {
                                                                                            v1_1.a = v13_1;
                                                                                            v1_1.b = 0;
                                                                                            v1_1.c = 0;
                                                                                            v1_1.d = 0;
                                                                                            v1_1.k = 13;
                                                                                            v0_1 = v13_1.G(v12_1, v1_1);
                                                                                            if (v0_1 != v3_0) {
                                                                                                v4_2 = v13_1;
                                                                                                if (((Boolean) v0_1).booleanValue()) {
                                                                                                } else {
                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        v1_1.a = v13_1;
                                                                                        v1_1.b = v12_1;
                                                                                        v1_1.c = v10_0;
                                                                                        v1_1.d = 0;
                                                                                        v1_1.f = v9_0;
                                                                                        v1_1.g = v4_0;
                                                                                        v1_1.k = 12;
                                                                                        v0_1 = v13_1.v(v11_1, v1_1);
                                                                                        if (v0_1 != v3_0) {
                                                                                            v11_15 = v12_1;
                                                                                            v12_6 = v13_1;
                                                                                            if (((Boolean) v0_1).booleanValue()) {
                                                                                                Object v0_62 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                                boolean v6_17 = new StringBuilder();
                                                                                                v6_17.append("开始检测");
                                                                                                v6_17.append(v10_0);
                                                                                                v0_62.f(v6_17.toString());
                                                                                                Object v0_64 = com.yunke.helper.script.Script.a.n();
                                                                                                boolean v6_20 = new StringBuilder();
                                                                                                v6_20.append("name===");
                                                                                                v6_20.append(v10_0);
                                                                                                v6_20.append("-");
                                                                                                com.yunke.util.j.a(v0_64, v6_20.toString());
                                                                                                v1_1.a = v12_6;
                                                                                                v1_1.b = v11_15;
                                                                                                v1_1.c = v10_0;
                                                                                                v1_1.f = v9_0;
                                                                                                v1_1.g = v4_0;
                                                                                                v1_1.k = 14;
                                                                                                v0_1 = v12_6.N(v1_1);
                                                                                                if (v0_1 != v3_0) {
                                                                                                    Object v0_67 = ((Number) v0_1).intValue();
                                                                                                    boolean v6_23 = com.yunke.helper.script.Script.a.n();
                                                                                                    int v13_9 = new StringBuilder();
                                                                                                    v13_9.append("type----=");
                                                                                                    v13_9.append(v0_67);
                                                                                                    v13_9.append("---2222");
                                                                                                    com.yunke.util.j.a(v6_23, v13_9.toString());
                                                                                                    v1_1.a = v12_6;
                                                                                                    v1_1.b = v11_15;
                                                                                                    v1_1.c = v10_0;
                                                                                                    v1_1.f = v9_0;
                                                                                                    v1_1.g = v4_0;
                                                                                                    v1_1.h = v0_67;
                                                                                                    v1_1.k = 15;
                                                                                                    if (v12_6.A(v1_1) != v3_0) {
                                                                                                        v4_15 = v0_67;
                                                                                                        v0_68 = v10_0;
                                                                                                        v10_16 = v9_0;
                                                                                                        v9_3 = v4_0;
                                                                                                        v13_12 = v12_6;
                                                                                                        if (v4_15 > null) {
                                                                                                            v1_1.a = v13_12;
                                                                                                            v1_1.b = v11_15;
                                                                                                            v1_1.c = 0;
                                                                                                            v1_1.f = v10_16;
                                                                                                            v1_1.g = v9_3;
                                                                                                            v1_1.k = 18;
                                                                                                            if (v13_12.O(v0_68, v4_15, v1_1) != v3_0) {
                                                                                                                v4_0 = v9_3;
                                                                                                                v9_0 = v10_16;
                                                                                                                v10_13 = v11_15;
                                                                                                                v11_6 = v13_12;
                                                                                                                v1_1.a = v11_6;
                                                                                                                v1_1.b = v10_13;
                                                                                                                v1_1.f = v9_0;
                                                                                                                v1_1.g = v4_0;
                                                                                                                v1_1.k = 19;
                                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                                                                                                                    v1_1.a = v11_6;
                                                                                                                    v1_1.b = v10_13;
                                                                                                                    v1_1.f = v9_0;
                                                                                                                    v1_1.g = v4_0;
                                                                                                                    v1_1.k = 20;
                                                                                                                    if (v11_6.t(v1_1) != v3_0) {
                                                                                                                        v0_16 = v10_13;
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            if (v4_15 != -2) {
                                                                                                                Object v0_74 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("通讯录").w0(1);
                                                                                                                v1_1.a = v13_12;
                                                                                                                v1_1.b = v11_15;
                                                                                                                v1_1.c = 0;
                                                                                                                v1_1.f = v10_16;
                                                                                                                v1_1.g = v9_3;
                                                                                                                v1_1.k = 16;
                                                                                                                v0_1 = v0_74.l0(1500, v1_1);
                                                                                                                if (v0_1 != v3_0) {
                                                                                                                    v4_0 = v9_3;
                                                                                                                    v9_0 = v10_16;
                                                                                                                    v10_13 = v11_15;
                                                                                                                    v11_6 = v13_12;
                                                                                                                    if (((com.yunke.rpa.uni.UiObject) v0_1) == null) {
                                                                                                                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.api.By.a.f());
                                                                                                                    }
                                                                                                                    v1_1.a = v11_6;
                                                                                                                    v1_1.b = v10_13;
                                                                                                                    v1_1.f = v9_0;
                                                                                                                    v1_1.g = v4_0;
                                                                                                                    v1_1.k = 17;
                                                                                                                    if (kotlinx.coroutines.DelayKt.delay(500, v1_1) != v3_0) {
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(p18);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                v13_1 = v12_6;
                                                                                                v12_1 = v11_15;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                if (v4_0 == (v9_0 - 1)) {
                                                                    v1_1.a = v11_6;
                                                                    v1_1.b = 0;
                                                                    v1_1.k = 7;
                                                                    v0_1 = v11_6.G(v13_4, v1_1);
                                                                    if (v0_1 != v3_0) {
                                                                        v4_4 = v11_6;
                                                                        if (((Boolean) v0_1).booleanValue()) {
                                                                            v0_5 = v4_4;
                                                                            p18 = v6_0;
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            if (v4_0 == (v9_0 - 1)) {
                                                                v1_1.a = v11_6;
                                                                v1_1.b = 0;
                                                                v1_1.k = 6;
                                                                v0_1 = v11_6.G(v13_4, v1_1);
                                                                if (v0_1 != v3_0) {
                                                                    v4_4 = v11_6;
                                                                    if (((Boolean) v0_1).booleanValue()) {
                                                                    } else {
                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6_0);
                                                    }
                                                } else {
                                                    return v3_0;
                                                }
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6_0);
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    return v3_0;
                                }
                            } else {
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                            }
                        } else {
                            return v3_0;
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v6_0);
                    }
                } else {
                    return v3_0;
                }
            case 1:
                v4_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v4_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v4_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v4_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v4_0 = v1_1.g;
                v9_0 = v1_1.f;
                String v10_4 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v11_6 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_4 = v10_4;
                break;
            case 6:
                v4_4 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                v4_4 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                v4_0 = v1_1.g;
                v9_0 = v1_1.f;
                v10_0 = ((String) v1_1.e);
                v11_4 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v12_4 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v13_4 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v14_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                v4_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                break;
            case 10:
                v4_0 = v1_1.g;
                v9_0 = v1_1.f;
                v10_0 = ((String) v1_1.d);
                v11_1 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_1 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v13_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                break;
            case 11:
                v4_0 = v1_1.g;
                v9_0 = v1_1.f;
                v10_0 = ((String) v1_1.d);
                v11_1 = ((com.yunke.rpa.uni.UiObject) v1_1.c);
                v12_1 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v13_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                break;
            case 12:
                v4_0 = v1_1.g;
                v9_0 = v1_1.f;
                v10_0 = ((String) v1_1.c);
                v11_15 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v12_6 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                break;
            case 13:
                v4_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                break;
            case 14:
                v4_0 = v1_1.g;
                v9_0 = v1_1.f;
                v10_0 = ((String) v1_1.c);
                v11_15 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v12_6 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                break;
            case 15:
                v4_15 = v1_1.h;
                v9_3 = v1_1.g;
                v10_16 = v1_1.f;
                StringBuilder v11_19 = ((String) v1_1.c);
                java.util.Iterator v12_10 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v13_12 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                v0_68 = v11_19;
                v11_15 = v12_10;
                break;
            case 16:
                v4_0 = v1_1.g;
                v9_0 = v1_1.f;
                v10_13 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v11_6 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                break;
            case 17:
            case 18:
                v4_0 = v1_1.g;
                v9_0 = v1_1.f;
                v10_13 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v11_6 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                break;
            case 19:
                v4_0 = v1_1.g;
                v9_0 = v1_1.f;
                v10_13 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v11_6 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                break;
            case 20:
                v4_0 = v1_1.g;
                v9_0 = v1_1.f;
                v10_13 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v11_6 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                break;
            case 21:
                v4_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                p18 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测中");
        v6_0 = p18;
    }

    static synthetic Object D(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.C(p1, p2);
    }

    private final Object E(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final Object F(kotlin.coroutines.Continuation p7)
    {
        int v0 = 0;
        int v1_1 = com.yunke.common.utils.b0.e("key_zh_dead_powder", 0);
        int v2_3 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c.size();
        int v3_0 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
        com.yunke.repository.model.WechatTestDeadPowderModel v4 = 0;
        if (v3_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
            v3_0 = 0;
        }
        int v2_0 = (v2_3 - v3_0.getSendList().size());
        int v3_3 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
        if (v3_3 != 0) {
            v4 = v3_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
        }
        int v2_1 = (v2_0 - v4.getMStartIndex());
        if (v2_1 > 0) {
            v0 = v2_1;
        }
        com.yunke.common.utils.b0.q("key_zh_dead_powder", (v1_1 + v0));
        return kotlin.Unit.INSTANCE;
    }

    private final Object G(com.yunke.rpa.uni.UiObject p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "向下滚动");
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.helper.script.sendprivatemsg.GetMsgUtils.a.x(p2, com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.b));
    }

    private final Object H(kotlin.coroutines.Continuation p2)
    {
        Boolean v2_3 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c.size();
        int v0_0 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
            v0_0 = 0;
        }
        Boolean v2_1;
        if (v2_3 < v0_0.getMStartIndex()) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_1);
    }

    public static synthetic Object J(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, com.yunke.repository.model.WechatTestDeadPowderModel p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.I(p1, p2, p3);
    }

    private final Object K(com.yunke.repository.db.table.AppInstanceModel p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$i v0_2;
        if (!(p13 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$i)) {
            v0_2 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$i(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$i) p13);
            Object v1_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$i) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$i) p13).e = (v1_2 - -2147483648);
            }
        }
        Boolean v12_2;
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v2_2;
        Object v13_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                v0_2.a = this;
                v0_2.b = p12;
                v0_2.e = 1;
                if (this.E(v0_2) != v1_1) {
                    v2_2 = this;
                    v0_2.a = v2_2;
                    v0_2.b = p12;
                    v0_2.e = 2;
                    v13_1 = v2_2.u(v0_2);
                    if (v13_1 != v1_1) {
                        if (!((Boolean) v13_1).booleanValue()) {
                            if (p12 != null) {
                                if (com.yunke.helper.script.util.WechatScriptUtil.a.Z()) {
                                    v0_2.a = v2_2;
                                    v0_2.b = p12;
                                    v0_2.e = 6;
                                    v13_1 = v2_2.u(v0_2);
                                    if (v13_1 != v1_1) {
                                        if (!((Boolean) v13_1).booleanValue()) {
                                            v0_2.a = v2_2;
                                            v0_2.b = p12;
                                            v0_2.e = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(3000, v0_2) != v1_1) {
                                                v0_2.a = v2_2;
                                                v0_2.b = p12;
                                                v0_2.e = 8;
                                                v13_1 = v2_2.u(v0_2);
                                                if (v13_1 != v1_1) {
                                                    if (!((Boolean) v13_1).booleanValue()) {
                                                        int v3_1;
                                                        if (p12 == null) {
                                                            v3_1 = 0;
                                                        } else {
                                                            v3_1 = p12.getIndex();
                                                        }
                                                        if (com.yunke.helper.script.util.WechatScriptUtil.j0(com.yunke.helper.script.util.WechatScriptUtil.a, v3_1, 0, 2, 0)) {
                                                            v0_2.a = v2_2;
                                                            v0_2.b = p12;
                                                            v0_2.e = 9;
                                                            v13_1 = v2_2.u(v0_2);
                                                            if (v13_1 != v1_1) {
                                                                if (!((Boolean) v13_1).booleanValue()) {
                                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                                    v0_2.a = v2_2;
                                                                    v0_2.b = p12;
                                                                    v0_2.e = 10;
                                                                    v13_1 = v2_2.u(v0_2);
                                                                    if (v13_1 != v1_1) {
                                                                        if (!((Boolean) v13_1).booleanValue()) {
                                                                            v0_2.a = v2_2;
                                                                            v0_2.b = p12;
                                                                            v0_2.e = 11;
                                                                            v13_1 = v2_2.M(v0_2);
                                                                            if (v13_1 != v1_1) {
                                                                                if (((Boolean) v13_1).booleanValue()) {
                                                                                    v0_2.a = v2_2;
                                                                                    v0_2.b = p12;
                                                                                    v0_2.e = 13;
                                                                                    v13_1 = v2_2.u(v0_2);
                                                                                    if (v13_1 != v1_1) {
                                                                                        if (!((Boolean) v13_1).booleanValue()) {
                                                                                            v0_2.a = v2_2;
                                                                                            v0_2.b = 0;
                                                                                            v0_2.e = 14;
                                                                                            if (v2_2.C(p12, v0_2) != v1_1) {
                                                                                                v12_2 = v2_2;
                                                                                                v0_2.a = v12_2;
                                                                                                v0_2.e = 15;
                                                                                                v13_1 = v12_2.u(v0_2);
                                                                                                if (v13_1 != v1_1) {
                                                                                                    if (!((Boolean) v13_1).booleanValue()) {
                                                                                                        v0_2.a = 0;
                                                                                                        v0_2.e = 16;
                                                                                                        v13_1 = v12_2.w(v0_2);
                                                                                                        if (v13_1 != v1_1) {
                                                                                                            if (!((Boolean) v13_1).booleanValue()) {
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.h ^ 1));
                                                                                                            } else {
                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v1_1;
                                                                                                        }
                                                                                                    } else {
                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                                    }
                                                                                                } else {
                                                                                                    return v1_1;
                                                                                                }
                                                                                            } else {
                                                                                                return v1_1;
                                                                                            }
                                                                                        } else {
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                        }
                                                                                    } else {
                                                                                        return v1_1;
                                                                                    }
                                                                                } else {
                                                                                    v0_2.a = v2_2;
                                                                                    v0_2.b = p12;
                                                                                    v0_2.e = 12;
                                                                                    v13_1 = v2_2.M(v0_2);
                                                                                    if (v13_1 != v1_1) {
                                                                                        if (((Boolean) v13_1).booleanValue()) {
                                                                                        } else {
                                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                                        }
                                                                                    } else {
                                                                                        return v1_1;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v1_1;
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                        return v1_1;
                                                                    }
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                                return v1_1;
                                                            }
                                                        } else {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                    }
                                                } else {
                                                    return v1_1;
                                                }
                                            } else {
                                                return v1_1;
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                } else {
                                    com.yunke.rpa.api.By.a.U();
                                    v0_2.a = 0;
                                    v0_2.b = 0;
                                    v0_2.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                com.yunke.helper.util.g.Q(com.yunke.helper.UiApp.mContext);
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动微信中，请稍等...");
                                v0_2.a = v2_2;
                                v0_2.b = p12;
                                v0_2.e = 3;
                                if (kotlinx.coroutines.DelayKt.delay(3000, v0_2) != v1_1) {
                                    if (!com.yunke.helper.script.util.WechatScriptUtil.a.k()) {
                                    } else {
                                        v0_2.a = v2_2;
                                        v0_2.b = p12;
                                        v0_2.e = 4;
                                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                                        } else {
                                            return v1_1;
                                        }
                                    }
                                } else {
                                    return v1_1;
                                }
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                    return v1_1;
                }
            case 1:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 2:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 7:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 8:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 9:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 10:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 11:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 12:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 13:
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 14:
                v12_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 15:
                v12_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    static synthetic Object L(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.K(p1, p2);
    }

    private final Object M(kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$j)) {
            v0_3 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$j(this, p9);
        } else {
            v0_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$j) p9);
            com.yunke.rpa.uni.UiObject v1_3 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$j) p9).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$j) p9).c = (v1_3 - -2147483648);
            }
        }
        Boolean v9_11;
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$j v4 = v0_3;
        Boolean v9_1 = v4.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v4.c;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在进入消息列表页");
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "正在进入消息列表页");
            com.yunke.helper.accessibility.n.E1(1);
            v4.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                Boolean v9_10 = com.yunke.rpa.api.By.a.q("TextView").n0("通讯录").w0(1);
                v4.c = 2;
                v9_1 = v9_10.l0(1000, v4);
                if (v9_1 != v0_1) {
                    com.yunke.rpa.uni.UiObject v1_7 = ((com.yunke.rpa.uni.UiObject) v9_1);
                    if (v1_7 == null) {
                        v9_11 = 0;
                    } else {
                        v4.c = 3;
                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v4, 3, 0) != v0_1) {
                            v9_11 = kotlin.Unit.INSTANCE;
                        } else {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v1_1 == 2) {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v9_1);
                    }
                }
            }
        }
        if (v9_11 != null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    private final Object N(kotlin.coroutines.Continuation p29)
    {
        String v2_1;
        if (!(p29 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$k)) {
            v2_1 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$k(this, p29);
        } else {
            v2_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$k) p29);
            com.yunke.rpa.uni.UiObject v3_52 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$k) p29).d;
            if ((v3_52 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$k) p29).d = (v3_52 - -2147483648);
            }
        }
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$k v6 = v2_1;
        int v25;
        Object v4_5;
        int v15_0;
        int v5_15;
        com.yunke.rpa.uni.UiObject v3_16;
        com.yunke.rpa.uni.UiObject v3_1;
        Object v4_7;
        int v5_0;
        Object v4_8;
        Integer v1_1;
        int v5_1;
        int v5_18;
        Object v4_64;
        com.yunke.rpa.uni.UiObject v3_13;
        com.yunke.rpa.uni.UiObject v16_0;
        int v5_4;
        com.yunke.rpa.uni.UiObject v3_8;
        int v5_22;
        int v15_2;
        com.yunke.rpa.uni.UiObject v3_11;
        int v5_24;
        int v7_16;
        com.yunke.rpa.uni.UiObject v3_24;
        int v5_10;
        Object v4_0;
        com.yunke.rpa.uni.UiObject v3_22;
        com.yunke.rpa.uni.UiObject v11_1;
        Object v4_1;
        int v9_0;
        com.yunke.rpa.uni.UiObject v12_0;
        Object v4_2;
        int v5_30;
        Object v4_39;
        Object v4_76;
        String v19;
        Object v4_3;
        Object v4_4;
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v13_1;
        com.yunke.rpa.uni.UiObject v18_0;
        Integer v1_2 = v6.b;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                Integer v1_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发消息").w0(1);
                v6.a = this;
                v6.d = 1;
                v1_2 = v1_6.l0(1000, v6);
                if (v1_2 != v2_2) {
                    v3_24 = this;
                    Integer v1_7 = ((com.yunke.rpa.uni.UiObject) v1_2);
                    if (v1_7 == null) {
                        v19 = "选择付款方式";
                        v25 = "我知道了";
                        v1_1 = "android.widget.Button";
                        v18_0 = "返回";
                        v16_0 = 2;
                        v15_2 = "发消息";
                        v9_0 = 1000;
                        v5_4 = 0;
                        if (v5_4 != 0) {
                            v6.a = v3_24;
                            v6.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(v9_0, v6) != v2_2) {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v15_2);
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在转账检测中");
                                v15_0 = 1;
                                Object v4_19 = com.yunke.rpa.api.By.a.q("android.widget.ImageButton").w("更多功能按钮").w0(1);
                                v6.a = v3_24;
                                v6.d = 4;
                                v4_8 = v4_19.l0(1500, v6);
                                if (v4_8 != v2_2) {
                                    Object v4_20 = ((com.yunke.rpa.uni.UiObject) v4_8);
                                    if (v4_20 == null) {
                                        v5_10 = 0;
                                        if (v5_10 != 0) {
                                            v6.a = v3_24;
                                            v6.d = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(v9_0, v6) != v2_2) {
                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "更多功能按钮");
                                                Object v4_29 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("转账").w0(v15_0);
                                                v6.a = v3_24;
                                                v6.d = 7;
                                                v4_7 = v4_29.l0(v9_0, v6);
                                                if (v4_7 != v2_2) {
                                                    v13_1 = v3_24;
                                                    com.yunke.rpa.uni.UiObject v3_37 = ((com.yunke.rpa.uni.UiObject) v4_7);
                                                    if (v3_37 == null) {
                                                        v5_15 = 0;
                                                        if (v5_15 != 0) {
                                                            v6.a = v13_1;
                                                            v6.d = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(v9_0, v6) != v2_2) {
                                                                v3_16 = v13_1;
                                                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "转账");
                                                                Object v4_36 = com.yunke.rpa.api.By.a.z("¥编辑框").w0(v15_0);
                                                                v6.a = v3_16;
                                                                v6.d = 10;
                                                                v4_5 = v4_36.l0(v9_0, v6);
                                                                if (v4_5 != v2_2) {
                                                                    Object v4_37 = ((com.yunke.rpa.uni.UiObject) v4_5);
                                                                    if (v4_37 == null) {
                                                                        v5_18 = 0;
                                                                        if (v5_18 != 0) {
                                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "¥编辑框");
                                                                            Object v4_47 = com.yunke.rpa.api.By.a.q(v1_1).n0("转账").w0(v15_0);
                                                                            v6.a = v3_16;
                                                                            v6.d = 13;
                                                                            v4_4 = v4_47.l0(v9_0, v6);
                                                                            if (v4_4 != v2_2) {
                                                                                v12_0 = v3_16;
                                                                                com.yunke.rpa.uni.UiObject v3_43 = ((com.yunke.rpa.uni.UiObject) v4_4);
                                                                                if (v3_43 == null) {
                                                                                    v5_22 = 0;
                                                                                    if (v5_22 != 0) {
                                                                                        v3_1 = v12_0;
                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "转账");
                                                                                        v6.a = v3_1;
                                                                                        v6.d = 17;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(5000, v6) != v2_2) {
                                                                                            v6.a = v3_1;
                                                                                            v6.d = 18;
                                                                                            v4_3 = v3_1.u(v6);
                                                                                            if (v4_3 != v2_2) {
                                                                                                if (!((Boolean) v4_3).booleanValue()) {
                                                                                                    Object v4_63 = com.yunke.rpa.api.By.a.V0("根据国家相关法律法规，你需要进一步完善个人基本信息，以正常使用微信支付相关功能").w0(v15_0);
                                                                                                    v6.a = v3_1;
                                                                                                    v6.d = 19;
                                                                                                    v4_2 = v4_63.l0(2000, v6);
                                                                                                    if (v4_2 != v2_2) {
                                                                                                        if (((com.yunke.rpa.uni.UiObject) v4_2) == null) {
                                                                                                            v5_1 = v19;
                                                                                                            Object v4_69 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v5_1).w0(v15_0);
                                                                                                            v6.a = v3_1;
                                                                                                            v6.d = 22;
                                                                                                            v4_1 = v4_69.l0(3000, v6);
                                                                                                            if (v4_1 != v2_2) {
                                                                                                                if (((com.yunke.rpa.uni.UiObject) v4_1) == null) {
                                                                                                                    Object v4_74 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("的好友关系是否正常").w0(v15_0);
                                                                                                                    v6.a = v3_1;
                                                                                                                    v6.d = 23;
                                                                                                                    v4_0 = v4_74.l0(v9_0, v6);
                                                                                                                    if (v4_0 != v2_2) {
                                                                                                                        if (((com.yunke.rpa.uni.UiObject) v4_0) == null) {
                                                                                                                            v4_76 = v25;
                                                                                                                            v5_30 = 0;
                                                                                                                            int v7_15 = com.yunke.rpa.api.By.a.q("android.widget.TextView").o0("对方添加你为好友后才能发起转账").w0(v15_0);
                                                                                                                            v6.a = v3_1;
                                                                                                                            v6.d = 26;
                                                                                                                            v7_16 = v7_15.l0(v9_0, v6);
                                                                                                                            if (v7_16 != v2_2) {
                                                                                                                                if (((com.yunke.rpa.uni.UiObject) v7_16) == null) {
                                                                                                                                    v6.a = v3_1;
                                                                                                                                    v6.d = 29;
                                                                                                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                                                                                        Object v4_78 = com.yunke.rpa.api.By.a.q(v1_1).n0(v4_76).w0(v15_0);
                                                                                                                                        v6.a = v3_1;
                                                                                                                                        v6.d = 30;
                                                                                                                                        v4_64 = v4_78.l0(v9_0, v6);
                                                                                                                                        if (v4_64 != v2_2) {
                                                                                                                                            Object v4_79 = ((com.yunke.rpa.uni.UiObject) v4_64);
                                                                                                                                            if (v4_79 == null) {
                                                                                                                                                Object v4_82 = com.yunke.rpa.api.By.a.z("添加银行卡").w0(v15_0);
                                                                                                                                                v6.a = v3_1;
                                                                                                                                                v6.d = 32;
                                                                                                                                                v4_39 = v4_82.l0(4000, v6);
                                                                                                                                                if (v4_39 != v2_2) {
                                                                                                                                                    if (((com.yunke.rpa.uni.UiObject) v4_39) == null) {
                                                                                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "其它");
                                                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                                                                                                    } else {
                                                                                                                                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "未添加银行卡");
                                                                                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未添加银行卡");
                                                                                                                                                        v11_1 = v18_0;
                                                                                                                                                        Integer v1_13 = com.yunke.rpa.api.By.a.q(v1_1).n0(v11_1).w0(v15_0);
                                                                                                                                                        v6.a = v3_1;
                                                                                                                                                        v6.d = 33;
                                                                                                                                                        v1_2 = v1_13.l0(v9_0, v6);
                                                                                                                                                        if (v1_2 != v2_2) {
                                                                                                                                                            Integer v1_14 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                                                                                            if (v1_14 == null) {
                                                                                                                                                                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.h = v15_0;
                                                                                                                                                                com.yunke.helper.script.Script.a.P(3);
                                                                                                                                                                com.yunke.helper.task.data.z0.k("银行卡未绑定");
                                                                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(-2);
                                                                                                                                                            } else {
                                                                                                                                                                v6.a = v3_1;
                                                                                                                                                                v6.d = 34;
                                                                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v1_14, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v11_1);
                                                                                                                                                                    com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.h = v15_0;
                                                                                                                                                                    com.yunke.helper.script.Script.a.P(3);
                                                                                                                                                                    com.yunke.helper.task.data.z0.k("银行卡未绑定");
                                                                                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(-2);
                                                                                                                                                                } else {
                                                                                                                                                                    return v2_2;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            return v2_2;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    return v2_2;
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                v6.a = v3_1;
                                                                                                                                                v6.d = 31;
                                                                                                                                                if (com.yunke.rpa.uni.UiObject.B(v4_79, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                                                                                                } else {
                                                                                                                                                    return v2_2;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            return v2_2;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        return v2_2;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    Integer v1_27 = com.yunke.rpa.api.By.a.q(v1_1).n0(v4_76).w0(v15_0);
                                                                                                                                    v6.a = v3_1;
                                                                                                                                    v6.d = 27;
                                                                                                                                    v1_2 = v1_27.l0(v9_0, v6);
                                                                                                                                    if (v1_2 != v2_2) {
                                                                                                                                        Integer v1_28 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                                                                        if (v1_28 == null) {
                                                                                                                                            if (v5_30 != 0) {
                                                                                                                                                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.e = (com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.e + v15_0);
                                                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(v16_0);
                                                                                                                                            } else {
                                                                                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            v6.a = v3_1;
                                                                                                                                            v6.d = 28;
                                                                                                                                            if (com.yunke.rpa.uni.UiObject.B(v1_28, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                                                v5_30 = kotlin.Unit.INSTANCE;
                                                                                                                                            } else {
                                                                                                                                                return v2_2;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        return v2_2;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                return v2_2;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            Integer v1_36 = com.yunke.rpa.api.By.a.q(v1_1).n0(v25).w0(v15_0);
                                                                                                                            v5_0 = 0;
                                                                                                                            v6.a = 0;
                                                                                                                            v6.d = 24;
                                                                                                                            v1_2 = v1_36.l0(v9_0, v6);
                                                                                                                            if (v1_2 != v2_2) {
                                                                                                                                com.yunke.rpa.uni.UiObject v3_63 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                                                                if (v3_63 == null) {
                                                                                                                                    if (v5_0 != 0) {
                                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(v15_0);
                                                                                                                                    } else {
                                                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    v6.d = 25;
                                                                                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_63, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                                        v5_0 = kotlin.Unit.INSTANCE;
                                                                                                                                    } else {
                                                                                                                                        return v2_2;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                return v2_2;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        return v2_2;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), v5_1);
                                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                                                                                                                }
                                                                                                            } else {
                                                                                                                return v2_2;
                                                                                                            }
                                                                                                        } else {
                                                                                                            Integer v1_46 = com.yunke.rpa.api.By.a.V0("取消").w0(v15_0);
                                                                                                            v6.a = 0;
                                                                                                            v6.d = 20;
                                                                                                            v1_2 = v1_46.l0(v9_0, v6);
                                                                                                            if (v1_2 != v2_2) {
                                                                                                                com.yunke.rpa.uni.UiObject v3_69 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                                                                if (v3_69 == null) {
                                                                                                                } else {
                                                                                                                    v6.d = 21;
                                                                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_69, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                                    } else {
                                                                                                                        return v2_2;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                return v2_2;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        return v2_2;
                                                                                                    }
                                                                                                } else {
                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(0);
                                                                                                }
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    } else {
                                                                                        com.yunke.rpa.uni.UiObject v3_48 = com.yunke.rpa.api.By.a.q(v1_1).v("转账").w0(v15_0);
                                                                                        v6.a = v12_0;
                                                                                        v6.d = 15;
                                                                                        v3_11 = v3_48.l0(v9_0, v6);
                                                                                        if (v3_11 != v2_2) {
                                                                                            com.yunke.rpa.uni.UiObject v3_49 = ((com.yunke.rpa.uni.UiObject) v3_11);
                                                                                            if (v3_49 == null) {
                                                                                                v5_24 = 0;
                                                                                                if (v5_24 != 0) {
                                                                                                } else {
                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                                                }
                                                                                            } else {
                                                                                                v6.a = v12_0;
                                                                                                v6.d = 16;
                                                                                                if (com.yunke.rpa.uni.UiObject.B(v3_49, 0, 0, v6, 3, 0) != v2_2) {
                                                                                                    v3_8 = v12_0;
                                                                                                    v5_24 = kotlin.Unit.INSTANCE;
                                                                                                    v12_0 = v3_8;
                                                                                                } else {
                                                                                                    return v2_2;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    v6.a = v12_0;
                                                                                    v6.d = 14;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_43, 0, 0, v6, 3, 0) != v2_2) {
                                                                                        v3_13 = v12_0;
                                                                                        v5_22 = kotlin.Unit.INSTANCE;
                                                                                        v12_0 = v3_13;
                                                                                    } else {
                                                                                        return v2_2;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                                        }
                                                                    } else {
                                                                        v6.a = v3_16;
                                                                        v6.d = 11;
                                                                        if (v4_37.N0("0.01", v6) != v2_2) {
                                                                            v6.a = v3_16;
                                                                            v6.d = 12;
                                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                                                                                v5_18 = kotlin.Unit.INSTANCE;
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
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                                        }
                                                    } else {
                                                        v6.a = v13_1;
                                                        v6.d = 8;
                                                        if (com.yunke.rpa.uni.UiObject.B(v3_37, 0, 0, v6, 3, 0) != v2_2) {
                                                            v3_22 = v13_1;
                                                            v5_15 = kotlin.Unit.INSTANCE;
                                                            v13_1 = v3_22;
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                                        }
                                    } else {
                                        v6.a = v3_24;
                                        v6.d = 5;
                                        if (com.yunke.rpa.uni.UiObject.B(v4_20, 0, 0, v6, 3, 0) != v2_2) {
                                            v5_10 = kotlin.Unit.INSTANCE;
                                        } else {
                                            return v2_2;
                                        }
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
                        }
                    } else {
                        v6.a = v3_24;
                        v6.d = 2;
                        v19 = "选择付款方式";
                        v25 = "我知道了";
                        v16_0 = 2;
                        v1_1 = "android.widget.Button";
                        v15_2 = "发消息";
                        v18_0 = "返回";
                        v9_0 = 1000;
                        if (com.yunke.rpa.uni.UiObject.B(v1_7, 0, 0, v6, 3, 0) != v2_2) {
                            v5_4 = kotlin.Unit.INSTANCE;
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_24 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 2:
                v3_24 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_2 = "发消息";
                v9_0 = 1000;
                break;
            case 3:
                v3_24 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_2 = "发消息";
                v9_0 = 1000;
                break;
            case 4:
                v3_24 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_8 = v1_2;
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 5:
                v3_24 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 6:
                v3_24 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 7:
                v3_24 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_7 = v1_2;
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 8:
                v3_22 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 9:
                v3_16 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 10:
                v3_16 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_5 = v1_2;
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 11:
                v3_16 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 12:
                v3_16 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 13:
                v3_16 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_4 = v1_2;
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 14:
                v3_13 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 15:
                com.yunke.rpa.uni.UiObject v3_10 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v12_0 = v3_10;
                v19 = "选择付款方式";
                v25 = "我知道了";
                v3_11 = v1_2;
                v16_0 = 2;
                v1_1 = "android.widget.Button";
                v15_0 = 1;
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 16:
                v3_8 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 17:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 18:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_3 = v1_2;
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 19:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_2 = v1_2;
                v19 = "选择付款方式";
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 21:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 22:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_1 = v1_2;
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v5_1 = "选择付款方式";
                v9_0 = 1000;
                break;
            case 23:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_0 = v1_2;
                v25 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v16_0 = 2;
                v15_0 = 1;
                v9_0 = 1000;
                break;
            case 24:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v15_0 = 1;
                v5_0 = 0;
                break;
            case 25:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v15_0 = 1;
                break;
            case 26:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_16 = v1_2;
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v9_0 = 1000;
                v4_76 = "我知道了";
                v16_0 = 2;
                v15_0 = 1;
                v5_30 = 0;
                break;
            case 27:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v16_0 = 2;
                v15_0 = 1;
                v5_30 = 0;
                break;
            case 28:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v16_0 = 2;
                v15_0 = 1;
                break;
            case 29:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v15_0 = 1;
                v4_76 = "我知道了";
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 30:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_64 = v1_2;
                v15_0 = 1;
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 31:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
            case 32:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_39 = v1_2;
                v15_0 = 1;
                v1_1 = "android.widget.Button";
                v18_0 = "返回";
                v9_0 = 1000;
                break;
            case 33:
                v3_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v15_0 = 1;
                v11_1 = "返回";
                break;
            case 34:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v15_0 = 1;
                v11_1 = "返回";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
    }

    private final Object O(String p22, int p23, kotlin.coroutines.Continuation p24)
    {
        String v2_1;
        if (!(p24 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$l)) {
            v2_1 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$l(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$l) p24);
            int v3_18 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$l) p24).f;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$l) p24).f = (v3_18 - -2147483648);
            }
        }
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$l v6 = v2_1;
        int v3_10;
        String v7_15;
        Boolean v9_1;
        int v19;
        Boolean v9_4;
        int v3_0;
        String v5_1;
        int v24_1;
        Object v1_15;
        Object v1_1;
        int v15;
        int v4_6;
        String v7_9;
        int v4_1;
        String v13_1;
        int v4_13;
        int v3_8;
        long v10;
        Object v1_2 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8_1 = 0;
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                Object v1_6 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("更多信息").w0(1);
                v6.a = this;
                v6.b = p22;
                v6.c = p23;
                v6.f = 1;
                Object v1_7 = v1_6.l0(2000, v6);
                if (v1_7 != v2_2) {
                    v4_6 = v1_7;
                    v1_1 = p22;
                    v3_0 = p23;
                    v5_1 = this;
                    int v4_8 = ((com.yunke.rpa.uni.UiObject) v4_6);
                    if (v4_8 == 0) {
                        int v16 = v5_1;
                        v24_1 = 1;
                        v15 = 0;
                        v10 = 1000;
                        v19 = 0;
                        v4_1 = v1_1;
                        if (v8_1 != 0) {
                            v6.a = v5_1;
                            v6.b = v4_1;
                            v6.c = v3_0;
                            v6.f = 3;
                            if (kotlinx.coroutines.DelayKt.delay(v10, v6) != v2_2) {
                                int v8_2 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                                if (v8_2 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                                    v8_2 = v15;
                                }
                                if (!v8_2.isDel()) {
                                    Object v1_13 = com.yunke.rpa.api.By.a.R0("设置备注和标签").m("TextView");
                                    v6.a = v5_1;
                                    v6.b = v4_1;
                                    v6.c = v3_0;
                                    v6.f = 5;
                                    v1_2 = v1_13.l0(2000, v6);
                                    if (v1_2 != v2_2) {
                                        Object v1_14 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                        if (v1_14 != null) {
                                            v3_8 = v1_14;
                                            v1_15 = v3_0;
                                            v9_1 = v4_1;
                                            v13_1 = v5_1;
                                            v6.a = v13_1;
                                            v6.b = v9_1;
                                            v6.c = v1_15;
                                            v6.f = 7;
                                            if (com.yunke.rpa.uni.UiObject.B(v3_8, 0, 0, v6, 3, 0) != v2_2) {
                                                v3_10 = v1_15;
                                                v6.a = v13_1;
                                                v6.b = v9_1;
                                                v6.c = v3_10;
                                                v6.f = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v2_2) {
                                                    v6.a = v13_1;
                                                    v6.b = v9_1;
                                                    v6.c = v3_10;
                                                    v6.f = 9;
                                                    v1_2 = v13_1.u(v6);
                                                    if (v1_2 != v2_2) {
                                                        if (!((Boolean) v1_2).booleanValue()) {
                                                            int v8_4 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                                                            if (v8_4 == 0) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                                                                v8_4 = v15;
                                                            }
                                                            if (!v8_4.isRemark()) {
                                                                v4_13 = v24_1;
                                                                int v8_10 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                                                                if (v8_10 == 0) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                                                                    v8_10 = v15;
                                                                }
                                                                if (!v8_10.isAddLab()) {
                                                                    v6.a = v15;
                                                                    v6.b = v15;
                                                                    v6.f = 16;
                                                                    v1_2 = com.yunke.helper.script.util.WechatScriptUtil.a.n0(v6);
                                                                    if (v1_2 != v2_2) {
                                                                        if (android.text.TextUtils.isEmpty(((String) v1_2))) {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_13);
                                                                        } else {
                                                                            com.yunke.rpa.api.By.a.f();
                                                                            v6.f = 17;
                                                                            v7_9 = 500;
                                                                            if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                                                                                com.yunke.rpa.api.By.a.f();
                                                                                v6.f = 18;
                                                                                if (kotlinx.coroutines.DelayKt.delay(v7_9, v6) != v2_2) {
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19);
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
                                                                    int v3_11;
                                                                    Object v1_44 = new com.yunke.common.net.entity.WhatsAppFriendInfoEntity();
                                                                    if (v3_10 != v4_13) {
                                                                        v3_11 = "被删除";
                                                                    } else {
                                                                        v3_11 = "被拉黑";
                                                                    }
                                                                    v1_44.setAddLabels(v3_11);
                                                                    v6.a = v15;
                                                                    v6.b = v15;
                                                                    v6.f = 14;
                                                                    if (v13_1.s(v1_44, v6) != v2_2) {
                                                                        v6.f = 15;
                                                                        if (kotlinx.coroutines.DelayKt.delay(v10, v6) != v2_2) {
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                }
                                                            } else {
                                                                String v5_11;
                                                                Object v1_26 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                                                int v4_14 = v1_26.a();
                                                                String v5_9 = new StringBuilder();
                                                                v5_9.append("正在修改");
                                                                v5_9.append(v9_1);
                                                                v5_9.append("的备注");
                                                                v4_14.f(v5_9.toString());
                                                                v4_13 = v24_1;
                                                                if (v3_10 != v4_13) {
                                                                    v5_11 = "A00被删除";
                                                                } else {
                                                                    v5_11 = "A00被拉黑";
                                                                }
                                                                if (!v13_1.z(v9_1)) {
                                                                    String v7_14 = new StringBuilder();
                                                                    v7_14.append(v5_11);
                                                                    v7_14.append("_");
                                                                    v7_14.append(v9_1);
                                                                    v7_15 = v7_14.toString();
                                                                } else {
                                                                    v7_15 = v9_1;
                                                                }
                                                                Object v1_27 = v1_26.a();
                                                                int v8_7 = new StringBuilder();
                                                                v8_7.append("备注--");
                                                                v8_7.append(v7_15);
                                                                v1_27.f(v8_7.toString());
                                                                v6.a = v13_1;
                                                                v6.b = v7_15;
                                                                v6.c = v3_10;
                                                                v6.f = 10;
                                                                v1_2 = com.yunke.helper.script.util.WechatScriptUtil.a.f(v5_11, v9_1, v6);
                                                                if (v1_2 != v2_2) {
                                                                    v9_4 = v13_1;
                                                                    Object v1_29 = ((String) v1_2);
                                                                    if ((v1_29 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual("没有进入到设置备注和标签页", v1_29))) {
                                                                        if ((v1_29 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual("没有找到输入框", v1_29))) {
                                                                            if (!android.text.TextUtils.isEmpty(v1_29)) {
                                                                                v13_1 = v9_4;
                                                                            } else {
                                                                                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.d.add(v7_15);
                                                                            }
                                                                        } else {
                                                                            com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.d.add(v7_15);
                                                                            com.yunke.rpa.api.By.a.f();
                                                                            v6.a = v9_4;
                                                                            v6.b = v15;
                                                                            v6.c = v3_10;
                                                                            v6.f = 12;
                                                                            if (kotlinx.coroutines.DelayKt.delay(v10, v6) != v2_2) {
                                                                                com.yunke.rpa.api.By.a.f();
                                                                                v6.a = v9_4;
                                                                                v6.c = v3_10;
                                                                                v6.f = 13;
                                                                                if (kotlinx.coroutines.DelayKt.delay(v10, v6) != v2_2) {
                                                                                } else {
                                                                                    return v2_2;
                                                                                }
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        com.yunke.rpa.api.By.a.f();
                                                                        v6.a = v9_4;
                                                                        v6.b = v15;
                                                                        v6.c = v3_10;
                                                                        v6.f = 11;
                                                                        if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19);
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            Object v1_18 = com.yunke.rpa.api.By.a.R0("设置朋友资料").m("TextView");
                                            v6.a = v5_1;
                                            v6.b = v4_1;
                                            v6.c = v3_0;
                                            v6.f = 6;
                                            v1_2 = v1_18.l0(2000, v6);
                                            if (v1_2 != v2_2) {
                                                v9_1 = v4_1;
                                                v13_1 = v5_1;
                                                Object v1_19 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                if (v1_19 != null) {
                                                    v3_8 = v1_19;
                                                    v1_15 = v3_0;
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19);
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    Object v1_62 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                    int v3_15 = new StringBuilder();
                                    v3_15.append("正在删除");
                                    v3_15.append(v4_1);
                                    v1_62.f(v3_15.toString());
                                    v6.a = v15;
                                    v6.b = v15;
                                    v6.f = 4;
                                    v1_2 = com.yunke.helper.script.util.WechatScriptUtil.a.u(v6);
                                    if (v1_2 != v2_2) {
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19);
                        }
                    } else {
                        v6.a = v5_1;
                        v6.b = v1_1;
                        v6.c = v3_0;
                        v6.f = 2;
                        v15 = 0;
                        v24_1 = 1;
                        v10 = 1000;
                        v19 = 0;
                        if (com.yunke.rpa.uni.UiObject.B(v4_8, 0, 0, v6, 3, 0) != v2_2) {
                            v4_1 = v1_1;
                            v8_1 = kotlin.Unit.INSTANCE;
                        } else {
                            return v2_2;
                        }
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_0 = v6.c;
                int v4_5 = ((String) v6.b);
                v5_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_6 = v1_2;
                v1_1 = v4_5;
                break;
            case 2:
                v3_0 = v6.c;
                v4_1 = ((String) v6.b);
                v5_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = 1;
                v15 = 0;
                v10 = 1000;
                v19 = 0;
                break;
            case 3:
                v3_0 = v6.c;
                v4_1 = ((String) v6.b);
                v5_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = 1;
                v15 = 0;
                v10 = 1000;
                v19 = 0;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = 1;
                break;
            case 5:
                v3_0 = v6.c;
                v4_1 = ((String) v6.b);
                v5_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = 1;
                v15 = 0;
                v10 = 1000;
                v19 = 0;
                break;
            case 6:
                v3_0 = v6.c;
                v9_1 = ((String) v6.b);
                v13_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = 1;
                v15 = 0;
                v10 = 1000;
                v19 = 0;
                break;
            case 7:
                v3_10 = v6.c;
                v9_1 = ((String) v6.b);
                v13_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = 1;
                v15 = 0;
                v10 = 1000;
                v19 = 0;
                break;
            case 8:
                v3_10 = v6.c;
                v9_1 = ((String) v6.b);
                v13_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = 1;
                v15 = 0;
                v10 = 1000;
                v19 = 0;
                break;
            case 9:
                v3_10 = v6.c;
                v9_1 = ((String) v6.b);
                v13_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v24_1 = 1;
                v15 = 0;
                v10 = 1000;
                v19 = 0;
                break;
            case 10:
                v3_10 = v6.c;
                Boolean v9_8 = ((String) v6.b);
                v13_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_13 = 1;
                v15 = 0;
                v7_15 = v9_8;
                v10 = 1000;
                v19 = 0;
                break;
            case 11:
            case 13:
                v3_10 = v6.c;
                v9_4 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_13 = 1;
                v15 = 0;
                v10 = 1000;
                v19 = 0;
                break;
            case 12:
                v3_10 = v6.c;
                v9_4 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_13 = 1;
                v15 = 0;
                v10 = 1000;
                v19 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_13 = 1;
                v15 = 0;
                v10 = 1000;
                v19 = 0;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_13 = 1;
                v15 = 0;
                v19 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_13 = 1;
                v19 = 0;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_9 = 500;
                v19 = 0;
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v19);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (!android.text.TextUtils.isEmpty(((String) v1_2))) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
        }
    }

    public static final synthetic Object a(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, com.yunke.common.net.entity.WhatsAppFriendInfoEntity p1, kotlin.coroutines.Continuation p2)
    {
        return p0.s(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.t(p1);
    }

    public static final synthetic Object c(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.u(p1);
    }

    public static final synthetic Object d(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.v(p1, p2);
    }

    public static final synthetic Object e(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.w(p1);
    }

    public static final synthetic Object f(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.x(p1);
    }

    public static final synthetic Object g(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.y(p1);
    }

    public static final synthetic Object h(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.A(p1);
    }

    public static final synthetic Object i(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.B(p1, p2);
    }

    public static final synthetic Object j(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.C(p1, p2);
    }

    public static final synthetic Object k(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.E(p1);
    }

    public static final synthetic Object l(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.F(p1);
    }

    public static final synthetic Object m(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, com.yunke.rpa.uni.UiObject p1, kotlin.coroutines.Continuation p2)
    {
        return p0.G(p1, p2);
    }

    public static final synthetic Object n(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.H(p1);
    }

    public static final synthetic Object o(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, com.yunke.repository.db.table.AppInstanceModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.K(p1, p2);
    }

    public static final synthetic Object p(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.M(p1);
    }

    public static final synthetic Object q(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.N(p1);
    }

    public static final synthetic Object r(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p0, String p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.O(p1, p2, p3);
    }

    private final Object s(com.yunke.common.net.entity.WhatsAppFriendInfoEntity p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$a v0_2;
        if (!(p13 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$a)) {
            v0_2 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$a(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$a) p13);
            Object v1_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$a) p13).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$a) p13).d = (v1_2 - -2147483648);
            }
        }
        Object v13_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_1);
                v0_2.a = p12;
                v0_2.d = 1;
                v13_1 = com.yunke.helper.script.util.WechatScriptUtil.a.C0(v0_2);
                if (v13_1 != v1_1) {
                    Object v13_10 = ((String) v13_1);
                    if (android.text.TextUtils.isEmpty(v13_10)) {
                        v0_2.a = p12;
                        v0_2.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                            Object v13_17 = com.yunke.helper.script.Script.a.n();
                            int v2_10 = p12.getAddLabels();
                            String v5_4 = new StringBuilder();
                            v5_4.append("添加标签111----");
                            v5_4.append(v2_10);
                            com.yunke.util.j.a(v13_17, v5_4.toString());
                            Object v13_18 = p12.getAddLabels();
                            if ((v13_18 != null) && (v13_18.length() != 0)) {
                                String v5_5 = p12.getAddLabels();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "infoEntity.addLabels");
                                java.util.List v12_1 = kotlin.text.StringsKt.split$default(v5_5, new String[] {","}), 0, 0, 6, 0);
                                v0_2.a = 0;
                                v0_2.d = 4;
                                v13_1 = com.yunke.helper.script.util.WechatScriptUtil.a.d(v12_1, v0_2);
                                if (v13_1 != v1_1) {
                                    Object v13_2 = ((String) v13_1);
                                    if (v13_2 == null) {
                                        v0_2.d = 7;
                                        if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                                            v0_2.d = 8;
                                            if (com.yunke.helper.script.util.WechatScriptUtil.a.A0(v0_2) != v1_1) {
                                                v0_2.a = 0;
                                                v0_2.d = 9;
                                                if (com.yunke.helper.script.util.WechatScriptUtil.a.b0(v0_2) != v1_1) {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
                                        java.util.List v12_8 = com.yunke.helper.script.Script.a.n();
                                        int v2_2 = new StringBuilder();
                                        v2_2.append("addLabels-----");
                                        v2_2.append(v13_2);
                                        com.yunke.util.j.a(v12_8, v2_2.toString());
                                        v0_2.d = 5;
                                        if (com.yunke.helper.script.util.WechatScriptUtil.a.z(v0_2) != v1_1) {
                                            v0_2.d = 6;
                                            if (com.yunke.helper.script.util.WechatScriptUtil.a.b0(v0_2) != v1_1) {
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
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        int v2_7 = com.yunke.helper.script.Script.a.n();
                        String v5_1 = new StringBuilder();
                        v5_1.append("backType----------");
                        v5_1.append(v13_10);
                        com.yunke.util.j.a(v2_7, v5_1.toString());
                        v0_2.a = p12;
                        v0_2.d = 2;
                        if (com.yunke.helper.script.util.WechatScriptUtil.a.C0(v0_2) != v1_1) {
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            case 1:
                p12 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 2:
                p12 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 3:
                p12 = ((com.yunke.common.net.entity.WhatsAppFriendInfoEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v13_1);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v13_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    private final Object t(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$b)) {
            v0_2 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$b(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$b) p10);
            Object v1_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$b) p10).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$b) p10).d = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v2_1;
        Object v10_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v2_0 = v0_2.d;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.i = 0;
            v2_1 = this;
            if (com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.i <= 8) {
                v0_2.a = v2_1;
                v0_2.d = 1;
                v10_1 = v2_1.u(v0_2);
                if (v10_1 != v1_1) {
                    if (!((Boolean) v10_1).booleanValue()) {
                        Object v10_11 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("通讯录").w0(1);
                        v0_2.a = v2_1;
                        v0_2.d = 2;
                        v10_1 = v10_11.l0(1500, v0_2);
                        if (v10_1 != v1_1) {
                            if (((com.yunke.rpa.uni.UiObject) v10_1) == null) {
                                com.yunke.rpa.api.By.a.f();
                                v0_2.a = v2_1;
                                v0_2.d = 3;
                                if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) == v1_1) {
                                }
                            } else {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v10_1);
                    }
                }
            }
        }
        return v1_1;
    }

    private final Object u(kotlin.coroutines.Continuation p4)
    {
        if (!com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.h) {
            String v4_4 = com.yunke.helper.script.Script.a;
            boolean v1 = v4_4.h();
            if (v1) {
                int v2_0 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.j;
                if (v2_0 == 0) {
                    com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.j = (v2_0 + 1);
                    com.yunke.util.j.a(v4_4.n(), "任务主动中断");
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object v(com.yunke.rpa.uni.UiObject p17, kotlin.coroutines.Continuation p18)
    {
        kotlin.jvm.internal.Ref$BooleanRef v2_1;
        if (!(p18 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$c)) {
            v2_1 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$c(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$c) p18);
            kotlin.jvm.internal.Ref$BooleanRef v3_12 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$c) p18).f;
            if ((v3_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$c) p18).f = (v3_12 - -2147483648);
            }
        }
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$c v6 = v2_1;
        kotlin.jvm.internal.Ref$BooleanRef v3_2;
        kotlin.jvm.internal.Ref$BooleanRef v3_7;
        kotlin.jvm.internal.Ref$BooleanRef v2_3;
        kotlin.jvm.internal.Ref$BooleanRef v4_4;
        Boolean v1_9;
        Boolean v1_3 = v6.d;
        kotlin.jvm.internal.Ref$BooleanRef v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v6.a = this;
                v6.f = 1;
                if (com.yunke.rpa.uni.UiObject.B(p17, 0, 0, v6, 3, 0) != v2_2) {
                    v3_7 = this;
                    v6.a = v3_7;
                    v6.f = 2;
                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v2_2) {
                        Boolean v1_39 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                        if (v1_39 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                            v1_39 = 0;
                        }
                        if (!android.text.TextUtils.isEmpty(v1_39.getLabelStr())) {
                            Boolean v1_45 = com.yunke.rpa.api.By.a.q("android.widget.TextView").v("该账号已无法使用").w0(1);
                            v6.a = v3_7;
                            v6.f = 3;
                            v1_3 = v1_45.l0(1000, v6);
                            if (v1_3 != v2_2) {
                                if (((com.yunke.rpa.uni.UiObject) v1_3) == null) {
                                    Boolean v1_2 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("音视频通话").w0(1);
                                    v6.a = v3_7;
                                    v6.f = 5;
                                    v1_3 = v1_2.l0(1000, v6);
                                    if (v1_3 != v2_2) {
                                        if (((com.yunke.rpa.uni.UiObject) v1_3) != null) {
                                            v6.a = v3_7;
                                            v6.f = 7;
                                            v1_3 = v3_7.u(v6);
                                            if (v1_3 != v2_2) {
                                                if (!((Boolean) v1_3).booleanValue()) {
                                                    Boolean v1_8 = com.yunke.helper.script.Script.a;
                                                    kotlin.jvm.internal.Ref$BooleanRef v4_2 = v1_8.n();
                                                    String v5_0 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                                                    if (v5_0 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                                                        v5_0 = 0;
                                                    }
                                                    String v5_1 = v5_0.getLabelStr();
                                                    String v7_1 = new StringBuilder();
                                                    v7_1.append("labels----");
                                                    v7_1.append(v5_1);
                                                    com.yunke.util.j.a(v4_2, v7_1.toString());
                                                    v4_4 = new kotlin.jvm.internal.Ref$BooleanRef();
                                                    String v5_3 = com.yunke.helper.util.h.m();
                                                    if (v5_3 == null) {
                                                        v1_9 = 0;
                                                        if (v1_9 != null) {
                                                            if (v4_4.element) {
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_4.element);
                                                            } else {
                                                                com.yunke.rpa.api.By.a.f();
                                                                v6.a = v4_4;
                                                                v6.b = 0;
                                                                v6.c = 0;
                                                                v6.f = 9;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                                                    v2_3 = v4_4;
                                                                    v4_4 = v2_3;
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_4.element);
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        }
                                                    } else {
                                                        String v5_5 = v5_3.getText().toString();
                                                        Boolean v1_10 = v1_8.n();
                                                        String v7_3 = new StringBuilder();
                                                        v7_3.append("获取labels----");
                                                        v7_3.append(v5_5);
                                                        com.yunke.util.j.a(v1_10, v7_3.toString());
                                                        if (android.text.TextUtils.isEmpty(v5_5)) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                        } else {
                                                            v6.a = v3_7;
                                                            v6.b = v4_4;
                                                            v6.c = v4_4;
                                                            v6.f = 8;
                                                            v1_3 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.a.B(v5_5, v6);
                                                            if (v1_3 != v2_2) {
                                                                v3_2 = v4_4;
                                                                v3_2.element = (((Boolean) v1_3).booleanValue() ^ 1);
                                                                v1_9 = kotlin.Unit.INSTANCE;
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            com.yunke.rpa.api.By.a.f();
                                            v6.a = 0;
                                            v6.f = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(500, v6) != v2_2) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    com.yunke.rpa.api.By.a.f();
                                    v6.a = 0;
                                    v6.f = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v6) != v2_2) {
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_7 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 2:
                v3_7 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v3_7 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 5:
                v3_7 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 7:
                v3_7 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 8:
                v3_2 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.c);
                v4_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.b);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 9:
                v2_3 = ((kotlin.jvm.internal.Ref$BooleanRef) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    private final Object w(kotlin.coroutines.Continuation p6)
    {
        int v6_1 = com.yunke.helper.script.Script.a.n();
        int v0_4 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c.size();
        int v1_0 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
        com.yunke.repository.model.WechatTestDeadPowderModel v2 = 0;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
            v1_0 = 0;
        }
        int v1_1 = v1_0.getEndIndex();
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append(v0_4);
        v4_1.append("------endIndex==");
        v4_1.append(v1_1);
        com.yunke.util.j.a(v6_1, v4_1.toString());
        int v6_2 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
        if (v6_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
            v6_2 = 0;
        }
        int v0_2 = 0;
        if (v6_2.getEndIndex() >= 0) {
            int v6_5 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c.size();
            int v1_2 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
            if (v1_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                v1_2 = 0;
            }
            int v6_6 = (v6_5 - v1_2.getMStartIndex());
            int v1_4 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
            if (v1_4 != 0) {
                v2 = v1_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
            }
            if (v6_6 >= v2.getEndIndex()) {
                v0_2 = 1;
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_2);
    }

    private final Object x(kotlin.coroutines.Continuation p9)
    {
        com.yunke.rpa.api.By v0_2;
        if (!(p9 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$d)) {
            v0_2 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$d(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$d) p9);
            Object v1_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$d) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$d) p9).c = (v1_2 - -2147483648);
            }
        }
        Boolean v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            String v2_1 = com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_TEXTVIEW;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "ID_SET_REMARK_LABLE_LABLE_TEXTVIEW");
            Boolean v9_4 = com.yunke.rpa.api.By.a.X(v2_1).w0(1);
            v0_2.c = 1;
            v9_1 = v9_4.l0(1500, v0_2);
            if (v9_1 != v1_1) {
                Boolean v9_5 = ((com.yunke.rpa.uni.UiObject) v9_1);
                if (v9_5 == null) {
                    String v2_2 = com.yunke.helper.util.WechatUI.ID_SET_REMARK_LABLE_LABLE_VIEWGROUP;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "ID_SET_REMARK_LABLE_LABLE_VIEWGROUP");
                    Boolean v9_8 = com.yunke.rpa.api.By.a.X(v2_2).w0(1);
                    v0_2.c = 2;
                    v9_1 = v9_8.l0(1500, v0_2);
                    if (v9_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    com.yunke.rpa.api.By.a.v(v9_5.unwrap());
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v9_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v9_1);
                }
            }
        }
        Boolean v9_13 = ((com.yunke.rpa.uni.UiObject) v9_1);
        if (v9_13 == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            com.yunke.rpa.api.By.a.v(v9_13.unwrap());
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object y(kotlin.coroutines.Continuation p8)
    {
        int v0_2;
        if (!(p8 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$e)) {
            v0_2 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$e(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$e) p8);
            int v1_2 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$e) p8).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$e) p8).c = (v1_2 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v8_1 = v0_2.a;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            v0_2.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                int v2_1 = com.yunke.helper.util.WechatUI.ID_ADDRESS_BOOK_LIST_VIEW;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "ID_ADDRESS_BOOK_LIST_VIEW");
                com.yunke.rpa.uni.UiObject v8_5 = com.yunke.rpa.api.By.a.X(v2_1).w0(1);
                v0_2.c = 2;
                v8_1 = v8_5.l0(2000, v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        com.yunke.rpa.uni.UiObject v8_8 = ((com.yunke.rpa.uni.UiObject) v8_1);
        if (v8_8 == null) {
            com.yunke.rpa.uni.UiObject v8_12 = com.yunke.rpa.api.By.a.q("android.widget.ListView").w0(1).F(2000);
            if ((v8_12 != null) && (!v8_12.isEmpty())) {
                int v1_6 = v8_12.size();
                if (v1_6 == 1) {
                    v8_8 = ((com.yunke.rpa.uni.UiObject) v8_12.get(0));
                } else {
                    if (v1_6 == 2) {
                        v8_8 = ((com.yunke.rpa.uni.UiObject) v8_12.get(0));
                    } else {
                        v8_8 = 0;
                    }
                }
            } else {
                return 0;
            }
        }
        if (v8_8 != null) {
            return v8_8;
        } else {
            return 0;
        }
    }

    private final boolean z(String p6)
    {
        java.util.Iterator v0_0 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.f;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.Iterator v0_1 = v0_0.iterator();
            while (v0_1.hasNext()) {
                if (kotlin.text.StringsKt.startsWith$default(p6, ((String) v0_1.next()), 0, 2, 0)) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final Object I(com.yunke.repository.model.WechatTestDeadPowderModel p11, com.yunke.repository.db.table.AppInstanceModel p12, kotlin.coroutines.Continuation p13)
    {
        String v0_19;
        if (!(p13 instanceof com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$h)) {
            v0_19 = new com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$h(this, p13);
        } else {
            v0_19 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$h) p13);
            int v1_9 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$h) p13).e;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg$h) p13).e = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v11_12;
        com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v11_1;
        String v13_5 = v0_19.c;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_2 = v0_19.e;
        int v5 = 1;
        com.yunke.repository.model.WechatTestDeadPowderModel v7 = 0;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v13_5);
            String v13_14 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_16 = com.yunke.util.GsonUtils.a.d(p11);
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("model==");
            v8_1.append(v2_16);
            com.yunke.util.j.a(v13_14, v8_1.toString());
            if (com.yunke.helper.util.g.P()) {
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.h = 0;
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.e = 0;
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c.clear();
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.d.clear();
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g = p11;
                if (p11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                    p11 = 0;
                }
                if (p11.getMStartIndex() <= 0) {
                    com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v11_6 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                    if (v11_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                        v11_6 = 0;
                    }
                    v11_6.setMStartIndex(1);
                }
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg v11_7 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                if (v11_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                    v11_7 = 0;
                }
                if (!v11_7.getSendList().isEmpty()) {
                    String v13_18 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                    if (v13_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                        v13_18 = 0;
                    }
                    com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c.addAll(v13_18.getSendList());
                }
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_SPH_FROM_WECHAT_TEST_DEAD_POWDER_MSG");
                v0_19.a = this;
                v0_19.e = 1;
                v13_5 = this.K(p12, v0_19);
                if (v13_5 != v1_1) {
                    v11_12 = this;
                    String v12_3 = ((Boolean) v13_5).booleanValue();
                    v0_19.a = 0;
                    v0_19.b = v12_3;
                    v0_19.e = 2;
                    if (v11_12.F(v0_19) != v1_1) {
                        v11_1 = v12_3;
                    } else {
                        return v1_1;
                    }
                }
            } else {
                com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                return "当前系统不适配，请联系管理员";
            }
        } else {
            if (v2_2 == 1) {
                v11_12 = ((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg) v0_19.a);
                kotlin.ResultKt.throwOnFailure(v13_5);
            } else {
                if (v2_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v11_1 = v0_19.b;
                    kotlin.ResultKt.throwOnFailure(v13_5);
                }
            }
        }
        if (v11_1 != null) {
            String v13_7;
            if (com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.d.size() != com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.e) {
                v13_7 = Math.abs((com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.d.size() - com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.e));
            } else {
                v13_7 = 0;
            }
            String v0_3 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                v0_3 = 0;
            }
            String v0_6;
            if (v0_3.getEndIndex() > 0) {
                String v0_5 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                if (v0_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                    v0_5 = 0;
                }
                v0_6 = v0_5.getEndIndex();
            } else {
                String v0_8 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c.size();
                int v1_2 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                if (v1_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                    v1_2 = 0;
                }
                v0_6 = (v0_8 - v1_2.getMStartIndex());
            }
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("已检测");
            v2_1.append(v0_6);
            v2_1.append("人\n被拉黑:");
            v2_1.append(v13_7);
            v2_1.append("人\n被删除:");
            v2_1.append(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.e);
            v2_1.append("人");
            com.yunke.helper.task.data.z0.j(com.yunke.helper.script.Script.a.n(), v2_1.toString(), 0, "", -1);
        }
        String v0_12 = com.yunke.common.utils.b0.h("key_zf_detection_dead_powder_cache", "");
        int v1_6 = com.yunke.helper.script.Script.a;
        StringBuilder v2_3 = v1_6.n();
        int v3_3 = new StringBuilder();
        v3_3.append("saveStr------");
        v3_3.append(v0_12);
        com.yunke.util.j.a(v2_3, v3_3.toString());
        if (!android.text.TextUtils.isEmpty(v0_12)) {
            String v0_14 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_12, com.yunke.common.net.entity.OperationCacheEntity));
            if (v0_14 == null) {
                v0_14 = new com.yunke.common.net.entity.OperationCacheEntity();
            }
            StringBuilder v2_7 = v0_14.getAddStartIndex();
            if ((!android.text.TextUtils.isEmpty(v2_7)) && (!kotlin.jvm.internal.Intrinsics.areEqual("0", v2_7))) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "addStartIndex");
                StringBuilder v2_8 = Integer.parseInt(v2_7);
                int v3_11 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c.size();
                int v4_2 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                if (v4_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                    v4_2 = 0;
                }
                int v3_12 = (v3_11 - v4_2.getSendList().size());
                int v4_5 = com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.g;
                if (v4_5 != 0) {
                    v7 = v4_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("getSettingModel");
                }
                v5 = (v2_8 + (v3_12 - v7.getMStartIndex()));
            }
            if (v11_1 != null) {
                com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c.clear();
                v0_14.setmSendList(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c);
            } else {
                v0_14.setmSendList(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.c);
            }
            v0_14.setAddStartIndex(String.valueOf(v5));
            StringBuilder v2_13 = com.yunke.util.GsonUtils.a;
            com.yunke.common.utils.b0.s("key_zf_detection_dead_powder_cache", v2_13.d(v0_14));
            String v13_13 = v1_6.n();
            String v0_17 = v2_13.d(v0_14);
            int v1_8 = new StringBuilder();
            v1_8.append("中断保存---");
            v1_8.append(v0_17);
            com.yunke.util.j.a(v13_13, v1_8.toString());
        }
        if (v11_1 == null) {
            return "失败";
        } else {
            return "";
        }
    }
}
