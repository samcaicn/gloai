package com.yunke.module_api.bean;
public final class TextSegsBean implements java.io.Serializable {
    private final String segId;
    private final String segText;
    private final String segTextLan;

    public TextSegsBean(String p1, String p2, String p3)
    {
        p3.getClass();
        this.segId = p1;
        this.segText = p2;
        this.segTextLan = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.TextSegsBean copy$default(com.yunke.module_api.bean.TextSegsBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.segId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.segText;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.segTextLan;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.segId;
    }

    public final String component2()
    {
        return this.segText;
    }

    public final String component3()
    {
        return this.segTextLan;
    }

    public final com.yunke.module_api.bean.TextSegsBean copy(String p1, String p2, String p3)
    {
        p3.getClass();
        this = new com.yunke.module_api.bean.TextSegsBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.TextSegsBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.segId, ((com.yunke.module_api.bean.TextSegsBean) p5).segId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.segText, ((com.yunke.module_api.bean.TextSegsBean) p5).segText)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.segTextLan, ((com.yunke.module_api.bean.TextSegsBean) p5).segTextLan)) {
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

    public final String getSegId()
    {
        return this.segId;
    }

    public final String getSegText()
    {
        return this.segText;
    }

    public final String getSegTextLan()
    {
        return this.segTextLan;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.segId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        int v0_4 = (v0_3 * 31);
        String v2 = this.segText;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (this.segTextLan.hashCode() + ((v0_4 + v1) * 31));
    }

    public String toString()
    {
        return ee.k(qq0.m("TextSegsBean(segId=", this.segId, ", segText=", this.segText, ", segTextLan="), this.segTextLan, ")");
    }
}
