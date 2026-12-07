package com.yunke.common.net.request.hosting;
public final class CreateRobotBody implements com.yunke.common.net.request.Body {
    private final java.util.List libraryIds;
    private com.yunke.repository.model.GetEnterpriseDetailsModel robotInfo;

    public CreateRobotBody()
    {
        this(0, 0, 3, 0);
        return;
    }

    public CreateRobotBody(com.yunke.repository.model.GetEnterpriseDetailsModel p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "libraryIds");
        this.robotInfo = p2;
        this.libraryIds = p3;
        return;
    }

    public synthetic CreateRobotBody(com.yunke.repository.model.GetEnterpriseDetailsModel p1, java.util.List p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        if ((p3 & 2) != 0) {
            p2 = new java.util.ArrayList();
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.common.net.request.hosting.CreateRobotBody copy$default(com.yunke.common.net.request.hosting.CreateRobotBody p0, com.yunke.repository.model.GetEnterpriseDetailsModel p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.robotInfo;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.libraryIds;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.repository.model.GetEnterpriseDetailsModel component1()
    {
        return this.robotInfo;
    }

    public final java.util.List component2()
    {
        return this.libraryIds;
    }

    public final com.yunke.common.net.request.hosting.CreateRobotBody copy(com.yunke.repository.model.GetEnterpriseDetailsModel p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "libraryIds");
        return new com.yunke.common.net.request.hosting.CreateRobotBody(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.request.hosting.CreateRobotBody)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.robotInfo, ((com.yunke.common.net.request.hosting.CreateRobotBody) p5).robotInfo)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.libraryIds, ((com.yunke.common.net.request.hosting.CreateRobotBody) p5).libraryIds)) {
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

    public final java.util.List getLibraryIds()
    {
        return this.libraryIds;
    }

    public final com.yunke.repository.model.GetEnterpriseDetailsModel getRobotInfo()
    {
        return this.robotInfo;
    }

    public int hashCode()
    {
        int v0_1;
        int v0_0 = this.robotInfo;
        if (v0_0 != 0) {
            v0_1 = v0_0.hashCode();
        } else {
            v0_1 = 0;
        }
        return ((v0_1 * 31) + this.libraryIds.hashCode());
    }

    public final void setRobotInfo(com.yunke.repository.model.GetEnterpriseDetailsModel p1)
    {
        this.robotInfo = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("CreateRobotBody(robotInfo=");
        v0_1.append(this.robotInfo);
        v0_1.append(", libraryIds=");
        v0_1.append(this.libraryIds);
        v0_1.append(41);
        return v0_1.toString();
    }
}
