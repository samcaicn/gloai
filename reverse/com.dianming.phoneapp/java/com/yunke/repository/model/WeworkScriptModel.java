package com.yunke.repository.model;
public final class WeworkScriptModel {
    private String addTime;
    private int childLabelState;
    private int contactState;
    private String currentLabel;
    private int currentLabelState;
    private int currentLabelType;
    private String labels;
    private String nickname;
    private int searchType;
    private String sendMsgTime;
    private int sendState;

    public WeworkScriptModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public WeworkScriptModel(String p2, String p3, int p4, String p5, int p6, int p7, int p8, int p9, String p10, String p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "labels");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "currentLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "addTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "sendMsgTime");
        this.nickname = p2;
        this.labels = p3;
        this.searchType = p4;
        this.currentLabel = p5;
        this.currentLabelType = p6;
        this.currentLabelState = p7;
        this.childLabelState = p8;
        this.contactState = p9;
        this.addTime = p10;
        this.sendMsgTime = p11;
        this.sendState = p12;
        return;
    }

    public synthetic WeworkScriptModel(String p3, String p4, int p5, String p6, int p7, int p8, int p9, int p10, String p11, String p12, int p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p3 = "";
        }
        if ((p14 & 2) != 0) {
            p4 = "";
        }
        if ((p14 & 4) != 0) {
            p5 = 1;
        }
        if ((p14 & 8) != 0) {
            p6 = "";
        }
        if ((p14 & 16) != 0) {
            p7 = 0;
        }
        if ((p14 & 32) != 0) {
            p8 = 0;
        }
        if ((p14 & 64) != 0) {
            p9 = 0;
        }
        if ((p14 & 128) != 0) {
            p10 = 0;
        }
        if ((p14 & 256) != 0) {
            p11 = "";
        }
        if ((p14 & 512) != 0) {
            p12 = "";
        }
        int v14_2;
        if ((p14 & 1024) == 0) {
            v14_2 = p13;
        } else {
            v14_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, v14_2);
        return;
    }

    public static synthetic com.yunke.repository.model.WeworkScriptModel copy$default(com.yunke.repository.model.WeworkScriptModel p0, String p1, String p2, int p3, String p4, int p5, int p6, int p7, int p8, String p9, String p10, int p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.nickname;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.labels;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.searchType;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.currentLabel;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.currentLabelType;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.currentLabelState;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.childLabelState;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.contactState;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.addTime;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.sendMsgTime;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.sendState;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final String component1()
    {
        return this.nickname;
    }

    public final String component10()
    {
        return this.sendMsgTime;
    }

    public final int component11()
    {
        return this.sendState;
    }

    public final String component2()
    {
        return this.labels;
    }

    public final int component3()
    {
        return this.searchType;
    }

    public final String component4()
    {
        return this.currentLabel;
    }

    public final int component5()
    {
        return this.currentLabelType;
    }

    public final int component6()
    {
        return this.currentLabelState;
    }

    public final int component7()
    {
        return this.childLabelState;
    }

    public final int component8()
    {
        return this.contactState;
    }

    public final String component9()
    {
        return this.addTime;
    }

    public final com.yunke.repository.model.WeworkScriptModel copy(String p14, String p15, int p16, String p17, int p18, int p19, int p20, int p21, String p22, String p23, int p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "labels");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "currentLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "addTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "sendMsgTime");
        return new com.yunke.repository.model.WeworkScriptModel(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WeworkScriptModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.repository.model.WeworkScriptModel) p5).nickname)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.labels, ((com.yunke.repository.model.WeworkScriptModel) p5).labels)) {
                        if (this.searchType == ((com.yunke.repository.model.WeworkScriptModel) p5).searchType) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.currentLabel, ((com.yunke.repository.model.WeworkScriptModel) p5).currentLabel)) {
                                if (this.currentLabelType == ((com.yunke.repository.model.WeworkScriptModel) p5).currentLabelType) {
                                    if (this.currentLabelState == ((com.yunke.repository.model.WeworkScriptModel) p5).currentLabelState) {
                                        if (this.childLabelState == ((com.yunke.repository.model.WeworkScriptModel) p5).childLabelState) {
                                            if (this.contactState == ((com.yunke.repository.model.WeworkScriptModel) p5).contactState) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.addTime, ((com.yunke.repository.model.WeworkScriptModel) p5).addTime)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendMsgTime, ((com.yunke.repository.model.WeworkScriptModel) p5).sendMsgTime)) {
                                                        if (this.sendState == ((com.yunke.repository.model.WeworkScriptModel) p5).sendState) {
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
            return 1;
        }
    }

    public final String getAddTime()
    {
        return this.addTime;
    }

    public final int getChildLabelState()
    {
        return this.childLabelState;
    }

    public final int getContactState()
    {
        return this.contactState;
    }

    public final String getCurrentLabel()
    {
        return this.currentLabel;
    }

    public final int getCurrentLabelState()
    {
        return this.currentLabelState;
    }

    public final int getCurrentLabelType()
    {
        return this.currentLabelType;
    }

    public final String getLabels()
    {
        return this.labels;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final int getSearchType()
    {
        return this.searchType;
    }

    public final String getSendMsgTime()
    {
        return this.sendMsgTime;
    }

    public final int getSendState()
    {
        return this.sendState;
    }

    public int hashCode()
    {
        return ((((((((((((((((((((this.nickname.hashCode() * 31) + this.labels.hashCode()) * 31) + Integer.hashCode(this.searchType)) * 31) + this.currentLabel.hashCode()) * 31) + Integer.hashCode(this.currentLabelType)) * 31) + Integer.hashCode(this.currentLabelState)) * 31) + Integer.hashCode(this.childLabelState)) * 31) + Integer.hashCode(this.contactState)) * 31) + this.addTime.hashCode()) * 31) + this.sendMsgTime.hashCode()) * 31) + Integer.hashCode(this.sendState));
    }

    public final void setAddTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.addTime = p2;
        return;
    }

    public final void setChildLabelState(int p1)
    {
        this.childLabelState = p1;
        return;
    }

    public final void setContactState(int p1)
    {
        this.contactState = p1;
        return;
    }

    public final void setCurrentLabel(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.currentLabel = p2;
        return;
    }

    public final void setCurrentLabelState(int p1)
    {
        this.currentLabelState = p1;
        return;
    }

    public final void setCurrentLabelType(int p1)
    {
        this.currentLabelType = p1;
        return;
    }

    public final void setLabels(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.labels = p2;
        return;
    }

    public final void setNickname(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.nickname = p2;
        return;
    }

    public final void setSearchType(int p1)
    {
        this.searchType = p1;
        return;
    }

    public final void setSendMsgTime(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendMsgTime = p2;
        return;
    }

    public final void setSendState(int p1)
    {
        this.sendState = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.nickname;
        String v1 = this.labels;
        int v2 = this.searchType;
        String v3 = this.currentLabel;
        int v4 = this.currentLabelType;
        int v5 = this.currentLabelState;
        int v6 = this.childLabelState;
        int v7 = this.contactState;
        String v8 = this.addTime;
        String v9 = this.sendMsgTime;
        int v10 = this.sendState;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("WeworkScriptModel(nickname=");
        v11_1.append(v0_0);
        v11_1.append(", labels=");
        v11_1.append(v1);
        v11_1.append(", searchType=");
        v11_1.append(v2);
        v11_1.append(", currentLabel=");
        v11_1.append(v3);
        v11_1.append(", currentLabelType=");
        v11_1.append(v4);
        v11_1.append(", currentLabelState=");
        v11_1.append(v5);
        v11_1.append(", childLabelState=");
        v11_1.append(v6);
        v11_1.append(", contactState=");
        v11_1.append(v7);
        v11_1.append(", addTime=");
        v11_1.append(v8);
        v11_1.append(", sendMsgTime=");
        v11_1.append(v9);
        v11_1.append(", sendState=");
        v11_1.append(v10);
        v11_1.append(")");
        return v11_1.toString();
    }
}
