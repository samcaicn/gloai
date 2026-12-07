package com.yunke.shenlanvoice.activity;
public class BaseH5Activity$JsJavaBridge {
    final synthetic com.yunke.shenlanvoice.activity.BaseH5Activity this$0;

    public BaseH5Activity$JsJavaBridge(com.yunke.shenlanvoice.activity.BaseH5Activity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void callAppFunction(String p12)
    {
        String v1_0 = new String[1];
        v1_0[0] = new StringBuilder().append("js返回的数据展示 ==== ").append(p12).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v1_0);
        try {
            String v1_2 = new org.json.JSONObject(p12);
            String v10 = v1_2.optString("callbackFn");
            String v12_3 = v1_2.optString("fnName");
            String v1_3 = v1_2.optJSONObject("params");
        } catch (String v12_12) {
            String[] v0_1 = new String[1];
            v0_1[0] = v12_12.toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
            return;
        }
        if (!android.text.TextUtils.equals("backToApp", v12_3)) {
            if (!android.text.TextUtils.equals("bindVoiceId", v12_3)) {
                return;
            } else {
                this.this$0.bindVoiceId(v1_3.optString("customerId"), v1_3.optString("customerName"), v1_3.optString("customerPhone"), v1_3.optString("remark"), v1_3.optString("clueId"), v10);
                return;
            }
        } else {
            this.this$0.callBack("H5返回", 0, v10);
            this.this$0.backToApp();
            return;
        }
    }

    public String getWorkPhone()
    {
        String v0_2;
        if (!com.yunke.shenlanvoice.http.PhoneUtil.getInstance().isEnterPrisePhone()) {
            v0_2 = "0";
        } else {
            v0_2 = "1";
        }
        return v0_2;
    }
}
