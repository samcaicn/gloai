package io.netty.channel.kqueue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class KQueueStaticallyReferencedJniMethods {
    private KQueueStaticallyReferencedJniMethods() {
    }

    public static native short evAdd();

    public static native short evClear();

    public static native short evDelete();

    public static native short evDisable();

    public static native short evEOF();

    public static native short evEnable();

    public static native short evError();

    public static native short evfiltRead();

    public static native short evfiltSock();

    public static native short evfiltUser();

    public static native short evfiltWrite();

    public static native short noteConnReset();

    public static native short noteDisconnected();

    public static native short noteReadClosed();
}
