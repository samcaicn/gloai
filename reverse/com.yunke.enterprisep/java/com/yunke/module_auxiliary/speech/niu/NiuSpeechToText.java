package com.yunke.module_auxiliary.speech.niu;
public class NiuSpeechToText implements com.yunke.module_auxiliary.speech.SpeechToText, com.alibaba.idst.nui.INativeNuiCallback {
    private static final String TAG = "SpeechToTextLog";
    private final java.util.concurrent.ArrayBlockingQueue audioQueue;
    private boolean isRecording;
    private com.yunke.module_auxiliary.speech.AudioRecordManger mAudioManger;
    private boolean mInit;
    private com.yunke.module_auxiliary.speech.SpeechTranscriberListener mTranscriberListener;
    private com.alibaba.idst.nui.NativeNui nativeNui;
    private byte[] remainingBuffer;
    private com.yunke.module_auxiliary.bean.SpeechEnum speechStatus;

    public NiuSpeechToText()
    {
        this.mInit = 0;
        this.isRecording = 0;
        this.speechStatus = com.yunke.module_auxiliary.bean.SpeechEnum.STOP;
        this.audioQueue = new java.util.concurrent.ArrayBlockingQueue(1024);
        return;
    }

    private void handleAsrResult(boolean p4, com.alibaba.idst.nui.AsrResult p5)
    {
        String v2_0;
        com.yunke.module_auxiliary.speech.SpeechTranscriberListener v1_6 = new StringBuilder("识别结果:isFinish=");
        v1_6.append(p4);
        v1_6.append("      asrResult=");
        if (p5 == null) {
            v2_0 = "null";
        } else {
            v2_0 = p5.toString();
        }
        v1_6.append(v2_0);
        com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v1_6.toString());
        if ((p5 != null) && (p5.asrResult != null)) {
            try {
                String v5_3 = new org.json.JSONObject(p5.asrResult).optJSONObject("payload");
            } catch (String v4_2) {
                com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "解析ASR结果失败");
                v4_2.printStackTrace();
            }
            if (v5_3 != null) {
                String v5_4 = v5_3.optString("result");
                if ((v5_4 != null) && (!v5_4.isEmpty())) {
                    com.yunke.module_auxiliary.speech.SpeechTranscriberListener v1_8 = this.mTranscriberListener;
                    if (v1_8 != null) {
                        v1_8.onTranscriberResult(v5_4, p4);
                        com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "识别结果: ".concat(v5_4));
                    }
                }
            } else {
                return;
            }
        }
        return;
    }

    private int readAudioDataForXiaomi(byte[] p10, int p11)
    {
        if (this.mAudioManger != null) {
            int v2 = 0;
            Thread v3_0 = 0;
            int v4_0 = 0;
            while ((v2 < p11) && (v3_0 < 10)) {
                long v6_0 = (p11 - v2);
                byte[] v7 = new byte[v6_0];
                int v8_1 = this.mAudioManger.read(v7, v6_0);
                if (v8_1 >= 0) {
                    if (v8_1 != 0) {
                        System.arraycopy(v7, 0, p10, v4_0, v8_1);
                        v2 += v8_1;
                        v4_0 += v8_1;
                        if (v8_1 >= v6_0) {
                            v3_0 = 0;
                        } else {
                            try {
                                Thread.sleep(5);
                                v3_0 = 1;
                            } catch (InterruptedException) {
                                Thread.currentThread().interrupt();
                                break;
                            }
                        }
                    } else {
                        v3_0++;
                        try {
                            Thread.sleep(10);
                        } catch (InterruptedException) {
                            Thread.currentThread().interrupt();
                            break;
                        }
                    }
                } else {
                    Thread v3_4 = new StringBuilder("读取音频数据失败，已读取: ");
                    v3_4.append(v2);
                    v3_4.append(", 需要: ");
                    v3_4.append(p11);
                    com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v3_4.toString());
                    break;
                }
            }
            if (v2 >= p11) {
                return v2;
            } else {
                com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", androidx.constraintlayout.core.motion.utils.a.j("音频数据不足，已读取: ", v2, ", 需要: ", p11, ", 用静音数据填充"));
                while (v2 < p11) {
                    p10[v2] = 0;
                    v2++;
                }
                return p11;
            }
        } else {
            com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "AudioRecordManger 未初始化");
            return -1;
        }
    }

    private int readAudioDataFromQueue(byte[] p13, int p14)
    {
        String v3_2;
        byte[] v0_2;
        com.yunke.module_auxiliary.speech.niu.NiuSpeechToText v4;
        int v2_4;
        byte[] v0_0 = this.remainingBuffer;
        int v1 = 0;
        if ((v0_0 == null) || (v0_0.length <= 0)) {
            v4 = this;
            v0_2 = 0;
            v2_4 = 0;
            v3_2 = 0;
        } else {
            byte[] v0_1 = Math.min(v0_0.length, p14);
            System.arraycopy(this.remainingBuffer, 0, p13, 0, v0_1);
            int v2_1 = this.remainingBuffer;
            if (v2_1.length <= p14) {
                this.remainingBuffer = 0;
            } else {
                this.remainingBuffer = java.util.Arrays.copyOfRange(v2_1, p14, v2_1.length);
            }
            v4 = this;
            v3_2 = v0_1;
            v2_4 = 0;
            v1 = v3_2;
            v0_2 = v2_4;
        }
        while ((v1 < p14) && (v0_2 < 20)) {
            try {
                byte[] v8_2 = ((byte[]) v4.audioQueue.poll(50, java.util.concurrent.TimeUnit.MILLISECONDS));
            } catch (InterruptedException) {
                Thread.currentThread().interrupt();
                com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "队列读取被中断");
                break;
            }
            if (v8_2 != null) {
                byte[] v0_5 = (p14 - v1);
                int v5_2 = Math.min(v8_2.length, v0_5);
                System.arraycopy(v8_2, v2_4, p13, v3_2, v5_2);
                v1 += v5_2;
                v3_2 += v5_2;
                if (v8_2.length > v0_5) {
                    v4.remainingBuffer = java.util.Arrays.copyOfRange(v8_2, v5_2, v8_2.length);
                }
            } else {
                v0_2++;
                if (v0_2 >= 20) {
                    byte[] v0_9 = new StringBuilder("队列数据不足，已读取: ");
                    v0_9.append(v1);
                    v0_9.append(", 需要: ");
                    v0_9.append(p14);
                    com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v0_9.toString());
                    break;
                }
            }
        }
        if (v1 >= p14) {
            return v1;
        } else {
            com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", androidx.constraintlayout.core.motion.utils.a.j("队列音频数据不足，已读取: ", v1, ", 需要: ", p14, ", 用静音数据填充"));
            while (v1 < p14) {
                p13[v1] = v2_4;
                v1++;
            }
            return p14;
        }
    }

    private void tipsMessage(String p3)
    {
        com.yunke.module_auxiliary.speech.SpeechTranscriberListener v0 = this.mTranscriberListener;
        if (v0 != null) {
            v0.onErrorResult(com.yunke.module_auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, p3);
        }
        return;
    }

    public void destroy()
    {
        try {
            this.stopListening();
            int v0_0 = this.nativeNui;
        } catch (int v0_2) {
            String v1_2 = new StringBuilder("nativeNui destroy()   异常 ");
            v1_2.append(v0_2.getMessage());
            com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v1_2.toString());
            v0_2.printStackTrace();
            return;
        }
        if (v0_0 == 0) {
            return;
        } else {
            v0_0.release();
            this.nativeNui = 0;
            return;
        }
    }

    public void init(android.content.Context p15, String p16, int p17)
    {
        com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "阿里引擎 NiuSpeechToText()");
        try {
            this.nativeNui = new com.alibaba.idst.nui.NativeNui();
        } catch (String v0_3) {
            StringBuilder v2_1 = new StringBuilder("语音识别初始化失败, 异常=");
            v2_1.append(v0_3.getMessage());
            com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v2_1.toString());
            v0_3.printStackTrace();
            this.tipsMessage(androidx.work.impl.f.j(v0_3, new StringBuilder("语音识别初始化失败, 异常=")));
            return;
        }
        if (com.yunke.module_auxiliary.util.AppUtil.getPhoneType() == com.yunke.module_auxiliary.bean.PhoneBrandEnum.XIAOMI) {
            com.yunke.module_auxiliary.speech.AudioRecordManger v8_1 = new com.yunke.module_auxiliary.speech.AudioRecordManger();
            this.mAudioManger = v8_1;
            v8_1.initAudio(0, p17, 16000, 16, 2);
        }
        com.alibaba.idst.nui.NativeNui v5_2 = com.alibaba.idst.nui.NativeNui.GetInstance().GetVersion();
        int v7_2 = new StringBuilder("current sdk version: ");
        v7_2.append(v5_2);
        com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v7_2.toString());
        if (com.alibaba.idst.nui.CommonUtils.copyAssetsData(p15)) {
            StringBuilder v4_3 = com.alibaba.idst.nui.CommonUtils.getModelPath(p15);
            com.alibaba.idst.nui.NativeNui v5_4 = new StringBuilder("使用工作路径 ");
            v5_4.append(v4_3);
            com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v5_4.toString());
            Integer v3_4 = new StringBuilder();
            v3_4.append(p15.getExternalCacheDir().getAbsolutePath());
            v3_4.append("/debug_");
            v3_4.append(System.currentTimeMillis());
            int v7_5 = 1;
            Integer v3_8 = Integer.valueOf(this.nativeNui.initialize(this, com.yunke.module_auxiliary.speech.niu.NiuParams.initParams(p16, v4_3, v3_4.toString()), com.alibaba.idst.nui.Constants$LogLevel.LOG_LEVEL_VERBOSE, 1));
            StringBuilder v4_7 = new StringBuilder("阿里ASR在线转文字SDK初始化返回 ");
            v4_7.append(v3_8);
            com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v4_7.toString());
            if ((v3_8 == null) || (v3_8.intValue() != 0)) {
                v7_5 = 0;
            } else {
            }
            this.mInit = v7_5;
            if (v7_5 == 0) {
                StringBuilder v2_9 = new StringBuilder("语音识别初始化失败, 返回码: ");
                v2_9.append(v3_8);
                com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v2_9.toString());
                StringBuilder v2_12 = new StringBuilder("语音识别初始化失败, 返回码: ");
                v2_12.append(v3_8);
                this.tipsMessage(v2_12.toString());
                return;
            } else {
                this.nativeNui.setParams(com.yunke.module_auxiliary.speech.niu.NiuParams.getParams());
                com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "语音识别 SDK 初始化成功");
                return;
            }
        } else {
            com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "复制资产数据失败");
            this.tipsMessage("语音识别初始化失败");
            return;
        }
    }

    public void onNuiAudioRMSChanged(float p1)
    {
        return;
    }

    public void onNuiAudioStateChanged(com.alibaba.idst.nui.Constants$AudioState p3)
    {
        if (p3 != null) {
            com.yunke.module_auxiliary.speech.AudioRecordManger v3_7 = com.yunke.module_auxiliary.speech.niu.NiuSpeechToText$1.$SwitchMap$com$alibaba$idst$nui$Constants$AudioState[p3.ordinal()];
            if (v3_7 == 1) {
                com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "启动音频录音器");
                com.yunke.module_auxiliary.speech.AudioRecordManger v3_1 = this.mAudioManger;
                if (v3_1 != null) {
                    v3_1.startRecord();
                }
            } else {
                if (v3_7 == 2) {
                    com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "关闭音频录音器");
                    com.yunke.module_auxiliary.speech.AudioRecordManger v3_3 = this.mAudioManger;
                    if (v3_3 != null) {
                        v3_3.releaseRecord();
                    }
                } else {
                    if (v3_7 == 3) {
                        com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "暂停音频录音器");
                        com.yunke.module_auxiliary.speech.AudioRecordManger v3_5 = this.mAudioManger;
                        if (v3_5 != null) {
                            v3_5.stopRecord();
                        }
                    }
                }
            }
            return;
        } else {
            return;
        }
    }

    public void onNuiEventCallback(com.alibaba.idst.nui.Constants$NuiEvent p3, int p4, int p5, com.alibaba.idst.nui.KwsResult p6, com.alibaba.idst.nui.AsrResult p7)
    {
        String v6_1;
        String v5_0 = "null";
        if (p6 == null) {
            v6_1 = "null";
        } else {
            v6_1 = p6.kws;
        }
        if (p7 != null) {
            v5_0 = p7.asrResult;
        }
        StringBuilder v0_1 = new StringBuilder("onNuiEventCallback，ASR回调信息 event=");
        v0_1.append(p3);
        v0_1.append(", resultCode=");
        v0_1.append(p4);
        v0_1.append(", kwsResult= ");
        v0_1.append(v6_1);
        v0_1.append(", asrResult=");
        v0_1.append(v5_0);
        com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v0_1.toString());
        if (p3 != null) {
            String v3_2 = com.yunke.module_auxiliary.speech.niu.NiuSpeechToText$1.$SwitchMap$com$alibaba$idst$nui$Constants$NuiEvent[p3.ordinal()];
            if (v3_2 != 1) {
                if (v3_2 == 2) {
                    this.handleAsrResult(1, p7);
                } else {
                    if (v3_2 == 3) {
                        this.handleAsrResult(0, p7);
                    } else {
                        String v6_3 = "未知错误";
                        if (v3_2 == 4) {
                            if (this.mTranscriberListener != null) {
                                if (p7 != null) {
                                    String v3_6 = new StringBuilder();
                                    v3_6.append(p7.resultCode);
                                    v3_6.append(":");
                                    v3_6.append(p7.asrResult);
                                    v6_3 = v3_6.toString();
                                }
                                this.mTranscriberListener.onErrorResult(com.yunke.module_auxiliary.bean.CodeEnum.ASR_TOKEN_ERROR, v6_3);
                            }
                        } else {
                            if (v3_2 == 5) {
                                if (p7 != null) {
                                    v6_3 = p7.asrResult;
                                }
                                String v3_9 = new StringBuilder("ASR报错啦!! 超2s未传入音频EVENT_MIC_ERROR = ");
                                v3_9.append(v6_3);
                                com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v3_9.toString());
                            } else {
                                String v3_11;
                                if (p7 == null) {
                                    v3_11 = "无结果";
                                } else {
                                    v3_11 = p7.asrResult;
                                }
                                StringBuilder v4_15 = new StringBuilder("onNuiEventCallback asrResult= ");
                                v4_15.append(v3_11);
                                com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v4_15.toString());
                            }
                        }
                    }
                }
            }
            return;
        } else {
            return;
        }
    }

    public int onNuiNeedAudioData(byte[] p3, int p4)
    {
        if (com.yunke.module_auxiliary.util.AppUtil.getPhoneType() != com.yunke.module_auxiliary.bean.PhoneBrandEnum.XIAOMI) {
            return this.readAudioDataFromQueue(p3, p4);
        } else {
            return this.readAudioDataForXiaomi(p3, p4);
        }
    }

    public void onNuiVprEventCallback(com.alibaba.idst.nui.Constants$NuiVprEvent p1)
    {
        return;
    }

    public void produceAudio(byte[] p6)
    {
        if (p6 != null) {
            try {
                if (!this.audioQueue.offer(java.util.Arrays.copyOf(p6, p6.length), 100, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                    com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "音频队列已满，丢弃部分数据");
                }
            } catch (InterruptedException) {
                Thread.currentThread().interrupt();
                com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "音频数据入队被中断");
            }
            return;
        } else {
            return;
        }
    }

    public void setSpeechListener(com.yunke.module_auxiliary.speech.SpeechTranscriberListener p1)
    {
        this.mTranscriberListener = p1;
        return;
    }

    public void startListening()
    {
        String v2_6 = new StringBuilder("开始语音识别 startSpeech   mInit=");
        v2_6.append(this.mInit);
        com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v2_6.toString());
        if (this.mInit) {
            try {
                if (!this.isRecording) {
                    String v2_5 = Integer.valueOf(this.nativeNui.startDialog(com.alibaba.idst.nui.Constants$VadMode.TYPE_P2T, com.yunke.module_auxiliary.speech.niu.NiuParams.genDialogParams()));
                    int v4_2 = new StringBuilder("开始语音识别 startDialog  result=");
                    v4_2.append(v2_5);
                    com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v4_2.toString());
                    if ((v2_5 == null) || (v2_5.intValue() != 240011)) {
                        if (v2_5 == null) {
                            com.yunke.module_auxiliary.bean.CodeEnum v1_5 = new StringBuilder("语音识别启动失败, 返回码: ");
                            v1_5.append(v2_5);
                            this.tipsMessage(v1_5.toString());
                        } else {
                            if (v2_5.intValue() == 0) {
                                this.speechStatus = com.yunke.module_auxiliary.bean.SpeechEnum.START;
                            } else {
                            }
                        }
                        this.isRecording = 1;
                    } else {
                        com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "需要重新初始化  SDK ");
                        int v0_5 = this.mTranscriberListener;
                        if (v0_5 != 0) {
                            v0_5.onErrorResult(com.yunke.module_auxiliary.bean.CodeEnum.INITIALIZATION_FAILED, "");
                        }
                        return;
                    }
                }
            } catch (int v0_6) {
                com.yunke.module_auxiliary.bean.CodeEnum v1_8 = new StringBuilder("startListening, 异常=");
                v1_8.append(v0_6.getMessage());
                com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v1_8.toString());
                v0_6.printStackTrace();
                this.tipsMessage(androidx.work.impl.f.j(v0_6, new StringBuilder("启动语音识别异常=")));
            }
            return;
        } else {
            com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "SDK未初始化");
            this.tipsMessage("语音识别SDK未初始化");
            return;
        }
    }

    public void stopListening()
    {
        com.yunke.module_auxiliary.speech.AudioRecordManger v0_6 = new StringBuilder("停止语音识别 stopSpeech   mInit=");
        v0_6.append(this.mInit);
        com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v0_6.toString());
        this.audioQueue.clear();
        this.remainingBuffer = 0;
        if (this.mInit) {
            try {
                if (!this.isRecording) {
                    com.yunke.module_auxiliary.speech.AudioRecordManger v0_8 = this.mAudioManger;
                    if (v0_8 != null) {
                        v0_8.releaseRecord();
                    }
                } else {
                    this.nativeNui.stopDialog();
                    this.speechStatus = com.yunke.module_auxiliary.bean.SpeechEnum.STOP;
                    this.isRecording = 0;
                }
            } catch (com.yunke.module_auxiliary.speech.AudioRecordManger v0_9) {
                String v2_1 = new StringBuilder("stopListening, 异常=");
                v2_1.append(v0_9.getMessage());
                com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", v2_1.toString());
                v0_9.printStackTrace();
            }
            return;
        } else {
            com.yunke.module_auxiliary.util.LogUtil.w("SpeechToTextLog", "SDK未初始化");
            return;
        }
    }
}
