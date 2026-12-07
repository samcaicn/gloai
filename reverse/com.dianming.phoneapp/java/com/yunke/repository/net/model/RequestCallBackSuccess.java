package com.yunke.repository.net.model;
public final class RequestCallBackSuccess extends com.yunke.repository.net.model.RequestCallBack {
    private final Object response;

    public RequestCallBackSuccess(Object p8)
    {
        super(p8, 0, 0, 0, 14, 0).response = p8;
        return;
    }

    public static synthetic com.yunke.repository.net.model.RequestCallBackSuccess copy$default(com.yunke.repository.net.model.RequestCallBackSuccess p0, Object p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.response;
        }
        return p0.copy(p1);
    }

    public final Object component1()
    {
        return this.response;
    }

    public final com.yunke.repository.net.model.RequestCallBackSuccess copy(Object p2)
    {
        return new com.yunke.repository.net.model.RequestCallBackSuccess(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.net.model.RequestCallBackSuccess)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.response, ((com.yunke.repository.net.model.RequestCallBackSuccess) p4).response)) {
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

    public final Object getResponse()
    {
        return this.response;
    }

    public int hashCode()
    {
        int v0_0 = this.response;
        if (v0_0 != 0) {
            return v0_0.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v0_0 = this.response;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("RequestCallBackSuccess(response=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
