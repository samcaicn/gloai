package com.yunke.home.model.vo;
public final class ChooseLocalCommentGroupVO {
    private final java.util.List comments;
    private final com.yunke.home.model.db.table.CommentMaterialEntity entity;
    private boolean isChoose;
    private boolean isPlay;
    private int playProgress;

    public ChooseLocalCommentGroupVO(boolean p2, boolean p3, java.util.List p4, com.yunke.home.model.db.table.CommentMaterialEntity p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "comments");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "entity");
        this.isChoose = p2;
        this.isPlay = p3;
        this.comments = p4;
        this.entity = p5;
        this.playProgress = p6;
        return;
    }

    public synthetic ChooseLocalCommentGroupVO(boolean p2, boolean p3, java.util.List p4, com.yunke.home.model.db.table.CommentMaterialEntity p5, int p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ChooseLocalCommentGroupVO copy$default(com.yunke.home.model.vo.ChooseLocalCommentGroupVO p0, boolean p1, boolean p2, java.util.List p3, com.yunke.home.model.db.table.CommentMaterialEntity p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.isChoose;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.isPlay;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.comments;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.entity;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.playProgress;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final boolean component1()
    {
        return this.isChoose;
    }

    public final boolean component2()
    {
        return this.isPlay;
    }

    public final java.util.List component3()
    {
        return this.comments;
    }

    public final com.yunke.home.model.db.table.CommentMaterialEntity component4()
    {
        return this.entity;
    }

    public final int component5()
    {
        return this.playProgress;
    }

    public final com.yunke.home.model.vo.ChooseLocalCommentGroupVO copy(boolean p7, boolean p8, java.util.List p9, com.yunke.home.model.db.table.CommentMaterialEntity p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "comments");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "entity");
        return new com.yunke.home.model.vo.ChooseLocalCommentGroupVO(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.ChooseLocalCommentGroupVO)) {
                if (this.isChoose == ((com.yunke.home.model.vo.ChooseLocalCommentGroupVO) p5).isChoose) {
                    if (this.isPlay == ((com.yunke.home.model.vo.ChooseLocalCommentGroupVO) p5).isPlay) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.comments, ((com.yunke.home.model.vo.ChooseLocalCommentGroupVO) p5).comments)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.entity, ((com.yunke.home.model.vo.ChooseLocalCommentGroupVO) p5).entity)) {
                                if (this.playProgress == ((com.yunke.home.model.vo.ChooseLocalCommentGroupVO) p5).playProgress) {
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

    public final java.util.List getComments()
    {
        return this.comments;
    }

    public final com.yunke.home.model.db.table.CommentMaterialEntity getEntity()
    {
        return this.entity;
    }

    public final int getPlayProgress()
    {
        return this.playProgress;
    }

    public int hashCode()
    {
        return ((((((((Boolean.hashCode(this.isChoose) * 31) + Boolean.hashCode(this.isPlay)) * 31) + this.comments.hashCode()) * 31) + this.entity.hashCode()) * 31) + Integer.hashCode(this.playProgress));
    }

    public final boolean isChoose()
    {
        return this.isChoose;
    }

    public final boolean isPlay()
    {
        return this.isPlay;
    }

    public final void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public final void setPlay(boolean p1)
    {
        this.isPlay = p1;
        return;
    }

    public final void setPlayProgress(int p1)
    {
        this.playProgress = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.isChoose;
        boolean v1 = this.isPlay;
        java.util.List v2 = this.comments;
        com.yunke.home.model.db.table.CommentMaterialEntity v3 = this.entity;
        String v6_3 = this.playProgress;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("ChooseLocalCommentGroupVO(isChoose=");
        v4_1.append(v0_0);
        v4_1.append(", isPlay=");
        v4_1.append(v1);
        v4_1.append(", comments=");
        v4_1.append(v2);
        v4_1.append(", entity=");
        v4_1.append(v3);
        v4_1.append(", playProgress=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
