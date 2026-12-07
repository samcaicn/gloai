package com.yunke.helper.script.growup;
public final class GrowUpSearchDirectSeedingScript$getCommentStr$2 extends com.yunke.net.a {

    GrowUpSearchDirectSeedingScript$getCommentStr$2()
    {
        return;
    }

    public void onError(com.yunke.entity.DataEntity p1)
    {
        super.onError(p1);
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.a("");
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.b(0);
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
        super.onFailure(p2, p3);
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.a("");
        com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.b(0);
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        if ((p3 != 0) && ((kotlin.jvm.internal.Intrinsics.areEqual(p3.getCode(), "10000")) && (p3.getData() != null))) {
            int v3_1 = p3.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "body.data");
            com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.a(((String) v3_1));
            com.yunke.helper.script.growup.GrowUpSearchDirectSeedingScript.b(1);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
