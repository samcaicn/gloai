package com.yunke.helper.script;
public final class XhsExtensionGuestScript$postItemHistory$1 extends com.yunke.net.a {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef a;

    XhsExtensionGuestScript$postItemHistory$1(kotlin.jvm.internal.Ref$ObjectRef p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p5)
    {
        String v0_1 = com.yunke.helper.script.Script.a.n();
        String v1_3 = com.blankj.utilcode.util.k0.v(this.a.element);
        String v5_2 = com.yunke.util.GsonUtils.a.d(p5);
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("提交单个记录task result ");
        v2_1.append(v1_3);
        v2_1.append("----");
        v2_1.append(v5_2);
        com.yunke.util.j.a(v0_1, v2_1.toString());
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
        v0_2.append("提交单个记录task 失败: ");
        v0_2.append(v4_2);
        com.yunke.util.j.c(v3_2, v0_2.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
