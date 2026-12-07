package com.yunke.whats4b;
public class App extends android.app.Application {
    public static android.content.Context c;
    public static String token;
    public static String userId;

    public App()
    {
        return;
    }

    public static android.content.Context getContext()
    {
        return com.yunke.whats4b.App.c;
    }

    public static String getidno()
    {
        android.content.ContentResolver vtmp1 = com.yunke.whats4b.App.c.getContentResolver();
        if (com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL != null) {
            try {
                String v1_0 = vtmp1.query(com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL, new String[] {"ID", "COMPANY", "TOKEN"}), 0, 0, 0);
            } catch (String v0_5) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("Application.getidno: caught exception -> ").append(v0_5.toString()).toString(), v0_5);
                return 0;
            }
            if (v1_0 != null) {
                if (v1_0.getCount() != 0) {
                    if (v1_0.moveToNext()) {
                        com.yunke.whats4b.App.userId = v1_0.getString(v1_0.getColumnIndex("ID"));
                        v1_0.close();
                    }
                } else {
                    v1_0.close();
                    return 0;
                }
            }
            return com.yunke.whats4b.App.userId;
        } else {
            return 0;
        }
    }

    public static String gettoken()
    {
        android.content.ContentResolver vtmp1 = com.yunke.whats4b.App.c.getContentResolver();
        if (com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL != null) {
            try {
                String v0_1 = vtmp1.query(com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL, new String[] {"ID", "COMPANY", "TOKEN"}), 0, 0, 0);
            } catch (String v0_4) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("Application.gettoken: caught exception -> ").append(v0_4.toString()).toString(), v0_4);
                return 0;
            }
            if (v0_1 != null) {
                if (v0_1.getCount() != 0) {
                    if (v0_1.moveToNext()) {
                        com.yunke.whats4b.App.token = v0_1.getString(v0_1.getColumnIndex("TOKEN"));
                        v0_1.close();
                    }
                } else {
                    v0_1.close();
                    return 0;
                }
            }
            return com.yunke.whats4b.App.token;
        } else {
            return 0;
        }
    }

    private void init()
    {
        com.yunke.util.YunkeLog.e("WhatsAppBusiness", "App.init: dynamic config yunke log path is disabled.");
        return;
    }

    private void initUmeng()
    {
        new com.yunke.whats4b.util.UmInitConfig().UMinit(this.getApplicationContext());
        com.geek.thread.GeekThreadManager.getInstance().execute(new com.yunke.whats4b.App$1(this, com.geek.thread.ThreadPriority.NORMAL), com.geek.thread.ThreadType.NORMAL_THREAD);
        return;
    }

    protected void attachBaseContext(android.content.Context p7)
    {
        super.attachBaseContext(p7);
        if (com.yunke.whats4b.util.PhoneUtil.getProcessName().equals("com.yunke.whats4b")) {
            try {
                com.yunke.whats4b.App.c = p7;
                this.init();
                String v7_2 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/");
                String v1_1 = new android.os.Bundle();
                v1_1.putString("packageName", "com.whatsapp.w4b");
                com.yunke.whats4b.App.c.getContentResolver().call(v7_2, "grantRuntimePermission1", 0, v1_1);
                String v1_3 = new android.os.Bundle();
                v1_3.putString("packageName", "com.yunke.whats4b");
                com.yunke.whats4b.App.c.getContentResolver().call(v7_2, "grantRuntimePermissionKeepAlive", 0, v1_3);
                com.yunke.whats4b.WhatsAppService.getInstance().onCreate();
            } catch (String v7_4) {
                com.yunke.util.YunkeLog.e("WhatsAppBusiness", new StringBuilder().append("App.init grant runtime premission error").append(v7_4.toString()).toString());
            }
        }
        return;
    }

    public void onCreate()
    {
        super.onCreate();
        if (!com.yunke.util.YunkeSwitch.getDomainUrlEnabled(this.getApplicationContext())) {
            com.yunke.util.YunkeLog.v("WhatsAppBusiness", "WhatsAppBusinessService.onCreate: init yunke net ");
            com.yunke.net.YunkeNet.getInstance().init(this.getApplicationContext(), new StringBuilder().append(com.yunke.whats4b.NetRequest.getServerUrl(this.getApplicationContext())).append("/").toString(), new com.yunke.whats4b.net.BaseInterceptor(), new com.yunke.whats4b.net.YunkeCallBackHandler());
        }
        net.sqlcipher.database.SQLiteDatabase.loadLibs(this);
        com.yunke.util.YunkeLog.v("WhatsAppBusiness", "App.onCreate: request app");
        com.yunke.whats4b.AppCrashHandler.getInstance(this.getApplicationContext());
        this.initUmeng();
        return;
    }

    public void onTerminate()
    {
        super.onTerminate();
        com.yunke.whats4b.WhatsAppService.getInstance().onDestroy();
        return;
    }
}
