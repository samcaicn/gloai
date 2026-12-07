package com.yunke.helper.ui;
public class RequestMakeMoneySettingService extends android.app.IntentService {

    public RequestMakeMoneySettingService()
    {
        super("RequestMakeMoneySettingService");
        return;
    }

    public static void a(android.content.Context p2)
    {
        if (p2 != null) {
            p2.startService(new android.content.Intent(p2, com.yunke.helper.ui.RequestMakeMoneySettingService));
        }
        return;
    }

    protected void onHandleIntent(android.content.Intent p5)
    {
        try {
            if (com.yunke.login.l0.A().x()) {
                String v5_1 = com.yunke.common.net.d.with().q1().execute();
                if ((v5_1 == null) || ((v5_1.body() == null) || (((com.yunke.common.net.entity.DataStringEntity) v5_1.body()).getData() == null))) {
                    String v5_2;
                    StringBuilder v1_5 = new StringBuilder();
                    v1_5.append("获取赚钱模块配置失败(in service)...");
                    if (v5_1 == null) {
                        v5_2 = "";
                    } else {
                        String v2_2 = new StringBuilder();
                        v2_2.append("code:");
                        v2_2.append(v5_1.code());
                        v5_2 = v2_2.toString();
                    }
                    v1_5.append(v5_2);
                    com.yunke.util.j.c("wxz", v1_5.toString());
                } else {
                    com.yunke.common.utils.b0.s("key_make_money_setting", ((com.yunke.common.net.entity.DataStringEntity) v5_1.body()).getData());
                    StringBuilder v1_8 = new StringBuilder();
                    v1_8.append("获取赚钱模块配置成功(in service)...");
                    v1_8.append(((com.yunke.common.net.entity.DataStringEntity) v5_1.body()).getData());
                    com.yunke.util.j.c("wxz", v1_8.toString());
                    org.greenrobot.eventbus.EventBus.getDefault().post(new com.yunke.helper.event.GetMakeMoneySettingSuccessEvent());
                    return;
                }
            }
        } catch (Exception) {
        }
        return;
    }
}
