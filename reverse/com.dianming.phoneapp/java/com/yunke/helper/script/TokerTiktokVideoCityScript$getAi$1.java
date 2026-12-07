package com.yunke.helper.script;
public final class TokerTiktokVideoCityScript$getAi$1 extends com.yunke.net.a {
    final synthetic kotlin.jvm.internal.Ref$IntRef a;
    final synthetic String b;

    TokerTiktokVideoCityScript$getAi$1(kotlin.jvm.internal.Ref$IntRef p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p5)
    {
        boolean v2_0;
        super.onError(p5);
        String v0_0 = this.a;
        String v1_2 = (v0_0.element + 1);
        v0_0.element = v1_2;
        String v0_2 = com.yunke.helper.script.TokerTiktokVideoCityScript.a;
        com.yunke.helper.script.TokerTiktokVideoCityScript.b(v0_2, this.b, v1_2);
        String v1_0 = 0;
        if (p5 == null) {
            v2_0 = 0;
        } else {
            v2_0 = p5.getCode();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "10001")) {
            if (p5 != null) {
                v1_0 = p5.getMessage();
            }
            com.yunke.helper.script.TokerTiktokVideoCityScript.a(v0_2, v1_0);
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getAiReply 2 ");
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
        com.yunke.helper.script.TokerTiktokVideoCityScript.a(com.yunke.helper.script.TokerTiktokVideoCityScript.a, "");
        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "getAiReply 1");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p5)
    {
        java.util.List v1_3;
        com.yunke.helper.script.TokerTiktokVideoCityScript v0_1 = com.yunke.helper.script.Script.a.n();
        if (p5 == null) {
            v1_3 = 0;
        } else {
            v1_3 = ((java.util.List) p5.getData());
        }
        java.util.Collection v2_3 = new StringBuilder();
        v2_3.append("getAiReply  data=");
        v2_3.append(v1_3);
        v2_3.append(" ");
        com.yunke.util.j.a(v0_1, v2_3.toString());
        if ((p5 != null) && (p5.getData() != null)) {
            com.yunke.helper.script.TokerTiktokVideoCityScript v0_3 = p5.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "body.data");
            if (!((java.util.Collection) v0_3).isEmpty()) {
                com.yunke.helper.script.TokerTiktokVideoCityScript v0_6 = com.yunke.helper.script.TokerTiktokVideoCityScript.c();
                java.util.Collection v2_0 = p5.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "body.data");
                v0_6.addAll(((java.util.Collection) v2_0));
                com.yunke.helper.script.TokerTiktokVideoCityScript.d().addAll(com.yunke.helper.script.TokerTiktokVideoCityScript.c());
            }
        }
        if ((p5 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "20004")) && (p5.getMessage() != null))) {
            com.yunke.helper.script.TokerTiktokVideoCityScript.a(com.yunke.helper.script.TokerTiktokVideoCityScript.a, p5.getMessage());
        }
        String v5_2 = this.a;
        com.yunke.helper.script.TokerTiktokVideoCityScript v0_13 = (v5_2.element + 1);
        v5_2.element = v0_13;
        com.yunke.helper.script.TokerTiktokVideoCityScript.b(com.yunke.helper.script.TokerTiktokVideoCityScript.a, this.b, v0_13);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
