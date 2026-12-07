package com.yunke.module_auxiliary.bean;
public final class ClueDetailBean {
    private final String followupStage;
    private final String id;
    private final String source;

    public ClueDetailBean(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "followupStage");
        this.id = p2;
        this.source = p3;
        this.followupStage = p4;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.bean.ClueDetailBean copy$default(com.yunke.module_auxiliary.bean.ClueDetailBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.source;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.followupStage;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.source;
    }

    public final String component3()
    {
        return this.followupStage;
    }

    public final com.yunke.module_auxiliary.bean.ClueDetailBean copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "followupStage");
        return new com.yunke.module_auxiliary.bean.ClueDetailBean(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.bean.ClueDetailBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_auxiliary.bean.ClueDetailBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.module_auxiliary.bean.ClueDetailBean) p5).source)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.followupStage, ((com.yunke.module_auxiliary.bean.ClueDetailBean) p5).followupStage)) {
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

    public final String getFollowupStage()
    {
        return this.followupStage;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getSource()
    {
        return this.source;
    }

    public int hashCode()
    {
        return (this.followupStage.hashCode() + androidx.constraintlayout.core.motion.utils.a.d(this.source, (this.id.hashCode() * 31), 31));
    }

    public String toString()
    {
        return g.q(androidx.constraintlayout.core.motion.utils.a.u("ClueDetailBean(id=", this.id, ", source=", this.source, ", followupStage="), this.followupStage, ")");
    }
}
