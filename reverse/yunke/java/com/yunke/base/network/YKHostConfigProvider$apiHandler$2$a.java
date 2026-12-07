package com.yunke.base.network;
public final class YKHostConfigProvider$apiHandler$2$a implements com.android.sdk.net.core.provider.ApiHandler {

    public YKHostConfigProvider$apiHandler$2$a()
    {
        return;
    }

    public void onApiError(com.android.sdk.net.core.result.Result p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "result");
        j2.a v2_1 = j2.a.a;
        try {
            if (!v2_1.e()) {
                com.yunke.base.YKAppContext v0_4 = p3.getCode();
                boolean v1 = v2_1.h(v0_4);
                if ((v1) || (v2_1.f(v0_4))) {
                    int v3_2;
                    com.yunke.base.YKAppContext v0_2 = com.yunke.base.YKAppContext.Companion.getContext();
                    int v3_1 = p3.getMessage();
                    if (v3_1 == 0) {
                        v3_2 = 0;
                    } else {
                        v3_2 = v3_1.toString();
                    }
                    v2_1.i(v0_2, v3_2, v1);
                }
            }
        } catch (Exception) {
        }
        return;
    }
}
