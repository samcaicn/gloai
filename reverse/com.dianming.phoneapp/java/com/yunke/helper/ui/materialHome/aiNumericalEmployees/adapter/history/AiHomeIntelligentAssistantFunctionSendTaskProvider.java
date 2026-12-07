package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history;
public final class AiHomeIntelligentAssistantFunctionSendTaskProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiHomeIntelligentAssistantFunctionSendTaskProvider()
    {
        return;
    }

    public AiHomeIntelligentAssistantFunctionSendTaskProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p25, com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p26)
    {
        int v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "item");
        String v1_18 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        int v3_0 = v1_18.m(p26.getCreateTime());
        int v4_0 = v1_18.e();
        int v6 = 0;
        if (v3_0 == 0) {
            v4_1 = 1;
        } else {
            int v8_1 = v3_0.get(1);
            if (v8_1 != v4_0) {
                v4_1 = 0;
            } else {
                v4_1 = 1;
            }
            String v9_0 = v1_18.i(v3_0);
            String v10_0 = v1_18.f(v3_0);
            String v1_11 = v1_18.g(v3_0);
            p25.setText(2131366084, String.valueOf(v8_1));
            int v3_19 = new StringBuilder();
            v3_19.append(v9_0);
            v3_19.append("月");
            p25.setText(2131366083, v3_19.toString());
            p25.setText(2131366082, v10_0);
            p25.setText(2131366038, v1_11);
        }
        p25.setGone(2131366084, v4_1);
        if (!android.text.TextUtils.isEmpty(p26.getContent())) {
            String v1_17 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(p26.getContent(), com.yunke.common.net.entity.TaskEntity));
            if (v1_17 != null) {
                int v3_26;
                int v4_3 = "";
                if (!android.text.TextUtils.isEmpty(p26.getThirdUserName())) {
                    v3_26 = p26.getThirdUserName();
                } else {
                    v3_26 = "";
                }
                String v5_8 = v1_17.getIsCondition();
                Object v11_2 = "小红书";
                int v12_2 = "发布了作品";
                if (v5_8 != null) {
                    switch (v5_8.hashCode()) {
                        case 49:
                            if (v5_8.equals("1")) {
                                v12_2 = "发布了笔记";
                            }
                            break;
                        case 50:
                            if (v5_8.equals("2")) {
                                v11_2 = "抖音";
                            }
                            break;
                        case 51:
                            if (v5_8.equals("3")) {
                                v11_2 = "微信视频号";
                            }
                            break;
                        default:
                    }
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual("publish_wx_moments", p26.getType())) {
                    v11_2 = "微信";
                    v12_2 = "发布了朋友圈";
                }
                int v2_5;
                int v2_0 = new StringBuilder();
                v2_0.append("数智员工在<font color=\'#1677FF\'>");
                v2_0.append(v3_26);
                v2_0.append(v11_2);
                v2_0.append("</font>");
                v2_0.append(v12_2);
                p25.setText(2131365856, android.text.Html.fromHtml(v2_0.toString(), 0));
                if (android.text.TextUtils.isEmpty(v1_17.getTaskName())) {
                    v2_5 = v1_17.getTitle();
                } else {
                    v2_5 = v1_17.getTaskName();
                }
                if (v2_5 == 0) {
                    v2_5 = "";
                }
                int v3_13;
                int v12_0;
                String v5_5;
                p25.setText(2131365849, v2_5);
                int v2_8 = ((android.widget.TextView) p25.getView(2131365847));
                int v3_4 = com.yunke.helper.ui.materialHome.TaskTypeUtil.a;
                if (v3_4.o(v1_17)) {
                    v5_5 = "";
                    v12_0 = "";
                    v3_13 = 0;
                } else {
                    if ((!v3_4.n(v1_17)) && ((v1_17.getMaterial() == null) || (v1_17.getMaterial().getMsgs().size() <= 0))) {
                        if (v1_17.getType() != 2) {
                            int v3_11 = v1_17.getVideoUrl();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_11, "mEntity.videoUrl");
                            v12_0 = v3_11;
                            v5_5 = "";
                        } else {
                            int v3_12 = v1_17.getPics();
                            if (v3_12 == 0) {
                            } else {
                                v5_5 = v3_12.get(0);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "it[0]");
                                v3_13 = v3_12.size();
                                v12_0 = "";
                            }
                        }
                    } else {
                        int v3_15 = v1_17.getMaterial().getMsgs();
                        if (v3_15 == 0) {
                        } else {
                            int v3_16 = v3_15.iterator();
                            String v5_6 = "";
                            Object v11_0 = "";
                            v12_0 = "";
                            int v4_2 = 0;
                            while (v3_16.hasNext()) {
                                com.yunke.common.net.entity.MaterialMsgsEntity v13_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v3_16.next());
                                boolean v14_0 = v13_2.getType();
                                if (v14_0) {
                                    switch (v14_0.hashCode()) {
                                        case 49:
                                            if ((v14_0.equals("1")) && (android.text.TextUtils.isEmpty(v5_6))) {
                                                v5_6 = v13_2.getContent();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "items.content");
                                            }
                                            break;
                                        case 50:
                                            if (v14_0.equals("2")) {
                                                int v7_8 = v13_2.getPics();
                                                if (v7_8 != 0) {
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "pics");
                                                    int v4_6 = v7_8.get(0);
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "itemTwo[0]");
                                                    v11_0 = v4_6;
                                                    v4_2 = v7_8.size();
                                                }
                                            }
                                            break;
                                        case 51:
                                            if (v14_0.equals("3")) {
                                                int v7_6 = v13_2.getFirstVideoUrl();
                                                if (v7_6 != 0) {
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "firstVideoUrl");
                                                    v12_0 = v7_6;
                                                }
                                            }
                                            break;
                                        case 52:
                                        default:
                                            break;
                                        case 53:
                                            if ((v14_0.equals("5")) && (android.text.TextUtils.isEmpty(v5_6))) {
                                                v5_6 = v13_2.getContent();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "items.content");
                                            }
                                            break;
                                    }
                                }
                            }
                            v3_13 = v4_2;
                            v4_3 = v5_6;
                            v5_5 = v11_0;
                        }
                    }
                }
                if (android.text.TextUtils.isEmpty(v4_3)) {
                    v4_3 = v1_17.getContent();
                }
                v2_8.setText(v4_3);
                String v1_2 = ((CharSequence) v5_5);
                if (android.text.TextUtils.isEmpty(v1_2)) {
                    if (!android.text.TextUtils.isEmpty(v12_0)) {
                        com.yunke.common.util.GlideUtils.a.B(this.getContext(), v12_0, ((android.widget.ImageView) p25.getView(2131363744)), 1082130432);
                    }
                } else {
                    com.yunke.common.util.GlideUtils.z(com.yunke.common.util.GlideUtils.a, this.getContext(), ((String) v5_5), ((android.widget.ImageView) p25.getView(2131363744)), 1082130432, 0, 16, 0);
                }
                if ((!android.text.TextUtils.isEmpty(v1_2)) || (!android.text.TextUtils.isEmpty(v12_0))) {
                    String v1_5 = 0;
                } else {
                    v1_5 = 1;
                }
                p25.setGone(2131363744, v1_5);
                if (v3_13 == 0) {
                    v6 = 1;
                }
                p25.setGone(2131364608, v6);
                p25.setGone(2131363826, android.text.TextUtils.isEmpty(v12_0));
                String v1_9 = new StringBuilder();
                v1_9.append("共");
                v1_9.append(v3_13);
                v1_9.append("张图片");
                p25.setText(2131365643, v1_9.toString());
                return;
            }
        }
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) p2));
        return;
    }

    public int getItemViewType()
    {
        return 4;
    }

    public int getLayoutId()
    {
        return 2131559531;
    }
}
