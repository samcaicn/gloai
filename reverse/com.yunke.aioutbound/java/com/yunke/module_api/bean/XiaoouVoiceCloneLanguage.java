package com.yunke.module_api.bean;
public final class XiaoouVoiceCloneLanguage {
    private final String apiValue;
    private final String nameEn;
    private final String nameZh;

    public XiaoouVoiceCloneLanguage(String p1, String p2, String p3)
    {
        s12.t(p1, p2, p3);
        this.apiValue = p1;
        this.nameZh = p2;
        this.nameEn = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.XiaoouVoiceCloneLanguage copy$default(com.yunke.module_api.bean.XiaoouVoiceCloneLanguage p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.apiValue;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.nameZh;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.nameEn;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.apiValue;
    }

    public final String component2()
    {
        return this.nameZh;
    }

    public final String component3()
    {
        return this.nameEn;
    }

    public final com.yunke.module_api.bean.XiaoouVoiceCloneLanguage copy(String p1, String p2, String p3)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        this = new com.yunke.module_api.bean.XiaoouVoiceCloneLanguage;
        this(p1, p2, p3);
        return this;
    }

    public final String displayName(boolean p1)
    {
        if (!p1) {
            return this.nameEn;
        } else {
            return this.nameZh;
        }
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.XiaoouVoiceCloneLanguage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.apiValue, ((com.yunke.module_api.bean.XiaoouVoiceCloneLanguage) p5).apiValue)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nameZh, ((com.yunke.module_api.bean.XiaoouVoiceCloneLanguage) p5).nameZh)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nameEn, ((com.yunke.module_api.bean.XiaoouVoiceCloneLanguage) p5).nameEn)) {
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

    public final String getApiValue()
    {
        return this.apiValue;
    }

    public final String getNameEn()
    {
        return this.nameEn;
    }

    public final String getNameZh()
    {
        return this.nameZh;
    }

    public int hashCode()
    {
        return (this.nameEn.hashCode() + ax3.b((this.apiValue.hashCode() * 31), 31, this.nameZh));
    }

    public String toString()
    {
        return ee.k(qq0.m("XiaoouVoiceCloneLanguage(apiValue=", this.apiValue, ", nameZh=", this.nameZh, ", nameEn="), this.nameEn, ")");
    }
}
