package com.yunke.module_api.bean;
public final class SettingWXBean implements java.io.Serializable {
    private int addTime;
    private java.util.ArrayList aiScript;
    private java.util.ArrayList groupId;
    private int max;
    private String remark;
    private String tag;
    private java.util.ArrayList tipType;
    private String verifyMsg;
    private int wxType;

    public SettingWXBean()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public SettingWXBean(int p1, int p2, String p3, String p4, String p5, int p6)
    {
        s12.t(p3, p4, p5);
        this.wxType = p1;
        this.addTime = p2;
        this.verifyMsg = p3;
        this.remark = p4;
        this.tag = p5;
        this.max = p6;
        this.tipType = new java.util.ArrayList();
        this.groupId = new java.util.ArrayList();
        this.aiScript = new java.util.ArrayList();
        return;
    }

    public synthetic SettingWXBean(int p2, int p3, String p4, String p5, String p6, int p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = -1;
        }
        if ((p8 & 2) != 0) {
            p3 = 3;
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = "";
        }
        if ((p8 & 32) != 0) {
            p7 = 30;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.module_api.bean.SettingWXBean copy$default(com.yunke.module_api.bean.SettingWXBean p0, int p1, int p2, String p3, String p4, String p5, int p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.wxType;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.addTime;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.verifyMsg;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.remark;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.tag;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.max;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final int component1()
    {
        return this.wxType;
    }

    public final int component2()
    {
        return this.addTime;
    }

    public final String component3()
    {
        return this.verifyMsg;
    }

    public final String component4()
    {
        return this.remark;
    }

    public final String component5()
    {
        return this.tag;
    }

    public final int component6()
    {
        return this.max;
    }

    public final com.yunke.module_api.bean.SettingWXBean copy(int p1, int p2, String p3, String p4, String p5, int p6)
    {
        p3.getClass();
        p4.getClass();
        p5.getClass();
        return new com.yunke.module_api.bean.SettingWXBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SettingWXBean)) {
                if (this.wxType == ((com.yunke.module_api.bean.SettingWXBean) p5).wxType) {
                    if (this.addTime == ((com.yunke.module_api.bean.SettingWXBean) p5).addTime) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.verifyMsg, ((com.yunke.module_api.bean.SettingWXBean) p5).verifyMsg)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.remark, ((com.yunke.module_api.bean.SettingWXBean) p5).remark)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.tag, ((com.yunke.module_api.bean.SettingWXBean) p5).tag)) {
                                    if (this.max == ((com.yunke.module_api.bean.SettingWXBean) p5).max) {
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

    public final int getAddTime()
    {
        return this.addTime;
    }

    public final java.util.ArrayList getAiScript()
    {
        return this.aiScript;
    }

    public final java.util.ArrayList getGroupId()
    {
        return this.groupId;
    }

    public final int getMax()
    {
        return this.max;
    }

    public final String getRemark()
    {
        return this.remark;
    }

    public final String getTag()
    {
        return this.tag;
    }

    public final java.util.ArrayList getTipType()
    {
        return this.tipType;
    }

    public final String getVerifyMsg()
    {
        return this.verifyMsg;
    }

    public final int getWxType()
    {
        return this.wxType;
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.max) + ax3.b(ax3.b(ax3.b(s12.c(this.addTime, (Integer.hashCode(this.wxType) * 31), 31), 31, this.verifyMsg), 31, this.remark), 31, this.tag));
    }

    public final void setAddTime(int p1)
    {
        this.addTime = p1;
        return;
    }

    public final void setAiScript(java.util.ArrayList p1)
    {
        p1.getClass();
        this.aiScript = p1;
        return;
    }

    public final void setGroupId(java.util.ArrayList p1)
    {
        p1.getClass();
        this.groupId = p1;
        return;
    }

    public final void setMax(int p1)
    {
        this.max = p1;
        return;
    }

    public final void setRemark(String p1)
    {
        p1.getClass();
        this.remark = p1;
        return;
    }

    public final void setTag(String p1)
    {
        p1.getClass();
        this.tag = p1;
        return;
    }

    public final void setTipType(java.util.ArrayList p1)
    {
        p1.getClass();
        this.tipType = p1;
        return;
    }

    public final void setVerifyMsg(String p1)
    {
        p1.getClass();
        this.verifyMsg = p1;
        return;
    }

    public final void setWxType(int p1)
    {
        this.wxType = p1;
        return;
    }

    public String toString()
    {
        String v2 = this.verifyMsg;
        String v3 = this.remark;
        String v4 = this.tag;
        String v8_3 = this.max;
        StringBuilder v0_1 = ee.o("SettingWXBean(wxType=", this.wxType, this.addTime, ", addTime=", ", verifyMsg=");
        qq0.x(v0_1, v2, ", remark=", v3, ", tag=");
        v0_1.append(v4);
        v0_1.append(", max=");
        v0_1.append(v8_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
