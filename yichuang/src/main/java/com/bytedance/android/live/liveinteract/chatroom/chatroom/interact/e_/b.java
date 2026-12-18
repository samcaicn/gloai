package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_;

import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.api.c_.e;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.ss.avframework.livestreamv2.c_.b_;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PkStreamMixer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b implements b.g {

    /* renamed from: a, reason: collision with root package name */
    private double f5022a;

    /* renamed from: b, reason: collision with root package name */
    private double f5023b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5024c = true;
    private boolean d = true;
    private com.ss.avframework.livestreamv2.c_.b_.e_.a e;
    private e f;

    public b(a.l lVar) {
        int a2 = lVar.a();
        int b2 = lVar.b();
        this.f5022a = ((Float) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PK_TOP_MARGIN_RADIO.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() + 0.17000000178813934d;
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PK_STREAM_SIZE_OPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.f5023b = ((a2 * 0.5d) * 16.0d) / (b2 * 9);
        } else {
            this.f5023b = ((a2 * 0.5d) * 13.0d) / (b2 * 9);
        }
        this.f = new e();
    }

    public void a(com.ss.avframework.livestreamv2.c_.b_.e_.a aVar) {
        this.e = aVar;
    }

    public String a(int i, int i2, List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list) {
        List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        String str = com.bytedance.android.live.linkpk.c.h().o;
        ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
        boolean z = com.bytedance.android.live.linkpk.c.h().aA;
        String str2 = com.bytedance.android.live.linkpk.c.h().e;
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        if (h.bf && ((h.i && !h.bk) || (!h.i && !h.bj))) {
            list2.clear();
            return e.b(new ArrayList(), this.e, com.bytedance.android.live.linkpk.c.h().f4368c).toString();
        }
        Iterator<com.ss.avframework.livestreamv2.c_.b_.e_.c> it = list2.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            com.ss.avframework.livestreamv2.c_.b_.e_.c cVar = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
            if (TextUtils.equals(cVar.b(), str) || (str == null && i3 == 0)) {
                cVar.a(1).b(!this.f5024c ? 1 : 0).b(false);
                if (list2.size() <= 1) {
                    cVar.b(1.0d, 1.0d).a(0.0d, 0.0d);
                } else {
                    cVar.b(0.5d, this.f5023b).a(0.0d, this.f5022a);
                }
            } else {
                if (com.bytedance.android.live.linkpk.c.h().f4368c != 0) {
                    com.bytedance.android.live.linkpk.c.h().h = cVar.b();
                }
                if (list2.size() <= 1) {
                    cVar.b(1.0d, 1.0d).a(0.0d, 0.0d);
                } else {
                    cVar.b(0.5d, this.f5023b).a(0.5d, this.f5022a);
                }
                cVar.a(1).c(z).b(1 ^ (this.d ? 1 : 0));
            }
            i3++;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ANCHOR_SEI_DE_DUPLICATION_OPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return this.f.a(list2, this.e, com.bytedance.android.live.linkpk.c.h().f4368c).toString();
        }
        return e.b(list2, this.e, com.bytedance.android.live.linkpk.c.h().f4368c).toString();
    }

    public void a(boolean z) {
        this.f5024c = z;
    }

    public void b(boolean z) {
        this.d = z;
    }
}
