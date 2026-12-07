package com.yunke.module_api.bean;
public final class PaymentBean implements java.io.Serializable {
    private final String orderId;
    private final String paymentUrl;
    private final String receivePaymentId;

    public PaymentBean(String p1, String p2, String p3)
    {
        p1.getClass();
        this.paymentUrl = p1;
        this.orderId = p2;
        this.receivePaymentId = p3;
        return;
    }

    public synthetic PaymentBean(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.module_api.bean.PaymentBean copy$default(com.yunke.module_api.bean.PaymentBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.paymentUrl;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.orderId;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.receivePaymentId;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.paymentUrl;
    }

    public final String component2()
    {
        return this.orderId;
    }

    public final String component3()
    {
        return this.receivePaymentId;
    }

    public final com.yunke.module_api.bean.PaymentBean copy(String p1, String p2, String p3)
    {
        p1.getClass();
        this = new com.yunke.module_api.bean.PaymentBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.PaymentBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.paymentUrl, ((com.yunke.module_api.bean.PaymentBean) p5).paymentUrl)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.orderId, ((com.yunke.module_api.bean.PaymentBean) p5).orderId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.receivePaymentId, ((com.yunke.module_api.bean.PaymentBean) p5).receivePaymentId)) {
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

    public final String getOrderId()
    {
        return this.orderId;
    }

    public final String getPaymentUrl()
    {
        return this.paymentUrl;
    }

    public final String getReceivePaymentId()
    {
        return this.receivePaymentId;
    }

    public int hashCode()
    {
        int v1_1;
        int v0_5 = (this.paymentUrl.hashCode() * 31);
        int v1_0 = this.orderId;
        int v2 = 0;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v0_2 = ((v0_5 + v1_1) * 31);
        String v3_1 = this.receivePaymentId;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        return ee.k(qq0.m("PaymentBean(paymentUrl=", this.paymentUrl, ", orderId=", this.orderId, ", receivePaymentId="), this.receivePaymentId, ")");
    }
}
