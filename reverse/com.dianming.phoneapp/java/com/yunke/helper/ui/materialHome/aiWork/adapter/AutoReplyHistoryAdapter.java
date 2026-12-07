package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class AutoReplyHistoryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AutoReplyHistoryAdapter()
    {
        return;
    }

    public AutoReplyHistoryAdapter()
    {
        super(2131559560, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p26, com.yunke.common.net.entity.AutoReplyHistoryEntity p27)
    {
        java.util.Iterator v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "item");
        if (!p27.isXHSType()) {
            if (!p27.isTiktokType()) {
                v1_2 = "进入对话";
            } else {
                v1_2 = "抖音进入对话";
            }
        } else {
            v1_2 = "小红书进入对话";
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p27.getSource(), "4")) {
            p26.setText(2131365207, p27.getContent());
            p26.setText(2131365247, p27.getCreateTime());
        } else {
            String v3_23 = new java.util.ArrayList();
            String v8_8 = p27.getExactKeywords();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_8, "item.exactKeywords");
            if (v8_8.length() > 0) {
                int v10_4 = p27.getExactKeywords();
                if (v10_4 != 0) {
                    String v8_10 = kotlin.text.StringsKt.split$default(v10_4, new String[] {","}), 0, 0, 6, 0);
                    if (v8_10 != null) {
                        v3_23.addAll(v8_10);
                    }
                }
            }
            String v8_11 = p27.getFuzzyKeywords();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_11, "item.fuzzyKeywords");
            if (v8_11.length() > 0) {
                int v10_6 = p27.getFuzzyKeywords();
                if (v10_6 != 0) {
                    String v8_13 = kotlin.text.StringsKt.split$default(v10_6, new String[] {","}), 0, 0, 6, 0);
                    if (v8_13 != null) {
                        v3_23.addAll(v8_13);
                    }
                }
            }
            if (!v3_23.isEmpty()) {
                if (v3_23.size() > 4) {
                    v3_23 = v3_23.subList(0, 4);
                }
                String v3_24 = kotlin.collections.CollectionsKt.joinToString$default(v3_23, "、", 0, 0, 0, 0, 0, 62, 0);
                String v8_16 = p27.getMsgCount();
                int v10_10 = new StringBuilder();
                v10_10.append("共");
                v10_10.append(v8_16);
                v10_10.append("条消息，命中关键词");
                v10_10.append(v3_24);
                v10_10.append("，具体消息内容以实际聊天页面为主。");
                String v8_2 = v10_10.toString();
                String v9_1 = new android.text.SpannableString(v8_2);
                String v20 = v3_24;
                String v3_0 = kotlin.text.StringsKt.indexOf$default(v8_2, v20, 0, 0, 6, 0);
                if (v3_0 >= null) {
                    v9_1.setSpan(new android.text.style.ForegroundColorSpan(androidx.core.content.ContextCompat.getColor(this.getContext(), 2131099735)), v3_0, (v20.length() + v3_0), 33);
                }
                p26.setText(2131365207, v9_1);
            } else {
                String v3_1 = p27.getMsgCount();
                String v8_6 = new StringBuilder();
                v8_6.append("共");
                v8_6.append(v3_1);
                v8_6.append("条消息，具体消息内容以实际聊天页面为主。");
                p26.setText(2131365207, v8_6.toString());
            }
            p26.setText(2131365247, com.yunke.common.utils.e.I(p27.getCreateTime(), "yyyy-MM-dd HH:mm"));
        }
        p26.setText(2131365659, v1_2);
        p26.setText(2131365770, p27.getNickName());
        android.widget.LinearLayout v0_2 = ((android.widget.LinearLayout) p26.getView(2131363967));
        v0_2.removeAllViews();
        if ((p27.getMsgs() != null) && (p27.getMsgs().size() > 0)) {
            java.util.Iterator v1_8 = p27.getMsgs();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "item.msgs");
            java.util.Iterator v1_9 = v1_8.iterator();
            while (v1_9.hasNext()) {
                String v3_12 = ((com.yunke.common.net.entity.AutoReplyMsgsEntity) v1_9.next());
                if (kotlin.jvm.internal.Intrinsics.areEqual(p27.getSource(), "4")) {
                    com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v5_2 = v3_12.getType();
                    String v8_7 = "";
                    if (v5_2 == 1) {
                        com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v5_4 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                        String v3_14 = v3_12.getContent();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_14, "msgs.content");
                        v5_4.updateView("", v3_14);
                        v0_2.addView(v5_4);
                    } else {
                        if (v5_2 == 2) {
                            com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v5_7 = new com.yunke.helper.ui.materialHome.view.MaterialNewsPicRightGroupView(this.getContext(), 0, 2, 0);
                            String v3_15 = v3_12.getContent();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_15, "msgs.content");
                            v5_7.updateView("", v3_15);
                            v0_2.addView(v5_7);
                        } else {
                            if (v5_2 == 3) {
                                com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v5_9 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVideoRightGroupView(this.getContext(), 0, 2, 0);
                                String v3_16 = v3_12.getContent();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_16, "msgs.content");
                                v5_9.updateView("", v3_16);
                                v0_2.addView(v5_9);
                            } else {
                                if (v5_2 == 5) {
                                    com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v5_11 = new com.yunke.helper.ui.materialHome.view.MaterialNewsFileRightGroupView(this.getContext());
                                    String v11_8 = v3_12.getContent();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_8, "msgs.content");
                                    if (!kotlin.text.StringsKt.contains$default(v11_8, "http", 0, 2, 0)) {
                                        String v3_17 = v3_12.getContent();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_17, "msgs.content");
                                        v5_11.setFileView(v3_17);
                                    } else {
                                        String v6_6 = v3_12.getContent();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "msgs.content");
                                        String v3_18 = v3_12.getDesc();
                                        if (v3_18 != null) {
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_18, "msgs.desc ?: \"\"");
                                            v8_7 = v3_18;
                                        }
                                        v5_11.setNetworkFiles(v6_6, v8_7);
                                    }
                                    v0_2.addView(v5_11);
                                } else {
                                    if (v5_2 == 6) {
                                        com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v5_13 = new com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView(this.getContext());
                                        String v3_20 = v3_12.getDesc();
                                        if (v3_20 != null) {
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_20, "msgs.desc ?: \"\"");
                                            v8_7 = v3_20;
                                        }
                                        v5_13.setVoiceView(v8_7);
                                        v0_2.addView(v5_13);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    com.yunke.helper.ui.materialHome.view.MaterialNewsVoiceRightGroupView v5_15 = new com.yunke.helper.ui.materialHome.aiWork.view.ReplyContentView(this.getContext());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "msgs");
                    v5_15.setData(v3_12);
                    v0_2.addView(v5_15);
                }
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.AutoReplyHistoryEntity) p2));
        return;
    }
}
