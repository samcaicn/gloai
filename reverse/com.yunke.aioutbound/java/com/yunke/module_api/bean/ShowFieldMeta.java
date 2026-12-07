package com.yunke.module_api.bean;
public final class ShowFieldMeta implements java.io.Serializable {
    private final int editValue;
    private final String fieldCode;
    private final int fieldType;
    private final int isDefine;
    private final int isDelete;
    private final int isShow;
    private final String itemValue;
    private final int orderNum;
    private final int required;
    private final String showName;
    private final String sysName;

    public ShowFieldMeta()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public ShowFieldMeta(String p1, String p2, String p3, int p4, int p5, int p6, int p7, int p8, int p9, String p10, int p11)
    {
        this.showName = p1;
        this.sysName = p2;
        this.fieldCode = p3;
        this.required = p4;
        this.isDefine = p5;
        this.isShow = p6;
        this.isDelete = p7;
        this.orderNum = p8;
        this.editValue = p9;
        this.itemValue = p10;
        this.fieldType = p11;
        return;
    }

    public synthetic ShowFieldMeta(String p3, String p4, String p5, int p6, int p7, int p8, int p9, int p10, int p11, String p12, int p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p3 = 0;
        }
        if ((p14 & 2) != 0) {
            p4 = 0;
        }
        if ((p14 & 4) != 0) {
            p5 = 0;
        }
        if ((p14 & 8) != 0) {
            p6 = 0;
        }
        if ((p14 & 16) != 0) {
            p7 = 0;
        }
        if ((p14 & 32) != 0) {
            p8 = 1;
        }
        if ((p14 & 64) != 0) {
            p9 = 0;
        }
        if ((p14 & 128) != 0) {
            p10 = 0;
        }
        if ((p14 & 256) != 0) {
            p11 = 0;
        }
        if ((p14 & 512) != 0) {
            p12 = 0;
        }
        if ((p14 & 1024) != 0) {
            p13 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.module_api.bean.ShowFieldMeta copy$default(com.yunke.module_api.bean.ShowFieldMeta p0, String p1, String p2, String p3, int p4, int p5, int p6, int p7, int p8, int p9, String p10, int p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.showName;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.sysName;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.fieldCode;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.required;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.isDefine;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.isShow;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.isDelete;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.orderNum;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.editValue;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.itemValue;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.fieldType;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final String component1()
    {
        return this.showName;
    }

    public final String component10()
    {
        return this.itemValue;
    }

    public final int component11()
    {
        return this.fieldType;
    }

    public final String component2()
    {
        return this.sysName;
    }

    public final String component3()
    {
        return this.fieldCode;
    }

    public final int component4()
    {
        return this.required;
    }

    public final int component5()
    {
        return this.isDefine;
    }

    public final int component6()
    {
        return this.isShow;
    }

    public final int component7()
    {
        return this.isDelete;
    }

    public final int component8()
    {
        return this.orderNum;
    }

    public final int component9()
    {
        return this.editValue;
    }

    public final com.yunke.module_api.bean.ShowFieldMeta copy(String p1, String p2, String p3, int p4, int p5, int p6, int p7, int p8, int p9, String p10, int p11)
    {
        return new com.yunke.module_api.bean.ShowFieldMeta(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.ShowFieldMeta)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.showName, ((com.yunke.module_api.bean.ShowFieldMeta) p5).showName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sysName, ((com.yunke.module_api.bean.ShowFieldMeta) p5).sysName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fieldCode, ((com.yunke.module_api.bean.ShowFieldMeta) p5).fieldCode)) {
                            if (this.required == ((com.yunke.module_api.bean.ShowFieldMeta) p5).required) {
                                if (this.isDefine == ((com.yunke.module_api.bean.ShowFieldMeta) p5).isDefine) {
                                    if (this.isShow == ((com.yunke.module_api.bean.ShowFieldMeta) p5).isShow) {
                                        if (this.isDelete == ((com.yunke.module_api.bean.ShowFieldMeta) p5).isDelete) {
                                            if (this.orderNum == ((com.yunke.module_api.bean.ShowFieldMeta) p5).orderNum) {
                                                if (this.editValue == ((com.yunke.module_api.bean.ShowFieldMeta) p5).editValue) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.itemValue, ((com.yunke.module_api.bean.ShowFieldMeta) p5).itemValue)) {
                                                        if (this.fieldType == ((com.yunke.module_api.bean.ShowFieldMeta) p5).fieldType) {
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

    public final int getEditValue()
    {
        return this.editValue;
    }

    public final String getFieldCode()
    {
        return this.fieldCode;
    }

    public final int getFieldType()
    {
        return this.fieldType;
    }

    public final String getItemValue()
    {
        return this.itemValue;
    }

    public final int getOrderNum()
    {
        return this.orderNum;
    }

    public final int getRequired()
    {
        return this.required;
    }

    public final String getShowName()
    {
        return this.showName;
    }

    public final String getSysName()
    {
        return this.sysName;
    }

    public int hashCode()
    {
        int v0_11;
        int v0_0 = this.showName;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_11 = v0_0.hashCode();
        } else {
            v0_11 = 0;
        }
        String v3_0;
        int v0_14 = (v0_11 * 31);
        String v3_10 = this.sysName;
        if (v3_10 != null) {
            v3_0 = v3_10.hashCode();
        } else {
            v3_0 = 0;
        }
        String v3_2;
        int v0_2 = ((v0_14 + v3_0) * 31);
        String v3_1 = this.fieldCode;
        if (v3_1 != null) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        int v0_10 = s12.c(this.editValue, s12.c(this.orderNum, s12.c(this.isDelete, s12.c(this.isShow, s12.c(this.isDefine, s12.c(this.required, ((v0_2 + v3_2) * 31), 31), 31), 31), 31), 31), 31);
        String v3_9 = this.itemValue;
        if (v3_9 != null) {
            v1 = v3_9.hashCode();
        }
        return (Integer.hashCode(this.fieldType) + ((v0_10 + v1) * 31));
    }

    public final int isDefine()
    {
        return this.isDefine;
    }

    public final int isDelete()
    {
        return this.isDelete;
    }

    public final int isShow()
    {
        return this.isShow;
    }

    public String toString()
    {
        String v2_0 = this.fieldCode;
        int v3 = this.required;
        int v4 = this.isDefine;
        int v5 = this.isShow;
        int v6 = this.isDelete;
        int v7 = this.orderNum;
        int v8 = this.editValue;
        String v9 = this.itemValue;
        String v13_1 = this.fieldType;
        StringBuilder v0_1 = qq0.m("ShowFieldMeta(showName=", this.showName, ", sysName=", this.sysName, ", fieldCode=");
        qq0.v(v0_1, v2_0, ", required=", v3, ", isDefine=");
        ax3.B(v0_1, v4, ", isShow=", v5, ", isDelete=");
        ax3.B(v0_1, v6, ", orderNum=", v7, ", editValue=");
        qq0.t(v0_1, v8, ", itemValue=", v9, ", fieldType=");
        return ee.j(v0_1, v13_1, ")");
    }
}
