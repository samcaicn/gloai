package com.yunke.home.ui.interactionbank.add;
public final class AddInteractionCommentDetailsFragment$e$a implements com.yunke.home.view.FilterLabelView$a {
    public final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment a;
    public final synthetic int b;

    public AddInteractionCommentDetailsFragment$e$a(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onDelete()
    {
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.Q(this.a).remove(this.b);
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.a.getVb()).tvCommentWords.getAdapter().e();
        return;
    }
}
