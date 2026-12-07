package com.yunke.helper.script.tiktok;
public final class TokerTiktokVideoScript$getAiReply$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.script.tiktok.TokerTiktokVideoScript a;

    TokerTiktokVideoScript$getAiReply$1(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p1)
    {
        this.a = p1;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p3)
    {
        com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v0_0;
        if (p3 == null) {
            v0_0 = 0;
        } else {
            v0_0 = p3.getCode();
        }
        if ((kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "20004")) && (p3.getMessage() != null)) {
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).Q0(1);
            com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v0_4 = com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a);
            String v3_1 = p3.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "body.message");
            v0_4.R0(v3_1);
        }
        return;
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
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p4)
    {
        if ((p4 != null) && (p4.getData() != null)) {
            com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v0_15 = p4.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "body.data");
            if (!((java.util.Collection) v0_15).isEmpty()) {
                com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v0_3 = com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).Q();
                java.util.Collection v2_0 = p4.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "body.data");
                v0_3.addAll(((java.util.Collection) v2_0));
                com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v0_7 = com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).i0();
                java.util.Collection v2_2 = p4.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "body.data");
                v0_7.addAll(((java.util.Collection) v2_2));
            }
        }
        if ((p4 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p4.getCode(), "20004")) && (p4.getMessage() != null))) {
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a).Q0(1);
            com.yunke.helper.script.tiktok.TokerTiktokVideoScriptState v0_14 = com.yunke.helper.script.tiktok.TokerTiktokVideoScript.c0(this.a);
            String v4_1 = p4.getMessage();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "body.message");
            v0_14.R0(v4_1);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
