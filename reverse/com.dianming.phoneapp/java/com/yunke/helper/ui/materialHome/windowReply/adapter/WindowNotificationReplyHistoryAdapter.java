package com.yunke.helper.ui.materialHome.windowReply.adapter;
public final class WindowNotificationReplyHistoryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static WindowNotificationReplyHistoryAdapter()
    {
        return;
    }

    public WindowNotificationReplyHistoryAdapter()
    {
        super(2131559560, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p23, com.yunke.common.net.entity.AutoReplyHistoryEntity p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "item");
        java.util.Iterator v1_19 = new java.util.ArrayList();
        int v3_18 = p24.getExactKeywords();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_18, "item.exactKeywords");
        if (v3_18.length() > 0) {
            int v5_1 = p24.getExactKeywords();
            if (v5_1 != 0) {
                int v3_8 = kotlin.text.StringsKt.split$default(v5_1, new String[] {","}), 0, 0, 6, 0);
                if (v3_8 != 0) {
                    v1_19.addAll(v3_8);
                }
            }
        }
        int v3_9 = p24.getFuzzyKeywords();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "item.fuzzyKeywords");
        if (v3_9.length() > 0) {
            int v5_17 = p24.getFuzzyKeywords();
            if (v5_17 != 0) {
                int v3_11 = kotlin.text.StringsKt.split$default(v5_17, new String[] {","}), 0, 0, 6, 0);
                if (v3_11 != 0) {
                    v1_19.addAll(v3_11);
                }
            }
        }
        if (!v1_19.isEmpty()) {
            if (v1_19.size() > 4) {
                v1_19 = v1_19.subList(0, 4);
            }
            java.util.Iterator v1_20 = kotlin.collections.CollectionsKt.joinToString$default(v1_19, "、", 0, 0, 0, 0, 0, 62, 0);
            int v3_14 = p24.getMsgCount();
            String v7_9 = new StringBuilder();
            v7_9.append("共");
            v7_9.append(v3_14);
            v7_9.append("条消息，命中关键词");
            v7_9.append(v1_20);
            v7_9.append("，具体消息内容以实际聊天页面为主。");
            int v3_17 = v7_9.toString();
            com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v4_18 = new android.text.SpannableString(v3_17);
            String v17 = v1_20;
            java.util.Iterator v1_21 = kotlin.text.StringsKt.indexOf$default(v3_17, v17, 0, 0, 6, 0);
            if (v1_21 >= null) {
                v4_18.setSpan(new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(this.getContext(), 2131099735)), v1_21, (v17.length() + v1_21), 33);
            }
            p23.setText(2131365207, v4_18);
        } else {
            java.util.Iterator v1_1 = p24.getMsgCount();
            int v3_1 = new StringBuilder();
            v3_1.append("共");
            v3_1.append(v1_1);
            v3_1.append("条消息，具体消息内容以实际聊天页面为主。");
            p23.setText(2131365207, v3_1.toString());
        }
        p23.setText(2131365247, com.yunke.common.utils.e.I(p24.getCreateTime(), "yyyy-MM-dd HH:mm"));
        p23.setText(2131365659, "进入对话");
        p23.setText(2131365770, p24.getNickName());
        android.widget.LinearLayout v0_2 = ((android.widget.LinearLayout) p23.getView(2131363967));
        v0_2.removeAllViews();
        if (p24.getSendStatus() != 0) {
            if ((p24.getMsgs() != null) && (p24.getMsgs().size() > 0)) {
                java.util.Iterator v1_13 = p24.getMsgs();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_13, "item.msgs");
                java.util.Iterator v1_14 = v1_13.iterator();
                while (v1_14.hasNext()) {
                    boolean v2_3 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v1_14.next());
                    com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v4_2 = v2_3.getType();
                    if (v4_2 == 1) {
                        com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v4_4 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                        int v5_3 = v2_3.getContent();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "msgs.content");
                        v4_4.updateView("", v5_3);
                        v4_4.showMsgType(kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getStatus(), "1"));
                        v0_2.addView(v4_4);
                    } else {
                        if (v4_2 == 2) {
                            com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v4_6 = new com.yunke.helper.ui.materialHome.view.MaterialNewsPicRightGroupView(this.getContext(), 0, 2, 0);
                            int v5_5 = v2_3.getContent();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "msgs.content");
                            v4_6.updateView("", v5_5);
                            v4_6.showMsgType(kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getStatus(), "1"));
                            v0_2.addView(v4_6);
                        } else {
                            if (v4_2 == 3) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v4_8 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVideoRightGroupView(this.getContext(), 0, 2, 0);
                                int v5_6 = v2_3.getContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "msgs.content");
                                v4_8.updateView("", v5_6);
                                v4_8.showMsgType(kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getStatus(), "1"));
                                v0_2.addView(v4_8);
                            } else {
                                if (v4_2 == 5) {
                                    com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v4_10 = new com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView(this.getContext());
                                    String v10_6 = v2_3.getContent();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_6, "msgs.content");
                                    if (!kotlin.text.StringsKt.contains$default(v10_6, "http", 0, 2, 0)) {
                                        int v5_8 = v2_3.getContent();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_8, "msgs.content");
                                        v4_10.setFileView(v5_8);
                                    } else {
                                        int v5_9 = v2_3.getContent();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_9, "msgs.content");
                                        int v8_4 = v2_3.getDesc();
                                        if (v8_4 != 0) {
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "msgs.desc ?: \"\"");
                                        } else {
                                            v8_4 = "";
                                        }
                                        v4_10.setNetworkFiles(v5_9, v8_4);
                                    }
                                    v4_10.showMsgType(kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getStatus(), "1"));
                                    v0_2.addView(v4_10);
                                } else {
                                    if (v4_2 == 6) {
                                        com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v4_12 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView(this.getContext());
                                        int v5_12 = v2_3.getDesc();
                                        if (v5_12 != 0) {
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_12, "msgs.desc ?: \"\"");
                                        } else {
                                            v5_12 = "";
                                        }
                                        v4_12.setVoiceView(v5_12);
                                        v4_12.showMsgType(kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getStatus(), "1"));
                                        v0_2.addView(v4_12);
                                    } else {
                                        if (v4_2 == 11) {
                                            com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v4_14 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                                            int v5_15 = v2_3.getContent();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_15, "msgs.content");
                                            v4_14.updateView("", v5_15);
                                            v4_14.showMsgType(kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getStatus(), "1"));
                                            v0_2.addView(v4_14);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return;
        } else {
            java.util.Iterator v1_16 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
            boolean v2_16 = p24.getSendReason();
            if (!v2_16) {
                v2_16 = "发送失败";
            }
            v1_16.updateView("", v2_16);
            v0_2.addView(v1_16);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.AutoReplyHistoryEntity) p2));
        return;
    }
}
