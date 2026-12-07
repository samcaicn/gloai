package com.yunke.auxiliary.speech;
public final class SpeechTranscriberListener$DefaultImpls {

    public static synthetic void onErrorResult$default(com.yunke.auxiliary.speech.SpeechTranscriberListener p0, com.yunke.auxiliary.bean.CodeEnum p1, String p2, int p3, Object p4)
    {
        if (p4 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onErrorResult");
        } else {
            if ((p3 & 2) != 0) {
                p2 = 0;
            }
            p0.onErrorResult(p1, p2);
            return;
        }
    }

    public static void onKeywordResult(com.yunke.auxiliary.speech.SpeechTranscriberListener p0, String p1, java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keywords");
        return;
    }

    public static void onTranscriberResult(com.yunke.auxiliary.speech.SpeechTranscriberListener p0, String p1, boolean p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "result");
        p0.onTranscriberResult(p1, p2);
        return;
    }
}
