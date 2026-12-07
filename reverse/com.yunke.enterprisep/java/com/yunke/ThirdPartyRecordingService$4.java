package com.yunke;
 class ThirdPartyRecordingService$4 extends android.telephony.PhoneStateListener {
    final synthetic com.yunke.ThirdPartyRecordingService this$0;

    public ThirdPartyRecordingService$4(com.yunke.ThirdPartyRecordingService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onCallStateChanged(int p6, String p7)
    {
        String v2_0;
        if (p6 == null) {
            v2_0 = "空闲";
        } else {
            if (p6 == 1) {
                v2_0 = "响铃";
            } else {
                if (p6 == 2) {
                    v2_0 = "通话中";
                } else {
                    v2_0 = g.h("未知(", p6, ")");
                }
            }
        }
        String v3_1 = new StringBuilder("通话状态变化: ");
        v3_1.append(v2_0);
        v3_1.append(", 号码=");
        v3_1.append(p7);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v3_1.toString());
        if (p6 != null) {
            if ((p6 == 1) || (p6 == 2)) {
                if ((com.yunke.ThirdPartyRecordingService.j(this.this$0) == null) || (!com.yunke.ThirdPartyRecordingService.j(this.this$0).isRecording())) {
                    if ((com.yunke.ThirdPartyRecordingService.j(this.this$0) == null) || (!com.yunke.ThirdPartyRecordingService.j(this.this$0).isPaused())) {
                        if (com.yunke.ThirdPartyRecordingService.j(this.this$0) == null) {
                            com.google.android.datatransport.runtime.a.u("检测到来电/通话，但录音引擎为空. state=", v2_0, "ThirdPartyRecordingService");
                        }
                    } else {
                        com.google.android.datatransport.runtime.a.u("检测到来电/通话，录音已处于暂停状态. state=", v2_0, "ThirdPartyRecordingService");
                    }
                } else {
                    com.google.android.datatransport.runtime.a.u("检测到来电/通话，暂停录音. state=", v2_0, "ThirdPartyRecordingService");
                    com.yunke.ThirdPartyRecordingService.j(this.this$0).pauseRecording();
                }
            }
        } else {
            if ((com.yunke.ThirdPartyRecordingService.j(this.this$0) == null) || (!com.yunke.ThirdPartyRecordingService.j(this.this$0).isPaused())) {
                if ((com.yunke.ThirdPartyRecordingService.j(this.this$0) == null) || (!com.yunke.ThirdPartyRecordingService.j(this.this$0).isRecording())) {
                    if (com.yunke.ThirdPartyRecordingService.j(this.this$0) == null) {
                        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "通话结束，但录音引擎为空，无需操作");
                    }
                } else {
                    com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "通话结束，录音已在运行中，无需操作");
                }
            } else {
                com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "通话结束，恢复录音");
                com.yunke.ThirdPartyRecordingService.j(this.this$0).resumeRecording();
                com.yunke.ThirdPartyRecordingService.q(this.this$0);
            }
        }
        return;
    }
}
