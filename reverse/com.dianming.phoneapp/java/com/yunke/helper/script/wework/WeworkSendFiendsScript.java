package com.yunke.helper.script.wework;
public final class WeworkSendFiendsScript {
    public static final com.yunke.helper.script.wework.WeworkSendFiendsScript a = None;
    private static java.util.ArrayList b = None;
    private static java.util.ArrayList c = None;
    private static com.yunke.helper.script.entity.WeworkSendGroupEntity d = None;
    private static int e = 0;
    private static final int f = 3;
    private static String g;
    private static boolean h;
    public static final int i;

    static WeworkSendFiendsScript()
    {
        com.yunke.helper.script.wework.WeworkSendFiendsScript.a = new com.yunke.helper.script.wework.WeworkSendFiendsScript();
        com.yunke.helper.script.wework.WeworkSendFiendsScript.b = new java.util.ArrayList();
        com.yunke.helper.script.wework.WeworkSendFiendsScript.c = new java.util.ArrayList();
        com.yunke.helper.script.wework.WeworkSendFiendsScript.g = "";
        com.yunke.helper.script.wework.WeworkSendFiendsScript.i = 8;
        return;
    }

    private WeworkSendFiendsScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.wework.WeworkSendFiendsScript p0, com.yunke.rpa.uni.UiObject p1, String p2, kotlin.coroutines.Continuation p3)
    {
        return p0.g(p1, p2, p3);
    }

    public static final synthetic Object b(com.yunke.helper.script.wework.WeworkSendFiendsScript p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.h(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.script.wework.WeworkSendFiendsScript p0, com.yunke.rpa.uni.UiObject p1, String p2, String p3, kotlin.jvm.functions.Function1 p4, kotlin.coroutines.Continuation p5)
    {
        return p0.j(p1, p2, p3, p4, p5);
    }

    private final Object g(com.yunke.rpa.uni.UiObject p17, String p18, kotlin.coroutines.Continuation p19)
    {
        String v3_1;
        if (!(p19 instanceof com.yunke.helper.script.wework.WeworkSendFiendsScript$f)) {
            v3_1 = new com.yunke.helper.script.wework.WeworkSendFiendsScript$f(this, p19);
        } else {
            v3_1 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$f) p19);
            String v4_14 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$f) p19).d;
            if ((v4_14 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendFiendsScript$f) p19).d = (v4_14 - -2147483648);
            }
        }
        Boolean v1_2;
        int v13_0;
        Boolean v1_17;
        String v4_17;
        String v4_2;
        String v2_0;
        com.yunke.helper.script.wework.WeworkSendFiendsScript$f v8 = v3_1;
        String v2_2 = v8.b;
        String v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_6 = v8.d;
        if (v4_6 == null) {
            kotlin.ResultKt.throwOnFailure(v2_2);
            if (com.yunke.helper.script.wework.WeworkSendFiendsScript.b.contains(p18)) {
                v2_0 = 0;
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---发送过，下一个");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_0);
            } else {
                String v2_7 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                String v4_8 = new StringBuilder();
                v4_8.append("-当前联系人：");
                v4_8.append(p18);
                v2_7.f(v4_8.toString());
                String v2_9 = com.yunke.helper.script.Script.a.n();
                String v4_11 = new StringBuilder();
                v4_11.append("---当前联系人--");
                v4_11.append(p18);
                com.yunke.util.j.c(v2_9, v4_11.toString());
                com.yunke.helper.script.wework.WeworkSendFiendsScript.b.add(p18);
                v8.a = this;
                v8.d = 1;
                v1_17 = 2;
                v2_0 = 0;
                v13_0 = 1;
                if (com.yunke.rpa.uni.UiObject.C(p17, 0, 1, 0, v8, 4, 0) != v3_2) {
                    v4_17 = this;
                    v8.a = v4_17;
                    v8.d = v1_17;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v3_2) {
                        v1_2 = v4_17;
                        String v4_1 = com.yunke.rpa.api.By.a.q("TextView").n0("发消息");
                        v8.a = v1_2;
                        v8.d = 3;
                        v4_2 = v4_1.l0(2000, v8);
                        if (v4_2 != v3_2) {
                            String v4_3 = ((com.yunke.rpa.uni.UiObject) v4_2);
                            if (v4_3 != null) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---点击发消息按钮");
                                v8.a = v1_2;
                                v8.d = 5;
                                if (com.yunke.rpa.uni.UiObject.C(v4_3, 0, 1, 0, v8, 4, 0) == v3_2) {
                                    return v3_2;
                                }
                            } else {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前联系人没有发消息按钮，返回执行下一个");
                                com.yunke.rpa.api.By.a.g(v2_0, v13_0);
                                v8.a = 0;
                                v8.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v8) != v3_2) {
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_0);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_6 == 1) {
                Boolean v1_19 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v8.a);
                kotlin.ResultKt.throwOnFailure(v2_2);
                v4_17 = v1_19;
                v1_17 = 2;
                v2_0 = 0;
                v13_0 = 1;
            } else {
                if (v4_6 == 2) {
                    v1_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v8.a);
                    kotlin.ResultKt.throwOnFailure(v2_2);
                    v2_0 = 0;
                    v13_0 = 1;
                } else {
                    if (v4_6 == 3) {
                        v1_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v8.a);
                        kotlin.ResultKt.throwOnFailure(v2_2);
                        v4_2 = v2_2;
                        v2_0 = 0;
                        v13_0 = 1;
                    } else {
                        if (v4_6 == 4) {
                            kotlin.ResultKt.throwOnFailure(v2_2);
                            v2_0 = 0;
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_0);
                        } else {
                            if (v4_6 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v2_2);
                                v2_0 = 0;
                                v13_0 = 1;
                            }
                        }
                    }
                }
            }
        }
        com.yunke.helper.script.wework.WeworkSendFiendsScript.e = v2_0;
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_0);
    }

    private final Object h(java.util.List p13, kotlin.coroutines.Continuation p14)
    {
        int v14_0 = p13.size();
        int v1 = 0;
        while (v1 < v14_0) {
            int v4_1;
            int v3_4 = ((com.yunke.rpa.uni.UiObject) p13.get(v1));
            int v4_0 = v3_4.getText();
            if (v4_0 == 0) {
                v4_1 = "";
            } else {
                v4_1 = v4_0.toString();
                if (v4_1 == 0) {
                }
            }
            if (!kotlin.text.StringsKt.contains$default(v4_1, "＠", 0, 2, 0)) {
                v1++;
            } else {
                int v14_2 = v3_4.l().bottom;
                int v3_1 = v3_4.l().top;
                int v4_4 = ((v3_1 + v14_2) / 2);
                int v14_4 = ((v14_2 - v3_1) / 2);
                int v3_2 = p13.size();
                int v8 = 0;
                while (v8 < v3_2) {
                    if (v8 != v1) {
                        String v10_1;
                        int v9_1 = ((com.yunke.rpa.uni.UiObject) p13.get(v8));
                        String v10_0 = v9_1.getText();
                        if (v10_0 == null) {
                            v10_1 = "";
                        } else {
                            v10_1 = v10_0.toString();
                            if (v10_1 == null) {
                            }
                        }
                        if ((!kotlin.text.StringsKt.contains$default(v10_1, "＠", 0, 2, 0)) && (Math.abs((((v9_1.l().top + v9_1.l().bottom) / 2) - v4_4)) <= v14_4)) {
                            return v10_1;
                        }
                    }
                    v8++;
                }
            }
        }
        return "";
    }

    private final Object j(com.yunke.rpa.uni.UiObject p8, String p9, String p10, kotlin.jvm.functions.Function1 p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.script.wework.WeworkSendFiendsScript$g v0_2;
        if (!(p12 instanceof com.yunke.helper.script.wework.WeworkSendFiendsScript$g)) {
            v0_2 = new com.yunke.helper.script.wework.WeworkSendFiendsScript$g(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$g) p12);
            Object v1_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$g) p12).d;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendFiendsScript$g) p12).d = (v1_2 - -2147483648);
            }
        }
        StringBuilder v12_1 = v0_2.b;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.d) {
            case 0:
                String v9_14;
                kotlin.ResultKt.throwOnFailure(v12_1);
                StringBuilder v12_6 = com.yunke.helper.script.Script.a;
                String v2_3 = v12_6.n();
                int v5_1 = new StringBuilder();
                v5_1.append("----errorScrollCount---");
                v5_1.append(com.yunke.helper.script.wework.WeworkSendFiendsScript.e);
                com.yunke.util.j.c(v2_3, v5_1.toString());
                if ((p9.length() <= 0) && (p10.length() <= 0)) {
                    v9_14 = "";
                } else {
                    String v2_8 = new StringBuilder();
                    v2_8.append(p9);
                    v2_8.append("|");
                    v2_8.append(p10);
                    v9_14 = v2_8.toString();
                }
                String v10_7 = v12_6.n();
                String v2_10 = new StringBuilder();
                v2_10.append("windowKey: ");
                v2_10.append(v9_14);
                com.yunke.util.j.c(v10_7, v2_10.toString());
                String v10_8 = v12_6.n();
                String v4_4 = new StringBuilder();
                v4_4.append("lastWindowKey: ");
                v4_4.append(com.yunke.helper.script.wework.WeworkSendFiendsScript.g);
                com.yunke.util.j.c(v10_8, v4_4.toString());
                if (v9_14.length() != 0) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_14, com.yunke.helper.script.wework.WeworkSendFiendsScript.g)) {
                        com.yunke.helper.script.wework.WeworkSendFiendsScript.g = v9_14;
                        com.yunke.helper.script.wework.WeworkSendFiendsScript.e = 0;
                        com.yunke.util.j.c(v12_6.n(), "窗口已变化，继续滑动");
                        v0_2.a = p11;
                        v0_2.d = 5;
                        if (com.yunke.helper.script.util.WeworkScriptUtil.a.f0(p8, v0_2) != v1_1) {
                            v0_2.a = 0;
                            v0_2.d = 6;
                            String v8_3 = p11.invoke(v0_2);
                            if (v8_3 != v1_1) {
                                return v8_3;
                            } else {
                            }
                        } else {
                        }
                    } else {
                        String v9_3 = com.yunke.helper.script.wework.WeworkSendFiendsScript.e;
                        if (v9_3 >= 3) {
                            com.yunke.util.j.c(v12_6.n(), "连续窗口未变化，判断到底，结束任务");
                            return "任务完成";
                        } else {
                            com.yunke.helper.script.wework.WeworkSendFiendsScript.e = (v9_3 + 1);
                            String v9_6 = v12_6.n();
                            StringBuilder v12_3 = new StringBuilder();
                            v12_3.append("窗口未变化，尝试滑动，第");
                            v12_3.append(com.yunke.helper.script.wework.WeworkSendFiendsScript.e);
                            v12_3.append("次");
                            com.yunke.util.j.c(v9_6, v12_3.toString());
                            v0_2.a = p11;
                            v0_2.d = 3;
                            if (com.yunke.helper.script.util.WeworkScriptUtil.a.f0(p8, v0_2) != v1_1) {
                                v0_2.a = 0;
                                v0_2.d = 4;
                                String v8_7 = p11.invoke(v0_2);
                                if (v8_7 != v1_1) {
                                    return v8_7;
                                } else {
                                }
                            } else {
                            }
                        }
                    }
                } else {
                    String v9_8 = com.yunke.helper.script.wework.WeworkSendFiendsScript.e;
                    if (v9_8 >= 3) {
                        com.yunke.util.j.c(v12_6.n(), "窗口无变化且无法识别，结束任务");
                        return "任务完成";
                    } else {
                        com.yunke.helper.script.wework.WeworkSendFiendsScript.e = (v9_8 + 1);
                        String v9_11 = v12_6.n();
                        StringBuilder v12_5 = new StringBuilder();
                        v12_5.append("窗口空白/未识别，尝试滑动，第");
                        v12_5.append(com.yunke.helper.script.wework.WeworkSendFiendsScript.e);
                        v12_5.append("次");
                        com.yunke.util.j.c(v9_11, v12_5.toString());
                        v0_2.a = p11;
                        v0_2.d = 1;
                        if (com.yunke.helper.script.util.WeworkScriptUtil.a.f0(p8, v0_2) != v1_1) {
                            v0_2.a = 0;
                            v0_2.d = 2;
                            String v8_11 = p11.invoke(v0_2);
                            if (v8_11 != v1_1) {
                                return v8_11;
                            } else {
                            }
                        } else {
                        }
                    }
                }
            case 1:
                p11 = ((kotlin.jvm.functions.Function1) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v12_1);
                return v12_1;
            case 3:
                p11 = ((kotlin.jvm.functions.Function1) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v12_1);
                return v12_1;
            case 5:
                p11 = ((kotlin.jvm.functions.Function1) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v12_1);
                return v12_1;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    private final void m(String p19)
    {
        android.app.Application v0_3 = com.yunke.helper.script.Script.a.n();
        android.app.Application v2_3 = new StringBuilder();
        v2_3.append("---postAutoLog---isAuto--");
        v2_3.append(com.yunke.helper.script.wework.WeworkSendFiendsScript.h);
        com.yunke.util.j.c(v0_3, v2_3.toString());
        if (com.yunke.helper.script.wework.WeworkSendFiendsScript.h) {
            android.content.Intent v1_2 = new android.content.Intent();
            v1_2.putExtra("type", 66);
            Class v3_2 = new com.yunke.common.net.entity.PostAutoTaskLogModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v3_2.setType("task_qw_send_customer");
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

    public static synthetic Object q(com.yunke.helper.script.wework.WeworkSendFiendsScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.p(p1, p2, p3);
    }

    public static synthetic Object s(com.yunke.helper.script.wework.WeworkSendFiendsScript p0, com.yunke.common.net.entity.TaskEntity p1, com.yunke.repository.db.table.AppInstanceModel p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.r(p1, p2, p3);
    }

    public final Object d(kotlin.coroutines.Continuation p20)
    {
        String v2_1;
        if (!(p20 instanceof com.yunke.helper.script.wework.WeworkSendFiendsScript$a)) {
            v2_1 = new com.yunke.helper.script.wework.WeworkSendFiendsScript$a(this, p20);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$a) p20);
            Object v3_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$a) p20).i;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendFiendsScript$a) p20).i = (v3_2 - -2147483648);
            }
        }
        Object v12_2;
        int v20_1;
        int v13_1;
        int v11_5;
        int v8_0;
        kotlin.jvm.internal.Ref$ObjectRef v9_1;
        int v4_9;
        kotlin.jvm.internal.Ref$ObjectRef v10_1;
        int v4_11;
        Object v1_3 = v2_1.g;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_5 = 2;
        com.yunke.helper.script.wework.WeworkSendFiendsScript v6_4 = 1;
        switch (v2_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                v2_1.a = this;
                v2_1.i = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v2_1) != v3_1) {
                    v4_11 = this;
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---clickAllFriends--");
                    Object v1_19 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                    v2_1.a = v4_11;
                    v2_1.i = 2;
                    v1_3 = v1_19.l0(4000, v2_1);
                    if (v1_3 != v3_1) {
                        Object v1_20 = ((com.yunke.rpa.uni.UiObject) v1_3);
                        if (v1_20 != null) {
                            int v8_6 = new kotlin.jvm.internal.Ref$ObjectRef();
                            v8_6.element = "";
                            kotlin.jvm.internal.Ref$ObjectRef v10_3 = new kotlin.jvm.internal.Ref$ObjectRef();
                            v10_3.element = "";
                            v13_1 = v1_20;
                            v12_2 = v4_11;
                            v4_9 = v1_20.p();
                            v9_1 = v10_3;
                            v10_1 = v8_6;
                            v8_0 = 0;
                            if (v8_0 >= v4_9) {
                                int v14_6 = ((String) v10_1.element);
                                int v15_4 = ((String) v9_1.element);
                                Object v1_24 = new com.yunke.helper.script.wework.WeworkSendFiendsScript$b(0);
                                v2_1.a = 0;
                                v2_1.b = 0;
                                v2_1.c = 0;
                                v2_1.d = 0;
                                v2_1.i = 7;
                                Object v1_1 = v12_2.j(v13_1, v14_6, v15_4, v1_24, v2_1);
                                if (v1_1 != v3_1) {
                                    return v1_1;
                                } else {
                                    return v3_1;
                                }
                            } else {
                                Object v1_2 = v13_1.o(v8_0);
                                if ((v1_2 == null) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.r(), "android.view.ViewGroup"))) {
                                    v20_1 = v6_4;
                                } else {
                                    int v11_2 = com.yunke.rpa.api.By.a;
                                    int v15_1 = v1_2.I(v11_2.q("TextView"));
                                    v20_1 = v6_4;
                                    if (v15_1.size() < v5_5) {
                                        if (v1_2.N(v11_2.q("TextView").n0("其他外部联系人")) == null) {
                                        } else {
                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---其他外部联系人---");
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备进入其他外部联系人界面");
                                            v2_1.a = 0;
                                            v2_1.b = 0;
                                            v2_1.c = 0;
                                            v2_1.d = 0;
                                            v2_1.i = 4;
                                            if (com.yunke.rpa.uni.UiObject.C(v1_2, 0, 1, 0, v2_1, 4, 0) != v3_1) {
                                                v2_1.i = 5;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                    v2_1.i = 6;
                                                    Object v1_8 = com.yunke.helper.script.wework.WeworkSendFiendsScript.a.d(v2_1);
                                                    if (v1_8 != v3_1) {
                                                        return v1_8;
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
                                        com.yunke.helper.script.wework.WeworkSendFiendsScript v6_3 = com.yunke.helper.script.Script.a.n();
                                        int v11_3 = v15_1.size();
                                        int v14_4 = new StringBuilder();
                                        v14_4.append("---clickAllFriends--index--");
                                        v14_4.append(v8_0);
                                        v14_4.append("-----size--");
                                        v14_4.append(v11_3);
                                        com.yunke.util.j.c(v6_3, v14_4.toString());
                                        String v5_11 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v15_1)).Q0();
                                        if (((CharSequence) v10_1.element).length() == 0) {
                                            v10_1.element = v5_11;
                                        }
                                        v9_1.element = v5_11;
                                        v2_1.a = v12_2;
                                        v2_1.b = v13_1;
                                        v2_1.c = v10_1;
                                        v2_1.d = v9_1;
                                        v2_1.e = v8_0;
                                        v2_1.f = v4_9;
                                        v2_1.i = 3;
                                        v1_3 = com.yunke.helper.script.wework.WeworkSendFiendsScript.a.g(v1_2, v5_11, v2_1);
                                        if (v1_3 != v3_1) {
                                            v11_5 = v13_1;
                                            if (!((Boolean) v1_3).booleanValue()) {
                                                v13_1 = v11_5;
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return v3_1;
                                        }
                                    }
                                }
                            }
                        } else {
                            return "好友列表为空";
                        }
                    } else {
                        return v3_1;
                    }
                } else {
                    return v3_1;
                }
            case 1:
                v4_11 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 2:
                v4_11 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v4_9 = v2_1.f;
                v8_0 = v2_1.e;
                v9_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.d);
                v10_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_1.c);
                v11_5 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                v12_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v20_1 = 1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return v1_3;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_3);
                return v1_3;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v8_0++;
        v6_4 = v20_1;
        v5_5 = 2;
    }

    public final Object e(com.yunke.common.net.entity.TaskEntity p22, kotlin.coroutines.Continuation p23)
    {
        String v2_1;
        if (!(p23 instanceof com.yunke.helper.script.wework.WeworkSendFiendsScript$c)) {
            v2_1 = new com.yunke.helper.script.wework.WeworkSendFiendsScript$c(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$c) p23);
            long v3_17 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$c) p23).e;
            if ((v3_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendFiendsScript$c) p23).e = (v3_17 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.WeworkSendFiendsScript$d v7_0 = v2_1;
        long v3_10;
        long v3_1;
        String v10_0;
        int v6_0;
        int v5_0;
        int v23_1;
        String v4_0;
        long v3_18;
        Object v1_1;
        long v3_5;
        Object v1_5 = v7_0.c;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v11_3 = 1000;
        int v13_1 = 2;
        switch (v7_0.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                Object v1_29 = com.yunke.rpa.api.By.a.R0("标签").m("TextView").w0(1);
                v7_0.a = this;
                v7_0.b = p22;
                v7_0.e = 1;
                Object v1_30 = v1_29.l0(2000, v7_0);
                if (v1_30 != v2_2) {
                    v3_18 = v1_30;
                    v1_1 = p22;
                    v6_0 = this;
                    long v3_21 = ((com.yunke.rpa.uni.UiObject) v3_18);
                    if (v3_21 == 0) {
                        v10_0 = 1;
                        v23_1 = 0;
                        v5_0 = 0;
                        if (v5_0 != 0) {
                            v7_0.a = v6_0;
                            v7_0.b = v1_1;
                            v7_0.e = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v7_0) != v2_2) {
                                v3_5 = v1_1;
                                v4_0 = v6_0;
                                Object v1_4 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v10_0);
                                v7_0.a = v4_0;
                                v7_0.b = v3_5;
                                v7_0.e = 4;
                                v1_5 = v1_4.l0(4000, v7_0);
                                if (v1_5 != v2_2) {
                                    Object v1_6 = ((com.yunke.rpa.uni.UiObject) v1_5);
                                    if (v1_6 != null) {
                                        int v5_5 = new kotlin.jvm.internal.Ref$ObjectRef();
                                        v5_5.element = "";
                                        int v6_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                                        v6_2.element = "";
                                        int v8_1 = v1_6.p();
                                        int v9_1 = v23_1;
                                        while (v9_1 < v8_1) {
                                            long v0_5;
                                            int v22_2;
                                            String v19_1;
                                            String v10_1 = v1_6.o(v9_1);
                                            if (v10_1 == null) {
                                                v22_2 = v1_6;
                                                v19_1 = v4_0;
                                                v0_5 = v11_3;
                                            } else {
                                                String v11_2 = v10_1.I(com.yunke.rpa.api.By.a.q("TextView"));
                                                if (v11_2.size() < v13_1) {
                                                    v22_2 = v1_6;
                                                    v19_1 = v4_0;
                                                } else {
                                                    com.yunke.helper.script.Script v12_1 = com.yunke.helper.script.Script.a;
                                                    int v13_0 = v12_1.n();
                                                    long v0_6 = v11_2.size();
                                                    v22_2 = v1_6;
                                                    Object v1_10 = new StringBuilder();
                                                    v19_1 = v4_0;
                                                    v1_10.append("---clickLabel--index");
                                                    v1_10.append(v9_1);
                                                    v1_10.append("--size--");
                                                    v1_10.append(v0_6);
                                                    com.yunke.util.j.c(v13_0, v1_10.toString());
                                                    long v0_10 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v11_2)).Q0();
                                                    if (((CharSequence) v5_5.element).length() == 0) {
                                                        v5_5.element = v0_10;
                                                    }
                                                    v6_2.element = v0_10;
                                                    if (!com.yunke.helper.script.wework.WeworkSendFiendsScript.c.contains(v0_10)) {
                                                        Object v1_16 = v12_1.n();
                                                        String v4_5 = new StringBuilder();
                                                        v4_5.append("---clickLabel--当前选择标签--");
                                                        v4_5.append(v0_10);
                                                        com.yunke.util.j.c(v1_16, v4_5.toString());
                                                        if (!com.yunke.helper.script.wework.WeworkSendFiendsScript.a.l(v3_5, v0_10)) {
                                                            v0_5 = 1000;
                                                            com.yunke.util.j.c(v12_1.n(), "---clickLabel--当前标签不满足，下一个");
                                                            v9_1++;
                                                            v11_3 = v0_5;
                                                            v4_0 = v19_1;
                                                            v13_1 = 2;
                                                            v1_6 = v22_2;
                                                        } else {
                                                            com.yunke.util.j.c(v12_1.n(), "---clickLabel--点击标签，进入详情界面--");
                                                            v7_0.a = v0_10;
                                                            v7_0.b = 0;
                                                            v7_0.e = 5;
                                                            if (com.yunke.rpa.uni.UiObject.C(v10_1, 0, 1, 0, v7_0, 4, 0) != v2_2) {
                                                                v3_10 = v0_10;
                                                                com.yunke.helper.script.wework.WeworkSendFiendsScript.e = v23_1;
                                                                v7_0.a = v3_10;
                                                                v7_0.e = 6;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v7_0) != v2_2) {
                                                                    return v3_10;
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    }
                                                }
                                                v0_5 = 1000;
                                            }
                                        }
                                        int v22_1 = v1_6;
                                        String v19_0 = v4_0;
                                        int v5_7 = ((String) v5_5.element);
                                        int v6_4 = ((String) v6_2.element);
                                        long v0_4 = new com.yunke.helper.script.wework.WeworkSendFiendsScript$d(v3_5, 0);
                                        v7_0.a = 0;
                                        v7_0.b = 0;
                                        v7_0.e = 7;
                                        v1_5 = v19_0.j(v22_1, v5_7, v6_4, v0_4, v7_0);
                                        if (v1_5 != v2_2) {
                                            Object v1_8 = ((String) v1_5);
                                            if (v1_8 != null) {
                                                return v1_8;
                                            } else {
                                                return "";
                                            }
                                        } else {
                                        }
                                    } else {
                                        return "标签列表为空";
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                            return "找不到标签按钮";
                        }
                    } else {
                        v7_0.a = v6_0;
                        v7_0.b = v1_1;
                        v7_0.e = 2;
                        v10_0 = 1;
                        v23_1 = 0;
                        if (com.yunke.rpa.uni.UiObject.C(v3_21, 0, 1, 0, v7_0, 4, 0) != v2_2) {
                            v3_1 = v1_1;
                            v5_0 = kotlin.Unit.INSTANCE;
                            v1_1 = v3_1;
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                long v3_16 = ((com.yunke.common.net.entity.TaskEntity) v7_0.b);
                v6_0 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v3_18 = v1_5;
                v1_1 = v3_16;
                break;
            case 2:
                v3_1 = ((com.yunke.common.net.entity.TaskEntity) v7_0.b);
                v6_0 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v10_0 = 1;
                v23_1 = 0;
                break;
            case 3:
                v3_5 = ((com.yunke.common.net.entity.TaskEntity) v7_0.b);
                v6_0 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v10_0 = 1;
                v23_1 = 0;
                break;
            case 4:
                v3_5 = ((com.yunke.common.net.entity.TaskEntity) v7_0.b);
                v4_0 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v23_1 = 0;
                break;
            case 5:
                v3_10 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v23_1 = 0;
                break;
            case 6:
                String v2_5 = ((String) v7_0.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                return v2_5;
            case 7:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object f(kotlin.coroutines.Continuation p18)
    {
        String v2_1;
        if (!(p18 instanceof com.yunke.helper.script.wework.WeworkSendFiendsScript$e)) {
            v2_1 = new com.yunke.helper.script.wework.WeworkSendFiendsScript$e(this, p18);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$e) p18);
            Object v3_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$e) p18).i;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendFiendsScript$e) p18).i = (v3_2 - -2147483648);
            }
        }
        Object v1_17;
        com.yunke.helper.script.wework.WeworkSendFiendsScript v4_4;
        java.util.List v10_0;
        int v9_0;
        com.yunke.helper.script.wework.WeworkSendFiendsScript v4_0;
        boolean v13_0;
        java.util.List v10_1;
        int v9_1;
        com.yunke.helper.script.wework.WeworkSendFiendsScript v4_1;
        java.util.List v10_2;
        com.yunke.helper.script.wework.WeworkSendFiendsScript v4_2;
        com.yunke.helper.script.wework.WeworkSendFiendsScript v5_0;
        Object v12_4;
        String v11_3;
        Object v1_5 = v2_1.g;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wework.WeworkSendFiendsScript v5_1 = 2;
        String v6_4 = 0;
        switch (v2_1.i) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v2_1.a = this;
                v2_1.i = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                    v4_4 = this;
                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "准备选择好友");
                    Object v1_30 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1);
                    v2_1.a = v4_4;
                    v2_1.i = 2;
                    v1_5 = v1_30.l0(4000, v2_1);
                    if (v1_5 != v3_1) {
                        v1_17 = ((com.yunke.rpa.uni.UiObject) v1_5);
                        if (v1_17 != null) {
                            v9_1 = v1_17.p();
                            v10_2 = 0;
                            if (v10_2 >= v9_1) {
                                v2_1.a = v4_4;
                                v2_1.b = v1_17;
                                v2_1.i = 6;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                    v5_0 = v4_4;
                                    v4_0 = v1_17;
                                    v2_1.a = v5_0;
                                    v2_1.b = 0;
                                    v2_1.i = 7;
                                    if (com.yunke.helper.script.util.WeworkScriptUtil.a.f0(v4_0, v2_1) != v3_1) {
                                        v4_1 = v5_0;
                                        v2_1.a = 0;
                                        v2_1.i = 8;
                                        Object v1_4 = v4_1.f(v2_1);
                                        if (v1_4 != v3_1) {
                                            return v1_4;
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
                                v13_0 = v1_17.o(v10_2);
                                if (!v13_0) {
                                } else {
                                    int v14_0 = v13_0.r();
                                    if (v14_0 == 0) {
                                        v14_0 = "";
                                    }
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_0, "android.widget.TextView")) {
                                        String v11_2 = v13_0.I(com.yunke.rpa.api.By.a.q("TextView"));
                                        if (v11_2.size() < v5_1) {
                                        } else {
                                            v2_1.a = v4_4;
                                            v2_1.b = v1_17;
                                            v2_1.c = v13_0;
                                            v2_1.d = v11_2;
                                            v2_1.e = v10_2;
                                            v2_1.f = v9_1;
                                            v2_1.i = 4;
                                            Object v12_3 = com.yunke.helper.script.wework.WeworkSendFiendsScript.a.h(v11_2, v2_1);
                                            if (v12_3 != v3_1) {
                                                v12_4 = v1_17;
                                                v1_5 = v12_3;
                                                v11_3 = v4_4;
                                                v4_2 = v9_1;
                                                v9_0 = v10_2;
                                                v10_0 = v11_2;
                                                Object v1_6 = ((String) v1_5);
                                                if (android.text.TextUtils.isEmpty(v1_6)) {
                                                    Object v1_10;
                                                    Object v1_9 = ((com.yunke.rpa.uni.UiObject) v10_0.get(v6_4)).u0();
                                                    if (v1_9 == null) {
                                                        v1_10 = 0;
                                                    } else {
                                                        v1_10 = v1_9.r();
                                                    }
                                                    Object v1_12 = (kotlin.jvm.internal.Intrinsics.areEqual(v1_10, "android.view.ViewGroup") ^ 1);
                                                    int v14_6 = com.yunke.helper.script.Script.a.n();
                                                    String v15_1 = v10_0.size();
                                                    com.yunke.helper.script.wework.WeworkSendFiendsScript v5_3 = new StringBuilder();
                                                    v5_3.append("---clickLabelFriend--index");
                                                    v5_3.append(v9_0);
                                                    v5_3.append("--size--");
                                                    v5_3.append(v15_1);
                                                    v5_3.append("---nameIndex--");
                                                    v5_3.append(v1_12);
                                                    com.yunke.util.j.c(v14_6, v5_3.toString());
                                                    v1_6 = ((com.yunke.rpa.uni.UiObject) v10_0.get(v1_12)).Q0();
                                                }
                                                v2_1.a = v11_3;
                                                v2_1.b = v12_4;
                                                v2_1.c = 0;
                                                v2_1.d = 0;
                                                v2_1.e = v9_0;
                                                v2_1.f = v4_2;
                                                v2_1.i = 5;
                                                v1_5 = com.yunke.helper.script.wework.WeworkSendFiendsScript.a.g(v13_0, v1_6, v2_1);
                                                if (v1_5 != v3_1) {
                                                    v10_1 = v12_4;
                                                    if (!((Boolean) v1_5).booleanValue()) {
                                                        v1_17 = v10_1;
                                                        v10_2 = v9_0;
                                                        v9_1 = v4_2;
                                                        v4_4 = v11_3;
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return v3_1;
                                                }
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    } else {
                                        boolean v13_1 = v13_0.Q0();
                                        if ((!kotlin.text.StringsKt.startsWith$default(v13_1, "共", v6_4, v5_1, 0)) || (!kotlin.text.StringsKt.contains$default(v13_1, "个", v6_4, v5_1, 0))) {
                                        } else {
                                            com.yunke.rpa.api.By.a.g(v6_4, 1);
                                            v2_1.a = 0;
                                            v2_1.b = 0;
                                            v2_1.i = 3;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                                return "任务完成";
                                            } else {
                                                return v3_1;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            return "标签好友列表为空";
                        }
                    } else {
                        return v3_1;
                    }
                } else {
                    return v3_1;
                }
            case 1:
                v4_4 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 2:
                v4_4 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return "任务完成";
            case 4:
                v4_2 = v2_1.f;
                v9_0 = v2_1.e;
                v10_0 = ((java.util.List) v2_1.d);
                String v11_6 = ((com.yunke.rpa.uni.UiObject) v2_1.c);
                v12_4 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                boolean v13_4 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v13_0 = v11_6;
                v11_3 = v13_4;
                break;
            case 5:
                v4_2 = v2_1.f;
                v9_0 = v2_1.e;
                v10_1 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                v11_3 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 6:
                v4_0 = ((com.yunke.rpa.uni.UiObject) v2_1.b);
                v5_0 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 7:
                v4_1 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_5);
                return v1_5;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        v10_2++;
        v5_1 = 2;
        v6_4 = 0;
    }

    public final com.yunke.helper.script.entity.WeworkSendGroupEntity i(com.yunke.common.net.entity.TaskEntity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskData");
        com.yunke.helper.script.entity.WeworkSendGroupEntity v0_2 = new com.yunke.helper.script.entity.WeworkSendGroupEntity();
        String v1_9 = p9.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "taskData.taskKey");
        v0_2.setTaskKey(v1_9);
        if (!p9.isPhraserySource()) {
            StringBuilder v2_2 = 0;
            if (!p9.isMaterialSource()) {
                String v1_6;
                String v1_5 = p9.getType();
                if ((v1_5 == 1) || ((v1_5 == 2) || (v1_5 == 3))) {
                    v1_6 = p9.getContent();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "taskData.content");
                } else {
                    if (v1_5 == 4) {
                        v1_6 = p9.getUrlContent();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "taskData.urlContent");
                    } else {
                        v1_6 = p9.getContent();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "taskData.content");
                    }
                }
                v0_2.setMessage(v1_6);
                v0_2.setMaterialType(p9.getType());
                String v1_8 = p9.getType();
                if (v1_8 == 2) {
                    v2_2 = p9.getPics().size();
                } else {
                    if (v1_8 == 3) {
                        v2_2 = 1;
                    }
                }
                v0_2.setMaterialCount(v2_2);
            } else {
                String v1_11 = com.yunke.helper.script.Script.a.n();
                String v4_3 = p9.getMaterial().getMsgs();
                if ((v4_3 == null) || (v4_3.isEmpty())) {
                    v2_2 = 1;
                }
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("---taskData.material.msgs--");
                v3_3.append(v2_2);
                com.yunke.util.j.c(v1_11, v3_3.toString());
                String v1_13 = p9.getMaterial().getMsgs();
                if ((v1_13 != null) && (!v1_13.isEmpty())) {
                    v0_2.setMsgs(p9.getMaterial().getMsgs());
                } else {
                    int v9_7 = p9.getMaterial().getDesc();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "taskData.material.desc");
                    v0_2.setMessage(v9_7);
                }
                v0_2.setMaterialType(6);
            }
        } else {
            v0_2.setMsgs(p9.getPhrasery().getMsgs());
            v0_2.setMaterialType(7);
        }
        int v9_2 = com.yunke.helper.script.Script.a.n();
        String v1_2 = com.yunke.util.GsonUtils.a.d(v0_2);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("---wwModel--");
        v2_1.append(v1_2);
        com.yunke.util.j.c(v9_2, v2_1.toString());
        return v0_2;
    }

    public final void k(com.yunke.common.net.entity.TaskEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        String v0_4 = new java.util.ArrayList();
        com.yunke.helper.script.wework.WeworkSendFiendsScript.b = v0_4;
        v0_4.clear();
        String v0_6 = new java.util.ArrayList();
        com.yunke.helper.script.wework.WeworkSendFiendsScript.c = v0_6;
        v0_6.clear();
        com.yunke.helper.script.wework.WeworkSendFiendsScript.e = 0;
        com.yunke.helper.script.wework.WeworkSendFiendsScript.g = "";
        com.yunke.helper.script.wework.WeworkSendFiendsScript.d = this.i(p2);
        return;
    }

    public final boolean l(com.yunke.common.net.entity.TaskEntity p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "entity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "labelName");
        int v1_3 = p8.getCondition();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "entity.condition");
        boolean v0_2 = kotlin.collections.CollectionsKt.toList(kotlin.text.StringsKt.split$default(v1_3, new String[] {","}), 0, 0, 6, 0));
        int v1_1 = com.yunke.helper.script.Script.a.n();
        int v2_2 = new StringBuilder();
        v2_2.append("---split--");
        v2_2.append(v0_2);
        com.yunke.util.j.c(v1_1, v2_2.toString());
        if (p8.getSearchType() != 2) {
            return v0_2.contains(p9);
        } else {
            int v8_3 = v0_2.iterator();
            while (v8_3.hasNext()) {
                if (kotlin.text.StringsKt.contains$default(p9, ((String) v8_3.next()), 0, 2, 0)) {
                    return 1;
                }
            }
            return 0;
        }
    }

    public final String n(String p6, String p7)
    {
        String v2_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "taskKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "log");
        retrofit2.Call v0_2 = com.yunke.helper.script.Script.a;
        com.yunke.helper.script.wework.WeworkSendFiendsScript$pushResult$1 v1_4 = v0_2.n();
        String v2_11 = com.yunke.helper.script.wework.WeworkSendFiendsScript.b.size();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---pushResult---");
        v3_1.append(p7);
        v3_1.append("----sendPeople.size--");
        v3_1.append(v2_11);
        com.yunke.util.j.c(v1_4, v3_1.toString());
        com.yunke.helper.script.wework.WeworkSendFiendsScript$pushResult$1 v1_1 = new com.yunke.common.net.request.TaskCompleteBody();
        v1_1.setUserId(com.yunke.common.i.d().getUserId());
        v1_1.setTaskKey(p6);
        v1_1.setNum(com.yunke.helper.script.wework.WeworkSendFiendsScript.b.size());
        if (p7.length() != 0) {
            v2_6 = -1;
        } else {
            v2_6 = 3;
        }
        v1_1.setDoStatus(v2_6);
        retrofit2.Call v0_3 = v0_2.n();
        String v2_8 = com.yunke.util.GsonUtils.a.d(v1_1);
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append("---pushResult---上传的body---");
        v3_3.append(v2_8);
        com.yunke.util.j.c(v0_3, v3_3.toString());
        com.yunke.common.net.d.with().O0(v1_1).enqueue(new com.yunke.helper.script.wework.WeworkSendFiendsScript$pushResult$1(p6));
        return p7;
    }

    public final Object o(com.yunke.common.net.entity.TaskEntity p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.script.wework.WeworkSendFiendsScript$h v0_2;
        if (!(p14 instanceof com.yunke.helper.script.wework.WeworkSendFiendsScript$h)) {
            v0_2 = new com.yunke.helper.script.wework.WeworkSendFiendsScript$h(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$h) p14);
            Object v1_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$h) p14).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendFiendsScript$h) p14).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.common.net.entity.TaskEntity v2_3;
        com.yunke.common.net.entity.TaskEntity v13_11;
        com.yunke.common.net.entity.TaskEntity v13_6;
        com.yunke.helper.script.wework.WeworkSendFiendsScript v6_2;
        Object v14_3 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.common.net.entity.TaskEntity v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_3);
            Object v14_7 = new kotlin.jvm.internal.Ref$ObjectRef();
            v14_7.element = "";
            v0_2.a = this;
            v0_2.b = p13;
            v0_2.c = v14_7;
            v0_2.f = 1;
            com.yunke.common.net.entity.TaskEntity v2_2 = this.e(p13, v0_2);
            if (v2_2 != v1_1) {
                v2_3 = p13;
                v13_11 = v14_7;
                v14_3 = v2_2;
                v6_2 = this;
                Object v14_8 = ((String) v14_3);
                String v9_1 = com.yunke.helper.script.Script.a.n();
                StringBuilder v10_1 = new StringBuilder();
                v10_1.append("---clickLabel结果--");
                v10_1.append(v14_8);
                com.yunke.util.j.c(v9_1, v10_1.toString());
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_8, "任务完成")) {
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v14_8, "找不到标签按钮")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v14_8, "标签列表为空"))) {
                        v13_11.element = v14_8;
                        Object v14_10 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                        String v9_7 = v13_11.element;
                        StringBuilder v10_4 = new StringBuilder();
                        v10_4.append("当前选择的标签：");
                        v10_4.append(v9_7);
                        v14_10.f(v10_4.toString());
                        v0_2.a = v2_3;
                        v0_2.b = v13_11;
                        v0_2.c = 0;
                        v0_2.f = 2;
                        v14_3 = v6_2.f(v0_2);
                        if (v14_3 != v1_1) {
                            Object v14_11 = ((String) v14_3);
                            if (v14_11 == null) {
                                return 0;
                            } else {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_11, "任务完成")) {
                                    return v14_11;
                                } else {
                                    com.yunke.helper.script.wework.WeworkSendFiendsScript.c.add(v13_11.element);
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "---当前标签好友选择完毕了，直接下一轮标签");
                                    v0_2.a = v2_3;
                                    v0_2.b = 0;
                                    v0_2.f = 3;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                        v13_6 = v2_3;
                                        v0_2.a = 0;
                                        v0_2.f = 4;
                                        com.yunke.common.net.entity.TaskEntity v13_8 = com.yunke.helper.script.wework.WeworkSendFiendsScript.a.o(v13_6, v0_2);
                                        if (v13_8 != v1_1) {
                                            return v13_8;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        return "任务完成";
                    }
                } else {
                    return "任务完成";
                }
            }
        } else {
            if (v2_0 == 1) {
                v13_11 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_2.c);
                v2_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v6_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v14_3);
            } else {
                if (v2_0 == 2) {
                    v13_11 = ((kotlin.jvm.internal.Ref$ObjectRef) v0_2.b);
                    v2_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v14_3);
                } else {
                    if (v2_0 == 3) {
                        v13_6 = ((com.yunke.common.net.entity.TaskEntity) v0_2.a);
                        kotlin.ResultKt.throwOnFailure(v14_3);
                    } else {
                        if (v2_0 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v14_3);
                            return v14_3;
                        }
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object p(com.yunke.common.net.entity.TaskEntity p9, com.yunke.repository.db.table.AppInstanceModel p10, kotlin.coroutines.Continuation p11)
    {
        com.yunke.helper.script.wework.WeworkSendFiendsScript$i v0_2;
        if (!(p11 instanceof com.yunke.helper.script.wework.WeworkSendFiendsScript$i)) {
            v0_2 = new com.yunke.helper.script.wework.WeworkSendFiendsScript$i(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$i) p11);
            Object v1_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$i) p11).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendFiendsScript$i) p11).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.common.net.entity.TaskEntity v9_8;
        com.yunke.helper.script.wework.WeworkSendFiendsScript v2_2;
        boolean v10_3;
        Object v11_3 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_3);
                v0_2.a = this;
                v0_2.b = p9;
                v0_2.c = p10;
                v0_2.f = 1;
                v11_3 = com.yunke.helper.script.util.WeworkScriptUtil.a.b0(p10, v0_2);
                if (v11_3 != v1_1) {
                    v2_2 = this;
                    if (((Boolean) v11_3).booleanValue()) {
                        v0_2.a = v2_2;
                        v0_2.b = p9;
                        v0_2.c = p10;
                        v0_2.f = 2;
                        v11_3 = com.yunke.helper.script.util.WeworkScriptUtil.a.N(v0_2);
                        if (v11_3 != v1_1) {
                            v10_3 = p9;
                            v9_8 = p10;
                            Object v11_21 = ((String) v11_3);
                            if (v11_21 == null) {
                                Object v11_22 = v10_3.getCondition();
                                if ((v11_22 != null) && (v11_22.length() != 0)) {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送标签好友");
                                    v0_2.a = v2_2;
                                    v0_2.b = v10_3;
                                    v0_2.c = v9_8;
                                    v0_2.f = 4;
                                    v11_3 = v2_2.o(v10_3, v0_2);
                                    if (v11_3 != v1_1) {
                                        Object v11_4 = ((String) v11_3);
                                        if (v11_4 == null) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发消息");
                                            if (com.yunke.helper.script.wework.WeworkSendFiendsScript.d == null) {
                                                v0_2.a = v2_2;
                                                v0_2.b = v10_3;
                                                v0_2.c = v9_8;
                                                v0_2.f = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                                    v0_2.a = 0;
                                                    v0_2.b = 0;
                                                    v0_2.c = 0;
                                                    v0_2.f = 7;
                                                    com.yunke.common.net.entity.TaskEntity v9_2 = v2_2.p(v10_3, v9_8, v0_2);
                                                    if (v9_2 != v1_1) {
                                                        return v9_2;
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                                com.yunke.helper.script.entity.WeworkSendGroupEntity v3_1 = com.yunke.helper.script.wework.WeworkSendFiendsScript.d;
                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
                                                v0_2.a = v2_2;
                                                v0_2.b = v10_3;
                                                v0_2.c = v9_8;
                                                v0_2.f = 5;
                                                if (com.yunke.helper.script.util.WeworkScriptUtil.a.O(v3_1, v0_2) != v1_1) {
                                                } else {
                                                }
                                            }
                                        } else {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_4, "任务完成")) {
                                                return v11_4;
                                            } else {
                                                return 0;
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备发送所有好友");
                                    v0_2.a = v2_2;
                                    v0_2.b = v10_3;
                                    v0_2.c = v9_8;
                                    v0_2.f = 3;
                                    v11_3 = v2_2.d(v0_2);
                                    if (v11_3 != v1_1) {
                                        Object v11_8 = ((String) v11_3);
                                        if (v11_8 == null) {
                                        } else {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_8, "任务完成")) {
                                                return v11_8;
                                            } else {
                                                return 0;
                                            }
                                        }
                                    } else {
                                    }
                                }
                            } else {
                                return v11_21;
                            }
                        } else {
                        }
                    } else {
                        return "未找到企业微信主界面";
                    }
                } else {
                }
            case 1:
                p10 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                p9 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                break;
            case 2:
                v9_8 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v10_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                break;
            case 3:
                v9_8 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v10_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                break;
            case 4:
                v9_8 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v10_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                break;
            case 5:
                v9_8 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v10_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                break;
            case 6:
                v9_8 = ((com.yunke.repository.db.table.AppInstanceModel) v0_2.c);
                v10_3 = ((com.yunke.common.net.entity.TaskEntity) v0_2.b);
                v2_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v11_3);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v11_3);
                return v11_3;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }

    public final Object r(com.yunke.common.net.entity.TaskEntity p11, com.yunke.repository.db.table.AppInstanceModel p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.common.net.entity.AppTaskHistoryModel v0_8;
        if (!(p13 instanceof com.yunke.helper.script.wework.WeworkSendFiendsScript$j)) {
            v0_8 = new com.yunke.helper.script.wework.WeworkSendFiendsScript$j(this, p13);
        } else {
            v0_8 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$j) p13);
            String v1_7 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript$j) p13).f;
            if ((v1_7 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.WeworkSendFiendsScript$j) p13).f = (v1_7 - -2147483648);
            }
        }
        void v12_2;
        java.util.ArrayList v13_1;
        com.yunke.helper.script.wework.WeworkSendFiendsScript v2_1;
        java.util.ArrayList v13_2 = v0_8.d;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wework.WeworkSendFiendsScript v2_3 = v0_8.f;
        int v5 = 1;
        if (v2_3 == null) {
            kotlin.ResultKt.throwOnFailure(v13_2);
            java.util.ArrayList v13_7 = com.yunke.helper.script.Script.a;
            com.yunke.helper.script.wework.WeworkSendFiendsScript v2_9 = v13_7.n();
            StringBuilder v7_1 = com.yunke.util.GsonUtils.a.d(p11);
            String v8_1 = new StringBuilder();
            v8_1.append("---startTask---");
            v8_1.append(v7_1);
            com.yunke.util.j.c(v2_9, v8_1.toString());
            com.yunke.helper.script.wework.WeworkSendFiendsScript.h = com.yunke.util.TaskAutoManager.a.k();
            this.k(p11);
            com.yunke.helper.script.wework.WeworkSendFiendsScript v2_12 = p11.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_12, "entity.taskKey");
            if (v2_12.length() != 0) {
                if (com.blankj.utilcode.util.h.R("com.tencent.wework")) {
                    StringBuilder v7_3 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "mContext");
                    com.yunke.helper.script.wework.WeworkSendFiendsScript v2_18 = com.yunke.helper.utils.AppUtils.a.k(v7_3);
                    java.util.ArrayList v13_8 = v13_7.n();
                    StringBuilder v7_5 = new StringBuilder();
                    v7_5.append("已装版本：企业微信V");
                    v7_5.append(v2_18);
                    com.yunke.util.j.a(v13_8, v7_5.toString());
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("启动企业微信中...");
                    if (p12 == 0) {
                        v13_1 = p12;
                        v12_2 = this;
                        v0_8.a = v12_2;
                        v0_8.b = p11;
                        v0_8.c = 0;
                        v0_8.f = 2;
                        v13_2 = v12_2.p(p11, v13_1, v0_8);
                        if (v13_2 == v1_3) {
                            return v1_3;
                        }
                    } else {
                        java.util.ArrayList v13_11 = kotlinx.coroutines.Dispatchers.getMain();
                        com.yunke.helper.script.wework.WeworkSendFiendsScript v2_22 = new com.yunke.helper.script.wework.WeworkSendFiendsScript$k(p12, 0);
                        v0_8.a = this;
                        v0_8.b = p11;
                        v0_8.c = p12;
                        v0_8.f = 1;
                        if (kotlinx.coroutines.BuildersKt.withContext(v13_11, v2_22, v0_8) != v1_3) {
                            v2_1 = this;
                            v13_1 = p12;
                            v12_2 = v2_1;
                        }
                    }
                } else {
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().g("未安装企业微信");
                    String v11_7 = p11.getTaskKey();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_7, "entity.taskKey");
                    return this.n(v11_7, "未安装企业微信");
                }
            } else {
                return "任务对象异常";
            }
        } else {
            if (v2_3 == 1) {
                p12 = ((com.yunke.repository.db.table.AppInstanceModel) v0_8.c);
                p11 = ((com.yunke.common.net.entity.TaskEntity) v0_8.b);
                v2_1 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v0_8.a);
                kotlin.ResultKt.throwOnFailure(v13_2);
            } else {
                if (v2_3 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p11 = ((com.yunke.common.net.entity.TaskEntity) v0_8.b);
                    v12_2 = ((com.yunke.helper.script.wework.WeworkSendFiendsScript) v0_8.a);
                    kotlin.ResultKt.throwOnFailure(v13_2);
                }
            }
        }
        java.util.ArrayList v13_3 = ((String) v13_2);
        if (v13_3 != null) {
            com.yunke.common.net.entity.AppTaskHistoryModel v0_2 = com.yunke.helper.script.Script.a.n();
            String v1_2 = new StringBuilder();
            v1_2.append("----startSendFriends---");
            v1_2.append(v13_3);
            com.yunke.util.j.c(v0_2, v1_2.toString());
            String v1_5 = p11.getTaskKey();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "entity.taskKey");
            com.yunke.helper.script.wework.WeworkSendFiendsScript.a.n(v1_5, v13_3);
        }
        com.yunke.common.net.entity.AppTaskHistoryModel v0_4 = p11.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "entity.taskKey");
        v12_2.n(v0_4, "");
        com.yunke.common.net.entity.AppTaskHistoryModel v0_6 = new com.yunke.common.net.entity.AppTaskHistoryModel();
        v0_6.setType("302");
        v0_6.setCount(com.yunke.helper.script.wework.WeworkSendFiendsScript.b.size());
        com.yunke.helper.script.wework.WeworkSendFiendsScript v2_8 = new com.yunke.common.net.entity.AppTaskHistoryInfoModel();
        v2_8.setPlatform(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getWeworkPlatform());
        v2_8.setDevice(com.yunke.common.net.entity.AppTaskHistoryInfoModel.getDeviceStr());
        if (!android.text.TextUtils.isEmpty(v13_3)) {
            v5 = 3;
        }
        v2_8.setStatus(v5);
        v2_8.setContents(new java.util.ArrayList());
        v0_6.setInfo(v2_8);
        com.yunke.helper.task.TaskId.putStatsCountModel(v0_6);
        String v11_6 = p11.getTaskKey();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_6, "entity.taskKey");
        v12_2.m(v11_6);
        return "";
    }
}
