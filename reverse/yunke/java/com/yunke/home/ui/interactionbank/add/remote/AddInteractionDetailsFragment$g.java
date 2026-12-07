package com.yunke.home.ui.interactionbank.add.remote;
public final class AddInteractionDetailsFragment$g implements com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog$a {
    public final synthetic com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment a;

    public AddInteractionDetailsFragment$g(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.O(this.a).g(p2);
        return;
    }

    public void b(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment v0_1 = this.a;
        java.util.Iterator v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            com.yunke.home.model.vo.ChooseLabelVO v1_1 = ((com.yunke.home.model.vo.ChooseLabelVO) v4_1.next());
            if (!com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.M(v0_1).contains(v1_1)) {
                com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.M(v0_1).add(v1_1);
            }
        }
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.a.getVb()).tvCommentWords.getAdapter().e();
        return;
    }
}
