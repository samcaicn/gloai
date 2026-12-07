package com.yunke.helper.ui.wxMessageReceiver.pipeline;
public final class WxMessageSubmitter {
    private final String a;

    public WxMessageSubmitter(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tag");
        this.a = p2;
        return;
    }

    public final boolean a(java.util.List p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "models");
        String v2_2 = com.yunke.helper.autoTask.AiAutoDBUtil.a;
        StringBuilder v3_0 = v2_2.o();
        String v2_4 = v2_2.p();
        if (!android.text.TextUtils.isEmpty(v3_0)) {
            String v4_1 = p25.iterator();
            com.yunke.util.GsonUtils v6_0 = 0;
            while (v4_1.hasNext()) {
                v6_0 += ((com.yunke.repository.model.TiktokGetPrivateMsgHistoryModel) v4_1.next()).getUnreads().size();
            }
            String v4_2 = this.a;
            android.content.Intent v7_1 = p25.size();
            String v8_1 = new StringBuilder();
            v8_1.append("批量提交: robotId=");
            v8_1.append(v3_0);
            v8_1.append(", 对话组数=");
            v8_1.append(v7_1);
            v8_1.append(", 消息总数=");
            v8_1.append(v6_0);
            com.yunke.util.j.a(v4_2, v8_1.toString());
            com.yunke.util.GsonUtils v6_2 = com.yunke.util.GsonUtils.a;
            com.yunke.util.j.a(this.a, v6_2.d(p25));
            try {
                android.content.Intent v7_5 = new android.content.Intent();
                v7_5.putExtra("type", 55);
                com.yunke.repository.model.GetCommentContentModel v9_4 = new com.yunke.repository.model.GetCommentContentModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
                v9_4.setAnalysisType("13");
                v9_4.setRobotId(v3_0);
                v9_4.setRobotType(v2_4);
                v9_4.setMsgReplys(p25);
                v7_5.putExtra("body", v6_2.d(v9_4));
                v7_5.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
                com.yunke.helper.UiApp.mContext.startService(v7_5);
                return 1;
            } catch (String v0_5) {
                String v2_5 = this.a;
                String v0_6 = v0_5.getMessage();
                StringBuilder v3_2 = new StringBuilder();
                v3_2.append("启动提交服务异常: ");
                v3_2.append(v0_6);
                com.yunke.util.j.c(v2_5, v3_2.toString());
                return 0;
            }
        } else {
            com.yunke.util.j.a(this.a, "robotId为空，跳过提交");
            return 0;
        }
    }
}
