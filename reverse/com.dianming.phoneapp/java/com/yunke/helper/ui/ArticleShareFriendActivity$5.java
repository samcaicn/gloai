package com.yunke.helper.ui;
 class ArticleShareFriendActivity$5 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.ArticleShareFriendActivity a;

    ArticleShareFriendActivity$5(com.yunke.helper.ui.ArticleShareFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.ArticleShareFriendActivity.J(this.a).tvSendCount.setSelected(("1".equals(p3) ^ 1));
        com.yunke.helper.ui.ArticleShareFriendActivity.M(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.ArticleShareFriendActivity.J(this.a).tvSendCount.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.ArticleShareFriendActivity.L(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.ArticleShareFriendActivity.L(this.a) <= 1) {
            com.yunke.helper.ui.ArticleShareFriendActivity.J(this.a).tvSendCount.setSelected(0);
            com.yunke.helper.ui.ArticleShareFriendActivity.M(this.a, 1);
            com.yunke.helper.ui.ArticleShareFriendActivity.J(this.a).tvSendCount.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.ArticleShareFriendActivity.L(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.ArticleShareFriendActivity.J(this.a).tvSendCount.setSelected(1);
            return;
        }
    }
}
