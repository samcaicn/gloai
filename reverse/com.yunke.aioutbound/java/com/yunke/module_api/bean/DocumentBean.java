package com.yunke.module_api.bean;
public final class DocumentBean implements java.io.Serializable {
    private final String Code;
    private final String DocumentType;
    private final String Id;
    private final String Message;
    private final String Name;
    private final Long Size;
    private final String Status;
    private String fileSize;
    private int icon;

    public DocumentBean(String p1, String p2, Long p3, String p4, String p5, String p6, String p7)
    {
        this.Status = p1;
        this.Message = p2;
        this.Size = p3;
        this.DocumentType = p4;
        this.Id = p5;
        this.Code = p6;
        this.Name = p7;
        this.fileSize = "";
        return;
    }

    public static synthetic com.yunke.module_api.bean.DocumentBean copy$default(com.yunke.module_api.bean.DocumentBean p0, String p1, String p2, Long p3, String p4, String p5, String p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.Status;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.Message;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.Size;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.DocumentType;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.Id;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.Code;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.Name;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.Status;
    }

    public final String component2()
    {
        return this.Message;
    }

    public final Long component3()
    {
        return this.Size;
    }

    public final String component4()
    {
        return this.DocumentType;
    }

    public final String component5()
    {
        return this.Id;
    }

    public final String component6()
    {
        return this.Code;
    }

    public final String component7()
    {
        return this.Name;
    }

    public final com.yunke.module_api.bean.DocumentBean copy(String p1, String p2, Long p3, String p4, String p5, String p6, String p7)
    {
        return new com.yunke.module_api.bean.DocumentBean(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.DocumentBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.Status, ((com.yunke.module_api.bean.DocumentBean) p5).Status)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.Message, ((com.yunke.module_api.bean.DocumentBean) p5).Message)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.Size, ((com.yunke.module_api.bean.DocumentBean) p5).Size)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.DocumentType, ((com.yunke.module_api.bean.DocumentBean) p5).DocumentType)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.Id, ((com.yunke.module_api.bean.DocumentBean) p5).Id)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.Code, ((com.yunke.module_api.bean.DocumentBean) p5).Code)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.Name, ((com.yunke.module_api.bean.DocumentBean) p5).Name)) {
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
            return 1;
        }
    }

    public final String getCode()
    {
        return this.Code;
    }

    public final String getDocumentType()
    {
        return this.DocumentType;
    }

    public final String getFileSize()
    {
        return this.fileSize;
    }

    public final int getIcon()
    {
        return this.icon;
    }

    public final String getId()
    {
        return this.Id;
    }

    public final String getMessage()
    {
        return this.Message;
    }

    public final String getName()
    {
        return this.Name;
    }

    public final Long getSize()
    {
        return this.Size;
    }

    public final String getStatus()
    {
        return this.Status;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.Status;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_13 = (v0_9 * 31);
        int v2_9 = this.Message;
        if (v2_9 != 0) {
            v2_0 = v2_9.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_13 + v2_0) * 31);
        int v2_1 = this.Size;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.DocumentType;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.Id;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.Code;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_11 = ((v0_8 + v2_8) * 31);
        String v3_1 = this.Name;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_11 + v1);
    }

    public final void setFileSize(String p1)
    {
        p1.getClass();
        this.fileSize = p1;
        return;
    }

    public final void setIcon(int p1)
    {
        this.icon = p1;
        return;
    }

    public String toString()
    {
        String v2_1 = this.Size;
        String v3 = this.DocumentType;
        String v4 = this.Id;
        String v5 = this.Code;
        String v9_2 = this.Name;
        StringBuilder v0_1 = qq0.m("DocumentBean(Status=", this.Status, ", Message=", this.Message, ", Size=");
        v0_1.append(v2_1);
        v0_1.append(", DocumentType=");
        v0_1.append(v3);
        v0_1.append(", Id=");
        qq0.x(v0_1, v4, ", Code=", v5, ", Name=");
        return ee.k(v0_1, v9_2, ")");
    }
}
