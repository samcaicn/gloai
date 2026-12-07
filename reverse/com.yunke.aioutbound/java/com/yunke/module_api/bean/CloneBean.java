package com.yunke.module_api.bean;
public final class CloneBean implements java.io.Serializable {
    private final String audioId;
    private final String url;

    public CloneBean(String p1, String p2)
    {
        this.audioId = p1;
        this.url = p2;
        return;
    }

    public static synthetic com.yunke.module_api.bean.CloneBean copy$default(com.yunke.module_api.bean.CloneBean p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.audioId;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.url;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.audioId;
    }

    public final String component2()
    {
        return this.url;
    }

    public final com.yunke.module_api.bean.CloneBean copy(String p1, String p2)
    {
        this = new com.yunke.module_api.bean.CloneBean;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.CloneBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.audioId, ((com.yunke.module_api.bean.CloneBean) p5).audioId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.module_api.bean.CloneBean) p5).url)) {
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

    public final String getAudioId()
    {
        return this.audioId;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.audioId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        String v2_1 = this.url;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public String toString()
    {
        return s12.k("CloneBean(audioId=", this.audioId, ", url=", this.url, ")");
    }
}
