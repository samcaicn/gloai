package com.yunke.helper.script.wework;
public final class WeworkSendGroupTaskScriptKt {

    public static final Object clickChattingWindow(String p17, kotlin.coroutines.Continuation p18)
    {
        String v1_1;
        if (!(p18 instanceof com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$a)) {
            v1_1 = new com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$a(p18);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$a) p18);
            java.util.List v2_23 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$a) p18).d;
            if ((v2_23 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$a) p18).d = (v2_23 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$a v6 = v1_1;
        java.util.List v2_12;
        java.util.List v2_11;
        com.yunke.helper.utils.WindowConsoleLogUtils v3_4;
        java.util.List v2_26;
        com.yunke.helper.utils.WindowConsoleLogUtils v3_5;
        java.util.List v2_14;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_11;
        java.util.List v2_9;
        String v4_10;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_1 = v6.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                com.yunke.helper.utils.WindowConsoleLogUtils v0_49 = com.yunke.rpa.api.By.a;
                v0_49.F0();
                com.yunke.helper.utils.WindowConsoleLogUtils v0_50 = v0_49.q("android.widget.EditText");
                v2_26 = p17;
                v6.a = p17;
                v6.d = 1;
                v0_1 = v0_50.l0(1000, v6);
                if (v0_1 != v1_2) {
                    com.yunke.helper.utils.WindowConsoleLogUtils v0_51 = v2_26;
                    java.util.List v2_29 = ((com.yunke.rpa.uni.UiObject) v0_1);
                    if (v2_29 == null) {
                    } else {
                        java.util.List v2_30 = v2_29.u0();
                        if (v2_30 == null) {
                        } else {
                            com.yunke.helper.utils.WindowConsoleLogUtils v3_19 = com.yunke.helper.script.Script.a;
                            String v4_22 = v3_19.n();
                            String v5_9 = v2_30.R();
                            java.util.List v7_9 = new StringBuilder();
                            v7_9.append("--parent--");
                            v7_9.append(v5_9);
                            com.yunke.util.j.c(v4_22, v7_9.toString());
                            String v4_23 = com.yunke.rpa.api.By.a;
                            java.util.List v7_1 = v2_30.I(v4_23.q("ImageView"));
                            if (v7_1.isEmpty()) {
                                com.yunke.util.j.c(v3_19.n(), "--clickChattingWindow----1111");
                                java.util.List v2_0 = v2_30.l();
                                String v8_4 = com.yunke.rpa.uni.BySelector.G(v4_23.q("ImageView").h(v2_0.right, (v2_0.top + 30), com.blankj.utilcode.util.g1.i(), (v2_0.bottom + 30)), 0, 1, 0);
                                if (v8_4 != null) {
                                    java.util.List v7_0 = v3_19.n();
                                    int v10_3 = v8_4.size();
                                    StringBuilder v11_2 = new StringBuilder();
                                    v11_2.append("--ivL--");
                                    v11_2.append(v10_3);
                                    com.yunke.util.j.c(v7_0, v11_2.toString());
                                    v7_1 = v8_4;
                                }
                                if (v7_1.isEmpty()) {
                                    java.util.List v2_5 = com.yunke.rpa.uni.BySelector.G(v4_23.q("ImageView").h(v2_0.right, (v2_0.top - 30), com.blankj.utilcode.util.g1.i(), (v2_0.bottom + 30)), 0, 1, 0);
                                    if (v2_5 != null) {
                                        String v4_1 = v3_19.n();
                                        String v5_1 = v2_5.size();
                                        java.util.List v7_3 = new StringBuilder();
                                        v7_3.append("--ivL--222");
                                        v7_3.append(v5_1);
                                        com.yunke.util.j.c(v4_1, v7_3.toString());
                                        v7_1 = v2_5;
                                    }
                                }
                            }
                            if (v7_1.isEmpty()) {
                                com.yunke.util.j.c(v3_19.n(), "---inputMessage---没有找到相册+按钮--");
                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("-没有找到相册+按钮");
                            } else {
                                v2_9 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v7_1));
                                com.yunke.helper.utils.WindowConsoleLogUtils v3_0 = v3_19.n();
                                String v4_2 = v2_9.R();
                                String v5_4 = new StringBuilder();
                                v5_4.append("---inputMessage---33----");
                                v5_4.append(v4_2);
                                com.yunke.util.j.c(v3_0, v5_4.toString());
                                v6.a = v0_51;
                                v6.b = v2_9;
                                v6.d = 2;
                                if (com.yunke.rpa.uni.UiObject.C(v2_9, 0, 1, 0, v6, 4, 0) != v1_2) {
                                    v3_4 = v0_51;
                                    v6.a = v3_4;
                                    v6.b = v2_9;
                                    v6.d = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---444----");
                                        com.yunke.helper.utils.WindowConsoleLogUtils v0_10 = com.yunke.rpa.api.By.a.q("android.widget.GridView");
                                        v6.a = v3_4;
                                        v6.b = v2_9;
                                        v6.d = 4;
                                        v0_1 = v0_10.l0(2000, v6);
                                        if (v0_1 != v1_2) {
                                            int v10_7 = v3_4;
                                            v0_11 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                            if (v0_11 != null) {
                                                v3_5 = v10_7;
                                                v2_14 = v0_11;
                                                if (v2_14 == null) {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---gridView依然是null--");
                                                } else {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils v0_21 = com.yunke.helper.script.Script.a;
                                                    com.yunke.util.j.c(v0_21.n(), "---inputMessage---44");
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, "图片")) {
                                                        com.yunke.util.j.c(v0_21.n(), "---inputMessage---滑动111");
                                                        com.yunke.helper.accessibility.n.q1(v2_14, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                                                        v6.a = v3_5;
                                                        v6.b = v2_14;
                                                        v6.d = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(500, v6) != v1_2) {
                                                            com.yunke.helper.accessibility.n.q1(v2_14, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---滑动222");
                                                            v2_11 = v3_5;
                                                            v6.a = v2_11;
                                                            v6.b = 0;
                                                            v6.d = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v6) != v1_2) {
                                                                com.yunke.helper.utils.WindowConsoleLogUtils v0_35 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("TextView").n0(v2_11), 0, 1, 0);
                                                                if (v0_35 == null) {
                                                                } else {
                                                                    java.util.List v2_18 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v0_35));
                                                                    if (v2_18 == null) {
                                                                    } else {
                                                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---55");
                                                                        v6.a = 0;
                                                                        v6.d = 10;
                                                                        if (com.yunke.rpa.uni.UiObject.C(v2_18, 0, 1, 0, v6, 4, 0) != v1_2) {
                                                                            v6.d = 11;
                                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                            } else {
                                                                                return v1_2;
                                                                            }
                                                                        } else {
                                                                            return v1_2;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                return v1_2;
                                                            }
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    } else {
                                                        com.yunke.helper.accessibility.n.w1(v2_14, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                                                    }
                                                }
                                            } else {
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---inputMessage---gridView == null--");
                                                v6.a = v10_7;
                                                v6.b = 0;
                                                v6.d = 5;
                                                if (com.yunke.rpa.uni.UiObject.C(v2_9, 0, 1, 0, v6, 4, 0) != v1_2) {
                                                    v2_12 = v10_7;
                                                    v6.a = v2_12;
                                                    v6.d = 6;
                                                    v4_10 = 2000;
                                                    if (kotlinx.coroutines.DelayKt.delay(2000, v6) != v1_2) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils v0_20 = com.yunke.rpa.api.By.a.q("android.widget.GridView");
                                                        v6.a = v2_12;
                                                        v6.d = 7;
                                                        v0_1 = v0_20.l0(v4_10, v6);
                                                        if (v0_1 != v1_2) {
                                                            v0_11 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                            v3_5 = v2_12;
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    } else {
                                                        return v1_2;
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
                            }
                        }
                    }
                } else {
                    return v1_2;
                }
            case 1:
                v2_26 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                v2_9 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v3_4 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v2_9 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v3_4 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v2_9 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v3_4 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v2_12 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                v2_12 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v4_10 = 2000;
                break;
            case 7:
                v2_12 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                v2_14 = ((com.yunke.rpa.uni.UiObject) v6.b);
                v3_5 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 9:
                v2_11 = ((String) v6.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public static final Object clickGroupGoToChatting(kotlin.coroutines.Continuation p12)
    {
        String v0_4;
        if (!(p12 instanceof com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$b)) {
            v0_4 = new com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$b(p12);
        } else {
            v0_4 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$b) p12);
            String v1_4 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$b) p12).b;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$b) p12).b = (v1_4 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$b v5 = v0_4;
        Object v12_11 = v5.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.b) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_11);
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----clickGroupGoToChatting--111");
                com.yunke.helper.accessibility.n.k1(500, (com.blankj.utilcode.util.g1.g() + -400), 300, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                v5.b = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v5) != v0_2) {
                    com.yunke.helper.accessibility.n.k1(500, (com.blankj.utilcode.util.g1.g() + -400), 300, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                    v5.b = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v5) != v0_2) {
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----clickGroupGoToChatting--222");
                        Object v12_27 = com.yunke.rpa.api.By.a.q("TextView").n0("进入群聊");
                        v5.b = 3;
                        v12_11 = v12_27.l0(1000, v5);
                        if (v12_11 != v0_2) {
                            String v1_13 = ((com.yunke.rpa.uni.UiObject) v12_11);
                            if (v1_13 == null) {
                                v5.b = 6;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_2) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到进入群聊按钮，返回首页执行下一个群组");
                                    com.yunke.rpa.api.By.a.g(0, 1);
                                    v5.b = 7;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_2) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    } else {
                                        return v0_2;
                                    }
                                } else {
                                    return v0_2;
                                }
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----clickGroupGoToChatting--333");
                                v5.b = 4;
                                if (com.yunke.rpa.uni.UiObject.C(v1_13, 0, 1, 0, v5, 4, 0) != v0_2) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将进入群聊界面");
                                    v5.b = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_2) {
                                    } else {
                                        return v0_2;
                                    }
                                } else {
                                    return v0_2;
                                }
                            }
                        } else {
                            return v0_2;
                        }
                    } else {
                        return v0_2;
                    }
                } else {
                    return v0_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_11);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v12_11);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final Object findGroup(com.yunke.helper.script.entity.WeworkSendGroupEntity p7, kotlin.coroutines.Continuation p8)
    {
        Object v0_3;
        if (!(p8 instanceof com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$c)) {
            v0_3 = new com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$c(p8);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$c) p8);
            long v1_3 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$c) p8).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$c) p8).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$c v4 = v0_3;
        Object v8_1 = v4.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v8_1);
                v4.a = p7;
                v4.c = 1;
                v8_1 = com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v4, 3, 0);
                if (v8_1 != v0_1) {
                    if (((Boolean) v8_1).booleanValue()) {
                        v4.a = p7;
                        v4.c = 2;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v4) != v0_1) {
                            v4.a = p7;
                            v4.c = 3;
                            v8_1 = com.yunke.helper.script.wework.WeworkSendGroupTaskScript.a.a(v4);
                            if (v8_1 != v0_1) {
                                Object v8_8 = ((String) v8_1);
                                if (v8_8 == null) {
                                    v4.a = p7;
                                    v4.c = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(3000, v4) != v0_1) {
                                        v4.a = p7;
                                        v4.c = 5;
                                        if (com.yunke.helper.script.wework.WeworkSendGroupTaskScript.a.b(v4) != v0_1) {
                                            v4.a = 0;
                                            v4.c = 6;
                                            String v7_6 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.getGroup(p7, v4);
                                            if (v7_6 != v0_1) {
                                                return v7_6;
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    return v8_8;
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
            case 1:
                p7 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v4.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 2:
                p7 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v4.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 3:
                p7 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v4.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 4:
                p7 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v4.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 5:
                p7 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v4.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v8_1);
                return v8_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }

    public static final Object getGroup(com.yunke.helper.script.entity.WeworkSendGroupEntity p26, kotlin.coroutines.Continuation p27)
    {
        String v1_1;
        if (!(p27 instanceof com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$d)) {
            v1_1 = new com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$d(p27);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$d) p27);
            StringBuilder v2_4 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$d) p27).h;
            if ((v2_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$d) p27).h = (v2_4 - -2147483648);
            }
        }
        int v3_8;
        Object v10_9;
        long v0_2;
        Object v4_3;
        int v3_19;
        int v3_1;
        com.yunke.rpa.uni.UiObject v13_0;
        int v3_6;
        int v3_2;
        int v16;
        int v3_25;
        int v5_2;
        long v0_48;
        int v3_12;
        Object v4_1;
        int v12_1;
        Object v4_2;
        long v0_1 = v1_1.g;
        StringBuilder v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v11_0 = 2;
        com.yunke.helper.script.Script v14_0 = 1;
        switch (v1_1.h) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_48 = p26;
                v1_1.a = p26;
                v1_1.h = 1;
                if (kotlinx.coroutines.DelayKt.delay(5000, v1_1) != v2_1) {
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "getGroup111111");
                    int v3_38 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView");
                    v1_1.a = v0_48;
                    v1_1.h = 2;
                    int v3_0 = v3_38.l0(5000, v1_1);
                    if (v3_0 != v2_1) {
                        v3_1 = v0_48;
                        v0_1 = v3_0;
                        v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        if (v0_2 != 0) {
                            v4_1 = new kotlin.jvm.internal.Ref$ObjectRef();
                            v4_1.element = "";
                            v5_2 = v3_1;
                            v3_2 = v0_2.p();
                            v12_1 = 0;
                            if (v12_1 >= v3_2) {
                                v1_1.a = v5_2;
                                v1_1.b = v0_2;
                                v1_1.c = v4_1;
                                v1_1.d = 0;
                                v1_1.h = 9;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v2_1) {
                                    v3_6 = v4_1;
                                    v4_2 = v0_2;
                                    long v0_3 = com.yunke.helper.script.Script.a;
                                    long v6_1 = v0_3.n();
                                    String v7_0 = com.yunke.helper.script.wework.WeworkSendGroupTaskScript.a;
                                    String v8_0 = v7_0.d();
                                    int v9_1 = new StringBuilder();
                                    v9_1.append("lastGroupName: ");
                                    v9_1.append(v8_0);
                                    com.yunke.util.j.c(v6_1, v9_1.toString());
                                    long v6_2 = v0_3.n();
                                    String v8_2 = v3_6.element;
                                    int v9_3 = new StringBuilder();
                                    v9_3.append("currentName: ");
                                    v9_3.append(v8_2);
                                    com.yunke.util.j.c(v6_2, v9_3.toString());
                                    if (!android.text.TextUtils.isEmpty(((CharSequence) v3_6.element))) {
                                        v7_0.j(0);
                                        if (!android.text.TextUtils.isEmpty(v7_0.d())) {
                                            com.yunke.util.j.c(v0_3.n(), "当前滑动过，查看是不是到底了");
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_6.element, v7_0.d())) {
                                                com.yunke.util.j.c(v0_3.n(), "正常滑动---");
                                                v7_0.k(((String) v3_6.element));
                                                v1_1.a = v5_2;
                                                v3_8 = 0;
                                                v1_1.b = 0;
                                                v1_1.c = 0;
                                                v1_1.h = 14;
                                                if (com.yunke.helper.script.util.WeworkScriptUtil.a.f0(v4_2, v1_1) != v2_1) {
                                                    v1_1.a = v3_8;
                                                    v1_1.h = 15;
                                                    long v0_10 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.getGroup(v5_2, v1_1);
                                                    if (v0_10 != v2_1) {
                                                        return v0_10;
                                                    } else {
                                                        return v2_1;
                                                    }
                                                } else {
                                                    return v2_1;
                                                }
                                            } else {
                                                com.yunke.util.j.c(v0_3.n(), "无法滑动，到底底部了，结束任务吧.123");
                                                return "任务完成";
                                            }
                                        } else {
                                            v7_0.k(((String) v3_6.element));
                                            com.yunke.util.j.c(v0_3.n(), "没滑动过，去滑动");
                                            v1_1.a = v5_2;
                                            v3_12 = 0;
                                            v1_1.b = 0;
                                            v1_1.c = 0;
                                            v1_1.h = 12;
                                            if (com.yunke.helper.script.util.WeworkScriptUtil.a.f0(v4_2, v1_1) != v2_1) {
                                                v1_1.a = v3_12;
                                                v1_1.h = 13;
                                                long v0_17 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.getGroup(v5_2, v1_1);
                                                if (v0_17 != v2_1) {
                                                    return v0_17;
                                                } else {
                                                    return v2_1;
                                                }
                                            } else {
                                                return v2_1;
                                            }
                                        }
                                    } else {
                                        v7_0.j((v7_0.c() + 1));
                                        int v3_15 = v0_3.n();
                                        long v6_15 = v7_0.c();
                                        String v8_7 = new StringBuilder();
                                        v8_7.append("当前屏未识别到群组名，第");
                                        v8_7.append(v6_15);
                                        v8_7.append("次滑动");
                                        com.yunke.util.j.c(v3_15, v8_7.toString());
                                        if (v7_0.c() < 3) {
                                            v1_1.a = v5_2;
                                            v3_19 = 0;
                                            v1_1.b = 0;
                                            v1_1.c = 0;
                                            v1_1.h = 10;
                                            if (com.yunke.helper.script.util.WeworkScriptUtil.a.f0(v4_2, v1_1) != v2_1) {
                                                v1_1.a = v3_19;
                                                v1_1.h = 11;
                                                long v0_21 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.getGroup(v5_2, v1_1);
                                                if (v0_21 != v2_1) {
                                                    return v0_21;
                                                } else {
                                                    return v2_1;
                                                }
                                            } else {
                                                return v2_1;
                                            }
                                        } else {
                                            long v0_22 = v0_3.n();
                                            String v1_3 = v7_0.c();
                                            StringBuilder v2_3 = new StringBuilder();
                                            v2_3.append("连续");
                                            v2_3.append(v1_3);
                                            v2_3.append("屏未识别到群组，结束任务.456");
                                            com.yunke.util.j.c(v0_22, v2_3.toString());
                                            return "未识别到群组列表，任务结束";
                                        }
                                    }
                                } else {
                                    return v2_1;
                                }
                            } else {
                                v13_0 = v0_2.o(v12_1);
                                if (v13_0 == null) {
                                    v16 = v14_0;
                                } else {
                                    Object v10_4 = v13_0.I(com.yunke.rpa.api.By.a.q("TextView"));
                                    v16 = v14_0;
                                    if (v10_4.size() < v11_0) {
                                    } else {
                                        com.yunke.helper.script.Script v14_2 = com.yunke.helper.script.Script.a;
                                        String v11_1 = v14_2.n();
                                        long v6_20 = v10_4.size();
                                        String v7_2 = new StringBuilder();
                                        v7_2.append("---sendGroup---111--当前是群聊控件--size--");
                                        v7_2.append(v6_20);
                                        com.yunke.util.j.c(v11_1, v7_2.toString());
                                        long v6_22 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.getGroupNameAndGroupContent(v10_4);
                                        String v7_4 = ((String) v6_22.getFirst());
                                        long v6_24 = ((String) v6_22.getSecond());
                                        v4_1.element = v7_4;
                                        Object v10_5 = com.yunke.helper.script.wework.WeworkSendGroupTaskScript.a;
                                        String v11_2 = v10_5.f();
                                        StringBuilder v15_2 = new StringBuilder();
                                        v15_2.append(v7_4);
                                        v15_2.append(v6_24);
                                        if (v11_2.contains(v15_2.toString())) {
                                            com.yunke.util.j.c(v14_2.n(), "---sendPeople当前存在--下一个");
                                        } else {
                                            String v11_4 = v14_2.n();
                                            StringBuilder v15_5 = new StringBuilder();
                                            v15_5.append("groupName=");
                                            v15_5.append(v7_4);
                                            v15_5.append(" groupPeople=");
                                            v15_5.append(v6_24);
                                            com.yunke.util.j.c(v11_4, v15_5.toString());
                                            String v8_12 = v10_5.f();
                                            Object v10_8 = new StringBuilder();
                                            v10_8.append(v7_4);
                                            v10_8.append(v6_24);
                                            v8_12.add(v10_8.toString());
                                            com.yunke.util.j.c(v14_2.n(), "---sendGroup---当前群组没有发送过，去筛选过滤条件");
                                            v1_1.a = v5_2;
                                            v1_1.b = v0_2;
                                            v1_1.c = v4_1;
                                            v1_1.d = v13_0;
                                            v1_1.e = v12_1;
                                            v1_1.f = v3_2;
                                            v1_1.h = 3;
                                            long v6_28 = com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt.isClickGroup(v5_2, v7_4, v1_1);
                                            if (v6_28 != v2_1) {
                                                v10_9 = v4_1;
                                                v4_3 = v0_2;
                                                v0_1 = v6_28;
                                                if (!((Boolean) v0_1).booleanValue()) {
                                                    String v22_0 = v1_1;
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---不满足发送条件--下一个");
                                                    v0_2 = v4_3;
                                                    v4_1 = v10_9;
                                                    v1_1 = v22_0;
                                                } else {
                                                    v1_1.a = v13_0;
                                                    v1_1.b = 0;
                                                    v1_1.c = 0;
                                                    v1_1.d = 0;
                                                    v1_1.h = 4;
                                                    String v22_1 = v1_1;
                                                    com.yunke.rpa.uni.UiObject v18 = v13_0;
                                                    if (com.yunke.rpa.uni.UiObject.C(v18, 0, 1, 0, v22_1, 4, 0) != v2_1) {
                                                        v3_25 = v18;
                                                        v1_1 = v22_1;
                                                        long v0_31 = com.yunke.helper.script.wework.WeworkSendGroupTaskScript.a;
                                                        v0_31.l((v0_31.e() + 1));
                                                        v1_1.a = v3_25;
                                                        v1_1.h = 5;
                                                        if (kotlinx.coroutines.DelayKt.delay(2000, v1_1) != v2_1) {
                                                            long v0_36 = com.yunke.rpa.api.By.a.q("TextView").r0("按条件筛选");
                                                            v1_1.a = v3_25;
                                                            v1_1.h = 6;
                                                            v0_1 = v0_36.l0(1000, v1_1);
                                                            if (v0_1 != v2_1) {
                                                                String v7_5 = v1_1;
                                                                if (((com.yunke.rpa.uni.UiObject) v0_1) == null) {
                                                                    return 0;
                                                                } else {
                                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---sendGroupMessage---当前还在群聊界面，在点一次");
                                                                    v7_5.a = 0;
                                                                    v7_5.h = 7;
                                                                    if (com.yunke.rpa.uni.UiObject.C(v3_25, 0, 1, 0, v7_5, 4, 0) != v2_1) {
                                                                        v1_1 = v7_5;
                                                                        v1_1.h = 8;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v2_1) {
                                                                            return 0;
                                                                        } else {
                                                                            return v2_1;
                                                                        }
                                                                    } else {
                                                                        return v2_1;
                                                                    }
                                                                }
                                                            } else {
                                                                return v2_1;
                                                            }
                                                        } else {
                                                            return v2_1;
                                                        }
                                                    } else {
                                                        return v2_1;
                                                    }
                                                }
                                            } else {
                                                return v2_1;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            return "查找群组列表为空";
                        }
                    } else {
                        return v2_1;
                    }
                } else {
                    return v2_1;
                }
            case 1:
                int v3_33 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_48 = v3_33;
                break;
            case 2:
                v3_1 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                v3_2 = v1_1.f;
                v12_1 = v1_1.e;
                v13_0 = ((com.yunke.rpa.uni.UiObject) v1_1.d);
                v10_9 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v4_3 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v5_2 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v16 = 1;
                break;
            case 4:
                v3_25 = ((com.yunke.rpa.uni.UiObject) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v3_25 = ((com.yunke.rpa.uni.UiObject) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                v3_25 = ((com.yunke.rpa.uni.UiObject) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return 0;
            case 9:
                v3_6 = ((kotlin.jvm.internal.Ref$ObjectRef) v1_1.c);
                v4_2 = ((com.yunke.rpa.uni.UiObject) v1_1.b);
                v5_2 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 10:
                int v3_24 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v5_2 = v3_24;
                v3_19 = 0;
                break;
            case 11:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return v0_1;
            case 12:
                int v3_22 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v5_2 = v3_22;
                v3_12 = 0;
                break;
            case 13:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return v0_1;
            case 14:
                int v3_17 = ((com.yunke.helper.script.entity.WeworkSendGroupEntity) v1_1.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v5_2 = v3_17;
                v3_8 = 0;
                break;
            case 15:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return v0_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v12_1++;
        v14_0 = v16;
        v11_0 = 2;
    }

    private static final kotlin.Pair getGroupNameAndGroupContent(java.util.List p6)
    {
        String v0_1 = ((com.yunke.rpa.uni.UiObject) p6.get(kotlin.collections.CollectionsKt.getLastIndex(p6))).Q0();
        String v6_3 = ((com.yunke.rpa.uni.UiObject) p6.get((kotlin.collections.CollectionsKt.getLastIndex(p6) - 1))).Q0();
        if ((kotlin.text.StringsKt.contains$default(v0_1, "群主", 0, 2, 0)) && (kotlin.text.StringsKt.contains$default(v0_1, "人", 0, 2, 0))) {
            String v5 = v0_1;
            v0_1 = v6_3;
            v6_3 = v5;
        }
        return new kotlin.Pair(v0_1, v6_3);
    }

    public static final Object isClickGroup(com.yunke.helper.script.entity.WeworkSendGroupEntity p6, String p7, kotlin.coroutines.Continuation p8)
    {
        if (p6.getGroups() != null) {
            com.yunke.helper.utils.WindowConsoleLogUtils v8_12 = p6.getGroups();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v8_12);
            if (v8_12.size() > 0) {
                if (p6.getSearchType() != 1) {
                    Boolean v6_7 = p6.getGroups();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_7);
                    Boolean v6_8 = v6_7.iterator();
                    while (v6_8.hasNext()) {
                        if (!kotlin.text.StringsKt.contains$default(p7, ((String) v6_8.next()), 0, 2, 0)) {
                            com.yunke.helper.utils.WindowConsoleLogUtils v8_11 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                            String v4_2 = new StringBuilder();
                            v4_2.append("当前群组：");
                            v4_2.append(p7);
                            v4_2.append(" 不满足模糊条件");
                            v8_11.f(v4_2.toString());
                        } else {
                            Boolean v6_10 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                            com.yunke.helper.utils.WindowConsoleLogUtils v8_14 = new StringBuilder();
                            v8_14.append("选择群组：");
                            v8_14.append(p7);
                            v6_10.f(v8_14.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                        }
                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---sendGroup---发送全部，直接点击");
                        Boolean v6_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        com.yunke.helper.utils.WindowConsoleLogUtils v8_4 = new StringBuilder();
                        v8_4.append("选择群组：");
                        v8_4.append(p7);
                        v6_5.f(v8_4.toString());
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                    Boolean v6_12 = p6.getGroups();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_12);
                    if (!v6_12.contains(p7)) {
                        Boolean v6_15 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        com.yunke.helper.utils.WindowConsoleLogUtils v8_16 = new StringBuilder();
                        v8_16.append("当前群组：");
                        v8_16.append(p7);
                        v8_16.append(" 不满足精准条件");
                        v6_15.f(v8_16.toString());
                    } else {
                        Boolean v6_18 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        com.yunke.helper.utils.WindowConsoleLogUtils v8_1 = new StringBuilder();
                        v8_1.append("选择群组：");
                        v8_1.append(p7);
                        v6_18.f(v8_1.toString());
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        }
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---sendGroup---发送全部，直接点击");
        v6_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        v8_4 = new StringBuilder();
        v8_4.append("选择群组：");
        v8_4.append(p7);
        v6_5.f(v8_4.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public static final String pushResult(String p3, String p4)
    {
        int v2_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "log");
        retrofit2.Call v0_5 = com.yunke.helper.script.Script.a.n();
        com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$pushResult$2 v1_6 = new StringBuilder();
        v1_6.append("---pushResult---");
        v1_6.append(p4);
        com.yunke.util.j.c(v0_5, v1_6.toString());
        retrofit2.Call v0_1 = com.yunke.common.net.d.with();
        com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$pushResult$2 v1_2 = new com.yunke.common.net.request.TaskCompleteBody();
        v1_2.setUserId(com.yunke.common.i.d().getUserId());
        v1_2.setTaskKey(p3);
        v1_2.setNum(com.yunke.helper.script.wework.WeworkSendGroupTaskScript.a.e());
        if (p4.length() != 0) {
            v2_5 = -1;
        } else {
            v2_5 = 3;
        }
        v1_2.setDoStatus(v2_5);
        v0_1.O0(v1_2).enqueue(new com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$pushResult$2(p3));
        return p4;
    }

    public static final Object sendMessage(String p11, kotlin.coroutines.Continuation p12)
    {
        Object v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$e)) {
            v0_3 = new com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$e(p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$e) p12);
            int v1_9 = ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$e) p12).c;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$e) p12).c = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.WeworkSendGroupTaskScriptKt$e v5 = v0_3;
        int v1_4;
        String v12_2 = v5.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v12_2);
                String v12_7 = com.yunke.helper.script.Script.a;
                com.yunke.util.j.c(v12_7.n(), "-----sendMessage---");
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送文本内容");
                if (android.text.TextUtils.isEmpty(p11)) {
                } else {
                    com.yunke.util.j.c(v12_7.n(), "-----sendMessage---111");
                    String v12_10 = com.yunke.rpa.api.By.a.q("android.widget.EditText");
                    v5.a = p11;
                    v5.c = 1;
                    v12_2 = v12_10.l0(2000, v5);
                    if (v12_2 != v0_1) {
                        String v12_11 = ((com.yunke.rpa.uni.UiObject) v12_2);
                        v1_4 = 0;
                        if (v12_11 == null) {
                            if (v1_4 != 0) {
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----sendMessage---333");
                            }
                        } else {
                            int v3_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                            int v4_2 = new StringBuilder();
                            v4_2.append("输入数据：");
                            v4_2.append(p11);
                            v3_5.f(v4_2.toString());
                            v5.a = 0;
                            v5.c = 2;
                            if (v12_11.O0(p11, 0, 1, v5) != v0_1) {
                                com.yunke.helper.ui.windows.Windows.a.d0(0);
                                v5.c = 3;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_1) {
                                    com.yunke.rpa.api.By.a.F0();
                                    v5.c = 4;
                                    if (kotlinx.coroutines.DelayKt.delay(500, v5) != v0_1) {
                                        String v11_1 = com.yunke.rpa.api.By.a.q("Button").n0("发送").w0(1);
                                        v5.c = 5;
                                        v12_2 = v11_1.l0(1500, v5);
                                        if (v12_2 != v0_1) {
                                            int v1_3 = ((com.yunke.rpa.uni.UiObject) v12_2);
                                            if (v1_3 == 0) {
                                                v5.c = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_1) {
                                                    com.yunke.helper.ui.windows.Windows.a.d0(1);
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----sendMessage---222");
                                                    v1_4 = kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v0_1;
                                                }
                                            } else {
                                                v5.c = 6;
                                                if (com.yunke.rpa.uni.UiObject.C(v1_3, 0, 1, 0, v5, 4, 0) != v0_1) {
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
                            } else {
                                return v0_1;
                            }
                        }
                    } else {
                        return v0_1;
                    }
                }
            case 1:
                p11 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v12_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----sendMessage---444");
        return kotlin.Unit.INSTANCE;
    }
}
