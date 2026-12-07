package com.yunke.common.net.entity;
public final class XcxSendTask implements x2.b {
    private long createTime;
    private final String customerName;
    private final int index;
    private com.yunke.repository.db.table.NotificationMessagePendingReplyModel model;
    private String networkId;
    private com.yunke.common.net.request.AutoReplyMatchingContentBody postModel;
    private com.yunke.common.net.entity.FriendVerificationTemplateModel sendPostModel;
    private final String sourceCode;
    private com.yunke.common.net.entity.TaskEntity taskEntity;
    private final String taskId;
    private com.yunke.repository.model.WechatSendMsgAllModel taskModel;
    private final java.util.List xcxList;

    public XcxSendTask(String p2, java.util.List p3, com.yunke.common.net.entity.FriendVerificationTemplateModel p4, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p5, com.yunke.common.net.request.AutoReplyMatchingContentBody p6, com.yunke.repository.model.WechatSendMsgAllModel p7, com.yunke.common.net.entity.TaskEntity p8, int p9, long p10, String p12, String p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "customerName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "xcxList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "sourceCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "networkId");
        this.customerName = p2;
        this.xcxList = p3;
        this.sendPostModel = p4;
        this.model = p5;
        this.postModel = p6;
        this.taskModel = p7;
        this.taskEntity = p8;
        this.index = p9;
        this.createTime = p10;
        this.taskId = p12;
        this.sourceCode = p13;
        this.networkId = p14;
        return;
    }

    public synthetic XcxSendTask(String p18, java.util.List p19, com.yunke.common.net.entity.FriendVerificationTemplateModel p20, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p21, com.yunke.common.net.request.AutoReplyMatchingContentBody p22, com.yunke.repository.model.WechatSendMsgAllModel p23, com.yunke.common.net.entity.TaskEntity p24, int p25, long p26, String p28, String p29, String p30, int p31, kotlin.jvm.internal.DefaultConstructorMarker p32)
    {
        com.yunke.common.net.entity.FriendVerificationTemplateModel v6;
        if ((p31 & 4) == 0) {
            v6 = p20;
        } else {
            v6 = 0;
        }
        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v7;
        if ((p31 & 8) == 0) {
            v7 = p21;
        } else {
            v7 = 0;
        }
        com.yunke.common.net.request.AutoReplyMatchingContentBody v8;
        if ((p31 & 16) == 0) {
            v8 = p22;
        } else {
            v8 = 0;
        }
        com.yunke.repository.model.WechatSendMsgAllModel v9;
        if ((p31 & 32) == 0) {
            v9 = p23;
        } else {
            v9 = 0;
        }
        com.yunke.common.net.entity.TaskEntity v10;
        if ((p31 & 64) == 0) {
            v10 = p24;
        } else {
            v10 = 0;
        }
        long v12;
        if ((p31 & 256) == 0) {
            v12 = p26;
        } else {
            v12 = System.currentTimeMillis();
        }
        String v14;
        if ((p31 & 512) == 0) {
            v14 = p28;
        } else {
            v14 = "";
        }
        String v15;
        if ((p31 & 1024) == 0) {
            v15 = p29;
        } else {
            v15 = "";
        }
        String v16;
        if ((p31 & 2048) == 0) {
            v16 = p30;
        } else {
            v16 = "";
        }
        this(p18, p19, v6, v7, v8, v9, v10, p25, v12, v14, v15, v16);
        return;
    }

    public static synthetic com.yunke.common.net.entity.XcxSendTask copy$default(com.yunke.common.net.entity.XcxSendTask p12, String p13, java.util.List p14, com.yunke.common.net.entity.FriendVerificationTemplateModel p15, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p16, com.yunke.common.net.request.AutoReplyMatchingContentBody p17, com.yunke.repository.model.WechatSendMsgAllModel p18, com.yunke.common.net.entity.TaskEntity p19, int p20, long p21, String p23, String p24, String p25, int p26, Object p27)
    {
        if ((p26 & 1) != 0) {
            p13 = p12.customerName;
        }
        java.util.List v1_2;
        if ((p26 & 2) == 0) {
            v1_2 = p14;
        } else {
            v1_2 = p12.xcxList;
        }
        com.yunke.common.net.entity.FriendVerificationTemplateModel v2_0;
        if ((p26 & 4) == 0) {
            v2_0 = p15;
        } else {
            v2_0 = p12.sendPostModel;
        }
        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v3_1;
        if ((p26 & 8) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = p12.model;
        }
        com.yunke.common.net.request.AutoReplyMatchingContentBody v4_1;
        if ((p26 & 16) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = p12.postModel;
        }
        com.yunke.repository.model.WechatSendMsgAllModel v5_1;
        if ((p26 & 32) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = p12.taskModel;
        }
        com.yunke.common.net.entity.TaskEntity v6_1;
        if ((p26 & 64) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = p12.taskEntity;
        }
        int v7_1;
        if ((p26 & 128) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = p12.index;
        }
        long v8_1;
        if ((p26 & 256) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = p12.createTime;
        }
        String v10_1;
        if ((p26 & 512) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = p12.taskId;
        }
        String v11_1;
        if ((p26 & 1024) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = p12.sourceCode;
        }
        if ((p26 & 2048) == 0) {
            p27 = p25;
        } else {
            p27 = p12.networkId;
        }
        return p12.copy(p13, v1_2, v2_0, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v10_1, v11_1, p27);
    }

    public final String component1()
    {
        return this.customerName;
    }

    public final String component10()
    {
        return this.taskId;
    }

    public final String component11()
    {
        return this.sourceCode;
    }

    public final String component12()
    {
        return this.networkId;
    }

    public final java.util.List component2()
    {
        return this.xcxList;
    }

    public final com.yunke.common.net.entity.FriendVerificationTemplateModel component3()
    {
        return this.sendPostModel;
    }

    public final com.yunke.repository.db.table.NotificationMessagePendingReplyModel component4()
    {
        return this.model;
    }

    public final com.yunke.common.net.request.AutoReplyMatchingContentBody component5()
    {
        return this.postModel;
    }

    public final com.yunke.repository.model.WechatSendMsgAllModel component6()
    {
        return this.taskModel;
    }

    public final com.yunke.common.net.entity.TaskEntity component7()
    {
        return this.taskEntity;
    }

    public final int component8()
    {
        return this.index;
    }

    public final long component9()
    {
        return this.createTime;
    }

    public final com.yunke.common.net.entity.XcxSendTask copy(String p16, java.util.List p17, com.yunke.common.net.entity.FriendVerificationTemplateModel p18, com.yunke.repository.db.table.NotificationMessagePendingReplyModel p19, com.yunke.common.net.request.AutoReplyMatchingContentBody p20, com.yunke.repository.model.WechatSendMsgAllModel p21, com.yunke.common.net.entity.TaskEntity p22, int p23, long p24, String p26, String p27, String p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "customerName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "xcxList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "sourceCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "networkId");
        return new com.yunke.common.net.entity.XcxSendTask(p16, p17, p18, p19, p20, p21, p22, p23, p24, p26, p27, p28);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.common.net.entity.XcxSendTask)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.common.net.entity.XcxSendTask) p8).customerName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.xcxList, ((com.yunke.common.net.entity.XcxSendTask) p8).xcxList)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendPostModel, ((com.yunke.common.net.entity.XcxSendTask) p8).sendPostModel)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.common.net.entity.XcxSendTask) p8).model)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.postModel, ((com.yunke.common.net.entity.XcxSendTask) p8).postModel)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskModel, ((com.yunke.common.net.entity.XcxSendTask) p8).taskModel)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskEntity, ((com.yunke.common.net.entity.XcxSendTask) p8).taskEntity)) {
                                            if (this.index == ((com.yunke.common.net.entity.XcxSendTask) p8).index) {
                                                if (this.createTime == ((com.yunke.common.net.entity.XcxSendTask) p8).createTime) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.common.net.entity.XcxSendTask) p8).taskId)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.sourceCode, ((com.yunke.common.net.entity.XcxSendTask) p8).sourceCode)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.networkId, ((com.yunke.common.net.entity.XcxSendTask) p8).networkId)) {
                                                                return 1;
                                                            } else {
                                                                return 0;
                                                            }
                                                        } else {
                                                            return 0;
                                                        }
                                                    } else {
                                                        return 0;
                                                    }
                                                } else {
                                                    return 0;
                                                }
                                            } else {
                                                return 0;
                                            }
                                        } else {
                                            return 0;
                                        }
                                    } else {
                                        return 0;
                                    }
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final int getIndex()
    {
        return this.index;
    }

    public final com.yunke.repository.db.table.NotificationMessagePendingReplyModel getModel()
    {
        return this.model;
    }

    public final String getNetworkId()
    {
        return this.networkId;
    }

    public final com.yunke.common.net.request.AutoReplyMatchingContentBody getPostModel()
    {
        return this.postModel;
    }

    public final com.yunke.common.net.entity.FriendVerificationTemplateModel getSendPostModel()
    {
        return this.sendPostModel;
    }

    public final String getSourceCode()
    {
        return this.sourceCode;
    }

    public final com.yunke.common.net.entity.TaskEntity getTaskEntity()
    {
        return this.taskEntity;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public final com.yunke.repository.model.WechatSendMsgAllModel getTaskModel()
    {
        return this.taskModel;
    }

    public final java.util.List getXcxList()
    {
        return this.xcxList;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_23 = (((this.customerName.hashCode() * 31) + this.xcxList.hashCode()) * 31);
        int v1_20 = this.sendPostModel;
        int v2 = 0;
        if (v1_20 != 0) {
            v1_0 = v1_20.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_2;
        int v0_2 = ((v0_23 + v1_0) * 31);
        int v1_1 = this.model;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        int v1_3 = this.postModel;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_8 = ((v0_5 + v1_4) * 31);
        int v1_5 = this.taskModel;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v0_10 = ((v0_8 + v1_6) * 31);
        int v1_7 = this.taskEntity;
        if (v1_7 != 0) {
            v2 = v1_7.hashCode();
        }
        return (((((((((((v0_10 + v2) * 31) + Integer.hashCode(this.index)) * 31) + Long.hashCode(this.createTime)) * 31) + this.taskId.hashCode()) * 31) + this.sourceCode.hashCode()) * 31) + this.networkId.hashCode());
    }

    public final void setCreateTime(long p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setModel(com.yunke.repository.db.table.NotificationMessagePendingReplyModel p1)
    {
        this.model = p1;
        return;
    }

    public final void setNetworkId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.networkId = p2;
        return;
    }

    public final void setPostModel(com.yunke.common.net.request.AutoReplyMatchingContentBody p1)
    {
        this.postModel = p1;
        return;
    }

    public final void setSendPostModel(com.yunke.common.net.entity.FriendVerificationTemplateModel p1)
    {
        this.sendPostModel = p1;
        return;
    }

    public final void setTaskEntity(com.yunke.common.net.entity.TaskEntity p1)
    {
        this.taskEntity = p1;
        return;
    }

    public final void setTaskModel(com.yunke.repository.model.WechatSendMsgAllModel p1)
    {
        this.taskModel = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("XcxSendTask(customerName=");
        v0_1.append(this.customerName);
        v0_1.append(", xcxList=");
        v0_1.append(this.xcxList);
        v0_1.append(", sendPostModel=");
        v0_1.append(this.sendPostModel);
        v0_1.append(", model=");
        v0_1.append(this.model);
        v0_1.append(", postModel=");
        v0_1.append(this.postModel);
        v0_1.append(", taskModel=");
        v0_1.append(this.taskModel);
        v0_1.append(", taskEntity=");
        v0_1.append(this.taskEntity);
        v0_1.append(", index=");
        v0_1.append(this.index);
        v0_1.append(", createTime=");
        v0_1.append(this.createTime);
        v0_1.append(", taskId=");
        v0_1.append(this.taskId);
        v0_1.append(", sourceCode=");
        v0_1.append(this.sourceCode);
        v0_1.append(", networkId=");
        v0_1.append(this.networkId);
        v0_1.append(41);
        return v0_1.toString();
    }
}
