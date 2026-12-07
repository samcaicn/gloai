package com.yunke.aioutbound.bean;
public final class CustomerTypeBean implements java.io.Serializable {
    private com.yunke.module_api.bean.CustomerListBean customer;
    private com.yunke.aioutbound.bean.CustomerTopBean customerTop;
    private boolean isTitle;
    private String title;
    private final com.yunke.aioutbound.bean.CustomerTypeEnum type;

    public CustomerTypeBean(com.yunke.aioutbound.bean.CustomerTypeEnum p1)
    {
        p1.getClass();
        this.type = p1;
        this.title = "";
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.CustomerTypeBean copy$default(com.yunke.aioutbound.bean.CustomerTypeBean p0, com.yunke.aioutbound.bean.CustomerTypeEnum p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.type;
        }
        return p0.copy(p1);
    }

    public final com.yunke.aioutbound.bean.CustomerTypeEnum component1()
    {
        return this.type;
    }

    public final com.yunke.aioutbound.bean.CustomerTypeBean copy(com.yunke.aioutbound.bean.CustomerTypeEnum p1)
    {
        p1.getClass();
        this = new com.yunke.aioutbound.bean.CustomerTypeBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.aioutbound.bean.CustomerTypeBean)) {
                if (this.type == ((com.yunke.aioutbound.bean.CustomerTypeBean) p4).type) {
                    return 1;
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

    public final com.yunke.module_api.bean.CustomerListBean getCustomer()
    {
        return this.customer;
    }

    public final com.yunke.aioutbound.bean.CustomerTopBean getCustomerTop()
    {
        return this.customerTop;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final com.yunke.aioutbound.bean.CustomerTypeEnum getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return this.type.hashCode();
    }

    public final boolean isTitle()
    {
        return this.isTitle;
    }

    public final void setCustomer(com.yunke.module_api.bean.CustomerListBean p1)
    {
        this.customer = p1;
        return;
    }

    public final void setCustomerTop(com.yunke.aioutbound.bean.CustomerTopBean p1)
    {
        this.customerTop = p1;
        return;
    }

    public final void setTitle(String p1)
    {
        p1.getClass();
        this.title = p1;
        return;
    }

    public final void setTitle(boolean p1)
    {
        this.isTitle = p1;
        return;
    }

    public String toString()
    {
        String v2_1 = this.type;
        StringBuilder v0_1 = new StringBuilder("CustomerTypeBean(type=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
