package com.bytedance.android.annie.api.d.subscribe;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: IDataSubscribe.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\bf\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0011J\u000f\u0010\u0003\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u001e\u0010\t\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\r2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/annie/api/data/subscribe/IDataProvider;", "T", "", "currentValue", "()Ljava/lang/Object;", "getValueByKey", "Lcom/google/gson/JsonElement;", "key", "", "getValueByKeyParam", "keyParam", "element", "paths", "", "split", "", "toFrozenState", "Companion", "annie-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.a.d.a_.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IDataProvider<T> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f964a = a.f965a;

    JsonElement a(String str, JsonElement jsonElement);

    JsonElement a(List<String> list, JsonElement jsonElement);

    char b();

    JsonElement b(String str);

    IDataProvider<T> c();

    String c_();

    T d();

    /* compiled from: IDataSubscribe.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/annie/api/data/subscribe/IDataProvider$Companion;", "", "()V", "DEFAULT_SPLIT", "", "annie-api_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.d.a_.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f965a = new a();

        private a() {
        }
    }

    /* compiled from: IDataSubscribe.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.a.d.a_.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {
        public static <T> char a(IDataProvider<T> iDataProvider) {
            return '.';
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static <T> JsonElement a(IDataProvider<T> iDataProvider, String str) {
            JsonElement a2;
            IDataProvider iDataProvider2 = (IDataProvider) ZeusTransformUtils.wrapperContextForParams(iDataProvider, IDataProvider.class, "com.byted.broadcast.lite");
            l.d(str, "key");
            Object d = iDataProvider2.d();
            if (d != null) {
                if (ZeusTransformUtils.instanceOf(d, JsonElement.class)) {
                    a2 = (JsonElement) ZeusTransformUtils.preCheckCast(d, JsonElement.class, "com.byted.broadcast.lite");
                } else {
                    a2 = GsonUtil.f962a.a(d);
                }
                if (a2 != null) {
                    return !a2.isJsonObject() ? a2 : iDataProvider2.a(str, a2);
                }
            }
            return (JsonElement) ZeusTransformUtils.preCheckCast(new JsonObject(), JsonElement.class, "com.byted.broadcast.lite");
        }

        public static <T> JsonElement a(IDataProvider<T> iDataProvider, String str, JsonElement jsonElement) {
            IDataProvider iDataProvider2 = (IDataProvider) ZeusTransformUtils.wrapperContextForParams(iDataProvider, IDataProvider.class, "com.byted.broadcast.lite");
            l.d(str, "keyParam");
            l.d(jsonElement, "element");
            return ((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0 ? jsonElement : iDataProvider2.a(n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), new char[]{iDataProvider2.b()}, false, 0, 6, (Object) null), jsonElement);
        }

        public static <T> JsonElement a(IDataProvider<T> iDataProvider, List<String> list, JsonElement jsonElement) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "paths");
            l.d(jsonElement, "element");
            JsonObject jsonObject = new JsonObject();
            int i = 0;
            JsonObject jsonObject2 = jsonObject;
            for (T t : (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")) {
                int i2 = i + 1;
                if (i < 0) {
                    s.b();
                }
                String str = (String) ZeusTransformUtils.preCheckCast(t, String.class, "com.byted.broadcast.lite");
                if (jsonElement.isJsonObject()) {
                    jsonElement = jsonElement.getAsJsonObject().get(str);
                    l.b(jsonElement, "currentElement.asJsonObject.get(path)");
                } else {
                    JsonNull jsonNull = JsonNull.INSTANCE;
                    l.b(jsonNull, "JsonNull.INSTANCE");
                    jsonElement = (JsonElement) ZeusTransformUtils.preCheckCast(jsonNull, JsonElement.class, "com.byted.broadcast.lite");
                }
                if (i == list2.size() - 1) {
                    jsonObject2.getAsJsonObject().add(str, jsonElement);
                } else {
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject2.getAsJsonObject().add(str, (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject3, JsonElement.class, "com.byted.broadcast.lite"));
                    jsonObject2 = jsonObject3;
                }
                i = i2;
            }
            return (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject, JsonElement.class, "com.byted.broadcast.lite");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static <T> IDataProvider<T> b(IDataProvider<T> iDataProvider) {
            JsonElement a2;
            IDataProvider iDataProvider2 = (IDataProvider) ZeusTransformUtils.wrapperContextForParams(iDataProvider, IDataProvider.class, "com.byted.broadcast.lite");
            Object d = iDataProvider2.d();
            if (ZeusTransformUtils.instanceOf(d, JsonElement.class)) {
                a2 = (JsonElement) ZeusTransformUtils.preCheckCast(d, JsonElement.class, "com.byted.broadcast.lite");
            } else {
                a2 = GsonUtil.f962a.a(d);
            }
            return (IDataProvider) ZeusTransformUtils.preCheckCast(new FrozenState(iDataProvider2, d, a2), IDataProvider.class, "com.byted.broadcast.lite");
        }
    }
}
