package com.yunke.helper.script;
public final class TokerTiktokVideoScript$getAi$1 extends com.yunke.net.a {
    final synthetic kotlin.jvm.internal.Ref$IntRef a;
    final synthetic String b;

    TokerTiktokVideoScript$getAi$1(kotlin.jvm.internal.Ref$IntRef p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p5)
    {
        String v2_0;
        super.onError(p5);
        String v0_0 = this.a;
        StringBuilder v1_4 = (v0_0.element + 1);
        v0_0.element = v1_4;
        String v0_3 = com.yunke.helper.script.TokerTiktokVideoScript.a;
        com.yunke.helper.script.TokerTiktokVideoScript.b(v0_3, this.b, v1_4);
        StringBuilder v1_0 = 0;
        if (p5 == null) {
            v2_0 = 0;
        } else {
            v2_0 = p5.getCode();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "10001")) {
            if (p5 != null) {
                v1_0 = p5.getMessage();
            }
            com.yunke.helper.script.TokerTiktokVideoScript.a(v0_3, v1_0);
            String v0_2 = com.yunke.helper.script.Script.a.n();
            String v5_1 = com.blankj.utilcode.util.k0.v(p5);
            StringBuilder v1_3 = new StringBuilder();
            v1_3.append("getAiReply 2 ");
            v1_3.append(v5_1);
            com.yunke.util.j.a(v0_2, v1_3.toString());
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_3 = this.a;
        v2_3.element = (v2_3.element + 1);
        com.yunke.helper.script.TokerTiktokVideoScript.a(com.yunke.helper.script.TokerTiktokVideoScript.a, "");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getAiReply 1");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p6)
    {
        StringBuilder v2_3;
        String v0_0 = com.yunke.helper.script.Script.a;
        java.util.List v1_0 = v0_0.n();
        if (p6 == null) {
            v2_3 = 0;
        } else {
            v2_3 = ((java.util.List) p6.getData());
        }
        String v3_5 = new StringBuilder();
        v3_5.append("getAiReply  data=");
        v3_5.append(v2_3);
        v3_5.append(" ");
        com.yunke.util.j.a(v1_0, v3_5.toString());
        if ((p6 != null) && (p6.getData() != null)) {
            java.util.List v1_2 = p6.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "body.data");
            if (!((java.util.Collection) v1_2).isEmpty()) {
                java.util.List v1_5 = com.yunke.helper.script.TokerTiktokVideoScript.c();
                String v3_0 = p6.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "body.data");
                v1_5.addAll(((java.util.Collection) v3_0));
                com.yunke.helper.script.TokerTiktokVideoScript.e().addAll(com.yunke.helper.script.TokerTiktokVideoScript.c());
            }
        }
        if ((p6 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p6.getCode(), "20004")) && (p6.getMessage() != null))) {
            com.yunke.helper.script.TokerTiktokVideoScript.f(1);
            String v6_1 = p6.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "body.message");
            com.yunke.helper.script.TokerTiktokVideoScript.g(v6_1);
            v0_0.P(3);
            com.yunke.helper.task.data.z0.k(com.yunke.helper.script.TokerTiktokVideoScript.d());
            String v6_4 = v0_0.n();
            String v0_1 = com.yunke.helper.script.TokerTiktokVideoScript.d();
            StringBuilder v2_11 = new StringBuilder();
            v2_11.append("notAiMsg----");
            v2_11.append(v0_1);
            com.yunke.util.j.a(v6_4, v2_11.toString());
        }
        String v6_5 = this.a;
        String v0_4 = (v6_5.element + 1);
        v6_5.element = v0_4;
        com.yunke.helper.script.TokerTiktokVideoScript.b(com.yunke.helper.script.TokerTiktokVideoScript.a, this.b, v0_4);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
