package com.yunke.guitask.action;
public final class ActionExecutor {
    public static final com.yunke.guitask.action.ActionExecutor$Companion Companion;
    public final android.content.Context a;
    public final String b;
    public int c;
    public int d;

    static ActionExecutor()
    {
        com.yunke.guitask.action.ActionExecutor.Companion = new com.yunke.guitask.action.ActionExecutor$Companion(0);
        return;
    }

    public ActionExecutor(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        this.a = p2;
        this.b = "ActionExecutor";
        this.C();
        return;
    }

    public static final synthetic Object a(com.yunke.guitask.action.ActionExecutor p0, com.yunke.guitask.api.ParsedAction p1, kotlin.coroutines.c p2)
    {
        return p0.p(p1, p2);
    }

    public static final synthetic Object b(com.yunke.guitask.action.ActionExecutor p0, int p1, int p2, int p3, int p4, kotlin.coroutines.c p5)
    {
        return p0.v(p1, p2, p3, p4, p5);
    }

    public static final synthetic Object c(com.yunke.guitask.action.ActionExecutor p0, int p1, int p2, String p3, String p4, kotlin.coroutines.c p5)
    {
        return p0.A(p1, p2, p3, p4, p5);
    }

    public final Object A(int p23, int p24, String p25, String p26, kotlin.coroutines.c p27)
    {
        com.yunke.guitask.action.ActionExecutor$performScroll$1 v4_1;
        int v2_0 = p26;
        if (!(p27 instanceof com.yunke.guitask.action.ActionExecutor$performScroll$1)) {
            v4_1 = new com.yunke.guitask.action.ActionExecutor$performScroll$1(this, p27);
        } else {
            v4_1 = ((com.yunke.guitask.action.ActionExecutor$performScroll$1) p27);
            String v5_20 = ((com.yunke.guitask.action.ActionExecutor$performScroll$1) p27).label;
            if ((v5_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.guitask.action.ActionExecutor$performScroll$1) p27).label = (v5_20 - -2147483648);
            }
        }
        int v2_19;
        long v1_7;
        Object[] v3_5;
        int v2_20;
        kotlin.Pair v0_7;
        String v5_19;
        kotlin.Pair v0_13;
        int v12_1;
        int v6_18;
        Object[] v3_0 = v4_1.result;
        String v5_8 = kotlin.coroutines.intrinsics.a.e();
        int v6_4 = v4_1.label;
        try {
            if (v6_4 == 0) {
                kotlin.e.b(v3_0);
                if (com.yunke.api.live.a.c != null) {
                    int v8_6;
                    Integer v18_1;
                    v3_5 = kotlin.ranges.a.l(p23, 100, (this.c - 100));
                    v12_1 = kotlin.ranges.a.l(p24, 100, (this.d - 100));
                    String v7_1 = "right";
                    if ((p26 != null) && (!kotlin.text.StringsKt__StringsKt.W(p26))) {
                        try {
                            String v20;
                            int v6_31;
                            int v6_29;
                            int v8_13;
                            int v11_1 = Integer.parseInt(kotlin.text.StringsKt__StringsKt.T0(p26).toString());
                            int v8_12 = p25.hashCode();
                        } catch (NumberFormatException) {
                            int v6_2 = new StringBuilder();
                            v6_2.append("distance 参数格式错误: ");
                            v6_2.append(v2_0);
                            v6_2.append("，使用默认计算逻辑");
                            int v8_8 = new Object[0];
                            timber.log.Timber.a.r(v6_2.toString(), v8_8);
                            v8_6 = this.d(p25, v3_5, v12_1, 100);
                        }
                        if (v8_12 == 3739) {
                            v20 = "right";
                            if (p25.equals("up")) {
                                v6_29 = (((double) v11_1) / 4652007308841189376);
                                v8_13 = this.d;
                                v6_31 = ((int) (v6_29 * ((double) v8_13)));
                            } else {
                                v6_29 = (((double) v11_1) / 4652007308841189376);
                                v8_13 = this.d;
                            }
                        } else {
                            if (v8_12 == 3089570) {
                                v20 = "right";
                                if (!p25.equals("down")) {
                                } else {
                                }
                            } else {
                                if (v8_12 == 3317767) {
                                    if (p25.equals("left")) {
                                        v20 = "right";
                                        v6_31 = ((int) ((((double) v11_1) / 4652007308841189376) * ((double) this.c)));
                                        int v8_3;
                                        int v8_2;
                                        Integer v18_0;
                                        String v7_10 = p25.hashCode();
                                        if (v7_10 == 3739) {
                                            v7_1 = v20;
                                            v18_0 = 4605380978949069210;
                                            if (p25.equals("up")) {
                                                v8_2 = this.d;
                                                v8_3 = ((double) v8_2);
                                            } else {
                                                v8_2 = this.d;
                                            }
                                        } else {
                                            if (v7_10 == 3089570) {
                                                v7_1 = v20;
                                                v18_0 = 4605380978949069210;
                                                if (!p25.equals("down")) {
                                                } else {
                                                }
                                            } else {
                                                if (v7_10 == 3317767) {
                                                    v7_1 = v20;
                                                    if (p25.equals("left")) {
                                                        v18_0 = 4605380978949069210;
                                                        v8_3 = ((double) this.c);
                                                        v8_6 = kotlin.ranges.a.l(v6_31, 50, ((int) (v8_3 * v18_0)));
                                                        Object[] v10_8 = new StringBuilder();
                                                        v18_1 = v5_8;
                                                        v10_8.append("距离转换: 相对距离=");
                                                        v10_8.append(v11_1);
                                                        v10_8.append(" (归一化到1000) -> 绝对距离=");
                                                        v10_8.append(v6_31);
                                                        v10_8.append(" -> 最终距离=");
                                                        v10_8.append(v8_6);
                                                        v10_8.append(" (方向: ");
                                                        v10_8.append(p25);
                                                        v10_8.append(")");
                                                        Object[] v10_9 = new Object[0];
                                                        timber.log.Timber.a.a(v10_8.toString(), v10_9);
                                                        v2_0 = 100;
                                                        int v2_8;
                                                        int v2_5 = p25.hashCode();
                                                        if (v2_5 == 3739) {
                                                            if (p25.equals("up")) {
                                                                v2_8 = new kotlin.Pair(d4.a.c(v3_5), d4.a.c((v12_1 + v8_6)));
                                                            } else {
                                                                v2_8 = new kotlin.Pair(d4.a.c(v3_5), d4.a.c(v12_1));
                                                            }
                                                        } else {
                                                            if (v2_5 == 3089570) {
                                                                if (p25.equals("down")) {
                                                                    v2_8 = new kotlin.Pair(d4.a.c(v3_5), d4.a.c((v12_1 - v8_6)));
                                                                }
                                                            } else {
                                                                if (v2_5 == 3317767) {
                                                                    if (p25.equals("left")) {
                                                                        v2_8 = new kotlin.Pair(d4.a.c((v3_5 + v8_6)), d4.a.c(v12_1));
                                                                    }
                                                                } else {
                                                                    if ((v2_5 == 108511772) && (p25.equals(v7_1))) {
                                                                        v2_8 = new kotlin.Pair(d4.a.c((v3_5 - v8_6)), d4.a.c(v12_1));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        String v5_18 = ((Number) v2_8.component1()).intValue();
                                                        int v2_18 = ((Number) v2_8.component2()).intValue();
                                                        v5_19 = kotlin.ranges.a.l(v5_18, 100, (this.c - 100));
                                                        v2_19 = kotlin.ranges.a.l(v2_18, 100, (this.d - 100));
                                                        int v6_16 = timber.log.Timber.a;
                                                        String v7_5 = new StringBuilder();
                                                        v7_5.append("滚动参数: 起点(");
                                                        v7_5.append(v3_5);
                                                        v7_5.append(", ");
                                                        v7_5.append(v12_1);
                                                        v7_5.append(") -> 终点(");
                                                        v7_5.append(v5_19);
                                                        v7_5.append(", ");
                                                        v7_5.append(v2_19);
                                                        v7_5.append("), 方向: ");
                                                        v7_5.append(p25);
                                                        v7_5.append(", 距离: ");
                                                        v7_5.append(v8_6);
                                                        int v8_10 = new Object[0];
                                                        v6_16.a(v7_5.toString(), v8_10);
                                                        long v1_3 = this.c;
                                                        kotlin.Pair v0_1 = this.d;
                                                        String v7_8 = new StringBuilder();
                                                        v7_8.append("屏幕尺寸: ");
                                                        v7_8.append(v1_3);
                                                        v7_8.append("x");
                                                        v7_8.append(v0_1);
                                                        long v1_5 = new Object[0];
                                                        v6_16.a(v7_8.toString(), v1_5);
                                                        kotlin.Pair v0_3 = com.yunke.api.live.a.a;
                                                        if (!v0_3.e()) {
                                                            v1_7 = v18_1;
                                                            com.yunke.api.live.a.a.k(((float) v3_5), ((float) v12_1));
                                                            v4_1.I$0 = v5_19;
                                                            v4_1.I$1 = v2_19;
                                                            v4_1.label = 2;
                                                            if (kotlinx.coroutines.DelayKt.b(80, v4_1) != v1_7) {
                                                                v0_13 = v2_19;
                                                                com.yunke.api.live.a.a.n(((float) v5_19), ((float) v0_13));
                                                                v4_1.I$0 = v5_19;
                                                                v4_1.I$1 = v0_13;
                                                                v4_1.label = 3;
                                                                if (kotlinx.coroutines.DelayKt.b(150, v4_1) != v1_7) {
                                                                    com.yunke.api.live.a.a.m(((float) v5_19), ((float) v0_13));
                                                                    v4_1.label = 4;
                                                                    if (kotlinx.coroutines.DelayKt.b(100, v4_1) == v1_7) {
                                                                        return v1_7;
                                                                    }
                                                                } else {
                                                                    return v1_7;
                                                                }
                                                            } else {
                                                                return v1_7;
                                                            }
                                                        } else {
                                                            v0_3.l();
                                                            v4_1.I$0 = v3_5;
                                                            v4_1.I$1 = v12_1;
                                                            v4_1.I$2 = v5_19;
                                                            v4_1.I$3 = v2_19;
                                                            v4_1.label = 1;
                                                            v1_7 = v18_1;
                                                            if (kotlinx.coroutines.DelayKt.b(50, v4_1) != v1_7) {
                                                                v0_7 = v2_19;
                                                                v6_18 = v3_5;
                                                                v2_20 = v12_1;
                                                                v12_1 = v2_20;
                                                                v3_5 = v6_18;
                                                                v2_19 = v0_7;
                                                            } else {
                                                                return v1_7;
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                    if (v7_10 == 108511772) {
                                                        v7_1 = v20;
                                                        if (p25.equals(v7_1)) {
                                                        }
                                                    } else {
                                                        v7_1 = v20;
                                                    }
                                                }
                                                v18_0 = 4605380978949069210;
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                    if (v8_12 == 108511772) {
                                        if (p25.equals("right")) {
                                        } else {
                                        }
                                    }
                                }
                                v20 = "right";
                            }
                        }
                    } else {
                        v18_1 = v5_8;
                        v8_6 = this.d(p25, v3_5, v12_1, 100);
                    }
                } else {
                    int v2_21 = new Object[0];
                    timber.log.Timber.a.d("无障碍服务未连接，无法执行滚动操作", v2_21);
                    return d4.a.a(0);
                }
            } else {
                if (v6_4 == 1) {
                    v0_7 = v4_1.I$3;
                    long v1_9 = v4_1.I$2;
                    v2_20 = v4_1.I$1;
                    v6_18 = v4_1.I$0;
                    kotlin.e.b(v3_0);
                    v5_19 = v1_9;
                    v1_7 = v5_8;
                } else {
                    if (v6_4 == 2) {
                        v0_13 = v4_1.I$1;
                        long v1_10 = v4_1.I$0;
                        kotlin.e.b(v3_0);
                        v5_19 = v1_10;
                        v1_7 = v5_8;
                    } else {
                        if (v6_4 == 3) {
                            v0_13 = v4_1.I$1;
                            long v1_11 = v4_1.I$0;
                            kotlin.e.b(v3_0);
                            v5_19 = v1_11;
                            v1_7 = v5_8;
                        } else {
                            if (v6_4 != 4) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            } else {
                                kotlin.e.b(v3_0);
                            }
                        }
                    }
                }
            }
        } catch (kotlin.Pair v0_19) {
            Object[] v3_9 = new Object[0];
            timber.log.Timber.a.f(v0_19, "执行滚动手势失败", v3_9);
            try {
                com.yunke.api.live.a.a.l();
                int v6_23 = 0;
            } catch (kotlin.Pair v0_21) {
                v6_23 = 0;
                Object[] v3_10 = new Object[0];
                timber.log.Timber.a.f(v0_21, "清理拖拽状态失败", v3_10);
            }
            return d4.a.a(v6_23);
        }
        int v2_30 = new Object[0];
        timber.log.Timber.a.a("滚动手势执行完成", v2_30);
        return d4.a.a(1);
    }

    public final boolean B(String p4)
    {
        if (com.yunke.api.live.a.c != null) {
            int v3_5 = com.yunke.rpa.util.By.a.c("android.widget.EditText").s(200);
            if (v3_5 == 0) {
                return 0;
            } else {
                v3_5.setText(p4);
                return 1;
            }
        } else {
            long v1_0 = new Object[0];
            timber.log.Timber.a.d("无障碍服务未连接，无法执行滚动操作", v1_0);
            return 0;
        }
    }

    public final void C()
    {
        this.c = this.s(this.a);
        Object[] v0_5 = this.r(this.a);
        this.d = v0_5;
        String v4_3 = this.c;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("屏幕尺寸: ");
        v2_1.append(v4_3);
        v2_1.append("x");
        v2_1.append(v0_5);
        Object[] v0_3 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v0_3);
        return;
    }

    public final int d(String p6, int p7, int p8, int p9)
    {
        int v0 = p6.hashCode();
        if (v0 == 3739) {
            if (p6.equals("up")) {
                int v5_1 = this.d;
                return kotlin.ranges.a.d(kotlin.ranges.a.h(((v5_1 - p9) - p8), ((int) (((double) v5_1) * 4603579539098121011))), 300);
            }
        } else {
            if (v0 == 3089570) {
                if (p6.equals("down")) {
                    return kotlin.ranges.a.d(kotlin.ranges.a.h((p8 - p9), ((int) (((double) this.d) * 4603579539098121011))), 300);
                }
            } else {
                if (v0 == 3317767) {
                    if (p6.equals("left")) {
                        int v5_11 = this.c;
                        return kotlin.ranges.a.d(kotlin.ranges.a.h(((v5_11 - p9) - p7), ((int) (((double) v5_11) * 4603579539098121011))), 300);
                    }
                } else {
                    if ((v0 == 108511772) && (p6.equals("right"))) {
                        return kotlin.ranges.a.d(kotlin.ranges.a.h((p7 - p9), ((int) (((double) this.c) * 4603579539098121011))), 300);
                    }
                }
            }
        }
        return 300;
    }

    public final kotlin.Pair e(int p3, int p4)
    {
        if ((this.c == 0) || (this.d == 0)) {
            this.C();
        }
        return com.yunke.guitask.action.a.a.a(p3, p4, this.c, this.d);
    }

    public final Object f(com.yunke.guitask.api.ParsedAction p8, kotlin.coroutines.c p9)
    {
        String v0_6;
        if (!(p9 instanceof com.yunke.guitask.action.ActionExecutor$execute$1)) {
            v0_6 = new com.yunke.guitask.action.ActionExecutor$execute$1(this, p9);
        } else {
            v0_6 = ((com.yunke.guitask.action.ActionExecutor$execute$1) p9);
            Object v1_2 = ((com.yunke.guitask.action.ActionExecutor$execute$1) p9).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.guitask.action.ActionExecutor$execute$1) p9).label = (v1_2 - -2147483648);
            }
        }
        Boolean v9_2 = v0_6.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        String v2_0 = v0_6.label;
        boolean v5 = 1;
        boolean v6 = 0;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v9_2);
                Boolean v9_11 = p8.getAction();
                switch (v9_11.hashCode()) {
                    case -1573756604:
                        if (v9_11.equals("open_app_detail")) {
                            v5 = this.k(p8);
                            v6 = v5;
                        } else {
                        }
                        break;
                    case -907680051:
                        if (v9_11.equals("scroll")) {
                            v0_6.label = 1;
                            v9_2 = this.n(p8, v0_6);
                            if (v9_2 != v1_1) {
                                v5 = ((Boolean) v9_2).booleanValue();
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case -673660814:
                        if (v9_11.equals("finished")) {
                            String v8_6 = p8.getParams().get("content");
                            Boolean v9_22 = new StringBuilder();
                            v9_22.append("任务完成: ");
                            v9_22.append(v8_6);
                            Boolean v9_23 = new Object[0];
                            timber.log.Timber.a.a(v9_22.toString(), v9_23);
                        } else {
                        }
                        break;
                    case -504325460:
                        if (v9_11.equals("open_app")) {
                            v5 = this.j(p8);
                        } else {
                        }
                        break;
                    case -326696768:
                        if (v9_11.equals("long_press")) {
                            v5 = this.i(p8);
                        } else {
                        }
                        break;
                    case 3091764:
                        if (v9_11.equals("drag")) {
                            v0_6.label = 3;
                            v9_2 = this.h(p8, v0_6);
                            if (v9_2 != v1_1) {
                                v5 = ((Boolean) v9_2).booleanValue();
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 3575610:
                        if (v9_11.equals("type")) {
                            v5 = this.o(p8);
                        } else {
                        }
                        break;
                    case 94750088:
                        if (!v9_11.equals("click")) {
                        } else {
                            v5 = this.g(p8);
                        }
                        break;
                    case 928292664:
                        if (v9_11.equals("force_stop_app")) {
                            v0_6.label = 2;
                            v9_2 = this.p(p8, v0_6);
                            if (v9_2 != v1_1) {
                                v5 = ((Boolean) v9_2).booleanValue();
                            } else {
                                return v1_1;
                            }
                        } else {
                        }
                    case 1870941027:
                        if (v9_11.equals("press_back")) {
                            v5 = this.l();
                        } else {
                        }
                        break;
                    case 1871133531:
                        if (v9_11.equals("press_home")) {
                            v5 = this.m();
                        } else {
                        }
                        break;
                    default:
                }
                String v8_1 = p8.getAction();
                Boolean v9_5 = new StringBuilder();
                v9_5.append("未知的Action类型: ");
                v9_5.append(v8_1);
                Boolean v9_6 = new Object[0];
                timber.log.Timber.a.r(v9_5.toString(), v9_6);
                v5 = 0;
            } else {
                if (v2_0 == 1) {
                    kotlin.e.b(v9_2);
                } else {
                    if (v2_0 == 2) {
                        kotlin.e.b(v9_2);
                    } else {
                        if (v2_0 != 3) {
                            Boolean v7_2 = new IllegalStateException;
                            v7_2("call to \'resume\' before \'invoke\' with coroutine");
                            throw v7_2;
                        } else {
                            kotlin.e.b(v9_2);
                        }
                    }
                }
            }
        } catch (Boolean v7_3) {
            String v0_3 = new Object[0];
            timber.log.Timber.a.f(v7_3, "执行Action失败", v0_3);
        }
        return d4.a.a(v6);
    }

    public final boolean g(com.yunke.guitask.api.ParsedAction p9)
    {
        int v9_2;
        int v9_7 = ((String) p9.getParams().get("point"));
        if (v9_7 == 0) {
            v9_2 = 0;
        } else {
            v9_2 = com.yunke.guitask.action.a.a.e(v9_7);
        }
        if (v9_2 != 0) {
            kotlin.Pair v1_3 = this.e(((Number) v9_2.getFirst()).intValue(), ((Number) v9_2.getSecond()).intValue());
            String v3_0 = v9_2.getFirst();
            int v9_3 = v9_2.getSecond();
            Object v4 = v1_3.getFirst();
            Object v5 = v1_3.getSecond();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("执行点击: 相对坐标(");
            v6_1.append(v3_0);
            v6_1.append(", ");
            v6_1.append(v9_3);
            v6_1.append(") -> 绝对坐标(");
            v6_1.append(v4);
            v6_1.append(", ");
            v6_1.append(v5);
            v6_1.append(")");
            int v0_2 = new Object[0];
            timber.log.Timber.a.a(v6_1.toString(), v0_2);
            return this.t(((Number) v1_3.getFirst()).intValue(), ((Number) v1_3.getSecond()).intValue());
        } else {
            kotlin.Pair v1_4 = new Object[0];
            timber.log.Timber.a.d("点击操作缺少point参数", v1_4);
            return 0;
        }
    }

    public final Object h(com.yunke.guitask.api.ParsedAction p13, kotlin.coroutines.c p14)
    {
        String v0_1;
        String v0_4 = ((String) p13.getParams().get("start_point"));
        String v1_2 = 0;
        if (v0_4 == null) {
            v0_1 = 0;
        } else {
            v0_1 = com.yunke.guitask.action.a.a.e(v0_4);
        }
        Number v13_11 = ((String) p13.getParams().get("end_point"));
        if (v13_11 != null) {
            v1_2 = com.yunke.guitask.action.a.a.e(v13_11);
        }
        if ((v0_1 != null) && (v1_2 != null)) {
            kotlin.Pair v2_4 = this.e(((Number) v0_1.getFirst()).intValue(), ((Number) v0_1.getSecond()).intValue());
            kotlin.Pair v3_6 = this.e(((Number) v1_2.getFirst()).intValue(), ((Number) v1_2.getSecond()).intValue());
            Boolean v4_4 = timber.log.Timber.a;
            int v5_1 = v0_1.getFirst();
            String v0_5 = v0_1.getSecond();
            int v6_1 = v1_2.getFirst();
            String v1_3 = v1_2.getSecond();
            int v7_2 = new StringBuilder();
            v7_2.append("执行拖拽: 相对坐标(");
            v7_2.append(v5_1);
            v7_2.append(", ");
            v7_2.append(v0_5);
            v7_2.append(") -> (");
            v7_2.append(v6_1);
            v7_2.append(", ");
            v7_2.append(v1_3);
            v7_2.append(")");
            int v7_3 = new Object[0];
            v4_4.a(v7_2.toString(), v7_3);
            int v6_3 = v2_4.getFirst();
            int v7_4 = v2_4.getSecond();
            int v8_2 = v3_6.getFirst();
            String v9_1 = v3_6.getSecond();
            StringBuilder v10_1 = new StringBuilder();
            v10_1.append("绝对坐标: (");
            v10_1.append(v6_3);
            v10_1.append(", ");
            v10_1.append(v7_4);
            v10_1.append(") -> (");
            v10_1.append(v8_2);
            v10_1.append(", ");
            v10_1.append(v9_1);
            v10_1.append(")");
            Number v13_13 = new Object[0];
            v4_4.a(v10_1.toString(), v13_13);
            return this.v(((Number) v2_4.getFirst()).intValue(), ((Number) v2_4.getSecond()).intValue(), ((Number) v3_6.getFirst()).intValue(), ((Number) v3_6.getSecond()).intValue(), p14);
        } else {
            String v0_2 = new Object[0];
            timber.log.Timber.a.d("拖拽操作缺少start_point或end_point参数", v0_2);
            return d4.a.a(0);
        }
    }

    public final boolean i(com.yunke.guitask.api.ParsedAction p9)
    {
        int v9_2;
        int v9_7 = ((String) p9.getParams().get("point"));
        if (v9_7 == 0) {
            v9_2 = 0;
        } else {
            v9_2 = com.yunke.guitask.action.a.a.e(v9_7);
        }
        if (v9_2 != 0) {
            kotlin.Pair v1_3 = this.e(((Number) v9_2.getFirst()).intValue(), ((Number) v9_2.getSecond()).intValue());
            String v3_0 = v9_2.getFirst();
            int v9_3 = v9_2.getSecond();
            Object v4 = v1_3.getFirst();
            Object v5 = v1_3.getSecond();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("执行长按: 相对坐标(");
            v6_1.append(v3_0);
            v6_1.append(", ");
            v6_1.append(v9_3);
            v6_1.append(") -> 绝对坐标(");
            v6_1.append(v4);
            v6_1.append(", ");
            v6_1.append(v5);
            v6_1.append(")");
            int v0_2 = new Object[0];
            timber.log.Timber.a.a(v6_1.toString(), v0_2);
            return this.w(((Number) v1_3.getFirst()).intValue(), ((Number) v1_3.getSecond()).intValue());
        } else {
            kotlin.Pair v1_4 = new Object[0];
            timber.log.Timber.a.d("长按操作缺少point参数", v1_4);
            return 0;
        }
    }

    public final boolean j(com.yunke.guitask.api.ParsedAction p5)
    {
        Object[] v5_6 = ((String) p5.getParams().get("app_name"));
        if ((v5_6 != null) && (v5_6.length() != 0)) {
            timber.log.Timber$a v1_0 = timber.log.Timber.a;
            android.content.Context v2_1 = new StringBuilder();
            v2_1.append("执行打开应用: ");
            v2_1.append(v5_6);
            Object[] v3_1 = new Object[0];
            v1_0.a(v2_1.toString(), v3_1);
            Object[] v5_2 = this.q(this.a, v5_6);
            if (v5_2 != null) {
                return this.x(v5_2);
            } else {
                Object[] v5_3 = new Object[0];
                v1_0.a("执行打开应用: 包名未找到", v5_3);
                return 0;
            }
        } else {
            timber.log.Timber$a v1_1 = new Object[0];
            timber.log.Timber.a.d("打开应用操作缺少app_name参数", v1_1);
            return 0;
        }
    }

    public final boolean k(com.yunke.guitask.api.ParsedAction p5)
    {
        timber.log.Timber$a v5_6 = ((String) p5.getParams().get("app_name"));
        if ((v5_6 != null) && (v5_6.length() != 0)) {
            Object[] v2_1 = new StringBuilder();
            v2_1.append("执行打开应用详情: ");
            v2_1.append(v5_6);
            Object[] v3_1 = new Object[0];
            timber.log.Timber.a.a(v2_1.toString(), v3_1);
            try {
                timber.log.Timber$a v5_2 = this.q(this.a, v5_6);
            } catch (boolean v4_3) {
                Object[] v2_3 = new Object[0];
                timber.log.Timber.a.f(v4_3, "打开应用详情失败", v2_3);
                return 0;
            }
            if (v5_2 != null) {
                if (v5_2.length() != 0) {
                    return com.yunke.rpa.util.d.e(this.a, v5_2);
                } else {
                }
            }
            return 0;
        } else {
            String v1_4 = new Object[0];
            timber.log.Timber.a.d("打开应用详情操作缺少app_name参数", v1_4);
            return 0;
        }
    }

    public final boolean l()
    {
        return this.y();
    }

    public final boolean m()
    {
        return this.z();
    }

    public final Object n(com.yunke.guitask.api.ParsedAction p11, kotlin.coroutines.c p12)
    {
        String v0_5;
        String v0_7 = ((String) p11.getParams().get("start_box"));
        if (v0_7 == null) {
            String v0_4 = ((String) p11.getParams().get("point"));
            if (v0_4 == null) {
                v0_5 = 0;
            } else {
                v0_5 = com.yunke.guitask.action.a.a.e(v0_4);
            }
        } else {
            v0_5 = com.yunke.guitask.action.a.a.e(v0_7);
            if (v0_5 == null) {
            }
        }
        kotlin.Pair v1_5 = ((String) p11.getParams().get("direction"));
        if (v1_5 == null) {
            v1_5 = "down";
        }
        String v5 = v1_5;
        String v6_1 = ((String) p11.getParams().get("distance"));
        if (v0_5 != null) {
            kotlin.Pair v1_10 = this.e(((Number) v0_5.getFirst()).intValue(), ((Number) v0_5.getSecond()).intValue());
            int v3_0 = v0_5.getFirst();
            String v0_8 = v0_5.getSecond();
            int v4_0 = v1_10.getFirst();
            String v7_0 = v1_10.getSecond();
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("执行滚动: 相对坐标(");
            v8_1.append(v3_0);
            v8_1.append(", ");
            v8_1.append(v0_8);
            v8_1.append(") -> 绝对坐标(");
            v8_1.append(v4_0);
            v8_1.append(", ");
            v8_1.append(v7_0);
            v8_1.append("), 方向: ");
            v8_1.append(v5);
            v8_1.append(", 距离: ");
            v8_1.append(v6_1);
            Number v11_4 = new Object[0];
            timber.log.Timber.a.a(v8_1.toString(), v11_4);
            return this.A(((Number) v1_10.getFirst()).intValue(), ((Number) v1_10.getSecond()).intValue(), v5, v6_1, p12);
        } else {
            String v0_1 = new Object[0];
            timber.log.Timber.a.d("滚动操作缺少start_box或point参数", v0_1);
            return d4.a.a(0);
        }
    }

    public final boolean o(com.yunke.guitask.api.ParsedAction p5)
    {
        String v5_4 = ((String) p5.getParams().get("content"));
        if ((v5_4 != null) && (v5_4.length() != 0)) {
            String v2_1 = new StringBuilder();
            v2_1.append("执行输入: ");
            v2_1.append(v5_4);
            Object[] v0_0 = new Object[0];
            timber.log.Timber.a.a(v2_1.toString(), v0_0);
            return this.B(v5_4);
        } else {
            timber.log.Timber$a v1_1 = new Object[0];
            timber.log.Timber.a.d("输入操作缺少content参数", v1_1);
            return 0;
        }
    }

    public final Object p(com.yunke.guitask.api.ParsedAction p18, kotlin.coroutines.c p19)
    {
        timber.log.Timber$a v2_1;
        if (!(p19 instanceof com.yunke.guitask.action.ActionExecutor$forceStopApp$1)) {
            v2_1 = new com.yunke.guitask.action.ActionExecutor$forceStopApp$1(this, p19);
        } else {
            v2_1 = ((com.yunke.guitask.action.ActionExecutor$forceStopApp$1) p19);
            Object v3_30 = ((com.yunke.guitask.action.ActionExecutor$forceStopApp$1) p19).label;
            if ((v3_30 & -2147483648) == 0) {
            } else {
                ((com.yunke.guitask.action.ActionExecutor$forceStopApp$1) p19).label = (v3_30 - -2147483648);
            }
        }
        com.yunke.guitask.action.ActionExecutor$forceStopApp$1 v6 = v2_1;
        try {
            Object v3_0;
            Object v3_19;
            Object v3_10;
            int v1_3;
            int v0_11;
            Object v3_22;
            Object v3_18;
            int v1_4 = v6.result;
            timber.log.Timber$a v2_2 = kotlin.coroutines.intrinsics.a.e();
            int v10 = 1;
            switch (v6.label) {
                case 0:
                    kotlin.e.b(v1_4);
                    v1_3 = ((String) p18.getParams().get("app_name"));
                    if ((v1_3 != 0) && (v1_3.length() != 0)) {
                        timber.log.Timber$a v5_8 = new StringBuilder();
                        v5_8.append("执行强制停止app: ");
                        v5_8.append(v1_3);
                        StringBuilder v7_3 = new Object[0];
                        timber.log.Timber.a.a(v5_8.toString(), v7_3);
                        int v0_19 = this.q(this.a, v1_3);
                        if ((v0_19 != 0) && (v0_19.length() != 0)) {
                            com.yunke.rpa.util.d.e(com.yunke.base.YKAppContext.Companion.getContext(), v0_19);
                            v6.L$0 = v1_3;
                            v6.label = 1;
                            if (kotlinx.coroutines.DelayKt.b(1000, v6) != v2_2) {
                                v0_11 = v1_3;
                                int v1_2 = com.yunke.base.YKAppContext.Companion.getContext().getString(com.yunke.guitask.R$string.rpa_force_stop);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getString(...)");
                                v6.L$0 = v0_11;
                                v6.label = 2;
                                v1_3 = 0;
                                v3_0 = com.yunke.rpa.util.ByKt.f(com.yunke.rpa.util.ByKt.a, v1_2, 0, v6, 2, 0);
                                if (v3_0 != v2_2) {
                                    Object[] v4_1;
                                    Object v3_1 = ((com.yunke.rpa.model.UiObject) v3_0);
                                    if (v3_1 == null) {
                                        v4_1 = 0;
                                    } else {
                                        v3_1.clicks();
                                        v4_1 = kotlin.l.a;
                                    }
                                    Object v3_3;
                                    if (v3_1 != null) {
                                        v3_3 = v1_3;
                                    } else {
                                        v3_3 = 1;
                                    }
                                    StringBuilder v7_2 = new StringBuilder();
                                    v7_2.append("startLive--------forceStopNode=");
                                    v7_2.append(v3_3);
                                    v7_2.append(" click=");
                                    v7_2.append(v4_1);
                                    Object[] v4_2 = new Object[v1_3];
                                    timber.log.Timber.a.a(v7_2.toString(), v4_2);
                                    v6.L$0 = v0_11;
                                    v6.label = 3;
                                    if (kotlinx.coroutines.DelayKt.b(1000, v6) != v2_2) {
                                        Object[] v4_5 = com.yunke.base.YKAppContext.Companion.getContext().getString(com.yunke.guitask.R$string.rpa_force_stop);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "getString(...)");
                                        Object v3_9 = com.yunke.rpa.util.ByKt.a.j(v4_5);
                                        v6.L$0 = v0_11;
                                        v6.label = 4;
                                        v3_10 = v3_9.v(500, v6);
                                        if (v3_10 != v2_2) {
                                            Object v3_11 = ((com.yunke.rpa.model.UiObject) v3_10);
                                            if (v3_11 != null) {
                                                d4.a.a(v3_11.click());
                                            }
                                            v6.L$0 = v0_11;
                                            v6.label = 5;
                                            if (kotlinx.coroutines.DelayKt.b(1000, v6) != v2_2) {
                                                Object[] v4_9 = com.yunke.base.YKAppContext.Companion.getContext().getString(com.yunke.guitask.R$string.rpa_sure);
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_9, "getString(...)");
                                                Object v3_17 = com.yunke.rpa.util.ByKt.a.j(v4_9);
                                                v6.L$0 = v0_11;
                                                v6.label = 6;
                                                v3_18 = v3_17.v(500, v6);
                                                if (v3_18 != v2_2) {
                                                    v3_19 = ((com.yunke.rpa.model.UiObject) v3_18);
                                                    if (v3_19 != null) {
                                                        if (v3_19 != null) {
                                                            v3_19.clicks();
                                                        }
                                                        v6.L$0 = v0_11;
                                                        v6.label = 8;
                                                        if (kotlinx.coroutines.DelayKt.b(500, v6) != v2_2) {
                                                            Object v3_26 = new StringBuilder();
                                                            v3_26.append("执行强制停止app: ");
                                                            v3_26.append(v0_11);
                                                            v3_26.append(" 完成");
                                                            Object v3_27 = new Object[v1_3];
                                                            timber.log.Timber.a.a(v3_26.toString(), v3_27);
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        Object[] v4_13 = com.yunke.base.YKAppContext.Companion.getContext().getString(com.yunke.guitask.R$string.rpa_force_stop);
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_13, "getString(...)");
                                                        Object v3_21 = com.yunke.rpa.util.ByKt.a.j(v4_13);
                                                        v6.L$0 = v0_11;
                                                        v6.label = 7;
                                                        v3_22 = v3_21.v(500, v6);
                                                        if (v3_22 != v2_2) {
                                                            v3_19 = ((com.yunke.rpa.model.UiObject) v3_22);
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
                                return v2_2;
                            }
                        } else {
                            return d4.a.a(0);
                        }
                    } else {
                        Object v3_29 = new Object[0];
                        timber.log.Timber.a.d("强制停止app操作缺少app_name参数", v3_29);
                        return d4.a.a(0);
                    }
                case 1:
                    v0_11 = ((String) v6.L$0);
                    kotlin.e.b(v1_4);
                    break;
                case 2:
                    v0_11 = ((String) v6.L$0);
                    kotlin.e.b(v1_4);
                    v3_0 = v1_4;
                    v1_3 = 0;
                    break;
                case 3:
                    v0_11 = ((String) v6.L$0);
                    kotlin.e.b(v1_4);
                    v1_3 = 0;
                    break;
                case 4:
                    v0_11 = ((String) v6.L$0);
                    kotlin.e.b(v1_4);
                    v3_10 = v1_4;
                    v1_3 = 0;
                    break;
                case 5:
                    v0_11 = ((String) v6.L$0);
                    kotlin.e.b(v1_4);
                    v1_3 = 0;
                    break;
                case 6:
                    v0_11 = ((String) v6.L$0);
                    kotlin.e.b(v1_4);
                    v3_18 = v1_4;
                    v1_3 = 0;
                    break;
                case 7:
                    v0_11 = ((String) v6.L$0);
                    kotlin.e.b(v1_4);
                    v3_22 = v1_4;
                    v1_3 = 0;
                    break;
                case 8:
                    v0_11 = ((String) v6.L$0);
                    kotlin.e.b(v1_4);
                    v1_3 = 0;
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (int v0_3) {
            v1_3 = 0;
            Object[] v4_15 = new Object[v1_3];
            timber.log.Timber.a.f(v0_3, "打开应用详情失败", v4_15);
            v10 = v1_3;
        }
        return d4.a.a(v10);
    }

    public final String q(android.content.Context p4, String p5)
    {
        if (!kotlin.text.t.F(p5, "com.", 0, 2, 0)) {
            switch (p5.hashCode()) {
                case -1109706535:
                    if (p5.equals("lazada")) {
                        return "com.lazada.android";
                    } else {
                    }
                case 786368:
                    if (p5.equals("快手")) {
                        return "com.smile.gifmaker";
                    } else {
                    }
                case 821277:
                    if (p5.equals("抖音")) {
                        return "com.ss.android.ugc.aweme";
                    } else {
                    }
                case 1034516:
                    if (p5.equals("美团")) {
                        return "com.meituan.mliveanchor";
                    } else {
                    }
                case 1141616:
                    if (p5.equals("设置")) {
                        return "com.android.settings";
                    } else {
                    }
                case 23672915:
                    if (p5.equals("小红书")) {
                        return "com.xingin.xhs";
                    } else {
                    }
                case 35126732:
                    if (p5.equals("视频号")) {
                        return "com.tencent.mm";
                    } else {
                    }
                default:
            }
            return com.yunke.rpa.util.d.b(p4, p5);
        } else {
            return p5;
        }
    }

    public final int r(android.content.Context p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        int v0_6 = ((android.view.WindowManager) p1.getSystemService("window"));
        if (v0_6 != 0) {
            android.graphics.Point v1_2 = new android.graphics.Point();
            v0_6.getDefaultDisplay().getRealSize(v1_2);
            return v1_2.y;
        } else {
            return -1;
        }
    }

    public final int s(android.content.Context p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        int v0_6 = ((android.view.WindowManager) p1.getSystemService("window"));
        if (v0_6 != 0) {
            android.graphics.Point v1_2 = new android.graphics.Point();
            v0_6.getDefaultDisplay().getRealSize(v1_2);
            return v1_2.x;
        } else {
            return -1;
        }
    }

    public final boolean t(int p3, int p4)
    {
        try {
            return this.u(p3, p4);
        } catch (Exception v2_2) {
            Object[] v1 = new Object[0];
            timber.log.Timber.a.f(v2_2, "执行点击失败", v1);
            return 0;
        }
    }

    public final boolean u(int p3, int p4)
    {
        if (com.yunke.api.live.a.c != null) {
            com.yunke.api.live.a.a.g(((float) p3), ((float) p4));
            return 1;
        } else {
            float v3_3 = timber.log.Timber.a;
            String v0_1 = new Object[0];
            v3_3.d("无障碍服务未连接，无法执行点击操作", v0_1);
            String v0_2 = new Object[0];
            v3_3.d("请确保已在系统设置中开启无障碍服务", v0_2);
            return 0;
        }
    }

    public final Object v(int p10, int p11, int p12, int p13, kotlin.coroutines.c p14)
    {
        com.yunke.guitask.action.ActionExecutor$performDrag$1 v0_2;
        if (!(p14 instanceof com.yunke.guitask.action.ActionExecutor$performDrag$1)) {
            v0_2 = new com.yunke.guitask.action.ActionExecutor$performDrag$1(this, p14);
        } else {
            v0_2 = ((com.yunke.guitask.action.ActionExecutor$performDrag$1) p14);
            Object[] v1_3 = ((com.yunke.guitask.action.ActionExecutor$performDrag$1) p14).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.guitask.action.ActionExecutor$performDrag$1) p14).label = (v1_3 - -2147483648);
            }
        }
        Boolean v9_1 = v0_2.result;
        Object v14_1 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_1 = v0_2.label;
        if (v1_1 == null) {
            kotlin.e.b(v9_1);
            if (com.yunke.api.live.a.c != null) {
                String v6_1 = new StringBuilder();
                v6_1.append("执行拖拽: (");
                v6_1.append(p10);
                v6_1.append(", ");
                v6_1.append(p11);
                v6_1.append(") -> (");
                v6_1.append(p12);
                v6_1.append(", ");
                v6_1.append(p13);
                v6_1.append(")");
                Object[] v1_4 = new Object[0];
                timber.log.Timber.a.a(v6_1.toString(), v1_4);
                com.yunke.api.live.a.a.k(((float) p10), ((float) p11));
                v0_2.I$0 = p12;
                v0_2.I$1 = p13;
                v0_2.label = 1;
                if (kotlinx.coroutines.DelayKt.b(50, v0_2) != v14_1) {
                    com.yunke.api.live.a.a.n(((float) p12), ((float) p13));
                    v0_2.label = 2;
                    if (kotlinx.coroutines.DelayKt.b(50, v0_2) == v14_1) {
                        return v14_1;
                    }
                }
            } else {
                float v11_2 = new Object[0];
                timber.log.Timber.a.d("无障碍服务未连接，无法执行拖拽操作", v11_2);
                return d4.a.a(0);
            }
        } else {
            if (v1_1 == 1) {
                p13 = v0_2.I$1;
                p12 = v0_2.I$0;
                kotlin.e.b(v9_1);
            } else {
                if (v1_1 != 2) {
                    Boolean v9_10 = new IllegalStateException;
                    v9_10("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_10;
                } else {
                    kotlin.e.b(v9_1);
                }
            }
        }
        com.yunke.api.live.a.a.l();
        return d4.a.a(1);
    }

    public final boolean w(int p9, int p10)
    {
        if (com.yunke.api.live.a.c != null) {
            com.yunke.api.live.a.i(com.yunke.api.live.a.a, ((float) p9), ((float) p10), 0, 4, 0);
            return 1;
        } else {
            Object[] v0 = new Object[0];
            timber.log.Timber.a.d("无障碍服务未连接，无法执行长按操作", v0);
            return 0;
        }
    }

    public final boolean x(String p4)
    {
        try {
            return com.yunke.rpa.util.d.d(this.a, p4);
        } catch (Exception v3_3) {
            Object[] v2 = new Object[0];
            timber.log.Timber.a.f(v3_3, "打开应用失败", v2);
            return 0;
        }
    }

    public final boolean y()
    {
        if (com.yunke.api.live.a.c != null) {
            try {
                com.yunke.api.live.a.a.f();
                return 1;
            } catch (Exception v4_4) {
                Object[] v3 = new Object[0];
                timber.log.Timber.a.f(v4_4, "返回操作失败", v3);
                return 0;
            }
        } else {
            String v2_0 = new Object[0];
            timber.log.Timber.a.d("无障碍服务未连接，无法执行返回操作", v2_0);
            return 0;
        }
    }

    public final boolean z()
    {
        if (com.yunke.api.live.a.c != null) {
            try {
                com.yunke.api.live.a.a.j();
                return 1;
            } catch (Exception v4_4) {
                Object[] v3 = new Object[0];
                timber.log.Timber.a.f(v4_4, "返回主屏幕失败", v3);
                return 0;
            }
        } else {
            String v2_0 = new Object[0];
            timber.log.Timber.a.d("无障碍服务未连接，无法执行返回主屏幕操作", v2_0);
            return 0;
        }
    }
}
