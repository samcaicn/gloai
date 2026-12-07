package com.yunke.repository.model;
public final class TaskTypeDetail {
    private final int count;
    private final String name;

    public TaskTypeDetail()
    {
        this(0, 0, 3, 0);
        return;
    }

    public TaskTypeDetail(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        this.name = p2;
        this.count = p3;
        return;
    }

    public synthetic TaskTypeDetail(String p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = "";
        }
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.repository.model.TaskTypeDetail copy$default(com.yunke.repository.model.TaskTypeDetail p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.count;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.name;
    }

    public final int component2()
    {
        return this.count;
    }

    public final com.yunke.repository.model.TaskTypeDetail copy(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        return new com.yunke.repository.model.TaskTypeDetail(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TaskTypeDetail)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.TaskTypeDetail) p5).name)) {
                    if (this.count == ((com.yunke.repository.model.TaskTypeDetail) p5).count) {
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

    public final int getCount()
    {
        return this.count;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return ((this.name.hashCode() * 31) + Integer.hashCode(this.count));
    }

    public String toString()
    {
        String v0_0 = this.name;
        int v1 = this.count;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("TaskTypeDetail(name=");
        v2_1.append(v0_0);
        v2_1.append(", count=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
