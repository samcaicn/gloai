package com.ss.avframework.livestreamv2.c_.b_.f_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Statistics.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class i {
    private int a;
    private List<a> b = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Statistics.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a {
        double a;
        long b;
    }

    public i(int i) {
        this.a = i;
    }

    public double a() {
        synchronized (this.b) {
            a(System.currentTimeMillis());
            Iterator<a> it = this.b.iterator();
            double d2 = 0.0d;
            while (it.hasNext()) {
                d2 += ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).a;
            }
            if (this.b.size() <= 0) {
                return 0.0d;
            }
            return d2 / this.b.size();
        }
    }

    public int b() {
        int size;
        synchronized (this.b) {
            a(System.currentTimeMillis());
            size = this.b.size();
        }
        return size;
    }

    void a(long j) {
        long j2 = j - this.a;
        while (!this.b.isEmpty() && ((a) ZeusTransformUtils.preCheckCast(this.b.get(0), a.class, "com.byted.broadcast.lite")).b < j2) {
            this.b.remove(0);
        }
    }
}
