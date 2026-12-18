package com.bytedance.android.live.liveinteract.multianchor;

import android.text.TextUtils;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.common.utility.Lists;
import com.ss.avframework.livestreamv2.c_.b_;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: MultiAnchorStreamMixer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d implements b.g {

    /* renamed from: a, reason: collision with root package name */
    public static final double f5584a = ((Float) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PK_TOP_MARGIN_RADIO.getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() + 0.17d;

    /* renamed from: c, reason: collision with root package name */
    private com.ss.avframework.livestreamv2.c_.b_.e_.a f5586c;

    /* renamed from: b, reason: collision with root package name */
    private HashMap<String, Boolean> f5585b = new HashMap<>();
    private com.bytedance.android.live.liveinteract.api.c_.e d = new com.bytedance.android.live.liveinteract.api.c_.e();
    private String e = com.bytedance.android.live.linkpk.c.h().b();

    public d(com.ss.avframework.livestreamv2.c_.b_.e_.a aVar) {
        this.f5586c = aVar;
    }

    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v11 */
    public String a(int i, int i2, List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list) {
        long j;
        List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2.size() > 4) {
            com.bytedance.android.live.liveinteract.api.c_.c.a("multi_anchor_too_much", new HashMap(), com.bytedance.android.live.linkpk.c.h());
        }
        int i3 = 0;
        if (TextUtils.isEmpty(this.e) && !Lists.isEmpty(list2) && list2.get(0) != null) {
            this.e = ((com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(list2.get(0), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite")).b();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("self", this.e);
        StringBuilder sb = new StringBuilder();
        Iterator<com.ss.avframework.livestreamv2.c_.b_.e_.c> it = list2.iterator();
        while (it.hasNext()) {
            sb.append(((com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(it.next(), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite")).b());
            sb.append("，");
        }
        hashMap.put("regions", sb.toString());
        j.b().a("ttlive_anchor", hashMap);
        double d = 0.0d;
        var r10 = 1;
        if (list2.size() == 1) {
            com.ss.avframework.livestreamv2.c_.b_.e_.c cVar = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(list2.get(0), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
            cVar.a(1).a(0.0d, 0.0d).b(1.0d, 1.0d).b(true);
            cVar.b(a(cVar.b()));
        } else if (list2.size() == 2) {
            while (i3 < list2.size()) {
                com.ss.avframework.livestreamv2.c_.b_.e_.c cVar2 = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(list2.get(i3), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(this.e, cVar2.b())) {
                    cVar2.a(1).a(d, f5584a).b(0.49583333333333335d, 0.40286458333333336d).b(true);
                    cVar2.b(a(cVar2.b()));
                } else {
                    cVar2.a(1).a(0.5041666666666667d, f5584a).b(0.49583333333333335d, 0.40286458333333336d).b(true);
                    cVar2.b(a(cVar2.b()));
                    cVar2.c(com.bytedance.android.live.linkpk.c.h().ad.contains(cVar2.b()));
                }
                i3++;
                d = 0.0d;
            }
        } else if (list2.size() == 3) {
            int i4 = 0;
            while (i3 < list2.size()) {
                com.ss.avframework.livestreamv2.c_.b_.e_.c cVar3 = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(list2.get(i3), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(this.e, ((com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(list2.get(i3), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite")).b())) {
                    cVar3.a(1).a(0.0d, f5584a).b(0.49583333333333335d, 0.49583333333333335d).b(true);
                    cVar3.b(a(cVar3.b()));
                } else {
                    cVar3.a(1).a(0.5041666666666667d, f5584a + (i4 * 0.25026041666666665d)).b(0.49583333333333335d, 0.24557291666666667d).b(true);
                    cVar3.b(a(cVar3.b()));
                    cVar3.c(com.bytedance.android.live.linkpk.c.h().ad.contains(cVar3.b()));
                    i4++;
                }
                i3++;
            }
        } else if (list2.size() >= 4) {
            int i5 = 0;
            int i6 = 0;
            while (i5 < list2.size()) {
                com.ss.avframework.livestreamv2.c_.b_.e_.c cVar4 = (com.ss.avframework.livestreamv2.c_.b_.e_.c) ZeusTransformUtils.preCheckCast(list2.get(i5), com.ss.avframework.livestreamv2.c_.b_.e_.c.class, "com.byted.broadcast.lite");
                if (TextUtils.equals(this.e, cVar4.b())) {
                    cVar4.a((int) r10).a(0.0d, f5584a).b(0.49583333333333335d, 0.24557291666666667d).b((boolean) r10);
                    cVar4.b(a(cVar4.b()));
                    j = 4607182418800017408L;
                } else {
                    if (i6 == 0) {
                        cVar4.a((int) r10).a(0.5041666666666667d, f5584a).b(0.49583333333333335d, 0.24557291666666667d).b(true);
                        cVar4.b(a(cVar4.b()));
                    } else if (i6 == 1) {
                        cVar4.a(1).a(0.5041666666666667d, f5584a + 0.0046875d + 0.24557291666666667d).b(0.49583333333333335d, 0.24557291666666667d).b(true);
                        cVar4.b(a(cVar4.b()));
                    } else {
                        if (i6 == 2) {
                            cVar4.a(1).a(0.0d, f5584a + 0.0046875d + 0.24557291666666667d).b(0.49583333333333335d, 0.24557291666666667d).b(true);
                            cVar4.b(a(cVar4.b()));
                            j = 4607182418800017408L;
                        } else {
                            j = 4607182418800017408L;
                            cVar4.a(1).a(1.0d, 1.0d).b(0.01d, 0.01d).b(false);
                        }
                        cVar4.c(com.bytedance.android.live.linkpk.c.h().ad.contains(cVar4.b()));
                        i6++;
                    }
                    j = 4607182418800017408L;
                    cVar4.c(com.bytedance.android.live.linkpk.c.h().ad.contains(cVar4.b()));
                    i6++;
                }
                i5++;
                r10 = 1;
            }
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.ANCHOR_SEI_DE_DUPLICATION_OPT_ENABLE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return String.valueOf(this.d.a(list2, this.f5586c, com.bytedance.android.live.linkpk.c.h().f4368c));
        }
        return String.valueOf(com.bytedance.android.live.liveinteract.api.c_.e.b(list2, this.f5586c, com.bytedance.android.live.linkpk.c.h().f4368c));
    }

    private int a(String str) {
        Boolean bool;
        if (!this.f5585b.containsKey(str) || (bool = (Boolean) ZeusTransformUtils.preCheckCast(this.f5585b.get(str), Boolean.class, "com.byted.broadcast.lite")) == null) {
            return 0;
        }
        return bool.booleanValue() ? 1 : 0;
    }

    public void a(String str, Boolean bool) {
        this.f5585b.put(str, Boolean.valueOf(!bool.booleanValue()));
    }
}
