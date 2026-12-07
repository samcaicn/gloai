package com.yunke.home.ui.pasterbank.add.local;
public final class AddPasterListFragment$Companion {

    private AddPasterListFragment$Companion()
    {
        return;
    }

    public synthetic AddPasterListFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment editFragment(com.yunke.home.model.db.table.PasterMaterialGroupEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "groupEntity");
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment v2_1 = new com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment;
        v2_1();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putParcelable("group", p3);
        v2_1.setArguments(v0_1);
        return v2_1;
    }
}
