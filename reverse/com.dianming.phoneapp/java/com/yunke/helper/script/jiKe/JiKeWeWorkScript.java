package com.yunke.helper.script.jiKe;
public final class JiKeWeWorkScript {
    public static final com.yunke.helper.script.jiKe.JiKeWeWorkScript a;
    public static final int b;

    static JiKeWeWorkScript()
    {
        com.yunke.helper.script.jiKe.JiKeWeWorkScript.a = new com.yunke.helper.script.jiKe.JiKeWeWorkScript();
        return;
    }

    private JiKeWeWorkScript()
    {
        return;
    }

    public final Object a(com.yunke.helper.provider.ExternalTaskContract$AddFriendRequest p1, kotlin.coroutines.Continuation p2)
    {
        return "";
    }

    public final Object b(com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p25, kotlin.coroutines.Continuation p26)
    {
        String v2_1;
        if (!(p26 instanceof com.yunke.helper.script.jiKe.JiKeWeWorkScript$a)) {
            v2_1 = new com.yunke.helper.script.jiKe.JiKeWeWorkScript$a(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$a) p26);
            com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v3_33 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$a) p26).e;
            if ((v3_33 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$a) p26).e = (v3_33 - -2147483648);
            }
        }
        int v7_0 = v2_1;
        com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v3_17;
        long v4_0;
        com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v3_22;
        int v8_0;
        long v4_15;
        int v10;
        int v13;
        long v4_25;
        com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v3_24;
        com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v3_15;
        com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v3_1;
        int v8_6;
        String v1_10;
        int v6_0;
        long v4_8;
        String v1_4 = v7_0.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7_0.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                String v1_1 = com.yunke.helper.utils.WindowConsoleLogUtils.b;
                v1_1.a().f("准备添加好友");
                if (p25.p().length() <= 0) {
                    v3_1 = p25;
                    v8_0 = this;
                    if (v3_1.r().length() <= 0) {
                        v10 = 3000;
                        v6_0 = v7_0;
                        v1_10 = 0;
                        long v4_14 = com.yunke.rpa.api.By.a.R0("添加为联系人").m("android.widget.TextView");
                        v6_0.a = v3_1;
                        v6_0.b = v1_10;
                        v6_0.e = 8;
                        v4_15 = v4_14.l0(2000, v6_0);
                        if (v4_15 != v2_2) {
                            com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v12_1 = v3_1;
                            com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v3_13 = ((com.yunke.rpa.uni.UiObject) v4_15);
                            if (v3_13 == null) {
                                v13 = 1;
                            } else {
                                v6_0.a = v12_1;
                                v6_0.e = 9;
                                int v7_2 = v6_0;
                                v13 = 1;
                                v6_0 = v7_2;
                                if (com.yunke.rpa.uni.UiObject.C(v3_13, 0, 1, 0, v7_2, 5, 0) == v2_2) {
                                }
                            }
                            v3_15 = v12_1;
                            if (v3_15.s().length() <= 0) {
                                com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v3_21 = com.yunke.rpa.api.By.a.R0("发送添加邀请").w0(v13);
                                v6_0.a = v1_10;
                                v6_0.e = 13;
                                v3_22 = v3_21.l0(v10, v6_0);
                                if (v3_22 != v2_2) {
                                    com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v3_23 = ((com.yunke.rpa.uni.UiObject) v3_22);
                                    if (v3_23 == null) {
                                        v3_24 = v1_10;
                                        if (v3_24 != null) {
                                            com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v3_28 = com.yunke.rpa.api.By.a.R0("设置备注和描述").w0(v13);
                                            v6_0.e = 15;
                                            if (v3_28.l0(8000, v6_0) != v2_2) {
                                                v6_0.e = 16;
                                                if (com.yunke.helper.script.util.WeworkScriptUtil.c0(com.yunke.helper.script.util.WeworkScriptUtil.a, v1_10, v6_0, v13, v1_10) != v2_2) {
                                                    return "";
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            return "未找到发送添加邀请";
                                        }
                                    } else {
                                        v6_0.e = 14;
                                        int v7_3 = v6_0;
                                        v6_0 = v7_3;
                                        if (com.yunke.rpa.uni.UiObject.C(v3_23, 0, 1, 0, v7_3, 5, 0) != v2_2) {
                                            v3_24 = kotlin.Unit.INSTANCE;
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置验证消息内容");
                                long v4_24 = com.yunke.rpa.api.By.a.q("EditText").w0(v13);
                                v6_0.a = v3_15;
                                v6_0.e = 10;
                                v4_25 = v4_24.l0(v10, v6_0);
                                if (v4_25 != v2_2) {
                                    int v18_4 = ((com.yunke.rpa.uni.UiObject) v4_25);
                                    if (v18_4 == 0) {
                                        return "未找到验证消息输入框";
                                    } else {
                                        com.yunke.rpa.uni.UiObject.M0(v18_4, v3_15.s(), 0, 1, 2, 0);
                                        v6_0.a = v1_10;
                                        v6_0.e = 11;
                                        v3_17 = 800;
                                        if (kotlinx.coroutines.DelayKt.delay(800, v6_0) != v2_2) {
                                            com.yunke.rpa.api.By.a.f();
                                            v6_0.e = 12;
                                            if (kotlinx.coroutines.DelayKt.delay(v3_17, v6_0) != v2_2) {
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备设置标签");
                        String v1_15 = com.yunke.rpa.api.By.a.R0("设置标签").w0(1);
                        v7_0.a = v8_0;
                        v7_0.b = v3_1;
                        v7_0.e = 3;
                        v1_4 = v1_15.l0(3000, v7_0);
                        if (v1_4 != v2_2) {
                            int v6_4 = v8_0;
                            String v1_16 = ((com.yunke.rpa.uni.UiObject) v1_4);
                            if (v1_16 == null) {
                                v10 = 3000;
                                v6_0 = v7_0;
                                v1_10 = 0;
                                v4_0 = 0;
                                v8_6 = v6_4;
                                if (v4_0 != 0) {
                                    v6_0.a = v8_6;
                                    v6_0.b = v3_1;
                                    v6_0.e = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                                        long v4_7 = kotlin.collections.CollectionsKt.toMutableList(kotlin.text.StringsKt.split$default(v3_1.r(), new String[] {","}), 0, 0, 6, 0));
                                        v6_0.a = v3_1;
                                        v6_0.b = v1_10;
                                        v6_0.e = 6;
                                        v4_8 = v8_6.c(v4_7, v6_0);
                                        if (v4_8 != v2_2) {
                                            long v4_9 = ((String) v4_8);
                                            if (v4_9 == 0) {
                                                v6_0.a = v3_1;
                                                v6_0.e = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(1300, v6_0) != v2_2) {
                                                } else {
                                                }
                                            } else {
                                                return v4_9;
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return "未找到设置标签";
                                }
                            } else {
                                v7_0.a = v6_4;
                                v7_0.b = v3_1;
                                v7_0.e = 4;
                                v6_0 = v7_0;
                                v10 = 3000;
                                v1_10 = 0;
                                if (com.yunke.rpa.uni.UiObject.B(v1_16, 0, 0, v6_0, 3, 0) != v2_2) {
                                    v8_6 = v6_4;
                                    v4_0 = kotlin.Unit.INSTANCE;
                                } else {
                                }
                            }
                        } else {
                        }
                    }
                } else {
                    v1_1.a().f("准备设置备注信息");
                    com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest v3_8 = p25.p();
                    v7_0.a = this;
                    v7_0.b = p25;
                    v7_0.e = 1;
                    v1_4 = com.yunke.helper.script.util.WeworkScriptUtil.a.d(v3_8, v7_0);
                    if (v1_4 != v2_2) {
                        v3_1 = p25;
                        v8_0 = this;
                        String v1_5 = ((String) v1_4);
                        if (v1_5 == null) {
                            v7_0.a = v8_0;
                            v7_0.b = v3_1;
                            v7_0.e = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1300, v7_0) != v2_2) {
                            } else {
                            }
                        } else {
                            return v1_5;
                        }
                    } else {
                    }
                }
            case 1:
                v3_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v7_0.b);
                v8_0 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 2:
                v3_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v7_0.b);
                v8_0 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 3:
                v3_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v7_0.b);
                v8_0 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 4:
                v3_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v7_0.b);
                v8_6 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v10 = 3000;
                v6_0 = v7_0;
                v1_10 = 0;
                break;
            case 5:
                v3_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v7_0.b);
                v8_6 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v10 = 3000;
                v6_0 = v7_0;
                v1_10 = 0;
                break;
            case 6:
                v3_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v10 = 3000;
                v6_0 = v7_0;
                v4_8 = v1_4;
                v1_10 = 0;
                break;
            case 7:
                v3_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 8:
                v3_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v10 = 3000;
                v6_0 = v7_0;
                v4_15 = v1_4;
                v1_10 = 0;
                break;
            case 9:
                v3_15 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v10 = 3000;
                v6_0 = v7_0;
                v13 = 1;
                v1_10 = 0;
                break;
            case 10:
                v3_15 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v10 = 3000;
                v6_0 = v7_0;
                v13 = 1;
                v4_25 = v1_4;
                v1_10 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v10 = 3000;
                v6_0 = v7_0;
                v13 = 1;
                v1_10 = 0;
                v3_17 = 800;
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v10 = 3000;
                v6_0 = v7_0;
                v13 = 1;
                v1_10 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v3_22 = v1_4;
                v6_0 = v7_0;
                v13 = 1;
                v1_10 = 0;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v6_0 = v7_0;
                v13 = 1;
                v1_10 = 0;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v6_0 = v7_0;
                v13 = 1;
                v1_10 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_4);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object c(java.util.List p25, kotlin.coroutines.Continuation p26)
    {
        int v2_1;
        int v0_0 = p25;
        if (!(p26 instanceof com.yunke.helper.script.jiKe.JiKeWeWorkScript$b)) {
            v2_1 = new com.yunke.helper.script.jiKe.JiKeWeWorkScript$b(this, p26);
        } else {
            v2_1 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$b) p26);
            com.yunke.helper.script.jiKe.JiKeWeWorkScript v3_2 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$b) p26).h;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$b) p26).h = (v3_2 - -2147483648);
            }
        }
        int v0_2;
        int v0_25;
        int v0_7;
        Object v14_6;
        Object v6_4;
        int v0_13;
        Object v6_0;
        int v5_21;
        int v8_0;
        int v5_26;
        int v26_1;
        Object v1_14;
        int v0_1;
        int v5_27;
        int v0_15;
        int v8_1;
        Object v1_7 = v2_1.f;
        Object v4_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v8_2 = 0;
        int v9_1 = 3000;
        switch (v2_1.h) {
            case 0:
                v26_1 = 0;
                kotlin.ResultKt.throwOnFailure(v1_7);
                Object v1_2 = com.yunke.helper.script.Script.a.n();
                int v5_1 = new StringBuilder();
                v5_1.append("---searchChooseLabels---");
                v5_1.append(p25);
                com.yunke.util.j.c(v1_2, v5_1.toString());
                if (!p25.isEmpty()) {
                    Object v1_6 = com.yunke.rpa.api.By.a.R0("保存").w0(1);
                    v2_1.a = p25;
                    v2_1.h = 1;
                    v1_7 = v1_6.l0(3000, v2_1);
                    if (v1_7 != v4_0) {
                        Object v1_8 = ((com.yunke.rpa.uni.UiObject) v1_7);
                        if (v1_8 != null) {
                            Object v1_9 = v1_8.l();
                            com.yunke.helper.accessibility.n.S0(((float) (v1_9.centerX() - v1_9.width())), ((float) v1_9.centerY()));
                            v2_1.a = v0_0;
                            v2_1.h = 2;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v4_0) {
                                v0_1 = kotlin.collections.CollectionsKt.toMutableList(v0_0);
                                v1_14 = new java.util.ArrayList();
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---searchChooseLabels---11111");
                                if (v0_1.isEmpty()) {
                                    v0_2 = v1_14;
                                    v6_0 = 2;
                                    v8_0 = 0;
                                    if (v8_0 >= v6_0) {
                                        v2_1.a = v0_2;
                                        v2_1.b = 0;
                                        v2_1.h = 12;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v4_0) {
                                            Object v1_18 = com.yunke.helper.script.Script.a.n();
                                            int v5_11 = new StringBuilder();
                                            v5_11.append("---未选择数据---");
                                            v5_11.append(v0_2);
                                            com.yunke.util.j.c(v1_18, v5_11.toString());
                                            int v0_6 = com.yunke.rpa.api.By.a.R0("保存").w0(1);
                                            v2_1.a = 0;
                                            v2_1.h = 13;
                                            v1_7 = v0_6.l0(2000, v2_1);
                                            if (v1_7 != v4_0) {
                                                v8_1 = v2_1;
                                                int v5_16 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                if (v5_16 == 0) {
                                                    v0_7 = 0;
                                                    if (v0_7 != 0) {
                                                        v8_1.h = 15;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v8_1) != v4_0) {
                                                            return 0;
                                                        } else {
                                                            return v4_0;
                                                        }
                                                    } else {
                                                        return "未找到保存按钮";
                                                    }
                                                } else {
                                                    v8_1.h = 14;
                                                    if (com.yunke.rpa.uni.UiObject.B(v5_16, 0, 0, v8_1, 3, 0) != v4_0) {
                                                        v2_1 = v8_1;
                                                        v0_7 = kotlin.Unit.INSTANCE;
                                                        v8_1 = v2_1;
                                                    } else {
                                                        return v4_0;
                                                    }
                                                }
                                            } else {
                                                return v4_0;
                                            }
                                        }
                                        v8_0 = (v0_13 + 1);
                                        v0_2 = v6_4;
                                        v6_0 = v5_21;
                                    } else {
                                        Object v1_22 = com.yunke.rpa.api.By.a.R0("设置标签").w0(1);
                                        v2_1.a = v0_2;
                                        v2_1.b = 0;
                                        v2_1.d = v6_0;
                                        v2_1.e = v8_0;
                                        v2_1.h = 11;
                                        v1_7 = v1_22.l0(1000, v2_1);
                                        if (v1_7 != v4_0) {
                                            v5_21 = v6_0;
                                            v6_4 = v0_2;
                                            v0_13 = v8_0;
                                        } else {
                                            return v4_0;
                                        }
                                    }
                                } else {
                                    int v5_24 = com.yunke.rpa.api.By.a.q("EditText").w0(1);
                                    v2_1.a = v0_1;
                                    v2_1.b = v1_14;
                                    v2_1.h = 3;
                                    int v5_25 = v5_24.l0(v9_1, v2_1);
                                    if (v5_25 != v4_0) {
                                        v5_26 = v1_14;
                                        v1_7 = v5_25;
                                        v14_6 = v0_1;
                                        Object v1_26 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                        if (v1_26 != null) {
                                            v0_15 = ((String) v14_6.remove(v8_2));
                                            Object v6_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                            int v9_3 = new StringBuilder();
                                            v9_3.append("当前搜索标签： ");
                                            v9_3.append(v0_15);
                                            v6_5.f(v9_3.toString());
                                            v1_26.L0(v0_15, v8_2, 1);
                                            v2_1.a = v14_6;
                                            v2_1.b = v5_26;
                                            v2_1.c = v0_15;
                                            v2_1.h = 4;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v4_0) {
                                                Object v1_32 = com.yunke.rpa.api.By.a.R0(v0_15).m("TextView").w0(1);
                                                v2_1.a = v14_6;
                                                v2_1.b = v5_26;
                                                v2_1.c = v0_15;
                                                v2_1.h = 5;
                                                v1_7 = v1_32.l0(4000, v2_1);
                                                if (v1_7 != v4_0) {
                                                    com.yunke.rpa.uni.UiObject v17_1 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                    if (v17_1 == null) {
                                                        v9_1 = 3000;
                                                        Object v1_34 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                        Object v6_9 = new StringBuilder();
                                                        v6_9.append("未查找到标签： ");
                                                        v6_9.append(v0_15);
                                                        v1_34.f(v6_9.toString());
                                                        Object v1_36 = com.yunke.helper.script.Script.a.n();
                                                        Object v6_12 = new StringBuilder();
                                                        v6_12.append("---当前标签不存在，继续下一个---");
                                                        v6_12.append(v0_15);
                                                        com.yunke.util.j.c(v1_36, v6_12.toString());
                                                        v5_26.add(v0_15);
                                                        v2_1.a = v14_6;
                                                        v2_1.b = v5_26;
                                                        v2_1.c = 0;
                                                        v2_1.h = 10;
                                                        if (kotlinx.coroutines.DelayKt.delay(500, v2_1) != v4_0) {
                                                            v1_14 = v5_26;
                                                            v0_1 = v14_6;
                                                            v26_1 = 0;
                                                            v8_2 = 0;
                                                        } else {
                                                            return v4_0;
                                                        }
                                                    } else {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("成功选择标签");
                                                        Object v1_40 = com.yunke.helper.script.Script.a.n();
                                                        Object v6_16 = new StringBuilder();
                                                        v6_16.append("---当前标签存在，直接点击---");
                                                        v6_16.append(v0_15);
                                                        com.yunke.util.j.c(v1_40, v6_16.toString());
                                                        v2_1.a = v14_6;
                                                        v2_1.b = v5_26;
                                                        v2_1.c = v26_1;
                                                        v2_1.h = 6;
                                                        if (com.yunke.rpa.uni.UiObject.C(v17_1, 0, 1, 0, v2_1, 5, 0) != v4_0) {
                                                            v0_25 = v5_26;
                                                            v5_27 = v14_6;
                                                            v2_1.a = v5_27;
                                                            v2_1.b = v0_25;
                                                            v2_1.h = 7;
                                                            if (kotlinx.coroutines.DelayKt.delay(800, v2_1) != v4_0) {
                                                                Object v1_45 = com.yunke.rpa.api.By.a.R0("保存").w0(1);
                                                                v2_1.a = v5_27;
                                                                v2_1.b = v0_25;
                                                                v2_1.h = 8;
                                                                v9_1 = 3000;
                                                                v1_7 = v1_45.l0(3000, v2_1);
                                                                if (v1_7 != v4_0) {
                                                                    Object v1_46 = ((com.yunke.rpa.uni.UiObject) v1_7);
                                                                    if (v1_46 != null) {
                                                                        Object v1_47 = v1_46.l();
                                                                        com.yunke.helper.accessibility.n.S0(((float) (v1_47.centerX() - v1_47.width())), ((float) v1_47.centerY()));
                                                                        v2_1.a = v5_27;
                                                                        v2_1.b = v0_25;
                                                                        v2_1.h = 9;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v4_0) {
                                                                            v1_14 = v0_25;
                                                                            v0_1 = v5_27;
                                                                            v26_1 = 0;
                                                                        } else {
                                                                            return v4_0;
                                                                        }
                                                                    } else {
                                                                        return "未找到搜索按钮";
                                                                    }
                                                                } else {
                                                                    return v4_0;
                                                                }
                                                            } else {
                                                                return v4_0;
                                                            }
                                                        } else {
                                                            return v4_0;
                                                        }
                                                    }
                                                } else {
                                                    return v4_0;
                                                }
                                            } else {
                                                return v4_0;
                                            }
                                        } else {
                                            return "未找到搜索输入框";
                                        }
                                    } else {
                                        return v4_0;
                                    }
                                }
                            } else {
                                return v4_0;
                            }
                        } else {
                            return "未找到搜索按钮";
                        }
                    } else {
                        return v4_0;
                    }
                } else {
                    return 0;
                }
            case 1:
                v26_1 = 0;
                v0_0 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 2:
                v26_1 = 0;
                v0_0 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 3:
                v26_1 = 0;
                int v0_38 = ((java.util.List) v2_1.b);
                int v5_38 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v14_6 = v5_38;
                v5_26 = v0_38;
                break;
            case 4:
                v26_1 = 0;
                v0_15 = ((String) v2_1.c);
                v5_26 = ((java.util.List) v2_1.b);
                v14_6 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 5:
                v0_15 = ((String) v2_1.c);
                v5_26 = ((java.util.List) v2_1.b);
                v26_1 = 0;
                v14_6 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 6:
                v0_25 = ((java.util.List) v2_1.b);
                v5_27 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 7:
                v0_25 = ((java.util.List) v2_1.b);
                v5_27 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 8:
                v0_25 = ((java.util.List) v2_1.b);
                v5_27 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 9:
                v0_25 = ((java.util.List) v2_1.b);
                v5_27 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 10:
                int v0_27 = ((java.util.List) v2_1.b);
                int v5_29 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                v1_14 = v0_27;
                v0_1 = v5_29;
                break;
            case 11:
                v0_13 = v2_1.e;
                v5_21 = v2_1.d;
                v6_4 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 12:
                v0_2 = ((java.util.List) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_7);
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v1_7);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        while (((com.yunke.rpa.uni.UiObject) v1_7) == null) {
            kotlin.coroutines.jvm.internal.Boxing.boxBoolean(com.yunke.rpa.api.By.a.f());
            break;
        }
    }

    public final Object d(com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest p11, String p12, kotlin.coroutines.Continuation p13)
    {
        Object v0_3;
        if (!(p13 instanceof com.yunke.helper.script.jiKe.JiKeWeWorkScript$c)) {
            v0_3 = new com.yunke.helper.script.jiKe.JiKeWeWorkScript$c(this, p13);
        } else {
            v0_3 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$c) p13);
            Object v1_7 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$c) p13).f;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$c) p13).f = (v1_7 - -2147483648);
            }
        }
        com.yunke.helper.script.jiKe.JiKeWeWorkScript$c v5 = v0_3;
        long v2_3;
        String v11_1;
        Object v1_5;
        Object v1_1;
        String v11_3;
        com.yunke.helper.script.util.WeworkScriptUtil v12_1;
        Object v13_6 = v5.d;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_6);
                Object v13_30 = com.yunke.helper.script.Script.a.n();
                Object v1_15 = com.yunke.util.GsonUtils.a.d(p11);
                String v3_11 = new StringBuilder();
                v3_11.append("---searchFriendSendMessage---");
                v3_11.append(v1_15);
                com.yunke.util.j.c(v13_30, v3_11.toString());
                if (com.yunke.helper.util.g.P()) {
                    v5.a = this;
                    v5.b = p11;
                    v5.c = p12;
                    v5.f = 1;
                    if (kotlinx.coroutines.DelayKt.delay(400, v5) != v0_1) {
                        v1_1 = this;
                        if (com.yunke.helper.util.g.H()) {
                            Object v13_4 = kotlinx.coroutines.Dispatchers.getMain();
                            String v3_2 = new com.yunke.helper.script.jiKe.JiKeWeWorkScript$d(0);
                            v5.a = v1_1;
                            v5.b = p11;
                            v5.c = p12;
                            v5.f = 2;
                            if (kotlinx.coroutines.BuildersKt.withContext(v13_4, v3_2, v5) != v0_1) {
                                v12_1 = p11;
                                v11_1 = p12;
                                v5.a = v1_1;
                                v5.b = v12_1;
                                v5.c = v11_1;
                                v5.f = 3;
                                if (kotlinx.coroutines.DelayKt.delay(500, v5) != v0_1) {
                                    String v3_4 = com.yunke.helper.UiApp.mContext;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "mContext");
                                    Object v13_10 = com.yunke.helper.utils.AppUtils.a.k(v3_4);
                                    String v3_6 = com.yunke.helper.script.Script.a.n();
                                    int v4_3 = new StringBuilder();
                                    v4_3.append("已装版本：企业微信V");
                                    v4_3.append(v13_10);
                                    com.yunke.util.j.c(v3_6, v4_3.toString());
                                    v5.a = v1_1;
                                    v5.b = v12_1;
                                    v5.c = v11_1;
                                    v5.f = 4;
                                    v13_6 = com.yunke.helper.script.util.WeworkScriptUtil.c0(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, v5, 1, 0);
                                    if (v13_6 != v0_1) {
                                        if (((Boolean) v13_6).booleanValue()) {
                                            v5.a = v1_1;
                                            v5.b = v12_1;
                                            v5.c = v11_1;
                                            v5.f = 6;
                                            v13_6 = com.yunke.helper.script.util.WeworkScriptUtil.a.p(v5);
                                            if (v13_6 != v0_1) {
                                                if (((Boolean) v13_6).booleanValue()) {
                                                    v5.a = v1_1;
                                                    v5.b = v12_1;
                                                    v5.c = v11_1;
                                                    v5.f = 8;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_1) {
                                                        v2_3 = v11_1;
                                                        String v11_2 = v1_1;
                                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索好友");
                                                        Object v13_22 = v12_1.p();
                                                        if (v13_22 == null) {
                                                            v13_22 = "";
                                                        }
                                                        String v3_8 = v13_22;
                                                        v5.a = v11_2;
                                                        v5.b = v12_1;
                                                        v5.c = v2_3;
                                                        v5.f = 9;
                                                        v13_6 = com.yunke.helper.script.util.WeworkScriptUtil.j0(com.yunke.helper.script.util.WeworkScriptUtil.a, v2_3, v3_8, 0, v5, 4, 0);
                                                        if (v13_6 != v0_1) {
                                                            v1_5 = v11_2;
                                                            v11_3 = v12_1;
                                                            if (((String) v13_6) == null) {
                                                                String v11_4 = v11_3.m();
                                                                v5.a = 0;
                                                                v5.b = 0;
                                                                v5.c = 0;
                                                                v5.f = 13;
                                                                String v11_5 = v1_5.e(v11_4, v5);
                                                                if (v11_5 != v0_1) {
                                                                    return v11_5;
                                                                } else {
                                                                }
                                                            } else {
                                                                if (!v11_3.n()) {
                                                                    return "暂未搜索到好友";
                                                                } else {
                                                                    v5.a = v11_3;
                                                                    v5.b = 0;
                                                                    v5.c = 0;
                                                                    v5.f = 10;
                                                                    v13_6 = com.yunke.helper.script.util.WeworkScriptUtil.a.v(v2_3, v5);
                                                                    if (v13_6 != v0_1) {
                                                                        Object v13_26 = ((String) v13_6);
                                                                        if (v13_26 == null) {
                                                                            v5.a = 0;
                                                                            v5.f = 12;
                                                                            String v11_7 = com.yunke.helper.script.jiKe.JiKeWeWorkScript.a.b(v11_3, v5);
                                                                            if (v11_7 != v0_1) {
                                                                                return v11_7;
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v13_26, "发消息")) {
                                                                                return v13_26;
                                                                            } else {
                                                                                String v11_9 = v11_3.m();
                                                                                v5.a = 0;
                                                                                v5.f = 11;
                                                                                String v11_10 = com.yunke.helper.script.jiKe.JiKeWeWorkScript.a.e(v11_9, v5);
                                                                                if (v11_10 != v0_1) {
                                                                                    return v11_10;
                                                                                } else {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    v5.a = 0;
                                                    v5.b = 0;
                                                    v5.c = 0;
                                                    v5.f = 7;
                                                    String v11_12 = com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript.a.a("前往搜索界面失败", 0, v5);
                                                    if (v11_12 != v0_1) {
                                                        return v11_12;
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                            v5.a = 0;
                                            v5.b = 0;
                                            v5.c = 0;
                                            v5.f = 5;
                                            String v11_14 = com.yunke.helper.script.wework.WeWorkSendMessageFromSearchScript.a.a("返回企业微信首页失败", 0, v5);
                                            if (v11_14 != v0_1) {
                                                return v11_14;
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
                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---searchFriendSendMessage---企业微信未安装");
                            return "企业微信未安装";
                        }
                    } else {
                    }
                } else {
                    com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                    return "当前系统不适配，请联系管理员";
                }
            case 1:
                p12 = ((String) v5.c);
                p11 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v5.b);
                v1_1 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            case 2:
                v11_1 = ((String) v5.c);
                v12_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v5.b);
                v1_1 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            case 3:
                v11_1 = ((String) v5.c);
                v12_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v5.b);
                v1_1 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            case 4:
                v11_1 = ((String) v5.c);
                v12_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v5.b);
                v1_1 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_6);
                return v13_6;
            case 6:
                v11_1 = ((String) v5.c);
                v12_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v5.b);
                v1_1 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v13_6);
                return v13_6;
            case 8:
                v11_1 = ((String) v5.c);
                v12_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v5.b);
                v1_1 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            case 9:
                String v11_20 = ((String) v5.c);
                v12_1 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v5.b);
                v1_5 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                v2_3 = v11_20;
                break;
            case 10:
                v11_3 = ((com.yunke.helper.provider.ExternalTaskContract$SearchAndSendRequest) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_6);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v13_6);
                return v13_6;
            case 12:
                kotlin.ResultKt.throwOnFailure(v13_6);
                return v13_6;
            case 13:
                kotlin.ResultKt.throwOnFailure(v13_6);
                return v13_6;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public final Object e(java.util.List p27, kotlin.coroutines.Continuation p28)
    {
        Object v1_1;
        if (!(p28 instanceof com.yunke.helper.script.jiKe.JiKeWeWorkScript$e)) {
            v1_1 = new com.yunke.helper.script.jiKe.JiKeWeWorkScript$e(this, p28);
        } else {
            v1_1 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$e) p28);
            com.yunke.helper.script.jiKe.JiKeWeWorkScript v2_2 = ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$e) p28).i;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.jiKe.JiKeWeWorkScript$e) p28).i = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WechatChattingManager v15_9;
        Object v13_3;
        com.yunke.helper.script.util.WechatChattingManager v22_0;
        Object v13_9;
        String v4_8;
        boolean v14_5;
        Object v11_2;
        boolean v14_2;
        Object v0_13;
        Object v11_3;
        Object v5_18;
        Object v0_4;
        String v4_1;
        String v4_0;
        boolean v14_12;
        Object v13_1;
        Object v11_6;
        com.yunke.helper.script.util.WechatChattingManager v15_12;
        boolean v14_1;
        Object v13_11;
        Object v11_1;
        Object v11_7;
        Object v13_0;
        boolean v14_15;
        com.yunke.helper.script.util.WechatChattingManager v15_1;
        Object v11_0;
        Object v1_11;
        String v4_6;
        com.yunke.helper.script.util.WechatChattingManager v15_11;
        Object v13_6;
        Object v13_5;
        int v6_8;
        Object v0_1;
        Object v0_5 = v1_1.g;
        Object v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WechatChattingManager v12_1 = 1;
        switch (v1_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_5);
                com.hjq.window.n.w("script_task_cancel").Y0(-200);
                v0_1 = p27;
                v1_1.a = p27;
                v1_1.i = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                    v11_3 = v0_1;
                    v13_5 = 1;
                    v0_4 = 0;
                    v4_6 = 0;
                    if (v4_6 >= v11_3.size()) {
                        return "";
                    } else {
                        Object v5_11;
                        v14_5 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v11_3.get(v4_6));
                        com.yunke.helper.script.util.WechatChattingManager v15_3 = v14_5.h();
                        v22_0 = v12_1;
                        switch (v15_3.hashCode()) {
                            case 3143036:
                                v5_11 = v1_1;
                                if (v15_3.equals("file")) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                    v5_11.a = v11_3;
                                    v5_11.b = v14_5;
                                    v5_11.c = v4_6;
                                    v5_11.d = v0_4;
                                    v5_11.e = v13_5;
                                    v5_11.i = 6;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v5_11) != v3_0) {
                                        v13_9 = v4_6;
                                        v4_8 = v13_5;
                                        v1_1 = v5_11;
                                        v15_9 = v11_3;
                                        v11_6 = v0_4;
                                        v1_1.a = v15_9;
                                        v1_1.b = v14_5;
                                        v1_1.c = v13_9;
                                        v1_1.d = v11_6;
                                        v1_1.e = v4_8;
                                        v1_1.i = 7;
                                        v0_5 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.clickChattingWindow("文件", v1_1);
                                        if (v0_5 != v3_0) {
                                            if (!((Boolean) v0_5).booleanValue()) {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---点击文件失败---");
                                                v0_4 = v11_6;
                                                v11_3 = v15_9;
                                                v13_5 = v4_8;
                                                v4_6 = (v13_9 + 1);
                                                int v6_9;
                                                Object v5_22 = com.yunke.helper.script.Script.a.n();
                                                if (v13_5 == null) {
                                                    v6_9 = 0;
                                                } else {
                                                    v6_9 = v22_0;
                                                }
                                                com.yunke.helper.script.util.WechatChattingManager v12_6 = new StringBuilder();
                                                v12_6.append("---发送success状态---");
                                                v12_6.append(v6_9);
                                                com.yunke.util.j.c(v5_22, v12_6.toString());
                                                v12_1 = v22_0;
                                            } else {
                                                v1_1.a = v15_9;
                                                v1_1.b = v14_5;
                                                v1_1.c = v13_9;
                                                v1_1.d = v11_6;
                                                v1_1.e = v4_8;
                                                v1_1.i = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                    Object v0_27 = com.yunke.rpa.api.By.a.q("TextView").n0("从本地文件选择");
                                                    v1_1.a = v15_9;
                                                    v1_1.b = v14_5;
                                                    v1_1.c = v13_9;
                                                    v1_1.d = v11_6;
                                                    v1_1.e = v4_8;
                                                    v1_1.i = 9;
                                                    v0_5 = v0_27.l0(2000, v1_1);
                                                    if (v0_5 != v3_0) {
                                                        v15_11 = v1_1;
                                                        v1_11 = v11_6;
                                                        v11_7 = v15_9;
                                                        v5_18 = v13_9;
                                                        v6_8 = v14_5;
                                                        Object v0_28 = ((com.yunke.rpa.uni.UiObject) v0_5);
                                                        if (v0_28 == null) {
                                                            long v23 = 2000;
                                                            Object v13_12 = v6_8.g();
                                                            v15_11.a = v11_7;
                                                            v15_11.b = 0;
                                                            v15_11.c = v5_18;
                                                            v15_11.d = v1_11;
                                                            v15_11.e = v4_8;
                                                            v15_11.i = 12;
                                                            int v18_1 = v15_11;
                                                            if (com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v13_12, 0, 0, 0, 0, v18_1, 28, 0) != v3_0) {
                                                                v13_6 = v1_11;
                                                                v14_12 = v5_18;
                                                                v15_9 = v11_7;
                                                                v1_1 = v18_1;
                                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---8888");
                                                                v1_1.a = v15_9;
                                                                v1_1.c = v14_12;
                                                                v1_1.d = v13_6;
                                                                v1_1.e = v4_8;
                                                                v1_1.i = 13;
                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                                                    v0_4 = v13_6;
                                                                    v13_9 = v14_12;
                                                                } else {
                                                                    return v3_0;
                                                                }
                                                            } else {
                                                                return v3_0;
                                                            }
                                                        } else {
                                                            v15_11.a = v11_7;
                                                            v15_11.b = v6_8;
                                                            v15_11.c = v5_18;
                                                            v15_11.d = v1_11;
                                                            v15_11.e = v4_8;
                                                            v15_11.i = 10;
                                                            if (com.yunke.rpa.uni.UiObject.C(v0_28, 0, 1, 0, v15_11, 4, 0) != v3_0) {
                                                                v13_11 = v1_11;
                                                                v14_15 = v5_18;
                                                                v1_1 = v15_11;
                                                                v15_12 = v6_8;
                                                                v1_1.a = v11_7;
                                                                v1_1.b = v15_12;
                                                                v1_1.c = v14_15;
                                                                v1_1.d = v13_11;
                                                                v1_1.e = v4_8;
                                                                v1_1.i = 11;
                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v3_0) {
                                                                    v5_18 = v14_15;
                                                                    v6_8 = v15_12;
                                                                    v15_11 = v1_1;
                                                                    v1_11 = v13_11;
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
                                                    return v3_0;
                                                }
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                }
                            case 3556653:
                                if (v15_3.equals("text")) {
                                    boolean v14_13 = v14_5.f();
                                    v1_1.a = v11_3;
                                    v1_1.b = 0;
                                    v1_1.c = v4_6;
                                    v1_1.d = v0_4;
                                    v1_1.i = 2;
                                    Object v19_0 = v1_1;
                                    Object v1_2 = com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v14_13, 0, 0, 0, 0, v19_0, 30, 0);
                                    if (v1_2 != v3_0) {
                                        v13_3 = v11_3;
                                        v11_2 = v4_6;
                                        v4_1 = v0_4;
                                        v0_5 = v1_2;
                                        v1_1 = v19_0;
                                        v13_5 = ((Boolean) v0_5).booleanValue();
                                        v0_4 = v4_1;
                                        v4_6 = (v11_2 + 1);
                                        v11_3 = v13_3;
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                    v5_11 = v1_1;
                                }
                            case 100313435:
                                if (v15_3.equals("image")) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                    int v6_4 = v22_0;
                                    while(true) {
                                        boolean v14_7 = (v4_6 + v6_4);
                                        if ((v14_7 >= v11_3.size()) || (v6_4 >= 5)) {
                                            break;
                                        }
                                        boolean v14_9 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v11_3.get(v14_7));
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v14_9.h(), "image")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v14_9.h(), "video"))) {
                                            break;
                                        }
                                        v6_4++;
                                    }
                                    v1_1.a = v11_3;
                                    v1_1.b = 0;
                                    v1_1.c = v4_6;
                                    v1_1.d = v0_4;
                                    v1_1.e = v13_5;
                                    v1_1.f = v6_4;
                                    v1_1.i = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(1500, v1_1) != v3_0) {
                                        v14_2 = v4_6;
                                        v4_0 = v6_4;
                                        v15_1 = v11_3;
                                        v11_1 = v13_5;
                                        v13_1 = v0_4;
                                        Object v0_8 = com.yunke.helper.script.Script.a.n();
                                        Object v5_4 = new StringBuilder();
                                        v5_4.append("----photoIndex--");
                                        v5_4.append(v13_1);
                                        v5_4.append("---count--");
                                        v5_4.append(v4_0);
                                        com.yunke.util.j.c(v0_8, v5_4.toString());
                                        v1_1.a = v15_1;
                                        v1_1.c = v14_2;
                                        v1_1.d = v13_1;
                                        v1_1.e = v11_1;
                                        v1_1.f = v4_0;
                                        v1_1.i = 4;
                                        v0_5 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.clickChattingWindow("图片", v1_1);
                                        if (v0_5 != v3_0) {
                                            v11_0 = v13_1;
                                            v13_0 = v14_2;
                                            v14_1 = v15_1;
                                            if (!((Boolean) v0_5).booleanValue()) {
                                                v0_13 = v11_1;
                                                v13_5 = v0_13;
                                                v0_4 = (v4_0 + v11_0);
                                                v4_6 = (v13_0 + v4_0);
                                                v11_3 = v14_1;
                                            } else {
                                                v1_1.a = v14_1;
                                                v1_1.c = v13_0;
                                                v1_1.d = v11_0;
                                                v1_1.e = v4_0;
                                                v1_1.i = 5;
                                                v0_5 = com.yunke.helper.script.util.WeworkScriptUtil.a.j(v11_0, v4_0, v1_1);
                                                if (v0_5 != v3_0) {
                                                    if (v0_5 != null) {
                                                        v0_13 = 0;
                                                    } else {
                                                        v0_13 = v22_0;
                                                    }
                                                } else {
                                                    return v3_0;
                                                }
                                            }
                                        } else {
                                            return v3_0;
                                        }
                                    } else {
                                        return v3_0;
                                    }
                                } else {
                                }
                            case 112202875:
                                if (v15_3.equals("video")) {
                                } else {
                                }
                                break;
                            default:
                        }
                        v4_6++;
                        v1_1 = v5_11;
                    }
                } else {
                    return v3_0;
                }
            case 1:
                String v4_3 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v0_1 = v4_3;
                break;
            case 2:
                v4_1 = v1_1.d;
                v11_2 = v1_1.c;
                v13_3 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_0 = 1;
                break;
            case 3:
                v4_0 = v1_1.f;
                v11_1 = v1_1.e;
                v13_1 = v1_1.d;
                v14_2 = v1_1.c;
                v15_1 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_0 = 1;
                break;
            case 4:
                v4_0 = v1_1.f;
                v11_1 = v1_1.e;
                v13_1 = v1_1.d;
                v14_2 = v1_1.c;
                v15_1 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_0 = 1;
                break;
            case 5:
                v4_0 = v1_1.e;
                v11_0 = v1_1.d;
                v13_0 = v1_1.c;
                v14_1 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_0 = 1;
                break;
            case 6:
                v4_8 = v1_1.e;
                v11_6 = v1_1.d;
                v13_9 = v1_1.c;
                v14_5 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v1_1.b);
                v15_9 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_0 = 1;
                break;
            case 7:
                v4_8 = v1_1.e;
                v11_6 = v1_1.d;
                v13_9 = v1_1.c;
                v14_5 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v1_1.b);
                v15_9 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_0 = 1;
                break;
            case 8:
                v4_8 = v1_1.e;
                v11_6 = v1_1.d;
                v13_9 = v1_1.c;
                v14_5 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v1_1.b);
                v15_9 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_0 = 1;
                break;
            case 9:
                v4_8 = v1_1.e;
                v11_6 = v1_1.d;
                v13_9 = v1_1.c;
                v14_5 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v1_1.b);
                v15_9 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_0 = 1;
                break;
            case 10:
                v4_8 = v1_1.e;
                Object v11_11 = v1_1.d;
                Object v13_14 = v1_1.c;
                boolean v14_19 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v1_1.b);
                com.yunke.helper.script.util.WechatChattingManager v15_16 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v13_11 = v11_11;
                v11_7 = v15_16;
                v15_12 = v14_19;
                v14_15 = v13_14;
                v22_0 = 1;
                break;
            case 11:
                v4_8 = v1_1.e;
                v13_11 = v1_1.d;
                v14_15 = v1_1.c;
                v15_12 = ((com.yunke.helper.provider.ExternalTaskContract$MaterialModel) v1_1.b);
                v11_7 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_0 = 1;
                break;
            case 12:
                v4_8 = v1_1.e;
                v13_6 = v1_1.d;
                v14_12 = v1_1.c;
                v15_9 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_0 = 1;
                break;
            case 13:
                v4_8 = v1_1.e;
                v13_6 = v1_1.d;
                v14_12 = v1_1.c;
                v15_9 = ((java.util.List) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_5);
                v22_0 = 1;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
    }
}
