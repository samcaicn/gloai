package com.yunke.util;
public final class PackageUtils {
    public static final com.yunke.util.PackageUtils a;

    static PackageUtils()
    {
        com.yunke.util.PackageUtils.a = new com.yunke.util.PackageUtils();
        return;
    }

    private PackageUtils()
    {
        return;
    }

    public final boolean a()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual("工具箱", com.blankj.utilcode.util.h.l());
    }

    public final boolean b()
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual("com.wxz.yxz", com.blankj.utilcode.util.h.n())) && (!kotlin.jvm.internal.Intrinsics.areEqual("com.yk.zxy", com.blankj.utilcode.util.h.n()))) {
            return 0;
        } else {
            return 1;
        }
    }
}
