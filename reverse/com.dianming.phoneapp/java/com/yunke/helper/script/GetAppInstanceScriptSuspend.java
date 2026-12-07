package com.yunke.helper.script;
public final class GetAppInstanceScriptSuspend {
    public static final com.yunke.helper.script.GetAppInstanceScriptSuspend a;
    public static final int b;

    static GetAppInstanceScriptSuspend()
    {
        com.yunke.helper.script.GetAppInstanceScriptSuspend.a = new com.yunke.helper.script.GetAppInstanceScriptSuspend();
        return;
    }

    private GetAppInstanceScriptSuspend()
    {
        return;
    }

    private final com.yunke.rpa.uni.UiObject a(com.yunke.rpa.uni.UiObject p9)
    {
        Object v0 = 0;
        if (p9 != null) {
            java.util.Iterator v9_1 = p9.l();
            if (v9_1 != null) {
                int v1_8 = ((v9_1.top + v9_1.bottom) / 2);
                boolean v2_3 = com.yunke.rpa.uni.BySelector.J(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(1).r(1), 0, 1, 0);
                if (v2_3) {
                    int v3_3 = new java.util.ArrayList();
                    boolean v2_4 = v2_3.iterator();
                    while (v2_4.hasNext()) {
                        Object v4_2 = v2_4.next();
                        int v5_2 = ((com.yunke.rpa.uni.UiObject) v4_2).l();
                        if ((v5_2.right <= v9_1.left) && (Math.abs((((v5_2.top + v5_2.bottom) / 2) - v1_8)) <= ((v9_1.bottom - v9_1.top) / 2))) {
                            v3_3.add(v4_2);
                        }
                    }
                    java.util.Iterator v9_2 = v3_3.iterator();
                    if (v9_2.hasNext()) {
                        v0 = v9_2.next();
                        if (v9_2.hasNext()) {
                            int v1_5 = ((com.yunke.rpa.uni.UiObject) v0).l().left;
                            do {
                                boolean v2_5 = v9_2.next();
                                int v3_7 = ((com.yunke.rpa.uni.UiObject) v2_5).l().left;
                                if (v1_5 > v3_7) {
                                    v0 = v2_5;
                                    v1_5 = v3_7;
                                }
                            } while(v9_2.hasNext());
                        }
                    }
                    v0 = ((com.yunke.rpa.uni.UiObject) v0);
                }
            }
        }
        return v0;
    }

    private final com.yunke.repository.db.table.TokerTiktokAvatarModel d(String p5)
    {
        Object v1 = 0;
        if (!android.text.TextUtils.isEmpty(p5)) {
            Object v2_3 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "mContext");
            java.util.Iterator v0_2 = com.yunke.repository.db.AppDB.Companion.get(v2_3).getAppAvatarDao().queryAvatarPathByTiktokId();
            if ((v0_2 != null) && (!v0_2.isEmpty())) {
                java.util.Iterator v0_3 = v0_2.iterator();
                while (v0_3.hasNext()) {
                    Object v2_2 = v0_3.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.db.table.TokerTiktokAvatarModel) v2_2).getTiktokId(), p5)) {
                        v1 = v2_2;
                        break;
                    }
                }
                v1 = ((com.yunke.repository.db.table.TokerTiktokAvatarModel) v1);
            }
            return v1;
        } else {
            return 0;
        }
    }

    public final Object b(String p20, int p21, kotlin.coroutines.Continuation p22)
    {
        String v2_1;
        if (!(p22 instanceof com.yunke.helper.script.GetAppInstanceScriptSuspend$a)) {
            v2_1 = new com.yunke.helper.script.GetAppInstanceScriptSuspend$a(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$a) p22);
            String v3_44 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$a) p22).f;
            if ((v3_44 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.GetAppInstanceScriptSuspend$a) p22).f = (v3_44 - -2147483648);
            }
        }
        com.yunke.helper.script.GetAppInstanceScriptSuspend$a v6 = v2_1;
        String v3_32;
        int v12_0;
        long v4_0;
        int v5_18;
        int v12_1;
        String v3_15;
        com.yunke.rpa.api.By v1_3;
        long v4_56;
        com.yunke.rpa.uni.UiObject v14_13;
        int v5_1;
        com.yunke.rpa.uni.UiObject v14_14;
        String v9_1;
        String v3_0;
        int v10_0;
        String v3_1;
        long v4_60;
        int v12_6;
        String v3_20;
        long v4_25;
        com.yunke.rpa.uni.UiObject v14_1;
        int v5_7;
        String v3_4;
        String v3_5;
        String v2_5;
        com.yunke.rpa.uni.UiObject v14_6;
        long v4_31;
        com.yunke.rpa.uni.UiObject v14_8;
        String v3_11;
        String v3_30;
        String v3_12;
        com.yunke.rpa.api.By v1_1;
        com.yunke.rpa.api.By v1_2 = v6.d;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                v6.a = this;
                v1_3 = p20;
                v6.b = p20;
                v3_5 = p21;
                v6.c = p21;
                v6.f = 1;
                if (this.m(2000, v6) != v2_2) {
                    v14_8 = this;
                    com.yunke.util.j.c("AutoTaskQueueService", "----登录验证完成----11111");
                    v6.a = v14_8;
                    v6.b = v1_3;
                    v6.c = v3_5;
                    v6.f = 2;
                    if (v14_8.m(1000, v6) != v2_2) {
                        v5_7 = v1_3;
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("检测弹窗中，请稍后");
                        v6.a = v14_8;
                        v6.b = v5_7;
                        v6.c = v3_5;
                        v6.f = 3;
                        if (com.yunke.helper.script.util.KSScriptUtil.a.b(v6) != v2_2) {
                            v6.a = v14_8;
                            v6.b = v5_7;
                            v6.c = v3_5;
                            v6.f = 4;
                            v1_2 = com.yunke.helper.script.util.KSScriptUtil.a.h(v6);
                            if (v1_2 != v2_2) {
                                if (((Boolean) v1_2).booleanValue()) {
                                    com.yunke.rpa.api.By v1_13 = com.yunke.rpa.api.By.a.q("android.widget.CheckedTextView").n0("我");
                                    v6.a = v14_8;
                                    v6.b = v5_7;
                                    v6.c = v3_5;
                                    v6.f = 6;
                                    int v12_5 = v5_7;
                                    v1_2 = v1_13.l0(10, v6);
                                    if (v1_2 != v2_2) {
                                        v12_1 = v3_5;
                                        v3_4 = v14_8;
                                        v14_6 = v12_5;
                                        com.yunke.rpa.uni.UiObject v17_0;
                                        com.yunke.rpa.api.By v1_14 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                        if (v1_14 == null) {
                                            v17_0 = v3_4;
                                            v10_0 = 1000;
                                            v1_1 = 1;
                                        } else {
                                            v6.a = v3_4;
                                            v6.b = v14_6;
                                            v6.c = v12_1;
                                            v6.f = 7;
                                            v10_0 = 1000;
                                            v17_0 = v3_4;
                                            v1_1 = 1;
                                            if (com.yunke.rpa.uni.UiObject.B(v1_14, 0, 0, v6, 2, 0) == v2_2) {
                                                return v2_2;
                                            }
                                        }
                                        v3_1 = v12_1;
                                        v5_1 = v14_6;
                                        v14_1 = v17_0;
                                        v6.a = v14_1;
                                        v6.b = v5_1;
                                        v6.c = v3_1;
                                        v6.f = 8;
                                        if (v14_1.m(v10_0, v6) != v2_2) {
                                            v6.a = v14_1;
                                            v6.b = v5_1;
                                            v6.c = v3_1;
                                            v6.f = 9;
                                            v4_0 = com.yunke.helper.script.util.KSScriptUtil.a.d(v6);
                                            if (v4_0 != v2_2) {
                                                v12_0 = v3_1;
                                                String v3_9 = v14_1;
                                                com.yunke.rpa.uni.UiObject v14_12 = v5_1;
                                                if (((Boolean) v4_0).booleanValue()) {
                                                    long v4_12 = com.yunke.rpa.api.By.a.q("TextView").r0("快手号");
                                                    v6.a = v3_9;
                                                    v6.b = v14_12;
                                                    v6.c = v12_0;
                                                    v6.f = 11;
                                                    com.yunke.rpa.uni.UiObject v17_1 = v3_9;
                                                    v3_0 = com.yunke.rpa.uni.BySelector.m0(v4_12, 0, v6, 1, 0);
                                                    if (v3_0 != v2_2) {
                                                        v5_18 = v14_12;
                                                        v14_13 = v17_1;
                                                        String v2_6;
                                                        v3_12 = ((com.yunke.rpa.uni.UiObject) v3_0);
                                                        if (v3_12 == null) {
                                                            v2_6 = 0;
                                                        } else {
                                                            long v4_14 = v3_12.R0();
                                                            int v7_6 = new StringBuilder();
                                                            v7_6.append("---快手号可见--");
                                                            v7_6.append(v4_14);
                                                            com.yunke.util.j.c("AutoTaskQueueService", v7_6.toString());
                                                            if (android.text.TextUtils.isEmpty(v3_12.getText())) {
                                                                v2_6 = kotlin.Unit.INSTANCE;
                                                            } else {
                                                                long v4_21 = v3_12.getText();
                                                                int v7_8 = new StringBuilder();
                                                                v7_8.append("---快手号--");
                                                                v7_8.append(v4_21);
                                                                com.yunke.util.j.c("AutoTaskQueueService", v7_8.toString());
                                                                long v4_26 = String.valueOf(v3_12.getText()).substring(4);
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_26, "this as java.lang.String).substring(startIndex)");
                                                                int v7_12 = new StringBuilder();
                                                                v7_12.append("---截取后的--");
                                                                v7_12.append(v4_26);
                                                                com.yunke.util.j.c("AutoTaskQueueService", v7_12.toString());
                                                                int v7_15 = new com.yunke.repository.db.table.AppInstanceModel();
                                                                v7_15.setCategoryName(v5_18);
                                                                v7_15.setAccount(v4_26);
                                                                v7_15.setUpdateTime(new java.util.Date());
                                                                v7_15.setIndex(v12_0);
                                                                long v4_30 = com.yunke.rpa.api.By.a.X("com.smile.gifmaker:id/user_name_tv");
                                                                v6.a = v3_12;
                                                                v6.b = v7_15;
                                                                v6.f = 12;
                                                                v4_31 = v4_30.l0(v10_0, v6);
                                                                if (v4_31 != v2_2) {
                                                                    v12_6 = v7_15;
                                                                    long v4_32 = ((com.yunke.rpa.uni.UiObject) v4_31);
                                                                    if (v4_32 != 0) {
                                                                        v12_6.setName(String.valueOf(v4_32.getText()));
                                                                    }
                                                                    long v4_36 = com.yunke.helper.script.Script.a.n();
                                                                    int v5_22 = v12_6.getName();
                                                                    int v7_17 = new StringBuilder();
                                                                    v7_17.append("name1====");
                                                                    v7_17.append(v5_22);
                                                                    com.yunke.util.j.a(v4_36, v7_17.toString());
                                                                    if (!android.text.TextUtils.isEmpty(v12_6.getName())) {
                                                                        v3_30 = v12_6;
                                                                        long v4_50 = com.yunke.helper.script.Script.a.n();
                                                                        int v5_28 = v3_30.getName();
                                                                        int v7_23 = new StringBuilder();
                                                                        v7_23.append("name2====");
                                                                        v7_23.append(v5_28);
                                                                        com.yunke.util.j.a(v4_50, v7_23.toString());
                                                                        if (!android.text.TextUtils.isEmpty(v3_30.getName())) {
                                                                            v9_1 = v3_30;
                                                                            String v3_43 = com.yunke.helper.script.Script.a.n();
                                                                            long v4_76 = v9_1.getName();
                                                                            int v5_43 = new StringBuilder();
                                                                            v5_43.append("name3====");
                                                                            v5_43.append(v4_76);
                                                                            com.yunke.util.j.a(v3_43, v5_43.toString());
                                                                            if (!android.text.TextUtils.isEmpty(v9_1.getName())) {
                                                                                com.yunke.rpa.api.By v1_22 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                                                                String v2_11 = v1_22.a();
                                                                                String v3_55 = v9_1.getAccount();
                                                                                long v4_85 = new StringBuilder();
                                                                                v4_85.append("快手号：");
                                                                                v4_85.append(v3_55);
                                                                                v2_11.f(v4_85.toString());
                                                                                com.yunke.rpa.api.By v1_23 = v1_22.a();
                                                                                String v2_12 = v9_1.getName();
                                                                                String v3_58 = new StringBuilder();
                                                                                v3_58.append("昵称：");
                                                                                v3_58.append(v2_12);
                                                                                v1_23.f(v3_58.toString());
                                                                                String v2_14 = com.yunke.helper.UiApp.mContext;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_14, "mContext");
                                                                                com.yunke.rpa.api.By v1_27 = com.yunke.repository.db.AppDB.Companion.get(v2_14).getAppInstanceDao().safeInsertAppInstanceModel(v9_1);
                                                                                String v3_61 = new StringBuilder();
                                                                                v3_61.append("----insertStatus:");
                                                                                v3_61.append(v1_27);
                                                                                com.yunke.util.j.c("AutoTaskQueueService", v3_61.toString());
                                                                                com.yunke.rpa.api.By v1_29 = com.yunke.rpa.api.By.a;
                                                                                com.yunke.rpa.api.By.W(v1_29, 0, 0, 2, 0);
                                                                                v1_29.P0(2000);
                                                                                return "";
                                                                            } else {
                                                                                String v3_50 = com.yunke.rpa.api.By.a.X("com.smile.gifmaker:id/profile_name_component").w0(v1_1);
                                                                                v6.a = v9_1;
                                                                                v6.b = 0;
                                                                                v6.f = 21;
                                                                                v3_11 = v3_50.l0(v10_0, v6);
                                                                                if (v3_11 != v2_2) {
                                                                                    v2_5 = v9_1;
                                                                                    String v3_51 = ((com.yunke.rpa.uni.UiObject) v3_11);
                                                                                    if (v3_51 != null) {
                                                                                        com.yunke.rpa.api.By v1_17 = v3_51.N(com.yunke.rpa.api.By.a.q("android.widget.TextView").w0(v1_1));
                                                                                        if (v1_17 != null) {
                                                                                            v2_5.setName(v1_17.Q0().toString());
                                                                                            com.yunke.rpa.api.By v1_21 = com.yunke.helper.script.Script.a.n();
                                                                                            String v3_52 = v2_5.getName();
                                                                                            long v4_83 = new StringBuilder();
                                                                                            v4_83.append("name4====");
                                                                                            v4_83.append(v3_52);
                                                                                            com.yunke.util.j.a(v1_21, v4_83.toString());
                                                                                        }
                                                                                    }
                                                                                    v9_1 = v2_5;
                                                                                    v1_22 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                                                                    v2_11 = v1_22.a();
                                                                                    v3_55 = v9_1.getAccount();
                                                                                    v4_85 = new StringBuilder();
                                                                                    v4_85.append("快手号：");
                                                                                    v4_85.append(v3_55);
                                                                                    v2_11.f(v4_85.toString());
                                                                                    v1_23 = v1_22.a();
                                                                                    v2_12 = v9_1.getName();
                                                                                    v3_58 = new StringBuilder();
                                                                                    v3_58.append("昵称：");
                                                                                    v3_58.append(v2_12);
                                                                                    v1_23.f(v3_58.toString());
                                                                                    v2_14 = com.yunke.helper.UiApp.mContext;
                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_14, "mContext");
                                                                                    v1_27 = com.yunke.repository.db.AppDB.Companion.get(v2_14).getAppInstanceDao().safeInsertAppInstanceModel(v9_1);
                                                                                    v3_61 = new StringBuilder();
                                                                                    v3_61.append("----insertStatus:");
                                                                                    v3_61.append(v1_27);
                                                                                    com.yunke.util.j.c("AutoTaskQueueService", v3_61.toString());
                                                                                    v1_29 = com.yunke.rpa.api.By.a;
                                                                                    com.yunke.rpa.api.By.W(v1_29, 0, 0, 2, 0);
                                                                                    v1_29.P0(2000);
                                                                                    return "";
                                                                                }
                                                                            }
                                                                        } else {
                                                                            long v4_55 = com.yunke.rpa.api.By.a.z("侧边栏入口").w0(v1_1);
                                                                            v6.a = v3_30;
                                                                            v6.b = 0;
                                                                            v6.f = 14;
                                                                            v4_56 = v4_55.l0(v10_0, v6);
                                                                            if (v4_56 != v2_2) {
                                                                                v9_1 = v3_30;
                                                                                String v3_34 = ((com.yunke.rpa.uni.UiObject) v4_56);
                                                                                if (v3_34 == null) {
                                                                                } else {
                                                                                    v6.a = v9_1;
                                                                                    v6.f = 15;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_34, 0, 0, v6, 2, 0) != v2_2) {
                                                                                        v3_32 = v9_1;
                                                                                        v6.a = v3_32;
                                                                                        v6.f = 16;
                                                                                        if (com.yunke.helper.script.GetAppInstanceScriptSuspend.a.m(v10_0, v6) != v2_2) {
                                                                                            long v4_64 = com.yunke.rpa.api.By.a.R0("二维码").w0(v1_1);
                                                                                            v6.a = v3_32;
                                                                                            v6.f = 17;
                                                                                            v4_60 = v4_64.l0(v10_0, v6);
                                                                                            if (v4_60 != v2_2) {
                                                                                                v9_1 = v3_32;
                                                                                                String v3_37 = ((com.yunke.rpa.uni.UiObject) v4_60);
                                                                                                if (v3_37 == null) {
                                                                                                    kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.api.By.h(com.yunke.rpa.api.By.a, 0, 0, 2, 0));
                                                                                                } else {
                                                                                                    v6.a = v9_1;
                                                                                                    v6.f = 18;
                                                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_37, 0, 0, v6, 2, 0) != v2_2) {
                                                                                                        v3_15 = v9_1;
                                                                                                        v6.a = v3_15;
                                                                                                        v6.f = 19;
                                                                                                        if (com.yunke.helper.script.GetAppInstanceScriptSuspend.a.m(v10_0, v6) != v2_2) {
                                                                                                            long v4_71 = com.yunke.rpa.api.By.a.X("com.smile.gifmaker:id/user_name").w0(v1_1);
                                                                                                            v6.a = v3_15;
                                                                                                            v6.f = 20;
                                                                                                            v4_25 = v4_71.l0(v10_0, v6);
                                                                                                            if (v4_25 != v2_2) {
                                                                                                                long v4_72 = ((com.yunke.rpa.uni.UiObject) v4_25);
                                                                                                                if (v4_72 != 0) {
                                                                                                                    v3_15.setName(String.valueOf(v4_72.getText()));
                                                                                                                }
                                                                                                                v9_1 = v3_15;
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
                                                                    } else {
                                                                        v14_14 = v3_12.l();
                                                                        String v3_19 = com.yunke.rpa.api.By.a.q("ImageView").v("头像");
                                                                        v6.a = v12_6;
                                                                        v6.b = v14_14;
                                                                        v6.f = 13;
                                                                        v3_20 = com.yunke.rpa.uni.BySelector.m0(v3_19, 0, v6, 1, 0);
                                                                        if (v3_20 != v2_2) {
                                                                            String v3_21 = ((com.yunke.rpa.uni.UiObject) v3_20);
                                                                            if (v3_21 == null) {
                                                                            } else {
                                                                                int v5_25;
                                                                                String v3_26 = com.yunke.rpa.uni.BySelector.Q(com.yunke.rpa.api.By.a.q("TextView").h(v14_14.left, v3_21.l().bottom, com.blankj.utilcode.util.g1.i(), v14_14.top), 0, v1_1, 0);
                                                                                if (v3_26 == null) {
                                                                                    v5_25 = 0;
                                                                                } else {
                                                                                    long v4_46 = v3_26.getText();
                                                                                    int v5_27 = new StringBuilder();
                                                                                    v5_27.append("---当前昵称：");
                                                                                    v5_27.append(v4_46);
                                                                                    v5_27.append("---");
                                                                                    com.yunke.util.j.c("AutoTaskQueueService", v5_27.toString());
                                                                                    v12_6.setName(String.valueOf(v3_26.getText()));
                                                                                    v5_25 = kotlin.Unit.INSTANCE;
                                                                                }
                                                                                if (v5_25 != 0) {
                                                                                } else {
                                                                                    com.yunke.util.j.c("AutoTaskQueueService", "---没有找到昵称---");
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        if (v2_6 == null) {
                                                            long v4_18;
                                                            com.yunke.util.j.c("AutoTaskQueueService", "----快手：null");
                                                            if (com.yunke.helper.script.util.KSScriptUtil.a.c()) {
                                                                v4_18 = 2;
                                                            } else {
                                                                v4_18 = v1_1;
                                                            }
                                                            v14_13.n(v5_18, v4_18, v12_0);
                                                            com.yunke.rpa.api.By v1_15 = com.yunke.rpa.api.By.a;
                                                            com.yunke.rpa.api.By.W(v1_15, 0, 0, 2, 0);
                                                            v1_15.P0(2000);
                                                        }
                                                        return "失败";
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                                    v3_9.n(v14_12, v1_1, v12_0);
                                                    com.yunke.rpa.api.By.W(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                    v6.a = 0;
                                                    v6.b = 0;
                                                    v6.f = 10;
                                                    if (v3_9.m(v10_0, v6) != v2_2) {
                                                        return "当前没有登录";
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
                                        return v2_2;
                                    }
                                } else {
                                    com.yunke.util.j.c("AutoTaskQueueService", "----没有成功返回首页----");
                                    v14_8.n(v5_7, 1, v3_5);
                                    com.yunke.rpa.api.By.W(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.f = 5;
                                    if (v14_8.m(1000, v6) != v2_2) {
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
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_5 = v6.c;
                int v5_11 = ((String) v6.b);
                v14_8 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_3 = v5_11;
                break;
            case 2:
                v3_5 = v6.c;
                v5_7 = ((String) v6.b);
                v14_8 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 3:
                v3_5 = v6.c;
                v5_7 = ((String) v6.b);
                v14_8 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 4:
                v3_5 = v6.c;
                v5_7 = ((String) v6.b);
                v14_8 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 6:
                String v3_3 = v6.c;
                int v5_5 = ((String) v6.b);
                com.yunke.rpa.uni.UiObject v14_5 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v12_1 = v3_3;
                v3_4 = v14_5;
                v14_6 = v5_5;
                break;
            case 7:
                v3_1 = v6.c;
                v5_1 = ((String) v6.b);
                v14_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                v10_0 = 1000;
                break;
            case 8:
                v3_1 = v6.c;
                v5_1 = ((String) v6.b);
                v14_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                v10_0 = 1000;
                break;
            case 9:
                v3_1 = v6.c;
                v5_1 = ((String) v6.b);
                v14_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_0 = v1_2;
                v1_1 = 1;
                v10_0 = 1000;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return "当前没有登录";
            case 11:
                String v3_67 = v6.c;
                v5_18 = ((String) v6.b);
                v14_13 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v12_0 = v3_67;
                v10_0 = 1000;
                v3_0 = v1_2;
                v1_1 = 1;
                break;
            case 12:
                String v3_66 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                int v10_7 = ((com.yunke.rpa.uni.UiObject) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_31 = v1_2;
                v1_1 = 1;
                v12_6 = v3_66;
                v3_12 = v10_7;
                v10_0 = 1000;
                break;
            case 13:
                String v3_64 = ((android.graphics.Rect) v6.b);
                int v10_5 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v14_14 = v3_64;
                v12_6 = v10_5;
                v3_20 = v1_2;
                v1_1 = 1;
                v10_0 = 1000;
                break;
            case 14:
                v3_30 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_56 = v1_2;
                v1_1 = 1;
                v10_0 = 1000;
                break;
            case 15:
                v3_32 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                v10_0 = 1000;
                break;
            case 16:
                v3_32 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                v10_0 = 1000;
                break;
            case 17:
                v3_32 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_60 = v1_2;
                v1_1 = 1;
                v10_0 = 1000;
                break;
            case 18:
                v3_15 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                v10_0 = 1000;
                break;
            case 19:
                v3_15 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v1_1 = 1;
                v10_0 = 1000;
                break;
            case 20:
                v3_15 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_25 = v1_2;
                v1_1 = 1;
                v10_0 = 1000;
                break;
            case 21:
                v2_5 = ((com.yunke.repository.db.table.AppInstanceModel) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v3_11 = v1_2;
                v1_1 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "没有成功返回首页";
    }

    public final Object c(String p19, int p20, kotlin.coroutines.Continuation p21)
    {
        int v2_1;
        if (!(p21 instanceof com.yunke.helper.script.GetAppInstanceScriptSuspend$b)) {
            v2_1 = new com.yunke.helper.script.GetAppInstanceScriptSuspend$b(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$b) p21);
            String v3_40 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$b) p21).f;
            if ((v3_40 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.GetAppInstanceScriptSuspend$b) p21).f = (v3_40 - -2147483648);
            }
        }
        com.yunke.helper.script.GetAppInstanceScriptSuspend$b v6 = v2_1;
        String v3_0;
        String v3_17;
        int v2_4;
        com.yunke.repository.db.table.AppInstanceModel v5_7;
        int v14_3;
        String v1_22;
        int v12_10;
        String v3_23;
        int v11_1;
        String v3_3;
        com.yunke.repository.db.table.AppInstanceModel v5_29;
        String v3_19;
        Object v4_6;
        Object v4_8;
        com.yunke.repository.db.table.AppInstanceModel v5_1;
        int v12_9;
        Object v15_1;
        String v3_30;
        int v14_1;
        String v3_12;
        com.yunke.repository.db.table.AppInstanceModel v5_23;
        long v7_10;
        int v12_1;
        String v1_3 = v6.d;
        int v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                String v1_1 = com.yunke.helper.utils.AppUtils.a;
                v1_1.n("com.ss.android.ugc.aweme");
                String v3_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                v3_5.a().f("启动抖音中...");
                com.yunke.repository.db.table.AppInstanceModel v5_9 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_9, "mContext");
                String v1_2 = v1_1.i(v5_9);
                com.yunke.repository.db.table.AppInstanceModel v5_11 = new StringBuilder();
                v5_11.append("appVersion:");
                v5_11.append(v1_2);
                com.yunke.util.j.c("AutoTaskQueueService", v5_11.toString());
                String v3_6 = v3_5.a();
                com.yunke.repository.db.table.AppInstanceModel v5_14 = new StringBuilder();
                v5_14.append("已装版本：抖音V");
                v5_14.append(v1_2);
                v3_6.f(v5_14.toString());
                v6.a = this;
                v3_3 = p19;
                v6.b = p19;
                v5_7 = p20;
                v6.c = p20;
                v6.f = 1;
                if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v6) != v2_2) {
                    v12_1 = this;
                    v6.a = v12_1;
                    v6.b = v3_3;
                    v6.c = v5_7;
                    v6.f = 2;
                    if (v12_1.m(1000, v6) != v2_2) {
                        v5_1 = v3_3;
                        v3_0 = v5_7;
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("检测弹窗中，请稍后");
                        v6.a = v12_1;
                        v6.b = v5_1;
                        v6.c = v3_0;
                        v6.f = 3;
                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.e(v6) != v2_2) {
                            v6.a = v12_1;
                            v6.b = v5_1;
                            v6.c = v3_0;
                            v6.f = 4;
                            v1_3 = v12_1.k(v6);
                            if (v1_3 != v2_2) {
                                if (((Boolean) v1_3).booleanValue()) {
                                    v6.a = v12_1;
                                    v6.b = v5_1;
                                    v6.c = v3_0;
                                    v6.f = 6;
                                    if (com.yunke.helper.script.util.TiktokScriptUtil.a.s(v6) != v2_2) {
                                        v6.a = v12_1;
                                        v6.b = v5_1;
                                        v6.c = v3_0;
                                        v6.f = 7;
                                        if (v12_1.m(2000, v6) != v2_2) {
                                            String v1_20 = com.yunke.rpa.api.By.a.q("TextView").v("我，按钮");
                                            v6.a = v12_1;
                                            v6.b = v5_1;
                                            v6.c = v3_0;
                                            v6.f = 8;
                                            v1_3 = v1_20.l0(1000, v6);
                                            if (v1_3 != v2_2) {
                                                v12_9 = v3_0;
                                                String v3_8 = v5_1;
                                                com.yunke.repository.db.table.AppInstanceModel v5_15 = v12_1;
                                                String v1_21 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                if (v1_21 == null) {
                                                    v15_1 = v3_8;
                                                    v14_1 = v5_15;
                                                    v1_22 = 0;
                                                    String v3_11 = com.yunke.rpa.api.By.a.R0("我").v("我，按钮");
                                                    v6.a = v14_1;
                                                    v6.b = v15_1;
                                                    v6.c = v12_9;
                                                    v6.f = 10;
                                                    v3_12 = v3_11.l0(1000, v6);
                                                    if (v3_12 != v2_2) {
                                                        String v3_13 = ((com.yunke.rpa.uni.UiObject) v3_12);
                                                        if (v3_13 == null) {
                                                            v3_19 = v12_9;
                                                            v7_10 = v14_1;
                                                            v4_6 = v15_1;
                                                            v6.a = v7_10;
                                                            v6.b = v4_6;
                                                            v6.c = v3_19;
                                                            v6.f = 12;
                                                            if (v7_10.m(2000, v6) != v2_2) {
                                                                v6.a = v7_10;
                                                                v6.b = v4_6;
                                                                v6.c = v3_19;
                                                                v6.f = 13;
                                                                if (com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a.p(v6) != v2_2) {
                                                                    v12_10 = v3_19;
                                                                    v14_3 = v4_6;
                                                                    Object v15_2 = v7_10;
                                                                    String v3_22 = com.yunke.rpa.api.By.a.q("TextView").r0("抖音号");
                                                                    v6.a = v15_2;
                                                                    v6.b = v14_3;
                                                                    v6.c = v12_10;
                                                                    v6.f = 14;
                                                                    v3_23 = com.yunke.rpa.uni.BySelector.m0(v3_22, 0, v6, 1, 0);
                                                                    if (v3_23 != v2_2) {
                                                                        v4_8 = v15_2;
                                                                        String v3_24 = ((com.yunke.rpa.uni.UiObject) v3_23);
                                                                        if ((v3_24 == null) || (android.text.TextUtils.isEmpty(v3_24.getText()))) {
                                                                            v5_23 = 2;
                                                                            v11_1 = 1;
                                                                            com.yunke.util.j.c("AutoTaskQueueService", "----抖音号：null");
                                                                            v6.a = v4_8;
                                                                            v6.b = v14_3;
                                                                            v6.c = v12_10;
                                                                            v6.f = 17;
                                                                            v1_3 = v4_8.k(v6);
                                                                            if (v1_3 != v2_2) {
                                                                                v2_4 = v12_10;
                                                                                v3_17 = v14_3;
                                                                                int v14_4;
                                                                                if (((Boolean) v1_3).booleanValue()) {
                                                                                    v14_4 = v5_23;
                                                                                } else {
                                                                                    v14_4 = v11_1;
                                                                                }
                                                                                v4_8.n(v3_17, v14_4, v2_4);
                                                                                return "失败";
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            com.yunke.repository.db.table.AppInstanceModel v5_26 = v3_24.getText();
                                                                            long v7_13 = new StringBuilder();
                                                                            v7_13.append("----抖音号：");
                                                                            v7_13.append(v5_26);
                                                                            com.yunke.util.j.c("AutoTaskQueueService", v7_13.toString());
                                                                            v5_29 = new com.yunke.repository.db.table.AppInstanceModel();
                                                                            v5_29.setCategoryName(v14_3);
                                                                            long v7_16 = String.valueOf(v3_24.getText()).substring(4);
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_16, "this as java.lang.String).substring(startIndex)");
                                                                            v5_29.setAccount(v7_16);
                                                                            v5_29.setUpdateTime(new java.util.Date());
                                                                            v5_29.setIndex(v12_10);
                                                                            String v3_27 = v3_24.l();
                                                                            String v3_29 = com.yunke.rpa.api.By.a.q("TextView").h(v3_27.left, v1_22, com.blankj.utilcode.util.g1.i(), v3_27.top);
                                                                            v6.a = v4_8;
                                                                            v6.b = v5_29;
                                                                            v6.f = 15;
                                                                            v3_30 = v3_29.l0(100, v6);
                                                                            if (v3_30 != v2_2) {
                                                                                String v3_31 = ((com.yunke.rpa.uni.UiObject) v3_30);
                                                                                if (v3_31 != null) {
                                                                                    long v7_22 = v3_31.R();
                                                                                    com.yunke.rpa.uni.BySelector v8_10 = v3_31.getText();
                                                                                    int v9_3 = new StringBuilder();
                                                                                    v9_3.append("---hhhh---");
                                                                                    v9_3.append(v7_22);
                                                                                    v9_3.append("-----text---");
                                                                                    v9_3.append(v8_10);
                                                                                    com.yunke.util.j.c("AutoTaskQueueService", v9_3.toString());
                                                                                    if (String.valueOf(v3_31.getText()).length() > 0) {
                                                                                        v5_29.setName(String.valueOf(v3_31.getText()));
                                                                                    }
                                                                                }
                                                                                String v3_34 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                                                                long v7_28 = v3_34.a();
                                                                                com.yunke.rpa.uni.BySelector v8_11 = v5_29.getAccount();
                                                                                int v9_5 = new StringBuilder();
                                                                                v9_5.append("抖音号：");
                                                                                v9_5.append(v8_11);
                                                                                v7_28.f(v9_5.toString());
                                                                                String v3_36 = v3_34.a();
                                                                                long v7_29 = v5_29.getName();
                                                                                com.yunke.rpa.uni.BySelector v8_14 = new StringBuilder();
                                                                                v8_14.append("昵称：");
                                                                                v8_14.append(v7_29);
                                                                                v3_36.f(v8_14.toString());
                                                                                String v3_37 = com.yunke.rpa.api.By.a;
                                                                                com.yunke.rpa.uni.BySelector.Q(v3_37.q("ImageView").v("用户头像"), 0, 1, 0);
                                                                                long v7_36 = com.yunke.util.GsonUtils.a.d(v5_29);
                                                                                com.yunke.rpa.uni.BySelector v8_18 = new StringBuilder();
                                                                                v8_18.append("----model:");
                                                                                v8_18.append(v7_36);
                                                                                com.yunke.util.j.c("AutoTaskQueueService", v8_18.toString());
                                                                                com.yunke.rpa.uni.BySelector v8_19 = com.yunke.helper.UiApp.mContext;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_19, "mContext");
                                                                                long v7_42 = com.yunke.repository.db.AppDB.Companion.get(v8_19).getAppInstanceDao().safeInsertAppInstanceModel(v5_29);
                                                                                com.yunke.repository.db.table.AppInstanceModel v5_31 = new StringBuilder();
                                                                                v5_31.append("----insertStatus:");
                                                                                v5_31.append(v7_42);
                                                                                com.yunke.util.j.c("AutoTaskQueueService", v5_31.toString());
                                                                                com.yunke.rpa.api.By.W(v3_37, v1_22, v1_22, 2, 0);
                                                                                v6.a = 0;
                                                                                v6.b = 0;
                                                                                v6.f = 16;
                                                                                if (v4_8.m(2000, v6) != v2_2) {
                                                                                    return "";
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
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            v6.a = v14_1;
                                                            v6.b = v15_1;
                                                            v6.c = v12_9;
                                                            v6.f = 11;
                                                            if (com.yunke.rpa.uni.UiObject.B(v3_13, 0, 0, v6, 3, 0) != v2_2) {
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    v6.a = v5_15;
                                                    v6.b = v3_8;
                                                    v6.c = v12_9;
                                                    v6.f = 9;
                                                    v15_1 = v3_8;
                                                    v14_1 = v5_15;
                                                    v1_22 = 0;
                                                    if (com.yunke.rpa.uni.UiObject.B(v1_21, 0, 0, v6, 3, 0) != v2_2) {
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
                                        return v2_2;
                                    }
                                } else {
                                    com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                    v12_1.n(v5_1, 1, v3_0);
                                    com.yunke.rpa.api.By.W(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.f = 5;
                                    if (v12_1.m(1000, v6) != v2_2) {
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
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                String v3_2 = v6.c;
                com.yunke.repository.db.table.AppInstanceModel v5_6 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_7 = v3_2;
                v3_3 = v5_6;
                break;
            case 2:
                v3_0 = v6.c;
                v5_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v3_0 = v6.c;
                v5_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 4:
                v3_0 = v6.c;
                v5_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 6:
                v3_0 = v6.c;
                v5_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 7:
                v3_0 = v6.c;
                v5_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 8:
                v3_0 = v6.c;
                v5_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 9:
            case 11:
                v3_19 = v6.c;
                v4_6 = ((String) v6.b);
                v7_10 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_22 = 0;
                break;
            case 10:
                String v3_41 = v6.c;
                Object v4_19 = ((String) v6.b);
                long v7_47 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v12_9 = v3_41;
                v15_1 = v4_19;
                v14_1 = v7_47;
                v3_12 = v1_3;
                v1_22 = 0;
                break;
            case 12:
                v3_19 = v6.c;
                v4_6 = ((String) v6.b);
                v7_10 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_22 = 0;
                break;
            case 13:
                v3_19 = v6.c;
                v4_6 = ((String) v6.b);
                v7_10 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_22 = 0;
                break;
            case 14:
                String v3_35 = v6.c;
                Object v4_14 = ((String) v6.b);
                long v7_37 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v12_10 = v3_35;
                v14_3 = v4_14;
                v4_8 = v7_37;
                v3_23 = v1_3;
                v1_22 = 0;
                break;
            case 15:
                String v3_26 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v4_8 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_29 = v3_26;
                v3_30 = v1_3;
                v1_22 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return "";
            case 17:
                v2_4 = v6.c;
                v3_17 = ((String) v6.b);
                v4_8 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v5_23 = 2;
                v11_1 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "当前没有登录";
    }

    public final Object e(String p27, int p28, kotlin.coroutines.Continuation p29)
    {
        long v2_1;
        if (!(p29 instanceof com.yunke.helper.script.GetAppInstanceScriptSuspend$c)) {
            v2_1 = new com.yunke.helper.script.GetAppInstanceScriptSuspend$c(this, p29);
        } else {
            v2_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$c) p29);
            StringBuilder v3_29 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$c) p29).f;
            if ((v3_29 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.GetAppInstanceScriptSuspend$c) p29).f = (v3_29 - -2147483648);
            }
        }
        com.yunke.helper.script.GetAppInstanceScriptSuspend$c v6 = v2_1;
        int v12_2;
        String v1_23;
        String v5_7;
        int v4_9;
        int v8_1;
        Object v0_6;
        StringBuilder v3_3;
        int v15_3;
        Object v0_9;
        int v4_12;
        StringBuilder v7_17;
        Object v19_0;
        StringBuilder v7_1;
        StringBuilder v3_0;
        int v11_3;
        StringBuilder v3_11;
        int v4_0;
        int v8_11;
        StringBuilder v3_13;
        long v2_4;
        StringBuilder v7_7;
        String v1_2 = v6.d;
        long v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_2);
                String v1_1 = com.yunke.helper.utils.AppUtils.a;
                v1_1.n("com.zhiliaoapp.musically");
                StringBuilder v3_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                v3_5.a().f("启动Tiktok中...");
                StringBuilder v7_9 = com.yunke.helper.UiApp.mContext;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "mContext");
                String v1_3 = v1_1.e(v7_9);
                StringBuilder v7_11 = new StringBuilder();
                v7_11.append("appVersion:");
                v7_11.append(v1_3);
                com.yunke.util.j.c("AutoTaskQueueService", v7_11.toString());
                StringBuilder v3_6 = v3_5.a();
                StringBuilder v7_14 = new StringBuilder();
                v7_14.append("已装版本：TiktokV");
                v7_14.append(v1_3);
                v3_6.f(v7_14.toString());
                v6.a = this;
                v3_3 = p27;
                v6.b = p27;
                v7_7 = p28;
                v6.c = p28;
                v6.f = 1;
                if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v6) != v2_2) {
                    v8_1 = this;
                    v6.a = v8_1;
                    v6.b = v3_3;
                    v6.c = v7_7;
                    v6.f = 2;
                    v19_0 = "AutoTaskQueueService";
                    if (v8_1.m(1000, v6) != v2_2) {
                        v7_1 = v3_3;
                        v3_0 = v7_7;
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("检测弹窗中，请稍后");
                        v6.a = v8_1;
                        v6.b = v7_1;
                        v6.c = v3_0;
                        v6.f = 3;
                        if (com.yunke.helper.script.util.TiktokScriptUtil.a.e(v6) != v2_2) {
                            v6.a = v8_1;
                            v6.b = v7_1;
                            v6.c = v3_0;
                            v6.f = 4;
                            v1_2 = v8_1.j(v6);
                            if (v1_2 != v2_2) {
                                if (((Boolean) v1_2).booleanValue()) {
                                    v4_0 = v19_0;
                                    Object v17 = 1000;
                                    v6.a = v8_1;
                                    v6.b = v7_1;
                                    v6.c = v3_0;
                                    v6.f = 6;
                                    if (com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.A(com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a, 0, v6, 1, 0) != v2_2) {
                                        v6.a = v8_1;
                                        v6.b = v7_1;
                                        v6.c = v3_0;
                                        v6.f = 7;
                                        if (v8_1.m(2000, v6) != v2_2) {
                                            Object v0_4 = kotlin.collections.CollectionsKt.listOf(new String[] {"Profile", "主页"}));
                                            v6.a = v8_1;
                                            v6.b = v7_1;
                                            v6.c = v3_0;
                                            v6.f = 8;
                                            v1_2 = com.yunke.helper.script.sendprivatemsg.OverseasTiktokScriptGetSendPrivateMsg.a.g(v0_4, "android.widget.FrameLayout", v6);
                                            if (v1_2 != v2_2) {
                                                String[] v20_0;
                                                long v16;
                                                Object v0_5 = v3_0;
                                                StringBuilder v3_8 = v7_1;
                                                String v5_4 = v8_1;
                                                String v1_21 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                if (v1_21 == null) {
                                                    v16 = v0_5;
                                                    v17 = v3_8;
                                                    v15_3 = v4_0;
                                                    v20_0 = v5_4;
                                                    v0_6 = 2000;
                                                } else {
                                                    v6.a = v5_4;
                                                    v6.b = v3_8;
                                                    v6.c = v0_5;
                                                    v6.f = 9;
                                                    v20_0 = v5_4;
                                                    v16 = v0_5;
                                                    v17 = v3_8;
                                                    v15_3 = v4_0;
                                                    v0_6 = 2000;
                                                    if (com.yunke.rpa.uni.UiObject.B(v1_21, 0, 0, v6, 3, 0) == v2_2) {
                                                        return v2_2;
                                                    }
                                                }
                                                v3_11 = v16;
                                                v7_17 = v17;
                                                v8_11 = v20_0;
                                                v6.a = v8_11;
                                                v6.b = v7_17;
                                                v6.c = v3_11;
                                                v6.f = 10;
                                                if (v8_11.m(v0_6, v6) != v2_2) {
                                                    v6.a = v8_11;
                                                    v6.b = v7_17;
                                                    v6.c = v3_11;
                                                    v6.f = 11;
                                                    v4_9 = v8_11.j(v6);
                                                    if (v4_9 != v2_2) {
                                                        if (((Boolean) v4_9).booleanValue()) {
                                                            v4_12 = 0;
                                                            v5_7 = 1;
                                                            v6.a = v8_11;
                                                            v6.b = v7_17;
                                                            v6.c = v3_11;
                                                            v6.f = 13;
                                                            if (com.yunke.helper.script.TokerTiktokGetMineWorksDetailsScript.a.p(v6) != v2_2) {
                                                                v11_3 = v7_17;
                                                                v12_2 = v8_11;
                                                                StringBuilder v7_20 = com.yunke.rpa.api.By.a.q("android.widget.Button").r0("@");
                                                                v6.a = v12_2;
                                                                v6.b = v11_3;
                                                                v6.c = v3_11;
                                                                v6.f = 14;
                                                                v1_2 = v7_20.l0(200, v6);
                                                                if (v1_2 != v2_2) {
                                                                    Object v19_2;
                                                                    String v1_22 = ((com.yunke.rpa.uni.UiObject) v1_2);
                                                                    if (v1_22 == null) {
                                                                        v19_2 = "";
                                                                    } else {
                                                                        Object v0_8 = v1_22.getText();
                                                                        if (v0_8 == null) {
                                                                        } else {
                                                                            Object v0_10 = v0_8.toString();
                                                                            if (v0_10 == null) {
                                                                            } else {
                                                                                Object v0_12 = kotlin.text.StringsKt.trim(v0_10).toString();
                                                                                if (v0_12 != null) {
                                                                                    v19_2 = v0_12;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    if ((v1_22 == null) || (android.text.TextUtils.isEmpty(v19_2))) {
                                                                        v1_23 = 2;
                                                                        com.yunke.util.j.c(v15_3, "----抖音号：null");
                                                                        v6.a = v12_2;
                                                                        v6.b = v11_3;
                                                                        v6.c = v3_11;
                                                                        v6.f = 16;
                                                                        v0_9 = v12_2.j(v6);
                                                                        if (v0_9 != v2_2) {
                                                                            v2_4 = v3_11;
                                                                            v3_13 = v11_3;
                                                                            int v15_4;
                                                                            if (((Boolean) v0_9).booleanValue()) {
                                                                                v15_4 = v1_23;
                                                                            } else {
                                                                                v15_4 = v5_7;
                                                                            }
                                                                            v12_2.n(v3_13, v15_4, v2_4);
                                                                            return "失败";
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    } else {
                                                                        String v5_15;
                                                                        Object v0_19 = v1_22.getText();
                                                                        String v5_11 = new StringBuilder();
                                                                        v5_11.append("----抖音号：");
                                                                        v5_11.append(v0_19);
                                                                        com.yunke.util.j.c(v15_3, v5_11.toString());
                                                                        Object v0_22 = new com.yunke.repository.db.table.AppInstanceModel();
                                                                        v0_22.setCategoryName(v11_3);
                                                                        String v5_14 = ((String) kotlin.collections.CollectionsKt.lastOrNull(kotlin.text.StringsKt.split$default(v19_2, new String[] {"@"}), 0, 0, 6, 0)));
                                                                        if (v5_14 == null) {
                                                                            v5_15 = "";
                                                                        } else {
                                                                            v5_15 = v5_14.toString();
                                                                            if (v5_15 == null) {
                                                                            }
                                                                        }
                                                                        v0_22.setAccount(v5_15);
                                                                        v0_22.setUpdateTime(new java.util.Date());
                                                                        v0_22.setIndex(v3_11);
                                                                        StringBuilder v3_15 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                        String v5_18 = v0_22.getAccount();
                                                                        StringBuilder v7_23 = new StringBuilder();
                                                                        v7_23.append("TiktokId：");
                                                                        v7_23.append(v5_18);
                                                                        v3_15.f(v7_23.toString());
                                                                        String v1_27 = com.yunke.rpa.api.By.a.q("android.widget.Button").h(v4_12, v4_12, com.blankj.utilcode.util.g1.d(), v1_22.l().top).F(1000);
                                                                        if (v1_27 != null) {
                                                                            StringBuilder v3_20 = new java.util.ArrayList();
                                                                            String v1_28 = v1_27.iterator();
                                                                            while (v1_28.hasNext()) {
                                                                                int v8_15 = ((com.yunke.rpa.uni.UiObject) v1_28.next()).Q0();
                                                                                if (v8_15.length() <= 0) {
                                                                                    v8_15 = 0;
                                                                                }
                                                                                if (v8_15 != 0) {
                                                                                    v3_20.add(v8_15);
                                                                                }
                                                                            }
                                                                            String v1_30 = com.yunke.helper.script.Script.a.n();
                                                                            String v5_23 = com.yunke.util.GsonUtils.a.d(v3_20);
                                                                            StringBuilder v7_25 = new StringBuilder();
                                                                            v7_25.append("AutoTaskQueueService----button---");
                                                                            v7_25.append(v5_23);
                                                                            com.yunke.util.j.a(v1_30, v7_25.toString());
                                                                            if (!v3_20.isEmpty()) {
                                                                                v0_22.setName(((String) v3_20.get(v4_12)));
                                                                            }
                                                                        }
                                                                        if (android.text.TextUtils.isEmpty(v0_22.getName())) {
                                                                            v0_22.setName(v0_22.getAccount());
                                                                        }
                                                                        String v1_38 = com.yunke.util.GsonUtils.a.d(v0_22);
                                                                        StringBuilder v3_22 = new StringBuilder();
                                                                        v3_22.append("----model:");
                                                                        v3_22.append(v1_38);
                                                                        com.yunke.util.j.c(v15_3, v3_22.toString());
                                                                        StringBuilder v3_23 = com.yunke.helper.UiApp.mContext;
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_23, "mContext");
                                                                        Object v0_23 = com.yunke.repository.db.AppDB.Companion.get(v3_23).getAppInstanceDao().safeInsertAppInstanceModel(v0_22);
                                                                        StringBuilder v3_25 = new StringBuilder();
                                                                        v3_25.append("----insertStatus:");
                                                                        v3_25.append(v0_23);
                                                                        com.yunke.util.j.c(v15_3, v3_25.toString());
                                                                        com.yunke.rpa.api.By.W(com.yunke.rpa.api.By.a, v4_12, v4_12, 2, 0);
                                                                        v6.a = 0;
                                                                        v6.b = 0;
                                                                        v6.f = 15;
                                                                        if (v12_2.m(2000, v6) != v2_2) {
                                                                            return "";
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
                                                            com.yunke.util.j.c(v15_3, "----当前没有登录----");
                                                            v8_11.n(v7_17, 1, v3_11);
                                                            com.yunke.rpa.api.By.W(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                            v6.a = 0;
                                                            v6.b = 0;
                                                            v6.f = 12;
                                                            if (v8_11.m(1000, v6) != v2_2) {
                                                                return "当前没有登录";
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
                                                return v2_2;
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    com.yunke.util.j.c(v19_0, "----当前没有登录----");
                                    v8_1.n(v7_1, 1, v3_0);
                                    com.yunke.rpa.api.By.W(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.f = 5;
                                    if (v8_1.m(1000, v6) != v2_2) {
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
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                StringBuilder v3_2 = v6.c;
                StringBuilder v7_6 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v7_7 = v3_2;
                v3_3 = v7_6;
                break;
            case 2:
                v3_0 = v6.c;
                v7_1 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19_0 = "AutoTaskQueueService";
                break;
            case 3:
                v3_0 = v6.c;
                v7_1 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19_0 = "AutoTaskQueueService";
                break;
            case 4:
                v3_0 = v6.c;
                v7_1 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v19_0 = "AutoTaskQueueService";
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_2);
                break;
            case 6:
                v3_0 = v6.c;
                v7_1 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_0 = "AutoTaskQueueService";
                v17 = 1000;
                break;
            case 7:
                v3_0 = v6.c;
                v7_1 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_0 = "AutoTaskQueueService";
                int v15 = 0;
                break;
            case 8:
                v3_0 = v6.c;
                v7_1 = ((String) v6.b);
                v8_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_0 = "AutoTaskQueueService";
                v17 = 1000;
                break;
            case 9:
                v3_11 = v6.c;
                v7_17 = ((String) v6.b);
                v8_11 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v15_3 = "AutoTaskQueueService";
                v0_6 = 2000;
                break;
            case 10:
                v3_11 = v6.c;
                v7_17 = ((String) v6.b);
                v8_11 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v15_3 = "AutoTaskQueueService";
                break;
            case 11:
                v3_11 = v6.c;
                v7_17 = ((String) v6.b);
                v8_11 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v4_9 = v1_2;
                v15_3 = "AutoTaskQueueService";
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return "当前没有登录";
            case 13:
                v3_11 = v6.c;
                v11_3 = ((String) v6.b);
                v12_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v15_3 = "AutoTaskQueueService";
                v5_7 = 1;
                v4_12 = 0;
                break;
            case 14:
                v3_11 = v6.c;
                v11_3 = ((String) v6.b);
                v12_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v15_3 = "AutoTaskQueueService";
                v5_7 = 1;
                v4_12 = 0;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_2);
                return "";
            case 16:
                v2_4 = v6.c;
                v3_13 = ((String) v6.b);
                String v5_9 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_2);
                v0_9 = v1_2;
                v12_2 = v5_9;
                v1_23 = 2;
                v5_7 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "当前没有登录";
    }

    public final Object f(String p20, int p21, kotlin.coroutines.Continuation p22)
    {
        String v2_1;
        if (!(p22 instanceof com.yunke.helper.script.GetAppInstanceScriptSuspend$d)) {
            v2_1 = new com.yunke.helper.script.GetAppInstanceScriptSuspend$d(this, p22);
        } else {
            v2_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$d) p22);
            String v3_24 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$d) p22).g;
            if ((v3_24 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.GetAppInstanceScriptSuspend$d) p22).g = (v3_24 - -2147483648);
            }
        }
        com.yunke.helper.script.GetAppInstanceScriptSuspend$d v6 = v2_1;
        String v3_10;
        String v1_66;
        String v8_3;
        String v7_13;
        com.yunke.helper.script.GetAppInstanceScriptSuspend v10_0;
        int v4_4;
        String v8_4;
        com.yunke.repository.db.table.AppInstanceModel v9_9;
        String v7_2;
        String v12_5;
        String v12_6;
        String v7_5;
        String v7_6;
        String v3_3;
        String v3_5;
        String v3_6;
        String v3_25;
        String v8_0;
        int v14_1;
        String v1_1 = v6.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6.a = this;
                v1_66 = p20;
                v6.b = p20;
                v3_25 = p21;
                v6.c = p21;
                v6.g = 1;
                if (this.m(2000, v6) != v2_2) {
                    v8_0 = this;
                    v6.a = v8_0;
                    v6.b = v1_66;
                    v6.c = v3_25;
                    v6.g = 2;
                    String v7_1 = com.yunke.helper.script.util.WechatScriptUtil.a.a0(v6);
                    if (v7_1 != v2_2) {
                        v7_2 = v1_66;
                        v1_1 = v7_1;
                        if (((Boolean) v1_1).booleanValue()) {
                            com.yunke.util.j.c("AutoTaskQueueService", "----登录验证完成----11111");
                            com.yunke.util.j.c("AutoTaskQueueService", "----登录验证完成，查看是否到达首页----");
                            v6.a = v8_0;
                            v6.b = v7_2;
                            v6.c = v3_25;
                            v6.g = 4;
                            if (v8_0.m(1000, v6) != v2_2) {
                                String v1_8 = v7_2;
                                String v12_1 = v8_0;
                                v6.a = v12_1;
                                v6.b = v1_8;
                                v6.c = v3_25;
                                v6.g = 5;
                                int v4_0 = v3_25;
                                v10_0 = 1000;
                                String v3_2 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v4_0, 0, v6, 2, 0);
                                if (v3_2 != v2_2) {
                                    v7_5 = v1_8;
                                    v1_1 = v3_2;
                                    v3_3 = v4_0;
                                    v8_3 = v12_1;
                                    if (((Boolean) v1_1).booleanValue()) {
                                        com.yunke.util.j.c("AutoTaskQueueService", "----当前已经到达首页-----");
                                        String v1_12 = com.blankj.utilcode.util.g1.i();
                                        int v4_1 = com.blankj.utilcode.util.g1.g();
                                        int v4_2 = com.yunke.rpa.api.By.a.R0("我").m("TextView").h((v1_12 - (v1_12 / 4)), (v4_1 + -300), v1_12, v4_1);
                                        v6.a = v8_3;
                                        v6.b = v7_5;
                                        v6.c = v3_3;
                                        v6.d = v1_12;
                                        v6.g = 7;
                                        int v4_3 = v4_2.l0(v10_0, v6);
                                        if (v4_3 != v2_2) {
                                            v12_5 = v1_12;
                                            v14_1 = v3_3;
                                            v1_1 = v4_3;
                                            v3_5 = v7_5;
                                            v4_4 = v8_3;
                                            String v1_13 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                            if (v1_13 == null) {
                                                v8_4 = v3_5;
                                                v3_6 = v12_5;
                                                v7_6 = v14_1;
                                                String v1_16 = com.yunke.rpa.api.By.a;
                                                v1_16.F0();
                                                String v1_18 = v1_16.q("TextView").r0("微信号");
                                                v6.a = v4_4;
                                                v6.b = v8_4;
                                                v6.c = v7_6;
                                                v6.d = v3_6;
                                                v6.g = 9;
                                                v1_1 = v1_18.l0(v10_0, v6);
                                                if (v1_1 != v2_2) {
                                                    String v1_19 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                    if ((v1_19 == null) || (android.text.TextUtils.isEmpty(v1_19.getText()))) {
                                                        com.yunke.util.j.c("AutoTaskQueueService", "----微信号：null");
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取微信信息失败");
                                                        return "获取微信信息失败";
                                                    } else {
                                                        StringBuilder v5_11 = v1_19.Q0();
                                                        com.yunke.repository.db.table.AppInstanceModel v9_2 = new StringBuilder();
                                                        v9_2.append("----微信号：");
                                                        v9_2.append(v5_11);
                                                        com.yunke.util.j.c("AutoTaskQueueService", v9_2.toString());
                                                        StringBuilder v5_15 = String.valueOf(v1_19.getText()).substring(4);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_15, "this as java.lang.String).substring(startIndex)");
                                                        com.yunke.repository.db.table.AppInstanceModel v9_6 = new StringBuilder();
                                                        v9_6.append("substring---");
                                                        v9_6.append(v5_15);
                                                        com.yunke.util.j.c("AutoTaskQueueService", v9_6.toString());
                                                        v9_9 = new com.yunke.repository.db.table.AppInstanceModel();
                                                        v9_9.setCategoryName(v8_4);
                                                        v9_9.setAccount(v5_15);
                                                        v9_9.setUpdateTime(new java.util.Date());
                                                        v9_9.setIndex(v7_6);
                                                        StringBuilder v5_19 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_MY_PAGE_REMARK_8056);
                                                        if ((v5_19 == null) || (android.text.TextUtils.isEmpty(v5_19.getText()))) {
                                                            String v1_25 = com.yunke.rpa.api.By.a.q("android.view.View").h(0, 0, v3_6, v1_19.l().top);
                                                            v6.a = v4_4;
                                                            v6.b = v9_9;
                                                            v6.g = 10;
                                                            v1_1 = v1_25.l0(100, v6);
                                                            if (v1_1 != v2_2) {
                                                                v7_13 = v4_4;
                                                                v3_10 = v9_9;
                                                                String v1_26 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                if (v1_26 != null) {
                                                                    int v4_7 = v1_26.R();
                                                                    StringBuilder v5_22 = v1_26.getText();
                                                                    String v8_8 = new StringBuilder();
                                                                    v8_8.append("---hhhh---");
                                                                    v8_8.append(v4_7);
                                                                    v8_8.append("-----text---");
                                                                    v8_8.append(v5_22);
                                                                    com.yunke.util.j.c("AutoTaskQueueService", v8_8.toString());
                                                                    v3_10.setName(v1_26.Q0());
                                                                }
                                                                v9_9 = v3_10;
                                                                v4_4 = v7_13;
                                                                if (android.text.TextUtils.isEmpty(v9_9.getName())) {
                                                                    String v3_12 = com.yunke.helper.util.WechatUI.ID_MY_PAGE_REMARK_8056;
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "ID_MY_PAGE_REMARK_8056");
                                                                    String v1_35 = com.yunke.rpa.api.By.a.X(v3_12).w0(1).P(v10_0);
                                                                    if (v1_35 != null) {
                                                                        v9_9.setName(v1_35.Q0());
                                                                        String v3_15 = com.yunke.helper.script.Script.a.n();
                                                                        String v1_36 = v1_35.getText();
                                                                        StringBuilder v5_25 = new StringBuilder();
                                                                        v5_25.append("---text--id===");
                                                                        v5_25.append(v1_36);
                                                                        com.yunke.util.j.a(v3_15, v5_25.toString());
                                                                    }
                                                                }
                                                                String v1_39 = com.yunke.util.GsonUtils.a.d(v9_9);
                                                                String v3_17 = new StringBuilder();
                                                                v3_17.append("----model:");
                                                                v3_17.append(v1_39);
                                                                com.yunke.util.j.c("AutoTaskQueueService", v3_17.toString());
                                                                String v1_41 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                                                String v3_18 = v1_41.a();
                                                                StringBuilder v5_27 = v9_9.getAccount();
                                                                String v7_17 = new StringBuilder();
                                                                v7_17.append("微信号：");
                                                                v7_17.append(v5_27);
                                                                v3_18.f(v7_17.toString());
                                                                String v1_42 = v1_41.a();
                                                                String v3_19 = v9_9.getName();
                                                                StringBuilder v5_30 = new StringBuilder();
                                                                v5_30.append("昵称：");
                                                                v5_30.append(v3_19);
                                                                v1_42.f(v5_30.toString());
                                                                String v3_21 = com.yunke.helper.UiApp.mContext;
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_21, "mContext");
                                                                String v7_19 = com.yunke.repository.db.AppDB.Companion.get(v3_21).getAppInstanceDao().safeInsertAppInstanceModel(v9_9);
                                                                String v1_47 = new StringBuilder();
                                                                v1_47.append("----insertStatus:");
                                                                v1_47.append(v7_19);
                                                                com.yunke.util.j.c("AutoTaskQueueService", v1_47.toString());
                                                                com.yunke.rpa.api.By.a.U();
                                                                v6.a = 0;
                                                                v6.b = 0;
                                                                v6.g = 11;
                                                                if (v4_4.m(2000, v6) != v2_2) {
                                                                    return "";
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            v9_9.setName(v5_19.getText().toString());
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                v6.a = v4_4;
                                                v6.b = v3_5;
                                                v6.c = v14_1;
                                                v6.d = v12_5;
                                                v6.g = 8;
                                                if (com.yunke.rpa.uni.UiObject.B(v1_13, 0, 0, v6, 3, 0) != v2_2) {
                                                    v8_4 = v3_5;
                                                    v3_6 = v12_5;
                                                    v7_6 = v14_1;
                                                    v12_6 = v4_4;
                                                    v4_4 = v12_6;
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        com.yunke.util.j.c("AutoTaskQueueService", "----没有成功返回首页----");
                                        v8_3.n(v7_5, 1, v3_3);
                                        com.yunke.rpa.api.By.a.U();
                                        v6.a = 0;
                                        v6.b = 0;
                                        v6.g = 6;
                                        if (v8_3.m(v10_0, v6) != v2_2) {
                                            return "没有返回到首页";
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
                            com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                            v8_0.n(v7_2, 1, v3_25);
                            com.yunke.rpa.api.By.a.U();
                            v6.a = 0;
                            v6.b = 0;
                            v6.g = 3;
                            if (v8_0.m(1000, v6) != v2_2) {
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
            case 1:
                v3_25 = v6.c;
                String v7_26 = ((String) v6.b);
                v8_0 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_66 = v7_26;
                break;
            case 2:
                v3_25 = v6.c;
                v7_2 = ((String) v6.b);
                v8_0 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_25 = v6.c;
                v7_2 = ((String) v6.b);
                v8_0 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                v3_3 = v6.c;
                v7_5 = ((String) v6.b);
                v8_3 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 1000;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return "没有返回到首页";
            case 7:
                String v3_23 = v6.d;
                String v7_21 = v6.c;
                String v8_13 = ((String) v6.b);
                String v12_11 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 1000;
                v14_1 = v7_21;
                v4_4 = v12_11;
                v12_5 = v3_23;
                v3_5 = v8_13;
                break;
            case 8:
                v3_6 = v6.d;
                v7_6 = v6.c;
                v8_4 = ((String) v6.b);
                v12_6 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 1000;
                break;
            case 9:
                v3_6 = v6.d;
                v7_6 = v6.c;
                v8_4 = ((String) v6.b);
                com.yunke.repository.db.table.AppInstanceModel v9_12 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 1000;
                v4_4 = v9_12;
                break;
            case 10:
                v3_10 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v7_13 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v10_0 = 1000;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "没有登录";
    }

    public final Object g(String p31, int p32, kotlin.coroutines.Continuation p33)
    {
        String v2_1;
        if (!(p33 instanceof com.yunke.helper.script.GetAppInstanceScriptSuspend$e)) {
            v2_1 = new com.yunke.helper.script.GetAppInstanceScriptSuspend$e(this, p33);
        } else {
            v2_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$e) p33);
            String v3_67 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$e) p33).k;
            if ((v3_67 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.GetAppInstanceScriptSuspend$e) p33).k = (v3_67 - -2147483648);
            }
        }
        com.yunke.helper.script.GetAppInstanceScriptSuspend$e v7_0 = v2_1;
        int v9_7;
        int v9_9;
        int v6_20;
        Object v1_35;
        int v6_21;
        String v3_55;
        int v9_13;
        int v9_14;
        long v5_43;
        int v6_25;
        String v3_59;
        int v6_29;
        String v4_57;
        int v6_31;
        String v24_0;
        int v6_35;
        StringBuilder v8_9;
        StringBuilder v8_10;
        String v3_70;
        int v6_40;
        Object v0_3;
        android.graphics.Rect v10_0;
        long v5_61;
        android.graphics.Rect v10_2;
        android.graphics.Rect v10_4;
        String v3_8;
        android.graphics.Rect v10_5;
        android.graphics.Rect v10_6;
        int v6_48;
        Object v0_11;
        String v3_11;
        Object v0_12;
        android.graphics.Rect v10_10;
        String v4_6;
        String v3_15;
        String v3_17;
        String v4_12;
        StringBuilder v8_31;
        int v11_2;
        String v13_0;
        Object v1_3;
        String v13_2;
        StringBuilder v8_35;
        String v3_24;
        String v13_3;
        long v5_10;
        String v13_4;
        String v3_26;
        String v4_19;
        String v13_5;
        long v5_12;
        String v13_6;
        String v3_27;
        long v5_13;
        String v3_29;
        String v4_22;
        String v3_30;
        int v14_0;
        long v5_16;
        String v4_24;
        String v3_32;
        int v14_3;
        String v3_34;
        int v14_4;
        int v14_5;
        String v26;
        int v14_6;
        int v6_1;
        String v4_29;
        String v3_36;
        long v5_22;
        String v15_0;
        StringBuilder v8_50;
        String v4_31;
        String v3_39;
        String v3_40;
        Object v1_22;
        int v6_6;
        long v5_26;
        String v4_34;
        Object v1_24;
        String v15_6;
        String v4_37;
        String v15_7;
        String v4_39;
        long v5_32;
        int v19_1;
        int v9_3;
        String v28;
        String v4_44;
        Object v1_23 = v7_0.i;
        String v2_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v33_1 = "账号：";
        switch (v7_0.k) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_23);
                com.yunke.rpa.api.By.a.P0(2000);
                v7_0.a = this;
                v3_40 = p31;
                v7_0.b = p31;
                v5_43 = p32;
                v7_0.f = p32;
                v7_0.k = 1;
                if (com.yunke.helper.script.util.TiktokScriptUtil.a.i(v7_0) != v2_3) {
                    v6_48 = this;
                    v7_0.a = v6_48;
                    v7_0.b = v3_40;
                    v7_0.f = v5_43;
                    v7_0.k = 2;
                    v1_23 = com.yunke.helper.script.util.WeworkScriptUtil.a.Q(v7_0);
                    if (v1_23 != v2_3) {
                        v13_6 = v3_40;
                        v10_6 = v5_43;
                        v14_6 = v6_48;
                        if (((Boolean) v1_23).booleanValue()) {
                            com.yunke.util.j.c("AutoTaskQueueService", "----登录验证完成----11111");
                            String v4_40 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v10_6);
                            v7_0.a = v14_6;
                            v7_0.b = v13_6;
                            v7_0.f = v10_6;
                            v7_0.k = 4;
                            int v6_51 = v7_0;
                            v9_14 = "----没有成功返回首页----";
                            v26 = "TextView";
                            v1_24 = "AutoTaskQueueService";
                            v3_36 = com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, v4_40, 0, v6_51, 2, 0);
                            v7_0 = v6_51;
                            if (v3_36 != v2_3) {
                                if (((Boolean) v3_36).booleanValue()) {
                                    long v5_48 = new com.yunke.repository.db.table.AppInstanceModel();
                                    v5_48.setCategoryName(v13_6);
                                    v7_0.a = v14_6;
                                    v7_0.b = v13_6;
                                    v7_0.c = v5_48;
                                    v7_0.f = v10_6;
                                    v7_0.k = 6;
                                    v24_0 = v1_24;
                                    android.graphics.Rect v20_2 = v5_48;
                                    v0_12 = 1000;
                                    v3_34 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "我", 0, v7_0, 2, 0);
                                    if (v3_34 != v2_3) {
                                        v4_37 = v14_6;
                                        v14_5 = v13_6;
                                        v13_5 = v20_2;
                                        String v3_47 = ((com.yunke.rpa.uni.UiObject) v3_34);
                                        if (v3_47 != null) {
                                            v15_0 = "账号：";
                                            v0_3 = v24_0;
                                            v1_3 = 1;
                                            v7_0.a = v4_37;
                                            v7_0.b = v14_5;
                                            v7_0.c = v13_5;
                                            v7_0.f = v10_6;
                                            v7_0.k = 24;
                                            if (com.yunke.rpa.uni.UiObject.C(v3_47, 0, 1, 0, v7_0, 4, 0) != v2_3) {
                                                v3_11 = v10_6;
                                                v4_6 = v13_5;
                                                v5_10 = v14_5;
                                                v6_21 = v4_37;
                                                v7_0.a = v6_21;
                                                v7_0.b = v5_10;
                                                v7_0.c = v4_6;
                                                v7_0.f = v3_11;
                                                v7_0.k = 25;
                                                if (v6_21.m(1000, v7_0) != v2_3) {
                                                    v9_3 = v3_11;
                                                    v10_0 = v4_6;
                                                    v13_0 = v5_10;
                                                    v14_0 = v6_21;
                                                    String v3_51 = com.yunke.rpa.api.By.a.q(v26).n0("对外名片");
                                                    v7_0.a = v14_0;
                                                    v7_0.b = v13_0;
                                                    v7_0.c = v10_0;
                                                    v7_0.f = v9_3;
                                                    v7_0.k = 26;
                                                    int v6_54 = v7_0;
                                                    v28 = v26;
                                                    v3_8 = com.yunke.rpa.uni.BySelector.m0(v3_51, 0, v6_54, 1, 0);
                                                    v7_0 = v6_54;
                                                    if (v3_8 != v2_3) {
                                                        String v3_52 = ((com.yunke.rpa.uni.UiObject) v3_8);
                                                        if (v3_52 == null) {
                                                            v19_1 = 2;
                                                            int v6_72;
                                                            com.yunke.util.j.c(v0_3, "----获取企业微信账号信息失败--us");
                                                            if (com.yunke.helper.script.util.WeworkScriptUtil.a.P()) {
                                                                v6_72 = v19_1;
                                                            } else {
                                                                v6_72 = 1;
                                                            }
                                                            v14_0.n(v13_0, v6_72, v9_3);
                                                            com.yunke.rpa.api.By.a.V(0, 1);
                                                            v7_0.a = 0;
                                                            v7_0.b = 0;
                                                            v7_0.c = 0;
                                                            v7_0.d = 0;
                                                            v7_0.k = 31;
                                                            if (v14_0.m(2000, v7_0) != v2_3) {
                                                                return "";
                                                            } else {
                                                                return v2_3;
                                                            }
                                                        } else {
                                                            String v3_53 = v3_52.l();
                                                            v19_1 = 2;
                                                            v33_1 = v15_0;
                                                            String v4_51 = com.yunke.rpa.api.By.a.q("ImageView").h((com.blankj.utilcode.util.g1.i() / 2), 0, com.blankj.utilcode.util.g1.i(), v3_53.top).w0(v1_3);
                                                            v7_0.a = v14_0;
                                                            v7_0.b = v13_0;
                                                            v7_0.c = v10_0;
                                                            v7_0.d = v3_53;
                                                            v7_0.f = v9_3;
                                                            v7_0.k = 27;
                                                            int v6_58 = v7_0;
                                                            v15_6 = v3_53;
                                                            v3_55 = com.yunke.rpa.uni.BySelector.m0(v4_51, 0, v6_58, 1, 0);
                                                            v7_0 = v6_58;
                                                            if (v3_55 != v2_3) {
                                                                String v3_56 = ((com.yunke.rpa.uni.UiObject) v3_55);
                                                                if (v3_56 == null) {
                                                                } else {
                                                                    String v3_57 = v3_56.l();
                                                                    long v5_59 = v28;
                                                                    android.graphics.Rect v20_3 = v5_59;
                                                                    Object v1_34 = com.yunke.rpa.api.By.a.q(v5_59).h(0, (v3_57.top - 100), v3_57.left, v3_57.centerX());
                                                                    v7_0.a = v14_0;
                                                                    v7_0.b = v13_0;
                                                                    v7_0.c = v10_0;
                                                                    v7_0.d = v15_6;
                                                                    v7_0.e = v3_57;
                                                                    v7_0.f = v9_3;
                                                                    v7_0.k = 28;
                                                                    int v6_61 = v7_0;
                                                                    android.graphics.Rect v17 = v3_57;
                                                                    v1_35 = v20_3;
                                                                    v3_59 = com.yunke.rpa.uni.BySelector.m0(v1_34, 0, v6_61, 1, 0);
                                                                    v7_0 = v6_61;
                                                                    if (v3_59 != v2_3) {
                                                                        v5_61 = v15_6;
                                                                        v4_57 = v17;
                                                                        v15_7 = v13_0;
                                                                        String v13_7;
                                                                        String v3_60 = ((com.yunke.rpa.uni.UiObject) v3_59);
                                                                        if (v3_60 == null) {
                                                                            v13_7 = "";
                                                                        } else {
                                                                            int v6_62 = v3_60.getText();
                                                                            StringBuilder v8_26 = new StringBuilder();
                                                                            v8_26.append("--uiRemark--");
                                                                            v8_26.append(v6_62);
                                                                            com.yunke.util.j.c(v0_3, v8_26.toString());
                                                                            v13_7 = String.valueOf(v3_60.getText());
                                                                        }
                                                                        String v3_66 = com.yunke.rpa.api.By.a.q(v1_35).h(0, v4_57.bottom, v4_57.left, v5_61.top);
                                                                        v7_0.a = v14_0;
                                                                        v7_0.b = v15_7;
                                                                        v7_0.c = v10_0;
                                                                        v7_0.d = v13_7;
                                                                        v7_0.e = 0;
                                                                        v7_0.f = v9_3;
                                                                        v7_0.k = 29;
                                                                        int v6_65 = v7_0;
                                                                        v1_23 = com.yunke.rpa.uni.BySelector.m0(v3_66, 0, v6_65, 1, 0);
                                                                        v7_0 = v6_65;
                                                                        if (v1_23 != v2_3) {
                                                                            v3_39 = v9_3;
                                                                            v4_44 = v13_7;
                                                                            Object v1_40;
                                                                            Object v1_39 = ((com.yunke.rpa.uni.UiObject) v1_23);
                                                                            if (v1_39 == null) {
                                                                                v1_40 = "";
                                                                            } else {
                                                                                long v5_64 = v1_39.getText();
                                                                                int v6_67 = new StringBuilder();
                                                                                v6_67.append("--uiname--");
                                                                                v6_67.append(v5_64);
                                                                                com.yunke.util.j.c(v0_3, v6_67.toString());
                                                                                v1_40 = String.valueOf(v1_39.getText());
                                                                            }
                                                                            if ((android.text.TextUtils.isEmpty(v4_44)) || (android.text.TextUtils.isEmpty(v1_40))) {
                                                                                v9_3 = v3_39;
                                                                                v13_0 = v15_7;
                                                                            } else {
                                                                                long v5_69 = new StringBuilder();
                                                                                v5_69.append(v4_44);
                                                                                v5_69.append(v1_40);
                                                                                v10_0.setAccount(v5_69.toString());
                                                                                v10_0.setUpdateTime(new java.util.Date());
                                                                                v10_0.setIndex(v3_39);
                                                                                v10_0.setName(v1_40);
                                                                                String v4_64 = com.yunke.helper.UiApp.mContext;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_64, "mContext");
                                                                                String v4_65 = com.yunke.repository.db.AppDB.Companion.get(v4_64).getAppInstanceDao().safeInsertAppInstanceModel(v10_0);
                                                                                Object v1_46 = new StringBuilder();
                                                                                v1_46.append("----insertStatus:");
                                                                                v1_46.append(v4_65);
                                                                                com.yunke.util.j.c(v0_3, v1_46.toString());
                                                                                Object v1_49 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                String v4_66 = v10_0.getAccount();
                                                                                long v5_71 = new StringBuilder();
                                                                                v5_71.append(v33_1);
                                                                                v5_71.append(v4_66);
                                                                                v1_49.f(v5_71.toString());
                                                                                com.yunke.rpa.api.By.a.V(0, 1);
                                                                                v7_0.a = v14_0;
                                                                                v7_0.b = v15_7;
                                                                                v7_0.c = 0;
                                                                                v7_0.d = 0;
                                                                                v7_0.f = v3_39;
                                                                                v7_0.k = 30;
                                                                                if (com.yunke.helper.script.GetAppInstanceScriptSuspend.a.m(2000, v7_0) != v2_3) {
                                                                                    v11_2 = v14_0;
                                                                                    v4_39 = v15_7;
                                                                                    v15_7 = v4_39;
                                                                                    v14_0 = v11_2;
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
                                                return v2_3;
                                            }
                                        } else {
                                            v7_0.a = v4_37;
                                            v7_0.b = v14_5;
                                            v7_0.c = v13_5;
                                            v7_0.f = v10_6;
                                            v7_0.k = 7;
                                            int v27_1 = v4_37;
                                            v3_32 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "消息", 0, v7_0, 2, 0);
                                            if (v3_32 != v2_3) {
                                                v4_34 = v27_1;
                                                String v3_69 = ((com.yunke.rpa.uni.UiObject) v3_32);
                                                if (v3_69 == null) {
                                                    v3_70 = v14_5;
                                                    v8_31 = 0;
                                                    v14_4 = v13_5;
                                                    v13_4 = v10_6;
                                                    v10_10 = v4_34;
                                                    if (v8_31 != null) {
                                                        v7_0.a = v10_10;
                                                        v7_0.b = v3_70;
                                                        v7_0.c = v14_4;
                                                        v7_0.f = v13_4;
                                                        v7_0.k = 9;
                                                        android.graphics.Rect v20_5 = v3_70;
                                                        v3_29 = com.yunke.helper.script.util.WeworkScriptUtil.y(com.yunke.helper.script.util.WeworkScriptUtil.a, "消息", 0, v7_0, 2, 0);
                                                        if (v3_29 != v2_3) {
                                                            v4_29 = v10_10;
                                                            v10_5 = v20_5;
                                                            String v3_74 = ((com.yunke.rpa.uni.UiObject) v3_29);
                                                            if (v3_74 == null) {
                                                                v5_26 = v10_5;
                                                                v3_27 = v13_4;
                                                                v4_24 = v14_4;
                                                                v6_35 = v4_29;
                                                                v8_35 = 0;
                                                                if (v8_35 != null) {
                                                                    v7_0.a = v6_35;
                                                                    v7_0.b = v5_26;
                                                                    v7_0.c = v4_24;
                                                                    v7_0.f = v3_27;
                                                                    v7_0.k = 11;
                                                                    if (kotlinx.coroutines.DelayKt.delay(v0_12, v7_0) != v2_3) {
                                                                        StringBuilder v8_41 = new kotlin.jvm.internal.Ref$BooleanRef();
                                                                        v7_0.a = v6_35;
                                                                        v7_0.b = v5_26;
                                                                        v7_0.c = v4_24;
                                                                        v7_0.d = v8_41;
                                                                        v7_0.f = v3_27;
                                                                        v7_0.k = 12;
                                                                        v9_13 = com.yunke.helper.script.util.WeworkScriptUtil.a.H("消息", v7_0);
                                                                        if (v9_13 != v2_3) {
                                                                            v10_4 = v3_27;
                                                                            v14_3 = v4_24;
                                                                            v3_26 = v5_26;
                                                                            v4_22 = v6_35;
                                                                            v13_3 = v8_41;
                                                                            int v9_28 = ((com.yunke.rpa.uni.UiObject) v9_13);
                                                                            if (v9_28 == 0) {
                                                                                v0_11 = v24_0;
                                                                                v1_22 = 1;
                                                                                v6_29 = v4_22;
                                                                                v5_16 = v3_26;
                                                                                v3_17 = v10_4;
                                                                                v4_12 = v14_3;
                                                                                if (v13_3.element) {
                                                                                    v7_0.a = v5_16;
                                                                                    v7_0.b = v4_12;
                                                                                    v7_0.c = 0;
                                                                                    v7_0.d = 0;
                                                                                    v7_0.f = v3_17;
                                                                                    v7_0.k = 17;
                                                                                    if (v6_29.m(3000, v7_0) != v2_3) {
                                                                                        int v6_88 = com.yunke.rpa.api.By.a.R0("高级功能").w0(v1_22);
                                                                                        v7_0.a = v5_16;
                                                                                        v7_0.b = v4_12;
                                                                                        v7_0.f = v3_17;
                                                                                        v7_0.k = 18;
                                                                                        v6_25 = v6_88.l0(5000, v7_0);
                                                                                        if (v6_25 != v2_3) {
                                                                                            if (((com.yunke.rpa.uni.UiObject) v6_25) != null) {
                                                                                                v7_0.a = v5_16;
                                                                                                v7_0.b = v4_12;
                                                                                                v7_0.f = v3_17;
                                                                                                v7_0.k = 21;
                                                                                                v6_6 = com.yunke.helper.script.util.WeworkScriptUtil.a.D(v7_0);
                                                                                                if (v6_6 != v2_3) {
                                                                                                    int v6_7 = ((kotlin.Pair) v6_6);
                                                                                                    if (v6_7 == 0) {
                                                                                                        return "失败";
                                                                                                    } else {
                                                                                                        int v6_10;
                                                                                                        StringBuilder v8_4 = ((com.yunke.rpa.uni.UiObject) v6_7.component1());
                                                                                                        int v6_9 = ((com.yunke.rpa.uni.UiObject) v6_7.component2());
                                                                                                        v4_12.setName(v8_4.Q0());
                                                                                                        if (v6_9 == 0) {
                                                                                                            v6_10 = "";
                                                                                                        } else {
                                                                                                            v6_10 = v6_9.Q0();
                                                                                                            if (v6_10 == 0) {
                                                                                                            }
                                                                                                        }
                                                                                                        StringBuilder v8_5 = v8_4.Q0();
                                                                                                        int v9_2 = new StringBuilder();
                                                                                                        v9_2.append(v6_10);
                                                                                                        v9_2.append(v8_5);
                                                                                                        v4_12.setAccount(v9_2.toString());
                                                                                                        v4_12.setUpdateTime(new java.util.Date());
                                                                                                        v4_12.setIndex(v3_17);
                                                                                                        if (!android.text.TextUtils.isEmpty(v4_12.getName())) {
                                                                                                            long v5_1 = com.yunke.helper.UiApp.mContext;
                                                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "mContext");
                                                                                                            long v5_2 = com.yunke.repository.db.AppDB.Companion.get(v5_1).getAppInstanceDao().safeInsertAppInstanceModel(v4_12);
                                                                                                            String v3_4 = com.yunke.util.GsonUtils.a.d(v4_12);
                                                                                                            StringBuilder v8_7 = new StringBuilder();
                                                                                                            v8_7.append("----insertStatus:");
                                                                                                            v8_7.append(v5_2);
                                                                                                            v8_7.append("---");
                                                                                                            v8_7.append(v3_4);
                                                                                                            com.yunke.util.j.c(v0_11, v8_7.toString());
                                                                                                            Object v0_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                                            String v3_6 = v4_12.getAccount();
                                                                                                            String v4_1 = new StringBuilder();
                                                                                                            v4_1.append("账号：");
                                                                                                            v4_1.append(v3_6);
                                                                                                            v0_2.f(v4_1.toString());
                                                                                                            Object v0_4 = com.yunke.rpa.api.By.a;
                                                                                                            v0_4.g(0, v1_22);
                                                                                                            v0_4.V(0, v1_22);
                                                                                                            v7_0.a = 0;
                                                                                                            v7_0.b = 0;
                                                                                                            v7_0.k = 23;
                                                                                                            if (com.yunke.helper.script.GetAppInstanceScriptSuspend.a.m(2000, v7_0) != v2_3) {
                                                                                                                return "失败";
                                                                                                            } else {
                                                                                                                return v2_3;
                                                                                                            }
                                                                                                        } else {
                                                                                                            String v4_2 = com.yunke.util.GsonUtils.a.d(v4_12);
                                                                                                            int v6_18 = new StringBuilder();
                                                                                                            v6_18.append("----2332232:---");
                                                                                                            v6_18.append(v4_2);
                                                                                                            com.yunke.util.j.c(v0_11, v6_18.toString());
                                                                                                            Object v0_7 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a;
                                                                                                            v0_7.n(v5_16, 2, v3_17);
                                                                                                            com.yunke.rpa.api.By.a.V(0, v1_22);
                                                                                                            v7_0.a = 0;
                                                                                                            v7_0.b = 0;
                                                                                                            v7_0.k = 22;
                                                                                                            if (v0_7.m(1000, v7_0) != v2_3) {
                                                                                                                return "失败";
                                                                                                            } else {
                                                                                                                return v2_3;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    return v2_3;
                                                                                                }
                                                                                            } else {
                                                                                                int v6_0 = com.yunke.rpa.api.By.a.R0("设置").w0(v1_22);
                                                                                                v7_0.a = v5_16;
                                                                                                v7_0.b = v4_12;
                                                                                                v7_0.f = v3_17;
                                                                                                v7_0.k = 19;
                                                                                                v6_1 = v6_0.l0(5000, v7_0);
                                                                                                if (v6_1 != v2_3) {
                                                                                                    if (((com.yunke.rpa.uni.UiObject) v6_1) != null) {
                                                                                                    } else {
                                                                                                        Object v0_9 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a;
                                                                                                        v0_9.n(v5_16, 2, v3_17);
                                                                                                        com.yunke.rpa.api.By.a.V(0, v1_22);
                                                                                                        v7_0.a = 0;
                                                                                                        v7_0.b = 0;
                                                                                                        v7_0.k = 20;
                                                                                                        if (v0_9.m(1000, v7_0) != v2_3) {
                                                                                                            return "失败";
                                                                                                        } else {
                                                                                                            return v2_3;
                                                                                                        }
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
                                                                                    StringBuilder v8_49 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v1_22);
                                                                                    v7_0.a = v6_29;
                                                                                    v7_0.b = v5_16;
                                                                                    v7_0.c = v4_12;
                                                                                    v7_0.d = 0;
                                                                                    v7_0.f = v3_17;
                                                                                    v7_0.k = 14;
                                                                                    v8_10 = v8_49.l0(2000, v7_0);
                                                                                    if (v8_10 != v2_3) {
                                                                                        v8_9 = ((com.yunke.rpa.uni.UiObject) v8_10);
                                                                                        if (v8_9 == null) {
                                                                                            v8_50 = 0;
                                                                                            if (v8_50 != null) {
                                                                                            } else {
                                                                                                String v4_5 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a;
                                                                                                v4_5.n(v5_16, v1_22, v3_17);
                                                                                                com.yunke.rpa.api.By.a.V(0, v1_22);
                                                                                                v7_0.a = 0;
                                                                                                v7_0.b = 0;
                                                                                                v7_0.c = 0;
                                                                                                v7_0.d = 0;
                                                                                                v7_0.k = 16;
                                                                                                if (v4_5.m(1000, v7_0) != v2_3) {
                                                                                                    com.yunke.util.j.c(v0_11, "----列表获取失败----11111");
                                                                                                    return "失败";
                                                                                                } else {
                                                                                                    return v2_3;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            v10_2 = v4_12;
                                                                                            v9_7 = v5_16;
                                                                                            v13_2 = v6_29;
                                                                                            v5_13 = 0;
                                                                                            v6_20 = 2;
                                                                                            if (v5_13 >= v6_20) {
                                                                                                v8_50 = kotlin.Unit.INSTANCE;
                                                                                                v5_16 = v9_7;
                                                                                                v4_12 = v10_2;
                                                                                                v6_29 = v13_2;
                                                                                            } else {
                                                                                                com.yunke.helper.accessibility.n.u1(v8_9);
                                                                                                v7_0.a = v13_2;
                                                                                                v7_0.b = v9_7;
                                                                                                v7_0.c = v10_2;
                                                                                                v7_0.d = v8_9;
                                                                                                v7_0.f = v3_17;
                                                                                                v7_0.g = v6_20;
                                                                                                v7_0.h = v5_13;
                                                                                                v7_0.k = 15;
                                                                                                if (com.yunke.helper.script.GetAppInstanceScriptSuspend.a.m(1600, v7_0) != v2_3) {
                                                                                                    v5_12 = v3_17;
                                                                                                    v3_15 = v5_13;
                                                                                                    com.yunke.util.j.a(v0_11, "横向滚动");
                                                                                                    v5_13 = (v3_15 + v1_22);
                                                                                                    v3_17 = v5_12;
                                                                                                } else {
                                                                                                    return v2_3;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        return v2_3;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                long v5_89 = com.yunke.helper.script.GetAppInstanceScriptSuspend.a.a(v9_28);
                                                                                if (v5_89 == 0) {
                                                                                    android.graphics.Rect v20 = v4_22;
                                                                                    v0_11 = v24_0;
                                                                                    v1_22 = 1;
                                                                                    v5_16 = v3_26;
                                                                                    v6_29 = v4_22;
                                                                                } else {
                                                                                    int v6_80 = v5_89.getViewIdResourceName();
                                                                                    StringBuilder v8_43 = new StringBuilder();
                                                                                    v8_43.append("----顶部消息查找更多成功---");
                                                                                    v8_43.append(v6_80);
                                                                                    v8_43.append("---");
                                                                                    com.yunke.util.j.c(v24_0, v8_43.toString());
                                                                                    v7_0.a = v4_22;
                                                                                    v7_0.b = v3_26;
                                                                                    v7_0.c = v14_3;
                                                                                    v7_0.d = v13_3;
                                                                                    v7_0.f = v10_4;
                                                                                    v7_0.k = 13;
                                                                                    v0_11 = v24_0;
                                                                                    if (com.yunke.rpa.uni.UiObject.C(v5_89, 0, 1, 0, v7_0, 4, 0) != v2_3) {
                                                                                        v3_24 = v10_4;
                                                                                        v4_19 = v13_3;
                                                                                        v5_22 = v14_3;
                                                                                        v9_9 = v4_22;
                                                                                        v6_31 = v3_26;
                                                                                        v1_22 = 1;
                                                                                        v4_19.element = 1;
                                                                                        v10_4 = v3_24;
                                                                                        v13_3 = v4_19;
                                                                                        v14_3 = v5_22;
                                                                                        v3_26 = v6_31;
                                                                                        v4_22 = v9_9;
                                                                                    } else {
                                                                                        return v2_3;
                                                                                    }
                                                                                }
                                                                            }
                                                                        } else {
                                                                            return v2_3;
                                                                        }
                                                                    } else {
                                                                        return v2_3;
                                                                    }
                                                                } else {
                                                                    return "失败";
                                                                }
                                                            } else {
                                                                v7_0.a = v4_29;
                                                                v7_0.b = v10_5;
                                                                v7_0.c = v14_4;
                                                                v7_0.f = v13_4;
                                                                v7_0.k = 10;
                                                                if (com.yunke.rpa.uni.UiObject.C(v3_74, 0, 1, 0, v7_0, 4, 0) != v2_3) {
                                                                    v5_26 = v10_5;
                                                                    v3_27 = v13_4;
                                                                    v4_24 = v14_4;
                                                                    v6_35 = v4_29;
                                                                    v8_35 = kotlin.Unit.INSTANCE;
                                                                } else {
                                                                    return v2_3;
                                                                }
                                                            }
                                                        } else {
                                                            return v2_3;
                                                        }
                                                    } else {
                                                        return "失败";
                                                    }
                                                } else {
                                                    v7_0.a = v4_34;
                                                    v7_0.b = v14_5;
                                                    v7_0.c = v13_5;
                                                    v7_0.f = v10_6;
                                                    v7_0.k = 8;
                                                    if (com.yunke.rpa.uni.UiObject.C(v3_69, 0, 1, 0, v7_0, 4, 0) != v2_3) {
                                                        v3_30 = v10_6;
                                                        v4_31 = v13_5;
                                                        v5_32 = v14_5;
                                                        v6_40 = v4_34;
                                                        v8_31 = kotlin.Unit.INSTANCE;
                                                        v13_4 = v3_30;
                                                        v14_4 = v4_31;
                                                        v3_70 = v5_32;
                                                        v10_10 = v6_40;
                                                    } else {
                                                        return v2_3;
                                                    }
                                                }
                                            } else {
                                                return v2_3;
                                            }
                                        }
                                    } else {
                                        return v2_3;
                                    }
                                } else {
                                    com.yunke.util.j.c(v1_24, v9_14);
                                    v14_6.n(v13_6, 1, v10_6);
                                    com.yunke.rpa.api.By.a.V(0, 1);
                                    v7_0.a = 0;
                                    v7_0.b = 0;
                                    v7_0.k = 5;
                                    if (v14_6.m(1000, v7_0) != v2_3) {
                                        return "没有成功返回首页";
                                    } else {
                                        return v2_3;
                                    }
                                }
                            } else {
                                return v2_3;
                            }
                        } else {
                            com.yunke.util.j.c("AutoTaskQueueService", "----没有成功返回首页----");
                            v14_6.n(v13_6, 1, v10_6);
                            com.yunke.rpa.api.By.a.V(0, 1);
                            v7_0.a = 0;
                            v7_0.b = 0;
                            v7_0.k = 3;
                            if (v14_6.m(1000, v7_0) != v2_3) {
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
                String v3_38 = v7_0.f;
                long v5_42 = ((String) v7_0.b);
                v6_48 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v5_43 = v3_38;
                v3_40 = v5_42;
                break;
            case 2:
                String v3_37 = v7_0.f;
                long v5_40 = ((String) v7_0.b);
                v6_48 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v10_6 = v3_37;
                v13_6 = v5_40;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_23);
                break;
            case 4:
                String v3_35 = v7_0.f;
                long v5_38 = ((String) v7_0.b);
                int v6_46 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v10_6 = v3_35;
                v9_14 = "----没有成功返回首页----";
                v13_6 = v5_38;
                v14_6 = v6_46;
                v26 = "TextView";
                v3_36 = v1_23;
                v1_24 = "AutoTaskQueueService";
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_23);
                return "没有成功返回首页";
            case 6:
                String v3_33 = v7_0.f;
                String v4_36 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                long v5_36 = ((String) v7_0.b);
                int v6_44 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v10_6 = v3_33;
                v13_5 = v4_36;
                v14_5 = v5_36;
                v4_37 = v6_44;
                v24_0 = "AutoTaskQueueService";
                v26 = "TextView";
                v3_34 = v1_23;
                v0_12 = 1000;
                break;
            case 7:
                String v3_31 = v7_0.f;
                String v4_33 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                long v5_34 = ((String) v7_0.b);
                int v6_42 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v10_6 = v3_31;
                v13_5 = v4_33;
                v14_5 = v5_34;
                v4_34 = v6_42;
                v24_0 = "AutoTaskQueueService";
                v3_32 = v1_23;
                v0_12 = 1000;
                break;
            case 8:
                v3_30 = v7_0.f;
                v4_31 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                v5_32 = ((String) v7_0.b);
                v6_40 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v24_0 = "AutoTaskQueueService";
                v0_12 = 1000;
                break;
            case 9:
                String v3_28 = v7_0.f;
                String v4_28 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                long v5_30 = ((String) v7_0.b);
                int v6_38 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v13_4 = v3_28;
                v14_4 = v4_28;
                v10_5 = v5_30;
                v4_29 = v6_38;
                v24_0 = "AutoTaskQueueService";
                v3_29 = v1_23;
                v0_12 = 1000;
                break;
            case 10:
                v3_27 = v7_0.f;
                v4_24 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                v5_26 = ((String) v7_0.b);
                v6_35 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v24_0 = "AutoTaskQueueService";
                v0_12 = 1000;
                break;
            case 11:
                v3_27 = v7_0.f;
                v4_24 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                v5_26 = ((String) v7_0.b);
                v6_35 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v24_0 = "AutoTaskQueueService";
                break;
            case 12:
                String v3_25 = v7_0.f;
                String v4_21 = ((kotlin.jvm.internal.Ref$BooleanRef) v7_0.d);
                long v5_24 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                int v6_33 = ((String) v7_0.b);
                int v9_11 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v10_4 = v3_25;
                v13_3 = v4_21;
                v14_3 = v5_24;
                v3_26 = v6_33;
                v24_0 = "AutoTaskQueueService";
                v4_22 = v9_11;
                v9_13 = v1_23;
                break;
            case 13:
                v3_24 = v7_0.f;
                v4_19 = ((kotlin.jvm.internal.Ref$BooleanRef) v7_0.d);
                v5_22 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                v6_31 = ((String) v7_0.b);
                v9_9 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v0_11 = "AutoTaskQueueService";
                break;
            case 14:
                v3_17 = v7_0.f;
                v4_12 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                v5_16 = ((String) v7_0.b);
                v6_29 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v0_11 = "AutoTaskQueueService";
                v8_10 = v1_23;
                v1_22 = 1;
                break;
            case 15:
                v3_15 = v7_0.h;
                String v4_16 = v7_0.g;
                v5_12 = v7_0.f;
                int v6_27 = ((com.yunke.rpa.uni.UiObject) v7_0.d);
                v10_2 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                v9_7 = ((String) v7_0.b);
                v13_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v0_11 = "AutoTaskQueueService";
                v1_22 = 1;
                v8_9 = v6_27;
                v6_20 = v4_16;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_23);
                v0_11 = "AutoTaskQueueService";
                com.yunke.util.j.c(v0_11, "----列表获取失败----11111");
                return "失败";
            case 17:
                v3_17 = v7_0.f;
                v4_12 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.b);
                v5_16 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v0_11 = "AutoTaskQueueService";
                v1_22 = 1;
                break;
            case 18:
                v3_17 = v7_0.f;
                v4_12 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.b);
                v5_16 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v6_25 = v1_23;
                v0_11 = "AutoTaskQueueService";
                v1_22 = 1;
                break;
            case 19:
                v3_17 = v7_0.f;
                v4_12 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.b);
                v5_16 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v6_1 = v1_23;
                v0_11 = "AutoTaskQueueService";
                v1_22 = 1;
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v1_23);
                return "失败";
            case 21:
                v3_17 = v7_0.f;
                v4_12 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.b);
                v5_16 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v6_6 = v1_23;
                v0_11 = "AutoTaskQueueService";
                v1_22 = 1;
                break;
            case 22:
                kotlin.ResultKt.throwOnFailure(v1_23);
                return "失败";
            case 23:
                kotlin.ResultKt.throwOnFailure(v1_23);
                return "失败";
            case 24:
                v3_11 = v7_0.f;
                v4_6 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                v5_10 = ((String) v7_0.b);
                v6_21 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v15_0 = "账号：";
                v0_3 = "AutoTaskQueueService";
                v26 = "TextView";
                v1_3 = 1;
                break;
            case 25:
                v3_11 = v7_0.f;
                v4_6 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                v5_10 = ((String) v7_0.b);
                v6_21 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v15_0 = "账号：";
                v0_3 = "AutoTaskQueueService";
                v26 = "TextView";
                v1_3 = 1;
                break;
            case 26:
                String v3_77 = v7_0.f;
                String v4_80 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                long v5_0 = ((String) v7_0.b);
                int v6_5 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v15_0 = "账号：";
                v9_3 = v3_77;
                v10_0 = v4_80;
                v13_0 = v5_0;
                v14_0 = v6_5;
                v0_3 = "AutoTaskQueueService";
                v28 = "TextView";
                v3_8 = v1_23;
                v1_3 = 1;
                break;
            case 27:
                String v3_71 = v7_0.f;
                String v4_73 = ((android.graphics.Rect) v7_0.d);
                long v5_85 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                int v6_77 = ((String) v7_0.b);
                android.graphics.Rect v10_12 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v9_3 = v3_71;
                v15_6 = v4_73;
                v13_0 = v6_77;
                v0_3 = "AutoTaskQueueService";
                v14_0 = v10_12;
                v28 = "TextView";
                v19_1 = 2;
                v3_55 = v1_23;
                v10_0 = v5_85;
                break;
            case 28:
                String v3_61 = v7_0.f;
                v4_57 = ((android.graphics.Rect) v7_0.e);
                v5_61 = ((android.graphics.Rect) v7_0.d);
                v10_0 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                v15_7 = ((String) v7_0.b);
                int v6_70 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v9_3 = v3_61;
                v14_0 = v6_70;
                v0_3 = "AutoTaskQueueService";
                v19_1 = 2;
                v3_59 = v1_23;
                v1_35 = "TextView";
                break;
            case 29:
                v3_39 = v7_0.f;
                v4_44 = ((String) v7_0.d);
                String v15_4 = ((com.yunke.repository.db.table.AppInstanceModel) v7_0.c);
                android.graphics.Rect v10_8 = ((String) v7_0.b);
                long v5_55 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v15_7 = v10_8;
                v10_0 = v15_4;
                v14_0 = v5_55;
                v0_3 = "AutoTaskQueueService";
                v19_1 = 2;
                break;
            case 30:
                v3_39 = v7_0.f;
                v4_39 = ((String) v7_0.b);
                v11_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_23);
                v0_3 = "AutoTaskQueueService";
                v19_1 = 2;
                break;
            case 31:
                kotlin.ResultKt.throwOnFailure(v1_23);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "没有成功返回首页";
    }

    public final Object h(String p19, int p20, kotlin.coroutines.Continuation p21)
    {
        String v2_1;
        if (!(p21 instanceof com.yunke.helper.script.GetAppInstanceScriptSuspend$f)) {
            v2_1 = new com.yunke.helper.script.GetAppInstanceScriptSuspend$f(this, p21);
        } else {
            v2_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$f) p21);
            com.yunke.helper.script.GetAppInstanceScriptSuspend v3_36 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$f) p21).g;
            if ((v3_36 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.GetAppInstanceScriptSuspend$f) p21).g = (v3_36 - -2147483648);
            }
        }
        com.yunke.helper.script.GetAppInstanceScriptSuspend$f v6 = v2_1;
        int v4_3;
        com.yunke.helper.script.GetAppInstanceScriptSuspend v14_1;
        String v1_17;
        int v8_1;
        com.yunke.helper.script.GetAppInstanceScriptSuspend v12_1;
        com.yunke.repository.db.table.AppInstanceModel v9_9;
        String v1_2;
        int v4_6;
        String v1_1;
        int v4_14;
        com.yunke.helper.script.GetAppInstanceScriptSuspend v5_1;
        String v1_38;
        com.yunke.helper.script.GetAppInstanceScriptSuspend v3_0;
        com.yunke.repository.db.table.AppInstanceModel v9_0;
        com.yunke.repository.db.table.AppInstanceModel v9_23;
        com.yunke.helper.script.GetAppInstanceScriptSuspend v3_5;
        com.yunke.helper.script.GetAppInstanceScriptSuspend v3_28;
        String v1_3 = v6.e;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.GetAppInstanceScriptSuspend v14_0 = 1;
        switch (v6.g) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v6.a = this;
                v1_2 = p19;
                v6.b = p19;
                v3_0 = p20;
                v6.d = p20;
                v6.g = 1;
                if (this.m(2000, v6) != v2_2) {
                    v12_1 = this;
                    v6.a = v12_1;
                    v6.b = v1_2;
                    v6.d = v3_0;
                    v6.g = 2;
                    if (com.yunke.helper.script.util.XhsScriptUtil.a.b(v6) != v2_2) {
                        v8_1 = v1_2;
                        v6.a = v12_1;
                        v6.b = v8_1;
                        v6.d = v3_0;
                        v6.g = 3;
                        if (v12_1.m(2000, v6) != v2_2) {
                            String v1_6 = new StringBuilder();
                            v1_6.append("----进入小红书账号获取----");
                            v1_6.append(v3_0);
                            com.yunke.util.j.c("AutoTaskQueueService", v1_6.toString());
                            v6.a = v12_1;
                            v6.b = v8_1;
                            v6.d = v3_0;
                            v6.g = 4;
                            v1_3 = v12_1.l(v6);
                            if (v1_3 != v2_2) {
                                if (((Boolean) v1_3).booleanValue()) {
                                    v1_1 = "----当前没有登录----";
                                    v6.a = v12_1;
                                    v6.b = v8_1;
                                    v6.d = v3_0;
                                    v6.g = 6;
                                    if (com.yunke.helper.script.util.XhsScriptUtil.a.h(v6) != v2_2) {
                                        v6.a = v12_1;
                                        v6.b = v8_1;
                                        v6.d = v3_0;
                                        v6.g = 7;
                                        v9_0 = com.yunke.helper.script.util.XhsScriptUtil.a.n(v6);
                                        if (v9_0 != v2_2) {
                                            if (((Boolean) v9_0).booleanValue()) {
                                                v6.a = v12_1;
                                                v6.b = v8_1;
                                                v6.d = v3_0;
                                                v6.g = 9;
                                                if (v12_1.m(1000, v6) != v2_2) {
                                                    v6.a = v12_1;
                                                    v6.b = v8_1;
                                                    v6.d = v3_0;
                                                    v6.g = 10;
                                                    v9_9 = v12_1.l(v6);
                                                    if (v9_9 != v2_2) {
                                                        if (((Boolean) v9_9).booleanValue()) {
                                                            v6.a = v12_1;
                                                            v6.b = v8_1;
                                                            v6.d = v3_0;
                                                            v6.g = 12;
                                                            if (com.yunke.helper.script.XHSGetMineWorksDetailsScript.a.w(v6) != v2_2) {
                                                                String v1_15 = com.yunke.rpa.api.By.a.q("TextView").r0("小红书号");
                                                                v6.a = v12_1;
                                                                v6.b = v8_1;
                                                                v6.d = v3_0;
                                                                v6.g = 13;
                                                                v1_3 = v1_15.l0(1000, v6);
                                                                if (v1_3 != v2_2) {
                                                                    String v1_16 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                    if ((v1_16 == null) || (android.text.TextUtils.isEmpty(v1_16.getText()))) {
                                                                        v1_17 = 0;
                                                                        com.yunke.util.j.c("AutoTaskQueueService", "----微信号：null");
                                                                        v6.a = v12_1;
                                                                        v6.b = v12_1;
                                                                        v6.c = v8_1;
                                                                        v6.d = v3_0;
                                                                        v6.g = 18;
                                                                        v4_3 = v12_1.l(v6);
                                                                        if (v4_3 != v2_2) {
                                                                            v5_1 = v12_1;
                                                                            if (((Boolean) v4_3).booleanValue()) {
                                                                                v14_0 = 2;
                                                                            }
                                                                            v5_1.n(v8_1, v14_0, v3_0);
                                                                            v6.a = v12_1;
                                                                            v4_6 = 0;
                                                                            v6.b = 0;
                                                                            v6.c = 0;
                                                                            v6.g = 19;
                                                                            if (v12_1.m(500, v6) != v2_2) {
                                                                                v3_5 = v12_1;
                                                                                com.yunke.rpa.api.By.W(com.yunke.rpa.api.By.a, v1_17, v1_17, 2, v4_6);
                                                                                v6.a = v4_6;
                                                                                v6.g = 20;
                                                                                if (v3_5.m(2000, v6) != v2_2) {
                                                                                    return "失败";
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
                                                                        com.yunke.repository.db.table.AppInstanceModel v9_16 = v1_16.Q0();
                                                                        String v10_7 = new StringBuilder();
                                                                        v10_7.append("----：");
                                                                        v10_7.append(v9_16);
                                                                        com.yunke.util.j.c("AutoTaskQueueService", v10_7.toString());
                                                                        String v1_23 = String.valueOf(v1_16.getText()).substring(5);
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_23, "this as java.lang.String).substring(startIndex)");
                                                                        com.yunke.repository.db.table.AppInstanceModel v9_20 = new StringBuilder();
                                                                        v9_20.append("substring---");
                                                                        v9_20.append(v1_23);
                                                                        com.yunke.util.j.c("AutoTaskQueueService", v9_20.toString());
                                                                        v9_23 = new com.yunke.repository.db.table.AppInstanceModel();
                                                                        v9_23.setCategoryName(v8_1);
                                                                        v9_23.setAccount(v1_23);
                                                                        v9_23.setUpdateTime(new java.util.Date());
                                                                        v9_23.setIndex(v3_0);
                                                                        String v1_28 = com.yunke.rpa.api.By.a.q("android.view.View").z("头像,");
                                                                        v6.a = v12_1;
                                                                        v6.b = v9_23;
                                                                        v6.g = 14;
                                                                        v1_3 = v1_28.l0(1000, v6);
                                                                        if (v1_3 != v2_2) {
                                                                            v14_1 = v12_1;
                                                                            String v1_29 = ((com.yunke.rpa.uni.UiObject) v1_3);
                                                                            if (v1_29 != null) {
                                                                                com.yunke.helper.script.GetAppInstanceScriptSuspend v3_8 = v1_29.F();
                                                                                int v8_13 = new StringBuilder();
                                                                                v8_13.append("-----头像---");
                                                                                v8_13.append(v3_8);
                                                                                com.yunke.util.j.c("AutoTaskQueueService", v8_13.toString());
                                                                                if (!android.text.TextUtils.isEmpty(v1_29.F())) {
                                                                                    String v1_32 = String.valueOf(v1_29.F()).substring(3);
                                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_32, "this as java.lang.String).substring(startIndex)");
                                                                                    v9_23.setName(v1_32);
                                                                                }
                                                                            }
                                                                            String v1_33 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                                                                            com.yunke.helper.script.GetAppInstanceScriptSuspend v3_13 = v1_33.a();
                                                                            long v7_2 = v9_23.getAccount();
                                                                            int v8_15 = new StringBuilder();
                                                                            v8_15.append("小红书号：");
                                                                            v8_15.append(v7_2);
                                                                            v3_13.f(v8_15.toString());
                                                                            String v1_34 = v1_33.a();
                                                                            com.yunke.helper.script.GetAppInstanceScriptSuspend v3_14 = v9_23.getName();
                                                                            long v7_5 = new StringBuilder();
                                                                            v7_5.append("昵称：");
                                                                            v7_5.append(v3_14);
                                                                            v1_34.f(v7_5.toString());
                                                                            com.yunke.helper.script.GetAppInstanceScriptSuspend v3_16 = com.yunke.rpa.api.By.a.q("android.view.View").z("头像,");
                                                                            v6.a = v14_1;
                                                                            v6.b = v9_23;
                                                                            v6.g = 15;
                                                                            v1_38 = 0;
                                                                            if (com.yunke.rpa.uni.BySelector.m0(v3_16, 0, v6, 1, 0) != v2_2) {
                                                                                com.yunke.helper.script.GetAppInstanceScriptSuspend v3_19 = com.yunke.util.GsonUtils.a.d(v9_23);
                                                                                int v4_12 = new StringBuilder();
                                                                                v4_12.append("----model:");
                                                                                v4_12.append(v3_19);
                                                                                com.yunke.util.j.c("AutoTaskQueueService", v4_12.toString());
                                                                                int v4_13 = com.yunke.helper.UiApp.mContext;
                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_13, "mContext");
                                                                                com.yunke.helper.script.GetAppInstanceScriptSuspend v3_24 = com.yunke.repository.db.AppDB.Companion.get(v4_13).getAppInstanceDao().safeInsertAppInstanceModel(v9_23);
                                                                                com.yunke.helper.script.GetAppInstanceScriptSuspend v5_7 = new StringBuilder();
                                                                                v5_7.append("----insertStatus:");
                                                                                v5_7.append(v3_24);
                                                                                com.yunke.util.j.c("AutoTaskQueueService", v5_7.toString());
                                                                                v6.a = v14_1;
                                                                                v4_14 = 0;
                                                                                v6.b = 0;
                                                                                v6.g = 16;
                                                                                if (v14_1.m(500, v6) != v2_2) {
                                                                                    v3_28 = v14_1;
                                                                                    com.yunke.rpa.api.By.W(com.yunke.rpa.api.By.a, v1_38, v1_38, 2, v4_14);
                                                                                    v6.a = v4_14;
                                                                                    v6.g = 17;
                                                                                    if (v3_28.m(2000, v6) != v2_2) {
                                                                                        return "";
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
                                                            com.yunke.util.j.c("AutoTaskQueueService", v1_1);
                                                            v12_1.n(v8_1, 1, v3_0);
                                                            com.yunke.rpa.api.By.W(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                            v6.a = 0;
                                                            v6.b = 0;
                                                            v6.g = 11;
                                                            if (v12_1.m(1000, v6) != v2_2) {
                                                                return "当前没有登录";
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
                                                com.yunke.util.j.c("AutoTaskQueueService", "----获取失败----");
                                                v12_1.n(v8_1, 2, v3_0);
                                                com.yunke.rpa.api.By.W(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                                v6.a = 0;
                                                v6.b = 0;
                                                v6.g = 8;
                                                if (v12_1.m(1000, v6) != v2_2) {
                                                    return "返回首页失败";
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
                                    com.yunke.util.j.c("AutoTaskQueueService", "----当前没有登录----");
                                    v12_1.n(v8_1, 1, v3_0);
                                    com.yunke.rpa.api.By.W(com.yunke.rpa.api.By.a, 0, 0, 2, 0);
                                    v6.a = 0;
                                    v6.b = 0;
                                    v6.g = 5;
                                    if (v12_1.m(1000, v6) != v2_2) {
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
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_0 = v6.d;
                int v8_7 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_2 = v8_7;
                break;
            case 2:
                v3_0 = v6.d;
                v8_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v3_0 = v6.d;
                v8_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 4:
                v3_0 = v6.d;
                v8_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 6:
                v3_0 = v6.d;
                v8_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = "----当前没有登录----";
                break;
            case 7:
                v3_0 = v6.d;
                v8_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9_0 = v1_3;
                v1_1 = "----当前没有登录----";
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return "返回首页失败";
            case 9:
                v3_0 = v6.d;
                v8_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_1 = "----当前没有登录----";
                break;
            case 10:
                v3_0 = v6.d;
                v8_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9_9 = v1_3;
                v1_1 = "----当前没有登录----";
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return "当前没有登录";
            case 12:
                v3_0 = v6.d;
                v8_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 13:
                v3_0 = v6.d;
                v8_1 = ((String) v6.b);
                v12_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 14:
                com.yunke.helper.script.GetAppInstanceScriptSuspend v3_38 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                v14_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9_23 = v3_38;
                break;
            case 15:
                com.yunke.helper.script.GetAppInstanceScriptSuspend v3_35 = ((com.yunke.repository.db.table.AppInstanceModel) v6.b);
                int v4_20 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v9_23 = v3_35;
                v14_1 = v4_20;
                v1_38 = 0;
                break;
            case 16:
                v3_28 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_38 = 0;
                v4_14 = 0;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return "";
            case 18:
                v3_0 = v6.d;
                int v4_9 = ((String) v6.c);
                v5_1 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.b);
                long v7_8 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v8_1 = v4_9;
                v12_1 = v7_8;
                v4_3 = v1_3;
                v1_17 = 0;
                break;
            case 19:
                v3_5 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend) v6.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_17 = 0;
                v4_6 = 0;
                break;
            case 20:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return "失败";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "当前没有登录";
    }

    public final void i(android.graphics.Rect p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "rect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "model");
        com.yunke.helper.ui.windows.Windows v0_2 = com.yunke.helper.ui.windows.Windows.a;
        v0_2.p0("task_execute_log", 0);
        com.yunke.rpa.api.By v1_1 = com.yunke.rpa.api.By.a;
        v1_1.P0(1500);
        this.o(p6, p7);
        v1_1.P0(1500);
        v0_2.p0("task_execute_log", 1);
        v1_1.P0(500);
        return;
    }

    public final Object j(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.GetAppInstanceScriptSuspend$g)) {
            v0_2 = new com.yunke.helper.script.GetAppInstanceScriptSuspend$g(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$g) p10);
            Object v1_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$g) p10).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.GetAppInstanceScriptSuspend$g) p10).c = (v1_2 - -2147483648);
            }
        }
        Boolean v10_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v10_4 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("登录 TikTok");
            v0_2.c = 1;
            v10_1 = v10_4.l0(1000, v0_2);
            if (v10_1 != v1_1) {
                if (((com.yunke.rpa.uni.UiObject) v10_1) == null) {
                    Boolean v10_8 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("Log in to TikTok");
                    v0_2.c = 2;
                    v10_1 = v10_8.l0(1000, v0_2);
                    if (v10_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v10_1) == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object k(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.script.GetAppInstanceScriptSuspend$h)) {
            v0_2 = new com.yunke.helper.script.GetAppInstanceScriptSuspend$h(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$h) p9);
            Object v1_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$h) p9).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.GetAppInstanceScriptSuspend$h) p9).c = (v1_2 - -2147483648);
            }
        }
        Boolean v9_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            Boolean v9_4 = com.yunke.rpa.api.By.a.q("Button").n0("验证并登录");
            v0_2.c = 1;
            v9_1 = v9_4.l0(1000, v0_2);
            if (v9_1 != v1_1) {
                if (((com.yunke.rpa.uni.UiObject) v9_1) == null) {
                    Boolean v9_8 = com.yunke.rpa.api.By.a.q("TextView").r0("登录后");
                    v0_2.c = 2;
                    v9_1 = v9_8.l0(1000, v0_2);
                    if (v9_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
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
        if (((com.yunke.rpa.uni.UiObject) v9_1) == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object l(kotlin.coroutines.Continuation p10)
    {
        String v0_2;
        if (!(p10 instanceof com.yunke.helper.script.GetAppInstanceScriptSuspend$i)) {
            v0_2 = new com.yunke.helper.script.GetAppInstanceScriptSuspend$i(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$i) p10);
            Object v1_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$i) p10).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.GetAppInstanceScriptSuspend$i) p10).c = (v1_2 - -2147483648);
            }
        }
        Boolean v10_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.c;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            Boolean v10_4 = com.yunke.rpa.api.By.a.q("Button").n0("微信登录");
            v0_2.c = 1;
            v10_1 = v10_4.l0(500, v0_2);
            if (v10_1 != v1_1) {
                if (((com.yunke.rpa.uni.UiObject) v10_1) == null) {
                    Boolean v10_8 = com.yunke.rpa.api.By.a.q("Button").n0("其他登录方式");
                    v0_2.c = 2;
                    v10_1 = v10_8.l0(500, v0_2);
                    if (v10_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        }
        if (((com.yunke.rpa.uni.UiObject) v10_1) == null) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final Object m(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.GetAppInstanceScriptSuspend$j v0_2;
        if (!(p7 instanceof com.yunke.helper.script.GetAppInstanceScriptSuspend$j)) {
            v0_2 = new com.yunke.helper.script.GetAppInstanceScriptSuspend$j(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$j) p7);
            Object v1_2 = ((com.yunke.helper.script.GetAppInstanceScriptSuspend$j) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.GetAppInstanceScriptSuspend$j) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(p5, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (Exception) {
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void n(String p4, int p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "appName");
        if (p5 == 1) {
            String v0_9 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("获取");
            v2_3.append(p4);
            v2_3.append("信息失败，当前未登录");
            v0_9.f(v2_3.toString());
        } else {
            if (p5 == 2) {
                String v0_4 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("获取");
                v2_1.append(p4);
                v2_1.append("信息失败");
                v0_4.f(v2_1.toString());
            }
        }
        String v0_6 = new com.yunke.repository.db.table.AppInstanceModel();
        v0_6.setCategoryName(p4);
        v0_6.setAccount("");
        v0_6.setUpdateTime(new java.util.Date());
        v0_6.setErrorType(p5);
        v0_6.setIndex(p6);
        String v5_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "mContext");
        String v4_7 = com.yunke.repository.db.AppDB.Companion.get(v5_1).getAppInstanceDao().safeInsertAppInstanceModel(v0_6);
        StringBuilder v6_3 = new StringBuilder();
        v6_3.append("--modelStatus--");
        v6_3.append(v4_7);
        com.yunke.util.j.c("AutoTaskQueueService", v6_3.toString());
        return;
    }

    public final void o(android.graphics.Rect p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "rect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "model");
        com.yunke.rpa.capture.ScreenCaptureRequest v0_3 = com.yunke.rpa.capture.ScreenCaptureRequest.b.a();
        if (v0_3 != null) {
            android.app.Application v1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "mContext");
            v0_3.e(v1, p4, p5);
        }
        return;
    }
}
