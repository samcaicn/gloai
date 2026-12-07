package com.yunke.oppo.voip;
public class VoipReceiver extends android.content.BroadcastReceiver implements com.yunke.oppo.voip.VoipActionState$VoipActionStackCallback {
    public static final String TAG = "VoIP广播接收器";
    private static long endVoipTime;
    private static long startVoipTime;

    static VoipReceiver()
    {
        return;
    }

    public VoipReceiver()
    {
        com.yunke.oppo.voip.VoipActionState.getInstance().setContext(com.yunke.oppo.voip.MydbApp.getContext(), this);
        com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", "new instance!!!");
        return;
    }

    public void onReceive(android.content.Context p13, android.content.Intent p14)
    {
        com.yunke.oppo.voip.VoipActionState v0_0 = p14.getAction();
        com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", new StringBuilder("action :").append(v0_0).toString());
        if (p14.getExtras() == null) {
            com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", "广播无额外参数");
        } else {
            String v3_18 = p14.getExtras();
            com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", "广播参数详情：");
            String v4_7 = v3_18.keySet().iterator();
            while (v4_7.hasNext()) {
                int v6_1;
                long v5_2 = ((String) v4_7.next());
                int v6_0 = v3_18.get(v5_2);
                long v5_6 = new StringBuilder("  ").append(v5_2).append(" = ").append(v6_0).append(" (类型: ");
                if (v6_0 == 0) {
                    v6_1 = "null";
                } else {
                    v6_1 = v6_0.getClass().getSimpleName();
                }
                com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", v5_6.append(v6_1).append(")").toString());
            }
        }
        v0_0.hashCode();
        if (v0_0.equals("android.media.ACTION_AUDIO_VOIP_CALL_STATE")) {
            com.yunke.oppo.voip.VoipActionState v0_18 = new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/Android/yunke/disableVoip").toString()).exists();
            com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", new StringBuilder("disable voip file exist ").append(v0_18).toString());
            if (v0_18 == null) {
                String v3_35;
                com.yunke.oppo.voip.VoipActionState v0_20 = p14.getIntExtra("VoiceCallPid", 0);
                String v3_34 = p14.getBooleanExtra("VoiceCallState", 0);
                StringBuilder vtmp32 = new StringBuilder("进程ID：").append(v0_20).append("，VoIP状态：");
                if (v3_34 == null) {
                    v3_35 = "结束";
                } else {
                    v3_35 = "开始";
                }
                com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", vtmp32.append(v3_35).toString());
                String v3_40 = new android.os.Bundle();
                v3_40.putInt("voiceCallPid", v0_20);
                try {
                    com.yunke.oppo.voip.VoipActionState v0_23 = p13.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/"), "shouldStartOppoVoip", 0, v3_40);
                } catch (com.yunke.oppo.voip.VoipActionState v0_3) {
                    com.elvishew.xlog.XLog$Log.w("VoIP广播接收器", new StringBuilder("查询企业策略时发生异常：").append(v0_3.getMessage()).toString());
                    com.yunke.oppo.voip.VoipActionState v0_7 = p14.getExtras();
                    if (v0_7 == null) {
                        com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", "voip bundle is null");
                    } else {
                        com.yunke.oppo.voip.VoipActionState v0_9 = v0_7.getString("VoiceCallAllPids");
                        long v10_0 = System.currentTimeMillis();
                        com.yunke.oppo.voip.VoipReceiver.startVoipTime = com.yunke.oppo.voip.SharedPreferenceUtil.getSharedPreferencesLong(p13, 0, "timeInfo", "startVoipTime", 0);
                        com.yunke.oppo.voip.VoipReceiver.endVoipTime = com.yunke.oppo.voip.SharedPreferenceUtil.getSharedPreferencesLong(p13, 0, "timeInfo", "endVoipTime", 0);
                        com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", new StringBuilder("currentTime=").append(v10_0).append(", startVoipTime=").append(com.yunke.oppo.voip.VoipReceiver.startVoipTime).append(", endVoipTime=").append(com.yunke.oppo.voip.VoipReceiver.endVoipTime).toString());
                        if ((android.text.TextUtils.isEmpty(v0_9)) || ("null".equals(v0_9))) {
                            com.yunke.oppo.voip.VoipActionState.getInstance().addVoiceCallState(p13, 0, v10_0);
                        } else {
                            com.yunke.oppo.voip.VoipActionState.getInstance().addVoiceCallState(p13, 1, v10_0);
                        }
                    }
                }
                if (v0_23 == null) {
                } else {
                    String v3_42 = v0_23.getBoolean("result");
                    com.yunke.oppo.voip.VoipActionState v0_1 = v0_23.getString("packageName");
                    if (v3_42 != null) {
                        com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", new StringBuilder().append("voip package name ").append(v0_1).toString());
                        if (android.text.TextUtils.isEmpty(v0_1)) {
                        } else {
                            com.yunke.oppo.voip.SharedPreferenceUtil.saveSharepreferenceString(p13, 0, "voipPackageInfo", "voipPackageName", v0_1);
                        }
                    } else {
                        com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", "企业策略不允许启动VoIP录音");
                        return;
                    }
                }
            }
        } else {
            if (v0_0.equals("android.intent.action.BOOT_COMPLETED")) {
                com.yunke.oppo.voip.VoipActionState v0_15 = new android.content.Intent(p13, com.yunke.oppo.voip.VoipAuthorizeActivity);
                v0_15.setFlags(268435456);
                p13.startActivity(v0_15);
                return;
            }
        }
        return;
    }

    public void onStart(android.content.Context p9, long p10)
    {
        com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", "start voip");
        android.content.Intent v0_2 = new android.content.Intent(p9, com.yunke.oppo.voip.VoipService);
        com.yunke.oppo.voip.SharedPreferenceUtil.saveSharedpreferenceLong(p9, 0, "timeInfo", "startVoipTime", p10);
        v0_2.putExtra("voipState", 1);
        p9.startService(v0_2);
        return;
    }

    public void onStop(android.content.Context p10, long p11)
    {
        android.content.Intent v0_1 = new android.content.Intent(p10, com.yunke.oppo.voip.VoipService);
        com.elvishew.xlog.XLog$Log.d("VoIP广播接收器", "end voip");
        com.yunke.oppo.voip.SharedPreferenceUtil.saveSharedpreferenceLong(p10, 0, "timeInfo", "endVoipTime", p11);
        v0_1.putExtra("voipState", 0);
        p10.startService(v0_1);
        return;
    }
}
