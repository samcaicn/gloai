package com.yunke.module_auxiliary.model;
public final class CallingViewModel$sendMessageNew$2 implements com.yunke.module_auxiliary.http.CallScriptSseClient$Listener {
    final synthetic long $aiBeginTime;
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $doneReceived;
    final synthetic int $generation;
    final synthetic StringBuffer $scriptBuffer;
    final synthetic com.yunke.module_auxiliary.model.CallingViewModel this$0;

    public CallingViewModel$sendMessageNew$2(int p1, com.yunke.module_auxiliary.model.CallingViewModel p2, StringBuffer p3, kotlin.jvm.internal.Ref$BooleanRef p4, long p5)
    {
        this.$generation = p1;
        this.this$0 = p2;
        this.$scriptBuffer = p3;
        this.$doneReceived = p4;
        this.$aiBeginTime = p5;
        return;
    }

    public void onClose()
    {
        if (this.$generation == com.yunke.module_auxiliary.model.CallingViewModel.access$getCallScriptRequestId$p(this.this$0).get()) {
            com.yunke.module_auxiliary.model.CallingViewModel v0_8 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "access$getTAG$p(...)");
            com.yunke.module_auxiliary.util.LogUtil.w(v0_8, "sendMessageNew onClose");
            if (!this.$doneReceived.element) {
                this.this$0.getChatEndLd().postValue(Boolean.TRUE);
                com.yunke.module_auxiliary.model.CallingViewModel v0_5 = this.this$0;
                int v1_4 = this.$aiBeginTime;
                String v3_1 = this.$scriptBuffer.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "toString(...)");
                com.yunke.module_auxiliary.model.CallingViewModel.access$sendMessageNew$finishAi(v0_5, v1_4, v3_1);
            }
            com.yunke.module_auxiliary.model.CallingViewModel.access$setOngoingCallScriptCall$p(this.this$0, 0);
            return;
        } else {
            return;
        }
    }

    public void onError(Exception p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "e");
        if (this.$generation == com.yunke.module_auxiliary.model.CallingViewModel.access$getCallScriptRequestId$p(this.this$0).get()) {
            int v0_1 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "access$getTAG$p(...)");
            StringBuilder v1_2 = new StringBuilder("sendMessageNew onError e=");
            v1_2.append(p5);
            com.yunke.module_auxiliary.util.LogUtil.w(v0_1, v1_2.toString());
            if (!this.$doneReceived.element) {
                this.this$0.getChatEndLd().postValue(Boolean.TRUE);
                com.yunke.module_auxiliary.model.CallingViewModel v5_6 = this.this$0;
                int v0_4 = this.$aiBeginTime;
                String v2_2 = this.$scriptBuffer.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "toString(...)");
                com.yunke.module_auxiliary.model.CallingViewModel.access$sendMessageNew$finishAi(v5_6, v0_4, v2_2);
            }
            com.yunke.module_auxiliary.model.CallingViewModel.access$setOngoingCallScriptCall$p(this.this$0, 0);
            return;
        } else {
            return;
        }
    }

    public void onEvent(String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "event");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "data");
        if (this.$generation == com.yunke.module_auxiliary.model.CallingViewModel.access$getCallScriptRequestId$p(this.this$0).get()) {
            long v0_3 = p8.hashCode();
            int v2 = 0;
            if (v0_3 == 3089282) {
                if (p8.equals("done")) {
                    androidx.lifecycle.MutableLiveData v8_19;
                    this.$doneReceived.element = 1;
                    androidx.lifecycle.MutableLiveData v8_18 = ((com.yunke.module_auxiliary.http.bean.CallScriptDone) new com.google.gson.Gson().fromJson(p9, com.yunke.module_auxiliary.http.bean.CallScriptDone));
                    long v0_11 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "access$getTAG$p(...)");
                    String v1_4 = new StringBuilder("sendMessageNew done=");
                    v1_4.append(p9);
                    com.yunke.module_auxiliary.util.LogUtil.w(v0_11, v1_4.toString());
                    if (v8_18 == null) {
                        v8_19 = this.$scriptBuffer.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_19, "toString(...)");
                    } else {
                        v8_19 = v8_18.getScript();
                        if (v8_19 == null) {
                        }
                    }
                    if (v8_19.length() > 0) {
                        v2 = 1;
                    }
                    if (v2 != 0) {
                        this.this$0.getChatLd().postValue(v8_19);
                    }
                    this.this$0.getChatEndLd().postValue(Boolean.TRUE);
                    com.yunke.module_auxiliary.model.CallingViewModel.access$sendMessageNew$finishAi(this.this$0, this.$aiBeginTime, v8_19);
                    com.yunke.module_auxiliary.model.CallingViewModel.access$setOngoingCallScriptCall$p(this.this$0, 0);
                }
            } else {
                if (v0_3 == 95468472) {
                    if (p8.equals("delta")) {
                        androidx.lifecycle.MutableLiveData v8_27;
                        androidx.lifecycle.MutableLiveData v8_26 = ((com.yunke.module_auxiliary.http.bean.CallScriptDelta) new com.google.gson.Gson().fromJson(p9, com.yunke.module_auxiliary.http.bean.CallScriptDelta));
                        if (v8_26 == null) {
                            v8_27 = "";
                        } else {
                            v8_27 = v8_26.getText();
                            if (v8_27 == null) {
                            }
                        }
                        if (v8_27.length() > 0) {
                            v2 = 1;
                        }
                        if (v2 != 0) {
                            this.$scriptBuffer.append(v8_27);
                            this.this$0.getChatLd().postValue(this.$scriptBuffer.toString());
                        }
                    }
                } else {
                    if ((v0_3 == 96784904) && (p8.equals("error"))) {
                        androidx.lifecycle.MutableLiveData v8_7;
                        this.$doneReceived.element = 1;
                        androidx.lifecycle.MutableLiveData v8_6 = ((com.yunke.module_auxiliary.http.bean.CallScriptError) new com.google.gson.Gson().fromJson(p9, com.yunke.module_auxiliary.http.bean.CallScriptError));
                        String v9_2 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "access$getTAG$p(...)");
                        if (v8_6 == null) {
                            v8_7 = 0;
                        } else {
                            v8_7 = v8_6.getMsg();
                        }
                        long v0_5 = new StringBuilder("sendMessageNew error=");
                        v0_5.append(v8_7);
                        com.yunke.module_auxiliary.util.LogUtil.w(v9_2, v0_5.toString());
                        this.this$0.getChatEndLd().postValue(Boolean.TRUE);
                        androidx.lifecycle.MutableLiveData v8_11 = this.this$0;
                        long v0_6 = this.$aiBeginTime;
                        String v9_5 = this.$scriptBuffer.toString();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "toString(...)");
                        com.yunke.module_auxiliary.model.CallingViewModel.access$sendMessageNew$finishAi(v8_11, v0_6, v9_5);
                        com.yunke.module_auxiliary.model.CallingViewModel.access$setOngoingCallScriptCall$p(this.this$0, 0);
                    }
                }
            }
            return;
        } else {
            return;
        }
    }

    public void onNonSse(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        if (this.$generation == com.yunke.module_auxiliary.model.CallingViewModel.access$getCallScriptRequestId$p(this.this$0).get()) {
            int v0_1 = com.yunke.module_auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "access$getTAG$p(...)");
            StringBuilder v1_2 = new StringBuilder("sendMessageNew onNonSse body=");
            v1_2.append(p4);
            com.yunke.module_auxiliary.util.LogUtil.w(v0_1, v1_2.toString());
            this.this$0.getChatEndLd().postValue(Boolean.TRUE);
            com.yunke.module_auxiliary.model.CallingViewModel.access$setOngoingCallScriptCall$p(this.this$0, 0);
            return;
        } else {
            return;
        }
    }
}
