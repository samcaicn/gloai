package com.yunke.repository.model;
public final class TokerRecordModel {
    private final com.yunke.repository.model.TokerContactsModel customer;
    private final com.yunke.repository.model.TokerExecuteUserModel executeUser;
    private final java.util.List timelines;
    private final com.yunke.repository.model.TokerRecordVideoModel video;

    public TokerRecordModel(com.yunke.repository.model.TokerRecordVideoModel p2, com.yunke.repository.model.TokerExecuteUserModel p3, com.yunke.repository.model.TokerContactsModel p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "timelines");
        this.video = p2;
        this.executeUser = p3;
        this.customer = p4;
        this.timelines = p5;
        return;
    }

    public synthetic TokerRecordModel(com.yunke.repository.model.TokerRecordVideoModel p1, com.yunke.repository.model.TokerExecuteUserModel p2, com.yunke.repository.model.TokerContactsModel p3, java.util.List p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = new java.util.ArrayList();
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.TokerRecordModel copy$default(com.yunke.repository.model.TokerRecordModel p0, com.yunke.repository.model.TokerRecordVideoModel p1, com.yunke.repository.model.TokerExecuteUserModel p2, com.yunke.repository.model.TokerContactsModel p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.video;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.executeUser;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.customer;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.timelines;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final com.yunke.repository.model.TokerRecordVideoModel component1()
    {
        return this.video;
    }

    public final com.yunke.repository.model.TokerExecuteUserModel component2()
    {
        return this.executeUser;
    }

    public final com.yunke.repository.model.TokerContactsModel component3()
    {
        return this.customer;
    }

    public final java.util.List component4()
    {
        return this.timelines;
    }

    public final com.yunke.repository.model.TokerRecordModel copy(com.yunke.repository.model.TokerRecordVideoModel p2, com.yunke.repository.model.TokerExecuteUserModel p3, com.yunke.repository.model.TokerContactsModel p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "timelines");
        return new com.yunke.repository.model.TokerRecordModel(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.TokerRecordModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.video, ((com.yunke.repository.model.TokerRecordModel) p5).video)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.executeUser, ((com.yunke.repository.model.TokerRecordModel) p5).executeUser)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.customer, ((com.yunke.repository.model.TokerRecordModel) p5).customer)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.timelines, ((com.yunke.repository.model.TokerRecordModel) p5).timelines)) {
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

    public final com.yunke.repository.model.TokerContactsModel getCustomer()
    {
        return this.customer;
    }

    public final com.yunke.repository.model.TokerExecuteUserModel getExecuteUser()
    {
        return this.executeUser;
    }

    public final java.util.List getTimelines()
    {
        return this.timelines;
    }

    public final com.yunke.repository.model.TokerRecordVideoModel getVideo()
    {
        return this.video;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.video;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        com.yunke.repository.model.TokerContactsModel v2_0;
        int v0_7 = (v0_6 * 31);
        com.yunke.repository.model.TokerContactsModel v2_2 = this.executeUser;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_7 + v2_0) * 31);
        com.yunke.repository.model.TokerContactsModel v2_1 = this.customer;
        if (v2_1 != null) {
            v1_0 = v2_1.hashCode();
        }
        return (((v0_2 + v1_0) * 31) + this.timelines.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.video;
        com.yunke.repository.model.TokerExecuteUserModel v1 = this.executeUser;
        com.yunke.repository.model.TokerContactsModel v2 = this.customer;
        java.util.List v3 = this.timelines;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("TokerRecordModel(video=");
        v4_1.append(v0_0);
        v4_1.append(", executeUser=");
        v4_1.append(v1);
        v4_1.append(", customer=");
        v4_1.append(v2);
        v4_1.append(", timelines=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
