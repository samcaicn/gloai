package com.yunke.helper.script.ai;
public final class StepAiDecisionHelper {
    public static final com.yunke.helper.script.ai.StepAiDecisionHelper a = None;
    private static final String b = "StepAiDecisionHelper";
    public static final int c;

    static StepAiDecisionHelper()
    {
        com.yunke.helper.script.ai.StepAiDecisionHelper.a = new com.yunke.helper.script.ai.StepAiDecisionHelper();
        return;
    }

    private StepAiDecisionHelper()
    {
        return;
    }

    public static synthetic Object b(com.yunke.helper.script.ai.StepAiDecisionHelper p12, String p13, String p14, int p15, int p16, java.util.List p17, java.util.List p18, int p19, java.util.Map p20, kotlin.coroutines.Continuation p21, int p22, Object p23)
    {
        java.util.List v8;
        if ((p22 & 32) == 0) {
            v8 = p18;
        } else {
            v8 = kotlin.collections.CollectionsKt.emptyList();
        }
        int v9;
        if ((p22 & 64) == 0) {
            v9 = p19;
        } else {
            v9 = 0;
        }
        java.util.Map v10;
        if ((p22 & 128) == 0) {
            v10 = p20;
        } else {
            v10 = 0;
        }
        return p12.a(p13, p14, p15, p16, p17, v8, v9, v10, p21);
    }

    public final Object a(String p2, String p3, int p4, int p5, java.util.List p6, java.util.List p7, int p8, java.util.Map p9, kotlin.coroutines.Continuation p10)
    {
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("\n            |======== AI决策请求 ========\n            |步骤名称: ");
        v10_1.append(p2);
        v10_1.append("\n            |步骤索引: ");
        v10_1.append(p4);
        v10_1.append("/");
        v10_1.append(p5);
        v10_1.append("\n            |失败原因: ");
        v10_1.append(p3);
        v10_1.append("\n            |已成功步骤: ");
        v10_1.append(p7);
        v10_1.append("\n            |重试次数: ");
        v10_1.append(p8);
        v10_1.append("\n            |所有步骤: ");
        v10_1.append(p6);
        v10_1.append("\n            |额外信息: ");
        v10_1.append(p9);
        v10_1.append("\n            |========================\n        ");
        com.yunke.util.j.a("StepAiDecisionHelper", kotlin.text.StringsKt.trimMargin$default(v10_1.toString(), 0, 1, 0));
        return com.yunke.helper.script.StepExecutionEngine$StepResult$Success.b;
    }
}
