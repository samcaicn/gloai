package com.yunke.shenlanvoice.reciver;
public class WigetContentProvider extends android.content.ContentProvider {
    public static android.os.Messenger messenger;

    public WigetContentProvider()
    {
        return;
    }

    private void sendRecordStatus(String p2)
    {
        this.sendRecordStatus(p2, 0, 0);
        return;
    }

    private void sendRecordStatus(String p4, String p5, Boolean p6)
    {
        android.content.Intent v0_1 = new android.content.Intent(this.getContext(), com.yunke.shenlanvoice.reciver.VoiceReciver);
        v0_1.setAction("com.yunke.voice.typemine");
        if (!android.text.TextUtils.isEmpty(p5)) {
            v0_1.putExtra("path", p5);
        }
        if (p6 != null) {
            v0_1.putExtra("save", p6);
        }
        v0_1.putExtra("content", p4);
        this.getContext().sendBroadcast(v0_1);
        return;
    }

    public android.os.Bundle call(String p9, String p10, android.os.Bundle p11)
    {
        String v1_0 = new String[1];
        v1_0[0] = new StringBuilder().append("WigetContentProvider call 方法被调用 - method: ").append(p9).append(", arg: ").append(p10).append(", extras: ").append(p11).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v1_0);
        if (p11 == null) {
            String[] v10_24 = new String[1];
            v10_24[0] = new StringBuilder().append("extras 为 null，当前 messenger: ").append(com.yunke.shenlanvoice.reciver.WigetContentProvider.messenger).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v10_24);
        } else {
            String[] v10_25 = new String[1];
            v10_25[0] = new StringBuilder().append("WigetContentProvider call extras: ").append(p11).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v10_25);
            String[] v10_27 = p11.keySet().iterator();
            while (v10_27.hasNext()) {
                String v4_7;
                String v1_7 = ((String) v10_27.next());
                android.content.Context v3_2 = p11.get(v1_7);
                if (v3_2 == null) {
                    v4_7 = "null";
                } else {
                    v4_7 = v3_2.getClass().getSimpleName();
                }
                String[] v5_2 = new String[1];
                v5_2[0] = new StringBuilder().append("WigetContentProvider extras 参数 - key: ").append(v1_7).append(", value: ").append(v3_2).append(", type: ").append(v4_7).toString();
                com.yunke.shenlanvoice.http.YunKeLog.e(v5_2);
            }
            String[] v10_30 = ((android.os.Messenger) p11.getParcelable("extra_key_reception"));
            if (v10_30 == null) {
                String[] v10_31 = new String[1];
                v10_31[0] = new StringBuilder().append("本次调用未找到 Messenger，当前 messenger: ").append(com.yunke.shenlanvoice.reciver.WigetContentProvider.messenger).toString();
                com.yunke.shenlanvoice.http.YunKeLog.e(v10_31);
            } else {
                com.yunke.shenlanvoice.reciver.WigetContentProvider.messenger = v10_30;
                String[] v10_32 = new String[1];
                v10_32[0] = new StringBuilder().append("注册/更新 Messenger 成功 - messenger: ").append(com.yunke.shenlanvoice.reciver.WigetContentProvider.messenger).toString();
                com.yunke.shenlanvoice.http.YunKeLog.e(v10_32);
            }
            String[] v10_33 = new String[1];
            v10_33[0] = new StringBuilder().append("WigetContentProvider VoiceApp.mContext: ").append(com.yunke.shenlanvoice.VoiceApp.mContext).append(", getContext(): ").append(this.getContext()).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v10_33);
        }
        if (!android.text.TextUtils.equals("register_sync_reception", p9)) {
            if (!android.text.TextUtils.equals("start_reception", p9)) {
                if (!android.text.TextUtils.equals("pause_reception", p9)) {
                    if (!android.text.TextUtils.equals("continue_reception", p9)) {
                        if (!android.text.TextUtils.equals("delete_reception", p9)) {
                            if (!android.text.TextUtils.equals("stop_reception", p9)) {
                                String[] v10_14 = new String[1];
                                v10_14[0] = new StringBuilder().append("未知的 method: ").append(p9).toString();
                                com.yunke.shenlanvoice.http.YunKeLog.e(v10_14);
                            } else {
                                com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"处理 stop_reception"}));
                                this.sendRecordStatus("stopVoice");
                            }
                        } else {
                            com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"处理 delete_reception"}));
                            this.sendRecordStatus("deleteVoice");
                        }
                    } else {
                        com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"处理 continue_reception"}));
                        this.sendRecordStatus("continueVoice");
                    }
                } else {
                    com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"处理 pause_reception"}));
                    this.sendRecordStatus("pauseVoice");
                }
            } else {
                com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"处理 start_reception"}));
                String v9_17 = p11.getString("extra_key_record_path");
                String[] v10_18 = Boolean.valueOf(p11.getBoolean("extra_key_no_pop_save"));
                com.yunke.shenlanvoice.http.SPUtils.putSharePreString(com.yunke.shenlanvoice.VoiceApp.mContext, "extra_key_record_path", v9_17);
                com.yunke.shenlanvoice.http.SPUtils.putSharePreBool(com.yunke.shenlanvoice.VoiceApp.mContext, "extra_key_no_pop_save", v10_18.booleanValue());
                this.sendRecordStatus("startLuyin", v9_17, v10_18);
            }
        } else {
            com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"处理 register_sync_reception"}));
            String v9_20 = p11.getString("extra_key_record_path");
            String[] v10_20 = Boolean.valueOf(p11.getBoolean("extra_key_no_pop_save"));
            StringBuilder v11_7 = new String[1];
            v11_7[0] = new StringBuilder().append("WigetContentProvider 准备保存SP - extra_key_record_path: ").append(v9_20).append(", extra_key_no_pop_save: ").append(v10_20).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v11_7);
            com.yunke.shenlanvoice.http.SPUtils.putSharePreString(com.yunke.shenlanvoice.VoiceApp.mContext, "extra_key_record_path", v9_20);
            com.yunke.shenlanvoice.http.SPUtils.putSharePreBool(com.yunke.shenlanvoice.VoiceApp.mContext, "extra_key_no_pop_save", v10_20.booleanValue());
            com.yunke.shenlanvoice.Utils.RecordUtils.checkAndCopyLastRecording(v9_20);
        }
        String v9_22 = new android.os.Bundle();
        v9_22.putBoolean("success", 1);
        return v9_22;
    }

    public int delete(android.net.Uri p1, String p2, String[] p3)
    {
        return 0;
    }

    public String getType(android.net.Uri p1)
    {
        return "";
    }

    public android.net.Uri insert(android.net.Uri p1, android.content.ContentValues p2)
    {
        return 0;
    }

    public boolean onCreate()
    {
        com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"WigetContentProvider onCreate"}));
        return 1;
    }

    public android.database.Cursor query(android.net.Uri p1, String[] p2, String p3, String[] p4, String p5)
    {
        return 0;
    }

    public int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        return 0;
    }
}
