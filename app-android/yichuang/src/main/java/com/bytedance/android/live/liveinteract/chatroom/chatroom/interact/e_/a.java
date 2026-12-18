package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.liveinteract.api.c_.e;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdk.utils.bg;
import com.ss.avframework.livestreamv2.c_.b_;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: NormalStreamMixer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements b.g {

    /* renamed from: a, reason: collision with root package name */
    private static double f5019a = 78.0d;

    /* renamed from: b, reason: collision with root package name */
    private final int f5020b;

    /* renamed from: c, reason: collision with root package name */
    private double f5021c;
    private double d;
    private double e;
    private double f;
    private double g;
    private InterfaceC0120a h;
    private com.ss.avframework.livestreamv2.c_.b_.e_.a i;
    private e j;

    /* compiled from: NormalStreamMixer.java */
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.e_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface InterfaceC0120a {
        boolean a(String str);

        int b(String str);

        String c(String str);
    }

    public a(a.l lVar, InterfaceC0120a interfaceC0120a) {
        InterfaceC0120a interfaceC0120a2 = (InterfaceC0120a) ZeusTransformUtils.wrapperContextForParams(interfaceC0120a, InterfaceC0120a.class, "com.byted.broadcast.lite");
        this.f5020b = 3;
        this.h = interfaceC0120a2;
        int a2 = lVar.a();
        int b2 = lVar.b();
        double d = (a2 * 1.0f) / 360.0f;
        double d2 = (b2 * 1.0f) / 640.0f;
        double d3 = a2;
        double d4 = (78.0d * d2) / d3;
        this.f5021c = d4;
        double d5 = b2;
        this.d = (f5019a * d2) / d5;
        this.e = (1.0d - d4) - ((9.0d * d) / d3);
        this.f = (90.0d * d) / d5;
        this.g = (d * 6.0d) / d5;
        this.j = new e();
    }

    public void a(com.ss.avframework.livestreamv2.c_.b_.e_.a aVar) {
        this.i = aVar;
    }

    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean, int] */
    public String a(int i, int i2, List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list) {
        String str;
        String str2;
        Iterator<com.ss.avframework.livestreamv2.c_.b_.e_.c> it;
        List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        String str3 = com.bytedance.android.live.linkpk.d.h().d;
        String b2 = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
        HashMap hashMap = new HashMap();
        hashMap.put(NotificationCompat.CATEGORY_EVENT, "mixStream");
        hashMap.put("selfInteractId", String.valueOf(str3));
        j.b().a("ttlive_pk", hashMap);
        Iterator<com.ss.avframework.livestreamv2.c_.b_.e_.c> it2 = list2.iterator();
        var r6 = 0;
        int i3 = 0;
        while (it2.hasNext()) {
            com.ss.avframework.livestreamv2.c_.b_.e_.c cVar = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(it2.next(), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
            if (TextUtils.equals(cVar.b(), str3)) {
                cVar.a(1).b(1.0d, 1.0d).a(0.0d, 0.0d).b((boolean) r6).a(bg.a(b2)).b((int) r6);
                str = str3;
                str2 = b2;
                it = it2;
            } else {
                int i4 = i3 + 1;
                double d = (1.0d - this.f) - (i4 * this.d);
                i3 = i4;
                if (i3 > 1) {
                    str = str3;
                    str2 = b2;
                    d -= (i3 - 1) * this.g;
                } else {
                    str = str3;
                    str2 = b2;
                }
                it = it2;
                cVar.a(this.h.b(cVar.b())).b(this.f5021c, this.d).a(this.e, d).a(bg.a(this.h.c(cVar.b()))).b(!this.h.a(cVar.b()) ? 1 : 0);
            }
            b2 = str2;
            it2 = it;
            str3 = str;
            r6 = 0;
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ANCHOR_SEI_UPDATE_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return this.j.a(list2, this.i, com.bytedance.android.live.linkpk.d.h().e()).toString();
        }
        return e.b(list2, this.i, com.bytedance.android.live.linkpk.d.h().e()).toString();
    }
}
