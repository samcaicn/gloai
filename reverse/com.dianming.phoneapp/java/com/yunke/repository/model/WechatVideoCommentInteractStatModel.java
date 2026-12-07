package com.yunke.repository.model;
public final class WechatVideoCommentInteractStatModel {
    private String consumedPoints;
    private String interactCount;
    private String todayInteractCount;

    public WechatVideoCommentInteractStatModel()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public WechatVideoCommentInteractStatModel(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "interactCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "todayInteractCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "consumedPoints");
        this.interactCount = p2;
        this.todayInteractCount = p3;
        this.consumedPoints = p4;
        return;
    }

    public synthetic WechatVideoCommentInteractStatModel(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "0";
        }
        if ((p5 & 2) != 0) {
            p3 = "0";
        }
        if ((p5 & 4) != 0) {
            p4 = "0.0";
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.WechatVideoCommentInteractStatModel copy$default(com.yunke.repository.model.WechatVideoCommentInteractStatModel p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.interactCount;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.todayInteractCount;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.consumedPoints;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.interactCount;
    }

    public final String component2()
    {
        return this.todayInteractCount;
    }

    public final String component3()
    {
        return this.consumedPoints;
    }

    public final com.yunke.repository.model.WechatVideoCommentInteractStatModel copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "interactCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "todayInteractCount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "consumedPoints");
        return new com.yunke.repository.model.WechatVideoCommentInteractStatModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WechatVideoCommentInteractStatModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.interactCount, ((com.yunke.repository.model.WechatVideoCommentInteractStatModel) p5).interactCount)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.todayInteractCount, ((com.yunke.repository.model.WechatVideoCommentInteractStatModel) p5).todayInteractCount)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.consumedPoints, ((com.yunke.repository.model.WechatVideoCommentInteractStatModel) p5).consumedPoints)) {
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
            return 1;
        }
    }

    public final String getConsumedPoints()
    {
        return this.consumedPoints;
    }

    public final String getInteractCount()
    {
        return this.interactCount;
    }

    public final String getTodayInteractCount()
    {
        return this.todayInteractCount;
    }

    public int hashCode()
    {
        return ((((this.interactCount.hashCode() * 31) + this.todayInteractCount.hashCode()) * 31) + this.consumedPoints.hashCode());
    }

    public final void setConsumedPoints(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.consumedPoints = p2;
        return;
    }

    public final void setInteractCount(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.interactCount = p2;
        return;
    }

    public final void setTodayInteractCount(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.todayInteractCount = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.interactCount;
        String v1 = this.todayInteractCount;
        String v2 = this.consumedPoints;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("WechatVideoCommentInteractStatModel(interactCount=");
        v3_1.append(v0_0);
        v3_1.append(", todayInteractCount=");
        v3_1.append(v1);
        v3_1.append(", consumedPoints=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
