package com.yunke.dispatcher.api.manager;
public class ProviderCallManager {
    private static final int CHECK_RETRY_COUNT = 20;
    private static final long CHECK_RETRY_INTERVAL = 2000;
    private static final String ENTERPRISE_PROVIDER_AUTHORITY = "com.yunke.enterprisep.service.provider.EnterpriseProvider";
    private static final String TAG = "ProviderCallManager";
    private static volatile com.yunke.dispatcher.api.manager.ProviderCallManager instance;

    private ProviderCallManager()
    {
        return;
    }

    public static synthetic void a(com.yunke.dispatcher.api.manager.ProviderCallManager p3, android.content.ContentResolver p4, int p5, com.yunke.dispatcher.api.manager.ProviderCallManager$ProviderCheckCallback p6)
    {
        android.os.Handler v0_0 = p3.isEnterpriseProviderAvailable(p4);
        com.yunke.dispatcher.api.manager.c v1_4 = new StringBuilder();
        v1_4.append("checkEnterpriseProviderRetry retryCount: ");
        v1_4.append(p5);
        v1_4.append(" isAvailable: ");
        v1_4.append(v0_0);
        com.yunke.dispatcher.api.AssistLog.info("ProviderCallManager", v1_4.toString());
        if ((v0_0 == null) && (p5 > 0)) {
            com.yunke.dispatcher.api.manager.Scheduler.getCallHandler().postDelayed(new com.yunke.dispatcher.api.manager.c(p3, p4, p5, p6), 2000);
            return;
        } else {
            if (p6 != null) {
                p6.onResult(v0_0);
            }
            return;
        }
    }

    public static synthetic void b(com.yunke.dispatcher.api.manager.ProviderCallManager p2, android.content.ContentResolver p3, int p4, com.yunke.dispatcher.api.manager.ProviderCallManager$ProviderCheckCallback p5)
    {
        p2.getClass();
        com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.api.manager.b(p2, p3, p4, p5));
        return;
    }

    private android.net.Uri buildUri(String p3)
    {
        if (!p3.startsWith("content://")) {
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("content://");
            v1_2.append(p3);
            return android.net.Uri.parse(v1_2.toString());
        } else {
            return android.net.Uri.parse(p3);
        }
    }

    public static synthetic void c(com.yunke.dispatcher.api.manager.ProviderCallManager p0, android.content.ContentResolver p1, int p2, com.yunke.dispatcher.api.manager.ProviderCallManager$ProviderCheckCallback p3)
    {
        p0.checkEnterpriseProviderRetry(p1, (p2 - 1), p3);
        return;
    }

    private void checkEnterpriseProviderRetry(android.content.ContentResolver p3, int p4, com.yunke.dispatcher.api.manager.ProviderCallManager$ProviderCheckCallback p5)
    {
        com.yunke.dispatcher.api.manager.Scheduler.getExecutor().execute(new com.yunke.dispatcher.api.manager.a(this, p3, p4, p5));
        return;
    }

    public static com.yunke.dispatcher.api.manager.ProviderCallManager getInstance()
    {
        if (com.yunke.dispatcher.api.manager.ProviderCallManager.instance == null) {
            if (com.yunke.dispatcher.api.manager.ProviderCallManager.instance == null) {
                com.yunke.dispatcher.api.manager.ProviderCallManager.instance = new com.yunke.dispatcher.api.manager.ProviderCallManager();
            }
        }
        return com.yunke.dispatcher.api.manager.ProviderCallManager.instance;
    }

    public android.os.Bundle callEnterpriseProvider(android.content.ContentResolver p7, String p8, String p9, android.os.Bundle p10)
    {
        return this.callUnstableProvider(p7, "com.yunke.enterprisep.service.provider.EnterpriseProvider", p8, p9, p10);
    }

    public android.os.Bundle callUnstableProvider(android.content.ContentResolver p6, String p7, String p8, String p9, android.os.Bundle p10)
    {
        try {
            Throwable v6_5 = p6.acquireUnstableContentProviderClient(this.buildUri(p7));
            try {
                if (v6_5 != null) {
                    Throwable v9_1 = v6_5.call(p8, p9, p10);
                    v6_5.close();
                    return v9_1;
                } else {
                    Throwable v9_3 = new StringBuilder();
                    v9_3.append("Failed to acquire unstable provider client: ");
                    v9_3.append(p7);
                    v9_3.append(" method: ");
                    v9_3.append(p8);
                    v9_3.append(" arg: ");
                    v9_3.append(p8);
                    com.yunke.dispatcher.api.AssistLog.info("ProviderCallManager", v9_3.toString());
                    if (v6_5 == null) {
                        return 0;
                    } else {
                        v6_5.close();
                        return 0;
                    }
                }
            } catch (Throwable v9_5) {
                if (v6_5 != null) {
                    try {
                        v6_5.close();
                    } catch (Throwable v6_1) {
                        v9_5.addSuppressed(v6_1);
                    }
                }
                throw v9_5;
            }
        } catch (Throwable v6_2) {
            Throwable v9_7 = new StringBuilder();
            v9_7.append("Provider call failed");
            v9_7.append(v6_2);
            v9_7.append(" method: ");
            v9_7.append(p8);
            v9_7.append(" arg: ");
            v9_7.append(p8);
            v9_7.append(" authority: ");
            v9_7.append(p7);
            com.yunke.dispatcher.api.AssistLog.info("ProviderCallManager", v9_7.toString());
            return 0;
        }
    }

    public void checkEnterpriseProviderAvailable(android.content.ContentResolver p2, com.yunke.dispatcher.api.manager.ProviderCallManager$ProviderCheckCallback p3)
    {
        this.checkEnterpriseProviderRetry(p2, 20, p3);
        return;
    }

    public boolean isEnterpriseProviderAvailable(android.content.ContentResolver p2)
    {
        return this.isProviderAvailable(p2, "com.yunke.enterprisep.service.provider.EnterpriseProvider");
    }

    public boolean isProviderAvailable(android.content.ContentResolver p5, String p6)
    {
        try {
            Throwable v5_4 = p5.acquireUnstableContentProviderClient(this.buildUri(p6));
        } catch (Throwable v5_2) {
            Throwable v1_6 = new StringBuilder();
            v1_6.append("isProviderAvailable check failed: ");
            v1_6.append(p6);
            v1_6.append(" ");
            v1_6.append(v5_2);
            com.yunke.dispatcher.api.AssistLog.info("ProviderCallManager", v1_6.toString());
            return 0;
        }
        if (v5_4 != null) {
            v5_4.close();
            return 1;
        } else {
            try {
                Throwable v1_1 = new StringBuilder();
                v1_1.append("isProviderAvailable not available: ");
                v1_1.append(p6);
                com.yunke.dispatcher.api.AssistLog.info("ProviderCallManager", v1_1.toString());
            } catch (Throwable v1_3) {
                if (v5_4 != null) {
                    try {
                        v5_4.close();
                    } catch (Throwable v5_1) {
                        v1_3.addSuppressed(v5_1);
                    }
                }
                throw v1_3;
            }
            if (v5_4 == null) {
                return 0;
            } else {
                v5_4.close();
                return 0;
            }
        }
    }
}
