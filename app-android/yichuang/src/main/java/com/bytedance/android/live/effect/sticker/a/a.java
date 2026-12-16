package com.bytedance.android.live.effect.sticker.a;

import android.text.TextUtils;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.api.i;
import com.bytedance.android.live.effect.sticker.a.a;
import com.bytedance.android.live.effect.sticker.c;
import com.bytedance.android.live.effect.sticker.d;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.e;
import com.ss.android.ugc.effectmanager.effect.b.f;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: AbsBaseLiveStickerPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class a implements i {

    /* renamed from: a, reason: collision with root package name */
    private final e f4083a = LiveEffectContext.f().a();

    /* renamed from: b, reason: collision with root package name */
    private final List<i.a> f4084b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final List<String> f4085c = new ArrayList();

    private boolean b(String str) {
        return false;
    }

    public e a() {
        return this.f4083a;
    }

    public boolean a(Sticker sticker) {
        if (sticker == null) {
            return true;
        }
        if (com.ss.android.ugc.effectmanager.b.a()) {
            return com.ss.android.ugc.effectmanager.b.b().a(this.f4083a, com.bytedance.android.live.effect.sticker.e.c(sticker));
        }
        return this.f4083a.a(com.bytedance.android.live.effect.sticker.e.c(sticker));
    }

    public boolean a(Effect effect) {
        if (effect == null) {
            return true;
        }
        if (com.ss.android.ugc.effectmanager.b.a()) {
            return com.ss.android.ugc.effectmanager.b.b().a(this.f4083a, effect);
        }
        return this.f4083a.a(effect);
    }

    public void a(String str, Sticker sticker, i.a aVar) {
        i.a aVar2 = (i.a) ZeusTransformUtils.wrapperContextForParams(aVar, i.a.class, "com.byted.broadcast.lite");
        if (sticker == null || sticker.getEffect() == null || sticker.getEffect().getFileUrl() == null || sticker.getEffect().getFileUrl().getUrlList() == null || sticker.getEffect().getFileUrl().getUrlList().isEmpty() || a(sticker) || b(sticker.getUnzipPath())) {
            return;
        }
        d a2 = a(str);
        a2.e();
        this.f4083a.a(com.bytedance.android.live.effect.sticker.e.c(sticker), new AnonymousClass1(this, a2, str, aVar2));
        sticker.setDownloading(true);
        Iterator<i.a> it = this.f4084b.iterator();
        while (it.hasNext()) {
            ((i.a) ZeusTransformUtils.preCheckCast(it.next(), i.a.class, "com.byted.broadcast.lite")).a(str, sticker);
        }
        if (aVar2 != null) {
            aVar2.a(str, sticker);
        }
    }

    /* compiled from: AbsBaseLiveStickerPresenter.java */
    /* renamed from: com.bytedance.android.live.effect.sticker.a.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    class AnonymousClass1 implements com.ss.android.ugc.effectmanager.effect.b.b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f4086a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4087b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ i.a f4088c;
        final /* synthetic */ a d;

        public void b(Effect effect) {
        }

        AnonymousClass1(a aVar, d dVar, String str, i.a aVar2) {
            i.a aVar3 = (i.a) ZeusTransformUtils.wrapperContextForParams(aVar2, i.a.class, "com.byted.broadcast.lite");
            this.d = aVar;
            this.f4086a = dVar;
            this.f4087b = str;
            this.f4088c = aVar3;
        }

        public /* synthetic */ void a(Object obj) {
            a((Effect) ZeusTransformUtils.preCheckCast(obj, Effect.class, "com.byted.broadcast.lite"));
        }

        public void a(Effect effect) {
            Sticker a2 = com.bytedance.android.live.effect.sticker.e.a(effect);
            a2.setDownloading(false);
            a2.setDownloaded(true);
            this.f4086a.b();
            Iterator it = this.d.f4084b.iterator();
            while (it.hasNext()) {
                ((i.a) ZeusTransformUtils.preCheckCast(it.next(), i.a.class, "com.byted.broadcast.lite")).b(this.f4087b, a2);
            }
            i.a aVar = this.f4088c;
            if (aVar != null) {
                aVar.b(this.f4087b, a2);
            }
        }

        public void a(Effect effect, final com.ss.android.ugc.effectmanager.common.c.a aVar) {
            this.d.f4083a.c(effect);
            final Sticker a2 = com.bytedance.android.live.effect.sticker.e.a(effect);
            a2.setDownloading(false);
            this.f4086a.b(aVar.b(), aVar.a());
            Iterator it = this.d.f4084b.iterator();
            while (it.hasNext()) {
                final i.a aVar2 = (i.a) ZeusTransformUtils.preCheckCast(it.next(), i.a.class, "com.byted.broadcast.lite");
                Scheduler mainThread = AndroidSchedulers.mainThread();
                final String str = this.f4087b;
                mainThread.scheduleDirect(new Runnable() { // from class: com.bytedance.android.live.effect.sticker.a.-$$Lambda$a$1$-F1gpR3I8S4ZKC8XdYdEvYDcf-w
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.AnonymousClass1.b(i.a.this, str, a2, aVar);
                    }
                });
            }
            if (this.f4088c != null) {
                Scheduler mainThread2 = AndroidSchedulers.mainThread();
                final i.a aVar3 = this.f4088c;
                final String str2 = this.f4087b;
                mainThread2.scheduleDirect(new Runnable() { // from class: com.bytedance.android.live.effect.sticker.a.-$$Lambda$a$1$b3vf7EQrBASzlpMNabIwVzsKOJk
                    @Override // java.lang.Runnable
                    public final void run() {
                        a.AnonymousClass1.a(i.a.this, str2, a2, aVar);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void b(i.a aVar, String str, Sticker sticker, com.ss.android.ugc.effectmanager.common.c.a aVar2) {
            ((i.a) ZeusTransformUtils.wrapperContextForParams(aVar, i.a.class, "com.byted.broadcast.lite")).a(str, sticker, aVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void a(i.a aVar, String str, Sticker sticker, com.ss.android.ugc.effectmanager.common.c.a aVar2) {
            ((i.a) ZeusTransformUtils.wrapperContextForParams(aVar, i.a.class, "com.byted.broadcast.lite")).a(str, sticker, aVar2);
        }

        public void a(Effect effect, int i, long j) {
            if (ZeusTransformUtils.instanceOf(this.f4088c, i.b.class)) {
                ((i.b) ZeusTransformUtils.preCheckCast(this.f4088c, i.b.class, "com.byted.broadcast.lite")).a(this.f4087b, i, j);
            }
        }
    }

    public d a(String str) {
        if (StickerPanel.f3815b.equals(str)) {
            return new com.bytedance.android.live.effect.sticker.a();
        }
        if (StickerPanel.f3816c.equals(str)) {
            return new com.bytedance.android.live.effect.sticker.b();
        }
        if (StickerPanel.g.containsKey(str)) {
            return new c((String) ZeusTransformUtils.preCheckCast(StickerPanel.g.get(str), String.class, "com.byted.broadcast.lite"));
        }
        return new d();
    }

    public void a(String str, String str2, com.ss.android.ugc.effectmanager.effect.b.e eVar) {
        com.ss.android.ugc.effectmanager.effect.b.e eVar2 = (com.ss.android.ugc.effectmanager.effect.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.ss.android.ugc.effectmanager.effect.b.e.class, "com.byted.broadcast.lite");
        if (eVar2 == null) {
            return;
        }
        if (this.f4083a == null || str == null || str2 == null || TextUtils.equals("NULL", str2.toUpperCase())) {
            eVar2.a();
        } else {
            this.f4083a.a(str, str2, eVar2);
        }
    }

    public void a(String str, String str2, f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, "com.byted.broadcast.lite");
        e eVar = this.f4083a;
        if (eVar != null) {
            eVar.a(str, str2, fVar2);
        }
    }

    public void b() {
        this.f4085c.clear();
        this.f4084b.clear();
    }
}
