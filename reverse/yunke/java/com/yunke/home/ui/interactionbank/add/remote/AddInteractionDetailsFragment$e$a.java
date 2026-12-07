package com.yunke.home.ui.interactionbank.add.remote;
public final class AddInteractionDetailsFragment$e$a implements com.yunke.home.view.FilterLabelView$a {
    public final synthetic com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment a;
    public final synthetic int b;

    public AddInteractionDetailsFragment$e$a(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onDelete()
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.M(this.a).remove(this.b);
        ((com.yunke.home.databinding.FragmentAddRemoteInteractionBinding) this.a.getVb()).tvCommentWords.getAdapter().e();
        return;
    }
}
