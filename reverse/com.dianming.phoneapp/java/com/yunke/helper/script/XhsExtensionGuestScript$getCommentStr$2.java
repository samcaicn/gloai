package com.yunke.helper.script;
public final class XhsExtensionGuestScript$getCommentStr$2 extends com.yunke.net.a {

    XhsExtensionGuestScript$getCommentStr$2()
    {
        return;
    }

    public void onError(com.yunke.entity.DataEntity p4)
    {
        super.onError(p4);
        com.yunke.helper.script.XhsExtensionGuestScript.e("");
        com.yunke.helper.script.XhsExtensionGuestScript.f(0);
        if ((p4 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p4.getCode(), "20004")) && (p4.getMessage() != null))) {
            com.yunke.helper.script.XhsExtensionGuestScript.a(com.yunke.helper.script.XhsExtensionGuestScript.a, p4.getMessage());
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
        super.onFailure(p2, p3);
        com.yunke.helper.script.XhsExtensionGuestScript.e("");
        com.yunke.helper.script.XhsExtensionGuestScript.f(0);
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p3)
    {
        if ((p3 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p3.getCode(), "10000")) || (p3.getData() == null))) {
            if ((p3 != null) && ((kotlin.jvm.internal.Intrinsics.areEqual(p3.getCode(), "20004")) && (p3.getMessage() != null))) {
                com.yunke.helper.script.XhsExtensionGuestScript.a(com.yunke.helper.script.XhsExtensionGuestScript.a, p3.getMessage());
            }
            return;
        } else {
            String v3_2 = p3.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "body.data");
            com.yunke.helper.script.XhsExtensionGuestScript.e(((String) v3_2));
            com.yunke.helper.script.XhsExtensionGuestScript.f(1);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
