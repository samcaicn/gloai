package com.yunke.whats4b;
 class WhatsAppService$1 extends android.content.BroadcastReceiver {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;

    WhatsAppService$1(com.yunke.whats4b.WhatsAppService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onReceive(android.content.Context p8, android.content.Intent p9)
    {
        int v8_0 = p9.getAction();
        if (!"com.yunke.whats.app.awake".equals(v8_0)) {
            if (!"com.yunke.enterprisep.unBind".equals(v8_0)) {
                if (!"com.miui.enterprise.ACTION_BACKUP_FINISH".equals(v8_0)) {
                    if (!"com.miui.enterprise.ACTION_BACKUP_FAILED".equals(v8_0)) {
                        if (!"action.backup.app.data.success".equals(v8_0)) {
                            if (!"action.backup.app.data.failed".equals(v8_0)) {
                                if (!"com.yunke.vivo.action.BACKUP_FILE".equals(v8_0)) {
                                    if (!"whatsapp4b.copy.alarm.time_up".equals(v8_0)) {
                                        if (!"android.intent.action.backup.FINISHED".equals(v8_0)) {
                                            if ("action.backup.app.data.failed".equals(v8_0)) {
                                                int v8_10 = p9.getIntExtra("action_backup_id", -1);
                                                com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("whatsApp backup failed: ").append(v8_10).toString());
                                                this.this$0.handleBackupFailed(v8_10);
                                            }
                                        } else {
                                            int v8_11 = p9.getIntExtra("action_backup_id", -1);
                                            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("whatsApp backup success: ").append(v8_11).toString());
                                            this.this$0.handleBackupSuccess(v8_11);
                                        }
                                    } else {
                                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "receive broad cast copy time up.");
                                        int v8_13 = android.os.Message.obtain();
                                        v8_13.what = 317;
                                        com.yunke.whats4b.WhatsAppService.access$000(this.this$0).sendMessage(v8_13);
                                    }
                                } else {
                                    int v8_14 = p9.getIntExtra("requestId", -1);
                                    if (p9.getIntExtra("code", -1) != -1) {
                                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("whatsApp backup success: ").append(v8_14).toString());
                                        this.this$0.handleBackupSuccess(v8_14);
                                    } else {
                                        p9.getStringExtra("msg");
                                        com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("whatsApp backup failed: ").append(v8_14).toString());
                                        this.this$0.handleBackupFailed(v8_14);
                                    }
                                }
                            } else {
                                int v8_1 = p9.getIntExtra("requestId", -1);
                                com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("whatsApp backup failed: ").append(v8_1).toString());
                                this.this$0.handleBackupFailed(v8_1);
                            }
                        } else {
                            int v8_2 = p9.getIntExtra("requestId", -1);
                            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("whatsApp backup success: ").append(v8_2).toString());
                            this.this$0.handleBackupSuccess(v8_2);
                        }
                    } else {
                        int v8_3 = p9.getIntExtra("com.miui.enterprise.EXTRA_BACKUP_ID", -1);
                        com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("whatsApp backup failed: ").append(v8_3).toString());
                        this.this$0.handleBackupFailed(v8_3);
                    }
                } else {
                    int v8_4 = p9.getIntExtra("com.miui.enterprise.EXTRA_BACKUP_ID", -1);
                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("whatsApp backup success: ").append(v8_4).toString());
                    this.this$0.handleBackupSuccess(v8_4);
                }
            } else {
                com.yunke.whats4b.NetRequest.getNetRequest().unBind(com.yunke.whats4b.App.c);
            }
        } else {
            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handle beat alive");
            com.yunke.whats4b.WhatsAppService.access$000(this.this$0).sendEmptyMessage(210);
        }
        return;
    }
}
