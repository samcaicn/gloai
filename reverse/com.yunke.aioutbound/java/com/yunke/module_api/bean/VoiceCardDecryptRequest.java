package com.yunke.module_api.bean;
public final class VoiceCardDecryptRequest {
    private final String challenge;
    private final String model;
    private final String sn;
    private final String version;

    public VoiceCardDecryptRequest(String p1, String p2, String p3, String p4)
    {
        ax3.A(p1, p2, p3, p4);
        this.sn = p1;
        this.challenge = p2;
        this.model = p3;
        this.version = p4;
        return;
    }

    public static synthetic com.yunke.module_api.bean.VoiceCardDecryptRequest copy$default(com.yunke.module_api.bean.VoiceCardDecryptRequest p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.sn;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.challenge;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.model;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.version;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.sn;
    }

    public final String component2()
    {
        return this.challenge;
    }

    public final String component3()
    {
        return this.model;
    }

    public final String component4()
    {
        return this.version;
    }

    public final com.yunke.module_api.bean.VoiceCardDecryptRequest copy(String p1, String p2, String p3, String p4)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        this = new com.yunke.module_api.bean.VoiceCardDecryptRequest;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.VoiceCardDecryptRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sn, ((com.yunke.module_api.bean.VoiceCardDecryptRequest) p5).sn)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.challenge, ((com.yunke.module_api.bean.VoiceCardDecryptRequest) p5).challenge)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.model, ((com.yunke.module_api.bean.VoiceCardDecryptRequest) p5).model)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.version, ((com.yunke.module_api.bean.VoiceCardDecryptRequest) p5).version)) {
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

    public final String getChallenge()
    {
        return this.challenge;
    }

    public final String getModel()
    {
        return this.model;
    }

    public final String getSn()
    {
        return this.sn;
    }

    public final String getVersion()
    {
        return this.version;
    }

    public int hashCode()
    {
        return (this.version.hashCode() + ax3.b(ax3.b((this.sn.hashCode() * 31), 31, this.challenge), 31, this.model));
    }

    public String toString()
    {
        return s12.l(qq0.m("VoiceCardDecryptRequest(sn=", this.sn, ", challenge=", this.challenge, ", model="), this.model, ", version=", this.version, ")");
    }
}
