package com.bytedance.android.livesdk.live.d;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: GsonProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements g.b<Gson> {
    @Override // com.bytedance.android.livesdk.al.g.b
    public g.b.a<Gson> setup(g.b.a<Gson> aVar) {
        GsonBuilder fieldNamingPolicy = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        Map<Type, Object> a2 = a();
        if (a2 != null) {
            Iterator<Type> it = a2.keySet().iterator();
            while (it.hasNext()) {
                Type type = (Type) ZeusTransformUtils.preCheckCast(it.next(), Type.class, "com.byted.broadcast.lite");
                fieldNamingPolicy.registerTypeAdapter(type, a2.get(type));
            }
        }
        GsonBuilder fieldNamingPolicy2 = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES);
        if (a2 != null) {
            Iterator<Type> it2 = a2.keySet().iterator();
            while (it2.hasNext()) {
                Type type2 = (Type) ZeusTransformUtils.preCheckCast(it2.next(), Type.class, "com.byted.broadcast.lite");
                fieldNamingPolicy2.registerTypeAdapter(type2, a2.get(type2));
            }
        }
        Gson create = fieldNamingPolicy2.create();
        fieldNamingPolicy.registerTypeAdapter(com.bytedance.android.live.network.response.b.class, new c(create));
        fieldNamingPolicy.registerTypeAdapter(com.bytedance.android.live.network.response.d.class, new f(create));
        fieldNamingPolicy.registerTypeAdapter(com.bytedance.android.live.network.response.a_.class, new C0171b(create));
        fieldNamingPolicy.registerTypeAdapter(com.bytedance.android.live.network.response.c.class, new e(create));
        return aVar.a(fieldNamingPolicy.create()).a();
    }

    private static Map<Type, Object> a() {
        HashMap hashMap = new HashMap();
        AnonymousClass1 anonymousClass1 = null;
        hashMap.put(Room.class, new g(anonymousClass1));
        hashMap.put(Boolean.class, new d(anonymousClass1));
        hashMap.put(Boolean.TYPE, new d(anonymousClass1));
        return hashMap;
    }

    /* compiled from: GsonProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class c extends a<com.bytedance.android.live.network.response.b> {
        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return a(jsonElement, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), (JsonDeserializationContext) ZeusTransformUtils.wrapperContextForParams(jsonDeserializationContext, JsonDeserializationContext.class, "com.byted.broadcast.lite"));
        }

        c(Gson gson) {
            super(gson);
        }

        public com.bytedance.android.live.network.response.b a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.network.response.b bVar = (com.bytedance.android.live.network.response.b) ZeusTransformUtils.preCheckCast(this.a.fromJson(jsonElement, type2), com.bytedance.android.live.network.response.b.class, "com.byted.broadcast.lite");
            if (bVar.statusCode != 0) {
                bVar.error = (RequestError) ZeusTransformUtils.preCheckCast(this.a.fromJson(jsonElement.getAsJsonObject().get("data"), RequestError.class), RequestError.class, "com.byted.broadcast.lite");
            }
            return bVar;
        }
    }

    /* compiled from: GsonProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class f extends a<com.bytedance.android.live.network.response.d> {
        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return a(jsonElement, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), (JsonDeserializationContext) ZeusTransformUtils.wrapperContextForParams(jsonDeserializationContext, JsonDeserializationContext.class, "com.byted.broadcast.lite"));
        }

        f(Gson gson) {
            super(gson);
        }

        public com.bytedance.android.live.network.response.d a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.network.response.d dVar = (com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(this.a.fromJson(jsonElement, type2), com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite");
            if (dVar.statusCode != 0) {
                dVar.error = (RequestError) ZeusTransformUtils.preCheckCast(this.a.fromJson(jsonElement.getAsJsonObject().get("data"), RequestError.class), RequestError.class, "com.byted.broadcast.lite");
            }
            return dVar;
        }
    }

    /* compiled from: GsonProvider.java */
    /* renamed from: com.bytedance.android.livesdk.live.d.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class C0171b extends a<com.bytedance.android.live.network.response.a> {
        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return a(jsonElement, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), (JsonDeserializationContext) ZeusTransformUtils.wrapperContextForParams(jsonDeserializationContext, JsonDeserializationContext.class, "com.byted.broadcast.lite"));
        }

        public C0171b(Gson gson) {
            super(gson);
        }

        public com.bytedance.android.live.network.response.a a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            int asInt = asJsonObject.get("status_code") != null ? asJsonObject.get("status_code").getAsInt() : 0;
            if (asInt == 0) {
                return (com.bytedance.android.live.network.response.a) ZeusTransformUtils.preCheckCast(this.a.fromJson(jsonElement, type2), com.bytedance.android.live.network.response.a_.class, "com.byted.broadcast.lite");
            }
            com.bytedance.android.live.network.response.a aVar = new com.bytedance.android.live.network.response.a();
            aVar.a = asInt;
            aVar.d = (RequestError) ZeusTransformUtils.preCheckCast(this.a.fromJson(asJsonObject.get("data"), RequestError.class), RequestError.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
                Type[] actualTypeArguments = ((ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, "com.byted.broadcast.lite")).getActualTypeArguments();
                if (actualTypeArguments.length <= 1) {
                    aVar.c = (R) ZeusTransformUtils.preCheckCast(this.a.fromJson(asJsonObject.get("extra"), Extra.class), Extra.class, "com.byted.broadcast.lite");
                } else {
                    aVar.c = (R) ZeusTransformUtils.preCheckCast(this.a.fromJson(asJsonObject.get("extra"), actualTypeArguments[1]), Extra.class, "com.byted.broadcast.lite");
                }
            } else {
                aVar.c = (R) ZeusTransformUtils.preCheckCast(this.a.fromJson(asJsonObject.get("extra"), Extra.class), Extra.class, "com.byted.broadcast.lite");
            }
            return aVar;
        }
    }

    /* compiled from: GsonProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class e extends a<com.bytedance.android.live.network.response.c> {
        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return a(jsonElement, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), (JsonDeserializationContext) ZeusTransformUtils.wrapperContextForParams(jsonDeserializationContext, JsonDeserializationContext.class, "com.byted.broadcast.lite"));
        }

        public e(Gson gson) {
            super(gson);
        }

        public com.bytedance.android.live.network.response.c a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            int asInt = asJsonObject.get("status_code").getAsInt();
            if (asInt == 0) {
                return (com.bytedance.android.live.network.response.c) ZeusTransformUtils.preCheckCast(this.a.fromJson(jsonElement, type2), com.bytedance.android.live.network.response.c.class, "com.byted.broadcast.lite");
            }
            com.bytedance.android.live.network.response.c cVar = new com.bytedance.android.live.network.response.c();
            cVar.a = asInt;
            cVar.c = (R) ZeusTransformUtils.preCheckCast(this.a.fromJson(asJsonObject.get("extra"), Extra.class), Extra.class, "com.byted.broadcast.lite");
            cVar.d = (RequestError) ZeusTransformUtils.preCheckCast(this.a.fromJson(asJsonObject.get("data"), RequestError.class), RequestError.class, "com.byted.broadcast.lite");
            return cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GsonProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class a<T> implements JsonDeserializer<T> {
        protected Gson a;

        public a(Gson gson) {
            this.a = gson;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GsonProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class g implements JsonDeserializer<Room> {
        private Gson a;

        private g() {
            this.a = GsonHelper.get();
        }

        /* synthetic */ g(AnonymousClass1 anonymousClass1) {
            this();
        }

        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            return a(jsonElement, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), (JsonDeserializationContext) ZeusTransformUtils.wrapperContextForParams(jsonDeserializationContext, JsonDeserializationContext.class, "com.byted.broadcast.lite"));
        }

        public Room a(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
            Room room = (Room) ZeusTransformUtils.preCheckCast(this.a.fromJson(jsonElement, type2), Room.class, "com.byted.broadcast.lite");
            room.init();
            return room;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GsonProvider.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class d extends TypeAdapter<Boolean> {
        private d() {
        }

        /* synthetic */ d(AnonymousClass1 anonymousClass1) {
            this();
        }

        public /* synthetic */ void write(JsonWriter jsonWriter, Object obj) throws IOException {
            a(jsonWriter, (Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public void a(JsonWriter jsonWriter, Boolean bool) throws IOException {
            if (bool == null) {
                jsonWriter.nullValue();
            } else {
                jsonWriter.value(bool);
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean read(JsonReader jsonReader) throws IOException {
            JsonToken peek = jsonReader.peek();
            int i = AnonymousClass1.a[peek.ordinal()];
            if (i == 1) {
                return Boolean.valueOf(jsonReader.nextBoolean());
            }
            if (i == 2) {
                jsonReader.nextNull();
                return null;
            }
            if (i == 3) {
                return Boolean.valueOf(jsonReader.nextInt() != 0);
            }
            throw new JsonParseException("Expected BOOLEAN or NUMBER but was " + peek);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GsonProvider.java */
    /* renamed from: com.bytedance.android.livesdk.live.d.b$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[JsonToken.values().length];
            a = iArr;
            try {
                iArr[JsonToken.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[JsonToken.NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[JsonToken.NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
