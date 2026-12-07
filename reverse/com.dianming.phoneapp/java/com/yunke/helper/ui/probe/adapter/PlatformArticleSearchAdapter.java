package com.yunke.helper.ui.probe.adapter;
public final class PlatformArticleSearchAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static PlatformArticleSearchAdapter()
    {
        return;
    }

    public PlatformArticleSearchAdapter()
    {
        super(2131559602, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p7, com.yunke.common.net.entity.ArticleInfoEntity p8)
    {
        String v1_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        p7.setText(2131365595, p8.getAuthor());
        p7.setText(2131365280, p8.getTitle());
        p7.setBackgroundResource(2131362326, 2131233025);
        com.yunke.view.avatarView.DiscussionAvatarView v0_4 = ((android.widget.TextView) p7.getView(2131365225));
        String v1_2 = p8.getReadUserNum();
        int v2_1 = new StringBuilder();
        v2_1.append(v1_2);
        v2_1.append("人推广获客");
        v0_4.setText(v2_1.toString());
        String v1_5 = p8.getReadUserNum();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "item.readUserNum");
        int v2_3 = 0;
        if (v1_5.longValue() <= 0) {
            v1_8 = 4;
        } else {
            v1_8 = 0;
        }
        v0_4.setVisibility(v1_8);
        com.yunke.view.avatarView.DiscussionAvatarView v0_8 = ((com.yunke.view.avatarView.DiscussionAvatarView) p7.getView(2131362882));
        com.yunke.common.h.a().i(this.getContext(), p8.getCover(), ((android.widget.ImageView) p7.getView(2131363584)));
        com.yunke.common.h.a().k(this.getContext(), p8.getAuthorImg(), ((android.widget.ImageView) p7.getView(2131362181)));
        int v7_4 = new java.util.ArrayList();
        if ((p8.getBrowers() != null) && (p8.getBrowers().size() > 0)) {
            java.util.Iterator v8_2 = p8.getBrowers().iterator();
            while (v8_2.hasNext()) {
                v7_4.add(((com.yunke.common.net.entity.ArticleBrowersInfoEntity) v8_2.next()).getImgUrl());
            }
        }
        v0_8.d(v7_4);
        if (v7_4.size() <= 0) {
            v2_3 = 8;
        }
        v0_8.setVisibility(v2_3);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.ArticleInfoEntity) p2));
        return;
    }
}
