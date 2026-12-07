package com.yunke.helper.ui.newMain.aiHosting.model;
public final class HostingLogModelsKt {
    private static final com.google.gson.Gson gson;

    static HostingLogModelsKt()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.gson = new com.google.gson.Gson();
        return;
    }

    private static final java.util.List autoGreetingRows(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p38, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p39)
    {
        if (p38.getContent().length() != 0) {
            try {
                java.util.List v0_3 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.FriendVerificationTemplateModel) com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.gson.fromJson(p38.getContent(), com.yunke.common.net.entity.FriendVerificationTemplateModel)));
            } catch (java.util.List v0_4) {
                v0_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
            }
            if (kotlin.Result.isFailure-impl(v0_3)) {
                v0_3 = 0;
            }
            java.util.List v0_11 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v0_3);
            if (v0_11 != null) {
                String v1_8;
                String v1_6 = v0_11.getContents();
                if ((v1_6 != null) && (!v1_6.isEmpty())) {
                    v1_8 = 0;
                } else {
                    v1_8 = 1;
                }
                String v4 = v0_11.getThirdFriendNameOrigin();
                if ((v4 == null) || (v4.length() == 0)) {
                    v4 = v0_11.getThirdFriendName();
                }
                String v5_4;
                String v5_1 = v0_11.getRemark();
                if ((v5_1 != null) && (v5_1.length() != 0)) {
                    String v5_3 = v0_11.getThirdFriendName();
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v7_2 = new StringBuilder();
                    v7_2.append("，并修改备注为");
                    v7_2.append(v5_3);
                    v5_4 = v7_2.toString();
                } else {
                    v5_4 = "";
                }
                com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v7_6;
                com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v7_3 = v0_11.getLabel();
                if ((v7_3 != null) && (v7_3.length() != 0)) {
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v7_5 = v0_11.getLabel();
                    int v8_7 = new StringBuilder();
                    v8_7.append("，设置标签为");
                    v8_7.append(v7_5);
                    v7_6 = v8_7.toString();
                } else {
                    v7_6 = "";
                }
                String v2_1;
                int v8_8 = v0_11.getWecoms();
                if ((v8_8 != 0) && (!v8_8.isEmpty())) {
                    StringBuilder v3_8 = ((com.yunke.common.net.WecomModel) v0_11.getWecoms().get(0));
                    if (v3_8.getStatus() != 1) {
                        String v2_8 = v3_8.getNickname();
                        StringBuilder v3_9 = v3_8.getCompanyName();
                        int v8_13 = new StringBuilder();
                        v8_13.append("，给");
                        v8_13.append(v2_8);
                        v8_13.append("（");
                        v8_13.append(v3_9);
                        v8_13.append("）推送名片失败");
                        v2_1 = v8_13.toString();
                    } else {
                        String v2_2 = v3_8.getNickname();
                        StringBuilder v3_0 = v3_8.getCompanyName();
                        int v8_1 = new StringBuilder();
                        v8_1.append("，给");
                        v8_1.append(v2_2);
                        v8_1.append("（");
                        v8_1.append(v3_0);
                        v8_1.append("）推送名片成功");
                        v2_1 = v8_1.toString();
                    }
                } else {
                    v2_1 = "";
                }
                String v1_0;
                if (v1_8 != null) {
                    v1_0 = "";
                } else {
                    v1_0 = "，发送了打招呼消息";
                }
                String v1_2;
                if (v0_11.getFriendType() != 2) {
                    if (v4 == null) {
                        v4 = "";
                    }
                    StringBuilder v3_3 = new StringBuilder();
                    v3_3.append(v1_0);
                    v3_3.append(v5_4);
                    v3_3.append(v7_6);
                    v3_3.append(v2_1);
                    v1_2 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.span("数智员工对已通过微信申请的好友", v4, v3_3.toString());
                } else {
                    if (v4 == null) {
                        v4 = "";
                    }
                    StringBuilder v3_5 = new StringBuilder();
                    v3_5.append("好友申请进行了通过");
                    v3_5.append(v1_0);
                    v3_5.append(v5_4);
                    v3_5.append(v7_6);
                    v3_5.append(v2_1);
                    v1_2 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.span("数智员工对", v4, v3_5.toString());
                }
                String v28;
                java.util.List v18 = v1_2;
                String v1_4 = v0_11.getThirdFriendName();
                if (v1_4 != null) {
                    v28 = v1_4;
                } else {
                    v28 = "";
                }
                String v29 = p38.getThirdUserId();
                java.util.List v0_5 = v0_11.getContents();
                if (v0_5 == null) {
                    v0_5 = kotlin.collections.CollectionsKt.emptyList();
                }
                return kotlin.collections.CollectionsKt.listOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(p39, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v18, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.greetingMessageLines(v0_5), v28, v29, 0, 0, 0, 0, 0, 0, 264764415, 0));
            } else {
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel baseRow(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p39, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind p40, int p41)
    {
        String v15;
        String v13;
        String v11;
        String v10;
        String v14;
        String v12;
        String v0_0 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        String v1_4 = v0_0.m(p39.getCreateTime());
        String v2_2 = "";
        if (v1_4 == null) {
            v10 = "";
            v11 = "";
            v12 = "";
            v13 = "";
            v14 = "";
            v15 = "";
        } else {
            StringBuilder v3_0 = 1;
            int v4 = v1_4.get(1);
            if (v4 != v0_0.e()) {
                v3_0 = 0;
            }
            String v7_1;
            String v5_1 = v0_0.i(v1_4);
            String v6 = v0_0.f(v1_4);
            String v0_1 = v0_0.g(v1_4);
            String v1_2 = new StringBuilder();
            v1_2.append(v4);
            v1_2.append("-");
            v1_2.append(v5_1);
            v1_2.append("-");
            v1_2.append(v6);
            String v1_3 = v1_2.toString();
            if (v3_0 == null) {
                v7_1 = String.valueOf(v4);
            } else {
                v7_1 = "";
            }
            if (v3_0 == null) {
                String v2_1 = new StringBuilder();
                v2_1.append(v4);
                v2_1.append("年");
                v2_2 = v2_1.toString();
            }
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append(v2_2);
            v3_3.append(v5_1);
            v3_3.append("月");
            v3_3.append(v6);
            v3_3.append("日");
            v10 = v0_1;
            v11 = v1_3;
            v12 = v3_3.toString();
            v14 = v5_1;
            v15 = v6;
            v13 = v7_1;
        }
        String v0_2 = p39.getCreateTime();
        String v1_5 = p39.getType();
        String v2_7 = new StringBuilder();
        v2_7.append(v0_2);
        v2_7.append("|");
        v2_7.append(v1_5);
        v2_7.append("|");
        v2_7.append(p41);
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel(v2_7.toString(), v10, v11, v12, v13, v14, v15, p40, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435200, 0);
    }

    private static final String contentPublishContentText(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p8)
    {
        String v8_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishEntity(p8);
        if (v8_1 != null) {
            String v4;
            int v2 = 0;
            if (com.yunke.helper.ui.materialHome.TaskTypeUtil.a.o(v8_1)) {
                v4 = "";
            } else {
                java.util.Iterator v1_0 = v8_1.getMaterial();
                if (v1_0 == null) {
                } else {
                    java.util.Iterator v1_1 = v1_0.getMsgs();
                    if (v1_1 == null) {
                    } else {
                        java.util.Iterator v1_2 = v1_1.iterator();
                        v4 = "";
                        while (v1_2.hasNext()) {
                            int v6_1;
                            String v5_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_2.next());
                            int v6_0 = v5_2.getType();
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_0, "1")) {
                                v6_1 = kotlin.jvm.internal.Intrinsics.areEqual(v6_0, "5");
                            } else {
                                v6_1 = 1;
                            }
                            if (v6_1 != 0) {
                                int v6_3;
                                if (v4.length() != 0) {
                                    v6_3 = 0;
                                } else {
                                    v6_3 = 1;
                                }
                                if (v6_3 != 0) {
                                    v4 = v5_2.getContent();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "items.content");
                                }
                            }
                        }
                    }
                }
            }
            if (v4.length() == 0) {
                v2 = 1;
            }
            if (v2 == 0) {
                return v4;
            } else {
                String v8_2 = v8_1.getContent();
                if (v8_2 != null) {
                    return v8_2;
                } else {
                    return "";
                }
            }
        } else {
            return "";
        }
    }

    private static final com.yunke.common.net.entity.TaskEntity contentPublishEntity(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p3)
    {
        com.yunke.common.net.entity.TaskEntity v1_0 = 0;
        if (p3.getContent().length() != 0) {
            try {
                Object v3_3 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(p3.getContent(), com.yunke.common.net.entity.TaskEntity)));
            } catch (Object v3_4) {
                v3_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_4));
            }
            if (!kotlin.Result.isFailure-impl(v3_3)) {
                v1_0 = v3_3;
            }
            return ((com.yunke.common.net.entity.TaskEntity) v1_0);
        } else {
            return 0;
        }
    }

    private static final int contentPublishImageCount(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p4)
    {
        int v4_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishEntity(p4);
        if (v4_1 != 0) {
            com.yunke.common.net.entity.MaterialMsgsEntity v1_7 = com.yunke.helper.ui.materialHome.TaskTypeUtil.a;
            if (!v1_7.o(v4_1)) {
                if (!v1_7.n(v4_1)) {
                    if (v4_1.getMaterial() != null) {
                        com.yunke.common.net.entity.MaterialMsgsEntity v1_2 = v4_1.getMaterial().getMsgs();
                        if ((v1_2 != null) && (!v1_2.isEmpty())) {
                            int v4_3 = v4_1.getMaterial().getMsgs();
                            if (v4_3 != 0) {
                                int v4_4 = v4_3.iterator();
                                while (v4_4.hasNext()) {
                                    com.yunke.common.net.entity.MaterialMsgsEntity v1_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v4_4.next());
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v1_6.getType(), "2")) {
                                        int v4_5 = v1_6.getPics();
                                        if (v4_5 == 0) {
                                            break;
                                        }
                                        return v4_5.size();
                                    }
                                }
                            }
                            return 0;
                        }
                    }
                    if (v4_1.getType() == 2) {
                        int v4_7 = v4_1.getPics();
                        if (v4_7 != 0) {
                            return v4_7.size();
                        }
                    }
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private static final String contentPublishImageUrl(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p0)
    {
        return ((String) com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishMedia(p0).getFirst());
    }

    private static final kotlin.Pair contentPublishMedia(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p7)
    {
        boolean v7_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishEntity(p7);
        String v0 = "";
        if (v7_1) {
            boolean v7_5;
            String v1_5 = com.yunke.helper.ui.materialHome.TaskTypeUtil.a;
            if (v1_5.o(v7_1)) {
                v7_5 = "";
            } else {
                if (!v1_5.n(v7_1)) {
                    if (v7_1.getMaterial() != null) {
                        String v1_2 = v7_1.getMaterial().getMsgs();
                        if ((v1_2 != null) && (!v1_2.isEmpty())) {
                            boolean v7_3 = v7_1.getMaterial().getMsgs();
                            if (!v7_3) {
                            } else {
                                boolean v7_4 = v7_3.iterator();
                                String v1_4 = "";
                                String v2_0 = "";
                                while (v7_4.hasNext()) {
                                    String v3_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_4.next());
                                    boolean v4_0 = v3_2.getType();
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, "2")) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v4_0, "3")) {
                                            String v3_3 = v3_2.getFirstVideoUrl();
                                            if (v3_3 != null) {
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "firstVideoUrl");
                                                v2_0 = v3_3;
                                            }
                                        }
                                    } else {
                                        String v3_4 = v3_2.getPics();
                                        if (v3_4 != null) {
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "pics");
                                            v1_4 = ((String) kotlin.collections.CollectionsKt.firstOrNull(v3_4));
                                            if (v1_4 == null) {
                                                v1_4 = "";
                                            }
                                        }
                                    }
                                }
                                v0 = v1_4;
                                v7_5 = v2_0;
                                return kotlin.TuplesKt.to(v0, v7_5);
                            }
                        }
                    }
                    if (v7_1.getType() != 2) {
                        v7_5 = v7_1.getVideoUrl();
                        if (!v7_5) {
                        }
                    } else {
                        boolean v7_8;
                        boolean v7_6 = v7_1.getPics();
                        if (!v7_6) {
                            v7_8 = "";
                        } else {
                            v7_8 = ((String) kotlin.collections.CollectionsKt.firstOrNull(v7_6));
                            if (!v7_8) {
                            }
                        }
                        v0 = v7_8;
                        v7_5 = "";
                    }
                    return kotlin.TuplesKt.to(v0, v7_5);
                }
            }
            return kotlin.TuplesKt.to(v0, v7_5);
        } else {
            return kotlin.TuplesKt.to("", "");
        }
    }

    private static final java.util.List contentPublishTitle(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p5)
    {
        String v0_0 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishEntity(p5);
        if (v0_0 != null) {
            String v1 = p5.getThirdUserName();
            String v0_6 = v0_0.getIsCondition();
            String v2 = "小红书";
            String v3 = "发布了作品";
            if (v0_6 != null) {
                switch (v0_6.hashCode()) {
                    case 49:
                        if (v0_6.equals("1")) {
                            v3 = "发布了笔记";
                        }
                        break;
                    case 50:
                        if (v0_6.equals("2")) {
                            v2 = "抖音";
                        }
                        break;
                    case 51:
                        if (v0_6.equals("3")) {
                            v2 = "微信视频号";
                        }
                        break;
                    default:
                }
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(p5.getType(), "publish_wx_moments")) {
                v2 = "微信";
                v3 = "发布了朋友圈";
            }
            java.util.List v5_4 = new StringBuilder();
            v5_4.append(v1);
            v5_4.append(v2);
            return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.span("数智员工在", v5_4.toString(), v3);
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final String contentPublishTitleText(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p2)
    {
        String v2_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishEntity(p2);
        if (v2_1 != null) {
            int v1_0 = v2_1.getTaskName();
            if ((v1_0 != 0) && (v1_0.length() != 0)) {
                String v2_2 = v2_1.getTaskName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "mEntity.taskName");
                return v2_2;
            } else {
                String v2_3 = v2_1.getTitle();
                if (v2_3 != null) {
                    return v2_3;
                } else {
                    return "";
                }
            }
        } else {
            return "";
        }
    }

    private static final String contentPublishVideoUrl(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p0)
    {
        return ((String) com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishMedia(p0).getSecond());
    }

    private static final java.util.List customerWakeupLines(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p5)
    {
        if (p5.getContent().length() != 0) {
            try {
                java.util.Iterator v5_3 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.gson.fromJson(p5.getContent(), com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity)));
            } catch (java.util.Iterator v5_4) {
                v5_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_4));
            }
            if (kotlin.Result.isFailure-impl(v5_3)) {
                v5_3 = 0;
            }
            java.util.Iterator v5_6 = ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) v5_3);
            if (v5_6 != null) {
                java.util.Iterator v5_7 = v5_6.getMsgList();
                java.util.ArrayList v0_4 = new java.util.ArrayList();
                java.util.Iterator v5_8 = v5_7.iterator();
                while (v5_8.hasNext()) {
                    String v2_3;
                    String v2_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v5_8.next());
                    String v3_0 = v2_2.getType();
                    if (v3_0 == null) {
                        v2_3 = 0;
                    } else {
                        switch (v3_0.hashCode()) {
                            case 49:
                                if (v3_0.equals("1")) {
                                    v2_3 = v2_2.getContent();
                                }
                                break;
                            case 50:
                                if (v3_0.equals("2")) {
                                    v2_3 = "图片内容，已微信实际发送为准";
                                }
                                break;
                            case 51:
                                if (v3_0.equals("3")) {
                                    v2_3 = "视频内容，已微信实际发送为准";
                                }
                                break;
                            case 52:
                            default:
                                break;
                            case 53:
                                if (v3_0.equals("5")) {
                                    v2_3 = v2_2.getFileName();
                                    if (v2_3 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "text.fileName ?: \"文件内容\"");
                                    } else {
                                        v2_3 = "文件内容";
                                    }
                                }
                                break;
                        }
                    }
                    if (v2_3 != null) {
                        v0_4.add(v2_3);
                    }
                }
                return v0_4;
            } else {
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final java.util.List customerWakeupTitle(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p9)
    {
        if (p9.getContent().length() != 0) {
            try {
                java.util.List v9_3 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.gson.fromJson(p9.getContent(), com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity)));
            } catch (java.util.List v9_4) {
                v9_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v9_4));
            }
            if (kotlin.Result.isFailure-impl(v9_3)) {
                v9_3 = 0;
            }
            java.util.List v9_6 = ((com.yunke.common.net.entity.AIWeChatFriendVerificationLocalityEntity) v9_3);
            if (v9_6 != null) {
                String v0_2 = v9_6.getLabel();
                com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v2_0 = "";
                if (v0_2 == null) {
                    v0_2 = "";
                }
                String v0_4 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.wakeupTimeText(v0_2);
                StringBuilder v3_1 = ((String) v0_4.component1());
                String v0_6 = ((String) v0_4.component2());
                com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v4_1 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan("数智员工对", 0, 2, 0);
                java.util.List v9_7 = v9_6.getFriendName();
                if (v9_7 != null) {
                    v2_0 = v9_7;
                }
                com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v5_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v2_0, 1);
                com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v2_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan("微信下，超过", 0, 2, 0);
                com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v8_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v3_1, 1);
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append(v0_6);
                v3_3.append("未回复的好友发送了客户唤醒消息");
                return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan[] {v4_1, v5_2, v2_2, v8_2, new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v3_3.toString(), 0, 2, 0)}));
            } else {
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel entityRow(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p32, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p33)
    {
        switch (com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt$WhenMappings.a[p33.R().ordinal()]) {
            case 4:
                return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(p33, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishTitle(p32), com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishTitleText(p32), com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishContentText(p32), com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishImageUrl(p32), com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishVideoUrl(p32), com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.contentPublishImageCount(p32), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268370943, 0);
            case 5:
                return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(p33, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.messageReplyTitle(p32), 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.messageReplyLine(p32), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268368895, 0);
            case 6:
                return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(p33, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.wechatGrowthTitle(p32), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.wechatGrowthBrowseLine(p32), 0, 201325567, 0);
            case 7:
                return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(p33, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.videoCommentTitle(p32), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.videoCommentActions(p32), com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.videoCommentLines(p32), com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.videoCommentText(p32), 0, 0, 0, 239074303, 0);
            case 8:
                com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v0_12;
                java.util.List v12_5 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.extensionGuestTitle(p32);
                int v27_6 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.extensionGuestAvatars(p32);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p32.getType(), "expansion_xhs")) {
                    v0_12 = "抖音";
                } else {
                    v0_12 = "小红书";
                }
                return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(p33, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v12_5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_6, 0, v0_12, 100662271, 0);
            case 9:
                return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(p33, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.customerWakeupTitle(p32), 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.customerWakeupLines(p32), 0, 0, 0, 0, 0, 0, 0, 0, 267910143, 0);
            case 10:
                return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(p33, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.socialMediaTitle(p32), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268434431, 0);
            default:
                return p33;
        }
    }

    private static final java.util.List extensionGuestAvatars(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p2)
    {
        if (p2.getContent().length() != 0) {
            try {
                java.util.List v2_3 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel) com.yunke.util.GsonUtils.a.a(p2.getContent(), com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel)));
            } catch (java.util.List v2_4) {
                v2_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_4));
            }
            if (kotlin.Result.isFailure-impl(v2_3)) {
                v2_3 = 0;
            }
            java.util.List v2_6 = ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionTKHistoryModel) v2_3);
            if (v2_6 != null) {
                java.util.List v2_7 = v2_6.getAvatars();
                if (v2_7 == null) {
                    v2_7 = kotlin.collections.CollectionsKt.emptyList();
                }
                return v2_7;
            } else {
                return kotlin.collections.CollectionsKt.emptyList();
            }
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final java.util.List extensionGuestTitle(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p3)
    {
        java.util.List v3_1;
        String v0_0 = p3.getNum();
        String v1_3 = p3.getThirdUserName();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getType(), "expansion_xhs")) {
            v3_1 = "抖音";
        } else {
            v3_1 = "小红书";
        }
        String v0_2;
        String v2_1 = new StringBuilder();
        v2_1.append(v1_3);
        v2_1.append(v3_1);
        java.util.List v3_2 = v2_1.toString();
        if (v0_0 != null) {
            String v1_1 = new StringBuilder();
            v1_1.append("拓展了");
            v1_1.append(v0_0);
            v1_1.append("位客户");
            v0_2 = v1_1.toString();
        } else {
            v0_2 = "执行了拓客，本次没有符合条件的客户";
        }
        return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.span("数智员工在", v3_2, v0_2);
    }

    private static final java.util.List greetingMessageLines(java.util.List p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            String v1_3;
            String v1_0 = ((com.yunke.common.net.entity.ContentModel) v5_1.next());
            boolean v2_0 = v1_0.getType();
            String v3_0 = v2_0.hashCode();
            if (v3_0 == 1568) {
                if (v2_0.equals("11")) {
                    v1_3 = v1_0.getContent();
                } else {
                    v1_3 = 0;
                }
            } else {
                switch (v3_0) {
                    case 49:
                        if (v2_0.equals("1")) {
                        }
                        break;
                    case 50:
                        if (v2_0.equals("2")) {
                            v1_3 = "图片内容，已微信实际发送为准";
                        }
                        break;
                    case 51:
                        if (v2_0.equals("3")) {
                            v1_3 = "视频内容，已微信实际发送为准";
                        }
                        break;
                    case 52:
                        if (v2_0.equals("4")) {
                        }
                        break;
                    case 53:
                        if (v2_0.equals("5")) {
                        }
                        break;
                    case 54:
                        if (v2_0.equals("6")) {
                            v1_3 = "语音内容，已微信实际发送为准";
                        }
                        break;
                    default:
                }
                v1_3 = "文件内容，已微信实际发送为准";
            }
            if (v1_3 != null) {
                v0_1.add(v1_3);
            }
        }
        return v0_1;
    }

    public static final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind hostingLogKindOf(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "type");
        switch (p1.hashCode()) {
            case -2044275130:
                if (p1.equals("moments_interaction")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.d;
                } else {
                }
            case -1816285702:
                if (p1.equals("message_reply_kuaishou")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b;
                } else {
                }
            case -1687302653:
                if (p1.equals("task_water_army_xhs")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.j;
                } else {
                }
            case -1413100249:
                if (p1.equals("message_reply_tiktok")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b;
                } else {
                }
            case -1331157165:
                if (p1.equals("message_reply_wechat")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b;
                } else {
                }
            case -1159509614:
                if (p1.equals("wxz_wx_video_interact")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.g;
                } else {
                }
            case -1019892097:
                if (p1.equals("message_reply_whatsapp")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b;
                } else {
                }
            case -863197006:
                if (p1.equals("profile_analysis")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.c;
                } else {
                }
            case -538411658:
                if (p1.equals("message_reply_tiktok_international")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b;
                } else {
                }
            case -332761416:
                if (p1.equals("message_reply_ajkm")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b;
                } else {
                }
            case -287806858:
                if (p1.equals("message_reply_xhs")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b;
                } else {
                }
            case -162298535:
                if (p1.equals("wxz_tiktok_video_interact")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.g;
                } else {
                }
            case -51130247:
                if (p1.equals("auto_greet")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.e;
                } else {
                }
            case 146575037:
                if (p1.equals("wxyh_browse_channel")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.f;
                } else {
                }
            case 185490554:
                if (p1.equals("expansion_tiktok")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.h;
                } else {
                }
            case 277678805:
                if (p1.equals("publish_wx_channel")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.a;
                } else {
                }
            case 421822717:
                if (p1.equals("task_water_army_gongzhonghao")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.j;
                } else {
                }
            case 500934750:
                if (p1.equals("publish_xhs_note")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.a;
                } else {
                }
            case 642895917:
                if (p1.equals("wxyh_browse_moments")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.f;
                } else {
                }
            case 773999685:
                if (p1.equals("publish_wx_moments")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.a;
                } else {
                }
            case 960547027:
                if (p1.equals("message_reply_qw")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b;
                } else {
                }
            case 1045915092:
                if (p1.equals("wxyh_send_tag_msg")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.f;
                } else {
                }
            case 1048269827:
                if (p1.equals("expansion_xhs")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.h;
                } else {
                }
            case 1185292445:
                if (p1.equals("task_water_army_dazhong")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.j;
                } else {
                }
            case 1303492488:
                if (p1.equals("task_water_army_bilibili")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.j;
                } else {
                }
            case 1305393158:
                if (p1.equals("publish_tiktok_work")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.a;
                } else {
                }
            case 1632652992:
                if (p1.equals("customer_wakeup")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.i;
                } else {
                }
            case 1750180474:
                if (p1.equals("task_water_army_tiktok")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.j;
                } else {
                }
            case 1832123558:
                if (p1.equals("task_water_army_wechat")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.j;
                } else {
                }
            case 1965069455:
                if (p1.equals("message_reply_wechat_video")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b;
                } else {
                }
            case 2120423932:
                if (p1.equals("wxz_xhs_video_interact")) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.g;
                } else {
                }
            default:
        }
        return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.k;
    }

    public static final java.util.List hostingLogRowsOf(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "entity");
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p3.getType(), "task_qw_send_customer")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getType(), "task_qw_send_customer_group"))) {
            int v0_3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.hostingLogKindOf(p3.getType());
            com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v1_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.baseRow(p3, v0_3, p4);
            int v0_5 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt$WhenMappings.a[v0_3.ordinal()];
            if (v0_5 == 1) {
                return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.imageAnalysisRows(p3, p4);
            } else {
                if (v0_5 == 2) {
                    return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.momentRows(p3, p4);
                } else {
                    if (v0_5 == 3) {
                        return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.autoGreetingRows(p3, v1_1);
                    } else {
                        return kotlin.collections.CollectionsKt.listOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.entityRow(p3, v1_1));
                    }
                }
            }
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final java.util.List imageAnalysisRows(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p45, int p46)
    {
        if (p45.getContent().length() != 0) {
            try {
                java.util.List v0_7 = kotlin.Result.constructor-impl(((java.util.List) com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.gson.fromJson(p45.getContent(), new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt$imageAnalysisRows$list$1$1().getType())));
            } catch (java.util.List v0_11) {
                v0_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_11));
            }
            if (kotlin.Result.isFailure-impl(v0_7)) {
                v0_7 = 0;
            }
            java.util.List v0_8 = ((java.util.List) v0_7);
            if (v0_8 == null) {
                v0_8 = kotlin.collections.CollectionsKt.emptyList();
            }
            if (!v0_8.isEmpty()) {
                java.util.ArrayList v3_4 = new java.util.ArrayList();
                java.util.Iterator v6_1 = v0_8.iterator();
                int v8_1 = 0;
                while (v6_1.hasNext()) {
                    com.yunke.common.net.entity.CustomerProfileInfoEntity v9_2 = v6_1.next();
                    int v10_1 = (v8_1 + 1);
                    if (v8_1 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    int v23_1;
                    com.yunke.common.net.entity.CustomerProfileInfoEntity v9_3 = ((com.yunke.common.net.entity.CustomerProfileInfoEntity) v9_2);
                    if ((v8_1 != (v0_8.size() - 1)) || (!p45.isMore())) {
                        v23_1 = 0;
                    } else {
                        v23_1 = 1;
                    }
                    String v11_7;
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v13_3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.baseRow(p45, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.c, ((p46 * 100) + v8_1));
                    if (p45.getTarget().length() != 0) {
                        v11_7 = p45.getTarget();
                    } else {
                        v11_7 = v9_3.getCusWxLabel();
                        if (v11_7 != null) {
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_7, "customer.cusWxLabel ?: \"\"");
                        } else {
                            v11_7 = "";
                        }
                    }
                    int v22_1;
                    int v17_3 = v8_1;
                    StringBuilder v7_4 = (p45.getDuration() / ((long) 60));
                    String v4_11 = v9_3.getCusWxNickName();
                    int v15_0 = v9_3.getCusWxRegion();
                    int v30_2 = String.valueOf(v9_3.getId());
                    if (v17_3 != 0) {
                        v22_1 = 0;
                    } else {
                        v22_1 = 1;
                    }
                    int v25_0;
                    StringBuilder v12_3 = new StringBuilder();
                    java.util.List v44 = v0_8;
                    v12_3.append("标签发起了画像分析，用时");
                    v12_3.append(v7_4);
                    v12_3.append("分钟");
                    java.util.List v0_3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.span("数智员工对", v11_7, v12_3.toString());
                    String v35_0 = p45.getThirdUserId();
                    if (v4_11 != null) {
                        v25_0 = v4_11;
                    } else {
                        v25_0 = "";
                    }
                    if ((v15_0 == 0) || (v15_0.length() == 0)) {
                        v15_0 = 0;
                    }
                    if (v15_0 == 0) {
                        v15_0 = "未知地区";
                    }
                    String v4_6;
                    int v26_0 = v15_0;
                    String v4_4 = Integer.valueOf(v9_3.getProfileNum());
                    StringBuilder v7_1 = new StringBuilder();
                    v7_1.append("画像历史分析-");
                    v7_1.append(v4_4);
                    v7_1.append("次");
                    int v27_0 = v7_1.toString();
                    int v15_1 = v9_3.getCusWxLabel();
                    if (v15_1 == 0) {
                        v4_6 = 0;
                    } else {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_1, "cusWxLabel");
                        v4_6 = kotlin.text.StringsKt.replace$default(v15_1, "，", "；", 0, 4, 0);
                    }
                    int v28_0;
                    if (v4_6 != null) {
                        v28_0 = v4_6;
                    } else {
                        v28_0 = "";
                    }
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile v31_0 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfile;
                    v31_0(v25_0, v26_0, v27_0, v28_0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.profileResults(v9_3.getCusWxProfile()), v30_2);
                    v3_4.add(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(v13_3, 0, 0, 0, 0, 0, 0, 0, 0, v22_1, v23_1, v0_3, 0, 0, 0, 0, 0, 0, v31_0, 0, 0, 0, v35_0, 0, 0, 0, 0, 0, 0, 266205439, 0));
                    if (v23_1 != 0) {
                        break;
                    }
                    v8_1 = v10_1;
                    v0_8 = v44;
                }
                return v3_4;
            } else {
                return kotlin.collections.CollectionsKt.listOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.baseRow(p45, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.c, p46), 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.span("数智员工对", p45.getTarget(), "标签执行了客户画像分析，本次没有可分析内容"), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268433663, 0));
            }
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final java.util.List linePair(String p4, String p5)
    {
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan[] {new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(p4, 1), new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(p5, 0, 2, 0)}));
    }

    private static final com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity messageReplyEntity(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p3)
    {
        com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity v1_0 = 0;
        if (p3.getContent().length() != 0) {
            try {
                Object v3_3 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity) com.yunke.util.GsonUtils.a.a(p3.getContent(), com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity)));
            } catch (Object v3_4) {
                v3_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_4));
            }
            if (!kotlin.Result.isFailure-impl(v3_3)) {
                v1_0 = v3_3;
            }
            return ((com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity) v1_0);
        } else {
            return 0;
        }
    }

    private static final String messageReplyLine(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p3)
    {
        String v3_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.messageReplyEntity(p3);
        String v0_0 = "";
        if (v3_1 != null) {
            String v1_0 = v3_1.getReply();
            if (v1_0.length() == 0) {
                v1_0 = v3_1.getText();
            }
            if (v1_0.length() != 0) {
                try {
                    String v3_7 = kotlin.Result.constructor-impl(((java.util.List) com.blankj.utilcode.util.k0.i(v1_0, com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent))));
                } catch (String v3_8) {
                    v3_7 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_8));
                }
                String v2_0 = 0;
                if (kotlin.Result.isFailure-impl(v3_7)) {
                    v3_7 = 0;
                }
                String v3_10 = ((java.util.List) v3_7);
                if (v3_10 != null) {
                    String v1_3 = ((com.yunke.repository.db.model.MsgContent) kotlin.collections.CollectionsKt.firstOrNull(v3_10));
                    if (v1_3 != null) {
                        v2_0 = v1_3.getAnswer();
                    }
                    if ((v2_0 != null) && (v2_0.length() != 0)) {
                        String v3_13 = ((com.yunke.repository.db.model.MsgContent) v3_10.get(0)).getAnswer();
                        String v0_3 = new StringBuilder();
                        v0_3.append("AI智能回复：");
                        v0_3.append(v3_13);
                        v0_0 = v0_3.toString();
                    }
                    return v0_0;
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    private static final java.util.List messageReplyTitle(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p8)
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v0_0 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.messageReplyEntity(p8);
        if (v0_0 != null) {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v1_0 = p8.getThirdUserName();
            java.util.List v8_11 = p8.getType();
            String v3_0 = "小红书";
            switch (v8_11.hashCode()) {
                case -1816285702:
                    if (v8_11.equals("message_reply_kuaishou")) {
                        v3_0 = "快手";
                    } else {
                    }
                    break;
                case -1413100249:
                    if (v8_11.equals("message_reply_tiktok")) {
                        v3_0 = "抖音";
                    } else {
                    }
                    break;
                case -1331157165:
                    if (v8_11.equals("message_reply_wechat")) {
                        v3_0 = "微信";
                    } else {
                    }
                    break;
                case -1019892097:
                    if (v8_11.equals("message_reply_whatsapp")) {
                        v3_0 = "WhatsApp";
                    } else {
                    }
                    break;
                case -538411658:
                    if (v8_11.equals("message_reply_tiktok_international")) {
                        v3_0 = "TikTok";
                    } else {
                    }
                    break;
                case -332761416:
                    if (v8_11.equals("message_reply_ajkm")) {
                        v3_0 = "安居客";
                    } else {
                    }
                    break;
                case -287806858:
                    v8_11.equals("message_reply_xhs");
                    break;
                case 960547027:
                    if (v8_11.equals("message_reply_qw")) {
                        v3_0 = "企业微信";
                    } else {
                    }
                    break;
                case 1965069455:
                    if (v8_11.equals("message_reply_wechat_video")) {
                        v3_0 = "微信视频号";
                    } else {
                    }
                    break;
                default:
            }
            java.util.List v8_10 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan("数智员工在", 0, 2, 0);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v7_1 = new StringBuilder();
            v7_1.append(v1_0);
            v7_1.append(v3_0);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v2_11 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v7_1.toString(), 1);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v1_3 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan("给", 0, 2, 0);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v0_1 = v0_0.getThirdFriendNickName();
            if (v0_1 == null) {
                v0_1 = "";
            }
            return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan[] {v8_10, v2_11, v1_3, new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v0_1, 1), new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan("发送了消息", 0, 2, 0)}));
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final java.util.List momentRows(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p44, int p45)
    {
        if (p44.getContent().length() != 0) {
            try {
                java.util.List v0_4 = kotlin.Result.constructor-impl(((java.util.List) com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.gson.fromJson(p44.getContent(), new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt$momentRows$list$1$1().getType())));
            } catch (java.util.List v0_6) {
                v0_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_6));
            }
            if (kotlin.Result.isFailure-impl(v0_4)) {
                v0_4 = 0;
            }
            java.util.List v0_11 = ((java.util.List) v0_4);
            if (v0_11 == null) {
                v0_11 = kotlin.collections.CollectionsKt.emptyList();
            }
            if (!v0_11.isEmpty()) {
                java.util.ArrayList v3_6 = new java.util.ArrayList();
                long v4_5 = (p44.getDuration() / ((long) 60));
                java.util.Iterator v6_3 = v0_11.iterator();
                int v8_1 = 0;
                while (v6_3.hasNext()) {
                    StringBuilder v9_4 = v6_3.next();
                    int v10_1 = (v8_1 + 1);
                    if (v8_1 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    int v23_1;
                    StringBuilder v9_5 = ((com.yunke.common.net.entity.SnsInteractionHistoryEntity) v9_4);
                    if ((v8_1 != (v0_11.size() - 1)) || (!p44.isMore())) {
                        v23_1 = 0;
                    } else {
                        v23_1 = 1;
                    }
                    int v22_1;
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel v13_3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.baseRow(p44, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.d, ((p45 * 100) + v8_1));
                    if (v8_1 != 0) {
                        v22_1 = 0;
                    } else {
                        v22_1 = 1;
                    }
                    int v8_4 = String.valueOf(p44.getNum());
                    int v11_6 = new StringBuilder();
                    v11_6.append("条朋友圈进行了互动，用时");
                    v11_6.append(v4_5);
                    v11_6.append("分钟");
                    java.util.List v24_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.span("数智员工对", v8_4, v11_6.toString());
                    String v35 = p44.getThirdUserId();
                    int v11_10 = (kotlin.jvm.internal.Intrinsics.areEqual(v9_5.getIsLike(), "0") ^ 1);
                    String v12_0 = v9_5.getWxNickName();
                    String v14_0 = "";
                    if (v12_0 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_0, "sns.wxNickName ?: \"\"");
                    } else {
                        v12_0 = "";
                    }
                    int v15_1 = v9_5.getContent();
                    if (v15_1 != 0) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_1, "sns.content ?: \"\"");
                    } else {
                        v15_1 = "";
                    }
                    String v7_1 = v9_5.getReply();
                    if ((v7_1 != null) && (v7_1.length() != 0)) {
                        String v7_3 = v9_5.getReply();
                        StringBuilder v9_1 = new StringBuilder();
                        v9_1.append("AI智能回复：");
                        v9_1.append(v7_3);
                        v14_0 = v9_1.toString();
                    }
                    v3_6.add(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(v13_3, 0, 0, 0, 0, 0, 0, 0, 0, v22_1, v23_1, v24_1, 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSns(v11_10, v12_0, v15_1, v14_0), 0, 0, v35, 0, 0, 0, 0, 0, 0, 266074367, 0));
                    if (v23_1 != 0) {
                        break;
                    }
                    v8_1 = v10_1;
                }
                return v3_6;
            } else {
                return kotlin.collections.CollectionsKt.listOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel.D(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.baseRow(p44, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.d, p45), 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.span("数智员工在", "微信", "执行了朋友圈互动，本次没有符合条件的互动内容"), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268433663, 0));
            }
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final java.util.List profileResults(String p14)
    {
        if ((p14 != null) && (p14.length() != 0)) {
            java.util.Iterator v14_2;
            java.util.Iterator v14_1 = kotlin.text.StringsKt.indexOf$default(p14, 91, 0, 0, 6, 0);
            String v0_0 = kotlin.text.StringsKt.lastIndexOf$default(p14, 93, 0, 0, 6, 0);
            if ((v14_1 == -1) || ((v0_0 == -1) || (v14_1 >= v0_0))) {
                v14_2 = "[]";
            } else {
                v14_2 = p14.substring(v14_1, (v0_0 + 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_2, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            try {
                java.util.Iterator v14_5 = kotlin.Result.constructor-impl(((java.util.List) com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.gson.fromJson(v14_2, new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt$profileResults$parsed$1$1().getType())));
            } catch (String v0_5) {
                v14_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5));
            }
            if (kotlin.Result.isFailure-impl(v14_5)) {
                v14_5 = 0;
            }
            java.util.ArrayList v1_1;
            java.util.Iterator v14_8 = ((java.util.List) v14_5);
            if ((v14_8 != null) && (!v14_8.isEmpty())) {
                v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v14_8, 10));
                java.util.Iterator v14_9 = v14_8.iterator();
                while (v14_9.hasNext()) {
                    String v2_11 = ((com.yunke.helper.ui.newMain.aiHosting.model.ProfileResultRaw) v14_9.next());
                    String v4_0 = v2_11.f();
                    if (v4_0 == null) {
                        v4_0 = "";
                    }
                    String v2_12;
                    java.util.List v5_1 = v2_11.e();
                    if (v5_1 == null) {
                        v2_12 = "";
                    } else {
                        v2_12 = kotlin.collections.CollectionsKt.joinToString$default(v5_1, "\n", 0, 0, 0, 0, 0, 62, 0);
                        if (v2_12 == null) {
                        }
                    }
                    v1_1.add(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult(v4_0, v2_12));
                }
            } else {
                v1_1 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogProfileResult("", p14));
            }
            return v1_1;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final String sendContentList(String p11)
    {
        if ((p11 != null) && (p11.length() != 0)) {
            try {
                String v11_3 = kotlin.Result.constructor-impl(((java.util.List) com.blankj.utilcode.util.k0.i(p11, com.blankj.utilcode.util.k0.n(com.yunke.repository.db.model.MsgContent))));
            } catch (boolean v0_0) {
                v11_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_0));
            }
            if (kotlin.Result.isFailure-impl(v11_3)) {
                v11_3 = 0;
            }
            java.util.List v2_1 = ((java.util.List) v11_3);
            if (v2_1 != null) {
                if (!v2_1.isEmpty()) {
                    return kotlin.collections.CollectionsKt.joinToString$default(v2_1, "\n", 0, 0, 0, 0, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt$sendContentList$1.a, 30, 0);
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private static final java.util.List socialMediaTitle(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p3)
    {
        String v0_1;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getType(), "task_water_army_xhs")) {
            v0_1 = "抖音";
        } else {
            v0_1 = "小红书";
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getType(), "task_water_army_bilibili")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getType(), "task_water_army_gongzhonghao")) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(p3.getType(), "task_water_army_dazhong")) {
                    v0_1 = "大众点评";
                }
            } else {
                v0_1 = "公众号";
            }
        } else {
            v0_1 = "哔哩哔哩";
        }
        return com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.span("数智员工对", v0_1, "平台进行了社媒互动");
    }

    private static final java.util.List span(String p5, String p6, String p7)
    {
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan[] {new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(p5, 0, 2, 0), new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(p6, 1), new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(p7, 0, 2, 0)}));
    }

    private static final java.util.List videoCommentActions(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p2)
    {
        String v2_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.videoCommentEntity(p2);
        if (v2_1 != null) {
            java.util.ArrayList v0_1 = new java.util.ArrayList();
            if (v2_1.getFollowStatus() != 0) {
                v0_1.add("已关注");
            }
            if (v2_1.getLikeStatus() != 0) {
                v0_1.add("AI智能点赞");
            }
            if (v2_1.getOneClickLeadStatus() != 0) {
                v0_1.add("一键留资");
            }
            return v0_1;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final com.yunke.repository.model.WechatVideoCommentRecordModel videoCommentEntity(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p3)
    {
        com.yunke.repository.model.WechatVideoCommentRecordModel v1_0 = 0;
        if (p3.getContent().length() != 0) {
            try {
                Object v3_3 = kotlin.Result.constructor-impl(((com.yunke.repository.model.WechatVideoCommentRecordModel) com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.gson.fromJson(p3.getContent(), com.yunke.repository.model.WechatVideoCommentRecordModel)));
            } catch (Object v3_4) {
                v3_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_4));
            }
            if (!kotlin.Result.isFailure-impl(v3_3)) {
                v1_0 = v3_3;
            }
            return ((com.yunke.repository.model.WechatVideoCommentRecordModel) v1_0);
        } else {
            return 0;
        }
    }

    private static final java.util.List videoCommentLines(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p6)
    {
        java.util.List v6_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.videoCommentEntity(p6);
        if (v6_1 != null) {
            java.util.ArrayList v0_1 = new java.util.ArrayList();
            if (v6_1.getBusinessToolStatus() != 0) {
                String v1_16 = v6_1.getBusinessToolName();
                if ((v1_16 != null) && (v1_16.length() != 0)) {
                    v0_1.add(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan("营销工具：", 1));
                    v0_1.add(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v6_1.getBusinessToolName(), 0, 2, 0));
                }
            }
            if (v6_1.getCommentReplyStatus() != 0) {
                String v1_6 = v6_1.getCommentReply();
                if ((v1_6 != null) && (v1_6.length() != 0)) {
                    String v1_9 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.sendContentList(v6_1.getCommentReply());
                    if (v1_9 != null) {
                        kotlin.collections.CollectionsKt.addAll(v0_1, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.linePair("AI智能回复：", v1_9));
                    }
                }
            }
            if (v6_1.getPrivateReplyStatus() != 0) {
                String v1_12 = v6_1.getPrivateReply();
                if ((v1_12 != null) && (v1_12.length() != 0)) {
                    java.util.List v6_3 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.sendContentList(v6_1.getPrivateReply());
                    if (v6_3 != null) {
                        kotlin.collections.CollectionsKt.addAll(v0_1, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.linePair("私信内容：", v6_3));
                    }
                }
            }
            return v0_1;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    private static final String videoCommentText(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p2)
    {
        String v2_1 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.videoCommentEntity(p2);
        if (v2_1 != null) {
            String v0_1 = v2_1.getThirdFriendNickName();
            String v2_4 = v2_1.getComment();
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(v0_1);
            v1_1.append("：");
            v1_1.append(v2_4);
            return v1_1.toString();
        } else {
            return "";
        }
    }

    private static final java.util.List videoCommentTitle(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p8)
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v0_0 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.videoCommentEntity(p8);
        if (v0_0 != null) {
            java.util.List v8_2;
            java.util.List v8_10 = p8.getType();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_10, "wxz_xhs_video_interact")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_10, "wxz_tiktok_video_interact")) {
                    v8_2 = "微信视频号";
                } else {
                    v8_2 = "抖音视频";
                }
            } else {
                v8_2 = "小红书视频";
            }
            com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v4_3 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan("数智员工在", 0, 2, 0);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v5_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v8_2, 1);
            java.util.List v8_4 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan("对", 0, 2, 0);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan v0_1 = v0_0.getThirdFriendNickName();
            if (v0_1 == null) {
                v0_1 = "";
            }
            return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan[] {v4_3, v5_2, v8_4, new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan(v0_1, 1), new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan("的评论内容进行了互动", 0, 2, 0)}));
        } else {
            return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan("数智员工进行了视频评论互动", 0, 2, 0));
        }
    }

    private static final kotlin.Pair wakeupTimeText(String p3)
    {
        String v1_0;
        String v0_1 = com.blankj.utilcode.util.n0.w(p3, "value");
        if (v0_1 == null) {
            v0_1 = "";
            v1_0 = "";
        } else {
            kotlin.Pair v3_3 = com.blankj.utilcode.util.n0.w(p3, "unit");
            v1_0 = "个小时";
            if ((v3_3 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_3, "1"))) {
                v1_0 = "天";
            }
        }
        return kotlin.TuplesKt.to(v0_1, v1_0);
    }

    private static final String wechatGrowthBrowseLine(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p3)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getType(), "wxyh_send_tag_msg")) {
            try {
                String v3_4 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) com.yunke.util.GsonUtils.a.a(p3.getContent(), com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity)));
            } catch (String v3_5) {
                v3_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_5));
            }
            if (kotlin.Result.isFailure-impl(v3_4)) {
                v3_4 = 0;
            }
            String v3_7 = ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) v3_4);
            if (v3_7 != null) {
                String v3_8 = v3_7.getLookNumber();
                StringBuilder v0_3 = new StringBuilder();
                v0_3.append("浏览了");
                v0_3.append(v3_8);
                v0_3.append("条");
                return v0_3.toString();
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    private static final java.util.List wechatGrowthTitle(com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel p5)
    {
        try {
            String v0_3 = kotlin.Result.constructor-impl(((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) com.yunke.util.GsonUtils.a.a(p5.getContent(), com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity)));
        } catch (String v0_1) {
            v0_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_1));
        }
        if (kotlin.Result.isFailure-impl(v0_3)) {
            v0_3 = 0;
        }
        java.util.List v5_2;
        String v0_4 = ((com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity) v0_3);
        String v1_2 = (p5.getDuration() / ((long) 60));
        if (kotlin.jvm.internal.Intrinsics.areEqual(p5.getType(), "wxyh_send_tag_msg")) {
            java.util.List v5_1;
            if (v0_4 == null) {
                v5_1 = "";
            } else {
                v5_1 = v0_4.getCusWxLabel();
                if (v5_1 == null) {
                }
            }
            String v0_6 = new StringBuilder();
            v0_6.append(" ,标签的客户发送消息,用时");
            v0_6.append(v1_2);
            v0_6.append("分钟");
            v5_2 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.span("数智员工微信日常给包含", v5_1, v0_6.toString());
        } else {
            java.util.List v5_5;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5.getType(), "wxyh_browse_moments")) {
                v5_5 = "视频号";
            } else {
                v5_5 = "朋友圈";
            }
            String v0_10 = new StringBuilder();
            v0_10.append(" ,用时");
            v0_10.append(v1_2);
            v0_10.append("分钟");
            v5_2 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt.span("数智员工微信日常浏览了", v5_5, v0_10.toString());
        }
        return v5_2;
    }
}
