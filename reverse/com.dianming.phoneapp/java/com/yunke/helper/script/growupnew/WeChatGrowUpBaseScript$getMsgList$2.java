package com.yunke.helper.script.growupnew;
public final class WeChatGrowUpBaseScript$getMsgList$2 extends com.yunke.net.a {
    final synthetic kotlin.jvm.internal.Ref$IntRef a;

    WeChatGrowUpBaseScript$getMsgList$2(kotlin.jvm.internal.Ref$IntRef p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p6)
    {
        super.onError(p6);
        if ((p6 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "20004")) || (p6.getMessage() == null))) {
            String v2_3;
            String v2_1 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.f();
            StringBuilder v3_0 = 0;
            if ((v2_1 == null) || (v2_1.getDmType() != 3)) {
                v2_3 = 0;
            } else {
                v2_3 = 1;
            }
            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v0_1;
            int v4_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.f();
            if ((v4_0 == 0) || (v4_0.getCommentType() != 3)) {
                v0_1 = 0;
            } else {
                v0_1 = 1;
            }
            if (((v2_3 != null) && (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.e().isEmpty())) || ((v0_1 != null) && (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.d().isEmpty()))) {
                v3_0 = 1;
            }
            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v0_5;
            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v0_4 = this.a;
            v0_4.element = (v0_4.element + 1);
            if (p6 == null) {
                v0_5 = 0;
            } else {
                v0_5 = p6.getCode();
            }
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_5, "10001")) && (v3_0 != null)) {
                com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.g(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a, this.a.element);
            }
            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v0_9 = com.yunke.helper.script.Script.a.n();
            String v6_1 = com.yunke.util.GsonUtils.a.d(p6);
            int v1_6 = new StringBuilder();
            v1_6.append("getMsgList onError ");
            v1_6.append(v6_1);
            com.yunke.util.j.a(v0_9, v1_6.toString());
            return;
        } else {
            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.j(1);
            String v6_3 = p6.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "body.message");
            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.k(v6_3);
            String v6_4 = com.yunke.helper.script.Script.a;
            v6_4.P(3);
            com.yunke.helper.task.data.z0.k(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h());
            String v6_5 = v6_4.n();
            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v0_11 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h();
            int v1_9 = new StringBuilder();
            v1_9.append("notAiMsg----");
            v1_9.append(v0_11);
            com.yunke.util.j.a(v6_5, v1_9.toString());
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        String v3_2 = com.yunke.helper.script.Script.a.n();
        String v4_2 = p4.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("getMsgList onFailure ");
        v0_2.append(v4_2);
        com.yunke.util.j.a(v3_2, v0_2.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p9)
    {
        if ((p9 == null) || ((p9.getData() == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(p9.getCode(), "10000")))) {
            if ((p9 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p9.getCode(), "20004")) && (p9.getMessage() != null))) {
                com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.j(1);
                com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v9_17 = p9.getMessage();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_17, "body.message");
                com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.k(v9_17);
                com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v9_18 = com.yunke.helper.script.Script.a;
                v9_18.P(3);
                com.yunke.helper.task.data.z0.k(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h());
                com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v9_19 = v9_18.n();
                int v0_5 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.h();
                StringBuilder v1_3 = new StringBuilder();
                v1_3.append("notAiMsg----");
                v1_3.append(v0_5);
                com.yunke.util.j.a(v9_19, v1_3.toString());
                return;
            }
        } else {
            if (!((com.yunke.repository.model.TiktokGrowUpGetMsgModel) p9.getData()).getDms().isEmpty()) {
                com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.e().clear();
                StringBuilder v2_16 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.e();
                StringBuilder v4_6 = ((com.yunke.repository.model.TiktokGrowUpGetMsgModel) p9.getData()).getDms();
                String v5_4 = new java.util.ArrayList();
                StringBuilder v4_7 = v4_6.iterator();
                while (v4_7.hasNext()) {
                    int v6_3 = v4_7.next();
                    if (((String) v6_3).length() > 0) {
                        v5_4.add(v6_3);
                    }
                }
                v2_16.addAll(v5_4);
                StringBuilder v2_19 = com.yunke.helper.script.Script.a.n();
                StringBuilder v4_9 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.e().size();
                String v5_6 = new StringBuilder();
                v5_6.append("获取AI私信列表，共");
                v5_6.append(v4_9);
                v5_6.append("条");
                com.yunke.util.j.a(v2_19, v5_6.toString());
            }
            if (!((com.yunke.repository.model.TiktokGrowUpGetMsgModel) p9.getData()).getComments().isEmpty()) {
                com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.d().clear();
                StringBuilder v2_1 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.d();
                com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v9_3 = ((com.yunke.repository.model.TiktokGrowUpGetMsgModel) p9.getData()).getComments();
                StringBuilder v4_1 = new java.util.ArrayList();
                com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v9_4 = v9_3.iterator();
                while (v9_4.hasNext()) {
                    String v5_2 = v9_4.next();
                    if (((String) v5_2).length() > 0) {
                        v4_1.add(v5_2);
                    }
                }
                v2_1.addAll(v4_1);
                com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v9_6 = com.yunke.helper.script.Script.a.n();
                StringBuilder v2_3 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.d().size();
                StringBuilder v4_3 = new StringBuilder();
                v4_3.append("获取AI评论列表，共");
                v4_3.append(v2_3);
                v4_3.append("条");
                com.yunke.util.j.a(v9_6, v4_3.toString());
            }
        }
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v9_9;
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v9_7 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.f();
        StringBuilder v2_5 = 0;
        if ((v9_7 == null) || (v9_7.getDmType() != 3)) {
            v9_9 = 0;
        } else {
            v9_9 = 1;
        }
        int v0_1;
        int v3_0 = com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.f();
        if ((v3_0 == 0) || (v3_0.getCommentType() != 3)) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        if (((v9_9 != null) && (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.e().isEmpty())) || ((v0_1 != 0) && (com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.d().isEmpty()))) {
            v2_5 = 1;
        }
        com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript v9_14 = this.a;
        int v0_3 = (v9_14.element + 1);
        v9_14.element = v0_3;
        if ((v0_3 < 16) && (v2_5 != null)) {
            com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.g(com.yunke.helper.script.growupnew.WeChatGrowUpBaseScript.a, v0_3);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
