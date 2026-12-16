package com.bytedance.android.live.effect;

import com.bytedance.android.live.effect.composer.LiveComposerNode;
import com.bytedance.android.live.effect.composer.LiveComposerTagNode;
import com.bytedance.android.live.effect.monitor.LiveComposerMonitor;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;

/* compiled from: LiveComposerUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u001a\u0010\u0005\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\nH\u0007J\u001a\u0010\r\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0018\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u001a\u0010\u000e\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u001a\u0010\u000f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u001a\u0010\u0010\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0006H\u0007J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\nH\u0007J \u0010\u0013\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0007J \u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007J \u0010\u0017\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0007J/\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019H\u0007¢\u0006\u0002\u0010\u001dJ;\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00192\u001a\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010 0\u001f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019¢\u0006\u0002\u0010!J\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001bJ\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u001b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001bJ\u0019\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u00192\u0006\u0010'\u001a\u00020#¢\u0006\u0002\u0010(J)\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u00192\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001b2\b\b\u0002\u0010)\u001a\u00020*¢\u0006\u0002\u0010+JA\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\u001e\u0010,\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0-0-H\u0007¢\u0006\u0002\u0010.J\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020#0\u001b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/bytedance/android/live/effect/LiveComposerUtils;", "", "()V", "TAG", "", "beautyEffectValue2UIValue", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "value", "", "config", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker$ComposerConfig;", "beautyServerValue2UIValue", "beautyUIValue2EffectValue", "beautyUIValue2ServerValue", "beautyUIValue2VideoValue", "barValue", "beautyVideoValue2UIValue", "filterBeautySeekBarValue", "max", "min", "filterEffectValue2UIValue", "filterUIValue2EffectValue", "getEffectExtra", "", "stickerList", "", "pathList", "(Ljava/util/List;[Ljava/lang/String;)[Ljava/lang/String;", "allSticker", "", "", "(Ljava/util/Map;[Ljava/lang/String;)[Ljava/lang/String;", "getListAfterFilter", "Lcom/bytedance/android/live/effect/composer/LiveComposerNode;", "composerNodeList", "getListBeforeFilter", "getPath", "node", "(Lcom/bytedance/android/live/effect/composer/LiveComposerNode;)[Ljava/lang/String;", "isRemove", "", "(Ljava/util/List;Z)[Ljava/lang/String;", "composerTagValueMap", "", "(Ljava/util/List;Ljava/util/Map;)[Ljava/lang/String;", "sortList", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveComposerUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveComposerUtils f3847a = new LiveComposerUtils();

    @JvmStatic
    public static final float a(int i, int i2, int i3) {
        if (i3 == 0) {
            return 0.0f;
        }
        return (float) ((((i - i2) * 1.0d) / 10000.0d) * i3);
    }

    @JvmStatic
    public static final int a(int i, int i2, float f) {
        if (f == 0.0f) {
            return 0;
        }
        return (int) ((f * 10000) / (i - i2));
    }

    private LiveComposerUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.live.effect.composer.LiveComposerNode> a(java.util.List<com.bytedance.android.live.effect.composer.LiveComposerNode> r10) {
        /*
            r9 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            java.util.List r10 = (java.util.List) r10
            java.lang.String r0 = "composerNodeList"
            kotlin.jvm.internal.l.d(r10, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.Collection> r2 = java.util.Collection.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r2, r1)
            java.util.Collection r10 = (java.util.Collection) r10
            r0.addAll(r10)
            java.lang.Class<java.util.List> r10 = java.util.List.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r10, r1)
            java.util.List r10 = (java.util.List) r10
            int r2 = r10.size()
            r3 = 1
            if (r2 <= r3) goto L3e
            com.bytedance.android.live.effect.c$b r2 = new com.bytedance.android.live.effect.c$b
            r2.<init>()
            java.lang.Class<java.util.Comparator> r4 = java.util.Comparator.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            java.util.Comparator r2 = (java.util.Comparator) r2
            kotlin.collections.s.a(r10, r2)
        L3e:
            java.lang.Class<java.lang.Iterable> r10 = java.lang.Iterable.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r10, r1)
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.Collection> r2 = java.util.Collection.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r10 = r10.iterator()
        L57:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L9c
            java.lang.Object r2 = r10.next()
            java.lang.Class<com.bytedance.android.live.effect.d.c> r4 = com.bytedance.android.live.effect.composer.LiveComposerNode.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            com.bytedance.android.live.effect.d.c r4 = (com.bytedance.android.live.effect.composer.LiveComposerNode) r4
            boolean r5 = r4.getUse()
            if (r5 == 0) goto L95
            long r4 = r4.getUpdateTime()
            com.bytedance.android.livesdk.ao.c<java.lang.Long> r6 = com.bytedance.android.live.effect.base.a.a.f3846c
            java.lang.String r7 = "LivePluginProperties.LIVE_FILTER_CHANGE_TIME"
            kotlin.jvm.internal.l.b(r6, r7)
            java.lang.Object r6 = r6.getValue()
            java.lang.String r7 = "LivePluginProperties.LIVE_FILTER_CHANGE_TIME.value"
            kotlin.jvm.internal.l.b(r6, r7)
            java.lang.Class<java.lang.Number> r7 = java.lang.Number.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r1)
            java.lang.Number r6 = (java.lang.Number) r6
            long r6 = r6.longValue()
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 >= 0) goto L95
            r4 = 1
            goto L96
        L95:
            r4 = 0
        L96:
            if (r4 == 0) goto L57
            r0.add(r2)
            goto L57
        L9c:
            java.lang.Class<java.util.List> r10 = java.util.List.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r10, r1)
            java.util.List r10 = (java.util.List) r10
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.LiveComposerUtils.a(java.util.List):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.android.live.effect.composer.LiveComposerNode> b(java.util.List<com.bytedance.android.live.effect.composer.LiveComposerNode> r10) {
        /*
            r9 = this;
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            java.util.List r10 = (java.util.List) r10
            java.lang.String r0 = "composerNodeList"
            kotlin.jvm.internal.l.d(r10, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.Collection> r2 = java.util.Collection.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r2, r1)
            java.util.Collection r10 = (java.util.Collection) r10
            r0.addAll(r10)
            java.lang.Class<java.util.List> r10 = java.util.List.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r10, r1)
            java.util.List r10 = (java.util.List) r10
            int r2 = r10.size()
            r3 = 1
            if (r2 <= r3) goto L3e
            com.bytedance.android.live.effect.c$a r2 = new com.bytedance.android.live.effect.c$a
            r2.<init>()
            java.lang.Class<java.util.Comparator> r4 = java.util.Comparator.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            java.util.Comparator r2 = (java.util.Comparator) r2
            kotlin.collections.s.a(r10, r2)
        L3e:
            java.lang.Class<java.lang.Iterable> r10 = java.lang.Iterable.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r10, r1)
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.Collection> r2 = java.util.Collection.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r10 = r10.iterator()
        L57:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto L9c
            java.lang.Object r2 = r10.next()
            java.lang.Class<com.bytedance.android.live.effect.d.c> r4 = com.bytedance.android.live.effect.composer.LiveComposerNode.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r1)
            com.bytedance.android.live.effect.d.c r4 = (com.bytedance.android.live.effect.composer.LiveComposerNode) r4
            boolean r5 = r4.getUse()
            if (r5 == 0) goto L95
            long r4 = r4.getUpdateTime()
            com.bytedance.android.livesdk.ao.c<java.lang.Long> r6 = com.bytedance.android.live.effect.base.a.a.f3846c
            java.lang.String r7 = "LivePluginProperties.LIVE_FILTER_CHANGE_TIME"
            kotlin.jvm.internal.l.b(r6, r7)
            java.lang.Object r6 = r6.getValue()
            java.lang.String r7 = "LivePluginProperties.LIVE_FILTER_CHANGE_TIME.value"
            kotlin.jvm.internal.l.b(r6, r7)
            java.lang.Class<java.lang.Number> r7 = java.lang.Number.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r1)
            java.lang.Number r6 = (java.lang.Number) r6
            long r6 = r6.longValue()
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 < 0) goto L95
            r4 = 1
            goto L96
        L95:
            r4 = 0
        L96:
            if (r4 == 0) goto L57
            r0.add(r2)
            goto L57
        L9c:
            java.lang.Class<java.util.List> r10 = java.util.List.class
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r10, r1)
            java.util.List r10 = (java.util.List) r10
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.LiveComposerUtils.b(java.util.List):java.util.List");
    }

    public final List<LiveComposerNode> c(List<LiveComposerNode> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "composerNodeList");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        List list3 = (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
        if (list3.size() > 1) {
            s.a(list3, (Comparator) ZeusTransformUtils.preCheckCast(new d(), Comparator.class, "com.byted.broadcast.lite"));
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj : iterable) {
            if (((LiveComposerNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerNode.class, "com.byted.broadcast.lite")).getUse()) {
                collection.add(obj);
            }
        }
        return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
    }

    public static /* synthetic */ String[] a(LiveComposerUtils liveComposerUtils, List list, boolean z, int i, Object obj) {
        List<LiveComposerNode> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            z = false;
        }
        return liveComposerUtils.a(list2, z);
    }

    public final String[] a(List<LiveComposerNode> list, boolean z) {
        Object obj;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "composerNodeList");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        List list3 = (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
        if (list3.size() > 1) {
            s.a(list3, (Comparator) ZeusTransformUtils.preCheckCast(new c(), Comparator.class, "com.byted.broadcast.lite"));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(arrayList, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        for (Object obj2 : iterable) {
            if (((LiveComposerNode) ZeusTransformUtils.preCheckCast(obj2, LiveComposerNode.class, "com.byted.broadcast.lite")).getUse()) {
                collection.add(obj2);
            }
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            LiveComposerNode liveComposerNode = (LiveComposerNode) ZeusTransformUtils.preCheckCast(it.next(), LiveComposerNode.class, "com.byted.broadcast.lite");
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(liveComposerNode.g(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (((LiveComposerTagNode) ZeusTransformUtils.preCheckCast(obj, LiveComposerTagNode.class, "com.byted.broadcast.lite")).getValue() != null) {
                    break;
                }
            }
            if (!(obj != null)) {
                arrayList2.add(liveComposerNode.getPath());
            } else {
                Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(liveComposerNode.g(), Iterable.class, "com.byted.broadcast.lite");
                Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
                for (Object obj3 : iterable2) {
                    if (((LiveComposerTagNode) ZeusTransformUtils.preCheckCast(obj3, LiveComposerTagNode.class, "com.byted.broadcast.lite")).getValue() != null) {
                        collection2.add(obj3);
                    }
                }
                Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it3.hasNext()) {
                    LiveComposerTagNode liveComposerTagNode = (LiveComposerTagNode) ZeusTransformUtils.preCheckCast(it3.next(), LiveComposerTagNode.class, "com.byted.broadcast.lite");
                    if (z) {
                        arrayList2.add(liveComposerNode.getPath() + ':' + liveComposerTagNode.getTag() + ":0");
                    } else {
                        arrayList2.add(liveComposerNode.getPath() + ':' + liveComposerTagNode.getTag() + ':' + liveComposerTagNode.getValue());
                    }
                }
            }
        }
        Object[] array = ((Collection) ZeusTransformUtils.preCheckCast(arrayList2, Collection.class, "com.byted.broadcast.lite")).toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        return (String[]) array;
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((LiveComposerNode) ZeusTransformUtils.preCheckCast(t, LiveComposerNode.class, "com.byted.broadcast.lite")).getUpdateTime()), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((LiveComposerNode) ZeusTransformUtils.preCheckCast(t2, LiveComposerNode.class, "com.byted.broadcast.lite")).getUpdateTime()), Comparable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((LiveComposerNode) ZeusTransformUtils.preCheckCast(t, LiveComposerNode.class, "com.byted.broadcast.lite")).getUpdateTime()), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((LiveComposerNode) ZeusTransformUtils.preCheckCast(t2, LiveComposerNode.class, "com.byted.broadcast.lite")).getUpdateTime()), Comparable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((LiveComposerNode) ZeusTransformUtils.preCheckCast(t, LiveComposerNode.class, "com.byted.broadcast.lite")).getUpdateTime()), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((LiveComposerNode) ZeusTransformUtils.preCheckCast(t2, LiveComposerNode.class, "com.byted.broadcast.lite")).getUpdateTime()), Comparable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: Comparisons.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Comparator<T> {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return kotlin.a.a.a((Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((LiveComposerNode) ZeusTransformUtils.preCheckCast(t, LiveComposerNode.class, "com.byted.broadcast.lite")).getUpdateTime()), Comparable.class, "com.byted.broadcast.lite"), (Comparable) ZeusTransformUtils.preCheckCast(Long.valueOf(((LiveComposerNode) ZeusTransformUtils.preCheckCast(t2, LiveComposerNode.class, "com.byted.broadcast.lite")).getUpdateTime()), Comparable.class, "com.byted.broadcast.lite"));
        }
    }

    @JvmStatic
    public static final float a(Sticker sticker, int i) {
        l.d(sticker, "sticker");
        return a(sticker.getSmallItemConfig(), i);
    }

    @JvmStatic
    public static final int a(Sticker sticker, float f) {
        l.d(sticker, "sticker");
        return a(sticker.getSmallItemConfig(), f);
    }

    @JvmStatic
    public static final float a(Sticker.ComposerConfig composerConfig, int i) {
        int i2;
        double d2;
        double d3;
        if (LiveComposerMonitor.b()) {
            return c(composerConfig, i) / 100.0f;
        }
        if (i == 0) {
            return 0.0f;
        }
        int i3 = 100;
        if (composerConfig != null) {
            i3 = composerConfig.getMaxValue();
            i2 = composerConfig.getMinValue();
        } else {
            i2 = 0;
        }
        if (!(i2 < 0)) {
            return (float) ((((i3 - i2) * 1.0d) / 10000.0d) * i);
        }
        if (i > 0) {
            d2 = i3 * 1.0d;
            d3 = 5000.0d;
        } else {
            d2 = i2 * 1.0d;
            d3 = -5000.0d;
        }
        return (float) ((d2 / d3) * i * 2);
    }

    @JvmStatic
    public static final int a(Sticker.ComposerConfig composerConfig, float f) {
        int i;
        float f2;
        float f3;
        float f4;
        int i2 = 100;
        if (LiveComposerMonitor.b()) {
            return c(composerConfig, f * 100);
        }
        if (f == 0.0f) {
            return 0;
        }
        if (composerConfig != null) {
            i2 = composerConfig.getMaxValue();
            i = composerConfig.getMinValue();
        } else {
            i = 0;
        }
        if (i < 0) {
            if (f > 0) {
                f4 = 5000 / i2;
            } else {
                f4 = (-5000) / i;
            }
            f2 = f * f4;
            f3 = 2;
        } else {
            f2 = f * 10000;
            f3 = i2 - i;
        }
        return (int) (f2 / f3);
    }

    @JvmStatic
    public static final float b(Sticker.ComposerConfig composerConfig, int i) {
        int i2;
        int i3;
        int i4 = 100;
        int i5 = 0;
        if (composerConfig != null) {
            i3 = composerConfig.getMaxValue();
            i2 = composerConfig.getMinValue();
        } else {
            i2 = 0;
            i3 = 100;
        }
        boolean z = i2 < 0;
        if (z) {
            i4 = 50;
            i5 = -50;
        }
        int i6 = i4 - i5;
        int abs = Math.abs(i - i5);
        if (!z) {
            return i2 + (((i3 - i2) / 100.0f) * abs);
        }
        float f = abs;
        float f2 = i6 / 2.0f;
        return f >= f2 ? ((2 * (f - f2)) * i3) / 100.0f : ((2 * (f2 - f)) * i2) / 100.0f;
    }

    @JvmStatic
    public static final int b(Sticker.ComposerConfig composerConfig, float f) {
        int i;
        int i2;
        float f2;
        int i3;
        int i4 = 100;
        if (composerConfig != null) {
            i2 = composerConfig.getMaxValue();
            i = composerConfig.getMinValue();
        } else {
            i = 0;
            i2 = 100;
        }
        if (i < 0) {
            f2 = f >= ((float) 0) ? 50 + ((f / i2) * 50.0f) : 50 - ((f / i) * 50.0f);
            i3 = -50;
            i4 = 50;
        } else {
            f2 = ((f - i) / (i2 - i)) * 100.0f;
            i3 = 0;
        }
        float abs = ((f2 / 100.0f) * Math.abs(i4 - i3)) + i3;
        return (int) (abs > ((float) 0) ? abs + 0.5f : abs - 0.5f);
    }

    @JvmStatic
    public static final int b(int i, int i2, int i3) {
        return RangesKt.coerceAtMost(RangesKt.coerceAtLeast(i, i3), i2);
    }

    @JvmStatic
    public static final float c(Sticker.ComposerConfig composerConfig, int i) {
        return b(composerConfig, i);
    }

    @JvmStatic
    public static final int c(Sticker.ComposerConfig composerConfig, float f) {
        return b(composerConfig, f);
    }
}
