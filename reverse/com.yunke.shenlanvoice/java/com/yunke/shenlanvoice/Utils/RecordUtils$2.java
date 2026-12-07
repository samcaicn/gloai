package com.yunke.shenlanvoice.Utils;
 class RecordUtils$2 implements com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordStateListener {

    RecordUtils$2()
    {
        return;
    }

    public void onError(String p1)
    {
        return;
    }

    public void onStateChange(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState p5, java.io.File p6)
    {
        boolean v5_2;
        String[] v0_1 = new String[1];
        int v1_3 = new StringBuilder().append("打印下录音结果文件路径");
        if (p6 == null) {
            v5_2 = new StringBuilder().append("null---state---").append(p5).toString();
        } else {
            v5_2 = p6.getAbsolutePath();
        }
        v0_1[0] = v1_3.append(v5_2).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
        if (p6 != null) {
            if (!com.yunke.shenlanvoice.Utils.RecordUtils.isIsShowActivity()) {
                com.yunke.shenlanvoice.Utils.RecordUtils.access$500(p6);
            } else {
                com.yunke.shenlanvoice.Utils.RecordUtils.access$400(p6);
            }
        }
        return;
    }
}
