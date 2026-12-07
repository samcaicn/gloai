package com.yunke.common.net.request;
public class CheckAuthorityBody implements com.yunke.common.net.request.Body {
    private String appVersion;
    private int appVersionCode;
    private String imei;
    private String phoneModel;
    private int usingCount;
    private String wechatVersionClone;
    private String wechatVersionOrigin;

    public CheckAuthorityBody(android.content.Context p1, int p2, String p3)
    {
        String v2_3;
        this.usingCount = p2;
        this.wechatVersionClone = p3;
        this.appVersion = com.yunke.common.utils.y.g(p1).a();
        this.appVersionCode = this.getCurrentVersionCode(p1);
        this.phoneModel = com.yunke.common.utils.y.j();
        String v2_2 = this.getInstalledWehcat(p1);
        if (v2_2 == null) {
            v2_3 = "";
        } else {
            v2_3 = v2_2.versionName;
        }
        this.wechatVersionOrigin = v2_3;
        this.imei = com.yunke.common.utils.y.g(p1).e();
        return;
    }

    private int getCurrentVersionCode(android.content.Context p3)
    {
        try {
            return p3.getPackageManager().getPackageInfo(p3.getPackageName(), 16384).versionCode;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return -1;
        }
    }

    private android.content.pm.PackageInfo getInstalledWehcat(android.content.Context p4)
    {
        int v4_4 = p4.getPackageManager().getInstalledPackages(128).iterator();
        while (v4_4.hasNext()) {
            android.content.pm.PackageInfo v0_1 = ((android.content.pm.PackageInfo) v4_4.next());
            if ("com.tencent.mm".equals(v0_1.packageName)) {
                return v0_1;
            }
        }
        return 0;
    }
}
