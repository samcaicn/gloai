package com.yunke.lib_call.data;
public final class UploadManage$UnConnectedOutcome$Success extends rs4 {
    public final String a;
    public final Integer b;

    public UploadManage$UnConnectedOutcome$Success(String p1, Integer p2)
    {
        p1.getClass();
        this.a = p1;
        this.b = p2;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_call.data.UploadManage$UnConnectedOutcome$Success)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.data.UploadManage$UnConnectedOutcome$Success) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.lib_call.data.UploadManage$UnConnectedOutcome$Success) p5).b)) {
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

    public final int hashCode()
    {
        int v1_2;
        int v0_2 = (this.a.hashCode() * 31);
        int v1_1 = this.b;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public final String toString()
    {
        StringBuilder v0_1 = new StringBuilder("Success(url=");
        v0_1.append(this.a);
        v0_1.append(", category=");
        v0_1.append(this.b);
        v0_1.append(")");
        return v0_1.toString();
    }
}
