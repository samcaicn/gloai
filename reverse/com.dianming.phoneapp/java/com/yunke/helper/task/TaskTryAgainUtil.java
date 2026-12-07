package com.yunke.helper.task;
public final class TaskTryAgainUtil {
    public static final com.yunke.helper.task.TaskTryAgainUtil a;

    static TaskTryAgainUtil()
    {
        com.yunke.helper.task.TaskTryAgainUtil.a = new com.yunke.helper.task.TaskTryAgainUtil();
        return;
    }

    private TaskTryAgainUtil()
    {
        return;
    }

    private static final void A(com.yunke.common.net.entity.OperationCacheEntity p1)
    {
        com.yunke.helper.task.TaskTryAgainUtil.a.w(p1);
        return;
    }

    private static final void B(com.yunke.common.net.entity.OperationCacheEntity p1)
    {
        com.yunke.helper.task.TaskTryAgainUtil.a.s(p1);
        return;
    }

    private static final void C(com.yunke.common.net.entity.OperationCacheEntity p1)
    {
        com.yunke.helper.task.TaskTryAgainUtil.a.t(p1);
        return;
    }

    private static final void D(com.yunke.common.net.entity.OperationCacheEntity p1)
    {
        com.yunke.helper.task.TaskTryAgainUtil.a.u(p1);
        return;
    }

    private static final void E(com.yunke.common.net.entity.OperationCacheEntity p1)
    {
        com.yunke.helper.task.TaskTryAgainUtil.a.v(p1);
        return;
    }

    private static final void F(com.yunke.common.net.entity.OperationCacheEntity p1)
    {
        com.yunke.helper.task.TaskTryAgainUtil.a.p(p1);
        return;
    }

    private static final void G(com.yunke.common.net.entity.OperationCacheEntity p1)
    {
        com.yunke.helper.task.TaskTryAgainUtil.a.q(p1);
        return;
    }

    private static final void H(com.yunke.common.net.entity.TaskEntity p10, String p11, java.util.ArrayList p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$it");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$friends");
        android.content.Context v1 = com.yunke.helper.a0.n().p().a();
        String v2 = com.yunke.helper.task.m4.R1(p10);
        int v3_0 = 1;
        if (p10.getIsAutoTran() != 1) {
            v3_0 = 0;
        }
        com.yunke.helper.task.m4.Y1(v1, v2, 1, v3_0, p11, p10.getSearchType(), p12, com.yunke.helper.task.TaskTryAgainUtil.a.o(), p10);
        return;
    }

    private static final void I(com.yunke.common.net.entity.TaskEntity p12)
    {
        com.yunke.helper.task.TaskTryAgainUtil v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$it");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p12.getIsCondition(), "5")) {
            v0_1 = p12.getCondition();
        } else {
            v0_1 = "";
        }
        String v6 = v0_1;
        java.util.ArrayList v9_1 = new java.util.ArrayList();
        if ((kotlin.jvm.internal.Intrinsics.areEqual(p12.getIsCondition(), "5")) && (!android.text.TextUtils.isEmpty(p12.getCondition()))) {
            int v1_0 = p12.getCondition();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "it.condition");
            v9_1.addAll(com.yunke.helper.task.TaskTryAgainUtil.a.l(v1_0));
        }
        String v3 = com.yunke.helper.task.m4.R1(p12);
        int v4 = com.yunke.helper.task.m4.Q1(p12);
        int v1_1 = 1;
        if (p12.getIsAutoTran() != 1) {
            v1_1 = 0;
        }
        com.yunke.helper.task.m4.c2(0, v3, v4, v1_1, v6, p12.getSearchType(), p12.getComments(), v9_1, com.yunke.helper.task.TaskTryAgainUtil.a.o(), p12);
        return;
    }

    private static final void J(com.yunke.common.net.entity.TaskEntity p13)
    {
        com.yunke.helper.task.TaskTryAgainUtil v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$it");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p13.getIsCondition(), "5")) {
            v0_1 = p13.getCondition();
        } else {
            v0_1 = "";
        }
        String v7 = v0_1;
        java.util.ArrayList v10_1 = new java.util.ArrayList();
        if ((kotlin.jvm.internal.Intrinsics.areEqual(p13.getIsCondition(), "5")) && (!android.text.TextUtils.isEmpty(p13.getCondition()))) {
            int v1_0 = p13.getCondition();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "it.condition");
            v10_1.addAll(com.yunke.helper.task.TaskTryAgainUtil.a.l(v1_0));
        }
        String v3 = com.yunke.helper.task.m4.R1(p13);
        int v1_1 = 1;
        if (p13.getIsAutoTran() != 1) {
            v1_1 = 0;
        }
        com.yunke.helper.task.m4.f2(0, v3, "", "", v1_1, v7, p13.getSearchType(), p13.getComments(), v10_1, com.yunke.helper.task.TaskTryAgainUtil.a.o(), p13);
        return;
    }

    public static synthetic void a(com.yunke.common.net.entity.TaskEntity p0, String p1, java.util.ArrayList p2)
    {
        com.yunke.helper.task.TaskTryAgainUtil.H(p0, p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.common.net.entity.OperationCacheEntity p0)
    {
        com.yunke.helper.task.TaskTryAgainUtil.F(p0);
        return;
    }

    public static synthetic void c(com.yunke.common.net.entity.OperationCacheEntity p0)
    {
        com.yunke.helper.task.TaskTryAgainUtil.D(p0);
        return;
    }

    public static synthetic void d(com.yunke.common.net.entity.TaskEntity p0)
    {
        com.yunke.helper.task.TaskTryAgainUtil.J(p0);
        return;
    }

    public static synthetic void e(com.yunke.common.net.entity.OperationCacheEntity p0)
    {
        com.yunke.helper.task.TaskTryAgainUtil.C(p0);
        return;
    }

    public static synthetic void f(com.yunke.common.net.entity.TaskEntity p0)
    {
        com.yunke.helper.task.TaskTryAgainUtil.I(p0);
        return;
    }

    public static synthetic void g(com.yunke.common.net.entity.OperationCacheEntity p0)
    {
        com.yunke.helper.task.TaskTryAgainUtil.z(p0);
        return;
    }

    public static synthetic void h(com.yunke.common.net.entity.OperationCacheEntity p0)
    {
        com.yunke.helper.task.TaskTryAgainUtil.E(p0);
        return;
    }

    public static synthetic void i(com.yunke.common.net.entity.OperationCacheEntity p0)
    {
        com.yunke.helper.task.TaskTryAgainUtil.B(p0);
        return;
    }

    public static synthetic void j(com.yunke.common.net.entity.OperationCacheEntity p0)
    {
        com.yunke.helper.task.TaskTryAgainUtil.G(p0);
        return;
    }

    public static synthetic void k(com.yunke.common.net.entity.OperationCacheEntity p0)
    {
        com.yunke.helper.task.TaskTryAgainUtil.A(p0);
        return;
    }

    private final java.util.ArrayList m(String p10)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.HashSet v1_1 = new java.util.HashSet();
        java.util.Iterator v2_1 = new String[0];
        String[] v10_3 = ((String[]) kotlin.text.StringsKt.split$default(p10, new String[] {","}), 0, 0, 6, 0).toArray(v2_1));
        java.util.Iterator v2_3 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v2_3)) {
            java.util.Iterator v2_4 = new com.google.gson.Gson().fromJson(v2_3, new com.yunke.helper.task.TaskTryAgainUtil$getPeople$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "Gson().fromJson(labelStr…abelEntity?>?>() {}.type)");
            java.util.Iterator v2_7 = ((java.util.ArrayList) v2_4).iterator();
            while (v2_7.hasNext()) {
                java.util.Set v3_9 = ((com.yunke.helper.task.data.LabelEntity) v2_7.next());
                if (kotlin.collections.ArraysKt.contains(v10_3, v3_9.getLabelName())) {
                    java.util.Set v3_10 = v3_9.getLabelFriends();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "labelEntity.labelFriends");
                    v1_1.addAll(v3_10);
                }
            }
            v0_1.addAll(v1_1);
        }
        return v0_1;
    }

    private static final void z(com.yunke.common.net.entity.OperationCacheEntity p1)
    {
        com.yunke.helper.task.TaskTryAgainUtil.a.x(p1);
        return;
    }

    public final java.util.List l(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "jsonString");
        java.util.List v3_2 = new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.task.TaskTryAgainUtil$getNickNames$1().getType());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "gson.fromJson(jsonString…t<WechatUser>>() {}.type)");
        return ((java.util.List) v3_2);
    }

    public final com.yunke.common.net.entity.TaskEntity n()
    {
        int v0_3 = com.yunke.common.utils.b0.h("key_task_data_cache", "");
        if (android.text.TextUtils.isEmpty(v0_3)) {
            return 0;
        } else {
            com.yunke.helper.a0.n().p().o("fl_toast");
            return ((com.yunke.common.net.entity.TaskEntity) new com.google.gson.Gson().fromJson(v0_3, com.yunke.common.net.entity.TaskEntity));
        }
    }

    public final boolean o()
    {
        return com.yunke.util.TaskAutoManager.a.k();
    }

    public final void p(com.yunke.common.net.entity.OperationCacheEntity p14)
    {
        com.yunke.util.j.a("startBusinessCardMassSendFriend===", "重试");
        if (p14 != null) {
            int v5;
            CharSequence v0_2;
            com.yunke.helper.a0.n().p().v0("fl_toast");
            String v6 = p14.getLabelType();
            CharSequence v0_1 = p14.getAddStartIndex();
            if ((android.text.TextUtils.isEmpty(v0_1)) || (kotlin.jvm.internal.Intrinsics.areEqual("0", v0_1))) {
                v0_2 = 0;
                v5 = 0;
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "addStartIndex");
                v5 = Integer.parseInt(v0_1);
                v0_2 = 0;
            }
            String v1_7;
            String v3_1 = p14.getKey();
            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v6)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v6)) {
                    v1_7 = p14.getSplit();
                } else {
                    v1_7 = p14.getSplit();
                }
            } else {
                v1_7 = "";
            }
            boolean v4 = v1_7;
            String v1_8 = p14.getIntervalTime();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "operationCacheEntity.intervalTime");
            int v7 = Integer.parseInt(v1_8);
            String v1_9 = p14.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "operationCacheEntity.message");
            int v2_4 = (v1_9.length() - 1);
            int v9_0 = v0_2;
            String v10_0 = v9_0;
            while (v9_0 <= v2_4) {
                CharSequence v11_0;
                if (v10_0 != null) {
                    v11_0 = v2_4;
                } else {
                    v11_0 = v9_0;
                }
                CharSequence v11_3;
                if (kotlin.jvm.internal.Intrinsics.compare(v1_9.charAt(v11_0), 32) > 0) {
                    v11_3 = v0_2;
                } else {
                    v11_3 = 1;
                }
                if (v10_0 != null) {
                    if (v11_3 == null) {
                        break;
                    }
                    v2_4--;
                } else {
                    if (v11_3 != null) {
                        v9_0++;
                    } else {
                        v10_0 = 1;
                    }
                }
            }
            com.yunke.helper.task.m4.I2(0, v3_1, v4, v5, v6, v7, v1_9.subSequence(v9_0, (v2_4 + 1)).toString(), p14.isFirstPhoto(), p14.getmSendList(), 0);
            return;
        } else {
            return;
        }
    }

    public final void q(com.yunke.common.net.entity.OperationCacheEntity p13)
    {
        com.yunke.util.j.a("startBusinessCardMassSendGroup===", "重试");
        if (p13 != null) {
            com.yunke.helper.a0.n().p().v0("fl_toast");
            String v5 = p13.getLabelType();
            CharSequence v0_1 = p13.getAddStartIndex();
            int v3_0 = 0;
            if ((!android.text.TextUtils.isEmpty(v0_1)) && (!kotlin.jvm.internal.Intrinsics.areEqual("0", v0_1))) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "addStartIndex");
                v3_0 = Integer.parseInt(v0_1);
            }
            CharSequence v0_5;
            int v8 = v3_0;
            int v3_1 = p13.getKey();
            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v5)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v5)) {
                    v0_5 = p13.getSplit();
                } else {
                    v0_5 = p13.getSplit();
                }
            } else {
                v0_5 = "";
            }
            boolean v4 = v0_5;
            CharSequence v0_6 = p13.getIntervalTime();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "operationCacheEntity.intervalTime");
            int v6 = Integer.parseInt(v0_6);
            CharSequence v0_7 = p13.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "operationCacheEntity.message");
            com.yunke.helper.task.m4.K2(0, v3_1, v4, v5, v6, kotlin.text.StringsKt.trim(v0_7).toString(), v8, p13.isFirstPhoto(), p13.getmSendList(), 0);
            return;
        } else {
            return;
        }
    }

    public final void r(com.yunke.common.net.entity.OperationCacheEntity p13)
    {
        com.yunke.util.j.a("startSeniorMassSendFriend===", "重试");
        if (p13 != null) {
            int v3_3;
            com.yunke.helper.a0.n().p().v0("fl_toast");
            String v0_1 = p13.getLabelType();
            if (v0_1 == null) {
                v3_3 = 0;
            } else {
                switch (v0_1.hashCode()) {
                    case 48:
                        if (v0_1.equals("0")) {
                            v3_3 = 4;
                        }
                        break;
                    case 49:
                        if (v0_1.equals("1")) {
                            v3_3 = 5;
                        }
                        break;
                    case 50:
                        if (v0_1.equals("2")) {
                            v3_3 = 6;
                        }
                        break;
                    default:
                }
            }
            boolean v6 = v3_3;
            String v0_3;
            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v0_1)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v0_1)) {
                    v0_3 = p13.getSplit();
                } else {
                    v0_3 = p13.getSplit();
                }
            } else {
                v0_3 = "";
            }
            String v0_5;
            boolean v7 = v0_3;
            String v5 = p13.getMessage();
            if (v6 != 3) {
                v0_5 = 0;
            } else {
                String v0_7 = p13.getSplit();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "operationCacheEntity.split");
                v0_5 = this.m(v0_7);
            }
            com.yunke.helper.task.m4.M2(0, v5, v6, v7, v0_5, (Integer.parseInt(p13.getAddStartIndex()) - 1), Integer.parseInt(p13.getIntervalTime()), p13.getmSendList());
            return;
        } else {
            return;
        }
    }

    public final void s(com.yunke.common.net.entity.OperationCacheEntity p17)
    {
        com.yunke.util.j.a("startChattingSendFriends===", "重试");
        if (p17 != null) {
            int v9;
            com.yunke.helper.a0.n().p().v0("fl_toast");
            boolean v0_1 = p17.getLabelType();
            int v4 = 0;
            int v5 = 1;
            if (!v0_1) {
                v9 = 0;
            } else {
                switch (v0_1.hashCode()) {
                    case 48:
                        if (v0_1.equals("0")) {
                            v9 = 2;
                        }
                        break;
                    case 49:
                        if (v0_1.equals("1")) {
                            v9 = 1;
                        }
                        break;
                    case 50:
                        if (v0_1.equals("2")) {
                            v9 = 3;
                        }
                        break;
                    default:
                }
            }
            String v12;
            String v6_6 = p17.getAddStartIndex();
            if (android.text.TextUtils.isEmpty(v6_6)) {
                v12 = 0;
            } else {
                String v6_7;
                if (kotlin.jvm.internal.Intrinsics.areEqual("0", v6_6)) {
                    v6_7 = 1;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "addStartIndex");
                    v6_7 = (Integer.parseInt(v6_6) + 1);
                }
                v12 = v6_7;
            }
            String v6_9 = p17.getIntervalTime();
            java.util.List v14 = p17.getmSendList();
            int v7_3 = p17.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "operationCacheEntity.message");
            int v7_4 = kotlin.text.StringsKt.toIntOrNull(v7_3);
            if (v7_4 != 0) {
                v5 = v7_4.intValue();
            }
            boolean v0_5;
            int v8_1 = v5;
            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v0_1)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v0_1)) {
                    v0_5 = p17.getSplit();
                } else {
                    v0_5 = p17.getSplit();
                }
            } else {
                v0_5 = "";
            }
            boolean v10 = v0_5;
            boolean v0_6;
            if (v9 != 3) {
                v0_6 = 0;
            } else {
                boolean v0_7 = p17.getSplit();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "operationCacheEntity.split");
                v0_6 = this.m(v0_7);
            }
            int v11 = v0_6;
            if (!android.text.TextUtils.isEmpty(v6_9)) {
                v4 = Integer.parseInt(v6_9);
            }
            com.yunke.helper.task.m4.O2(0, v8_1, v9, v10, v11, v12, v4, v14, 0);
            return;
        } else {
            return;
        }
    }

    public final void t(com.yunke.common.net.entity.OperationCacheEntity p14)
    {
        com.yunke.util.j.a("startChattingSendGroup===", "重试");
        if (p14 != null) {
            int v7;
            com.yunke.helper.a0.n().p().v0("fl_toast");
            String v0_1 = p14.getLabelType();
            int v3 = 0;
            if (v0_1 == null) {
                v7 = 0;
            } else {
                int v4_3;
                switch (v0_1.hashCode()) {
                    case 48:
                        if (v0_1.equals("0")) {
                            v4_3 = 4;
                        }
                        break;
                    case 49:
                        if (v0_1.equals("1")) {
                            v4_3 = 5;
                        }
                        break;
                    case 50:
                        if (v0_1.equals("2")) {
                            v4_3 = 6;
                        }
                        break;
                    default:
                }
                v7 = v4_3;
            }
            String v0_3;
            int v4_7 = Integer.valueOf(p14.getMessage());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "valueOf(operationCacheEntity.message)");
            int v6 = v4_7.intValue();
            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v0_1)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v0_1)) {
                    v0_3 = p14.getSplit();
                } else {
                    v0_3 = p14.getSplit();
                }
            } else {
                v0_3 = "";
            }
            boolean v8 = v0_3;
            if (!android.text.TextUtils.isEmpty(p14.getIntervalTime())) {
                v3 = Integer.parseInt(p14.getIntervalTime());
            }
            com.yunke.helper.task.m4.Q2(0, v6, v7, v8, v3, 0, p14.getmSendList(), 0);
            return;
        } else {
            return;
        }
    }

    public final void u(com.yunke.common.net.entity.OperationCacheEntity p14)
    {
        com.yunke.util.j.a("startCollectionMassSendFriend===", "重试");
        if (p14 != null) {
            int v5;
            CharSequence v0_2;
            com.yunke.helper.a0.n().p().v0("fl_toast");
            String v6 = p14.getLabelType();
            CharSequence v0_1 = p14.getAddStartIndex();
            if ((android.text.TextUtils.isEmpty(v0_1)) || (kotlin.jvm.internal.Intrinsics.areEqual("0", v0_1))) {
                v0_2 = 0;
                v5 = 0;
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "addStartIndex");
                v5 = Integer.parseInt(v0_1);
                v0_2 = 0;
            }
            String v1_7;
            String v3_1 = p14.getKey();
            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v6)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v6)) {
                    v1_7 = p14.getSplit();
                } else {
                    v1_7 = p14.getSplit();
                }
            } else {
                v1_7 = "";
            }
            boolean v4 = v1_7;
            String v1_8 = p14.getIntervalTime();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "operationCacheEntity.intervalTime");
            int v7 = Integer.parseInt(v1_8);
            String v1_9 = p14.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "operationCacheEntity.message");
            int v2_4 = (v1_9.length() - 1);
            int v9_0 = v0_2;
            String v10_0 = v9_0;
            while (v9_0 <= v2_4) {
                CharSequence v11_0;
                if (v10_0 != null) {
                    v11_0 = v2_4;
                } else {
                    v11_0 = v9_0;
                }
                CharSequence v11_3;
                if (kotlin.jvm.internal.Intrinsics.compare(v1_9.charAt(v11_0), 32) > 0) {
                    v11_3 = v0_2;
                } else {
                    v11_3 = 1;
                }
                if (v10_0 != null) {
                    if (v11_3 == null) {
                        break;
                    }
                    v2_4--;
                } else {
                    if (v11_3 != null) {
                        v9_0++;
                    } else {
                        v10_0 = 1;
                    }
                }
            }
            com.yunke.helper.task.m4.W2(0, v3_1, v4, v5, v6, v7, v1_9.subSequence(v9_0, (v2_4 + 1)).toString(), p14.isFirstPhoto(), p14.isOnError(), p14.getmSendList(), 0);
            return;
        } else {
            return;
        }
    }

    public final void v(com.yunke.common.net.entity.OperationCacheEntity p14)
    {
        com.yunke.util.j.a("startCollectionMassSendGroup===", "重试");
        if (p14 != null) {
            com.yunke.helper.a0.n().p().v0("fl_toast");
            String v5 = p14.getLabelType();
            String v0_1 = p14.getAddStartIndex();
            int v3_0 = 0;
            if ((!android.text.TextUtils.isEmpty(v0_1)) && (!kotlin.jvm.internal.Intrinsics.areEqual("0", v0_1))) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "addStartIndex");
                v3_0 = Integer.parseInt(v0_1);
            }
            String v0_5;
            int v8 = v3_0;
            int v3_1 = p14.getKey();
            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v5)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v5)) {
                    v0_5 = p14.getSplit();
                } else {
                    v0_5 = p14.getSplit();
                }
            } else {
                v0_5 = "";
            }
            boolean v4 = v0_5;
            String v0_6 = p14.getIntervalTime();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "operationCacheEntity.intervalTime");
            com.yunke.helper.task.m4.Y2(0, v3_1, v4, v5, Integer.parseInt(v0_6), p14.getMessage(), v8, p14.isFirstPhoto(), p14.isOnError(), p14.getmSendList(), 0);
            return;
        } else {
            return;
        }
    }

    public final void w(com.yunke.common.net.entity.OperationCacheEntity p5)
    {
        com.yunke.util.j.a("startSeniorMassSendFriend===", "重试");
        if (p5 != null) {
            com.yunke.helper.a0.n().p().v0("fl_toast");
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            java.util.List v1_1 = p5.getFilePath();
            if ((v1_1 != null) && (!v1_1.isEmpty())) {
                v0_2.addAll(p5.getFilePath());
            }
            android.content.Context v2_2 = com.yunke.helper.a0.n().p().a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getInstance().taskListener.provideContext()");
            com.yunke.service.FilesCopyService.e.d(v2_2, v0_2, new com.yunke.helper.task.TaskTryAgainUtil$startMassSendGroup$1(p5));
            return;
        } else {
            return;
        }
    }

    public final void x(com.yunke.common.net.entity.OperationCacheEntity p5)
    {
        com.yunke.util.j.a("startSeniorMassSendFriend===", "重试");
        if (p5 != null) {
            com.yunke.helper.a0.n().p().v0("fl_toast");
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            v0_2.addAll(p5.getFilePath());
            android.content.Context v2_2 = com.yunke.helper.a0.n().p().a();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getInstance().taskListener.provideContext()");
            com.yunke.service.FilesCopyService.e.d(v2_2, v0_2, new com.yunke.helper.task.TaskTryAgainUtil$startSeniorMassSendFriend$1(p5));
            return;
        } else {
            return;
        }
    }

    public final boolean y(int p9)
    {
        java.util.List v1_10 = new StringBuilder();
        v1_10.append("---startTaskTryAgain---");
        v1_10.append(p9);
        com.yunke.util.LogUtils.a.c(v1_10.toString());
        if (com.yunke.helper.task.TaskId.isChange().booleanValue()) {
            String v3 = "";
            if (p9 == 5) {
                com.yunke.common.net.entity.OperationCacheEntity v9_16 = com.yunke.common.utils.b0.h("key_message_send_group_cache_setting", "");
                if ((!android.text.TextUtils.isEmpty(v9_16)) && (com.yunke.helper.a0.n().p().a() != null)) {
                    com.yunke.common.net.entity.OperationCacheEntity v9_26 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v9_16, com.yunke.common.net.entity.OperationCacheEntity));
                    if (v9_26 != null) {
                        com.yunke.helper.w0.e(4000, new com.yunke.helper.task.s4(v9_26));
                        return 1;
                    }
                }
            } else {
                if (p9 == 6) {
                    com.yunke.common.net.entity.OperationCacheEntity v9_28 = com.yunke.common.utils.b0.h("key_message_send_friend_cache_setting", "");
                    if ((!android.text.TextUtils.isEmpty(v9_28)) && (com.yunke.helper.a0.n().p().a() != null)) {
                        com.yunke.common.net.entity.OperationCacheEntity v9_30 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v9_28, com.yunke.common.net.entity.OperationCacheEntity));
                        if (v9_30 != null) {
                            com.yunke.helper.w0.e(4000, new com.yunke.helper.task.p4(v9_30));
                            return 1;
                        }
                    }
                } else {
                    if (p9 == 8) {
                        com.yunke.common.net.entity.OperationCacheEntity v9_32 = com.yunke.common.utils.b0.h("key_collection_to_friend_cache", "");
                        if ((!android.text.TextUtils.isEmpty(v9_32)) && (com.yunke.helper.a0.n().p().a() != null)) {
                            com.yunke.common.net.entity.OperationCacheEntity v9_34 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v9_32, com.yunke.common.net.entity.OperationCacheEntity));
                            if (v9_34 != null) {
                                com.yunke.helper.w0.e(4000, new com.yunke.helper.task.y4(v9_34));
                                return 1;
                            }
                        }
                    } else {
                        if (p9 == 9) {
                            com.yunke.common.net.entity.OperationCacheEntity v9_36 = com.yunke.common.utils.b0.h("key_card_to_friend_cache", "");
                            if ((!android.text.TextUtils.isEmpty(v9_36)) && (com.yunke.helper.a0.n().p().a() != null)) {
                                com.yunke.common.net.entity.OperationCacheEntity v9_2 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v9_36, com.yunke.common.net.entity.OperationCacheEntity));
                                if (v9_2 != null) {
                                    com.yunke.helper.w0.e(4000, new com.yunke.helper.task.q4(v9_2));
                                    return 1;
                                }
                            }
                        } else {
                            if (p9 == 21) {
                                com.yunke.helper.task.m4.S2(0, 0);
                            } else {
                                if (p9 == 35) {
                                    com.yunke.common.net.entity.OperationCacheEntity v9_4 = this.n();
                                    if (v9_4 == null) {
                                        return 0;
                                    } else {
                                        com.yunke.helper.w0.e(4000, new com.yunke.helper.task.v4(v9_4));
                                        return 1;
                                    }
                                } else {
                                    if (p9 == 39) {
                                        com.yunke.common.net.entity.OperationCacheEntity v9_5 = this.n();
                                        if (v9_5 == null) {
                                            return 0;
                                        } else {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_5.getIsCondition(), "5")) {
                                                v3 = v9_5.getCondition();
                                            }
                                            com.yunke.helper.task.z4 v0_19 = new java.util.ArrayList();
                                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v9_5.getIsCondition(), "5")) && (!android.text.TextUtils.isEmpty(v9_5.getCondition()))) {
                                                String v2_2 = v9_5.getCondition();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "it.condition");
                                                v0_19.addAll(com.yunke.helper.task.TaskTryAgainUtil.a.l(v2_2));
                                            }
                                            com.yunke.helper.w0.e(4000, new com.yunke.helper.task.t4(v9_5, v3, v0_19));
                                            return 1;
                                        }
                                    } else {
                                        if (p9 == 43) {
                                            com.yunke.common.net.entity.OperationCacheEntity v9_6 = this.n();
                                            if (v9_6 == null) {
                                                return 0;
                                            } else {
                                                com.yunke.helper.w0.e(4000, new com.yunke.helper.task.u4(v9_6));
                                                return 1;
                                            }
                                        } else {
                                            if (p9 == 136) {
                                                com.yunke.common.net.entity.OperationCacheEntity v9_8 = com.yunke.common.utils.b0.h("key_group_to_nine_friend_cache", "");
                                                if ((!android.text.TextUtils.isEmpty(v9_8)) && (com.yunke.helper.a0.n().p().a() != null)) {
                                                    com.yunke.common.net.entity.OperationCacheEntity v9_10 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v9_8, com.yunke.common.net.entity.OperationCacheEntity));
                                                    if (v9_10 != null) {
                                                        com.yunke.helper.w0.e(4000, new com.yunke.helper.task.w4(v9_10));
                                                        return 1;
                                                    }
                                                }
                                            } else {
                                                if (p9 == 138) {
                                                    com.yunke.common.net.entity.OperationCacheEntity v9_13 = com.yunke.common.utils.b0.h("key_chatting_send_group", "");
                                                    if ((!android.text.TextUtils.isEmpty(v9_13)) && (com.yunke.helper.a0.n().p().a() != null)) {
                                                        com.yunke.common.net.entity.OperationCacheEntity v9_15 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v9_13, com.yunke.common.net.entity.OperationCacheEntity));
                                                        if (v9_15 != null) {
                                                            com.yunke.helper.w0.e(4000, new com.yunke.helper.task.x4(v9_15));
                                                            return 1;
                                                        }
                                                    }
                                                } else {
                                                    if (p9 == 62) {
                                                        com.yunke.common.net.entity.OperationCacheEntity v9_18 = com.yunke.common.utils.b0.h("key_card_send_group_cache_setting", "");
                                                        if ((!android.text.TextUtils.isEmpty(v9_18)) && (com.yunke.helper.a0.n().p().a() != null)) {
                                                            com.yunke.common.net.entity.OperationCacheEntity v9_20 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v9_18, com.yunke.common.net.entity.OperationCacheEntity));
                                                            if (v9_20 != null) {
                                                                com.yunke.helper.w0.e(4000, new com.yunke.helper.task.r4(v9_20));
                                                                return 1;
                                                            }
                                                        }
                                                    } else {
                                                        if (p9 == 63) {
                                                            com.yunke.common.net.entity.OperationCacheEntity v9_22 = com.yunke.common.utils.b0.h("key_collection_send_group_cache_setting", "");
                                                            if ((!android.text.TextUtils.isEmpty(v9_22)) && (com.yunke.helper.a0.n().p().a() != null)) {
                                                                com.yunke.common.net.entity.OperationCacheEntity v9_24 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v9_22, com.yunke.common.net.entity.OperationCacheEntity));
                                                                if (v9_24 != null) {
                                                                    com.yunke.helper.w0.e(4000, new com.yunke.helper.task.z4(v9_24));
                                                                    return 1;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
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
