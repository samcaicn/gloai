package com.yunke.repository.net.model;
public final class RequestCallBackError extends com.yunke.repository.net.model.RequestCallBack {
    private final Throwable throwable;

    public RequestCallBackError(Throwable p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "throwable");
        super(0, 0, 0, p9, 7, 0).throwable = p9;
        return;
    }

    public static synthetic com.yunke.repository.net.model.RequestCallBackError copy$default(com.yunke.repository.net.model.RequestCallBackError p0, Throwable p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.throwable;
        }
        return p0.copy(p1);
    }

    public final Throwable component1()
    {
        return this.throwable;
    }

    public final com.yunke.repository.net.model.RequestCallBackError copy(Throwable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "throwable");
        return new com.yunke.repository.net.model.RequestCallBackError(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.repository.net.model.RequestCallBackError)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.throwable, ((com.yunke.repository.net.model.RequestCallBackError) p4).throwable)) {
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

    public Throwable getThrowable()
    {
        return this.throwable;
    }

    public int hashCode()
    {
        return this.throwable.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.throwable;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("RequestCallBackError(throwable=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
