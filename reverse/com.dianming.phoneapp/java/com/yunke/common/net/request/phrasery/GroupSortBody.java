package com.yunke.common.net.request.phrasery;
public final class GroupSortBody implements com.yunke.common.net.request.Body {
    private int relativeTargetPosition;
    private int sourceId;
    private int targetId;

    public GroupSortBody()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public GroupSortBody(int p1, int p2, int p3)
    {
        this.sourceId = p1;
        this.targetId = p2;
        this.relativeTargetPosition = p3;
        return;
    }

    public synthetic GroupSortBody(int p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 1;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.common.net.request.phrasery.GroupSortBody copy$default(com.yunke.common.net.request.phrasery.GroupSortBody p0, int p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.sourceId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.targetId;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.relativeTargetPosition;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.sourceId;
    }

    public final int component2()
    {
        return this.targetId;
    }

    public final int component3()
    {
        return this.relativeTargetPosition;
    }

    public final com.yunke.common.net.request.phrasery.GroupSortBody copy(int p2, int p3, int p4)
    {
        return new com.yunke.common.net.request.phrasery.GroupSortBody(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.phrasery.GroupSortBody)) {
                if (this.sourceId == ((com.yunke.common.net.request.phrasery.GroupSortBody) p5).sourceId) {
                    if (this.targetId == ((com.yunke.common.net.request.phrasery.GroupSortBody) p5).targetId) {
                        if (this.relativeTargetPosition == ((com.yunke.common.net.request.phrasery.GroupSortBody) p5).relativeTargetPosition) {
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

    public final int getRelativeTargetPosition()
    {
        return this.relativeTargetPosition;
    }

    public final int getSourceId()
    {
        return this.sourceId;
    }

    public final int getTargetId()
    {
        return this.targetId;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.sourceId) * 31) + Integer.hashCode(this.targetId)) * 31) + Integer.hashCode(this.relativeTargetPosition));
    }

    public final void setRelativeTargetPosition(int p1)
    {
        this.relativeTargetPosition = p1;
        return;
    }

    public final void setSourceId(int p1)
    {
        this.sourceId = p1;
        return;
    }

    public final void setTargetId(int p1)
    {
        this.targetId = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("GroupSortBody(sourceId=");
        v0_1.append(this.sourceId);
        v0_1.append(", targetId=");
        v0_1.append(this.targetId);
        v0_1.append(", relativeTargetPosition=");
        v0_1.append(this.relativeTargetPosition);
        v0_1.append(41);
        return v0_1.toString();
    }
}
