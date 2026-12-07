package com.yunke.shenlanvoice.activity;
 class VoiceActivity$1 extends android.telephony.PhoneStateListener {
    final synthetic com.yunke.shenlanvoice.activity.VoiceActivity this$0;

    VoiceActivity$1(com.yunke.shenlanvoice.activity.VoiceActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onCallStateChanged(int p5, String p6)
    {
        super.onCallStateChanged(p5, p6);
        String[] v1 = new String[1];
        v1[0] = new StringBuilder().append("通话状态监听 如果是通话中 暂停录音").append(p5).append("---").append(p6).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v1);
        if ((this.this$0.isTelephonyCalling()) || (p5 != null)) {
            if ((p5 == 1) && (com.yunke.shenlanvoice.Utils.RecordUtils.isRecord())) {
                com.yunke.shenlanvoice.activity.VoiceActivity.access$100(this.this$0);
            }
        } else {
            if (com.yunke.shenlanvoice.Utils.RecordUtils.isPause()) {
                com.yunke.shenlanvoice.activity.VoiceActivity.access$000(this.this$0);
            }
        }
        return;
    }
}
