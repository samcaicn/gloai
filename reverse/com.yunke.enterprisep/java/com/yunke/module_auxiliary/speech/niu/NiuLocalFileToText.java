package com.yunke.module_auxiliary.speech.niu;
public final class NiuLocalFileToText implements com.alibaba.idst.nui.INativeFileTransCallback {
    private final int MAX_TASKS;
    private final String TAG;
    private com.yunke.module_auxiliary.speech.SpeechTranscriberListener mListener;
    private com.alibaba.idst.nui.NativeNui nativeNui;
    private java.util.ArrayList task_list;

    public NiuLocalFileToText()
    {
        this.TAG = "NiuLocalFileToText";
        this.task_list = new java.util.ArrayList();
        this.MAX_TASKS = 1;
        return;
    }

    public final void init(android.content.Context p4, String p5)
    {
        com.alibaba.idst.nui.NativeNui v4_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "token");
        this.nativeNui = new com.alibaba.idst.nui.NativeNui();
        com.alibaba.idst.nui.NativeNui v4_8 = p4.getExternalCacheDir();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_8);
        com.alibaba.idst.nui.NativeNui v4_1 = v4_8.getAbsolutePath();
        com.alibaba.idst.nui.NativeNui v0_1 = System.currentTimeMillis();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v4_1);
        v2_1.append("/debug_");
        v2_1.append(v0_1);
        com.alibaba.idst.nui.NativeNui v4_3 = v2_1.toString();
        com.yunke.module_auxiliary.speech.niu.Utils.createDir(v4_3);
        com.alibaba.idst.nui.NativeNui v0_3 = this.nativeNui;
        if (v0_3 == null) {
            v4_4 = 0;
        } else {
            v4_4 = Integer.valueOf(v0_3.initialize(this, com.yunke.module_auxiliary.speech.niu.NiuParams.INSTANCE.initLocalParams(p5, v4_3), com.alibaba.idst.nui.Constants$LogLevel.LOG_LEVEL_VERBOSE, 1));
        }
        if (v4_4 != null) {
            v4_4.intValue();
        }
        com.alibaba.idst.nui.NativeNui v4_7 = this.nativeNui;
        if (v4_7 != null) {
            v4_7.setParams(com.yunke.module_auxiliary.speech.niu.NiuParams.INSTANCE.localConfigParams());
        }
        return;
    }

    public void onFileTransEventCallback(com.alibaba.idst.nui.Constants$NuiEvent p1, int p2, int p3, com.alibaba.idst.nui.AsrResult p4, String p5)
    {
        java.util.ArrayList v3_0 = 0;
        if (p1 != com.alibaba.idst.nui.Constants$NuiEvent.EVENT_FILE_TRANS_RESULT) {
            if (p1 == com.alibaba.idst.nui.Constants$NuiEvent.EVENT_ASR_ERROR) {
                String v1_4 = this.mListener;
                if (v1_4 != null) {
                    com.yunke.module_auxiliary.speech.SpeechTranscriberListener.onErrorResult$default(v1_4, com.yunke.module_auxiliary.bean.CodeEnum.ASR_TOKEN_ERROR, 0, 2, 0);
                }
            }
        } else {
            String v1_2 = new StringBuilder();
            if (p4 != null) {
                v3_0 = p4.asrResult;
            }
            java.util.Iterator v2_3 = ((com.yunke.module_auxiliary.bean.ConvertTexBean) com.alibaba.fastjson.JSON.parseObject(v3_0, com.yunke.module_auxiliary.bean.ConvertTexBean));
            if (v2_3 != null) {
                java.util.Iterator v2_4 = v2_3.getFlash_result();
                if (v2_4 != null) {
                    java.util.Iterator v2_5 = v2_4.getSentences();
                    if (v2_5 != null) {
                        java.util.Iterator v2_6 = ((Iterable) v2_5);
                        java.util.ArrayList v3_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.g(v2_6));
                        java.util.Iterator v2_8 = v2_6.iterator();
                        while (v2_8.hasNext()) {
                            String v4_5 = ((com.yunke.module_auxiliary.bean.TextBean) v2_8.next()).getText();
                            if (v4_5 == null) {
                                v4_5 = "";
                            }
                            v1_2.append(v4_5);
                            v3_2.add(v1_2);
                        }
                    }
                }
            }
            java.util.Iterator v2_9 = this.mListener;
            if (v2_9 != null) {
                String v1_3 = v1_2.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "toString(...)");
                v2_9.onTranscriberResult(v1_3, 1);
            }
        }
        return;
    }

    public final void setListener(com.yunke.module_auxiliary.speech.SpeechTranscriberListener p1)
    {
        this.mListener = p1;
        return;
    }

    public final com.yunke.module_auxiliary.speech.niu.NiuLocalFileToText startTranscriber(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "path");
        try {
            int v1_0 = this.task_list;
        } catch (kotlin.Unit v7_1) {
            throw v7_1;
        }
        if (v1_0 != 0) {
            v1_0.clear();
        }
        int v1_1 = this.MAX_TASKS;
        int v2 = 0;
        while (v2 < v1_1) {
            java.util.ArrayList v3_1 = new byte[32];
            String v4_0 = this.nativeNui;
            if (v4_0 != null) {
                v4_0.startFileTranscriber(com.yunke.module_auxiliary.speech.niu.NiuParams.INSTANCE.localParams(p7), v3_1);
            }
            this.task_list.add(new String(v3_1, kotlin.text.Charsets.UTF_8));
            v2++;
        }
        return this;
    }
}
