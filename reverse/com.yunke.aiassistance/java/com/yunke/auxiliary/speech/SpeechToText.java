package com.yunke.auxiliary.speech;
public interface SpeechToText {

    public abstract void destroy();

    public abstract void init(android.content.Context p0, String p1, int p2);

    public abstract void produceAudio(byte[] p0);

    public abstract void setSpeechListener(com.yunke.auxiliary.speech.SpeechTranscriberListener p0);

    public abstract void startListening();

    public abstract void stopListening();
}
