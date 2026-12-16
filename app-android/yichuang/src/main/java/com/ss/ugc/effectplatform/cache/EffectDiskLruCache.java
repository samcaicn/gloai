package com.ss.ugc.effectplatform.cache;

import c.a.d.a.c;
import c.a.d.a.d;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.cache.disklrucache.DiskLruCache;
import com.ss.ugc.effectplatform.cache.disklrucache.IAllowListKeyRule;
import com.ss.ugc.effectplatform.exception.CurrentEditingException;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.settings.SettingsFactory;
import com.ss.ugc.effectplatform.settings.Setttings;
import com.ss.ugc.effectplatform.util.TextUtils;
import com.ss.ugc.effectplatform.util.m;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: EffectDiskLruCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bJf\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0014\u001a\u00020\u00152:\b\u0002\u0010\u0016\u001a4\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\b\u0018\u00010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/EffectDiskLruCache;", "Lcom/ss/ugc/effectplatform/cache/DiskLruCacheImpl;", "effectConfiguration", "Lcom/ss/ugc/effectplatform/EffectConfig;", "(Lcom/ss/ugc/effectplatform/EffectConfig;)V", "jsonConverter", "Lcom/ss/ugc/effectplatform/bridge/jsonconverter/IJsonConverter;", "clear", "", "removeEffect", "effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "unzipEffect", "", "zipFilePath", "", "writeEffectZip", "effectResourceInputStream", "Lbytekn/foundation/io/file/FileInputStream;", "expectMD5", "contentLength", "", "onProgressCallback", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "progress", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.b.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectDiskLruCache extends DiskLruCacheImpl {
    public static final a b = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final c.a.b.b<Setttings> f1113e = new c.a.b.b<>((Object) null);

    /* renamed from: f, reason: collision with root package name */
    private static c.a.b.b<String> f1114f = new c.a.b.b<>((Object) null);

    /* renamed from: g, reason: collision with root package name */
    private static c.a.b.b<List<String>> f1115g = new c.a.b.b<>((Object) null);
    private static final IAllowListKeyRule h = (IAllowListKeyRule) ZeusTransformUtils.preCheckCast(new b(), IAllowListKeyRule.class, "com.byted.broadcast.lite");
    private final IJsonConverter c;

    /* renamed from: d, reason: collision with root package name */
    private final EffectConfig f1116d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectDiskLruCache(EffectConfig effectConfiguration) {
        super(effectConfiguration.getJ(), 0, 0, effectConfiguration.getJ(), h, 6, null);
        l.d(effectConfiguration, "effectConfiguration");
        this.f1116d = effectConfiguration;
        String str = "effectid_map";
        if (!TextUtils.a.a(m.a(effectConfiguration))) {
            str = m.a(effectConfiguration) + d.a.a() + "effectid_map";
        }
        f1113e.a(SettingsFactory.a.a(str, effectConfiguration.getD()));
        f1114f.a(effectConfiguration.getK());
        f1115g.a(effectConfiguration.B());
        this.c = effectConfiguration.getR();
    }

    public final String a(Effect effect, c effectResourceInputStream, String str, long j, Function2<? super Integer, ? super Long, ab> function2) {
        Setttings setttings;
        Function2<? super Integer, ? super Long, ab> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
        l.d(effect, "effect");
        l.d(effectResourceInputStream, "effectResourceInputStream");
        String a2 = DiskLruCache.a.a(effect.getId() + ".zip");
        try {
            Pair<String, Boolean> a3 = a(a2, effectResourceInputStream, str, j, function22);
            if (((Boolean) ZeusTransformUtils.preCheckCast(a3.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && (setttings = (Setttings) ZeusTransformUtils.preCheckCast(f1113e.a(), Setttings.class, "com.byted.broadcast.lite")) != null) {
                setttings.a(effect.getId(), effect.getEffect_id());
            }
            c.a.e.b.a.a("EffectDiskLruCache", "effect " + effect.getEffect_id() + ", name: " + effect.getName() + ", key: " + a2 + " end in disklrucache, result: " + ((Boolean) ZeusTransformUtils.preCheckCast(a3.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue());
            return (String) ZeusTransformUtils.preCheckCast(a3.a(), String.class, "com.byted.broadcast.lite");
        } catch (Exception e2) {
            c.a.e.b.a.a("EffectDiskLruCache", "fetch effect: " + effect.getEffect_id() + ", name: " + effect.getName() + " key: " + a2 + " write to disk failed!", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            if (!ZeusTransformUtils.instanceOf(e2, CurrentEditingException.class)) {
                d(a2);
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(Effect effect) {
        l.d(effect, "effect");
        d(effect.getId() + ".zip");
        String unzipPath = effect.getUnzipPath();
        if (unzipPath != null) {
            try {
                String d2 = d.a.d(unzipPath);
                if (d2 != null) {
                    d(d2);
                }
                d.a.g(unzipPath);
            } catch (Exception e2) {
                c.a.e.b.a(c.a.e.b.a, "EffectDiskLruCache", "remove effect failed! " + e2.getMessage(), (Throwable) null, 4, (Object) null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0063 A[Catch: Exception -> 0x023f, TRY_ENTER, TryCatch #0 {Exception -> 0x023f, blocks: (B:6:0x002b, B:8:0x0045, B:15:0x0063, B:17:0x0077, B:18:0x007c, B:21:0x0082, B:37:0x018f, B:39:0x0197, B:41:0x01ab, B:42:0x01b1, B:44:0x01b7, B:46:0x01bf, B:48:0x01c5, B:49:0x01ce, B:51:0x01f6, B:63:0x0165, B:65:0x0051, B:23:0x009d, B:25:0x00a7, B:26:0x00c6, B:28:0x00cc, B:30:0x00e9, B:32:0x00f6, B:33:0x0122, B:35:0x013a, B:36:0x0142), top: B:5:0x002b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0082 A[Catch: Exception -> 0x023f, TRY_LEAVE, TryCatch #0 {Exception -> 0x023f, blocks: (B:6:0x002b, B:8:0x0045, B:15:0x0063, B:17:0x0077, B:18:0x007c, B:21:0x0082, B:37:0x018f, B:39:0x0197, B:41:0x01ab, B:42:0x01b1, B:44:0x01b7, B:46:0x01bf, B:48:0x01c5, B:49:0x01ce, B:51:0x01f6, B:63:0x0165, B:65:0x0051, B:23:0x009d, B:25:0x00a7, B:26:0x00c6, B:28:0x00cc, B:30:0x00e9, B:32:0x00f6, B:33:0x0122, B:35:0x013a, B:36:0x0142), top: B:5:0x002b, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.lang.String r32, com.ss.ugc.effectplatform.model.Effect r33) {
        /*
            Method dump skipped, instructions count: 690
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.cache.EffectDiskLruCache.a(java.lang.String, com.ss.ugc.effectplatform.model.Effect):boolean");
    }

    /* compiled from: EffectDiskLruCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/EffectDiskLruCache$Companion;", "", "()V", "ALLOW_LIST_RULE", "Lcom/ss/ugc/effectplatform/cache/disklrucache/IAllowListKeyRule;", "EFFECT_ID_MAP", "", "TAG", "country", "Lbytekn/foundation/concurrent/SharedReference;", "draftDIRAllowList", "", "effectIdSp", "Lcom/ss/ugc/effectplatform/settings/Setttings;", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* compiled from: EffectDiskLruCache.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0016J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"com/ss/ugc/effectplatform/cache/EffectDiskLruCache$Companion$ALLOW_LIST_RULE$1", "Lcom/ss/ugc/effectplatform/cache/disklrucache/IAllowListKeyRule;", "brAllowList", "", "", "ruAllowList", "isAllowed", "", "key", "isCountry", "code", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class b implements IAllowListKeyRule {
        private final List<String> a = s.b("52310", "42494", "22435", "52308", "22428", "29412", "23202", "85256", "51522", "51092", "45973", "40781");
        private final List<String> b = s.b("52352", "42504", "50593", "249501", "22146", "166469", "221655", "234650", "240739", "203226");

        b() {
        }

        @Override // com.ss.ugc.effectplatform.cache.disklrucache.IAllowListKeyRule
        public boolean a(String key) {
            l.d(key, "key");
            if (TextUtils.a.a(key)) {
                return false;
            }
            c.a.e.b.a.a("EffectDiskLruCache", "cleaneffect: allowlist：" + key);
            Setttings setttings = (Setttings) ZeusTransformUtils.preCheckCast(EffectDiskLruCache.f1113e.a(), Setttings.class, "com.byted.broadcast.lite");
            if (setttings != null) {
                String a = Setttings.a.a(setttings, key, null, 2, null);
                if (b("BR") && this.a.contains(a)) {
                    c.a.e.b.a.a("EffectDiskLruCache", "cleaneffect: allowlist：BR, key: " + key);
                    return true;
                }
                if (!b("RU") || !this.b.contains(a)) {
                    List list = (List) ZeusTransformUtils.preCheckCast(EffectDiskLruCache.f1115g.a(), List.class, "com.byted.broadcast.lite");
                    if (list != null && list.contains(key)) {
                        c.a.e.b.a.a("EffectDiskLruCache", "cleaneffect: allowlist：draft, key: " + key);
                        return true;
                    }
                } else {
                    c.a.e.b.a.a("EffectDiskLruCache", "cleaneffect: allowlist：RU, key: " + key);
                    return true;
                }
            }
            return false;
        }

        public final boolean b(String code) {
            l.d(code, "code");
            c.a.e.b.a.a("EffectDiskLruCache", "cleaneffect: isCountry:" + code + " now:" + EffectDiskLruCache.f1114f);
            return !TextUtils.a.a(code) && l.a((Object) code, (Object) ZeusTransformUtils.preCheckCast(EffectDiskLruCache.f1114f.a(), String.class, "com.byted.broadcast.lite"));
        }
    }
}
