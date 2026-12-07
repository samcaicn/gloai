package com.yunke;
public class HeartBeatReceiver extends android.content.BroadcastReceiver {
    private static final String TAG = "HeartBeatReceiver";
    private static final String TEMP_DIR;

    public static HeartBeatReceiver()
    {
        com.yunke.HeartBeatReceiver.TEMP_DIR = com.google.android.datatransport.runtime.a.j(new StringBuilder(), "/VoiceLive/third_party/");
        return;
    }

    public HeartBeatReceiver()
    {
        return;
    }

    public static synthetic boolean a(java.io.File p0, java.io.File p1, String p2)
    {
        return com.yunke.HeartBeatReceiver.lambda$recoverRecordingFiles$0(p0, p1, p2);
    }

    private static synthetic boolean lambda$recoverRecordingFiles$0(java.io.File p0, java.io.File p1, String p2)
    {
        if ((!p2.endsWith(".mp3")) || (com.yunkelib.third.recorderlib.segment.ClipFileManager.isWritingFile(new java.io.File(p0, p2)))) {
            int v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return v0_1;
    }

    public static void recoverRecordingFiles(android.content.Context p13)
    {
        int v1_0 = 0;
        android.content.SharedPreferences$Editor v13_4 = p13.getSharedPreferences("recording_boot_recovery", 0);
        String v0_6 = v13_4.getString("last_target_dir", 0);
        if (v0_6 != null) {
            int v5_0 = com.yunke.HeartBeatReceiver.TEMP_DIR;
            String v4_1 = new java.io.File(v5_0);
            if ((v4_1.exists()) && (v4_1.isDirectory())) {
                String v4_2 = v4_1.listFiles(new com.yunke.a(v4_1));
                if ((v4_2 != null) && (v4_2.length != 0)) {
                    com.yunkelib.third.recorderlib.segment.ClipFileManager v6_6 = new StringBuilder("recoverRecordingFiles: 发现");
                    v6_6.append(v4_2.length);
                    v6_6.append("个残留录音文件，开始恢复到 ");
                    v6_6.append(v0_6);
                    com.yunkelib.common.utils.YunKeLog.e("HeartBeatReceiver", v6_6.toString());
                    com.yunkelib.third.recorderlib.segment.ClipFileManager v6_9 = new com.yunkelib.third.recorderlib.segment.ClipFileManager(v5_0);
                    int v5_1 = v4_2.length;
                    int v7_3 = 0;
                    int v8 = 0;
                    int v9 = 0;
                    while (v1_0 < v5_1) {
                        String v10_0 = v4_2[v1_0];
                        if (!com.yunkelib.third.recorderlib.segment.ClipFileManager.isActiveFile(v10_0)) {
                            if (v6_9.copyToTarget(v10_0, v0_6) == null) {
                                v8++;
                                StringBuilder v11_3 = new StringBuilder("recoverRecordingFiles: 恢复失败 -> ");
                                v11_3.append(v10_0.getName());
                                com.yunkelib.common.utils.YunKeLog.e("HeartBeatReceiver", v11_3.toString());
                            } else {
                                if (v10_0.exists()) {
                                    v10_0.delete();
                                }
                                v7_3++;
                            }
                        } else {
                            v9++;
                            StringBuilder v11_6 = new StringBuilder("recoverRecordingFiles: 跳过正在录制的文件 -> ");
                            v11_6.append(v10_0.getName());
                            com.yunkelib.common.utils.YunKeLog.e("HeartBeatReceiver", v11_6.toString());
                        }
                        v1_0++;
                    }
                    String v0_4 = androidx.constraintlayout.core.motion.utils.a.t("recoverRecordingFiles: 完成 -> 成功=", v7_3, ", 失败=", v8, ", 跳过=");
                    v0_4.append(v9);
                    com.yunkelib.common.utils.YunKeLog.e("HeartBeatReceiver", v0_4.toString());
                    v13_4.edit().remove("last_target_dir").apply();
                    return;
                } else {
                    com.yunkelib.common.utils.YunKeLog.e("HeartBeatReceiver", "recoverRecordingFiles: 临时目录无残留文件，清理标记");
                    v13_4.edit().remove("last_target_dir").apply();
                    return;
                }
            } else {
                com.yunkelib.common.utils.YunKeLog.e("HeartBeatReceiver", "recoverRecordingFiles: 临时目录不存在，跳过恢复");
                v13_4.edit().remove("last_target_dir").apply();
                return;
            }
        } else {
            com.yunkelib.common.utils.YunKeLog.e("HeartBeatReceiver", "recoverRecordingFiles: 无持久化目标目录，跳过恢复");
            return;
        }
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        boolean v4_1;
        if (p4) {
            v4_1 = p4.getAction();
        } else {
            v4_1 = 0;
        }
        String v0_6 = new StringBuilder("onReceive: action=");
        v0_6.append(v4_1);
        com.yunkelib.common.utils.YunKeLog.e("HeartBeatReceiver", v0_6.toString());
        if ((!"android.intent.action.USER_PRESENT".equals(v4_1)) && (!"android.intent.action.MY_PACKAGE_REPLACED".equals(v4_1))) {
            if ("com.yunke.heart.beat".equals(v4_1)) {
                com.yunke.ThirdPartyRecordingService.resumeIfNeeded(p3);
            }
            return;
        } else {
            com.yunke.ThirdPartyRecordingService.resumeIfNeeded(p3);
            com.yunke.HeartBeatReceiver.recoverRecordingFiles(p3);
            return;
        }
    }
}
