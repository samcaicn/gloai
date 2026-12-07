package com.yunke.auxiliary.speech.niu;
public class NiuSpeechToText implements com.yunke.auxiliary.speech.SpeechToText, com.alibaba.idst.nui.INativeNuiCallback {
    private static final String TAG = "SpeechToTextLog";
    private final java.util.concurrent.ArrayBlockingQueue audioQueue;
    private boolean isRecording;
    private com.yunke.auxiliary.speech.AudioRecordManger mAudioManger;
    private boolean mInit;
    private com.yunke.auxiliary.speech.SpeechTranscriberListener mTranscriberListener;
    private com.alibaba.idst.nui.NativeNui nativeNui;
    private byte[] remainingBuffer;
    private com.yunke.auxiliary.bean.SpeechEnum speechStatus;

    public NiuSpeechToText()
    {
        this.mInit = 0;
        this.isRecording = 0;
        this.speechStatus = com.yunke.auxiliary.bean.SpeechEnum.STOP;
        this.audioQueue = new java.util.concurrent.ArrayBlockingQueue(1024);
        return;
    }

    private void handleAsrResult(boolean p4, com.alibaba.idst.nui.AsrResult p5)
    {
        String v2_0;
        com.yunke.auxiliary.speech.SpeechTranscriberListener v1_11 = new StringBuilder("识别结果:isFinish=").append(p4).append("      asrResult=");
        if (p5 == null) {
            v2_0 = "null";
        } else {
            v2_0 = p5.toString();
        }
        com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", v1_11.append(v2_0).toString());
        if ((p5 != null) && (p5.asrResult != null)) {
            try {
                String v5_3 = new org.json.JSONObject(p5.asrResult).optJSONObject("payload");
            } catch (String v4_5) {
                com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "解析ASR结果失败");
                v4_5.printStackTrace();
            }
            if (v5_3 != null) {
                String v5_4 = v5_3.optString("result");
                if ((v5_4 != null) && (!v5_4.isEmpty())) {
                    com.yunke.auxiliary.speech.SpeechTranscriberListener v1_9 = this.mTranscriberListener;
                    if (v1_9 != null) {
                        v1_9.onTranscriberResult(v5_4, p4);
                        com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("识别结果: ").append(v5_4).toString());
                        return;
                    }
                }
            } else {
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
                    com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("读取音频数据失败，已读取: ").append(v2).append(", 需要: ").append(p11).toString());
                    break;
                }
            }
            if (v2 >= p11) {
                return v2;
            } else {
                com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("音频数据不足，已读取: ").append(v2).append(", 需要: ").append(p11).append(", 用静音数据填充").toString());
                while (v2 < p11) {
                    p10[v2] = 0;
                    v2++;
                }
                return p11;
            }
        } else {
            com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "AudioRecordManger 未初始化");
            return -1;
        }
    }

    private int readAudioDataFromQueue(byte[] p12, int p13)
    {
        int v0_1;
        String v2_4;
        byte[] v3_2;
        int v0_0 = this.remainingBuffer;
        if ((v0_0 == 0) || (v0_0.length <= 0)) {
            v0_1 = 0;
            v2_4 = 0;
            v3_2 = 0;
        } else {
            v0_1 = Math.min(v0_0.length, p13);
            System.arraycopy(this.remainingBuffer, 0, p12, 0, v0_1);
            String v2_1 = this.remainingBuffer;
            if (v2_1.length <= p13) {
                this.remainingBuffer = 0;
            } else {
                this.remainingBuffer = java.util.Arrays.copyOfRange(v2_1, p13, v2_1.length);
            }
            v2_4 = v0_1;
            v3_2 = 0;
        }
        while ((v0_1 < p13) && (v3_2 < 20)) {
            try {
                byte[] v7_2 = ((byte[]) this.audioQueue.poll(50, java.util.concurrent.TimeUnit.MILLISECONDS));
            } catch (InterruptedException) {
                Thread.currentThread().interrupt();
                com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "队列读取被中断");
                break;
            }
            if (v7_2 != null) {
                byte[] v3_3 = (p13 - v0_1);
                int v4_2 = Math.min(v7_2.length, v3_3);
                System.arraycopy(v7_2, 0, p12, v2_4, v4_2);
                v0_1 += v4_2;
                v2_4 += v4_2;
                if (v7_2.length > v3_3) {
                    this.remainingBuffer = java.util.Arrays.copyOfRange(v7_2, v4_2, v7_2.length);
                }
            } else {
                v3_2++;
                if (v3_2 >= 20) {
                    com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("队列数据不足，已读取: ").append(v0_1).append(", 需要: ").append(p13).toString());
                    break;
                }
            }
        }
        if (v0_1 >= p13) {
            return v0_1;
        } else {
            com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("队列音频数据不足，已读取: ").append(v0_1).append(", 需要: ").append(p13).append(", 用静音数据填充").toString());
            while (v0_1 < p13) {
                p12[v0_1] = 0;
                v0_1++;
            }
            return p13;
        }
    }

    private void tipsMessage(String p3)
    {
        com.yunke.auxiliary.speech.SpeechTranscriberListener v0 = this.mTranscriberListener;
        if (v0 != null) {
            v0.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_FAIL_TO_START, p3);
        }
        return;
    }

    public void destroy()
    {
        try {
            this.stopListening();
            int v0_0 = this.nativeNui;
        } catch (int v0_2) {
            com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("nativeNui destroy()   异常 ").append(v0_2.getMessage()).toString());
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

    public void init(android.content.Context p14, String p15, int p16)
    {
        com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "阿里引擎 NiuSpeechToText()");
        try {
            this.nativeNui = new com.alibaba.idst.nui.NativeNui();
        } catch (String v0_1) {
            String v14_5 = v0_1;
            com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("语音识别初始化失败, 异常=").append(v14_5.getMessage()).toString());
            v14_5.printStackTrace();
            this.tipsMessage(new StringBuilder("语音识别初始化失败, 异常=").append(v14_5.getMessage()).toString());
            return;
        }
        if (com.yunke.auxiliary.util.AppUtil.getPhoneType() == com.yunke.auxiliary.bean.PhoneBrandEnum.XIAOMI) {
            com.yunke.auxiliary.speech.AudioRecordManger v7_1 = new com.yunke.auxiliary.speech.AudioRecordManger();
            this.mAudioManger = v7_1;
            v7_1.initAudio(0, p16, 16000, 12, 2);
        }
        com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("current sdk version: ").append(com.alibaba.idst.nui.NativeNui.GetInstance().GetVersion()).toString());
        if (com.alibaba.idst.nui.CommonUtils.copyAssetsData(p14)) {
            int v3_4 = com.alibaba.idst.nui.CommonUtils.getModelPath(p14);
            com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("使用工作路径 ").append(v3_4).toString());
            int v3_5 = 1;
            String v14_17 = Integer.valueOf(this.nativeNui.initialize(this, com.yunke.auxiliary.speech.niu.NiuParams.initParams(p15, v3_4, new StringBuilder().append(p14.getExternalCacheDir().getAbsolutePath()).append("/debug_").append(System.currentTimeMillis()).toString()), com.alibaba.idst.nui.Constants$LogLevel.LOG_LEVEL_VERBOSE, 1));
            com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("阿里ASR在线转文字SDK初始化返回 ").append(v14_17).toString());
            if ((v14_17 == null) || (v14_17.intValue() != 0)) {
                v3_5 = 0;
            } else {
            }
            this.mInit = v3_5;
            if (v3_5 == 0) {
                com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("语音识别初始化失败, 返回码: ").append(v14_17).toString());
                this.tipsMessage(new StringBuilder("语音识别初始化失败, 返回码: ").append(v14_17).toString());
                return;
            } else {
                this.nativeNui.setParams(com.yunke.auxiliary.speech.niu.NiuParams.getParams());
                com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "语音识别 SDK 初始化成功");
                return;
            }
        } else {
            com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "复制资产数据失败");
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
            com.yunke.auxiliary.speech.AudioRecordManger v3_7 = com.yunke.auxiliary.speech.niu.NiuSpeechToText$1.$SwitchMap$com$alibaba$idst$nui$Constants$AudioState[p3.ordinal()];
            if (v3_7 == 1) {
                com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "启动音频录音器");
                com.yunke.auxiliary.speech.AudioRecordManger v3_1 = this.mAudioManger;
                if (v3_1 != null) {
                    v3_1.startRecord();
                }
            } else {
                if (v3_7 == 2) {
                    com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "关闭音频录音器");
                    com.yunke.auxiliary.speech.AudioRecordManger v3_3 = this.mAudioManger;
                    if (v3_3 != null) {
                        v3_3.releaseRecord();
                        return;
                    }
                } else {
                    if (v3_7 == 3) {
                        com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "暂停音频录音器");
                        com.yunke.auxiliary.speech.AudioRecordManger v3_5 = this.mAudioManger;
                        if (v3_5 != null) {
                            v3_5.stopRecord();
                            return;
                        }
                    }
                }
            }
        }
        return;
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
        com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("onNuiEventCallback，ASR回调信息 event=").append(p3).append(", resultCode=").append(p4).append(", kwsResult= ").append(v6_1).append(", asrResult=").append(v5_0).toString());
        if (p3 != null) {
            String v3_2 = com.yunke.auxiliary.speech.niu.NiuSpeechToText$1.$SwitchMap$com$alibaba$idst$nui$Constants$NuiEvent[p3.ordinal()];
            if (v3_2 != 1) {
                if (v3_2 == 2) {
                    this.handleAsrResult(1, p7);
                } else {
                    if (v3_2 == 3) {
                        this.handleAsrResult(0, p7);
                        return;
                    } else {
                        String v6_4 = "未知错误";
                        if (v3_2 == 4) {
                            if (this.mTranscriberListener != null) {
                                if (p7 != null) {
                                    v6_4 = new StringBuilder().append(p7.resultCode).append(":").append(p7.asrResult).toString();
                                }
                                this.mTranscriberListener.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.ASR_TOKEN_ERROR, v6_4);
                                return;
                            }
                        } else {
                            if (v3_2 == 5) {
                                if (p7 != null) {
                                    v6_4 = p7.asrResult;
                                }
                                com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("ASR报错啦!! 超2s未传入音频EVENT_MIC_ERROR = ").append(v6_4).toString());
                                return;
                            } else {
                                String v3_15;
                                if (p7 == null) {
                                    v3_15 = "无结果";
                                } else {
                                    v3_15 = p7.asrResult;
                                }
                                com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("onNuiEventCallback asrResult= ").append(v3_15).toString());
                                return;
                            }
                        }
                    }
                }
            }
        }
        return;
    }

    public int onNuiNeedAudioData(byte[] p3, int p4)
    {
        if (com.yunke.auxiliary.util.AppUtil.getPhoneType() != com.yunke.auxiliary.bean.PhoneBrandEnum.XIAOMI) {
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
        try {
            if ((p6 != null) && (!this.audioQueue.offer(java.util.Arrays.copyOf(p6, p6.length), 100, java.util.concurrent.TimeUnit.MILLISECONDS))) {
                com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "音频队列已满，丢弃部分数据");
                return;
            }
        } catch (InterruptedException) {
            Thread.currentThread().interrupt();
            com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "音频数据入队被中断");
        }
        return;
    }

    public void setSpeechListener(com.yunke.auxiliary.speech.SpeechTranscriberListener p1)
    {
        this.mTranscriberListener = p1;
        return;
    }

    public void startListening()
    {
        com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("开始语音识别 startSpeech   mInit=").append(this.mInit).toString());
        if (this.mInit) {
            try {
                if (!this.isRecording) {
                    String v2_5 = Integer.valueOf(this.nativeNui.startDialog(com.alibaba.idst.nui.Constants$VadMode.TYPE_P2T, com.yunke.auxiliary.speech.niu.NiuParams.genDialogParams()));
                    com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("开始语音识别 startDialog  result=").append(v2_5).toString());
                    if ((v2_5 == null) || (v2_5.intValue() != 240011)) {
                        if (v2_5 == null) {
                            this.tipsMessage(new StringBuilder("语音识别启动失败, 返回码: ").append(v2_5).toString());
                        } else {
                            if (v2_5.intValue() == 0) {
                                this.speechStatus = com.yunke.auxiliary.bean.SpeechEnum.START;
                            } else {
                            }
                        }
                        this.isRecording = 1;
                        return;
                    } else {
                        com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "需要重新初始化  SDK ");
                        int v0_6 = this.mTranscriberListener;
                        if (v0_6 != 0) {
                            v0_6.onErrorResult(com.yunke.auxiliary.bean.CodeEnum.INITIALIZATION_FAILED, "");
                            return;
                        }
                    }
                }
            } catch (int v0_7) {
                com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("startListening, 异常=").append(v0_7.getMessage()).toString());
                v0_7.printStackTrace();
                this.tipsMessage(new StringBuilder("启动语音识别异常=").append(v0_7.getMessage()).toString());
            }
            return;
        } else {
            com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "SDK未初始化");
            this.tipsMessage("语音识别SDK未初始化");
            return;
        }
    }

    public void stopListening()
    {
        com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("停止语音识别 stopSpeech   mInit=").append(this.mInit).toString());
        this.audioQueue.clear();
        this.remainingBuffer = 0;
        if (this.mInit) {
            try {
                if (!this.isRecording) {
                    com.yunke.auxiliary.speech.AudioRecordManger v0_9 = this.mAudioManger;
                    if (v0_9 != null) {
                        v0_9.releaseRecord();
                        return;
                    }
                } else {
                    this.nativeNui.stopDialog();
                    this.speechStatus = com.yunke.auxiliary.bean.SpeechEnum.STOP;
                    this.isRecording = 0;
                }
            } catch (com.yunke.auxiliary.speech.AudioRecordManger v0_10) {
                com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", new StringBuilder("stopListening, 异常=").append(v0_10.getMessage()).toString());
                v0_10.printStackTrace();
            }
            return;
        } else {
            com.yunke.auxiliary.util.LogUtil.w("SpeechToTextLog", "SDK未初始化");
            return;
        }
    }
}
