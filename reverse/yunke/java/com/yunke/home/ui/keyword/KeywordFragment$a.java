package com.yunke.home.ui.keyword;
public final class KeywordFragment$a implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.keyword.KeywordFragment a;
    public final synthetic com.yunke.home.model.db.table.KeywordEntity b;

    public KeywordFragment$a(com.yunke.home.ui.keyword.KeywordFragment p1, com.yunke.home.model.db.table.KeywordEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        if (com.yunke.home.ui.keyword.KeywordFragment.K(this.a).getItemCount() != 1) {
            com.yunke.home.ui.keyword.KeywordFragment.K(this.a).j(this.b);
        } else {
            com.yunke.home.ui.keyword.KeywordFragment.K(this.a).clear();
            this.a.q();
        }
        com.yunke.home.ui.keyword.KeywordFragment.M(this.a).d(this.b);
        return;
    }
}
