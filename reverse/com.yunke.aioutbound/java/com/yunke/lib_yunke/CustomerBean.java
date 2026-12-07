package com.yunke.lib_yunke;
public final class CustomerBean implements java.io.Serializable {
    private final String cellPhone;
    private final String customerName;

    public CustomerBean(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.customerName = p1;
        this.cellPhone = p2;
        return;
    }

    public static synthetic com.yunke.lib_yunke.CustomerBean copy$default(com.yunke.lib_yunke.CustomerBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.customerName;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.cellPhone;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.customerName;
    }

    public final String component2()
    {
        return this.cellPhone;
    }

    public final com.yunke.lib_yunke.CustomerBean copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.lib_yunke.CustomerBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_yunke.CustomerBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.customerName, ((com.yunke.lib_yunke.CustomerBean) p5).customerName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.cellPhone, ((com.yunke.lib_yunke.CustomerBean) p5).cellPhone)) {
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

    public final String getCellPhone()
    {
        return this.cellPhone;
    }

    public final String getCustomerName()
    {
        return this.customerName;
    }

    public int hashCode()
    {
        return (this.cellPhone.hashCode() + (this.customerName.hashCode() * 31));
    }

    public String toString()
    {
        return s12.k("CustomerBean(customerName=", this.customerName, ", cellPhone=", this.cellPhone, ")");
    }
}
