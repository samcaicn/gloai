package com.yunke.home.model.response;
public final class PasterMaterial implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String createTime;
    private final String groupId;
    private final String groupName;
    private final Integer height;
    private final String id;
    private String name;
    private final Integer sort;
    private final Integer source;
    private final Integer type;
    private final String url;
    private final Integer width;

    static PasterMaterial()
    {
        com.yunke.home.model.response.PasterMaterial.CREATOR = new com.yunke.home.model.response.PasterMaterial$Creator();
        return;
    }

    public PasterMaterial(String p2, String p3, String p4, Integer p5, Integer p6, String p7, String p8, Integer p9, Integer p10, Integer p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        this.id = p2;
        this.name = p3;
        this.url = p4;
        this.width = p5;
        this.height = p6;
        this.groupId = p7;
        this.groupName = p8;
        this.type = p9;
        this.source = p10;
        this.sort = p11;
        this.createTime = p12;
        return;
    }

    public synthetic PasterMaterial(String p2, String p3, String p4, Integer p5, Integer p6, String p7, String p8, Integer p9, Integer p10, Integer p11, String p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        int v14_4 = Integer.valueOf(0);
        if ((p13 & 8) != 0) {
            p5 = v14_4;
        }
        if ((p13 & 16) != 0) {
            p6 = v14_4;
        }
        if ((p13 & 32) != 0) {
            p7 = 0;
        }
        if ((p13 & 64) != 0) {
            p8 = 0;
        }
        if ((p13 & 128) != 0) {
            p9 = 0;
        }
        if ((p13 & 256) != 0) {
            p10 = 0;
        }
        if ((p13 & 512) != 0) {
            p11 = 0;
        }
        if ((p13 & 1024) != 0) {
            p12 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.home.model.response.PasterMaterial copy$default(com.yunke.home.model.response.PasterMaterial p0, String p1, String p2, String p3, Integer p4, Integer p5, String p6, String p7, Integer p8, Integer p9, Integer p10, String p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.url;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.width;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.height;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.groupId;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.groupName;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.type;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.source;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.sort;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.createTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final String component1()
    {
        return this.id;
    }

    public final Integer component10()
    {
        return this.sort;
    }

    public final String component11()
    {
        return this.createTime;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.url;
    }

    public final Integer component4()
    {
        return this.width;
    }

    public final Integer component5()
    {
        return this.height;
    }

    public final String component6()
    {
        return this.groupId;
    }

    public final String component7()
    {
        return this.groupName;
    }

    public final Integer component8()
    {
        return this.type;
    }

    public final Integer component9()
    {
        return this.source;
    }

    public final com.yunke.home.model.response.PasterMaterial copy(String p13, String p14, String p15, Integer p16, Integer p17, String p18, String p19, Integer p20, Integer p21, Integer p22, String p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "url");
        return new com.yunke.home.model.response.PasterMaterial(p13, p14, p15, p16, p17, p18, p19, p20, p21, p22, p23);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.PasterMaterial)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.PasterMaterial) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.PasterMaterial) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.home.model.response.PasterMaterial) p5).url)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.width, ((com.yunke.home.model.response.PasterMaterial) p5).width)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.height, ((com.yunke.home.model.response.PasterMaterial) p5).height)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.home.model.response.PasterMaterial) p5).groupId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.home.model.response.PasterMaterial) p5).groupName)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.home.model.response.PasterMaterial) p5).type)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.home.model.response.PasterMaterial) p5).source)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sort, ((com.yunke.home.model.response.PasterMaterial) p5).sort)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.response.PasterMaterial) p5).createTime)) {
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

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final Integer getHeight()
    {
        return this.height;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final Integer getSort()
    {
        return this.sort;
    }

    public final Integer getSource()
    {
        return this.source;
    }

    public final Integer getType()
    {
        return this.type;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public final Integer getWidth()
    {
        return this.width;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.url.hashCode()) * 31);
        int v1_1 = this.width;
        int v2 = 0;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        int v1_3 = this.height;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_7 = ((v0_5 + v1_4) * 31);
        int v1_5 = this.groupId;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        int v1_7 = this.groupName;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_10 + v1_8) * 31);
        int v1_10 = this.type;
        if (v1_10 != 0) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v1_13;
        int v0_14 = ((v0_12 + v1_11) * 31);
        int v1_12 = this.source;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v1_16;
        int v0_16 = ((v0_14 + v1_13) * 31);
        int v1_14 = this.sort;
        if (v1_14 != 0) {
            v1_16 = v1_14.hashCode();
        } else {
            v1_16 = 0;
        }
        int v0_18 = ((v0_16 + v1_16) * 31);
        String v3_1 = this.createTime;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_18 + v2);
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.url;
        Integer v3 = this.width;
        Integer v4 = this.height;
        String v5 = this.groupId;
        String v6 = this.groupName;
        Integer v7 = this.type;
        Integer v8 = this.source;
        Integer v9 = this.sort;
        String v12_1 = this.createTime;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("PasterMaterial(id=");
        v10_1.append(v0_0);
        v10_1.append(", name=");
        v10_1.append(v1);
        v10_1.append(", url=");
        v10_1.append(v2);
        v10_1.append(", width=");
        v10_1.append(v3);
        v10_1.append(", height=");
        v10_1.append(v4);
        v10_1.append(", groupId=");
        v10_1.append(v5);
        v10_1.append(", groupName=");
        v10_1.append(v6);
        v10_1.append(", type=");
        v10_1.append(v7);
        v10_1.append(", source=");
        v10_1.append(v8);
        v10_1.append(", sort=");
        v10_1.append(v9);
        v10_1.append(", createTime=");
        v10_1.append(v12_1);
        v10_1.append(")");
        return v10_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeString(this.id);
        p3.writeString(this.name);
        p3.writeString(this.url);
        int v4_15 = this.width;
        if (v4_15 != 0) {
            p3.writeInt(1);
            p3.writeInt(v4_15.intValue());
        } else {
            p3.writeInt(0);
        }
        int v4_2 = this.height;
        if (v4_2 != 0) {
            p3.writeInt(1);
            p3.writeInt(v4_2.intValue());
        } else {
            p3.writeInt(0);
        }
        p3.writeString(this.groupId);
        p3.writeString(this.groupName);
        int v4_7 = this.type;
        if (v4_7 != 0) {
            p3.writeInt(1);
            p3.writeInt(v4_7.intValue());
        } else {
            p3.writeInt(0);
        }
        int v4_9 = this.source;
        if (v4_9 != 0) {
            p3.writeInt(1);
            p3.writeInt(v4_9.intValue());
        } else {
            p3.writeInt(0);
        }
        int v4_12 = this.sort;
        if (v4_12 != 0) {
            p3.writeInt(1);
            p3.writeInt(v4_12.intValue());
        } else {
            p3.writeInt(0);
        }
        p3.writeString(this.createTime);
        return;
    }
}
