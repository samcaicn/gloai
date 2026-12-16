package com.bytedance.android.annie.card;

import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.k;

/* compiled from: ContainerInitialPropsManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005R;\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/card/ContainerInitialPropsManager;", "", "()V", "mInitialProps", "Ljava/util/HashMap;", "", "Lcom/google/gson/JsonObject;", "Lkotlin/collections/HashMap;", "getMInitialProps", "()Ljava/util/HashMap;", "mInitialProps$delegate", "Lkotlin/Lazy;", "addData", "", "key", "data", "getData", "removeData", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ContainerInitialPropsManager {

    /* renamed from: a, reason: collision with root package name */
    public static final ContainerInitialPropsManager f1363a = new ContainerInitialPropsManager();

    /* renamed from: b, reason: collision with root package name */
    private static final g f1364b = h.a(k.c, (Function0) ZeusTransformUtils.preCheckCast(a.f1365a, Function0.class, "com.byted.broadcast.lite"));

    private final HashMap<String, JsonObject> a() {
        return (HashMap) ZeusTransformUtils.preCheckCast(f1364b.a(), HashMap.class, "com.byted.broadcast.lite");
    }

    private ContainerInitialPropsManager() {
    }

    /* compiled from: ContainerInitialPropsManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003`\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Ljava/util/HashMap;", "", "Lcom/google/gson/JsonObject;", "Lkotlin/collections/HashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.card.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<HashMap<String, JsonObject>> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1365a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<String, JsonObject> invoke() {
            return new HashMap<>();
        }
    }

    public final void a(String str, JsonObject jsonObject) {
        l.d(str, "key");
        ((Map) ZeusTransformUtils.preCheckCast(a(), Map.class, "com.byted.broadcast.lite")).put(str, jsonObject);
    }

    public final JsonObject a(String str) {
        l.d(str, "key");
        return (JsonObject) ZeusTransformUtils.preCheckCast(a().get(str), JsonObject.class, "com.byted.broadcast.lite");
    }

    public final void b(String str) {
        l.d(str, "key");
        a().remove(str);
    }
}
