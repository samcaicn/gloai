package com.yunke.home.ui.pasterbank.add.local.detail;
public final class AddPasterDetailsActivity$Companion {

    private AddPasterDetailsActivity$Companion()
    {
        return;
    }

    public synthetic AddPasterDetailsActivity$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static synthetic android.content.Intent build$default(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity$Companion p0, android.content.Context p1, com.yunke.home.model.db.table.PasterMaterialEntity p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.build(p1, p2);
    }

    public static synthetic android.content.Intent buildForEdit$default(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity$Companion p6, android.content.Context p7, com.yunke.home.model.db.table.PasterLayerConfigEntity p8, long p9, int p11, int p12, Object p13)
    {
        if ((p12 & 2) != 0) {
            p8 = 0;
        }
        if ((p12 & 8) != 0) {
            p11 = 0;
        }
        return p6.buildForEdit(p7, p8, p9, p11);
    }

    public final android.content.Intent build(android.content.Context p2, com.yunke.home.model.db.table.PasterMaterialEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity);
        v1_1.putExtra("DATA", p3);
        return v1_1;
    }

    public final android.content.Intent buildForEdit(android.content.Context p2, com.yunke.home.model.db.table.PasterLayerConfigEntity p3, long p4, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        android.content.Intent v1_1 = new android.content.Intent;
        v1_1(p2, com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity);
        v1_1.putExtra("DATA", p3);
        v1_1.putExtra("group_id", p4);
        v1_1.putExtra("ratio_type", p6);
        return v1_1;
    }
}
