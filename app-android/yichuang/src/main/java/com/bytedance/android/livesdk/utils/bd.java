package com.bytedance.android.livesdk.utils;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MinHeap.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class bd<E> {
    private Object[] a;
    private int b;
    private int c;
    private a d;

    /* compiled from: MinHeap.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a<E> {
        boolean a(E e, E e2);
    }

    public bd(int i, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = i;
        this.c = 0;
        this.a = new Object[i + 1];
        this.d = aVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean a(Object obj) {
        int i = this.c;
        if (i == this.b) {
            if (this.d.a(obj, this.a[1])) {
                return false;
            }
            this.a[1] = obj;
            b();
        } else {
            int i2 = i + 1;
            this.c = i2;
            this.a[i2] = obj;
            c();
        }
        return true;
    }

    public int a() {
        return this.c;
    }

    public void a(int i, int i2) {
        Object[] objArr = this.a;
        Object obj = objArr[i];
        objArr[i] = objArr[i2];
        objArr[i2] = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b() {
        int i = 2;
        int i2 = 1;
        while (true) {
            int i3 = this.c;
            if (i > i3) {
                return;
            }
            int i4 = i + 1;
            if (i4 <= i3) {
                a aVar = this.d;
                Object[] objArr = this.a;
                if (aVar.a(objArr[i4], objArr[i])) {
                    i = i4;
                }
            }
            a aVar2 = this.d;
            Object[] objArr2 = this.a;
            if (!aVar2.a(objArr2[i], objArr2[i2])) {
                return;
            }
            a(i2, i);
            i2 = i;
            i *= 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c() {
        int i = this.c;
        while (true) {
            int i2 = i;
            i /= 2;
            if (i <= 0) {
                return;
            }
            a aVar = this.d;
            Object[] objArr = this.a;
            if (!aVar.a(objArr[i2], objArr[i])) {
                return;
            } else {
                a(i, i2);
            }
        }
    }

    public E d() {
        int i = this.c;
        if (i < 1) {
            return null;
        }
        Object[] objArr = this.a;
        E e = (E) objArr[1];
        this.c = i - 1;
        objArr[1] = objArr[i];
        b();
        return e;
    }

    public boolean b(Object obj) {
        int i = 0;
        while (i < a()) {
            i++;
            if (this.a[i].equals(obj)) {
                Object[] objArr = this.a;
                int i2 = this.c;
                this.c = i2 - 1;
                objArr[i] = objArr[i2];
                b();
                return true;
            }
        }
        return false;
    }
}
