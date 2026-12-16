package com.ss.ugc.effectplatform.util;

import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;

/* compiled from: AlgorithmUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010\u0007\u001a\u00020\bH\u0002J'\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bH\u0007JA\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e2\u001a\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0018\u00010\u0004H\u0002¢\u0006\u0002\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/ss/ugc/effectplatform/util/AlgorithmUtils;", "", "()V", "getModelNamesOfEffect", "", "", "", "effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "jsonConverter", "Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;", "getRequirementsOfEffect", "", "getResourceNameArrayOfEffect", "", "(Lcom/ss/ugc/effectplatform/model/Effect;Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;)[Ljava/lang/String;", "isRequirementsInvalid", "", "mergeRequirementsAndModelNames", "requirements", "modelNamesMap", "([Ljava/lang/String;Ljava/util/Map;)[Ljava/lang/String;", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.util.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class AlgorithmUtils {
    public static final AlgorithmUtils a = new AlgorithmUtils();

    private AlgorithmUtils() {
    }

    @JvmStatic
    public static final Map<String, List<String>> a(Effect effect, IJsonConverter iJsonConverter) {
        kotlin.jvm.internal.l.d(effect, "effect");
        String model_names = effect.getModel_names();
        c.a.e.b.a.a("effect_platform", "EffectUtils#getModelNamesOfEffect->effectId = " + effect.getEffect_id() + ", modelNames = " + model_names);
        if (TextUtils.a.a(model_names) || iJsonConverter == null) {
            return null;
        }
        if (model_names == null) {
            try {
                kotlin.jvm.internal.l.a();
            } catch (Exception e2) {
                c.a.e.b.a.a("effect_platform", "EffectUtils#getModelNamesOfEffect", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
                return null;
            }
        }
        return (Map) ZeusTransformUtils.preCheckCast(iJsonConverter.getA().a(model_names, Map.class), Map.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0117  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String[] b(com.ss.ugc.effectplatform.model.Effect r11, com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter r12) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.util.AlgorithmUtils.b(com.ss.ugc.effectplatform.model.Effect, com.ss.ugc.effectplatform.a.b.b):java.lang.String[]");
    }

    @JvmStatic
    public static final boolean a(Effect effect) {
        int i;
        int i2;
        kotlin.jvm.internal.l.d(effect, "effect");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(effect.getRequirements_sec(), Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            return false;
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(effect.getRequirements(), Iterable.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(iterable, Collection.class) && ((Collection) ZeusTransformUtils.preCheckCast(iterable, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            i = 0;
        } else {
            Iterator it = iterable.iterator();
            i = 0;
            while (it.hasNext()) {
                if ((!kotlin.text.n.a((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite"))) && (i = i + 1) < 0) {
                    kotlin.collections.s.c();
                }
            }
        }
        List<String> requirements_sec = effect.getRequirements_sec();
        if (requirements_sec != null) {
            Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(requirements_sec, Iterable.class, "com.byted.broadcast.lite");
            if (!ZeusTransformUtils.instanceOf(iterable2, Collection.class) || !((Collection) ZeusTransformUtils.preCheckCast(iterable2, Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
                Iterator it2 = iterable2.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    if ((!kotlin.text.n.a((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite"))) && (i2 = i2 + 1) < 0) {
                        kotlin.collections.s.c();
                    }
                }
                return i2 == 0 && i2 != i;
            }
        }
        i2 = 0;
        if (i2 == 0) {
        }
    }

    private final String[] a(String[] strArr, Map<String, ? extends List<String>> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (c.a.g.a.a.a(map2)) {
            return strArr;
        }
        if (map2 == null) {
            return null;
        }
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            list.addAll((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), List.class, "com.byted.broadcast.lite"), Collection.class, "com.byted.broadcast.lite"));
        }
        List list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        if (strArr != null) {
            list2.addAll((Collection) ZeusTransformUtils.preCheckCast(kotlin.collections.j.j(strArr), Collection.class, "com.byted.broadcast.lite"));
        }
        list2.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
        Object[] array = ((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite")).toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    private final List<String> b(Effect effect) {
        return kotlin.collections.s.d((Collection) ZeusTransformUtils.preCheckCast(effect.getRequirements(), Collection.class, "com.byted.broadcast.lite"));
    }
}
