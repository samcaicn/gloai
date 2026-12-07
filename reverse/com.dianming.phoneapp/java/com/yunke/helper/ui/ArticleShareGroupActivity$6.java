package com.yunke.helper.ui;
 class ArticleShareGroupActivity$6 implements com.bumptech.glide.request.h {
    final synthetic String a;
    final synthetic int b;
    final synthetic com.yunke.helper.ui.ArticleShareGroupActivity c;

    ArticleShareGroupActivity$6(com.yunke.helper.ui.ArticleShareGroupActivity p1, String p2, int p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public boolean a(com.bumptech.glide.load.engine.q p1, Object p2, com.bumptech.glide.request.target.p p3, boolean p4)
    {
        return 0;
    }

    public boolean b(java.io.File p1, Object p2, com.bumptech.glide.request.target.p p3, com.bumptech.glide.load.a p4, boolean p5)
    {
        if (!p1.exists()) {
            String v4_3;
            String v1_2 = this.c;
            com.yunke.util.LogUtils v3_2 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) com.yunke.helper.ui.ArticleShareGroupActivity.K(v1_2).get(0));
            if (!"0".equals(this.a)) {
                v4_3 = com.yunke.helper.ui.ArticleShareGroupActivity.O(this.c);
            } else {
                v4_3 = "";
            }
            com.yunke.helper.ui.ArticleShareGroupActivity.Q(v1_2, v3_2, v4_3, this.b);
        } else {
            ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) com.yunke.helper.ui.ArticleShareGroupActivity.K(this.c).get(0)).setImagePath(p1.getAbsolutePath());
        }
        return 0;
    }

    public bridge synthetic boolean c(Object p1, Object p2, com.bumptech.glide.request.target.p p3, com.bumptech.glide.load.a p4, boolean p5)
    {
        return this.b(((java.io.File) p1), p2, p3, p4, p5);
    }
}
