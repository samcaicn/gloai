package com.yunke.home.model.request;
public final class UpdateTaskRequest {
    private final String id;
    private final int status;

    public UpdateTaskRequest(String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        this.id = p2;
        this.status = p3;
        return;
    }

    public static synthetic com.yunke.home.model.request.UpdateTaskRequest copy$default(com.yunke.home.model.request.UpdateTaskRequest p0, String p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.status;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.status;
    }

    public final com.yunke.home.model.request.UpdateTaskRequest copy(String p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        com.yunke.home.model.request.UpdateTaskRequest v0_1 = new com.yunke.home.model.request.UpdateTaskRequest;
        v0_1(p1, p2);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.request.UpdateTaskRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.request.UpdateTaskRequest) p5).id)) {
                    if (this.status == ((com.yunke.home.model.request.UpdateTaskRequest) p5).status) {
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

    public final int getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        return ((this.id.hashCode() * 31) + Integer.hashCode(this.status));
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v3_1 = this.status;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("UpdateTaskRequest(id=");
        v1_1.append(v0_0);
        v1_1.append(", status=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
