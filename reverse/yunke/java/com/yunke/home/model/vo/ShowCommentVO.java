package com.yunke.home.model.vo;
public final class ShowCommentVO {
    private final String filePath;
    private final int id;
    private final String keyword;
    private final String name;
    private final long updateTime;

    public ShowCommentVO(int p2, String p3, String p4, String p5, long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "keyword");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "filePath");
        this.id = p2;
        this.name = p3;
        this.keyword = p4;
        this.filePath = p5;
        this.updateTime = p6;
        return;
    }

    public static synthetic com.yunke.home.model.vo.ShowCommentVO copy$default(com.yunke.home.model.vo.ShowCommentVO p0, int p1, String p2, String p3, String p4, long p5, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.keyword;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.filePath;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.updateTime;
        }
        return p0.copy(p1, p2, p3, p4, p5);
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
        return this.keyword;
    }

    public final String component4()
    {
        return this.filePath;
    }

    public final long component5()
    {
        return this.updateTime;
    }

    public final com.yunke.home.model.vo.ShowCommentVO copy(int p8, String p9, String p10, String p11, long p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "keyword");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "filePath");
        return new com.yunke.home.model.vo.ShowCommentVO(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.home.model.vo.ShowCommentVO)) {
                if (this.id == ((com.yunke.home.model.vo.ShowCommentVO) p6).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.vo.ShowCommentVO) p6).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.home.model.vo.ShowCommentVO) p6).keyword)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.filePath, ((com.yunke.home.model.vo.ShowCommentVO) p6).filePath)) {
                                if (this.updateTime == ((com.yunke.home.model.vo.ShowCommentVO) p6).updateTime) {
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
            return 1;
        }
    }

    public final String getFilePath()
    {
        return this.filePath;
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

    public final long getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        return ((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.keyword.hashCode()) * 31) + this.filePath.hashCode()) * 31) + Long.hashCode(this.updateTime));
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.keyword;
        String v3 = this.filePath;
        long v4 = this.updateTime;
        String v7_2 = new StringBuilder;
        v7_2();
        v7_2.append("ShowCommentVO(id=");
        v7_2.append(v0_0);
        v7_2.append(", name=");
        v7_2.append(v1);
        v7_2.append(", keyword=");
        v7_2.append(v2);
        v7_2.append(", filePath=");
        v7_2.append(v3);
        v7_2.append(", updateTime=");
        v7_2.append(v4);
        v7_2.append(")");
        return v7_2.toString();
    }
}
