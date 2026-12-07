package com.yunke.helper.script.xhs;
public final class XhsCombinedGuestStage$getAi$2$1 extends com.yunke.net.a {
    final synthetic kotlin.jvm.internal.Ref$IntRef a;
    final synthetic String b;

    XhsCombinedGuestStage$getAi$2$1(kotlin.jvm.internal.Ref$IntRef p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onError(com.yunke.entity.DataEntity p10)
    {
        kotlinx.coroutines.CoroutineScope v3_4;
        super.onError(p10);
        String v0_0 = com.yunke.helper.script.Script.a;
        kotlin.jvm.internal.Ref$IntRef v1_1 = v0_0.n();
        String v2 = 0;
        if (p10 == null) {
            v3_4 = 0;
        } else {
            v3_4 = p10.getCode();
        }
        int v4_0;
        if (p10 == null) {
            v4_0 = 0;
        } else {
            v4_0 = p10.getMessage();
        }
        kotlin.jvm.internal.Ref$IntRef v1_0;
        int v5_1 = new StringBuilder();
        v5_1.append("getAiReply onError code=");
        v5_1.append(v3_4);
        v5_1.append(" message=");
        v5_1.append(v4_0);
        com.yunke.util.j.c(v1_1, v5_1.toString());
        if (p10 == null) {
            v1_0 = 0;
        } else {
            v1_0 = p10.getCode();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "10001")) {
            String v10_1 = this.a;
            v10_1.element = (v10_1.element + 1);
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.xhs.XhsCombinedGuestStage$getAi$2$1$a(this.b, this.a, 0), 3, 0);
            com.yunke.util.j.a(v0_0.n(), "getAiReply 2 ");
            return;
        } else {
            if (p10 != null) {
                v2 = p10.getMessage();
            }
            com.yunke.helper.script.xhs.XhsCombinedGuestStage.h(com.yunke.helper.script.xhs.XhsCombinedGuestStage.a, v2);
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.onError(((com.yunke.entity.DataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p7, Throwable p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "t");
        super.onFailure(p7, p8);
        String v7_2 = com.yunke.helper.script.Script.a;
        kotlinx.coroutines.CoroutineScope v0_5 = v7_2.n();
        String v8_7 = p8.getMessage();
        int v1_1 = new StringBuilder();
        v1_1.append("getAiReply onFailure 网络异常：");
        v1_1.append(v8_7);
        v1_1.append("（非点数不足，不调 backType，递归重试）");
        com.yunke.util.j.c(v0_5, v1_1.toString());
        String v8_3 = this.a;
        v8_3.element = (v8_3.element + 1);
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.xhs.XhsCombinedGuestStage$getAi$2$1$b(this.b, this.a, 0), 3, 0);
        com.yunke.util.j.a(v7_2.n(), "getAiReply 1");
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p10)
    {
        kotlinx.coroutines.CoroutineScope v3_5;
        com.yunke.helper.script.xhs.XhsCombinedGuestStage v0_0 = com.yunke.helper.script.Script.a;
        String v1_0 = v0_0.n();
        if (p10 == null) {
            v3_5 = 0;
        } else {
            v3_5 = ((java.util.List) p10.getData());
        }
        int v4_0 = new StringBuilder();
        v4_0.append("getAiReply  data=");
        v4_0.append(v3_5);
        v4_0.append(" ");
        com.yunke.util.j.a(v1_0, v4_0.toString());
        if ((p10 != null) && (p10.getData() != null)) {
            String v1_2 = p10.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "body.data");
            if (!((java.util.Collection) v1_2).isEmpty()) {
                String v1_5 = com.yunke.helper.script.xhs.XhsCombinedGuestStage.s();
                int v4_1 = p10.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "body.data");
                v1_5.addAll(((java.util.Collection) v4_1));
                com.yunke.helper.script.xhs.XhsCombinedGuestStage.C().addAll(com.yunke.helper.script.xhs.XhsCombinedGuestStage.s());
            }
        }
        if ((p10 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p10.getCode(), "20004")) || (p10.getMessage() == null))) {
            String v10_1 = this.a;
            com.yunke.helper.script.xhs.XhsCombinedGuestStage v0_2 = (v10_1.element + 1);
            v10_1.element = v0_2;
            if (v0_2 <= 16) {
                kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.script.xhs.XhsCombinedGuestStage$getAi$2$1$c(this.b, this.a, 0), 3, 0);
            }
            return;
        } else {
            com.yunke.util.j.c(v0_0.n(), "getAiReply onSuccess code=20004 点数不足，调 backType 退出");
            com.yunke.helper.script.xhs.XhsCombinedGuestStage.h(com.yunke.helper.script.xhs.XhsCombinedGuestStage.a, p10.getMessage());
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
