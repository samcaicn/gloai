package com.yunke.module_api.bean;
public final class KnowledgeBean implements java.io.Serializable {
    private final String companyCode;
    private final String fileId;
    private final Integer fileSize;
    private final String fileTitle;
    private final String fileUrl;
    private int icon;
    private final long id;
    private final String knowledgeId;
    private String size;
    private final String systemDocuments;
    private final String userId;

    public KnowledgeBean(long p1, String p3, String p4, String p5, String p6, String p7, String p8, String p9, Integer p10)
    {
        p3.getClass();
        p4.getClass();
        this.id = p1;
        this.knowledgeId = p3;
        this.fileId = p4;
        this.fileTitle = p5;
        this.fileUrl = p6;
        this.systemDocuments = p7;
        this.companyCode = p8;
        this.userId = p9;
        this.fileSize = p10;
        this.size = "";
        return;
    }

    public static synthetic com.yunke.module_api.bean.KnowledgeBean copy$default(com.yunke.module_api.bean.KnowledgeBean p11, long p12, String p14, String p15, String p16, String p17, String p18, String p19, String p20, Integer p21, int p22, Object p23)
    {
        if ((p22 & 1) != 0) {
            p12 = p11.id;
        }
        if ((p22 & 2) != 0) {
            p14 = p11.knowledgeId;
        }
        if ((p22 & 4) != 0) {
            p15 = p11.fileId;
        }
        String v5;
        if ((p22 & 8) == 0) {
            v5 = p16;
        } else {
            v5 = p11.fileTitle;
        }
        String v6;
        if ((p22 & 16) == 0) {
            v6 = p17;
        } else {
            v6 = p11.fileUrl;
        }
        String v7;
        if ((p22 & 32) == 0) {
            v7 = p18;
        } else {
            v7 = p11.systemDocuments;
        }
        String v8;
        if ((p22 & 64) == 0) {
            v8 = p19;
        } else {
            v8 = p11.companyCode;
        }
        String v9;
        if ((p22 & 128) == 0) {
            v9 = p20;
        } else {
            v9 = p11.userId;
        }
        Integer v10;
        if ((p22 & 256) == 0) {
            v10 = p21;
        } else {
            v10 = p11.fileSize;
        }
        return p11.copy(p12, p14, p15, v5, v6, v7, v8, v9, v10);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.knowledgeId;
    }

    public final String component3()
    {
        return this.fileId;
    }

    public final String component4()
    {
        return this.fileTitle;
    }

    public final String component5()
    {
        return this.fileUrl;
    }

    public final String component6()
    {
        return this.systemDocuments;
    }

    public final String component7()
    {
        return this.companyCode;
    }

    public final String component8()
    {
        return this.userId;
    }

    public final Integer component9()
    {
        return this.fileSize;
    }

    public final com.yunke.module_api.bean.KnowledgeBean copy(long p1, String p3, String p4, String p5, String p6, String p7, String p8, String p9, Integer p10)
    {
        p3.getClass();
        p4.getClass();
        return new com.yunke.module_api.bean.KnowledgeBean(p1, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.module_api.bean.KnowledgeBean)) {
                if (this.id == ((com.yunke.module_api.bean.KnowledgeBean) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.knowledgeId, ((com.yunke.module_api.bean.KnowledgeBean) p8).knowledgeId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileId, ((com.yunke.module_api.bean.KnowledgeBean) p8).fileId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileTitle, ((com.yunke.module_api.bean.KnowledgeBean) p8).fileTitle)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileUrl, ((com.yunke.module_api.bean.KnowledgeBean) p8).fileUrl)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.systemDocuments, ((com.yunke.module_api.bean.KnowledgeBean) p8).systemDocuments)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.KnowledgeBean) p8).companyCode)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.KnowledgeBean) p8).userId)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.fileSize, ((com.yunke.module_api.bean.KnowledgeBean) p8).fileSize)) {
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
            return 1;
        }
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getFileId()
    {
        return this.fileId;
    }

    public final Integer getFileSize()
    {
        return this.fileSize;
    }

    public final String getFileTitle()
    {
        return this.fileTitle;
    }

    public final String getFileUrl()
    {
        return this.fileUrl;
    }

    public final int getIcon()
    {
        return this.icon;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getKnowledgeId()
    {
        return this.knowledgeId;
    }

    public final String getSize()
    {
        return this.size;
    }

    public final String getSystemDocuments()
    {
        return this.systemDocuments;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_1 = ax3.b(ax3.b((Long.hashCode(this.id) * 31), 31, this.knowledgeId), 31, this.fileId);
        int v2_0 = this.fileTitle;
        int v3 = 0;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_3;
        int v0_3 = ((v0_1 + v2_1) * 31);
        int v2_2 = this.fileUrl;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_5;
        int v0_6 = ((v0_3 + v2_3) * 31);
        int v2_4 = this.systemDocuments;
        if (v2_4 != 0) {
            v2_5 = v2_4.hashCode();
        } else {
            v2_5 = 0;
        }
        int v2_7;
        int v0_8 = ((v0_6 + v2_5) * 31);
        int v2_6 = this.companyCode;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v2_9;
        int v0_10 = ((v0_8 + v2_7) * 31);
        int v2_8 = this.userId;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v0_13 = ((v0_10 + v2_9) * 31);
        Integer v4_1 = this.fileSize;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_13 + v3);
    }

    public final void setIcon(int p1)
    {
        this.icon = p1;
        return;
    }

    public final void setSize(String p1)
    {
        p1.getClass();
        this.size = p1;
        return;
    }

    public String toString()
    {
        String v3 = this.fileId;
        String v4 = this.fileTitle;
        String v5 = this.fileUrl;
        String v6 = this.systemDocuments;
        String v7 = this.companyCode;
        String v8 = this.userId;
        String v11_3 = this.fileSize;
        StringBuilder v0_1 = s12.n(this.id, "KnowledgeBean(id=", ", knowledgeId=", this.knowledgeId);
        qq0.x(v0_1, ", fileId=", v3, ", fileTitle=", v4);
        qq0.x(v0_1, ", fileUrl=", v5, ", systemDocuments=", v6);
        qq0.x(v0_1, ", companyCode=", v7, ", userId=", v8);
        v0_1.append(", fileSize=");
        v0_1.append(v11_3);
        v0_1.append(")");
        return v0_1.toString();
    }
}
