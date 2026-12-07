package com.yunke.home.model.response;
public final class ScriptLibrary implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final Integer categoryId;
    private final String content;
    private final String contentOmit;
    private final String createTime;
    private final Long goodsId;
    private final long id;
    private final String title;
    private final String updateTime;

    static ScriptLibrary()
    {
        com.yunke.home.model.response.ScriptLibrary.CREATOR = new com.yunke.home.model.response.ScriptLibrary$Creator();
        return;
    }

    public ScriptLibrary()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public ScriptLibrary(long p2, String p4, Integer p5, String p6, String p7, Long p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "title");
        this.id = p2;
        this.title = p4;
        this.categoryId = p5;
        this.content = p6;
        this.contentOmit = p7;
        this.goodsId = p8;
        this.createTime = p9;
        this.updateTime = p10;
        return;
    }

    public synthetic ScriptLibrary(long p11, String p13, Integer p14, String p15, String p16, Long p17, String p18, String p19, int p20, kotlin.jvm.internal.DefaultConstructorMarker p21)
    {
        if ((p20 & 1) != 0) {
            p11 = 0;
        }
        if ((p20 & 2) != 0) {
            p13 = "";
        }
        Integer v4;
        if ((p20 & 4) == 0) {
            v4 = p14;
        } else {
            v4 = 0;
        }
        String v5;
        if ((p20 & 8) == 0) {
            v5 = p15;
        } else {
            v5 = 0;
        }
        String v6;
        if ((p20 & 16) == 0) {
            v6 = p16;
        } else {
            v6 = 0;
        }
        Long v7;
        if ((p20 & 32) == 0) {
            v7 = p17;
        } else {
            v7 = 0;
        }
        String v8;
        if ((p20 & 64) == 0) {
            v8 = p18;
        } else {
            v8 = 0;
        }
        String v9;
        if ((p20 & 128) == 0) {
            v9 = p19;
        } else {
            v9 = 0;
        }
        this(p11, p13, v4, v5, v6, v7, v8, v9);
        return;
    }

    public static synthetic com.yunke.home.model.response.ScriptLibrary copy$default(com.yunke.home.model.response.ScriptLibrary p10, long p11, String p13, Integer p14, String p15, String p16, Long p17, String p18, String p19, int p20, Object p21)
    {
        if ((p20 & 1) != 0) {
            p11 = p10.id;
        }
        if ((p20 & 2) != 0) {
            p13 = p10.title;
        }
        if ((p20 & 4) != 0) {
            p14 = p10.categoryId;
        }
        if ((p20 & 8) != 0) {
            p15 = p10.content;
        }
        String v6;
        if ((p20 & 16) == 0) {
            v6 = p16;
        } else {
            v6 = p10.contentOmit;
        }
        Long v7;
        if ((p20 & 32) == 0) {
            v7 = p17;
        } else {
            v7 = p10.goodsId;
        }
        String v8;
        if ((p20 & 64) == 0) {
            v8 = p18;
        } else {
            v8 = p10.createTime;
        }
        String v9;
        if ((p20 & 128) == 0) {
            v9 = p19;
        } else {
            v9 = p10.updateTime;
        }
        return p10.copy(p11, p13, p14, p15, v6, v7, v8, v9);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.title;
    }

    public final Integer component3()
    {
        return this.categoryId;
    }

    public final String component4()
    {
        return this.content;
    }

    public final String component5()
    {
        return this.contentOmit;
    }

    public final Long component6()
    {
        return this.goodsId;
    }

    public final String component7()
    {
        return this.createTime;
    }

    public final String component8()
    {
        return this.updateTime;
    }

    public final com.yunke.home.model.response.ScriptLibrary copy(long p11, String p13, Integer p14, String p15, String p16, Long p17, String p18, String p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "title");
        return new com.yunke.home.model.response.ScriptLibrary(p11, p13, p14, p15, p16, p17, p18, p19);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.response.ScriptLibrary)) {
                if (this.id == ((com.yunke.home.model.response.ScriptLibrary) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.home.model.response.ScriptLibrary) p8).title)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.categoryId, ((com.yunke.home.model.response.ScriptLibrary) p8).categoryId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.home.model.response.ScriptLibrary) p8).content)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.contentOmit, ((com.yunke.home.model.response.ScriptLibrary) p8).contentOmit)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.goodsId, ((com.yunke.home.model.response.ScriptLibrary) p8).goodsId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.response.ScriptLibrary) p8).createTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.response.ScriptLibrary) p8).updateTime)) {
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
            return 1;
        }
    }

    public final Integer getCategoryId()
    {
        return this.categoryId;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getContentOmit()
    {
        return this.contentOmit;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final Long getGoodsId()
    {
        return this.goodsId;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_15 = (((Long.hashCode(this.id) * 31) + this.title.hashCode()) * 31);
        int v1_11 = this.categoryId;
        int v2 = 0;
        if (v1_11 != 0) {
            v1_0 = v1_11.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_2;
        int v0_2 = ((v0_15 + v1_0) * 31);
        int v1_1 = this.content;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        int v1_3 = this.contentOmit;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_8 = ((v0_5 + v1_4) * 31);
        int v1_5 = this.goodsId;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_9;
        int v0_10 = ((v0_8 + v1_6) * 31);
        int v1_7 = this.createTime;
        if (v1_7 != 0) {
            v1_9 = v1_7.hashCode();
        } else {
            v1_9 = 0;
        }
        int v0_12 = ((v0_10 + v1_9) * 31);
        String v3_1 = this.updateTime;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_12 + v2);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v2 = this.title;
        Integer v3 = this.categoryId;
        String v4 = this.content;
        String v5 = this.contentOmit;
        Long v6 = this.goodsId;
        String v7 = this.createTime;
        String v10_3 = this.updateTime;
        StringBuilder v8_1 = new StringBuilder();
        v8_1.append("ScriptLibrary(id=");
        v8_1.append(v0_0);
        v8_1.append(", title=");
        v8_1.append(v2);
        v8_1.append(", categoryId=");
        v8_1.append(v3);
        v8_1.append(", content=");
        v8_1.append(v4);
        v8_1.append(", contentOmit=");
        v8_1.append(v5);
        v8_1.append(", goodsId=");
        v8_1.append(v6);
        v8_1.append(", createTime=");
        v8_1.append(v7);
        v8_1.append(", updateTime=");
        v8_1.append(v10_3);
        v8_1.append(")");
        return v8_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeString(this.title);
        String v4_7 = this.categoryId;
        if (v4_7 != null) {
            p3.writeInt(1);
            p3.writeInt(v4_7.intValue());
        } else {
            p3.writeInt(0);
        }
        p3.writeString(this.content);
        p3.writeString(this.contentOmit);
        String v4_4 = this.goodsId;
        if (v4_4 != null) {
            p3.writeInt(1);
            p3.writeLong(v4_4.longValue());
        } else {
            p3.writeInt(0);
        }
        p3.writeString(this.createTime);
        p3.writeString(this.updateTime);
        return;
    }
}
