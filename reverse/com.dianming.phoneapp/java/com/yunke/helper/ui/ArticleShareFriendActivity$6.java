package com.yunke.helper.ui;
 class ArticleShareFriendActivity$6 implements com.bumptech.glide.request.h {
    final synthetic String a;
    final synthetic int b;
    final synthetic com.yunke.helper.ui.ArticleShareFriendActivity c;

    ArticleShareFriendActivity$6(com.yunke.helper.ui.ArticleShareFriendActivity p1, String p2, int p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public boolean a(com.bumptech.glide.load.engine.q p1, Object p2, com.bumptech.glide.request.target.p p3, boolean p4)
    {
        com.yunke.common.util.a.b(this.c, "图片下载失败");
        com.yunke.util.LogUtils.a.c("----111----");
        return 0;
    }

    public boolean b(java.io.File p2, Object p3, com.bumptech.glide.request.target.p p4, com.bumptech.glide.load.a p5, boolean p6)
    {
        com.yunke.util.LogUtils.a.c("----2222----");
        if (!p2.exists()) {
            String v6_3;
            String v2_2 = this.c;
            com.yunke.util.LogUtils v4_5 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) com.yunke.helper.ui.ArticleShareFriendActivity.K(v2_2).get(0));
            StringBuilder v5_0 = this.a;
            if (!"0".equals(v5_0)) {
                v6_3 = com.yunke.helper.ui.ArticleShareFriendActivity.O(this.c);
            } else {
                v6_3 = "";
            }
            com.yunke.helper.ui.ArticleShareFriendActivity.Q(v2_2, v4_5, v5_0, v6_3, this.b);
        } else {
            ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) com.yunke.helper.ui.ArticleShareFriendActivity.K(this.c).get(0)).setImagePath(p2.getAbsolutePath());
        }
        return 0;
    }

    public bridge synthetic boolean c(Object p1, Object p2, com.bumptech.glide.request.target.p p3, com.bumptech.glide.load.a p4, boolean p5)
    {
        return this.b(((java.io.File) p1), p2, p3, p4, p5);
    }
}
