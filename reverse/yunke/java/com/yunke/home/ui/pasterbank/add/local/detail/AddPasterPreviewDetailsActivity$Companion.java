package com.yunke.home.ui.pasterbank.add.local.detail;
public final class AddPasterPreviewDetailsActivity$Companion {

    private AddPasterPreviewDetailsActivity$Companion()
    {
        return;
    }

    public synthetic AddPasterPreviewDetailsActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent build$default(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsActivity$Companion p0, android.content.Context p1, com.yunke.home.model.db.table.PasterMaterialEntity p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.build(p1, p2);
    }

    public final android.content.Intent build(android.content.Context p2, com.yunke.home.model.db.table.PasterMaterialEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsActivity);
        v1_1.putExtra("DATA", p3);
        return v1_1;
    }
}
