package com.yunke.lib_common.util;
public final class PhoneUtil$DialParts {
    private final String extDial;
    private final String main;

    public PhoneUtil$DialParts(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.main = p1;
        this.extDial = p2;
        return;
    }

    public synthetic PhoneUtil$DialParts(String p1, String p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "";
        }
        this(p1, p2);
        return;
    }

    public static synthetic com.yunke.lib_common.util.PhoneUtil$DialParts copy$default(com.yunke.lib_common.util.PhoneUtil$DialParts p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.main;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.extDial;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.main;
    }

    public final String component2()
    {
        return this.extDial;
    }

    public final com.yunke.lib_common.util.PhoneUtil$DialParts copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.lib_common.util.PhoneUtil$DialParts;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_common.util.PhoneUtil$DialParts)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.main, ((com.yunke.lib_common.util.PhoneUtil$DialParts) p5).main)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.extDial, ((com.yunke.lib_common.util.PhoneUtil$DialParts) p5).extDial)) {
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
            return 1;
        }
    }

    public final String getExtDial()
    {
        return this.extDial;
    }

    public final String getMain()
    {
        return this.main;
    }

    public int hashCode()
    {
        return (this.extDial.hashCode() + (this.main.hashCode() * 31));
    }

    public String toString()
    {
        return s12.k("DialParts(main=", this.main, ", extDial=", this.extDial, ")");
    }
}
