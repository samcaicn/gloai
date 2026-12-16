package com.android.ims.internal;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
public class ImsStreamMediaSession {
    private static final String TAG = "ImsStreamMediaSession";
    private Listener mListener;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
    public static class Listener {
    }

    ImsStreamMediaSession(IImsStreamMediaSession mediaSession) {
    }

    ImsStreamMediaSession(IImsStreamMediaSession mediaSession, Listener listener) {
        this(mediaSession);
        setListener(listener);
    }

    public void setListener(Listener listener) {
        this.mListener = listener;
    }
}
