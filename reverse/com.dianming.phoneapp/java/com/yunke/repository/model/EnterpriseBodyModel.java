package com.yunke.repository.model;
public final class EnterpriseBodyModel {
    private String executeId;
    private com.yunke.repository.model.XHSExecuteUserModel executeUser;
    private int todayMatch;
    private final java.util.List videos;

    public EnterpriseBodyModel()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public EnterpriseBodyModel(String p2, int p3, com.yunke.repository.model.XHSExecuteUserModel p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "executeId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "videos");
        this.executeId = p2;
        this.todayMatch = p3;
        this.executeUser = p4;
        this.videos = p5;
        return;
    }

    public synthetic EnterpriseBodyModel(String p1, int p2, com.yunke.repository.model.XHSExecuteUserModel p3, java.util.List p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = "";
        }
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        if ((p5 & 4) != 0) {
            p3 = 0;
        }
        if ((p5 & 8) != 0) {
            p4 = new java.util.ArrayList();
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.EnterpriseBodyModel copy$default(com.yunke.repository.model.EnterpriseBodyModel p0, String p1, int p2, com.yunke.repository.model.XHSExecuteUserModel p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.executeId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.todayMatch;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.executeUser;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.videos;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.executeId;
    }

    public final int component2()
    {
        return this.todayMatch;
    }

    public final com.yunke.repository.model.XHSExecuteUserModel component3()
    {
        return this.executeUser;
    }

    public final java.util.List component4()
    {
        return this.videos;
    }

    public final com.yunke.repository.model.EnterpriseBodyModel copy(String p2, int p3, com.yunke.repository.model.XHSExecuteUserModel p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "executeId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "videos");
        return new com.yunke.repository.model.EnterpriseBodyModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.EnterpriseBodyModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.executeId, ((com.yunke.repository.model.EnterpriseBodyModel) p5).executeId)) {
                    if (this.todayMatch == ((com.yunke.repository.model.EnterpriseBodyModel) p5).todayMatch) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.executeUser, ((com.yunke.repository.model.EnterpriseBodyModel) p5).executeUser)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.videos, ((com.yunke.repository.model.EnterpriseBodyModel) p5).videos)) {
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

    public final com.yunke.repository.model.XHSExecuteUserModel getExecuteUser()
    {
        return this.executeUser;
    }

    public final int getTodayMatch()
    {
        return this.todayMatch;
    }

    public final java.util.List getVideos()
    {
        return this.videos;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_7 = (((this.executeId.hashCode() * 31) + Integer.hashCode(this.todayMatch)) * 31);
        int v1_5 = this.executeUser;
        if (v1_5 != 0) {
            v1_0 = v1_5.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((v0_7 + v1_0) * 31) + this.videos.hashCode());
    }

    public final void setExecuteId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.executeId = p2;
        return;
    }

    public final void setExecuteUser(com.yunke.repository.model.XHSExecuteUserModel p1)
    {
        this.executeUser = p1;
        return;
    }

    public final void setTodayMatch(int p1)
    {
        this.todayMatch = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.executeId;
        int v1 = this.todayMatch;
        com.yunke.repository.model.XHSExecuteUserModel v2 = this.executeUser;
        java.util.List v3 = this.videos;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("EnterpriseBodyModel(executeId=");
        v4_1.append(v0_0);
        v4_1.append(", todayMatch=");
        v4_1.append(v1);
        v4_1.append(", executeUser=");
        v4_1.append(v2);
        v4_1.append(", videos=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
