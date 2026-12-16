package com.bytedance.lighten.loader;

import java.util.concurrent.LinkedBlockingDeque;

/* compiled from: FrameBlockingQueue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class i<E> extends LinkedBlockingDeque<E> {
    private int a;

    public i(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.LinkedBlockingDeque, java.util.Queue, java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue, java.util.Deque
    public boolean offer(E e) {
        synchronized (this) {
            if (size() == this.a) {
                removeLast();
            }
        }
        return super.offerFirst(e);
    }
}
