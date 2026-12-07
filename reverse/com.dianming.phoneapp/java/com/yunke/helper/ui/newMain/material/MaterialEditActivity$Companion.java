package com.yunke.helper.ui.newMain.material;
public final class MaterialEditActivity$Companion {

    private MaterialEditActivity$Companion()
    {
        return;
    }

    public synthetic MaterialEditActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final android.content.Intent a(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        android.content.Intent v3_2 = new android.content.Intent(p3, com.yunke.helper.ui.newMain.material.MaterialEditActivity).putExtra("phraseryId", p4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "Intent(context, Material…_PHRASERY_ID, phraseryId)");
        return v3_2;
    }

    public final void b(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        p2.startActivity(this.a(p2, 0));
        return;
    }

    public final void c(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "phraseryId");
        p2.startActivity(this.a(p2, p3));
        return;
    }
}
