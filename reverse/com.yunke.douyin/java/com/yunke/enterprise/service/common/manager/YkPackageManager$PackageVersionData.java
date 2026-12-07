package com.yunke.enterprise.service.common.manager;
public final class YkPackageManager$PackageVersionData {
    private final String pkg;
    private final long versionCode;

    static bridge synthetic String -$$Nest$fgetpkg(com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData p0)
    {
        return p0.pkg;
    }

    static bridge synthetic long -$$Nest$fgetversionCode(com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData p2)
    {
        return p2.versionCode;
    }

    private YkPackageManager$PackageVersionData(String p1, long p2)
    {
        this.pkg = p1;
        this.versionCode = p2;
        return;
    }

    synthetic YkPackageManager$PackageVersionData(String p1, long p2, com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData-IA p4)
    {
        this(p1, p2);
        return;
    }

    public String toString()
    {
        return new StringBuilder("PackageVersionData{pkg=\'").append(this.pkg).append("\', versionCode=").append(this.versionCode).append(125).toString();
    }
}
