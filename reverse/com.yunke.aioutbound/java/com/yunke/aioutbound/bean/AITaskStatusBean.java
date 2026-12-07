package com.yunke.aioutbound.bean;
public final class AITaskStatusBean implements java.io.Serializable {
    private final String name;
    private final String phone;
    private String remark;
    private com.yunke.aioutbound.bean.AITaskStatusEnum status;

    public AITaskStatusBean(String p1, String p2, com.yunke.aioutbound.bean.AITaskStatusEnum p3)
    {
        p3.getClass();
        this.phone = p1;
        this.name = p2;
        this.status = p3;
        this.remark = "";
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.AITaskStatusBean copy$default(com.yunke.aioutbound.bean.AITaskStatusBean p0, String p1, String p2, com.yunke.aioutbound.bean.AITaskStatusEnum p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.phone;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.status;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.phone;
    }

    public final String component2()
    {
        return this.name;
    }

    public final com.yunke.aioutbound.bean.AITaskStatusEnum component3()
    {
        return this.status;
    }

    public final com.yunke.aioutbound.bean.AITaskStatusBean copy(String p1, String p2, com.yunke.aioutbound.bean.AITaskStatusEnum p3)
    {
        p3.getClass();
        this = new com.yunke.aioutbound.bean.AITaskStatusBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.AITaskStatusBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.aioutbound.bean.AITaskStatusBean) p5).phone)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.aioutbound.bean.AITaskStatusBean) p5).name)) {
                        if (this.status == ((com.yunke.aioutbound.bean.AITaskStatusBean) p5).status) {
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

    public final String getName()
    {
        return this.name;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final com.yunke.aioutbound.bean.AITaskStatusEnum getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.phone;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        int v0_4 = (v0_3 * 31);
        String v2 = this.name;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (this.status.hashCode() + ((v0_4 + v1) * 31));
    }

    public final void setRemark(String p1)
    {
        p1.getClass();
        this.remark = p1;
        return;
    }

    public final void setStatus(com.yunke.aioutbound.bean.AITaskStatusEnum p1)
    {
        p1.getClass();
        this.status = p1;
        return;
    }

    public String toString()
    {
        String v5_2 = this.status;
        StringBuilder v0_1 = qq0.m("AITaskStatusBean(phone=", this.phone, ", name=", this.name, ", status=");
        v0_1.append(v5_2);
        v0_1.append(")");
        return v0_1.toString();
    }
}
