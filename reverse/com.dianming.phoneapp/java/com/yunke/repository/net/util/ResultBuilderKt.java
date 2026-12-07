package com.yunke.repository.net.util;
public final class ResultBuilderKt {

    public static final void parseData(com.yunke.repository.net.model.RequestCallBack p1, kotlin.jvm.functions.Function1 p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listenerBuilder");
        String v0_4 = new com.yunke.repository.net.util.ResultBuilder();
        p2.invoke(v0_4);
        if (!(p1 instanceof com.yunke.repository.net.model.RequestCallBackSuccess)) {
            if (!(p1 instanceof com.yunke.repository.net.model.RequestCallBackEmpty)) {
                if (!(p1 instanceof com.yunke.repository.net.model.RequestCallBackFailed)) {
                    if ((p1 instanceof com.yunke.repository.net.model.RequestCallBackError)) {
                        v0_4.getOnError().invoke(((com.yunke.repository.net.model.RequestCallBackError) p1).getThrowable());
                    }
                    return;
                } else {
                    v0_4.getOnFailed().invoke(p1.getCode(), p1.getMessage());
                    return;
                }
            } else {
                v0_4.getOnDataEmpty().invoke();
                return;
            }
        } else {
            v0_4.getOnSuccess().invoke(((com.yunke.repository.net.model.RequestCallBackSuccess) p1).getResponse());
            return;
        }
    }
}
