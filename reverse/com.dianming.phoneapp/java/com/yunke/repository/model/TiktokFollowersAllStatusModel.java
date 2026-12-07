package com.yunke.repository.model;
public final class TiktokFollowersAllStatusModel {
    private final String consumedPoints;
    private final int followCount;
    private final int followToday;

    public TiktokFollowersAllStatusModel(int p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "consumedPoints");
        this.followCount = p2;
        this.followToday = p3;
        this.consumedPoints = p4;
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokFollowersAllStatusModel copy$default(com.yunke.repository.model.TiktokFollowersAllStatusModel p0, int p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.followCount;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.followToday;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.consumedPoints;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.followCount;
    }

    public final int component2()
    {
        return this.followToday;
    }

    public final String component3()
    {
        return this.consumedPoints;
    }

    public final com.yunke.repository.model.TiktokFollowersAllStatusModel copy(int p2, int p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "consumedPoints");
        return new com.yunke.repository.model.TiktokFollowersAllStatusModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokFollowersAllStatusModel)) {
                if (this.followCount == ((com.yunke.repository.model.TiktokFollowersAllStatusModel) p5).followCount) {
                    if (this.followToday == ((com.yunke.repository.model.TiktokFollowersAllStatusModel) p5).followToday) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.consumedPoints, ((com.yunke.repository.model.TiktokFollowersAllStatusModel) p5).consumedPoints)) {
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

    public final int getFollowCount()
    {
        return this.followCount;
    }

    public final int getFollowToday()
    {
        return this.followToday;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.followCount) * 31) + Integer.hashCode(this.followToday)) * 31) + this.consumedPoints.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.followCount;
        int v1 = this.followToday;
        String v2 = this.consumedPoints;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("TiktokFollowersAllStatusModel(followCount=");
        v3_1.append(v0_0);
        v3_1.append(", followToday=");
        v3_1.append(v1);
        v3_1.append(", consumedPoints=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
