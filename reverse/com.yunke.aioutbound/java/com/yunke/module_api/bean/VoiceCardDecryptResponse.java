package com.yunke.module_api.bean;
public final class VoiceCardDecryptResponse {
    private final String signature;

    public VoiceCardDecryptResponse(String p1)
    {
        this.signature = p1;
        return;
    }

    public static synthetic com.yunke.module_api.bean.VoiceCardDecryptResponse copy$default(com.yunke.module_api.bean.VoiceCardDecryptResponse p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.signature;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.signature;
    }

    public final com.yunke.module_api.bean.VoiceCardDecryptResponse copy(String p1)
    {
        this = new com.yunke.module_api.bean.VoiceCardDecryptResponse;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_api.bean.VoiceCardDecryptResponse)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.signature, ((com.yunke.module_api.bean.VoiceCardDecryptResponse) p4).signature)) {
                    return 1;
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

    public final String getSignature()
    {
        return this.signature;
    }

    public int hashCode()
    {
        int v0_1 = this.signature;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        return ee.i("VoiceCardDecryptResponse(signature=", this.signature, ")");
    }
}
