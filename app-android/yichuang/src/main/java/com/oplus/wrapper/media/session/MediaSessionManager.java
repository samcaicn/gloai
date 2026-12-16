package com.oplus.wrapper.media.session;

import android.content.Context;
import android.view.KeyEvent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MediaSessionManager {
    private final android.media.session.MediaSessionManager mTarget;

    public MediaSessionManager(Context context) {
        this.mTarget = new android.media.session.MediaSessionManager(context);
    }

    public void dispatchVolumeKeyEventAsSystemService(KeyEvent keyEvent, int streamType) {
        this.mTarget.dispatchVolumeKeyEventAsSystemService(keyEvent, streamType);
    }
}
