package com.bytedance.applog.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BlockHelper {
    private static final long BLOCK_INTERVAL = 100;
    private static volatile boolean sBlock = false;
    private static volatile int sBlockCount;

    public static void beginBlock() {
        sBlock = true;
        sBlockCount = 0;
    }

    public static void endBlock() {
        sBlock = false;
        sBlockCount = 0;
    }

    public static void tryBlock() {
        while (sBlock) {
            block();
        }
    }

    private static void block() {
        if (sBlock) {
            try {
                if (sBlockCount < 100) {
                    Thread.sleep(BLOCK_INTERVAL);
                } else {
                    sBlock = false;
                }
                sBlockCount++;
                return;
            } catch (InterruptedException e) {
                e.printStackTrace();
                return;
            }
        }
        sBlockCount = 0;
    }
}
