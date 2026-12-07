package com.yunke.base.network;
public final class YKBodyParserProvider$errorMessage$2$a implements com.android.sdk.net.core.provider.ErrorMessage {
    public final synthetic com.yunke.base.network.YKBodyParserProvider a;

    public YKBodyParserProvider$errorMessage$2$a(com.yunke.base.network.YKBodyParserProvider p1)
    {
        this.a = p1;
        return;
    }

    public CharSequence apiErrorMessage(com.android.sdk.net.core.exception.ApiErrorException p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "exception");
        String v1_1 = com.yunke.base.network.YKBodyParserProvider.a(this.a).getString(com.yunke.base.R$string.error_api_code_mask_tips, new Object[] {p2.getCode()}));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getString(...)");
        return v1_1;
    }

    public CharSequence clientRequestErrorMessage(Throwable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "exception");
        String v1_3 = com.yunke.base.network.YKBodyParserProvider.a(this.a).getString(com.yunke.base.R$string.error_request_error);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        return v1_3;
    }

    public CharSequence netErrorMessage(Throwable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "exception");
        String v1_3 = com.yunke.base.network.YKBodyParserProvider.a(this.a).getString(com.yunke.base.R$string.error_net_error);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        return v1_3;
    }

    public CharSequence serverDataErrorMessage(Throwable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "exception");
        String v1_3 = com.yunke.base.network.YKBodyParserProvider.a(this.a).getString(com.yunke.base.R$string.error_service_data_error);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        return v1_3;
    }

    public CharSequence serverErrorMessage(Throwable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "exception");
        String v1_3 = com.yunke.base.network.YKBodyParserProvider.a(this.a).getString(com.yunke.base.R$string.error_service_error);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        return v1_3;
    }

    public CharSequence serverReturningNullDataErrorMessage(Throwable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "exception");
        String v1_3 = com.yunke.base.network.YKBodyParserProvider.a(this.a).getString(com.yunke.base.R$string.error_service_no_data_error);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        return v1_3;
    }

    public CharSequence unknownErrorMessage(Throwable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "exception");
        String v1_5 = com.yunke.base.network.YKBodyParserProvider.a(this.a).getString(com.yunke.base.R$string.error_unknown);
        String v2_1 = p2.getMessage();
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append(v1_5);
        v0_2.append("：");
        v0_2.append(v2_1);
        return v0_2.toString();
    }
}
