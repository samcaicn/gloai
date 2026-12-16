package com.tencent.liteav.videobase.utils;

import java.util.LinkedList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class e {
    private final LinkedList<Runnable> a = new LinkedList<>();

    public final void a(Runnable runnable) {
        synchronized (this.a) {
            this.a.add(runnable);
        }
    }

    public final void a() {
        LinkedList linkedList;
        synchronized (this.a) {
            if (this.a.isEmpty()) {
                linkedList = null;
            } else {
                linkedList = new LinkedList(this.a);
                this.a.clear();
            }
        }
        while (linkedList != null && !linkedList.isEmpty()) {
            ((Runnable) linkedList.removeFirst()).run();
        }
    }
}
