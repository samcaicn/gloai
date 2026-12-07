package com.yunke.helper.newScript.dy;
public final class TiktokReplyCommentScript$fetchAiReply$3 extends com.yunke.net.a {
    final synthetic com.yunke.helper.newScript.dy.TiktokReplyCommentScript a;

    TiktokReplyCommentScript$fetchAiReply$3(com.yunke.helper.newScript.dy.TiktokReplyCommentScript p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p5)
    {
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v1_0;
        String v0_0 = 0;
        if (p5 == null) {
            v1_0 = 0;
        } else {
            v1_0 = p5.getCode();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "20004")) {
            String v2_0;
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v1_5 = this.a;
            if (p5 == null) {
                v2_0 = 0;
            } else {
                v2_0 = p5.getCode();
            }
            if (p5 != null) {
                v0_0 = p5.getMessage();
            }
            String v5_2 = new StringBuilder();
            v5_2.append("AI 接口 onError：code=");
            v5_2.append(v2_0);
            v5_2.append(", message=");
            v5_2.append(v0_0);
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript.Y(v1_5, v5_2.toString());
            return;
        } else {
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript.i0(this.a, 1);
            String v0_2 = this.a;
            String v5_4 = p5.getMessage();
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v1_3 = new StringBuilder();
            v1_3.append("AI 配额用尽：");
            v1_3.append(v5_4);
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript.Y(v0_2, v1_3.toString());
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
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript v3_2 = this.a;
        String v4_2 = p4.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("AI 接口 onFailure：");
        v0_2.append(v4_2);
        com.yunke.helper.newScript.dy.TiktokReplyCommentScript.Y(v3_2, v0_2.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        if ((p5 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "10000"))) {
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v0_11 = ((CharSequence) p5.getData());
            if ((v0_11 != null) && (v0_11.length() != 0)) {
                com.yunke.helper.newScript.dy.TiktokReplyCommentScript v0_1 = this.a;
                String v5_1 = p5.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "body.data");
                com.yunke.helper.newScript.dy.TiktokReplyCommentScript.j0(v0_1, ((String) v5_1));
                return;
            }
        }
        if ((p5 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "20004"))) {
            String v2_0;
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v0_5 = this.a;
            String v1_3 = 0;
            if (p5 == null) {
                v2_0 = 0;
            } else {
                v2_0 = p5.getCode();
            }
            if (p5 != null) {
                v1_3 = p5.getMessage();
            }
            String v5_4 = new StringBuilder();
            v5_4.append("AI 接口返回异常：code=");
            v5_4.append(v2_0);
            v5_4.append(", message=");
            v5_4.append(v1_3);
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript.Y(v0_5, v5_4.toString());
            return;
        } else {
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript.i0(this.a, 1);
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript v0_8 = this.a;
            String v5_6 = p5.getMessage();
            String v1_6 = new StringBuilder();
            v1_6.append("AI 配额用尽：");
            v1_6.append(v5_6);
            com.yunke.helper.newScript.dy.TiktokReplyCommentScript.Y(v0_8, v1_6.toString());
            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("AI 配额用尽，停止回复");
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
