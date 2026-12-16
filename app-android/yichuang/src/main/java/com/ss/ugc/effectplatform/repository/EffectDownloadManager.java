package com.ss.ugc.effectplatform.repository;

import c.a.a.b;
import c.a.a.c;
import c.a.b.a.a;
import com.ss.ugc.effectplatform.listener.IFetchEffectListener;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.d;
import com.ss.ugc.effectplatform.util.EffectUtilKt;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import kotlin.text.n;

/* compiled from: EffectDownloadManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\tJ\u0010\u0010\u000e\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0006J\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010J\u0006\u0010\u0011\u001a\u00020\u000bJ\u0018\u0010\u0012\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0016\u001a\u00020\u00172\b\u0010\f\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J \u0010\u001a\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0006R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/ss/ugc/effectplatform/repository/EffectDownloadManager;", "", "()V", "downloadingEffects", "Lbytekn/foundation/collections/SharedMutableMap;", "", "Lcom/ss/ugc/effectplatform/model/Effect;", "downloadingEffectsListener", "Lbytekn/foundation/collections/SharedMutableSet;", "Lcom/ss/ugc/effectplatform/listener/IFetchEffectListener;", "addDownloadListener", "", "effect", "iFetchEffectListener", "addDownloadingEffects", "currentDownloadingEffects", "", "destroy", "failedDownloadEffect", "e", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "finishDownloadEffect", "isDownloaded", "", "isDownloading", "effectMd5", "onEffectDownloadProgressChange", "progress", "", "totalSize", "", "startDownloadEffect", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.i.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectDownloadManager {
    public static final EffectDownloadManager a = new EffectDownloadManager();
    private static final b<String, Effect> b = new b<>(true);
    private static final b<String, c<IFetchEffectListener>> c = new b<>(true);

    private EffectDownloadManager() {
    }

    public final boolean a(String str) {
        if (str != null) {
            return b.containsKey(str);
        }
        return false;
    }

    public final boolean a(Effect effect) {
        boolean z = false;
        if (effect != null && !n.a((CharSequence) ZeusTransformUtils.preCheckCast(effect.getId(), CharSequence.class, "com.byted.broadcast.lite"))) {
            if (a(d.a(effect))) {
                return false;
            }
            z = c.a.d.a.d.a.f(effect.getUnzipPath());
            if (z) {
                long a2 = a.a.a();
                boolean a3 = EffectUtilKt.a(effect.getUnzipPath());
                c.a.e.b.a.a("checkEffect", "checkEffectChildrenFile effect: " + effect.getEffect_id() + ", name: " + effect.getName() + ", result: " + a3 + ", time cost: " + (a.a.a() - a2));
                return a3;
            }
        }
        return z;
    }

    public final List<Effect> a() {
        return s.l((Iterable) ZeusTransformUtils.preCheckCast(b.values(), Iterable.class, "com.byted.broadcast.lite"));
    }

    public final void b(Effect effect) {
        String a2;
        if (effect == null || (a2 = d.a(effect)) == null) {
            return;
        }
        c cVar = (c) ZeusTransformUtils.preCheckCast(c.get(a2), c.class, "com.byted.broadcast.lite");
        if (cVar != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(cVar, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IFetchEffectListener) ZeusTransformUtils.preCheckCast(it.next(), IFetchEffectListener.class, "com.byted.broadcast.lite")).a((IFetchEffectListener) effect);
            }
        }
        c.remove(a2);
        b.remove(a2);
    }

    public final void a(Effect effect, int i, long j) {
        String a2;
        c cVar;
        if (effect == null || (a2 = d.a(effect)) == null || (cVar = (c) ZeusTransformUtils.preCheckCast(c.get(a2), c.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(cVar, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IFetchEffectListener) ZeusTransformUtils.preCheckCast(it.next(), IFetchEffectListener.class, "com.byted.broadcast.lite")).a(effect, i, j);
        }
    }

    public final void a(Effect effect, ExceptionResult e2) {
        String a2;
        l.d(e2, "e");
        if (effect == null || (a2 = d.a(effect)) == null) {
            return;
        }
        c cVar = (c) ZeusTransformUtils.preCheckCast(c.get(a2), c.class, "com.byted.broadcast.lite");
        if (cVar != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(cVar, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((IFetchEffectListener) ZeusTransformUtils.preCheckCast(it.next(), IFetchEffectListener.class, "com.byted.broadcast.lite")).a(effect, e2);
            }
        }
        c.remove(a2);
        b.remove(a2);
    }

    public final void c(Effect effect) {
        String a2;
        c cVar;
        if (effect == null || (a2 = d.a(effect)) == null || (cVar = (c) ZeusTransformUtils.preCheckCast(c.get(a2), c.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(cVar, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((IFetchEffectListener) ZeusTransformUtils.preCheckCast(it.next(), IFetchEffectListener.class, "com.byted.broadcast.lite")).a(effect);
        }
    }

    public final void d(Effect effect) {
        String a2;
        if (effect == null || (a2 = d.a(effect)) == null) {
            return;
        }
        ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, "com.byted.broadcast.lite")).put(a2, effect);
    }

    public final void a(Effect effect, IFetchEffectListener iFetchEffectListener) {
        String a2;
        IFetchEffectListener iFetchEffectListener2 = (IFetchEffectListener) ZeusTransformUtils.wrapperContextForParams(iFetchEffectListener, IFetchEffectListener.class, "com.byted.broadcast.lite");
        l.d(iFetchEffectListener2, "iFetchEffectListener");
        if (!a(effect != null ? d.a(effect) : null)) {
            if (a(effect)) {
                iFetchEffectListener2.a((IFetchEffectListener) effect);
            }
        } else {
            if (effect == null || (a2 = d.a(effect)) == null) {
                return;
            }
            Map map = (Map) ZeusTransformUtils.preCheckCast(c, Map.class, "com.byted.broadcast.lite");
            Object obj = map.get(a2);
            if (obj == null) {
                obj = new c(true);
                map.put(a2, obj);
            }
            ((c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite")).add(iFetchEffectListener2);
        }
    }
}
