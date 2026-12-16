package com.bytedance.android.live.effect.sticker.a;

import android.content.Context;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.i;
import com.bytedance.android.live.effect.sticker.a.b;
import com.bytedance.android.live.effect.sticker.d;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.effectmanager.effect.b.c;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* compiled from: LiveStickerComposerPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends a {

    /* renamed from: a, reason: collision with root package name */
    private final List<i.c> f4089a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final Map<String, EffectChannelResponse> f4090b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final Map<String, EffectCategoryResponse> f4091c = new HashMap();
    private final Map<String, Object> d = new HashMap();

    static /* synthetic */ void a(b bVar, AtomicBoolean atomicBoolean, String str, c cVar, boolean z) {
        bVar.a(atomicBoolean, str, (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite"), z);
    }

    public void a(String str, i.c cVar) {
        a(str, (i.c) ZeusTransformUtils.wrapperContextForParams(cVar, i.c.class, "com.byted.broadcast.lite"), true);
    }

    public void a(String str, i.c cVar, boolean z) {
        i.c cVar2 = (i.c) ZeusTransformUtils.wrapperContextForParams(cVar, i.c.class, "com.byted.broadcast.lite");
        if (this.f4090b.containsKey(str)) {
            Iterator<i.c> it = this.f4089a.iterator();
            while (it.hasNext()) {
                i.c cVar3 = (i.c) ZeusTransformUtils.preCheckCast(it.next(), i.c.class, "com.byted.broadcast.lite");
                if (cVar3 != null) {
                    cVar3.a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(this.f4090b.get(str), EffectChannelResponse.class, "com.byted.broadcast.lite"));
                    if (ZeusTransformUtils.instanceOf(cVar3, i.d.class)) {
                        ((i.d) ZeusTransformUtils.preCheckCast(cVar3, i.d.class, "com.byted.broadcast.lite")).a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(this.f4090b.get(str), EffectChannelResponse.class, "com.byted.broadcast.lite"), false);
                    }
                }
            }
            if (cVar2 != null) {
                cVar2.a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(this.f4090b.get(str), EffectChannelResponse.class, "com.byted.broadcast.lite"));
                if (ZeusTransformUtils.instanceOf(cVar2, i.d.class)) {
                    ((i.d) ZeusTransformUtils.preCheckCast(cVar2, i.d.class, "com.byted.broadcast.lite")).a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(this.f4090b.get(str), EffectChannelResponse.class, "com.byted.broadcast.lite"), false);
                    return;
                }
                return;
            }
            return;
        }
        if (a() == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        d a2 = a(str);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this, str, atomicBoolean, a2, z, cVar2);
        a2.c();
        if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            a().a(str, new com.ss.android.ugc.effectmanager.effect.b.a(this, atomicBoolean, str, anonymousClass1) { // from class: com.bytedance.android.live.effect.sticker.a.b.2

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ AtomicBoolean f4095a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ String f4096b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ c f4097c;
                final /* synthetic */ b d;

                {
                    c cVar4 = (c) ZeusTransformUtils.wrapperContextForParams(anonymousClass1, c.class, "com.byted.broadcast.lite");
                    this.d = this;
                    this.f4097c = cVar4;
                }

                public void a(boolean z2) {
                    b.a(this.d, this.f4095a, this.f4096b, this.f4097c, z2);
                }

                public void a(com.ss.android.ugc.effectmanager.common.c.a aVar) {
                    b.a(this.d, this.f4095a, this.f4096b, this.f4097c, true);
                }
            });
        } else {
            a(atomicBoolean, str, anonymousClass1, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveStickerComposerPresenter.java */
    /* renamed from: com.bytedance.android.live.effect.sticker.a.b$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class AnonymousClass1 implements c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f4092a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f4093b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f4094c;
        final /* synthetic */ boolean d;
        final /* synthetic */ i.c e;
        final /* synthetic */ b f;

        AnonymousClass1(b bVar, String str, AtomicBoolean atomicBoolean, d dVar, boolean z, i.c cVar) {
            i.c cVar2 = (i.c) ZeusTransformUtils.wrapperContextForParams(cVar, i.c.class, "com.byted.broadcast.lite");
            this.f = bVar;
            this.f4092a = str;
            this.f4093b = atomicBoolean;
            this.f4094c = dVar;
            this.d = z;
            this.e = cVar2;
        }

        public /* synthetic */ void a(Object obj) {
            a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(obj, EffectChannelResponse.class, "com.byted.broadcast.lite"));
        }

        public void a(EffectChannelResponse effectChannelResponse) {
            if (effectChannelResponse != null) {
                if (Lists.isEmpty(effectChannelResponse.getCategoryResponseList()) && Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                    return;
                }
                this.f.f4090b.put(this.f4092a, effectChannelResponse);
                if (this.f4093b.get()) {
                    this.f4094c.a();
                }
                Iterator it = this.f.f4089a.iterator();
                while (it.hasNext()) {
                    i.c cVar = (i.c) ZeusTransformUtils.preCheckCast(it.next(), i.c.class, "com.byted.broadcast.lite");
                    if (cVar != null) {
                        cVar.a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(this.f.f4090b.get(this.f4092a), EffectChannelResponse.class, "com.byted.broadcast.lite"));
                        if (ZeusTransformUtils.instanceOf(cVar, i.d.class)) {
                            ((i.d) ZeusTransformUtils.preCheckCast(cVar, i.d.class, "com.byted.broadcast.lite")).a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(this.f.f4090b.get(this.f4092a), EffectChannelResponse.class, "com.byted.broadcast.lite"), this.f4093b.get());
                        }
                    }
                }
                if (this.d) {
                    LiveEffectContext.g().a(effectChannelResponse.getPanel(), effectChannelResponse.getAllCategoryEffects(), new Function1() { // from class: com.bytedance.android.live.effect.sticker.a.-$$Lambda$b$1$vmUZMzlStJ_u3y76jy3ShaErL7I
                        public final Object invoke(Object obj) {
                            Boolean a2;
                            a2 = b.AnonymousClass1.this.a((Effect) obj);
                            return a2;
                        }
                    });
                }
                i.c cVar2 = this.e;
                if (cVar2 != null) {
                    cVar2.a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(this.f.f4090b.get(this.f4092a), EffectChannelResponse.class, "com.byted.broadcast.lite"));
                    if (ZeusTransformUtils.instanceOf(this.e, i.d.class)) {
                        ((i.d) ZeusTransformUtils.preCheckCast(this.e, i.d.class, "com.byted.broadcast.lite")).a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(this.f.f4090b.get(this.f4092a), EffectChannelResponse.class, "com.byted.broadcast.lite"), this.f4093b.get());
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Boolean a(Effect effect) {
            return Boolean.valueOf(this.f.a(effect));
        }

        public void a(com.ss.android.ugc.effectmanager.common.c.a aVar) {
            if (this.f4093b.get()) {
                this.f4094c.a(aVar.b(), aVar.a());
            }
            Iterator it = this.f.f4089a.iterator();
            while (it.hasNext()) {
                i.c cVar = (i.c) ZeusTransformUtils.preCheckCast(it.next(), i.c.class, "com.byted.broadcast.lite");
                if (cVar != null) {
                    cVar.a();
                }
            }
            i.c cVar2 = this.e;
            if (cVar2 != null) {
                cVar2.a();
            }
        }
    }

    private void a(AtomicBoolean atomicBoolean, String str, c cVar, boolean z) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        atomicBoolean.set(z);
        if (z) {
            a().a(str, false, cVar2);
        } else {
            atomicBoolean.set(false);
            a().a(str, new c(this, cVar2, atomicBoolean, str) { // from class: com.bytedance.android.live.effect.sticker.a.b.3

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ c f4098a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ AtomicBoolean f4099b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ String f4100c;
                final /* synthetic */ b d;

                {
                    c cVar3 = (c) ZeusTransformUtils.wrapperContextForParams(cVar2, c.class, "com.byted.broadcast.lite");
                    this.d = this;
                    this.f4098a = cVar3;
                    this.f4099b = atomicBoolean;
                    this.f4100c = str;
                }

                public /* synthetic */ void a(Object obj) {
                    a((EffectChannelResponse) ZeusTransformUtils.preCheckCast(obj, EffectChannelResponse.class, "com.byted.broadcast.lite"));
                }

                public void a(EffectChannelResponse effectChannelResponse) {
                    this.f4098a.a(effectChannelResponse);
                }

                public void a(com.ss.android.ugc.effectmanager.common.c.a aVar) {
                    b.a(this.d, this.f4099b, this.f4100c, this.f4098a, true);
                }
            });
        }
    }

    @Override // com.bytedance.android.live.effect.sticker.a.a
    public void b() {
        super.b();
        this.d.clear();
        this.f4089a.clear();
        this.f4090b.clear();
        this.f4091c.clear();
    }
}
