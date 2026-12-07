package com.yunke.module_auxiliary.http.bean;
public final class CustomerBean implements java.io.Serializable {
    private final String cellPhone;
    private final String customerName;
    private final String id;

    public CustomerBean(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "customerName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "cellPhone");
        this.id = p2;
        this.customerName = p3;
        this.cellPhone = p4;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.CustomerBean copy$default(com.yunke.module_auxiliary.http.bean.CustomerBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.customerName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.cellPhone;
        }
        return p0.copy(p1, p2, p3);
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
        return this.cellPhone;
    }

    public final com.yunke.module_auxiliary.http.bean.CustomerBean copy(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "customerName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "cellPhone");
        return new com.yunke.module_auxiliary.http.bean.CustomerBean(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.CustomerBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_auxiliary.http.bean.CustomerBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.module_auxiliary.http.bean.CustomerBean) p5).customerName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.module_auxiliary.http.bean.CustomerBean) p5).cellPhone)) {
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

    public final String getCellPhone()
    {
        return this.cellPhone;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public final String getId()
    {
        return this.id;
    }

    public int hashCode()
    {
        return (this.cellPhone.hashCode() + androidx.constraintlayout.core.motion.utils.a.d(this.customerName, (this.id.hashCode() * 31), 31));
    }

    public String toString()
    {
        return g.q(androidx.constraintlayout.core.motion.utils.a.u("CustomerBean(id=", this.id, ", customerName=", this.customerName, ", cellPhone="), this.cellPhone, ")");
    }
}
