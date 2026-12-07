package com.yunke.helper.script.notification;
public final class WechatAutoBAddFriendSendPrivateMsg {
    public static final int $stable;
    public static final com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg INSTANCE;
    private static int postIndex;
    private static java.util.List saveMainSendMsgList;
    private static final java.util.Map urlToLocalPathMap;

    static WechatAutoBAddFriendSendPrivateMsg()
    {
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg();
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.saveMainSendMsgList = new java.util.ArrayList();
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.urlToLocalPathMap = new java.util.LinkedHashMap();
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.$stable = 8;
        return;
    }

    private WechatAutoBAddFriendSendPrivateMsg()
    {
        return;
    }

    public static final synthetic Object access$checkInterrupt(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.checkInterrupt(p1);
    }

    public static final synthetic Object access$checkMsg(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, java.util.List p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, String p3, kotlin.coroutines.Continuation p4)
    {
        return p0.checkMsg(p1, p2, p3, p4);
    }

    public static final synthetic Object access$downOrCopy(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.downOrCopy(p1, p2);
    }

    public static final synthetic Object access$findRvView(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.findRvView(p1);
    }

    public static final synthetic Object access$getMainSendMsgPersonList(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.getMainSendMsgPersonList(p1);
    }

    public static final synthetic Object access$isEndAddMsg(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.isEndAddMsg(p1, p2);
    }

    public static final synthetic Object access$isSendPage(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, com.yunke.repository.db.table.NotificationMessageModel p1, kotlin.coroutines.Continuation p2)
    {
        return p0.isSendPage(p1, p2);
    }

    public static final synthetic Object access$refreshWindowTitle(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, kotlin.coroutines.Continuation p1)
    {
        return p0.refreshWindowTitle(p1);
    }

    public static final synthetic Object access$saveMainSendMsgPersonList(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, String p1, boolean p2, kotlin.coroutines.Continuation p3)
    {
        return p0.saveMainSendMsgPersonList(p1, p2, p3);
    }

    public static final synthetic Object access$send(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, com.yunke.repository.db.table.NotificationMessageModel p1, boolean p2, com.yunke.repository.model.TiktokSendActionModel p3, com.yunke.common.net.entity.FriendVerificationTemplateModel p4, int p5, kotlin.coroutines.Continuation p6)
    {
        return p0.send(p1, p2, p3, p4, p5, p6);
    }

    public static final synthetic Object access$sleepThree(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, long p1, kotlin.coroutines.Continuation p3)
    {
        return p0.sleepThree(p1, p3);
    }

    public static final synthetic Object access$startTiktokGetSendPrivateMsg(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, com.yunke.repository.db.table.NotificationMessageModel p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.startTiktokGetSendPrivateMsg(p1, p2, p3);
    }

    public static final synthetic Object access$toSendModelAll(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, com.yunke.repository.db.table.NotificationMessageModel p1, com.yunke.repository.model.TiktokSendActionModel p2, com.yunke.common.net.entity.FriendVerificationTemplateModel p3, com.yunke.common.net.AutoMaticFriendVerificationModel p4, int p5, kotlin.coroutines.Continuation p6)
    {
        return p0.toSendModelAll(p1, p2, p3, p4, p5, p6);
    }

    public static final synthetic Object access$toVerificationPage(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, com.yunke.repository.db.table.NotificationMessageModel p2, com.yunke.common.net.entity.FriendVerificationTemplateModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.toVerificationPage(p1, p2, p3, p4);
    }

    public static final synthetic Object access$updateNameAddFriend(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, com.yunke.repository.db.table.NotificationMessageModel p2, com.yunke.common.net.entity.FriendVerificationTemplateModel p3, kotlin.coroutines.Continuation p4)
    {
        return p0.updateNameAddFriend(p1, p2, p3, p4);
    }

    private final Object checkInterrupt(kotlin.coroutines.Continuation p3)
    {
        String v3_0 = com.yunke.helper.script.Script.a;
        boolean v0 = v3_0.h();
        if (v0) {
            String v1_1 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.postIndex;
            if (v1_1 == null) {
                com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.postIndex = (v1_1 + 1);
                com.yunke.util.j.a(v3_0.n(), "任务主动中断");
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0);
    }

    private final Object checkMsg(java.util.List p22, com.yunke.common.net.AutoMaticFriendVerificationModel p23, String p24, kotlin.coroutines.Continuation p25)
    {
        if (!p22.isEmpty()) {
            java.util.ArrayList v0_4 = new java.util.ArrayList();
            String v1_3 = p22.iterator();
            while (v1_3.hasNext()) {
                String v2_3 = ((com.yunke.common.net.entity.ContentModel) v1_3.next());
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getType(), "1")) {
                    String v3_21 = v2_3.getContent();
                    String v5_16 = this.getLocalPath(v3_21);
                    StringBuilder v8_13 = new com.yunke.common.net.entity.ContentModel(0, 0, 0, 0, 15, 0);
                    v8_13.setType(v2_3.getType());
                    v8_13.setContent(v5_16);
                    v8_13.setDesc(v2_3.getDesc());
                    v0_4.add(v8_13);
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v3_21, v5_16)) {
                        String v5_18 = com.yunke.helper.script.Script.a.n();
                        String v2_7 = v2_3.getType();
                        String v6_27 = new StringBuilder();
                        v6_27.append("非文本消息，类型: ");
                        v6_27.append(v2_7);
                        v6_27.append("，使用原路径: ");
                        v6_27.append(v3_21);
                        com.yunke.util.j.a(v5_18, v6_27.toString());
                    } else {
                        String v6_29 = com.yunke.helper.script.Script.a.n();
                        String v2_10 = v2_3.getType();
                        StringBuilder v8_16 = new StringBuilder();
                        v8_16.append("非文本消息URL映射，类型: ");
                        v8_16.append(v2_10);
                        v8_16.append("，原URL: ");
                        v8_16.append(v3_21);
                        v8_16.append(" -> 本地路径: ");
                        v8_16.append(v5_16);
                        com.yunke.util.j.a(v6_29, v8_16.toString());
                    }
                } else {
                    String v4_0 = v2_3.getContent();
                    String v3_22 = com.yunke.helper.script.Script.a;
                    String v5_19 = v3_22.n();
                    String v6_0 = new StringBuilder();
                    v6_0.append("处理文本消息变量替换，原始内容: ");
                    v6_0.append(v4_0);
                    com.yunke.util.j.a(v5_19, v6_0.toString());
                    if (kotlin.text.StringsKt.contains$default(v4_0, "{客户昵称}", 0, 2, 0)) {
                        v4_0 = kotlin.text.StringsKt.replace$default(v4_0, "{客户昵称}", p24, 0, 4, 0);
                        String v5_3 = v3_22.n();
                        String v6_4 = new StringBuilder();
                        v6_4.append("替换{客户昵称} -> ");
                        v6_4.append(p24);
                        com.yunke.util.j.a(v5_3, v6_4.toString());
                    }
                    com.yunke.common.net.entity.ContentModel v13_0 = v4_0;
                    if (kotlin.text.StringsKt.contains$default(v13_0, "{当前时间}", 0, 2, 0)) {
                        String v15_0 = this.getCurrentTimeFormatted();
                        v13_0 = kotlin.text.StringsKt.replace$default(v13_0, "{当前时间}", v15_0, 0, 4, 0);
                        String v4_3 = v3_22.n();
                        String v5_5 = new StringBuilder();
                        v5_5.append("替换{当前时间} -> ");
                        v5_5.append(v15_0);
                        com.yunke.util.j.a(v4_3, v5_5.toString());
                    }
                    String v4_4 = v3_22.n();
                    String v5_8 = com.yunke.util.GsonUtils.a.d(p23.getVariables());
                    String v6_9 = new StringBuilder();
                    v6_9.append("data.variables 内容: ");
                    v6_9.append(v5_8);
                    com.yunke.util.j.a(v4_4, v6_9.toString());
                    String v4_5 = v3_22.n();
                    String v5_11 = p23.getVariables().size();
                    String v6_11 = new StringBuilder();
                    v6_11.append("data.variables 大小: ");
                    v6_11.append(v5_11);
                    com.yunke.util.j.a(v4_5, v6_11.toString());
                    if (p23.getVariables().isEmpty()) {
                        com.yunke.util.j.a(v3_22.n(), "data.variables 为空，跳过变量替换");
                    } else {
                        String v3_5 = p23.getVariables().entrySet().iterator();
                        String v14_1 = v13_0;
                        while (v3_5.hasNext()) {
                            String v4_28 = ((java.util.Map$Entry) v3_5.next());
                            String v15_5 = ((String) v4_28.getKey());
                            String v16_5 = ((String) v4_28.getValue());
                            String v4_30 = com.yunke.helper.script.Script.a;
                            String v6_19 = v4_30.n();
                            StringBuilder v8_8 = kotlin.text.StringsKt.contains$default(v14_1, v15_5, 0, 2, 0);
                            String v9_5 = new StringBuilder();
                            v9_5.append("检查变量 ");
                            v9_5.append(v15_5);
                            v9_5.append(" 是否在内容中: ");
                            v9_5.append(v8_8);
                            com.yunke.util.j.a(v6_19, v9_5.toString());
                            if (kotlin.text.StringsKt.contains$default(v14_1, v15_5, 0, 2, 0)) {
                                v14_1 = kotlin.text.StringsKt.replace$default(v14_1, v15_5, v16_5, 0, 4, 0);
                                String v6_21 = v16_5;
                                String v4_31 = v4_30.n();
                                StringBuilder v8_11 = new StringBuilder();
                                v8_11.append("替换变量 ");
                                v8_11.append(v15_5);
                                v8_11.append(" -> ");
                                v8_11.append(v6_21);
                                com.yunke.util.j.a(v4_31, v8_11.toString());
                            }
                        }
                        String v3_7 = com.yunke.helper.script.Script.a.n();
                        String v4_11 = new StringBuilder();
                        v4_11.append("变量处理后的内容: ");
                        v4_11.append(v14_1);
                        com.yunke.util.j.a(v3_7, v4_11.toString());
                        v13_0 = v14_1;
                    }
                    String v3_9 = com.yunke.helper.script.LanTuSettingsManager.a.d();
                    String v4_13 = com.yunke.helper.script.Script.a;
                    String v6_13 = v4_13.n();
                    StringBuilder v8_4 = com.yunke.util.GsonUtils.a.d(v3_9);
                    String v9_2 = new StringBuilder();
                    v9_2.append("岚图变量内容: ");
                    v9_2.append(v8_4);
                    com.yunke.util.j.a(v6_13, v9_2.toString());
                    if (v3_9.isEmpty()) {
                        com.yunke.util.j.a(v4_13.n(), "岚图变量为空，跳过岚图变量替换");
                    } else {
                        String v3_12 = v3_9.entrySet().iterator();
                        String v14_3 = v13_0;
                        while (v3_12.hasNext()) {
                            String v4_21 = ((java.util.Map$Entry) v3_12.next());
                            String v15_3 = ((String) v4_21.getKey());
                            String v16_3 = ((String) v4_21.getValue());
                            if (kotlin.text.StringsKt.contains$default(v14_3, v15_3, 0, 2, 0)) {
                                v14_3 = kotlin.text.StringsKt.replace$default(v14_3, v15_3, v16_3, 0, 4, 0);
                                String v4_25 = v16_3;
                                String v6_17 = com.yunke.helper.script.Script.a.n();
                                StringBuilder v8_7 = new StringBuilder();
                                v8_7.append("替换岚图变量 ");
                                v8_7.append(v15_3);
                                v8_7.append(" -> ");
                                v8_7.append(v4_25);
                                com.yunke.util.j.a(v6_17, v8_7.toString());
                            }
                        }
                        String v3_14 = com.yunke.helper.script.Script.a.n();
                        String v4_17 = new StringBuilder();
                        v4_17.append("岚图变量处理后的内容: ");
                        v4_17.append(v14_3);
                        com.yunke.util.j.a(v3_14, v4_17.toString());
                        v13_0 = v14_3;
                    }
                    String v14_5 = new com.yunke.common.net.entity.ContentModel(0, 0, 0, 0, 15, 0);
                    v14_5.setType(v2_3.getType());
                    v14_5.setContent(v13_0);
                    v14_5.setDesc(v2_3.getDesc());
                    v0_4.add(v14_5);
                    String v2_6 = com.yunke.helper.script.Script.a.n();
                    String v3_17 = new StringBuilder();
                    v3_17.append("文本消息变量替换完成，处理后内容: ");
                    v3_17.append(v13_0);
                    com.yunke.util.j.a(v2_6, v3_17.toString());
                }
            }
            String v1_1 = com.yunke.helper.script.Script.a.n();
            String v2_0 = v0_4.size();
            String v3_1 = new StringBuilder();
            v3_1.append("消息变量替换处理完成，总数: ");
            v3_1.append(v2_0);
            com.yunke.util.j.a(v1_1, v3_1.toString());
            return v0_4;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "消息列表为空，直接返回");
            return p22;
        }
    }

    private final java.util.ArrayList createDownloadModels(com.yunke.common.net.AutoMaticFriendVerificationModel p9)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (!p9.getContents().isEmpty()) {
            String v9_1 = p9.getContents().iterator();
            while (v9_1.hasNext()) {
                String v1_13 = ((com.yunke.common.net.entity.ContentModel) v9_1.next());
                if ((!kotlin.text.StringsKt.startsWith$default(v1_13.getContent(), "http://", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(v1_13.getContent(), "https://", 0, 2, 0))) {
                    String v2_17 = com.yunke.helper.script.Script.a.n();
                    String v1_15 = v1_13.getContent();
                    String v3_6 = new StringBuilder();
                    v3_6.append("跳过本地资源: ");
                    v3_6.append(v1_15);
                    com.yunke.util.j.a(v2_17, v3_6.toString());
                } else {
                    String v2_18 = v1_13.getType();
                    String v5_1 = "file";
                    switch (v2_18.hashCode()) {
                        case 50:
                            if (v2_18.equals("2")) {
                                v5_1 = "image";
                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_13.getType(), "4")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_13.getType(), "5"))) {
                                    v0_1.add(new com.yunke.common.net.entity.DownloadModel(v1_13.getContent(), v5_1, "", "money_material"));
                                    String v2_3 = com.yunke.helper.script.Script.a.n();
                                    String v1_0 = v1_13.getContent();
                                    String v4_1 = new StringBuilder();
                                    v4_1.append("添加媒体下载: URL=");
                                    v4_1.append(v1_0);
                                    v4_1.append(", 类型=");
                                    v4_1.append(v5_1);
                                    com.yunke.util.j.a(v2_3, v4_1.toString());
                                } else {
                                    String v2_6;
                                    if (!android.text.TextUtils.isEmpty(v1_13.getDesc())) {
                                        v2_6 = v1_13.getDesc();
                                    } else {
                                        v2_6 = com.yunke.helper.script.aggregateChat.AggregateChatScript.a.e(v1_13.getContent());
                                    }
                                    v0_1.add(new com.yunke.common.net.entity.DownloadModel(v1_13.getContent(), v5_1, v2_6, "money_material"));
                                    String v4_3 = com.yunke.helper.script.Script.a.n();
                                    String v1_3 = v1_13.getContent();
                                    StringBuilder v6_6 = new StringBuilder();
                                    v6_6.append("添加文件下载: URL=");
                                    v6_6.append(v1_3);
                                    v6_6.append(", 类型=");
                                    v6_6.append(v5_1);
                                    v6_6.append(", 文件名=");
                                    v6_6.append(v2_6);
                                    com.yunke.util.j.a(v4_3, v6_6.toString());
                                }
                            } else {
                            }
                            break;
                        case 51:
                            if (v2_18.equals("3")) {
                                v5_1 = "video";
                            } else {
                            }
                            break;
                        case 52:
                            if (v2_18.equals("4")) {
                            } else {
                            }
                            break;
                        case 53:
                            if (v2_18.equals("5")) {
                            } else {
                            }
                            break;
                        case 54:
                            if (v2_18.equals("6")) {
                                v5_1 = "voice";
                            } else {
                            }
                            break;
                        default:
                    }
                    String v2_9 = com.yunke.helper.script.Script.a.n();
                    String v1_6 = v1_13.getType();
                    String v3_1 = new StringBuilder();
                    v3_1.append("跳过不支持的类型: ");
                    v3_1.append(v1_6);
                    com.yunke.util.j.a(v2_9, v3_1.toString());
                }
            }
            String v9_3 = com.yunke.helper.script.Script.a.n();
            String v1_9 = v0_1.size();
            String v2_11 = new StringBuilder();
            v2_11.append("创建下载模型完成，总数: ");
            v2_11.append(v1_9);
            com.yunke.util.j.a(v9_3, v2_11.toString());
            return v0_1;
        } else {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "内容列表为空，返回空的下载列表");
            return v0_1;
        }
    }

    private final Object downOrCopy(com.yunke.common.net.AutoMaticFriendVerificationModel p7, kotlin.coroutines.Continuation p8)
    {
        String v0_10;
        if (!(p8 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$downOrCopy$1)) {
            v0_10 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$downOrCopy$1(this, p8);
        } else {
            v0_10 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$downOrCopy$1) p8);
            String v1_6 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$downOrCopy$1) p8).label;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$downOrCopy$1) p8).label = (v1_6 - -2147483648);
            }
        }
        String v8_4 = v0_10.result;
        String v1_4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_6 = v0_10.label;
        if (v2_6 == null) {
            kotlin.ResultKt.throwOnFailure(v8_4);
            if (!p7.getContents().isEmpty()) {
                Boolean v7_2 = this.createDownloadModels(p7);
                if (!v7_2.isEmpty()) {
                    String v8_9 = com.yunke.helper.script.Script.a.n();
                    String v2_7 = v7_2.size();
                    String v4_2 = new StringBuilder();
                    v4_2.append("开始下载资源，总数: ");
                    v4_2.append(v2_7);
                    com.yunke.util.j.a(v8_9, v4_2.toString());
                    v0_10.label = 1;
                    v8_4 = com.yunke.helper.ui.task.TaskDataUtils.a.m(v7_2, v0_10);
                    if (v8_4 == v1_4) {
                        return v1_4;
                    }
                } else {
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "没有需要下载的资源");
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            } else {
                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "素材列表为空，直接返回成功");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            if (v2_6 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v8_4);
            }
        }
        String v8_14 = ((kotlin.Pair) v8_4);
        Boolean v7_13 = ((Boolean) v8_14.component1()).booleanValue();
        String v8_16 = ((java.util.ArrayList) v8_14.component2());
        String v0_13 = com.yunke.helper.script.Script.a.n();
        String v1_7 = v8_16.size();
        String v2_11 = new StringBuilder();
        v2_11.append("下载完成，成功: ");
        v2_11.append(v7_13);
        v2_11.append(", 下载资源数: ");
        v2_11.append(v1_7);
        com.yunke.util.j.a(v0_13, v2_11.toString());
        if ((v7_13 != null) && (!v8_16.isEmpty())) {
            com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.urlToLocalPathMap.clear();
            String v8_1 = v8_16.iterator();
            while (v8_1.hasNext()) {
                String v0_6 = ((com.yunke.common.net.entity.DownloadModel) v8_1.next());
                String v1_3 = v0_6.getUrl();
                String v0_7 = v0_6.getCopyFilePath();
                if ((!android.text.TextUtils.isEmpty(v1_3)) && (!android.text.TextUtils.isEmpty(v0_7))) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "url");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "localPath");
                    com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.urlToLocalPathMap.put(v1_3, v0_7);
                    String v2_5 = com.yunke.helper.script.Script.a.n();
                    StringBuilder v3_3 = new StringBuilder();
                    v3_3.append("保存映射: URL=");
                    v3_3.append(v1_3);
                    v3_3.append(" -> 本地路径=");
                    v3_3.append(v0_7);
                    com.yunke.util.j.a(v2_5, v3_3.toString());
                }
            }
            String v8_3 = com.yunke.helper.script.Script.a.n();
            String v0_3 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.urlToLocalPathMap.size();
            String v1_2 = new StringBuilder();
            v1_2.append("URL映射保存完成，总数: ");
            v1_2.append(v0_3);
            com.yunke.util.j.a(v8_3, v1_2.toString());
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_13);
    }

    public static synthetic Object fastSendImageOrVideo$default(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, String p1, com.yunke.helper.script.wechat.WechatShareScript$ShareType p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.c;
        }
        return p0.fastSendImageOrVideo(p1, p2, p3);
    }

    private final Object findRvView(kotlin.coroutines.Continuation p7)
    {
        Object v0_3;
        if (!(p7 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$findRvView$1)) {
            v0_3 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$findRvView$1(this, p7);
        } else {
            v0_3 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$findRvView$1) p7);
            int v1_3 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$findRvView$1) p7).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$findRvView$1) p7).label = (v1_3 - -2147483648);
            }
        }
        java.util.Iterator v7_1 = v0_3.result;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_3.label;
        boolean v3_0 = 1;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            v0_3.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, v0_3) == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        java.util.Iterator v7_8 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(v3_0), 0, v3_0, 0);
        if ((v7_8 != null) && (!v7_8.isEmpty())) {
            Object v0_8;
            java.util.Iterator v7_9 = v7_8.iterator();
            if (v7_9.hasNext()) {
                v0_8 = v7_9.next();
                if (v7_9.hasNext()) {
                    int v2_6 = ((com.yunke.rpa.uni.UiObject) v0_8).l().bottom;
                    do {
                        boolean v3_2 = v7_9.next();
                        int v4_4 = ((com.yunke.rpa.uni.UiObject) v3_2).l().bottom;
                        if (v2_6 < v4_4) {
                            v0_8 = v3_2;
                            v2_6 = v4_4;
                        }
                    } while(v7_9.hasNext());
                }
            } else {
                v0_8 = 0;
            }
            Object v0_9 = ((com.yunke.rpa.uni.UiObject) v0_8);
            if (v0_9 != null) {
                return v0_9;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final String getCurrentTimeFormatted()
    {
        try {
            StringBuilder v2_3 = java.util.Calendar.getInstance();
            String v3_6 = v2_3.get(11);
            StringBuilder v2_7 = v2_3.get(12);
            String v3_3 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v3_6)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "format(format, *args)");
            String v1_1 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v2_7)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "format(format, *args)");
            String v0_2 = new StringBuilder();
            v0_2.append(v3_3);
            v0_2.append(":");
            v0_2.append(v1_1);
            return v0_2.toString();
        } catch (String v0_4) {
            String v1_3 = com.yunke.helper.script.Script.a.n();
            String v0_5 = v0_4.getMessage();
            StringBuilder v2_6 = new StringBuilder();
            v2_6.append("获取当前时间格式化失败: ");
            v2_6.append(v0_5);
            com.yunke.util.j.c(v1_3, v2_6.toString());
            return "时间获取失败";
        }
    }

    private final String getLocalPath(String p5)
    {
        if ((kotlin.text.StringsKt.startsWith$default(p5, "http://", 0, 2, 0)) || (kotlin.text.StringsKt.startsWith$default(p5, "https://", 0, 2, 0))) {
            String v0_3 = ((String) com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.urlToLocalPathMap.get(p5));
            if (v0_3 != null) {
                return v0_3;
            }
        }
        return p5;
    }

    private final Object getMainSendMsgPersonList(kotlin.coroutines.Continuation p4)
    {
        String v4_4 = com.yunke.common.utils.b0.h("key_wx_auto_send_msg_person_history", "");
        if (android.text.TextUtils.isEmpty(v4_4)) {
            com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.saveMainSendMsgList.clear();
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "SP中无历史记录，初始化空列表");
            return kotlin.Unit.INSTANCE;
        } else {
            String v4_3 = ((java.util.List) new com.google.gson.Gson().fromJson(v4_4, new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getMainSendMsgPersonList$list$1().getType()));
            if ((v4_3 == null) || (v4_3.isEmpty())) {
                return kotlin.Unit.INSTANCE;
            } else {
                com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.saveMainSendMsgList.clear();
                com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.saveMainSendMsgList.addAll(v4_3);
                String v4_6 = com.yunke.helper.script.Script.a.n();
                String v0_8 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.saveMainSendMsgList.size();
                StringBuilder v1_4 = new StringBuilder();
                v1_4.append("从SP加载已发送消息人员名单，数量: ");
                v1_4.append(v0_8);
                com.yunke.util.j.a(v4_6, v1_4.toString());
                return kotlin.Unit.INSTANCE;
            }
        }
    }

    private final Object isEndAddMsg(String p5, kotlin.coroutines.Continuation p6)
    {
        StringBuilder v0_2;
        if (!(p6 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$isEndAddMsg$1)) {
            v0_2 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$isEndAddMsg$1(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$isEndAddMsg$1) p6);
            String v1_3 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$isEndAddMsg$1) p6).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$isEndAddMsg$1) p6).label = (v1_3 - -2147483648);
            }
        }
        String v6_1 = v0_2.result;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            v0_2.L$0 = p5;
            v0_2.label = 1;
            v6_1 = this.findRvView(v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                p5 = ((String) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        String v6_3 = ((com.yunke.rpa.uni.UiObject) v6_1);
        if (v6_3 != null) {
            String v1_2 = v6_3.getChildCount();
            if (v1_2 != null) {
                if (v1_2 != 1) {
                    if (v1_2 <= 1) {
                        return 0;
                    } else {
                        String v1_4 = (v1_2 - 2);
                        StringBuilder v0_5 = v6_3.o((v1_2 - 1));
                        if ((v0_5 == null) || (v0_5.N(com.yunke.rpa.api.By.a.V0(p5)) == null)) {
                            String v6_4 = v6_3.o(v1_4);
                            if ((v6_4 == null) || (v6_4.N(com.yunke.rpa.api.By.a.V0(p5)) == null)) {
                                String v6_7 = com.yunke.helper.script.Script.a.n();
                                StringBuilder v0_10 = new StringBuilder();
                                v0_10.append("最后两项都未找到消息: ");
                                v0_10.append(p5);
                                com.yunke.util.j.a(v6_7, v0_10.toString());
                                return "没找到";
                            } else {
                                String v6_9 = com.yunke.helper.script.Script.a.n();
                                StringBuilder v0_13 = new StringBuilder();
                                v0_13.append("在倒数第二项找到消息: ");
                                v0_13.append(p5);
                                com.yunke.util.j.a(v6_9, v0_13.toString());
                                return "";
                            }
                        } else {
                            String v6_11 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v0_15 = new StringBuilder();
                            v0_15.append("在最后一项找到消息: ");
                            v0_15.append(p5);
                            com.yunke.util.j.a(v6_11, v0_15.toString());
                            return "";
                        }
                    }
                } else {
                    return "";
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final Object isSendPage(com.yunke.repository.db.table.NotificationMessageModel p9, kotlin.coroutines.Continuation p10)
    {
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$isSendPage$1 v0_2;
        if (!(p10 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$isSendPage$1)) {
            v0_2 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$isSendPage$1(this, p10);
        } else {
            v0_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$isSendPage$1) p10);
            Object v1_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$isSendPage$1) p10).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$isSendPage$1) p10).label = (v1_2 - -2147483648);
            }
        }
        Object v10_2;
        com.yunke.rpa.uni.UiObject v2_2;
        Object v10_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.rpa.uni.UiObject v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v10_1);
            v10_2 = this;
            com.yunke.rpa.uni.UiObject v2_6 = com.yunke.rpa.api.By.a.S0(p9.getMessageContent()).w0(1);
            v0_2.L$0 = v10_2;
            v0_2.L$1 = p9;
            v0_2.label = 1;
            com.yunke.rpa.uni.UiObject v2_8 = v2_6.l0(1000, v0_2);
            if (v2_8 != v1_1) {
                v2_2 = v10_2;
                v10_1 = v2_8;
                if (((com.yunke.rpa.uni.UiObject) v10_1) == null) {
                    com.yunke.rpa.api.By.a.f();
                    v0_2.L$0 = v2_2;
                    v0_2.L$1 = p9;
                    v0_2.label = 2;
                    if (kotlinx.coroutines.DelayKt.delay(1500, v0_2) == v1_1) {
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v2_0 == 1) {
                p9 = ((com.yunke.repository.db.table.NotificationMessageModel) v0_2.L$1);
                v2_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v10_1);
            } else {
                if (v2_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    p9 = ((com.yunke.repository.db.table.NotificationMessageModel) v0_2.L$1);
                    v2_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v10_1);
                    v10_2 = v2_2;
                }
            }
        }
        return v1_1;
    }

    private final boolean needsCustomerName(com.yunke.common.net.AutoMaticFriendVerificationModel p6)
    {
        int v6_1 = p6.getContents();
        if ((v6_1 == 0) || (!v6_1.isEmpty())) {
            int v6_3 = v6_1.iterator();
            while (v6_3.hasNext()) {
                boolean v1_2 = ((com.yunke.common.net.entity.ContentModel) v6_3.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "1")) && (kotlin.text.StringsKt.contains$default(v1_2.getContent(), "{客户昵称}", 0, 2, 0))) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final Object refreshWindowTitle(kotlin.coroutines.Continuation p4)
    {
        kotlin.Unit v4_2 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
        String v0_2 = com.yunke.helper.script.Script.a.n();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("正在执行");
        v1_1.append(v0_2);
        v4_2.j(v1_1.toString());
        return kotlin.Unit.INSTANCE;
    }

    private final Object saveMainSendMsgPersonList(String p3, boolean p4, kotlin.coroutines.Continuation p5)
    {
        if ((!android.text.TextUtils.isEmpty(p3)) && (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "null"))) {
            if (!kotlin.collections.CollectionsKt.contains(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.saveMainSendMsgList, p3)) {
                if (p4 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
                    com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.saveMainSendMsgList.add(p3);
                    try {
                        com.yunke.common.utils.b0.s("key_wx_auto_send_msg_person_history", com.yunke.util.GsonUtils.a.d(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.saveMainSendMsgList));
                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "已发送消息人员名单已保存到SP");
                    } catch (Boolean v3_5) {
                        String v4_6 = com.yunke.helper.script.Script.a.n();
                        Boolean v3_6 = v3_5.getMessage();
                        StringBuilder v5_3 = new StringBuilder();
                        v5_3.append("保存已发送消息人员名单到SP异常: ");
                        v5_3.append(v3_6);
                        com.yunke.util.j.c(v4_6, v5_3.toString());
                    }
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                }
            } else {
                String v4_8 = com.yunke.helper.script.Script.a.n();
                StringBuilder v5_6 = new StringBuilder();
                v5_6.append("人员[");
                v5_6.append(p3);
                v5_6.append("]已存在于已发送列表中");
                com.yunke.util.j.a(v4_8, v5_6.toString());
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    static synthetic Object saveMainSendMsgPersonList$default(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, String p1, boolean p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.saveMainSendMsgPersonList(p1, p2, p3);
    }

    private final Object send(com.yunke.repository.db.table.NotificationMessageModel p3, boolean p4, com.yunke.repository.model.TiktokSendActionModel p5, com.yunke.common.net.entity.FriendVerificationTemplateModel p6, int p7, kotlin.coroutines.Continuation p8)
    {
        if (p3 != null) {
            String v5_0 = com.yunke.helper.script.Script.a;
            StringBuilder v7_2 = v5_0.n();
            String v0_3 = new StringBuilder();
            v0_3.append("发送11");
            v0_3.append(p4);
            com.yunke.util.j.a(v7_2, v0_3.toString());
            if (p4 != null) {
                Object v4_1 = v5_0.n();
                String v5_2 = com.yunke.util.GsonUtils.a.d(p3);
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append("发送");
                v7_1.append(v5_2);
                com.yunke.util.j.a(v4_1, v7_1.toString());
                com.yunke.helper.autoTask.AiAutoDBUtil.a.j(p3);
                kotlin.Unit v3_1 = this.postHistory(p6, p8);
                if (v3_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v3_1;
                }
            } else {
                com.yunke.helper.autoTask.AiAutoDBUtil.a.J(p3);
                return kotlin.Unit.INSTANCE;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    static synthetic Object send$default(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p7, com.yunke.repository.db.table.NotificationMessageModel p8, boolean p9, com.yunke.repository.model.TiktokSendActionModel p10, com.yunke.common.net.entity.FriendVerificationTemplateModel p11, int p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 16) != 0) {
            p12 = 0;
        }
        return p7.send(p8, p9, p10, p11, p12, p13);
    }

    public static synthetic Object sendMessage$default(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, com.yunke.repository.db.table.NotificationMessageModel p3, com.yunke.repository.model.TiktokSendActionModel p4, boolean p5, com.yunke.common.net.entity.FriendVerificationTemplateModel p6, int p7, kotlin.coroutines.Continuation p8, int p9, Object p10)
    {
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        return p1.sendMessage(p2, p3, p4, p5, p6, p7, p8);
    }

    private final Object sleepThree(long p5, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$sleepThree$1 v0_2;
        if (!(p7 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$sleepThree$1)) {
            v0_2 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$sleepThree$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$sleepThree$1) p7);
            Object v1_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$sleepThree$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$sleepThree$1) p7).label = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                v0_2.label = 1;
                if (kotlinx.coroutines.DelayKt.delay(p5, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (String v5_4) {
            String v5_5 = v5_4.getMessage();
            String v6_2 = new StringBuilder();
            v6_2.append("延时异常: ");
            v6_2.append(v5_5);
            com.yunke.util.j.c("WechatAutoBAddFriendSendPrivateMsg", v6_2.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object startTask$default(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, com.yunke.repository.db.table.NotificationMessageModel p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        return p0.startTask(p1, p2, p3);
    }

    public static synthetic Object startTaskTo$default(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, com.yunke.repository.db.table.NotificationMessageModel p1, int p2, kotlin.coroutines.Continuation p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        return p0.startTaskTo(p1, p2, p3);
    }

    private final Object startTiktokGetSendPrivateMsg(com.yunke.repository.db.table.NotificationMessageModel p34, com.yunke.common.net.AutoMaticFriendVerificationModel p35, kotlin.coroutines.Continuation p36)
    {
        String v2_1;
        if (!(p36 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTiktokGetSendPrivateMsg$1)) {
            v2_1 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTiktokGetSendPrivateMsg$1(this, p36);
        } else {
            v2_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTiktokGetSendPrivateMsg$1) p36);
            Object v3_34 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTiktokGetSendPrivateMsg$1) p36).label;
            if ((v3_34 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTiktokGetSendPrivateMsg$1) p36).label = (v3_34 - -2147483648);
            }
        }
        int v9_2 = v2_1;
        kotlin.jvm.internal.Ref$IntRef v5_15;
        Object v3_24;
        int v20_0;
        String v6_20;
        int v9_0;
        Object v3_7;
        int v9_1;
        Object v3_26;
        int v21_0;
        int v8_2;
        Object v1_52;
        int v9_3;
        Object v3_10;
        Object v4_4;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v22_1;
        String v14_0;
        Object v4_6;
        kotlin.jvm.internal.Ref$IntRef v5_22;
        kotlin.jvm.internal.Ref$IntRef v5_4;
        int v8_7;
        Object v1_2;
        Object v18_1;
        Object v1_39;
        kotlin.jvm.internal.Ref$IntRef v5_24;
        Object v3_33;
        String v6_10;
        kotlin.jvm.internal.Ref$IntRef v5_6;
        Object v3_15;
        Object v4_9;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_17;
        Object v4_29;
        kotlin.jvm.internal.Ref$IntRef v5_9;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_1;
        kotlin.jvm.internal.Ref$IntRef v5_28;
        int v15_0;
        Object v4_31;
        Object v3_3;
        com.yunke.common.net.entity.FriendVerificationTemplateModel v7_3;
        String v6_0;
        Object v1_1 = v9_2.result;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v9_2.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_2.L$0 = this;
                v1_2 = p34;
                v9_2.L$1 = p34;
                v3_15 = p35;
                v9_2.L$2 = p35;
                v9_2.label = 1;
                if (this.refreshWindowTitle(v9_2) != v2_2) {
                    v5_15 = this;
                    Object v4_18 = com.yunke.helper.script.Script.a.n();
                    String v6_14 = com.yunke.util.GsonUtils.a.d(v1_2);
                    com.yunke.common.net.entity.FriendVerificationTemplateModel v7_6 = new StringBuilder();
                    v7_6.append("回复实体---");
                    v7_6.append(v6_14);
                    com.yunke.util.j.a(v4_18, v7_6.toString());
                    v9_2.L$0 = v5_15;
                    v9_2.L$1 = v1_2;
                    v9_2.L$2 = v3_15;
                    v9_2.label = 2;
                    Object v4_19 = v5_15.checkInterrupt(v9_2);
                    if (v4_19 != v2_2) {
                        v6_10 = v5_15;
                        v5_9 = v1_2;
                        v1_1 = v4_19;
                        v4_9 = v3_15;
                        if (!((Boolean) v1_1).booleanValue()) {
                            v3_10 = new kotlin.jvm.internal.Ref$IntRef();
                            v3_10.element = v5_9.isCloneApp();
                            Object v1_6 = kotlinx.coroutines.Dispatchers.getMain();
                            com.yunke.common.net.entity.FriendVerificationTemplateModel v7_8 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTiktokGetSendPrivateMsg$2(v3_10, 0);
                            v9_2.L$0 = v6_10;
                            v9_2.L$1 = v5_9;
                            v9_2.L$2 = v4_9;
                            v9_2.L$3 = v3_10;
                            v9_2.label = 3;
                            if (kotlinx.coroutines.BuildersKt.withContext(v1_6, v7_8, v9_2) != v2_2) {
                                v9_2.L$0 = v6_10;
                                v9_2.L$1 = v5_9;
                                v9_2.L$2 = v4_9;
                                v9_2.L$3 = v3_10;
                                v9_2.label = 4;
                                v1_1 = com.yunke.helper.script.util.WechatScriptUtil.a.a0(v9_2);
                                if (v1_1 != v2_2) {
                                    if (((Boolean) v1_1).booleanValue()) {
                                        v9_2.L$0 = v6_10;
                                        v9_2.L$1 = v5_9;
                                        v9_2.L$2 = v4_9;
                                        v9_2.L$3 = v3_10;
                                        v9_2.label = 6;
                                        if (v6_10.sleepThree(1000, v9_2) != v2_2) {
                                            Object v1_13 = v3_10;
                                            String v14_1 = v4_9;
                                            int v15_1 = v5_9;
                                            Object v3_19 = v6_10;
                                            Object v4_21 = v1_13.element;
                                            v9_2.L$0 = v3_19;
                                            v9_2.L$1 = v15_1;
                                            v9_2.L$2 = v14_1;
                                            v9_2.L$3 = v1_13;
                                            v9_2.label = 7;
                                            v9_3 = v3_19;
                                            v6_0 = v9_2;
                                            Object v3_22 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, v4_21, 0, v6_0, 2, 0);
                                            if (v3_22 != v2_2) {
                                                v3_7 = v1_13;
                                                v1_1 = v3_22;
                                                v4_6 = v14_1;
                                                v5_6 = v15_1;
                                                if (((Boolean) v1_1).booleanValue()) {
                                                    v6_0.L$0 = v9_3;
                                                    v6_0.L$1 = v5_6;
                                                    v6_0.L$2 = v4_6;
                                                    v6_0.L$3 = v3_7;
                                                    v6_0.label = 8;
                                                    v1_1 = v9_3.checkInterrupt(v6_0);
                                                    if (v1_1 != v2_2) {
                                                        if (!((Boolean) v1_1).booleanValue()) {
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入首页...");
                                                            v6_0.L$0 = v9_3;
                                                            v6_0.L$1 = v5_6;
                                                            v6_0.L$2 = v4_6;
                                                            v6_0.L$3 = v3_7;
                                                            v6_0.label = 9;
                                                            v1_1 = v9_3.checkInterrupt(v6_0);
                                                            if (v1_1 != v2_2) {
                                                                v4_4 = v3_7;
                                                                v3_3 = v5_6;
                                                                v5_4 = v4_6;
                                                                v7_3 = v9_3;
                                                                if (!((Boolean) v1_1).booleanValue()) {
                                                                    v14_0 = new com.yunke.common.net.entity.FriendVerificationTemplateModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
                                                                    v6_0.L$0 = v7_3;
                                                                    v6_0.L$1 = v3_3;
                                                                    v6_0.L$2 = v5_4;
                                                                    v6_0.L$3 = v4_4;
                                                                    v6_0.L$4 = v14_0;
                                                                    v6_0.label = 10;
                                                                    v1_1 = v7_3.getMineContent(v6_0);
                                                                    if (v1_1 != v2_2) {
                                                                        v9_1 = v4_4;
                                                                        v15_0 = v5_4;
                                                                        Object v1_25 = ((com.yunke.repository.model.TiktokSendActionModel) v1_1);
                                                                        if (!android.text.TextUtils.isEmpty(v1_25.getId())) {
                                                                            Object v4_27 = v3_3.getSenderName();
                                                                            v6_0.L$0 = v7_3;
                                                                            v6_0.L$1 = v3_3;
                                                                            v6_0.L$2 = v15_0;
                                                                            v6_0.L$3 = v9_1;
                                                                            v6_0.L$4 = v14_0;
                                                                            v6_0.L$5 = v1_25;
                                                                            v6_0.label = 11;
                                                                            Object v3_23 = v7_3;
                                                                            int v16_1 = v3_3;
                                                                            Object v4_28 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.saveMainSendMsgPersonList$default(v3_23, v4_27, 0, v6_0, 2, 0);
                                                                            if (v4_28 != v2_2) {
                                                                                v5_22 = v9_1;
                                                                                v7_1 = v15_0;
                                                                                v8_2 = v16_1;
                                                                                v9_0 = v3_23;
                                                                                v3_24 = v1_25;
                                                                                v1_1 = v4_28;
                                                                                v4_29 = v14_0;
                                                                                if (!((Boolean) v1_1).booleanValue()) {
                                                                                    Object v1_32;
                                                                                    v4_29.setThirdUserName(v3_24.getName());
                                                                                    v4_29.setThirdUserId(v3_24.getId());
                                                                                    if (!com.yunke.util.TaskAutoManager.a.k()) {
                                                                                        v1_32 = 2;
                                                                                    } else {
                                                                                        v1_32 = 1;
                                                                                    }
                                                                                    v4_29.setExecuteType(v1_32);
                                                                                    v4_29.setAppLocalityId(String.valueOf(System.currentTimeMillis()));
                                                                                    v4_29.setFriendType(1);
                                                                                    if ((android.text.TextUtils.isEmpty(v8_2.getSenderName())) || (!kotlin.text.StringsKt.startsWith$default(v8_2.getSenderName(), "wxid_", 0, 2, 0))) {
                                                                                        int v10_1 = v8_2.getSenderName();
                                                                                        String v11_1 = v5_22.element;
                                                                                        v6_0.L$0 = v9_0;
                                                                                        v6_0.L$1 = v8_2;
                                                                                        v6_0.L$2 = v7_1;
                                                                                        v6_0.L$3 = v5_22;
                                                                                        v6_0.L$4 = v4_29;
                                                                                        v6_0.L$5 = v3_24;
                                                                                        v6_0.label = 15;
                                                                                        v18_1 = v8_2;
                                                                                        int v19_1 = v9_0;
                                                                                        v20_0 = 1;
                                                                                        String v14_6 = v6_0;
                                                                                        v21_0 = 0;
                                                                                        com.yunke.common.net.entity.FriendVerificationTemplateModel v23_1 = v4_29;
                                                                                        Object v24_1 = v5_22;
                                                                                        v1_39 = 0;
                                                                                        v22_1 = v7_1;
                                                                                        kotlin.jvm.internal.Ref$IntRef v17_2 = v3_24;
                                                                                        v3_26 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, "", "", v10_1, "", 0, 0, 1, v11_1, 0, 0, v14_6, 816, 0);
                                                                                        v6_20 = v14_6;
                                                                                        if (v3_26 != v2_2) {
                                                                                            v5_24 = v17_2;
                                                                                            v8_7 = v19_1;
                                                                                            v7_17 = v23_1;
                                                                                            v4_31 = v24_1;
                                                                                            if (!((Boolean) v3_26).booleanValue()) {
                                                                                                Object v3_29 = v8_7;
                                                                                                int v8_11 = v4_31.element;
                                                                                                v6_20.L$0 = v1_39;
                                                                                                v6_20.L$1 = v1_39;
                                                                                                v6_20.L$2 = v1_39;
                                                                                                v6_20.L$3 = v1_39;
                                                                                                v6_20.L$4 = v1_39;
                                                                                                v6_20.L$5 = v1_39;
                                                                                                v6_20.label = 17;
                                                                                                if (v3_29.send(v18_1, 0, v5_24, v7_17, v8_11, v6_20) != v2_2) {
                                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_0);
                                                                                                } else {
                                                                                                    return v2_2;
                                                                                                }
                                                                                            } else {
                                                                                                v6_20.L$0 = v1_39;
                                                                                                v6_20.L$1 = v1_39;
                                                                                                v6_20.L$2 = v1_39;
                                                                                                v6_20.L$3 = v1_39;
                                                                                                v6_20.L$4 = v1_39;
                                                                                                v6_20.L$5 = v1_39;
                                                                                                v6_20.label = 16;
                                                                                                v1_1 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.toSendModelAll$default(v8_7, v18_1, v5_24, v7_17, v22_1, 0, v6_20, 16, 0);
                                                                                                if (v1_1 != v2_2) {
                                                                                                    if (((Boolean) v1_1).booleanValue()) {
                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_0);
                                                                                                    } else {
                                                                                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v21_0);
                                                                                                    }
                                                                                                } else {
                                                                                                    return v2_2;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    } else {
                                                                                        int v10_4 = com.yunke.helper.UiApp.mContext;
                                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_4, "mContext");
                                                                                        com.yunke.helper.script.util.WechatScriptUtil.a.R(v10_4, "", v8_2.getSenderName());
                                                                                        int v10_5 = v5_22.element;
                                                                                        v6_0.L$0 = v9_0;
                                                                                        v6_0.L$1 = v8_2;
                                                                                        v6_0.L$2 = v7_1;
                                                                                        v6_0.L$3 = v5_22;
                                                                                        v6_0.L$4 = v4_29;
                                                                                        v6_0.L$5 = v3_24;
                                                                                        v6_0.label = 12;
                                                                                        if (com.yunke.helper.script.util.MultipleAccountSelectionUtil.a.y("微信", v10_5, v6_0) != v2_2) {
                                                                                            v6_0.L$0 = v9_0;
                                                                                            v6_0.L$1 = v8_2;
                                                                                            v6_0.L$2 = v7_1;
                                                                                            v6_0.L$3 = v5_22;
                                                                                            v6_0.L$4 = v4_29;
                                                                                            v6_0.L$5 = v3_24;
                                                                                            v6_0.label = 13;
                                                                                            if (kotlinx.coroutines.DelayKt.delay(3000, v6_0) != v2_2) {
                                                                                                v1_52 = v5_22;
                                                                                                v5_28 = v3_24;
                                                                                                v3_33 = v9_0;
                                                                                                Object v1_53 = v1_52.element;
                                                                                                v6_0.L$0 = 0;
                                                                                                v6_0.L$1 = 0;
                                                                                                v6_0.L$2 = 0;
                                                                                                v6_0.L$3 = 0;
                                                                                                v6_0.L$4 = 0;
                                                                                                v6_0.L$5 = 0;
                                                                                                v6_0.label = 14;
                                                                                                Object v1_54 = v3_33.toSendModelAll(v8_2, v5_28, v4_29, v7_1, v1_53, v6_0);
                                                                                                if (v1_54 != v2_2) {
                                                                                                    return v1_54;
                                                                                                } else {
                                                                                                    return v2_2;
                                                                                                }
                                                                                            } else {
                                                                                                return v2_2;
                                                                                            }
                                                                                        } else {
                                                                                            return v2_2;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.helper.autoTask.AiAutoDBUtil.a.j(v8_2);
                                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                                                                }
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                        }
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                } else {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "----当前没有登录----");
                                        com.yunke.rpa.api.By.a.U();
                                        v9_2.L$0 = 0;
                                        v9_2.L$1 = 0;
                                        v9_2.L$2 = 0;
                                        v9_2.L$3 = 0;
                                        v9_2.label = 5;
                                        if (v6_10.sleepThree(1000, v9_2) != v2_2) {
                                        } else {
                                            return v2_2;
                                        }
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                v3_15 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                Object v4_15 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                v5_15 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_2 = v4_15;
                break;
            case 2:
                v3_15 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                Object v4_13 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                kotlin.jvm.internal.Ref$IntRef v5_13 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_10 = v5_13;
                v5_9 = v4_13;
                break;
            case 3:
                v3_10 = ((kotlin.jvm.internal.Ref$IntRef) v9_2.L$3);
                v4_9 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                v5_9 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                v6_10 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 4:
                v3_10 = ((kotlin.jvm.internal.Ref$IntRef) v9_2.L$3);
                v4_9 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                v5_9 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                v6_10 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 6:
                v3_10 = ((kotlin.jvm.internal.Ref$IntRef) v9_2.L$3);
                v4_9 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                v5_9 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                v6_10 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 7:
                v3_7 = ((kotlin.jvm.internal.Ref$IntRef) v9_2.L$3);
                v4_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                v5_6 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                String v6_8 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_3 = v6_8;
                v6_0 = v9_2;
                break;
            case 8:
                v3_7 = ((kotlin.jvm.internal.Ref$IntRef) v9_2.L$3);
                v4_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                v5_6 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                String v6_6 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_3 = v6_6;
                v6_0 = v9_2;
                break;
            case 9:
                Object v3_5 = ((kotlin.jvm.internal.Ref$IntRef) v9_2.L$3);
                Object v4_3 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                kotlin.jvm.internal.Ref$IntRef v5_3 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                String v6_4 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_4 = v3_5;
                v3_3 = v5_3;
                v5_4 = v4_3;
                v7_3 = v6_4;
                v6_0 = v9_2;
                break;
            case 10:
                Object v3_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_2.L$4);
                Object v4_1 = ((kotlin.jvm.internal.Ref$IntRef) v9_2.L$3);
                kotlin.jvm.internal.Ref$IntRef v5_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                String v6_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                v7_3 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_0 = v3_1;
                v3_3 = v6_2;
                v6_0 = v9_2;
                v15_0 = v5_1;
                v9_1 = v4_1;
                break;
            case 11:
                v3_24 = ((com.yunke.repository.model.TiktokSendActionModel) v9_2.L$5);
                v4_29 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_2.L$4);
                v5_22 = ((kotlin.jvm.internal.Ref$IntRef) v9_2.L$3);
                String v6_30 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                com.yunke.common.net.entity.FriendVerificationTemplateModel v7_0 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                int v8_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v7_1 = v6_30;
                v6_0 = v9_2;
                v9_0 = v8_1;
                v8_2 = v7_0;
                break;
            case 12:
                v3_24 = ((com.yunke.repository.model.TiktokSendActionModel) v9_2.L$5);
                v4_29 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_2.L$4);
                v5_22 = ((kotlin.jvm.internal.Ref$IntRef) v9_2.L$3);
                String v6_28 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                com.yunke.common.net.entity.FriendVerificationTemplateModel v7_23 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                int v8_17 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v7_1 = v6_28;
                v6_0 = v9_2;
                v9_0 = v8_17;
                v8_2 = v7_23;
                break;
            case 13:
                Object v3_32 = ((com.yunke.repository.model.TiktokSendActionModel) v9_2.L$5);
                v4_29 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_2.L$4);
                kotlin.jvm.internal.Ref$IntRef v5_27 = ((kotlin.jvm.internal.Ref$IntRef) v9_2.L$3);
                String v6_26 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                com.yunke.common.net.entity.FriendVerificationTemplateModel v7_21 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                int v8_15 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_52 = v5_27;
                v5_28 = v3_32;
                v3_33 = v8_15;
                v8_2 = v7_21;
                v7_1 = v6_26;
                v6_0 = v9_2;
                break;
            case 14:
                kotlin.ResultKt.throwOnFailure(v1_1);
                return v1_1;
            case 15:
                Object v3_20 = ((com.yunke.repository.model.TiktokSendActionModel) v9_2.L$5);
                Object v4_24 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_2.L$4);
                kotlin.jvm.internal.Ref$IntRef v5_19 = ((kotlin.jvm.internal.Ref$IntRef) v9_2.L$3);
                String v6_19 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_2.L$2);
                com.yunke.common.net.entity.FriendVerificationTemplateModel v7_15 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_2.L$1);
                v8_7 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_2.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v22_1 = v6_19;
                v18_1 = v7_15;
                v6_20 = v9_2;
                v20_0 = 1;
                v21_0 = 0;
                v7_17 = v4_24;
                v4_31 = v5_19;
                v5_24 = v3_20;
                v3_26 = v1_1;
                v1_39 = 0;
                break;
            case 16:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v20_0 = 1;
                v21_0 = 0;
                break;
            case 17:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v20_0 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v20_0);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    private final Object toSendModelAll(com.yunke.repository.db.table.NotificationMessageModel p18, com.yunke.repository.model.TiktokSendActionModel p19, com.yunke.common.net.entity.FriendVerificationTemplateModel p20, com.yunke.common.net.AutoMaticFriendVerificationModel p21, int p22, kotlin.coroutines.Continuation p23)
    {
        Object v2_1;
        if (!(p23 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toSendModelAll$1)) {
            v2_1 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toSendModelAll$1(this, p23);
        } else {
            v2_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toSendModelAll$1) p23);
            Object v3_20 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toSendModelAll$1) p23).label;
            if ((v3_20 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toSendModelAll$1) p23).label = (v3_20 - -2147483648);
            }
        }
        int v9_0 = v2_1;
        int v5_14;
        int v8_1;
        Object v1_3;
        int v6_1;
        int v10_4;
        Object v3_3;
        Object v1_6;
        Object v4_1;
        int v8_5;
        int v10_8;
        int v6_5;
        int v5_1;
        int v7_11;
        Object v3_7;
        int v7_12;
        Object v4_4;
        Object v3_0;
        Object v4_6;
        int v5_5;
        int v7_15;
        Object v4_7;
        Object v2_4;
        int v5_6;
        int v7_1;
        Object v1_17;
        int v5_10;
        Object v12_5;
        Object v1_4 = v9_0.result;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v9_0.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_4);
                v9_0.L$0 = this;
                v1_3 = p18;
                v9_0.L$1 = p18;
                v3_3 = p19;
                v9_0.L$2 = p19;
                v4_4 = p20;
                v9_0.L$3 = p20;
                v5_5 = p21;
                v9_0.L$4 = p21;
                v6_5 = p22;
                v9_0.I$0 = p22;
                v9_0.label = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v9_0) != v2_2) {
                    v8_1 = this;
                    int v7_9 = com.yunke.rpa.api.By.a.S0(v1_3.getMessageContent()).w0(1);
                    v9_0.L$0 = v8_1;
                    v9_0.L$1 = v1_3;
                    v9_0.L$2 = v3_3;
                    v9_0.L$3 = v4_4;
                    v9_0.L$4 = v5_5;
                    v9_0.I$0 = v6_5;
                    v9_0.label = 2;
                    int v7_10 = v7_9.l0(1000, v9_0);
                    if (v7_10 != v2_2) {
                        v7_1 = v1_3;
                        v1_4 = v7_10;
                        v6_1 = v3_3;
                        v3_0 = v6_5;
                        v5_1 = v4_4;
                        v4_1 = v5_5;
                        if (((com.yunke.rpa.uni.UiObject) v1_4) == null) {
                            v1_6 = v7_1;
                            v7_11 = v5_1;
                            v5_6 = 0;
                            if (v5_6 != 0) {
                                v9_0.L$0 = v8_1;
                                v9_0.L$1 = v1_6;
                                v9_0.L$2 = v6_1;
                                v9_0.L$3 = v7_11;
                                v9_0.L$4 = v4_1;
                                v9_0.I$0 = v3_0;
                                v9_0.label = 6;
                                if (v8_1.toVerificationPage(v4_1, v1_6, v7_11, v9_0) != v2_2) {
                                    v5_10 = v7_11;
                                    v7_12 = v1_6;
                                    v9_0.L$0 = v8_1;
                                    v9_0.L$1 = v7_12;
                                    v9_0.L$2 = v6_1;
                                    v9_0.L$3 = v5_10;
                                    v9_0.L$4 = v4_1;
                                    v9_0.I$0 = v3_0;
                                    v9_0.label = 7;
                                    if (v8_1.isSendPage(v7_12, v9_0) != v2_2) {
                                        Object v1_12 = v5_10.getThirdFriendName();
                                        v9_0.L$0 = v8_1;
                                        v9_0.L$1 = v7_12;
                                        v9_0.L$2 = v6_1;
                                        v9_0.L$3 = v5_10;
                                        v9_0.L$4 = v4_1;
                                        v9_0.I$0 = v3_0;
                                        v9_0.label = 8;
                                        v1_4 = v8_1.saveMainSendMsgPersonList(v1_12, 1, v9_0);
                                        if (v1_4 != v2_2) {
                                            int v8_4 = v5_10;
                                            int v5_11 = v7_12;
                                            int v7_13 = v8_1;
                                            if (!((Boolean) v1_4).booleanValue()) {
                                                v9_0.L$0 = v7_13;
                                                v9_0.L$1 = v5_11;
                                                v9_0.L$2 = v6_1;
                                                v9_0.L$3 = v8_4;
                                                v9_0.L$4 = 0;
                                                v9_0.I$0 = v3_0;
                                                v9_0.label = 9;
                                                v10_4 = v9_0;
                                                int v9_1 = v3_0;
                                                Object v3_6 = v7_13;
                                                v1_4 = v3_6.sendMessage(v4_1, v5_11, v6_1, 0, v8_4, v9_1, v10_4);
                                                if (v1_4 != v2_2) {
                                                    v4_7 = v3_6;
                                                    v7_15 = v8_4;
                                                    v3_7 = v9_1;
                                                    v8_5 = v5_11;
                                                    v1_17 = ((Boolean) v1_4).booleanValue();
                                                    int v5_13 = com.yunke.helper.script.util.BusinessCardRotationManager.a;
                                                    int v9_2 = v5_13.d();
                                                    StringBuilder v14_3 = ((String) v9_2.component1());
                                                    int v9_4 = ((String) v9_2.component2());
                                                    String v15_0 = com.yunke.helper.script.Script.a;
                                                    String v13_1 = v15_0.n();
                                                    Object v12_2 = new StringBuilder();
                                                    v12_2.append("获取到企微名片信息: searchName=");
                                                    v12_2.append(v14_3);
                                                    v12_2.append(", workName=");
                                                    v12_2.append(v9_4);
                                                    com.yunke.util.j.a(v13_1, v12_2.toString());
                                                    int v11_4 = v15_0.n();
                                                    int v5_15 = v5_13.g();
                                                    Object v12_4 = new StringBuilder();
                                                    v12_4.append("当前名片状态: ");
                                                    v12_4.append(v5_15);
                                                    com.yunke.util.j.a(v11_4, v12_4.toString());
                                                    if ((v1_17 == null) || ((android.text.TextUtils.isEmpty(v7_15.getThirdFriendName())) || ((android.text.TextUtils.isEmpty(v14_3)) || (android.text.TextUtils.isEmpty(v9_4))))) {
                                                        int v9_5 = v10_4;
                                                        int v10_5 = v4_7;
                                                        if (v1_17 == null) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_17);
                                                        } else {
                                                            v9_5.L$0 = 0;
                                                            v9_5.L$1 = 0;
                                                            v9_5.L$2 = 0;
                                                            v9_5.L$3 = 0;
                                                            v9_5.Z$0 = v1_17;
                                                            v9_5.label = 12;
                                                            if (com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.send$default(v10_5, v8_5, 1, v6_1, v7_15, 0, v9_5, 16, 0) != v2_2) {
                                                                v2_4 = v1_17;
                                                                v1_17 = v2_4;
                                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_17);
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        int v5_22 = v7_15.getThirdFriendName();
                                                        v10_4.L$0 = v4_7;
                                                        v10_4.L$1 = v8_5;
                                                        v10_4.L$2 = v6_1;
                                                        v10_4.L$3 = v7_15;
                                                        v10_4.L$4 = v14_3;
                                                        v10_4.L$5 = v9_4;
                                                        v10_4.Z$0 = v1_17;
                                                        v10_4.label = 10;
                                                        int v18_1 = v4_7;
                                                        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg v22_1 = v9_4;
                                                        int v23_1 = v10_4;
                                                        StringBuilder v20_1 = v14_3;
                                                        Object v3_12 = v18_1.toSendWorkWechat(v3_7, v20_1, v5_22, v22_1, v23_1);
                                                        v10_8 = v18_1;
                                                        v5_14 = v20_1;
                                                        v4_6 = v22_1;
                                                        v9_0 = v23_1;
                                                        if (v3_12 != v2_2) {
                                                            v12_5 = v1_17;
                                                            v1_4 = v3_12;
                                                            Object v3_13 = v10_8;
                                                            Object v1_18 = ((String) v1_4);
                                                            if (!android.text.TextUtils.isEmpty(v1_18)) {
                                                                v7_15.setWecoms(kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.WecomModel(v5_14, v4_6, 0)));
                                                                int v10_14 = com.yunke.helper.script.Script.a.n();
                                                                StringBuilder v14_6 = new StringBuilder();
                                                                v14_6.append("企微名片发送失败(被动添加场景)，记录失败信息: nickname=");
                                                                v14_6.append(v5_14);
                                                                v14_6.append(", companyName=");
                                                                v14_6.append(v4_6);
                                                                v14_6.append("---backMsg名片状态=");
                                                                v14_6.append(v1_18);
                                                                com.yunke.util.j.a(v10_14, v14_6.toString());
                                                            } else {
                                                                v7_15.setWecoms(kotlin.collections.CollectionsKt.listOf(new com.yunke.common.net.WecomModel(v5_14, v4_6, 1)));
                                                                int v10_19 = com.yunke.helper.script.Script.a.n();
                                                                StringBuilder v14_9 = new StringBuilder();
                                                                v14_9.append("保存企微名片信息(被动添加场景): nickname=");
                                                                v14_9.append(v5_14);
                                                                v14_9.append(", companyName=");
                                                                v14_9.append(v4_6);
                                                                v14_9.append("---backMsg名片状态=");
                                                                v14_9.append(v1_18);
                                                                com.yunke.util.j.a(v10_19, v14_9.toString());
                                                            }
                                                            v9_0.L$0 = 0;
                                                            v9_0.L$1 = 0;
                                                            v9_0.L$2 = 0;
                                                            v9_0.L$3 = 0;
                                                            v9_0.L$4 = 0;
                                                            v9_0.L$5 = 0;
                                                            v9_0.Z$0 = v12_5;
                                                            v9_0.label = 11;
                                                            if (com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.send$default(v3_13, v8_5, 1, v6_1, v7_15, 0, v9_0, 16, 0) != v2_2) {
                                                                v2_4 = v12_5;
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                com.yunke.helper.autoTask.AiAutoDBUtil.a.j(v5_11);
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                            }
                                        } else {
                                            return v2_2;
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送页没有找到需要发送的节点,下一个");
                                v9_0.L$0 = 0;
                                v9_0.L$1 = 0;
                                v9_0.L$2 = 0;
                                v9_0.L$3 = 0;
                                v9_0.L$4 = 0;
                                v9_0.label = 5;
                                if (com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.send$default(v8_1, v1_6, 0, v6_1, v7_11, 0, v9_0, 16, 0) != v2_2) {
                                } else {
                                    return v2_2;
                                }
                            }
                        } else {
                            int v10_2 = v7_1.getMessageContent();
                            v9_0.L$0 = v8_1;
                            v9_0.L$1 = v7_1;
                            v9_0.L$2 = v6_1;
                            v9_0.L$3 = v5_1;
                            v9_0.L$4 = v4_1;
                            v9_0.I$0 = v3_0;
                            v9_0.label = 3;
                            v1_4 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.isEndAddMsg(v10_2, v9_0);
                            if (v1_4 != v2_2) {
                                v7_11 = v5_1;
                                int v5_7 = v7_1;
                                if (android.text.TextUtils.isEmpty(((String) v1_4))) {
                                    v1_6 = v5_7;
                                    v5_6 = kotlin.Unit.INSTANCE;
                                } else {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "发送页找到需要发送的节点,但是没在最后");
                                    v9_0.L$0 = 0;
                                    v9_0.L$1 = 0;
                                    v9_0.L$2 = 0;
                                    v9_0.L$3 = 0;
                                    v9_0.L$4 = 0;
                                    v9_0.label = 4;
                                    if (com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.send$default(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE, v5_7, 0, v6_1, v7_11, 0, v9_0, 16, 0) != v2_2) {
                                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                Object v3_2 = v9_0.I$0;
                Object v4_3 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_0.L$4);
                int v5_4 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_0.L$3);
                int v6_4 = ((com.yunke.repository.model.TiktokSendActionModel) v9_0.L$2);
                int v7_4 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_0.L$1);
                v8_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v6_5 = v3_2;
                v3_3 = v6_4;
                v5_5 = v4_3;
                v4_4 = v5_4;
                v1_3 = v7_4;
                break;
            case 2:
                v3_0 = v9_0.I$0;
                v4_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_0.L$4);
                v5_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_0.L$3);
                v6_1 = ((com.yunke.repository.model.TiktokSendActionModel) v9_0.L$2);
                v7_1 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_0.L$1);
                v8_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 3:
                v3_0 = v9_0.I$0;
                v4_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_0.L$4);
                v5_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_0.L$3);
                v6_1 = ((com.yunke.repository.model.TiktokSendActionModel) v9_0.L$2);
                v7_1 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_0.L$1);
                v8_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_4);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 6:
                v3_0 = v9_0.I$0;
                v4_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_0.L$4);
                v5_10 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_0.L$3);
                v6_1 = ((com.yunke.repository.model.TiktokSendActionModel) v9_0.L$2);
                v7_12 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_0.L$1);
                v8_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 7:
                v3_0 = v9_0.I$0;
                v4_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_0.L$4);
                v5_10 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_0.L$3);
                v6_1 = ((com.yunke.repository.model.TiktokSendActionModel) v9_0.L$2);
                v7_12 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_0.L$1);
                v8_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 8:
                v3_0 = v9_0.I$0;
                v4_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v9_0.L$4);
                v5_10 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_0.L$3);
                v6_1 = ((com.yunke.repository.model.TiktokSendActionModel) v9_0.L$2);
                v7_12 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_0.L$1);
                v8_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            case 9:
                v3_7 = v9_0.I$0;
                Object v4_11 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_0.L$3);
                int v5_26 = ((com.yunke.repository.model.TiktokSendActionModel) v9_0.L$2);
                int v6_9 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_0.L$1);
                int v7_19 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v7_15 = v4_11;
                v4_7 = v7_19;
                v8_5 = v6_9;
                v10_4 = v9_0;
                v6_1 = v5_26;
                break;
            case 10:
                Object v3_5 = v9_0.Z$0;
                v4_6 = ((String) v9_0.L$5);
                v5_14 = ((String) v9_0.L$4);
                int v6_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v9_0.L$3);
                int v7_17 = ((com.yunke.repository.model.TiktokSendActionModel) v9_0.L$2);
                v8_5 = ((com.yunke.repository.db.table.NotificationMessageModel) v9_0.L$1);
                v10_8 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v9_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_4);
                v7_15 = v6_7;
                v6_1 = v7_17;
                v12_5 = v3_5;
                break;
            case 11:
            case 12:
                v2_4 = v9_0.Z$0;
                kotlin.ResultKt.throwOnFailure(v1_4);
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    static synthetic Object toSendModelAll$default(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p7, com.yunke.repository.db.table.NotificationMessageModel p8, com.yunke.repository.model.TiktokSendActionModel p9, com.yunke.common.net.entity.FriendVerificationTemplateModel p10, com.yunke.common.net.AutoMaticFriendVerificationModel p11, int p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 16) != 0) {
            p12 = 0;
        }
        return p7.toSendModelAll(p8, p9, p10, p11, p12, p13);
    }

    public static synthetic Object toSendWorkWechat$default(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p0, int p1, String p2, String p3, String p4, kotlin.coroutines.Continuation p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = 0;
        }
        return p0.toSendWorkWechat(p1, p2, p3, p4, p5);
    }

    private final Object toVerificationPage(com.yunke.common.net.AutoMaticFriendVerificationModel p11, com.yunke.repository.db.table.NotificationMessageModel p12, com.yunke.common.net.entity.FriendVerificationTemplateModel p13, kotlin.coroutines.Continuation p14)
    {
        String v0_3;
        if (!(p14 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toVerificationPage$1)) {
            v0_3 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toVerificationPage$1(this, p14);
        } else {
            v0_3 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toVerificationPage$1) p14);
            Object v1_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toVerificationPage$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toVerificationPage$1) p14).label = (v1_2 - -2147483648);
            }
        }
        int v2_1;
        boolean v11_4;
        boolean v11_3;
        String v14_3 = v0_3.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_2 = v0_3.label;
        if (v2_2 == 0) {
            String v14_9;
            kotlin.ResultKt.throwOnFailure(v14_3);
            String v14_8 = com.yunke.helper.script.Script.a.n();
            int v2_4 = com.yunke.util.GsonUtils.a.d(p12);
            StringBuilder v8_1 = new StringBuilder();
            v8_1.append("sendModel===");
            v8_1.append(v2_4);
            com.yunke.util.j.a(v14_8, v8_1.toString());
            if (p12 == null) {
                v14_9 = 0;
            } else {
                v14_9 = p12.getSenderName();
            }
            p13.setThirdFriendName(String.valueOf(v14_9));
            if ((android.text.TextUtils.isEmpty(p11.getRemarks())) && (android.text.TextUtils.isEmpty(p11.getLabel()))) {
                if (p12 != null) {
                    if (!com.yunke.helper.script.util.WechatChattingManager.a.y(p12.getSenderName())) {
                        boolean v11_13 = p12.getSenderName();
                        if ((!v11_13) || ((v11_13.length() == 0) || (!kotlin.text.StringsKt.startsWith$default(p12.getSenderName(), "wxid_", 0, 2, 0)))) {
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                    v0_3.L$0 = this;
                    v0_3.L$1 = p13;
                    v0_3.label = 3;
                    if (this.isSendPage(p12, v0_3) != v1_1) {
                        v11_3 = this;
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在获取客户昵称...");
                        v0_3.L$0 = p13;
                        v0_3.L$1 = 0;
                        v0_3.label = 4;
                        v14_3 = v11_3.getName(v0_3);
                        if (v14_3 != v1_1) {
                            v11_4 = p13;
                            String v14_6 = ((String) v14_3);
                            if (v14_6.length() <= 0) {
                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "获取客户昵称失败");
                            } else {
                                String v12_7 = com.yunke.helper.script.Script.a.n();
                                String v13_3 = new StringBuilder();
                                v13_3.append("成功获取客户昵称: ");
                                v13_3.append(v14_6);
                                com.yunke.util.j.a(v12_7, v13_3.toString());
                                v11_4.setThirdFriendName(v14_6);
                            }
                        } else {
                            return v1_1;
                        }
                    }
                }
            } else {
                v0_3.L$0 = this;
                v0_3.L$1 = p11;
                v0_3.L$2 = p12;
                v0_3.L$3 = p13;
                v0_3.label = 1;
                v14_3 = com.yunke.helper.script.util.WechatScriptUtil.a.Q(v0_3);
                if (v14_3 != v1_1) {
                    v2_1 = this;
                    if (((Boolean) v14_3).booleanValue()) {
                        v0_3.L$0 = 0;
                        v0_3.L$1 = 0;
                        v0_3.L$2 = 0;
                        v0_3.L$3 = 0;
                        v0_3.label = 2;
                        v14_3 = v2_1.updateNameAddFriend(p11, p12, p13, v0_3);
                        if (v14_3 != v1_1) {
                            ((Boolean) v14_3).getClass();
                        }
                    }
                }
            }
        } else {
            if (v2_2 == 1) {
                p13 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v0_3.L$3);
                p12 = ((com.yunke.repository.db.table.NotificationMessageModel) v0_3.L$2);
                p11 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_3.L$1);
                v2_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v0_3.L$0);
                kotlin.ResultKt.throwOnFailure(v14_3);
            } else {
                if (v2_2 == 2) {
                    kotlin.ResultKt.throwOnFailure(v14_3);
                } else {
                    if (v2_2 == 3) {
                        p13 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v0_3.L$1);
                        v11_3 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v0_3.L$0);
                        kotlin.ResultKt.throwOnFailure(v14_3);
                    } else {
                        if (v2_2 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            v11_4 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v0_3.L$0);
                            kotlin.ResultKt.throwOnFailure(v14_3);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object updateNameAddFriend(com.yunke.common.net.AutoMaticFriendVerificationModel p21, com.yunke.repository.db.table.NotificationMessageModel p22, com.yunke.common.net.entity.FriendVerificationTemplateModel p23, kotlin.coroutines.Continuation p24)
    {
        String v2_1;
        if (!(p24 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$updateNameAddFriend$1)) {
            v2_1 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$updateNameAddFriend$1(this, p24);
        } else {
            v2_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$updateNameAddFriend$1) p24);
            String v3_30 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$updateNameAddFriend$1) p24).label;
            if ((v3_30 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$updateNameAddFriend$1) p24).label = (v3_30 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$updateNameAddFriend$1 v6_0 = v2_1;
        String v7_1;
        com.yunke.helper.script.Script v8_16;
        String v7_21;
        int v24_1;
        com.yunke.helper.script.Script v8_18;
        int v15;
        String v4_0;
        Object v1_28;
        int v5_15;
        com.yunke.helper.script.Script v8_1;
        String v3_18;
        int v5_18;
        com.yunke.helper.script.Script v8_4;
        long v11_1;
        String v3_20;
        String v3_2;
        int v5_2;
        int v5_19;
        String v3_21;
        com.yunke.helper.script.Script v8_6;
        String v4_6;
        String v7_28;
        int v5_21;
        int v5_4;
        String v3_5;
        String v3_24;
        com.yunke.helper.script.Script v8_9;
        String v4_9;
        String v7_32;
        int v5_8;
        Object v1_3;
        String v3_10;
        int v5_11;
        com.yunke.helper.script.Script v8_14;
        Object v1_1 = v6_0.result;
        String v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v6_0.L$0 = this;
                v1_3 = p21;
                v6_0.L$1 = p21;
                v3_10 = p22;
                v6_0.L$2 = p22;
                v5_11 = p23;
                v6_0.L$3 = p23;
                v6_0.label = 1;
                if (kotlinx.coroutines.DelayKt.delay(1500, v6_0) != v2_2) {
                    v8_9 = this;
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "准备修改updateName---");
                    String v4_4 = com.yunke.rpa.api.By.a.q("android.widget.Button").v("更多信息");
                    v6_0.L$0 = v8_9;
                    v6_0.L$1 = v1_3;
                    v6_0.L$2 = v3_10;
                    v6_0.L$3 = v5_11;
                    v6_0.label = 2;
                    String v4_5 = v4_4.l0(2000, v6_0);
                    if (v4_5 != v2_2) {
                        v5_8 = v1_3;
                        v1_1 = v4_5;
                        v4_0 = v3_10;
                        v3_5 = v5_11;
                        String v7_16 = v8_9;
                        Object v1_4 = ((com.yunke.rpa.uni.UiObject) v1_1);
                        if (v1_4 == null) {
                            v24_1 = 0;
                            v15 = 0;
                            v4_6 = 0;
                            v7_1 = v5_8;
                            v8_6 = v7_16;
                            v5_4 = v4_0;
                            if (v4_6 != null) {
                                v6_0.L$0 = v8_6;
                                v6_0.L$1 = v7_1;
                                v6_0.L$2 = v5_4;
                                v6_0.L$3 = v3_5;
                                v6_0.label = 5;
                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                    v6_0.L$0 = v8_6;
                                    v6_0.L$1 = v7_1;
                                    v6_0.L$2 = v5_4;
                                    v6_0.L$3 = v3_5;
                                    v6_0.label = 6;
                                    v1_1 = v8_6.checkInterrupt(v6_0);
                                    if (v1_1 != v2_2) {
                                        v8_4 = v3_5;
                                        v3_2 = v5_4;
                                        v5_2 = v8_6;
                                        v4_9 = v7_1;
                                        if (!((Boolean) v1_1).booleanValue()) {
                                            if (android.text.TextUtils.isEmpty(v4_9.getRemarks())) {
                                                String v16 = v4_9;
                                                Object v1_20 = com.yunke.helper.script.Script.a;
                                                String v7_22 = v1_20.n();
                                                String v9_8 = v4_9.getLabel();
                                                long v11_7 = new StringBuilder();
                                                v11_7.append("model.label===");
                                                v11_7.append(v9_8);
                                                com.yunke.util.j.a(v7_22, v11_7.toString());
                                                if (android.text.TextUtils.isEmpty(v4_9.getLabel())) {
                                                    v6_0.L$0 = v5_2;
                                                    v6_0.L$1 = v3_2;
                                                    v6_0.L$2 = v15;
                                                    v6_0.L$3 = v15;
                                                    v6_0.label = 17;
                                                    if (com.yunke.helper.script.util.WechatScriptUtil.a.n0(v6_0) != v2_2) {
                                                        v6_0.L$0 = v15;
                                                        v6_0.L$1 = v15;
                                                        v6_0.label = 18;
                                                        if (v5_2.isSendPage(v3_2, v6_0) != v2_2) {
                                                            v11_1 = 1;
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_1);
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("去添加标签");
                                                    com.yunke.util.j.a(v1_20.n(), "准备去添加标签");
                                                    if (!android.text.TextUtils.isEmpty(v4_9.getRemarks())) {
                                                        v7_28 = v4_9;
                                                        Object v1_36 = v7_28.getLabel();
                                                        v6_0.L$0 = v5_2;
                                                        v6_0.L$1 = v7_28;
                                                        v6_0.L$2 = v3_2;
                                                        v6_0.L$3 = v8_4;
                                                        v6_0.label = 15;
                                                        v1_1 = v5_2.addLab(v1_36, v6_0);
                                                        if (v1_1 != v2_2) {
                                                            v5_19 = v3_2;
                                                            v3_20 = v8_4;
                                                            v8_16 = v5_2;
                                                            if (((Boolean) v1_1).booleanValue()) {
                                                                v3_20.setLabel(v7_28.getLabel());
                                                            }
                                                            v6_0.L$0 = v8_16;
                                                            v6_0.L$1 = v5_19;
                                                            v6_0.L$2 = v15;
                                                            v6_0.L$3 = v15;
                                                            v6_0.label = 16;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                v3_2 = v5_19;
                                                                v5_2 = v8_16;
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    } else {
                                                        Object v1_27 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("设置朋友资料").w0(1);
                                                        v6_0.L$0 = v5_2;
                                                        v6_0.L$1 = v4_9;
                                                        v6_0.L$2 = v3_2;
                                                        v6_0.L$3 = v8_4;
                                                        v6_0.label = 11;
                                                        v1_1 = v1_27.l0(2000, v6_0);
                                                        if (v1_1 != v2_2) {
                                                            v5_18 = v3_2;
                                                            v3_21 = v8_4;
                                                            v8_14 = v5_2;
                                                            v7_32 = v4_9;
                                                            v1_28 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                            if (v1_28 != null) {
                                                                String v3_22 = v1_28;
                                                                Object v1_33 = v3_21;
                                                                String v9_13 = v5_18;
                                                                com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg v10_1 = v7_32;
                                                                long v11_11 = v8_14;
                                                                if (v3_22 != null) {
                                                                    v6_0.L$0 = v11_11;
                                                                    v6_0.L$1 = v10_1;
                                                                    v6_0.L$2 = v9_13;
                                                                    v6_0.L$3 = v1_33;
                                                                    v6_0.label = 13;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v3_22, 0, 0, v6_0, 3, 0) == v2_2) {
                                                                        return v2_2;
                                                                    }
                                                                }
                                                                v3_24 = v1_33;
                                                                v5_21 = v9_13;
                                                                v7_28 = v10_1;
                                                                v8_18 = v11_11;
                                                                v6_0.L$0 = v8_18;
                                                                v6_0.L$1 = v7_28;
                                                                v6_0.L$2 = v5_21;
                                                                v6_0.L$3 = v3_24;
                                                                v6_0.label = 14;
                                                                if (kotlinx.coroutines.DelayKt.delay(2000, v6_0) != v2_2) {
                                                                    v8_4 = v3_24;
                                                                    v3_2 = v5_21;
                                                                    v5_2 = v8_18;
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                Object v1_32 = com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("设置备注和标签").w0(1);
                                                                v6_0.L$0 = v8_14;
                                                                v6_0.L$1 = v7_32;
                                                                v6_0.L$2 = v5_18;
                                                                v6_0.L$3 = v3_21;
                                                                v6_0.label = 12;
                                                                v1_1 = v1_32.l0(200, v6_0);
                                                                if (v1_1 != v2_2) {
                                                                    v1_28 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            }
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                }
                                            } else {
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在修改备注");
                                                String v7_19 = v4_9.getRemarks();
                                                String v16_2 = v3_2.getSenderName();
                                                String v17_2 = v4_9.isRemarksStart();
                                                v6_0.L$0 = v5_2;
                                                v6_0.L$1 = v4_9;
                                                v6_0.L$2 = v3_2;
                                                v6_0.L$3 = v8_4;
                                                v6_0.label = 7;
                                                Object v1_16 = v3_2;
                                                String v17_3 = v5_2;
                                                String v16_3 = v4_9;
                                                String v9_3 = v6_0;
                                                String v3_16 = com.yunke.helper.script.util.WechatScriptUtil.a.g(v7_19, v16_2, v17_2, 1, v8_4, v9_3);
                                                v6_0 = v9_3;
                                                if (v3_16 != v2_2) {
                                                    v5_15 = v1_16;
                                                    v1_1 = v3_16;
                                                    v3_18 = v8_4;
                                                    v7_21 = v16_3;
                                                    v8_1 = v17_3;
                                                    Object v1_17 = ((String) v1_1);
                                                    String v4_11 = com.yunke.helper.script.Script.a;
                                                    String v9_4 = v4_11.n();
                                                    String v12_1 = new StringBuilder();
                                                    v12_1.append("addRemarksType==");
                                                    v12_1.append(v1_17);
                                                    com.yunke.util.j.a(v9_4, v12_1.toString());
                                                    if ((v1_17 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual("没有进入到设置备注和标签页", v1_17))) {
                                                        if ((v1_17 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual("没有找到输入框", v1_17))) {
                                                            com.yunke.util.j.a(v4_11.n(), "备注修改完成");
                                                            v8_4 = v3_18;
                                                            v3_2 = v5_15;
                                                            v5_2 = v8_1;
                                                            v4_9 = v7_21;
                                                        } else {
                                                            com.yunke.rpa.api.By.a.f();
                                                            v6_0.L$0 = v15;
                                                            v6_0.L$1 = v15;
                                                            v6_0.L$2 = v15;
                                                            v6_0.L$3 = v15;
                                                            v6_0.label = 9;
                                                            if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                com.yunke.rpa.api.By.a.f();
                                                                v6_0.label = 10;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v6_0) != v2_2) {
                                                                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
                                                                } else {
                                                                    return v2_2;
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.rpa.api.By.a.f();
                                                        v6_0.L$0 = v15;
                                                        v6_0.L$1 = v15;
                                                        v6_0.L$2 = v15;
                                                        v6_0.L$3 = v15;
                                                        v6_0.label = 8;
                                                        if (kotlinx.coroutines.DelayKt.delay(500, v6_0) != v2_2) {
                                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
                                                        } else {
                                                            return v2_2;
                                                        }
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            }
                                        } else {
                                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    return v2_2;
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "进入标签页面---");
                                v6_0.L$0 = v15;
                                v6_0.L$1 = v15;
                                v6_0.L$2 = v15;
                                v6_0.L$3 = v15;
                                v6_0.label = 4;
                                if (kotlinx.coroutines.DelayKt.delay(10000, v6_0) != v2_2) {
                                } else {
                                    return v2_2;
                                }
                            }
                        } else {
                            v6_0.L$0 = v7_16;
                            v6_0.L$1 = v5_8;
                            v6_0.L$2 = v4_0;
                            v6_0.L$3 = v3_5;
                            v6_0.label = 3;
                            v24_1 = 0;
                            v15 = 0;
                            if (com.yunke.rpa.uni.UiObject.B(v1_4, 0, 0, v6_0, 3, 0) != v2_2) {
                                v7_1 = v5_8;
                                v8_6 = v7_16;
                                v5_4 = v4_0;
                                v4_6 = kotlin.Unit.INSTANCE;
                            } else {
                                return v2_2;
                            }
                        }
                    } else {
                        return v2_2;
                    }
                } else {
                    return v2_2;
                }
            case 1:
                String v3_9 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.L$3);
                int v5_10 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$2);
                String v7_7 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.L$1);
                v8_9 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v5_11 = v3_9;
                v3_10 = v5_10;
                v1_3 = v7_7;
                break;
            case 2:
                v3_5 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.L$3);
                int v5_7 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$2);
                String v7_5 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.L$1);
                v8_9 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v4_0 = v5_7;
                v5_8 = v7_5;
                break;
            case 3:
                v3_5 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.L$3);
                v5_4 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$2);
                v7_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.L$1);
                v8_6 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v24_1 = 0;
                v15 = 0;
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v24_1 = 0;
                break;
            case 5:
                v3_5 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.L$3);
                v5_4 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$2);
                v7_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.L$1);
                v8_6 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v24_1 = 0;
                v15 = 0;
                break;
            case 6:
                String v3_1 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.L$3);
                int v5_1 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$2);
                v7_1 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.L$1);
                com.yunke.helper.script.Script v8_3 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v8_4 = v3_1;
                v3_2 = v5_1;
                v5_2 = v8_3;
                v24_1 = 0;
                v15 = 0;
                break;
            case 7:
                v3_18 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.L$3);
                v5_15 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$2);
                v7_21 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.L$1);
                v8_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v24_1 = 0;
                v15 = 0;
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v24_1 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
            case 9:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v24_1 = 0;
                break;
            case 10:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v24_1 = 0;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
            case 11:
                v3_21 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.L$3);
                v5_18 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$2);
                v7_32 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.L$1);
                v8_14 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15 = 0;
                break;
            case 12:
                v3_21 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.L$3);
                v5_18 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$2);
                v7_32 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.L$1);
                v8_14 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15 = 0;
                break;
            case 13:
                v3_24 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.L$3);
                v5_21 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$2);
                v7_28 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.L$1);
                v8_18 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15 = 0;
                break;
            case 14:
                v3_24 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.L$3);
                v5_21 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$2);
                v7_28 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.L$1);
                v8_18 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15 = 0;
                break;
            case 15:
                v3_20 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v6_0.L$3);
                v5_19 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$2);
                v7_28 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v6_0.L$1);
                v8_16 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15 = 0;
                break;
            case 16:
                v3_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$1);
                v5_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15 = 0;
                break;
            case 17:
                v3_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v6_0.L$1);
                v5_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v15 = 0;
                break;
            case 18:
                kotlin.ResultKt.throwOnFailure(v1_1);
                v11_1 = 1;
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v11_1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v24_1);
    }

    public final Object addLab(String p7, kotlin.coroutines.Continuation p8)
    {
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$addLab$1 v0_2;
        if (!(p8 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$addLab$1)) {
            v0_2 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$addLab$1(this, p8);
        } else {
            v0_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$addLab$1) p8);
            Object v1_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$addLab$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$addLab$1) p8).label = (v1_2 - -2147483648);
            }
        }
        int v8_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v0_2.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v8_2);
                v0_2.L$0 = p7;
                v0_2.label = 1;
                v8_2 = com.yunke.helper.script.util.WechatScriptUtil.a.C0(v0_2);
                if (v8_2 != v1_1) {
                    int v8_8 = ((String) v8_2);
                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), String.valueOf(v8_8));
                    if (android.text.TextUtils.isEmpty(v8_8)) {
                        v0_2.L$0 = p7;
                        v0_2.label = 3;
                        if (kotlinx.coroutines.DelayKt.delay(2000, v0_2) != v1_1) {
                            int v8_15 = com.yunke.helper.script.Script.a.n();
                            StringBuilder v2_8 = new StringBuilder();
                            v2_8.append("添加标签");
                            v2_8.append(p7);
                            com.yunke.util.j.a(v8_15, v2_8.toString());
                            Object v7_18 = kotlin.collections.CollectionsKt.listOf(p7);
                            v0_2.L$0 = 0;
                            v0_2.label = 4;
                            v8_2 = com.yunke.helper.script.util.WechatScriptUtil.a.d(v7_18, v0_2);
                            if (v8_2 != v1_1) {
                                int v8_17 = ((String) v8_2);
                                if (v8_17 == 0) {
                                    v0_2.label = 7;
                                    if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_1) {
                                        com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "添加标签---------");
                                        v0_2.label = 8;
                                        if (com.yunke.helper.script.util.WechatScriptUtil.a.A0(v0_2) != v1_1) {
                                            v0_2.label = 9;
                                            if (com.yunke.helper.script.util.WechatScriptUtil.a.b0(v0_2) != v1_1) {
                                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                            } else {
                                                return v1_1;
                                            }
                                        } else {
                                            return v1_1;
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                } else {
                                    Object v7_6 = com.yunke.helper.script.Script.a.n();
                                    StringBuilder v2_1 = new StringBuilder();
                                    v2_1.append("addLabels-----");
                                    v2_1.append(v8_17);
                                    com.yunke.util.j.a(v7_6, v2_1.toString());
                                    v0_2.label = 5;
                                    if (com.yunke.helper.script.util.WechatScriptUtil.a.z(v0_2) != v1_1) {
                                        v0_2.label = 6;
                                        if (com.yunke.helper.script.util.WechatScriptUtil.a.b0(v0_2) != v1_1) {
                                        } else {
                                            return v1_1;
                                        }
                                    } else {
                                        return v1_1;
                                    }
                                }
                            } else {
                                return v1_1;
                            }
                        } else {
                            return v1_1;
                        }
                    } else {
                        v0_2.L$0 = p7;
                        v0_2.label = 2;
                        if (com.yunke.helper.script.util.WechatScriptUtil.a.C0(v0_2) != v1_1) {
                        } else {
                            return v1_1;
                        }
                    }
                } else {
                    return v1_1;
                }
            case 1:
                p7 = ((String) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 2:
                p7 = ((String) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 3:
                p7 = ((String) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 4:
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 5:
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 7:
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 8:
                kotlin.ResultKt.throwOnFailure(v8_2);
                break;
            case 9:
                kotlin.ResultKt.throwOnFailure(v8_2);
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public final boolean canUseFastSend(java.util.List p10)
    {
        String v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "list");
        if ((p10 == null) || (!p10.isEmpty())) {
            int v2_4 = p10.iterator();
            v3_0 = 0;
            while (v2_4.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.ContentModel) v2_4.next()).getType(), "1")) {
                    v3_0++;
                    if (v3_0 < null) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            v3_0 = 0;
        }
        if ((p10 == null) || (!p10.isEmpty())) {
            int v4_6 = p10.iterator();
            int v5 = 0;
            while (v4_6.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.ContentModel) v4_6.next()).getType(), "2")) {
                    v5++;
                    if (v5 < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            v5 = 0;
        }
        if ((p10 == null) || (!p10.isEmpty())) {
            int v4_8 = p10.iterator();
            int v6_5 = 0;
            while (v4_8.hasNext()) {
                boolean v7_2 = ((com.yunke.common.net.entity.ContentModel) v4_8.next());
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v7_2.getType(), "1")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v7_2.getType(), "2")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v7_2.getType(), "6")))) {
                    v6_5++;
                    if (v6_5 < 0) {
                        kotlin.collections.CollectionsKt.throwCountOverflow();
                    }
                }
            }
        } else {
            v6_5 = 0;
        }
        String v0_5 = com.yunke.helper.script.Script.a;
        int v2_3 = v0_5.n();
        int v4_9 = p10.size();
        boolean v7_6 = new StringBuilder();
        v7_6.append("快速发送检查: 文本=");
        v7_6.append(v3_0);
        v7_6.append(", 图片=");
        v7_6.append(v5);
        v7_6.append(", 其他=");
        v7_6.append(v6_5);
        v7_6.append(", 总数=");
        v7_6.append(v4_9);
        com.yunke.util.j.a(v2_3, v7_6.toString());
        if ((p10.size() != 1) || (v5 != 1)) {
            if ((v5 != 1) || (v6_5 != 0)) {
                com.yunke.util.j.a(v0_5.n(), "不满足快速发送条件，使用常规发送");
                return 0;
            } else {
                com.yunke.util.j.a(v0_5.n(), "文本+单个图片，可以使用快速发送");
                return 1;
            }
        } else {
            com.yunke.util.j.a(v0_5.n(), "只有1个图片，可以使用快速发送");
            return 1;
        }
    }

    public final Object fastSendImageOrVideo(String p17, com.yunke.helper.script.wechat.WechatShareScript$ShareType p18, kotlin.coroutines.Continuation p19)
    {
        StringBuilder v2_1;
        if (!(p19 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$fastSendImageOrVideo$1)) {
            v2_1 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$fastSendImageOrVideo$1(this, p19);
        } else {
            v2_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$fastSendImageOrVideo$1) p19);
            com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg v3_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$fastSendImageOrVideo$1) p19).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$fastSendImageOrVideo$1) p19).label = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$fastSendImageOrVideo$1 v7 = v2_1;
        try {
            android.net.Uri v0_1;
            com.yunke.rpa.uni.UiObject v4_15;
            com.yunke.rpa.uni.UiObject v4_23;
            android.net.Uri v0_6;
            int v19_1;
            String v1_9;
            int v5_16;
            int v5_11;
            com.yunke.rpa.uni.UiObject v4_11;
            android.net.Uri v11_1;
            com.yunke.rpa.uni.UiObject v4_21;
            int v5_3;
            android.net.Uri v0_8;
            int v5_18;
            android.net.Uri v0_5;
            String v1_6 = v7.result;
            StringBuilder v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (v7.label) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    String v1_1 = com.yunke.helper.script.Script.a;
                    com.yunke.rpa.uni.UiObject v4_0 = v1_1.n();
                    int v9_0 = p18.b();
                    v19_1 = 0;
                    boolean v14_1 = new StringBuilder();
                    v14_1.append("快速发送图片/视频: ");
                    v14_1.append(p17);
                    v14_1.append(", 类型: ");
                    v14_1.append(v9_0);
                    com.yunke.util.j.a(v4_0, v14_1.toString());
                    int v9_2 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "mContext");
                    v0_1 = com.yunke.helper.script.wechat.WechatShareScript.a.g(v9_2, new java.io.File(p17), p18.b());
                    if (v0_1 != null) {
                        String v1_2 = v1_1.n();
                        com.yunke.rpa.uni.UiObject v4_3 = new StringBuilder();
                        v4_3.append("uri==");
                        v4_3.append(v0_1);
                        com.yunke.util.j.c(v1_2, v4_3.toString());
                        v7.L$0 = v0_1;
                        v7.label = 1;
                        if (kotlinx.coroutines.DelayKt.delay(500, v7) != v2_2) {
                            String v1_5 = com.yunke.rpa.api.By.a.q("EditText");
                            v7.L$0 = v0_1;
                            v7.label = 2;
                            v1_6 = v1_5.l0(100, v7);
                            if (v1_6 != v2_2) {
                                if (v1_6 != null) {
                                    v1_9 = 1;
                                    v4_11 = v0_1;
                                    v0_5 = new kotlin.jvm.internal.Ref$BooleanRef();
                                    int v5_2 = com.yunke.rpa.api.By.a.q("EditText");
                                    v7.L$0 = v4_11;
                                    v7.L$1 = v0_5;
                                    v7.label = 5;
                                    v5_3 = v5_2.l0(1000, v7);
                                    if (v5_3 != v2_2) {
                                        int v5_4 = ((com.yunke.rpa.uni.UiObject) v5_3);
                                        if (v5_4 == 0) {
                                            boolean v14_6 = v0_5.element;
                                        } else {
                                            com.yunke.rpa.uni.UiObject v4_13 = v4_11.toString();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_13, "uri.toString()");
                                            v7.L$0 = v0_5;
                                            v7.L$1 = v5_4;
                                            v7.label = 6;
                                            if (v5_4.N0(v4_13, v7) != v2_2) {
                                                v4_15 = v0_5;
                                                v0_6 = v5_4;
                                                v7.L$0 = v4_15;
                                                v7.L$1 = v0_6;
                                                v7.label = 7;
                                                if (kotlinx.coroutines.DelayKt.delay(3000, v7) != v2_2) {
                                                    int v5_10 = com.yunke.rpa.api.By.a.q("Button").n0("发送").w0(v1_9);
                                                    v7.L$0 = v4_15;
                                                    v7.L$1 = v0_6;
                                                    v7.label = 8;
                                                    v5_11 = v5_10.l0(3000, v7);
                                                    if (v5_11 != v2_2) {
                                                        v11_1 = v4_15;
                                                        com.yunke.rpa.uni.UiObject v12_1 = ((com.yunke.rpa.uni.UiObject) v5_11);
                                                        if (v12_1 == null) {
                                                            v0_5 = v11_1;
                                                        } else {
                                                            com.yunke.rpa.uni.UiObject v4_19 = com.yunke.rpa.api.By.a.q("Button").n0("取消").w0(v1_9);
                                                            v7.L$0 = v11_1;
                                                            v7.L$1 = v0_6;
                                                            v7.L$2 = v12_1;
                                                            v7.label = 9;
                                                            com.yunke.rpa.uni.UiObject v4_20 = com.yunke.rpa.uni.BySelector.m0(v4_19, 0, v7, 1, 0);
                                                            if (v4_20 != v2_2) {
                                                                v5_16 = v4_20;
                                                                v4_21 = v12_1;
                                                                if (((com.yunke.rpa.uni.UiObject) v5_16) == null) {
                                                                    v5_18 = 0;
                                                                    if (v5_18 != 0) {
                                                                    } else {
                                                                        v7.L$0 = v11_1;
                                                                        v7.L$1 = 0;
                                                                        v7.L$2 = 0;
                                                                        v7.label = 11;
                                                                        if (v0_6.N0("", v7) != v2_2) {
                                                                            v0_8 = v11_1;
                                                                            v7.L$0 = v0_8;
                                                                            v7.label = 12;
                                                                            if (kotlinx.coroutines.DelayKt.delay(2000, v7) != v2_2) {
                                                                                v11_1 = v0_8;
                                                                            } else {
                                                                                return v2_2;
                                                                            }
                                                                        } else {
                                                                            return v2_2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    v7.L$0 = v11_1;
                                                                    v7.L$1 = v0_6;
                                                                    v7.L$2 = 0;
                                                                    v7.label = 10;
                                                                    if (com.yunke.rpa.uni.UiObject.B(v4_21, 0, 0, v7, 3, 0) != v2_2) {
                                                                        v4_23 = v11_1;
                                                                        v4_23.element = v1_9;
                                                                        v5_18 = kotlin.Unit.INSTANCE;
                                                                        v11_1 = v4_23;
                                                                    } else {
                                                                        return v2_2;
                                                                    }
                                                                }
                                                            } else {
                                                                return v2_2;
                                                            }
                                                        }
                                                    } else {
                                                        return v2_2;
                                                    }
                                                } else {
                                                    return v2_2;
                                                }
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                } else {
                                    String v1_8 = com.yunke.rpa.api.By.a.z("切换到键盘");
                                    v7.L$0 = v0_1;
                                    v7.label = 3;
                                    v1_6 = v1_8.l0(500, v7);
                                    if (v1_6 != v2_2) {
                                        com.yunke.rpa.uni.UiObject v4_9 = ((com.yunke.rpa.uni.UiObject) v1_6);
                                        if (v4_9 == null) {
                                        } else {
                                            v7.L$0 = v0_1;
                                            v7.label = 4;
                                            v1_9 = 1;
                                            if (com.yunke.rpa.uni.UiObject.B(v4_9, 0, 0, v7, 3, 0) != v2_2) {
                                            } else {
                                                return v2_2;
                                            }
                                        }
                                    } else {
                                        return v2_2;
                                    }
                                }
                            } else {
                                return v2_2;
                            }
                        } else {
                            return v2_2;
                        }
                    } else {
                        com.yunke.util.j.c(v1_1.n(), "插入 MediaStore 失败，无法获取 Uri");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                case 1:
                    v0_1 = ((android.net.Uri) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v19_1 = 0;
                    break;
                case 2:
                    v0_1 = ((android.net.Uri) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v19_1 = 0;
                    break;
                case 3:
                    v0_1 = ((android.net.Uri) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v19_1 = 0;
                    break;
                case 4:
                    v0_1 = ((android.net.Uri) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v1_9 = 1;
                    v19_1 = 0;
                    break;
                case 5:
                    v0_5 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.L$1);
                    v4_11 = ((android.net.Uri) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v5_3 = v1_6;
                    v1_9 = 1;
                    v19_1 = 0;
                    break;
                case 6:
                    v0_6 = ((com.yunke.rpa.uni.UiObject) v7.L$1);
                    v4_15 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v1_9 = 1;
                    v19_1 = 0;
                    break;
                case 7:
                    v0_6 = ((com.yunke.rpa.uni.UiObject) v7.L$1);
                    v4_15 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v1_9 = 1;
                    v19_1 = 0;
                    break;
                case 8:
                    v0_6 = ((com.yunke.rpa.uni.UiObject) v7.L$1);
                    v4_15 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v5_11 = v1_6;
                    v1_9 = 1;
                    v19_1 = 0;
                    break;
                case 9:
                    android.net.Uri v0_20 = ((com.yunke.rpa.uni.UiObject) v7.L$2);
                    com.yunke.rpa.uni.UiObject v4_29 = ((com.yunke.rpa.uni.UiObject) v7.L$1);
                    int v5_24 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v4_21 = v0_20;
                    v0_6 = v4_29;
                    v11_1 = v5_24;
                    v19_1 = 0;
                    v5_16 = v1_6;
                    v1_9 = 1;
                    break;
                case 10:
                    v0_6 = ((com.yunke.rpa.uni.UiObject) v7.L$1);
                    v4_23 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v1_9 = 1;
                    v19_1 = 0;
                    break;
                case 11:
                    v0_8 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v19_1 = 0;
                    break;
                case 12:
                    v0_8 = ((kotlin.jvm.internal.Ref$BooleanRef) v7.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_6);
                    v19_1 = 0;
                    break;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (android.net.Uri v0_2) {
            v19_1 = 0;
            String v1_16 = com.yunke.helper.script.Script.a.n();
            android.net.Uri v0_13 = v0_2.getMessage();
            StringBuilder v2_5 = new StringBuilder();
            v2_5.append("快速发送图片/视频异常: ");
            v2_5.append(v0_13);
            com.yunke.util.j.c(v1_16, v2_5.toString());
            v14_6 = v19_1;
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_6);
    }

    public final Object getMineContent(kotlin.coroutines.Continuation p37)
    {
        com.yunke.repository.model.TiktokSendActionModel v2_1;
        if (!(p37 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getMineContent$1)) {
            v2_1 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getMineContent$1(this, p37);
        } else {
            v2_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getMineContent$1) p37);
            int v3_13 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getMineContent$1) p37).label;
            if ((v3_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getMineContent$1) p37).label = (v3_13 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getMineContent$1 v6_0 = v2_1;
        String v14_2;
        int v3_6;
        StringBuilder v9_4;
        long v7_2;
        com.yunke.repository.model.TiktokSendActionModel v30_1;
        int v35_1;
        String v1_3;
        int v15_0;
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg v4_2;
        String v5_3;
        String v1_1 = v6_0.result;
        com.yunke.repository.model.TiktokSendActionModel v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v6_0.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_1);
                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("进入我的页面...");
                v14_2 = new com.yunke.repository.model.TiktokSendActionModel(0, 0, 0, 7, 0);
                String v1_30 = com.yunke.rpa.api.By.a.q("TextView").n0("我").w0(1);
                v6_0.L$0 = this;
                v6_0.L$1 = v14_2;
                v6_0.label = 1;
                v1_1 = v1_30.l0(200, v6_0);
                if (v1_1 != v2_2) {
                    v15_0 = this;
                    int v3_2 = ((com.yunke.rpa.uni.UiObject) v1_1);
                    if (v3_2 == 0) {
                        v6_0.L$0 = v15_0;
                        v6_0.L$1 = v14_2;
                        v6_0.label = 3;
                        long v33 = 1000;
                        v1_3 = 4;
                        v30_1 = v14_2;
                        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getMineContent$1 v26_2 = v6_0;
                        v35_1 = "TextView";
                        v6_0 = v26_2;
                        if (com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "我", 0, com.yunke.repository.model.ScreenQueryRegion.BOTTOM_HALF, 0, 0, 0, 0, 0, 0, 0, 0, "需要点击“我”按钮，然后进入到我的页面", 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_2, 2095098, 0) != v2_2) {
                            v4_2 = v15_0;
                            v3_6 = v30_1;
                            v6_0.L$0 = v4_2;
                            v6_0.L$1 = v3_6;
                            v6_0.label = v1_3;
                            v7_2 = 1000;
                            if (v4_2.sleepThree(1000, v6_0) != v2_2) {
                                v5_3 = com.blankj.utilcode.util.g1.i();
                                StringBuilder v9_3 = com.yunke.rpa.api.By.a.q(v35_1).r0("微信号");
                                v6_0.L$0 = v4_2;
                                v6_0.L$1 = v3_6;
                                v6_0.I$0 = v5_3;
                                v6_0.label = 5;
                                v9_4 = v9_3.l0(v7_2, v6_0);
                                if (v9_4 != v2_2) {
                                    StringBuilder v9_5 = ((com.yunke.rpa.uni.UiObject) v9_4);
                                    if ((v9_5 == null) || (android.text.TextUtils.isEmpty(v9_5.getText()))) {
                                        if (android.text.TextUtils.isEmpty(v3_6.getName())) {
                                            String v5_7 = com.yunke.helper.util.WechatUI.ID_MY_PAGE_REMARK_8056;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "ID_MY_PAGE_REMARK_8056");
                                            String v1_17 = com.yunke.rpa.api.By.a.X(v5_7).w0(1).P(v7_2);
                                            if (v1_17 != null) {
                                                v3_6.setName(v1_17.Q0());
                                                String v5_11 = com.yunke.helper.script.Script.a.n();
                                                String v1_18 = v1_17.getText();
                                                StringBuilder v9_13 = new StringBuilder();
                                                v9_13.append("---text--id===");
                                                v9_13.append(v1_18);
                                                com.yunke.util.j.a(v5_11, v9_13.toString());
                                            }
                                        }
                                        v6_0.L$0 = v3_6;
                                        v6_0.L$1 = 0;
                                        v6_0.label = 7;
                                        if (v4_2.sleepThree(v7_2, v6_0) != v2_2) {
                                            return v3_6;
                                        } else {
                                        }
                                    } else {
                                        String v10_7 = com.yunke.helper.script.Script.a;
                                        String v11_2 = v10_7.n();
                                        String v12_1 = v9_5.Q0();
                                        StringBuilder v13_2 = new StringBuilder();
                                        v13_2.append("----微信号：");
                                        v13_2.append(v12_1);
                                        com.yunke.util.j.a(v11_2, v13_2.toString());
                                        String v1_6 = String.valueOf(v9_5.getText()).substring(v1_3);
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "this as java.lang.String).substring(startIndex)");
                                        String v10_8 = v10_7.n();
                                        String v11_7 = new StringBuilder();
                                        v11_7.append("substring---");
                                        v11_7.append(v1_6);
                                        com.yunke.util.j.a(v10_8, v11_7.toString());
                                        v3_6.setId(v1_6);
                                        String v1_9 = com.yunke.rpa.api.By.a.q("android.view.View").h(0, 0, v5_3, v9_5.l().top);
                                        v6_0.L$0 = v4_2;
                                        v6_0.L$1 = v3_6;
                                        v6_0.label = 6;
                                        v1_1 = v1_9.l0(100, v6_0);
                                        if (v1_1 != v2_2) {
                                            String v1_10 = ((com.yunke.rpa.uni.UiObject) v1_1);
                                            if (v1_10 == null) {
                                            } else {
                                                String v5_6 = com.yunke.helper.script.Script.a.n();
                                                StringBuilder v9_9 = v1_10.getText();
                                                String v10_12 = new StringBuilder();
                                                v10_12.append("---text---");
                                                v10_12.append(v9_9);
                                                com.yunke.util.j.a(v5_6, v10_12.toString());
                                                v3_6.setName(v1_10.Q0());
                                            }
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                        v6_0.L$0 = v15_0;
                        v6_0.L$1 = v14_2;
                        v6_0.label = 2;
                        if (com.yunke.rpa.uni.UiObject.B(v3_2, 0, 0, v6_0, 3, 0) != v2_2) {
                            v3_6 = v14_2;
                            v4_2 = v15_0;
                            v1_3 = 4;
                            v35_1 = "TextView";
                        } else {
                        }
                    }
                } else {
                }
            case 1:
                int v3_16 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.L$1);
                com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg v4_12 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_2 = v3_16;
                v15_0 = v4_12;
                break;
            case 2:
                v3_6 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.L$1);
                v4_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                break;
            case 3:
                int v3_12 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.L$1);
                v4_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v30_1 = v3_12;
                v35_1 = "TextView";
                v1_3 = 4;
                break;
            case 4:
                v3_6 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.L$1);
                v4_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v1_3 = 4;
                v35_1 = "TextView";
                v7_2 = 1000;
                break;
            case 5:
                int v3_9 = v6_0.I$0;
                com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg v4_6 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.L$1);
                String v5_13 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v9_4 = v1_1;
                v1_3 = 4;
                v5_3 = v3_9;
                v3_6 = v4_6;
                v4_2 = v5_13;
                v7_2 = 1000;
                break;
            case 6:
                v3_6 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.L$1);
                v4_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v7_2 = 1000;
                break;
            case 7:
                com.yunke.repository.model.TiktokSendActionModel v2_5 = ((com.yunke.repository.model.TiktokSendActionModel) v6_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                return v2_5;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object getName(kotlin.coroutines.Continuation p32)
    {
        String v2_1;
        if (!(p32 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getName$1)) {
            v2_1 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getName$1(this, p32);
        } else {
            v2_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getName$1) p32);
            String v3_18 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getName$1) p32).label;
            if ((v3_18 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$getName$1) p32).label = (v3_18 - -2147483648);
            }
        }
        String v3_9;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_7;
        String v4_2;
        String v4_7;
        String v2_6;
        com.yunke.helper.utils.WindowConsoleLogUtils v0_13;
        String v2_7;
        String v3_12;
        String v4_9;
        String v3_17;
        String v1_5 = v2_1.result;
        String v3_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v2_1.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v2_1.label = 1;
                if (this.sleepThree(1500, v2_1) != v3_7) {
                    String v1_15 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CHATTING_UI_TITLE);
                    if (v1_15 != null) {
                        String v1_16 = v1_15.getText();
                        if (!android.text.TextUtils.isEmpty(v1_16)) {
                            String v2_9 = com.yunke.helper.script.Script.a.n();
                            String v3_15 = new StringBuilder();
                            v3_15.append("聊天页找到了名称");
                            v3_15.append(v1_16);
                            com.yunke.util.j.a(v2_9, v3_15.toString());
                            return v1_16.toString();
                        }
                    }
                    v2_1.label = 2;
                    v1_5 = com.yunke.helper.script.util.WechatScriptUtil.a.Q(v2_1);
                    if (v1_5 != v3_7) {
                        if (!((Boolean) v1_5).booleanValue()) {
                        } else {
                            String v1_21 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CONTACT_INFO_NAME);
                            if (v1_21 == null) {
                                v4_9 = v2_1;
                                v2_6 = v3_7;
                                v0_13 = 1000;
                                String v3_22 = com.yunke.rpa.api.By.a.q("android.widget.TextView").r0("昵称:").w0(1);
                                v4_9.label = 5;
                                v3_17 = v3_22.l0(1000, v4_9);
                                if (v3_17 != v2_6) {
                                    String v3_23 = ((com.yunke.rpa.uni.UiObject) v3_17);
                                    if (v3_23 == null) {
                                    } else {
                                        long v8_0 = v3_23.Q0();
                                        String v3_0 = kotlin.text.StringsKt.indexOf$default(v8_0, ":", 0, 0, 6, 0);
                                        if ((v3_0 == -1) || (v3_0 >= (v8_0.length() - 1))) {
                                            com.yunke.helper.utils.WindowConsoleLogUtils v0_2 = com.yunke.helper.script.Script.a.n();
                                            String v1_2 = new StringBuilder();
                                            v1_2.append("昵称格式异常: ");
                                            v1_2.append(v8_0);
                                            com.yunke.util.j.c(v0_2, v1_2.toString());
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取昵称失败...");
                                        } else {
                                            String v3_3 = v8_0.substring((v3_0 + 1));
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "this as java.lang.String).substring(startIndex)");
                                            String v3_5 = kotlin.text.StringsKt.trim(v3_3).toString();
                                            int v5_5 = com.yunke.helper.script.Script.a.n();
                                            int v6_1 = new StringBuilder();
                                            v6_1.append("获取到的昵称: ");
                                            v6_1.append(v3_5);
                                            com.yunke.util.j.a(v5_5, v6_1.toString());
                                            v4_9.L$0 = v3_5;
                                            v4_9.label = 6;
                                            String v26_0 = v4_9;
                                            v4_2 = v26_0;
                                            if (com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "发消息", 0, 0, 0, 1000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_0, 2097134, 0) != v2_6) {
                                                v3_9 = v3_5;
                                                v4_2.L$0 = v3_9;
                                                v4_2.label = 7;
                                                if (com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.sleepThree(v0_13, v4_2) != v2_6) {
                                                    return v3_9;
                                                } else {
                                                    return v2_6;
                                                }
                                            } else {
                                                return v2_6;
                                            }
                                        }
                                    }
                                } else {
                                    return v2_6;
                                }
                            } else {
                                String v1_6 = v1_21.getText();
                                String v4_3 = v3_7;
                                v2_1.L$0 = v1_6;
                                v2_1.label = 3;
                                String v26_3 = v2_1;
                                v2_6 = v4_3;
                                v0_7 = 1000;
                                v4_7 = v26_3;
                                if (com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "发消息", 0, 0, 0, 1000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_3, 2097134, 0) != v2_6) {
                                    v3_12 = v1_6;
                                    v4_7.L$0 = v3_12;
                                    v4_7.label = 4;
                                    if (com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.INSTANCE.sleepThree(v0_7, v4_7) != v2_6) {
                                        v2_7 = v3_12;
                                        com.yunke.helper.utils.WindowConsoleLogUtils v0_11 = com.yunke.helper.script.Script.a.n();
                                        String v1_8 = new StringBuilder();
                                        v1_8.append("id找到了备注");
                                        v1_8.append(v2_7);
                                        com.yunke.util.j.a(v0_11, v1_8.toString());
                                        return v2_7.toString();
                                    } else {
                                        return v2_6;
                                    }
                                } else {
                                    return v2_6;
                                }
                            }
                        }
                    } else {
                        v2_6 = v3_7;
                        return v2_6;
                    }
                } else {
                }
            case 1:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 2:
                kotlin.ResultKt.throwOnFailure(v1_5);
                break;
            case 3:
                String v4_11 = ((CharSequence) v2_1.L$0);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_7 = v2_1;
                v2_6 = v3_7;
                v3_12 = v4_11;
                v0_7 = 1000;
                break;
            case 4:
                v2_7 = ((CharSequence) v2_1.L$0);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v0_11 = com.yunke.helper.script.Script.a.n();
                v1_8 = new StringBuilder();
                v1_8.append("id找到了备注");
                v1_8.append(v2_7);
                com.yunke.util.j.a(v0_11, v1_8.toString());
                return v2_7.toString();
            case 5:
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_9 = v2_1;
                v2_6 = v3_7;
                v3_17 = v1_5;
                v0_13 = 1000;
                break;
            case 6:
                String v4_6 = ((String) v2_1.L$0);
                kotlin.ResultKt.throwOnFailure(v1_5);
                v4_2 = v2_1;
                v2_6 = v3_7;
                v3_9 = v4_6;
                v0_13 = 1000;
                break;
            case 7:
                String v2_5 = ((String) v2_1.L$0);
                kotlin.ResultKt.throwOnFailure(v1_5);
                return v2_5;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "";
    }

    public final Object postHistory(com.yunke.common.net.entity.FriendVerificationTemplateModel p4, kotlin.coroutines.Continuation p5)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.putExtra("type", 82);
        v0_1.putExtra("body", com.yunke.util.GsonUtils.a.d(p4));
        v0_1.setClass(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.TaskManagerService);
        com.yunke.helper.UiApp.mContext.startService(v0_1);
        return kotlin.Unit.INSTANCE;
    }

    public final Object sendMessage(com.yunke.common.net.AutoMaticFriendVerificationModel p34, com.yunke.repository.db.table.NotificationMessageModel p35, com.yunke.repository.model.TiktokSendActionModel p36, boolean p37, com.yunke.common.net.entity.FriendVerificationTemplateModel p38, int p39, kotlin.coroutines.Continuation p40)
    {
        String v4_0;
        if (!(p40 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$sendMessage$1)) {
            v4_0 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$sendMessage$1(this, p40);
        } else {
            v4_0 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$sendMessage$1) p40);
            int v5_29 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$sendMessage$1) p40).label;
            if ((v5_29 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$sendMessage$1) p40).label = (v5_29 - -2147483648);
            }
        }
        boolean v8_0;
        boolean v0_32;
        int v5_4;
        boolean v8_1;
        int v5_5;
        boolean v8_2;
        boolean v8_3;
        int v5_7;
        boolean v8_4;
        int v5_8;
        int v1_40;
        boolean v0_38;
        int v22_7;
        int v5_10;
        int v2_9;
        boolean v0_40;
        boolean v8_8;
        int v2_11;
        int v1_115;
        int v11_35;
        boolean v0_43;
        int v11_37;
        int v1_48;
        int v2_16;
        int v11_39;
        int v1_49;
        int v5_18;
        int v1_50;
        int v2_18;
        boolean v8_16;
        int v1_52;
        int v5_22;
        boolean v8_20;
        int v5_24;
        int v10_0;
        int v10_1;
        int v5_26;
        int v12_0;
        int v10_2;
        int v12_1;
        int v10_3;
        int v14_0;
        int v12_2;
        int v14_1;
        int v2_27;
        int v10_4;
        boolean v0_57;
        int v10_5;
        int v2_28;
        int v12_4;
        int v14_3;
        int v12_5;
        int v10_7;
        int v14_4;
        int v2_31;
        int v14_5;
        int v10_9;
        Object v9_8;
        int v12_8;
        int v2_33;
        int v12_9;
        int v14_8;
        int v10_11;
        boolean v0_64;
        int v10_12;
        int v14_9;
        int v12_11;
        int v1_68;
        int v6_0;
        int v2_37;
        int v28_0;
        int v6_1;
        int v6_2;
        int v14_13;
        int v14_14;
        int v6_4;
        int v6_5;
        int v1_1;
        boolean v0_1;
        int v6_6;
        int v2_43;
        boolean v0_2;
        int v1_3;
        int v17_1;
        int v10_22;
        int v2_45;
        boolean v0_4;
        int v3_0;
        Object v9_23;
        int v3_1;
        Object v9_24;
        int v6_11;
        int v18_2;
        int v18_3;
        Object v9_25;
        int v16;
        int v3_2;
        int v6_13;
        int v11_0;
        int v11_2;
        int v11_4;
        String v20_1;
        com.yunke.helper.script.wechat.WechatShareScript$ShareType v19_5;
        Object v9_31;
        int v11_5;
        boolean v0_13;
        int v7_1;
        int v11_6;
        int v12_31;
        boolean v0_15;
        int v3_10;
        int v7_2;
        com.yunke.helper.script.wechat.WechatShareScript$ShareType v19_8;
        Object v9_34;
        boolean v0_16;
        int v7_3;
        long v13_0;
        int v11_9;
        int v37_2;
        int v7_4;
        int v7_5;
        int v11_10;
        int v3_14;
        int v11_11;
        boolean v0_19;
        String v4_1;
        boolean v0_20;
        int v1_21;
        long v13_3;
        String v20_9;
        int v3_16;
        long v13_4;
        int v7_9;
        boolean v0_22;
        long v13_5;
        int v14_38;
        int v7_10;
        long v13_6;
        boolean v0_23;
        int v7_11;
        String v4_6;
        Object v9_42;
        long v13_9;
        int v1_27;
        long v13_10;
        String v15_2;
        Object v9_45;
        String v4_9;
        long v13_11;
        String v15_3;
        int v3_24;
        String v15_4;
        int v7_16;
        int v5_0;
        int v2_1;
        int v5_1;
        int v3_3 = v4_0.result;
        int v5_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v9_9 = "";
        switch (v4_0.label) {
            case 0:
                int v3_32;
                kotlin.ResultKt.throwOnFailure(v3_3);
                if (p35 == null) {
                    v3_32 = "";
                } else {
                    v3_32 = p35.getSenderName();
                    if (v3_32 == 0) {
                    }
                }
                if (!android.text.TextUtils.isEmpty(p38.getThirdFriendName())) {
                    v3_32 = p38.getThirdFriendName();
                }
                v8_20 = v3_32;
                int v3_33 = p34.getContents();
                v4_0.L$0 = this;
                v4_0.L$1 = p34;
                v4_0.L$2 = p35;
                v4_0.L$3 = p38;
                v4_0.L$4 = v8_20;
                v7_16 = p37;
                v4_0.Z$0 = p37;
                v4_0.I$0 = 0;
                v4_0.I$1 = 0;
                v4_0.I$2 = 1;
                v4_0.label = 1;
                v3_3 = this.checkMsg(v3_33, p34, v8_20, v4_0);
                if (v3_3 != v5_2) {
                    v13_0 = this;
                    v12_31 = p34;
                    v11_35 = p35;
                    v10_22 = p38;
                    v1_115 = 1;
                    v2_45 = 0;
                    v6_13 = 0;
                    int v3_34 = ((java.util.List) v3_3);
                    v14_1 = v13_0.canUseFastSend(v3_34);
                    String v15_44 = com.yunke.helper.script.Script.a.n();
                    boolean v0_51 = new StringBuilder();
                    String v34_19 = v1_115;
                    v0_51.append("是否使用快速发送: ");
                    v0_51.append(v14_1);
                    com.yunke.util.j.a(v15_44, v0_51.toString());
                    v12_0 = v3_34;
                    v3_1 = v10_22;
                    v10_0 = v11_35;
                    v11_0 = v12_31;
                    v0_1 = v8_20;
                    v1_1 = 0;
                    v8_0 = v6_13;
                    v6_0 = v7_16;
                    v7_1 = v2_45;
                    v2_1 = v34_19;
                    while (v8_0 < v12_0.size()) {
                        if (com.yunke.helper.script.Script.a.v()) {
                            int v1_8;
                            String v15_5;
                            com.yunke.helper.script.wechat.WechatShareScript$ShareType v19_0;
                            int v29_1;
                            com.yunke.helper.script.Script v35_1;
                            v18_3 = 0;
                            String v15_49 = ((com.yunke.common.net.entity.ContentModel) v12_0.get(v8_0));
                            v28_0 = v9_9;
                            Object v9_46 = v15_49.getType();
                            int v29_5 = v5_2;
                            switch (v9_46.hashCode()) {
                                case 49:
                                    v19_0 = v2_1;
                                    com.yunke.helper.script.Script v35_6 = v15_49;
                                    v15_4 = v29_5;
                                    v29_1 = v14_1;
                                    v14_4 = v1_1;
                                    if (v9_46.equals("1")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文本内容...");
                                        String v20_8 = v35_6.getContent();
                                        v4_0.L$0 = v13_0;
                                        v4_0.L$1 = v11_0;
                                        v4_0.L$2 = v10_0;
                                        v4_0.L$3 = v3_1;
                                        v4_0.L$4 = v0_1;
                                        v4_0.L$5 = v12_0;
                                        v4_0.L$6 = 0;
                                        v4_0.Z$0 = v6_0;
                                        v4_0.I$0 = v8_0;
                                        v4_0.I$1 = v7_1;
                                        int v1_60 = v29_1;
                                        v4_0.Z$1 = v1_60;
                                        v4_0.I$2 = v14_4;
                                        v4_0.label = 2;
                                        int v2_36 = com.yunke.helper.script.util.WechatChattingManager.l0(com.yunke.helper.script.util.WechatChattingManager.a, v20_8, 0, 0, 0, 0, v4_0, 30, 0);
                                        if (v2_36 != v15_4) {
                                            v14_1 = v1_60;
                                            v1_1 = v14_4;
                                            v5_26 = v12_0;
                                            v12_11 = v3_1;
                                            v3_3 = v2_36;
                                            v2_37 = v7_1;
                                            v7_11 = v8_0;
                                            int v3_28 = ((Boolean) v3_3).booleanValue();
                                            v8_0 = (v7_11 + 1);
                                            if ((v1_1 != 0) || (v3_28 == 0)) {
                                                v7_1 = v2_37;
                                                v2_1 = v3_28;
                                                v3_1 = v12_11;
                                            } else {
                                                v7_1 = v2_37;
                                                v2_1 = v3_28;
                                                v3_1 = v12_11;
                                                v1_1 = 1;
                                            }
                                            v9_9 = v28_0;
                                            v12_0 = v5_26;
                                            v5_2 = v15_4;
                                        } else {
                                            return v15_4;
                                        }
                                    } else {
                                    }
                                case 50:
                                    v14_4 = v1_1;
                                    v1_8 = v29_5;
                                    v29_1 = v14_1;
                                    v15_5 = "2";
                                    if (v9_46.equals("2")) {
                                        com.yunke.helper.script.wechat.WechatShareScript$ShareType v19_6 = v2_1;
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送图片视频内容...");
                                        int v2_14 = 1;
                                        while(true) {
                                            Object v9_14 = (v8_0 + v2_14);
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v12_0);
                                            String v34_2 = v1_8;
                                            if ((v9_14 >= v12_0.size()) || (v2_14 >= 5)) {
                                                break;
                                            }
                                            int v1_12 = ((com.yunke.common.net.entity.ContentModel) v12_0.get(v9_14));
                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_12.getType(), v15_5)) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_12.getType(), "3"))) {
                                                break;
                                            }
                                            v2_14++;
                                            v1_8 = v34_2;
                                        }
                                        int v1_15 = com.yunke.helper.script.Script.a;
                                        Object v9_17 = v1_15.n();
                                        String v15_8 = new StringBuilder();
                                        com.yunke.helper.script.Script v35_4 = v1_15;
                                        v15_8.append("准备发送图片/视频，起始索引: ");
                                        v15_8.append(v7_1);
                                        v15_8.append(", 数量: ");
                                        v15_8.append(v2_14);
                                        com.yunke.util.j.c(v9_17, v15_8.toString());
                                        if (v29_1 == 0) {
                                            v15_4 = v34_2;
                                            int v37_1 = v2_14;
                                            int v1_19 = v29_1;
                                            int v29 = v14_4;
                                            v4_0.L$0 = v13_0;
                                            v4_0.L$1 = v11_0;
                                            v4_0.L$2 = v10_0;
                                            v4_0.L$3 = v3_1;
                                            v4_0.L$4 = v0_1;
                                            v4_0.L$5 = v12_0;
                                            v4_0.L$6 = 0;
                                            v4_0.Z$0 = v6_0;
                                            v4_0.I$0 = v8_0;
                                            v4_0.I$1 = v7_1;
                                            v4_0.I$2 = v19_6;
                                            v4_0.Z$1 = v1_19;
                                            v4_0.I$3 = v14_4;
                                            v5_7 = v37_1;
                                            v4_0.I$4 = v5_7;
                                            v4_0.label = 9;
                                            if (kotlinx.coroutines.DelayKt.delay(1500, v4_0) != v15_4) {
                                                v1_21 = v13_0;
                                                v2_16 = v14_4;
                                                v13_3 = v0_1;
                                                v14_5 = v3_1;
                                                v0_15 = v6_0;
                                                v3_10 = v10_0;
                                                v6_2 = v1_19;
                                                v10_3 = v8_0;
                                                v8_2 = v7_1;
                                                v7_3 = v19_6;
                                                v4_0.L$0 = v1_21;
                                                v4_0.L$1 = v11_0;
                                                v4_0.L$2 = v3_10;
                                                v4_0.L$3 = v14_5;
                                                v4_0.L$4 = v13_3;
                                                v4_0.L$5 = v12_0;
                                                v4_0.Z$0 = v0_15;
                                                v4_0.I$0 = v10_3;
                                                v4_0.I$1 = v8_2;
                                                v4_0.I$2 = v7_3;
                                                v4_0.Z$1 = v6_2;
                                                v4_0.I$3 = v2_16;
                                                v4_0.I$4 = v5_7;
                                                v4_0.label = 10;
                                                int v22_2 = v4_0;
                                                String v4_5 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v22_2, 2, 0);
                                                if (v4_5 != v15_4) {
                                                    v10_4 = v0_15;
                                                    v0_16 = v7_3;
                                                    v7_4 = v8_2;
                                                    v8_3 = v10_3;
                                                    v9_23 = v11_0;
                                                    v11_4 = v12_0;
                                                    v12_4 = v13_3;
                                                    v13_4 = v14_5;
                                                    v14_8 = v3_10;
                                                    v3_3 = v4_5;
                                                    v4_0 = v22_2;
                                                    if (!((Boolean) v3_3).booleanValue()) {
                                                        v19_8 = v2_16;
                                                        v7_5 = v0_16;
                                                        v0_1 = v12_4;
                                                        v12_0 = v11_4;
                                                        v11_0 = v9_23;
                                                        v9_24 = v5_7;
                                                        v5_8 = v6_2;
                                                        v6_0 = v10_4;
                                                        v10_5 = v8_3;
                                                        v8_4 = v7_4;
                                                        v13_0 = v1_21;
                                                        v3_1 = v13_4;
                                                        int v10_13 = (v10_5 + v9_24);
                                                        boolean v8_9 = (v8_4 + v9_24);
                                                        Object v9_36 = com.yunke.helper.script.Script.a.n();
                                                        int v1_54 = new StringBuilder();
                                                        v1_54.append("图片/视频发送完成，下次起始索引: ");
                                                        v1_54.append(v8_9);
                                                        com.yunke.util.j.c(v9_36, v1_54.toString());
                                                        if ((v19_8 != null) || (v7_5 == 0)) {
                                                            v2_1 = v7_5;
                                                            v7_1 = v8_9;
                                                            v8_0 = v10_13;
                                                            v10_0 = v14_8;
                                                            v1_1 = v19_8;
                                                            v9_9 = v28_0;
                                                        } else {
                                                            v2_1 = v7_5;
                                                            v7_1 = v8_9;
                                                            v8_0 = v10_13;
                                                            v10_0 = v14_8;
                                                            v9_9 = v28_0;
                                                            v1_1 = 1;
                                                        }
                                                        v14_1 = v5_8;
                                                    } else {
                                                        v4_0.L$0 = v1_21;
                                                        v4_0.L$1 = v9_23;
                                                        v4_0.L$2 = v14_8;
                                                        v4_0.L$3 = v13_4;
                                                        v4_0.L$4 = v12_4;
                                                        v4_0.L$5 = v11_4;
                                                        v4_0.Z$0 = v10_4;
                                                        v4_0.I$0 = v8_3;
                                                        v4_0.I$1 = v7_4;
                                                        v4_0.Z$1 = v6_2;
                                                        v4_0.I$2 = v2_16;
                                                        v4_0.I$3 = v5_7;
                                                        v4_0.label = 11;
                                                        v3_14 = v1_21;
                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v4_0) != v15_4) {
                                                            v0_19 = v2_16;
                                                            v4_0.L$0 = v3_14;
                                                            v4_0.L$1 = v9_23;
                                                            v4_0.L$2 = v14_8;
                                                            v4_0.L$3 = v13_4;
                                                            v4_0.L$4 = v12_4;
                                                            v4_0.L$5 = v11_4;
                                                            v4_0.Z$0 = v10_4;
                                                            v4_0.I$0 = v8_3;
                                                            v4_0.I$1 = v7_4;
                                                            v4_0.Z$1 = v6_2;
                                                            v4_0.I$2 = v0_19;
                                                            v4_0.I$3 = v5_7;
                                                            v4_0.label = 12;
                                                            Boolean v25_1 = v4_0;
                                                            int v22_3 = v5_7;
                                                            int v21_3 = v7_4;
                                                            int v1_26 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v21_3, v22_3, 0, 0, v25_1, 12, 0);
                                                            if (v1_26 != v15_4) {
                                                                v3_3 = v1_26;
                                                                v1_27 = v3_14;
                                                                v2_18 = v0_19;
                                                                v5_10 = v14_8;
                                                                v0_20 = v22_3;
                                                                v4_0 = v25_1;
                                                                v14_9 = v13_4;
                                                                v13_5 = v12_4;
                                                                v12_0 = v11_4;
                                                                v11_5 = v10_4;
                                                                v10_5 = v8_3;
                                                                v8_4 = v21_3;
                                                                if (v3_3 != 0) {
                                                                    v7_5 = v18_3;
                                                                } else {
                                                                    v7_5 = 1;
                                                                }
                                                                v4_0.L$0 = v1_27;
                                                                v4_0.L$1 = v9_23;
                                                                v4_0.L$2 = v5_10;
                                                                v4_0.L$3 = v14_9;
                                                                v4_0.L$4 = v13_5;
                                                                v4_0.L$5 = v12_0;
                                                                v4_0.Z$0 = v11_5;
                                                                v4_0.I$0 = v10_5;
                                                                v4_0.I$1 = v8_4;
                                                                v4_0.I$2 = v7_5;
                                                                v4_0.Z$1 = v6_2;
                                                                v4_0.I$3 = v2_18;
                                                                v4_0.I$4 = v0_20;
                                                                v4_0.label = 13;
                                                                v16 = v0_20;
                                                                v3_16 = v1_27;
                                                                v19_8 = v2_18;
                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v4_0) != v15_4) {
                                                                    v0_1 = v13_5;
                                                                    v13_0 = v3_16;
                                                                    v3_1 = v14_9;
                                                                    v14_8 = v5_10;
                                                                    v5_8 = v6_2;
                                                                    v6_0 = v11_5;
                                                                    v11_0 = v9_23;
                                                                    v9_24 = v16;
                                                                } else {
                                                                    return v15_4;
                                                                }
                                                            } else {
                                                                return v15_4;
                                                            }
                                                        } else {
                                                            return v15_4;
                                                        }
                                                    }
                                                } else {
                                                    return v15_4;
                                                }
                                            } else {
                                                return v15_4;
                                            }
                                        } else {
                                            int v5_12;
                                            int v1_30 = ((com.yunke.common.net.entity.ContentModel) v12_0.get(v8_0));
                                            v9_25 = v1_30.getContent();
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_30.getType(), "3")) {
                                                v5_12 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.c;
                                            } else {
                                                v5_12 = com.yunke.helper.script.wechat.WechatShareScript$ShareType.e;
                                            }
                                            int v29_3;
                                            int v1_35;
                                            String v15_12 = v35_4.n();
                                            int v1_32 = v1_30.getType();
                                            com.yunke.helper.script.wechat.WechatShareScript$ShareType v19_10 = v5_12;
                                            int v5_14 = new StringBuilder();
                                            v37_2 = v2_14;
                                            v5_14.append("快速发送模式，文件路径: ");
                                            v5_14.append(v9_25);
                                            v5_14.append(", 类型: ");
                                            v5_14.append(v1_32);
                                            com.yunke.util.j.a(v15_12, v5_14.toString());
                                            if (android.text.TextUtils.isEmpty(v9_25)) {
                                                v15_4 = v34_2;
                                                v1_35 = v29_1;
                                                v29_3 = v14_4;
                                                com.yunke.util.j.c(v35_4.n(), "文件路径为空，将使用常规方式发送");
                                            } else {
                                                if (!new java.io.File(v9_25).exists()) {
                                                    v15_4 = v34_2;
                                                    v1_35 = v29_1;
                                                    int v5_16 = v35_4.n();
                                                    int v2_23 = new StringBuilder();
                                                    v29_3 = v14_4;
                                                    v2_23.append("本地文件不存在，将使用常规方式发送: ");
                                                    v2_23.append(v9_25);
                                                    com.yunke.util.j.c(v5_16, v2_23.toString());
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("文件不存在，降级为常规发送");
                                                } else {
                                                    v4_0.L$0 = v13_0;
                                                    v4_0.L$1 = v11_0;
                                                    v4_0.L$2 = v10_0;
                                                    v4_0.L$3 = v3_1;
                                                    v4_0.L$4 = v0_1;
                                                    v4_0.L$5 = v12_0;
                                                    v4_0.L$6 = v9_25;
                                                    v4_0.Z$0 = v6_0;
                                                    v4_0.I$0 = v8_0;
                                                    v4_0.I$1 = v7_1;
                                                    int v1_39 = v29_1;
                                                    v4_0.Z$1 = v1_39;
                                                    v4_0.I$2 = v14_4;
                                                    v2_28 = v37_2;
                                                    v4_0.I$3 = v2_28;
                                                    v4_0.label = 3;
                                                    int v5_21 = v13_0.fastSendImageOrVideo(v9_25, v19_10, v4_0);
                                                    v15_4 = v34_2;
                                                    if (v5_21 != v15_4) {
                                                        v13_6 = v0_1;
                                                        v0_23 = v3_1;
                                                        v3_3 = v5_21;
                                                        v5_22 = v10_0;
                                                        v10_9 = v6_0;
                                                        v6_4 = v1_39;
                                                        v1_40 = v13_0;
                                                        String v34_4;
                                                        com.yunke.helper.script.Script v35_5;
                                                        int v3_18 = ((Boolean) v3_3).booleanValue();
                                                        if (v3_18 == 0) {
                                                            v34_4 = v0_23;
                                                            v35_5 = v1_40;
                                                            v37_2 = v2_28;
                                                            com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "快速发送失败，将使用常规方式发送");
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("快速发送失败，降级为常规发送");
                                                        } else {
                                                            v34_4 = v0_23;
                                                            boolean v0_28 = com.yunke.helper.script.Script.a.n();
                                                            v35_5 = v1_40;
                                                            int v1_44 = new StringBuilder();
                                                            v37_2 = v2_28;
                                                            v1_44.append("快速发送图片/视频成功: ");
                                                            v1_44.append(v9_25);
                                                            com.yunke.util.j.a(v0_28, v1_44.toString());
                                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("快速发送图片/视频成功");
                                                        }
                                                        v0_22 = v10_9;
                                                        v2_27 = v14_4;
                                                        v10_7 = v3_18;
                                                        v14_8 = v5_22;
                                                        v5_18 = v11_0;
                                                        v11_6 = v12_0;
                                                        v12_5 = v13_6;
                                                        v3_1 = v34_4;
                                                        v13_0 = v35_5;
                                                        int v1_47 = v37_2;
                                                        if (v10_7 != 0) {
                                                            v9_24 = v1_47;
                                                            v10_5 = v8_0;
                                                            v0_1 = v12_5;
                                                            v8_4 = v7_1;
                                                            v12_0 = v11_6;
                                                            v7_5 = 1;
                                                            v11_0 = v5_18;
                                                            v5_8 = v6_4;
                                                            v6_0 = v0_22;
                                                            v19_8 = v2_27;
                                                        } else {
                                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "开始常规发送图片/视频");
                                                            v4_0.L$0 = v13_0;
                                                            v4_0.L$1 = v5_18;
                                                            v4_0.L$2 = v14_8;
                                                            v4_0.L$3 = v3_1;
                                                            v4_0.L$4 = v12_5;
                                                            v4_0.L$5 = v11_6;
                                                            v4_0.L$6 = 0;
                                                            v4_0.Z$0 = v0_22;
                                                            v4_0.I$0 = v8_0;
                                                            v4_0.I$1 = v7_1;
                                                            v4_0.Z$1 = v6_4;
                                                            v4_0.I$2 = v2_27;
                                                            v4_0.I$3 = v1_47;
                                                            v4_0.label = 4;
                                                            if (kotlinx.coroutines.DelayKt.delay(1500, v4_0) != v15_4) {
                                                                v0_32 = v1_47;
                                                                v9_31 = v6_4;
                                                                v1_48 = v13_0;
                                                                v6_5 = v4_0;
                                                                v4_6 = v14_8;
                                                                v14_13 = v12_5;
                                                                v12_8 = v0_22;
                                                                v10_11 = v7_1;
                                                                v13_9 = v11_6;
                                                                v11_9 = v8_0;
                                                                v6_5.L$0 = v1_48;
                                                                v6_5.L$1 = v5_18;
                                                                v6_5.L$2 = v4_6;
                                                                v6_5.L$3 = v3_1;
                                                                v6_5.L$4 = v14_13;
                                                                v6_5.L$5 = v13_9;
                                                                v6_5.Z$0 = v12_8;
                                                                v6_5.I$0 = v11_9;
                                                                v6_5.I$1 = v10_11;
                                                                v6_5.Z$1 = v9_31;
                                                                v6_5.I$2 = v2_27;
                                                                v6_5.I$3 = v0_32;
                                                                v6_5.label = 5;
                                                                com.yunke.helper.script.wechat.WechatShareScript$ShareType v19_14 = v4_6;
                                                                String v20_5 = v5_18;
                                                                int v21_4 = v3_1;
                                                                v3_3 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "相册", 0, v6_5, 2, 0);
                                                                if (v3_3 != v15_4) {
                                                                    v4_0 = v6_5;
                                                                    v6_6 = v9_31;
                                                                    v7_9 = v10_11;
                                                                    v8_8 = v11_9;
                                                                    v10_12 = v12_8;
                                                                    v11_10 = v13_9;
                                                                    v12_9 = v14_13;
                                                                    v14_8 = v19_14;
                                                                    v5_24 = v20_5;
                                                                    v13_10 = v21_4;
                                                                    if (!((Boolean) v3_3).booleanValue()) {
                                                                        v9_24 = v0_32;
                                                                        v19_8 = v2_27;
                                                                        v13_0 = v1_48;
                                                                        v3_1 = v13_10;
                                                                        v0_1 = v12_9;
                                                                        v12_0 = v11_10;
                                                                        v11_0 = v5_24;
                                                                        v5_8 = v6_6;
                                                                        v6_0 = v10_12;
                                                                        v10_5 = v8_8;
                                                                        v8_4 = v7_9;
                                                                        v7_5 = v18_3;
                                                                    } else {
                                                                        v4_0.L$0 = v1_48;
                                                                        v4_0.L$1 = v5_24;
                                                                        v4_0.L$2 = v14_8;
                                                                        v4_0.L$3 = v13_10;
                                                                        v4_0.L$4 = v12_9;
                                                                        v4_0.L$5 = v11_10;
                                                                        v4_0.Z$0 = v10_12;
                                                                        v4_0.I$0 = v8_8;
                                                                        v4_0.I$1 = v7_9;
                                                                        v4_0.Z$1 = v6_6;
                                                                        v4_0.I$2 = v2_27;
                                                                        v4_0.I$3 = v0_32;
                                                                        v4_0.label = 6;
                                                                        v3_24 = v1_48;
                                                                        if (kotlinx.coroutines.DelayKt.delay(1500, v4_0) != v15_4) {
                                                                            v1_49 = v0_32;
                                                                            v2_31 = v2_27;
                                                                            v4_0.L$0 = v3_24;
                                                                            v4_0.L$1 = v5_24;
                                                                            v4_0.L$2 = v14_8;
                                                                            v4_0.L$3 = v13_10;
                                                                            v4_0.L$4 = v12_9;
                                                                            v4_0.L$5 = v11_10;
                                                                            v4_0.Z$0 = v10_12;
                                                                            v4_0.I$0 = v8_8;
                                                                            v4_0.I$1 = v7_9;
                                                                            v4_0.Z$1 = v6_6;
                                                                            v4_0.I$2 = v2_31;
                                                                            v4_0.I$3 = v1_49;
                                                                            v4_0.label = 7;
                                                                            int v22_5 = v1_49;
                                                                            Boolean v25_2 = v4_0;
                                                                            int v21_5 = v7_9;
                                                                            boolean v0_37 = com.yunke.helper.script.util.WechatChattingManager.p(com.yunke.helper.script.util.WechatChattingManager.a, v21_5, v22_5, 0, 0, v25_2, 12, 0);
                                                                            if (v0_37 != v15_4) {
                                                                                v1_50 = v3_24;
                                                                                v7_10 = v14_8;
                                                                                v4_0 = v25_2;
                                                                                v3_3 = v0_37;
                                                                                v14_14 = v13_10;
                                                                                v0_38 = v22_5;
                                                                                v13_11 = v12_9;
                                                                                v12_0 = v11_10;
                                                                                v11_11 = v10_12;
                                                                                v10_5 = v8_8;
                                                                                v8_4 = v21_5;
                                                                                int v3_25;
                                                                                if (v3_3 != 0) {
                                                                                    v3_25 = v18_3;
                                                                                } else {
                                                                                    v3_25 = 1;
                                                                                }
                                                                                v4_0.L$0 = v1_50;
                                                                                v4_0.L$1 = v5_24;
                                                                                v4_0.L$2 = v7_10;
                                                                                v4_0.L$3 = v14_14;
                                                                                v4_0.L$4 = v13_11;
                                                                                v4_0.L$5 = v12_0;
                                                                                v4_0.Z$0 = v11_11;
                                                                                v4_0.I$0 = v10_5;
                                                                                v4_0.I$1 = v8_4;
                                                                                v4_0.I$2 = v3_25;
                                                                                v4_0.Z$1 = v6_6;
                                                                                v4_0.I$3 = v2_31;
                                                                                v4_0.I$4 = v0_38;
                                                                                v4_0.label = 8;
                                                                                v9_34 = v1_50;
                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v4_0) != v15_4) {
                                                                                    v0_40 = v7_10;
                                                                                    v1_52 = v0_38;
                                                                                    v2_33 = v2_31;
                                                                                    v7_5 = v3_25;
                                                                                    v11_0 = v5_24;
                                                                                    v5_8 = v6_6;
                                                                                    v6_0 = v11_11;
                                                                                    v19_8 = v2_33;
                                                                                    v3_1 = v14_14;
                                                                                    v14_8 = v0_40;
                                                                                    v0_1 = v13_11;
                                                                                    v13_0 = v9_34;
                                                                                    v9_24 = v1_52;
                                                                                } else {
                                                                                    return v15_4;
                                                                                }
                                                                            } else {
                                                                                return v15_4;
                                                                            }
                                                                        } else {
                                                                            return v15_4;
                                                                        }
                                                                    }
                                                                } else {
                                                                    return v15_4;
                                                                }
                                                            } else {
                                                                return v15_4;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            v14_8 = v10_0;
                                            v5_18 = v11_0;
                                            v11_6 = v12_0;
                                            v10_7 = 0;
                                            v2_27 = v29_3;
                                            v12_5 = v0_1;
                                            v0_22 = v6_0;
                                            v6_4 = v1_35;
                                        }
                                    } else {
                                        v15_4 = v1_8;
                                        v19_0 = v2_1;
                                    }
                                case 51:
                                    v14_4 = v1_1;
                                    v1_8 = v29_5;
                                    v29_1 = v14_1;
                                    if (v9_46.equals("3")) {
                                        v15_5 = "2";
                                    }
                                    break;
                                case 52:
                                    v35_1 = v1_1;
                                    v19_0 = v2_1;
                                    v1_3 = v29_5;
                                    if (v9_46.equals("4")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送文件内容...");
                                        v4_0.L$0 = v13_0;
                                        v4_0.L$1 = v11_0;
                                        v4_0.L$2 = v10_0;
                                        v4_0.L$3 = v3_1;
                                        v4_0.L$4 = v0_1;
                                        v4_0.L$5 = v12_0;
                                        v4_0.L$6 = v15_49;
                                        v4_0.Z$0 = v6_0;
                                        v4_0.I$0 = v8_0;
                                        v4_0.I$1 = v7_1;
                                        int v2_8 = v19_0;
                                        v4_0.I$2 = v2_8;
                                        v4_0.Z$1 = v14_1;
                                        v5_4 = v35_1;
                                        v4_0.I$3 = v5_4;
                                        v4_0.label = 14;
                                        if (kotlinx.coroutines.DelayKt.delay(1500, v4_0) != v1_3) {
                                            v14_3 = v3_1;
                                            v15_2 = v10_0;
                                            v3_2 = v0_1;
                                            v10_1 = v6_0;
                                            v0_2 = v15_49;
                                            v6_1 = v2_8;
                                            v2_9 = v14_1;
                                            v4_0.L$0 = v13_0;
                                            v4_0.L$1 = v11_0;
                                            v4_0.L$2 = v15_2;
                                            v4_0.L$3 = v14_3;
                                            v4_0.L$4 = v3_2;
                                            v4_0.L$5 = v12_0;
                                            v4_0.L$6 = v0_2;
                                            v4_0.Z$0 = v10_1;
                                            v4_0.I$0 = v8_0;
                                            v4_0.I$1 = v7_1;
                                            v4_0.I$2 = v6_1;
                                            v4_0.Z$1 = v2_9;
                                            v4_0.I$3 = v5_4;
                                            v4_0.label = 15;
                                            int v22_0 = v4_0;
                                            String v4_3 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "文件", 0, v22_0, 2, 0);
                                            if (v4_3 != v1_3) {
                                                v9_8 = v5_4;
                                                v5_5 = v3_2;
                                                v3_3 = v4_3;
                                                v4_0 = v22_0;
                                                if (!((Boolean) v3_3).booleanValue()) {
                                                    v0_1 = v5_5;
                                                    v2_1 = v6_1;
                                                    v6_0 = v10_1;
                                                    v3_1 = v14_3;
                                                    v10_0 = v15_2;
                                                    v14_1 = v2_9;
                                                    v8_0++;
                                                    v5_2 = v1_3;
                                                    v1_1 = v9_8;
                                                    v9_9 = v28_0;
                                                } else {
                                                    v4_0.L$0 = v13_0;
                                                    v4_0.L$1 = v11_0;
                                                    v4_0.L$2 = v15_2;
                                                    v4_0.L$3 = v14_3;
                                                    v4_0.L$4 = v5_5;
                                                    v4_0.L$5 = v12_0;
                                                    v4_0.L$6 = v0_2;
                                                    v4_0.Z$0 = v10_1;
                                                    v4_0.I$0 = v8_0;
                                                    v4_0.I$1 = v7_1;
                                                    v4_0.I$2 = v6_1;
                                                    v4_0.Z$1 = v2_9;
                                                    v4_0.I$3 = v9_8;
                                                    v4_0.label = 16;
                                                    v20_1 = v0_2;
                                                    if (kotlinx.coroutines.DelayKt.delay(1500, v4_0) != v1_3) {
                                                        v2_11 = v2_9;
                                                        String v20_2;
                                                        int v22_1 = com.yunke.helper.script.aggregateChat.AggregateChatScript.a.e(v20_1.getContent());
                                                        if (!android.text.TextUtils.isEmpty(v20_1.getDesc())) {
                                                            v20_2 = v20_1.getDesc();
                                                        } else {
                                                            v20_2 = v22_1;
                                                        }
                                                        if (android.text.TextUtils.isEmpty(v20_2)) {
                                                            if ((v9_8 != null) || (v6_1 == 0)) {
                                                                v0_1 = v5_5;
                                                                v3_1 = v14_3;
                                                            } else {
                                                                v0_1 = v5_5;
                                                                v3_1 = v14_3;
                                                                v9_8 = 1;
                                                            }
                                                            v14_1 = v2_11;
                                                            v2_1 = v6_1;
                                                            v6_0 = v10_1;
                                                            v10_0 = v15_2;
                                                        } else {
                                                            v4_0.L$0 = v13_0;
                                                            v4_0.L$1 = v11_0;
                                                            v4_0.L$2 = v15_2;
                                                            v4_0.L$3 = v14_3;
                                                            v4_0.L$4 = v5_5;
                                                            v4_0.L$5 = v12_0;
                                                            v4_0.L$6 = 0;
                                                            v4_0.Z$0 = v10_1;
                                                            v4_0.I$0 = v8_0;
                                                            v4_0.I$1 = v7_1;
                                                            v4_0.Z$1 = v2_11;
                                                            v4_0.I$2 = v9_8;
                                                            v4_0.label = 17;
                                                            Boolean v25_0 = v4_0;
                                                            v3_3 = com.yunke.helper.script.util.WechatChattingManager.m(com.yunke.helper.script.util.WechatChattingManager.a, v20_2, 0, v22_1, 0, 0, v25_0, 26, 0);
                                                            if (v3_3 != v1_3) {
                                                                v0_13 = v11_0;
                                                                v11_2 = v12_0;
                                                                v4_0 = v25_0;
                                                                v12_2 = v5_5;
                                                                v6_1 = ((Boolean) v3_3).booleanValue();
                                                                v4_0.L$0 = v13_0;
                                                                v4_0.L$1 = v0_13;
                                                                v4_0.L$2 = v15_2;
                                                                v4_0.L$3 = v14_3;
                                                                v4_0.L$4 = v12_2;
                                                                v4_0.L$5 = v11_2;
                                                                v4_0.Z$0 = v10_1;
                                                                v4_0.I$0 = v8_0;
                                                                v4_0.I$1 = v7_1;
                                                                v4_0.Z$1 = v6_1;
                                                                v4_0.Z$2 = v2_11;
                                                                v4_0.I$2 = v9_8;
                                                                v4_0.label = 18;
                                                                v19_5 = v0_13;
                                                                if (kotlinx.coroutines.DelayKt.delay(1500, v4_0) != v1_3) {
                                                                    v5_5 = v12_2;
                                                                    v12_0 = v11_2;
                                                                    v11_0 = v19_5;
                                                                } else {
                                                                    v15_4 = v1_3;
                                                                    return v15_4;
                                                                }
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                }
                                            } else {
                                            }
                                        } else {
                                        }
                                    } else {
                                        v15_4 = v1_3;
                                        v29_1 = v14_1;
                                        v14_4 = v35_1;
                                    }
                                case 53:
                                    v35_1 = v1_1;
                                    v19_0 = v2_1;
                                    v1_3 = v29_5;
                                    if (v9_46.equals("5")) {
                                    }
                                    break;
                                case 54:
                                    if (v9_46.equals("6")) {
                                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("发送语音内容...");
                                        v4_0.L$0 = v13_0;
                                        v4_0.L$1 = v11_0;
                                        v4_0.L$2 = v10_0;
                                        v4_0.L$3 = v3_1;
                                        v4_0.L$4 = v0_1;
                                        v4_0.L$5 = v12_0;
                                        v4_0.L$6 = v15_49;
                                        v4_0.Z$0 = v6_0;
                                        v4_0.I$0 = v8_0;
                                        v4_0.I$1 = v7_1;
                                        v4_0.I$2 = v2_1;
                                        v4_0.Z$1 = v14_1;
                                        v4_0.I$3 = v1_1;
                                        v4_0.label = 19;
                                        v1_3 = v29_5;
                                        if (kotlinx.coroutines.DelayKt.delay(1000, v4_0) != v1_3) {
                                            v5_0 = v11_0;
                                            v2_43 = v14_1;
                                            v11_39 = v15_49;
                                            v14_0 = v3_1;
                                            v3_0 = v8_0;
                                            v15_3 = v12_0;
                                            v8_1 = v6_0;
                                            v12_1 = v7_1;
                                            v7_2 = v10_0;
                                            v6_11 = v2_1;
                                            v10_2 = v0_1;
                                            v0_4 = v1_1;
                                            String v34_22 = com.yunke.helper.script.Script.a;
                                            Object v9_49 = v34_22.n();
                                            com.yunke.helper.script.Script v35_16 = v11_39;
                                            int v11_40 = v35_16.getContent();
                                            int v29_6 = v1_3;
                                            int v1_124 = new StringBuilder();
                                            com.yunke.helper.script.wechat.WechatShareScript$ShareType v19_21 = v0_4;
                                            v1_124.append("发送语音内容");
                                            v1_124.append(v11_40);
                                            com.yunke.util.j.c(v9_49, v1_124.toString());
                                            boolean v0_63 = com.yunke.helper.script.wechat.WechatSendMoneyScript.a;
                                            int v1_125 = v35_16.getContent();
                                            if (v1_125 == 0) {
                                                v1_125 = v28_0;
                                            }
                                            int v1_126 = com.yunke.helper.script.wechat.WechatSendMoneyScript.h(v0_63, v1_125, 0, 2, 0);
                                            if (v1_126 == 0) {
                                                v1_3 = v29_6;
                                                v0_64 = v19_21;
                                                com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音内容获取失败");
                                                com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "语音内容获取失败");
                                                v11_0 = v5_0;
                                                v5_1 = v4_0;
                                                v4_1 = v3_0;
                                                v3_1 = v14_0;
                                                v14_1 = v2_43;
                                                v0_1 = v10_2;
                                                v10_0 = v7_2;
                                                v7_1 = v12_1;
                                                v12_0 = v15_3;
                                                v5_2 = v1_3;
                                                v1_1 = v0_64;
                                                v2_1 = v6_11;
                                                v6_0 = v8_1;
                                                v8_0 = (v4_1 + 1);
                                                v4_0 = v5_1;
                                            } else {
                                                com.yunke.helper.script.Script v35_17 = v0_63;
                                                int v37_3 = v1_126;
                                                boolean v0_65 = com.yunke.common.utils.m.s(v37_3);
                                                Object v9_52 = v34_22.n();
                                                int v11_44 = new StringBuilder();
                                                String v20_10 = v2_43;
                                                v11_44.append("---当前语音时长--");
                                                v11_44.append(v0_65);
                                                com.yunke.util.j.c(v9_52, v11_44.toString());
                                                if (v0_65 <= 0) {
                                                    v9_45 = v19_21;
                                                    v1_3 = v29_6;
                                                    com.yunke.util.j.c(v34_22.n(), "语音时长太短");
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("语音时长太短");
                                                    v11_37 = v14_0;
                                                    v2_43 = v20_10;
                                                    v14_38 = v5_0;
                                                    v5_1 = v4_0;
                                                    v4_1 = v3_0;
                                                    v3_3 = kotlin.Unit.INSTANCE;
                                                    v0_64 = v9_45;
                                                    if (v3_3 != 0) {
                                                        v3_1 = v11_37;
                                                        v11_0 = v14_38;
                                                    } else {
                                                        v3_0 = v4_1;
                                                        v4_0 = v5_1;
                                                        v5_0 = v14_38;
                                                        v14_0 = v11_37;
                                                    }
                                                } else {
                                                    v4_0.L$0 = v13_0;
                                                    v4_0.L$1 = v5_0;
                                                    v4_0.L$2 = v7_2;
                                                    v4_0.L$3 = v14_0;
                                                    v4_0.L$4 = v10_2;
                                                    v4_0.L$5 = v15_3;
                                                    v4_0.L$6 = 0;
                                                    v4_0.Z$0 = v8_1;
                                                    v4_0.I$0 = v3_0;
                                                    v4_0.I$1 = v12_1;
                                                    v4_0.I$2 = v6_11;
                                                    v4_0.Z$1 = v20_10;
                                                    v9_45 = v19_21;
                                                    v4_0.I$3 = v9_45;
                                                    v4_0.label = 20;
                                                    boolean v0_70 = v35_17.q(v37_3, v0_65, v4_0);
                                                    v1_3 = v29_6;
                                                    if (v0_70 != v1_3) {
                                                        v3_3 = v0_70;
                                                        v0_57 = v3_0;
                                                        v11_37 = v14_0;
                                                        v2_43 = v20_10;
                                                        v14_38 = v5_0;
                                                        v5_1 = v4_0;
                                                        v4_1 = v0_57;
                                                    } else {
                                                    }
                                                }
                                            }
                                        } else {
                                        }
                                    } else {
                                        v19_0 = v2_1;
                                        v15_4 = v29_5;
                                        v29_1 = v14_1;
                                        v14_4 = v1_1;
                                    }
                                    break;
                                default:
                            }
                            v8_0++;
                            v1_1 = v14_4;
                            v5_2 = v15_4;
                            v2_1 = v19_0;
                            v9_9 = v28_0;
                            v14_1 = v29_1;
                        } else {
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                        }
                    }
                    int v14_37 = v1_1;
                    v15_4 = v5_2;
                    v17_1 = 1;
                    v18_2 = 0;
                    v4_0.L$0 = v11_0;
                    v4_0.L$1 = v10_0;
                    v4_0.L$2 = v3_1;
                    v4_0.L$3 = v0_1;
                    v4_0.L$4 = 0;
                    v4_0.L$5 = 0;
                    v4_0.L$6 = 0;
                    v4_0.Z$0 = v6_0;
                    v4_0.I$0 = v2_1;
                    v4_0.I$1 = v14_37;
                    v4_0.label = 21;
                    int v1_118 = com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE.getNonXcxContentList(v12_0, v4_0);
                    if (v1_118 != v15_4) {
                        v8_16 = v0_1;
                        v9_42 = v3_1;
                        v3_3 = v1_118;
                        v1_68 = v14_37;
                        boolean v0_54 = kotlin.collections.CollectionsKt.toMutableList(((java.util.Collection) v3_3));
                        if (v2_1 != 0) {
                            v9_42.setTemplateId(v11_0.getId());
                            v9_42.setContents(v0_54);
                        }
                        if ((v6_0 != 0) || (android.text.TextUtils.isEmpty(v8_16))) {
                            if ((v1_68 != 0) && (v10_0 != 0)) {
                                com.yunke.helper.autoTask.AiAutoDBUtil.a.j(v10_0);
                            }
                            int v14_39;
                            if (v2_1 == 0) {
                                v14_39 = v18_2;
                            } else {
                                v14_39 = v17_1;
                            }
                            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v14_39);
                        } else {
                            int v3_37 = v11_0.getContents();
                            v4_0.L$0 = v10_0;
                            v4_0.L$1 = v9_42;
                            v4_0.L$2 = v8_16;
                            v4_0.L$3 = 0;
                            v4_0.I$0 = v2_1;
                            v4_0.I$1 = v1_68;
                            v4_0.label = 22;
                            v3_3 = com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE.getXcxSendList(v3_37, v4_0);
                            if (v3_3 != v15_4) {
                                v0_43 = v4_0;
                                v20_9 = v8_16;
                                v22_7 = v9_42;
                                v4_9 = v10_0;
                                int v21_8 = ((java.util.List) v3_3);
                                if ((v21_8.isEmpty()) || (v4_9 == null)) {
                                    v10_0 = v4_9;
                                } else {
                                    int v27_4 = v4_9.isCloneApp();
                                    v0_43.L$0 = v4_9;
                                    v0_43.L$1 = 0;
                                    v0_43.L$2 = 0;
                                    v0_43.I$0 = v2_1;
                                    v0_43.I$1 = v1_68;
                                    v0_43.label = 23;
                                    if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.saveXcxSendTask$default(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE, v20_9, v21_8, v22_7, 0, 0, 0, 0, v27_4, "SOURCE_CODE_AUTO_ADD_FRIEND", v0_43, 120, 0) != v15_4) {
                                    } else {
                                    }
                                }
                            } else {
                            }
                        }
                    } else {
                    }
                } else {
                    v15_4 = v5_2;
                }
            case 1:
                v1_115 = v4_0.I$2;
                v2_45 = v4_0.I$1;
                v6_13 = v4_0.I$0;
                v7_16 = v4_0.Z$0;
                v8_20 = ((String) v4_0.L$4);
                v10_22 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                v11_35 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                v12_31 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                v13_0 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                break;
            case 2:
                v1_1 = v4_0.I$2;
                int v2_44 = v4_0.Z$1;
                int v6_12 = v4_0.I$1;
                v7_11 = v4_0.I$0;
                boolean v8_18 = v4_0.Z$0;
                int v10_20 = ((java.util.List) v4_0.L$5);
                int v11_33 = ((String) v4_0.L$4);
                v12_11 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                long v13_34 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                int v14_35 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                String v15_41 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v15_4 = v5_2;
                v5_26 = v10_20;
                v10_0 = v13_34;
                v13_0 = v15_41;
                v28_0 = "";
                v0_1 = v11_33;
                v11_0 = v14_35;
                int v18 = 0;
                v14_1 = v2_44;
                v2_37 = v6_12;
                v6_0 = v8_18;
                break;
            case 3:
                int v2_42 = v4_0.I$2;
                v6_4 = v4_0.Z$1;
                v7_1 = v4_0.I$1;
                v8_0 = v4_0.I$0;
                v10_9 = v4_0.Z$0;
                int v11_31 = ((String) v4_0.L$6);
                v12_0 = ((java.util.List) v4_0.L$5);
                v13_6 = ((String) v4_0.L$4);
                int v14_33 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                String v15_39 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v34_18 = v4_0.I$3;
                com.yunke.helper.script.Script v35_14 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                v1_40 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v15_4 = v5_2;
                v5_22 = v15_39;
                v28_0 = "";
                v9_25 = v11_31;
                v0_23 = v14_33;
                v18_3 = 0;
                v11_0 = v35_14;
                v14_4 = v2_42;
                v2_28 = v34_18;
                break;
            case 4:
                v2_27 = v4_0.I$2;
                int v6_10 = v4_0.Z$1;
                int v7_15 = v4_0.I$1;
                boolean v8_17 = v4_0.I$0;
                int v10_18 = v4_0.Z$0;
                int v11_29 = ((java.util.List) v4_0.L$5);
                int v12_27 = ((String) v4_0.L$4);
                long v13_31 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                int v14_31 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v15_37 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                String v34_17 = v4_0.I$3;
                v1_48 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v15_4 = v5_2;
                v5_18 = v15_37;
                v0_32 = v34_17;
                v28_0 = "";
                v3_1 = v13_31;
                v18_3 = 0;
                v9_31 = v6_10;
                v6_5 = v4_0;
                v4_6 = v14_31;
                v14_13 = v12_27;
                v12_8 = v10_18;
                v13_9 = v11_29;
                v11_9 = v8_17;
                v10_11 = v7_15;
                break;
            case 5:
                v2_27 = v4_0.I$2;
                v6_6 = v4_0.Z$1;
                v7_9 = v4_0.I$1;
                v8_8 = v4_0.I$0;
                v10_12 = v4_0.Z$0;
                v11_10 = ((java.util.List) v4_0.L$5);
                v12_9 = ((String) v4_0.L$4);
                v13_10 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                v14_8 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v15_35 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                String v34_16 = v4_0.I$3;
                v1_48 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v15_4 = v5_2;
                v5_24 = v15_35;
                v0_32 = v34_16;
                v28_0 = "";
                v18_3 = 0;
                break;
            case 6:
                v2_31 = v4_0.I$2;
                v6_6 = v4_0.Z$1;
                v7_9 = v4_0.I$1;
                v8_8 = v4_0.I$0;
                v10_12 = v4_0.Z$0;
                v11_10 = ((java.util.List) v4_0.L$5);
                v12_9 = ((String) v4_0.L$4);
                v13_10 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                v14_8 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v15_33 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                String v34_15 = v4_0.I$3;
                int v1_105 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v15_4 = v5_2;
                v5_24 = v15_33;
                v3_24 = v1_105;
                v28_0 = "";
                v18_3 = 0;
                v1_49 = v34_15;
                break;
            case 7:
                v2_31 = v4_0.I$2;
                v6_6 = v4_0.Z$1;
                int v7_14 = v4_0.I$1;
                boolean v8_14 = v4_0.I$0;
                int v10_16 = v4_0.Z$0;
                int v11_24 = ((java.util.List) v4_0.L$5);
                int v12_23 = ((String) v4_0.L$4);
                long v13_27 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                int v14_27 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v15_31 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                String v34_14 = v4_0.I$3;
                v1_50 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v15_4 = v5_2;
                v5_24 = v15_31;
                v8_4 = v7_14;
                v7_10 = v14_27;
                v14_14 = v13_27;
                v13_11 = v12_23;
                v12_0 = v11_24;
                v11_11 = v10_16;
                v10_5 = v8_14;
                v0_38 = v34_14;
                v28_0 = "";
                v18_3 = 0;
                break;
            case 8:
                v2_33 = v4_0.I$3;
                v6_6 = v4_0.Z$1;
                v7_5 = v4_0.I$2;
                v8_4 = v4_0.I$1;
                v10_5 = v4_0.I$0;
                v11_11 = v4_0.Z$0;
                v12_0 = ((java.util.List) v4_0.L$5);
                v13_11 = ((String) v4_0.L$4);
                v14_14 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                String v15_29 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v34_13 = v4_0.I$4;
                com.yunke.helper.script.Script v35_13 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                int v1_100 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v28_0 = "";
                v0_40 = v15_29;
                int v30 = 5;
                v9_34 = v1_100;
                v15_4 = v5_2;
                v1_52 = v34_13;
                v5_24 = v35_13;
                break;
            case 9:
                v2_16 = v4_0.I$3;
                v6_2 = v4_0.Z$1;
                v7_3 = v4_0.I$2;
                v8_2 = v4_0.I$1;
                v10_3 = v4_0.I$0;
                int v11_22 = v4_0.Z$0;
                v12_0 = ((java.util.List) v4_0.L$5);
                v13_3 = ((String) v4_0.L$4);
                v14_5 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                String v15_27 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v34_12 = v4_0.I$4;
                com.yunke.helper.script.Script v35_12 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                v1_21 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v28_0 = "";
                v0_15 = v11_22;
                v3_10 = v15_27;
                v18_3 = 0;
                v11_0 = v35_12;
                v15_4 = v5_2;
                v5_7 = v34_12;
                break;
            case 10:
                v2_16 = v4_0.I$3;
                v6_2 = v4_0.Z$1;
                int v7_13 = v4_0.I$2;
                boolean v8_13 = v4_0.I$1;
                int v10_15 = v4_0.I$0;
                int v11_21 = v4_0.Z$0;
                int v12_19 = ((java.util.List) v4_0.L$5);
                long v13_23 = ((String) v4_0.L$4);
                int v14_23 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                String v15_25 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v34_11 = v4_0.I$4;
                com.yunke.helper.script.Script v35_11 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                v1_21 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v0_16 = v7_13;
                v7_4 = v8_13;
                v28_0 = "";
                v8_3 = v10_15;
                v10_4 = v11_21;
                v11_4 = v12_19;
                v12_4 = v13_23;
                v13_4 = v14_23;
                v14_8 = v15_25;
                v18_3 = 0;
                v9_23 = v35_11;
                v15_4 = v5_2;
                v5_7 = v34_11;
                break;
            case 11:
                int v2_41 = v4_0.I$2;
                v6_2 = v4_0.Z$1;
                v7_4 = v4_0.I$1;
                v8_3 = v4_0.I$0;
                v10_4 = v4_0.Z$0;
                v11_4 = ((java.util.List) v4_0.L$5);
                v12_4 = ((String) v4_0.L$4);
                v13_4 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                v14_8 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v15_23 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                String v34_10 = v4_0.I$3;
                int v1_87 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v3_14 = v1_87;
                v0_19 = v2_41;
                v28_0 = "";
                v9_23 = v15_23;
                v18_3 = 0;
                v15_4 = v5_2;
                v5_7 = v34_10;
                break;
            case 12:
                v2_18 = v4_0.I$2;
                v6_2 = v4_0.Z$1;
                int v7_12 = v4_0.I$1;
                boolean v8_10 = v4_0.I$0;
                int v10_14 = v4_0.Z$0;
                int v11_19 = ((java.util.List) v4_0.L$5);
                int v12_16 = ((String) v4_0.L$4);
                long v13_20 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                int v14_20 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v15_21 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                String v34_9 = v4_0.I$3;
                v1_27 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v0_20 = v34_9;
                v28_0 = "";
                v9_23 = v15_21;
                v18_3 = 0;
                v15_4 = v5_2;
                v5_10 = v14_20;
                v14_9 = v13_20;
                v13_5 = v12_16;
                v12_0 = v11_19;
                v11_5 = v10_14;
                v10_5 = v8_10;
                v8_4 = v7_12;
                break;
            case 13:
                int v2_40 = v4_0.I$3;
                v6_2 = v4_0.Z$1;
                v7_5 = v4_0.I$2;
                v8_4 = v4_0.I$1;
                v10_5 = v4_0.I$0;
                v11_5 = v4_0.Z$0;
                v12_0 = ((java.util.List) v4_0.L$5);
                v13_5 = ((String) v4_0.L$4);
                v14_9 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                String v15_19 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v34_8 = v4_0.I$4;
                com.yunke.helper.script.Script v35_10 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                int v1_82 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v15_4 = v5_2;
                v5_10 = v15_19;
                v16 = v34_8;
                v3_16 = v1_82;
                v19_8 = v2_40;
                v28_0 = "";
                v18 = 0;
                v9_23 = v35_10;
                break;
            case 14:
                v2_9 = v4_0.Z$1;
                v6_1 = v4_0.I$2;
                v7_1 = v4_0.I$1;
                v8_0 = v4_0.I$0;
                v10_1 = v4_0.Z$0;
                int v11_17 = ((com.yunke.common.net.entity.ContentModel) v4_0.L$6);
                v12_0 = ((java.util.List) v4_0.L$5);
                long v13_17 = ((String) v4_0.L$4);
                v14_3 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                v15_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v34_7 = v4_0.I$3;
                com.yunke.helper.script.Script v35_9 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                int v1_77 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v28_0 = "";
                v0_2 = v11_17;
                v3_2 = v13_17;
                v11_0 = v35_9;
                v13_0 = v1_77;
                v1_3 = v5_2;
                v5_4 = v34_7;
                break;
            case 15:
                v2_9 = v4_0.Z$1;
                v6_1 = v4_0.I$2;
                v7_1 = v4_0.I$1;
                v8_0 = v4_0.I$0;
                v10_1 = v4_0.Z$0;
                int v11_15 = ((com.yunke.common.net.entity.ContentModel) v4_0.L$6);
                v12_0 = ((java.util.List) v4_0.L$5);
                long v13_15 = ((String) v4_0.L$4);
                v14_3 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                v15_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v34_6 = v4_0.I$3;
                com.yunke.helper.script.Script v35_8 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                int v1_72 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v13_0 = v1_72;
                v1_3 = v5_2;
                v5_5 = v13_15;
                v28_0 = "";
                v0_2 = v11_15;
                v9_8 = v34_6;
                v11_0 = v35_8;
                break;
            case 16:
                v2_11 = v4_0.Z$1;
                v6_1 = v4_0.I$2;
                v7_1 = v4_0.I$1;
                v8_0 = v4_0.I$0;
                v10_1 = v4_0.Z$0;
                int v11_13 = ((com.yunke.common.net.entity.ContentModel) v4_0.L$6);
                v12_0 = ((java.util.List) v4_0.L$5);
                long v13_13 = ((String) v4_0.L$4);
                v14_3 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                v15_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v34_5 = v4_0.I$3;
                com.yunke.helper.script.Script v35_7 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                int v1_66 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v13_0 = v1_66;
                v1_3 = v5_2;
                v5_5 = v13_13;
                v28_0 = "";
                v20_1 = v11_13;
                v9_8 = v34_5;
                v11_0 = v35_7;
                break;
            case 17:
                int v1_31 = v4_0.I$2;
                v2_11 = v4_0.Z$1;
                int v6_3 = v4_0.I$1;
                int v7_6 = v4_0.I$0;
                boolean v8_5 = v4_0.Z$0;
                int v10_8 = ((java.util.List) v4_0.L$5);
                int v11_8 = ((String) v4_0.L$4);
                int v12_7 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                long v13_8 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                int v14_12 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                String v15_14 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v15_2 = v13_8;
                v13_0 = v15_14;
                v28_0 = "";
                v0_13 = v14_12;
                v9_8 = v1_31;
                v1_3 = v5_2;
                v14_3 = v12_7;
                v12_2 = v11_8;
                v11_2 = v10_8;
                v10_1 = v8_5;
                v8_0 = v7_6;
                v7_1 = v6_3;
                break;
            case 18:
                v2_11 = v4_0.Z$2;
                v6_1 = v4_0.Z$1;
                v7_1 = v4_0.I$1;
                v8_0 = v4_0.I$0;
                v10_1 = v4_0.Z$0;
                v11_2 = ((java.util.List) v4_0.L$5);
                v12_2 = ((String) v4_0.L$4);
                long v13_2 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                int v14_7 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v15_10 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                String v34_3 = v4_0.I$2;
                int v1_23 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v28_0 = "";
                v19_5 = v15_10;
                v9_8 = v34_3;
                v15_2 = v14_7;
                v14_3 = v13_2;
                v13_0 = v1_23;
                v1_3 = v5_2;
                break;
            case 19:
                v2_43 = v4_0.Z$1;
                v6_11 = v4_0.I$2;
                int v7_18 = v4_0.I$1;
                boolean v8_21 = v4_0.I$0;
                int v10_26 = v4_0.Z$0;
                v11_39 = ((com.yunke.common.net.entity.ContentModel) v4_0.L$6);
                int v12_33 = ((java.util.List) v4_0.L$5);
                long v13_38 = ((String) v4_0.L$4);
                v14_0 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                String v15_1 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                String v34_1 = v4_0.I$3;
                com.yunke.helper.script.Script v35_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                int v1_6 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v12_1 = v7_18;
                v7_2 = v15_1;
                v15_3 = v12_33;
                v0_4 = v34_1;
                v3_0 = v8_21;
                v28_0 = "";
                v8_1 = v10_26;
                v10_2 = v13_38;
                v13_0 = v1_6;
                v1_3 = v5_2;
                v5_0 = v35_2;
                break;
            case 20:
                v2_43 = v4_0.Z$1;
                v6_11 = v4_0.I$2;
                v12_1 = v4_0.I$1;
                long v13_35 = v4_0.I$0;
                v8_1 = v4_0.Z$0;
                v15_3 = ((java.util.List) v4_0.L$5);
                v10_2 = ((String) v4_0.L$4);
                v11_37 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$3);
                v7_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$2);
                v14_38 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$1);
                String v34_20 = v4_0.I$3;
                int v1_120 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v28_0 = "";
                v0_57 = v13_35;
                v9_45 = v34_20;
                v13_0 = v1_120;
                v1_3 = v5_2;
                break;
            case 21:
                v1_68 = v4_0.I$1;
                v2_1 = v4_0.I$0;
                v6_0 = v4_0.Z$0;
                v8_16 = ((String) v4_0.L$3);
                v9_42 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$2);
                v10_0 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$1);
                v11_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v15_4 = v5_2;
                v17_1 = 1;
                v18_2 = 0;
                break;
            case 22:
                v1_68 = v4_0.I$1;
                v2_1 = v4_0.I$0;
                int v6_9 = ((String) v4_0.L$2);
                boolean v8_12 = ((com.yunke.common.net.entity.FriendVerificationTemplateModel) v4_0.L$1);
                Object v9_40 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v0_43 = v4_0;
                v15_4 = v5_2;
                v20_9 = v6_9;
                v22_7 = v8_12;
                v4_9 = v9_40;
                v17_1 = 1;
                v18_2 = 0;
                break;
            case 23:
                v1_68 = v4_0.I$1;
                v2_1 = v4_0.I$0;
                v4_9 = ((com.yunke.repository.db.table.NotificationMessageModel) v4_0.L$0);
                kotlin.ResultKt.throwOnFailure(v3_3);
                v17_1 = 1;
                v18_2 = 0;
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v15_4;
    }

    public final Object startTask(com.yunke.repository.db.table.NotificationMessageModel p5, int p6, kotlin.coroutines.Continuation p7)
    {
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTask$1 v0_2;
        if (!(p7 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTask$1)) {
            v0_2 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTask$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTask$1) p7);
            Object v1_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTask$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTask$1) p7).label = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v7_1);
            if (com.yunke.helper.util.g.P()) {
                v0_2.label = 1;
                v7_1 = this.startTaskTo(p5, p6, v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            } else {
                com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                return "当前系统不适配，请联系管理员";
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(v7_1);
            }
        }
        return ((String) v7_1);
    }

    public final Object startTaskFromWindow(kotlin.coroutines.Continuation p62)
    {
        Object v2_1;
        if (!(p62 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1)) {
            v2_1 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1(this, p62);
        } else {
            v2_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1) p62);
            java.util.List v3_31 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1) p62).label;
            if ((v3_31 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1) p62).label = (v3_31 - -2147483648);
            }
        }
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1 v8_0 = v2_1;
        int v4_4;
        java.util.List v9_2;
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1 v7_3;
        java.util.List v31;
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1 v7_4;
        java.util.List v3_21;
        java.util.List v3_22;
        String v1_37;
        java.util.List v9_5;
        String v1_39;
        java.util.List v3_6;
        java.util.List v6_0;
        java.util.List v3_8;
        java.util.List v6_5;
        java.util.List v6_7;
        java.util.List v6_9;
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1 v10_0;
        java.util.List v3_16;
        Object v2_4;
        java.util.List v3_17;
        int v4_2;
        int v13_2;
        Object v0_1;
        String v1_3 = v8_0.result;
        Object v2_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v8_0.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v1_3);
                if (com.yunke.helper.util.g.P()) {
                    String v1_2 = com.yunke.helper.script.LanTuSettingsManager.a;
                    v1_2.c();
                    v8_0.L$0 = this;
                    v8_0.label = 1;
                    v1_3 = v1_2.e(v8_0);
                    if (v1_3 != v2_2) {
                        v6_0 = this;
                        if (!((Boolean) v1_3).booleanValue()) {
                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "岚图设置获取失败，将继续执行但不进行岚图变量替换");
                        }
                        v3_6 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.c0(0);
                        v8_0.L$0 = v6_0;
                        v8_0.L$1 = v3_6;
                        v8_0.label = 2;
                        if (v6_0.downOrCopy(v3_6, v8_0) != v2_2) {
                            v8_0.L$0 = v6_0;
                            v8_0.L$1 = v3_6;
                            v8_0.label = 3;
                            if (kotlinx.coroutines.DelayKt.delay(2000, v8_0) != v2_2) {
                                v8_0.L$0 = v6_0;
                                v8_0.L$1 = v3_6;
                                v8_0.label = 4;
                                if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.cleanExpiredTasks(v8_0) != v2_2) {
                                    com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1 v7_1 = v3_6.getContents();
                                    v8_0.L$0 = v6_0;
                                    v8_0.L$1 = v3_6;
                                    v8_0.label = 5;
                                    v1_3 = com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE.getXcxSendList(v7_1, v8_0);
                                    if (v1_3 != v2_2) {
                                        v9_2 = v3_6;
                                        v10_0 = v6_0;
                                        v7_3 = ((java.util.List) v1_3);
                                        String v1_16 = v7_3.isEmpty();
                                        v3_8 = new kotlin.jvm.internal.Ref$ObjectRef();
                                        v3_8.element = "";
                                        if ((!v10_0.needsCustomerName(v9_2)) && (v1_16 != null)) {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "消息中不包含客户昵称变量，跳过获取步骤");
                                            java.util.List v6_6 = v7_3;
                                            v8_0.L$0 = v10_0;
                                            v8_0.L$1 = v9_2;
                                            v8_0.L$2 = v6_6;
                                            v8_0.L$3 = v3_8;
                                            v8_0.L$4 = 0;
                                            v8_0.label = 7;
                                            if (kotlinx.coroutines.DelayKt.delay(1000, v8_0) != v2_2) {
                                                v1_37 = v3_8;
                                                v3_17 = v6_6;
                                                v6_7 = v9_2;
                                                v7_4 = v10_0;
                                                v8_0.L$0 = v7_4;
                                                v8_0.L$1 = v6_7;
                                                v8_0.L$2 = v3_17;
                                                v8_0.L$3 = v1_37;
                                                v8_0.label = 8;
                                                com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1 v26 = v8_0;
                                                v31 = "";
                                                v0_1 = 0;
                                                v8_0 = v26;
                                                if (com.yunke.helper.script.aiimg.ByAi.findTextBaseSuspend$default(com.yunke.helper.script.aiimg.ByAi.INSTANCE, "发消息", 0, 0, 0, 1000, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26, 2096110, 0) != v2_2) {
                                                    v3_22 = v7_4;
                                                    v13_2 = v3_17;
                                                    v4_2 = v6_7;
                                                    int v5_2 = new com.yunke.repository.db.table.NotificationMessageModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194303, 0);
                                                    v5_2.setSenderName(((String) v1_37.element));
                                                    com.yunke.common.net.entity.FriendVerificationTemplateModel v32_4 = new com.yunke.common.net.entity.FriendVerificationTemplateModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
                                                    v8_0.L$0 = v3_22;
                                                    v8_0.L$1 = v13_2;
                                                    v8_0.L$2 = v1_37;
                                                    v8_0.L$3 = v0_1;
                                                    v8_0.label = 9;
                                                    com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1 v10_4 = v8_0;
                                                    int v4_3 = com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.sendMessage$default(v3_22, v4_2, v5_2, 0, 1, v32_4, 0, v10_4, 32, 0);
                                                    v8_0 = v10_4;
                                                    if (v4_3 != v2_2) {
                                                        v9_5 = v3_22;
                                                        v3_21 = v1_37;
                                                        v1_3 = v4_3;
                                                        v4_4 = v13_2;
                                                        v1_39 = ((Boolean) v1_3).booleanValue();
                                                        if ((android.text.TextUtils.isEmpty(((CharSequence) v3_21.element))) || (v4_4.isEmpty())) {
                                                            v8_0.L$0 = v0_1;
                                                            v8_0.L$1 = v0_1;
                                                            v8_0.L$2 = v0_1;
                                                            v8_0.Z$0 = v1_39;
                                                            v8_0.label = 11;
                                                            Object v0_3 = v9_5.checkInterrupt(v8_0);
                                                            if (v0_3 != v2_2) {
                                                                v2_4 = v1_39;
                                                                v1_3 = v0_3;
                                                                if (!((Boolean) v1_3).booleanValue()) {
                                                                    if (v2_4 == null) {
                                                                        return "失败";
                                                                    } else {
                                                                        return v31;
                                                                    }
                                                                } else {
                                                                    return "失败";
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                            java.util.List v6_18 = ((String) v3_21.element);
                                                            v8_0.L$0 = v9_5;
                                                            v8_0.L$1 = v0_1;
                                                            v8_0.L$2 = v0_1;
                                                            v8_0.Z$0 = v1_39;
                                                            v8_0.label = 10;
                                                            java.util.List v3_26 = com.yunke.helper.script.notification.WechatSendSmallRoutineManager.INSTANCE.sendAllXcxSend(v4_4, 0, v6_18, 0, v8_0);
                                                            if (v3_26 != v2_2) {
                                                                v3_16 = v1_39;
                                                                v1_3 = v3_26;
                                                                v6_9 = v9_5;
                                                                String v1_40 = ((kotlin.Pair) v1_3);
                                                                v1_40.component1();
                                                                ((java.util.List) v1_40.component2()).isEmpty();
                                                                v1_39 = v3_16;
                                                                v9_5 = v6_9;
                                                            } else {
                                                            }
                                                        }
                                                    } else {
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        } else {
                                            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "检测到需要客户昵称变量，开始获取...");
                                            com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("正在获取客户昵称...");
                                            v8_0.L$0 = v10_0;
                                            v8_0.L$1 = v9_2;
                                            v8_0.L$2 = v7_3;
                                            v8_0.L$3 = v3_8;
                                            v8_0.L$4 = v3_8;
                                            v8_0.label = 6;
                                            v1_3 = v10_0.getName(v8_0);
                                            if (v1_3 != v2_2) {
                                                v6_5 = v3_8;
                                                v3_8.element = v1_3;
                                                if (((CharSequence) v6_5.element).length() <= 0) {
                                                    com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "获取客户昵称失败");
                                                    com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("获取客户昵称失败，将使用空字符串");
                                                } else {
                                                    String v1_32 = com.yunke.helper.script.Script.a.n();
                                                    java.util.List v3_12 = v6_5.element;
                                                    long v11_1 = new StringBuilder();
                                                    v11_1.append("成功获取客户昵称: ");
                                                    v11_1.append(v3_12);
                                                    com.yunke.util.j.a(v1_32, v11_1.toString());
                                                    String v1_34 = com.yunke.helper.utils.WindowConsoleLogUtils.b.a();
                                                    java.util.List v3_14 = v6_5.element;
                                                    long v11_3 = new StringBuilder();
                                                    v11_3.append("已获取客户昵称: ");
                                                    v11_3.append(v3_14);
                                                    v1_34.f(v11_3.toString());
                                                }
                                                v3_8 = v6_5;
                                            } else {
                                            }
                                        }
                                    } else {
                                    }
                                } else {
                                }
                            } else {
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                    com.yunke.helper.task.data.z0.k("当前系统不适配，请联系管理员");
                    return "当前系统不适配，请联系管理员";
                }
            case 1:
                java.util.List v3_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v6_0 = v3_1;
                break;
            case 2:
                v3_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v8_0.L$1);
                v6_0 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 3:
                v3_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v8_0.L$1);
                v6_0 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 4:
                v3_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v8_0.L$1);
                v6_0 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 5:
                v3_6 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v8_0.L$1);
                v6_0 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 6:
                v3_8 = ((kotlin.jvm.internal.Ref$ObjectRef) v8_0.L$4);
                v6_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v8_0.L$3);
                v7_3 = ((java.util.List) v8_0.L$2);
                v9_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v8_0.L$1);
                v10_0 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
                break;
            case 7:
                java.util.List v3_30 = ((kotlin.jvm.internal.Ref$ObjectRef) v8_0.L$3);
                java.util.List v6_23 = ((java.util.List) v8_0.L$2);
                com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1 v7_13 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v8_0.L$1);
                java.util.List v9_9 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_37 = v3_30;
                v3_17 = v6_23;
                v6_7 = v7_13;
                v7_4 = v9_9;
                break;
            case 8:
                java.util.List v3_28 = ((kotlin.jvm.internal.Ref$ObjectRef) v8_0.L$3);
                java.util.List v6_21 = ((java.util.List) v8_0.L$2);
                com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1 v7_11 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v8_0.L$1);
                java.util.List v9_7 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v1_37 = v3_28;
                v31 = "";
                v0_1 = 0;
                v13_2 = v6_21;
                v4_2 = v7_11;
                v3_22 = v9_7;
                break;
            case 9:
                v3_21 = ((kotlin.jvm.internal.Ref$ObjectRef) v8_0.L$2);
                java.util.List v6_12 = ((java.util.List) v8_0.L$1);
                com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskFromWindow$1 v7_7 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v31 = "";
                v0_1 = 0;
                v4_4 = v6_12;
                v9_5 = v7_7;
                break;
            case 10:
                v3_16 = v8_0.Z$0;
                v6_9 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v1_3);
                v31 = "";
                v0_1 = 0;
                break;
            case 11:
                v2_4 = v8_0.Z$0;
                kotlin.ResultKt.throwOnFailure(v1_3);
                v31 = "";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v2_2;
    }

    public final Object startTaskTo(com.yunke.repository.db.table.NotificationMessageModel p23, int p24, kotlin.coroutines.Continuation p25)
    {
        com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskTo$1 v3_1;
        Object v1_0 = p23;
        if (!(p25 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskTo$1)) {
            v3_1 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskTo$1(this, p25);
        } else {
            v3_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskTo$1) p25);
            Object v4_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskTo$1) p25).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskTo$1) p25).label = (v4_2 - -2147483648);
            }
        }
        com.yunke.repository.db.table.NotificationMessageModel v25_1;
        Object v1_2;
        Object v1_3;
        Object v8_0;
        com.yunke.common.net.AutoMaticFriendVerificationModel v5_7;
        com.yunke.common.net.AutoMaticFriendVerificationModel v5_8;
        Object v14_1;
        Object v14_2;
        Object v2_0;
        int v15_2;
        Object v1_6;
        com.yunke.common.net.AutoMaticFriendVerificationModel v5_5;
        Object v2_3 = v3_1.result;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.repository.db.table.NotificationMessageModel v9_2 = 1;
        switch (v3_1.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_3);
                if (p23 != null) {
                    com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.saveMainSendMsgList.clear();
                    v3_1.L$0 = this;
                    v3_1.L$1 = p23;
                    v2_0 = p24;
                    v3_1.I$0 = p24;
                    v3_1.label = 1;
                    if (this.getMainSendMsgPersonList(v3_1) != v4_1) {
                        v14_1 = this;
                        v3_1.L$0 = v14_1;
                        v3_1.L$1 = v1_0;
                        v3_1.I$0 = v2_0;
                        v3_1.label = 2;
                        if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.cleanExpiredTasks(v3_1) != v4_1) {
                            v5_5 = v1_0;
                            v1_2 = v2_0;
                            Object v2_2 = com.yunke.helper.script.LanTuSettingsManager.a;
                            v2_2.c();
                            v3_1.L$0 = v14_1;
                            v3_1.L$1 = v5_5;
                            v3_1.I$0 = v1_2;
                            v3_1.label = 3;
                            v2_3 = v2_2.e(v3_1);
                            if (v2_3 != v4_1) {
                                v15_2 = v14_1;
                                v14_2 = v5_5;
                                if (!((Boolean) v2_3).booleanValue()) {
                                    com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "岚图设置获取失败，将继续执行但不进行岚图变量替换");
                                }
                                v5_7 = com.yunke.helper.autoTask.AiTaskAutoUtil.a.c0(0);
                                v3_1.L$0 = v15_2;
                                v3_1.L$1 = v14_2;
                                v3_1.L$2 = v5_7;
                                v3_1.I$0 = v1_2;
                                v3_1.label = 4;
                                if (v15_2.downOrCopy(v5_7, v3_1) != v4_1) {
                                    v5_8 = v1_2;
                                    v1_3 = 0;
                                    v8_0 = v5_7;
                                    v3_1.L$0 = v15_2;
                                    v3_1.L$1 = v14_2;
                                    v3_1.L$2 = v8_0;
                                    v3_1.I$0 = v5_8;
                                    v3_1.I$1 = v1_3;
                                    v3_1.label = 5;
                                    if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                        Object v2_14 = com.yunke.helper.autoTask.AiAutoDBUtil.a.q(v5_8);
                                        if (v2_14 != null) {
                                            v3_1.L$0 = v15_2;
                                            v3_1.L$1 = v14_2;
                                            v3_1.L$2 = v8_0;
                                            v3_1.I$0 = v5_8;
                                            v3_1.I$1 = v1_3;
                                            v25_1 = v9_2;
                                            v3_1.label = 7;
                                            if (v15_2.startTiktokGetSendPrivateMsg(v2_14, v8_0, v3_1) != v4_1) {
                                                v1_3++;
                                                v3_1.L$0 = v15_2;
                                                v3_1.L$1 = v14_2;
                                                v3_1.L$2 = v8_0;
                                                v3_1.I$0 = v5_8;
                                                v3_1.I$1 = v1_3;
                                                v3_1.label = 8;
                                                if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                                    Object v2_19 = v14_2;
                                                    com.yunke.repository.db.table.NotificationMessageModel v9_1 = v15_2;
                                                    Integer v18_0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v2_19.isCloneApp());
                                                    v3_1.L$0 = v9_1;
                                                    v3_1.L$1 = v2_19;
                                                    v3_1.L$2 = v8_0;
                                                    v3_1.I$0 = v5_8;
                                                    v3_1.I$1 = v1_3;
                                                    v3_1.label = 9;
                                                    com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$startTaskTo$1 v20_0 = v3_1;
                                                    if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.checkAndExecuteXcxTasks(0, 9, 9, v18_0, "SOURCE_CODE_AUTO_ADD_FRIEND", v20_0) != v4_1) {
                                                        v14_2 = v2_19;
                                                        v15_2 = v9_1;
                                                        v3_1 = v20_0;
                                                        v3_1.L$0 = v15_2;
                                                        v3_1.L$1 = v14_2;
                                                        v3_1.L$2 = v8_0;
                                                        v3_1.I$0 = v5_8;
                                                        v3_1.I$1 = v1_3;
                                                        v3_1.label = 10;
                                                        v2_3 = v15_2.checkInterrupt(v3_1);
                                                        if (v2_3 != v4_1) {
                                                            if (!((Boolean) v2_3).booleanValue()) {
                                                                if (v1_3 < 10) {
                                                                    v9_2 = v25_1;
                                                                } else {
                                                                    v3_1.L$0 = v14_2;
                                                                    v3_1.L$1 = 0;
                                                                    v3_1.L$2 = 0;
                                                                    v3_1.label = 11;
                                                                    if (kotlinx.coroutines.DelayKt.delay(1000, v3_1) != v4_1) {
                                                                        v1_6 = v14_2;
                                                                        Integer v18_1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v1_6.isCloneApp());
                                                                        v3_1.L$0 = 0;
                                                                        v3_1.label = 12;
                                                                        if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.checkAndExecuteXcxTasks(1, 9, 9, v18_1, "SOURCE_CODE_AUTO_ADD_FRIEND", v3_1) != v4_1) {
                                                                            return "";
                                                                        } else {
                                                                            return v4_1;
                                                                        }
                                                                    } else {
                                                                        return v4_1;
                                                                    }
                                                                }
                                                            } else {
                                                                return "失败";
                                                            }
                                                        } else {
                                                            return v4_1;
                                                        }
                                                    } else {
                                                        return v4_1;
                                                    }
                                                } else {
                                                    return v4_1;
                                                }
                                            } else {
                                                return v4_1;
                                            }
                                        } else {
                                            Integer v18_2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(v14_2.isCloneApp());
                                            v3_1.L$0 = 0;
                                            v3_1.L$1 = 0;
                                            v3_1.L$2 = 0;
                                            v3_1.label = 6;
                                            if (com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager.INSTANCE.checkAndExecuteXcxTasks(1, 9, 9, v18_2, "SOURCE_CODE_AUTO_ADD_FRIEND", v3_1) != v4_1) {
                                            } else {
                                                return v4_1;
                                            }
                                        }
                                    } else {
                                        return v4_1;
                                    }
                                } else {
                                    return v4_1;
                                }
                            } else {
                                return v4_1;
                            }
                        } else {
                            return v4_1;
                        }
                    } else {
                        return v4_1;
                    }
                } else {
                    return "失败";
                }
            case 1:
                Object v1_1 = v3_1.I$0;
                com.yunke.common.net.AutoMaticFriendVerificationModel v5_1 = ((com.yunke.repository.db.table.NotificationMessageModel) v3_1.L$1);
                v14_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v2_0 = v1_1;
                v1_0 = v5_1;
                break;
            case 2:
                v1_2 = v3_1.I$0;
                v5_5 = ((com.yunke.repository.db.table.NotificationMessageModel) v3_1.L$1);
                v14_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 3:
                v1_2 = v3_1.I$0;
                v5_5 = ((com.yunke.repository.db.table.NotificationMessageModel) v3_1.L$1);
                v14_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 4:
                v1_2 = v3_1.I$0;
                v5_7 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v3_1.L$2);
                v14_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v3_1.L$1);
                v15_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 5:
                v1_3 = v3_1.I$1;
                v5_8 = v3_1.I$0;
                v8_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v3_1.L$2);
                v14_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v3_1.L$1);
                v15_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 6:
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 7:
                v1_3 = v3_1.I$1;
                v5_8 = v3_1.I$0;
                v8_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v3_1.L$2);
                v14_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v3_1.L$1);
                v15_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v25_1 = 1;
                break;
            case 8:
                v1_3 = v3_1.I$1;
                v5_8 = v3_1.I$0;
                v8_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v3_1.L$2);
                v14_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v3_1.L$1);
                v15_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v25_1 = 1;
                break;
            case 9:
                v1_3 = v3_1.I$1;
                v5_8 = v3_1.I$0;
                v8_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v3_1.L$2);
                v14_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v3_1.L$1);
                v15_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v25_1 = 1;
                break;
            case 10:
                v1_3 = v3_1.I$1;
                v5_8 = v3_1.I$0;
                v8_0 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) v3_1.L$2);
                v14_2 = ((com.yunke.repository.db.table.NotificationMessageModel) v3_1.L$1);
                v15_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_3);
                v25_1 = 1;
                break;
            case 11:
                v1_6 = ((com.yunke.repository.db.table.NotificationMessageModel) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_3);
                break;
            case 12:
                kotlin.ResultKt.throwOnFailure(v2_3);
                return "";
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return "";
    }

    public final Object toSendWorkWechat(int p27, String p28, String p29, String p30, kotlin.coroutines.Continuation p31)
    {
        StringBuilder v3_1;
        String v0_0 = p28;
        if (!(p31 instanceof com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toSendWorkWechat$1)) {
            v3_1 = new com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toSendWorkWechat$1(this, p31);
        } else {
            v3_1 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toSendWorkWechat$1) p31);
            com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg v4_2 = ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toSendWorkWechat$1) p31).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg$toSendWorkWechat$1) p31).label = (v4_2 - -2147483648);
            }
        }
        String v8_0 = v3_1;
        String v1_20;
        String v0_23;
        String v8_1;
        String v5_32;
        int v7_0;
        String v1_22;
        String v12_0;
        int v7_1;
        String v5_16;
        int v7_2;
        String v19_0;
        int v7_3;
        String v5_36;
        int v7_4;
        String v5_0;
        String v6_0;
        int v7_41;
        String v1_26;
        long v13_0;
        String v0_29;
        String v1_27;
        String v0_30;
        String v5_21;
        long v13_3;
        int v14_0;
        int v7_46;
        String v5_24;
        int v15_0;
        int v7_32;
        boolean v2_0;
        String v11_0;
        boolean v23;
        String v0_3;
        boolean v2_1 = v8_0.result;
        StringBuilder v3_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (v8_0.label) {
            case 0:
                kotlin.ResultKt.throwOnFailure(v2_1);
                boolean v2_4 = com.yunke.helper.script.Script.a.n();
                String v5_26 = new StringBuilder();
                v5_26.append("开始发送企微名片: searchName=");
                v5_26.append(p28);
                v5_26.append(", workName=");
                v5_26.append(p30);
                com.yunke.util.j.a(v2_4, v5_26.toString());
                v8_0.L$0 = p28;
                v8_0.L$1 = p29;
                v8_0.L$2 = p30;
                v8_0.label = 1;
                v19_0 = "android.widget.TextView";
                String v5_29 = com.yunke.helper.script.util.WechatScriptUtil.l0(com.yunke.helper.script.util.WechatScriptUtil.a, p27, 0, v8_0, 2, 0);
                if (v5_29 != v3_2) {
                    v14_0 = p30;
                    v1_20 = p29;
                    v2_1 = v5_29;
                    v5_24 = ", workName=";
                    if (((Boolean) v2_1).booleanValue()) {
                        boolean v2_8 = v5_24;
                        v8_0.L$0 = v0_0;
                        v8_0.L$1 = v1_20;
                        v8_0.L$2 = v14_0;
                        v8_0.label = 2;
                        String v27_1 = v1_20;
                        v23 = v2_8;
                        v2_0 = 2;
                        String v16_2 = v8_0;
                        v8_1 = v0_0;
                        v0_3 = 500;
                        String v5_31 = com.yunke.helper.script.util.WechatChattingManager.f0(com.yunke.helper.script.util.WechatChattingManager.a, "", "", v8_1, "", "", 0, 0, 0, v14_0, 0, v16_2, 704, 0);
                        v6_0 = v16_2;
                        if (v5_31 != v3_2) {
                            v7_4 = v5_31;
                            v5_21 = v27_1;
                            if (((Boolean) v7_4).booleanValue()) {
                                v6_0.L$0 = v8_1;
                                v6_0.L$1 = v5_21;
                                v6_0.L$2 = v14_0;
                                v6_0.label = 3;
                                v7_3 = com.yunke.helper.script.util.WechatChattingManager.a.v("个人名片", v6_0);
                                if (v7_3 != v3_2) {
                                    v11_0 = v5_21;
                                    v12_0 = v8_1;
                                    v5_32 = ((Boolean) v7_3).booleanValue();
                                    if (v5_32 != null) {
                                        v8_0 = v6_0;
                                        String v6_6 = com.yunke.helper.script.Script.a.n();
                                        int v7_15 = new StringBuilder();
                                        v7_15.append("开始发送企微名片: types=");
                                        v7_15.append(v5_32);
                                        v7_15.append("---sendName=");
                                        v7_15.append(v11_0);
                                        com.yunke.util.j.a(v6_6, v7_15.toString());
                                        if (v5_32 == null) {
                                            return "失败";
                                        } else {
                                            v8_0.L$0 = v12_0;
                                            v8_0.L$1 = v11_0;
                                            v8_0.L$2 = v14_0;
                                            v8_0.label = 5;
                                            v5_0 = 2000;
                                            if (kotlinx.coroutines.DelayKt.delay(2000, v8_0) != v3_2) {
                                                v13_0 = 1;
                                                int v7_21 = com.yunke.rpa.api.By.a.q("android.widget.EditText").w0(1).w0(1);
                                                v8_0.L$0 = v12_0;
                                                v8_0.L$1 = v11_0;
                                                v8_0.L$2 = v14_0;
                                                v8_0.label = 6;
                                                v7_2 = v7_21.l0(v5_0, v8_0);
                                                if (v7_2 != v3_2) {
                                                    int v7_22 = ((com.yunke.rpa.uni.UiObject) v7_2);
                                                    if (v7_22 != 0) {
                                                        v8_0.L$0 = v12_0;
                                                        v8_0.L$1 = v11_0;
                                                        v8_0.L$2 = v14_0;
                                                        v8_0.label = 7;
                                                        if (v7_22.N0(v11_0, v8_0) != v3_2) {
                                                            v8_0.L$0 = v12_0;
                                                            v8_0.L$1 = v11_0;
                                                            v8_0.L$2 = v14_0;
                                                            v8_0.label = 8;
                                                            if (kotlinx.coroutines.DelayKt.delay(3000, v8_0) != v3_2) {
                                                                int v7_27 = com.yunke.helper.script.Script.a.n();
                                                                int v9_14 = new StringBuilder();
                                                                v9_14.append("开始发送企微名片: 输入完成");
                                                                v9_14.append(v11_0);
                                                                com.yunke.util.j.a(v7_27, v9_14.toString());
                                                                v15_0 = v19_0;
                                                                int v7_31 = com.yunke.rpa.api.By.a.q(v15_0).n0(v11_0).w0(v13_0);
                                                                v8_0.L$0 = v12_0;
                                                                v8_0.L$1 = v11_0;
                                                                v8_0.L$2 = v14_0;
                                                                v8_0.label = 9;
                                                                v7_1 = v7_31.l0(v5_0, v8_0);
                                                                if (v7_1 != v3_2) {
                                                                    v7_32 = ((com.yunke.rpa.uni.UiObject) v7_1);
                                                                    if (v7_32 != 0) {
                                                                        if (v7_32 != 0) {
                                                                            v1_26 = v14_0;
                                                                            v0_30 = v7_32;
                                                                            if (v0_30 != null) {
                                                                                v5_36 = 0;
                                                                                if (v0_30 != null) {
                                                                                    v8_0.L$0 = v12_0;
                                                                                    v8_0.L$1 = v1_26;
                                                                                    v8_0.L$2 = v5_36;
                                                                                    v8_0.L$3 = v5_36;
                                                                                    v8_0.label = 13;
                                                                                    v13_3 = 2000;
                                                                                    if (com.yunke.rpa.uni.UiObject.B(v0_30, 0, 0, v8_0, 3, 0) != v3_2) {
                                                                                        v0_23 = v1_26;
                                                                                        v1_22 = v12_0;
                                                                                        v8_0.L$0 = v1_22;
                                                                                        v8_0.L$1 = v0_23;
                                                                                        v8_0.label = 14;
                                                                                        if (kotlinx.coroutines.DelayKt.delay(v13_3, v8_0) != v3_2) {
                                                                                            boolean v2_16 = com.yunke.rpa.api.By.a.q(v15_0).r0("发送给：").w0(1);
                                                                                            v8_0.L$0 = v1_22;
                                                                                            v8_0.L$1 = v0_23;
                                                                                            v8_0.label = 15;
                                                                                            v2_1 = v2_16.l0(v13_3, v8_0);
                                                                                            if (v2_1 != v3_2) {
                                                                                                if (((com.yunke.rpa.uni.UiObject) v2_1) != null) {
                                                                                                    boolean v2_21 = com.yunke.rpa.api.By.a.q("android.widget.Button").n0("发送").w0(1);
                                                                                                    v8_0.L$0 = v1_22;
                                                                                                    v8_0.L$1 = v0_23;
                                                                                                    v8_0.label = 16;
                                                                                                    v2_1 = v2_21.l0(v13_3, v8_0);
                                                                                                    if (v2_1 != v3_2) {
                                                                                                        String v5_44 = ((com.yunke.rpa.uni.UiObject) v2_1);
                                                                                                        if (v5_44 != null) {
                                                                                                            v8_0.L$0 = v1_22;
                                                                                                            v8_0.L$1 = v0_23;
                                                                                                            v8_0.label = 17;
                                                                                                            if (com.yunke.rpa.uni.UiObject.B(v5_44, 0, 0, v8_0, 3, 0) != v3_2) {
                                                                                                                v8_0.L$0 = v1_22;
                                                                                                                v8_0.L$1 = v0_23;
                                                                                                                v8_0.label = 18;
                                                                                                                if (kotlinx.coroutines.DelayKt.delay(1000, v8_0) != v3_2) {
                                                                                                                    boolean v2_26 = com.yunke.helper.script.Script.a;
                                                                                                                    com.yunke.util.j.a(v2_26.n(), " btn发送成功");
                                                                                                                    StringBuilder v3_6 = com.yunke.helper.script.util.BusinessCardRotationManager.a;
                                                                                                                    if (!v3_6.m(v1_22, v0_23)) {
                                                                                                                        int v7_50 = v23;
                                                                                                                        boolean v2_27 = v2_26.n();
                                                                                                                        StringBuilder v3_8 = new StringBuilder();
                                                                                                                        v3_8.append("标记名片为已使用失败: searchName=");
                                                                                                                        v3_8.append(v1_22);
                                                                                                                        v3_8.append(v7_50);
                                                                                                                        v3_8.append(v0_23);
                                                                                                                        com.yunke.util.j.c(v2_27, v3_8.toString());
                                                                                                                    } else {
                                                                                                                        String v5_49 = v2_26.n();
                                                                                                                        String v6_12 = new StringBuilder();
                                                                                                                        v6_12.append("企微名片发送成功，已标记名片为已使用: searchName=");
                                                                                                                        v6_12.append(v1_22);
                                                                                                                        v6_12.append(v23);
                                                                                                                        v6_12.append(v0_23);
                                                                                                                        com.yunke.util.j.a(v5_49, v6_12.toString());
                                                                                                                        String v0_36 = v2_26.n();
                                                                                                                        String v1_30 = v3_6.g();
                                                                                                                        boolean v2_29 = new StringBuilder();
                                                                                                                        v2_29.append("名片使用后状态: ");
                                                                                                                        v2_29.append(v1_30);
                                                                                                                        com.yunke.util.j.a(v0_36, v2_29.toString());
                                                                                                                    }
                                                                                                                    return "";
                                                                                                                } else {
                                                                                                                }
                                                                                                            } else {
                                                                                                            }
                                                                                                        } else {
                                                                                                            return "没找到发送按钮";
                                                                                                        }
                                                                                                    } else {
                                                                                                    }
                                                                                                } else {
                                                                                                    return "没找到弹窗标题";
                                                                                                }
                                                                                            } else {
                                                                                            }
                                                                                        } else {
                                                                                        }
                                                                                    } else {
                                                                                    }
                                                                                } else {
                                                                                    String v0_42 = com.yunke.helper.script.Script.a.n();
                                                                                    String v1_33 = new StringBuilder();
                                                                                    v1_33.append("没找到需要发送的名称: sendName=");
                                                                                    v1_33.append(v11_0);
                                                                                    com.yunke.util.j.a(v0_42, v1_33.toString());
                                                                                    String v0_44 = new StringBuilder();
                                                                                    v0_44.append("没找到需要发送的名称");
                                                                                    v0_44.append(v11_0);
                                                                                    return v0_44.toString();
                                                                                }
                                                                            } else {
                                                                                int v7_45 = com.yunke.rpa.api.By.a.q(v15_0).o0(v11_0).w0(v13_0);
                                                                                v8_0.L$0 = v12_0;
                                                                                v8_0.L$1 = v11_0;
                                                                                v8_0.L$2 = v1_26;
                                                                                v8_0.L$3 = v0_30;
                                                                                v8_0.label = 12;
                                                                                v7_46 = v7_45.l0(v5_0, v8_0);
                                                                                if (v7_46 != v3_2) {
                                                                                    int v7_47 = ((com.yunke.rpa.uni.UiObject) v7_46);
                                                                                    if (v7_47 == 0) {
                                                                                    } else {
                                                                                        int v9_26 = v7_47.getText();
                                                                                        if ((v9_26 == 0) || (android.text.TextUtils.isEmpty(v9_26))) {
                                                                                        } else {
                                                                                            v5_36 = 0;
                                                                                            if ((!kotlin.text.StringsKt.contains$default(v9_26, "昵称:", 0, v2_0, 0)) && (!kotlin.text.StringsKt.contains$default(v9_26, "微信号:", 0, v2_0, 0))) {
                                                                                            } else {
                                                                                                v0_30 = v7_47;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                }
                                                                            }
                                                                        } else {
                                                                            int v7_38 = com.yunke.rpa.api.By.a.q(v15_0);
                                                                            int v9_22 = new StringBuilder();
                                                                            v9_22.append("微信号: ");
                                                                            v9_22.append(v11_0);
                                                                            int v7_40 = v7_38.n0(v9_22.toString()).w0(v13_0);
                                                                            v8_0.L$0 = v12_0;
                                                                            v8_0.L$1 = v11_0;
                                                                            v8_0.L$2 = v14_0;
                                                                            v8_0.label = 11;
                                                                            String v0_28 = v7_40.l0(v0_3, v8_0);
                                                                            if (v0_28 != v3_2) {
                                                                                v7_41 = v0_28;
                                                                                v1_27 = v11_0;
                                                                                v0_29 = v14_0;
                                                                                v7_32 = ((com.yunke.rpa.uni.UiObject) v7_41);
                                                                                v11_0 = v1_27;
                                                                                v1_26 = v0_29;
                                                                            } else {
                                                                            }
                                                                        }
                                                                    } else {
                                                                        int v7_34 = com.yunke.rpa.api.By.a.q(v15_0);
                                                                        int v9_18 = new StringBuilder();
                                                                        v9_18.append("昵称:  ");
                                                                        v9_18.append(v11_0);
                                                                        int v7_36 = v7_34.n0(v9_18.toString()).w0(v13_0);
                                                                        v8_0.L$0 = v12_0;
                                                                        v8_0.L$1 = v11_0;
                                                                        v8_0.L$2 = v14_0;
                                                                        v8_0.label = 10;
                                                                        v7_0 = v7_36.l0(v0_3, v8_0);
                                                                        if (v7_0 != v3_2) {
                                                                            v7_32 = ((com.yunke.rpa.uni.UiObject) v7_0);
                                                                        } else {
                                                                        }
                                                                    }
                                                                } else {
                                                                }
                                                            } else {
                                                            }
                                                        } else {
                                                        }
                                                    } else {
                                                        return "没找到输入框";
                                                    }
                                                } else {
                                                }
                                            } else {
                                            }
                                        }
                                    } else {
                                        v6_0.L$0 = v12_0;
                                        v6_0.L$1 = v11_0;
                                        v6_0.L$2 = v14_0;
                                        v6_0.label = 4;
                                        v8_0 = v6_0;
                                        v5_16 = com.yunke.helper.script.util.WechatChattingManager.t(com.yunke.helper.script.util.WechatChattingManager.a, "个人名片", 0, v8_0, 2, 0);
                                        if (v5_16 != v3_2) {
                                            v5_32 = ((Boolean) v5_16).booleanValue();
                                        } else {
                                        }
                                    }
                                } else {
                                }
                            } else {
                                com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "搜索客户信息失败111");
                                return "搜索客户信息失败";
                            }
                        } else {
                        }
                    } else {
                        com.yunke.helper.utils.WindowConsoleLogUtils.b.a().f("未找到主界面...");
                        return "没找到主页面";
                    }
                } else {
                }
            case 1:
                String v0_21 = ((String) v8_0.L$2);
                v1_20 = ((String) v8_0.L$1);
                String v5_23 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v14_0 = v0_21;
                v0_0 = v5_23;
                v5_24 = ", workName=";
                v19_0 = "android.widget.TextView";
                break;
            case 2:
                String v0_19 = ((String) v8_0.L$2);
                String v1_18 = ((String) v8_0.L$1);
                String v5_20 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v7_4 = v2_1;
                v19_0 = "android.widget.TextView";
                v6_0 = v8_0;
                v2_0 = 2;
                v23 = ", workName=";
                v14_0 = v0_19;
                v8_1 = v5_20;
                v5_21 = v1_18;
                v0_3 = 500;
                break;
            case 3:
                String v0_17 = ((String) v8_0.L$2);
                String v1_16 = ((String) v8_0.L$1);
                String v5_18 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v7_3 = v2_1;
                v19_0 = "android.widget.TextView";
                v6_0 = v8_0;
                v2_0 = 2;
                v23 = ", workName=";
                v14_0 = v0_17;
                v11_0 = v1_16;
                v12_0 = v5_18;
                v0_3 = 500;
                break;
            case 4:
                String v0_15 = ((String) v8_0.L$2);
                String v1_14 = ((String) v8_0.L$1);
                String v5_15 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v19_0 = "android.widget.TextView";
                v23 = ", workName=";
                v14_0 = v0_15;
                v11_0 = v1_14;
                v12_0 = v5_15;
                v0_3 = 500;
                v5_16 = v2_1;
                v2_0 = 2;
                break;
            case 5:
                String v0_13 = ((String) v8_0.L$2);
                String v1_12 = ((String) v8_0.L$1);
                String v5_12 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v19_0 = "android.widget.TextView";
                v2_0 = 2;
                v23 = ", workName=";
                v14_0 = v0_13;
                v11_0 = v1_12;
                v12_0 = v5_12;
                v0_3 = 500;
                v5_0 = 2000;
                break;
            case 6:
                String v0_11 = ((String) v8_0.L$2);
                String v1_10 = ((String) v8_0.L$1);
                String v5_10 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v7_2 = v2_1;
                v2_0 = 2;
                v13_0 = 1;
                v19_0 = "android.widget.TextView";
                v23 = ", workName=";
                v14_0 = v0_11;
                v11_0 = v1_10;
                v12_0 = v5_10;
                v0_3 = 500;
                v5_0 = 2000;
                break;
            case 7:
                String v0_9 = ((String) v8_0.L$2);
                String v1_8 = ((String) v8_0.L$1);
                String v5_8 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v19_0 = "android.widget.TextView";
                v2_0 = 2;
                v23 = ", workName=";
                v14_0 = v0_9;
                v13_0 = 1;
                v11_0 = v1_8;
                v12_0 = v5_8;
                v0_3 = 500;
                v5_0 = 2000;
                break;
            case 8:
                String v0_7 = ((String) v8_0.L$2);
                String v1_6 = ((String) v8_0.L$1);
                String v5_6 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v19_0 = "android.widget.TextView";
                v2_0 = 2;
                v23 = ", workName=";
                v14_0 = v0_7;
                v13_0 = 1;
                v11_0 = v1_6;
                v12_0 = v5_6;
                v0_3 = 500;
                v5_0 = 2000;
                break;
            case 9:
                String v0_5 = ((String) v8_0.L$2);
                String v1_4 = ((String) v8_0.L$1);
                String v5_4 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v7_1 = v2_1;
                v2_0 = 2;
                v13_0 = 1;
                v15_0 = "android.widget.TextView";
                v23 = ", workName=";
                v14_0 = v0_5;
                v11_0 = v1_4;
                v12_0 = v5_4;
                v0_3 = 500;
                v5_0 = 2000;
                break;
            case 10:
                String v0_2 = ((String) v8_0.L$2);
                String v1_2 = ((String) v8_0.L$1);
                String v5_2 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v7_0 = v2_1;
                v2_0 = 2;
                v13_0 = 1;
                v15_0 = "android.widget.TextView";
                v23 = ", workName=";
                v14_0 = v0_2;
                v11_0 = v1_2;
                v12_0 = v5_2;
                v0_3 = 500;
                v5_0 = 2000;
                break;
            case 11:
                v0_29 = ((String) v8_0.L$2);
                v1_27 = ((String) v8_0.L$1);
                String v5_54 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v7_41 = v2_1;
                v2_0 = 2;
                v13_0 = 1;
                v12_0 = v5_54;
                v15_0 = "android.widget.TextView";
                v23 = ", workName=";
                v5_0 = 2000;
                break;
            case 12:
                v0_30 = ((com.yunke.rpa.uni.UiObject) v8_0.L$3);
                v1_26 = ((String) v8_0.L$2);
                String v5_51 = ((String) v8_0.L$1);
                String v11_4 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v7_46 = v2_1;
                v2_0 = 2;
                v15_0 = "android.widget.TextView";
                v12_0 = v11_4;
                v23 = ", workName=";
                v11_0 = v5_51;
                break;
            case 13:
                v0_23 = ((String) v8_0.L$1);
                v1_22 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v15_0 = "android.widget.TextView";
                v23 = ", workName=";
                v13_3 = 2000;
                break;
            case 14:
                v0_23 = ((String) v8_0.L$1);
                v1_22 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v15_0 = "android.widget.TextView";
                v23 = ", workName=";
                v13_3 = 2000;
                break;
            case 15:
                v0_23 = ((String) v8_0.L$1);
                v1_22 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v23 = ", workName=";
                v13_3 = 2000;
                break;
            case 16:
                v0_23 = ((String) v8_0.L$1);
                v1_22 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v23 = ", workName=";
                break;
            case 17:
                v0_23 = ((String) v8_0.L$1);
                v1_22 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v23 = ", workName=";
                break;
            case 18:
                v0_23 = ((String) v8_0.L$1);
                v1_22 = ((String) v8_0.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v23 = ", workName=";
                break;
            default:
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        return v3_2;
    }
}
