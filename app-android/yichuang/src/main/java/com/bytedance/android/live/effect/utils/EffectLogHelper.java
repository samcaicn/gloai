package com.bytedance.android.live.effect.utils;

import com.bytedance.android.live.effect.api.IHostLiveService;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.g;
import com.bytedance.android.live.effect.h;
import com.bytedance.android.live.effect.model.FilterModel;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: EffectLogHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0006H\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0018\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0007J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0017H\u0007J:\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\b\b\u0002\u0010#\u001a\u00020\u000fH\u0002JR\u0010$\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u000f28\b\u0002\u0010%\u001a2\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b'\u0012\b\b \u0012\u0004\b\b(\u001e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b'\u0012\b\b \u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00190&H\u0007J\u0018\u0010)\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0017H\u0007J\u0018\u0010*\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0017H\u0007J\u0010\u0010+\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u001cH\u0007JE\u0010-\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010.\u001a\u00020\u00052\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010#\u001a\u00020\u000f2\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\u001901H\u0007¢\u0006\u0002\u00102J\"\u00103\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010#\u001a\u00020\u000fH\u0002J\u0018\u00104\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0017H\u0007J \u00105\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u00106\u001a\u00020\u001cH\u0007J\b\u00107\u001a\u00020\u0019H\u0007J\u0016\u00108\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0005R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/bytedance/android/live/effect/utils/EffectLogHelper;", "", "()V", "oldBeautyValue", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "oldFilterId", "oldMakeupsValue", "findFilterNameById", "id", "float2String", "value", "isMakeupValueNotNull", "", "effect", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "makeups", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "makeupJson", "pos2FilterId", "pos", "", "saveFilterValue", "", "sendBeautyDialogShowDurationLog", "clickTime", "", "enterSourceType", "sendBeautyLog", "eventPage", "name", "tag", "defaultValue", "isLiveTakeDefault", "sendEffectSelectLog", "action", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "sendMakeUpLog", "sendFetchBeautyItemsDurationLog", "sendFetchMakeupItemsDurationLog", "sendFilterFetchLog", "startTime", "sendFilterSelect", "eventType", "filterIndex", "success", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;)V", "sendMakeupsLog", "sendStickerDialogShowDurationLog", "sendStickerDownloadDurationLog", "effectId", "showDialogSaveBeautyValue", "startLiveSetFilter", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.j.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class EffectLogHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final EffectLogHelper f4026a = new EffectLogHelper();

    /* renamed from: b, reason: collision with root package name */
    private static HashMap<String, Float> f4027b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private static HashMap<String, Float> f4028c = new HashMap<>();
    private static String d;

    @JvmStatic
    public static final void a(String str, String str2, Integer num) {
        a(str, str2, num, false, null, 24, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: EffectLogHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.j.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a extends m implements Function0<ab> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f4029a = new a();

        a() {
            super(0);
        }

        public final void a() {
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }
    }

    private EffectLogHelper() {
    }

    public static /* synthetic */ void a(String str, String str2, Integer num, boolean z, Function0 function0, int i, Object obj) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            str2 = "click";
        }
        if ((i & 4) != 0) {
            num = (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite");
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            function02 = (Function0) ZeusTransformUtils.preCheckCast(a.f4029a, Function0.class, "com.byted.broadcast.lite");
        }
        a(str, str2, num, z, function02);
    }

    @JvmStatic
    public static final void a(String str, String str2, Integer num, boolean z, Function0<ab> function0) {
        int intValue;
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        l.d(str, "eventPage");
        l.d(str2, "eventType");
        l.d(function02, "success");
        EffectLogHelper effectLogHelper = f4026a;
        if (num != null) {
            intValue = num.intValue();
        } else {
            c<Integer> cVar = com.bytedance.android.live.effect.base.a.a.f3844a;
            l.b(cVar, "LivePluginProperties.LIVE_FILTER_ID");
            Object value = cVar.getValue();
            l.b(value, "LivePluginProperties.LIVE_FILTER_ID.value");
            intValue = ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue();
        }
        String a2 = effectLogHelper.a(intValue);
        if (z || !l.a(a2, d) || g.a()) {
            IHostLiveService b2 = LiveEffectContext.f3807a.a().b();
            HashMap<String, String> hashMap = new HashMap<>();
            if (g.a() || (!l.a(a2, d))) {
                g d2 = LiveEffectContext.f3807a.c().d();
                l.b(d2, "liveFilterHelper");
                int g = d2.g();
                c<Integer> cVar2 = com.bytedance.android.live.effect.base.a.a.q;
                l.b(cVar2, "LivePluginProperties.LIVE_PREVIEW_FILTER_INTENSITY");
                Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Integer.class, "com.byted.broadcast.lite");
                boolean z2 = num2 != null && g == num2.intValue();
                boolean z3 = num != null && num.intValue() == 1;
                c<Integer> cVar3 = com.bytedance.android.live.effect.base.a.a.q;
                l.b(cVar3, "LivePluginProperties.LIVE_PREVIEW_FILTER_INTENSITY");
                hashMap.put("filter_value", String.valueOf(((Number) ZeusTransformUtils.preCheckCast(cVar3.getValue(), Number.class, "com.byted.broadcast.lite")).floatValue() / 100.0f));
                hashMap.put("is_default_value", z2 ? "1" : "0");
                hashMap.put("is_default_filter", z3 ? "1" : "0");
            }
            hashMap.put("event_page", str);
            hashMap.put("event_type", str2);
            hashMap.put("is_live_take_default", z ? "1" : "0");
            hashMap.put("filter_id", a2);
            hashMap.put("filter_name", effectLogHelper.a(a2));
            b2.a("livesdk_filter_select", hashMap);
            function02.invoke();
        }
    }

    private final String a(String str) {
        Object obj;
        Effect effect;
        String name;
        h a2 = h.a();
        l.b(a2, "LiveFilterManager.inst()");
        List<FilterModel> b2 = a2.b();
        l.b(b2, "allFilter");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(b2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            FilterModel filterModel = (FilterModel) ZeusTransformUtils.preCheckCast(obj, FilterModel.class, "com.byted.broadcast.lite");
            l.b(filterModel, "it");
            if (StringUtils.equal(filterModel.getFilterId(), str)) {
                break;
            }
        }
        FilterModel filterModel2 = (FilterModel) ZeusTransformUtils.preCheckCast(obj, FilterModel.class, "com.byted.broadcast.lite");
        return (filterModel2 == null || (effect = filterModel2.getEffect()) == null || (name = effect.getName()) == null) ? "" : name;
    }

    private final String a(int i) {
        h a2 = h.a();
        l.b(a2, "LiveFilterManager.inst()");
        List<FilterModel> b2 = a2.b();
        if (b2 == null || i >= b2.size()) {
            return "";
        }
        FilterModel filterModel = b2.get(i);
        l.b(filterModel, "allFilter[pos]");
        String filterId = ((FilterModel) ZeusTransformUtils.preCheckCast(filterModel, FilterModel.class, "com.byted.broadcast.lite")).getFilterId();
        l.b(filterId, "allFilter[pos].filterId");
        return filterId;
    }

    @JvmStatic
    public static final void a(long j, int i) {
        HashMap<String, String> hashMap = new HashMap<>();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_live", String.valueOf(i));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", "beauty");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf(System.currentTimeMillis() - j));
        LiveEffectContext.f3807a.a().b().a("livesdk_performance_anchor_bhv_monitor", hashMap);
    }

    @JvmStatic
    public static final void b(long j, int i) {
        long currentTimeMillis = System.currentTimeMillis() - j;
        if ((currentTimeMillis < ((long) 3600000)) && ((currentTimeMillis > 0 ? 1 : (currentTimeMillis == 0 ? 0 : -1)) > 0)) {
            HashMap<String, String> hashMap = new HashMap<>();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_live", String.valueOf(i));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", "beauty_beauty_tab");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf(currentTimeMillis));
            LiveEffectContext.f3807a.a().b().a("livesdk_performance_anchor_bhv_monitor", hashMap);
        }
    }

    @JvmStatic
    public static final void c(long j, int i) {
        long currentTimeMillis = System.currentTimeMillis() - j;
        if ((currentTimeMillis < ((long) 3600000)) && ((currentTimeMillis > 0 ? 1 : (currentTimeMillis == 0 ? 0 : -1)) > 0)) {
            HashMap<String, String> hashMap = new HashMap<>();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_live", String.valueOf(i));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", "beauty_makeup_tab");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf(currentTimeMillis));
            LiveEffectContext.f3807a.a().b().a("livesdk_performance_anchor_bhv_monitor", hashMap);
        }
    }

    @JvmStatic
    public static final void a(long j) {
        long currentTimeMillis = System.currentTimeMillis() - j;
        if ((currentTimeMillis < ((long) 3600000)) && ((currentTimeMillis > 0 ? 1 : (currentTimeMillis == 0 ? 0 : -1)) > 0)) {
            HashMap<String, String> hashMap = new HashMap<>();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_live", "0");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", "beauty_filter_tab");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("duration", String.valueOf(currentTimeMillis));
            LiveEffectContext.f3807a.a().b().a("livesdk_performance_anchor_bhv_monitor", hashMap);
        }
    }
}
