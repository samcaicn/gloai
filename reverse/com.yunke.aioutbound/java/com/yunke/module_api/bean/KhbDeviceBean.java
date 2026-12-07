package com.yunke.module_api.bean;
public final class KhbDeviceBean implements java.io.Serializable {
    private final String extension;
    private final String label;

    public KhbDeviceBean()
    {
        this(0, 0, 3, 0);
        return;
    }

    public KhbDeviceBean(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.extension = p1;
        this.label = p2;
        return;
    }

    public synthetic KhbDeviceBean(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.module_api.bean.KhbDeviceBean copy$default(com.yunke.module_api.bean.KhbDeviceBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.extension;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.label;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.extension;
    }

    public final String component2()
    {
        return this.label;
    }

    public final com.yunke.module_api.bean.KhbDeviceBean copy(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this = new com.yunke.module_api.bean.KhbDeviceBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.KhbDeviceBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.extension, ((com.yunke.module_api.bean.KhbDeviceBean) p5).extension)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.label, ((com.yunke.module_api.bean.KhbDeviceBean) p5).label)) {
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

    public final String getExtension()
    {
        return this.extension;
    }

    public final String getLabel()
    {
        return this.label;
    }

    public int hashCode()
    {
        return (this.label.hashCode() + (this.extension.hashCode() * 31));
    }

    public String toString()
    {
        return s12.k("KhbDeviceBean(extension=", this.extension, ", label=", this.label, ")");
    }
}
