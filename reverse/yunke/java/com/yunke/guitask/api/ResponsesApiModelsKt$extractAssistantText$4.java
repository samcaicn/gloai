package com.yunke.guitask.api;
final class ResponsesApiModelsKt$extractAssistantText$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.guitask.api.ResponsesApiModelsKt$extractAssistantText$4 INSTANCE;

    static ResponsesApiModelsKt$extractAssistantText$4()
    {
        com.yunke.guitask.api.ResponsesApiModelsKt$extractAssistantText$4.INSTANCE = new com.yunke.guitask.api.ResponsesApiModelsKt$extractAssistantText$4();
        return;
    }

    public ResponsesApiModelsKt$extractAssistantText$4()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.guitask.api.ResponsesOutputContent) p1));
    }

    public final String invoke(com.yunke.guitask.api.ResponsesOutputContent p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        return p1.getText();
    }
}
