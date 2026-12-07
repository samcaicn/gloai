package com.yunke.auxiliary.speech;
public interface SpeechTranscriberListener {

    public abstract void onErrorResult(com.yunke.auxiliary.bean.CodeEnum p0, String p1);

    public abstract void onKeywordResult(String p0, java.util.List p1);

    public abstract void onTranscriberResult(String p0, boolean p1);

    public abstract void onTranscriberResult(String p0, boolean p1, String p2);
}
