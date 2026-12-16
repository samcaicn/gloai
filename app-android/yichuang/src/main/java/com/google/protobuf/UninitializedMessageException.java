package com.google.protobuf;

import java.io.IOException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class UninitializedMessageException extends RuntimeException {
    public UninitializedMessageException() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.InvalidProtocolBufferException, java.io.IOException] */
    public final InvalidProtocolBufferException a() {
        return new IOException(getMessage());
    }
}
