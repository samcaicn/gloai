package com.bytedance.android.live.core.utils;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: TypeDelegationPrefs.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001:\u0006\u000e\u000f\u0010\u0011\u0012\u0013B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;", "", "prefName", "", "userId", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getPrefName", "()Ljava/lang/String;", "prefs", "Lcom/bytedance/ies/utility/SharedPrefHelper;", "kotlin.jvm.PlatformType", "getUserId", "()Lkotlin/jvm/functions/Function0;", "PrefDailyKey", "PrefKey", "PrefUserDailyKey", "PrefUserKey", "PrefUserWeekKey", "PrefWeekKey", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.utils.TypeDelegationPrefs, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class TypeDelegationPrefs {

    /* renamed from: a, reason: collision with root package name */
    private final com.bytedance.ies.e.a f3620a;

    /* renamed from: b, reason: collision with root package name */
    private final String f3621b;

    /* renamed from: c, reason: collision with root package name */
    private final Function0<String> f3622c;

    public TypeDelegationPrefs(String str, Function0<String> function0) {
        com.bytedance.ies.e.a a2;
        Function0<String> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        this.f3621b = str;
        this.f3622c = function02;
        if (str == null) {
            a2 = com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        } else {
            a2 = com.bytedance.ies.e.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), str);
        }
        this.f3620a = a2;
    }

    public /* synthetic */ TypeDelegationPrefs(String str, Function0 function0, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite") : str, (i & 2) != 0 ? (Function0) ZeusTransformUtils.preCheckCast((Object) null, Function0.class, "com.byted.broadcast.lite") : (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"));
    }

    public final Function0<String> a() {
        return this.f3622c;
    }

    /* compiled from: TypeDelegationPrefs.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0096\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0002\u0010\u0006J$\u0010\f\u001a\u00028\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u00022\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000fH\u0096\u0002¢\u0006\u0002\u0010\u0010J,\u0010\u0011\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u00022\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0013\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0014R\u0016\u0010\u0005\u001a\u00028\u0000X\u0084\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u0004X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefKey;", "T", "", "key", "", "default", "(Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;Ljava/lang/String;Ljava/lang/Object;)V", "getDefault", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getKey", "()Ljava/lang/String;", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "setValue", "", "value", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.utils.TypeDelegationPrefs$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class b<T> {

        /* renamed from: a, reason: collision with root package name */
        private final String f3624a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ TypeDelegationPrefs f3625b;

        /* renamed from: c, reason: collision with root package name */
        private final T f3626c;

        public b(TypeDelegationPrefs typeDelegationPrefs, String str, T t) {
            kotlin.jvm.internal.l.d(str, "key");
            kotlin.jvm.internal.l.d(t, "default");
            this.f3625b = typeDelegationPrefs;
            this.f3624a = str;
            this.f3626c = t;
        }

        /* renamed from: a, reason: from getter */
        public String getF3624a() {
            return this.f3624a;
        }

        public final T b() {
            return this.f3626c;
        }

        public T a(Object obj, kotlin.c.h<?> hVar) {
            kotlin.jvm.internal.l.d((kotlin.c.h) ZeusTransformUtils.wrapperContextForParams(hVar, kotlin.c.h.class, "com.byted.broadcast.lite"), "property");
            com.bytedance.ies.e.a aVar = this.f3625b.f3620a;
            T t = this.f3626c;
            if (ZeusTransformUtils.instanceOf(t, String.class)) {
                String a2 = aVar.a(getF3624a(), (String) ZeusTransformUtils.preCheckCast(this.f3626c, String.class, "com.byted.broadcast.lite"));
                if (a2 != null) {
                    return (T) ZeusTransformUtils.preCheckCast(a2, Object.class, "com.byted.broadcast.lite");
                }
                throw new kotlin.u("null cannot be cast to non-null type T");
            }
            if (ZeusTransformUtils.instanceOf(t, Integer.class)) {
                return (T) ZeusTransformUtils.preCheckCast(Integer.valueOf(aVar.a(getF3624a(), ((Number) ZeusTransformUtils.preCheckCast(this.f3626c, Number.class, "com.byted.broadcast.lite")).intValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(t, Long.class)) {
                return (T) ZeusTransformUtils.preCheckCast(Long.valueOf(aVar.a(getF3624a(), ((Number) ZeusTransformUtils.preCheckCast(this.f3626c, Number.class, "com.byted.broadcast.lite")).longValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(t, Boolean.class)) {
                return (T) ZeusTransformUtils.preCheckCast(Boolean.valueOf(aVar.a(getF3624a(), ((Boolean) ZeusTransformUtils.preCheckCast(this.f3626c, Boolean.class, "com.byted.broadcast.lite")).booleanValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(t, Float.class)) {
                return (T) ZeusTransformUtils.preCheckCast(Float.valueOf(aVar.a(getF3624a(), ((Number) ZeusTransformUtils.preCheckCast(this.f3626c, Number.class, "com.byted.broadcast.lite")).floatValue())), Object.class, "com.byted.broadcast.lite");
            }
            if (!ZeusTransformUtils.instanceOf(t, Set.class)) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("not support type " + this.f3626c.getClass()).toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            String f3624a = getF3624a();
            T t2 = this.f3626c;
            if (t2 == null) {
                throw new kotlin.u("null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            }
            Set a3 = aVar.a(f3624a, (Set) ZeusTransformUtils.preCheckCast(t2, Set.class, "com.byted.broadcast.lite"));
            if (a3 != null) {
                return (T) ZeusTransformUtils.preCheckCast(a3, Object.class, "com.byted.broadcast.lite");
            }
            throw new kotlin.u("null cannot be cast to non-null type T");
        }

        public void a(Object obj, kotlin.c.h<?> hVar, T t) {
            kotlin.jvm.internal.l.d((kotlin.c.h) ZeusTransformUtils.wrapperContextForParams(hVar, kotlin.c.h.class, "com.byted.broadcast.lite"), "property");
            kotlin.jvm.internal.l.d(t, "value");
            this.f3625b.f3620a.b(getF3624a(), t);
        }
    }

    /* compiled from: TypeDelegationPrefs.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\f\u0012\u0004\u0012\u0002H\u00010\u0003R\u00020\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00068TX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefUserKey;", "T", "", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefKey;", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;", "key", "", "default", "(Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;Ljava/lang/String;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/String;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.utils.TypeDelegationPrefs$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class d<T> extends b<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TypeDelegationPrefs f3628a;

        /* renamed from: c, reason: collision with root package name */
        private final String f3629c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(TypeDelegationPrefs typeDelegationPrefs, String str, T t) {
            super(typeDelegationPrefs, str, t);
            kotlin.jvm.internal.l.d(str, "key");
            kotlin.jvm.internal.l.d(t, "default");
            this.f3628a = typeDelegationPrefs;
            this.f3629c = str;
        }

        @Override // com.bytedance.android.live.core.utils.TypeDelegationPrefs.b
        /* renamed from: a */
        public String getF3624a() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.f3629c);
            Function0<String> a2 = this.f3628a.a();
            if (a2 == null) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("[PrefUserKey] should use after [TypeDelegationPrefs.userId] imps".toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            sb.append((String) ZeusTransformUtils.preCheckCast(a2.invoke(), String.class, "com.byted.broadcast.lite"));
            return sb.toString();
        }
    }

    /* compiled from: TypeDelegationPrefs.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0096\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\f\u0012\u0004\u0012\u0002H\u00010\u0003R\u00020\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\bJ$\u0010\t\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00022\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0096\u0002¢\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefDailyKey;", "T", "", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefKey;", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;", "key", "", "default", "(Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;Ljava/lang/String;Ljava/lang/Object;)V", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "setValue", "", "value", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.utils.TypeDelegationPrefs$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class a<T> extends b<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TypeDelegationPrefs f3623a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TypeDelegationPrefs typeDelegationPrefs, String str, T t) {
            super(typeDelegationPrefs, str, t);
            kotlin.jvm.internal.l.d(str, "key");
            kotlin.jvm.internal.l.d(t, "default");
            this.f3623a = typeDelegationPrefs;
        }

        @Override // com.bytedance.android.live.core.utils.TypeDelegationPrefs.b
        public T a(Object obj, kotlin.c.h<?> hVar) {
            long c2;
            kotlin.jvm.internal.l.d((kotlin.c.h) ZeusTransformUtils.wrapperContextForParams(hVar, kotlin.c.h.class, "com.byted.broadcast.lite"), "property");
            long a2 = this.f3623a.f3620a.a(getF3624a(), 0L);
            long j = 4294967295L & a2;
            c2 = aw.c();
            if (j != c2) {
                return b();
            }
            T b2 = b();
            if (ZeusTransformUtils.instanceOf(b2, Integer.class)) {
                return (T) ZeusTransformUtils.preCheckCast(Integer.valueOf((int) (a2 >> 32)), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(b2, Boolean.class)) {
                return (T) ZeusTransformUtils.preCheckCast(Boolean.valueOf((a2 >> 32) == 1), Object.class, "com.byted.broadcast.lite");
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("not support type " + b().getClass()).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.live.core.utils.TypeDelegationPrefs.b
        public void a(Object obj, kotlin.c.h<?> hVar, T t) {
            long c2;
            long c3;
            kotlin.jvm.internal.l.d((kotlin.c.h) ZeusTransformUtils.wrapperContextForParams(hVar, kotlin.c.h.class, "com.byted.broadcast.lite"), "property");
            kotlin.jvm.internal.l.d(t, "value");
            com.bytedance.ies.e.a aVar = this.f3623a.f3620a;
            if (ZeusTransformUtils.instanceOf(t, Integer.class)) {
                c3 = aw.c();
                aVar.b(getF3624a(), Long.valueOf((((Number) ZeusTransformUtils.preCheckCast(t, Number.class, "com.byted.broadcast.lite")).intValue() << 32) | c3));
                return;
            }
            if (ZeusTransformUtils.instanceOf(t, Boolean.class)) {
                String a2 = getF3624a();
                long j = (((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 1L : 0L) << 32;
                c2 = aw.c();
                aVar.b(a2, Long.valueOf(j | c2));
                return;
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("not support type " + b().getClass()).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: TypeDelegationPrefs.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\f\u0012\u0004\u0012\u0002H\u00010\u0003R\u00020\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00068TX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefUserDailyKey;", "T", "", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefDailyKey;", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;", "key", "", "default", "(Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;Ljava/lang/String;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/String;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.utils.TypeDelegationPrefs$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class c<T> extends a<T> {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ TypeDelegationPrefs f3627c;
        private final String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(TypeDelegationPrefs typeDelegationPrefs, String str, T t) {
            super(typeDelegationPrefs, str, t);
            kotlin.jvm.internal.l.d(str, "key");
            kotlin.jvm.internal.l.d(t, "default");
            this.f3627c = typeDelegationPrefs;
            this.d = str;
        }

        @Override // com.bytedance.android.live.core.utils.TypeDelegationPrefs.b
        /* renamed from: a */
        public String getF3624a() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.d);
            Function0<String> a2 = this.f3627c.a();
            if (a2 == null) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("[PrefUserKey] should use after [TypeDelegationPrefs.userId] imps".toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            sb.append((String) ZeusTransformUtils.preCheckCast(a2.invoke(), String.class, "com.byted.broadcast.lite"));
            return sb.toString();
        }
    }

    /* compiled from: TypeDelegationPrefs.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0096\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\f\u0012\u0004\u0012\u0002H\u00010\u0003R\u00020\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\bJ$\u0010\t\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u00022\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\fH\u0096\u0002¢\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u0010\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefWeekKey;", "T", "", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefKey;", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;", "key", "", "default", "(Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;Ljava/lang/String;Ljava/lang/Object;)V", "getValue", "thisRef", "property", "Lkotlin/reflect/KProperty;", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/Object;", "setValue", "", "value", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/Object;)V", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.utils.TypeDelegationPrefs$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class f<T> extends b<T> {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ TypeDelegationPrefs f3631c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(TypeDelegationPrefs typeDelegationPrefs, String str, T t) {
            super(typeDelegationPrefs, str, t);
            kotlin.jvm.internal.l.d(str, "key");
            kotlin.jvm.internal.l.d(t, "default");
            this.f3631c = typeDelegationPrefs;
        }

        @Override // com.bytedance.android.live.core.utils.TypeDelegationPrefs.b
        public T a(Object obj, kotlin.c.h<?> hVar) {
            long d;
            kotlin.jvm.internal.l.d((kotlin.c.h) ZeusTransformUtils.wrapperContextForParams(hVar, kotlin.c.h.class, "com.byted.broadcast.lite"), "property");
            long a2 = this.f3631c.f3620a.a(getF3624a(), 0L);
            long j = 4294967295L & a2;
            d = aw.d();
            if (j != d) {
                return b();
            }
            T b2 = b();
            if (ZeusTransformUtils.instanceOf(b2, Integer.class)) {
                return (T) ZeusTransformUtils.preCheckCast(Integer.valueOf((int) (a2 >> 32)), Object.class, "com.byted.broadcast.lite");
            }
            if (ZeusTransformUtils.instanceOf(b2, Boolean.class)) {
                return (T) ZeusTransformUtils.preCheckCast(Boolean.valueOf((a2 >> 32) == 1), Object.class, "com.byted.broadcast.lite");
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("not support type " + b().getClass()).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.live.core.utils.TypeDelegationPrefs.b
        public void a(Object obj, kotlin.c.h<?> hVar, T t) {
            long d;
            long d2;
            kotlin.jvm.internal.l.d((kotlin.c.h) ZeusTransformUtils.wrapperContextForParams(hVar, kotlin.c.h.class, "com.byted.broadcast.lite"), "property");
            kotlin.jvm.internal.l.d(t, "value");
            com.bytedance.ies.e.a aVar = this.f3631c.f3620a;
            if (ZeusTransformUtils.instanceOf(t, Integer.class)) {
                d2 = aw.d();
                aVar.b(getF3624a(), Long.valueOf((((Number) ZeusTransformUtils.preCheckCast(t, Number.class, "com.byted.broadcast.lite")).intValue() << 32) | d2));
                return;
            }
            if (ZeusTransformUtils.instanceOf(t, Boolean.class)) {
                String a2 = getF3624a();
                long j = (((Boolean) ZeusTransformUtils.preCheckCast(t, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 1L : 0L) << 32;
                d = aw.d();
                aVar.b(a2, Long.valueOf(j | d));
                return;
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(("not support type " + b().getClass()).toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: TypeDelegationPrefs.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0004\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\f\u0012\u0004\u0012\u0002H\u00010\u0003R\u00020\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0002\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00068TX\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefUserWeekKey;", "T", "", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs$PrefWeekKey;", "Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;", "key", "", "default", "(Lcom/bytedance/android/live/core/utils/TypeDelegationPrefs;Ljava/lang/String;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/String;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.utils.TypeDelegationPrefs$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class e<T> extends f<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TypeDelegationPrefs f3630a;
        private final String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(TypeDelegationPrefs typeDelegationPrefs, String str, T t) {
            super(typeDelegationPrefs, str, t);
            kotlin.jvm.internal.l.d(str, "key");
            kotlin.jvm.internal.l.d(t, "default");
            this.f3630a = typeDelegationPrefs;
            this.d = str;
        }

        @Override // com.bytedance.android.live.core.utils.TypeDelegationPrefs.b
        /* renamed from: a */
        public String getF3624a() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.d);
            Function0<String> a2 = this.f3630a.a();
            if (a2 == null) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("[PrefUserKey] should use after [TypeDelegationPrefs.userId] imps".toString()), Throwable.class, "com.byted.broadcast.lite"));
            }
            sb.append((String) ZeusTransformUtils.preCheckCast(a2.invoke(), String.class, "com.byted.broadcast.lite"));
            return sb.toString();
        }
    }
}
