package com.yunke.shenlanvoice;
public class VoiceApp extends android.app.Application {
    public static android.content.Context mContext;

    public VoiceApp()
    {
        return;
    }

    private void showWakeOverlaySafely()
    {
        try {
            com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"尝试显示悬浮窗"}));
            com.yunke.shenlanvoice.weight.WakeNettyUpView.getInstance().show(this, 0, 2038);
        } catch (String v1_6) {
            String[] v2_1 = new String[1];
            v2_1[0] = new StringBuilder().append("打印下参数").append(v1_6.getMessage()).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v2_1);
        }
        return;
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.shenlanvoice.VoiceApp.mContext = this.getApplicationContext();
        com.hjq.toast.Toaster.init(this);
        com.yunke.shenlanvoice.http.GreenDaoUtils.sendWidget();
        com.kk.taurus.playerbase.config.PlayerLibrary.init(com.yunke.shenlanvoice.VoiceApp.mContext);
        this.showWakeOverlaySafely();
        if (com.yunke.shenlanvoice.http.GreenDaoUtils.isZhijiqiche()) {
            com.yunke.shenlanvoice.http.GreenDaoUtils.setApplicationDisabledInLauncherOrRecentTask(com.yunke.shenlanvoice.VoiceApp.mContext.getPackageName(), 1);
        }
        return;
    }
}
