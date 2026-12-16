package com.bytedance.android.live.effect.composer;

import android.content.Context;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.LiveComposerUtils;
import com.bytedance.android.live.effect.api.ILiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.api.j;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.live.effect.sticker.e;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: LiveComposerManagerB.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 U2\u00020\u0001:\u0001UB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130 H\u0002J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u000fH\u0016J\u0018\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0007H\u0017J;\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0002\u0010+J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0015H\u0016J\u0012\u0010-\u001a\u0004\u0018\u00010\u00072\u0006\u0010.\u001a\u00020\u0013H\u0002J\u0010\u0010/\u001a\u0002002\u0006\u0010$\u001a\u00020\u0005H\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070 2\u0006\u0010$\u001a\u00020\u0005H\u0016J\"\u00102\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007\u0018\u00010303H\u0016J\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\u00070 2\u0006\u0010$\u001a\u00020\u0005H\u0016J\u001f\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0005H\u0016¢\u0006\u0002\u00108J\u0010\u00109\u001a\u00020'2\u0006\u0010$\u001a\u00020\u0005H\u0016J\u0010\u0010:\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010;\u001a\u00020'2\f\u0010<\u001a\b\u0012\u0004\u0012\u0002000 2\f\u0010=\u001a\b\u0012\u0004\u0012\u0002000 H\u0002J\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020'H\u0016J\b\u0010?\u001a\u00020\u001eH\u0016J\u0010\u0010@\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u000fH\u0016J\u0010\u0010A\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u0005H\u0016J\u0018\u0010A\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'H\u0002J\u0018\u0010B\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0007H\u0016J \u0010B\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'H\u0002J\u0010\u0010C\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0015H\u0016J$\u0010D\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\b\u0010E\u001a\u0004\u0018\u00010\u00072\b\u0010%\u001a\u0004\u0018\u00010\u0007H\u0016J6\u0010F\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u00052\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020'0KH\u0002J\b\u0010L\u001a\u00020\u001eH\u0002J2\u0010M\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\f\u0010N\u001a\b\u0012\u0004\u0012\u00020H0 2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020'0KH\u0016J\u0016\u0010O\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130 H\u0002J\u0012\u0010P\u001a\u00020\u001e2\b\b\u0002\u0010&\u001a\u00020'H\u0002J\u0018\u0010Q\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0007H\u0003J(\u0010R\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00052\u0006\u0010S\u001a\u000205H\u0016JA\u0010R\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00052\u0006\u0010S\u001a\u0002052\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010&\u001a\u00020'¢\u0006\u0002\u0010TR\"\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0017j\b\u0012\u0004\u0012\u00020\u0013`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/bytedance/android/live/effect/composer/LiveComposerManagerB;", "Lcom/bytedance/android/live/effect/api/ILiveComposerManager;", "()V", "allStickerList", "", "", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "composerSQLHelper", "Lcom/bytedance/android/live/effect/composer/LiveComposerSQLiteHelper;", "getComposerSQLHelper", "()Lcom/bytedance/android/live/effect/composer/LiveComposerSQLiteHelper;", "composerSQLHelper$delegate", "Lkotlin/Lazy;", "composerTagValueListeners", "Lcom/bytedance/android/live/effect/api/ILiveComposerManager$ComposerTagValueChangeListener;", "config", "Lcom/bytedance/android/live/effect/api/LiveComposerConfig;", "currentComposerNodeList", "Lcom/bytedance/android/live/effect/composer/LiveComposerNode;", "currentStickerChangeListeners", "Lcom/bytedance/android/live/effect/api/ILiveComposerManager$CurrentStickerChangeListener;", "oldShowStickerList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "repelHelper", "Lcom/bytedance/android/live/effect/composer/ILiveComposerRepelHelper;", "saveCurrentComposerNodeList", "showComposerNodeList", "addComposerNodes", "", "changeList", "", "addComposerTagValueChangeListener", "listener", "addCurrentSticker", "panel", "sticker", "refresh", "", "use", "updateTime", "", "(Ljava/lang/String;Lcom/bytedance/android/livesdkapi/depend/model/Sticker;ZZLjava/lang/Long;)V", "addCurrentStickerChangeListener", "composerNodeToSticker", "node", "findRepelStats", "", "getAllSticker", "getCurrentSticker", "", "getValueForTag", "", "effectId", "tag", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Float;", "hasCurrentStickerChanged", "init", "isCoexist", "oldGroup", "grout", "force", "release", "removeComposerTagValueChangeListener", "removeCurrentPanelSticker", "removeCurrentSticker", "removeCurrentStickerChangeListener", "replaceCurrentSticker", "oldSticker", "restoreEffect", "effect", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "parentResId", "isDownload", "Lkotlin/Function1;", "restoreLocalData", "restoreSaveNode", "allSticker", "setComposerNodes", "showSticker", "updateSticker", "updateTagValue", "value", "(Ljava/lang/String;Lcom/bytedance/android/livesdkapi/depend/model/Sticker;Ljava/lang/String;FLjava/lang/Long;Z)V", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveComposerManagerB implements ILiveComposerManager {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3948a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private j f3949b;

    /* renamed from: c, reason: collision with root package name */
    private ILiveComposerRepelHelper f3950c = (ILiveComposerRepelHelper) ZeusTransformUtils.preCheckCast(new LiveComposerRepelHelper(), ILiveComposerRepelHelper.class, "com.byted.broadcast.lite");
    private final List<ILiveComposerManager.b> d = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private final List<ILiveComposerManager.a> e = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private final List<LiveComposerNode> f = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private final List<LiveComposerNode> g = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private final List<LiveComposerNode> h = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private final Map<String, List<Sticker>> i = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
    private final g j = h.a((Function0) ZeusTransformUtils.preCheckCast(b.f3951a, Function0.class, "com.byted.broadcast.lite"));
    private final ArrayList<LiveComposerNode> k;

    private final LiveComposerSQLiteHelper b() {
        return (LiveComposerSQLiteHelper) ZeusTransformUtils.preCheckCast(this.j.a(), LiveComposerSQLiteHelper.class, "com.byted.broadcast.lite");
    }

    public LiveComposerManagerB() {
        c();
        this.k = new ArrayList<>();
    }

    /* compiled from: LiveComposerManagerB.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/live/effect/composer/LiveComposerSQLiteHelper;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.d.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<LiveComposerSQLiteHelper> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f3951a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LiveComposerSQLiteHelper invoke() {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "ResUtil.getContext()");
            return new LiveComposerSQLiteHelper(context);
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public void a(j jVar) {
        l.d(jVar, "config");
        this.f3949b = jVar;
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public int a(String str) {
        l.d(str, "panel");
        return this.f3950c.a(str);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public void a(ILiveComposerManager.b bVar) {
        ILiveComposerManager.b bVar2 = (ILiveComposerManager.b) ZeusTransformUtils.wrapperContextForParams(bVar, ILiveComposerManager.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "listener");
        if (this.d.contains(bVar2)) {
            return;
        }
        this.d.add(bVar2);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public void b(ILiveComposerManager.b bVar) {
        ILiveComposerManager.b bVar2 = (ILiveComposerManager.b) ZeusTransformUtils.wrapperContextForParams(bVar, ILiveComposerManager.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "listener");
        this.d.remove(bVar2);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public List<Sticker> b(String str) {
        List list;
        Object obj;
        l.d(str, "panel");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        if (!this.i.containsKey(str)) {
            return s.l((Iterable) ZeusTransformUtils.preCheckCast(map.values(), Iterable.class, "com.byted.broadcast.lite"));
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj2 : iterable) {
            LiveComposerNode liveComposerNode = (LiveComposerNode) ZeusTransformUtils.preCheckCast(obj2, LiveComposerNode.class, "com.byted.broadcast.lite");
            if (l.a(liveComposerNode.getPanel(), str) && this.i.containsKey(liveComposerNode.getPanel()) && liveComposerNode.getUse()) {
                collection.add(obj2);
            }
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            LiveComposerNode liveComposerNode2 = (LiveComposerNode) ZeusTransformUtils.preCheckCast(it.next(), LiveComposerNode.class, "com.byted.broadcast.lite");
            if (!map.containsKey(liveComposerNode2.getEffectId()) && (list = (List) ZeusTransformUtils.preCheckCast(this.i.get(str), List.class, "com.byted.broadcast.lite")) != null) {
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (l.a(((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite")).getEffectId(), liveComposerNode2.getEffectId())) {
                        break;
                    }
                }
                Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite");
                if (sticker != null) {
                    map.put(sticker.getEffectId(), sticker);
                }
            }
        }
        return s.l((Iterable) ZeusTransformUtils.preCheckCast(map.values(), Iterable.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x012d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[LOOP:3: B:39:0x00fa->B:67:?, LOOP_END, SYNTHETIC] */
    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean d(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.d(java.lang.String):boolean");
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public void a(String str, Sticker sticker) {
        l.d(str, "panel");
        l.d(sticker, "sticker");
        a(this, str, sticker, true, false, null, 24, null);
    }

    static /* synthetic */ void a(LiveComposerManagerB liveComposerManagerB, String str, Sticker sticker, boolean z, boolean z2, Long l, int i, Object obj) {
        boolean z3 = (i & 8) != 0 ? true : z2;
        if ((i & 16) != 0) {
            l = (Long) ZeusTransformUtils.preCheckCast((Object) null, Long.class, "com.byted.broadcast.lite");
        }
        liveComposerManagerB.a(str, sticker, z, z3, l);
    }

    private final void a(String str, Sticker sticker, boolean z, boolean z2, Long l) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if (this.f3949b == null) {
            return;
        }
        if (z2) {
            LiveEffectContext.f3807a.c().c().a(str, sticker);
        }
        c(str, sticker);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (l.a(((LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite")).getEffectId(), sticker.getEffectId())) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        LiveComposerNode liveComposerNode = (LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite");
        if (liveComposerNode != null) {
            if (liveComposerNode.getUse() == z2 && l == null) {
                return;
            }
            boolean use = liveComposerNode.getUse();
            this.f.remove(liveComposerNode);
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(sticker.getUpdateKeys(), Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj5 : iterable) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(obj5, String.class, "com.byted.broadcast.lite");
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(liveComposerNode.g(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj4 = it2.next();
                        if (l.a(((LiveComposerTagNode) ZeusTransformUtils.preCheckCast(obj4, LiveComposerTagNode.class, "com.byted.broadcast.lite")).getTag(), str2)) {
                            break;
                        }
                    } else {
                        obj4 = null;
                        break;
                    }
                }
                if (obj4 == null) {
                    collection.add(obj5);
                }
            }
            Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it3.hasNext()) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(it3.next(), String.class, "com.byted.broadcast.lite");
                Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(liveComposerNode.g(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        obj3 = it4.next();
                        if (l.a(((LiveComposerTagNode) ZeusTransformUtils.preCheckCast(obj3, LiveComposerTagNode.class, "com.byted.broadcast.lite")).getTag(), str3)) {
                            break;
                        }
                    } else {
                        obj3 = null;
                        break;
                    }
                }
                if (obj3 == null) {
                    liveComposerNode.g().add(new LiveComposerTagNode(str3));
                }
            }
            liveComposerNode.a(l != null ? l.longValue() : System.currentTimeMillis());
            liveComposerNode.a(z2);
            this.f.add(liveComposerNode);
            if (use == z2) {
                return;
            }
        } else {
            List<LiveComposerNode> list = this.f;
            String effectId = sticker.getEffectId();
            String unzipPath = sticker.getUnzipPath();
            Boolean isWithoutFace = sticker.isWithoutFace();
            if (isWithoutFace == null) {
                l.a();
            }
            LiveComposerNode liveComposerNode2 = new LiveComposerNode(str, effectId, unzipPath, isWithoutFace.booleanValue(), l != null ? l.longValue() : System.currentTimeMillis());
            liveComposerNode2.a(z2);
            liveComposerNode2.f().addAll((Collection) ZeusTransformUtils.preCheckCast(sticker.getCoexistGroup(), Collection.class, "com.byted.broadcast.lite"));
            Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(sticker.getUpdateKeys(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it5.hasNext()) {
                String str4 = (String) ZeusTransformUtils.preCheckCast(it5.next(), String.class, "com.byted.broadcast.lite");
                Iterator it6 = ((Iterable) ZeusTransformUtils.preCheckCast(liveComposerNode2.g(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (it6.hasNext()) {
                        obj2 = it6.next();
                        if (l.a(((LiveComposerTagNode) ZeusTransformUtils.preCheckCast(obj2, LiveComposerTagNode.class, "com.byted.broadcast.lite")).getTag(), str4)) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                if (obj2 == null) {
                    liveComposerNode2.g().add(new LiveComposerTagNode(str4));
                }
            }
            list.add(liveComposerNode2);
        }
        if (z2) {
            this.f3950c.a(true, str, sticker);
        }
        if (z) {
            a(this, false, 1, (Object) null);
        }
        Iterator it7 = ((Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it7.hasNext()) {
            ((ILiveComposerManager.b) ZeusTransformUtils.preCheckCast(it7.next(), ILiveComposerManager.b.class, "com.byted.broadcast.lite")).a(true, str, sticker);
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public void c(String str) {
        l.d(str, "panel");
        a(str, true);
    }

    private final void a(String str, boolean z) {
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            if (l.a(((LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite")).getPanel(), str)) {
                collection.add(obj);
            }
        }
        Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite");
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable2, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            collection2.add(a((LiveComposerNode) ZeusTransformUtils.preCheckCast(it.next(), LiveComposerNode.class, "com.byted.broadcast.lite")));
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(it2.next(), Sticker.class, "com.byted.broadcast.lite");
            if (sticker != null) {
                a(str, sticker, z);
            }
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public void b(String str, Sticker sticker) {
        l.d(str, "panel");
        l.d(sticker, "sticker");
        a(str, sticker, true);
    }

    private final void a(String str, Sticker sticker, boolean z) {
        Object obj;
        List<String> list;
        if (this.f3949b == null) {
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (l.a(((LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite")).getEffectId(), sticker.getEffectId())) {
                    break;
                }
            }
        }
        LiveComposerNode liveComposerNode = (LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite");
        if (liveComposerNode != null) {
            this.f.remove(liveComposerNode);
            j jVar = this.f3949b;
            if (jVar == null || (list = jVar.e) == null) {
                list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            if (list.contains(liveComposerNode.getPanel())) {
                liveComposerNode.a(false);
                this.f.add(liveComposerNode);
            }
            this.f3950c.a(false, str, sticker);
            if (z) {
                a(this, false, 1, (Object) null);
            }
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.d, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                ((ILiveComposerManager.b) ZeusTransformUtils.preCheckCast(it2.next(), ILiveComposerManager.b.class, "com.byted.broadcast.lite")).a(false, str, sticker);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065 A[SYNTHETIC] */
    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r11, java.util.List<? extends com.ss.android.ugc.effectmanager.effect.model.Effect> r12, kotlin.jvm.functions.Function1<? super com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.Boolean> r13) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.composer.LiveComposerManagerB.a(java.lang.String, java.util.List, kotlin.jvm.functions.Function1):void");
    }

    private final void a(String str, Effect effect, String str2, Function1<? super Effect, Boolean> function1) {
        Object obj;
        Object obj2;
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            } else {
                obj2 = it.next();
                if (l.a(((LiveComposerNode) ZeusTransformUtils.preCheckCast(obj2, LiveComposerNode.class, "com.byted.broadcast.lite")).getEffectId(), effect.getEffectId()) ^ true ? false : ((Boolean) ZeusTransformUtils.preCheckCast(function12.invoke(effect), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    break;
                }
            }
        }
        LiveComposerNode liveComposerNode = (LiveComposerNode) ZeusTransformUtils.preCheckCast(obj2, LiveComposerNode.class, "com.byted.broadcast.lite");
        if (liveComposerNode != null) {
            Sticker a2 = e.a(effect);
            a2.setParentResId(str2);
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(liveComposerNode.g(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                a2.getUpdateKeys().add(((LiveComposerTagNode) ZeusTransformUtils.preCheckCast(it2.next(), LiveComposerTagNode.class, "com.byted.broadcast.lite")).getTag());
            }
            Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(liveComposerNode.g(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Object next = it3.next();
                if (((LiveComposerTagNode) ZeusTransformUtils.preCheckCast(next, LiveComposerTagNode.class, "com.byted.broadcast.lite")).getValue() != null) {
                    obj = next;
                    break;
                }
            }
            if (obj != null) {
                l.b(a2, "sticker");
                a(str, a2, false, liveComposerNode.getUse(), Long.valueOf(liveComposerNode.getUpdateTime()));
                Iterator<LiveComposerTagNode> it4 = liveComposerNode.g().iterator();
                int i = 0;
                while (it4.hasNext()) {
                    LiveComposerTagNode liveComposerTagNode = (LiveComposerTagNode) ZeusTransformUtils.preCheckCast(it4.next(), LiveComposerTagNode.class, "com.byted.broadcast.lite");
                    int i2 = i + 1;
                    if (liveComposerTagNode.getValue() != null) {
                        LiveComposerMonitor liveComposerMonitor = LiveComposerMonitor.f4001a;
                        String str3 = StickerPanel.e;
                        Float value = liveComposerTagNode.getValue();
                        a(str, a2, liveComposerTagNode.getTag(), liveComposerMonitor.a(str3, a2, value != null ? value.floatValue() : 0.0f), Long.valueOf(liveComposerNode.getUpdateTime()), liveComposerNode.g().size() == i2);
                    }
                    i = i2;
                }
                return;
            }
            l.b(a2, "sticker");
            a(str, a2, liveComposerNode.getUse(), liveComposerNode.getUse(), Long.valueOf(liveComposerNode.getUpdateTime()));
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public void a(String str, Sticker sticker, String str2, float f) {
        l.d(str, "panel");
        l.d(sticker, "sticker");
        l.d(str2, "tag");
        a(this, str, sticker, str2, f, null, false, 32, null);
    }

    public static /* synthetic */ void a(LiveComposerManagerB liveComposerManagerB, String str, Sticker sticker, String str2, float f, Long l, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            l = (Long) ZeusTransformUtils.preCheckCast((Object) null, Long.class, "com.byted.broadcast.lite");
        }
        liveComposerManagerB.a(str, sticker, str2, f, l, (i & 32) != 0 ? true : z);
    }

    public final void a(String str, Sticker sticker, String str2, float f, Long l, boolean z) {
        Object obj;
        boolean z2;
        Object obj2;
        l.d(str, "panel");
        l.d(sticker, "sticker");
        l.d(str2, "tag");
        if (this.f3949b == null) {
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (l.a(((LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite")).getEffectId(), sticker.getEffectId())) {
                    break;
                }
            }
        }
        if (((LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite")) == null) {
            a(this, str, sticker, false, false, null, 16, null);
            z2 = false;
        } else {
            z2 = true;
        }
        Iterator<LiveComposerNode> it2 = this.f.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            LiveComposerNode liveComposerNode = (LiveComposerNode) ZeusTransformUtils.preCheckCast(it2.next(), LiveComposerNode.class, "com.byted.broadcast.lite");
            if (!(!l.a(liveComposerNode.getEffectId(), sticker.getEffectId()))) {
                Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(liveComposerNode.g(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = it3.next();
                        if (l.a(((LiveComposerTagNode) ZeusTransformUtils.preCheckCast(obj2, LiveComposerTagNode.class, "com.byted.broadcast.lite")).getTag(), str2)) {
                            break;
                        }
                    }
                }
                LiveComposerTagNode liveComposerTagNode = (LiveComposerTagNode) ZeusTransformUtils.preCheckCast(obj2, LiveComposerTagNode.class, "com.byted.broadcast.lite");
                if (liveComposerTagNode != null) {
                    if (l.a(liveComposerTagNode.getValue(), f) && l == null) {
                        return;
                    }
                    liveComposerNode.g().remove(liveComposerTagNode);
                    liveComposerTagNode.a(Float.valueOf(f));
                    liveComposerNode.g().add(liveComposerTagNode);
                    this.f.remove(liveComposerNode);
                    liveComposerNode.a(l != null ? l.longValue() : System.currentTimeMillis());
                    this.f.add(liveComposerNode);
                }
            }
        }
        com.bytedance.android.live.core.b.a.b("LiveComposerManagerB", "update tag value tag:" + str2 + " value:" + f);
        if (z2) {
            b(z2);
        }
        Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(this.e, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it4.hasNext()) {
            ((ILiveComposerManager.a) ZeusTransformUtils.preCheckCast(it4.next(), ILiveComposerManager.a.class, "com.byted.broadcast.lite")).a(str, sticker, str2, f);
        }
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public Float a(String str, String str2) {
        Object obj;
        Object obj2;
        l.d(str, "effectId");
        l.d(str2, "tag");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (l.a(((LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite")).getEffectId(), str)) {
                break;
            }
        }
        LiveComposerNode liveComposerNode = (LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite");
        if (liveComposerNode != null) {
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(liveComposerNode.g(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (l.a(((LiveComposerTagNode) ZeusTransformUtils.preCheckCast(obj2, LiveComposerTagNode.class, "com.byted.broadcast.lite")).getTag(), str2)) {
                    break;
                }
            }
            LiveComposerTagNode liveComposerTagNode = (LiveComposerTagNode) ZeusTransformUtils.preCheckCast(obj2, LiveComposerTagNode.class, "com.byted.broadcast.lite");
            if (liveComposerTagNode != null) {
                return liveComposerTagNode.getValue();
            }
        }
        return null;
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public void a(boolean z) {
        if (z) {
            this.k.clear();
            this.g.clear();
        }
        a(this, false, 1, (Object) null);
    }

    @Override // com.bytedance.android.live.effect.api.ILiveComposerManager
    public void a() {
        com.bytedance.android.live.effect.api.b bVar;
        com.bytedance.android.live.effect.api.b bVar2;
        List<String> list;
        List list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            LiveComposerNode liveComposerNode = (LiveComposerNode) ZeusTransformUtils.preCheckCast(it.next(), LiveComposerNode.class, "com.byted.broadcast.lite");
            if (!list2.contains(liveComposerNode.getPanel())) {
                list2.add(liveComposerNode.getPanel());
            }
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(this.h, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            LiveComposerNode liveComposerNode2 = (LiveComposerNode) ZeusTransformUtils.preCheckCast(it2.next(), LiveComposerNode.class, "com.byted.broadcast.lite");
            if (!list2.contains(liveComposerNode2.getPanel())) {
                this.f.add(liveComposerNode2);
            }
        }
        this.h.clear();
        List<LiveComposerNode> list3 = this.h;
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            LiveComposerNode liveComposerNode3 = (LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite");
            j jVar = this.f3949b;
            if (jVar == null || (list = jVar.f3802b) == null) {
                list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            if (list.contains(liveComposerNode3.getPanel())) {
                collection.add(obj);
            }
        }
        list3.addAll((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite"));
        j jVar2 = this.f3949b;
        if ((jVar2 != null ? jVar2.f3803c : null) != null) {
            try {
                j jVar3 = this.f3949b;
                if (jVar3 != null && (bVar2 = jVar3.f3803c) != null) {
                    bVar2.a(new String[0]);
                }
                j jVar4 = this.f3949b;
                if (jVar4 != null && (bVar = jVar4.f3803c) != null) {
                    bVar.b();
                }
            } catch (Throwable th) {
                com.bytedance.android.live.core.b.a.b("LiveComposerManagerB", th);
            }
        }
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.i.clear();
        this.k.clear();
        this.f3949b = (j) ZeusTransformUtils.preCheckCast((Object) null, j.class, "com.byted.broadcast.lite");
        this.f3950c.a();
        b().a(this.h);
    }

    static /* synthetic */ void a(LiveComposerManagerB liveComposerManagerB, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        liveComposerManagerB.b(z);
    }

    private final void b(boolean z) {
        boolean z2;
        com.bytedance.android.live.effect.api.b bVar;
        com.bytedance.android.live.effect.api.b bVar2;
        Object obj;
        com.bytedance.android.live.effect.api.b bVar3;
        List<com.bytedance.android.live.effect.api.a> list;
        if (this.f3949b == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        j jVar = this.f3949b;
        if (jVar == null || (list = jVar.f3801a) == null) {
            z2 = false;
        } else {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            z2 = false;
            while (it.hasNext()) {
                com.bytedance.android.live.effect.api.a aVar = (com.bytedance.android.live.effect.api.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.effect.api.a.class, "com.byted.broadcast.lite");
                ILiveComposerRepelHelper iLiveComposerRepelHelper = this.f3950c;
                String str = aVar.f3800b;
                l.b(str, "composerCoexist.panel");
                if (iLiveComposerRepelHelper.a(str) <= 0) {
                    c<Boolean> cVar = com.bytedance.android.live.effect.base.a.a.h;
                    l.b(cVar, "LivePluginProperties.LIVE_ENABLE_BEAUTY");
                    if (((Boolean) ZeusTransformUtils.preCheckCast(cVar.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || !l.a(aVar.f3800b, StickerPanel.e)) {
                        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(this.f, Iterable.class, "com.byted.broadcast.lite");
                        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                        for (Object obj2 : iterable) {
                            LiveComposerNode liveComposerNode = (LiveComposerNode) ZeusTransformUtils.preCheckCast(obj2, LiveComposerNode.class, "com.byted.broadcast.lite");
                            if (l.a(liveComposerNode.getPanel(), aVar.f3800b) && liveComposerNode.getUse()) {
                                collection.add(obj2);
                            }
                        }
                        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it2.hasNext()) {
                            LiveComposerNode liveComposerNode2 = (LiveComposerNode) ZeusTransformUtils.preCheckCast(it2.next(), LiveComposerNode.class, "com.byted.broadcast.lite");
                            if (a((List<Integer>) ZeusTransformUtils.preCheckCast(arrayList2, List.class, "com.byted.broadcast.lite"), liveComposerNode2.f())) {
                                if (arrayList2.isEmpty()) {
                                    arrayList2.addAll((Collection) ZeusTransformUtils.preCheckCast(liveComposerNode2.f(), Collection.class, "com.byted.broadcast.lite"));
                                } else {
                                    arrayList2.retainAll((Collection) ZeusTransformUtils.preCheckCast(liveComposerNode2.f(), Collection.class, "com.byted.broadcast.lite"));
                                }
                                if (!z2 && liveComposerNode2.getIsWithoutFace()) {
                                    z2 = true;
                                }
                                arrayList.add(liveComposerNode2);
                            }
                        }
                    }
                }
            }
        }
        if (!z && this.g.containsAll((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite")) && arrayList.containsAll((Collection) ZeusTransformUtils.preCheckCast(this.g, Collection.class, "com.byted.broadcast.lite"))) {
            return;
        }
        this.g.clear();
        this.g.addAll((Collection) ZeusTransformUtils.preCheckCast(arrayList, Collection.class, "com.byted.broadcast.lite"));
        j jVar2 = this.f3949b;
        if (jVar2 != null && (bVar3 = jVar2.f3803c) != null) {
            bVar3.a(z2);
        }
        List<LiveComposerNode> c2 = LiveComposerUtils.f3847a.c(this.g);
        Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(c2, Iterable.class, "com.byted.broadcast.lite");
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        Iterator it3 = iterable2.iterator();
        while (true) {
            Object obj3 = null;
            if (!it3.hasNext()) {
                break;
            }
            Object next = it3.next();
            LiveComposerNode liveComposerNode3 = (LiveComposerNode) ZeusTransformUtils.preCheckCast(next, LiveComposerNode.class, "com.byted.broadcast.lite");
            Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(this.k, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next2 = it4.next();
                LiveComposerNode liveComposerNode4 = (LiveComposerNode) ZeusTransformUtils.preCheckCast(next2, LiveComposerNode.class, "com.byted.broadcast.lite");
                if (l.a(liveComposerNode4.getEffectId(), liveComposerNode3.getEffectId()) && liveComposerNode4.getUpdateTime() == liveComposerNode3.getUpdateTime()) {
                    obj3 = next2;
                    break;
                }
            }
            if (obj3 == null) {
                collection2.add(next);
            }
        }
        List<LiveComposerNode> list2 = (List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite");
        if (list2.size() == c2.size()) {
            a(list2);
        } else {
            List<LiveComposerNode> a2 = LiveComposerUtils.f3847a.a(list2);
            LiveEffectComposerMonitor liveEffectComposerMonitor = LiveEffectComposerMonitor.f3964a;
            c<Long> cVar2 = com.bytedance.android.live.effect.base.a.a.f3846c;
            l.b(cVar2, "LivePluginProperties.LIVE_FILTER_CHANGE_TIME");
            Object value = cVar2.getValue();
            l.b(value, "LivePluginProperties.LIVE_FILTER_CHANGE_TIME.value");
            liveEffectComposerMonitor.a(((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).longValue());
            if (a2.isEmpty()) {
                b(list2);
            } else {
                b(a2);
                j jVar3 = this.f3949b;
                if (jVar3 != null && (bVar = jVar3.f3803c) != null) {
                    bVar.a();
                }
                LiveEffectComposerMonitor.f3964a.a();
                b(LiveComposerUtils.f3847a.b(list2));
            }
        }
        Iterable iterable3 = (Iterable) ZeusTransformUtils.preCheckCast(this.k, Iterable.class, "com.byted.broadcast.lite");
        Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj4 : iterable3) {
            LiveComposerNode liveComposerNode5 = (LiveComposerNode) ZeusTransformUtils.preCheckCast(obj4, LiveComposerNode.class, "com.byted.broadcast.lite");
            Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(c2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (it5.hasNext()) {
                    obj = it5.next();
                    if (l.a(liveComposerNode5.getEffectId(), ((LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite")).getEffectId())) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            if (obj == null) {
                collection3.add(obj4);
            }
        }
        List<LiveComposerNode> list3 = (List) ZeusTransformUtils.preCheckCast(collection3, List.class, "com.byted.broadcast.lite");
        String[] a3 = LiveComposerUtils.f3847a.a(list3, true);
        j jVar4 = this.f3949b;
        LiveEffectComposerMonitor.f3964a.a(list3, a3, (jVar4 == null || (bVar2 = jVar4.f3803c) == null) ? -1 : bVar2.c(a3));
        this.k.clear();
        Iterator<LiveComposerNode> it6 = c2.iterator();
        while (it6.hasNext()) {
            this.k.add(new LiveComposerNode((LiveComposerNode) ZeusTransformUtils.preCheckCast(it6.next(), LiveComposerNode.class, "com.byted.broadcast.lite")));
        }
    }

    private final void a(List<LiveComposerNode> list) {
        com.bytedance.android.live.effect.api.b bVar;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        j jVar = this.f3949b;
        com.bytedance.android.live.core.b.a.b("LiveComposerManagerB", "show sticker composer: set " + list2 + " return: " + ((jVar == null || (bVar = jVar.f3803c) == null) ? -1 : bVar.a(LiveComposerUtils.a(LiveComposerUtils.f3847a, list2, false, 2, null))));
    }

    private final void b(List<LiveComposerNode> list) {
        com.bytedance.android.live.effect.api.b bVar;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        j jVar = this.f3949b;
        if (jVar != null && (bVar = jVar.f3803c) != null) {
            bVar.b(LiveComposerUtils.a(LiveComposerUtils.f3847a, list2, false, 2, null));
        }
        com.bytedance.android.live.core.b.a.b("LiveComposerManagerB", "show sticker composer: add " + list2);
    }

    private final void c(String str, Sticker sticker) {
        List<String> list;
        j jVar;
        List<com.bytedance.android.live.effect.api.a> list2;
        if (this.f3949b == null) {
            return;
        }
        if (sticker.getCoexistGroup().isEmpty() && (jVar = this.f3949b) != null && (list2 = jVar.f3801a) != null) {
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
            for (Object obj : iterable) {
                if (l.a(((com.bytedance.android.live.effect.api.a) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.effect.api.a.class, "com.byted.broadcast.lite")).f3800b, str)) {
                    collection.add(obj);
                }
            }
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                sticker.getCoexistGroup().addAll((Collection) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.effect.api.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.effect.api.a.class, "com.byted.broadcast.lite")).f3799a, Collection.class, "com.byted.broadcast.lite"));
            }
        }
        if (sticker.isWithoutFace() == null) {
            j jVar2 = this.f3949b;
            sticker.setWithoutFace(Boolean.valueOf((jVar2 == null || (list = jVar2.d) == null) ? false : list.contains(str)));
        }
        if (!this.i.containsKey(str)) {
            this.i.put(str, new ArrayList());
        }
        List list3 = (List) ZeusTransformUtils.preCheckCast(this.i.get(str), List.class, "com.byted.broadcast.lite");
        if (list3 != null) {
            list3.add(sticker);
        }
    }

    private final Sticker a(LiveComposerNode liveComposerNode) {
        List list = (List) ZeusTransformUtils.preCheckCast(this.i.get(liveComposerNode.getPanel()), List.class, "com.byted.broadcast.lite");
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (l.a(((Sticker) ZeusTransformUtils.preCheckCast(next, Sticker.class, "com.byted.broadcast.lite")).getEffectId(), liveComposerNode.getEffectId())) {
                obj = next;
                break;
            }
        }
        return (Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite");
    }

    private final boolean a(List<Integer> list, List<Integer> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        if (list3.isEmpty()) {
            return true;
        }
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            if (list4.contains(Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(it.next(), Number.class, "com.byted.broadcast.lite")).intValue()))) {
                return true;
            }
        }
        return false;
    }

    private final void c() {
        this.h.addAll((Collection) ZeusTransformUtils.preCheckCast(b().a(), Collection.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveComposerManagerB.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/effect/composer/LiveComposerManagerB$Companion;", "", "()V", "AB_GROUP", "", "TAG", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.d.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
