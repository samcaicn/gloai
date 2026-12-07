package com.yunke.home.ui.ttsbank.remote;
public final class TTSDetailFragment$Companion {

    private TTSDetailFragment$Companion()
    {
        return;
    }

    public synthetic TTSDetailFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.ttsbank.remote.TTSDetailFragment newInstance(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "packageId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "packageName");
        com.yunke.home.ui.ttsbank.remote.TTSDetailFragment v2_2 = new com.yunke.home.ui.ttsbank.remote.TTSDetailFragment;
        v2_2();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("package_id", p3);
        v0_1.putString("package_name", p4);
        v2_2.setArguments(v0_1);
        return v2_2;
    }
}
