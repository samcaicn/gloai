package com.yunke.module_api.bean;
public final class TaskClueBean implements java.io.Serializable {
    private final int clueType;
    private final int seasType;
    private final String userId;
    private final String userName;

    public TaskClueBean(String p1, int p2, int p3, String p4)
    {
        p1.getClass();
        this.userName = p1;
        this.seasType = p2;
        this.clueType = p3;
        this.userId = p4;
        return;
    }

    public synthetic TaskClueBean(String p1, int p2, int p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.module_api.bean.TaskClueBean copy$default(com.yunke.module_api.bean.TaskClueBean p0, String p1, int p2, int p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.userName;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.seasType;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.clueType;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.userId;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.userName;
    }

    public final int component2()
    {
        return this.seasType;
    }

    public final int component3()
    {
        return this.clueType;
    }

    public final String component4()
    {
        return this.userId;
    }

    public final com.yunke.module_api.bean.TaskClueBean copy(String p1, int p2, int p3, String p4)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.TaskClueBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TaskClueBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userName, ((com.yunke.module_api.bean.TaskClueBean) p5).userName)) {
                    if (this.seasType == ((com.yunke.module_api.bean.TaskClueBean) p5).seasType) {
                        if (this.clueType == ((com.yunke.module_api.bean.TaskClueBean) p5).clueType) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.TaskClueBean) p5).userId)) {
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

    public final int getClueType()
    {
        return this.clueType;
    }

    public final int getSeasType()
    {
        return this.seasType;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getUserName()
    {
        return this.userName;
    }

    public int hashCode()
    {
        int v3_2;
        int v0_1 = s12.c(this.clueType, s12.c(this.seasType, (this.userName.hashCode() * 31), 31), 31);
        int v3_1 = this.userId;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        return (v0_1 + v3_2);
    }

    public String toString()
    {
        int v2 = this.clueType;
        String v6_3 = this.userId;
        StringBuilder v0_1 = ec4.h("TaskClueBean(userName=", this.seasType, this.userName, ", seasType=", ", clueType=");
        v0_1.append(v2);
        v0_1.append(", userId=");
        v0_1.append(v6_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
