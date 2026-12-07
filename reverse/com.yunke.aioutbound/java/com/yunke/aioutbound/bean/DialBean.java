package com.yunke.aioutbound.bean;
public final class DialBean implements java.io.Serializable {
    private final Integer image;
    private final String letter;
    private final String longPressSymbol;
    private final Integer number;
    private final String symbol;

    public DialBean(Integer p1, String p2, String p3, Integer p4, String p5)
    {
        this.number = p1;
        this.letter = p2;
        this.symbol = p3;
        this.image = p4;
        this.longPressSymbol = p5;
        return;
    }

    public synthetic DialBean(Integer p7, String p8, String p9, Integer p10, String p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 16) != 0) {
            p11 = 0;
        }
        this(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.aioutbound.bean.DialBean copy$default(com.yunke.aioutbound.bean.DialBean p0, Integer p1, String p2, String p3, Integer p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.number;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.letter;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.symbol;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.image;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.longPressSymbol;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final Integer component1()
    {
        return this.number;
    }

    public final String component2()
    {
        return this.letter;
    }

    public final String component3()
    {
        return this.symbol;
    }

    public final Integer component4()
    {
        return this.image;
    }

    public final String component5()
    {
        return this.longPressSymbol;
    }

    public final com.yunke.aioutbound.bean.DialBean copy(Integer p1, String p2, String p3, Integer p4, String p5)
    {
        return new com.yunke.aioutbound.bean.DialBean(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aioutbound.bean.DialBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.number, ((com.yunke.aioutbound.bean.DialBean) p5).number)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.letter, ((com.yunke.aioutbound.bean.DialBean) p5).letter)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.symbol, ((com.yunke.aioutbound.bean.DialBean) p5).symbol)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.image, ((com.yunke.aioutbound.bean.DialBean) p5).image)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.longPressSymbol, ((com.yunke.aioutbound.bean.DialBean) p5).longPressSymbol)) {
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
            return 1;
        }
    }

    public final Integer getImage()
    {
        return this.image;
    }

    public final String getLetter()
    {
        return this.letter;
    }

    public final String getLongPressSymbol()
    {
        return this.longPressSymbol;
    }

    public final Integer getNumber()
    {
        return this.number;
    }

    public final String getSymbol()
    {
        return this.symbol;
    }

    public int hashCode()
    {
        int v0_8;
        int v0_0 = this.number;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_8 = v0_0.hashCode();
        } else {
            v0_8 = 0;
        }
        int v2_0;
        int v0_9 = (v0_8 * 31);
        int v2_5 = this.letter;
        if (v2_5 != 0) {
            v2_0 = v2_5.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_9 + v2_0) * 31);
        int v2_1 = this.symbol;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.image;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v3_1 = this.longPressSymbol;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_6 + v1);
    }

    public String toString()
    {
        String v0_0 = this.number;
        String v1_0 = this.letter;
        String v2 = this.symbol;
        Integer v3 = this.image;
        String v6_2 = this.longPressSymbol;
        StringBuilder v4_1 = new StringBuilder("DialBean(number=");
        v4_1.append(v0_0);
        v4_1.append(", letter=");
        v4_1.append(v1_0);
        v4_1.append(", symbol=");
        qq0.w(v4_1, v2, ", image=", v3, ", longPressSymbol=");
        return ee.k(v4_1, v6_2, ")");
    }
}
