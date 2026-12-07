package com.yunke.auxiliary.http.bean;
public final class BusinessMetadataBean implements java.io.Serializable {
    private final String business_id;
    private final String callback_url;
    private final String company_code;
    private final String template_id;

    public BusinessMetadataBean(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "callback_url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "business_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "template_id");
        this.callback_url = p2;
        this.company_code = p3;
        this.business_id = p4;
        this.template_id = p5;
        return;
    }

    public static synthetic com.yunke.auxiliary.http.bean.BusinessMetadataBean copy$default(com.yunke.auxiliary.http.bean.BusinessMetadataBean p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.callback_url;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.company_code;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.business_id;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.template_id;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.callback_url;
    }

    public final String component2()
    {
        return this.company_code;
    }

    public final String component3()
    {
        return this.business_id;
    }

    public final String component4()
    {
        return this.template_id;
    }

    public final com.yunke.auxiliary.http.bean.BusinessMetadataBean copy(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "callback_url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "company_code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "business_id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "template_id");
        return new com.yunke.auxiliary.http.bean.BusinessMetadataBean(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.auxiliary.http.bean.BusinessMetadataBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callback_url, ((com.yunke.auxiliary.http.bean.BusinessMetadataBean) p5).callback_url)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.company_code, ((com.yunke.auxiliary.http.bean.BusinessMetadataBean) p5).company_code)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.business_id, ((com.yunke.auxiliary.http.bean.BusinessMetadataBean) p5).business_id)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.template_id, ((com.yunke.auxiliary.http.bean.BusinessMetadataBean) p5).template_id)) {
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

    public final String getBusiness_id()
    {
        return this.business_id;
    }

    public final String getCallback_url()
    {
        return this.callback_url;
    }

    public final String getCompany_code()
    {
        return this.company_code;
    }

    public final String getTemplate_id()
    {
        return this.template_id;
    }

    public int hashCode()
    {
        return ((((((this.callback_url.hashCode() * 31) + this.company_code.hashCode()) * 31) + this.business_id.hashCode()) * 31) + this.template_id.hashCode());
    }

    public String toString()
    {
        return new StringBuilder("BusinessMetadataBean(callback_url=").append(this.callback_url).append(", company_code=").append(this.company_code).append(", business_id=").append(this.business_id).append(", template_id=").append(this.template_id).append(")").toString();
    }
}
