package com.yunke.repository.model;
public final class TabItem implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int id;
    private int intentType;
    private String msgs;
    private String tabText;
    private String topText;
    private String topTextHint;
    private String type;

    static TabItem()
    {
        com.yunke.repository.model.TabItem.CREATOR = new com.yunke.repository.model.TabItem$Creator();
        return;
    }

    public TabItem()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public TabItem(int p2, String p3, String p4, String p5, String p6, int p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tabText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "topText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "topTextHint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "msgs");
        this.id = p2;
        this.type = p3;
        this.tabText = p4;
        this.topText = p5;
        this.topTextHint = p6;
        this.intentType = p7;
        this.msgs = p8;
        return;
    }

    public synthetic TabItem(int p3, String p4, String p5, String p6, String p7, int p8, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p3 = -1;
        }
        if ((p10 & 2) != 0) {
            p4 = "";
        }
        if ((p10 & 4) != 0) {
            p5 = "";
        }
        if ((p10 & 8) != 0) {
            p6 = "";
        }
        if ((p10 & 16) != 0) {
            p7 = "";
        }
        if ((p10 & 32) != 0) {
            p8 = -1;
        }
        String v10_2;
        if ((p10 & 64) == 0) {
            v10_2 = p9;
        } else {
            v10_2 = "";
        }
        this(p3, p4, p5, p6, p7, p8, v10_2);
        return;
    }

    public static synthetic com.yunke.repository.model.TabItem copy$default(com.yunke.repository.model.TabItem p0, int p1, String p2, String p3, String p4, String p5, int p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.tabText;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.topText;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.topTextHint;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.intentType;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.msgs;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.type;
    }

    public final String component3()
    {
        return this.tabText;
    }

    public final String component4()
    {
        return this.topText;
    }

    public final String component5()
    {
        return this.topTextHint;
    }

    public final int component6()
    {
        return this.intentType;
    }

    public final String component7()
    {
        return this.msgs;
    }

    public final com.yunke.repository.model.TabItem copy(int p10, String p11, String p12, String p13, String p14, int p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "tabText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "topText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "topTextHint");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "msgs");
        return new com.yunke.repository.model.TabItem(p10, p11, p12, p13, p14, p15, p16);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TabItem)) {
                if (this.id == ((com.yunke.repository.model.TabItem) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.repository.model.TabItem) p5).type)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.tabText, ((com.yunke.repository.model.TabItem) p5).tabText)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.topText, ((com.yunke.repository.model.TabItem) p5).topText)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.topTextHint, ((com.yunke.repository.model.TabItem) p5).topTextHint)) {
                                    if (this.intentType == ((com.yunke.repository.model.TabItem) p5).intentType) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgs, ((com.yunke.repository.model.TabItem) p5).msgs)) {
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
            return 1;
        }
    }

    public final int getId()
    {
        return this.id;
    }

    public final int getIntentType()
    {
        return this.intentType;
    }

    public final String getMsgs()
    {
        return this.msgs;
    }

    public final String getTabText()
    {
        return this.tabText;
    }

    public final String getTopText()
    {
        return this.topText;
    }

    public final String getTopTextHint()
    {
        return this.topTextHint;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((((((((Integer.hashCode(this.id) * 31) + this.type.hashCode()) * 31) + this.tabText.hashCode()) * 31) + this.topText.hashCode()) * 31) + this.topTextHint.hashCode()) * 31) + Integer.hashCode(this.intentType)) * 31) + this.msgs.hashCode());
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setIntentType(int p1)
    {
        this.intentType = p1;
        return;
    }

    public final void setMsgs(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgs = p2;
        return;
    }

    public final void setTabText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.tabText = p2;
        return;
    }

    public final void setTopText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.topText = p2;
        return;
    }

    public final void setTopTextHint(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.topTextHint = p2;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.type;
        String v2 = this.tabText;
        String v3 = this.topText;
        String v4 = this.topTextHint;
        int v5 = this.intentType;
        String v6 = this.msgs;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("TabItem(id=");
        v7_1.append(v0_0);
        v7_1.append(", type=");
        v7_1.append(v1);
        v7_1.append(", tabText=");
        v7_1.append(v2);
        v7_1.append(", topText=");
        v7_1.append(v3);
        v7_1.append(", topTextHint=");
        v7_1.append(v4);
        v7_1.append(", intentType=");
        v7_1.append(v5);
        v7_1.append(", msgs=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeInt(this.id);
        p1.writeString(this.type);
        p1.writeString(this.tabText);
        p1.writeString(this.topText);
        p1.writeString(this.topTextHint);
        p1.writeInt(this.intentType);
        p1.writeString(this.msgs);
        return;
    }
}
