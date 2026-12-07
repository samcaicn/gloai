package com.yunke.helper.script.tiktok;
public final class TokerTiktokVideoScript$getCommentContent$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.script.tiktok.TokerTiktokVideoScript a;

    TokerTiktokVideoScript$getCommentContent$2(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p5)
    {
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).Z0("");
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).a1(0);
        if ((p5 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "20004")) && (p5.getMessage() != null))) {
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).Q0(1);
            com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v0_8 = com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a);
            String v1_2 = p5.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "body.message");
            v0_8.R0(v1_2);
        }
        String v2_1;
        com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v0_9 = this.a;
        String v1_4 = 0;
        if (p5 == null) {
            v2_1 = 0;
        } else {
            v2_1 = p5.getCode();
        }
        if (p5 != null) {
            v1_4 = p5.getMessage();
        }
        String v5_2 = new StringBuilder();
        v5_2.append("getCommentContent onError code=");
        v5_2.append(v2_1);
        v5_2.append(" message=");
        v5_2.append(v1_4);
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript.n0(v0_9, v5_2.toString());
        return;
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
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).Z0("");
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).a1(0);
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript v3_2 = this.a;
        String v4_1 = p4.getMessage();
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("getCommentContent onFailure ");
        v0_3.append(v4_1);
        com.yunke.helper.script.tiktok.TokerTiktokVideoScript.n0(v3_2, v0_3.toString());
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        if ((p5 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "10000")) || (p5.getData() == null))) {
            if ((p5 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "20004")) || (p5.getMessage() == null))) {
                String v2_1;
                com.yunke.helper.script.tiktok.TokerTiktokVideoScript v0_1 = this.a;
                String v1_3 = 0;
                if (p5 == null) {
                    v2_1 = 0;
                } else {
                    v2_1 = p5.getCode();
                }
                if (p5 != null) {
                    v1_3 = p5.getMessage();
                }
                String v5_3 = new StringBuilder();
                v5_3.append("getCommentContent onSuccess 异常 data=");
                v5_3.append(v2_1);
                v5_3.append(" message=");
                v5_3.append(v1_3);
                com.yunke.helper.script.tiktok.TokerTiktokVideoScript.n0(v0_1, v5_3.toString());
                return;
            } else {
                com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).Q0(1);
                com.yunke.helper.script.tiktok.TokerTiktokVideoScript v0_3 = com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a);
                String v1_7 = p5.getMessage();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "body.message");
                v0_3.R0(v1_7);
                com.yunke.helper.script.Script.a.P(3);
                com.yunke.helper.task.data.z0.k(com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).Y());
                com.yunke.helper.script.tiktok.TokerTiktokVideoScript v0_8 = this.a;
                String v5_5 = p5.getMessage();
                String v1_11 = new StringBuilder();
                v1_11.append("getCommentContent 业务码20004 ");
                v1_11.append(v5_5);
                com.yunke.helper.script.tiktok.TokerTiktokVideoScript.n0(v0_8, v1_11.toString());
                return;
            }
        } else {
            String v1_13 = com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a);
            String v2_6 = p5.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "body.data");
            v1_13.Z0(((String) v2_6));
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).a1(1);
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript v0_9 = this.a;
            String v5_7 = p5.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "body.data");
            String v5_9 = com.yunke.helper.script.tiktok.TokerTiktokVideoScript.r0(v0_9, ((String) v5_7));
            String v1_18 = new StringBuilder();
            v1_18.append("getCommentContent onSuccess ");
            v1_18.append(v5_9);
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript.n0(v0_9, v1_18.toString());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
