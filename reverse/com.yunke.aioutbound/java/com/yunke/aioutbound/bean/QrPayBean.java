package com.yunke.aioutbound.bean;
public final class QrPayBean {
    private final String amountText;
    private final String effectiveTip;
    private final String orderId;
    private final String paymentUrl;

    public QrPayBean(String p1, String p2, String p3, String p4)
    {
        p1.getClass();
        p3.getClass();
        this.paymentUrl = p1;
        this.orderId = p2;
        this.amountText = p3;
        this.effectiveTip = p4;
        return;
    }

    public synthetic QrPayBean(String p1, String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.QrPayBean copy$default(com.yunke.aioutbound.bean.QrPayBean p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.paymentUrl;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.orderId;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.amountText;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.effectiveTip;
        }
        return p0.copy(p1, p2, p3, p4);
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
        return this.amountText;
    }

    public final String component4()
    {
        return this.effectiveTip;
    }

    public final com.yunke.aioutbound.bean.QrPayBean copy(String p1, String p2, String p3, String p4)
    {
        p1.getClass();
        p3.getClass();
        this = new com.yunke.aioutbound.bean.QrPayBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.QrPayBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.paymentUrl, ((com.yunke.aioutbound.bean.QrPayBean) p5).paymentUrl)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.orderId, ((com.yunke.aioutbound.bean.QrPayBean) p5).orderId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.amountText, ((com.yunke.aioutbound.bean.QrPayBean) p5).amountText)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.effectiveTip, ((com.yunke.aioutbound.bean.QrPayBean) p5).effectiveTip)) {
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

    public final String getAmountText()
    {
        return this.amountText;
    }

    public final String getEffectiveTip()
    {
        return this.effectiveTip;
    }

    public final String getOrderId()
    {
        return this.orderId;
    }

    public final String getPaymentUrl()
    {
        return this.paymentUrl;
    }

    public int hashCode()
    {
        String v2_0;
        int v0_6 = (this.paymentUrl.hashCode() * 31);
        String v2_2 = this.orderId;
        int v3 = 0;
        if (v2_2 != null) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_3 = ax3.b(((v0_6 + v2_0) * 31), 31, this.amountText);
        String v4_1 = this.effectiveTip;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_3 + v3);
    }

    public String toString()
    {
        return s12.l(qq0.m("QrPayBean(paymentUrl=", this.paymentUrl, ", orderId=", this.orderId, ", amountText="), this.amountText, ", effectiveTip=", this.effectiveTip, ")");
    }
}
