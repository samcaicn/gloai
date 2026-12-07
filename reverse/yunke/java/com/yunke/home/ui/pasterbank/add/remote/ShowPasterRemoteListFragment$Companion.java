package com.yunke.home.ui.pasterbank.add.remote;
public final class ShowPasterRemoteListFragment$Companion {

    private ShowPasterRemoteListFragment$Companion()
    {
        return;
    }

    public synthetic ShowPasterRemoteListFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment build(String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "audioLibraries");
        com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment v2_2 = new com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment;
        v2_2();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putParcelableArrayList("data", ((java.util.ArrayList) p4));
        v0_1.putString("group", p3);
        v2_2.setArguments(v0_1);
        return v2_2;
    }
}
