package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class AiWxChatAutoFriendVerificationAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static AiWxChatAutoFriendVerificationAdapter()
    {
        return;
    }

    public AiWxChatAutoFriendVerificationAdapter()
    {
        super(2131559550, 0, 2, 0);
        return;
    }

    private final String millisToDateTimeString(String p5)
    {
        String v0_2;
        String v0_6 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
        String v1_6 = new java.text.SimpleDateFormat("MM/dd HH:mm", java.util.Locale.getDefault());
        String v0_1 = v0_6.parse(p5);
        if (v0_1 == null) {
            v0_2 = p5;
        } else {
            v0_2 = v1_6.format(v0_1);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "{\n            // 输入格式：yy…串\n            }\n        }");
        return v0_2;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.common.net.entity.FriendVerificationTemplateModel p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        p9.setText(2131366034, this.millisToDateTimeString(p10.getCreateTime()));
        com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_1 = p10.getThirdFriendNameOrigin();
        if (android.text.TextUtils.isEmpty(v0_1)) {
            v0_1 = p10.getThirdFriendName();
        }
        com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_34;
        String v1_19;
        if (p10.getFriendType() != 2) {
            v1_19 = new StringBuilder();
            v1_19.append("[");
            v1_19.append(v0_1);
            v0_34 = "]通过了我的微信好友申请";
        } else {
            v1_19 = new StringBuilder();
            v1_19.append("通过[");
            v1_19.append(v0_1);
            v0_34 = "]的微信好友申请";
        }
        v1_19.append(v0_34);
        com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_2 = v1_19.toString();
        if (p10.getRemark().length() > 0) {
            String v1_28 = p10.getThirdFriendName();
            int v3_2 = new StringBuilder();
            v3_2.append(v0_2);
            v3_2.append("，并修改备注为[");
            v3_2.append(v1_28);
            v3_2.append("]");
            v0_2 = v3_2.toString();
        }
        if (p10.getLabel().length() > 0) {
            String v1_31 = p10.getLabel();
            int v3_4 = new StringBuilder();
            v3_4.append(v0_2);
            v3_4.append("，设置标签为[");
            v3_4.append(v1_31);
            v3_4.append("]");
            v0_2 = v3_4.toString();
        }
        android.content.Context v2_0 = 0;
        if ((p10.getWecoms() != null) && (!p10.getWecoms().isEmpty())) {
            String v1_0;
            String v1_38 = ((com.yunke.common.net.WecomModel) p10.getWecoms().get(0));
            if (v1_38.getStatus() != 1) {
                String v4_5 = v1_38.getNickname();
                String v1_39 = v1_38.getCompanyName();
                StringBuilder v7_3 = new StringBuilder();
                v7_3.append("，给");
                v7_3.append(v4_5);
                v7_3.append("（");
                v7_3.append(v1_39);
                v7_3.append("）推送名片失败");
                v1_0 = v7_3.toString();
            } else {
                String v4_0 = v1_38.getNickname();
                String v1_1 = v1_38.getCompanyName();
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append("，给");
                v7_1.append(v4_0);
                v7_1.append("（");
                v7_1.append(v1_1);
                v7_1.append("）推送名片成功");
                v1_0 = v7_1.toString();
            }
            String v4_2 = new StringBuilder();
            v4_2.append(v0_2);
            v4_2.append(v1_0);
            v0_2 = v4_2.toString();
        }
        p9.setText(2131365595, v0_2);
        if ((p10.getContents() != null) && (!p10.getContents().isEmpty())) {
            v2_0 = 1;
        }
        p9.setGone(2131364611, (v2_0 ^ 1));
        android.widget.LinearLayout v9_2 = ((android.widget.LinearLayout) p9.getView(2131364175));
        com.yunke.util.j.a("model=======", String.valueOf(p10.getContents()));
        v9_2.removeAllViews();
        java.util.Iterator v10_2 = p10.getContents().iterator();
        while (v10_2.hasNext()) {
            com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_12 = ((com.yunke.common.net.entity.ContentModel) v10_2.next());
            String v1_7 = v0_12.getType();
            android.content.Context v2_1 = v1_7.hashCode();
            if (v2_1 == 1568) {
                if (v1_7.equals("11")) {
                    String v1_10 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                    v1_10.updateView("", v0_12.getContent());
                    v9_2.addView(v1_10);
                }
            } else {
                switch (v2_1) {
                    case 49:
                        if (v1_7.equals("1")) {
                            String v1_24 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                            v1_24.updateView("", v0_12.getContent());
                            v9_2.addView(v1_24);
                        }
                        break;
                    case 50:
                        if (v1_7.equals("2")) {
                            com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_32 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                            v0_32.updateView("", "图片内容，已微信实际发送为准");
                            v9_2.addView(v0_32);
                        }
                        break;
                    case 51:
                        if (v1_7.equals("3")) {
                            com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_28 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                            v0_28.updateView("", "视频内容，已微信实际发送为准");
                            v9_2.addView(v0_28);
                        }
                        break;
                    case 52:
                        if (v1_7.equals("4")) {
                        }
                        break;
                    case 53:
                        if (v1_7.equals("5")) {
                        }
                        break;
                    case 54:
                        if (v1_7.equals("6")) {
                            com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_17 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                            v0_17.updateView("", "语音内容，已微信实际发送为准");
                            v9_2.addView(v0_17);
                        }
                        break;
                    default:
                }
                com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView v0_24 = new com.yunke.helper.ui.materialHome.view.MaterialNewsTextRightGroupView(this.getContext());
                v0_24.updateView("", "文件内容，已微信实际发送为准");
                v9_2.addView(v0_24);
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.FriendVerificationTemplateModel) p2));
        return;
    }
}
