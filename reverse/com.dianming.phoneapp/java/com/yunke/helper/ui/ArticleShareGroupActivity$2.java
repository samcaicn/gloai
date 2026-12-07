package com.yunke.helper.ui;
 class ArticleShareGroupActivity$2 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.ArticleShareGroupActivity a;

    ArticleShareGroupActivity$2(com.yunke.helper.ui.ArticleShareGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        com.yunke.helper.ui.ArticleShareGroupActivity v2_2 = p2.toString().trim();
        if (v2_2.length() <= 0) {
            com.yunke.helper.ui.ArticleShareGroupActivity.N(this.a);
            return;
        } else {
            com.yunke.helper.ui.ArticleShareGroupActivity.P(this.a, v2_2);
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
