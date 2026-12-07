package com.yunke.module_api.bean;
public final class SipAccountBean implements java.io.Serializable {
    private final String account;
    private final String host;
    private final long id;
    private final String pwd;
    private final String showNum;

    public SipAccountBean()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public SipAccountBean(String p1, String p2, String p3, String p4, long p5)
    {
        ax3.A(p1, p2, p3, p4);
        this.account = p1;
        this.pwd = p2;
        this.host = p3;
        this.showNum = p4;
        this.id = p5;
        return;
    }

    public synthetic SipAccountBean(String p2, String p3, String p4, String p5, long p6, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = "";
        }
        if ((p8 & 4) != 0) {
            p4 = "";
        }
        if ((p8 & 8) != 0) {
            p5 = "";
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.module_api.bean.SipAccountBean copy$default(com.yunke.module_api.bean.SipAccountBean p0, String p1, String p2, String p3, String p4, long p5, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.account;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.pwd;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.host;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.showNum;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.id;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.account;
    }

    public final String component2()
    {
        return this.pwd;
    }

    public final String component3()
    {
        return this.host;
    }

    public final String component4()
    {
        return this.showNum;
    }

    public final long component5()
    {
        return this.id;
    }

    public final com.yunke.module_api.bean.SipAccountBean copy(String p1, String p2, String p3, String p4, long p5)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        return new com.yunke.module_api.bean.SipAccountBean(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.module_api.bean.SipAccountBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.account, ((com.yunke.module_api.bean.SipAccountBean) p6).account)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pwd, ((com.yunke.module_api.bean.SipAccountBean) p6).pwd)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.host, ((com.yunke.module_api.bean.SipAccountBean) p6).host)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.showNum, ((com.yunke.module_api.bean.SipAccountBean) p6).showNum)) {
                                if (this.id == ((com.yunke.module_api.bean.SipAccountBean) p6).id) {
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

    public final String getAccount()
    {
        return this.account;
    }

    public final String getHost()
    {
        return this.host;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getPort()
    {
        String v3_5 = kotlin.text.StringsKt.S(this.host, new String[] {":"}), 0, 6);
        if (v3_5.size() <= 1) {
            return "";
        } else {
            return ((String) v3_5.get(1));
        }
    }

    public final String getPwd()
    {
        return this.pwd;
    }

    public final String getServer()
    {
        String v3_2 = ((String) kotlin.collections.CollectionsKt.firstOrNull(kotlin.text.StringsKt.S(this.host, new String[] {":"}), 0, 6)));
        if (v3_2 == null) {
            v3_2 = "";
        }
        return v3_2;
    }

    public final String getShowNum()
    {
        return this.showNum;
    }

    public int hashCode()
    {
        return (Long.hashCode(this.id) + ax3.b(ax3.b(ax3.b((this.account.hashCode() * 31), 31, this.pwd), 31, this.host), 31, this.showNum));
    }

    public String toString()
    {
        String v2 = this.host;
        String v3 = this.showNum;
        long v4 = this.id;
        String v8_3 = qq0.m("SipAccountBean(account=", this.account, ", pwd=", this.pwd, ", host=");
        qq0.x(v8_3, v2, ", showNum=", v3, ", id=");
        return ax3.q(v8_3, v4, ")");
    }
}
