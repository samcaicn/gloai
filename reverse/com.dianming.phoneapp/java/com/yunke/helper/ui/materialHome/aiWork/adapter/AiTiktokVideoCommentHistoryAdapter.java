package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class AiTiktokVideoCommentHistoryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiTiktokVideoCommentHistoryAdapter()
    {
        return;
    }

    public AiTiktokVideoCommentHistoryAdapter()
    {
        super(2131559547, 0, 2, 0);
        return;
    }

    private final java.util.List getSendList(String p3)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p3)) {
                return ((java.util.List) com.blankj.utilcode.util.k0.i(p3, com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent)));
            } else {
                return 0;
            }
        } catch (Exception) {
            return 0;
        }
    }

    private final void setTextColor(String p9, android.widget.TextView p10)
    {
        android.text.style.ForegroundColorSpan v0_1 = android.graphics.Color.parseColor("#914EFF");
        int v1_2 = android.graphics.Color.parseColor("#333333");
        int v9_1 = kotlin.text.StringsKt.indexOf$default(p9, "：", 0, 0, 6, 0);
        if (v9_1 == -1) {
            p10.setText(p9);
            return;
        } else {
            android.text.SpannableStringBuilder v3_2 = new android.text.SpannableStringBuilder(p9);
            int v9_2 = (v9_1 + 1);
            v3_2.setSpan(new android.text.style.ForegroundColorSpan(v0_1), 0, v9_2, 33);
            v3_2.setSpan(new android.text.style.StyleSpan(1), 0, v9_2, 33);
            v3_2.setSpan(new android.text.style.ForegroundColorSpan(v1_2), v9_2, p9.length(), 33);
            p10.setText(v3_2);
            return;
        }
    }

    private final void setTextColorTwo(String p5, android.widget.TextView p6)
    {
        android.text.SpannableStringBuilder v0_1 = new android.text.SpannableStringBuilder(p5);
        v0_1.setSpan(new android.text.style.StyleSpan(1), 0, p5.length(), 33);
        p6.setText(v0_1);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p12, com.yunke.repository.model.WechatVideoCommentRecordModel p13)
    {
        String v0_20;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "item");
        p12.setText(2131365247, com.blankj.utilcode.util.p1.d(com.blankj.utilcode.util.p1.U0(p13.getUpdateTime()), new java.text.SimpleDateFormat("MM/dd HH:mm")));
        int v1_2 = 0;
        if (p13.getCommentReplyStatus() != 0) {
            v0_20 = 0;
        } else {
            v0_20 = 1;
        }
        String v0_29;
        p12.setGone(2131362309, v0_20);
        if (p13.getPrivateReplyStatus() != 0) {
            v0_29 = 0;
        } else {
            v0_29 = 1;
        }
        String v0_31;
        p12.setGone(2131362556, v0_29);
        if (p13.getBusinessToolStatus() != 0) {
            v0_31 = 0;
        } else {
            v0_31 = 1;
        }
        String v0_33;
        p12.setGone(2131362792, v0_31);
        if (p13.getLikeStatus() != 0) {
            v0_33 = 0;
        } else {
            v0_33 = 1;
        }
        String v0_35;
        p12.setGone(2131365472, v0_33);
        if (p13.getFollowStatus() != 0) {
            v0_35 = 0;
        } else {
            v0_35 = 1;
        }
        String v0_38;
        p12.setGone(2131365392, v0_35);
        if (p13.getOneClickLeadStatus() != 0) {
            v0_38 = 0;
        } else {
            v0_38 = 1;
        }
        String v0_41;
        p12.setGone(2131365650, v0_38);
        if ((p13.getFollowStatus() != 0) || (p13.getLikeStatus() != 0)) {
            v0_41 = 0;
        } else {
            v0_41 = 1;
        }
        p12.setGone(2131366260, v0_41);
        this.setTextColorTwo("已关注", ((android.widget.TextView) p12.getView(2131365392)));
        this.setTextColorTwo("AI智能点赞", ((android.widget.TextView) p12.getView(2131365472)));
        this.setTextColorTwo("一键留资", ((android.widget.TextView) p12.getView(2131365650)));
        if (!android.text.TextUtils.isEmpty(p13.getBusinessToolName())) {
            String v0_51 = p13.getBusinessToolName();
            String v5_8 = new StringBuilder();
            v5_8.append("     营销工具：");
            v5_8.append(v0_51);
            this.setTextColor(v5_8.toString(), ((android.widget.TextView) p12.getView(2131366217)));
        }
        if (!android.text.TextUtils.isEmpty(p13.getCommentReply())) {
            String v0_4 = this.getSendList(p13.getCommentReply());
            if ((v0_4 != null) && (!v0_4.isEmpty())) {
                com.yunke.repository.db.model.MsgContent v3_1 = new StringBuilder();
                String v0_6 = v0_4.iterator();
                int v8_1 = 0;
                while (v0_6.hasNext()) {
                    com.yunke.repository.db.model.MsgContent v9_1 = v0_6.next();
                    int v10 = (v8_1 + 1);
                    if (v8_1 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    com.yunke.repository.db.model.MsgContent v9_2 = ((com.yunke.repository.db.model.MsgContent) v9_1);
                    if (v8_1 != 0) {
                        v3_1.append("\n");
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_2.getAnswerType(), "1")) {
                        v3_1.append("视频或者图片");
                    } else {
                        v3_1.append(v9_2.getAnswer());
                    }
                    v8_1 = v10;
                }
                String v0_8 = new StringBuilder();
                v0_8.append("     AI智能回复：");
                v0_8.append(v3_1);
                this.setTextColor(v0_8.toString(), ((android.widget.TextView) p12.getView(2131365148)));
            } else {
                p12.setGone(2131362309, 1);
            }
        }
        if (!android.text.TextUtils.isEmpty(p13.getPrivateReply())) {
            String v0_14 = this.getSendList(p13.getPrivateReply());
            if ((v0_14 != null) && (!v0_14.isEmpty())) {
                StringBuilder v2_1 = new StringBuilder();
                String v0_15 = v0_14.iterator();
                while (v0_15.hasNext()) {
                    com.yunke.repository.db.model.MsgContent v3_7 = v0_15.next();
                    int v4_0 = (v1_2 + 1);
                    if (v1_2 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    com.yunke.repository.db.model.MsgContent v3_8 = ((com.yunke.repository.db.model.MsgContent) v3_7);
                    if (v1_2 != 0) {
                        v2_1.append("\n");
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_8.getAnswerType(), "1")) {
                        v2_1.append("视频或者图片");
                    } else {
                        v2_1.append(v3_8.getAnswer());
                    }
                    v1_2 = v4_0;
                }
                String v0_17 = new StringBuilder();
                v0_17.append("     私信内容：");
                v0_17.append(v2_1);
                this.setTextColor(v0_17.toString(), ((android.widget.TextView) p12.getView(2131365714)));
            } else {
                p12.setGone(2131362556, 1);
            }
        }
        String v0_21 = p13.getThirdFriendNickName();
        int v1_11 = new StringBuilder();
        v1_11.append("数智员工对<font color=\'#914EFF\'>");
        v1_11.append(v0_21);
        v1_11.append("的评论内容</font>进行了互动");
        p12.setText(2131365595, android.text.Html.fromHtml(v1_11.toString()));
        String v0_25 = p13.getThirdFriendNickName();
        String v13_1 = p13.getComment();
        int v1_14 = new StringBuilder();
        v1_14.append(v0_25);
        v1_14.append("：");
        v1_14.append(v13_1);
        p12.setText(2131365371, v1_14.toString());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.WechatVideoCommentRecordModel) p2));
        return;
    }
}
