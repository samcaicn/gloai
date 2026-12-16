package sun.nio.ch;

import sun.misc.Cleaner;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface DirectBuffer {
    long address();

    Object attachment();

    Cleaner cleaner();
}
