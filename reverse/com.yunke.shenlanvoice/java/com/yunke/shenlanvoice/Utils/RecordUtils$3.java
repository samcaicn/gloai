package com.yunke.shenlanvoice.Utils;
 class RecordUtils$3 extends com.yunke.shenlanvoice.http.RequestListener {

    RecordUtils$3()
    {
        return;
    }

    public void onError(String p1)
    {
        com.yunke.shenlanvoice.Utils.MSToast.showCenter("您的网络好像不太给力,<br>请稍后再试！");
        return;
    }

    public void onSuccess(String p3)
    {
        String v3_3 = ((com.yunke.shenlanvoice.model.U_VoiceSaveVM) com.yunke.shenlanvoice.http.GsonUtils.object(p3, com.yunke.shenlanvoice.model.U_VoiceSaveVM));
        if (!v3_3.getCode().equals("10000")) {
            com.yunke.shenlanvoice.Utils.MSToast.show(v3_3.getMessage());
        } else {
            if (!com.yunke.shenlanvoice.Utils.RecordUtils.access$600().booleanValue()) {
                com.yunke.shenlanvoice.Utils.RecordUtils.access$700(v3_3);
            }
        }
        return;
    }
}
