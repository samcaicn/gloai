package com.yunke.rpa.windows;
final class LivingWarningWindow$stopLiveWhenTimeout$1$1$1 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic String $packageName;

    public LivingWarningWindow$stopLiveWhenTimeout$1$1$1(String p1)
    {
        this.$packageName = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.l.a;
    }

    public final void invoke()
    {
        long v5;
        timber.log.Timber$a v0 = timber.log.Timber.a;
        Object[] v1_2 = this.$packageName;
        String v2_2 = new StringBuilder();
        v2_2.append("结束进程:");
        v2_2.append(v1_2);
        String v3_0 = new Object[0];
        v0.a(v2_2.toString(), v3_0);
        Object[] v1_1 = com.yunke.live.YKLiveService.Companion;
        String v3_2 = v1_1.getInstance().getLivingInfo();
        if (v3_2 == null) {
            v5 = 0;
        } else {
            String v3_3 = v3_2.getTaskInfo();
            if (v3_3 == null) {
            } else {
                v5 = v3_3.getTaskId();
            }
        }
        String v3_6;
        String v3_5 = v1_1.getInstance().getLivingInfo();
        if (v3_5 == null) {
            v3_6 = "";
        } else {
            v3_6 = v3_5.getLiveTaskId();
            if (v3_6 == null) {
            }
        }
        com.yunke.rpa.business.d.e(new com.yunke.rpa.model.db.EndLiveEntity(v5, v3_6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16380, 0));
        v1_1.getInstance().stopCurrentLiveWithOutRpa();
        Object[] v1_4 = new Object[0];
        v0.a("任务结束", v1_4);
        return;
    }
}
