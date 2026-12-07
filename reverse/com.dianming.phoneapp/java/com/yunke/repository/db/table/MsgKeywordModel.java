package com.yunke.repository.db.table;
public final class MsgKeywordModel {
    private final int _id;
    private String combinationMsg;
    private String customerWxNickName;
    private String keyword;
    private String message;
    private String packageName;
    private String roomid;
    private java.util.Date screenshotTime;
    private String scriptLibraryId;
    private String toNickName;
    private int type;
    private String userWxNickName;

    public MsgKeywordModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0);
        return;
    }

    public MsgKeywordModel(int p2, String p3, java.util.Date p4, String p5, String p6, String p7, String p8, String p9, int p10, String p11, String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "combinationMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "keyword");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "scriptLibraryId");
        this._id = p2;
        this.combinationMsg = p3;
        this.screenshotTime = p4;
        this.roomid = p5;
        this.toNickName = p6;
        this.userWxNickName = p7;
        this.customerWxNickName = p8;
        this.message = p9;
        this.type = p10;
        this.packageName = p11;
        this.keyword = p12;
        this.scriptLibraryId = p13;
        return;
    }

    public synthetic MsgKeywordModel(int p12, String p13, java.util.Date p14, String p15, String p16, String p17, String p18, String p19, int p20, String p21, String p22, String p23, int p24, kotlin.jvm.internal.DefaultConstructorMarker p25)
    {
        int v2 = 0;
        if ((p24 & 1) != 0) {
            p12 = 0;
        }
        if ((p24 & 2) != 0) {
            p13 = "";
        }
        java.util.Date v1_1;
        String v4 = 0;
        if ((p24 & 4) == 0) {
            v1_1 = p14;
        } else {
            v1_1 = 0;
        }
        String v5_1;
        if ((p24 & 8) == 0) {
            v5_1 = p15;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p24 & 16) == 0) {
            v6_1 = p16;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p24 & 32) == 0) {
            v7_1 = p17;
        } else {
            v7_1 = 0;
        }
        if ((p24 & 64) == 0) {
            v4 = p18;
        }
        String v8_2;
        if ((p24 & 128) == 0) {
            v8_2 = p19;
        } else {
            v8_2 = "";
        }
        if ((p24 & 256) == 0) {
            v2 = p20;
        }
        String v9_2;
        if ((p24 & 512) == 0) {
            v9_2 = p21;
        } else {
            v9_2 = "";
        }
        String v10_1;
        if ((p24 & 1024) == 0) {
            v10_1 = p22;
        } else {
            v10_1 = "";
        }
        String v24_1;
        if ((p24 & 2048) == 0) {
            v24_1 = p23;
        } else {
            v24_1 = "";
        }
        this(p12, p13, v1_1, v5_1, v6_1, v7_1, v4, v8_2, v2, v9_2, v10_1, v24_1);
        return;
    }

    public static synthetic com.yunke.repository.db.table.MsgKeywordModel copy$default(com.yunke.repository.db.table.MsgKeywordModel p0, int p1, String p2, java.util.Date p3, String p4, String p5, String p6, String p7, String p8, int p9, String p10, String p11, String p12, int p13, Object p14)
    {
        if ((p13 & 1) != 0) {
            p1 = p0._id;
        }
        if ((p13 & 2) != 0) {
            p2 = p0.combinationMsg;
        }
        if ((p13 & 4) != 0) {
            p3 = p0.screenshotTime;
        }
        if ((p13 & 8) != 0) {
            p4 = p0.roomid;
        }
        if ((p13 & 16) != 0) {
            p5 = p0.toNickName;
        }
        if ((p13 & 32) != 0) {
            p6 = p0.userWxNickName;
        }
        if ((p13 & 64) != 0) {
            p7 = p0.customerWxNickName;
        }
        if ((p13 & 128) != 0) {
            p8 = p0.message;
        }
        if ((p13 & 256) != 0) {
            p9 = p0.type;
        }
        if ((p13 & 512) != 0) {
            p10 = p0.packageName;
        }
        if ((p13 & 1024) != 0) {
            p11 = p0.keyword;
        }
        if ((p13 & 2048) != 0) {
            p12 = p0.scriptLibraryId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public final int component1()
    {
        return this._id;
    }

    public final String component10()
    {
        return this.packageName;
    }

    public final String component11()
    {
        return this.keyword;
    }

    public final String component12()
    {
        return this.scriptLibraryId;
    }

    public final String component2()
    {
        return this.combinationMsg;
    }

    public final java.util.Date component3()
    {
        return this.screenshotTime;
    }

    public final String component4()
    {
        return this.roomid;
    }

    public final String component5()
    {
        return this.toNickName;
    }

    public final String component6()
    {
        return this.userWxNickName;
    }

    public final String component7()
    {
        return this.customerWxNickName;
    }

    public final String component8()
    {
        return this.message;
    }

    public final int component9()
    {
        return this.type;
    }

    public final com.yunke.repository.db.table.MsgKeywordModel copy(int p15, String p16, java.util.Date p17, String p18, String p19, String p20, String p21, String p22, int p23, String p24, String p25, String p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "combinationMsg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "packageName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "keyword");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "scriptLibraryId");
        return new com.yunke.repository.db.table.MsgKeywordModel(p15, p16, p17, p18, p19, p20, p21, p22, p23, p24, p25, p26);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.db.table.MsgKeywordModel)) {
                if (this._id == ((com.yunke.repository.db.table.MsgKeywordModel) p5)._id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.combinationMsg, ((com.yunke.repository.db.table.MsgKeywordModel) p5).combinationMsg)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.screenshotTime, ((com.yunke.repository.db.table.MsgKeywordModel) p5).screenshotTime)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomid, ((com.yunke.repository.db.table.MsgKeywordModel) p5).roomid)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.toNickName, ((com.yunke.repository.db.table.MsgKeywordModel) p5).toNickName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.userWxNickName, ((com.yunke.repository.db.table.MsgKeywordModel) p5).userWxNickName)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerWxNickName, ((com.yunke.repository.db.table.MsgKeywordModel) p5).customerWxNickName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.repository.db.table.MsgKeywordModel) p5).message)) {
                                                if (this.type == ((com.yunke.repository.db.table.MsgKeywordModel) p5).type) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.packageName, ((com.yunke.repository.db.table.MsgKeywordModel) p5).packageName)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.repository.db.table.MsgKeywordModel) p5).keyword)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.scriptLibraryId, ((com.yunke.repository.db.table.MsgKeywordModel) p5).scriptLibraryId)) {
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

    public final String getCombinationMsg()
    {
        return this.combinationMsg;
    }

    public final String getCustomerWxNickName()
    {
        return this.customerWxNickName;
    }

    public final String getKeyword()
    {
        return this.keyword;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final String getPackageName()
    {
        return this.packageName;
    }

    public final String getRoomid()
    {
        return this.roomid;
    }

    public final java.util.Date getScreenshotTime()
    {
        return this.screenshotTime;
    }

    public final String getScriptLibraryId()
    {
        return this.scriptLibraryId;
    }

    public final String getToNickName()
    {
        return this.toNickName;
    }

    public final int getType()
    {
        return this.type;
    }

    public final String getUserWxNickName()
    {
        return this.userWxNickName;
    }

    public final int get_id()
    {
        return this._id;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_23 = (((Integer.hashCode(this._id) * 31) + this.combinationMsg.hashCode()) * 31);
        int v1_20 = this.screenshotTime;
        int v2 = 0;
        if (v1_20 != 0) {
            v1_0 = v1_20.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_2;
        int v0_2 = ((v0_23 + v1_0) * 31);
        int v1_1 = this.roomid;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        int v1_3 = this.toNickName;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_8 = ((v0_5 + v1_4) * 31);
        int v1_5 = this.userWxNickName;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v0_10 = ((v0_8 + v1_6) * 31);
        int v1_7 = this.customerWxNickName;
        if (v1_7 != 0) {
            v2 = v1_7.hashCode();
        }
        return (((((((((((v0_10 + v2) * 31) + this.message.hashCode()) * 31) + Integer.hashCode(this.type)) * 31) + this.packageName.hashCode()) * 31) + this.keyword.hashCode()) * 31) + this.scriptLibraryId.hashCode());
    }

    public final void setCombinationMsg(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.combinationMsg = p2;
        return;
    }

    public final void setCustomerWxNickName(String p1)
    {
        this.customerWxNickName = p1;
        return;
    }

    public final void setKeyword(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.keyword = p2;
        return;
    }

    public final void setMessage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.message = p2;
        return;
    }

    public final void setPackageName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.packageName = p2;
        return;
    }

    public final void setRoomid(String p1)
    {
        this.roomid = p1;
        return;
    }

    public final void setScreenshotTime(java.util.Date p1)
    {
        this.screenshotTime = p1;
        return;
    }

    public final void setScriptLibraryId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.scriptLibraryId = p2;
        return;
    }

    public final void setToNickName(String p1)
    {
        this.toNickName = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public final void setUserWxNickName(String p1)
    {
        this.userWxNickName = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this._id;
        String v1 = this.combinationMsg;
        java.util.Date v2 = this.screenshotTime;
        String v3 = this.roomid;
        String v4 = this.toNickName;
        String v5 = this.userWxNickName;
        String v6 = this.customerWxNickName;
        String v7 = this.message;
        int v8 = this.type;
        String v9 = this.packageName;
        String v10 = this.keyword;
        String v11 = this.scriptLibraryId;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("MsgKeywordModel(_id=");
        v12_1.append(v0_0);
        v12_1.append(", combinationMsg=");
        v12_1.append(v1);
        v12_1.append(", screenshotTime=");
        v12_1.append(v2);
        v12_1.append(", roomid=");
        v12_1.append(v3);
        v12_1.append(", toNickName=");
        v12_1.append(v4);
        v12_1.append(", userWxNickName=");
        v12_1.append(v5);
        v12_1.append(", customerWxNickName=");
        v12_1.append(v6);
        v12_1.append(", message=");
        v12_1.append(v7);
        v12_1.append(", type=");
        v12_1.append(v8);
        v12_1.append(", packageName=");
        v12_1.append(v9);
        v12_1.append(", keyword=");
        v12_1.append(v10);
        v12_1.append(", scriptLibraryId=");
        v12_1.append(v11);
        v12_1.append(")");
        return v12_1.toString();
    }
}
