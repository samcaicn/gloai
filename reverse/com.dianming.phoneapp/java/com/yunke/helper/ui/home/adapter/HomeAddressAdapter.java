package com.yunke.helper.ui.home.adapter;
public final class HomeAddressAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static HomeAddressAdapter()
    {
        return;
    }

    public HomeAddressAdapter()
    {
        super(2131559597, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.repository.db.table.WechatFriendLabelCountModel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        if (!android.text.TextUtils.isEmpty(p10.getLabelName())) {
            android.view.LayoutInflater v0_1 = com.yunke.util.LogUtils.a;
            v0_1.c("TextUtils.isEmpty22222222222");
            p9.setGone(2131362213, 1);
            p9.setGone(2131362451, 0);
            p9.setText(2131365449, p10.getLabelName());
            com.bumptech.glide.l v1_6 = p10.getLabelCount();
            com.yunke.view.ImageOverlapView.CircleImageView v2_5 = new StringBuilder();
            v2_5.append("共");
            v2_5.append(v1_6);
            v2_5.append("人");
            p9.setText(2131365225, v2_5.toString());
            com.bumptech.glide.l v1_10 = this.getColor(p10.getBackgroundColor());
            com.yunke.view.ImageOverlapView.CircleImageView v2_7 = p10.getLabelName();
            boolean v5_3 = p10.getBackgroundColor();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("aaaaaaaitem:  ");
            v6_1.append(v2_7);
            v6_1.append("-----  ");
            v6_1.append(v5_3);
            v6_1.append("   ---   color");
            v6_1.append(v1_10);
            v0_1.c(v6_1.toString());
            p9.setBackgroundResource(2131362451, v1_10);
        } else {
            com.yunke.util.LogUtils.a.c("TextUtils.isEmpty(item.labelName)");
            p9.setGone(2131362213, 0);
            p9.setGone(2131362451, 1);
        }
        com.yunke.view.ImageOverlapView.PileLayout v9_2 = ((com.yunke.view.ImageOverlapView.PileLayout) p9.getView(2131364249));
        v9_2.removeAllViews();
        if (p10.getImageHead() != null) {
            android.view.LayoutInflater v0_8 = p10.getImageHead();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
            if (!v0_8.isEmpty()) {
                v9_2.clearFocus();
                android.view.LayoutInflater v0_11 = android.view.LayoutInflater.from(this.getContext());
                com.yunke.view.ImageOverlapView.CircleImageView v2_11 = p10.getImageHead();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_11);
                com.yunke.view.ImageOverlapView.CircleImageView v2_12 = v2_11.size();
                com.bumptech.glide.m v3_5 = new StringBuilder();
                v3_5.append("imageHead   ");
                v3_5.append(v2_12);
                com.yunke.util.LogUtils.a.c(v3_5.toString());
                java.util.Iterator v10_2 = p10.getImageHead();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v10_2);
                java.util.Iterator v10_1 = v10_2.iterator();
                while (v10_1.hasNext()) {
                    com.bumptech.glide.l v1_2 = ((String) v10_1.next());
                    com.yunke.view.ImageOverlapView.CircleImageView v2_1 = v0_11.inflate(2131559688, v9_2, 0);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type com.yunke.view.ImageOverlapView.CircleImageView");
                    com.yunke.view.ImageOverlapView.CircleImageView v2_2 = ((com.yunke.view.ImageOverlapView.CircleImageView) v2_1);
                    com.bumptech.glide.m v3_3 = com.bumptech.glide.b.F(this.getContext());
                    if (android.text.TextUtils.isEmpty(v1_2)) {
                        v1_2 = Integer.valueOf(2131232067);
                    }
                    v3_3.N(v1_2).p1(v2_2);
                    v9_2.addView(v2_2);
                }
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.db.table.WechatFriendLabelCountModel) p2));
        return;
    }

    public final int getColor(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "color");
        if (!android.text.TextUtils.isEmpty(p2)) {
            switch (p2.hashCode()) {
                case -734239628:
                    if (p2.equals("yellow")) {
                        return 2131232944;
                    }
                case 112785:
                    if (p2.equals("red")) {
                        return 2131232940;
                    }
                case 3027034:
                    if (p2.equals("blue")) {
                        return 2131232923;
                    }
                case 98619139:
                    p2.equals("green");
                    break;
                default:
            }
        }
        return 2131232938;
    }
}
