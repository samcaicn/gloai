package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_;

import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.a.m;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.live.datacontext.DataContexts;
import com.ss.avframework.livestreamv2.c_.b_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: VideoTalkRoomStreamMixer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d implements b.g {

    /* renamed from: b, reason: collision with root package name */
    private static double f5028b = 0.18888888888888888d;

    /* renamed from: c, reason: collision with root package name */
    private static double f5029c = 0.10625d;
    private static double d = 0.7861111111111111d;
    private static double e = 0.1328125d;
    private static double f = 0.00625d;
    private static float i = ((Float) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_EQUAL_TALK_ROOM_TOP_MARGIN_RATIO.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue();

    /* renamed from: a, reason: collision with root package name */
    Map<String, Integer> f5030a;
    private String g;
    private long h;
    private com.ss.avframework.livestreamv2.c_.b_.e_.a j;
    private a k;
    private com.bytedance.android.live.liveinteract.plantform.g.b l;

    /* compiled from: VideoTalkRoomStreamMixer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        int getPosition(String str);

        int getSeiVer();

        boolean isCameraOpen(String str);
    }

    public d(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.l = new com.bytedance.android.live.liveinteract.plantform.g.b();
        this.f5030a = new HashMap();
        this.k = aVar2;
        this.g = com.bytedance.android.live.linkpk.d.h().d;
        this.h = com.bytedance.android.live.linkpk.d.h().e();
    }

    public void a(com.ss.avframework.livestreamv2.c_.b_.e_.a aVar) {
        this.j = aVar;
        this.l.a("rtc_init");
    }

    public String a(int i2, int i3, List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
        this.f5030a.clear();
        int i4 = 0;
        double d2 = 0.0d;
        double d3 = 1.0d;
        if (m.a.a() != null && !m.a.a().isEngineOn()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                com.ss.avframework.livestreamv2.c_.b_.e_.c cVar = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(cVar.b(), this.g)) {
                    cVar.b(1.0d, 1.0d).a(0.0d, 0.0d).a(1).b(0);
                }
            }
            this.l.a(list2);
            return com.bytedance.android.live.liveinteract.api.c_.e.a(list2, this.j, this.f5030a, this.h, this.k.getSeiVer()).toString();
        }
        if (((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene() == 12) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                com.ss.avframework.livestreamv2.c_.b_.e_.c cVar2 = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(it2.next(), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
                boolean isCameraOpen = this.k.isCameraOpen(cVar2.b());
                int position = this.k.getPosition(cVar2.b());
                if (position >= 0) {
                    this.f5030a.put(cVar2.b(), Integer.valueOf(position));
                    cVar2.b(0.3333333432674408d, 0.16562500596046448d).a(isCameraOpen ? b(position) : 1.0d, isCameraOpen ? a(position) : 1.0d).a(isCameraOpen ? 1 : 2).b(true);
                } else {
                    cVar2.b(false);
                }
            }
        } else if (this.k.getSeiVer() == 10) {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                com.ss.avframework.livestreamv2.c_.b_.e_.c cVar3 = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(it3.next(), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(cVar3.b(), this.g)) {
                    cVar3.b(0.781499981880188d, 0.737500011920929d).a(d2, 0.26249998807907104d).a(1).b(i4);
                } else {
                    boolean isCameraOpen2 = this.k.isCameraOpen(cVar3.b());
                    int position2 = this.k.getPosition(cVar3.b());
                    if (position2 >= 0) {
                        this.f5030a.put(cVar3.b(), Integer.valueOf(position2));
                        double d4 = 1.0f - ((6 - position2) * 0.12291667f);
                        com.ss.avframework.livestreamv2.c_.b_.e_.c b2 = cVar3.b(0.218500018119812d, 0.12291666865348816d);
                        double d5 = isCameraOpen2 ? 0.781499981880188d : 1.0d;
                        if (!isCameraOpen2) {
                            d4 = 1.0d;
                        }
                        b2.a(d5, d4).a(isCameraOpen2 ? 1 : 2);
                    }
                }
                i4 = 0;
                d2 = 0.0d;
            }
        } else {
            Iterator it4 = list2.iterator();
            while (it4.hasNext()) {
                com.ss.avframework.livestreamv2.c_.b_.e_.c cVar4 = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(it4.next(), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(cVar4.b(), this.g)) {
                    cVar4.b(d3, d3).a(0.0d, 0.0d).a(1).b(0);
                } else {
                    boolean isCameraOpen3 = this.k.isCameraOpen(cVar4.b());
                    int position3 = this.k.getPosition(cVar4.b());
                    if (position3 >= 0) {
                        this.f5030a.put(cVar4.b(), Integer.valueOf(position3));
                        int i5 = 6 - position3;
                        double d6 = d3 - e;
                        double d7 = f5029c;
                        double d8 = d6 - (i5 * d7);
                        if (i5 > 1) {
                            d8 -= (i5 - 1) * f;
                        }
                        com.ss.avframework.livestreamv2.c_.b_.e_.c b3 = cVar4.b(f5028b, d7);
                        double d9 = isCameraOpen3 ? d : 1.0d;
                        if (!isCameraOpen3) {
                            d8 = 1.0d;
                        }
                        b3.a(d9, d8).a(isCameraOpen3 ? 1 : 2);
                    }
                }
                d3 = 1.0d;
            }
        }
        this.l.a(list2);
        return com.bytedance.android.live.liveinteract.api.c_.e.a(list2, this.j, this.f5030a, this.h, this.k.getSeiVer()).toString();
    }

    private static double a(int i2) {
        return ((i2 / 3) * 0.165625f) + i;
    }

    private static double b(int i2) {
        return (i2 % 3) * 0.33333334f;
    }

    public static com.ss.avframework.livestreamv2.c_.b_.e_.c a(int i2, int i3) {
        i iVar = (i) ZeusTransformUtils.preCheckCast(j.a(i.class), i.class, "com.byted.broadcast.lite");
        if (((iVar == null || iVar.r().c() == null) ? 0 : ((com.bytedance.android.livesdk.chatroom.o.b) ZeusTransformUtils.preCheckCast(iVar.r().c(), com.bytedance.android.livesdk.chatroom.o.b.class, "com.byted.broadcast.lite")).a().a()) == 12) {
            com.ss.avframework.livestreamv2.c_.b_.e_.c cVar = new com.ss.avframework.livestreamv2.c_.b_.e_.c();
            if (i2 < 0) {
                return null;
            }
            cVar.b(0.3333333432674408d, 0.16562500596046448d).a(b(i2), a(i2));
            return cVar;
        }
        if (i3 == 10) {
            com.ss.avframework.livestreamv2.c_.b_.e_.c cVar2 = new com.ss.avframework.livestreamv2.c_.b_.e_.c();
            if (i2 < 0) {
                return null;
            }
            cVar2.b(0.218500018119812d, 0.12291666865348816d).a(0.781499981880188d, 1.0f - ((6 - i2) * 0.12291667f));
            return cVar2;
        }
        com.ss.avframework.livestreamv2.c_.b_.e_.c cVar3 = new com.ss.avframework.livestreamv2.c_.b_.e_.c();
        if (i2 < 0) {
            return null;
        }
        int i4 = 6 - i2;
        double d2 = 1.0d - e;
        double d3 = f5029c;
        double d4 = d2 - (i4 * d3);
        if (i4 > 1) {
            d4 -= (i4 - 1) * f;
        }
        cVar3.b(f5028b, d3).a(d, d4);
        return null;
    }

    public void a() {
        com.bytedance.android.live.liveinteract.plantform.g.b bVar = this.l;
        if (bVar != null) {
            bVar.a();
        }
    }
}
