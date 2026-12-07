package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class AiWechatVideoCommentHistoryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiWechatVideoCommentHistoryAdapter()
    {
        return;
    }

    public AiWechatVideoCommentHistoryAdapter()
    {
        super(2131559549, 0, 2, 0);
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
        android.text.style.ForegroundColorSpan v0_1 = android.graphics.Color.parseColor("#FFA90C");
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

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p12, com.yunke.repository.model.WechatVideoCommentRecordModel p13)
    {
        String v0_19;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "item");
        p12.setText(2131365247, com.blankj.utilcode.util.p1.d(com.blankj.utilcode.util.p1.U0(p13.getUpdateTime()), new java.text.SimpleDateFormat("MM/dd HH:mm")));
        int v1_9 = 0;
        if (p13.getCommentReplyStatus() != 0) {
            v0_19 = 0;
        } else {
            v0_19 = 1;
        }
        String v0_21;
        p12.setGone(2131362309, v0_19);
        if (p13.getPrivateReplyStatus() != 0) {
            v0_21 = 0;
        } else {
            v0_21 = 1;
        }
        String v0_23;
        p12.setGone(2131362556, v0_21);
        if (p13.getLikeStatus() != 0) {
            v0_23 = 0;
        } else {
            v0_23 = 1;
        }
        String v0_25;
        p12.setGone(2131365472, v0_23);
        if (p13.getFollowStatus() != 0) {
            v0_25 = 0;
        } else {
            v0_25 = 1;
        }
        String v0_29;
        p12.setGone(2131365392, v0_25);
        if ((p13.getFollowStatus() != 0) || (p13.getLikeStatus() != 0)) {
            v0_29 = 0;
        } else {
            v0_29 = 1;
        }
        p12.setGone(2131366260, v0_29);
        if (!android.text.TextUtils.isEmpty(p13.getCommentReply())) {
            String v0_33 = this.getSendList(p13.getCommentReply());
            if ((v0_33 != null) && (!v0_33.isEmpty())) {
                com.yunke.repository.db.model.MsgContent v3_6 = new StringBuilder();
                String v0_35 = v0_33.iterator();
                int v8_3 = 0;
                while (v0_35.hasNext()) {
                    com.yunke.repository.db.model.MsgContent v9_1 = v0_35.next();
                    int v10 = (v8_3 + 1);
                    if (v8_3 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    com.yunke.repository.db.model.MsgContent v9_2 = ((com.yunke.repository.db.model.MsgContent) v9_1);
                    if (v8_3 != 0) {
                        v3_6.append("\n");
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v9_2.getAnswerType(), "1")) {
                        v3_6.append("视频或者图片");
                    } else {
                        v3_6.append(v9_2.getAnswer());
                    }
                    v8_3 = v10;
                }
                String v0_37 = new StringBuilder();
                v0_37.append("     AI智能回复：");
                v0_37.append(v3_6);
                this.setTextColor(v0_37.toString(), ((android.widget.TextView) p12.getView(2131365148)));
            } else {
                p12.setGone(2131362309, 1);
            }
        }
        if (!android.text.TextUtils.isEmpty(p13.getPrivateReply())) {
            String v0_4 = this.getSendList(p13.getPrivateReply());
            if ((v0_4 != null) && (!v0_4.isEmpty())) {
                StringBuilder v2_1 = new StringBuilder();
                String v0_6 = v0_4.iterator();
                while (v0_6.hasNext()) {
                    com.yunke.repository.db.model.MsgContent v3_2 = v0_6.next();
                    int v4_0 = (v1_9 + 1);
                    if (v1_9 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    com.yunke.repository.db.model.MsgContent v3_3 = ((com.yunke.repository.db.model.MsgContent) v3_2);
                    if (v1_9 != 0) {
                        v2_1.append("\n");
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_3.getAnswerType(), "1")) {
                        v2_1.append("视频或者图片");
                    } else {
                        v2_1.append(v3_3.getAnswer());
                    }
                    v1_9 = v4_0;
                }
                String v0_8 = new StringBuilder();
                v0_8.append("     私信内容：");
                v0_8.append(v2_1);
                this.setTextColor(v0_8.toString(), ((android.widget.TextView) p12.getView(2131365714)));
            } else {
                p12.setGone(2131362556, 1);
            }
        }
        String v0_11 = p13.getThirdFriendNickName();
        int v1_11 = new StringBuilder();
        v1_11.append("数智员工对<font color=\'#FCB848\'>");
        v1_11.append(v0_11);
        v1_11.append("的评论内容</font>进行了互动");
        p12.setText(2131365595, android.text.Html.fromHtml(v1_11.toString()));
        String v0_15 = p13.getThirdFriendNickName();
        String v13_1 = p13.getComment();
        int v1_14 = new StringBuilder();
        v1_14.append(v0_15);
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
