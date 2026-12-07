package com.yunke.helper.service;
public final class PushBackgroundAiService extends android.app.IntentService {
    public static final int a;

    static PushBackgroundAiService()
    {
        return;
    }

    public PushBackgroundAiService()
    {
        super(com.yunke.helper.service.PushBackgroundAiService.getSimpleName());
        return;
    }

    public final void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bodyJson");
        com.yunke.helper.service.PushBackgroundAiService$uploadAnalysisContent$1 v0_8 = new StringBuilder();
        v0_8.append("-----上产分析内容--bodyJson: ");
        v0_8.append(p3);
        com.yunke.util.j.d(v0_8.toString());
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.common.net.d.witchNewWxz().t2(((com.yunke.common.net.request.AiQuestionBody) new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.service.PushBackgroundAiService$uploadAnalysisContent$body$1().getType()))).enqueue(new com.yunke.helper.service.PushBackgroundAiService$uploadAnalysisContent$1());
            return;
        } else {
            return;
        }
    }

    protected void onHandleIntent(android.content.Intent p2)
    {
        String v2_1;
        if (p2 == null) {
            v2_1 = 0;
        } else {
            v2_1 = p2.getStringExtra("questionBody");
        }
        if (v2_1 == null) {
            v2_1 = "";
        }
        this.a(v2_1);
        return;
    }
}
