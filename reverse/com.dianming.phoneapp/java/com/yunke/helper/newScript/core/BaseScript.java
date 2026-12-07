package com.yunke.helper.newScript.core;
public abstract class BaseScript {
    public static final int d = 8;
    private int a;
    private int b;
    private java.util.List c;

    static BaseScript()
    {
        return;
    }

    public BaseScript()
    {
        return;
    }

    static synthetic Object B(com.yunke.helper.newScript.core.BaseScript p0, kotlin.coroutines.Continuation p1)
    {
        return kotlin.Unit.INSTANCE;
    }

    static synthetic Object D(com.yunke.helper.newScript.core.BaseScript p0, com.yunke.helper.newScript.core.ScriptStep p1, com.yunke.helper.newScript.core.StepResult p2, kotlin.coroutines.Continuation p3)
    {
        return kotlin.Unit.INSTANCE;
    }

    static synthetic Object F(com.yunke.helper.newScript.core.BaseScript p1, com.yunke.helper.newScript.core.ScriptStep p2, int p3, kotlin.coroutines.Continuation p4)
    {
        String v2_1 = p2.d();
        int v3_1 = (p3 + 1);
        p4 = p1.b;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(v2_1);
        v0_1.append(" (");
        v0_1.append(v3_1);
        v0_1.append("/");
        v0_1.append(p4);
        v0_1.append(")");
        p1.x(v0_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    static synthetic Object H(com.yunke.helper.newScript.core.BaseScript p0, com.yunke.helper.newScript.core.ScriptStep p1, int p2, kotlin.coroutines.Continuation p3)
    {
        kotlin.Unit v0_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v1_2 = p1.d();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("准备执行 ");
        v2_1.append(v1_2);
        v0_2.f(v2_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    static synthetic Object J(com.yunke.helper.newScript.core.BaseScript p0, String p1, com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext p2, kotlin.coroutines.Continuation p3)
    {
        return 0;
    }

    static synthetic Object N(com.yunke.helper.newScript.core.BaseScript p4, com.yunke.helper.newScript.core.ScriptStep p5, com.yunke.helper.newScript.core.PageNode p6, String p7, String p8, kotlin.coroutines.Continuation p9)
    {
        String v0_3;
        if (!(p9 instanceof com.yunke.helper.newScript.core.BaseScript$f)) {
            v0_3 = new com.yunke.helper.newScript.core.BaseScript$f(p4, p9);
        } else {
            v0_3 = ((com.yunke.helper.newScript.core.BaseScript$f) p9);
            String v1_2 = ((com.yunke.helper.newScript.core.BaseScript$f) p9).g;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.core.BaseScript$f) p9).g = (v1_2 - -2147483648);
            }
        }
        StringBuilder v9_3 = v0_3.e;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.g;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v9_3);
            StringBuilder v9_5 = p4.k(p5, p6, p7, p8);
            v0_3.a = p4;
            v0_3.b = p5;
            v0_3.c = p6;
            v0_3.d = p7;
            v0_3.g = 1;
            v9_3 = p4.I(p8, v9_5, v0_3);
            if (v9_3 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p7 = ((String) v0_3.d);
                p6 = ((com.yunke.helper.newScript.core.PageNode) v0_3.c);
                p5 = ((com.yunke.helper.newScript.core.ScriptStep) v0_3.b);
                p4 = ((com.yunke.helper.newScript.core.BaseScript) v0_3.a);
                kotlin.ResultKt.throwOnFailure(v9_3);
            }
        }
        StringBuilder v9_6 = ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision) v9_3);
        if (v9_6 != null) {
            if (!(v9_6 instanceof com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Success)) {
                if (!(v9_6 instanceof com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Retry)) {
                    if (!(v9_6 instanceof com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$NeedRecover)) {
                        if (!(v9_6 instanceof com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Failed)) {
                            if (!(v9_6 instanceof com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Ignore)) {
                                throw new kotlin.NoWhenBranchMatchedException();
                            } else {
                                String v5_11 = p5.d();
                                StringBuilder v6_10 = new StringBuilder();
                                v6_10.append("AI Agent忽略本次兜底: ");
                                v6_10.append(v5_11);
                                p4.x(v6_10.toString());
                                return 0;
                            }
                        } else {
                            StringBuilder v6_11 = ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Failed) v9_6).d();
                            if (!kotlin.text.StringsKt.isBlank(v6_11)) {
                                p7 = v6_11;
                            }
                            String v5_13 = p5.d();
                            StringBuilder v6_13 = new StringBuilder();
                            v6_13.append("AI Agent判定无法继续: ");
                            v6_13.append(v5_13);
                            v6_13.append(" - ");
                            v6_13.append(p7);
                            p4.x(v6_13.toString());
                            return new com.yunke.helper.newScript.core.StepResult$Failed(p7);
                        }
                    } else {
                        StringBuilder v9_8 = ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$NeedRecover) v9_6);
                        String v7_9 = v9_8.f();
                        if (v7_9 != null) {
                            p6 = v7_9;
                        }
                        if (p6 != null) {
                            String v7_1 = v9_8.e();
                            if (kotlin.text.StringsKt.isBlank(v7_1)) {
                                v7_1 = "AI Agent建议恢复后重试当前步骤";
                            }
                            String v8_2 = p6.getName();
                            String v5_1 = p5.d();
                            StringBuilder v9_2 = new StringBuilder();
                            v9_2.append("AI Agent建议恢复到 ");
                            v9_2.append(v8_2);
                            v9_2.append(": ");
                            v9_2.append(v5_1);
                            v9_2.append(" - ");
                            v9_2.append(v7_1);
                            p4.x(v9_2.toString());
                            return new com.yunke.helper.newScript.core.StepResult$NeedRecover(p6, v7_1);
                        } else {
                            String v5_3 = v9_8.e();
                            StringBuilder v6_2 = new StringBuilder();
                            v6_2.append("AI Agent要求恢复页面，但缺少恢复目标节点: ");
                            v6_2.append(v5_3);
                            String v5_4 = v6_2.toString();
                            p4.x(v5_4);
                            return new com.yunke.helper.newScript.core.StepResult$Failed(v5_4);
                        }
                    }
                } else {
                    StringBuilder v6_3 = ((com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Retry) v9_6).d();
                    if (kotlin.text.StringsKt.isBlank(v6_3)) {
                        v6_3 = "AI Agent建议重试当前步骤";
                    }
                    String v5_5 = p5.d();
                    String v7_5 = new StringBuilder();
                    v7_5.append("AI Agent建议重试: ");
                    v7_5.append(v5_5);
                    v7_5.append(" - ");
                    v7_5.append(v6_3);
                    p4.x(v7_5.toString());
                    return new com.yunke.helper.newScript.core.StepResult$Retry(v6_3);
                }
            } else {
                String v5_7 = p5.d();
                StringBuilder v6_5 = new StringBuilder();
                v6_5.append("AI Agent判定当前步骤已成功: ");
                v6_5.append(v5_7);
                p4.x(v6_5.toString());
                return com.yunke.helper.newScript.core.StepResult$Success.b;
            }
        } else {
            return 0;
        }
    }

    public static final synthetic Object a(com.yunke.helper.newScript.core.BaseScript p0, com.yunke.helper.newScript.core.ScriptStep$Loop p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.o(p1, p2, p3);
    }

    public static final synthetic Object b(com.yunke.helper.newScript.core.BaseScript p0, com.yunke.helper.newScript.core.ScriptStep p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return p0.p(p1, p2, p3);
    }

    public static final synthetic Object c(com.yunke.helper.newScript.core.BaseScript p0, com.yunke.helper.newScript.core.ScriptStep p1, kotlin.coroutines.Continuation p2)
    {
        return p0.q(p1, p2);
    }

    public static final synthetic Object d(com.yunke.helper.newScript.core.BaseScript p0, com.yunke.helper.newScript.core.ScriptStep p1, com.yunke.helper.newScript.core.StepResult$Failed p2, kotlin.coroutines.Continuation p3)
    {
        return p0.w(p1, p2, p3);
    }

    public static synthetic com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision h(com.yunke.helper.newScript.core.BaseScript p0, String p1, com.yunke.helper.newScript.core.PageNode p2, int p3, Object p4)
    {
        if (p4 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: aiAgentNeedRecover");
        } else {
            if ((p3 & 2) != 0) {
                p2 = 0;
            }
            return p0.g(p1, p2);
        }
    }

    private final void l()
    {
        try {
            String v0_1 = com.yunke.helper.task.TaskId.get().mTaskKey;
        } catch (String v0_2) {
            com.yunke.helper.script.Script v1_1 = this.v();
            String v0_3 = v0_2.getMessage();
            String v2_3 = new StringBuilder();
            v2_3.append("---cleanupTaskWindowIfNeeded error---");
            v2_3.append(v0_3);
            com.yunke.util.j.a(v1_1, v2_3.toString());
            return;
        }
        if (v0_1 != null) {
            if (v0_1.length() != 0) {
                com.yunke.helper.script.Script v1_3 = this.v();
                String v2_0 = new StringBuilder();
                v2_0.append("---BaseScript 结束清理 task_windows_table---taskKey=");
                v2_0.append(v0_1);
                com.yunke.util.j.a(v1_3, v2_0.toString());
                com.yunke.helper.script.Script.a.i(v0_1);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    private final Object o(com.yunke.helper.newScript.core.ScriptStep$Loop p25, int p26, kotlin.coroutines.Continuation p27)
    {
        Integer v3_3;
        int v0_0 = p25;
        if (!(p27 instanceof com.yunke.helper.newScript.core.BaseScript$b)) {
            v3_3 = new com.yunke.helper.newScript.core.BaseScript$b(this, p27);
        } else {
            v3_3 = ((com.yunke.helper.newScript.core.BaseScript$b) p27);
            com.yunke.helper.newScript.core.LoopErrorStrategy v4_13 = ((com.yunke.helper.newScript.core.BaseScript$b) p27).r;
            if ((v4_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.core.BaseScript$b) p27).r = (v4_13 - -2147483648);
            }
        }
        try {
            int v14_5;
            com.yunke.helper.newScript.core.LoopErrorStrategy v6_3;
            kotlin.jvm.functions.Function4 v10_14;
            boolean v11_4;
            Integer v25_14;
            kotlin.jvm.functions.Function4 v18_0;
            int v14_9;
            com.yunke.helper.newScript.core.LoopErrorStrategy v6_8;
            Object v2_12;
            Object v2_14;
            int v0_39;
            com.yunke.helper.newScript.core.LoopErrorStrategy v6_11;
            int v14_14;
            Integer v25_21;
            com.yunke.helper.newScript.core.LoopErrorStrategy v6_12;
            Object v2_16;
            boolean v11_0;
            com.yunke.helper.newScript.core.LoopErrorStrategy v6_14;
            boolean v11_13;
            int v0_57;
            kotlin.jvm.functions.Function4 v10_7;
            com.yunke.helper.newScript.core.LoopErrorStrategy v6_17;
            com.yunke.helper.newScript.core.LoopErrorStrategy v26_2;
            Object v2_25;
            com.yunke.helper.newScript.core.LoopErrorStrategy v26_7;
            int v14_27;
            java.util.List v7_2;
            boolean v15_0;
            boolean v15_1;
            Object v12_0;
            Object v12_1;
            Integer v3_2;
            Object v12_2;
            Object v2_0;
            java.util.List v7_7;
            java.util.List v7_8;
            com.yunke.helper.newScript.core.LoopErrorStrategy v1_9;
            java.util.List v7_10;
            kotlin.jvm.functions.Function4 v10_0;
            com.yunke.helper.newScript.core.LoopErrorStrategy v4_0;
            com.yunke.helper.newScript.core.LoopErrorStrategy v4_1;
            int v0_85;
            boolean v15_11;
            java.util.List v7_14;
            Integer v20_2;
            boolean v15_14;
            Integer v20_4;
            Object v12_13;
            com.yunke.helper.newScript.core.LoopErrorStrategy v4_6;
            Integer v20_5;
            int v8_0;
            Integer v20_6;
            int v8_1;
            int v8_3;
            boolean v11_7;
            com.yunke.helper.newScript.core.LoopErrorStrategy v4_11;
            boolean v15_20;
            Integer v13_0;
            Integer v13_1;
            int v0_4;
            int v8_7;
            com.yunke.helper.newScript.core.LoopErrorStrategy v4_14;
            com.yunke.helper.newScript.core.LoopErrorStrategy v1_3;
            com.yunke.helper.newScript.core.LoopErrorStrategy v1_2;
            int v16_1;
            Integer v13_4;
            kotlin.jvm.functions.Function4 v18_1;
            com.yunke.helper.newScript.core.LoopErrorStrategy v1_30;
            Integer v5_0;
            boolean v11_11;
            Integer v5_1;
            int v0_83;
            Integer v5_2;
            Integer v5_6;
            int v9_0;
            Integer v13_13;
            kotlin.jvm.functions.Function4 v10_8;
            Integer v5_8;
            kotlin.jvm.functions.Function4 v10_15;
            Integer v5_9;
            Integer v25_1;
            Integer v5_10;
            Integer v25_2;
            int v9_5;
            Integer v5_12;
            Integer v25_4;
            int v9_6;
            kotlin.jvm.functions.Function4 v10_28;
            int v9_8;
            Integer v5_15;
            int v14_0;
            Integer v3_0;
            Integer v5_16;
            Integer v25_8;
            int v14_1;
            int v14_2;
            int v19_0;
            Integer v25_10;
            com.yunke.helper.newScript.core.LoopErrorStrategy v1_25;
            Object v2_13 = v3_3.p;
            com.yunke.helper.newScript.core.LoopErrorStrategy v4_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int v8_2 = "脚本被取消";
            int v9_7 = " 条";
            switch (v3_3.r) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    Object v2_17 = p25.d();
                    Integer v5_14 = new StringBuilder();
                    v5_14.append("开始循环步骤: ");
                    v5_14.append(v2_17);
                    this.x(v5_14.toString());
                    v3_3.a = this;
                    v3_3.b = p25;
                    v3_3.r = 1;
                    if (this.E(p25, p26, v3_3) != v4_5) {
                        v5_12 = this;
                        v6_14 = v0_0;
                        v7_10 = v5_12;
                        v0_85 = 0;
                        v5_10 = 0;
                        if (!v7_10.K()) {
                            v1_2 = v4_5;
                            v18_1 = v9_7;
                            int v0_16 = v6_14.d();
                            Object v2_3 = new StringBuilder();
                            v2_3.append("循环步骤完成: ");
                            v2_3.append(v0_16);
                            v2_3.append("，共处理 ");
                            v2_3.append(v5_10);
                            v2_3.append(v18_1);
                            v7_10.x(v2_3.toString());
                            v3_3.a = 0;
                            v3_3.b = 0;
                            v3_3.c = 0;
                            v3_3.d = 0;
                            v3_3.e = 0;
                            v3_3.f = 0;
                            v3_3.g = 0;
                            v3_3.h = 0;
                            v3_3.i = 0;
                            v3_3.r = 14;
                            if (v7_10.C(v6_14, com.yunke.helper.newScript.core.StepResult$Success.b, v3_3) != v1_2) {
                                return com.yunke.helper.newScript.core.StepResult$Success.b;
                            } else {
                            }
                        } else {
                            Object v2_23 = v6_14.t();
                            v3_3.a = v7_10;
                            v3_3.b = v6_14;
                            v3_3.c = 0;
                            v3_3.d = 0;
                            v3_3.e = 0;
                            v3_3.f = 0;
                            v3_3.g = 0;
                            v3_3.h = 0;
                            v3_3.i = 0;
                            v3_3.j = v5_10;
                            v3_3.k = v0_85;
                            v3_3.r = 2;
                            v2_13 = v2_23.invoke(v3_3);
                            if (v2_13 != v4_5) {
                                Object v2_24 = ((com.yunke.helper.newScript.core.LoopBatch) v2_13);
                                if (!v2_24.g().isEmpty()) {
                                    Object v12_16;
                                    kotlin.jvm.functions.Function4 v10_21 = (v0_85 + 1);
                                    boolean v11_16 = v2_24.g().size();
                                    if (v2_24.h() == null) {
                                        v12_16 = "";
                                    } else {
                                        Object v12_17 = v2_24.h();
                                        Integer v13_16 = new StringBuilder();
                                        v13_16.append("，总计 ");
                                        v13_16.append(v12_17);
                                        v13_16.append(v9_7);
                                        v12_16 = v13_16.toString();
                                    }
                                    Integer v13_18 = new StringBuilder();
                                    v13_18.append("获取第 ");
                                    v13_18.append(v10_21);
                                    v13_18.append(" 批数据，共 ");
                                    v13_18.append(v11_16);
                                    v13_18.append(v9_7);
                                    v13_18.append(v12_16);
                                    v7_10.x(v13_18.toString());
                                    v7_8 = v5_10;
                                    v5_15 = v7_10;
                                    v12_13 = v2_24;
                                    v2_25 = v6_14;
                                    v11_13 = v2_24.g().iterator();
                                    v6_12 = v0_85;
                                    v0_57 = 0;
                                    if (!v11_13.hasNext()) {
                                        Integer v25_16 = v2_25;
                                        v1_2 = v4_5;
                                        int v19_7 = v8_2;
                                        v18_1 = v9_7;
                                        int v0_89 = (v12_13.g().size() + v7_8);
                                        if (v12_13.f()) {
                                            v6_14 = v25_16;
                                            v4_5 = v1_2;
                                            v7_10 = v5_15;
                                            v9_7 = v18_1;
                                            v8_2 = v19_7;
                                            v5_10 = v0_89;
                                            v0_85 = (v6_12 + 1);
                                        } else {
                                            v5_15.x("没有更多数据，循环结束");
                                            v6_14 = v25_16;
                                            v7_10 = v5_15;
                                            v5_10 = v0_89;
                                        }
                                    } else {
                                        kotlin.jvm.functions.Function4 v10_16 = (v0_57 + 1);
                                        Integer v13_19 = v11_13.next();
                                        if (v5_15.K()) {
                                            int v0_90 = (v0_57 + v7_8);
                                            Integer v25_17 = v0_90;
                                            v0_83 = ((String) v2_25.r().invoke(v13_19, kotlin.coroutines.jvm.internal.Boxing.boxInt(v0_90), v12_13.h()));
                                            v5_15.x(String.valueOf(v0_83));
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f(v0_83);
                                            try {
                                                int v14_25 = v2_25.s();
                                                boolean v15_18 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v25_17);
                                                com.yunke.helper.newScript.core.LoopErrorStrategy v1_29 = v12_13.h();
                                                v3_3.a = v5_15;
                                                v3_3.b = v2_25;
                                                v3_3.c = v12_13;
                                                v3_3.d = v11_13;
                                                v3_3.e = v13_19;
                                                v3_3.f = v0_83;
                                                Integer v25_18 = v2_25;
                                                v2_25 = 0;
                                                try {
                                                    v3_3.g = 0;
                                                    v3_3.h = 0;
                                                    v3_3.i = 0;
                                                    v3_3.j = v7_8;
                                                    v3_3.k = v6_12;
                                                    v3_3.l = v10_16;
                                                    v3_3.r = 3;
                                                    v2_13 = v14_25.invoke(v13_19, v15_18, v1_29, v3_3);
                                                } catch (int v0_84) {
                                                    com.yunke.helper.newScript.core.LoopErrorStrategy v1_26 = v4_5;
                                                    v19_0 = v8_2;
                                                    v18_0 = v9_7;
                                                    v2_25 = v25_18;
                                                    com.yunke.helper.newScript.core.LoopErrorStrategy v4_8 = v0_84.getMessage();
                                                    int v8_5 = new StringBuilder();
                                                    v8_5.append("生成子步骤失败: ");
                                                    v8_5.append(v4_8);
                                                    v5_15.x(v8_5.toString());
                                                    if (v2_25.u() != com.yunke.helper.newScript.core.LoopErrorStrategy.b) {
                                                        v4_5 = v1_26;
                                                        v0_57 = v10_16;
                                                        v9_7 = v18_0;
                                                        v8_2 = v19_0;
                                                    } else {
                                                        int v0_93 = v0_84.getMessage();
                                                        Object v2_31 = new StringBuilder();
                                                        v2_31.append("生成子步骤失败: ");
                                                        v2_31.append(v0_93);
                                                        return new com.yunke.helper.newScript.core.StepResult$Failed(v2_31.toString());
                                                    }
                                                }
                                                if (v2_13 != v4_5) {
                                                    v14_14 = v5_15;
                                                    v5_9 = v10_16;
                                                    v10_15 = v13_19;
                                                    v13_13 = v25_18;
                                                    try {
                                                        v1_30 = ((java.util.List) v2_13).iterator();
                                                        v2_16 = v0_83;
                                                        v15_14 = v11_13;
                                                        v0_4 = v14_14;
                                                        v11_13 = 0;
                                                        v14_14 = v10_15;
                                                        v10_14 = v7_8;
                                                        v7_8 = v6_12;
                                                        v6_12 = v5_9;
                                                        v5_8 = 0;
                                                    } catch (int v0_84) {
                                                        v1_26 = v4_5;
                                                        v19_0 = v8_2;
                                                        v18_0 = v9_7;
                                                        v10_16 = 0;
                                                        v2_25 = v13_13;
                                                        v5_15 = v14_14;
                                                    }
                                                    if (!v1_30.hasNext()) {
                                                        v1_2 = v4_5;
                                                        v19_0 = v8_2;
                                                        v18_0 = v9_7;
                                                        v4_11 = v2_16;
                                                        v8_7 = v5_8;
                                                        v2_25 = v13_13;
                                                        v11_13 = v15_14;
                                                        v5_15 = v0_4;
                                                        v0_57 = v6_12;
                                                        v6_12 = v7_8;
                                                        v7_8 = v10_14;
                                                        if (v8_7 == 0) {
                                                            v4_5 = v1_2;
                                                        } else {
                                                            int v8_11 = v2_25.v();
                                                            if (v8_11 == 0) {
                                                                int v8_15 = com.yunke.helper.newScript.core.BaseScript$WhenMappings.a[v2_25.u().ordinal()];
                                                                if (v8_15 == 1) {
                                                                    v5_15.x("跳过当前元素，继续下一个");
                                                                    int v8_16 = v5_15.c;
                                                                    v3_3.a = v5_15;
                                                                    v3_3.b = v2_25;
                                                                    v3_3.c = v12_13;
                                                                    v3_3.d = v11_13;
                                                                    v3_3.e = 0;
                                                                    v3_3.f = 0;
                                                                    v3_3.g = 0;
                                                                    v3_3.h = 0;
                                                                    v3_3.i = 0;
                                                                    v3_3.j = v7_8;
                                                                    v3_3.k = v6_12;
                                                                    v3_3.l = v0_57;
                                                                    v3_3.r = 12;
                                                                    if (com.yunke.helper.newScript.core.NodeNavigator.a.a(v8_16, v3_3) != v1_2) {
                                                                        v14_9 = v7_8;
                                                                        v15_11 = v11_13;
                                                                        v11_7 = v12_13;
                                                                        v7_7 = v5_15;
                                                                        v5_6 = v6_12;
                                                                        v6_11 = v2_25;
                                                                        v3_3.a = v7_7;
                                                                        v3_3.b = v6_11;
                                                                        v3_3.c = v11_7;
                                                                        v3_3.d = v15_11;
                                                                        v3_3.j = v14_9;
                                                                        v3_3.k = v5_6;
                                                                        v3_3.l = v0_57;
                                                                        v3_3.r = 13;
                                                                        if (kotlinx.coroutines.DelayKt.delay(500, v3_3) != v1_2) {
                                                                            v2_25 = v6_11;
                                                                            v12_13 = v11_7;
                                                                            v11_13 = v15_11;
                                                                            v6_12 = v5_6;
                                                                            v5_15 = v7_7;
                                                                            v7_8 = v14_9;
                                                                        } else {
                                                                        }
                                                                    } else {
                                                                    }
                                                                } else {
                                                                    if (v8_15 == 2) {
                                                                        v5_15.x("元素处理失败，终止循环");
                                                                        com.yunke.helper.newScript.core.LoopErrorStrategy v1_42 = new StringBuilder();
                                                                        v1_42.append("循环中断：");
                                                                        v1_42.append(v4_11);
                                                                        v1_42.append(" 处理失败");
                                                                        return new com.yunke.helper.newScript.core.StepResult$Failed(v1_42.toString());
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                                v3_3.a = v5_15;
                                                                v3_3.b = v2_25;
                                                                v3_3.c = v12_13;
                                                                v3_3.d = v11_13;
                                                                v3_3.e = v4_11;
                                                                v3_3.f = 0;
                                                                v3_3.g = 0;
                                                                v3_3.h = 0;
                                                                v3_3.i = 0;
                                                                v3_3.j = v7_8;
                                                                v3_3.k = v6_12;
                                                                v3_3.l = v0_57;
                                                                v3_3.r = 11;
                                                                if (v8_11.invoke(v14_14, v3_3) != v1_2) {
                                                                    v15_20 = v2_25;
                                                                    v10_28 = v5_15;
                                                                    v5_16 = v6_12;
                                                                    v6_17 = v7_8;
                                                                    v14_27 = v12_13;
                                                                    v7_14 = v4_11;
                                                                    v4_11 = v7_14;
                                                                    v12_13 = v14_27;
                                                                    v2_25 = v15_20;
                                                                    v7_8 = v6_17;
                                                                    v6_12 = v5_16;
                                                                    v5_15 = v10_28;
                                                                } else {
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        v18_0 = v9_7;
                                                        v9_8 = (v11_13 + 1);
                                                        Integer v20_11 = v4_5;
                                                        v4_6 = ((com.yunke.helper.newScript.core.ScriptStep) v1_30.next());
                                                        if (v0_4.K()) {
                                                            v3_3.a = v0_4;
                                                            v3_3.b = v13_13;
                                                            v3_3.c = v12_13;
                                                            v3_3.d = v15_14;
                                                            v3_3.e = v14_14;
                                                            v3_3.f = v2_16;
                                                            v3_3.g = v1_30;
                                                            v3_3.h = v4_6;
                                                            Integer v25_19 = v1_30;
                                                            v3_3.i = 0;
                                                            v3_3.j = v10_14;
                                                            v3_3.k = v7_8;
                                                            v3_3.l = v6_12;
                                                            v3_3.m = v5_8;
                                                            v3_3.n = v9_8;
                                                            v3_3.r = 4;
                                                            v11_11 = v20_11;
                                                            if (v0_4.G(v4_6, v11_13, v3_3) != v11_11) {
                                                                v1_25 = v25_19;
                                                                v25_2 = new com.yunke.helper.newScript.core.StepResult$Failed("未执行");
                                                                v19_0 = v8_2;
                                                                v20_2 = v11_11;
                                                                v1_3 = v15_14;
                                                                v8_0 = 0;
                                                                v15_0 = v14_14;
                                                                v14_1 = v13_13;
                                                                v13_0 = v12_13;
                                                                v12_2 = v10_14;
                                                                v10_0 = v9_8;
                                                                v9_0 = v7_8;
                                                                v7_2 = v6_12;
                                                                v6_3 = v5_8;
                                                                v5_0 = v4_6;
                                                                v4_0 = v3_3;
                                                                v3_0 = v2_16;
                                                                v2_0 = v1_25;
                                                                if (v8_0 >= v14_1.c()) {
                                                                    v8_3 = v25_2;
                                                                    v25_21 = v3_0;
                                                                    v3_3 = v4_0;
                                                                    v11_13 = v10_0;
                                                                    v10_14 = v12_2;
                                                                    v12_13 = v13_0;
                                                                    v4_14 = v1_3;
                                                                    v13_4 = v2_0;
                                                                    v1_2 = v20_2;
                                                                    if (!(v8_3 instanceof com.yunke.helper.newScript.core.StepResult$FailedSkip)) {
                                                                        v4_5 = v1_2;
                                                                        v1_30 = v13_4;
                                                                        v13_13 = v14_1;
                                                                        v14_14 = v15_0;
                                                                        v15_14 = v4_14;
                                                                        v2_16 = v25_21;
                                                                        v5_8 = v6_3;
                                                                        v6_12 = v7_2;
                                                                        v7_8 = v9_0;
                                                                        v9_7 = v18_0;
                                                                        v8_2 = v19_0;
                                                                    } else {
                                                                        Object v2_34 = v5_0.d();
                                                                        Integer v5_18 = ((com.yunke.helper.newScript.core.StepResult$FailedSkip) v8_3).d();
                                                                        com.yunke.helper.newScript.core.LoopErrorStrategy v6_19 = new StringBuilder();
                                                                        v6_19.append("子步骤失败: ");
                                                                        v6_19.append(v2_34);
                                                                        v6_19.append(" - ");
                                                                        v6_19.append(v5_18);
                                                                        v0_4.x(v6_19.toString());
                                                                        v5_15 = v0_4;
                                                                        v11_13 = v4_14;
                                                                        v0_57 = v7_2;
                                                                        v6_12 = v9_0;
                                                                        v2_25 = v14_1;
                                                                        v14_14 = v15_0;
                                                                        v8_7 = 1;
                                                                        v4_11 = v25_21;
                                                                    }
                                                                } else {
                                                                    v4_0.a = v0_4;
                                                                    v4_0.b = v14_1;
                                                                    v4_0.c = v13_0;
                                                                    v4_0.d = v1_3;
                                                                    v4_0.e = v15_0;
                                                                    v4_0.f = v3_0;
                                                                    v4_0.g = v2_0;
                                                                    v4_0.h = v5_0;
                                                                    v4_0.i = 0;
                                                                    v4_0.j = v12_2;
                                                                    v4_0.k = v9_0;
                                                                    v4_0.l = v7_2;
                                                                    v4_0.m = v6_3;
                                                                    v4_0.n = v10_0;
                                                                    v4_0.o = v8_0;
                                                                    v4_0.r = 5;
                                                                    boolean v11_22 = v0_4.q(v5_0, v4_0);
                                                                    v1_2 = v20_2;
                                                                    if (v11_22 != v1_2) {
                                                                        v25_14 = v11_22;
                                                                        v11_4 = v15_0;
                                                                        v15_1 = v14_1;
                                                                        v14_5 = v13_0;
                                                                        v13_4 = v2_0;
                                                                        v2_14 = v1_3;
                                                                        v26_7 = v8_0;
                                                                        com.yunke.helper.newScript.core.LoopErrorStrategy v1_39;
                                                                        v8_3 = ((com.yunke.helper.newScript.core.StepResult) v25_14);
                                                                        v20_2 = v1_2;
                                                                        if (!(v8_3 instanceof com.yunke.helper.newScript.core.StepResult$Success)) {
                                                                            v1_39 = (v8_3 instanceof com.yunke.helper.newScript.core.StepResult$Skip);
                                                                        } else {
                                                                            v1_39 = 1;
                                                                        }
                                                                        com.yunke.helper.newScript.core.LoopErrorStrategy v1_40;
                                                                        if (v1_39 == null) {
                                                                            v1_40 = (v8_3 instanceof com.yunke.helper.newScript.core.StepResult$FailedSkip);
                                                                        } else {
                                                                            v1_40 = 1;
                                                                        }
                                                                        if (v1_40 != null) {
                                                                            java.util.List v21 = v7_2;
                                                                            v10_14 = v12_2;
                                                                            v12_13 = v14_5;
                                                                            v14_1 = v15_1;
                                                                            v15_0 = v11_4;
                                                                            v11_13 = v10_0;
                                                                            v25_21 = v3_0;
                                                                            v3_3 = v4_0;
                                                                            v4_14 = v2_14;
                                                                        } else {
                                                                            if (!(v8_3 instanceof com.yunke.helper.newScript.core.StepResult$Failed)) {
                                                                                com.yunke.helper.newScript.core.LoopErrorStrategy v22_2 = v6_3;
                                                                                java.util.List v21_4 = v7_2;
                                                                                v1_2 = v20_2;
                                                                                if (!(v8_3 instanceof com.yunke.helper.newScript.core.StepResult$Retry)) {
                                                                                    Integer v20_12 = v10_0;
                                                                                    if (!(v8_3 instanceof com.yunke.helper.newScript.core.StepResult$NeedRecover)) {
                                                                                        v10_0 = v20_12;
                                                                                        v25_2 = v8_3;
                                                                                        v2_0 = v13_4;
                                                                                        v13_0 = v14_5;
                                                                                        v14_1 = v15_1;
                                                                                        v8_0 = v26_7;
                                                                                        v7_2 = v21_4;
                                                                                        v6_3 = v22_2;
                                                                                        v20_2 = v1_2;
                                                                                        v15_0 = v11_4;
                                                                                        v1_3 = v2_14;
                                                                                    } else {
                                                                                        java.util.List v7_17 = ((com.yunke.helper.newScript.core.StepResult$NeedRecover) v8_3).f();
                                                                                        kotlin.jvm.functions.Function4 v10_33 = v0_4.c;
                                                                                        v4_0.a = v0_4;
                                                                                        v4_0.b = v15_1;
                                                                                        v4_0.c = v14_5;
                                                                                        v4_0.d = v2_14;
                                                                                        v4_0.e = v11_4;
                                                                                        v4_0.f = v3_0;
                                                                                        v4_0.g = v13_4;
                                                                                        v4_0.h = v5_0;
                                                                                        v4_0.i = v8_3;
                                                                                        v4_0.j = v12_2;
                                                                                        v4_0.k = v9_0;
                                                                                        Object v23_3 = v0_4;
                                                                                        v4_0.l = v21_4;
                                                                                        v4_0.m = v22_2;
                                                                                        int v0_109 = v20_12;
                                                                                        v4_0.n = v0_109;
                                                                                        Integer v25_24 = v0_109;
                                                                                        int v0_110 = v26_7;
                                                                                        v4_0.o = v0_110;
                                                                                        Integer v20_14 = v0_110;
                                                                                        v4_0.r = 9;
                                                                                        if (com.yunke.helper.newScript.core.NodeNavigator.a.g(v7_17, v10_33, v4_0) != v1_2) {
                                                                                            v26_2 = v1_2;
                                                                                            v0_39 = v5_0;
                                                                                            v10_8 = v9_0;
                                                                                            v7_2 = v21_4;
                                                                                            v6_3 = v22_2;
                                                                                            v5_2 = v25_24;
                                                                                            v9_6 = v8_3;
                                                                                            v25_10 = v20_14;
                                                                                            v8_1 = v3_0;
                                                                                            v3_2 = v2_14;
                                                                                            v2_12 = v23_3;
                                                                                            com.yunke.helper.newScript.core.LoopErrorStrategy v1_45 = (v25_10 + 1);
                                                                                            v4_0.a = v2_12;
                                                                                            v4_0.b = v15_1;
                                                                                            v4_0.c = v14_5;
                                                                                            v4_0.d = v3_2;
                                                                                            v4_0.e = v11_4;
                                                                                            v4_0.f = v8_1;
                                                                                            v4_0.g = v13_4;
                                                                                            v4_0.h = v0_39;
                                                                                            v4_0.i = v9_6;
                                                                                            v4_0.j = v12_2;
                                                                                            v4_0.k = v10_8;
                                                                                            v4_0.l = v7_2;
                                                                                            v4_0.m = v6_3;
                                                                                            v4_0.n = v5_2;
                                                                                            v4_0.o = v1_45;
                                                                                            Integer v20_0 = v0_39;
                                                                                            v4_0.r = 10;
                                                                                            v25_1 = v1_45;
                                                                                            v1_2 = v26_2;
                                                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v4_0) != v1_2) {
                                                                                                v2_0 = v13_4;
                                                                                                v13_0 = v14_5;
                                                                                                v0_4 = v2_12;
                                                                                                v14_0 = v9_6;
                                                                                                v9_0 = v10_8;
                                                                                                v16_1 = v11_4;
                                                                                                v11_0 = v12_2;
                                                                                                v10_0 = v5_2;
                                                                                                v12_0 = v8_1;
                                                                                                v5_0 = v20_0;
                                                                                                v8_0 = v25_1;
                                                                                                v20_2 = v1_2;
                                                                                                v1_3 = v3_2;
                                                                                                v3_0 = v12_0;
                                                                                                v25_2 = v14_0;
                                                                                                v14_1 = v15_1;
                                                                                                v15_0 = v16_1;
                                                                                                v12_2 = v11_0;
                                                                                            } else {
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.helper.newScript.core.LoopErrorStrategy v6_0 = (v26_7 + 1);
                                                                                    v4_0.a = v0_4;
                                                                                    v4_0.b = v15_1;
                                                                                    v4_0.c = v14_5;
                                                                                    v4_0.d = v2_14;
                                                                                    v4_0.e = v11_4;
                                                                                    v4_0.f = v3_0;
                                                                                    v4_0.g = v13_4;
                                                                                    v4_0.h = v5_0;
                                                                                    v4_0.i = v8_3;
                                                                                    v4_0.j = v12_2;
                                                                                    v4_0.k = v9_0;
                                                                                    v4_0.l = v21_4;
                                                                                    v4_0.m = v22_2;
                                                                                    v4_0.n = v10_0;
                                                                                    v4_0.o = v6_0;
                                                                                    Integer v25_3 = v6_0;
                                                                                    v4_0.r = 8;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v4_0) != v1_2) {
                                                                                        v7_2 = v21_4;
                                                                                        v6_3 = v22_2;
                                                                                        v20_4 = v11_4;
                                                                                        v11_0 = v12_2;
                                                                                        v12_1 = v8_3;
                                                                                        v8_0 = v25_3;
                                                                                        v25_4 = v20_4;
                                                                                        v20_2 = v1_2;
                                                                                        v1_3 = v2_14;
                                                                                        v2_0 = v13_4;
                                                                                        v13_0 = v14_5;
                                                                                        v14_1 = v15_1;
                                                                                        v15_0 = v25_4;
                                                                                        v25_2 = v12_1;
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                com.yunke.helper.newScript.core.LoopErrorStrategy v1_4 = (v26_7 + 1);
                                                                                Integer v25_5 = v10_0;
                                                                                if (v1_4 >= v15_1.c()) {
                                                                                    v10_0 = v25_5;
                                                                                    v21 = v7_2;
                                                                                    v8_0 = v1_4;
                                                                                    v25_2 = v8_3;
                                                                                    v1_3 = v2_14;
                                                                                    v2_0 = v13_4;
                                                                                    v13_0 = v14_5;
                                                                                    v14_1 = v15_1;
                                                                                    v15_0 = v11_4;
                                                                                } else {
                                                                                    kotlin.jvm.functions.Function4 v10_3 = v15_1.c();
                                                                                    com.yunke.helper.newScript.core.LoopErrorStrategy v22_0 = v6_3;
                                                                                    com.yunke.helper.newScript.core.LoopErrorStrategy v6_4 = ((com.yunke.helper.newScript.core.StepResult$Failed) v8_3).d();
                                                                                    java.util.List v21_2 = v7_2;
                                                                                    java.util.List v7_4 = new StringBuilder();
                                                                                    Object v23_0 = v9_0;
                                                                                    v7_4.append("子步骤失败，重试 (");
                                                                                    v7_4.append(v1_4);
                                                                                    v7_4.append("/");
                                                                                    v7_4.append(v10_3);
                                                                                    v7_4.append("): ");
                                                                                    v7_4.append(v6_4);
                                                                                    v0_4.x(v7_4.toString());
                                                                                    java.util.List v7_5 = v0_4.c;
                                                                                    v4_0.a = v0_4;
                                                                                    v4_0.b = v15_1;
                                                                                    v4_0.c = v14_5;
                                                                                    v4_0.d = v2_14;
                                                                                    v4_0.e = v11_4;
                                                                                    v4_0.f = v3_0;
                                                                                    v4_0.g = v13_4;
                                                                                    v4_0.h = v5_0;
                                                                                    v4_0.i = v8_3;
                                                                                    v4_0.j = v12_2;
                                                                                    int v9_4 = v23_0;
                                                                                    v4_0.k = v9_4;
                                                                                    v4_0.l = v21_2;
                                                                                    v4_0.m = v22_0;
                                                                                    kotlin.jvm.functions.Function4 v10_6 = v25_5;
                                                                                    v4_0.n = v10_6;
                                                                                    v4_0.o = v1_4;
                                                                                    Integer v25_7 = v1_4;
                                                                                    v4_0.r = 6;
                                                                                    com.yunke.helper.newScript.core.LoopErrorStrategy v6_7 = v20_2;
                                                                                    if (com.yunke.helper.newScript.core.NodeNavigator.a.a(v7_5, v4_0) != v6_7) {
                                                                                        v13_1 = v5_0;
                                                                                        v5_1 = v10_6;
                                                                                        v10_7 = v9_4;
                                                                                        v9_5 = v13_4;
                                                                                        v1_9 = v25_7;
                                                                                        v20_5 = v6_7;
                                                                                        v7_2 = v21_2;
                                                                                        v6_8 = v3_0;
                                                                                        v3_3 = v4_0;
                                                                                        v4_1 = v22_0;
                                                                                        v3_3.a = v0_4;
                                                                                        v3_3.b = v15_1;
                                                                                        v3_3.c = v14_5;
                                                                                        v3_3.d = v2_14;
                                                                                        v3_3.e = v11_4;
                                                                                        v3_3.f = v6_8;
                                                                                        v3_3.g = v9_5;
                                                                                        v3_3.h = v13_1;
                                                                                        v3_3.i = v8_3;
                                                                                        v3_3.j = v12_2;
                                                                                        v3_3.k = v10_7;
                                                                                        v3_3.l = v7_2;
                                                                                        v3_3.m = v4_1;
                                                                                        v3_3.n = v5_1;
                                                                                        v3_3.o = v1_9;
                                                                                        java.util.List v21_3 = v0_4;
                                                                                        v3_3.r = 7;
                                                                                        v25_8 = v2_14;
                                                                                        v1_2 = v20_5;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v3_3) != v1_2) {
                                                                                            v4_0 = v3_3;
                                                                                            v3_0 = v6_8;
                                                                                            v6_3 = v4_1;
                                                                                            v10_0 = v5_1;
                                                                                            v5_0 = v13_1;
                                                                                            v13_0 = v14_5;
                                                                                            v14_2 = v9_5;
                                                                                            v9_0 = v10_7;
                                                                                            v20_6 = v11_4;
                                                                                            v11_0 = v12_2;
                                                                                            v0_4 = v21_3;
                                                                                            v12_1 = v8_3;
                                                                                            v8_0 = v1_9;
                                                                                            v25_4 = v20_6;
                                                                                            v20_2 = v1_2;
                                                                                            v1_3 = v25_8;
                                                                                            v2_0 = v14_2;
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                        v1_2 = v6_7;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                                v1_2 = v11_11;
                                                            }
                                                        } else {
                                                            return new com.yunke.helper.newScript.core.StepResult$Failed(v8_2);
                                                        }
                                                    }
                                                } else {
                                                    v1_2 = v4_5;
                                                }
                                            } catch (int v0_84) {
                                                v1_26 = v4_5;
                                                v19_0 = v8_2;
                                                v18_0 = v9_7;
                                            }
                                        } else {
                                            return new com.yunke.helper.newScript.core.StepResult$Failed(v8_2);
                                        }
                                    }
                                } else {
                                    v7_10.x("循环数据为空，结束循环");
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                case 1:
                    v0_0 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    v5_12 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    break;
                case 2:
                    v0_85 = v3_3.k;
                    v5_10 = v3_3.j;
                    v6_14 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    v7_10 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    break;
                case 3:
                    v5_9 = v3_3.l;
                    v6_12 = v3_3.k;
                    v7_8 = v3_3.j;
                    v0_83 = ((String) v3_3.f);
                    v10_15 = v3_3.e;
                    v11_13 = ((java.util.Iterator) v3_3.d);
                    v12_13 = ((com.yunke.helper.newScript.core.LoopBatch) v3_3.c);
                    v13_13 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    v14_14 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v2_13);
                    } catch (int v0_84) {
                        v1_26 = v4_5;
                        v10_16 = v5_9;
                        v19_0 = "脚本被取消";
                        v18_0 = " 条";
                    }
                    break;
                case 4:
                    v5_8 = v3_3.m;
                    v6_12 = v3_3.l;
                    v7_8 = v3_3.k;
                    v10_14 = v3_3.j;
                    boolean v11_10 = ((com.yunke.helper.newScript.core.ScriptStep) v3_3.h);
                    Object v12_12 = ((java.util.Iterator) v3_3.g);
                    Integer v13_12 = ((String) v3_3.f);
                    v14_14 = v3_3.e;
                    v15_14 = ((java.util.Iterator) v3_3.d);
                    kotlin.jvm.functions.Function4 v18_7 = v3_3.n;
                    Integer v25_15 = ((com.yunke.helper.newScript.core.LoopBatch) v3_3.c);
                    com.yunke.helper.newScript.core.LoopErrorStrategy v26_8 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    v0_4 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    v11_11 = v4_5;
                    v4_6 = v11_10;
                    v18_0 = " 条";
                    v9_8 = v18_7;
                    v1_25 = v12_12;
                    v2_16 = v13_12;
                    v12_13 = v25_15;
                    v13_13 = v26_8;
                    break;
                case 5:
                    Integer v5_7 = v3_3.n;
                    v6_3 = v3_3.m;
                    v7_2 = v3_3.l;
                    kotlin.jvm.functions.Function4 v10_13 = v3_3.k;
                    boolean v11_8 = v3_3.j;
                    Object v12_10 = ((com.yunke.helper.newScript.core.ScriptStep) v3_3.h);
                    v13_4 = ((java.util.Iterator) v3_3.g);
                    int v14_13 = ((String) v3_3.f);
                    boolean v15_12 = v3_3.e;
                    kotlin.jvm.functions.Function4 v18_6 = v3_3.o;
                    Integer v25_13 = ((java.util.Iterator) v3_3.d);
                    com.yunke.helper.newScript.core.LoopErrorStrategy v26_6 = ((com.yunke.helper.newScript.core.LoopBatch) v3_3.c);
                    int v19_6 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    v0_4 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    v2_14 = v25_13;
                    v25_14 = v2_13;
                    v1_2 = v4_5;
                    v4_0 = v3_3;
                    v3_0 = v14_13;
                    v14_5 = v26_6;
                    v26_7 = v18_6;
                    v18_0 = " 条";
                    v9_0 = v10_13;
                    v10_0 = v5_7;
                    v5_0 = v12_10;
                    v12_2 = v11_8;
                    v11_4 = v15_12;
                    v15_1 = v19_6;
                    v19_0 = "脚本被取消";
                    break;
                case 6:
                    v5_1 = v3_3.n;
                    com.yunke.helper.newScript.core.LoopErrorStrategy v6_9 = v3_3.m;
                    v7_2 = v3_3.l;
                    v10_7 = v3_3.k;
                    boolean v11_5 = v3_3.j;
                    Object v12_8 = ((com.yunke.helper.newScript.core.StepResult) v3_3.i);
                    v13_1 = ((com.yunke.helper.newScript.core.ScriptStep) v3_3.h);
                    int v14_11 = ((java.util.Iterator) v3_3.g);
                    boolean v15_9 = ((String) v3_3.f);
                    kotlin.jvm.functions.Function4 v18_5 = v3_3.o;
                    int v19_5 = v3_3.e;
                    Integer v25_12 = ((java.util.Iterator) v3_3.d);
                    com.yunke.helper.newScript.core.LoopErrorStrategy v26_5 = ((com.yunke.helper.newScript.core.LoopBatch) v3_3.c);
                    Integer v20_10 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    v0_4 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    v20_5 = v4_5;
                    v4_1 = v6_9;
                    v6_8 = v15_9;
                    v15_1 = v20_10;
                    v19_0 = "脚本被取消";
                    v8_3 = v12_8;
                    v12_2 = v11_5;
                    v11_4 = v19_5;
                    v2_14 = v25_12;
                    v1_9 = v18_5;
                    v18_0 = " 条";
                    v9_5 = v14_11;
                    v14_5 = v26_5;
                    break;
                case 7:
                    Integer v5_5 = v3_3.n;
                    v6_3 = v3_3.m;
                    v7_2 = v3_3.l;
                    kotlin.jvm.functions.Function4 v10_12 = v3_3.k;
                    v11_0 = v3_3.j;
                    v12_1 = ((com.yunke.helper.newScript.core.StepResult) v3_3.i);
                    Integer v13_8 = ((com.yunke.helper.newScript.core.ScriptStep) v3_3.h);
                    v14_2 = ((java.util.Iterator) v3_3.g);
                    boolean v15_7 = ((String) v3_3.f);
                    kotlin.jvm.functions.Function4 v18_4 = v3_3.o;
                    int v19_4 = v3_3.e;
                    v25_8 = ((java.util.Iterator) v3_3.d);
                    com.yunke.helper.newScript.core.LoopErrorStrategy v26_4 = ((com.yunke.helper.newScript.core.LoopBatch) v3_3.c);
                    Integer v20_9 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    v0_4 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    v1_2 = v4_5;
                    v4_0 = v3_3;
                    v3_0 = v15_7;
                    v15_1 = v20_9;
                    v20_6 = v19_4;
                    v19_0 = "脚本被取消";
                    v8_0 = v18_4;
                    v18_0 = " 条";
                    v9_0 = v10_12;
                    v10_0 = v5_5;
                    v5_0 = v13_8;
                    v13_0 = v26_4;
                    break;
                case 8:
                    Integer v5_3 = v3_3.n;
                    v6_3 = v3_3.m;
                    v7_2 = v3_3.l;
                    kotlin.jvm.functions.Function4 v10_11 = v3_3.k;
                    v11_0 = v3_3.j;
                    v12_1 = ((com.yunke.helper.newScript.core.StepResult) v3_3.i);
                    Integer v13_6 = ((com.yunke.helper.newScript.core.ScriptStep) v3_3.h);
                    int v14_7 = ((java.util.Iterator) v3_3.g);
                    boolean v15_5 = ((String) v3_3.f);
                    kotlin.jvm.functions.Function4 v18_3 = v3_3.o;
                    int v19_3 = v3_3.e;
                    Integer v25_11 = ((java.util.Iterator) v3_3.d);
                    com.yunke.helper.newScript.core.LoopErrorStrategy v26_3 = ((com.yunke.helper.newScript.core.LoopBatch) v3_3.c);
                    Integer v20_8 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    v0_4 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    v2_14 = v25_11;
                    v1_2 = v4_5;
                    v4_0 = v3_3;
                    v3_0 = v15_5;
                    v15_1 = v20_8;
                    v20_4 = v19_3;
                    v19_0 = "脚本被取消";
                    v8_0 = v18_3;
                    v18_0 = " 条";
                    v9_0 = v10_11;
                    v10_0 = v5_3;
                    v5_0 = v13_6;
                    v13_4 = v14_7;
                    v14_5 = v26_3;
                    break;
                case 9:
                    v5_2 = v3_3.n;
                    v6_3 = v3_3.m;
                    v7_2 = v3_3.l;
                    v10_8 = v3_3.k;
                    boolean v11_1 = v3_3.j;
                    Object v12_4 = ((com.yunke.helper.newScript.core.StepResult) v3_3.i);
                    Integer v13_3 = ((com.yunke.helper.newScript.core.ScriptStep) v3_3.h);
                    int v14_4 = ((java.util.Iterator) v3_3.g);
                    boolean v15_3 = ((String) v3_3.f);
                    kotlin.jvm.functions.Function4 v18_2 = v3_3.o;
                    int v19_2 = v3_3.e;
                    Integer v25_9 = ((java.util.Iterator) v3_3.d);
                    com.yunke.helper.newScript.core.LoopErrorStrategy v26_1 = ((com.yunke.helper.newScript.core.LoopBatch) v3_3.c);
                    Integer v20_7 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    int v0_38 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    v2_12 = v0_38;
                    v0_39 = v13_3;
                    v13_4 = v14_4;
                    v14_5 = v26_1;
                    v26_2 = v4_5;
                    v4_0 = v3_3;
                    v3_2 = v25_9;
                    v25_10 = v18_2;
                    v18_0 = " 条";
                    v9_6 = v12_4;
                    v12_2 = v11_1;
                    v11_4 = v19_2;
                    v19_0 = "脚本被取消";
                    v8_1 = v15_3;
                    v15_1 = v20_7;
                    break;
                case 10:
                    Integer v5_17 = v3_3.n;
                    v6_3 = v3_3.m;
                    v7_2 = v3_3.l;
                    kotlin.jvm.functions.Function4 v10_29 = v3_3.k;
                    v11_0 = v3_3.j;
                    v14_0 = ((com.yunke.helper.newScript.core.StepResult) v3_3.i);
                    boolean v15_22 = ((com.yunke.helper.newScript.core.ScriptStep) v3_3.h);
                    Integer v13_21 = ((java.util.Iterator) v3_3.g);
                    v12_0 = ((String) v3_3.f);
                    v25_1 = v3_3.o;
                    com.yunke.helper.newScript.core.LoopErrorStrategy v26_12 = v3_3.e;
                    kotlin.jvm.functions.Function4 v18_9 = ((java.util.Iterator) v3_3.d);
                    int v19_10 = ((com.yunke.helper.newScript.core.LoopBatch) v3_3.c);
                    Integer v20_1 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    v0_4 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    v16_1 = v26_12;
                    v1_2 = v4_5;
                    v2_0 = v13_21;
                    v13_0 = v19_10;
                    v4_0 = v3_3;
                    v19_0 = "脚本被取消";
                    v3_2 = v18_9;
                    v18_0 = " 条";
                    v9_0 = v10_29;
                    v10_0 = v5_17;
                    v5_0 = v15_22;
                    v15_1 = v20_1;
                    break;
                case 11:
                    v0_57 = v3_3.l;
                    v5_16 = v3_3.k;
                    v6_17 = v3_3.j;
                    v7_14 = ((String) v3_3.e);
                    v11_13 = ((java.util.Iterator) v3_3.d);
                    v14_27 = ((com.yunke.helper.newScript.core.LoopBatch) v3_3.c);
                    v15_20 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    v10_28 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    v1_2 = v4_5;
                    v19_0 = "脚本被取消";
                    v18_0 = " 条";
                    break;
                case 12:
                    v0_57 = v3_3.l;
                    v5_6 = v3_3.k;
                    com.yunke.helper.newScript.core.LoopErrorStrategy v6_15 = v3_3.j;
                    java.util.List v7_12 = ((java.util.Iterator) v3_3.d);
                    v11_7 = ((com.yunke.helper.newScript.core.LoopBatch) v3_3.c);
                    int v14_17 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    boolean v15_16 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    v14_9 = v6_15;
                    v6_11 = v14_17;
                    v15_11 = v7_12;
                    v7_7 = v15_16;
                    v1_2 = v4_5;
                    v19_0 = "脚本被取消";
                    v18_0 = " 条";
                    break;
                case 13:
                    v0_57 = v3_3.l;
                    v5_6 = v3_3.k;
                    v14_9 = v3_3.j;
                    v15_11 = ((java.util.Iterator) v3_3.d);
                    v11_7 = ((com.yunke.helper.newScript.core.LoopBatch) v3_3.c);
                    v6_11 = ((com.yunke.helper.newScript.core.ScriptStep$Loop) v3_3.b);
                    v7_7 = ((com.yunke.helper.newScript.core.BaseScript) v3_3.a);
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    v1_2 = v4_5;
                    v19_0 = "脚本被取消";
                    v18_0 = " 条";
                    break;
                case 14:
                    kotlin.ResultKt.throwOnFailure(v2_13);
                    return com.yunke.helper.newScript.core.StepResult$Success.b;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (int v0_22) {
            int v19_1 = v8_2;
            com.yunke.helper.newScript.core.LoopErrorStrategy v1_11 = v0_22.getMessage();
            if (v1_11 == null) {
                Integer v3_4 = 0;
                boolean v11_3 = v3_4;
            } else {
                v3_4 = 0;
                if (kotlin.text.StringsKt.contains$default(v1_11, "The task was rejected", 0, 2, 0) != 1) {
                } else {
                    v11_3 = 1;
                }
            }
            if (!v11_3) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    com.yunke.helper.newScript.core.LoopErrorStrategy v1_15 = v0_22.getMessage();
                    Object v2_8 = new StringBuilder();
                    v2_8.append("获取数据失败: ");
                    v2_8.append(v1_15);
                    v7_10.x(v2_8.toString());
                    int v0_23 = v0_22.getMessage();
                    Object v2_10 = new StringBuilder();
                    v2_10.append("获取数据失败: ");
                    v2_10.append(v0_23);
                    return new com.yunke.helper.newScript.core.StepResult$Failed(v2_10.toString());
                }
            }
            v7_10.x("脚本被用户中断");
            return new com.yunke.helper.newScript.core.StepResult$Failed(v19_1);
        }
        return v1_2;
    }

    private final Object p(com.yunke.helper.newScript.core.ScriptStep p19, int p20, kotlin.coroutines.Continuation p21)
    {
        StringBuilder v3_1;
        Object v0_0 = p19;
        if (!(p21 instanceof com.yunke.helper.newScript.core.BaseScript$c)) {
            v3_1 = new com.yunke.helper.newScript.core.BaseScript$c(this, p21);
        } else {
            v3_1 = ((com.yunke.helper.newScript.core.BaseScript$c) p21);
            String v4_3 = ((com.yunke.helper.newScript.core.BaseScript$c) p21).h;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.core.BaseScript$c) p21).h = (v4_3 - -2147483648);
            }
        }
        try {
            boolean v9_0;
            Object v0_12;
            int v5_0;
            Object v0_13;
            int v16_2;
            Object v2_0;
            StringBuilder v15_0;
            Object v14_0;
            boolean v9_7;
            int v5_2;
            Object v0_6;
            Object v2_20;
            Object v2_1 = v3_1.f;
            String v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String v13_1 = 1;
            switch (v3_1.h) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    if (!(p19 instanceof com.yunke.helper.newScript.core.ScriptStep$Loop)) {
                        v2_0 = p20;
                        v14_0 = this;
                        v5_0 = 0;
                        if (v5_0 >= v0_0.c()) {
                            Object v0_14 = v0_0.c();
                            StringBuilder v3_3 = new StringBuilder();
                            v3_3.append("超过最大重试次数 (");
                            v3_3.append(v0_14);
                            v3_3.append(")");
                            return new com.yunke.helper.newScript.core.StepResult$Failed(v3_3.toString());
                        } else {
                            if (v14_0.K()) {
                                if (!(v0_0 instanceof com.yunke.helper.newScript.core.ScriptStep$Logic)) {
                                    v16_2 = v13_1;
                                    if (!(v0_0 instanceof com.yunke.helper.newScript.core.ScriptStep$Action)) {
                                        v3_1.a = v14_0;
                                        v3_1.b = v0_0;
                                        v3_1.c = 0;
                                        v3_1.d = v2_0;
                                        v3_1.e = v5_0;
                                        v3_1.h = 5;
                                        if (v14_0.E(v0_0, v2_0, v3_1) != v4_1) {
                                            v15_0 = v0_0;
                                            v9_0 = v14_0;
                                            v14_0 = v2_0;
                                            if (!(v15_0 instanceof com.yunke.helper.newScript.core.ScriptStep$Logic)) {
                                                if (!(v15_0 instanceof com.yunke.helper.newScript.core.ScriptStep$Action)) {
                                                    if (!(v15_0 instanceof com.yunke.helper.newScript.core.ScriptStep$Loop)) {
                                                        throw new kotlin.NoWhenBranchMatchedException();
                                                    } else {
                                                        v0_6 = com.yunke.helper.newScript.core.StepResult$Success.b;
                                                        v3_1.a = v9_0;
                                                        v3_1.b = v15_0;
                                                        v3_1.c = v0_6;
                                                        v3_1.d = v14_0;
                                                        v3_1.e = v5_0;
                                                        v3_1.h = 8;
                                                        if (v9_0.C(v15_0, v0_6, v3_1) != v4_1) {
                                                            v2_0 = v14_0;
                                                            v14_0 = v9_0;
                                                            boolean v9_23;
                                                            if (!(v0_6 instanceof com.yunke.helper.newScript.core.StepResult$Success)) {
                                                                v9_23 = (v0_6 instanceof com.yunke.helper.newScript.core.StepResult$Skip);
                                                            } else {
                                                                v9_23 = v16_2;
                                                            }
                                                            boolean v9_24;
                                                            if (!v9_23) {
                                                                v9_24 = (v0_6 instanceof com.yunke.helper.newScript.core.StepResult$FailedSkip);
                                                            } else {
                                                                v9_24 = v16_2;
                                                            }
                                                            if (!v9_24) {
                                                                if (!(v0_6 instanceof com.yunke.helper.newScript.core.StepResult$Failed)) {
                                                                    if (!(v0_6 instanceof com.yunke.helper.newScript.core.StepResult$Retry)) {
                                                                        v9_0 = (v0_6 instanceof com.yunke.helper.newScript.core.StepResult$NeedRecover);
                                                                        if (!v9_0) {
                                                                            v0_0 = v15_0;
                                                                            v13_1 = v16_2;
                                                                        } else {
                                                                            boolean v9_30 = ((com.yunke.helper.newScript.core.StepResult$NeedRecover) v0_6).f().getName();
                                                                            java.util.List v10_10 = ((com.yunke.helper.newScript.core.StepResult$NeedRecover) v0_6).e();
                                                                            int v11_4 = new StringBuilder();
                                                                            v11_4.append("步骤需要恢复到 ");
                                                                            v11_4.append(v9_30);
                                                                            v11_4.append(": ");
                                                                            v11_4.append(v10_10);
                                                                            v14_0.x(v11_4.toString());
                                                                            Object v0_33 = ((com.yunke.helper.newScript.core.StepResult$NeedRecover) v0_6).f();
                                                                            java.util.List v10_11 = v14_0.c;
                                                                            v3_1.a = v14_0;
                                                                            v3_1.b = v15_0;
                                                                            v3_1.c = 0;
                                                                            v3_1.d = v2_0;
                                                                            v3_1.e = v5_0;
                                                                            v3_1.h = 14;
                                                                            Object v0_35 = com.yunke.helper.newScript.core.NodeNavigator.a.g(v0_33, v10_11, v3_1);
                                                                            if (v0_35 != v4_1) {
                                                                                v9_0 = v14_0;
                                                                                v14_0 = v2_0;
                                                                                v2_1 = v0_35;
                                                                                if (((Boolean) v2_1).booleanValue()) {
                                                                                    v5_0++;
                                                                                    v3_1.a = v9_0;
                                                                                    v3_1.b = v15_0;
                                                                                    v3_1.d = v14_0;
                                                                                    v3_1.e = v5_0;
                                                                                    v3_1.h = 15;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                                                                        v2_0 = v14_0;
                                                                                        v14_0 = v9_0;
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    return new com.yunke.helper.newScript.core.StepResult$Failed("恢复失败");
                                                                                }
                                                                            } else {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v9_0 = v15_0.d();
                                                                        Object v0_42 = ((com.yunke.helper.newScript.core.StepResult$Retry) v0_6).d();
                                                                        java.util.List v10_14 = new StringBuilder();
                                                                        v10_14.append("步骤需要重试: ");
                                                                        v10_14.append(v9_0);
                                                                        v10_14.append(" - ");
                                                                        v10_14.append(v0_42);
                                                                        v14_0.x(v10_14.toString());
                                                                        v5_0++;
                                                                        v3_1.a = v14_0;
                                                                        v3_1.b = v15_0;
                                                                        v3_1.c = 0;
                                                                        v3_1.d = v2_0;
                                                                        v3_1.e = v5_0;
                                                                        v3_1.h = 13;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                    boolean v9_35 = com.yunke.util.GsonUtils.a.d(v0_6);
                                                                    java.util.List v10_17 = new StringBuilder();
                                                                    v10_17.append("步骤执行失败---");
                                                                    v10_17.append(v9_35);
                                                                    v14_0.x(v10_17.toString());
                                                                    Object v0_46 = ((com.yunke.helper.newScript.core.StepResult$Failed) v0_6);
                                                                    v3_1.a = v14_0;
                                                                    v3_1.b = v15_0;
                                                                    v3_1.c = 0;
                                                                    v3_1.d = v2_0;
                                                                    v3_1.e = v5_0;
                                                                    v3_1.h = 9;
                                                                    Object v0_47 = v14_0.w(v15_0, v0_46, v3_1);
                                                                    if (v0_47 != v4_1) {
                                                                        v9_0 = v14_0;
                                                                        v14_0 = v2_0;
                                                                        v2_1 = v0_47;
                                                                        Object v0_49;
                                                                        Object v2_26 = ((com.yunke.helper.newScript.core.StepResult) v2_1);
                                                                        if (!(v2_26 instanceof com.yunke.helper.newScript.core.StepResult$Success)) {
                                                                            v0_49 = (v2_26 instanceof com.yunke.helper.newScript.core.StepResult$Skip);
                                                                        } else {
                                                                            v0_49 = v16_2;
                                                                        }
                                                                        Object v0_51;
                                                                        if (v0_49 == null) {
                                                                            v0_51 = (v2_26 instanceof com.yunke.helper.newScript.core.StepResult$FailedSkip);
                                                                        } else {
                                                                            v0_51 = v16_2;
                                                                        }
                                                                        if (v0_51 == null) {
                                                                            if (!(v2_26 instanceof com.yunke.helper.newScript.core.StepResult$Failed)) {
                                                                                if (!(v2_26 instanceof com.yunke.helper.newScript.core.StepResult$Retry)) {
                                                                                    if (!(v2_26 instanceof com.yunke.helper.newScript.core.StepResult$NeedRecover)) {
                                                                                        throw new kotlin.NoWhenBranchMatchedException();
                                                                                    } else {
                                                                                        Object v0_60 = ((com.yunke.helper.newScript.core.StepResult$NeedRecover) v2_26).f().getName();
                                                                                        java.util.List v10_20 = ((com.yunke.helper.newScript.core.StepResult$NeedRecover) v2_26).e();
                                                                                        int v11_9 = new StringBuilder();
                                                                                        v11_9.append("AI Agent建议恢复到 ");
                                                                                        v11_9.append(v0_60);
                                                                                        v11_9.append(" 后重试: ");
                                                                                        v11_9.append(v10_20);
                                                                                        v9_0.x(v11_9.toString());
                                                                                        Object v2_28 = ((com.yunke.helper.newScript.core.StepResult$NeedRecover) v2_26).f();
                                                                                        java.util.List v10_21 = v9_0.c;
                                                                                        v3_1.a = v9_0;
                                                                                        v3_1.b = v15_0;
                                                                                        v3_1.d = v14_0;
                                                                                        v3_1.e = v5_0;
                                                                                        v3_1.h = 11;
                                                                                        v2_1 = com.yunke.helper.newScript.core.NodeNavigator.a.g(v2_28, v10_21, v3_1);
                                                                                        if (v2_1 != v4_1) {
                                                                                            if (((Boolean) v2_1).booleanValue()) {
                                                                                                v5_0++;
                                                                                                v3_1.a = v9_0;
                                                                                                v3_1.b = v15_0;
                                                                                                v3_1.d = v14_0;
                                                                                                v3_1.e = v5_0;
                                                                                                v3_1.h = 12;
                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                                                                                    v2_0 = v14_0;
                                                                                                    v14_0 = v9_0;
                                                                                                } else {
                                                                                                }
                                                                                            } else {
                                                                                                return new com.yunke.helper.newScript.core.StepResult$Failed("AI Agent恢复失败");
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    Object v0_70 = v15_0.d();
                                                                                    Object v2_32 = ((com.yunke.helper.newScript.core.StepResult$Retry) v2_26).d();
                                                                                    java.util.List v10_24 = new StringBuilder();
                                                                                    v10_24.append("AI Agent处理后重试当前步骤: ");
                                                                                    v10_24.append(v0_70);
                                                                                    v10_24.append(" - ");
                                                                                    v10_24.append(v2_32);
                                                                                    v9_0.x(v10_24.toString());
                                                                                    v5_0++;
                                                                                    v3_1.a = v9_0;
                                                                                    v3_1.b = v15_0;
                                                                                    v3_1.d = v14_0;
                                                                                    v3_1.e = v5_0;
                                                                                    v3_1.h = 10;
                                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                                                                        v2_0 = v14_0;
                                                                                        v14_0 = v9_0;
                                                                                    } else {
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                return v2_26;
                                                                            }
                                                                        } else {
                                                                            return v2_26;
                                                                        }
                                                                    } else {
                                                                    }
                                                                }
                                                            } else {
                                                                boolean v9_39 = com.yunke.util.GsonUtils.a.d(v0_6);
                                                                java.util.List v10_27 = new StringBuilder();
                                                                v10_27.append("步骤执行完成，多个状态---");
                                                                v10_27.append(v9_39);
                                                                v14_0.x(v10_27.toString());
                                                                return v0_6;
                                                            }
                                                        } else {
                                                        }
                                                    }
                                                } else {
                                                    Object v0_27 = ((com.yunke.helper.newScript.core.ScriptStep$Action) v15_0).o();
                                                    v3_1.a = v9_0;
                                                    v3_1.b = v15_0;
                                                    v3_1.d = v14_0;
                                                    v3_1.e = v5_0;
                                                    v3_1.h = 7;
                                                    v2_1 = v0_27.invoke(v3_1);
                                                    if (v2_1 != v4_1) {
                                                        v2_20 = ((com.yunke.helper.newScript.core.StepResult) v2_1);
                                                        v0_6 = v2_20;
                                                    } else {
                                                    }
                                                }
                                            } else {
                                                Object v0_30 = ((com.yunke.helper.newScript.core.ScriptStep$Logic) v15_0).n();
                                                v3_1.a = v9_0;
                                                v3_1.b = v15_0;
                                                v3_1.d = v14_0;
                                                v3_1.e = v5_0;
                                                v3_1.h = 6;
                                                v2_1 = v0_30.invoke(v3_1);
                                                if (v2_1 != v4_1) {
                                                    v2_20 = ((com.yunke.helper.newScript.core.StepResult) v2_1);
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        boolean v9_15 = ((com.yunke.helper.newScript.core.ScriptStep$Action) v0_0);
                                        String v13_2 = v9_15.p().getName();
                                        StringBuilder v15_6 = new StringBuilder();
                                        v15_6.append("准备导航到: ");
                                        v15_6.append(v13_2);
                                        v15_6.append(" 页面开始执行");
                                        v14_0.x(v15_6.toString());
                                        boolean v9_16 = v9_15.p();
                                        int v11_0 = v14_0.c;
                                        v3_1.a = v14_0;
                                        v3_1.b = v0_0;
                                        v3_1.c = 0;
                                        v3_1.d = v2_0;
                                        v3_1.e = v5_0;
                                        v3_1.h = 2;
                                        boolean v9_17 = com.yunke.helper.newScript.core.NodeNavigator.a.g(v9_16, v11_0, v3_1);
                                        if (v9_17 != v4_1) {
                                            v9_7 = v0_0;
                                            v0_13 = v5_0;
                                            v5_2 = v2_0;
                                            v2_1 = v9_17;
                                            if (((Boolean) v2_1).booleanValue()) {
                                                v2_0 = v5_2;
                                                v5_0 = v0_13;
                                                v0_0 = v9_7;
                                            } else {
                                                Object v2_11 = ((com.yunke.helper.newScript.core.ScriptStep$Action) v9_7).p().getName();
                                                java.util.List v10_5 = new StringBuilder();
                                                v10_5.append("无法导航到 ");
                                                v10_5.append(v2_11);
                                                v10_5.append("，尝试恢复...");
                                                v14_0.x(v10_5.toString());
                                                java.util.List v10_6 = v14_0.c;
                                                v3_1.a = v14_0;
                                                v3_1.b = v9_7;
                                                v3_1.d = v5_2;
                                                v3_1.e = v0_13;
                                                v3_1.h = 3;
                                                v2_1 = com.yunke.helper.newScript.core.NodeNavigator.a.a(v10_6, v3_1);
                                                if (v2_1 != v4_1) {
                                                    if (((com.yunke.helper.newScript.core.PageNode) v2_1) != null) {
                                                        v0_12 = (v0_13 + 1);
                                                        v3_1.a = v14_0;
                                                        v3_1.b = v9_7;
                                                        v3_1.d = v5_2;
                                                        v3_1.e = v0_12;
                                                        v3_1.h = 4;
                                                        if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                                            v2_0 = v5_2;
                                                            v5_0 = v0_12;
                                                            v0_0 = v9_7;
                                                        } else {
                                                        }
                                                    } else {
                                                        return new com.yunke.helper.newScript.core.StepResult$Failed("无法恢复到任何已知界面");
                                                    }
                                                } else {
                                                }
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                    boolean v9_18 = v0_0.d();
                                    StringBuilder v15_9 = new StringBuilder();
                                    v16_2 = v13_1;
                                    v15_9.append("执行逻辑步骤: ");
                                    v15_9.append(v9_18);
                                    v14_0.x(v15_9.toString());
                                }
                            } else {
                                return new com.yunke.helper.newScript.core.StepResult$Failed("脚本被取消");
                            }
                        }
                    } else {
                        v3_1.h = 1;
                        Object v0_86 = this.o(((com.yunke.helper.newScript.core.ScriptStep$Loop) p19), p20, v3_1);
                        if (v0_86 != v4_1) {
                            return v0_86;
                        } else {
                        }
                    }
                case 1:
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    return v2_1;
                case 2:
                    v0_13 = v3_1.e;
                    v5_2 = v3_1.d;
                    v9_7 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    v14_0 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v16_2 = 1;
                    break;
                case 3:
                    v0_13 = v3_1.e;
                    v5_2 = v3_1.d;
                    v9_7 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    v14_0 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v16_2 = 1;
                    break;
                case 4:
                    v0_12 = v3_1.e;
                    v5_2 = v3_1.d;
                    v9_7 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    v14_0 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v16_2 = 1;
                    break;
                case 5:
                    Object v0_11 = v3_1.e;
                    int v5_1 = v3_1.d;
                    boolean v9_5 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    Object v14_2 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v15_0 = v9_5;
                    v16_2 = 1;
                    v9_0 = v14_2;
                    v14_0 = v5_1;
                    v5_0 = v0_11;
                    break;
                case 6:
                    v5_0 = v3_1.e;
                    v14_0 = v3_1.d;
                    v15_0 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    v9_0 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v16_2 = 1;
                    break;
                case 7:
                    v5_0 = v3_1.e;
                    v14_0 = v3_1.d;
                    v15_0 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    v9_0 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v16_2 = 1;
                    break;
                case 8:
                    v5_0 = v3_1.e;
                    v14_0 = v3_1.d;
                    v0_6 = ((com.yunke.helper.newScript.core.StepResult) v3_1.c);
                    v15_0 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    v9_0 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v16_2 = 1;
                    break;
                case 9:
                    v5_0 = v3_1.e;
                    v14_0 = v3_1.d;
                    v15_0 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    int v16_4 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v9_0 = v16_4;
                    v16_2 = 1;
                    break;
                case 10:
                    v5_0 = v3_1.e;
                    Object v14_11 = v3_1.d;
                    v15_0 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    int v16_1 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v2_0 = v14_11;
                    v14_0 = v16_1;
                    v16_2 = 1;
                    break;
                case 11:
                    v5_0 = v3_1.e;
                    v14_0 = v3_1.d;
                    v15_0 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    int v16_14 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v9_0 = v16_14;
                    v16_2 = 1;
                    break;
                case 12:
                    v5_0 = v3_1.e;
                    Object v14_10 = v3_1.d;
                    v15_0 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    int v16_12 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v2_0 = v14_10;
                    v14_0 = v16_12;
                    v16_2 = 1;
                    break;
                case 13:
                    v5_0 = v3_1.e;
                    Object v14_9 = v3_1.d;
                    v15_0 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    int v16_10 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v2_0 = v14_9;
                    v14_0 = v16_10;
                    v16_2 = 1;
                    break;
                case 14:
                    v5_0 = v3_1.e;
                    v14_0 = v3_1.d;
                    v15_0 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    int v16_8 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v9_0 = v16_8;
                    v16_2 = 1;
                    break;
                case 15:
                    v5_0 = v3_1.e;
                    Object v14_8 = v3_1.d;
                    v15_0 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    int v16_6 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v2_0 = v14_8;
                    v14_0 = v16_6;
                    v16_2 = 1;
                    break;
                case 16:
                    Object v0_17 = v3_1.e;
                    int v5_4 = v3_1.d;
                    Object v14_7 = ((com.yunke.helper.newScript.core.ScriptStep) v3_1.b);
                    v15_0 = ((com.yunke.helper.newScript.core.BaseScript) v3_1.a);
                    kotlin.ResultKt.throwOnFailure(v2_1);
                    v2_0 = v5_4;
                    v16_2 = 1;
                    int v11 = 0;
                    v5_0 = v0_17;
                    v0_0 = v14_7;
                    v14_0 = v15_0;
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v0_4) {
            v16_2 = 1;
            v2_0 = v15_0;
            v15_0 = v9_0;
            boolean v9_41 = v0_4.getMessage();
            if (!v9_41) {
                int v11_13 = 0;
                java.util.List v10_30 = v11_13;
            } else {
                v11_13 = 0;
                if (kotlin.text.StringsKt.contains$default(v9_41, "The task was rejected", 0, 2, 0) != v16_2) {
                } else {
                    v10_30 = 1;
                }
            }
            if (v10_30 != null) {
                java.util.List v10_31 = 1;
            } else {
                if (!com.yunke.helper.script.Script.a.h()) {
                    v10_31 = v11_13;
                }
            }
            if (v10_31 == null) {
                v16_2 = 1;
                v5_0++;
                boolean v9_45 = v2_0.c();
                Object v0_76 = v0_4.getMessage();
                java.util.List v10_33 = new StringBuilder();
                v10_33.append("步骤异常 (");
                v10_33.append(v5_0);
                v10_33.append("/");
                v10_33.append(v9_45);
                v10_33.append("): ");
                v10_33.append(v0_76);
                v15_0.x(v10_33.toString());
                v3_1.a = v15_0;
                v3_1.b = v2_0;
                v3_1.c = 0;
                v3_1.d = v14_0;
                v3_1.e = v5_0;
                v3_1.h = 16;
                if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                    v0_0 = v2_0;
                    v2_0 = v14_0;
                } else {
                }
            } else {
                v15_0.x("脚本被用户中断");
                return new com.yunke.helper.newScript.core.StepResult$Failed("脚本被取消");
            }
        } catch (Object v0_4) {
            v2_0 = v15_0;
            v15_0 = v16_2;
            v16_2 = 1;
        }
        return v4_1;
    }

    private final Object q(com.yunke.helper.newScript.core.ScriptStep p14, kotlin.coroutines.Continuation p15)
    {
        StringBuilder v0_8;
        if (!(p15 instanceof com.yunke.helper.newScript.core.BaseScript$d)) {
            v0_8 = new com.yunke.helper.newScript.core.BaseScript$d(this, p15);
        } else {
            v0_8 = ((com.yunke.helper.newScript.core.BaseScript$d) p15);
            String v1_5 = ((com.yunke.helper.newScript.core.BaseScript$d) p15).e;
            if ((v1_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.core.BaseScript$d) p15).e = (v1_5 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.StepResult$Failed v15_13;
        com.yunke.helper.newScript.core.BaseScript v2_1;
        com.yunke.helper.newScript.core.BaseScript v2_10;
        com.yunke.helper.newScript.core.StepResult$Failed v15_31;
        com.yunke.helper.newScript.core.StepResult$Failed v15_5 = v0_8.c;
        String v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.core.BaseScript v2_2 = v0_8.e;
        try {
            if (v2_2 == null) {
                kotlin.ResultKt.throwOnFailure(v15_5);
                if (!(p14 instanceof com.yunke.helper.newScript.core.ScriptStep$Logic)) {
                    if (!(p14 instanceof com.yunke.helper.newScript.core.ScriptStep$Action)) {
                        if (!(p14 instanceof com.yunke.helper.newScript.core.ScriptStep$Loop)) {
                            throw new kotlin.NoWhenBranchMatchedException();
                        } else {
                            return new com.yunke.helper.newScript.core.StepResult$Failed("不支持嵌套循环");
                        }
                    } else {
                        com.yunke.helper.newScript.core.BaseScript v2_6 = ((com.yunke.helper.newScript.core.ScriptStep$Action) p14).p();
                        java.util.List v12 = this.c;
                        v0_8.a = this;
                        v0_8.b = p14;
                        v0_8.e = 3;
                        v15_5 = com.yunke.helper.newScript.core.NodeNavigator.a.g(v2_6, v12, v0_8);
                        if (v15_5 != v1_2) {
                            v2_1 = this;
                            if (((Boolean) v15_5).booleanValue()) {
                                com.yunke.helper.newScript.core.StepResult$Failed v15_10 = ((com.yunke.helper.newScript.core.ScriptStep$Action) p14).o();
                                v0_8.a = v2_1;
                                v0_8.b = p14;
                                v0_8.e = 4;
                                v15_5 = v15_10.invoke(v0_8);
                                if (v15_5 != v1_2) {
                                    v15_13 = ((com.yunke.helper.newScript.core.StepResult) v15_5);
                                    if ((v15_13 instanceof com.yunke.helper.newScript.core.StepResult$Failed)) {
                                        com.yunke.helper.newScript.core.StepResult$Failed v15_14 = ((com.yunke.helper.newScript.core.StepResult$Failed) v15_13);
                                        v0_8.a = 0;
                                        v0_8.b = 0;
                                        v0_8.e = 5;
                                        v15_5 = v2_1.w(p14, v15_14, v0_8);
                                        if (v15_5 != v1_2) {
                                            v15_13 = ((com.yunke.helper.newScript.core.StepResult) v15_5);
                                        } else {
                                            return v1_2;
                                        }
                                    }
                                } else {
                                    return v1_2;
                                }
                            } else {
                                com.yunke.helper.newScript.core.StepResult$Failed v14_8 = ((com.yunke.helper.newScript.core.ScriptStep$Action) p14).p().getName();
                                StringBuilder v0_4 = new StringBuilder();
                                v0_4.append("无法导航到 ");
                                v0_4.append(v14_8);
                                return new com.yunke.helper.newScript.core.StepResult$Failed(v0_4.toString());
                            }
                        }
                    }
                } else {
                    com.yunke.helper.newScript.core.StepResult$Failed v15_26 = p14.d();
                    com.yunke.helper.newScript.core.BaseScript v2_9 = new StringBuilder();
                    v2_9.append("正在执行子任务：");
                    v2_9.append(v15_26);
                    this.x(v2_9.toString());
                    com.yunke.helper.newScript.core.StepResult$Failed v15_30 = ((com.yunke.helper.newScript.core.ScriptStep$Logic) p14).n();
                    v0_8.a = this;
                    v0_8.b = p14;
                    v0_8.e = 1;
                    v15_5 = v15_30.invoke(v0_8);
                    if (v15_5 != v1_2) {
                        v2_10 = this;
                        v15_31 = ((com.yunke.helper.newScript.core.StepResult) v15_5);
                        if (!(v15_31 instanceof com.yunke.helper.newScript.core.StepResult$Failed)) {
                            return v15_31;
                        } else {
                            com.yunke.helper.newScript.core.StepResult$Failed v15_32 = ((com.yunke.helper.newScript.core.StepResult$Failed) v15_31);
                            v0_8.a = 0;
                            v0_8.b = 0;
                            v0_8.e = 2;
                            v15_5 = v2_10.w(p14, v15_32, v0_8);
                            if (v15_5 != v1_2) {
                                v15_31 = ((com.yunke.helper.newScript.core.StepResult) v15_5);
                                return v15_31;
                            } else {
                                return v1_2;
                            }
                        }
                    } else {
                        return v1_2;
                    }
                }
            } else {
                if (v2_2 == 1) {
                    p14 = ((com.yunke.helper.newScript.core.ScriptStep) v0_8.b);
                    v2_10 = ((com.yunke.helper.newScript.core.BaseScript) v0_8.a);
                    kotlin.ResultKt.throwOnFailure(v15_5);
                } else {
                    if (v2_2 == 2) {
                        kotlin.ResultKt.throwOnFailure(v15_5);
                    } else {
                        if (v2_2 == 3) {
                            p14 = ((com.yunke.helper.newScript.core.ScriptStep) v0_8.b);
                            v2_1 = ((com.yunke.helper.newScript.core.BaseScript) v0_8.a);
                            kotlin.ResultKt.throwOnFailure(v15_5);
                        } else {
                            if (v2_2 == 4) {
                                p14 = ((com.yunke.helper.newScript.core.ScriptStep) v0_8.b);
                                v2_1 = ((com.yunke.helper.newScript.core.BaseScript) v0_8.a);
                                kotlin.ResultKt.throwOnFailure(v15_5);
                            } else {
                                if (v2_2 != 5) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    kotlin.ResultKt.throwOnFailure(v15_5);
                                }
                            }
                        }
                    }
                }
            }
        } catch (com.yunke.helper.newScript.core.StepResult$Failed v14_24) {
            com.yunke.helper.newScript.core.StepResult$Failed v15_33 = v14_24.getMessage();
            if (v15_33 == null) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    com.yunke.helper.newScript.core.StepResult$Failed v14_1 = v14_24.getMessage();
                    StringBuilder v0_2 = new StringBuilder();
                    v0_2.append("逻辑步骤异常: ");
                    v0_2.append(v14_1);
                    com.yunke.helper.newScript.core.StepResult$Failed v14_3 = new com.yunke.helper.newScript.core.StepResult$Failed(v0_2.toString());
                } else {
                    v14_3 = new com.yunke.helper.newScript.core.StepResult$Failed("脚本被取消");
                }
            } else {
                if (kotlin.text.StringsKt.contains$default(v15_33, "The task was rejected", 0, 2, 0) != 1) {
                }
            }
            return v14_3;
        } catch (com.yunke.helper.newScript.core.StepResult$Failed v14_13) {
            com.yunke.helper.newScript.core.StepResult$Failed v15_16 = v14_13.getMessage();
            if (v15_16 == null) {
                if (!com.yunke.helper.script.Script.a.h()) {
                    com.yunke.helper.newScript.core.StepResult$Failed v14_14 = v14_13.getMessage();
                    StringBuilder v0_6 = new StringBuilder();
                    v0_6.append("操作步骤异常: ");
                    v0_6.append(v14_14);
                    com.yunke.helper.newScript.core.StepResult$Failed v14_16 = new com.yunke.helper.newScript.core.StepResult$Failed(v0_6.toString());
                } else {
                    v14_16 = new com.yunke.helper.newScript.core.StepResult$Failed("脚本被取消");
                }
            } else {
                if (kotlin.text.StringsKt.contains$default(v15_16, "The task was rejected", 0, 2, 0) != 1) {
                }
            }
            return v14_16;
        }
        return v15_13;
    }

    private final Object w(com.yunke.helper.newScript.core.ScriptStep p9, com.yunke.helper.newScript.core.StepResult$Failed p10, kotlin.coroutines.Continuation p11)
    {
        Object v0_3;
        if (!(p11 instanceof com.yunke.helper.newScript.core.BaseScript$e)) {
            v0_3 = new com.yunke.helper.newScript.core.BaseScript$e(this, p11);
        } else {
            v0_3 = ((com.yunke.helper.newScript.core.BaseScript$e) p11);
            com.yunke.helper.newScript.core.BaseScript v1_3 = ((com.yunke.helper.newScript.core.BaseScript$e) p11).d;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.core.BaseScript$e) p11).d = (v1_3 - -2147483648);
            }
        }
        com.yunke.helper.newScript.core.BaseScript$e v6 = v0_3;
        com.yunke.helper.newScript.core.StepResult v11_1 = v6.b;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.newScript.core.BaseScript v1_1 = v6.d;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v11_1);
            if (this.L(p9, p10)) {
                com.yunke.helper.newScript.core.PageNode v3_0 = this.s(p9);
                String v5 = this.r(p9);
                com.yunke.helper.newScript.core.StepResult v11_3 = p9.d();
                com.yunke.helper.newScript.core.BaseScript v1_2 = p10.d();
                String v4_1 = new StringBuilder();
                v4_1.append("步骤失败，触发一次AI Agent占位回调: ");
                v4_1.append(v11_3);
                v4_1.append(", reason=");
                v4_1.append(v1_2);
                v4_1.append(", desc=");
                v4_1.append(v5);
                this.x(v4_1.toString());
                String v4_2 = p10.d();
                v6.a = p10;
                v6.d = 1;
                v11_1 = this.M(p9, v3_0, v4_2, v5, v6);
                if (v11_1 == v0_1) {
                    return v0_1;
                }
            } else {
                return p10;
            }
        } else {
            if (v1_1 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p10 = ((com.yunke.helper.newScript.core.StepResult$Failed) v6.a);
                kotlin.ResultKt.throwOnFailure(v11_1);
            }
        }
        com.yunke.helper.newScript.core.StepResult v11_7 = ((com.yunke.helper.newScript.core.StepResult) v11_1);
        if (v11_7 != null) {
            return v11_7;
        } else {
            return p10;
        }
    }

    static synthetic Object z(com.yunke.helper.newScript.core.BaseScript p0, com.yunke.helper.newScript.core.ScriptResult p1, kotlin.coroutines.Continuation p2)
    {
        return kotlin.Unit.INSTANCE;
    }

    protected Object A(kotlin.coroutines.Continuation p1)
    {
        return com.yunke.helper.newScript.core.BaseScript.B(this, p1);
    }

    protected Object C(com.yunke.helper.newScript.core.ScriptStep p1, com.yunke.helper.newScript.core.StepResult p2, kotlin.coroutines.Continuation p3)
    {
        return com.yunke.helper.newScript.core.BaseScript.D(this, p1, p2, p3);
    }

    protected Object E(com.yunke.helper.newScript.core.ScriptStep p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return com.yunke.helper.newScript.core.BaseScript.F(this, p1, p2, p3);
    }

    protected Object G(com.yunke.helper.newScript.core.ScriptStep p1, int p2, kotlin.coroutines.Continuation p3)
    {
        return com.yunke.helper.newScript.core.BaseScript.H(this, p1, p2, p3);
    }

    protected Object I(String p1, com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext p2, kotlin.coroutines.Continuation p3)
    {
        return com.yunke.helper.newScript.core.BaseScript.J(this, p1, p2, p3);
    }

    protected boolean K()
    {
        return com.yunke.helper.script.Script.a.v();
    }

    protected boolean L(com.yunke.helper.newScript.core.ScriptStep p2, com.yunke.helper.newScript.core.StepResult$Failed p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "step");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "failedResult");
        return p2.b();
    }

    protected Object M(com.yunke.helper.newScript.core.ScriptStep p1, com.yunke.helper.newScript.core.PageNode p2, String p3, String p4, kotlin.coroutines.Continuation p5)
    {
        return com.yunke.helper.newScript.core.BaseScript.N(this, p1, p2, p3, p4, p5);
    }

    protected final com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision e(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reason");
        return new com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Failed(p2);
    }

    protected final com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision f()
    {
        return com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Ignore.a;
    }

    protected final com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision g(String p2, com.yunke.helper.newScript.core.PageNode p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reason");
        return new com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$NeedRecover(p2, p3);
    }

    protected final com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision i(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "reason");
        return new com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Retry(p2);
    }

    protected final com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision j()
    {
        return com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackDecision$Success.a;
    }

    protected com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext k(com.yunke.helper.newScript.core.ScriptStep p8, com.yunke.helper.newScript.core.PageNode p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "step");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "failedReason");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "aiAgentDescription");
        return new com.yunke.helper.newScript.core.BaseScript$AiAgentFallbackContext(p8, p9, p10, p11, this.u());
    }

    protected abstract java.util.List m();

    public final Object n(kotlin.coroutines.Continuation p15)
    {
        Object v0_2;
        if (!(p15 instanceof com.yunke.helper.newScript.core.BaseScript$a)) {
            v0_2 = new com.yunke.helper.newScript.core.BaseScript$a(this, p15);
        } else {
            v0_2 = ((com.yunke.helper.newScript.core.BaseScript$a) p15);
            com.yunke.helper.newScript.core.ScriptResult$Failed v1_6 = ((com.yunke.helper.newScript.core.BaseScript$a) p15).f;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.newScript.core.BaseScript$a) p15).f = (v1_6 - -2147483648);
            }
        }
        try {
            String v7_0;
            Object v0_1;
            com.yunke.helper.newScript.core.ScriptResult$Failed v2_30;
            String v7_1;
            com.yunke.helper.newScript.core.ScriptResult$Failed v2_14;
            String v8_5;
            com.yunke.helper.newScript.core.ScriptResult$Failed v2_24;
            com.yunke.helper.newScript.core.ScriptResult$Failed v15_8;
            com.yunke.helper.newScript.core.ScriptResult$Failed v2_12;
            com.yunke.helper.newScript.core.ScriptResult$Failed v2_3;
            com.yunke.helper.newScript.core.ScriptResult$Failed v2_7;
            com.yunke.helper.newScript.core.ScriptResult$Failed v15_7 = v0_2.d;
            com.yunke.helper.newScript.core.ScriptResult$Failed v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String v4_0 = 0;
            switch (v0_2.f) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v15_7);
                    v2_30 = this.m();
                    this.b = v2_30.size();
                    this.a = 0;
                    this.c = this.t();
                    com.yunke.helper.newScript.core.ScriptResult$Failed v15_46 = this.b;
                    String v7_18 = new StringBuilder();
                    v7_18.append("开始执行脚本，共 ");
                    v7_18.append(v15_46);
                    v7_18.append(" 个步骤");
                    this.x(v7_18.toString());
                    com.yunke.helper.newScript.core.ScriptResult$Failed v15_49 = this.c;
                    if (v15_49 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v15_49);
                        String v7_20 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v15_49, 10));
                        com.yunke.helper.newScript.core.ScriptResult$Failed v15_50 = v15_49.iterator();
                        while (v15_50.hasNext()) {
                            v7_20.add(((com.yunke.helper.newScript.core.PageNode) v15_50.next()).getName());
                        }
                        com.yunke.helper.newScript.core.ScriptResult$Failed v15_2 = new StringBuilder();
                        v15_2.append("使用自定义节点: ");
                        v15_2.append(v7_20);
                        this.x(v15_2.toString());
                    }
                    try {
                        v0_2.a = this;
                        v0_2.b = v2_30;
                        v0_2.f = 1;
                    } catch (com.yunke.helper.newScript.core.ScriptResult$Failed v15_6) {
                        com.yunke.helper.newScript.core.ScriptResult$Failed v2_0 = v0_2;
                        v0_1 = this;
                        String v7_10 = v15_6.getMessage();
                        if (v7_10 == null) {
                            com.yunke.helper.newScript.core.ScriptResult$Failed v3_2 = 0;
                        } else {
                            if (kotlin.text.StringsKt.contains$default(v7_10, "The task was rejected", 0, 2, 0) != 1) {
                            } else {
                                v3_2 = 1;
                            }
                        }
                        if (v3_2 != null) {
                            v4_0 = 1;
                        } else {
                            if (com.yunke.helper.script.Script.a.h()) {
                            }
                        }
                        if (v4_0 == null) {
                            com.yunke.helper.newScript.core.ScriptResult$Failed v3_5 = v15_6.getMessage();
                            String v4_2 = new StringBuilder();
                            v4_2.append("脚本异常: ");
                            v4_2.append(v3_5);
                            v0_1.x(v4_2.toString());
                            com.yunke.helper.newScript.core.ScriptResult$Failed v15_36 = v15_6.getMessage();
                            if (v15_36 == null) {
                                v15_36 = "未知异常";
                            }
                            com.yunke.helper.newScript.core.ScriptResult$Failed v3_8 = new com.yunke.helper.newScript.core.ScriptResult$Failed("未知", v15_36);
                            v2_0.a = v0_1;
                            v2_0.b = v3_8;
                            v2_0.c = 0;
                            v2_0.f = 8;
                            if (v0_1.y(v3_8, v2_0) != v1_1) {
                                com.yunke.helper.newScript.core.ScriptResult$Failed v1_3 = v3_8;
                                v0_1.l();
                                return v1_3;
                            } else {
                                return v1_1;
                            }
                        } else {
                            v0_1.x("脚本被用户中断");
                            com.yunke.helper.newScript.core.ScriptResult$Failed v15_40 = com.yunke.helper.newScript.core.ScriptResult$Cancelled.b;
                            v2_0.a = v0_1;
                            v2_0.b = v15_40;
                            v2_0.c = 0;
                            v2_0.f = 7;
                            if (v0_1.y(v15_40, v2_0) != v1_1) {
                                com.yunke.helper.newScript.core.ScriptResult$Failed v1_5 = v15_40;
                                v0_1.l();
                                return v1_5;
                            }
                        }
                        v15_8 = v0_2;
                        v0_1 = v8_5;
                        try {
                            if (v0_1.a >= v7_1.size()) {
                                v0_1.x("脚本执行完成");
                                v2_3 = com.yunke.helper.newScript.core.ScriptResult$Success.b;
                                v15_8.a = v0_1;
                                v15_8.b = v2_3;
                                v15_8.c = 0;
                                v15_8.f = 6;
                                v15_8 = v0_1.y(v2_3, v15_8);
                                if (v15_8 != v1_1) {
                                    v7_0 = v0_1;
                                    v7_0.l();
                                    return v2_3;
                                } else {
                                    return v1_1;
                                }
                            } else {
                                if (v0_1.K()) {
                                    v2_7 = ((com.yunke.helper.newScript.core.ScriptStep) v7_1.get(v0_1.a));
                                    String v8_3 = v0_1.a;
                                    v15_8.a = v0_1;
                                    v15_8.b = v7_1;
                                    v15_8.c = v2_7;
                                    v15_8.f = 3;
                                    String v8_4 = v0_1.p(v2_7, v8_3, v15_8);
                                    if (v8_4 != v1_1) {
                                        v0_2 = v15_8;
                                        v15_7 = v8_4;
                                        v8_5 = v0_1;
                                        com.yunke.helper.newScript.core.ScriptResult$Failed v15_9 = ((com.yunke.helper.newScript.core.StepResult) v15_7);
                                        if (!(v15_9 instanceof com.yunke.helper.newScript.core.StepResult$Success)) {
                                            if (!(v15_9 instanceof com.yunke.helper.newScript.core.StepResult$Skip)) {
                                                if (!(v15_9 instanceof com.yunke.helper.newScript.core.StepResult$FailedSkip)) {
                                                    if (!(v15_9 instanceof com.yunke.helper.newScript.core.StepResult$Failed)) {
                                                        String v9_6;
                                                        if (!(v15_9 instanceof com.yunke.helper.newScript.core.StepResult$Retry)) {
                                                            v9_6 = (v15_9 instanceof com.yunke.helper.newScript.core.StepResult$NeedRecover);
                                                        } else {
                                                            v9_6 = 1;
                                                        }
                                                        if (v9_6 != null) {
                                                            String v7_4 = new StringBuilder();
                                                            v7_4.append("✗ 意外的步骤结果: ");
                                                            v7_4.append(v15_9);
                                                            v8_5.x(v7_4.toString());
                                                            com.yunke.helper.newScript.core.ScriptResult$Failed v15_12 = new com.yunke.helper.newScript.core.ScriptResult$Failed(v2_7.d(), "内部错误");
                                                            v0_2.a = v8_5;
                                                            v0_2.b = v15_12;
                                                            v0_2.c = 0;
                                                            v0_2.f = 5;
                                                            if (v8_5.y(v15_12, v0_2) != v1_1) {
                                                                v2_12 = v15_12;
                                                                v7_0 = v8_5;
                                                                v7_0.l();
                                                                return v2_12;
                                                            }
                                                        }
                                                    } else {
                                                        if (!v2_7.e()) {
                                                            String v7_6 = v2_7.d();
                                                            String v9_11 = ((com.yunke.helper.newScript.core.StepResult$Failed) v15_9).d();
                                                            StringBuilder v11_1 = new StringBuilder();
                                                            v11_1.append("✗ 步骤失败: ");
                                                            v11_1.append(v7_6);
                                                            v11_1.append(" - ");
                                                            v11_1.append(v9_11);
                                                            v8_5.x(v11_1.toString());
                                                            String v7_9 = new com.yunke.helper.newScript.core.ScriptResult$Failed(v2_7.d(), ((com.yunke.helper.newScript.core.StepResult$Failed) v15_9).d());
                                                            v0_2.a = v8_5;
                                                            v0_2.b = v7_9;
                                                            v0_2.c = 0;
                                                            v0_2.f = 4;
                                                            if (v8_5.y(v7_9, v0_2) != v1_1) {
                                                                v2_14 = v7_9;
                                                                v7_0 = v8_5;
                                                                v7_0.l();
                                                                return v2_14;
                                                            }
                                                        } else {
                                                            com.yunke.helper.newScript.core.ScriptResult$Failed v2_15 = v2_7.d();
                                                            com.yunke.helper.newScript.core.ScriptResult$Failed v15_18 = ((com.yunke.helper.newScript.core.StepResult$Failed) v15_9).d();
                                                            String v9_13 = new StringBuilder();
                                                            v9_13.append("⚠ 可选步骤失败，继续: ");
                                                            v9_13.append(v2_15);
                                                            v9_13.append(" - ");
                                                            v9_13.append(v15_18);
                                                            v8_5.x(v9_13.toString());
                                                            v8_5.a = (v8_5.a + 1);
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.helper.newScript.core.ScriptResult$Failed v2_16 = v2_7.d();
                                                    com.yunke.helper.newScript.core.ScriptResult$Failed v15_23 = ((com.yunke.helper.newScript.core.StepResult$FailedSkip) v15_9).d();
                                                    String v9_15 = new StringBuilder();
                                                    v9_15.append("→ 步骤失败跳过: ");
                                                    v9_15.append(v2_16);
                                                    v9_15.append("--");
                                                    v9_15.append(v15_23);
                                                    v8_5.x(v9_15.toString());
                                                    v8_5.a = (v8_5.a + 1);
                                                }
                                            } else {
                                                com.yunke.helper.newScript.core.ScriptResult$Failed v2_17 = v2_7.d();
                                                com.yunke.helper.newScript.core.ScriptResult$Failed v15_28 = ((com.yunke.helper.newScript.core.StepResult$Skip) v15_9).d();
                                                String v9_17 = new StringBuilder();
                                                v9_17.append("→ 步骤跳过: ");
                                                v9_17.append(v2_17);
                                                v9_17.append("--");
                                                v9_17.append(v15_28);
                                                v8_5.x(v9_17.toString());
                                                v8_5.a = (v8_5.a + 1);
                                            }
                                        } else {
                                            com.yunke.helper.newScript.core.ScriptResult$Failed v15_32 = v2_7.d();
                                            com.yunke.helper.newScript.core.ScriptResult$Failed v2_19 = new StringBuilder();
                                            v2_19.append("✓ 步骤完成: ");
                                            v2_19.append(v15_32);
                                            v8_5.x(v2_19.toString());
                                            v8_5.a = (v8_5.a + 1);
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                } else {
                                    v0_1.x("脚本被取消");
                                    v2_24 = com.yunke.helper.newScript.core.ScriptResult$Cancelled.b;
                                    v15_8.a = v0_1;
                                    v15_8.b = v2_24;
                                    v15_8.c = 0;
                                    v15_8.f = 2;
                                    if (v0_1.y(v2_24, v15_8) != v1_1) {
                                        v7_0 = v0_1;
                                    } else {
                                        return v1_1;
                                    }
                                }
                            }
                        } catch (com.yunke.helper.newScript.core.ScriptResult$Failed v2_9) {
                            v2_0 = v15_8;
                            v15_6 = v2_9;
                        }
                    } catch (com.yunke.helper.newScript.core.ScriptResult$Failed v15_5) {
                        v0_1 = this;
                        v0_1.l();
                        throw v15_5;
                    }
                    if (this.A(v0_2) != v1_1) {
                        v7_0 = this;
                        v15_8 = v0_2;
                        v0_1 = v7_0;
                        v7_1 = v2_30;
                    } else {
                        return v1_1;
                    }
                case 1:
                    v2_30 = ((java.util.List) v0_2.b);
                    v7_0 = ((com.yunke.helper.newScript.core.BaseScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v15_7);
                    break;
                case 2:
                    v2_24 = ((com.yunke.helper.newScript.core.ScriptResult$Cancelled) v0_2.b);
                    v7_0 = ((com.yunke.helper.newScript.core.BaseScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v15_7);
                    break;
                case 3:
                    v2_7 = ((com.yunke.helper.newScript.core.ScriptStep) v0_2.c);
                    v7_1 = ((java.util.List) v0_2.b);
                    v8_5 = ((com.yunke.helper.newScript.core.BaseScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v15_7);
                    break;
                case 4:
                    v2_14 = ((com.yunke.helper.newScript.core.ScriptResult$Failed) v0_2.b);
                    v7_0 = ((com.yunke.helper.newScript.core.BaseScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v15_7);
                    v7_0.l();
                    return v2_14;
                case 5:
                    v2_12 = ((com.yunke.helper.newScript.core.ScriptResult$Failed) v0_2.b);
                    v7_0 = ((com.yunke.helper.newScript.core.BaseScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v15_7);
                    v7_0.l();
                    return v2_12;
                case 6:
                    v2_3 = ((com.yunke.helper.newScript.core.ScriptResult$Success) v0_2.b);
                    v7_0 = ((com.yunke.helper.newScript.core.BaseScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v15_7);
                    v7_0.l();
                    return v2_3;
                case 7:
                    v1_5 = ((com.yunke.helper.newScript.core.ScriptResult$Cancelled) v0_2.b);
                    v0_1 = ((com.yunke.helper.newScript.core.BaseScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v15_7);
                    v0_1.l();
                    return v1_5;
                case 8:
                    v1_3 = ((com.yunke.helper.newScript.core.ScriptResult$Failed) v0_2.b);
                    v0_1 = ((com.yunke.helper.newScript.core.BaseScript) v0_2.a);
                    kotlin.ResultKt.throwOnFailure(v15_7);
                    v0_1.l();
                    return v1_3;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (com.yunke.helper.newScript.core.ScriptResult$Failed v15_6) {
            v2_0 = v0_2;
            v0_1 = v7_0;
        } catch (com.yunke.helper.newScript.core.ScriptResult$Failed v15_5) {
            v0_1 = v7_0;
        } catch (com.yunke.helper.newScript.core.ScriptResult$Failed v15_6) {
            v2_0 = v0_2;
            v0_1 = v8_5;
        } catch (com.yunke.helper.newScript.core.ScriptResult$Failed v15_5) {
            v0_1 = v8_5;
        } catch (com.yunke.helper.newScript.core.ScriptResult$Failed v15_5) {
        }
        v7_0.l();
        return v2_24;
    }

    protected String r(com.yunke.helper.newScript.core.ScriptStep p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "step");
        String v0_1 = p3.a();
        if (!kotlin.text.StringsKt.isBlank(v0_1)) {
            return v0_1;
        } else {
            return p3.d();
        }
    }

    protected com.yunke.helper.newScript.core.PageNode s(com.yunke.helper.newScript.core.ScriptStep p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "step");
        if (!(p3 instanceof com.yunke.helper.newScript.core.ScriptStep$Action)) {
            if (!(p3 instanceof com.yunke.helper.newScript.core.ScriptStep$Logic)) {
                if (!(p3 instanceof com.yunke.helper.newScript.core.ScriptStep$Loop)) {
                    throw new kotlin.NoWhenBranchMatchedException();
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return ((com.yunke.helper.newScript.core.ScriptStep$Action) p3).p();
        }
    }

    protected java.util.List t()
    {
        return 0;
    }

    protected final int u()
    {
        int v0_0 = this.b;
        if (v0_0 != 0) {
            return ((this.a * 100) / v0_0);
        } else {
            return 0;
        }
    }

    protected abstract String v();

    protected final void x(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        com.yunke.util.j.c(this.v(), p2);
        return;
    }

    protected Object y(com.yunke.helper.newScript.core.ScriptResult p1, kotlin.coroutines.Continuation p2)
    {
        return com.yunke.helper.newScript.core.BaseScript.z(this, p1, p2);
    }
}
