package com.yunke.helper.script;
public final class StepExecutionEngine {
    public static final com.yunke.helper.script.StepExecutionEngine a;
    public static final int b;

    static StepExecutionEngine()
    {
        com.yunke.helper.script.StepExecutionEngine.a = new com.yunke.helper.script.StepExecutionEngine();
        return;
    }

    private StepExecutionEngine()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.script.StepExecutionEngine p0, com.yunke.helper.script.StepExecutionEngine$StepResult p1, com.yunke.helper.script.StepExecutionEngine$a p2, java.util.List p3, int p4, Object p5, kotlin.coroutines.Continuation p6)
    {
        return p0.g(p1, p2, p3, p4, p5, p6);
    }

    public static final synthetic Object b(com.yunke.helper.script.StepExecutionEngine p0, com.yunke.helper.script.StepExecutionEngine$a p1, java.util.List p2, Object p3, int p4, kotlin.coroutines.Continuation p5)
    {
        return p0.h(p1, p2, p3, p4, p5);
    }

    public static synthetic com.yunke.helper.script.StepExecutionEngine$Step d(com.yunke.helper.script.StepExecutionEngine p1, String p2, kotlin.jvm.functions.Function2 p3, kotlin.jvm.functions.Function2 p4, kotlin.jvm.functions.Function2 p5, int p6, kotlin.jvm.functions.Function2 p7, int p8, Object p9)
    {
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 3;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        return p1.c(p2, p3, p4, p5, p6, p7);
    }

    public static synthetic Object f(com.yunke.helper.script.StepExecutionEngine p9, java.util.List p10, Object p11, int p12, boolean p13, kotlin.jvm.functions.Function2 p14, kotlin.jvm.functions.Function2 p15, kotlin.jvm.functions.Function3 p16, kotlin.coroutines.Continuation p17, int p18, Object p19)
    {
        if ((p18 & 4) != 0) {
            p12 = 10;
        }
        if ((p18 & 8) != 0) {
            p13 = 1;
        }
        kotlin.jvm.functions.Function2 v5;
        if ((p18 & 16) == 0) {
            v5 = p14;
        } else {
            v5 = 0;
        }
        kotlin.jvm.functions.Function2 v6;
        if ((p18 & 32) == 0) {
            v6 = p15;
        } else {
            v6 = 0;
        }
        kotlin.jvm.functions.Function3 v7;
        if ((p18 & 64) == 0) {
            v7 = p16;
        } else {
            v7 = 0;
        }
        return p9.e(p10, p11, p12, p13, v5, v6, v7, p17);
    }

    private final Object g(com.yunke.helper.script.StepExecutionEngine$StepResult p6, com.yunke.helper.script.StepExecutionEngine$a p7, java.util.List p8, int p9, Object p10, kotlin.coroutines.Continuation p11)
    {
        if (!(p6 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$Success)) {
            int v1 = 0;
            if (!(p6 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo)) {
                if (!(p6 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex)) {
                    if (!(p6 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$Abort)) {
                        if (!(p6 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$Failure)) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            Boolean v6_18 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) p6).d();
                            StringBuilder v7_3 = new StringBuilder();
                            v7_3.append("AI决策：需要重试 - ");
                            v7_3.append(v6_18);
                            com.yunke.util.j.a("StepEngine", v7_3.toString());
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        Boolean v6_22 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$Abort) p6).d();
                        StringBuilder v7_5 = new StringBuilder();
                        v7_5.append("AI决策：终止流程 - ");
                        v7_5.append(v6_22);
                        com.yunke.util.j.c("StepEngine", v7_5.toString());
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                } else {
                    String v8_9 = p8.size();
                    StringBuilder v10_3 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) p6).f();
                    if ((v10_3 < null) || (v10_3 >= v8_9)) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        if (((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) p6).f() > p9) {
                            v1 = 1;
                        }
                        String v8_12 = (((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) p6).f() + 1);
                        StringBuilder v9_4 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) p6).e();
                        StringBuilder v10_5 = new StringBuilder();
                        v10_5.append("AI决策：跳转到第");
                        v10_5.append(v8_12);
                        v10_5.append("步, 原因: ");
                        v10_5.append(v9_4);
                        com.yunke.util.j.a("StepEngine", v10_5.toString());
                        p7.o(((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) p6).f(), v1);
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
            } else {
                String v8_15 = p8.iterator();
                StringBuilder v10_1 = 0;
                while (v8_15.hasNext()) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.script.StepExecutionEngine$Step) v8_15.next()).n(), ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo) p6).f())) {
                        v10_1++;
                    }
                    if (v10_1 == -1) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                        if (v10_1 > p9) {
                            v1 = 1;
                        }
                        String v8_1 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo) p6).f();
                        Boolean v6_3 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo) p6).e();
                        StringBuilder v9_2 = new StringBuilder();
                        v9_2.append("AI决策：跳转到 ");
                        v9_2.append(v8_1);
                        v9_2.append(", 原因: ");
                        v9_2.append(v6_3);
                        com.yunke.util.j.a("StepEngine", v9_2.toString());
                        p7.o(v10_1, v1);
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                    }
                }
                v10_1 = -1;
            }
        } else {
            com.yunke.util.j.a("StepEngine", "AI决策：步骤实际已成功，继续下一步");
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("AI验证：步骤已成功");
            p7.m().add(kotlin.coroutines.jvm.internal.Boxing.boxInt(p9));
            p7.n().add(kotlin.coroutines.jvm.internal.Boxing.boxInt(p9));
            p7.l().put(kotlin.coroutines.jvm.internal.Boxing.boxInt(p9), "AI验证成功");
            p7.q((p7.i() + 1));
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
        }
    }

    private final Object h(com.yunke.helper.script.StepExecutionEngine$a p10, java.util.List p11, Object p12, int p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.script.StepExecutionEngine$d v0_2;
        if (!(p14 instanceof com.yunke.helper.script.StepExecutionEngine$d)) {
            v0_2 = new com.yunke.helper.script.StepExecutionEngine$d(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.script.StepExecutionEngine$d) p14);
            Object v1_2 = ((com.yunke.helper.script.StepExecutionEngine$d) p14).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.StepExecutionEngine$d) p14).f = (v1_2 - -2147483648);
            }
        }
        String v11_8;
        String v10_9;
        Exception v12_7;
        String v14_3;
        String v14_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.Set v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            v14_3 = ((com.yunke.helper.script.StepExecutionEngine$Step) p11.get(p13));
            java.util.Set v2_4 = ((Number) p10.k().getOrDefault(kotlin.coroutines.jvm.internal.Boxing.boxInt(p13), kotlin.coroutines.jvm.internal.Boxing.boxInt(0))).intValue();
            Integer v5_1 = v14_3.m();
            if (v2_4 >= v5_1) {
                if (!p10.m().isEmpty()) {
                    p10.k().remove(kotlin.coroutines.jvm.internal.Boxing.boxInt(p13));
                    String v13_12 = ((Number) p10.m().remove((p10.m().size() - 1))).intValue();
                    p10.n().remove(kotlin.coroutines.jvm.internal.Boxing.boxInt(v13_12));
                    p10.q(v13_12);
                    try {
                        String v10_15 = v14_3.o();
                    } catch (String v10_16) {
                        v12_7 = p11;
                        String v11_9 = v10_16;
                        v10_9 = v13_12;
                        String v11_10 = v11_9.getMessage();
                        String v13_6 = new StringBuilder();
                        v13_6.append("回退清理失败: ");
                        v13_6.append(v11_10);
                        com.yunke.util.j.c("StepEngine", v13_6.toString());
                        p11 = v12_7;
                    }
                    if (v10_15 == null) {
                        v10_9 = v13_12;
                        try {
                            Exception v12_8 = v14_3.n();
                            String v13_4 = new StringBuilder();
                            v13_4.append("执行步骤");
                            v13_4.append(v12_8);
                            v13_4.append("的回退清理");
                            com.yunke.util.j.a("StepEngine", v13_4.toString());
                        } catch (Exception v12_11) {
                            v12_7 = p11;
                            v11_9 = v12_11;
                        }
                    } else {
                        v0_2.a = p11;
                        v0_2.b = v14_3;
                        v0_2.c = v13_12;
                        v0_2.f = 1;
                        if (v10_15.invoke(p12, v0_2) != v1_1) {
                            v12_7 = p11;
                            v10_9 = v13_12;
                            v11_8 = v14_3;
                            v14_3 = v11_8;
                            p11 = v12_7;
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    com.yunke.util.j.c("StepEngine", "无法回退，已在第一步且重试次数已用尽");
                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("无法回退，任务失败");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                java.util.Set v2_13 = (v2_4 + 1);
                p10.k().put(kotlin.coroutines.jvm.internal.Boxing.boxInt(p13), kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_13));
                String v10_1 = v14_3.n();
                String v11_2 = new StringBuilder();
                v11_2.append("重试步骤");
                v11_2.append(v10_1);
                v11_2.append("，第");
                v11_2.append(v2_13);
                v11_2.append("/");
                v11_2.append(v5_1);
                v11_2.append(" 次");
                com.yunke.util.j.a("StepEngine", v11_2.toString());
                String v11_5 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                Exception v12_4 = v14_3.n();
                String v13_2 = new StringBuilder();
                v13_2.append("重试步骤: ");
                v13_2.append(v12_4);
                v13_2.append(" (");
                v13_2.append(v2_13);
                v13_2.append("/");
                v13_2.append(v5_1);
                v13_2.append(")");
                v11_5.f(v13_2.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v10_9 = v0_2.c;
                v11_8 = ((com.yunke.helper.script.StepExecutionEngine$Step) v0_2.b);
                v12_7 = ((java.util.List) v0_2.a);
                try {
                    kotlin.ResultKt.throwOnFailure(v14_1);
                } catch (String v11_9) {
                }
            }
        }
        String v10_12 = ((com.yunke.helper.script.StepExecutionEngine$Step) p11.get(v10_9)).n();
        String v11_13 = new StringBuilder();
        v11_13.append("回退到步骤: ");
        v11_13.append(v10_12);
        com.yunke.util.j.a("StepEngine", v11_13.toString());
        String v11_16 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        Exception v12_14 = new StringBuilder();
        v12_14.append("回退到: ");
        v12_14.append(v10_12);
        v11_16.f(v12_14.toString());
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
    }

    public final com.yunke.helper.script.StepExecutionEngine$Step c(String p12, kotlin.jvm.functions.Function2 p13, kotlin.jvm.functions.Function2 p14, kotlin.jvm.functions.Function2 p15, int p16, kotlin.jvm.functions.Function2 p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "action");
        return new com.yunke.helper.script.StepExecutionEngine$Step(p12, new com.yunke.helper.script.StepExecutionEngine$b(p13, 0), p14, p15, p16, p17, 0, 64, 0);
    }

    public final Object e(java.util.List p34, Object p35, int p36, boolean p37, kotlin.jvm.functions.Function2 p38, kotlin.jvm.functions.Function2 p39, kotlin.jvm.functions.Function3 p40, kotlin.coroutines.Continuation p41)
    {
        String v2_1;
        if (!(p41 instanceof com.yunke.helper.script.StepExecutionEngine$c)) {
            v2_1 = new com.yunke.helper.script.StepExecutionEngine$c(this, p41);
        } else {
            v2_1 = ((com.yunke.helper.script.StepExecutionEngine$c) p41);
            com.yunke.helper.utils.WindowConsoleLogUtils v3_185 = ((com.yunke.helper.script.StepExecutionEngine$c) p41).p;
            if ((v3_185 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.StepExecutionEngine$c) p41).p = (v3_185 - -2147483648);
            }
        }
        try {
            com.yunke.helper.utils.WindowConsoleLogUtils v25_7;
            java.util.Iterator v23_2;
            java.util.Iterator v38_4;
            int v7_0;
            int v20_0;
            com.yunke.helper.utils.WindowConsoleLogUtils v25_8;
            java.util.Iterator v34_5;
            com.yunke.helper.utils.WindowConsoleLogUtils v1_1;
            String v19_0;
            int v7_1;
            com.yunke.helper.script.StepExecutionEngine$StepResult v5_26;
            String v40_10;
            com.yunke.helper.utils.WindowConsoleLogUtils v3_13;
            String v9_0;
            Exception v21_0;
            com.yunke.helper.script.StepExecutionEngine$StepResult v28_1;
            java.util.Iterator v26_0;
            com.yunke.helper.utils.WindowConsoleLogUtils v1_21;
            Exception v24_1;
            String v10_12;
            String v36_2;
            String v39_3;
            java.util.Iterator v26_1;
            com.yunke.helper.script.StepExecutionEngine$StepResult v5_29;
            Exception v14_0;
            String v9_2;
            StringBuilder v6_10;
            String v35_2;
            java.util.Iterator v26_2;
            com.yunke.helper.utils.WindowConsoleLogUtils v3_34;
            String v0_52;
            java.util.Iterator v38_10;
            String v4_10;
            Exception v21_4;
            Exception v18_1;
            Exception v24_5;
            String v15_12;
            com.yunke.helper.utils.WindowConsoleLogUtils v1_8;
            String v10_0;
            String v22_0;
            String v0_128;
            String v0_2;
            String v4_0;
            com.yunke.helper.utils.WindowConsoleLogUtils v3_3;
            String v0_57;
            String v10_2;
            java.util.Iterator v38_33;
            com.yunke.helper.script.StepExecutionEngine$StepResult v5_18;
            com.yunke.helper.utils.WindowConsoleLogUtils v3_204;
            String v40_2;
            StringBuilder v8_0;
            String v39_12;
            String v13_2;
            StringBuilder v6_0;
            java.util.Iterator v12_0;
            com.yunke.helper.script.StepExecutionEngine$StepResult v5_1;
            java.util.Iterator v26_10;
            com.yunke.helper.utils.WindowConsoleLogUtils v3_42;
            StringBuilder v6_1;
            String v40_4;
            int v11_0;
            com.yunke.helper.script.StepExecutionEngine$StepResult v5_21;
            String v4_1;
            java.util.Iterator v27_1;
            com.yunke.helper.utils.WindowConsoleLogUtils v25_5;
            java.util.Iterator v23_0;
            com.yunke.helper.script.StepExecutionEngine$StepResult v5_23;
            String v15_3;
            String v9_15;
            String v0_23 = v2_1.n;
            v4_10 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            v6_10 = "验证失败且无法回退";
            v7_0 = "验证失败";
            v14_0 = "步骤";
            v15_3 = "StepEngine";
            switch (v2_1.p) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    if (!p34.isEmpty()) {
                        String v0_110 = new com.yunke.helper.script.StepExecutionEngine$a(0, 0, 0, 0, 0, 0, 63, 0);
                        com.yunke.helper.utils.WindowConsoleLogUtils v3_200 = p34.size();
                        com.yunke.helper.script.StepExecutionEngine$StepResult v5_50 = com.yunke.util.GsonUtils.a.d(v0_110);
                        int v11_14 = new StringBuilder();
                        v11_14.append("开始执行步骤链，总步骤数: ");
                        v11_14.append(v3_200);
                        v11_14.append("--context===");
                        v11_14.append(v5_50);
                        com.yunke.util.j.a("StepEngine", v11_14.toString());
                        v3_3 = p35;
                        v5_18 = p36;
                        v11_0 = p37;
                        v12_0 = p38;
                        v13_2 = p39;
                        v20_0 = "找不到目标步骤: ";
                        v18_1 = "中断";
                        v21_0 = "失败: ";
                        v19_0 = "中断了";
                        v9_0 = 0;
                        v1_1 = this;
                        v8_0 = p40;
                        v10_12 = v2_1;
                        v2_1 = p34;
                        v34_5 = v0_110;
                        v22_0 = v6_10;
                        if (v34_5.i() >= v2_1.size()) {
                            com.yunke.util.j.a(v15_3, "所有步骤执行完成");
                            return "";
                        } else {
                            String v0_114 = com.yunke.helper.script.Script.a;
                            if ((!v0_114.h()) && (v0_114.o())) {
                                v6_0 = v34_5.i();
                                v23_0 = v7_0;
                                int v7_11 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.get(v6_0));
                                String v0_118 = new StringBuilder();
                                v24_5 = v14_0;
                                v0_118.append("循环进入");
                                v0_118.append(v6_0);
                                com.yunke.util.j.a(v15_3, v0_118.toString());
                                try {
                                    String v0_120 = v7_11.l();
                                } catch (String v0_121) {
                                    v7_0 = v15_3;
                                    Exception v14_8 = v23_0;
                                    v23_0 = v22_0;
                                    v22_0 = v14_8;
                                    v25_8 = v1_1;
                                    com.yunke.helper.utils.WindowConsoleLogUtils v1_62 = v2_1;
                                    v2_1 = v24_5;
                                    java.util.Iterator v38_35 = v8_0;
                                    v8_0 = v0_121;
                                    String v0_1 = v12_0;
                                    v12_0 = v3_3;
                                    com.yunke.helper.utils.WindowConsoleLogUtils v3_1 = v38_35;
                                    v38_4 = v6_0;
                                    v6_10 = v10_12;
                                    v26_1 = v4_10;
                                    v10_0 = v9_0;
                                    v9_0 = v34_5;
                                    v14_0 = v7_11;
                                    v4_0 = v11_0;
                                    v11_0 = v1_62;
                                    v1_1 = v5_18;
                                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_0 = v25_8;
                                    String v15_19 = v8_0.getMessage();
                                    if (v15_19 == null) {
                                        String v16_0 = v1_1;
                                        String v40_18 = v4_0;
                                        int v41_1 = v8_0;
                                        Exception v24_7 = v10_0;
                                        String v4_32 = 0;
                                        String v10_16 = com.yunke.helper.script.Script.a;
                                        if (v10_16.h()) {
                                            String v10_18 = 1;
                                        } else {
                                            if (v10_16.o()) {
                                                v10_18 = v4_32;
                                            }
                                        }
                                    } else {
                                        v24_7 = v10_0;
                                        v16_0 = v1_1;
                                        v40_18 = v4_0;
                                        v41_1 = v8_0;
                                        v4_32 = 0;
                                        if (kotlin.text.StringsKt.contains$default(v15_19, "The task was rejected", 0, 2, 0) != 1) {
                                        }
                                    }
                                    if (v10_18 == null) {
                                        String v15_22 = v41_1.getMessage();
                                        com.yunke.helper.utils.WindowConsoleLogUtils v1_55 = new StringBuilder();
                                        v1_55.append("步骤异常: ");
                                        v1_55.append(v15_22);
                                        com.yunke.helper.utils.WindowConsoleLogUtils v1_56 = v1_55.toString();
                                    } else {
                                        v1_56 = v19_0;
                                    }
                                    if (v3_1 != null) {
                                        v3_1.invoke(v14_0.n(), kotlin.coroutines.jvm.internal.Boxing.boxInt(v38_4), v1_56);
                                    }
                                    String v4_35 = v14_0.n();
                                    String v15_24 = v41_1.getMessage();
                                    StringBuilder v8_5 = new StringBuilder();
                                    v8_5.append(v2_1);
                                    v8_5.append(v4_35);
                                    v8_5.append("异常: ");
                                    v8_5.append(v15_24);
                                    com.yunke.util.j.c(v7_0, v8_5.toString());
                                    if (v10_18 == null) {
                                        String v4_38 = v19_0;
                                        if (v40_18 == null) {
                                            return v1_56;
                                        } else {
                                            v6_10.a = v5_0;
                                            v6_10.b = v11_0;
                                            v6_10.c = v12_0;
                                            v6_10.d = v0_1;
                                            v6_10.e = v13_2;
                                            v6_10.f = v3_1;
                                            v6_10.g = v9_0;
                                            v6_10.h = v14_0;
                                            v6_10.i = v41_1;
                                            String v10_19 = v16_0;
                                            v6_10.j = v10_19;
                                            StringBuilder v8_6 = v40_18;
                                            v6_10.m = v8_6;
                                            String v15_25 = v24_7;
                                            v6_10.k = v15_25;
                                            v6_10.p = 12;
                                            java.util.Iterator v34_21 = v5_0;
                                            String v39_11 = v6_10;
                                            String v36_10 = v11_0;
                                            p37 = v12_0;
                                            com.yunke.helper.utils.WindowConsoleLogUtils v1_59 = v34_21.h(v9_0, v36_10, p37, v38_4, v39_11);
                                            StringBuilder v6_21 = v36_10;
                                            int v11_9 = v39_11;
                                            v5_29 = v26_1;
                                            if (v1_59 != v5_29) {
                                                String v16_1 = v0_1;
                                                v0_23 = v1_59;
                                                String v19_3 = v13_2;
                                                v1_1 = v34_21;
                                                String v13_12 = v8_6;
                                                v8_0 = v3_1;
                                                com.yunke.helper.utils.WindowConsoleLogUtils v3_87 = v14_0;
                                                Exception v14_5 = v41_1;
                                                if (((Boolean) v0_23).booleanValue()) {
                                                    v19_0 = v4_38;
                                                    v4_10 = v5_29;
                                                    v5_18 = v10_19;
                                                    v10_12 = v11_9;
                                                    v11_0 = v13_12;
                                                    v13_2 = v19_3;
                                                    v14_0 = v2_1;
                                                    v2_1 = v6_21;
                                                    v15_3 = v7_0;
                                                    v34_5 = v9_0;
                                                    v3_3 = v12_0;
                                                    v12_0 = v16_1;
                                                    v7_0 = v22_0;
                                                    v6_10 = v23_0;
                                                    v9_0 = (v15_25 + 1);
                                                } else {
                                                    String v0_102 = v3_87.n();
                                                    com.yunke.helper.utils.WindowConsoleLogUtils v1_60 = v14_5.getMessage();
                                                    com.yunke.helper.utils.WindowConsoleLogUtils v3_89 = new StringBuilder();
                                                    v3_89.append(v2_1);
                                                    v3_89.append(v0_102);
                                                    v3_89.append("异常且无法回退: ");
                                                    v3_89.append(v1_60);
                                                    return v3_89.toString();
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        com.yunke.util.j.a(v7_0, v19_0);
                                        return v18_1;
                                    }
                                }
                                if (v0_120 == null) {
                                    v14_0 = v34_5;
                                    v7_0 = v3_3;
                                    v3_204 = v6_0;
                                    v6_10 = v10_12;
                                    v10_0 = v7_11;
                                    v26_1 = v4_10;
                                    v0_128 = 0;
                                    v34_5 = v3_204;
                                    if (v0_128 == null) {
                                        v36_2 = v5_18;
                                        v25_5 = v9_0;
                                        p37 = v10_0;
                                        v35_2 = v11_0;
                                        if (v12_0 != null) {
                                            v12_0.invoke(p37.n(), kotlin.coroutines.jvm.internal.Boxing.boxInt(v34_5));
                                        }
                                        String v0_131 = (v34_5 + 1);
                                        try {
                                            com.yunke.helper.script.StepExecutionEngine$StepResult v5_53 = v2_1.size();
                                            String v9_28 = p37.n();
                                            String v10_21 = new StringBuilder();
                                            v10_21.append("执行步骤");
                                            v10_21.append(v0_131);
                                            v10_21.append("/");
                                            v10_21.append(v5_53);
                                            v10_21.append(": ");
                                            v10_21.append(v9_28);
                                            com.yunke.util.j.a(v15_3, v10_21.toString());
                                            String v0_134 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                            com.yunke.helper.utils.WindowConsoleLogUtils v3_212 = p37.n();
                                            String v4_45 = new StringBuilder();
                                            v4_45.append("执行步骤: ");
                                            v4_45.append(v3_212);
                                            v0_134.f(v4_45.toString());
                                            String v0_135 = p37.j();
                                            v6_10.a = v1_1;
                                            v6_10.b = v2_1;
                                            v6_10.c = v7_0;
                                            v6_10.d = v12_0;
                                            v6_10.e = v13_2;
                                            v6_10.f = v8_0;
                                            v6_10.g = v14_0;
                                            String v10_22 = p37;
                                            try {
                                                v6_10.h = p37;
                                                v6_10.i = 0;
                                                com.yunke.helper.script.StepExecutionEngine$StepResult v5_55 = v36_2;
                                                try {
                                                    v6_10.j = v5_55;
                                                    v11_0 = v35_2;
                                                    try {
                                                        v6_10.m = v11_0;
                                                        v9_0 = v25_5;
                                                        try {
                                                            v6_10.k = v9_0;
                                                            com.yunke.helper.utils.WindowConsoleLogUtils v3_216 = v34_5;
                                                            try {
                                                                v6_10.l = v3_216;
                                                                v6_10.p = 2;
                                                                v0_23 = v0_135.invoke(v7_0, v6_10);
                                                                v4_10 = v26_1;
                                                            } catch (String v0_136) {
                                                                String v4_48 = v23_0;
                                                                v23_0 = v22_0;
                                                                v22_0 = v4_48;
                                                                String v4_46 = v2_1;
                                                                v2_1 = v24_5;
                                                                Exception v24_0 = v7_0;
                                                                v7_0 = v15_3;
                                                                v5_0 = v1_1;
                                                                v1_1 = v5_55;
                                                                java.util.Iterator v38_2 = v11_0;
                                                                v11_0 = v4_46;
                                                                v4_0 = v38_2;
                                                                v10_0 = v9_0;
                                                                v9_0 = v14_0;
                                                                v14_0 = v10_22;
                                                                v38_4 = v3_216;
                                                                v3_1 = v8_0;
                                                                v8_0 = v0_136;
                                                                v0_1 = v12_0;
                                                                v12_0 = v24_0;
                                                            }
                                                            if (v0_23 != v4_10) {
                                                                v6_0 = v2_1;
                                                                v2_1 = v6_10;
                                                                v5_1 = v3_216;
                                                                v3_3 = p37;
                                                                v10_0 = v5_55;
                                                                try {
                                                                    v0_2 = ((com.yunke.helper.script.StepExecutionEngine$StepResult) v0_23);
                                                                    v26_0 = v15_3;
                                                                    try {
                                                                        if (!(v0_2 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$Success)) {
                                                                            String v40_3 = v23_0;
                                                                            v23_0 = v22_0;
                                                                            v22_0 = v40_3;
                                                                            v40_2 = v4_10;
                                                                            v4_1 = v24_5;
                                                                            try {
                                                                                if (!(v0_2 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$Failure)) {
                                                                                    String v4_2 = v2_1;
                                                                                    v2_1 = v4_1;
                                                                                    com.yunke.helper.script.StepExecutionEngine$StepResult v28_0 = v1_1;
                                                                                    v24_1 = v3_3;
                                                                                    v1_1 = v5_1;
                                                                                    java.util.Iterator v27_0 = v9_0;
                                                                                    String v9_1 = v40_2;
                                                                                    try {
                                                                                        int v30_0;
                                                                                        java.util.Iterator v31_0;
                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils v25_0;
                                                                                        String v36_1;
                                                                                        java.util.Iterator v34_2;
                                                                                        String v35_1;
                                                                                        String v39_1 = v4_2;
                                                                                        v25_0 = "向后";
                                                                                    } catch (String v0_3) {
                                                                                        v25_0 = v1_1;
                                                                                        v21_0 = " (第";
                                                                                        v39_1 = "请求跳转到: ";
                                                                                        v36_1 = v7_0;
                                                                                        v40_2 = v9_1;
                                                                                    }
                                                                                    if (!(v0_2 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo)) {
                                                                                        p37 = v6_0;
                                                                                        v36_1 = v7_0;
                                                                                        v40_2 = v9_1;
                                                                                        v31_0 = v10_0;
                                                                                        v30_0 = v11_0;
                                                                                        v34_2 = v12_0;
                                                                                        v35_1 = v13_2;
                                                                                        v7_0 = v26_0;
                                                                                        v26_1 = v8_0;
                                                                                        if (!(v0_2 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex)) {
                                                                                            v8_0 = p37;
                                                                                            v25_0 = v1_1;
                                                                                            if ((v0_2 instanceof com.yunke.helper.script.StepExecutionEngine$StepResult$Abort)) {
                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v1_3 = v24_1.n();
                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v3_12 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$Abort) v0_2).d();
                                                                                                String v4_5 = new StringBuilder();
                                                                                                v4_5.append(v2_1);
                                                                                                v4_5.append(v1_3);
                                                                                                v4_5.append("请求终止流程: ");
                                                                                                v4_5.append(v3_12);
                                                                                                com.yunke.util.j.c(v7_0, v4_5.toString());
                                                                                                return ((com.yunke.helper.script.StepExecutionEngine$StepResult$Abort) v0_2).d();
                                                                                            }
                                                                                            v12_0 = v34_2;
                                                                                            v13_2 = v35_1;
                                                                                            v3_3 = v36_1;
                                                                                            v11_0 = v39_1;
                                                                                            v6_0 = v8_0;
                                                                                            v9_0 = v14_0;
                                                                                            v10_0 = v25_0;
                                                                                            v8_0 = v26_1;
                                                                                            v4_10 = v27_0;
                                                                                            v1_1 = v28_0;
                                                                                            v14_0 = v30_0;
                                                                                            v5_18 = v31_0;
                                                                                            if (v4_10 < v5_18) {
                                                                                                v15_3 = v7_0;
                                                                                                v34_5 = v9_0;
                                                                                                v10_12 = v11_0;
                                                                                                v11_0 = v14_0;
                                                                                                v7_0 = v22_0;
                                                                                                v14_0 = v2_1;
                                                                                                v9_0 = v4_10;
                                                                                                v2_1 = v6_0;
                                                                                                v6_10 = v23_0;
                                                                                                v4_10 = v40_2;
                                                                                            } else {
                                                                                                try {
                                                                                                    String v0_91 = new StringBuilder();
                                                                                                    v0_91.append("达到最大回退次数(");
                                                                                                    v0_91.append(v5_18);
                                                                                                    v0_91.append(")，任务终止");
                                                                                                    String v0_92 = v0_91.toString();
                                                                                                    com.yunke.util.j.c(v7_0, v0_92);
                                                                                                    return v0_92;
                                                                                                } catch (String v0_93) {
                                                                                                    java.util.Iterator v38_29 = v8_0;
                                                                                                    v8_0 = v0_93;
                                                                                                    v0_1 = v12_0;
                                                                                                    v12_0 = v3_3;
                                                                                                    v3_1 = v38_29;
                                                                                                    v5_0 = v1_1;
                                                                                                    v1_1 = v5_18;
                                                                                                    java.util.Iterator v38_31 = v11_0;
                                                                                                    v11_0 = v6_0;
                                                                                                    v6_10 = v38_31;
                                                                                                    v26_1 = v40_2;
                                                                                                    v38_4 = v10_0;
                                                                                                    v10_0 = v4_10;
                                                                                                    v4_0 = v14_0;
                                                                                                    v14_0 = v24_1;
                                                                                                }
                                                                                            }
                                                                                            v4_0 = v14_0;
                                                                                            v1_1 = v15_3;
                                                                                            v2_1 = v40_4;
                                                                                            v14_0 = v3_42;
                                                                                            v3_1 = v8_0;
                                                                                            v8_0 = String v0_46;
                                                                                            v0_1 = v5_21;
                                                                                            v5_0 = java.util.Iterator v34_11;
                                                                                        } else {
                                                                                            if ((((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) v0_2).f() >= 0) && (((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) v0_2).f() < p37.size())) {
                                                                                                com.yunke.helper.script.StepExecutionEngine$StepResult v5_13;
                                                                                                if (((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) v0_2).f() <= v1_1) {
                                                                                                    v5_13 = 0;
                                                                                                } else {
                                                                                                    v5_13 = 1;
                                                                                                }
                                                                                                v8_0 = p37;
                                                                                                java.util.Iterator v12_1;
                                                                                                StringBuilder v6_7 = ((com.yunke.helper.script.StepExecutionEngine$Step) p37.get(((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) v0_2).f()));
                                                                                                String v9_3 = v24_1.n();
                                                                                                String v10_1 = v6_7.n();
                                                                                                int v11_4 = (((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) v0_2).f() + 1);
                                                                                                if (v5_13 == null) {
                                                                                                    v12_1 = "向后";
                                                                                                } else {
                                                                                                    v12_1 = "向前";
                                                                                                }
                                                                                                String v13_3 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) v0_2).e();
                                                                                                v25_0 = v1_1;
                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v3_15;
                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v1_7 = new StringBuilder();
                                                                                                v1_7.append(v2_1);
                                                                                                v1_7.append(v9_3);
                                                                                                v1_7.append("请求跳转到: ");
                                                                                                v1_7.append(v10_1);
                                                                                                v1_7.append(" (第");
                                                                                                v1_7.append(v11_4);
                                                                                                v1_7.append("步), 方向: ");
                                                                                                v1_7.append(v12_1);
                                                                                                v1_7.append(", 原因: ");
                                                                                                v1_7.append(v13_3);
                                                                                                com.yunke.util.j.a(v7_0, v1_7.toString());
                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v1_11 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                                if (v5_13 == null) {
                                                                                                    v3_15 = "回退";
                                                                                                } else {
                                                                                                    v3_15 = "跳转";
                                                                                                }
                                                                                                String v4_6 = v6_7.n();
                                                                                                StringBuilder v6_9 = new StringBuilder();
                                                                                                v6_9.append(v3_15);
                                                                                                v6_9.append("到步骤: ");
                                                                                                v6_9.append(v4_6);
                                                                                                v1_11.f(v6_9.toString());
                                                                                                v14_0.o(((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) v0_2).f(), v5_13);
                                                                                            } else {
                                                                                                v8_0 = p37;
                                                                                                v25_0 = v1_1;
                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v1_14 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) v0_2).f();
                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v3_19 = new StringBuilder();
                                                                                                v3_19.append("无效的目标步骤索引: ");
                                                                                                v3_19.append(v1_14);
                                                                                                com.yunke.util.j.c(v7_0, v3_19.toString());
                                                                                                String v0_9 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpToIndex) v0_2).f();
                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v1_17 = new StringBuilder();
                                                                                                v1_17.append("无效的目标步骤索引: ");
                                                                                                v1_17.append(v0_9);
                                                                                                return v1_17.toString();
                                                                                            }
                                                                                        }
                                                                                        v25_0 = v1_1;
                                                                                        v13_2 = v35_1;
                                                                                        v12_0 = v36_1;
                                                                                        v6_10 = v39_1;
                                                                                        v11_0 = v8_0;
                                                                                        v9_0 = v14_0;
                                                                                        v14_0 = v24_1;
                                                                                        v38_4 = v25_0;
                                                                                        v3_1 = v26_1;
                                                                                        v10_0 = v27_0;
                                                                                        v5_0 = v28_0;
                                                                                        v4_0 = v30_0;
                                                                                        v1_1 = v31_0;
                                                                                        v26_1 = v40_2;
                                                                                        v8_0 = v0_3;
                                                                                        v0_1 = v34_2;
                                                                                    } else {
                                                                                        try {
                                                                                            com.yunke.helper.script.StepExecutionEngine$StepResult v5_14 = v6_0.iterator();
                                                                                            int v30_1 = 0;
                                                                                        } catch (String v0_11) {
                                                                                            p37 = v6_0;
                                                                                            v36_1 = v7_0;
                                                                                            v40_2 = v9_1;
                                                                                            v31_0 = v10_0;
                                                                                            v30_0 = v11_0;
                                                                                            v34_2 = v12_0;
                                                                                            v35_1 = v13_2;
                                                                                            v7_0 = v26_0;
                                                                                            v26_1 = v8_0;
                                                                                            v12_0 = v36_1;
                                                                                            v11_0 = p37;
                                                                                            v6_10 = v39_1;
                                                                                            v8_0 = v0_11;
                                                                                            v38_4 = v1_1;
                                                                                            v9_0 = v14_0;
                                                                                            v14_0 = v24_1;
                                                                                            v3_1 = v26_1;
                                                                                            v10_0 = v27_0;
                                                                                            v5_0 = v28_0;
                                                                                            v4_0 = v30_0;
                                                                                            v1_1 = v31_0;
                                                                                            v0_1 = v34_2;
                                                                                            v26_1 = v40_2;
                                                                                        }
                                                                                        while(true) {
                                                                                            com.yunke.helper.script.StepExecutionEngine$StepResult v5_15;
                                                                                            java.util.Iterator v34_4 = v5_14;
                                                                                            if (!v5_14.hasNext()) {
                                                                                                break;
                                                                                            }
                                                                                            try {
                                                                                                v36_1 = v7_0;
                                                                                                try {
                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.script.StepExecutionEngine$Step) v34_4.next()).n(), ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo) v0_2).f())) {
                                                                                                        v30_1++;
                                                                                                        v5_14 = v34_4;
                                                                                                        v7_0 = v36_1;
                                                                                                    } else {
                                                                                                        v5_15 = v30_1;
                                                                                                        if (v5_15 != -1) {
                                                                                                            StringBuilder v8_1;
                                                                                                            v7_0 = v26_0;
                                                                                                            v26_1 = v8_0;
                                                                                                            if (v5_15 <= v1_1) {
                                                                                                                v8_1 = 0;
                                                                                                            } else {
                                                                                                                v8_1 = 1;
                                                                                                            }
                                                                                                            v40_2 = v9_1;
                                                                                                            try {
                                                                                                                String v9_4 = v24_1.n();
                                                                                                                v31_0 = v10_0;
                                                                                                                try {
                                                                                                                    java.util.Iterator v12_2;
                                                                                                                    String v10_3 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo) v0_2).f();
                                                                                                                    v30_0 = v11_0;
                                                                                                                    v11_0 = (v5_15 + 1);
                                                                                                                    v34_2 = v12_0;
                                                                                                                } catch (String v0_11) {
                                                                                                                    p37 = v6_0;
                                                                                                                    v30_0 = v11_0;
                                                                                                                    v34_2 = v12_0;
                                                                                                                    v35_1 = v13_2;
                                                                                                                }
                                                                                                                if (v8_1 == null) {
                                                                                                                    v12_2 = "向后";
                                                                                                                } else {
                                                                                                                    v12_2 = "向前";
                                                                                                                }
                                                                                                                try {
                                                                                                                    v35_1 = v13_2;
                                                                                                                    try {
                                                                                                                        String v13_4 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo) v0_2).e();
                                                                                                                        p37 = v6_0;
                                                                                                                    } catch (String v0_11) {
                                                                                                                        p37 = v6_0;
                                                                                                                        v13_2 = v35_1;
                                                                                                                    }
                                                                                                                    String v4_8;
                                                                                                                    StringBuilder v6_12 = new StringBuilder();
                                                                                                                    v6_12.append(v2_1);
                                                                                                                    v6_12.append(v9_4);
                                                                                                                    v6_12.append("请求跳转到: ");
                                                                                                                    v6_12.append(v10_3);
                                                                                                                    v6_12.append(" (第");
                                                                                                                    v6_12.append(v11_0);
                                                                                                                    v6_12.append("步), 方向: ");
                                                                                                                    v6_12.append(v12_2);
                                                                                                                    v6_12.append(", 原因: ");
                                                                                                                    v6_12.append(v13_4);
                                                                                                                    com.yunke.util.j.a(v7_0, v6_12.toString());
                                                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils v3_25 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                                                    if (v8_1 == null) {
                                                                                                                        v4_8 = "回退";
                                                                                                                    } else {
                                                                                                                        v4_8 = "跳转";
                                                                                                                    }
                                                                                                                    String v0_15 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo) v0_2).f();
                                                                                                                    StringBuilder v6_14 = new StringBuilder();
                                                                                                                    v6_14.append(v4_8);
                                                                                                                    v6_14.append("到步骤: ");
                                                                                                                    v6_14.append(v0_15);
                                                                                                                    v3_25.f(v6_14.toString());
                                                                                                                    v14_0.o(v5_15, v8_1);
                                                                                                                    v8_0 = p37;
                                                                                                                    v25_0 = v1_1;
                                                                                                                } catch (String v0_11) {
                                                                                                                    p37 = v6_0;
                                                                                                                }
                                                                                                            } catch (String v0_11) {
                                                                                                                p37 = v6_0;
                                                                                                                v31_0 = v10_0;
                                                                                                            }
                                                                                                        } else {
                                                                                                            try {
                                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v3_28 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo) v0_2).f();
                                                                                                                String v4_12 = new StringBuilder();
                                                                                                                int v7_4 = v20_0;
                                                                                                                try {
                                                                                                                    v4_12.append(v7_4);
                                                                                                                    v4_12.append(v3_28);
                                                                                                                    String v4_13 = v26_0;
                                                                                                                    try {
                                                                                                                        com.yunke.util.j.c(v4_13, v4_12.toString());
                                                                                                                        String v0_19 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo) v0_2).f();
                                                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils v3_31 = new StringBuilder();
                                                                                                                        v3_31.append(v7_4);
                                                                                                                        v3_31.append(v0_19);
                                                                                                                        return v3_31.toString();
                                                                                                                    } catch (String v0_17) {
                                                                                                                        v38_4 = v1_1;
                                                                                                                        v20_0 = v7_4;
                                                                                                                        v3_1 = v8_0;
                                                                                                                        v26_1 = v9_1;
                                                                                                                        v1_1 = v10_0;
                                                                                                                        v9_0 = v14_0;
                                                                                                                        v14_0 = v24_1;
                                                                                                                        v10_0 = v27_0;
                                                                                                                        v5_0 = v28_0;
                                                                                                                        v8_0 = v0_17;
                                                                                                                        v7_0 = v4_13;
                                                                                                                        v4_0 = v11_0;
                                                                                                                        v0_1 = v12_0;
                                                                                                                        v12_0 = v36_1;
                                                                                                                        v11_0 = v6_0;
                                                                                                                    }
                                                                                                                } catch (String v0_17) {
                                                                                                                    v4_13 = v26_0;
                                                                                                                }
                                                                                                                com.yunke.util.j.c(v4_13, v4_12.toString());
                                                                                                                v0_19 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$JumpTo) v0_2).f();
                                                                                                                v3_31 = new StringBuilder();
                                                                                                                v3_31.append(v7_4);
                                                                                                                v3_31.append(v0_19);
                                                                                                                return v3_31.toString();
                                                                                                            } catch (String v0_17) {
                                                                                                                v4_13 = v26_0;
                                                                                                                v38_4 = v1_1;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    v6_10 = v39_1;
                                                                                                } catch (String v0_13) {
                                                                                                    v38_4 = v1_1;
                                                                                                    v3_1 = v8_0;
                                                                                                    v1_1 = v10_0;
                                                                                                    v4_0 = v11_0;
                                                                                                    v7_0 = v26_0;
                                                                                                    v10_0 = v27_0;
                                                                                                    v5_0 = v28_0;
                                                                                                    v8_0 = v0_13;
                                                                                                    v11_0 = v6_0;
                                                                                                    v26_1 = v9_1;
                                                                                                    v0_1 = v12_0;
                                                                                                    v9_0 = v14_0;
                                                                                                    v14_0 = v24_1;
                                                                                                    v12_0 = v36_1;
                                                                                                }
                                                                                            } catch (String v0_13) {
                                                                                                v36_1 = v7_0;
                                                                                            }
                                                                                        }
                                                                                        v36_1 = v7_0;
                                                                                        v5_15 = -1;
                                                                                    }
                                                                                } else {
                                                                                    Exception v24_3;
                                                                                    if (v8_0 == null) {
                                                                                        v24_3 = v5_1;
                                                                                        v27_1 = v9_0;
                                                                                    } else {
                                                                                        try {
                                                                                            v24_3 = v5_1;
                                                                                            try {
                                                                                                v27_1 = v9_0;
                                                                                                try {
                                                                                                    v8_0.invoke(v3_3.n(), kotlin.coroutines.jvm.internal.Boxing.boxInt(v24_3), ((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) v0_2).d());
                                                                                                } catch (String v0_21) {
                                                                                                    v6_10 = v2_1;
                                                                                                    v2_1 = v4_1;
                                                                                                    v4_0 = v11_0;
                                                                                                    v11_0 = v6_0;
                                                                                                    v5_0 = v1_1;
                                                                                                    v1_1 = v10_0;
                                                                                                    v9_0 = v14_0;
                                                                                                    v38_4 = v24_3;
                                                                                                    v10_0 = v27_1;
                                                                                                    v14_0 = v3_3;
                                                                                                    v3_1 = v8_0;
                                                                                                    v8_0 = v0_21;
                                                                                                    v0_1 = v12_0;
                                                                                                    v12_0 = v7_0;
                                                                                                    v7_0 = v26_0;
                                                                                                }
                                                                                            } catch (String v0_21) {
                                                                                                v27_1 = v9_0;
                                                                                            }
                                                                                        } catch (String v0_21) {
                                                                                            v24_3 = v5_1;
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        com.yunke.helper.script.StepExecutionEngine$StepResult v5_20 = v3_3.n();
                                                                                        String v9_8 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) v0_2).d();
                                                                                        String v15_6 = new StringBuilder();
                                                                                        v15_6.append(v4_1);
                                                                                        v15_6.append(v5_20);
                                                                                        v5_21 = v21_0;
                                                                                        try {
                                                                                            v15_6.append(v5_21);
                                                                                            v15_6.append(v9_8);
                                                                                            v15_3 = v26_0;
                                                                                            try {
                                                                                                com.yunke.util.j.c(v15_3, v15_6.toString());
                                                                                                String v9_13 = v3_3.k();
                                                                                            } catch (String v0_22) {
                                                                                                String v4_15 = v2_1;
                                                                                                v2_1 = v4_1;
                                                                                                String v9_10 = v40_2;
                                                                                                com.yunke.helper.script.StepExecutionEngine$StepResult v28_2 = v1_1;
                                                                                                v26_0 = v15_3;
                                                                                                v24_1 = v3_3;
                                                                                                v6_10 = v4_15;
                                                                                                v4_0 = v11_0;
                                                                                                v11_0 = v6_0;
                                                                                                v38_4 = v24_3;
                                                                                                v21_0 = v5_21;
                                                                                                v3_1 = v8_0;
                                                                                                v1_1 = v10_0;
                                                                                                v10_0 = v27_1;
                                                                                                v5_0 = v28_2;
                                                                                                v8_0 = v0_22;
                                                                                                v0_1 = v12_0;
                                                                                                v12_0 = v7_0;
                                                                                                v7_0 = v26_0;
                                                                                                v26_1 = v9_10;
                                                                                                v9_0 = v14_0;
                                                                                            }
                                                                                            if (v9_13 == null) {
                                                                                                v9_15 = v40_2;
                                                                                                v21_0 = v5_21;
                                                                                                v3_34 = v12_0;
                                                                                                v5_23 = v14_0;
                                                                                                v12_0 = v7_0;
                                                                                                v14_0 = v11_0;
                                                                                                v7_0 = v24_3;
                                                                                                v11_0 = v6_0;
                                                                                                v6_0 = v3_3;
                                                                                                v1_21 = v1_1;
                                                                                                v24_5 = 0;
                                                                                                v26_2 = v15_3;
                                                                                                v15_3 = v10_0;
                                                                                                v10_0 = v27_1;
                                                                                                if (v24_5 == null) {
                                                                                                    v40_4 = v4_1;
                                                                                                    v38_4 = v7_0;
                                                                                                    String v4_16 = v21_0;
                                                                                                    int v7_5 = v5_23;
                                                                                                    v5_0 = v1_21;
                                                                                                    try {
                                                                                                        v21_0 = v4_16;
                                                                                                        try {
                                                                                                            com.yunke.helper.utils.WindowConsoleLogUtils v25_6 = v9_15;
                                                                                                            Exception v24_6 = v10_0;
                                                                                                            java.util.Iterator v27_2 = v14_0;
                                                                                                            try {
                                                                                                                if (((!kotlin.text.StringsKt.contains$default(((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) v0_2).d(), "重新进入", 0, 2, 0)) && ((!kotlin.text.StringsKt.contains$default(((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) v0_2).d(), "没找到", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) v0_2).d(), "失败", 0, 2, 0)))) || (v27_2 == null)) {
                                                                                                                    String v9_18 = v38_4;
                                                                                                                    Exception v14_1 = v3_34;
                                                                                                                    com.yunke.helper.script.StepExecutionEngine$StepResult v28_5 = v5_0;
                                                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils v3_50 = v21_0;
                                                                                                                    String v4_17 = v24_6;
                                                                                                                    String v10_4 = v25_6;
                                                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils v1_26 = v27_2;
                                                                                                                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_24 = v2_1;
                                                                                                                    v2_1 = v40_4;
                                                                                                                    try {
                                                                                                                        return ((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) v0_2).d();
                                                                                                                    } catch (String v0_26) {
                                                                                                                        v21_0 = v3_50;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    v2_1.a = v5_0;
                                                                                                                    v2_1.b = v11_0;
                                                                                                                    v2_1.c = v12_0;
                                                                                                                    v2_1.d = v3_34;
                                                                                                                    v2_1.e = v13_2;
                                                                                                                    v2_1.f = v8_0;
                                                                                                                    v2_1.g = v7_5;
                                                                                                                    v2_1.h = v6_0;
                                                                                                                    v2_1.i = v0_2;
                                                                                                                    v2_1.j = v15_3;
                                                                                                                    v1_26 = v27_2;
                                                                                                                    try {
                                                                                                                        v2_1.m = v1_26;
                                                                                                                        v4_17 = v24_6;
                                                                                                                        try {
                                                                                                                            v2_1.k = v4_17;
                                                                                                                            v9_18 = v38_4;
                                                                                                                            try {
                                                                                                                                v2_1.l = v9_18;
                                                                                                                                v2_1.p = 11;
                                                                                                                                String v39_4 = v2_1;
                                                                                                                                java.util.Iterator v34_6 = v5_0;
                                                                                                                                String v35_3 = v7_5;
                                                                                                                                v38_4 = v9_18;
                                                                                                                                String v36_3 = v11_0;
                                                                                                                                p37 = v12_0;
                                                                                                                                try {
                                                                                                                                    String v2_3 = v34_6.h(v35_3, v36_3, p37, v38_4, v39_4);
                                                                                                                                    v28_1 = v34_6;
                                                                                                                                    v7_1 = v35_3;
                                                                                                                                    v11_0 = v36_3;
                                                                                                                                    v12_0 = p37;
                                                                                                                                    v9_2 = v38_4;
                                                                                                                                    v10_2 = v25_6;
                                                                                                                                } catch (String v0_26) {
                                                                                                                                    v28_5 = v34_6;
                                                                                                                                    v7_5 = v35_3;
                                                                                                                                    v11_0 = v36_3;
                                                                                                                                    v12_0 = p37;
                                                                                                                                    v5_24 = v39_4;
                                                                                                                                    v2_1 = v40_4;
                                                                                                                                    v14_1 = v3_34;
                                                                                                                                    v10_4 = v25_6;
                                                                                                                                    v3_1 = v8_0;
                                                                                                                                    v8_0 = v0_26;
                                                                                                                                    v9_0 = v7_5;
                                                                                                                                    v0_1 = v14_1;
                                                                                                                                    v7_0 = v26_2;
                                                                                                                                    v14_0 = v6_0;
                                                                                                                                    v26_1 = v10_4;
                                                                                                                                    v10_0 = v4_17;
                                                                                                                                    v6_10 = v5_24;
                                                                                                                                    v5_0 = v28_5;
                                                                                                                                    v4_0 = v1_26;
                                                                                                                                    v1_1 = v15_3;
                                                                                                                                }
                                                                                                                                if (v2_3 != v10_2) {
                                                                                                                                    v6_1 = v0_2;
                                                                                                                                    v0_23 = v2_3;
                                                                                                                                    v2_1 = v39_4;
                                                                                                                                    v5_26 = v4_17;
                                                                                                                                    v4_0 = v1_26;
                                                                                                                                    v1_8 = v3_34;
                                                                                                                                    v3_13 = v6_0;
                                                                                                                                    try {
                                                                                                                                        if (((Boolean) v0_23).booleanValue()) {
                                                                                                                                            java.util.Iterator v34_8 = v2_1;
                                                                                                                                            v2_1 = v40_4;
                                                                                                                                            v24_1 = v3_13;
                                                                                                                                            v14_0 = v4_0;
                                                                                                                                            v4_10 = (v5_26 + 1);
                                                                                                                                            v40_2 = v10_2;
                                                                                                                                            v6_0 = v11_0;
                                                                                                                                            v3_3 = v12_0;
                                                                                                                                            v5_18 = v15_3;
                                                                                                                                            v11_0 = v34_8;
                                                                                                                                            v12_0 = v1_8;
                                                                                                                                            v10_0 = v9_2;
                                                                                                                                            v1_1 = v28_1;
                                                                                                                                            v9_0 = v7_1;
                                                                                                                                            v7_0 = v26_2;
                                                                                                                                        } else {
                                                                                                                                            String v0_33 = v3_13.n();
                                                                                                                                            StringBuilder v6_16 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) v6_1).d();
                                                                                                                                            Exception v14_4 = new StringBuilder();
                                                                                                                                            java.util.Iterator v34_7 = v2_1;
                                                                                                                                            v2_1 = v40_4;
                                                                                                                                            try {
                                                                                                                                                v14_4.append(v2_1);
                                                                                                                                                v14_4.append(v0_33);
                                                                                                                                                String v35_6 = v3_13;
                                                                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v3_55 = v21_0;
                                                                                                                                                try {
                                                                                                                                                    v14_4.append(v3_55);
                                                                                                                                                    v14_4.append(v6_16);
                                                                                                                                                    return v14_4.toString();
                                                                                                                                                } catch (String v0_32) {
                                                                                                                                                    v6_10 = v34_7;
                                                                                                                                                    v14_0 = v35_6;
                                                                                                                                                    v21_0 = v3_55;
                                                                                                                                                }
                                                                                                                                            } catch (String v0_32) {
                                                                                                                                                String v35_4 = v3_55;
                                                                                                                                                v6_10 = v34_7;
                                                                                                                                                v14_0 = v35_4;
                                                                                                                                            }
                                                                                                                                            v14_4.append(v3_55);
                                                                                                                                            v14_4.append(v6_16);
                                                                                                                                            return v14_4.toString();
                                                                                                                                        }
                                                                                                                                    } catch (String v0_32) {
                                                                                                                                        v34_7 = v2_1;
                                                                                                                                        v35_4 = v3_13;
                                                                                                                                        v2_1 = v40_4;
                                                                                                                                    }
                                                                                                                                    v3_1 = v8_0;
                                                                                                                                    v38_4 = v9_2;
                                                                                                                                    v8_0 = v0_32;
                                                                                                                                    v0_1 = v1_8;
                                                                                                                                    v9_0 = v7_1;
                                                                                                                                    v1_1 = v15_3;
                                                                                                                                    v7_0 = v26_2;
                                                                                                                                    v26_1 = v10_2;
                                                                                                                                    v10_0 = v5_26;
                                                                                                                                    v5_0 = v28_1;
                                                                                                                                } else {
                                                                                                                                    v5_29 = v10_2;
                                                                                                                                }
                                                                                                                            } catch (String v0_26) {
                                                                                                                                v14_1 = v3_34;
                                                                                                                                v28_5 = v5_0;
                                                                                                                                v10_4 = v25_6;
                                                                                                                                v5_24 = v2_1;
                                                                                                                                v2_1 = v40_4;
                                                                                                                            }
                                                                                                                        } catch (String v0_26) {
                                                                                                                            v14_1 = v3_34;
                                                                                                                            v28_5 = v5_0;
                                                                                                                            v10_4 = v25_6;
                                                                                                                            v5_24 = v2_1;
                                                                                                                            v2_1 = v40_4;
                                                                                                                        }
                                                                                                                    } catch (String v0_26) {
                                                                                                                        v14_1 = v3_34;
                                                                                                                        v28_5 = v5_0;
                                                                                                                        v4_17 = v24_6;
                                                                                                                    }
                                                                                                                }
                                                                                                            } catch (String v0_26) {
                                                                                                                v14_1 = v3_34;
                                                                                                                v28_5 = v5_0;
                                                                                                                v4_17 = v24_6;
                                                                                                                v10_4 = v25_6;
                                                                                                                v1_26 = v27_2;
                                                                                                            } catch (String v0_27) {
                                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v1_32 = v8_0;
                                                                                                                v8_0 = v0_27;
                                                                                                                v0_1 = v3_34;
                                                                                                                v3_1 = v1_32;
                                                                                                                v14_0 = v6_0;
                                                                                                                v9_0 = v7_5;
                                                                                                                v1_1 = v15_3;
                                                                                                                v10_0 = v24_6;
                                                                                                                v7_0 = v26_2;
                                                                                                                v4_0 = v27_2;
                                                                                                                v6_10 = v2_1;
                                                                                                                v26_1 = v25_6;
                                                                                                                v2_1 = v40_4;
                                                                                                            }
                                                                                                            v3_1 = v8_0;
                                                                                                            v38_4 = v9_18;
                                                                                                        } catch (String v0_26) {
                                                                                                            v28_5 = v5_0;
                                                                                                            v4_17 = 0;
                                                                                                            v1_26 = 0;
                                                                                                            v5_24 = v2_1;
                                                                                                            v14_1 = v3_34;
                                                                                                            v10_4 = 2;
                                                                                                            String v9 = v38_4;
                                                                                                        }
                                                                                                    } catch (String v0_26) {
                                                                                                        v28_5 = v5_0;
                                                                                                        v1_26 = v14_0;
                                                                                                        v5_24 = v2_1;
                                                                                                        v14_1 = v3_34;
                                                                                                        v4_17 = v10_0;
                                                                                                        v2_1 = v40_4;
                                                                                                        v10_4 = v9_15;
                                                                                                        v21_0 = v4_16;
                                                                                                    }
                                                                                                } else {
                                                                                                    try {
                                                                                                        v2_1.a = v1_21;
                                                                                                        v2_1.b = v11_0;
                                                                                                        v2_1.c = v12_0;
                                                                                                        v2_1.d = v3_34;
                                                                                                        v2_1.e = v13_2;
                                                                                                        v2_1.f = v8_0;
                                                                                                        v2_1.g = v5_23;
                                                                                                        v2_1.h = v6_0;
                                                                                                        v2_1.i = v0_2;
                                                                                                        v2_1.j = v15_3;
                                                                                                        v2_1.m = v14_0;
                                                                                                        v2_1.k = v10_0;
                                                                                                        v2_1.l = v7_0;
                                                                                                        java.util.Iterator v34_9 = v1_21;
                                                                                                        try {
                                                                                                            v2_1.p = 9;
                                                                                                            String v40_6 = v2_1;
                                                                                                            String v36_4 = v5_23;
                                                                                                            v38_4 = v7_0;
                                                                                                            p37 = v11_0;
                                                                                                            String v39_5 = v12_0;
                                                                                                            try {
                                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v1_38 = v34_9.g(v24_5, v36_4, p37, v38_4, v39_5, v40_6);
                                                                                                                v7_1 = v36_4;
                                                                                                                v11_0 = p37;
                                                                                                                v12_0 = v39_5;
                                                                                                                v2_1 = v40_6;
                                                                                                            } catch (String v0_35) {
                                                                                                                v5_0 = v34_9;
                                                                                                                int v7_6 = v36_4;
                                                                                                                v11_0 = p37;
                                                                                                                v12_0 = v39_5;
                                                                                                                v2_1 = v40_6;
                                                                                                                v40_4 = v4_1;
                                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v1_39 = v8_0;
                                                                                                                v8_0 = v0_35;
                                                                                                                v0_1 = v3_34;
                                                                                                                v3_1 = v1_39;
                                                                                                                v9_0 = v7_6;
                                                                                                                v7_0 = v26_2;
                                                                                                                v26_1 = v9_15;
                                                                                                                v4_0 = v14_0;
                                                                                                                v1_1 = v15_3;
                                                                                                                v14_0 = v6_0;
                                                                                                                v6_10 = v2_1;
                                                                                                            }
                                                                                                            if (v1_38 != v9_15) {
                                                                                                                v5_21 = v3_34;
                                                                                                                v3_42 = v34_9;
                                                                                                                v40_4 = v4_1;
                                                                                                                v4_1 = v0_2;
                                                                                                                v0_23 = v1_38;
                                                                                                                v1_1 = v38_4;
                                                                                                                try {
                                                                                                                    if (((Boolean) v0_23).booleanValue()) {
                                                                                                                        v24_1 = v6_0;
                                                                                                                        v4_10 = v10_0;
                                                                                                                        v6_0 = v11_0;
                                                                                                                        v10_0 = v1_1;
                                                                                                                        v11_0 = v2_1;
                                                                                                                        v1_1 = v3_42;
                                                                                                                        v3_3 = v12_0;
                                                                                                                        v2_1 = v40_4;
                                                                                                                        v12_0 = v5_21;
                                                                                                                        v40_2 = v9_15;
                                                                                                                        v5_18 = v15_3;
                                                                                                                    } else {
                                                                                                                        if (v14_0 == null) {
                                                                                                                            String v4_21 = v21_0;
                                                                                                                            try {
                                                                                                                                return ((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) v4_1).d();
                                                                                                                            } catch (String v0_42) {
                                                                                                                                java.util.Iterator v38_11 = v8_0;
                                                                                                                                v8_0 = v0_42;
                                                                                                                                v0_1 = v5_21;
                                                                                                                                v5_0 = v3_42;
                                                                                                                                v3_1 = v38_11;
                                                                                                                                v9_0 = v7_1;
                                                                                                                                v7_0 = v26_2;
                                                                                                                                v26_1 = v9_15;
                                                                                                                                v38_4 = v1_1;
                                                                                                                                v21_0 = v4_21;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            v2_1.a = v3_42;
                                                                                                                            v2_1.b = v11_0;
                                                                                                                            v2_1.c = v12_0;
                                                                                                                            v2_1.d = v5_21;
                                                                                                                            v2_1.e = v13_2;
                                                                                                                            v2_1.f = v8_0;
                                                                                                                            v2_1.g = v7_1;
                                                                                                                            v2_1.h = v6_0;
                                                                                                                            v2_1.i = v4_1;
                                                                                                                            v2_1.j = v15_3;
                                                                                                                            v2_1.m = v14_0;
                                                                                                                            v2_1.k = v10_0;
                                                                                                                            v2_1.l = v1_1;
                                                                                                                            v2_1.p = 10;
                                                                                                                            java.util.Iterator v38_13 = v1_1;
                                                                                                                            String v39_6 = v2_1;
                                                                                                                            java.util.Iterator v34_10 = v3_42;
                                                                                                                            String v35_8 = v7_1;
                                                                                                                            String v36_5 = v11_0;
                                                                                                                            p37 = v12_0;
                                                                                                                            try {
                                                                                                                                v0_23 = v34_10.h(v35_8, v36_5, p37, v38_13, v39_6);
                                                                                                                                v7_1 = v35_8;
                                                                                                                                v11_0 = v36_5;
                                                                                                                                v12_0 = p37;
                                                                                                                                v2_1 = v39_6;
                                                                                                                            } catch (String v0_38) {
                                                                                                                                v3_42 = v34_10;
                                                                                                                                v7_1 = v35_8;
                                                                                                                                v11_0 = v36_5;
                                                                                                                                v12_0 = p37;
                                                                                                                                v1_1 = v38_13;
                                                                                                                                v2_1 = v39_6;
                                                                                                                            }
                                                                                                                            if (v0_23 != v9_15) {
                                                                                                                                com.yunke.helper.script.StepExecutionEngine$Step v32_3 = v4_1;
                                                                                                                                v4_1 = v38_13;
                                                                                                                                v1_1 = v34_10;
                                                                                                                                v3_42 = v6_0;
                                                                                                                                v6_0 = v32_3;
                                                                                                                                try {
                                                                                                                                    if (((Boolean) v0_23).booleanValue()) {
                                                                                                                                        v24_1 = v3_42;
                                                                                                                                        v4_10 = (v10_0 + 1);
                                                                                                                                        v6_0 = v11_0;
                                                                                                                                        v3_3 = v12_0;
                                                                                                                                        v10_0 = v4_1;
                                                                                                                                        v11_0 = v2_1;
                                                                                                                                        v12_0 = v5_21;
                                                                                                                                        v5_18 = v15_3;
                                                                                                                                        v2_1 = v40_4;
                                                                                                                                        v40_2 = v9_15;
                                                                                                                                    } else {
                                                                                                                                        String v0_47 = v3_42.n();
                                                                                                                                        StringBuilder v6_18 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) v6_0).d();
                                                                                                                                        v34_11 = v1_1;
                                                                                                                                        try {
                                                                                                                                            com.yunke.helper.utils.WindowConsoleLogUtils v1_43 = new StringBuilder();
                                                                                                                                            String v35_10 = v4_1;
                                                                                                                                            v4_1 = v40_4;
                                                                                                                                            try {
                                                                                                                                                v1_43.append(v4_1);
                                                                                                                                                v1_43.append(v0_47);
                                                                                                                                                v40_4 = v4_1;
                                                                                                                                                String v4_22 = v21_0;
                                                                                                                                                try {
                                                                                                                                                    v1_43.append(v4_22);
                                                                                                                                                    v1_43.append(v6_18);
                                                                                                                                                    return v1_43.toString();
                                                                                                                                                } catch (String v0_46) {
                                                                                                                                                    v9_0 = v7_1;
                                                                                                                                                    v7_0 = v26_2;
                                                                                                                                                    v26_1 = v9_15;
                                                                                                                                                    v38_4 = v35_10;
                                                                                                                                                    v6_10 = v2_1;
                                                                                                                                                    v21_0 = v4_22;
                                                                                                                                                }
                                                                                                                                            } catch (String v0_46) {
                                                                                                                                                v40_4 = v4_22;
                                                                                                                                                v9_0 = v7_1;
                                                                                                                                                v7_0 = v26_2;
                                                                                                                                                v26_1 = v9_15;
                                                                                                                                                v38_4 = v35_10;
                                                                                                                                                v6_10 = v2_1;
                                                                                                                                            }
                                                                                                                                            v1_43.append(v4_22);
                                                                                                                                            v1_43.append(v6_18);
                                                                                                                                            return v1_43.toString();
                                                                                                                                        } catch (String v0_46) {
                                                                                                                                            v35_10 = v4_1;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } catch (String v0_46) {
                                                                                                                                    v34_11 = v1_1;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                v5_29 = v9_15;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                } catch (String v0_38) {
                                                                                                                }
                                                                                                                java.util.Iterator v38_14 = v8_0;
                                                                                                                v8_0 = v0_38;
                                                                                                                v0_1 = v5_21;
                                                                                                                v5_0 = v3_42;
                                                                                                                v3_1 = v38_14;
                                                                                                                v9_0 = v7_1;
                                                                                                                v7_0 = v26_2;
                                                                                                                v26_1 = v9_15;
                                                                                                                v38_4 = v1_1;
                                                                                                            } else {
                                                                                                            }
                                                                                                        } catch (String v0_35) {
                                                                                                            v40_4 = v4_1;
                                                                                                            v38_4 = v7_0;
                                                                                                            v7_6 = v5_23;
                                                                                                            v5_0 = v34_9;
                                                                                                        }
                                                                                                    } catch (String v0_35) {
                                                                                                        v40_4 = v4_1;
                                                                                                        v38_4 = v7_0;
                                                                                                        v7_6 = v5_23;
                                                                                                        v5_0 = 9;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                try {
                                                                                                    Exception v21_3 = ((com.yunke.helper.script.StepExecutionEngine$StepResult$Failure) v0_2).d();
                                                                                                    v25_5 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v24_3);
                                                                                                    java.util.Iterator v26_4 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v6_0.size());
                                                                                                    v2_1.a = v1_1;
                                                                                                    v2_1.b = v6_0;
                                                                                                    v2_1.c = v7_0;
                                                                                                    v2_1.d = v12_0;
                                                                                                    v2_1.e = v13_2;
                                                                                                    v2_1.f = v8_0;
                                                                                                    v2_1.g = v14_0;
                                                                                                    v2_1.h = v3_3;
                                                                                                    v2_1.i = v0_2;
                                                                                                    v2_1.j = v10_0;
                                                                                                    v2_1.m = v11_0;
                                                                                                    com.yunke.helper.script.StepExecutionEngine$StepResult v28_4 = v1_1;
                                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils v1_22 = v27_1;
                                                                                                    try {
                                                                                                        v2_1.k = v1_22;
                                                                                                        v27_1 = v1_22;
                                                                                                        v1_1 = v24_3;
                                                                                                        try {
                                                                                                            v2_1.l = v1_1;
                                                                                                            v24_5 = v3_3;
                                                                                                            v3_3 = 8;
                                                                                                            try {
                                                                                                                v2_1.p = 8;
                                                                                                                String v39_2 = v2_1;
                                                                                                                v35_2 = v7_0;
                                                                                                                v34_5 = v9_13;
                                                                                                                v36_2 = v21_3;
                                                                                                                p37 = v25_5;
                                                                                                                try {
                                                                                                                    String v2_2 = v34_5.invoke(v35_2, v36_2, p37, v26_4, v39_2);
                                                                                                                    v7_1 = v35_2;
                                                                                                                    v9_15 = v40_2;
                                                                                                                } catch (String v0_24) {
                                                                                                                    v7_0 = v35_2;
                                                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils v3_38 = v39_2;
                                                                                                                    String v9_16 = v40_2;
                                                                                                                    v38_4 = v1_1;
                                                                                                                    v2_1 = v4_1;
                                                                                                                    v21_0 = v5_21;
                                                                                                                    v26_1 = v9_16;
                                                                                                                    v1_1 = v10_0;
                                                                                                                    v4_0 = v11_0;
                                                                                                                    v9_0 = v14_0;
                                                                                                                    v14_0 = v24_5;
                                                                                                                    v10_0 = v27_1;
                                                                                                                    v5_0 = v28_4;
                                                                                                                    v11_0 = v6_0;
                                                                                                                    v6_10 = v3_38;
                                                                                                                    v3_1 = v8_0;
                                                                                                                    v8_0 = v0_24;
                                                                                                                    v0_1 = v12_0;
                                                                                                                    v12_0 = v7_0;
                                                                                                                    v7_0 = v15_3;
                                                                                                                }
                                                                                                                if (v2_2 != v9_15) {
                                                                                                                    v21_4 = v0_2;
                                                                                                                    v0_23 = v2_2;
                                                                                                                    v2_1 = v39_2;
                                                                                                                    v3_42 = v28_4;
                                                                                                                    try {
                                                                                                                        java.util.Iterator v26_5 = v24_5;
                                                                                                                        v24_5 = ((com.yunke.helper.script.StepExecutionEngine$StepResult) v0_23);
                                                                                                                        v0_2 = v21_4;
                                                                                                                        v21_0 = v5_21;
                                                                                                                        v5_23 = v14_0;
                                                                                                                        v14_0 = v11_0;
                                                                                                                        v11_0 = v6_0;
                                                                                                                        v6_0 = v26_5;
                                                                                                                        v7_0 = v1_1;
                                                                                                                        v1_21 = v3_42;
                                                                                                                        v3_34 = v12_0;
                                                                                                                        v12_0 = v7_1;
                                                                                                                    } catch (String v0_24) {
                                                                                                                        v6_10 = v2_1;
                                                                                                                        v2_1 = v4_1;
                                                                                                                        v4_0 = v11_0;
                                                                                                                        v11_0 = v6_0;
                                                                                                                        v38_4 = v1_21;
                                                                                                                        v21_0 = v5_23;
                                                                                                                        v26_1 = v9_15;
                                                                                                                        v1_1 = v10_0;
                                                                                                                        v9_0 = v14_0;
                                                                                                                        v14_0 = v24_5;
                                                                                                                        v10_0 = v27_1;
                                                                                                                        v5_0 = v3_34;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                }
                                                                                                            } catch (String v0_24) {
                                                                                                                v9_16 = v40_2;
                                                                                                                v3_38 = v2_1;
                                                                                                            }
                                                                                                        } catch (String v0_24) {
                                                                                                            v9_16 = v40_2;
                                                                                                            v24_5 = v3_3;
                                                                                                        }
                                                                                                    } catch (String v0_24) {
                                                                                                        v9_16 = v40_2;
                                                                                                        v27_1 = v1_1;
                                                                                                        v1_1 = v24_3;
                                                                                                    }
                                                                                                } catch (String v0_24) {
                                                                                                    v9_16 = v40_2;
                                                                                                    v28_4 = v1_22;
                                                                                                }
                                                                                            }
                                                                                        } catch (String v0_22) {
                                                                                            v4_15 = v2_1;
                                                                                            v2_1 = v4_1;
                                                                                            v9_10 = v40_2;
                                                                                            v28_2 = v1_1;
                                                                                        }
                                                                                    } catch (String v0_22) {
                                                                                        String v4_14 = v2_1;
                                                                                        v2_1 = v4_1;
                                                                                        v9_10 = v40_2;
                                                                                        v28_2 = v1_1;
                                                                                        v24_1 = v3_3;
                                                                                        v6_10 = v4_14;
                                                                                        v4_0 = v11_0;
                                                                                        v11_0 = v6_0;
                                                                                        v38_4 = v24_3;
                                                                                    }
                                                                                }
                                                                            } catch (String v0_3) {
                                                                                v28_0 = v1_1;
                                                                                v39_1 = v2_1;
                                                                                v24_1 = v3_3;
                                                                                v2_1 = v4_1;
                                                                                v25_0 = v5_1;
                                                                                v36_1 = v7_0;
                                                                                v27_0 = v9_0;
                                                                            }
                                                                            v31_0 = v10_0;
                                                                            v30_0 = v11_0;
                                                                            v34_2 = v12_0;
                                                                            v35_1 = v13_2;
                                                                            v7_0 = v26_0;
                                                                        } else {
                                                                            try {
                                                                                String v0_49 = v3_3.p();
                                                                            } catch (String v0_50) {
                                                                                String v15_7 = v23_0;
                                                                                v23_0 = v22_0;
                                                                                v22_0 = v15_7;
                                                                                v6_10 = v2_1;
                                                                                v2_1 = v24_5;
                                                                                v4_0 = v11_0;
                                                                                v11_0 = v6_0;
                                                                                v38_4 = v5_1;
                                                                                v5_0 = v1_1;
                                                                                v1_1 = v10_0;
                                                                                v10_0 = v9_0;
                                                                                v9_0 = v14_0;
                                                                                v14_0 = v3_3;
                                                                                v3_1 = v8_0;
                                                                                v8_0 = v0_50;
                                                                                v0_1 = v12_0;
                                                                                v12_0 = v7_0;
                                                                                v7_0 = v26_0;
                                                                                v26_1 = v4_10;
                                                                            }
                                                                            if (v0_49 == null) {
                                                                                String v0_51 = v14_0;
                                                                                v14_0 = v3_3;
                                                                                v3_3 = v0_51;
                                                                                v0_52 = 1;
                                                                                try {
                                                                                    if (v0_52 == null) {
                                                                                        v40_2 = v4_10;
                                                                                        v25_7 = v9_0;
                                                                                        v15_3 = v24_5;
                                                                                        v4_10 = v26_0;
                                                                                        v24_1 = v5_1;
                                                                                        try {
                                                                                            if (v8_0 == null) {
                                                                                                com.yunke.helper.script.StepExecutionEngine$StepResult v5_33 = v14_0.n();
                                                                                                String v9_21 = new StringBuilder();
                                                                                                v9_21.append(v15_3);
                                                                                                v9_21.append(v5_33);
                                                                                                v5_1 = v23_0;
                                                                                                try {
                                                                                                    v9_21.append(v5_1);
                                                                                                    com.yunke.util.j.c(v4_10, v9_21.toString());
                                                                                                    String v9_23 = v14_0.k();
                                                                                                } catch (String v0_56) {
                                                                                                    java.util.Iterator v27_3 = v1_1;
                                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils v1_44 = v2_1;
                                                                                                    java.util.Iterator v26_7 = v4_10;
                                                                                                    String v2_5 = v5_1;
                                                                                                    String v4_24 = v15_3;
                                                                                                    String v15_10 = v22_0;
                                                                                                }
                                                                                                if (v9_23 == null) {
                                                                                                    java.util.Iterator v27_4 = v1_1;
                                                                                                    v1_1 = v40_2;
                                                                                                    v9_0 = v3_3;
                                                                                                    v3_3 = v27_4;
                                                                                                    v0_57 = 0;
                                                                                                    v26_10 = v4_10;
                                                                                                    v23_2 = v5_1;
                                                                                                    v4_10 = v10_0;
                                                                                                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_34 = v14_0;
                                                                                                    String v10_8 = v6_0;
                                                                                                    v14_0 = v11_0;
                                                                                                    StringBuilder v6_19 = v24_1;
                                                                                                    v11_0 = v7_0;
                                                                                                    int v7_7 = v25_7;
                                                                                                    if (v0_57 == null) {
                                                                                                        String v10_9 = v6_19;
                                                                                                        StringBuilder v6_20 = v10_8;
                                                                                                        v40_10 = v15_3;
                                                                                                        v15_3 = v22_0;
                                                                                                        if (v14_0 == null) {
                                                                                                            String v22_2 = v1_1;
                                                                                                            v1_1 = v4_10;
                                                                                                            String v4_25 = v40_10;
                                                                                                            try {
                                                                                                                String v0_60 = v5_34.n();
                                                                                                                java.util.Iterator v34_13 = v1_1;
                                                                                                                try {
                                                                                                                    com.yunke.helper.utils.WindowConsoleLogUtils v1_50 = new StringBuilder();
                                                                                                                    v1_50.append(v4_25);
                                                                                                                    v1_50.append(v0_60);
                                                                                                                    String v40_11 = v2_1;
                                                                                                                    String v2_6 = v23_2;
                                                                                                                    try {
                                                                                                                        v1_50.append(v2_6);
                                                                                                                        return v1_50.toString();
                                                                                                                    } catch (String v0_61) {
                                                                                                                        v1_1 = v34_13;
                                                                                                                        v38_4 = v10_9;
                                                                                                                        v23_0 = v15_3;
                                                                                                                        v10_0 = v7_7;
                                                                                                                        v7_0 = v26_10;
                                                                                                                        v26_1 = v22_2;
                                                                                                                        v22_0 = v2_6;
                                                                                                                        v2_1 = v4_25;
                                                                                                                        v4_0 = v14_0;
                                                                                                                        v14_0 = v5_34;
                                                                                                                        v5_0 = v3_3;
                                                                                                                        v3_1 = v8_0;
                                                                                                                        v8_0 = v0_61;
                                                                                                                        v0_1 = v12_0;
                                                                                                                        v12_0 = v11_0;
                                                                                                                        v11_0 = v6_20;
                                                                                                                        v6_10 = v40_11;
                                                                                                                    }
                                                                                                                } catch (String v0_61) {
                                                                                                                    v40_11 = v2_6;
                                                                                                                    v2_6 = v23_2;
                                                                                                                }
                                                                                                                v1_50.append(v2_6);
                                                                                                                return v1_50.toString();
                                                                                                            } catch (String v0_61) {
                                                                                                                v40_11 = v2_1;
                                                                                                                v2_6 = v23_2;
                                                                                                            }
                                                                                                        } else {
                                                                                                            try {
                                                                                                                v2_1.a = v3_3;
                                                                                                                v2_1.b = v6_20;
                                                                                                                v2_1.c = v11_0;
                                                                                                                v2_1.d = v12_0;
                                                                                                                v2_1.e = v13_2;
                                                                                                                v2_1.f = v8_0;
                                                                                                                v2_1.g = v9_0;
                                                                                                                v2_1.h = v5_34;
                                                                                                                v2_1.j = v4_10;
                                                                                                                v2_1.m = v14_0;
                                                                                                                v2_1.k = v7_7;
                                                                                                                v2_1.l = v10_9;
                                                                                                                v2_1.p = 7;
                                                                                                                String v39_8 = v2_1;
                                                                                                                java.util.Iterator v34_14 = v3_3;
                                                                                                                String v36_7 = v6_20;
                                                                                                                String v35_12 = v9_0;
                                                                                                                java.util.Iterator v38_22 = v10_9;
                                                                                                                p37 = v11_0;
                                                                                                                try {
                                                                                                                    v0_23 = v34_14.h(v35_12, v36_7, p37, v38_22, v39_8);
                                                                                                                    v3_3 = v34_14;
                                                                                                                    v9_0 = v35_12;
                                                                                                                    v6_0 = v36_7;
                                                                                                                    v11_0 = p37;
                                                                                                                    v10_0 = v38_22;
                                                                                                                    v2_1 = v39_8;
                                                                                                                } catch (String v0_64) {
                                                                                                                    v3_3 = v34_14;
                                                                                                                    v9_0 = v35_12;
                                                                                                                    v6_20 = v36_7;
                                                                                                                    v11_0 = p37;
                                                                                                                    v10_9 = v38_22;
                                                                                                                    v2_1 = v39_8;
                                                                                                                    String v22_3 = v1_1;
                                                                                                                    v1_1 = v4_10;
                                                                                                                    java.util.Iterator v38_23 = v8_0;
                                                                                                                    v8_0 = v0_64;
                                                                                                                    v0_1 = v12_0;
                                                                                                                    v12_0 = v11_0;
                                                                                                                    v11_0 = v6_20;
                                                                                                                    v6_10 = v2_1;
                                                                                                                    v2_1 = v40_10;
                                                                                                                    v4_0 = v14_0;
                                                                                                                    v14_0 = v5_34;
                                                                                                                    v5_0 = v3_3;
                                                                                                                    v3_1 = v38_23;
                                                                                                                    v38_4 = v10_9;
                                                                                                                    v10_0 = v7_7;
                                                                                                                    v7_0 = v26_10;
                                                                                                                    v26_1 = v22_3;
                                                                                                                    v22_0 = v23_2;
                                                                                                                    v23_0 = v15_3;
                                                                                                                }
                                                                                                                if (v0_23 != v1_1) {
                                                                                                                    v7_0 = v5_34;
                                                                                                                    v5_1 = v7_7;
                                                                                                                    try {
                                                                                                                        if (((Boolean) v0_23).booleanValue()) {
                                                                                                                            String v22_4 = v1_1;
                                                                                                                            java.util.Iterator v34_15 = v4_10;
                                                                                                                            v1_1 = v3_3;
                                                                                                                            v24_1 = v7_0;
                                                                                                                            v3_3 = v11_0;
                                                                                                                            v40_2 = v22_4;
                                                                                                                            v22_0 = v23_2;
                                                                                                                            v7_0 = v26_10;
                                                                                                                            v11_0 = v2_1;
                                                                                                                            v2_1 = v40_10;
                                                                                                                            v4_10 = (v5_1 + 1);
                                                                                                                            v23_0 = v15_3;
                                                                                                                            v5_18 = v34_15;
                                                                                                                        } else {
                                                                                                                            String v0_68 = v7_0.n();
                                                                                                                            v22_3 = v1_1;
                                                                                                                            try {
                                                                                                                                com.yunke.helper.utils.WindowConsoleLogUtils v1_52 = new StringBuilder();
                                                                                                                                java.util.Iterator v34_16 = v4_10;
                                                                                                                                v4_10 = v40_10;
                                                                                                                                try {
                                                                                                                                    v1_52.append(v4_10);
                                                                                                                                    v1_52.append(v0_68);
                                                                                                                                    v1_52.append(v15_3);
                                                                                                                                    return v1_52.toString();
                                                                                                                                } catch (String v0_67) {
                                                                                                                                }
                                                                                                                            } catch (String v0_67) {
                                                                                                                                v34_16 = v4_10;
                                                                                                                                v4_10 = v40_10;
                                                                                                                            }
                                                                                                                            v1_52.append(v4_10);
                                                                                                                            v1_52.append(v0_68);
                                                                                                                            v1_52.append(v15_3);
                                                                                                                            return v1_52.toString();
                                                                                                                        }
                                                                                                                    } catch (String v0_67) {
                                                                                                                        v22_3 = v1_1;
                                                                                                                    }
                                                                                                                    v1_1 = v34_16;
                                                                                                                    v38_4 = v10_0;
                                                                                                                    v10_0 = v5_1;
                                                                                                                    v5_0 = v3_3;
                                                                                                                    v3_1 = v8_0;
                                                                                                                    v8_0 = v0_67;
                                                                                                                    v0_1 = v12_0;
                                                                                                                    v12_0 = v11_0;
                                                                                                                    v11_0 = v6_0;
                                                                                                                    v6_10 = v2_1;
                                                                                                                    v2_1 = v4_10;
                                                                                                                    v4_0 = v14_0;
                                                                                                                    v14_0 = v7_0;
                                                                                                                } else {
                                                                                                                    v5_29 = v1_1;
                                                                                                                }
                                                                                                            } catch (String v0_64) {
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        try {
                                                                                                            v2_1.a = v3_3;
                                                                                                            v2_1.b = v10_8;
                                                                                                            v2_1.c = v11_0;
                                                                                                            v2_1.d = v12_0;
                                                                                                            v2_1.e = v13_2;
                                                                                                            v2_1.f = v8_0;
                                                                                                            v2_1.g = v9_0;
                                                                                                            v2_1.h = v5_34;
                                                                                                            v2_1.j = v4_10;
                                                                                                            v2_1.m = v14_0;
                                                                                                            v2_1.k = v7_7;
                                                                                                            v2_1.l = v6_19;
                                                                                                            java.util.Iterator v34_17 = v3_3;
                                                                                                            v3_3 = 5;
                                                                                                            try {
                                                                                                                v2_1.p = 5;
                                                                                                                String v40_13 = v2_1;
                                                                                                                v38_4 = v6_19;
                                                                                                                String v36_8 = v9_0;
                                                                                                                p37 = v10_8;
                                                                                                                String v39_9 = v11_0;
                                                                                                                try {
                                                                                                                    v0_23 = v34_17.g(v0_57, v36_8, p37, v38_4, v39_9, v40_13);
                                                                                                                    v3_3 = v34_17;
                                                                                                                    v9_0 = v36_8;
                                                                                                                    v6_0 = p37;
                                                                                                                    v10_0 = v38_4;
                                                                                                                    v11_0 = v39_9;
                                                                                                                    v2_1 = v40_13;
                                                                                                                } catch (String v0_70) {
                                                                                                                    v3_3 = v34_17;
                                                                                                                    v9_0 = v36_8;
                                                                                                                    v6_0 = p37;
                                                                                                                    v11_0 = v39_9;
                                                                                                                    v2_1 = v40_13;
                                                                                                                    v40_4 = v15_3;
                                                                                                                    String v15_11 = v22_0;
                                                                                                                    v22_0 = v23_2;
                                                                                                                    v10_0 = v7_7;
                                                                                                                    v23_0 = v15_11;
                                                                                                                    v7_0 = v26_10;
                                                                                                                    v26_1 = v1_1;
                                                                                                                    v1_1 = v4_10;
                                                                                                                    v4_0 = v14_0;
                                                                                                                    v14_0 = v5_34;
                                                                                                                    v5_0 = v3_3;
                                                                                                                    v3_1 = v8_0;
                                                                                                                    v8_0 = v0_70;
                                                                                                                    v0_1 = v12_0;
                                                                                                                    v12_0 = v11_0;
                                                                                                                    v11_0 = v6_0;
                                                                                                                }
                                                                                                                if (v0_23 != v1_1) {
                                                                                                                    v7_0 = v5_34;
                                                                                                                    v5_1 = v7_7;
                                                                                                                    try {
                                                                                                                        if ((((Boolean) v0_23).booleanValue()) || (v14_0 == null)) {
                                                                                                                            v15_12 = v22_0;
                                                                                                                            String v22_5 = v2_1;
                                                                                                                            v2_1 = v15_3;
                                                                                                                            v40_2 = v1_1;
                                                                                                                            v1_1 = v3_3;
                                                                                                                            v3_3 = v11_0;
                                                                                                                            v11_0 = v22_5;
                                                                                                                            v5_18 = v4_10;
                                                                                                                            v4_10 = v5_1;
                                                                                                                            v24_1 = v7_0;
                                                                                                                            v22_0 = v23_2;
                                                                                                                            v7_0 = v26_10;
                                                                                                                            v23_0 = v15_12;
                                                                                                                        } else {
                                                                                                                            v2_1.a = v3_3;
                                                                                                                            v2_1.b = v6_0;
                                                                                                                            v2_1.c = v11_0;
                                                                                                                            v2_1.d = v12_0;
                                                                                                                            v2_1.e = v13_2;
                                                                                                                            v2_1.f = v8_0;
                                                                                                                            v2_1.g = v9_0;
                                                                                                                            v2_1.h = v7_0;
                                                                                                                            v2_1.j = v4_10;
                                                                                                                            v2_1.m = v14_0;
                                                                                                                            v2_1.k = v5_1;
                                                                                                                            v2_1.l = v10_0;
                                                                                                                            v2_1.p = 6;
                                                                                                                            String v39_10 = v2_1;
                                                                                                                            java.util.Iterator v34_18 = v3_3;
                                                                                                                            String v36_9 = v6_0;
                                                                                                                            String v35_14 = v9_0;
                                                                                                                            java.util.Iterator v38_24 = v10_0;
                                                                                                                            p37 = v11_0;
                                                                                                                            try {
                                                                                                                                v0_23 = v34_18.h(v35_14, v36_9, p37, v38_24, v39_10);
                                                                                                                                v3_3 = v34_18;
                                                                                                                                v9_0 = v35_14;
                                                                                                                                v6_0 = v36_9;
                                                                                                                                v11_0 = p37;
                                                                                                                                v10_0 = v38_24;
                                                                                                                                v2_1 = v39_10;
                                                                                                                            } catch (String v0_70) {
                                                                                                                                v3_3 = v34_18;
                                                                                                                                v9_0 = v35_14;
                                                                                                                                v6_0 = v36_9;
                                                                                                                                v11_0 = p37;
                                                                                                                                v10_0 = v38_24;
                                                                                                                                v2_1 = v39_10;
                                                                                                                            }
                                                                                                                            if (v0_23 != v1_1) {
                                                                                                                                try {
                                                                                                                                    if (((Boolean) v0_23).booleanValue()) {
                                                                                                                                        java.util.Iterator v34_20 = v2_1;
                                                                                                                                        v15_12 = v22_0;
                                                                                                                                        v5_18 = v4_10;
                                                                                                                                        v4_10 = (v5_1 + 1);
                                                                                                                                        v2_1 = v15_3;
                                                                                                                                        v40_2 = v1_1;
                                                                                                                                        v1_1 = v3_3;
                                                                                                                                        v24_1 = v7_0;
                                                                                                                                        v3_3 = v11_0;
                                                                                                                                        v22_0 = v23_2;
                                                                                                                                        v7_0 = v26_10;
                                                                                                                                        v11_0 = v34_20;
                                                                                                                                    } else {
                                                                                                                                        String v0_77 = v7_0.n();
                                                                                                                                        java.util.Iterator v34_19 = v2_1;
                                                                                                                                        try {
                                                                                                                                            String v2_9 = new StringBuilder();
                                                                                                                                            v2_9.append(v15_3);
                                                                                                                                            v2_9.append(v0_77);
                                                                                                                                            String v40_17 = v15_3;
                                                                                                                                            v15_3 = v22_0;
                                                                                                                                            try {
                                                                                                                                                v2_9.append(v15_3);
                                                                                                                                                return v2_9.toString();
                                                                                                                                            } catch (String v0_76) {
                                                                                                                                            }
                                                                                                                                        } catch (String v0_76) {
                                                                                                                                            v40_17 = v15_3;
                                                                                                                                            v15_3 = v22_0;
                                                                                                                                        }
                                                                                                                                        v2_9.append(v15_3);
                                                                                                                                        return v2_9.toString();
                                                                                                                                    }
                                                                                                                                } catch (String v0_76) {
                                                                                                                                    v34_19 = v2_1;
                                                                                                                                }
                                                                                                                                v26_1 = v1_1;
                                                                                                                                v1_1 = v4_10;
                                                                                                                                v4_0 = v14_0;
                                                                                                                                v14_0 = v7_0;
                                                                                                                                v7_0 = v26_10;
                                                                                                                                v2_1 = v40_17;
                                                                                                                                v38_4 = v10_0;
                                                                                                                                v22_0 = v23_2;
                                                                                                                                v10_0 = v5_1;
                                                                                                                                v23_0 = v15_3;
                                                                                                                                v5_0 = v3_3;
                                                                                                                                v3_1 = v8_0;
                                                                                                                                v8_0 = v0_76;
                                                                                                                                v0_1 = v12_0;
                                                                                                                                v12_0 = v11_0;
                                                                                                                                v11_0 = v6_0;
                                                                                                                                v6_10 = v34_19;
                                                                                                                            }
                                                                                                                            java.util.Iterator v38_28 = v23_0;
                                                                                                                            v23_0 = v22_0;
                                                                                                                            v22_0 = v38_28;
                                                                                                                            v26_1 = v40_2;
                                                                                                                            v5_0 = v1_1;
                                                                                                                            v9_0 = v3_3;
                                                                                                                            v3_1 = v8_0;
                                                                                                                            v1_1 = v10_0;
                                                                                                                            v38_4 = v24_1;
                                                                                                                            v10_0 = v25_7;
                                                                                                                            v8_0 = String v0_59;
                                                                                                                            v0_1 = v12_0;
                                                                                                                            v12_0 = v7_0;
                                                                                                                            v7_0 = v4_10;
                                                                                                                            v4_0 = v11_0;
                                                                                                                            v11_0 = v6_0;
                                                                                                                            v6_10 = v2_1;
                                                                                                                            v2_1 = v15_3;
                                                                                                                        }
                                                                                                                    } catch (String v0_70) {
                                                                                                                    }
                                                                                                                    v40_4 = v15_3;
                                                                                                                    String v15_13 = v22_0;
                                                                                                                    v26_1 = v1_1;
                                                                                                                    v1_1 = v4_10;
                                                                                                                    v4_0 = v14_0;
                                                                                                                    v14_0 = v7_0;
                                                                                                                    v7_0 = v26_10;
                                                                                                                    v38_4 = v10_0;
                                                                                                                    v22_0 = v23_2;
                                                                                                                    v10_0 = v5_1;
                                                                                                                    v23_0 = v15_13;
                                                                                                                }
                                                                                                            } catch (String v0_70) {
                                                                                                                String v10_11 = v6_19;
                                                                                                                v6_0 = v10_8;
                                                                                                                v3_3 = v34_17;
                                                                                                                v40_4 = v15_3;
                                                                                                                v15_11 = v22_0;
                                                                                                                v38_4 = v10_11;
                                                                                                            }
                                                                                                        } catch (String v0_70) {
                                                                                                            v10_11 = v6_19;
                                                                                                            v6_0 = v10_8;
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    try {
                                                                                                        java.util.Iterator v23_1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v24_1);
                                                                                                        java.util.Iterator v26_9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v6_0.size());
                                                                                                        v2_1.a = v1_1;
                                                                                                        v2_1.b = v6_0;
                                                                                                        v2_1.c = v7_0;
                                                                                                        v2_1.d = v12_0;
                                                                                                        v2_1.e = v13_2;
                                                                                                        v2_1.f = v8_0;
                                                                                                        v2_1.g = v3_3;
                                                                                                        v2_1.h = v14_0;
                                                                                                        v2_1.j = v10_0;
                                                                                                        v2_1.m = v11_0;
                                                                                                        java.util.Iterator v27_5 = v1_1;
                                                                                                        com.yunke.helper.utils.WindowConsoleLogUtils v1_45 = v25_7;
                                                                                                        try {
                                                                                                            v2_1.k = v1_45;
                                                                                                            v25_7 = v1_45;
                                                                                                            com.yunke.helper.utils.WindowConsoleLogUtils v1_46 = v24_1;
                                                                                                            try {
                                                                                                                v2_1.l = v1_46;
                                                                                                                v24_1 = v1_46;
                                                                                                                try {
                                                                                                                    v2_1.p = 4;
                                                                                                                    String v39_7 = v2_1;
                                                                                                                    String v35_11 = v7_0;
                                                                                                                    try {
                                                                                                                        v0_23 = v9_23.invoke(v35_11, "验证失败", v23_1, v26_9, v39_7);
                                                                                                                        v7_0 = v35_11;
                                                                                                                        v2_1 = v39_7;
                                                                                                                        v1_1 = v40_2;
                                                                                                                    } catch (String v0_58) {
                                                                                                                        v7_0 = v35_11;
                                                                                                                        v2_1 = v39_7;
                                                                                                                        v26_1 = v40_2;
                                                                                                                        v9_0 = v3_3;
                                                                                                                        v3_1 = v8_0;
                                                                                                                        v1_1 = v10_0;
                                                                                                                        v23_0 = v22_0;
                                                                                                                        v38_4 = v24_1;
                                                                                                                        v10_0 = v25_7;
                                                                                                                        v8_0 = v0_58;
                                                                                                                        v22_0 = v5_1;
                                                                                                                        v0_1 = v12_0;
                                                                                                                        v5_0 = v27_5;
                                                                                                                    }
                                                                                                                    if (v0_23 != v1_1) {
                                                                                                                        v9_0 = v3_3;
                                                                                                                        v3_3 = v27_5;
                                                                                                                        try {
                                                                                                                            v0_57 = ((com.yunke.helper.script.StepExecutionEngine$StepResult) v0_23);
                                                                                                                        } catch (String v0_59) {
                                                                                                                            v26_1 = v1_1;
                                                                                                                            v1_1 = v10_0;
                                                                                                                            v23_0 = v22_0;
                                                                                                                            v38_4 = v24_1;
                                                                                                                            v10_0 = v25_7;
                                                                                                                            v22_0 = v5_1;
                                                                                                                            v5_0 = v3_3;
                                                                                                                            v3_1 = v8_0;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } catch (String v0_58) {
                                                                                                                }
                                                                                                            } catch (String v0_58) {
                                                                                                                v24_1 = 4;
                                                                                                            }
                                                                                                        } catch (String v0_58) {
                                                                                                            v25_7 = v1_46;
                                                                                                        }
                                                                                                    } catch (String v0_58) {
                                                                                                        v27_5 = v1_45;
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                v8_0.invoke(v14_0.n(), kotlin.coroutines.jvm.internal.Boxing.boxInt(v24_1), "验证失败");
                                                                                            }
                                                                                        } catch (String v0_56) {
                                                                                            v27_3 = v1_1;
                                                                                            v1_44 = v2_1;
                                                                                            v26_7 = v4_10;
                                                                                            v4_24 = v15_3;
                                                                                            v15_10 = v22_0;
                                                                                            v2_5 = v23_0;
                                                                                        }
                                                                                        v9_0 = v3_3;
                                                                                        v3_1 = v8_0;
                                                                                        v23_0 = v15_10;
                                                                                        v38_4 = v24_1;
                                                                                        v5_0 = v27_3;
                                                                                        v8_0 = v0_56;
                                                                                        v0_1 = v12_0;
                                                                                        v12_0 = v7_0;
                                                                                        v7_0 = v26_7;
                                                                                        v26_1 = v40_2;
                                                                                        v22_0 = v2_5;
                                                                                        v2_1 = v4_24;
                                                                                        v4_0 = v11_0;
                                                                                        v11_0 = v6_0;
                                                                                        v6_10 = v1_44;
                                                                                        v1_1 = v10_0;
                                                                                        v10_0 = v25_7;
                                                                                    } else {
                                                                                        try {
                                                                                            v3_3.m().add(kotlin.coroutines.jvm.internal.Boxing.boxInt(v5_1));
                                                                                            v3_3.n().add(kotlin.coroutines.jvm.internal.Boxing.boxInt(v5_1));
                                                                                            v40_2 = v4_10;
                                                                                            try {
                                                                                                v3_3.l().put(kotlin.coroutines.jvm.internal.Boxing.boxInt(v5_1), "成功");
                                                                                                v3_3.q((v3_3.i() + 1));
                                                                                            } catch (String v0_59) {
                                                                                                v25_7 = v9_0;
                                                                                                v15_3 = v24_5;
                                                                                                v4_10 = v26_0;
                                                                                                v24_1 = v5_1;
                                                                                            }
                                                                                            if (v13_2 != null) {
                                                                                                try {
                                                                                                    v13_2.invoke(v14_0.n(), kotlin.coroutines.jvm.internal.Boxing.boxInt(v5_1));
                                                                                                } catch (String v0_21) {
                                                                                                    java.util.Iterator v38_27 = v23_0;
                                                                                                    v23_0 = v22_0;
                                                                                                    v22_0 = v38_27;
                                                                                                    v38_4 = v5_1;
                                                                                                    v4_0 = v11_0;
                                                                                                    v5_0 = v1_1;
                                                                                                    v11_0 = v6_0;
                                                                                                    v1_1 = v10_0;
                                                                                                    v6_10 = v2_1;
                                                                                                    v10_0 = v9_0;
                                                                                                    v2_1 = v24_5;
                                                                                                    v9_0 = v3_3;
                                                                                                }
                                                                                            }
                                                                                            String v0_85 = v14_0.n();
                                                                                            String v4_31 = new StringBuilder();
                                                                                            v15_3 = v24_5;
                                                                                            try {
                                                                                                v4_31.append(v15_3);
                                                                                                v4_31.append(v0_85);
                                                                                                v4_31.append("执行成功并验证通过");
                                                                                                v4_10 = v26_0;
                                                                                                try {
                                                                                                    com.yunke.util.j.a(v4_10, v4_31.toString());
                                                                                                    String v0_89 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                                                                    v24_1 = v5_1;
                                                                                                    try {
                                                                                                        com.yunke.helper.script.StepExecutionEngine$StepResult v5_39 = v14_0.n();
                                                                                                        v25_7 = v9_0;
                                                                                                    } catch (String v0_59) {
                                                                                                        v25_7 = v9_0;
                                                                                                    }
                                                                                                    String v9_26 = new StringBuilder();
                                                                                                    v9_26.append(v15_3);
                                                                                                    v9_26.append(v5_39);
                                                                                                    v9_26.append("完成");
                                                                                                    v0_89.f(v9_26.toString());
                                                                                                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_42 = v23_0;
                                                                                                    v23_0 = v22_0;
                                                                                                    v22_0 = v5_42;
                                                                                                    v9_0 = v3_3;
                                                                                                    v3_3 = v7_0;
                                                                                                    v5_18 = v10_0;
                                                                                                    v10_0 = v24_1;
                                                                                                    v7_0 = v4_10;
                                                                                                    v24_1 = v14_0;
                                                                                                    v4_10 = v25_7;
                                                                                                    v14_0 = v11_0;
                                                                                                    v11_0 = v2_1;
                                                                                                    v2_1 = v15_3;
                                                                                                } catch (String v0_59) {
                                                                                                    v24_1 = v5_1;
                                                                                                }
                                                                                            } catch (String v0_59) {
                                                                                                v24_1 = v5_1;
                                                                                                v25_7 = v9_0;
                                                                                                v4_10 = v26_0;
                                                                                            }
                                                                                        } catch (String v0_59) {
                                                                                            v40_2 = v4_10;
                                                                                        }
                                                                                    }
                                                                                } catch (String v0_59) {
                                                                                }
                                                                            } else {
                                                                                try {
                                                                                    v2_1.a = v1_1;
                                                                                    v2_1.b = v6_0;
                                                                                    v2_1.c = v7_0;
                                                                                    v2_1.d = v12_0;
                                                                                    v2_1.e = v13_2;
                                                                                    v2_1.f = v8_0;
                                                                                    v2_1.g = v14_0;
                                                                                    v2_1.h = v3_3;
                                                                                    v2_1.j = v10_0;
                                                                                    v2_1.m = v11_0;
                                                                                    v2_1.k = v9_0;
                                                                                    v2_1.l = v5_1;
                                                                                    v2_1.p = 3;
                                                                                    v0_23 = v0_49.invoke(v7_0, v2_1);
                                                                                } catch (String v0_53) {
                                                                                    java.util.Iterator v38_19 = v23_0;
                                                                                    v23_0 = v22_0;
                                                                                    v22_0 = v38_19;
                                                                                    v38_4 = v5_1;
                                                                                    v5_0 = v1_1;
                                                                                    v1_1 = v10_0;
                                                                                    v10_0 = v9_0;
                                                                                    v9_0 = v14_0;
                                                                                    v14_0 = v3_3;
                                                                                    v3_1 = v8_0;
                                                                                    v8_0 = v0_53;
                                                                                    v0_1 = v12_0;
                                                                                    v12_0 = v7_0;
                                                                                    v7_0 = v26_0;
                                                                                    v26_1 = v4_10;
                                                                                    v4_0 = v11_0;
                                                                                    v11_0 = v6_0;
                                                                                    v6_10 = v2_1;
                                                                                    v2_1 = v24_5;
                                                                                }
                                                                                if (v0_23 != v4_10) {
                                                                                    com.yunke.helper.script.StepExecutionEngine$Step v32_4 = v14_0;
                                                                                    v14_0 = v3_3;
                                                                                    v3_3 = v32_4;
                                                                                    try {
                                                                                        v0_52 = ((Boolean) v0_23).booleanValue();
                                                                                    } catch (String v0_53) {
                                                                                        java.util.Iterator v38_20 = v23_0;
                                                                                        v23_0 = v22_0;
                                                                                        v22_0 = v38_20;
                                                                                        v38_4 = v5_1;
                                                                                        v5_0 = v1_1;
                                                                                        v1_1 = v10_0;
                                                                                        v10_0 = v9_0;
                                                                                        v9_0 = v3_3;
                                                                                    }
                                                                                } else {
                                                                                    v5_29 = v4_10;
                                                                                }
                                                                            }
                                                                        }
                                                                    } catch (String v0_3) {
                                                                        java.util.Iterator v34_3 = v23_0;
                                                                        v23_0 = v22_0;
                                                                        v22_0 = v34_3;
                                                                        v28_0 = v1_1;
                                                                        v39_1 = v2_1;
                                                                        v40_2 = v4_10;
                                                                        v25_0 = v5_1;
                                                                        v36_1 = v7_0;
                                                                        v27_0 = v9_0;
                                                                        v31_0 = v10_0;
                                                                        v30_0 = v11_0;
                                                                        v34_2 = v12_0;
                                                                        v35_1 = v13_2;
                                                                        v2_1 = v24_5;
                                                                        v7_0 = v26_0;
                                                                        v24_1 = v3_3;
                                                                    }
                                                                    v26_1 = v8_0;
                                                                    v8_0 = v6_0;
                                                                } catch (String v0_3) {
                                                                    java.util.Iterator v34_1 = v23_0;
                                                                    v23_0 = v22_0;
                                                                    v22_0 = v34_1;
                                                                    v28_0 = v1_1;
                                                                    v39_1 = v2_1;
                                                                    v40_2 = v4_10;
                                                                    v25_0 = v5_1;
                                                                    v36_1 = v7_0;
                                                                    v26_1 = v8_0;
                                                                    v27_0 = v9_0;
                                                                    v31_0 = v10_0;
                                                                    v30_0 = v11_0;
                                                                    v34_2 = v12_0;
                                                                    v35_1 = v13_2;
                                                                    v7_0 = v15_3;
                                                                    v2_1 = v24_5;
                                                                    v24_1 = v3_3;
                                                                }
                                                            } else {
                                                            }
                                                        } catch (String v0_136) {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils v3_224 = v23_0;
                                                            v23_0 = v22_0;
                                                            v22_0 = v3_224;
                                                            v3_216 = v34_5;
                                                        }
                                                    } catch (String v0_136) {
                                                        com.yunke.helper.utils.WindowConsoleLogUtils v3_222 = v23_0;
                                                        v23_0 = v22_0;
                                                        v22_0 = v3_222;
                                                        v3_216 = v34_5;
                                                        v4_46 = v2_1;
                                                        v2_1 = v24_5;
                                                        v9_0 = v25_5;
                                                    }
                                                } catch (String v0_136) {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils v3_220 = v23_0;
                                                    v23_0 = v22_0;
                                                    v22_0 = v3_220;
                                                    v3_216 = v34_5;
                                                    v11_0 = v35_2;
                                                }
                                            } catch (String v0_136) {
                                                com.yunke.helper.utils.WindowConsoleLogUtils v3_219 = v23_0;
                                                v23_0 = v22_0;
                                                v22_0 = v3_219;
                                                v3_216 = v34_5;
                                                v11_0 = v35_2;
                                                v5_55 = v36_2;
                                            }
                                        } catch (String v0_136) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils v3_215 = v23_0;
                                            v23_0 = v22_0;
                                            v22_0 = v3_215;
                                            v3_216 = v34_5;
                                            v11_0 = v35_2;
                                            v5_55 = v36_2;
                                            v10_22 = p37;
                                        }
                                    } else {
                                        String v0_94 = (v34_5 + 1);
                                        v25_5 = v9_0;
                                        String v9_27 = v2_1.size();
                                        v35_2 = v11_0;
                                        int v11_8 = v10_0.n();
                                        v36_2 = v5_18;
                                        com.yunke.helper.script.StepExecutionEngine$StepResult v5_44 = new StringBuilder();
                                        p37 = v10_0;
                                        v5_44.append("跳过步骤");
                                        v5_44.append(v0_94);
                                        v5_44.append("/");
                                        v5_44.append(v9_27);
                                        v5_44.append(": ");
                                        v5_44.append(v11_8);
                                        com.yunke.util.j.a(v15_3, v5_44.toString());
                                        v14_0.q((v14_0.i() + 1));
                                        v11_0 = v35_2;
                                        v5_18 = v36_2;
                                        v10_12 = v6_10;
                                        v3_3 = v7_0;
                                        v34_5 = v14_0;
                                        v6_10 = v22_0;
                                        v7_0 = v23_0;
                                        v14_0 = v24_5;
                                        v9_0 = v25_5;
                                        v4_10 = v26_1;
                                    }
                                } else {
                                    try {
                                        v10_12.a = v1_1;
                                        v10_12.b = v2_1;
                                        v10_12.c = v3_3;
                                        v10_12.d = v12_0;
                                        v10_12.e = v13_2;
                                        v10_12.f = v8_0;
                                        v14_0 = v34_5;
                                        try {
                                            v10_12.g = v14_0;
                                            v10_12.h = v7_11;
                                            v25_8 = v1_1;
                                            v1_1 = 0;
                                            try {
                                                v10_12.i = 0;
                                                v10_12.j = v5_18;
                                                v10_12.m = v11_0;
                                                v10_12.k = v9_0;
                                                v10_12.l = v6_0;
                                                v1_1 = 1;
                                                v10_12.p = 1;
                                                v0_23 = v0_120.invoke(v3_3, v10_12);
                                            } catch (String v0_123) {
                                                java.util.Iterator v38_36 = v8_0;
                                                v8_0 = v0_123;
                                                v0_1 = v12_0;
                                                v12_0 = v3_3;
                                                v3_1 = v38_36;
                                                java.util.Iterator v38_37 = v23_0;
                                                v23_0 = v22_0;
                                                v22_0 = v38_37;
                                                v26_1 = v4_10;
                                                v1_1 = v5_18;
                                                v38_4 = v6_0;
                                                v6_10 = v10_12;
                                                v4_0 = v11_0;
                                                v5_0 = v25_8;
                                                v11_0 = v2_1;
                                                v10_0 = v9_0;
                                                v9_0 = v14_0;
                                                v2_1 = v24_5;
                                                v14_0 = v7_11;
                                            }
                                            if (v0_23 != v4_10) {
                                                v5_1 = v2_1;
                                                v2_1 = v10_12;
                                                v10_0 = v7_11;
                                                v7_0 = v3_3;
                                                v3_3 = v12_0;
                                                v12_0 = v5_18;
                                                try {
                                                    if (((Boolean) v0_23).booleanValue() != v1_1) {
                                                        v6_10 = v2_1;
                                                        v2_1 = v5_1;
                                                        v5_18 = v12_0;
                                                        v12_0 = v3_3;
                                                        v3_204 = v6_0;
                                                        v26_1 = v4_10;
                                                        v1_1 = v25_8;
                                                    } else {
                                                        v6_10 = v2_1;
                                                        v2_1 = v5_1;
                                                        v5_18 = v12_0;
                                                        v12_0 = v3_3;
                                                        v3_204 = v6_0;
                                                        v26_1 = v4_10;
                                                        v1_1 = v25_8;
                                                        v0_128 = 1;
                                                    }
                                                } catch (String v0_126) {
                                                    java.util.Iterator v38_38 = v8_0;
                                                    v8_0 = v0_126;
                                                    v0_1 = v3_3;
                                                    v3_1 = v38_38;
                                                    java.util.Iterator v38_39 = v10_0;
                                                    v10_0 = v9_0;
                                                    v9_0 = v14_0;
                                                    v14_0 = v38_39;
                                                    java.util.Iterator v38_40 = v23_0;
                                                    v23_0 = v22_0;
                                                    v22_0 = v38_40;
                                                    v26_1 = v4_10;
                                                    v38_4 = v6_0;
                                                    v4_0 = v11_0;
                                                    v1_1 = v12_0;
                                                    v6_10 = v2_1;
                                                    v11_0 = v5_1;
                                                    v12_0 = v7_0;
                                                    v7_0 = v15_3;
                                                    v2_1 = v24_5;
                                                }
                                            } else {
                                            }
                                        } catch (String v0_123) {
                                            v25_8 = v1_1;
                                        }
                                    } catch (String v0_123) {
                                        v14_0 = v34_5;
                                    }
                                }
                            } else {
                                com.yunke.util.j.a(v15_3, v19_0);
                                return v18_1;
                            }
                        }
                    } else {
                        com.yunke.util.j.c("StepEngine", "步骤列表为空");
                        return "步骤列表为空";
                    }
                case 1:
                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_48 = v2_1.k;
                    v11_0 = v2_1.m;
                    v12_0 = v2_1.j;
                    String v13_27 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    Exception v18_11 = v2_1.l;
                    v34_5 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    v35_2 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    v36_2 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    p37 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    v38_33 = v2_1.c;
                    v39_12 = ((java.util.List) v2_1.b);
                    com.yunke.helper.utils.WindowConsoleLogUtils v3_199 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    v20_0 = "找不到目标步骤: ";
                    v25_8 = v3_199;
                    v22_0 = "验证失败且无法回退";
                    v23_0 = "验证失败";
                    v21_0 = "失败: ";
                    v19_0 = "中断了";
                    v10_0 = v13_27;
                    v24_5 = "步骤";
                    v6_0 = v18_11;
                    v1_1 = 1;
                    v14_0 = v34_5;
                    v13_2 = v36_2;
                    v3_3 = p37;
                    v7_0 = v38_33;
                    v9_0 = v5_48;
                    v18_1 = "中断";
                    v8_0 = v35_2;
                    v5_1 = v39_12;
                    break;
                case 2:
                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_47 = v2_1.k;
                    v11_0 = v2_1.m;
                    java.util.Iterator v12_13 = v2_1.j;
                    String v13_25 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    Exception v18_10 = v2_1.l;
                    v34_5 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    v35_2 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    v36_2 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    p37 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    v38_33 = v2_1.c;
                    v39_12 = ((java.util.List) v2_1.b);
                    com.yunke.helper.utils.WindowConsoleLogUtils v3_184 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    v20_0 = "找不到目标步骤: ";
                    v1_1 = v3_184;
                    v22_0 = "验证失败且无法回退";
                    v23_0 = "验证失败";
                    v21_0 = "失败: ";
                    v19_0 = "中断了";
                    v10_0 = v12_13;
                    v3_3 = v13_25;
                    v24_5 = "步骤";
                    v14_0 = v34_5;
                    v13_2 = v36_2;
                    v12_0 = p37;
                    v7_0 = v38_33;
                    v6_0 = v39_12;
                    v9_0 = v5_47;
                    v5_1 = v18_10;
                    v18_1 = "中断";
                    v8_0 = v35_2;
                    break;
                case 3:
                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_46 = v2_1.k;
                    v11_0 = v2_1.m;
                    java.util.Iterator v12_12 = v2_1.j;
                    String v13_23 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    Exception v18_9 = v2_1.l;
                    v34_5 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    v35_2 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    v36_2 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    p37 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    v38_33 = v2_1.c;
                    v39_12 = ((java.util.List) v2_1.b);
                    com.yunke.helper.utils.WindowConsoleLogUtils v3_170 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    v20_0 = "找不到目标步骤: ";
                    v1_1 = v3_170;
                    v22_0 = "验证失败且无法回退";
                    v23_0 = "验证失败";
                    v21_0 = "失败: ";
                    v19_0 = "中断了";
                    v10_0 = v12_12;
                    v24_5 = "步骤";
                    v26_0 = "StepEngine";
                    v3_3 = v34_5;
                    v12_0 = p37;
                    v7_0 = v38_33;
                    v6_0 = v39_12;
                    v9_0 = v5_46;
                    v14_0 = v13_23;
                    v5_1 = v18_9;
                    v13_2 = v36_2;
                    v18_1 = "中断";
                    v8_0 = v35_2;
                    break;
                case 4:
                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_45 = v2_1.k;
                    v11_0 = v2_1.m;
                    java.util.Iterator v12_11 = v2_1.j;
                    String v13_21 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    Exception v18_8 = v2_1.l;
                    v34_5 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    v35_2 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    v36_2 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    p37 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    v38_33 = v2_1.c;
                    v39_12 = ((java.util.List) v2_1.b);
                    v3_3 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    v20_0 = "找不到目标步骤: ";
                    v1_1 = v4_10;
                    v25_7 = v5_45;
                    v22_0 = "验证失败且无法回退";
                    v5_1 = "验证失败";
                    v21_0 = "失败: ";
                    v19_0 = "中断了";
                    v10_0 = v12_11;
                    v4_10 = "StepEngine";
                    v24_1 = v18_8;
                    v9_0 = v34_5;
                    v12_0 = p37;
                    v7_0 = v38_33;
                    v6_0 = v39_12;
                    v18_1 = "中断";
                    v15_3 = "步骤";
                    v8_0 = v35_2;
                    v14_0 = v13_21;
                    v13_2 = v36_2;
                    break;
                case 5:
                    v5_1 = v2_1.k;
                    int v11_12 = v2_1.m;
                    java.util.Iterator v12_10 = v2_1.j;
                    String v13_19 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    Exception v18_7 = v2_1.l;
                    v34_5 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    v35_2 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    v36_2 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    p37 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    v38_33 = v2_1.c;
                    v39_12 = ((java.util.List) v2_1.b);
                    v3_3 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    v20_0 = "找不到目标步骤: ";
                    v1_1 = v4_10;
                    v22_0 = "验证失败且无法回退";
                    v23_2 = "验证失败";
                    v21_0 = "失败: ";
                    v19_0 = "中断了";
                    v4_10 = v12_10;
                    v7_0 = v13_19;
                    v26_10 = "StepEngine";
                    v10_0 = v18_7;
                    v9_0 = v34_5;
                    v13_2 = v36_2;
                    v12_0 = p37;
                    v6_0 = v39_12;
                    v18_1 = "中断";
                    v15_3 = "步骤";
                    v8_0 = v35_2;
                    v14_0 = v11_12;
                    v11_0 = v38_33;
                    break;
                case 6:
                    v5_1 = v2_1.k;
                    int v11_11 = v2_1.m;
                    java.util.Iterator v12_9 = v2_1.j;
                    String v13_17 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    Exception v18_6 = v2_1.l;
                    v34_5 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    v35_2 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    v36_2 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    p37 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    v38_33 = v2_1.c;
                    v39_12 = ((java.util.List) v2_1.b);
                    v3_3 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    v20_0 = "找不到目标步骤: ";
                    v1_1 = v4_10;
                    v22_0 = "验证失败且无法回退";
                    v23_2 = "验证失败";
                    v21_0 = "失败: ";
                    v19_0 = "中断了";
                    v4_10 = v12_9;
                    v7_0 = v13_17;
                    v26_10 = "StepEngine";
                    v10_0 = v18_6;
                    v9_0 = v34_5;
                    v13_2 = v36_2;
                    v12_0 = p37;
                    v6_0 = v39_12;
                    v18_1 = "中断";
                    v15_3 = "步骤";
                    v8_0 = v35_2;
                    v14_0 = v11_11;
                    v11_0 = v38_33;
                    break;
                case 7:
                    v5_1 = v2_1.k;
                    int v11_10 = v2_1.m;
                    java.util.Iterator v12_8 = v2_1.j;
                    String v13_15 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    Exception v18_5 = v2_1.l;
                    v34_5 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    v35_2 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    v36_2 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    p37 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    v38_33 = v2_1.c;
                    v39_12 = ((java.util.List) v2_1.b);
                    v3_3 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    v20_0 = "找不到目标步骤: ";
                    v1_1 = v4_10;
                    v23_2 = "验证失败";
                    v21_0 = "失败: ";
                    v19_0 = "中断了";
                    v4_10 = v12_8;
                    v7_0 = v13_15;
                    v40_10 = "步骤";
                    v26_10 = "StepEngine";
                    v10_0 = v18_5;
                    v9_0 = v34_5;
                    v13_2 = v36_2;
                    v12_0 = p37;
                    v15_3 = "验证失败且无法回退";
                    v18_1 = "中断";
                    v14_0 = v11_10;
                    v8_0 = v35_2;
                    v11_0 = v38_33;
                    v6_0 = v39_12;
                    break;
                case 8:
                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_36 = v2_1.k;
                    v11_0 = v2_1.m;
                    java.util.Iterator v12_5 = v2_1.j;
                    String v13_10 = ((com.yunke.helper.script.StepExecutionEngine$StepResult) v2_1.i);
                    Exception v18_4 = v2_1.l;
                    v34_5 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    v35_2 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    v36_2 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    p37 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    v38_10 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    v39_3 = v2_1.c;
                    v40_4 = ((java.util.List) v2_1.b);
                    v3_42 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    v24_5 = v34_5;
                    v20_0 = "找不到目标步骤: ";
                    v27_1 = v5_36;
                    v23_0 = "验证失败且无法回退";
                    v22_0 = "验证失败";
                    v5_21 = "失败: ";
                    v19_0 = "中断了";
                    v10_0 = v12_5;
                    v21_4 = v13_10;
                    v1_1 = v18_4;
                    v13_2 = p37;
                    v12_0 = v38_10;
                    v7_1 = v39_3;
                    v6_0 = v40_4;
                    v9_15 = v4_10;
                    v18_1 = "中断";
                    v4_1 = "步骤";
                    v14_0 = v35_2;
                    v8_0 = v36_2;
                    break;
                case 9:
                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_31 = v2_1.k;
                    int v11_6 = v2_1.m;
                    java.util.Iterator v12_4 = v2_1.j;
                    String v13_8 = ((com.yunke.helper.script.StepExecutionEngine$StepResult) v2_1.i);
                    Exception v18_3 = v2_1.l;
                    v34_5 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    v35_2 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    v36_2 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    p37 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    v38_10 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    v39_3 = v2_1.c;
                    String v40_8 = ((java.util.List) v2_1.b);
                    v3_42 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    v11_0 = v40_8;
                    v40_4 = "步骤";
                    v14_0 = v11_6;
                    v20_0 = "找不到目标步骤: ";
                    v23_0 = "验证失败且无法回退";
                    v22_0 = "验证失败";
                    v21_0 = "失败: ";
                    v19_0 = "中断了";
                    v26_2 = "StepEngine";
                    v1_1 = v18_3;
                    v6_0 = v34_5;
                    v7_1 = v35_2;
                    v9_15 = v4_10;
                    v10_0 = v5_31;
                    v18_1 = "中断";
                    v15_3 = v12_4;
                    v4_1 = v13_8;
                    v8_0 = v36_2;
                    v13_2 = p37;
                    v5_21 = v38_10;
                    v12_0 = v39_3;
                    break;
                case 10:
                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_22 = v2_1.k;
                    int v11_5 = v2_1.m;
                    java.util.Iterator v12_3 = v2_1.j;
                    String v13_6 = ((com.yunke.helper.script.StepExecutionEngine$StepResult) v2_1.i);
                    Exception v18_2 = v2_1.l;
                    v34_5 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    v35_2 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    v36_2 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    p37 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    v38_10 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    v39_3 = v2_1.c;
                    String v40_5 = ((java.util.List) v2_1.b);
                    com.yunke.helper.utils.WindowConsoleLogUtils v3_54 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    v11_0 = v40_5;
                    v40_4 = "步骤";
                    v14_0 = v11_5;
                    v20_0 = "找不到目标步骤: ";
                    v1_1 = v3_54;
                    v23_0 = "验证失败且无法回退";
                    v22_0 = "验证失败";
                    v21_0 = "失败: ";
                    v19_0 = "中断了";
                    v6_0 = v13_6;
                    v26_2 = "StepEngine";
                    v3_42 = v34_5;
                    v7_1 = v35_2;
                    v13_2 = p37;
                    v9_15 = v4_10;
                    v10_0 = v5_22;
                    v15_3 = v12_3;
                    v4_1 = v18_2;
                    v5_21 = v38_10;
                    v12_0 = v39_3;
                    v18_1 = "中断";
                    v8_0 = v36_2;
                    break;
                case 11:
                    v5_26 = v2_1.k;
                    int v11_15 = v2_1.m;
                    java.util.Iterator v12_15 = v2_1.j;
                    String v13_29 = ((com.yunke.helper.script.StepExecutionEngine$StepResult) v2_1.i);
                    java.util.Iterator v34_24 = v2_1.l;
                    String v35_17 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    String v36_12 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    p37 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    java.util.Iterator v38_41 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    String v39_14 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    String v40_1 = v2_1.c;
                    Exception v18_0 = ((java.util.List) v2_1.b);
                    com.yunke.helper.utils.WindowConsoleLogUtils v3_6 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_23);
                        v20_0 = "找不到目标步骤: ";
                        v28_1 = v3_6;
                        v23_0 = "验证失败且无法回退";
                        v22_0 = "验证失败";
                        v21_0 = "失败: ";
                        v19_0 = "中断了";
                        v6_1 = v13_29;
                        v26_2 = "StepEngine";
                        v9_2 = v34_24;
                        v3_13 = v35_17;
                        v7_1 = v36_12;
                        v13_2 = v38_41;
                        v1_8 = v39_14;
                        v10_2 = v4_10;
                        v4_0 = v11_15;
                        v15_3 = v12_15;
                        v11_0 = v18_0;
                        v12_0 = v40_1;
                        v18_1 = "中断";
                        v40_4 = "步骤";
                        v8_0 = p37;
                    } catch (String v0_12) {
                        v13_2 = v38_41;
                        v20_0 = v1_8;
                        v26_1 = v4_0;
                        v23_0 = v6_1;
                        v22_0 = v7_1;
                        v21_0 = v9_2;
                        v19_0 = v10_2;
                        v4_0 = v11_0;
                        v1_1 = v12_0;
                        v7_0 = v15_3;
                        v11_0 = "中断";
                        v38_4 = v34_24;
                        v9_0 = v36_12;
                        v12_0 = "步骤";
                        v6_10 = v2_1;
                        v10_0 = v5_26;
                        v18_1 = p37;
                        v2_1 = "步骤";
                        v14_0 = v35_17;
                        v8_0 = v0_12;
                        v5_0 = v3_13;
                        v3_1 = p37;
                        v0_1 = v39_14;
                    }
                    break;
                case 12:
                    com.yunke.helper.script.StepExecutionEngine$StepResult v5_38 = v2_1.k;
                    int v11_7 = v2_1.m;
                    String v13_11 = v2_1.j;
                    java.util.Iterator v12_7 = ((Exception) v2_1.i);
                    java.util.Iterator v34_23 = ((com.yunke.helper.script.StepExecutionEngine$Step) v2_1.h);
                    String v35_16 = ((com.yunke.helper.script.StepExecutionEngine$a) v2_1.g);
                    String v36_11 = ((kotlin.jvm.functions.Function3) v2_1.f);
                    p37 = ((kotlin.jvm.functions.Function2) v2_1.e);
                    java.util.Iterator v38_34 = ((kotlin.jvm.functions.Function2) v2_1.d);
                    String v39_13 = v2_1.c;
                    String v40_19 = ((java.util.List) v2_1.b);
                    com.yunke.helper.utils.WindowConsoleLogUtils v3_168 = ((com.yunke.helper.script.StepExecutionEngine) v2_1.a);
                    kotlin.ResultKt.throwOnFailure(v0_23);
                    v19_3 = p37;
                    v16_1 = v38_34;
                    v20_0 = "找不到目标步骤: ";
                    v1_1 = v3_168;
                    v23_0 = "验证失败且无法回退";
                    v22_0 = "验证失败";
                    v18_1 = "中断";
                    v21_0 = "失败: ";
                    v7_0 = "StepEngine";
                    v3_87 = v34_23;
                    v9_0 = v35_16;
                    v8_0 = v36_11;
                    v6_21 = v40_19;
                    v15_25 = v5_38;
                    v5_29 = v4_10;
                    v4_38 = "中断了";
                    v10_19 = v13_11;
                    v13_12 = v11_7;
                    v11_9 = v2_1;
                    v2_1 = "步骤";
                    v14_5 = v12_7;
                    v12_0 = v39_13;
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (String v0_108) {
            v20_0 = v1_1;
            v26_1 = v4_10;
            v23_0 = v6_0;
            v22_0 = v7_0;
            v21_0 = v9_0;
            v19_0 = v10_0;
            v4_0 = v11_0;
            v1_1 = v12_0;
            v7_0 = v15_3;
            v9_0 = v34_5;
            v12_0 = v38_33;
            v11_0 = v39_12;
            v6_10 = v2_1;
            v10_0 = v5_1;
            v2_1 = v14_0;
            v38_4 = v18_1;
            v5_0 = v3_3;
            v18_1 = v8_0;
            v14_0 = v13_2;
            v3_1 = v35_2;
            v13_2 = v36_2;
            v8_0 = v0_108;
            v0_1 = p37;
        } catch (String v0_98) {
            v0_1 = v38_10;
            v38_4 = v18_1;
            v18_1 = v8_0;
            v8_0 = v0_98;
            v13_2 = p37;
            v20_0 = v1_1;
            v26_1 = v4_1;
            v23_0 = v6_0;
            v22_0 = v7_1;
            v21_0 = v9_15;
            v19_0 = v10_0;
            v4_0 = v11_0;
            v1_1 = v12_0;
            v7_0 = v15_3;
            v9_0 = v35_2;
            v12_0 = v39_3;
            v11_0 = v40_4;
            v6_10 = v2_1;
            v10_0 = v5_21;
            v2_1 = v14_0;
            v14_0 = v34_5;
            v5_0 = v3_42;
            v3_1 = v36_2;
        }
        return v5_29;
    }
}
