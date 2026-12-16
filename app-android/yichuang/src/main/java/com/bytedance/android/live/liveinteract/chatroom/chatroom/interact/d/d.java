package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d.c;
import com.bytedance.android.livesdk.message.model.bt;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: PrecisionMatchManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d implements c {

    /* renamed from: a, reason: collision with root package name */
    private static d f5014a;

    /* renamed from: b, reason: collision with root package name */
    private final List<c.a> f5015b = new LinkedList();

    public static synchronized d a() {
        d dVar;
        synchronized (d.class) {
            if (f5014a == null) {
                f5014a = new d();
            }
            dVar = f5014a;
        }
        return dVar;
    }

    private d() {
    }

    public void a(bt btVar) {
        Iterator<c.a> it = this.f5015b.iterator();
        while (it.hasNext()) {
            ((c.a) ZeusTransformUtils.preCheckCast(it.next(), c.a.class, "com.byted.broadcast.lite")).a(btVar);
        }
    }

    public void b() {
        Iterator<c.a> it = this.f5015b.iterator();
        while (it.hasNext()) {
            ((c.a) ZeusTransformUtils.preCheckCast(it.next(), c.a.class, "com.byted.broadcast.lite")).a();
        }
    }

    public void a(long j) {
        Iterator<c.a> it = this.f5015b.iterator();
        while (it.hasNext()) {
            ((c.a) ZeusTransformUtils.preCheckCast(it.next(), c.a.class, "com.byted.broadcast.lite")).a(j);
        }
    }

    public void a(c.a aVar) {
        c.a aVar2 = (c.a) ZeusTransformUtils.wrapperContextForParams(aVar, c.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            return;
        }
        this.f5015b.add(aVar2);
    }

    public void b(c.a aVar) {
        c.a aVar2 = (c.a) ZeusTransformUtils.wrapperContextForParams(aVar, c.a.class, "com.byted.broadcast.lite");
        if (aVar2 != null && this.f5015b.contains(aVar2)) {
            this.f5015b.remove(aVar2);
        }
    }
}
