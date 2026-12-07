package com.yunke.home.ui.interactionbank.comment;
public final class ShowCommentFragment$d implements android.text.TextWatcher {
    public final synthetic com.yunke.home.ui.interactionbank.comment.ShowCommentFragment a;

    public ShowCommentFragment$d(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel v0_4 = com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.R(this.a);
        if ((v0_4 != null) && ((v0_4.length() != 0) && ((p3 == null) || (p3.length() == 0)))) {
            com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.T(this.a, 0);
            com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.S(this.a).f(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.Q(this.a));
        }
        String v3_2;
        com.yunke.home.ui.interactionbank.comment.ShowCommentFragment v2_1 = this.a;
        if (p3 == null) {
            v3_2 = 0;
        } else {
            String v3_1 = p3.toString();
            if (v3_1 == null) {
            } else {
                v3_2 = kotlin.text.StringsKt__StringsKt.T0(v3_1).toString();
            }
        }
        com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.U(v2_1, v3_2);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
