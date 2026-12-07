package com.yunke.auxiliary.speech.niu;
public final class NiuLocalFileToText implements com.alibaba.idst.nui.INativeFileTransCallback {
    private final int MAX_TASKS;
    private final String TAG;
    private com.yunke.auxiliary.speech.SpeechTranscriberListener mListener;
    private com.alibaba.idst.nui.NativeNui nativeNui;
    private java.util.ArrayList task_list;

    public NiuLocalFileToText()
    {
        this.TAG = "NiuLocalFileToText";
        this.task_list = new java.util.ArrayList();
        this.MAX_TASKS = 1;
        return;
    }

    public final void init(android.content.Context p5, String p6)
    {
        com.alibaba.idst.nui.NativeNui v5_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "token");
        this.nativeNui = new com.alibaba.idst.nui.NativeNui();
        com.alibaba.idst.nui.NativeNui v5_15 = p5.getExternalCacheDir();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_15);
        com.alibaba.idst.nui.NativeNui v5_5 = new StringBuilder().append(v5_15.getAbsolutePath()).append("/debug_").append(System.currentTimeMillis()).toString();
        com.yunke.auxiliary.speech.niu.Utils.createDir(v5_5);
        String v0_3 = this.nativeNui;
        int v1 = 1;
        if (v0_3 == null) {
            v5_6 = 0;
        } else {
            v5_6 = Integer.valueOf(v0_3.initialize(((com.alibaba.idst.nui.INativeFileTransCallback) this), com.yunke.auxiliary.speech.niu.NiuParams.INSTANCE.initLocalParams(p6, v5_5), com.alibaba.idst.nui.Constants$LogLevel.LOG_LEVEL_VERBOSE, 1));
        }
        if ((v5_6 == null) || (v5_6.intValue() != 0)) {
            v1 = 0;
        }
        android.util.Log.i(this.TAG, new StringBuilder("阿里ASR本地文件转文字SDK初始化返回 ret=").append(v1).toString());
        com.alibaba.idst.nui.NativeNui v5_14 = this.nativeNui;
        if (v5_14 != null) {
            v5_14.setParams(com.yunke.auxiliary.speech.niu.NiuParams.INSTANCE.localConfigParams());
        }
        return;
    }

    public void onFileTransEventCallback(com.alibaba.idst.nui.Constants$NuiEvent p2, int p3, int p4, com.alibaba.idst.nui.AsrResult p5, String p6)
    {
        String v0 = 0;
        if (p2 != com.alibaba.idst.nui.Constants$NuiEvent.EVENT_FILE_TRANS_RESULT) {
            if (p2 == com.alibaba.idst.nui.Constants$NuiEvent.EVENT_ASR_ERROR) {
                android.util.Log.i(this.TAG, new StringBuilder("EVENT_ASR_ERROR: ").append(p3).append("        ").append(p6).toString());
                String v2_1 = this.mListener;
                if (v2_1 != null) {
                    com.yunke.auxiliary.speech.SpeechTranscriberListener$DefaultImpls.onErrorResult$default(v2_1, com.yunke.auxiliary.bean.CodeEnum.ASR_TOKEN_ERROR, 0, 2, 0);
                }
            }
        } else {
            java.util.Iterator v3_6;
            if (p5 == null) {
                v3_6 = 0;
            } else {
                v3_6 = p5.asrResult;
            }
            android.util.Log.i(this.TAG, new StringBuilder("EVENT_FILE_TRANS_RESULT:  ").append(v3_6).toString());
            String v2_4 = new StringBuilder();
            if (p5 != null) {
                v0 = p5.asrResult;
            }
            java.util.Iterator v3_11 = ((com.yunke.auxiliary.bean.ConvertTexBean) com.alibaba.fastjson.JSON.parseObject(v0, com.yunke.auxiliary.bean.ConvertTexBean));
            if (v3_11 != null) {
                java.util.Iterator v3_12 = v3_11.getFlash_result();
                if (v3_12 != null) {
                    java.util.Iterator v3_13 = v3_12.getSentences();
                    if (v3_13 != null) {
                        java.util.Iterator v3_14 = ((Iterable) v3_13);
                        java.util.List v4_8 = ((java.util.Collection) new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v3_14, 10)));
                        java.util.Iterator v3_15 = v3_14.iterator();
                        while (v3_15.hasNext()) {
                            StringBuilder v5_7 = ((com.yunke.auxiliary.bean.TextBean) v3_15.next()).getText();
                            if (v5_7 == null) {
                                v5_7 = "";
                            }
                            v4_8.add(v2_4.append(v5_7));
                        }
                    }
                }
            }
            java.util.Iterator v3_16 = this.mListener;
            if (v3_16 != null) {
                String v2_6 = v2_4.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "toString(...)");
                v3_16.onTranscriberResult(v2_6, 1);
                return;
            }
        }
        return;
    }

    public final void setListener(com.yunke.auxiliary.speech.SpeechTranscriberListener p1)
    {
        this.mListener = p1;
        return;
    }

    public final com.yunke.auxiliary.speech.niu.NiuLocalFileToText startTranscriber(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "path");
        try {
            int v2_1 = this.task_list;
        } catch (kotlin.Unit v9_1) {
            throw v9_1;
        }
        if (v2_1 != 0) {
            v2_1.clear();
        }
        android.util.Log.i(this.TAG, new StringBuilder("本地文件=:  ").append(p9).toString());
        int v0_3 = this.MAX_TASKS;
        int v2_0 = 0;
        while (v2_0 < v0_3) {
            String v4_1;
            String v3_1 = new byte[32];
            String v4_0 = this.nativeNui;
            if (v4_0 == null) {
                v4_1 = 0;
            } else {
                v4_1 = Integer.valueOf(v4_0.startFileTranscriber(com.yunke.auxiliary.speech.niu.NiuParams.INSTANCE.localParams(p9), v3_1));
            }
            StringBuilder v5_3 = new String(v3_1, kotlin.text.Charsets.UTF_8);
            this.task_list.add(v5_3);
            android.util.Log.i(this.TAG, new StringBuilder().append("start task id ").append(v5_3).append(" done with ").append(v4_1).toString());
            v2_0++;
        }
        return this;
    }
}
