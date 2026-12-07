package com.yunke.helper.script.wework.weworkGroup;
public final class WeworkSendGrowMsgScript {
    public static final com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript a;
    private static java.util.List b;
    private static String c;
    public static final int d;

    static WeworkSendGrowMsgScript()
    {
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript();
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.b = new java.util.ArrayList();
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.c = "";
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.d = 8;
        return;
    }

    private WeworkSendGrowMsgScript()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.j(p1, p2);
    }

    public static final synthetic Object b(com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript p0, java.util.List p1, kotlin.coroutines.Continuation p2)
    {
        return p0.k(p1, p2);
    }

    public static final synthetic Object c(com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l(p1);
    }

    private final Object j(java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        if ((p3 != null) && (!p3.isEmpty())) {
            if (p3.size() >= 2) {
                return kotlin.collections.CollectionsKt.getOrNull(kotlin.collections.CollectionsKt.sortedWith(p3, new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$findRightView$$inlined$sortedByDescending$1()), 1);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object k(java.util.List p11, kotlin.coroutines.Continuation p12)
    {
        if ((p11 != null) && (!p11.isEmpty())) {
            com.yunke.rpa.uni.UiObject v11_1 = kotlin.collections.CollectionsKt.sortedWith(p11, new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$findRightViewSearch$$inlined$sortedByDescending$1());
            if (v11_1.size() != 1) {
                if (v11_1.size() != 2) {
                    int v4_2;
                    com.yunke.rpa.uni.UiObject v12_1 = 0;
                    int v3_1 = ((com.yunke.rpa.uni.UiObject) v11_1.get(1));
                    int v2_2 = ((com.yunke.rpa.uni.UiObject) v11_1.get(0)).l();
                    int v3_2 = v3_1.l();
                    int v5_0 = v2_2.left;
                    int v7_2 = (v3_2.right - v3_2.left);
                    if (((v2_2.right - v5_0) >= v7_2) || ((v2_2.bottom - v2_2.top) >= (v3_2.bottom - v3_2.top))) {
                        v4_2 = 0;
                    } else {
                        v4_2 = 1;
                    }
                    if ((v5_0 < v3_2.centerX()) || (v2_2.top > v3_2.centerY())) {
                        int v5_2 = 0;
                    } else {
                        v5_2 = 1;
                    }
                    if ((Math.abs((v2_2.left - v3_2.right)) <= 50) || (Math.abs((v2_2.centerX() - v3_2.centerX())) <= v7_2)) {
                        v12_1 = 1;
                    }
                    if ((v4_2 == 0) || ((v5_2 == 0) || (v12_1 == null))) {
                        return ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.getOrNull(v11_1, 1));
                    } else {
                        com.yunke.rpa.uni.UiObject v12_6 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.getOrNull(v11_1, 2));
                        if (v12_6 != null) {
                            return v12_6;
                        } else {
                            return ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.getOrNull(v11_1, 1));
                        }
                    }
                } else {
                    return kotlin.collections.CollectionsKt.getOrNull(v11_1, 1);
                }
            } else {
                return kotlin.collections.CollectionsKt.firstOrNull(v11_1);
            }
        } else {
            return 0;
        }
    }

    private final Object l(kotlin.coroutines.Continuation p7)
    {
        String v0_3;
        if (!(p7 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$g)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$g(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$g) p7);
            String v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$g) p7).c;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$g) p7).c = (v1_3 - -2147483648);
            }
        }
        com.yunke.rpa.uni.UiObject v7_1 = v0_3.a;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        StringBuilder v2_0 = v0_3.c;
        if (v2_0 == null) {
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
        com.yunke.rpa.uni.UiObject v7_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(String v3_0), 0, 1, 0);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            String v0_8 = com.yunke.helper.script.Script.a.n();
            String v1_4 = v7_8.size();
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("listSize=");
            v2_3.append(v1_4);
            com.yunke.util.j.a(v0_8, v2_3.toString());
            return ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.last(v7_8));
        } else {
            return 0;
        }
    }

    public static synthetic Object o(com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript p0, String p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "消息";
        }
        return p0.m(p1, p2);
    }

    public final Object d(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$a)) {
            v0_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$a(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$a) p7);
            Object v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$a) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$a) p7).c = (v1_2 - -2147483648);
            }
        }
        kotlin.Unit v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                    kotlin.Unit v7_6 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("当前编辑的内容未发送，确认退出").w0(1);
                    v0_2.c = 2;
                    v7_1 = v7_6.l0(1000, v0_2);
                    if (v7_1 != v1_1) {
                        if (((com.yunke.rpa.uni.UiObject) v7_1) == null) {
                        } else {
                            v0_2.c = 3;
                            if (com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.i("取消", v0_2) != v1_1) {
                                v0_2.c = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                    v0_2.c = 5;
                                    if (com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.i("发送", v0_2) != v1_1) {
                                        v0_2.c = 6;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                                            v0_2.c = 7;
                                            if (com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.i("确认发送", v0_2) != v1_1) {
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
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                    return v1_1;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v7_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v7_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v7_1);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v7_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v7_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v7_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v7_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object e(kotlin.coroutines.Continuation p34)
    {
        String v1_2;
        if (!(p34 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$b)) {
            v1_2 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$b(this, p34);
        } else {
            v1_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$b) p34);
            Object v2_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$b) p34).d;
            if ((v2_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$b) p34).d = (v2_6 - -2147483648);
            }
        }
        Object v2_7;
        String v0_3;
        String v1_3;
        String v4_2;
        Object v2_4;
        StringBuilder v3_7;
        String v0_4 = v1_2.b;
        StringBuilder v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_4 = v1_2.d;
        if (v4_4 == null) {
            kotlin.ResultKt.throwOnFailure(v0_4);
            v1_2.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v1_2) != v3_2) {
                v0_3 = v3_2;
                v1_2.d = 2;
                String v26 = 4;
                String v26_2 = v1_2;
                v2_7 = 3;
                v1_3 = "失败：";
                v3_7 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "按条件筛选的我的客户", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, v26_2, 1998846, 0);
                v4_2 = v26_2;
                if (v3_7 != v0_3) {
                    StringBuilder v3_8 = ((String) v3_7);
                    if ((v3_8 != null) && (v3_8.length() != 0)) {
                        String v0_1 = com.yunke.helper.script.Script.a.n();
                        Object v2_2 = new StringBuilder();
                        v2_2.append(v1_3);
                        v2_2.append(v3_8);
                        com.yunke.util.j.a(v0_1, v2_2.toString());
                        return "按条件筛选的我的客户查询失败";
                    } else {
                        v4_2.a = v3_8;
                        v4_2.d = v2_7;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4_2) != v0_3) {
                            v2_4 = v3_8;
                            v4_2.a = v2_4;
                            v4_2.d = 4;
                            StringBuilder v3_1 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "发送给", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, v4_2, 1998846, 0);
                            if (v3_1 != v0_3) {
                                v0_4 = v3_1;
                            } else {
                                return v0_3;
                            }
                        }
                    }
                }
            } else {
                v0_3 = v3_2;
                return v0_3;
            }
        } else {
            if (v4_4 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_4);
            } else {
                if (v4_4 == 2) {
                    kotlin.ResultKt.throwOnFailure(v0_4);
                    v3_7 = v0_4;
                    v0_3 = v3_2;
                    v4_2 = v1_2;
                    v1_3 = "失败：";
                    v2_7 = 3;
                } else {
                    if (v4_4 == 3) {
                        String v4_1 = ((String) v1_2.a);
                        kotlin.ResultKt.throwOnFailure(v0_4);
                        v0_3 = v3_2;
                        v2_4 = v4_1;
                        v4_2 = v1_2;
                        v1_3 = "失败：";
                    } else {
                        if (v4_4 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            String v1_6 = ((String) v1_2.a);
                            kotlin.ResultKt.throwOnFailure(v0_4);
                            v2_4 = v1_6;
                            v1_3 = "失败：";
                        }
                    }
                }
            }
        }
        String v0_7 = ((String) v0_4);
        if ((v0_7 != null) && (v0_7.length() != 0)) {
            String v0_10 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append(v1_3);
            v3_4.append(v2_4);
            com.yunke.util.j.a(v0_10, v3_4.toString());
            return "发送给查询失败";
        } else {
            return 0;
        }
    }

    public final Object f(kotlin.coroutines.Continuation p30)
    {
        String v1_1;
        if (!(p30 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$c)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$c(this, p30);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$c) p30);
            com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$c) p30).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$c) p30).c = (v2_2 - -2147483648);
            }
        }
        String v0_3;
        String v0_1 = v1_1.a;
        StringBuilder v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v1_1.c;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v1_1.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备选择客户");
                v0_3 = v3_0;
                v1_1.c = 2;
                String v1_3 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "选择客户或客户群", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, v1_1, 1998846, 0);
                if (v1_3 != v0_3) {
                    v0_1 = v1_3;
                } else {
                    return v0_3;
                }
            } else {
                v0_3 = v3_0;
                return v0_3;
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
        String v0_8 = ((String) v0_1);
        if ((v0_8 != null) && (v0_8.length() != 0)) {
            String v1_7 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append("失败：");
            v3_4.append(v0_8);
            com.yunke.util.j.a(v1_7, v3_4.toString());
            return "选择客户或客户群钮查询失败";
        } else {
            return 0;
        }
    }

    public final Object g(kotlin.coroutines.Continuation p30)
    {
        String v1_1;
        if (!(p30 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$d)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$d(this, p30);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$d) p30);
            com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$d) p30).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$d) p30).c = (v2_2 - -2147483648);
            }
        }
        String v0_3;
        String v0_1 = v1_1.a;
        StringBuilder v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v1_1.c;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v1_1.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                v0_3 = v3_0;
                v1_1.c = 2;
                String v1_3 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "发送给客户", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, v1_1, 1998846, 0);
                if (v1_3 != v0_3) {
                    v0_1 = v1_3;
                } else {
                    return v0_3;
                }
            } else {
                v0_3 = v3_0;
                return v0_3;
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
        String v0_6 = ((String) v0_1);
        if ((v0_6 != null) && (v0_6.length() != 0)) {
            String v1_7 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append("失败：");
            v3_4.append(v0_6);
            com.yunke.util.j.a(v1_7, v3_4.toString());
            return "发送给客户查询失败";
        } else {
            return 0;
        }
    }

    public final Object h(String p10, kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$e)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$e(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$e) p11);
            com.yunke.rpa.uni.UiObject v1_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$e) p11).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$e) p11).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$e v5 = v0_3;
        StringBuilder v11_2 = v5.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v1_1 = v5.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            v5.a = p10;
            v5.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_1) {
                StringBuilder v11_5 = com.yunke.rpa.api.By.a.q("TextView");
                com.yunke.rpa.uni.UiObject v1_4 = new StringBuilder();
                v1_4.append(p10);
                v1_4.append("(");
                StringBuilder v11_7 = v11_5.o0(v1_4.toString()).w0(1);
                v5.a = p10;
                v5.d = 2;
                v11_2 = v11_7.l0(3000, v5);
                if (v11_2 != v0_1) {
                    com.yunke.rpa.uni.UiObject v1_8 = ((com.yunke.rpa.uni.UiObject) v11_2);
                    if (v1_8 == null) {
                        StringBuilder v11_9 = new StringBuilder();
                        v11_9.append("未找到");
                        v11_9.append(p10);
                        v11_9.append("按钮");
                        return v11_9.toString();
                    } else {
                        StringBuilder v11_11 = com.yunke.helper.script.Script.a.n();
                        int v3_3 = v1_8.Q0();
                        int v4_2 = new StringBuilder();
                        v4_2.append("----");
                        v4_2.append(p10);
                        v4_2.append("按钮---");
                        v4_2.append(v3_3);
                        com.yunke.util.j.c(v11_11, v4_2.toString());
                        v5.a = 0;
                        v5.d = 3;
                        if (com.yunke.rpa.uni.UiObject.C(v1_8, 0, 1, 0, v5, 4, 0) == v0_1) {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v1_1 == 2) {
                    p10 = ((String) v5.a);
                    kotlin.ResultKt.throwOnFailure(v11_2);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_2);
                    }
                }
            }
        }
        return 0;
    }

    public final Object i(String p10, kotlin.coroutines.Continuation p11)
    {
        String v0_3;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$f)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$f(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$f) p11);
            String v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$f) p11).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$f) p11).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$f v5 = v0_3;
        StringBuilder v11_2 = v5.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_1 = v5.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_2);
            v5.a = p10;
            v5.d = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_1) {
                StringBuilder v11_7 = com.yunke.rpa.api.By.a.q("TextView").n0(p10).w0(1);
                v5.a = p10;
                v5.d = 2;
                v11_2 = v11_7.l0(3000, v5);
                if (v11_2 != v0_1) {
                    String v1_5 = ((com.yunke.rpa.uni.UiObject) v11_2);
                    if (v1_5 == null) {
                        StringBuilder v11_9 = com.yunke.helper.script.Script.a.n();
                        String v0_5 = new StringBuilder();
                        v0_5.append("clickSaveBtn==未找到");
                        v0_5.append(p10);
                        v0_5.append("按钮");
                        com.yunke.util.j.c(v11_9, v0_5.toString());
                        StringBuilder v11_11 = new StringBuilder();
                        v11_11.append("未找到");
                        v11_11.append(p10);
                        v11_11.append("按钮");
                        return v11_11.toString();
                    } else {
                        String v10_7 = com.yunke.helper.script.Script.a.n();
                        StringBuilder v11_12 = v1_5.Q0();
                        int v3_4 = new StringBuilder();
                        v3_4.append("----按钮---");
                        v3_4.append(v11_12);
                        com.yunke.util.j.c(v10_7, v3_4.toString());
                        v5.a = 0;
                        v5.d = 3;
                        if (com.yunke.rpa.uni.UiObject.C(v1_5, 0, 1, 0, v5, 4, 0) == v0_1) {
                            return v0_1;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p10 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
            } else {
                if (v1_1 == 2) {
                    p10 = ((String) v5.a);
                    kotlin.ResultKt.throwOnFailure(v11_2);
                } else {
                    if (v1_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_2);
                    }
                }
            }
        }
        return 0;
    }

    public final Object m(String p18, kotlin.coroutines.Continuation p19)
    {
        String v1_1;
        if (!(p19 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$h)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$h(this, p19);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$h) p19);
            com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$h) p19).e;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$h) p19).e = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$h v7 = v1_1;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v3_1;
        Object v0_17;
        Object v15;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v3_11;
        Object v0_1 = v7.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将进入搜索界面，请勿操作屏幕");
                v0_17 = p18;
                v7.a = p18;
                v7.e = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                    v7.a = v0_17;
                    v7.e = 2;
                    com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v3_22 = com.yunke.helper.script.util.WeworkScriptUtil.a.x(v0_17, 2000, v7);
                    if (v3_22 != v1_2) {
                        v15 = v0_17;
                        v0_1 = v3_22;
                        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v3_24 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        if (v3_24 == null) {
                            return "没找到搜索按钮";
                        } else {
                            v7.a = v15;
                            v7.e = 3;
                            if (com.yunke.rpa.uni.UiObject.C(v3_24, 0, 1, 0, v7, 4, 0) != v1_2) {
                                v3_11 = v15;
                                v7.a = v3_11;
                                v7.e = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_2) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击了底部消息按钮");
                                    Object v0_27 = com.blankj.utilcode.util.g1.i();
                                    v7.a = 0;
                                    v7.b = v0_27;
                                    v7.e = 5;
                                    com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v3_0 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.O(v3_11, v7);
                                    if (v3_0 != v1_2) {
                                        v3_1 = v0_27;
                                        v0_1 = v3_0;
                                        Object v0_2 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                        if (v0_2 != null) {
                                            int v4_1;
                                            int v4_0 = com.yunke.helper.script.Script.a;
                                            StringBuilder v5_0 = v4_0.n();
                                            String v6_0 = v0_2.getViewIdResourceName();
                                            int v8_1 = new StringBuilder();
                                            v8_1.append("---first---");
                                            v8_1.append(v6_0);
                                            com.yunke.util.j.c(v5_0, v8_1.toString());
                                            com.yunke.util.j.c(v4_0.n(), "-找到首页顶部消息");
                                            Object v0_3 = v0_2.l();
                                            Object v0_8 = com.yunke.rpa.api.By.a.n(v0_3.right, 0, v3_1, (v0_3.bottom + v0_3.height())).m("TextView").F(2000);
                                            com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v3_4 = v4_0.n();
                                            if (v0_8 == null) {
                                                v4_1 = 0;
                                            } else {
                                                v4_1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_8.size());
                                            }
                                            StringBuilder v5_4 = new StringBuilder();
                                            v5_4.append("---objectList--11-");
                                            v5_4.append(v4_1);
                                            com.yunke.util.j.c(v3_4, v5_4.toString());
                                            if ((v0_8 != null) && (!v0_8.isEmpty())) {
                                                v7.e = 6;
                                                v0_1 = com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.k(v0_8, v7);
                                                if (v0_1 != v1_2) {
                                                    com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v3_8 = ((com.yunke.rpa.uni.UiObject) v0_1);
                                                    if (v3_8 == null) {
                                                        v7.e = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                            return 0;
                                                        } else {
                                                        }
                                                    } else {
                                                        v7.e = 7;
                                                        if (com.yunke.rpa.uni.UiObject.C(v3_8, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                }
                                            } else {
                                                return "未找到顶部添加按钮";
                                            }
                                        } else {
                                            return "未找到首页顶部消息";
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
                }
            case 1:
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v3_16 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_17 = v3_16;
                break;
            case 2:
                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v3_14 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                v15 = v3_14;
                break;
            case 3:
                v3_11 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 4:
                v3_11 = ((String) v7.a);
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 5:
                v3_1 = v7.b;
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_2;
    }

    public final Object n(kotlin.coroutines.Continuation p2)
    {
        return this.m("消息", p2);
    }

    public final Object p(kotlin.coroutines.Continuation p11)
    {
        String v0_4;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$i)) {
            v0_4 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$i(this, p11);
        } else {
            v0_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$i) p11);
            com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v1_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$i) p11).c;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$i) p11).c = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$i v5 = v0_4;
        Object v11_5 = v5.a;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v1_2 = v5.c;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(v11_5);
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备搜索客户界面");
            v5.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v5) != v0_2) {
                v5.c = 2;
                v11_5 = com.yunke.helper.script.util.WeworkScriptUtil.a.I("选择客户", v5);
                if (v11_5 != v0_2) {
                    Object v11_10 = ((com.yunke.rpa.uni.UiObject) v11_5);
                    if (v11_10 == null) {
                        return "没找到客户页面搜索按钮";
                    } else {
                        String v4_3;
                        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v1_6 = com.blankj.utilcode.util.g1.i();
                        Object v11_12 = v11_10.l();
                        Object v11_17 = com.yunke.rpa.api.By.a.n(v11_12.right, 0, v1_6, (v11_12.bottom + v11_12.height())).m("TextView").F(2000);
                        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v1_10 = com.yunke.helper.script.Script.a.n();
                        if (v11_17 == null) {
                            v4_3 = 0;
                        } else {
                            v4_3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v11_17.size());
                        }
                        StringBuilder v6_5 = new StringBuilder();
                        v6_5.append("---objectList--11-");
                        v6_5.append(v4_3);
                        com.yunke.util.j.c(v1_10, v6_5.toString());
                        if ((v11_17 != null) && (!v11_17.isEmpty())) {
                            v5.c = 3;
                            v11_5 = com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.j(v11_17, v5);
                            if (v11_5 != v0_2) {
                                com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v1_14 = ((com.yunke.rpa.uni.UiObject) v11_5);
                                if (v1_14 == null) {
                                    v5.c = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v5) == v0_2) {
                                        return v0_2;
                                    }
                                } else {
                                    v5.c = 4;
                                    if (com.yunke.rpa.uni.UiObject.C(v1_14, 0, 1, 0, v5, 4, 0) != v0_2) {
                                    }
                                }
                            }
                        } else {
                            return "未找到顶部添加按钮";
                        }
                    }
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.ResultKt.throwOnFailure(v11_5);
            } else {
                if (v1_2 == 2) {
                    kotlin.ResultKt.throwOnFailure(v11_5);
                } else {
                    if (v1_2 == 3) {
                        kotlin.ResultKt.throwOnFailure(v11_5);
                    } else {
                        if (v1_2 == 4) {
                            kotlin.ResultKt.throwOnFailure(v11_5);
                        } else {
                            if (v1_2 != 5) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.ResultKt.throwOnFailure(v11_5);
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final Object q(kotlin.coroutines.Continuation p17)
    {
        String v1_1;
        if (!(p17 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$j)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$j(this, p17);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$j) p17);
            com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$j) p17).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$j) p17).c = (v2_2 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$j v7 = v1_1;
        String v0_6;
        Object v3_14;
        String v0_1 = v7.a;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v7.c) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v0_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("即将进入搜索界面，请勿操作屏幕");
                v7.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                    v7.c = 2;
                    v0_1 = com.yunke.helper.script.util.WeworkScriptUtil.a.x("消息", 2000, v7);
                    if (v0_1 != v1_2) {
                        Object v3_18 = ((com.yunke.rpa.uni.UiObject) v0_1);
                        if (v3_18 == null) {
                            return "没找到搜索按钮";
                        } else {
                            v7.c = 3;
                            v0_6 = 0;
                            if (com.yunke.rpa.uni.UiObject.C(v3_18, 0, 1, 0, v7, 4, 0) != v1_2) {
                                v7.c = 4;
                                if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v1_2) {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "点击了底部消息按钮");
                                    com.blankj.utilcode.util.g1.i();
                                    v7.c = 5;
                                    v3_14 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.P(com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a, v0_6, v7, 1, v0_6);
                                    if (v3_14 != v1_2) {
                                        Object v3_26 = ((com.yunke.rpa.uni.UiObject) v3_14);
                                        if (v3_26 != null) {
                                            int v6_5;
                                            int v4_17 = com.yunke.helper.script.Script.a;
                                            int v5_8 = v4_17.n();
                                            int v6_11 = v3_26.getViewIdResourceName();
                                            int v8_7 = new StringBuilder();
                                            v8_7.append("---first---");
                                            v8_7.append(v6_11);
                                            com.yunke.util.j.c(v5_8, v8_7.toString());
                                            com.yunke.util.j.c(v4_17.n(), "-找到首页顶部消息");
                                            Object v3_0 = v3_26.l();
                                            int v5_4 = com.yunke.rpa.api.By.a.n(v3_0.right, 0, com.blankj.utilcode.util.g1.i(), (v3_0.bottom + v3_0.height())).m("TextView").F(2000);
                                            int v4_0 = v4_17.n();
                                            if (v5_4 == 0) {
                                                v6_5 = v0_6;
                                            } else {
                                                v6_5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v5_4.size());
                                            }
                                            int v8_2 = new StringBuilder();
                                            v8_2.append("---clickMainTopSearch---objectList---");
                                            v8_2.append(v6_5);
                                            com.yunke.util.j.c(v4_0, v8_2.toString());
                                            if ((v5_4 != 0) && (!v5_4.isEmpty())) {
                                                if (v5_4.size() < 2) {
                                                    v7.c = 9;
                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                        return v0_6;
                                                    } else {
                                                        return v1_2;
                                                    }
                                                } else {
                                                    if ((((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v5_4)).l().left - v3_0.right) <= 50) {
                                                        Object v3_6 = ((com.yunke.rpa.uni.UiObject) v5_4.get(1));
                                                        v7.c = 7;
                                                        if (com.yunke.rpa.uni.UiObject.C(v3_6, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                            v7.c = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v7) != v1_2) {
                                                            } else {
                                                                return v1_2;
                                                            }
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    } else {
                                                        Object v3_9 = ((com.yunke.rpa.uni.UiObject) kotlin.collections.CollectionsKt.first(v5_4));
                                                        v7.c = 6;
                                                        if (com.yunke.rpa.uni.UiObject.C(v3_9, 0, 1, 0, v7, 4, 0) != v1_2) {
                                                        } else {
                                                            return v1_2;
                                                        }
                                                    }
                                                }
                                            } else {
                                                return "未找到顶部添加按钮";
                                            }
                                        } else {
                                            return "未找到首页顶部消息";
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
                    } else {
                        return v1_2;
                    }
                } else {
                    return v1_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v0_1);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_6 = 0;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_6 = 0;
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v3_14 = v0_1;
                v0_6 = 0;
                break;
            case 6:
            case 7:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_6 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_6 = 0;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v0_1);
                v0_6 = 0;
                return v0_6;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_6;
    }

    public final Object r(kotlin.coroutines.Continuation p15)
    {
        String v0_4;
        if (!(p15 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$k)) {
            v0_4 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$k(this, p15);
        } else {
            v0_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$k) p15);
            com.yunke.rpa.uni.UiObject v1_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$k) p15).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$k) p15).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$k v5_1 = v0_4;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$k v4_2;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$k v4_3;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$k v4_1;
        com.yunke.rpa.uni.UiObject v1_5;
        String v15_2;
        String v15_1 = v5_1.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5_1.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_1);
                v5_1.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v5_1) != v0_2) {
                    v5_1.d = 2;
                    v4_3 = v5_1;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v4_3, 3, 0) != v0_2) {
                        v4_3.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4_3) != v0_2) {
                            v4_3.d = 4;
                            v15_1 = com.yunke.helper.script.util.WeworkScriptUtil.a.x("工作台", 2000, v4_3);
                            if (v15_1 != v0_2) {
                                v1_5 = ((com.yunke.rpa.uni.UiObject) v15_1);
                                if (v1_5 == null) {
                                    v15_2 = 0;
                                } else {
                                    v4_3.a = v1_5;
                                    v4_3.d = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(2000, v4_3) != v0_2) {
                                        v4_3.a = 0;
                                        v4_3.d = 6;
                                        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$k v5_3 = v4_3;
                                        v4_2 = v5_3;
                                        if (com.yunke.rpa.uni.UiObject.C(v1_5, 0, 1, 0, v5_3, 4, 0) != v0_2) {
                                            String v15_23 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("群发助手").w0(1);
                                            v4_2.d = 7;
                                            v15_1 = v15_23.l0(2000, v4_2);
                                            if (v15_1 != v0_2) {
                                                com.yunke.rpa.uni.UiObject v1_2 = ((com.yunke.rpa.uni.UiObject) v15_1);
                                                if (v1_2 == null) {
                                                } else {
                                                    v4_2.d = 8;
                                                    com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$k v5_0 = v4_2;
                                                    v4_1 = v5_0;
                                                    if (com.yunke.rpa.uni.UiObject.C(v1_2, 0, 1, 0, v5_0, 4, 0) != v0_2) {
                                                        v4_1.d = 9;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4_1) != v0_2) {
                                                            v15_2 = kotlin.Unit.INSTANCE;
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
                } else {
                    return v0_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v15_1);
                v4_3 = v5_1;
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_1);
                v4_3 = v5_1;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v15_1);
                v4_3 = v5_1;
                break;
            case 5:
                v1_5 = ((com.yunke.rpa.uni.UiObject) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v15_1);
                v4_3 = v5_1;
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_1);
                v4_2 = v5_1;
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v15_1);
                v4_2 = v5_1;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_1);
                v4_1 = v5_1;
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v15_1);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        if (v15_2 != null) {
            return 0;
        } else {
            return "找不到搜索11";
        }
    }

    public final Object s(kotlin.coroutines.Continuation p13)
    {
        String v0_4;
        if (!(p13 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$l)) {
            v0_4 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$l(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$l) p13);
            String v1_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$l) p13).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$l) p13).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$l v5 = v0_4;
        String v1_3;
        Object v13_11;
        Object v13_4 = v5.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v13_4);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备输入消息");
                v5.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_2) {
                    Object v13_10 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                    v5.d = 2;
                    v13_4 = v13_10.l0(2000, v5);
                    if (v13_4 != v0_2) {
                        v1_3 = ((com.yunke.rpa.uni.UiObject) v13_4);
                        if (v1_3 == null) {
                            v13_11 = 0;
                            if (v13_11 != null) {
                                v5.d = 6;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_2) {
                                    return 0;
                                } else {
                                }
                            } else {
                                return "未找到消息输入框";
                            }
                        } else {
                            v5.a = v1_3;
                            v5.d = 3;
                            if (com.yunke.rpa.uni.UiObject.C(v1_3, 0, 1, 0, v5, 4, 0) != v0_2) {
                                v5.a = v1_3;
                                v5.d = 4;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_2) {
                                    v5.a = 0;
                                    v5.d = 5;
                                    if (v1_3.O0(com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.c, 0, 1, v5) != v0_2) {
                                        Object v13_19 = com.yunke.helper.script.Script.a.n();
                                        int v2_5 = new StringBuilder();
                                        v2_5.append("完成消息输入");
                                        v2_5.append(com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.c);
                                        com.yunke.util.j.a(v13_19, v2_5.toString());
                                        v13_11 = kotlin.Unit.INSTANCE;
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
            case 1:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 3:
                v1_3 = ((com.yunke.rpa.uni.UiObject) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 4:
                v1_3 = ((com.yunke.rpa.uni.UiObject) v5.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v13_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v13_4);
                return 0;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public final Object t(kotlin.coroutines.Continuation p19)
    {
        String v2_1;
        if (!(p19 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$m)) {
            v2_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$m(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$m) p19);
            Object v3_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$m) p19).d;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$m) p19).d = (v3_2 - -2147483648);
            }
        }
        int v4_2;
        Object v1_1;
        int v4_10;
        Object v1_10 = v2_1.b;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_10);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("开始选择用户");
                v2_1.a = this;
                v2_1.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                    v4_10 = this;
                    v2_1.a = 0;
                    v2_1.d = 2;
                    v1_10 = v4_10.p(v2_1);
                    if (v1_10 != v3_1) {
                        Object v1_26 = ((String) v1_10);
                        if (v1_26 == null) {
                            v2_1.a = 0;
                            v2_1.d = 3;
                            if (kotlinx.coroutines.DelayKt.delay(1000, v2_1) != v3_1) {
                                Object v1_29 = com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.b;
                                if ((v1_29 != null) && (!v1_29.isEmpty())) {
                                    Object v1_33 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1);
                                    v2_1.d = 4;
                                    v1_10 = v1_33.l0(2000, v2_1);
                                    if (v1_10 != v3_1) {
                                        v1_1 = ((com.yunke.rpa.uni.UiObject) v1_10);
                                        if (v1_1 != null) {
                                            v4_2 = ((String) com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.b.remove(0));
                                            v2_1.a = v4_2;
                                            v2_1.d = 6;
                                            if (v1_1.O0(v4_2, 0, 1, v2_1) != v3_1) {
                                                Object v1_4 = com.yunke.helper.script.Script.a.n();
                                                String v11_2 = new StringBuilder();
                                                v11_2.append("搜索name=");
                                                v11_2.append(v4_2);
                                                com.yunke.util.j.c(v1_4, v11_2.toString());
                                                v2_1.a = v4_2;
                                                v2_1.d = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(2000, v2_1) != v3_1) {
                                                    Object v1_9 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0(v4_2);
                                                    v2_1.a = v4_2;
                                                    v2_1.d = 8;
                                                    v1_10 = v1_9.l0(1000, v2_1);
                                                    if (v1_10 != v3_1) {
                                                        String v15 = v2_1;
                                                        String v11_7 = ((com.yunke.rpa.uni.UiObject) v1_10);
                                                        if (v11_7 != null) {
                                                            v15.a = v4_2;
                                                            v15.d = 9;
                                                            if (com.yunke.rpa.uni.UiObject.C(v11_7, 0, 1, 0, v15, 4, 0) != v3_1) {
                                                                v2_1 = v15;
                                                                Object v1_14 = com.yunke.helper.script.Script.a.n();
                                                                String v11_9 = new StringBuilder();
                                                                v11_9.append("添加了");
                                                                v11_9.append(v4_2);
                                                                com.yunke.util.j.a(v1_14, v11_9.toString());
                                                            } else {
                                                            }
                                                        } else {
                                                            Object v1_16 = com.yunke.helper.script.Script.a.n();
                                                            String v2_3 = new StringBuilder();
                                                            v2_3.append("没找到");
                                                            v2_3.append(v4_2);
                                                            com.yunke.util.j.a(v1_16, v2_3.toString());
                                                            v2_1 = v15;
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            Object v1_37 = com.yunke.rpa.api.By.a.q("android.widget.SearchView").w("搜索框").w0(1);
                                            v2_1.d = 5;
                                            v1_10 = v1_37.l0(2000, v2_1);
                                            if (v1_10 != v3_1) {
                                                v1_1 = ((com.yunke.rpa.uni.UiObject) v1_10);
                                                if (v1_1 != null) {
                                                } else {
                                                    return "没找到搜索框";
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "搜索列表完成，退出");
                                    return 0;
                                }
                            } else {
                            }
                        } else {
                            return v1_26;
                        }
                    } else {
                    }
                } else {
                }
            case 1:
                v4_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 6:
                v4_2 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 7:
                v4_2 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 8:
                v4_2 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            case 9:
                v4_2 = ((String) v2_1.a);
                kotlin.ResultKt.throwOnFailure(v1_10);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_1;
    }

    public final Object u(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$n)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$n(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$n) p12);
            com.yunke.helper.script.util.WeworkScriptUtil v1_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$n) p12).d;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$n) p12).d = (v1_6 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil v10;
        com.yunke.helper.script.util.WeworkScriptUtil v1_7;
        String v12_2;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$n v4 = v0_3;
        String v12_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WeworkScriptUtil v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v4.a = this;
            v4.d = 1;
            v12_1 = this.n(v4);
            if (v12_1 != v0_1) {
                v10 = this;
                v12_2 = ((String) v12_1);
                if (android.text.TextUtils.isEmpty(v12_2)) {
                    if (android.text.TextUtils.isEmpty(v12_2)) {
                        v4.a = 0;
                        v4.d = 4;
                        v12_1 = v10.v(v4);
                        if (v12_1 == v0_1) {
                            return v0_1;
                        }
                    } else {
                        return "没找到搜索按钮";
                    }
                } else {
                    v4.a = v10;
                    v4.d = 2;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v4, 3, 0) != v0_1) {
                        v1_7 = v10;
                        v4.a = v1_7;
                        v4.d = 3;
                        v12_1 = v1_7.n(v4);
                        if (v12_1 != v0_1) {
                            v12_2 = ((String) v12_1);
                            v10 = v1_7;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.util.WeworkScriptUtil v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                v10 = v1_3;
            } else {
                if (v1_1 == 2) {
                    v1_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 == 3) {
                        v1_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        }
                    }
                }
            }
        }
        String v12_8 = ((String) v12_1);
        if (v12_8 == null) {
            return 0;
        } else {
            return v12_8;
        }
    }

    public final Object v(kotlin.coroutines.Continuation p10)
    {
        String v0_6;
        if (!(p10 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$o)) {
            v0_6 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$o(this, p10);
        } else {
            v0_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$o) p10);
            String v1_9 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$o) p10).d;
            if ((v1_9 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$o) p10).d = (v1_9 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$o v5 = v0_6;
        String v1_1;
        String v0_5;
        Object v10_8 = v5.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v5.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v10_8);
                v5.d = 1;
                v10_8 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.Q(v5);
                if (v10_8 != v0_2) {
                    Object v10_12 = ((com.yunke.rpa.uni.UiObject) v10_8);
                    if (v10_12 != null) {
                        v1_1 = "群发助手";
                        if ("群发助手".length() <= 0) {
                        } else {
                            int v4_3 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                            String v6_2 = new StringBuilder();
                            v6_2.append("准备搜索：");
                            v6_2.append("群发助手");
                            v4_3.f(v6_2.toString());
                            v5.a = "群发助手";
                            v5.d = 2;
                            if (v10_12.O0("群发助手", 0, 1, v5) != v0_2) {
                                v5.a = v1_1;
                                v5.d = 3;
                                if (kotlinx.coroutines.DelayKt.delay(3000, v5) != v0_2) {
                                    Object v10_18 = com.yunke.rpa.api.By.a.q("TextView").n0(v1_1);
                                    v5.a = v1_1;
                                    v5.d = 4;
                                    v10_8 = v10_18.l0(5000, v5);
                                    if (v10_8 != v0_2) {
                                        Object v10_19 = ((com.yunke.rpa.uni.UiObject) v10_8);
                                        if (v10_19 == null) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("查找失败");
                                            v5.a = v1_1;
                                            v5.d = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v5) != v0_2) {
                                                v0_5 = v1_1;
                                                v1_1 = v0_5;
                                            } else {
                                                return v0_2;
                                            }
                                        } else {
                                            v5.a = 0;
                                            v5.d = 5;
                                            if (com.yunke.rpa.uni.UiObject.C(v10_19, 0, 1, 0, v5, 4, 0) != v0_2) {
                                                v5.d = 6;
                                                if (kotlinx.coroutines.DelayKt.delay(1500, v5) != v0_2) {
                                                    return 0;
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
                        }
                    } else {
                        return "搜索框查找失败";
                    }
                } else {
                    return v0_2;
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v10_8);
                break;
            case 2:
                v1_1 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v10_8);
                break;
            case 3:
                v1_1 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v10_8);
                break;
            case 4:
                v1_1 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v10_8);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v10_8);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v10_8);
                return 0;
            case 7:
                v0_5 = ((String) v5.a);
                kotlin.ResultKt.throwOnFailure(v10_8);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        Object v10_2 = new StringBuilder();
        v10_2.append(v1_1);
        v10_2.append("查找失败");
        return v10_2.toString();
    }

    public final Object w(kotlin.coroutines.Continuation p12)
    {
        String v0_3;
        if (!(p12 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$p)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$p(this, p12);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$p) p12);
            com.yunke.helper.script.util.WeworkScriptUtil v1_5 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$p) p12).d;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$p) p12).d = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.script.util.WeworkScriptUtil v10;
        String v12_3;
        com.yunke.helper.script.util.WeworkScriptUtil v1_7;
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$p v4 = v0_3;
        String v12_1 = v4.b;
        String v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.script.util.WeworkScriptUtil v1_1 = v4.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v4.a = this;
            v4.d = 1;
            v12_1 = this.m("工作台", v4);
            if (v12_1 != v0_1) {
                v10 = this;
                v12_3 = ((String) v12_1);
                if (android.text.TextUtils.isEmpty(v12_3)) {
                    if (android.text.TextUtils.isEmpty(v12_3)) {
                        v4.a = 0;
                        v4.d = 4;
                        v12_1 = v10.v(v4);
                        if (v12_1 == v0_1) {
                            return v0_1;
                        }
                    } else {
                        return "没找到搜索按钮";
                    }
                } else {
                    v4.a = v10;
                    v4.d = 2;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v4, 3, 0) != v0_1) {
                        v1_7 = v10;
                        v4.a = v1_7;
                        v4.d = 3;
                        v12_1 = v1_7.n(v4);
                        if (v12_1 != v0_1) {
                            v12_3 = ((String) v12_1);
                            v10 = v1_7;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                com.yunke.helper.script.util.WeworkScriptUtil v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
                v10 = v1_3;
            } else {
                if (v1_1 == 2) {
                    v1_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                    kotlin.ResultKt.throwOnFailure(v12_1);
                } else {
                    if (v1_1 == 3) {
                        v1_7 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                        kotlin.ResultKt.throwOnFailure(v12_1);
                    } else {
                        if (v1_1 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v12_1);
                        }
                    }
                }
            }
        }
        String v12_9 = ((String) v12_1);
        if (v12_9 == null) {
            return 0;
        } else {
            return v12_9;
        }
    }

    public final Object x(kotlin.coroutines.Continuation p11)
    {
        String v0_4;
        if (!(p11 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$q)) {
            v0_4 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$q(this, p11);
        } else {
            v0_4 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$q) p11);
            Object v1_11 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$q) p11).d;
            if ((v1_11 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$q) p11).d = (v1_11 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$q v4 = v0_4;
        Object v1_6;
        Object v11_13;
        Object v1_3;
        Object v11_7;
        Object v8_1;
        Object v11_2 = v4.b;
        String v0_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.d) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v11_2);
                v4.a = this;
                v4.d = 1;
                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                    v11_7 = this;
                    v4.a = v11_7;
                    v4.d = 2;
                    if (com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v4, 3, 0) != v0_2) {
                        v1_6 = v11_7;
                        v4.a = v1_6;
                        v4.d = 3;
                        if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_2) {
                            v4.a = v1_6;
                            v4.d = 4;
                            v11_2 = v1_6.q(v4);
                            if (v11_2 != v0_2) {
                                v8_1 = v1_6;
                                v11_13 = ((String) v11_2);
                                if (android.text.TextUtils.isEmpty(v11_13)) {
                                    if (android.text.TextUtils.isEmpty(v11_13)) {
                                        v4.a = 0;
                                        v4.d = 7;
                                        v11_2 = v8_1.v(v4);
                                        if (v11_2 != v0_2) {
                                            Object v11_3 = ((String) v11_2);
                                            if (v11_3 == null) {
                                                return 0;
                                            } else {
                                                return v11_3;
                                            }
                                        } else {
                                        }
                                    } else {
                                        return "没找到搜索按钮2";
                                    }
                                } else {
                                    v4.a = v8_1;
                                    v4.d = 5;
                                    if (com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v4, 3, 0) != v0_2) {
                                        v1_3 = v8_1;
                                        v4.a = v1_3;
                                        v4.d = 6;
                                        v11_2 = v1_3.q(v4);
                                        if (v11_2 != v0_2) {
                                            v11_13 = ((String) v11_2);
                                            v8_1 = v1_3;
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
                }
            case 1:
                Object v1_10 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                v11_7 = v1_10;
                break;
            case 2:
                v1_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 3:
                v1_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 4:
                v1_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 5:
                v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 6:
                v1_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v11_2);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_2;
    }

    public final Object y(kotlin.coroutines.Continuation p30)
    {
        String v1_1;
        if (!(p30 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$r)) {
            v1_1 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$r(this, p30);
        } else {
            v1_1 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$r) p30);
            com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript v2_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$r) p30).c;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$r) p30).c = (v2_2 - -2147483648);
            }
        }
        String v0_3;
        String v0_1 = v1_1.a;
        StringBuilder v3_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v1_1.c;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v0_1);
            v1_1.c = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, v1_1) != v3_0) {
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("准备开始群发");
                v0_3 = v3_0;
                v1_1.c = 2;
                String v1_3 = com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "开始群发", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, v1_1, 1998846, 0);
                if (v1_3 != v0_3) {
                    v0_1 = v1_3;
                } else {
                    return v0_3;
                }
            } else {
                v0_3 = v3_0;
                return v0_3;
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
        String v0_8 = ((String) v0_1);
        if ((v0_8 != null) && (v0_8.length() != 0)) {
            String v1_7 = com.yunke.helper.script.Script.a.n();
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append("失败：");
            v3_4.append(v0_8);
            com.yunke.util.j.a(v1_7, v3_4.toString());
            return "开始群发按钮查询失败";
        } else {
            return 0;
        }
    }

    public final Object z(String p13, java.util.List p14, kotlin.coroutines.Continuation p15)
    {
        Object v0_3;
        if (!(p15 instanceof com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$s)) {
            v0_3 = new com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$s(this, p15);
        } else {
            v0_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$s) p15);
            String v1_8 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$s) p15).e;
            if ((v1_8 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$s) p15).e = (v1_8 - -2147483648);
            }
        }
        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript$s v4 = v0_3;
        Object v13_2;
        Object v14_3;
        Object v13_6;
        Object v13_4;
        Object v15_7 = v4.c;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v4.e) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_7);
                if ((p14 != null) && (!p14.isEmpty())) {
                    if (!android.text.TextUtils.isEmpty(p13)) {
                        Object v15_4 = com.yunke.helper.script.Script.a.n();
                        String v1_2 = com.yunke.util.GsonUtils.a.d(p14);
                        StringBuilder v2_1 = new StringBuilder();
                        v2_1.append("需要发送的人");
                        v2_1.append(v1_2);
                        com.yunke.util.j.c(v15_4, v2_1.toString());
                        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.b.clear();
                        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.b.addAll(p14);
                        com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.c = p13;
                        v4.a = this;
                        v4.e = 1;
                        if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                            v13_2 = this;
                            v4.a = v13_2;
                            v4.e = 2;
                            if (com.yunke.helper.script.util.WeworkScriptUtil.Y(com.yunke.helper.script.util.WeworkScriptUtil.a, 0, 0, v4, 3, 0) != v0_1) {
                                v14_3 = v13_2;
                                v13_4 = new kotlin.jvm.internal.Ref$BooleanRef();
                                v13_4.element = 1;
                                v4.a = v14_3;
                                v4.b = v13_4;
                                v4.e = 3;
                                v15_7 = v14_3.u(v4);
                                if (v15_7 != v0_1) {
                                    if (((String) v15_7) == null) {
                                        if (v13_4.element) {
                                            if (v13_4.element) {
                                                if (v13_4.element) {
                                                    v13_6 = v14_3;
                                                    v4.a = v13_6;
                                                    v4.b = 0;
                                                    v4.e = 10;
                                                    v15_7 = v13_6.y(v4);
                                                    if (v15_7 != v0_1) {
                                                        Object v15_25 = ((String) v15_7);
                                                        if (v15_25 == null) {
                                                            v4.a = v13_6;
                                                            v4.e = 11;
                                                            v15_7 = v13_6.f(v4);
                                                            if (v15_7 != v0_1) {
                                                                Object v15_26 = ((String) v15_7);
                                                                if (v15_26 == null) {
                                                                    v4.a = v13_6;
                                                                    v4.e = 12;
                                                                    v15_7 = v13_6.g(v4);
                                                                    if (v15_7 != v0_1) {
                                                                        Object v15_27 = ((String) v15_7);
                                                                        if (v15_27 == null) {
                                                                            v4.a = v13_6;
                                                                            v4.e = 13;
                                                                            v15_7 = v13_6.e(v4);
                                                                            if (v15_7 != v0_1) {
                                                                                Object v15_28 = ((String) v15_7);
                                                                                if (v15_28 == null) {
                                                                                    v4.a = v13_6;
                                                                                    v4.e = 14;
                                                                                    v15_7 = v13_6.t(v4);
                                                                                    if (v15_7 != v0_1) {
                                                                                        Object v15_29 = ((String) v15_7);
                                                                                        if (v15_29 == null) {
                                                                                            v4.a = v13_6;
                                                                                            v4.e = 15;
                                                                                            v15_7 = v13_6.h("确定", v4);
                                                                                            if (v15_7 != v0_1) {
                                                                                                Object v15_30 = ((String) v15_7);
                                                                                                if (v15_30 == null) {
                                                                                                    v4.a = v13_6;
                                                                                                    v4.e = 16;
                                                                                                    v15_7 = v13_6.i("确认", v4);
                                                                                                    if (v15_7 != v0_1) {
                                                                                                        Object v15_31 = ((String) v15_7);
                                                                                                        if (v15_31 == null) {
                                                                                                            v4.a = v13_6;
                                                                                                            v4.e = 17;
                                                                                                            v15_7 = v13_6.s(v4);
                                                                                                            if (v15_7 != v0_1) {
                                                                                                                Object v15_32 = ((String) v15_7);
                                                                                                                if (v15_32 == null) {
                                                                                                                    v4.a = v13_6;
                                                                                                                    v4.e = 18;
                                                                                                                    if (v13_6.i("完成", v4) != v0_1) {
                                                                                                                        v4.a = v13_6;
                                                                                                                        v4.e = 19;
                                                                                                                        v15_7 = v13_6.i("发送", v4);
                                                                                                                        if (v15_7 != v0_1) {
                                                                                                                            Object v15_33 = ((String) v15_7);
                                                                                                                            if (v15_33 == null) {
                                                                                                                                v4.a = v13_6;
                                                                                                                                v4.e = 20;
                                                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v4) != v0_1) {
                                                                                                                                    v4.a = v13_6;
                                                                                                                                    v4.e = 21;
                                                                                                                                    v15_7 = v13_6.i("确认发送", v4);
                                                                                                                                    if (v15_7 != v0_1) {
                                                                                                                                        Object v15_34 = ((String) v15_7);
                                                                                                                                        if (v15_34 == null) {
                                                                                                                                            v4.a = v13_6;
                                                                                                                                            v4.e = 22;
                                                                                                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v4) != v0_1) {
                                                                                                                                                v4.a = 0;
                                                                                                                                                v4.e = 23;
                                                                                                                                                if (v13_6.d(v4) != v0_1) {
                                                                                                                                                    return "";
                                                                                                                                                } else {
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            return v15_34;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                return v15_33;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    return v15_32;
                                                                                                                }
                                                                                                            } else {
                                                                                                            }
                                                                                                        } else {
                                                                                                            return v15_31;
                                                                                                        }
                                                                                                    } else {
                                                                                                    }
                                                                                                } else {
                                                                                                    return v15_30;
                                                                                                }
                                                                                            } else {
                                                                                            }
                                                                                        } else {
                                                                                            return v15_29;
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    return v15_28;
                                                                                }
                                                                            } else {
                                                                            }
                                                                        } else {
                                                                            return v15_27;
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    return v15_26;
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            return v15_25;
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    v4.a = v14_3;
                                                    v4.b = 0;
                                                    v4.e = 8;
                                                    v15_7 = com.yunke.helper.script.wework.weworkGroup.WeworkGroupScriptUtil.a.j0(0, v4);
                                                    if (v15_7 != v0_1) {
                                                        v13_6 = v14_3;
                                                        Object v15_23 = ((String) v15_7);
                                                        if (v15_23 == null) {
                                                            v4.a = v13_6;
                                                            v4.e = 9;
                                                            v15_7 = v13_6.v(v4);
                                                            if (v15_7 != v0_1) {
                                                                Object v15_24 = ((String) v15_7);
                                                                if (v15_24 == null) {
                                                                } else {
                                                                    return v15_24;
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            return v15_23;
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                v4.a = v14_3;
                                                v4.b = v13_4;
                                                v4.e = 7;
                                                v15_7 = v14_3.w(v4);
                                                if (v15_7 != v0_1) {
                                                    Object v15_21;
                                                    if (((String) v15_7) == null) {
                                                        v15_21 = 0;
                                                    } else {
                                                        v13_4.element = 0;
                                                        v15_21 = kotlin.Unit.INSTANCE;
                                                    }
                                                    if (v15_21 != null) {
                                                    } else {
                                                        v13_4.element = 1;
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                            v4.a = v14_3;
                                            v4.b = v13_4;
                                            v4.e = 6;
                                            v15_7 = v14_3.r(v4);
                                            if (v15_7 != v0_1) {
                                                Object v15_17;
                                                if (((String) v15_7) == null) {
                                                    v15_17 = 0;
                                                } else {
                                                    v13_4.element = 0;
                                                    v15_17 = kotlin.Unit.INSTANCE;
                                                }
                                                if (v15_17 != null) {
                                                } else {
                                                    v13_4.element = 1;
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        v4.a = v14_3;
                                        v4.b = v13_4;
                                        v4.e = 4;
                                        v15_7 = com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.x(v4);
                                        if (v15_7 != v0_1) {
                                            if (((String) v15_7) == null) {
                                            } else {
                                                v4.a = v14_3;
                                                v4.b = v13_4;
                                                v4.e = 5;
                                                v15_7 = com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.a.r(v4);
                                                if (v15_7 != v0_1) {
                                                    if (((String) v15_7) == null) {
                                                    } else {
                                                        v13_4.element = 0;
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
                            }
                        } else {
                        }
                    } else {
                        return "没需要发送的内容";
                    }
                } else {
                    return "没需要发送的人";
                }
            case 1:
                v13_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 2:
                v13_2 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 3:
                v13_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v4.b);
                v14_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 4:
                v13_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v4.b);
                v14_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 5:
                v13_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v4.b);
                v14_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 6:
                v13_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v4.b);
                v14_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 7:
                v13_4 = ((kotlin.jvm.internal.Ref$BooleanRef) v4.b);
                v14_3 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 8:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 9:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 10:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 11:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 12:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 13:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 14:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 15:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 16:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 17:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 18:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 19:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 20:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 21:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 22:
                v13_6 = ((com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript) v4.a);
                kotlin.ResultKt.throwOnFailure(v15_7);
                break;
            case 23:
                kotlin.ResultKt.throwOnFailure(v15_7);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v0_1;
    }
}
