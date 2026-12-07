package com.yunke.helper.ui;
 class ArticleShareFriendActivity$2 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.ArticleShareFriendActivity a;

    ArticleShareFriendActivity$2(com.yunke.helper.ui.ArticleShareFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        com.yunke.helper.ui.ArticleShareFriendActivity v2_2 = p2.toString().trim();
        if (v2_2.length() <= 0) {
            com.yunke.helper.ui.ArticleShareFriendActivity.N(this.a);
            return;
        } else {
            com.yunke.helper.ui.ArticleShareFriendActivity.P(this.a, v2_2);
            return;
        }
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
