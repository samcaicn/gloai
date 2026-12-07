package com.yunke.home.model.response;
public final class UserTaskCount {
    private final int endCount;
    private final int initCount;

    public UserTaskCount(int p1, int p2)
    {
        this.initCount = p1;
        this.endCount = p2;
        return;
    }

    public static synthetic com.yunke.home.model.response.UserTaskCount copy$default(com.yunke.home.model.response.UserTaskCount p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.initCount;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.endCount;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.initCount;
    }

    public final int component2()
    {
        return this.endCount;
    }

    public final com.yunke.home.model.response.UserTaskCount copy(int p1, int p2)
    {
        this = new com.yunke.home.model.response.UserTaskCount;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.UserTaskCount)) {
                if (this.initCount == ((com.yunke.home.model.response.UserTaskCount) p5).initCount) {
                    if (this.endCount == ((com.yunke.home.model.response.UserTaskCount) p5).endCount) {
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

    public final int getEndCount()
    {
        return this.endCount;
    }

    public final int getInitCount()
    {
        return this.initCount;
    }

    public int hashCode()
    {
        return ((Integer.hashCode(this.initCount) * 31) + Integer.hashCode(this.endCount));
    }

    public String toString()
    {
        String v0_0 = this.initCount;
        String v3_1 = this.endCount;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("UserTaskCount(initCount=");
        v1_1.append(v0_0);
        v1_1.append(", endCount=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
