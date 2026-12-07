package com.yunke.module_auxiliary.speech;
public interface SpeechTranscriberListener {

    public static synthetic void onErrorResult$default(com.yunke.module_auxiliary.speech.SpeechTranscriberListener p0, com.yunke.module_auxiliary.bean.CodeEnum p1, String p2, int p3, Object p4)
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

    public abstract void onErrorResult(com.yunke.module_auxiliary.bean.CodeEnum p0, String p1);

    public abstract void onTranscriberResult(String p0, boolean p1);
}
