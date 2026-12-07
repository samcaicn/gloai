package com.yunke.home.ui.voicebank.add.remote.detail;
public final class AudioRemoteDetailFragment$Companion {

    private AudioRemoteDetailFragment$Companion()
    {
        return;
    }

    public synthetic AudioRemoteDetailFragment$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment build(String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "groupName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "audioLibraries");
        com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment v2_2 = new com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailFragment;
        v2_2();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putParcelableArrayList("data", ((java.util.ArrayList) p4));
        v0_1.putString("group", p3);
        v2_2.setArguments(v0_1);
        return v2_2;
    }
}
