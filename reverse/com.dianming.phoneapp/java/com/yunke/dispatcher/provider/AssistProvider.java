package com.yunke.dispatcher.provider;
public class AssistProvider extends android.content.ContentProvider {
    private static final String TAG = "AssistProvider";

    static AssistProvider()
    {
        return;
    }

    public AssistProvider()
    {
        return;
    }

    public android.os.Bundle call(String p5, String p6, android.os.Bundle p7)
    {
        if (com.yunke.dispatcher.manager.CertManager.isAllowAccess()) {
            android.os.Bundle v6_2 = new android.os.Bundle();
            if (p7 != 0) {
                try {
                    int v7_3;
                    p7.setClassLoader(com.yunke.dispatcher.api.base.AppEnv.getAppContext().getClassLoader());
                    String v0_1 = p7.getString("EXTRA_PACKAGE");
                } catch (Throwable) {
                    return v6_2;
                }
                if (!android.text.TextUtils.equals(p5, "register_observer")) {
                    if (!android.text.TextUtils.equals(p5, "unregister_observer")) {
                        v7_3 = 0;
                    } else {
                        v7_3 = com.yunke.dispatcher.manager.AssistProviderManager.get().unregister(v0_1);
                    }
                } else {
                    int v7_6 = ((android.os.Messenger) p7.getParcelable("EXTRA_MESSENGER"));
                    v6_2.putParcelable("EXTRA_RESULT_MESSENGER", com.yunke.dispatcher.manager.AssistProviderManager.get().getServiceMessenger());
                    v7_3 = com.yunke.dispatcher.manager.AssistProviderManager.get().register(v0_1, v7_6);
                    StringBuilder v2_3 = new StringBuilder();
                    v2_3.append("AssistManager isSupport: ");
                    v2_3.append(com.yunke.dispatcher.api.manager.AssistManager.get().isSupport());
                    com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.provider.AssistProvider.TAG, v2_3.toString());
                }
                StringBuilder v2_6 = new StringBuilder();
                v2_6.append("method: ");
                v2_6.append(p5);
                v2_6.append(" success: ");
                v2_6.append(v7_3);
                v2_6.append(" pkg: ");
                v2_6.append(v0_1);
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.provider.AssistProvider.TAG, v2_6.toString());
                v6_2.putBoolean("EXTRA_RESULT_BOOL", v7_3);
                return v6_2;
            } else {
                com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.provider.AssistProvider.TAG, "call extras is null");
                return v6_2;
            }
        } else {
            com.yunke.dispatcher.api.AssistLog.info(com.yunke.dispatcher.provider.AssistProvider.TAG, "call CertManager false");
            return new android.os.Bundle();
        }
    }

    public int delete(android.net.Uri p1, String p2, String[] p3)
    {
        return 0;
    }

    public String getType(android.net.Uri p1)
    {
        return 0;
    }

    public android.net.Uri insert(android.net.Uri p1, android.content.ContentValues p2)
    {
        return 0;
    }

    public boolean onCreate()
    {
        return 1;
    }

    public android.database.Cursor query(android.net.Uri p1, String[] p2, String p3, String[] p4, String p5)
    {
        return 0;
    }

    public int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        return 0;
    }
}
