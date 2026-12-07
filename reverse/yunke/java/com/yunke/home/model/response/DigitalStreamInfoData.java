package com.yunke.home.model.response;
public final class DigitalStreamInfoData implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private int digitalPersonType;
    private int hbxUseInteractionType;
    private final String pull_url;
    private final int push_status;
    private final int room_id;
    private int script_id;
    private String selectScriptTitle;

    static DigitalStreamInfoData()
    {
        com.yunke.home.model.response.DigitalStreamInfoData.CREATOR = new com.yunke.home.model.response.DigitalStreamInfoData$Creator();
        return;
    }

    public DigitalStreamInfoData(int p1, String p2, int p3, int p4, String p5, int p6, int p7)
    {
        this.room_id = p1;
        this.pull_url = p2;
        this.push_status = p3;
        this.script_id = p4;
        this.selectScriptTitle = p5;
        this.hbxUseInteractionType = p6;
        this.digitalPersonType = p7;
        return;
    }

    public synthetic DigitalStreamInfoData(int p2, String p3, int p4, int p5, String p6, int p7, int p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.home.model.response.DigitalStreamInfoData copy$default(com.yunke.home.model.response.DigitalStreamInfoData p0, int p1, String p2, int p3, int p4, String p5, int p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.room_id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.pull_url;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.push_status;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.script_id;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.selectScriptTitle;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.hbxUseInteractionType;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.digitalPersonType;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final int component1()
    {
        return this.room_id;
    }

    public final String component2()
    {
        return this.pull_url;
    }

    public final int component3()
    {
        return this.push_status;
    }

    public final int component4()
    {
        return this.script_id;
    }

    public final String component5()
    {
        return this.selectScriptTitle;
    }

    public final int component6()
    {
        return this.hbxUseInteractionType;
    }

    public final int component7()
    {
        return this.digitalPersonType;
    }

    public final com.yunke.home.model.response.DigitalStreamInfoData copy(int p1, String p2, int p3, int p4, String p5, int p6, int p7)
    {
        return new com.yunke.home.model.response.DigitalStreamInfoData(p1, p2, p3, p4, p5, p6, p7);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.DigitalStreamInfoData)) {
                if (this.room_id == ((com.yunke.home.model.response.DigitalStreamInfoData) p5).room_id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pull_url, ((com.yunke.home.model.response.DigitalStreamInfoData) p5).pull_url)) {
                        if (this.push_status == ((com.yunke.home.model.response.DigitalStreamInfoData) p5).push_status) {
                            if (this.script_id == ((com.yunke.home.model.response.DigitalStreamInfoData) p5).script_id) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.selectScriptTitle, ((com.yunke.home.model.response.DigitalStreamInfoData) p5).selectScriptTitle)) {
                                    if (this.hbxUseInteractionType == ((com.yunke.home.model.response.DigitalStreamInfoData) p5).hbxUseInteractionType) {
                                        if (this.digitalPersonType == ((com.yunke.home.model.response.DigitalStreamInfoData) p5).digitalPersonType) {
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

    public final int getDigitalPersonType()
    {
        return this.digitalPersonType;
    }

    public final int getHbxUseInteractionType()
    {
        return this.hbxUseInteractionType;
    }

    public final String getPull_url()
    {
        return this.pull_url;
    }

    public final int getPush_status()
    {
        return this.push_status;
    }

    public final int getRoom_id()
    {
        return this.room_id;
    }

    public final int getScript_id()
    {
        return this.script_id;
    }

    public final String getSelectScriptTitle()
    {
        return this.selectScriptTitle;
    }

    public int hashCode()
    {
        int v1_8;
        int v0_10 = (Integer.hashCode(this.room_id) * 31);
        int v1_7 = this.pull_url;
        int v2 = 0;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v0_7 = ((((((v0_10 + v1_8) * 31) + Integer.hashCode(this.push_status)) * 31) + Integer.hashCode(this.script_id)) * 31);
        int v1_4 = this.selectScriptTitle;
        if (v1_4 != 0) {
            v2 = v1_4.hashCode();
        }
        return (((((v0_7 + v2) * 31) + Integer.hashCode(this.hbxUseInteractionType)) * 31) + Integer.hashCode(this.digitalPersonType));
    }

    public final void setDigitalPersonType(int p1)
    {
        this.digitalPersonType = p1;
        return;
    }

    public final void setHbxUseInteractionType(int p1)
    {
        this.hbxUseInteractionType = p1;
        return;
    }

    public final void setScript_id(int p1)
    {
        this.script_id = p1;
        return;
    }

    public final void setSelectScriptTitle(String p1)
    {
        this.selectScriptTitle = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.room_id;
        String v1 = this.pull_url;
        int v2 = this.push_status;
        int v3 = this.script_id;
        String v4 = this.selectScriptTitle;
        int v5 = this.hbxUseInteractionType;
        String v8_3 = this.digitalPersonType;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("DigitalStreamInfoData(room_id=");
        v6_1.append(v0_0);
        v6_1.append(", pull_url=");
        v6_1.append(v1);
        v6_1.append(", push_status=");
        v6_1.append(v2);
        v6_1.append(", script_id=");
        v6_1.append(v3);
        v6_1.append(", selectScriptTitle=");
        v6_1.append(v4);
        v6_1.append(", hbxUseInteractionType=");
        v6_1.append(v5);
        v6_1.append(", digitalPersonType=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeInt(this.room_id);
        p1.writeString(this.pull_url);
        p1.writeInt(this.push_status);
        p1.writeInt(this.script_id);
        p1.writeString(this.selectScriptTitle);
        p1.writeInt(this.hbxUseInteractionType);
        p1.writeInt(this.digitalPersonType);
        return;
    }
}
