package com.yunke.repository.model;
public final class TokerWorksDetailModel {
    private String browseStr;
    private String collectionStr;
    private String commentStr;
    private String likeStr;
    private String link;
    private String name;
    private String nameOther;
    private String publishDate;
    private String workId;

    public TokerWorksDetailModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public TokerWorksDetailModel(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "nameOther");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "publishDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "browseStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "likeStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "commentStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "collectionStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "link");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "workId");
        this.name = p2;
        this.nameOther = p3;
        this.publishDate = p4;
        this.browseStr = p5;
        this.likeStr = p6;
        this.commentStr = p7;
        this.collectionStr = p8;
        this.link = p9;
        this.workId = p10;
        return;
    }

    public synthetic TokerWorksDetailModel(String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p3 = "";
        }
        if ((p12 & 2) != 0) {
            p4 = "";
        }
        if ((p12 & 4) != 0) {
            p5 = "";
        }
        if ((p12 & 8) != 0) {
            p6 = "0";
        }
        if ((p12 & 16) != 0) {
            p7 = "0";
        }
        if ((p12 & 32) != 0) {
            p8 = "0";
        }
        if ((p12 & 64) != 0) {
            p9 = "0";
        }
        if ((p12 & 128) != 0) {
            p10 = "";
        }
        String v12_2;
        if ((p12 & 256) == 0) {
            v12_2 = p11;
        } else {
            v12_2 = "";
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, v12_2);
        return;
    }

    public static synthetic com.yunke.repository.model.TokerWorksDetailModel copy$default(com.yunke.repository.model.TokerWorksDetailModel p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.nameOther;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.publishDate;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.browseStr;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.likeStr;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.commentStr;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.collectionStr;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.link;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.workId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final String component1()
    {
        return this.name;
    }

    public final String component2()
    {
        return this.nameOther;
    }

    public final String component3()
    {
        return this.publishDate;
    }

    public final String component4()
    {
        return this.browseStr;
    }

    public final String component5()
    {
        return this.likeStr;
    }

    public final String component6()
    {
        return this.commentStr;
    }

    public final String component7()
    {
        return this.collectionStr;
    }

    public final String component8()
    {
        return this.link;
    }

    public final String component9()
    {
        return this.workId;
    }

    public final com.yunke.repository.model.TokerWorksDetailModel copy(String p12, String p13, String p14, String p15, String p16, String p17, String p18, String p19, String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "nameOther");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "publishDate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "browseStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "likeStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "commentStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "collectionStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "link");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "workId");
        return new com.yunke.repository.model.TokerWorksDetailModel(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TokerWorksDetailModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.TokerWorksDetailModel) p5).name)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nameOther, ((com.yunke.repository.model.TokerWorksDetailModel) p5).nameOther)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.publishDate, ((com.yunke.repository.model.TokerWorksDetailModel) p5).publishDate)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.browseStr, ((com.yunke.repository.model.TokerWorksDetailModel) p5).browseStr)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.likeStr, ((com.yunke.repository.model.TokerWorksDetailModel) p5).likeStr)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.commentStr, ((com.yunke.repository.model.TokerWorksDetailModel) p5).commentStr)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.collectionStr, ((com.yunke.repository.model.TokerWorksDetailModel) p5).collectionStr)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.link, ((com.yunke.repository.model.TokerWorksDetailModel) p5).link)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.workId, ((com.yunke.repository.model.TokerWorksDetailModel) p5).workId)) {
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

    public final String getBrowseStr()
    {
        return this.browseStr;
    }

    public final String getCollectionStr()
    {
        return this.collectionStr;
    }

    public final String getCommentStr()
    {
        return this.commentStr;
    }

    public final String getLikeStr()
    {
        return this.likeStr;
    }

    public final String getLink()
    {
        return this.link;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getNameOther()
    {
        return this.nameOther;
    }

    public final String getPublishDate()
    {
        return this.publishDate;
    }

    public final String getWorkId()
    {
        return this.workId;
    }

    public int hashCode()
    {
        return ((((((((((((((((this.name.hashCode() * 31) + this.nameOther.hashCode()) * 31) + this.publishDate.hashCode()) * 31) + this.browseStr.hashCode()) * 31) + this.likeStr.hashCode()) * 31) + this.commentStr.hashCode()) * 31) + this.collectionStr.hashCode()) * 31) + this.link.hashCode()) * 31) + this.workId.hashCode());
    }

    public final void setBrowseStr(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.browseStr = p2;
        return;
    }

    public final void setCollectionStr(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.collectionStr = p2;
        return;
    }

    public final void setCommentStr(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.commentStr = p2;
        return;
    }

    public final void setLikeStr(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.likeStr = p2;
        return;
    }

    public final void setLink(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.link = p2;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setNameOther(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.nameOther = p2;
        return;
    }

    public final void setPublishDate(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.publishDate = p2;
        return;
    }

    public final void setWorkId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.workId = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.nameOther;
        String v2 = this.publishDate;
        String v3 = this.browseStr;
        String v4 = this.likeStr;
        String v5 = this.commentStr;
        String v6 = this.collectionStr;
        String v7 = this.link;
        String v8 = this.workId;
        StringBuilder v9_0 = new StringBuilder();
        v9_0.append("TokerWorksDetailModel(name=");
        v9_0.append(v0_0);
        v9_0.append(", nameOther=");
        v9_0.append(v1);
        v9_0.append(", publishDate=");
        v9_0.append(v2);
        v9_0.append(", browseStr=");
        v9_0.append(v3);
        v9_0.append(", likeStr=");
        v9_0.append(v4);
        v9_0.append(", commentStr=");
        v9_0.append(v5);
        v9_0.append(", collectionStr=");
        v9_0.append(v6);
        v9_0.append(", link=");
        v9_0.append(v7);
        v9_0.append(", workId=");
        v9_0.append(v8);
        v9_0.append(")");
        return v9_0.toString();
    }
}
