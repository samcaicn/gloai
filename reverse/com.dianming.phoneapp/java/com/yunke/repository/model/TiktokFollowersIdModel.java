package com.yunke.repository.model;
public final class TiktokFollowersIdModel {
    private final String executeId;
    private final int maxNum;
    private final int todayNum;

    public TiktokFollowersIdModel(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "executeId");
        this.executeId = p2;
        this.todayNum = p3;
        this.maxNum = p4;
        return;
    }

    public static synthetic com.yunke.repository.model.TiktokFollowersIdModel copy$default(com.yunke.repository.model.TiktokFollowersIdModel p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.executeId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.todayNum;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.maxNum;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.executeId;
    }

    public final int component2()
    {
        return this.todayNum;
    }

    public final int component3()
    {
        return this.maxNum;
    }

    public final com.yunke.repository.model.TiktokFollowersIdModel copy(String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "executeId");
        return new com.yunke.repository.model.TiktokFollowersIdModel(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TiktokFollowersIdModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.executeId, ((com.yunke.repository.model.TiktokFollowersIdModel) p5).executeId)) {
                    if (this.todayNum == ((com.yunke.repository.model.TiktokFollowersIdModel) p5).todayNum) {
                        if (this.maxNum == ((com.yunke.repository.model.TiktokFollowersIdModel) p5).maxNum) {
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

    public final String getExecuteId()
    {
        return this.executeId;
    }

    public final int getMaxNum()
    {
        return this.maxNum;
    }

    public final int getTodayNum()
    {
        return this.todayNum;
    }

    public int hashCode()
    {
        return ((((this.executeId.hashCode() * 31) + Integer.hashCode(this.todayNum)) * 31) + Integer.hashCode(this.maxNum));
    }

    public String toString()
    {
        String v0_0 = this.executeId;
        int v1 = this.todayNum;
        int v2 = this.maxNum;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("TiktokFollowersIdModel(executeId=");
        v3_1.append(v0_0);
        v3_1.append(", todayNum=");
        v3_1.append(v1);
        v3_1.append(", maxNum=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
