package com.yunke.module_auxiliary.speech;
public final class SpeechToTextManager {
    private final android.content.Context context;
    private final com.yunke.module_auxiliary.speech.SpeechToText speechToText;

    public SpeechToTextManager(android.content.Context p2, com.yunke.module_auxiliary.speech.SpeechToText p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "speechToText");
        this.context = p2;
        this.speechToText = p3;
        return;
    }

    public final void destroy()
    {
        this.speechToText.destroy();
        return;
    }

    public final void initSpeechToText(String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "token");
        this.speechToText.init(this.context, p3, p4);
        return;
    }

    public final void setSpeechListener(com.yunke.module_auxiliary.speech.SpeechTranscriberListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mListener");
        this.speechToText.setSpeechListener(p2);
        return;
    }

    public final void startListening()
    {
        this.speechToText.startListening();
        return;
    }

    public final void stopListening()
    {
        this.speechToText.stopListening();
        return;
    }
}
