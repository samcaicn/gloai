package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history;
public final class AiHomeIntelligentAssistantFunctionVideoCommentProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiHomeIntelligentAssistantFunctionVideoCommentProvider()
    {
        return;
    }

    public AiHomeIntelligentAssistantFunctionVideoCommentProvider()
    {
        return;
    }

    private final java.util.List b(String p3)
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

    private final void c(String p9, android.widget.TextView p10)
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

    private final void d(String p5, android.widget.TextView p6)
    {
        android.text.SpannableStringBuilder v0_1 = new android.text.SpannableStringBuilder(p5);
        v0_1.setSpan(new android.text.style.StyleSpan(1), 0, p5.length(), 33);
        p6.setText(v0_1);
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p13, com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p14)
    {
        StringBuilder v2_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "items");
        android.widget.TextView v0_10 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        String v1_26 = v0_10.m(p14.getCreateTime());
        StringBuilder v2_0 = v0_10.e();
        if (v1_26 == null) {
            v2_5 = 1;
        } else {
            String v6_2 = v1_26.get(1);
            if (v6_2 != v2_0) {
                v2_5 = 0;
            } else {
                v2_5 = 1;
            }
            int v7_5 = v0_10.i(v1_26);
            com.yunke.repository.db.model.MsgContent v8_15 = v0_10.f(v1_26);
            android.widget.TextView v0_2 = v0_10.g(v1_26);
            p13.setText(2131366084, String.valueOf(v6_2));
            String v1_15 = new StringBuilder();
            v1_15.append(v7_5);
            v1_15.append("月");
            p13.setText(2131366083, v1_15.toString());
            p13.setText(2131366082, v8_15);
            p13.setText(2131366038, v0_2);
        }
        android.widget.TextView v0_13;
        p13.setGone(2131366084, v2_5);
        if (android.text.TextUtils.isEmpty(p14.getContent())) {
            v0_13 = 0;
        } else {
            v0_13 = ((com.yunke.repository.model.WechatVideoCommentRecordModel) new com.google.gson.Gson().fromJson(p14.getContent(), com.yunke.repository.model.WechatVideoCommentRecordModel));
        }
        String v1_20;
        if (v0_13 != null) {
            v1_20 = 0;
        } else {
            v1_20 = 1;
        }
        String v14_18;
        p13.setGone(2131362635, v1_20);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getType(), "wxz_xhs_video_interact")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p14.getType(), "wxz_tiktok_video_interact")) {
                v14_18 = "微信视频号";
            } else {
                v14_18 = "抖音视频";
            }
        } else {
            v14_18 = "小红书视频";
        }
        if (v0_13 != null) {
            String v14_5;
            StringBuilder v2_14 = v0_13.getThirdFriendNickName();
            String v3_8 = new StringBuilder();
            v3_8.append("数智员工在<font color=\'#1677FF\'>");
            v3_8.append(v14_18);
            v3_8.append("</font>对<font color=\'#1677FF\'>");
            v3_8.append(v2_14);
            v3_8.append("</font>");
            v3_8.append("的评论内容进行了互动");
            p13.setText(2131365856, android.text.Html.fromHtml(v3_8.toString(), 0));
            String v14_1 = v0_13.getThirdFriendNickName();
            String v1_0 = v0_13.getComment();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append(v14_1);
            v2_2.append("：");
            v2_2.append(v1_0);
            p13.setText(2131365914, v2_2.toString());
            if (v0_13.getBusinessToolStatus() == 0) {
                v14_5 = 0;
            } else {
                v14_5 = 1;
            }
            String v1_3;
            if (v0_13.getCommentReplyStatus() == 0) {
                v1_3 = 0;
            } else {
                v1_3 = 1;
            }
            StringBuilder v2_4;
            if (v0_13.getPrivateReplyStatus() == 0) {
                v2_4 = 0;
            } else {
                v2_4 = 1;
            }
            String v3_2;
            if (v0_13.getLikeStatus() == 0) {
                v3_2 = 0;
            } else {
                v3_2 = 1;
            }
            String v6_1;
            if (v0_13.getFollowStatus() == 0) {
                v6_1 = 0;
            } else {
                v6_1 = 1;
            }
            int v7_1;
            if (v0_13.getOneClickLeadStatus() == 0) {
                v7_1 = 0;
            } else {
                v7_1 = 1;
            }
            String v3_3;
            p13.setGone(2131365472, (v3_2 ^ 1));
            p13.setGone(2131365392, (v6_1 ^ 1));
            p13.setGone(2131365650, (v7_1 ^ 1));
            this.d("已关注", ((android.widget.TextView) p13.getView(2131365392)));
            this.d("AI智能点赞", ((android.widget.TextView) p13.getView(2131365472)));
            this.d("一键留资", ((android.widget.TextView) p13.getView(2131365650)));
            if ((v6_1 == null) && ((v3_2 == null) && (v7_1 == 0))) {
                v3_3 = 0;
            } else {
                v3_3 = 1;
            }
            p13.setGone(2131362464, (v3_3 ^ 1));
            p13.setGone(2131366260, (v3_3 ^ 1));
            if ((v14_5 == null) || (android.text.TextUtils.isEmpty(v0_13.getBusinessToolName()))) {
                p13.setGone(2131362792, 1);
            } else {
                String v14_8 = v0_13.getBusinessToolName();
                String v6_6 = new StringBuilder();
                v6_6.append("     营销工具：");
                v6_6.append(v14_8);
                this.c(v6_6.toString(), ((android.widget.TextView) p13.getView(2131366217)));
                p13.setGone(2131362792, 0);
            }
            if ((v1_3 == null) || (android.text.TextUtils.isEmpty(v0_13.getCommentReply()))) {
                p13.setGone(2131362309, 1);
            } else {
                String v1_7 = this.b(v0_13.getCommentReply());
                if ((v1_7 != null) && (!v1_7.isEmpty())) {
                    com.yunke.repository.db.model.MsgContent v8_11 = new StringBuilder();
                    String v1_8 = v1_7.iterator();
                    int v9_3 = 0;
                    while (v1_8.hasNext()) {
                        com.yunke.repository.db.model.MsgContent v10_3 = v1_8.next();
                        int v11_1 = (v9_3 + 1);
                        if (v9_3 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        com.yunke.repository.db.model.MsgContent v10_4 = ((com.yunke.repository.db.model.MsgContent) v10_3);
                        if (v9_3 != 0) {
                            v8_11.append("\n");
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_4.getAnswerType(), "1")) {
                            v8_11.append("视频或者图片");
                        } else {
                            v8_11.append(v10_4.getAnswer());
                        }
                        v9_3 = v11_1;
                    }
                    String v1_10 = new StringBuilder();
                    v1_10.append("     AI智能回复：");
                    v1_10.append(v8_11);
                    this.c(v1_10.toString(), ((android.widget.TextView) p13.getView(2131365148)));
                    p13.setGone(2131362309, 0);
                } else {
                    p13.setGone(2131362309, 1);
                }
            }
            if ((v2_4 == null) || (android.text.TextUtils.isEmpty(v0_13.getPrivateReply()))) {
                p13.setGone(2131362556, 1);
                p13.setGone(2131366261, 1);
                return;
            } else {
                android.widget.TextView v0_4 = this.b(v0_13.getPrivateReply());
                if ((v0_4 != null) && (!v0_4.isEmpty())) {
                    StringBuilder v2_10 = new StringBuilder();
                    android.widget.TextView v0_5 = v0_4.iterator();
                    int v5_1 = 0;
                    while (v0_5.hasNext()) {
                        com.yunke.repository.db.model.MsgContent v8_17 = v0_5.next();
                        int v9_8 = (v5_1 + 1);
                        if (v5_1 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        com.yunke.repository.db.model.MsgContent v8_18 = ((com.yunke.repository.db.model.MsgContent) v8_17);
                        if (v5_1 != 0) {
                            v2_10.append("\n");
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_18.getAnswerType(), "1")) {
                            v2_10.append("视频或者图片");
                        } else {
                            v2_10.append(v8_18.getAnswer());
                        }
                        v5_1 = v9_8;
                    }
                    String v14_12 = new StringBuilder();
                    v14_12.append("     私信内容：");
                    v14_12.append(v2_10);
                    this.c(v14_12.toString(), ((android.widget.TextView) p13.getView(2131365714)));
                    p13.setGone(2131362556, 0);
                    p13.setGone(2131366261, 0);
                    return;
                } else {
                    p13.setGone(2131362556, 1);
                    p13.setGone(2131366261, 1);
                    return;
                }
            }
        } else {
            p13.setText(2131365856, android.text.Html.fromHtml("数智员工进行了视频评论互动", 0));
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p2));
        return;
    }

    public int getItemViewType()
    {
        return 9;
    }

    public int getLayoutId()
    {
        return 2131559528;
    }
}
