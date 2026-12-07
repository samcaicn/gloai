package com.yunke.guitask.api;
final class ResponsesApiModelsKt$extractAssistantText$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.guitask.api.ResponsesApiModelsKt$extractAssistantText$3 INSTANCE;

    static ResponsesApiModelsKt$extractAssistantText$3()
    {
        com.yunke.guitask.api.ResponsesApiModelsKt$extractAssistantText$3.INSTANCE = new com.yunke.guitask.api.ResponsesApiModelsKt$extractAssistantText$3();
        return;
    }

    public ResponsesApiModelsKt$extractAssistantText$3()
    {
        super(1);
        return;
    }

    public final Boolean invoke(com.yunke.guitask.api.ResponsesOutputContent p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(p1.getType(), "output_text"));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.guitask.api.ResponsesOutputContent) p1));
    }
}
