package com.yunke.versioncontrol;
 class MainActivity$3 implements java.lang.Runnable {
    final synthetic com.yunke.versioncontrol.MainActivity this$0;
    final synthetic com.yunke.versioncontrol.net.protocol.BaseProtocol val$baseProtocol;
    final synthetic String val$imei;
    final synthetic H1.e val$stringCallback;

    public MainActivity$3(com.yunke.versioncontrol.MainActivity p1, String p2, H1.e p3, com.yunke.versioncontrol.net.protocol.BaseProtocol p4)
    {
        this.this$0 = p1;
        this.val$imei = p2;
        this.val$stringCallback = p3;
        this.val$baseProtocol = p4;
        return;
    }

    public void run()
    {
        H1.e v0_3 = com.yunke.versioncontrol.utils.PhoneUtil.getDomainFromEnterprise(this.this$0);
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            com.yunke.versioncontrol.utils.Constants.BINGDING_DOMAIN_URL = v0_3;
            H1.e v0_6 = this.val$stringCallback;
            if (v0_6 != null) {
                this.val$baseProtocol.getData(0, v0_6, 0);
            }
            return;
        } else {
            com.yunke.versioncontrol.net.OkHttpHelper.getByOkhttpUtils(org.bouncycastle.asn1.cmc.a.d("https://ykphone.yunkecn.com/yunkeCellPhone/initial/getRequestDomain", org.bouncycastle.asn1.cmc.a.e(this.val$imei, "&platform=3&package=com.yunke.versioncontrol", new StringBuilder("?imei="))), new com.yunke.versioncontrol.MainActivity$3$1(this));
            return;
        }
    }
}
