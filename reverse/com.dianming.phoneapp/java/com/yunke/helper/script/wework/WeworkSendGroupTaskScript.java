package com.yunke.helper.script.wework;
public final class WeworkSendGroupTaskScript {
    public static final com.yunke.helper.script.wework.WeworkSendGroupTaskScript a = None;
    private static java.util.ArrayList b = None;
    private static String c = "";
    private static int d = 0;
    private static int e = 0;
    private static boolean f = False;
    private static final String g = "";
    private static final String h = "";
    private static final int i = 10000;
    public static final String j = "未识别到群组列表，任务结束";
    public static final int k;

    static WeworkSendGroupTaskScript()
    {
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript.a = new com.yunke.helper.script.wework.WeworkSendGroupTaskScript();
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript.b = new java.util.ArrayList();
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript.c = "";
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript.g = "客户";
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript.h = "学员";
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript.k = 8;
        return;
    }

    private WeworkSendGroupTaskScript()
    {
        return;
    }

    private final void g(String p19)
    {
        android.app.Application v0_3 = com.yunke.helper.script.Script.a.n();
        android.app.Application v2_3 = new StringBuilder();
        v2_3.append("---postAutoLog---isAuto--");
        v2_3.append(com.yunke.helper.script.wework.WeworkSendGroupTaskScript.f);
        com.yunke.util.j.c(v0_3, v2_3.toString());
        if (com.yunke.helper.script.wework.WeworkSendGroupTaskScript.f) {
            android.content.Intent v1_2 = new android.content.Intent();
            v1_2.putExtra("type", 66);
            Class v3_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v3_2.setType("task_qw_send_customer_group");
            v3_2.setAssId(p19);
            kotlin.Unit v4_4 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v3_2.setStartTime(v4_4);
            kotlin.Unit v4_5 = k3.d.A(System.currentTimeMillis());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "timestampToLocalizedDate…stem.currentTimeMillis())");
            v3_2.setEndTime(v4_5);
            v1_2.putExtra("body", com.yunke.util.GsonUtils.a.d(v3_2));
            v1_2.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
            com.yunke.helper.UiApp.mContext.startService(v1_2);
            return;
        } else {
            return;
        }
    }

    private final void h(String p4)
    {
        java.util.ArrayList v4_2;
        com.yunke.common.net.entity.AppTaskHistoryModel v0_1 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v0_1.setType("303");
        v0_1.setCount(com.yunke.helper.script.wework.WeworkSendGroupTaskScript.d);
        com.yunke.common.net.entity.AppTaskHistoryInfoModel v1_3 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v1_3.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getWeworkPlatform());
        v1_3.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!android.text.TextUtils.isEmpty(p4)) {
            v4_2 = 3;
        } else {
            v4_2 = 1;
        }
        v1_3.setStatus(v4_2);
        v1_3.setContents(new java.util.ArrayList());
        v0_1.setInfo(v1_3);
        com.yunke.helper.task.TaskId.putStatsCountModel(v0_1);
        return;
    }

    public final Object a(kotlin.coroutines.Continuation p21)
    {
        String v1_1;
        if (!(p21 instanceof com.yunke.helper.script.wework.WeworkSendGroupTaskScript$a)) {
            v1_1 = new com.yunke.helper.script.wework.WeworkSendGroupTaskScript$a(this, p21);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$a) p21);
            com.yunke.helper.script.wework.WeworkSendGroupTaskScript v2_2 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$a) p21).d;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$a) p21).d = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript$a v7 = v1_1;
        int v4_13;
        int v4_9;
        Object v0_3;
        Object v3_8;
        Object v3_13;
        Object v3_4;
        Object v3_23;
        Object v3_14;
        String v13_1;
        int v4_8;
        Object v3_1;
        Object v0_1 = v7.b;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                Object v0_19 = new kotlin.jvm.internal.Ref$IntRef();
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在前往群聊界面");
                Object v3_42 = com.yunke.rpa.api.By.a.q("TextView").n0("工作台");
                v7.a = v0_19;
                v7.d = 1;
                Object v3_0 = v3_42.l0(4000, v7);
                if (v3_0 != v1_2) {
                    v3_1 = v0_19;
                    v0_1 = v3_0;
                    Object v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                    if (v0_2 != null) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---clickGroupUi---111");
                        v7.a = v3_1;
                        v7.d = 2;
                        v0_3 = "TextView";
                        v13_1 = 2000;
                        if (com.yunke.rpa.uni.UiObject.C(v0_2, 0, 1, 0, v7, 4, 0) != v1_2) {
                            v3_4 = v3_1;
                            v7.a = v3_4;
                            v7.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(v13_1, v7) != v1_2) {
                                v7.a = v3_4;
                                v7.d = 4;
                                if (com.yunke.helper.script.util.WeworkScriptUtil.a.g0(v7) != v1_2) {
                                    int v4_6 = com.yunke.rpa.api.By.a.q(v0_3);
                                    int v6_2 = new StringBuilder();
                                    v6_2.append(com.yunke.helper.script.wework.WeworkSendGroupTaskScript.g);
                                    v6_2.append("群");
                                    int v4_7 = v4_6.n0(v6_2.toString());
                                    v7.a = v3_4;
                                    v7.d = 5;
                                    v4_8 = v4_7.l0(v13_1, v7);
                                    if (v4_8 != v1_2) {
                                        v4_9 = ((com.yunke.rpa.uni.UiObject) v4_8);
                                        if (v4_9 != 0) {
                                            Object v11_0 = v3_4;
                                            Object v3_5 = v4_9;
                                            if (v3_5 == null) {
                                            } else {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---clickGroupUi---222");
                                                v7.a = v11_0;
                                                v7.d = 7;
                                                if (com.yunke.rpa.uni.UiObject.C(v3_5, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                    v3_8 = v11_0;
                                                    v7.a = v3_8;
                                                    v7.d = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(v13_1, v7) != v1_2) {
                                                        if (v3_8.element != 0) {
                                                            Object v3_11 = com.yunke.rpa.api.By.a.q(v0_3);
                                                            int v6_7 = new StringBuilder();
                                                            v6_7.append("全部");
                                                            v6_7.append(com.yunke.helper.script.wework.WeworkSendGroupTaskScript.h);
                                                            v6_7.append("群");
                                                            Object v3_12 = v3_11.p0(v6_7.toString());
                                                            v7.a = 0;
                                                            v7.d = 11;
                                                            v3_13 = v3_12.l0(1500, v7);
                                                            if (v3_13 != v1_2) {
                                                                v3_14 = ((com.yunke.rpa.uni.UiObject) v3_13);
                                                                if (v3_14 != null) {
                                                                    if (v3_14 == null) {
                                                                    } else {
                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---clickGroupUi---333");
                                                                        v7.d = 13;
                                                                        if (com.yunke.rpa.uni.UiObject.C(v3_14, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                                            v7.d = 14;
                                                                            if (kotlinx.coroutines.DelayKt.delay(v13_1, v7) != v1_2) {
                                                                                return 0;
                                                                            } else {
                                                                                return v1_2;
                                                                            }
                                                                        } else {
                                                                            return v1_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    Object v0_4 = com.yunke.rpa.api.By.a.q(v0_3);
                                                                    int v4_26 = new StringBuilder();
                                                                    v4_26.append("我的");
                                                                    v4_26.append(com.yunke.helper.script.wework.WeworkSendGroupTaskScript.h);
                                                                    v4_26.append("群");
                                                                    Object v0_5 = v0_4.n0(v4_26.toString());
                                                                    v7.d = 12;
                                                                    v0_1 = v0_5.l0(1500, v7);
                                                                    if (v0_1 != v1_2) {
                                                                        v3_14 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                    } else {
                                                                        return v1_2;
                                                                    }
                                                                }
                                                            } else {
                                                                return v1_2;
                                                            }
                                                        } else {
                                                            Object v3_21 = com.yunke.rpa.api.By.a.q(v0_3);
                                                            int v6_10 = new StringBuilder();
                                                            v6_10.append("全部");
                                                            v6_10.append(com.yunke.helper.script.wework.WeworkSendGroupTaskScript.g);
                                                            v6_10.append("群");
                                                            Object v3_22 = v3_21.p0(v6_10.toString());
                                                            v7.a = 0;
                                                            v7.d = 9;
                                                            v3_23 = v3_22.l0(1500, v7);
                                                            if (v3_23 != v1_2) {
                                                                v3_14 = ((com.yunke.rpa.uni.UiObject) v3_23);
                                                                if (v3_14 != null) {
                                                                } else {
                                                                    Object v0_6 = com.yunke.rpa.api.By.a.q(v0_3);
                                                                    int v4_32 = new StringBuilder();
                                                                    v4_32.append("我的");
                                                                    v4_32.append(com.yunke.helper.script.wework.WeworkSendGroupTaskScript.g);
                                                                    v4_32.append("群");
                                                                    Object v0_7 = v0_6.n0(v4_32.toString());
                                                                    v7.d = 10;
                                                                    v0_1 = v0_7.l0(1500, v7);
                                                                    if (v0_1 != v1_2) {
                                                                        v3_14 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                                    } else {
                                                                        return v1_2;
                                                                    }
                                                                }
                                                            } else {
                                                                return v1_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v1_2;
                                                    }
                                                } else {
                                                    return v1_2;
                                                }
                                            }
                                        } else {
                                            int v4_11 = com.yunke.rpa.api.By.a.q(v0_3);
                                            int v6_4 = new StringBuilder();
                                            v6_4.append(com.yunke.helper.script.wework.WeworkSendGroupTaskScript.h);
                                            v6_4.append("群");
                                            int v4_12 = v4_11.n0(v6_4.toString());
                                            v7.a = v3_4;
                                            v7.d = 6;
                                            v4_13 = v4_12.l0(v13_1, v7);
                                            if (v4_13 != v1_2) {
                                                v4_9 = ((com.yunke.rpa.uni.UiObject) v4_13);
                                                if (v4_9 == 0) {
                                                } else {
                                                    v3_4.element = 1;
                                                }
                                            } else {
                                                return v1_2;
                                            }
                                        }
                                    } else {
                                        return v1_2;
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                return v1_2;
                            }
                        } else {
                            return v1_2;
                        }
                    } else {
                        return "未找到工作台";
                    }
                } else {
                    return v1_2;
                }
            case 1:
                v3_1 = ((kotlin.jvm.internal.Ref$IntRef) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v3_4 = ((kotlin.jvm.internal.Ref$IntRef) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = 2000;
                v0_3 = "TextView";
                break;
            case 3:
                v3_4 = ((kotlin.jvm.internal.Ref$IntRef) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = 2000;
                v0_3 = "TextView";
                break;
            case 4:
                v3_4 = ((kotlin.jvm.internal.Ref$IntRef) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = 2000;
                v0_3 = "TextView";
                break;
            case 5:
                v3_4 = ((kotlin.jvm.internal.Ref$IntRef) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = 2000;
                v4_8 = v0_1;
                v0_3 = "TextView";
                break;
            case 6:
                v3_4 = ((kotlin.jvm.internal.Ref$IntRef) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = 2000;
                v4_13 = v0_1;
                v0_3 = "TextView";
                break;
            case 7:
                v3_8 = ((kotlin.jvm.internal.Ref$IntRef) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = 2000;
                v0_3 = "TextView";
                break;
            case 8:
                v3_8 = ((kotlin.jvm.internal.Ref$IntRef) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = 2000;
                v0_3 = "TextView";
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_23 = v0_1;
                v13_1 = 2000;
                v0_3 = "TextView";
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = 2000;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_13 = v0_1;
                v13_1 = 2000;
                v0_3 = "TextView";
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = 2000;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v13_1 = 2000;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "未找到客户群";
    }

    public final Object b(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.script.wework.WeworkSendGroupTaskScript$b)) {
            v0_4 = new com.yunke.helper.script.wework.WeworkSendGroupTaskScript$b(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$b) p15);
            String v1_12 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$b) p15).c;
            if ((v1_12 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$b) p15).c = (v1_12 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript$b v5 = v0_4;
        Object v15_9;
        Object v15_8 = v5.a;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_8);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---filterGroups---");
                Object v15_28 = com.yunke.rpa.api.By.a.q("TextView").r0("按条件筛选");
                v5.c = 1;
                v15_8 = v15_28.l0(1000, v5);
                if (v15_8 != v0_1) {
                    String v1_15 = ((com.yunke.rpa.uni.UiObject) v15_8);
                    if (v1_15 == null) {
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("筛选我的群组");
                        v5.c = 2;
                        if (com.yunke.rpa.uni.UiObject.C(v1_15, 0, 1, 0, v5, 4, 0) != v0_1) {
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---filterGroups---111");
                            v5.c = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_1) {
                                Object v15_39 = com.yunke.rpa.api.By.a.q("TextView").n0("我");
                                v5.c = 4;
                                v15_8 = v15_39.l0(1000, v5);
                                if (v15_8 != v0_1) {
                                    String v1_20 = ((com.yunke.rpa.uni.UiObject) v15_8);
                                    if (v1_20 == null) {
                                    } else {
                                        v5.c = 5;
                                        if (com.yunke.rpa.uni.UiObject.C(v1_20, 0, 1, 0, v5, 4, 0) != v0_1) {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---filterGroups---222");
                                            v5.c = 6;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_1) {
                                                Object v15_7 = com.yunke.rpa.api.By.a.q("TextView").n0("确定");
                                                v5.c = 7;
                                                v15_8 = v15_7.l0(1000, v5);
                                                if (v15_8 != v0_1) {
                                                    String v1_5 = ((com.yunke.rpa.uni.UiObject) v15_8);
                                                    if (v1_5 == null) {
                                                        v15_9 = 0;
                                                        if (v15_9 != null) {
                                                        } else {
                                                            com.yunke.rpa.api.By.a.g(0, 1);
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---filterGroups---444");
                                                            v5.c = 10;
                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_1) {
                                                            } else {
                                                                return v0_1;
                                                            }
                                                        }
                                                    } else {
                                                        v5.c = 8;
                                                        if (com.yunke.rpa.uni.UiObject.C(v1_5, 0, 1, 0, v5, 4, 0) != v0_1) {
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---filterGroups---333");
                                                            v5.c = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(5000, v5) != v0_1) {
                                                                v15_9 = kotlin.Unit.INSTANCE;
                                                            } else {
                                                                return v0_1;
                                                            }
                                                        } else {
                                                            return v0_1;
                                                        }
                                                    }
                                                } else {
                                                    return v0_1;
                                                }
                                            } else {
                                                return v0_1;
                                            }
                                        } else {
                                            return v0_1;
                                        }
                                    }
                                } else {
                                    return v0_1;
                                }
                            } else {
                                return v0_1;
                            }
                        } else {
                            return v0_1;
                        }
                    }
                } else {
                    return v0_1;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v15_8);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final int c()
    {
        return com.yunke.helper.script.wework.WeworkSendGroupTaskScript.e;
    }

    public final String d()
    {
        return com.yunke.helper.script.wework.WeworkSendGroupTaskScript.c;
    }

    public final int e()
    {
        return com.yunke.helper.script.wework.WeworkSendGroupTaskScript.d;
    }

    public final java.util.ArrayList f()
    {
        return com.yunke.helper.script.wework.WeworkSendGroupTaskScript.b;
    }

    public final Object i(com.yunke.helper.script.entity.WeworkSendGroupEntity p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript$c v0_2;
        if (!(p13 instanceof com.yunke.helper.script.wework.WeworkSendGroupTaskScript$c)) {
            v0_2 = new com.yunke.helper.script.wework.WeworkSendGroupTaskScript$c(this, p13);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$c) p13);
            Object v1_2 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$c) p13).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$c) p13).e = (v1_2 - -2147483648);
            }
        }
        Object v13_6;
        int v12_3;
        com.yunke.helper.script.entity.WeworkSendGroupEntity v2_3;
        Object v13_2 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.entity.WeworkSendGroupEntity v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---sendGroup---");
            v13_6 = p12;
            v12_3 = 0;
            if (v12_3 >= 10000) {
                return 0;
            } else {
                v0_2.a = v13_6;
                v0_2.b = v12_3;
                v0_2.e = 1;
                com.yunke.helper.script.entity.WeworkSendGroupEntity v2_9 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.findGroup(v13_6, v0_2);
                if (v2_9 != v1_1) {
                    v2_3 = v13_6;
                    v13_2 = v2_9;
                    Object v13_8 = ((String) v13_2);
                    if (v13_8 == null) {
                        v0_2.a = v2_3;
                        v0_2.b = v12_3;
                        v0_2.e = 2;
                        v13_2 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.clickGroupGoToChatting(v0_2);
                        if (v13_2 != v1_1) {
                            if (!((Boolean) v13_2).booleanValue()) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "未能成功进入聊天，返回首页/下一轮重试");
                                v12_3++;
                                v0_2.a = v2_3;
                                v0_2.b = v12_3;
                                v0_2.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) == v1_1) {
                                }
                            } else {
                                v0_2.a = v2_3;
                                v0_2.b = v12_3;
                                v0_2.e = 3;
                                v13_2 = com.yunke.helper.script.util.WeworkScriptUtil.a.O(v2_3, v0_2);
                                if (v13_2 != v1_1) {
                                    Object v13_14 = ((String) v13_2);
                                    if (v13_14 == null) {
                                    } else {
                                        return v13_14;
                                    }
                                }
                            }
                        }
                    } else {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_8, "任务完成")) {
                            return v13_8;
                        } else {
                            return 0;
                        }
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v12_3 = v0_2.b;
                v2_3 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v2_0 == 2) {
                    v12_3 = v0_2.b;
                    v2_3 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v13_2);
                } else {
                    if (v2_0 == 3) {
                        v12_3 = v0_2.b;
                        v2_3 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v13_2);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v12_3 = v0_2.b;
                            v2_3 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v0_2.a);
                            kotlin.ResultKt.throwOnFailure(v13_2);
                            v13_6 = v2_3;
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public final void j(int p1)
    {
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript.e = p1;
        return;
    }

    public final void k(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript.c = p2;
        return;
    }

    public final void l(int p1)
    {
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript.d = p1;
        return;
    }

    public final void m(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        com.yunke.helper.script.wework.WeworkSendGroupTaskScript.b = p2;
        return;
    }

    public final Object n(com.yunke.helper.script.entity.WeworkSendGroupEntity p10, kotlin.coroutines.Continuation p11)
    {
        void v0_11;
        if (!(p11 instanceof com.yunke.helper.script.wework.WeworkSendGroupTaskScript$d)) {
            v0_11 = new com.yunke.helper.script.wework.WeworkSendGroupTaskScript$d(this, p11);
        } else {
            v0_11 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$d) p11);
            String v1_5 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$d) p11).e;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript$d) p11).e = (v1_5 - -2147483648);
            }
        }
        String v2_1;
        void v0_1;
        String v11_3 = v0_11.c;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_2 = v0_11.e;
        String v5 = "";
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v11_3);
            if (p10.getTaskKey().length() != 0) {
                String v11_12 = com.yunke.helper.script.Script.a;
                String v2_4 = v11_12.n();
                StringBuilder v6_1 = com.yunke.util.GsonUtils.a.d(p10);
                String v7_1 = new StringBuilder();
                v7_1.append("---startTask---");
                v7_1.append(v6_1);
                com.yunke.util.j.c(v2_4, v7_1.toString());
                com.yunke.helper.script.wework.WeworkSendGroupTaskScript.f = com.yunke.util.TaskAutoManager.a.k();
                com.umeng.analytics.MobclickAgent.onEvent(com.yunke.helper.UiApp.mContext, "TASK_WEWORK_MASS_SEND_GROUP");
                if (com.blankj.utilcode.util.h.R("com.tencent.wework")) {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动企业微信中...");
                    StringBuilder v6_5 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "mContext");
                    String v2_14 = com.yunke.helper.utils.AppUtils.a.k(v6_5);
                    String v11_13 = v11_12.n();
                    StringBuilder v6_7 = new StringBuilder();
                    v6_7.append("已装版本：企业微信V");
                    v6_7.append(v2_14);
                    com.yunke.util.j.a(v11_13, v6_7.toString());
                    String v11_15 = new java.util.ArrayList();
                    com.yunke.helper.script.wework.WeworkSendGroupTaskScript.b = v11_15;
                    v11_15.clear();
                    com.yunke.helper.script.wework.WeworkSendGroupTaskScript.d = 0;
                    com.yunke.helper.script.wework.WeworkSendGroupTaskScript.c = "";
                    com.yunke.helper.script.wework.WeworkSendGroupTaskScript.e = 0;
                    v0_11.a = this;
                    v0_11.b = p10;
                    v0_11.e = 1;
                    v11_3 = com.yunke.helper.script.util.WeworkScriptUtil.c0(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, v0_11, 1, 0);
                    if (v11_3 != v1_1) {
                        v2_1 = this;
                        if (((Boolean) v11_3).booleanValue()) {
                            v0_11.a = v2_1;
                            v0_11.b = p10;
                            v0_11.e = 2;
                            v11_3 = v2_1.i(p10, v0_11);
                            if (v11_3 != v1_1) {
                                v0_1 = v2_1;
                            } else {
                                return v1_1;
                            }
                        } else {
                            return com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.pushResult(p10.getTaskKey(), "未找到企业微信主界面");
                        }
                    }
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().g("未安装企业微信");
                    return com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.pushResult(p10.getTaskKey(), "未安装企业微信");
                }
            } else {
                return "任务异常";
            }
        } else {
            if (v2_2 == 1) {
                p10 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v0_11.b);
                v2_1 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript) v0_11.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
            } else {
                if (v2_2 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p10 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v0_11.b);
                    v0_1 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScript) v0_11.a);
                    kotlin.ResultKt.throwOnFailure(v11_3);
                }
            }
        }
        String v11_6 = ((String) v11_3);
        if (v11_6 == null) {
            com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.pushResult(p10.getTaskKey(), "");
            v0_1.h("").g(p10.getTaskKey());
            return "";
        } else {
            void v0_5 = com.yunke.helper.script.Script.a.n();
            String v1_3 = new StringBuilder();
            v1_3.append("---最终返回结果--");
            v1_3.append(v11_6);
            com.yunke.util.j.c(v0_5, v1_3.toString());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_6, "未识别到群组列表，任务结束")) {
                v5 = v11_6;
            }
            String v11_9 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.pushResult(p10.getTaskKey(), v5);
            com.yunke.helper.script.wework.WeworkSendGroupTaskScript.a.h(v11_9).g(p10.getTaskKey());
            return v11_9;
        }
    }
}
