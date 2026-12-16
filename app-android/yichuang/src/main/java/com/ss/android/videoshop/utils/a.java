package com.ss.android.videoshop.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PendingActionManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {
    private List<Runnable> a;
    private boolean b;

    public void a() {
        if (this.b || c()) {
            return;
        }
        this.b = true;
        Iterator it = new ArrayList(this.a).iterator();
        while (it.hasNext()) {
            ((Runnable) ZeusTransformUtils.preCheckCast(it.next(), Runnable.class, "com.byted.broadcast.lite")).run();
        }
        this.a.clear();
        this.b = false;
    }

    public void b() {
        if (c()) {
            return;
        }
        this.a.clear();
    }

    public void a(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        if (this.a == null) {
            this.a = new ArrayList();
        }
        this.a.add(runnable2);
    }

    public boolean c() {
        List<Runnable> list = this.a;
        return list == null || list.isEmpty();
    }
}
