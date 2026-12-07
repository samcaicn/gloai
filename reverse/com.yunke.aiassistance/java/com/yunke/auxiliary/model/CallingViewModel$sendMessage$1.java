package com.yunke.auxiliary.model;
public final class CallingViewModel$sendMessage$1 implements com.yunke.auxiliary.http.SSEClient$SSEListener {
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $chatSb;
    final synthetic String $text;
    final synthetic com.yunke.auxiliary.model.CallingViewModel this$0;

    CallingViewModel$sendMessage$1(com.yunke.auxiliary.model.CallingViewModel p1, kotlin.jvm.internal.Ref$ObjectRef p2, String p3)
    {
        this.this$0 = p1;
        this.$chatSb = p2;
        this.$text = p3;
        return;
    }

    public void onClose()
    {
        com.yunke.auxiliary.model.CallingViewModel.access$setOngoingSseCall$p(this.this$0, 0);
        com.yunke.auxiliary.model.CallingViewModel v0_3 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "access$getTAG$p(...)");
        com.yunke.auxiliary.util.LogUtil.w(v0_3, "onClose() ");
        com.yunke.auxiliary.model.CallingViewModel v0_1 = this.this$0;
        String v1_4 = ((StringBuffer) this.$chatSb.element).toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "toString(...)");
        com.yunke.auxiliary.model.CallingViewModel.access$addAIAsrBean(v0_1, v1_4);
        return;
    }

    public void onError(Exception p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "e");
        int v0_3 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "access$getTAG$p(...)");
        com.yunke.auxiliary.util.LogUtil.w(v0_3, new StringBuilder("onError  e=").append(p5).append("  text= ").append(this.$text).toString());
        com.yunke.auxiliary.model.CallingViewModel.access$setOngoingSseCall$p(this.this$0, 0);
        return;
    }

    public void onError(okhttp3.Response p8)
    {
        String v0_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "response");
        String v0_1 = p8.body();
        String v1_0 = 0;
        if (v0_1 == null) {
            v0_4 = 0;
        } else {
            v0_4 = v0_1.string();
        }
        String v2_0 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "access$getTAG$p(...)");
        com.yunke.auxiliary.util.LogUtil.w(v2_0, new StringBuilder("onError  code=").append(p8.code()).append("  body=").append(v0_4).append("  text= ").append(this.$text).toString());
        com.yunke.auxiliary.model.CallingViewModel.access$setOngoingSseCall$p(this.this$0, 0);
        try {
            androidx.lifecycle.MutableLiveData v8_11 = ((com.yunke.auxiliary.http.bean.SseErrorBean) com.yunke.auxiliary.model.CallingViewModel.access$getGson$cp().fromJson(v0_4, com.yunke.auxiliary.http.bean.SseErrorBean));
        } catch (androidx.lifecycle.MutableLiveData v8_15) {
            String v0_3 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "access$getTAG$p(...)");
            com.yunke.auxiliary.util.LogUtil.w(v0_3, new StringBuilder("解析错误响应失败: ").append(v8_15.getMessage()).toString());
            return;
        }
        if (v8_11 != null) {
            androidx.lifecycle.MutableLiveData v8_12 = v8_11.getDetails();
            if (v8_12 != null) {
                v1_0 = v8_12.getError_code();
            }
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "INSUFFICIENT_BALANCE")) {
            return;
        } else {
            this.this$0.getErrorLd().postValue("余额不足");
            return;
        }
    }

    public void onEvent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
        return;
    }

    public void onId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        return;
    }

    public void onMessage(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "data");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.auxiliary.model.CallingViewModel.access$getDONE$p(this.this$0), p4)) {
            try {
                com.yunke.auxiliary.http.bean.MetadataBean v4_2 = ((com.yunke.auxiliary.http.bean.ChatDataBean) com.yunke.auxiliary.model.CallingViewModel.access$getGson$cp().fromJson(p4, com.yunke.auxiliary.http.bean.ChatDataBean));
            } catch (com.yunke.auxiliary.http.bean.MetadataBean v4_3) {
                androidx.lifecycle.MutableLiveData v0_17 = com.yunke.auxiliary.model.CallingViewModel.access$getTAG$p(this.this$0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_17, "access$getTAG$p(...)");
                com.yunke.auxiliary.util.LogUtil.w(v0_17, new StringBuilder("json解析错误  e=").append(v4_3).toString());
                return;
            }
            if (v4_2 != null) {
                androidx.lifecycle.MutableLiveData v0_2 = v4_2.getChoices();
                if ((v0_2 != null) && ((((java.util.Collection) v0_2).isEmpty() ^ 1) == 1)) {
                    androidx.lifecycle.MutableLiveData v0_11;
                    androidx.lifecycle.MutableLiveData v0_10 = ((com.yunke.auxiliary.http.bean.ChoicesBean) v4_2.getChoices().get(0)).getDelta();
                    if (v0_10 == null) {
                        v0_11 = "";
                    } else {
                        v0_11 = v0_10.getContent();
                        if (v0_11 == null) {
                        }
                    }
                    ((StringBuffer) this.$chatSb.element).append(v0_11);
                    this.this$0.getChatLd().postValue(((StringBuffer) this.$chatSb.element).toString());
                }
            }
            if (v4_2.getMetadata() == null) {
                return;
            } else {
                this.this$0.getMetadataLd().postValue(v4_2.getMetadata());
                return;
            }
        } else {
            this.this$0.getChatEndLd().postValue(Boolean.valueOf(1));
            com.yunke.auxiliary.model.CallingViewModel.access$setOngoingSseCall$p(this.this$0, 0);
            com.yunke.auxiliary.http.bean.MetadataBean v4_10 = this.this$0;
            androidx.lifecycle.MutableLiveData v0_26 = ((StringBuffer) this.$chatSb.element).toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_26, "toString(...)");
            com.yunke.auxiliary.model.CallingViewModel.access$addAIAsrBean(v4_10, v0_26);
            return;
        }
    }
}
