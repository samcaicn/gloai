package com.google.android.gms.common.internal;

import com.google.android.gms.common.ConnectionResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ResolvableConnectionException extends Exception {
    public final ConnectionResult a;

    public ResolvableConnectionException(ConnectionResult connectionResult) {
        this.a = connectionResult;
    }
}
