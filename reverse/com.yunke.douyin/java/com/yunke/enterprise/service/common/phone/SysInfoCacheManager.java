package com.yunke.enterprise.service.common.phone;
public class SysInfoCacheManager {
    private static final long MIN_TIME = 3000;
    private static final com.yunke.enterprise.service.common.Singleton singleton;
    private long lastGetSysLocalPhoneTime;
    private final java.util.Map localPhoneCache;

    static SysInfoCacheManager()
    {
        com.yunke.enterprise.service.common.phone.SysInfoCacheManager.singleton = new com.yunke.enterprise.service.common.phone.SysInfoCacheManager$1();
        return;
    }

    private SysInfoCacheManager()
    {
        this.localPhoneCache = new java.util.HashMap();
        return;
    }

    synthetic SysInfoCacheManager(com.yunke.enterprise.service.common.phone.SysInfoCacheManager-IA p1)
    {
        return;
    }

    public static com.yunke.enterprise.service.common.phone.SysInfoCacheManager getManager()
    {
        return ((com.yunke.enterprise.service.common.phone.SysInfoCacheManager) com.yunke.enterprise.service.common.phone.SysInfoCacheManager.singleton.get());
    }

    public declared_synchronized String getLocalPhone(android.content.Context p6, int p7)
    {
        try {
            java.util.Map v0_3 = ((String) this.localPhoneCache.get(Integer.valueOf(p7)));
        } catch (java.util.Map v6_5) {
            throw v6_5;
        }
        if ((!this.localPhoneCache.containsKey(Integer.valueOf(p7))) || (Math.abs((System.currentTimeMillis() - this.lastGetSysLocalPhoneTime)) >= 3000)) {
            this.lastGetSysLocalPhoneTime = System.currentTimeMillis();
            java.util.Map v6_1 = com.yunke.enterprise.service.common.phone.EmmTelephoneManager.getTelephonyLineNumber(p6, p7);
            if (android.text.TextUtils.isEmpty(v6_1)) {
                if (!this.localPhoneCache.containsKey(Integer.valueOf(p7))) {
                    this.localPhoneCache.put(Integer.valueOf(p7), "");
                }
                return v0_3;
            } else {
                this.localPhoneCache.put(Integer.valueOf(p7), com.yunke.enterprise.service.common.phone.PhoneNumberUtils.format(v6_1));
                return v6_1;
            }
        } else {
            return v0_3;
        }
    }
}
