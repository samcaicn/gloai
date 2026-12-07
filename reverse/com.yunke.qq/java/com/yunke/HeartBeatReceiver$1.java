package com.yunke;
 class HeartBeatReceiver$1 implements java.lang.Runnable {
    final synthetic com.yunke.HeartBeatReceiver this$0;
    final synthetic android.content.Context val$context;

    HeartBeatReceiver$1(com.yunke.HeartBeatReceiver p1, android.content.Context p2)
    {
        this.this$0 = p1;
        this.val$context = p2;
        return;
    }

    public void run()
    {
        try {
            com.elvishew.xlog.XLog$Log.v("HeartBeatReceiver", "[QQBackup] 备份线程开始执行");
            com.android.mydb.QQBackupManager.getInstance(this.val$context).startBackupCycle();
            com.elvishew.xlog.XLog$Log.v("HeartBeatReceiver", "[QQBackup] 备份线程执行完成");
        } catch (Exception v1_4) {
            String v2_1 = new StringBuilder("[QQBackup] 备份线程执行异常: ");
            v2_1.append(v1_4.getMessage());
            com.elvishew.xlog.XLog$Log.e("HeartBeatReceiver", v2_1.toString(), v1_4);
        }
        return;
    }
}
