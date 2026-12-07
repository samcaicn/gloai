package com.yunke.module_db.bean;
public final class CallTaskCustomerDbBean implements java.io.Serializable {
    private String additionalNotes;
    private final String cellPhone;
    private final String company;
    private final String customerName;
    private long dbID;
    private final String id;
    private String initiateRemark;
    private final String position;
    private String receiveRemark;
    private String remark;
    private String taskId;

    public CallTaskCustomerDbBean(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        s12.A(p1, p2, p3, p4, p5);
        p6.getClass();
        this.id = p1;
        this.customerName = p2;
        this.company = p3;
        this.position = p4;
        this.cellPhone = p5;
        this.remark = p6;
        this.initiateRemark = "";
        this.receiveRemark = "";
        this.additionalNotes = "";
        this.taskId = "";
        return;
    }

    public static synthetic com.yunke.module_db.bean.CallTaskCustomerDbBean copy$default(com.yunke.module_db.bean.CallTaskCustomerDbBean p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.customerName;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.company;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.position;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.cellPhone;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.remark;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.customerName;
    }

    public final String component3()
    {
        return this.company;
    }

    public final String component4()
    {
        return this.position;
    }

    public final String component5()
    {
        return this.cellPhone;
    }

    public final String component6()
    {
        return this.remark;
    }

    public final com.yunke.module_db.bean.CallTaskCustomerDbBean copy(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        s12.A(p1, p2, p3, p4, p5);
        p6.getClass();
        return new com.yunke.module_db.bean.CallTaskCustomerDbBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_db.bean.CallTaskCustomerDbBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_db.bean.CallTaskCustomerDbBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_db.bean.CallTaskCustomerDbBean) p5).customerName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.company, ((com.yunke.module_db.bean.CallTaskCustomerDbBean) p5).company)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.position, ((com.yunke.module_db.bean.CallTaskCustomerDbBean) p5).position)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_db.bean.CallTaskCustomerDbBean) p5).cellPhone)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.module_db.bean.CallTaskCustomerDbBean) p5).remark)) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getAdditionalNotes()
    {
        return this.additionalNotes;
    }

    public final String getCellPhone()
    {
        return this.cellPhone;
    }

    public final String getCompany()
    {
        return this.company;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final long getDbID()
    {
        return this.dbID;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getInitiateRemark()
    {
        return this.initiateRemark;
    }

    public final String getPosition()
    {
        return this.position;
    }

    public final String getReceiveRemark()
    {
        return this.receiveRemark;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public int hashCode()
    {
        return (this.remark.hashCode() + ax3.b(ax3.b(ax3.b(ax3.b((this.id.hashCode() * 31), 31, this.customerName), 31, this.company), 31, this.position), 31, this.cellPhone));
    }

    public final void setAdditionalNotes(String p1)
    {
        p1.getClass();
        this.additionalNotes = p1;
        return;
    }

    public final void setDbID(long p1)
    {
        this.dbID = p1;
        return;
    }

    public final void setInitiateRemark(String p1)
    {
        p1.getClass();
        this.initiateRemark = p1;
        return;
    }

    public final void setReceiveRemark(String p1)
    {
        p1.getClass();
        this.receiveRemark = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        p1.getClass();
        this.remark = p1;
        return;
    }

    public final void setTaskId(String p1)
    {
        p1.getClass();
        this.taskId = p1;
        return;
    }

    public String toString()
    {
        String v2_1 = this.company;
        String v3 = this.position;
        String v4 = this.cellPhone;
        String v8_2 = this.remark;
        StringBuilder v0_1 = qq0.m("CallTaskCustomerDbBean(id=", this.id, ", customerName=", this.customerName, ", company=");
        qq0.x(v0_1, v2_1, ", position=", v3, ", cellPhone=");
        return s12.l(v0_1, v4, ", remark=", v8_2, ")");
    }
}
