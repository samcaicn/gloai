package com.yunke.helper.newScript.core;
public final class NodeNavigator {
    public static final com.yunke.helper.newScript.core.NodeNavigator a = None;
    private static final String b = "NodeNavigator";
    private static final int c = 10;
    private static final long d = 800;
    public static final int e;

    static NodeNavigator()
    {
        com.yunke.helper.newScript.core.NodeNavigator.a = new com.yunke.helper.newScript.core.NodeNavigator();
        return;
    }

    private NodeNavigator()
    {
        return;
    }

    public static synthetic Object b(com.yunke.helper.newScript.core.NodeNavigator p0, java.util.List p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.a(p1, p2);
    }

    private final java.util.List d(com.yunke.helper.newScript.core.PageNode p3)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        while (p3 != null) {
            v0_1.add(0, p3);
            p3 = p3.c();
        }
        return v0_1;
    }

    public static synthetic Object f(com.yunke.helper.newScript.core.NodeNavigator p0, java.util.List p1, kotlin.coroutines.Continuation p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        return p0.e(p1, p2);
    }

    public static synthetic Object h(com.yunke.helper.newScript.core.NodeNavigator p0, com.yunke.helper.newScript.core.PageNode p1, java.util.List p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.g(p1, p2, p3);
    }

    public final Object a(java.util.List p13, kotlin.coroutines.Continuation p14)
    {
        StringBuilder v0_5;
        if (!(p14 instanceof com.yunke.helper.newScript.core.NodeNavigator$a)) {
            v0_5 = new com.yunke.helper.newScript.core.NodeNavigator$a(this, p14);
        } else {
            v0_5 = ((com.yunke.helper.newScript.core.NodeNavigator$a) p14);
            String v1_3 = ((com.yunke.helper.newScript.core.NodeNavigator$a) p14).h;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.core.NodeNavigator$a) p14).h = (v1_3 - -2147483648);
            }
        }
        Object v13_3;
        Object v13_8;
        StringBuilder v0_1;
        StringBuilder v8_2;
        int v2_3;
        StringBuilder v6_1;
        int v2_0;
        StringBuilder v6_2;
        StringBuilder v14_1;
        Object v7_2;
        StringBuilder v14_2 = v0_5.f;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_1 = v0_5.h;
        if (v2_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v14_2);
            v14_1 = p13;
            v13_8 = 0;
            v2_0 = v0_5;
            v0_1 = 10;
            v6_1 = this;
            if (v13_8 >= v0_1) {
                v2_0.a = 0;
                v2_0.b = 0;
                v2_0.h = 3;
                Object v13_10 = v6_1.e(v14_1, v2_0);
                if (v13_10 != v1_2) {
                    return v13_10;
                }
            } else {
                v2_0.a = v6_1;
                v2_0.b = v14_1;
                v2_0.c = v0_1;
                v2_0.d = v13_8;
                v2_0.e = v13_8;
                v2_0.h = 1;
                Object v7_5 = com.yunke.helper.newScript.core.NodeNavigator.a.e(v14_1, v2_0);
                if (v7_5 != v1_2) {
                    v8_2 = v14_1;
                    v14_2 = v7_5;
                    v7_2 = v6_1;
                    v6_2 = v0_1;
                    v0_5 = v2_0;
                    v2_3 = v13_8;
                    StringBuilder v14_6 = ((com.yunke.helper.newScript.core.PageNode) v14_2);
                    if (v14_6 == null) {
                        Object v13_11 = (v13_8 + 1);
                        StringBuilder v14_8 = new StringBuilder();
                        v14_8.append("尝试返回 (");
                        v14_8.append(v13_11);
                        v14_8.append("/10)");
                        com.yunke.util.j.c("NodeNavigator", v14_8.toString());
                        com.yunke.rpa.api.By.a.f();
                        v0_5.a = v7_2;
                        v0_5.b = v8_2;
                        v0_5.c = v6_2;
                        v0_5.d = v2_3;
                        v0_5.h = 2;
                        if (kotlinx.coroutines.DelayKt.delay(800, v0_5) != v1_2) {
                            v13_3 = v2_3;
                            v14_1 = v8_2;
                            v2_0 = v0_5;
                            v0_1 = v6_2;
                            v6_1 = v7_2;
                            v13_8 = (v13_3 + 1);
                        }
                    } else {
                        Object v13_4 = v14_6.getName();
                        StringBuilder v0_3 = new StringBuilder();
                        v0_3.append("已恢复到已知节点: ");
                        v0_3.append(v13_4);
                        com.yunke.util.j.c("NodeNavigator", v0_3.toString());
                        return v14_6;
                    }
                }
            }
        } else {
            if (v2_1 == 1) {
                v13_8 = v0_5.e;
                v2_3 = v0_5.d;
                v6_2 = v0_5.c;
                Object v7_1 = ((java.util.List) v0_5.b);
                StringBuilder v8_1 = ((com.yunke.helper.newScript.core.NodeNavigator) v0_5.a);
                kotlin.ResultKt.throwOnFailure(v14_2);
                v8_2 = v7_1;
                v7_2 = v8_1;
            } else {
                if (v2_1 == 2) {
                    v13_3 = v0_5.d;
                    int v2_4 = v0_5.c;
                    StringBuilder v6_4 = ((java.util.List) v0_5.b);
                    v7_2 = ((com.yunke.helper.newScript.core.NodeNavigator) v0_5.a);
                    kotlin.ResultKt.throwOnFailure(v14_2);
                    v2_0 = v0_5;
                    v0_1 = v2_4;
                    v14_1 = v6_4;
                } else {
                    if (v2_1 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v14_2);
                        return v14_2;
                    }
                }
            }
        }
        return v1_2;
    }

    public final Object c(kotlin.coroutines.Continuation p11)
    {
        String v0_2;
        if (!(p11 instanceof com.yunke.helper.newScript.core.NodeNavigator$b)) {
            v0_2 = new com.yunke.helper.newScript.core.NodeNavigator$b(this, p11);
        } else {
            v0_2 = ((com.yunke.helper.newScript.core.NodeNavigator$b) p11);
            Object v1_2 = ((com.yunke.helper.newScript.core.NodeNavigator$b) p11).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.core.NodeNavigator$b) p11).e = (v1_2 - -2147483648);
            }
        }
        Object v6_0;
        Object v11_2;
        int v2_1;
        Object v11_1 = v0_2.c;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.e;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            v11_2 = 10;
            v2_1 = 0;
            if (v2_1 >= v11_2) {
                Object v11_4 = com.yunke.helper.newScript.nodes.WechatNodes.a.e();
                v0_2.e = 3;
                Object v11_5 = v11_4.b(v0_2);
                if (v11_5 != v1_1) {
                    return v11_5;
                }
            } else {
                Object v6_2 = com.yunke.helper.newScript.nodes.WechatNodes.a.e();
                v0_2.a = v11_2;
                v0_2.b = v2_1;
                v0_2.e = 1;
                Object v6_3 = v6_2.b(v0_2);
                if (v6_3 != v1_1) {
                    v6_0 = v11_2;
                    v11_1 = v6_3;
                    if (!((Boolean) v11_1).booleanValue()) {
                        com.yunke.rpa.api.By.a.f();
                        v0_2.a = v6_0;
                        v0_2.b = v2_1;
                        v0_2.e = 2;
                        if (kotlinx.coroutines.DelayKt.delay(800, v0_2) == v1_1) {
                        }
                    } else {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
            }
        } else {
            if (v2_0 == 1) {
                v2_1 = v0_2.b;
                v6_0 = v0_2.a;
                kotlin.ResultKt.throwOnFailure(v11_1);
            } else {
                if (v2_0 == 2) {
                    v2_1 = v0_2.b;
                    v6_0 = v0_2.a;
                    kotlin.ResultKt.throwOnFailure(v11_1);
                    v11_2 = v6_0;
                    v2_1++;
                } else {
                    if (v2_0 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        kotlin.ResultKt.throwOnFailure(v11_1);
                        return v11_1;
                    }
                }
            }
        }
        return v1_1;
    }

    public final Object e(java.util.List p7, kotlin.coroutines.Continuation p8)
    {
        StringBuilder v0_2;
        if (!(p8 instanceof com.yunke.helper.newScript.core.NodeNavigator$c)) {
            v0_2 = new com.yunke.helper.newScript.core.NodeNavigator$c(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.newScript.core.NodeNavigator$c) p8);
            String v1_2 = ((com.yunke.helper.newScript.core.NodeNavigator$c) p8).e;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.core.NodeNavigator$c) p8).e = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v2_1;
        String v7_7;
        Object v8_1 = v0_2.c;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.Iterator v2_0 = v0_2.e;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if (p7 == null) {
                p7 = com.yunke.helper.newScript.core.NodeRegistry.a.e();
            }
            if (!p7.isEmpty()) {
                v2_1 = p7.iterator();
            } else {
                com.yunke.util.j.c("NodeNavigator", "警告：没有可用的节点，请先注册或激活节点");
                return 0;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v7_7 = ((com.yunke.helper.newScript.core.PageNode) v0_2.b);
                v2_1 = ((java.util.Iterator) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v8_1);
                if (((Boolean) v8_1).booleanValue()) {
                    Object v8_6 = v7_7.getName();
                    StringBuilder v0_4 = new StringBuilder();
                    v0_4.append("检测到当前节点: ");
                    v0_4.append(v8_6);
                    com.yunke.util.j.c("NodeNavigator", v0_4.toString());
                    return v7_7;
                }
            }
        }
        if (!v2_1.hasNext()) {
            com.yunke.util.j.c("NodeNavigator", "无法识别当前界面");
            return 0;
        } else {
            v7_7 = ((com.yunke.helper.newScript.core.PageNode) v2_1.next());
            v0_2.a = v2_1;
            v0_2.b = v7_7;
            v0_2.e = 1;
            v8_1 = v7_7.b(v0_2);
            if (v8_1 != v1_1) {
            } else {
                return v1_1;
            }
        }
    }

    public final Object g(com.yunke.helper.newScript.core.PageNode p13, java.util.List p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.newScript.core.NodeNavigator$d v0_2;
        if (!(p15 instanceof com.yunke.helper.newScript.core.NodeNavigator$d)) {
            v0_2 = new com.yunke.helper.newScript.core.NodeNavigator$d(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.newScript.core.NodeNavigator$d) p15);
            Object v1_2 = ((com.yunke.helper.newScript.core.NodeNavigator$d) p15).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.core.NodeNavigator$d) p15).f = (v1_2 - -2147483648);
            }
        }
        Boolean v13_10;
        StringBuilder v14_2;
        Boolean v13_1;
        com.yunke.helper.newScript.core.NodeNavigator v2_2;
        StringBuilder v14_3;
        StringBuilder v14_4;
        Boolean v13_3;
        StringBuilder v14_1;
        Boolean v13_5;
        Object v15_4 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.f) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v15_4);
                v0_2.a = this;
                v0_2.b = p13;
                v0_2.c = p14;
                v0_2.f = 1;
                v15_4 = this.e(p14, v0_2);
                if (v15_4 != v1_1) {
                    v2_2 = this;
                    Object v15_27 = ((com.yunke.helper.newScript.core.PageNode) v15_4);
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v15_27, p13)) {
                        StringBuilder v7_3;
                        if (v15_27 == null) {
                            v7_3 = "未知";
                        } else {
                            v7_3 = v15_27.getName();
                            if (v7_3 == null) {
                            }
                        }
                        String v8_4 = p13.getName();
                        StringBuilder v9_5 = new StringBuilder();
                        v9_5.append("开始导航: ");
                        v9_5.append(v7_3);
                        v9_5.append(" → ");
                        v9_5.append(v8_4);
                        com.yunke.util.j.c("NodeNavigator", v9_5.toString());
                        if (v15_27 != null) {
                            String v8_1 = v2_2.d(p13);
                            StringBuilder v9_0 = v8_1.indexOf(v15_27);
                            if ((v9_0 < null) || (v9_0 >= (v8_1.size() - 1))) {
                                if (!v2_2.d(v15_27).contains(p13)) {
                                    com.yunke.util.j.c("NodeNavigator", "无直接路径，尝试返回");
                                    com.yunke.rpa.api.By.a.f();
                                    v0_2.a = v2_2;
                                    v0_2.b = p13;
                                    v0_2.c = p14;
                                    v0_2.f = 9;
                                    if (kotlinx.coroutines.DelayKt.delay(800, v0_2) != v1_1) {
                                        v14_1 = p13;
                                        v13_1 = p14;
                                        v0_2.a = 0;
                                        v0_2.b = 0;
                                        v0_2.c = 0;
                                        v0_2.f = 10;
                                        Boolean v13_2 = v2_2.g(v14_1, v13_1, v0_2);
                                        if (v13_2 != v1_1) {
                                            return v13_2;
                                        } else {
                                        }
                                    } else {
                                    }
                                } else {
                                    Object v15_9 = p13.getName();
                                    StringBuilder v7_1 = new StringBuilder();
                                    v7_1.append("返回到祖先节点: ");
                                    v7_1.append(v15_9);
                                    com.yunke.util.j.c("NodeNavigator", v7_1.toString());
                                    com.yunke.rpa.api.By.a.f();
                                    v0_2.a = v2_2;
                                    v0_2.b = p13;
                                    v0_2.c = p14;
                                    v0_2.f = 7;
                                    if (kotlinx.coroutines.DelayKt.delay(800, v0_2) != v1_1) {
                                        v14_2 = p13;
                                        v13_3 = p14;
                                        v0_2.a = 0;
                                        v0_2.b = 0;
                                        v0_2.c = 0;
                                        v0_2.f = 8;
                                        Boolean v13_4 = v2_2.g(v14_2, v13_3, v0_2);
                                        if (v13_4 != v1_1) {
                                            return v13_4;
                                        } else {
                                        }
                                    } else {
                                    }
                                }
                            } else {
                                com.yunke.helper.newScript.core.PageNode v4_2 = ((com.yunke.helper.newScript.core.PageNode) v8_1.get((v9_0 + 1)));
                                Object v15_15 = v15_27.getName();
                                String v8_3 = v4_2.getName();
                                StringBuilder v9_3 = new StringBuilder();
                                v9_3.append("向下导航: ");
                                v9_3.append(v15_15);
                                v9_3.append(" → ");
                                v9_3.append(v8_3);
                                com.yunke.util.j.c("NodeNavigator", v9_3.toString());
                                v0_2.a = v2_2;
                                v0_2.b = p13;
                                v0_2.c = p14;
                                v0_2.f = 4;
                                v15_4 = v4_2.a(v0_2);
                                if (v15_4 != v1_1) {
                                    v14_3 = p13;
                                    v13_5 = p14;
                                    if (!((Boolean) v15_4).booleanValue()) {
                                        com.yunke.util.j.c("NodeNavigator", "向下导航失败");
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    } else {
                                        v0_2.a = v2_2;
                                        v0_2.b = v14_3;
                                        v0_2.c = v13_5;
                                        v0_2.f = 5;
                                        if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                                            v0_2.a = 0;
                                            v0_2.b = 0;
                                            v0_2.c = 0;
                                            v0_2.f = 6;
                                            Boolean v13_8 = v2_2.g(v14_3, v13_5, v0_2);
                                            if (v13_8 != v1_1) {
                                                return v13_8;
                                            } else {
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            }
                        } else {
                            v0_2.a = v2_2;
                            v0_2.b = p13;
                            v0_2.c = p14;
                            v0_2.f = 2;
                            v15_4 = v2_2.a(p14, v0_2);
                            if (v15_4 != v1_1) {
                                v14_4 = p13;
                                v13_10 = p14;
                                if (((com.yunke.helper.newScript.core.PageNode) v15_4) != null) {
                                    v0_2.a = 0;
                                    v0_2.b = 0;
                                    v0_2.c = 0;
                                    v0_2.f = 3;
                                    Boolean v13_11 = v2_2.g(v14_4, v13_10, v0_2);
                                    if (v13_11 != v1_1) {
                                        return v13_11;
                                    } else {
                                    }
                                } else {
                                    com.yunke.util.j.c("NodeNavigator", "无法恢复到任何已知节点");
                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                }
                            } else {
                            }
                        }
                    } else {
                        Boolean v13_14 = p13.getName();
                        StringBuilder v14_7 = new StringBuilder();
                        v14_7.append("已在目标节点: ");
                        v14_7.append(v13_14);
                        com.yunke.util.j.c("NodeNavigator", v14_7.toString());
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                } else {
                }
            case 1:
                p14 = ((java.util.List) v0_2.c);
                p13 = ((com.yunke.helper.newScript.core.PageNode) v0_2.b);
                v2_2 = ((com.yunke.helper.newScript.core.NodeNavigator) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 2:
                v13_10 = ((java.util.List) v0_2.c);
                v14_4 = ((com.yunke.helper.newScript.core.PageNode) v0_2.b);
                v2_2 = ((com.yunke.helper.newScript.core.NodeNavigator) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 3:
                kotlin.ResultKt.throwOnFailure(v15_4);
                return v15_4;
            case 4:
                v13_5 = ((java.util.List) v0_2.c);
                v14_3 = ((com.yunke.helper.newScript.core.PageNode) v0_2.b);
                v2_2 = ((com.yunke.helper.newScript.core.NodeNavigator) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 5:
                v13_5 = ((java.util.List) v0_2.c);
                v14_3 = ((com.yunke.helper.newScript.core.PageNode) v0_2.b);
                v2_2 = ((com.yunke.helper.newScript.core.NodeNavigator) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v15_4);
                return v15_4;
            case 7:
                v13_3 = ((java.util.List) v0_2.c);
                v14_2 = ((com.yunke.helper.newScript.core.PageNode) v0_2.b);
                v2_2 = ((com.yunke.helper.newScript.core.NodeNavigator) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v15_4);
                return v15_4;
            case 9:
                v13_1 = ((java.util.List) v0_2.c);
                v14_1 = ((com.yunke.helper.newScript.core.PageNode) v0_2.b);
                v2_2 = ((com.yunke.helper.newScript.core.NodeNavigator) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v15_4);
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v15_4);
                return v15_4;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v1_1;
    }
}
