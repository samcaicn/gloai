package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class AiWeChatGrowthAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiWeChatGrowthAdapter()
    {
        return;
    }

    public AiWeChatGrowthAdapter()
    {
        super(2131559548, 0, 2, 0);
        return;
    }

    private final String formatCreateTime(String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            try {
                String v0_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(p6);
            } catch (Exception) {
                if (p6 == null) {
                    p6 = "";
                }
                return p6;
            }
            if (v0_1 == null) {
            } else {
                String v0_2 = new java.text.SimpleDateFormat("MM/dd HH:mm", java.util.Locale.getDefault()).format(v0_1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "outputFormat.format(date)");
                return v0_2;
            }
        } else {
            return "";
        }
    }

    private final void setTextColor(String p9, android.widget.TextView p10)
    {
        android.text.style.ForegroundColorSpan v0_1 = android.graphics.Color.parseColor("#2AC68D");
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

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p13, com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel p14)
    {
        int v0_11;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "item");
        p13.setText(2131366034, this.formatCreateTime(p14.getCreateTime()));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getContentType(), "2")) {
            v0_11 = "短视频";
        } else {
            v0_11 = "直播间";
        }
        int v0_25;
        String v1_3 = new StringBuilder();
        v1_3.append("微信视频号");
        v1_3.append(v0_11);
        int v0_18 = v1_3.toString();
        String v1_5 = new StringBuilder();
        v1_5.append("在<font color=\'#2AC68D\'>");
        v1_5.append(v0_18);
        v1_5.append("</font>");
        v1_5.append("进行了互动");
        int v2_1 = 0;
        p13.setText(2131365595, android.text.Html.fromHtml(v1_5.toString(), 0));
        String v1_2 = "";
        if (android.text.TextUtils.isEmpty(p14.getThirdUserNickname())) {
            v0_25 = "";
        } else {
            int v0_26 = p14.getThirdUserNickname();
            int v3_1 = new StringBuilder();
            v3_1.append("@");
            v3_1.append(v0_26);
            v0_25 = v3_1.toString();
        }
        int v0_28;
        if (android.text.TextUtils.isEmpty(p14.getTitle())) {
            v0_28 = "";
        } else {
            if (v0_25.length() <= 0) {
                v0_28 = p14.getTitle();
                if (v0_28 == 0) {
                }
            } else {
                int v3_5 = p14.getTitle();
                String v4_8 = new StringBuilder();
                v4_8.append(v0_25);
                v4_8.append(":");
                v4_8.append(v3_5);
                v0_28 = v4_8.toString();
            }
        }
        int v0_33;
        p13.setText(2131365207, v0_28);
        int v0_31 = p14.isFollow();
        if ((v0_31 == 0) || (v0_31.intValue() != 1)) {
            v0_33 = 0;
        } else {
            v0_33 = 1;
        }
        String v4_11;
        String v4_9 = p14.isLike();
        if ((v4_9 == null) || (v4_9.intValue() != 1)) {
            v4_11 = 0;
        } else {
            v4_11 = 1;
        }
        StringBuilder v5_1;
        StringBuilder v5_4 = p14.isCollect();
        if ((v5_4 == null) || (v5_4.intValue() != 1)) {
            v5_1 = 0;
        } else {
            v5_1 = 1;
        }
        String v6_2;
        String v6_0 = p14.isShare();
        if ((v6_0 == null) || (v6_0.intValue() != 1)) {
            v6_2 = 0;
        } else {
            v6_2 = 1;
        }
        boolean v7_1 = android.text.TextUtils.isEmpty(p14.getCommentContent());
        boolean v8_1 = android.text.TextUtils.isEmpty(p14.getDmContent());
        if ((v0_33 == 0) && ((v4_11 == null) && ((v5_1 == null) && ((v6_2 == null) && ((v7_1) && (v8_1)))))) {
            p13.setGone(2131362634, 1);
            return;
        } else {
            int v9_1;
            p13.setGone(2131362634, 0);
            if ((v0_33 == 0) && ((v4_11 == null) && ((v5_1 == null) && (v6_2 == null)))) {
                v9_1 = 0;
            } else {
                v9_1 = 1;
            }
            p13.setGone(2131362426, (v9_1 ^ 1));
            p13.setGone(2131365344, (v0_33 ^ 1));
            p13.setGone(2131365472, (v4_11 ^ 1));
            p13.setGone(2131365146, (v5_1 ^ 1));
            p13.setGone(2131365892, (v6_2 ^ 1));
            p13.setGone(2131362228, v7_1);
            if (!v7_1) {
                int v0_10 = ((android.widget.TextView) p13.getView(2131365013));
                String v4_3 = p14.getCommentContent();
                if (v4_3 == null) {
                    v4_3 = "";
                }
                StringBuilder v5_3 = new StringBuilder();
                v5_3.append("     评论：");
                v5_3.append(v4_3);
                this.setTextColor(v5_3.toString(), v0_10);
            }
            p13.setGone(2131362382, v8_1);
            if (!v8_1) {
                int v0_15 = ((android.widget.TextView) p13.getView(2131365340));
                int v14_1 = p14.getDmContent();
                if (v14_1 != 0) {
                    v1_2 = v14_1;
                }
                int v14_3 = new StringBuilder();
                v14_3.append("     私信：");
                v14_3.append(v1_2);
                this.setTextColor(v14_3.toString(), v0_15);
            }
            if ((v9_1 == 0) || ((v7_1) && (v8_1))) {
                int v14_5 = 0;
            } else {
                v14_5 = 1;
            }
            p13.setGone(2131366335, (v14_5 ^ 1));
            if ((v7_1) || (v8_1)) {
                v2_1 = 1;
            }
            p13.setGone(2131366334, v2_1);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.TiktokGrowUpLookVideoHistoryNewModel) p2));
        return;
    }
}
