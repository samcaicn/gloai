package com.ss.android.ugc.effectmanager;

import com.ss.android.ugc.effectmanager.effect.b.f;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: EffectManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e {
    private EffectPlatform a;

    public boolean a(d dVar) {
        this.a = new EffectPlatform(dVar.a());
        return true;
    }

    public void a(String str, com.ss.android.ugc.effectmanager.effect.b.a aVar) {
        a(str, null, 0, null, (com.ss.android.ugc.effectmanager.effect.b.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.ugc.effectmanager.effect.b.a.class, "com.byted.broadcast.lite"));
    }

    public void a(String str, boolean z, com.ss.android.ugc.effectmanager.effect.b.c cVar) {
        this.a.a(str, z, null, com.ss.android.ugc.effectmanager.knadapt.e.a((com.ss.android.ugc.effectmanager.effect.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.android.ugc.effectmanager.effect.b.c.class, "com.byted.broadcast.lite")));
    }

    public void a(String str, com.ss.android.ugc.effectmanager.effect.b.c cVar) {
        this.a.a(str, com.ss.android.ugc.effectmanager.knadapt.e.a((com.ss.android.ugc.effectmanager.effect.b.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.ss.android.ugc.effectmanager.effect.b.c.class, "com.byted.broadcast.lite")));
    }

    private void a(String str, String str2, int i, Map<String, String> map, com.ss.android.ugc.effectmanager.effect.b.a aVar) {
        this.a.a(str, str2, i, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), com.ss.android.ugc.effectmanager.knadapt.e.a((com.ss.android.ugc.effectmanager.effect.b.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.ugc.effectmanager.effect.b.a.class, "com.byted.broadcast.lite")));
    }

    public void a(Effect effect, com.ss.android.ugc.effectmanager.effect.b.d dVar) {
        this.a.a(effect, com.ss.android.ugc.effectmanager.knadapt.e.a((com.ss.android.ugc.effectmanager.effect.b.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.android.ugc.effectmanager.effect.b.d.class, "com.byted.broadcast.lite")));
    }

    public boolean a(Effect effect) {
        return this.a.a(effect);
    }

    public EffectPlatform a() {
        return this.a;
    }

    public boolean b(Effect effect) {
        return this.a.b(effect);
    }

    public void c(Effect effect) {
        this.a.c(effect);
    }

    public void a(String str, String str2, f fVar) {
        this.a.a(str, str2, com.ss.android.ugc.effectmanager.knadapt.e.a((f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, "com.byted.broadcast.lite")));
    }

    public void a(String str, String str2, com.ss.android.ugc.effectmanager.effect.b.e eVar) {
        this.a.a(str, str2, com.ss.android.ugc.effectmanager.knadapt.e.a((com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite")));
    }
}
