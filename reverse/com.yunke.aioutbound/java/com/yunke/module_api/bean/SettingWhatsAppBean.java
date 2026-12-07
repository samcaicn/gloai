package com.yunke.module_api.bean;
public final class SettingWhatsAppBean implements java.io.Serializable {
    private String countryCode;
    private String greeting;
    private boolean isEnabled;
    private boolean useBusinessVersion;

    public SettingWhatsAppBean()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public SettingWhatsAppBean(boolean p1, boolean p2, String p3, String p4)
    {
        p3.getClass();
        p4.getClass();
        this.isEnabled = p1;
        this.useBusinessVersion = p2;
        this.greeting = p3;
        this.countryCode = p4;
        return;
    }

    public synthetic SettingWhatsAppBean(boolean p2, boolean p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = "Hi, this is the friend who just called you. Let\'s stay in touch here!";
        }
        if ((p6 & 8) != 0) {
            p5 = "86";
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.module_api.bean.SettingWhatsAppBean copy$default(com.yunke.module_api.bean.SettingWhatsAppBean p0, boolean p1, boolean p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.isEnabled;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.useBusinessVersion;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.greeting;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.countryCode;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final boolean component1()
    {
        return this.isEnabled;
    }

    public final boolean component2()
    {
        return this.useBusinessVersion;
    }

    public final String component3()
    {
        return this.greeting;
    }

    public final String component4()
    {
        return this.countryCode;
    }

    public final com.yunke.module_api.bean.SettingWhatsAppBean copy(boolean p1, boolean p2, String p3, String p4)
    {
        p3.getClass();
        p4.getClass();
        this = new com.yunke.module_api.bean.SettingWhatsAppBean;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SettingWhatsAppBean)) {
                if (this.isEnabled == ((com.yunke.module_api.bean.SettingWhatsAppBean) p5).isEnabled) {
                    if (this.useBusinessVersion == ((com.yunke.module_api.bean.SettingWhatsAppBean) p5).useBusinessVersion) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.greeting, ((com.yunke.module_api.bean.SettingWhatsAppBean) p5).greeting)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.countryCode, ((com.yunke.module_api.bean.SettingWhatsAppBean) p5).countryCode)) {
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

    public final String getCountryCode()
    {
        return this.countryCode;
    }

    public final String getGreeting()
    {
        return this.greeting;
    }

    public final boolean getUseBusinessVersion()
    {
        return this.useBusinessVersion;
    }

    public int hashCode()
    {
        return (this.countryCode.hashCode() + ax3.b(qq0.c((Boolean.hashCode(this.isEnabled) * 31), 31, this.useBusinessVersion), 31, this.greeting));
    }

    public final boolean isEnabled()
    {
        return this.isEnabled;
    }

    public final void setCountryCode(String p1)
    {
        p1.getClass();
        this.countryCode = p1;
        return;
    }

    public final void setEnabled(boolean p1)
    {
        this.isEnabled = p1;
        return;
    }

    public final void setGreeting(String p1)
    {
        p1.getClass();
        this.greeting = p1;
        return;
    }

    public final void setUseBusinessVersion(boolean p1)
    {
        this.useBusinessVersion = p1;
        return;
    }

    public String toString()
    {
        return s12.l(s12.o("SettingWhatsAppBean(isEnabled=", this.isEnabled, ", useBusinessVersion=", this.useBusinessVersion, ", greeting="), this.greeting, ", countryCode=", this.countryCode, ")");
    }
}
