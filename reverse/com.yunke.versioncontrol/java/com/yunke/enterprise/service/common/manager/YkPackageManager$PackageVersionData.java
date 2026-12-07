package com.yunke.enterprise.service.common.manager;
public final class YkPackageManager$PackageVersionData {
    private final String pkg;
    private final long versionCode;

    private YkPackageManager$PackageVersionData(String p1, long p2)
    {
        this.pkg = p1;
        this.versionCode = p2;
        return;
    }

    public synthetic YkPackageManager$PackageVersionData(String p1, long p2, int p4)
    {
        this(p1, p2);
        return;
    }

    public static bridge synthetic String a(com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData p0)
    {
        return p0.pkg;
    }

    public static bridge synthetic long b(com.yunke.enterprise.service.common.manager.YkPackageManager$PackageVersionData p2)
    {
        return p2.versionCode;
    }

    public String toString()
    {
        String v0_2 = new StringBuilder("PackageVersionData{pkg=\'");
        v0_2.append(this.pkg);
        v0_2.append("\', versionCode=");
        v0_2.append(this.versionCode);
        v0_2.append(125);
        return v0_2.toString();
    }
}
