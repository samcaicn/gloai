package com.yunke.helper.ui;
 class ArticleShareGroupActivity$5 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.ArticleShareGroupActivity a;

    ArticleShareGroupActivity$5(com.yunke.helper.ui.ArticleShareGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.ArticleShareGroupActivity.J(this.a).tvSendCount.setSelected(("1".equals(p3) ^ 1));
        com.yunke.helper.ui.ArticleShareGroupActivity.M(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.ArticleShareGroupActivity.J(this.a).tvSendCount.setText(String.format("从第%s个微信群友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.ArticleShareGroupActivity.L(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.ArticleShareGroupActivity.L(this.a) <= 1) {
            com.yunke.helper.ui.ArticleShareGroupActivity.J(this.a).tvSendCount.setSelected(0);
            com.yunke.helper.ui.ArticleShareGroupActivity.M(this.a, 1);
            com.yunke.helper.ui.ArticleShareGroupActivity.J(this.a).tvSendCount.setText(String.format("从第%s个微信群组开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.ArticleShareGroupActivity.L(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.ArticleShareGroupActivity.J(this.a).tvSendCount.setSelected(1);
            return;
        }
    }
}
