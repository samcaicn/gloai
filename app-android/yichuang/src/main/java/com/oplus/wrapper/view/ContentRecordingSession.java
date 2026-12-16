package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ContentRecordingSession {
    private final android.view.ContentRecordingSession mSession;

    public ContentRecordingSession(android.view.ContentRecordingSession session) {
        this.mSession = session;
    }

    public int getContentToRecord() {
        return this.mSession.getContentToRecord();
    }

    public int getVirtualDisplayId() {
        return this.mSession.getVirtualDisplayId();
    }

    public int getDisplayToRecord() {
        return this.mSession.getDisplayToRecord();
    }

    public int getTargetUid() {
        return this.mSession.getTargetUid();
    }

    public boolean isWaitingForConsent() {
        return this.mSession.isWaitingForConsent();
    }
}
