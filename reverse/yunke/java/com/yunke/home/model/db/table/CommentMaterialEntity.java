package com.yunke.home.model.db.table;
public final class CommentMaterialEntity implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final java.util.Date createTime;
    private long duration;
    private final String fileName;
    private final int id;
    private String keyword;
    private String name;
    private long size;
    private java.util.Date updateTime;
    private String url;

    static CommentMaterialEntity()
    {
        com.yunke.home.model.db.table.CommentMaterialEntity.CREATOR = new com.yunke.home.model.db.table.CommentMaterialEntity$Creator();
        return;
    }

    public CommentMaterialEntity(int p2, String p3, String p4, String p5, String p6, long p7, long p9, java.util.Date p11, java.util.Date p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "keyword");
        this.id = p2;
        this.name = p3;
        this.fileName = p4;
        this.url = p5;
        this.keyword = p6;
        this.duration = p7;
        this.size = p9;
        this.createTime = p11;
        this.updateTime = p12;
        return;
    }

    public synthetic CommentMaterialEntity(int p1, String p2, String p3, String p4, String p5, long p6, long p8, java.util.Date p10, java.util.Date p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p1 = 0;
        }
        this(p1, p2, p3, p4, p5, p6, p8, p10, p11);
        return;
    }

    public static synthetic com.yunke.home.model.db.table.CommentMaterialEntity copy$default(com.yunke.home.model.db.table.CommentMaterialEntity p0, int p1, String p2, String p3, String p4, String p5, long p6, long p8, java.util.Date p10, java.util.Date p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.fileName;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.url;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.keyword;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.duration;
        }
        if ((p12 & 64) != 0) {
            p8 = p0.size;
        }
        if ((p12 & 128) != 0) {
            p10 = p0.createTime;
        }
        if ((p12 & 256) != 0) {
            p11 = p0.updateTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p8, p10, p11);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.fileName;
    }

    public final String component4()
    {
        return this.url;
    }

    public final String component5()
    {
        return this.keyword;
    }

    public final long component6()
    {
        return this.duration;
    }

    public final long component7()
    {
        return this.size;
    }

    public final java.util.Date component8()
    {
        return this.createTime;
    }

    public final java.util.Date component9()
    {
        return this.updateTime;
    }

    public final com.yunke.home.model.db.table.CommentMaterialEntity copy(int p13, String p14, String p15, String p16, String p17, long p18, long p20, java.util.Date p22, java.util.Date p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "keyword");
        return new com.yunke.home.model.db.table.CommentMaterialEntity(p13, p14, p15, p16, p17, p18, p20, p22, p23);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.table.CommentMaterialEntity)) {
                if (this.id == ((com.yunke.home.model.db.table.CommentMaterialEntity) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.db.table.CommentMaterialEntity) p8).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileName, ((com.yunke.home.model.db.table.CommentMaterialEntity) p8).fileName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.home.model.db.table.CommentMaterialEntity) p8).url)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.home.model.db.table.CommentMaterialEntity) p8).keyword)) {
                                    if (this.duration == ((com.yunke.home.model.db.table.CommentMaterialEntity) p8).duration) {
                                        if (this.size == ((com.yunke.home.model.db.table.CommentMaterialEntity) p8).size) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.db.table.CommentMaterialEntity) p8).createTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.home.model.db.table.CommentMaterialEntity) p8).updateTime)) {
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
            return 1;
        }
    }

    public final java.util.Date getCreateTime()
    {
        return this.createTime;
    }

    public final long getDuration()
    {
        return this.duration;
    }

    public final String getFileName()
    {
        return this.fileName;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getKeyword()
    {
        return this.keyword;
    }

    public final String getName()
    {
        return this.name;
    }

    public final long getSize()
    {
        return this.size;
    }

    public final java.util.Date getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        int v1_10;
        int v0_12 = (((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.fileName.hashCode()) * 31) + this.url.hashCode()) * 31) + this.keyword.hashCode()) * 31) + Long.hashCode(this.duration)) * 31) + Long.hashCode(this.size)) * 31);
        int v1_9 = this.createTime;
        int v2 = 0;
        if (v1_9 != 0) {
            v1_10 = v1_9.hashCode();
        } else {
            v1_10 = 0;
        }
        int v0_14 = ((v0_12 + v1_10) * 31);
        java.util.Date v3_1 = this.updateTime;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_14 + v2);
    }

    public final void setDuration(long p1)
    {
        this.duration = p1;
        return;
    }

    public final void setKeyword(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.keyword = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setSize(long p1)
    {
        this.size = p1;
        return;
    }

    public final void setUpdateTime(java.util.Date p1)
    {
        this.updateTime = p1;
        return;
    }

    public final void setUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.url = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.fileName;
        String v3 = this.url;
        String v4 = this.keyword;
        long v5 = this.duration;
        long v7 = this.size;
        java.util.Date v9 = this.createTime;
        String v12_3 = this.updateTime;
        StringBuilder v10_0 = new StringBuilder();
        v10_0.append("CommentMaterialEntity(id=");
        v10_0.append(v0_0);
        v10_0.append(", name=");
        v10_0.append(v1);
        v10_0.append(", fileName=");
        v10_0.append(v2);
        v10_0.append(", url=");
        v10_0.append(v3);
        v10_0.append(", keyword=");
        v10_0.append(v4);
        v10_0.append(", duration=");
        v10_0.append(v5);
        v10_0.append(", size=");
        v10_0.append(v7);
        v10_0.append(", createTime=");
        v10_0.append(v9);
        v10_0.append(", updateTime=");
        v10_0.append(v12_3);
        v10_0.append(")");
        return v10_0.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeInt(this.id);
        p3.writeString(this.name);
        p3.writeString(this.fileName);
        p3.writeString(this.url);
        p3.writeString(this.keyword);
        p3.writeLong(this.duration);
        p3.writeLong(this.size);
        p3.writeSerializable(this.createTime);
        p3.writeSerializable(this.updateTime);
        return;
    }
}
