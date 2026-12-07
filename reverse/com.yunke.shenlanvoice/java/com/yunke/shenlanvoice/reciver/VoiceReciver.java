package com.yunke.shenlanvoice.reciver;
public class VoiceReciver extends android.content.BroadcastReceiver {

    public VoiceReciver()
    {
        return;
    }

    public void onReceive(android.content.Context p8, android.content.Intent p9)
    {
        boolean v8_0 = p9.getAction();
        if (v8_0.equals("com.yunke.voice.typemine")) {
            String v0_3 = p9.getStringExtra("content");
            String v2_0 = new String[1];
            v2_0[0] = new StringBuilder().append("打印下数据").append(v8_0).append("---").append(v0_3).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v2_0);
            if (!v0_3.equals("startLuyin")) {
                if (!v0_3.equals("stopVoice")) {
                    if (!v0_3.equals("pauseVoice")) {
                        if (!v0_3.equals("continueVoice")) {
                            if (v0_3.equals("deleteVoice")) {
                                com.yunke.shenlanvoice.Utils.RecordUtils.setIsShowActivity(1);
                                com.yunke.shenlanvoice.Utils.RecordUtils.stopRecord();
                            }
                        } else {
                            com.yunke.shenlanvoice.Utils.RecordUtils.resumeRecord();
                        }
                    } else {
                        com.yunke.shenlanvoice.Utils.RecordUtils.pauseRecord();
                    }
                } else {
                    com.yunke.shenlanvoice.Utils.RecordUtils.stopRecord();
                }
            } else {
                String v2_4 = p9.getStringExtra("path");
                boolean v9_1 = p9.getBooleanExtra("save", 1);
                String[] v1_0 = new String[1];
                v1_0[0] = new StringBuilder().append("打印下数据").append(v8_0).append("---").append(v0_3).append("---").append(v2_4).append("---").append(v9_1).toString();
                com.yunke.shenlanvoice.http.YunKeLog.e(v1_0);
                com.yunke.shenlanvoice.Utils.RecordUtils.startRecord(v2_4, Boolean.valueOf(v9_1));
            }
        }
        return;
    }
}
