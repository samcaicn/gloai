package com.yunke.lib_call.data;
public final class UploadManage$LocalFileVerdict$Abandon extends ps4 {
    public final String a;

    public UploadManage$LocalFileVerdict$Abandon(String p1)
    {
        p1.getClass();
        this.a = p1;
        return;
    }

    public final boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_call.data.UploadManage$LocalFileVerdict$Abandon)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.lib_call.data.UploadManage$LocalFileVerdict$Abandon) p4).a)) {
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

    public final int hashCode()
    {
        return this.a.hashCode();
    }

    public final String toString()
    {
        return ee.i("Abandon(reason=", this.a, ")");
    }
}
