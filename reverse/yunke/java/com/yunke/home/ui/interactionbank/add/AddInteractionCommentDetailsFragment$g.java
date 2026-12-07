package com.yunke.home.ui.interactionbank.add;
public final class AddInteractionCommentDetailsFragment$g implements com.yunke.home.ui.interactionbank.choosegroup.ChooseGroupDialogFragment$a {
    public final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment a;

    public AddInteractionCommentDetailsFragment$g(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.home.model.vo.GroupVO p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "groupVO");
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsFragment.Y(this.a, p2);
        ((com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding) this.a.getVb()).etGroupName.setText(p2.getName());
        return;
    }
}
