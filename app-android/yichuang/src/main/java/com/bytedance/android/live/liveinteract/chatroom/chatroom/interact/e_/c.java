package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_;

import com.ss.avframework.livestreamv2.c_.b_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: RadioStreamMixer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c implements b.g {

    /* renamed from: a, reason: collision with root package name */
    private a f5025a;

    /* renamed from: b, reason: collision with root package name */
    private com.ss.avframework.livestreamv2.c_.b_.e_.a f5026b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.android.live.liveinteract.plantform.g.b f5027c;

    /* compiled from: RadioStreamMixer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
    }

    public String a(int i, int i2, List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list) {
        return "";
    }

    public c(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.liveinteract.plantform.g.b bVar = new com.bytedance.android.live.liveinteract.plantform.g.b();
        this.f5027c = bVar;
        this.f5025a = aVar2;
        bVar.a("rtc_init");
    }

    public void a(com.ss.avframework.livestreamv2.c_.b_.e_.a aVar) {
        this.f5026b = aVar;
    }

    public void a() {
        com.bytedance.android.live.liveinteract.plantform.g.b bVar = this.f5027c;
        if (bVar != null) {
            bVar.a();
        }
    }
}
