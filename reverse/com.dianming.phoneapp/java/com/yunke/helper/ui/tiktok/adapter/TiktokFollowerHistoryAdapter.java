package com.yunke.helper.ui.tiktok.adapter;
public final class TiktokFollowerHistoryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static TiktokFollowerHistoryAdapter()
    {
        return;
    }

    public TiktokFollowerHistoryAdapter()
    {
        super(2131559730, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p17, com.yunke.repository.model.TiktokFollowersPushTaskModel p18)
    {
        android.widget.ImageView v3_4;
        int v4_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "item");
        com.bumptech.glide.l v1_5 = com.blankj.utilcode.util.p1.d(com.blankj.utilcode.util.p1.U0(p18.getCreateTime()), new java.text.SimpleDateFormat("MM/dd HH:mm"));
        if (p18.getFollowSource() != 2) {
            if (p18.getFollowSource() != 3) {
                v3_4 = "直播间";
            } else {
                v3_4 = "短视频";
            }
            v4_8 = "               ";
        } else {
            v3_4 = "关注列表";
            v4_8 = "                 ";
        }
        p17.setText(2131363789, v3_4);
        p17.setText(2131365750, String.valueOf(v1_5));
        com.bumptech.glide.l v1_23 = p18.getVideo();
        if (v1_23 == null) {
            com.bumptech.glide.l v1_27 = p18.getTarget();
            int v5_6 = new StringBuilder();
            v5_6.append(v4_8);
            v5_6.append(v1_27);
            p17.setText(2131366121, v5_6.toString());
        } else {
            com.bumptech.glide.l v1_24 = v1_23.getTitle();
            int v5_4 = new StringBuilder();
            v5_4.append(v4_8);
            v5_4.append(v1_24);
            if (p17.setText(2131366121, v5_4.toString()) == null) {
            }
        }
        com.bumptech.glide.l v1_29 = p18.getExecutor();
        if (v1_29 != null) {
            com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232545))).O(com.yunke.material.tools.photo.a.a(v1_29.getAvatar())).p1(((android.widget.ImageView) p17.getView(2131363496)));
            com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232545))).O(com.yunke.material.tools.photo.a.a(v1_29.getAvatar())).p1(((android.widget.ImageView) p17.getView(2131363498)));
        }
        com.bumptech.glide.l v1_4 = p18.getFollower();
        int v4_5 = 0;
        if (v1_4 != null) {
            com.bumptech.glide.m v6_9;
            com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232545))).O(com.yunke.material.tools.photo.a.a(v1_4.getAvatar())).p1(((android.widget.ImageView) p17.getView(2131363452)));
            p17.setText(2131365717, v1_4.getNickName());
            com.bumptech.glide.m v6_5 = v1_4.getThirdUserId();
            com.bumptech.glide.request.i v7_13 = new StringBuilder();
            v7_13.append("抖音ID:");
            v7_13.append(v6_5);
            p17.setText(2131365718, v7_13.toString());
            com.bumptech.glide.request.i v7_15 = "";
            if (v1_4.getLike().length() <= 0) {
                v6_9 = "";
            } else {
                com.bumptech.glide.m v6_10 = v1_4.getLike();
                int v8_2 = new StringBuilder();
                v8_2.append(v6_10);
                v8_2.append("获赞");
                v6_9 = v8_2.toString();
            }
            if (v1_4.getFollowing().length() > 0) {
                int v8_5 = v1_4.getFollowing();
                int v10_1 = new StringBuilder();
                v10_1.append(v6_9);
                v10_1.append(" ｜ ");
                v10_1.append(v8_5);
                v10_1.append("关注");
                v6_9 = v10_1.toString();
            }
            if (v1_4.getFollower().length() > 0) {
                int v8_8 = v1_4.getFollower();
                int v10_3 = new StringBuilder();
                v10_3.append(v6_9);
                v10_3.append(" ｜ ");
                v10_3.append(v8_8);
                v10_3.append("粉丝");
                v6_9 = v10_3.toString();
            }
            int v8_10;
            if (v6_9.length() != 0) {
                v8_10 = 0;
            } else {
                v8_10 = 1;
            }
            p17.setGone(2131362554, v8_10);
            p17.setText(2131365715, v6_9);
            if (v1_4.getLabels().length() > 0) {
                com.bumptech.glide.m v6_17 = kotlin.text.StringsKt.split$default(v1_4.getLabels(), new String[] {","}), 0, 0, 6, 0);
                com.bumptech.glide.request.i v7_17 = new java.util.ArrayList();
                int v8_13 = v6_17.iterator();
                while (v8_13.hasNext()) {
                    int v9_5 = v8_13.next();
                    if (!kotlin.text.StringsKt.isBlank(((String) v9_5))) {
                        v7_17.add(v9_5);
                    }
                }
                v7_15 = kotlin.collections.CollectionsKt.joinToString$default(v7_17, " | ", 0, 0, 0, 0, new com.yunke.helper.ui.tiktok.adapter.TiktokFollowerHistoryAdapter$convert$4$2(v6_17), 30, 0);
            }
            com.bumptech.glide.m v6_19;
            if (v7_15.length() != 0) {
                v6_19 = 0;
            } else {
                v6_19 = 1;
            }
            p17.setGone(2131362555, v6_19);
            p17.setText(2131365716, v7_15);
            com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x(2131232545))).O(com.yunke.material.tools.photo.a.a(v1_4.getAvatar())).p1(((android.widget.ImageView) p17.getView(2131363494)));
        }
        p17.setGone(2131362732, android.text.TextUtils.isEmpty(p18.getComment()));
        if (!android.text.TextUtils.isEmpty(p18.getComment())) {
            p17.setText(2131365150, p18.getComment());
        }
        p17.setGone(2131362306, android.text.TextUtils.isEmpty(p18.getReply()));
        if (!android.text.TextUtils.isEmpty(p18.getReply())) {
            p17.setText(2131364958, p18.getReply());
        }
        if (p18.isFollow() != 1) {
            v4_5 = 1;
        }
        p17.setGone(2131362303, v4_5);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.TiktokFollowersPushTaskModel) p2));
        return;
    }
}
