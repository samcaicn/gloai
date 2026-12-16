package com.bytedance.android.live.browser;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Utils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0012\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0002H\u0096\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R/\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t0\b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/browser/ReadonlyJSONObjectMap;", "Lkotlin/collections/AbstractMap;", "", "", "delegate", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "entries", "", "", "getEntries", "()Ljava/util/Set;", "entries$delegate", "Lkotlin/Lazy;", "size", "", "getSize", "()I", "get", "key", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.z, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ReadonlyJSONObjectMap extends kotlin.collections.d<String, Object> {

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.g f3268b;

    /* renamed from: c, reason: collision with root package name */
    private final JSONObject f3269c;

    public Set<Map.Entry<String, Object>> a() {
        return (Set) ZeusTransformUtils.preCheckCast(this.f3268b.a(), Set.class, "com.byted.broadcast.lite");
    }

    /* compiled from: Utils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\r\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002*\u0001\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "com/bytedance/android/live/browser/ReadonlyJSONObjectMap$entries$2$1$1", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.z$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<Set<? extends AnonymousClass1.C00981>> {
        a() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Utils.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "com/bytedance/android/live/browser/ReadonlyJSONObjectMap$entries$2$1$1", "it", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/String;)Lcom/bytedance/android/live/browser/ReadonlyJSONObjectMap$entries$2$1$1;"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.z$a$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function1<String, C00981> {
            AnonymousClass1() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            }

            /* compiled from: Utils.kt */
            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001R\u0014\u0010\u0004\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/bytedance/android/live/browser/ReadonlyJSONObjectMap$entries$2$1$1", "", "", "", "key", "getKey", "()Ljava/lang/String;", "value", "getValue", "()Ljava/lang/Object;", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
            /* renamed from: com.bytedance.android.live.browser.z$a$1$1, reason: invalid class name and collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
            public static final class C00981 implements Map.Entry<String, Object>, kotlin.jvm.internal.a.a {

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ String f3273b;

                @Override // java.util.Map.Entry
                public Object setValue(Object obj) {
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                }

                C00981(String str) {
                    this.f3273b = str;
                }

                @Override // java.util.Map.Entry
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public String getKey() {
                    String str = this.f3273b;
                    kotlin.jvm.internal.l.b(str, "it");
                    return str;
                }

                @Override // java.util.Map.Entry
                public Object getValue() {
                    Object b2;
                    Object opt = ReadonlyJSONObjectMap.this.f3269c.opt(this.f3273b);
                    if (opt == null) {
                        return null;
                    }
                    b2 = aa.b(opt);
                    return b2;
                }
            }

            public final C00981 a(String str) {
                return new C00981(str);
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Set<AnonymousClass1.C00981> invoke() {
            Iterator<String> keys = ReadonlyJSONObjectMap.this.f3269c.keys();
            kotlin.jvm.internal.l.b(keys, "delegate.keys()");
            return kotlin.d.h.i(kotlin.d.h.c(kotlin.d.h.a(keys), (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(), Function1.class, "com.byted.broadcast.lite")));
        }
    }

    public Object a(String str, Object obj) {
        return super.getOrDefault(str, obj);
    }

    public boolean b(String str) {
        return super.containsKey(str);
    }

    public final boolean containsKey(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            return b((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    public final Object get(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        return ZeusTransformUtils.instanceOf(obj, String.class) ? a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), obj2) : obj2;
    }

    public ReadonlyJSONObjectMap(JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(jSONObject, "delegate");
        this.f3269c = jSONObject;
        this.f3268b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new a(), Function0.class, "com.byted.broadcast.lite"));
    }

    public Object a(String str) {
        Object b2;
        kotlin.jvm.internal.l.d(str, "key");
        Object obj = this.f3269c.get(str);
        if (obj == null) {
            return null;
        }
        b2 = aa.b(obj);
        return b2;
    }

    public int b() {
        return this.f3269c.length();
    }
}
