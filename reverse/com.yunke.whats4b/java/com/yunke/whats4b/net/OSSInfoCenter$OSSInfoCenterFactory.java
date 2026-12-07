package com.yunke.whats4b.net;
 class OSSInfoCenter$OSSInfoCenterFactory {
    private static com.yunke.whats4b.net.OSSInfoCenter mInstance;

    static OSSInfoCenter$OSSInfoCenterFactory()
    {
        com.yunke.whats4b.net.OSSInfoCenter$OSSInfoCenterFactory.mInstance = new com.yunke.whats4b.net.OSSInfoCenter(0);
        return;
    }

    private OSSInfoCenter$OSSInfoCenterFactory()
    {
        return;
    }

    static synthetic com.yunke.whats4b.net.OSSInfoCenter access$000()
    {
        return com.yunke.whats4b.net.OSSInfoCenter$OSSInfoCenterFactory.mInstance;
    }
}
