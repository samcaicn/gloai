package com.yunke.phonebridge.sdk.inject;
 class f$a extends android.database.ContentObserver {
    final synthetic com.yunke.phonebridge.sdk.inject.f a;

    public f$a(com.yunke.phonebridge.sdk.inject.f p1, android.os.Handler p2)
    {
        this.a = p1;
        super(p2);
        return;
    }

    public void onChange(boolean p3, android.net.Uri p4)
    {
        String v3_0 = this.a;
        String v0_1 = new StringBuilder();
        v0_1.append("onChange Result onChange: ");
        v0_1.append(p4);
        com.yunke.phonebridge.sdk.inject.f.b(v3_0, v0_1.toString());
        if (p4 != null) {
            String v3_1 = p4.getPath();
            if ((v3_1 != null) && (v3_1.startsWith("/result/"))) {
                com.yunke.phonebridge.sdk.inject.f.c(this.a, v3_1.substring(8));
            }
        }
        return;
    }
}
