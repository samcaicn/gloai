package com.yunke.home.model.response;
public final class AddTaskResponse {
    private final String id;
    private final long taskNumber;

    public AddTaskResponse(String p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        this.id = p2;
        this.taskNumber = p3;
        return;
    }

    public static synthetic com.yunke.home.model.response.AddTaskResponse copy$default(com.yunke.home.model.response.AddTaskResponse p0, String p1, long p2, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.taskNumber;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.id;
    }

    public final long component2()
    {
        return this.taskNumber;
    }

    public final com.yunke.home.model.response.AddTaskResponse copy(String p1, long p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        com.yunke.home.model.response.AddTaskResponse v0_1 = new com.yunke.home.model.response.AddTaskResponse;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.home.model.response.AddTaskResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.AddTaskResponse) p6).id)) {
                    if (this.taskNumber == ((com.yunke.home.model.response.AddTaskResponse) p6).taskNumber) {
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

    public final String getId()
    {
        return this.id;
    }

    public final long getTaskNumber()
    {
        return this.taskNumber;
    }

    public int hashCode()
    {
        return ((this.id.hashCode() * 31) + Long.hashCode(this.taskNumber));
    }

    public String toString()
    {
        String v0_0 = this.id;
        long v1 = this.taskNumber;
        String v4_2 = new StringBuilder;
        v4_2();
        v4_2.append("AddTaskResponse(id=");
        v4_2.append(v0_0);
        v4_2.append(", taskNumber=");
        v4_2.append(v1);
        v4_2.append(")");
        return v4_2.toString();
    }
}
