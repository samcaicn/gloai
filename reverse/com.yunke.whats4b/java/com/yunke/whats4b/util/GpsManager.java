package com.yunke.whats4b.util;
public class GpsManager {
    public static final String TAG = "GpsManager";
    static com.yunke.whats4b.util.GpsManager manager;

    public GpsManager()
    {
        return;
    }

    private void closeGps()
    {
        com.miui.enterprise.sdk.RestrictionsManager v0 = com.miui.enterprise.sdk.RestrictionsManager.getInstance();
        int v2 = v0.getControlStatus("gps_state");
        com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("GpsManager.closeGps: state=").append(v2).toString());
        if ((v2 != 0) && (v2 != 3)) {
            v0.setControlStatus("gps_state", 3);
        }
        return;
    }

    public static com.yunke.whats4b.util.GpsManager getManager()
    {
        if (com.yunke.whats4b.util.GpsManager.manager == null) {
            com.yunke.whats4b.util.GpsManager.manager = new com.yunke.whats4b.util.GpsManager();
        }
        return com.yunke.whats4b.util.GpsManager.manager;
    }

    private void openGps()
    {
        com.miui.enterprise.sdk.RestrictionsManager v0 = com.miui.enterprise.sdk.RestrictionsManager.getInstance();
        v0.setControlStatus("gps_state", 1);
        v0.setControlStatus("gps_state", 2);
        return;
    }

    public void closeGps(android.content.Context p3, boolean p4)
    {
        boolean v3_1 = com.yunke.whats4b.util.YunkeUtil.isOpen(p3);
        com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("GpsManager.closeGps: lastIsOpen=").append(p4).append(" isCurOpen=").append(v3_1).toString());
        if ((!p4) || (!v3_1)) {
            if ((!p4) || (v3_1)) {
                if ((!p4) && (v3_1)) {
                    this.closeGps();
                }
            } else {
                this.openGps();
            }
        }
        return;
    }

    public void forceCloseGps(android.content.Context p3)
    {
        boolean v3_1 = this.isGPSOpen(p3);
        com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("set gps force open GpsManager.forceCloseGps: open=").append(v3_1).toString());
        if (v3_1) {
            this.closeGps();
        }
        return;
    }

    public void forceOpenGps(android.content.Context p4)
    {
        if (com.yunke.whats4b.util.YunkeUtil.getGPSForbidContolStatus(p4, 0, "Location") != 1) {
            com.yunke.util.YunkeLog.v("GpsManager", "set gps force open GpsManager.forceOpenGps:");
            com.miui.enterprise.sdk.RestrictionsManager v4_1 = com.miui.enterprise.sdk.RestrictionsManager.getInstance();
            if (v4_1.getControlStatus("gps_state") == 0) {
                v4_1.setControlStatus("gps_state", 1);
            }
            v4_1.setControlStatus("gps_state", 4);
            return;
        } else {
            com.yunke.util.YunkeLog.v("GpsManager", "set gps force open GpsManager.forceOpenGps: the gps is disabled.");
            return;
        }
    }

    public boolean isGPSOpen(android.content.Context p3)
    {
        boolean v3_3 = ((android.location.LocationManager) p3.getSystemService("location")).isProviderEnabled("gps");
        com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("GpsManager.isGPSOpen: isGPSProvided=").append(v3_3).toString());
        return v3_3;
    }

    public void logGpsRestrictionStatus()
    {
        com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("LocationService GpsManager.logGpsRestrictionStatus: ").append(com.miui.enterprise.sdk.RestrictionsManager.getInstance().getControlStatus("gps_state")).toString());
        return;
    }

    public void openGps(android.content.Context p4)
    {
        if (com.yunke.whats4b.util.YunkeUtil.getGPSForbidContolStatus(p4, 0, "Location") != 1) {
            com.yunke.util.YunkeLog.v("Location", "LocationService GpsManager.openGps:");
            this.openGps();
            com.yunke.util.YunkeLog.v("Location", new StringBuilder().append("LocationService GpsManager.openGps: has set the gps state open and check it now ").append(com.miui.enterprise.sdk.RestrictionsManager.getInstance().getControlStatus("gps_state")).toString());
            return;
        } else {
            com.yunke.util.YunkeLog.v("Location", "set gps force open GpsManager.openGps: the gps is disabled.");
            return;
        }
    }
}
