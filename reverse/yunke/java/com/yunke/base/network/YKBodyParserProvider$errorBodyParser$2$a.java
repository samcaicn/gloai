package com.yunke.base.network;
public final class YKBodyParserProvider$errorBodyParser$2$a implements com.android.sdk.net.core.provider.ErrorBodyParser {

    public YKBodyParserProvider$errorBodyParser$2$a()
    {
        return;
    }

    public com.android.sdk.net.core.exception.ApiErrorException parseErrorBody(String p3)
    {
        this = 0;
        if (p3 != null) {
            try {
                String v3_3 = ((com.yunke.base.model.ErrorResult) com.yunke.base.utils.JsonUtils.a.a(p3, com.yunke.base.model.ErrorResult));
            } catch (Exception) {
                v3_3 = 0;
            }
            if (v3_3 != null) {
                String v0_0 = v3_3.getCode();
                if ((v0_0 != null) && (v0_0.length() != 0)) {
                    this = new com.android.sdk.net.core.exception.ApiErrorException;
                    this(v3_3.getCode(), v3_3.getMessage());
                }
            }
            return this;
        } else {
            return 0;
        }
    }
}
