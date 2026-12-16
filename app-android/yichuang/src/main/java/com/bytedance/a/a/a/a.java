package com.bytedance.a.a.a;

import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: LimitedQueue.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a<T> {

    /* renamed from: a, reason: collision with root package name */
    private final int f934a;

    /* renamed from: b, reason: collision with root package name */
    private ConcurrentLinkedQueue<T> f935b = new ConcurrentLinkedQueue<>();

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC0052a<T> f936c;

    /* compiled from: LimitedQueue.java */
    /* renamed from: com.bytedance.a.a.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface InterfaceC0052a<T> {
        void a(T t);
    }

    public a(int i) {
        this.f934a = i;
    }

    public void a(T t) {
        this.f935b.add(t);
        if (this.f935b.size() > this.f934a) {
            T poll = this.f935b.poll();
            InterfaceC0052a<T> interfaceC0052a = this.f936c;
            if (interfaceC0052a != null) {
                interfaceC0052a.a(poll);
            }
        }
    }

    public T a() {
        return this.f935b.poll();
    }

    public boolean b() {
        return this.f935b.isEmpty();
    }
}
