package com.yunke.helper.ui.materialHome.aiWork;
public final class AutomaticFriendVerificationActivity$createNewsGroupDeleteDialogListener$1 implements com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity a;
    final synthetic int b;

    AutomaticFriendVerificationActivity$createNewsGroupDeleteDialogListener$1(com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        int v0 = this.b;
        if (v0 > 0) {
            this.a.swapItem(v0, -1);
        }
        return;
    }

    public void b()
    {
        com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener$DefaultImpls.onEdit(this);
        this.a.handleItemEdit(this.b);
        return;
    }

    public void c()
    {
        if (this.b < (this.a.getMNewsAdapter().getData().size() - 1)) {
            this.a.swapItem(this.b, 1);
        }
        return;
    }

    public void onDelete()
    {
        this.a.getMNewsAdapter().removeAt(this.b);
        this.a.updateAddCountText();
        this.a.updateRecyclerViewVisibility();
        this.a.getBinding().etLabel.clearFocus();
        this.a.getBinding().etRemark.clearFocus();
        return;
    }
}
