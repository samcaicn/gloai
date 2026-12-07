package com.yunke.home.model.vo;
public final class LocalVideoKeywordVO {
    private java.util.List keywords;
    private final com.yunke.home.model.vo.ChooseVideoLibraryVO videoLibrary;

    public LocalVideoKeywordVO(com.yunke.home.model.vo.ChooseVideoLibraryVO p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "videoLibrary");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "keywords");
        this.videoLibrary = p2;
        this.keywords = p3;
        return;
    }

    public synthetic LocalVideoKeywordVO(com.yunke.home.model.vo.ChooseVideoLibraryVO p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = new java.util.ArrayList();
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.home.model.vo.LocalVideoKeywordVO copy$default(com.yunke.home.model.vo.LocalVideoKeywordVO p0, com.yunke.home.model.vo.ChooseVideoLibraryVO p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.videoLibrary;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.keywords;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.home.model.vo.ChooseVideoLibraryVO component1()
    {
        return this.videoLibrary;
    }

    public final java.util.List component2()
    {
        return this.keywords;
    }

    public final com.yunke.home.model.vo.LocalVideoKeywordVO copy(com.yunke.home.model.vo.ChooseVideoLibraryVO p1, java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "videoLibrary");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keywords");
        com.yunke.home.model.vo.LocalVideoKeywordVO v0_2 = new com.yunke.home.model.vo.LocalVideoKeywordVO;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.LocalVideoKeywordVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.videoLibrary, ((com.yunke.home.model.vo.LocalVideoKeywordVO) p5).videoLibrary)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.keywords, ((com.yunke.home.model.vo.LocalVideoKeywordVO) p5).keywords)) {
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
            return 1;
        }
    }

    public final java.util.List getKeywords()
    {
        return this.keywords;
    }

    public final com.yunke.home.model.vo.ChooseVideoLibraryVO getVideoLibrary()
    {
        return this.videoLibrary;
    }

    public int hashCode()
    {
        return ((this.videoLibrary.hashCode() * 31) + this.keywords.hashCode());
    }

    public final void setKeywords(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.keywords = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.videoLibrary;
        String v3_1 = this.keywords;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("LocalVideoKeywordVO(videoLibrary=");
        v1_1.append(v0_0);
        v1_1.append(", keywords=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
