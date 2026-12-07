package com.yunke.repository.model;
public final class TiktokGrowUpTaskModel {
    private String batchId;
    private int collectFrequency;
    private int followFrequency;
    private int frequencyLeft;
    private int frequencyRight;
    private String industry;
    private String interaction;
    private boolean isOpenFollowType;
    private boolean isOpenPrivateMsgType;
    private int likeFrequency;
    private int lookVideoNumber;
    private int messageFrequency;
    private String platform;
    private String privateMsg;
    private String reply;
    private int replyFrequency;
    private int replyType;

    public TiktokGrowUpTaskModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        return;
    }

    public TiktokGrowUpTaskModel(String p4, String p5, int p6, String p7, int p8, int p9, String p10, int p11, int p12, int p13, int p14, int p15, int p16, String p17, boolean p18, boolean p19, String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "interaction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "industry");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "privateMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "batchId");
        this.platform = p4;
        this.interaction = p5;
        this.replyType = p6;
        this.reply = p7;
        this.frequencyLeft = p8;
        this.frequencyRight = p9;
        this.industry = p10;
        this.lookVideoNumber = p11;
        this.likeFrequency = p12;
        this.replyFrequency = p13;
        this.followFrequency = p14;
        this.messageFrequency = p15;
        this.collectFrequency = p16;
        this.privateMsg = p17;
        this.isOpenFollowType = p18;
        this.isOpenPrivateMsgType = p19;
        this.batchId = p20;
        return;
    }

    public synthetic TiktokGrowUpTaskModel(String p19, String p20, int p21, String p22, int p23, int p24, String p25, int p26, int p27, int p28, int p29, int p30, int p31, String p32, boolean p33, boolean p34, String p35, int p36, kotlin.jvm.internal.DefaultConstructorMarker p37)
    {
        boolean v1_1;
        if ((p36 & 1) == 0) {
            v1_1 = p19;
        } else {
            v1_1 = "";
        }
        String v3_1;
        if ((p36 & 2) == 0) {
            v3_1 = p20;
        } else {
            v3_1 = "";
        }
        int v4_1;
        if ((p36 & 4) == 0) {
            v4_1 = p21;
        } else {
            v4_1 = 2;
        }
        String v5_1;
        if ((p36 & 8) == 0) {
            v5_1 = p22;
        } else {
            v5_1 = "";
        }
        int v6_1;
        int v7 = 1;
        if ((p36 & 16) == 0) {
            v6_1 = p23;
        } else {
            v6_1 = 1;
        }
        int v8_1;
        if ((p36 & 32) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = 3;
        }
        String v9_1;
        if ((p36 & 64) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = "";
        }
        int v10_1;
        if ((p36 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = 20;
        }
        int v11_1;
        if ((p36 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = 1;
        }
        int v12_1;
        if ((p36 & 512) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = 1;
        }
        int v13_1;
        if ((p36 & 1024) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = 1;
        }
        int v14_1;
        if ((p36 & 2048) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = 1;
        }
        if ((p36 & 4096) == 0) {
            v7 = p31;
        }
        String v15_2;
        if ((p36 & 8192) == 0) {
            v15_2 = p32;
        } else {
            v15_2 = "";
        }
        boolean v1_3;
        boolean v16 = 0;
        if ((p36 & 16384) == 0) {
            v1_3 = p33;
        } else {
            v1_3 = 0;
        }
        if ((p36 & 32768) == 0) {
            v16 = p34;
        }
        String v36_1;
        if ((p36 & 65536) == 0) {
            v36_1 = p35;
        } else {
            v36_1 = "";
        }
        this(v1_1, v3_1, v4_1, v5_1, v6_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v7, v15_2, v1_3, v16, v36_1);
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokGrowUpTaskModel copy$default(com.yunke.repository.model.TiktokGrowUpTaskModel p17, String p18, String p19, int p20, String p21, int p22, int p23, String p24, int p25, int p26, int p27, int p28, int p29, int p30, String p31, boolean p32, boolean p33, String p34, int p35, Object p36)
    {
        boolean v2_1;
        if ((p35 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.platform;
        }
        String v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.interaction;
        }
        int v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.replyType;
        }
        String v5_1;
        if ((p35 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.reply;
        }
        int v6_1;
        if ((p35 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.frequencyLeft;
        }
        int v7_1;
        if ((p35 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.frequencyRight;
        }
        String v8_1;
        if ((p35 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.industry;
        }
        int v9_1;
        if ((p35 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.lookVideoNumber;
        }
        int v10_1;
        if ((p35 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.likeFrequency;
        }
        int v11_1;
        if ((p35 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.replyFrequency;
        }
        int v12_1;
        if ((p35 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.followFrequency;
        }
        int v13_1;
        if ((p35 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.messageFrequency;
        }
        int v14_1;
        if ((p35 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.collectFrequency;
        }
        String v15_1;
        if ((p35 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.privateMsg;
        }
        boolean v2_3;
        com.yunke.repository.model.TiktokGrowUpTaskModel v18_2 = v2_1;
        if ((p35 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.isOpenFollowType;
        }
        String v1_1;
        if ((p35 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.isOpenPrivateMsgType;
        }
        int v21_1;
        com.yunke.repository.model.TiktokGrowUpTaskModel v18_1;
        boolean v33_1;
        int v26_1;
        String v22_1;
        String v34_1;
        int v27_1;
        int v30_1;
        int v23_1;
        com.yunke.repository.model.TiktokGrowUpTaskModel v19_1;
        boolean v35_1;
        int v28_1;
        int v31_1;
        int v24_1;
        int v29_1;
        String v20_1;
        String v32_1;
        String v25_1;
        if ((p35 & 65536) == 0) {
            v35_1 = p34;
            v34_1 = v1_1;
            v19_1 = v18_2;
            v18_1 = p17;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
        } else {
            v34_1 = v1_1;
            v35_1 = p17.batchId;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
            v19_1 = v18_2;
            v18_1 = p17;
        }
        return v18_1.copy(v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1);
    }

    public final String component1()
    {
        return this.platform;
    }

    public final int component10()
    {
        return this.replyFrequency;
    }

    public final int component11()
    {
        return this.followFrequency;
    }

    public final int component12()
    {
        return this.messageFrequency;
    }

    public final int component13()
    {
        return this.collectFrequency;
    }

    public final String component14()
    {
        return this.privateMsg;
    }

    public final boolean component15()
    {
        return this.isOpenFollowType;
    }

    public final boolean component16()
    {
        return this.isOpenPrivateMsgType;
    }

    public final String component17()
    {
        return this.batchId;
    }

    public final String component2()
    {
        return this.interaction;
    }

    public final int component3()
    {
        return this.replyType;
    }

    public final String component4()
    {
        return this.reply;
    }

    public final int component5()
    {
        return this.frequencyLeft;
    }

    public final int component6()
    {
        return this.frequencyRight;
    }

    public final String component7()
    {
        return this.industry;
    }

    public final int component8()
    {
        return this.lookVideoNumber;
    }

    public final int component9()
    {
        return this.likeFrequency;
    }

    public final com.yunke.repository.model.TiktokGrowUpTaskModel copy(String p20, String p21, int p22, String p23, int p24, int p25, String p26, int p27, int p28, int p29, int p30, int p31, int p32, String p33, boolean p34, boolean p35, String p36)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "interaction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "industry");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "privateMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "batchId");
        return new com.yunke.repository.model.TiktokGrowUpTaskModel(p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokGrowUpTaskModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).platform)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.interaction, ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).interaction)) {
                        if (this.replyType == ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).replyType) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).reply)) {
                                if (this.frequencyLeft == ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).frequencyLeft) {
                                    if (this.frequencyRight == ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).frequencyRight) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.industry, ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).industry)) {
                                            if (this.lookVideoNumber == ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).lookVideoNumber) {
                                                if (this.likeFrequency == ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).likeFrequency) {
                                                    if (this.replyFrequency == ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).replyFrequency) {
                                                        if (this.followFrequency == ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).followFrequency) {
                                                            if (this.messageFrequency == ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).messageFrequency) {
                                                                if (this.collectFrequency == ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).collectFrequency) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.privateMsg, ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).privateMsg)) {
                                                                        if (this.isOpenFollowType == ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).isOpenFollowType) {
                                                                            if (this.isOpenPrivateMsgType == ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).isOpenPrivateMsgType) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.batchId, ((com.yunke.repository.model.TiktokGrowUpTaskModel) p5).batchId)) {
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

    public final String getBatchId()
    {
        return this.batchId;
    }

    public final int getCollectFrequency()
    {
        return this.collectFrequency;
    }

    public final int getFollowFrequency()
    {
        return this.followFrequency;
    }

    public final int getFrequencyLeft()
    {
        return this.frequencyLeft;
    }

    public final int getFrequencyRight()
    {
        return this.frequencyRight;
    }

    public final String getIndustry()
    {
        return this.industry;
    }

    public final String getInteraction()
    {
        return this.interaction;
    }

    public final int getLikeFrequency()
    {
        return this.likeFrequency;
    }

    public final int getLookVideoNumber()
    {
        return this.lookVideoNumber;
    }

    public final int getMessageFrequency()
    {
        return this.messageFrequency;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getPrivateMsg()
    {
        return this.privateMsg;
    }

    public final String getReply()
    {
        return this.reply;
    }

    public final int getReplyFrequency()
    {
        return this.replyFrequency;
    }

    public final int getReplyType()
    {
        return this.replyType;
    }

    public int hashCode()
    {
        int v0_25 = ((((((((((((((((((((((((((this.platform.hashCode() * 31) + this.interaction.hashCode()) * 31) + Integer.hashCode(this.replyType)) * 31) + this.reply.hashCode()) * 31) + Integer.hashCode(this.frequencyLeft)) * 31) + Integer.hashCode(this.frequencyRight)) * 31) + this.industry.hashCode()) * 31) + Integer.hashCode(this.lookVideoNumber)) * 31) + Integer.hashCode(this.likeFrequency)) * 31) + Integer.hashCode(this.replyFrequency)) * 31) + Integer.hashCode(this.followFrequency)) * 31) + Integer.hashCode(this.messageFrequency)) * 31) + Integer.hashCode(this.collectFrequency)) * 31) + this.privateMsg.hashCode());
        int v1_25 = this.isOpenFollowType;
        boolean v2 = 1;
        if (v1_25 != 0) {
            v1_25 = 1;
        }
        int v1_26 = this.isOpenPrivateMsgType;
        if (v1_26 == 0) {
            v2 = v1_26;
        }
        return ((((((v0_25 * 31) + v1_25) * 31) + v2) * 31) + this.batchId.hashCode());
    }

    public final boolean isOpenFollowType()
    {
        return this.isOpenFollowType;
    }

    public final boolean isOpenPrivateMsgType()
    {
        return this.isOpenPrivateMsgType;
    }

    public final void setBatchId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.batchId = p2;
        return;
    }

    public final void setCollectFrequency(int p1)
    {
        this.collectFrequency = p1;
        return;
    }

    public final void setFollowFrequency(int p1)
    {
        this.followFrequency = p1;
        return;
    }

    public final void setFrequencyLeft(int p1)
    {
        this.frequencyLeft = p1;
        return;
    }

    public final void setFrequencyRight(int p1)
    {
        this.frequencyRight = p1;
        return;
    }

    public final void setIndustry(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.industry = p2;
        return;
    }

    public final void setInteraction(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.interaction = p2;
        return;
    }

    public final void setLikeFrequency(int p1)
    {
        this.likeFrequency = p1;
        return;
    }

    public final void setLookVideoNumber(int p1)
    {
        this.lookVideoNumber = p1;
        return;
    }

    public final void setMessageFrequency(int p1)
    {
        this.messageFrequency = p1;
        return;
    }

    public final void setOpenFollowType(boolean p1)
    {
        this.isOpenFollowType = p1;
        return;
    }

    public final void setOpenPrivateMsgType(boolean p1)
    {
        this.isOpenPrivateMsgType = p1;
        return;
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setPrivateMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.privateMsg = p2;
        return;
    }

    public final void setReply(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.reply = p2;
        return;
    }

    public final void setReplyFrequency(int p1)
    {
        this.replyFrequency = p1;
        return;
    }

    public final void setReplyType(int p1)
    {
        this.replyType = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.platform;
        String v2 = this.interaction;
        int v3 = this.replyType;
        String v4 = this.reply;
        int v5 = this.frequencyLeft;
        int v6 = this.frequencyRight;
        String v7 = this.industry;
        int v8 = this.lookVideoNumber;
        int v9 = this.likeFrequency;
        int v10 = this.replyFrequency;
        int v11 = this.followFrequency;
        int v12 = this.messageFrequency;
        int v13 = this.collectFrequency;
        String v14 = this.privateMsg;
        boolean v16 = this.isOpenFollowType;
        boolean v17 = this.isOpenPrivateMsgType;
        String v15_2 = this.batchId;
        String v0_2 = new StringBuilder();
        String v18 = v15_2;
        v0_2.append("TiktokGrowUpTaskModel(platform=");
        v0_2.append(v1_0);
        v0_2.append(", interaction=");
        v0_2.append(v2);
        v0_2.append(", replyType=");
        v0_2.append(v3);
        v0_2.append(", reply=");
        v0_2.append(v4);
        v0_2.append(", frequencyLeft=");
        v0_2.append(v5);
        v0_2.append(", frequencyRight=");
        v0_2.append(v6);
        v0_2.append(", industry=");
        v0_2.append(v7);
        v0_2.append(", lookVideoNumber=");
        v0_2.append(v8);
        v0_2.append(", likeFrequency=");
        v0_2.append(v9);
        v0_2.append(", replyFrequency=");
        v0_2.append(v10);
        v0_2.append(", followFrequency=");
        v0_2.append(v11);
        v0_2.append(", messageFrequency=");
        v0_2.append(v12);
        v0_2.append(", collectFrequency=");
        v0_2.append(v13);
        v0_2.append(", privateMsg=");
        v0_2.append(v14);
        v0_2.append(", isOpenFollowType=");
        v0_2.append(v16);
        v0_2.append(", isOpenPrivateMsgType=");
        v0_2.append(v17);
        v0_2.append(", batchId=");
        v0_2.append(v18);
        v0_2.append(")");
        return v0_2.toString();
    }
}
