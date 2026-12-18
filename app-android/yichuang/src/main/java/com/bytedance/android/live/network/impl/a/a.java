package com.bytedance.android.live.network.impl.a;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.impl.utils.NetworkGson;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.network.response.c;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.tools.pbadapter.a.g;
import com.bytedance.android.tools.pbadapter.a.h;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* compiled from: MixedRequestConverterFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends Converter.Factory {
    private ThreadLocal<g> a = new ThreadLocal<>();
    private GsonConverterFactory b;

    public static a a(GsonConverterFactory gsonConverterFactory) {
        return new a(gsonConverterFactory);
    }

    private a(GsonConverterFactory gsonConverterFactory) {
        this.b = gsonConverterFactory;
    }

    public Converter<TypedInput, ?> responseBodyConverter(Type type, final Annotation[] annotationArr, final Retrofit retrofit) {
        final Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
            return a(type2, annotationArr, retrofit);
        }
        ParameterizedType parameterizedType = (ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, "com.byted.broadcast.lite");
        Type rawType = parameterizedType.getRawType();
        if (!ZeusTransformUtils.instanceOf(rawType, Class.class)) {
            return a(type2, annotationArr, retrofit);
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        final Class[] clsArr = new Class[2];
        int i = 0;
        if (actualTypeArguments.length >= 1) {
            if (!ZeusTransformUtils.instanceOf(actualTypeArguments[0], Class.class)) {
                return a(type2, annotationArr, retrofit);
            }
            clsArr[0] = (Class) ZeusTransformUtils.preCheckCast(actualTypeArguments[0], Class.class, "com.byted.broadcast.lite");
        }
        if (actualTypeArguments.length == 2) {
            if (!ZeusTransformUtils.instanceOf(actualTypeArguments[1], Class.class)) {
                return a(type2, annotationArr, retrofit);
            }
            clsArr[1] = (Class) ZeusTransformUtils.preCheckCast(actualTypeArguments[1], Class.class, "com.byted.broadcast.lite");
        } else if (actualTypeArguments.length > 2) {
            return a(type2, annotationArr, retrofit);
        }
        final Class cls = (Class) ZeusTransformUtils.preCheckCast(rawType, Class.class, "com.byted.broadcast.lite");
        if (cls != d.class && cls != c.class && cls != b.class && cls != com.bytedance.android.live.network.response.a_.class) {
            return a(type2, annotationArr, retrofit);
        }
        String str = null;
        int length = annotationArr.length;
        while (true) {
            if (i >= length) {
                break;
            }
            Annotation annotation = annotationArr[i];
            if (ZeusTransformUtils.instanceOf(annotation, GET.class)) {
                str = ((GET) ZeusTransformUtils.preCheckCast(annotation, GET.class, "com.byted.broadcast.lite")).value();
                break;
            }
            if (ZeusTransformUtils.instanceOf(annotation, POST.class)) {
                str = ((POST) ZeusTransformUtils.preCheckCast(annotation, POST.class, "com.byted.broadcast.lite")).value();
                break;
            }
            i++;
        }
        final String str2 = str;
        return new Converter() { // from class: com.bytedance.android.live.network.impl.a.-$$Lambda$a$TXZAKyQVY-fO7D_kfGUAQGAMJa8
            public final Object convert(Object obj) {
                Object a;
                a = a.this.a(cls, clsArr, str2, type2, annotationArr, retrofit, (TypedInput) obj);
                return a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ java.lang.Object a(java.lang.Class r14, java.lang.Class[] r15, java.lang.String r16, java.lang.reflect.Type r17, java.lang.annotation.Annotation[] r18, com.bytedance.retrofit2.Retrofit r19, com.bytedance.retrofit2.mime.TypedInput r20) throws java.io.IOException {
        /*
            r13 = this;
            r9 = r13
            r0 = r14
            java.lang.Class<java.lang.reflect.Type> r1 = java.lang.reflect.Type.class
            java.lang.String r2 = "com.byted.broadcast.lite"
            r3 = r17
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r1, r2)
            r6 = r1
            java.lang.reflect.Type r6 = (java.lang.reflect.Type) r6
            java.lang.Class<com.bytedance.retrofit2.mime.TypedInput> r1 = com.bytedance.retrofit2.mime.TypedInput.class
            r3 = r20
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r1, r2)
            com.bytedance.retrofit2.mime.TypedInput r1 = (com.bytedance.retrofit2.mime.TypedInput) r1
            java.lang.String r3 = r1.mimeType()
            java.lang.String r4 = "application/x-protobuf"
            boolean r3 = android.text.TextUtils.equals(r3, r4)
            if (r3 == 0) goto Lc9
            java.io.InputStream r1 = r1.in()
            com.bytedance.android.tools.pbadapter.a.g r1 = r13.a(r1)
            com.bytedance.android.live.network.response.a_.b r3 = com.bytedance.android.live.network.response.a_.b.a(r1)
            byte[] r4 = r3.b
            if (r4 == 0) goto L3e
            byte[] r4 = r3.b
            com.bytedance.android.tools.pbadapter.a.d$b r4 = com.bytedance.android.tools.pbadapter.a.d.a(r4)
            r1.a(r4)
        L3e:
            byte[] r4 = r3.b     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            r5 = 0
            if (r4 != 0) goto L44
            r1 = r5
        L44:
            java.lang.Class<com.bytedance.android.live.network.response.d> r4 = com.bytedance.android.live.network.response.d.class
            r7 = 0
            if (r0 != r4) goto L53
            r0 = r15[r7]     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            com.bytedance.android.live.network.response.a_.a r3 = r3.a     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            com.bytedance.android.live.network.response.d r0 = r13.a(r0, r1, r3)     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
        L51:
            r10 = r5
            goto L7d
        L53:
            java.lang.Class<com.bytedance.android.live.network.response.c> r4 = com.bytedance.android.live.network.response.c.class
            if (r0 != r4) goto L62
            r0 = r15[r7]     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            com.bytedance.android.live.network.response.a_.a r3 = r3.a     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            com.bytedance.android.live.network.response.c r0 = r13.b(r0, r1, r3)     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
        L5f:
            r10 = r0
            r0 = r5
            goto L7d
        L62:
            java.lang.Class<com.bytedance.android.live.network.response.b> r4 = com.bytedance.android.live.network.response.b.class
            r8 = 1
            if (r0 != r4) goto L72
            r0 = r15[r7]     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            r4 = r15[r8]     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            com.bytedance.android.live.network.response.a_.a r3 = r3.a     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            com.bytedance.android.live.network.response.b r0 = r13.a(r0, r4, r1, r3)     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            goto L51
        L72:
            r0 = r15[r7]     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            r4 = r15[r8]     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            com.bytedance.android.live.network.response.a_.a r3 = r3.a     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            com.bytedance.android.live.network.response.a r0 = r13.b(r0, r4, r1, r3)     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            goto L5f
        L7d:
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r1 = com.bytedance.android.live.network.NetworkSettingKeys.USE_PB_OBJECT_JSON_PASS_THROUGH     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r2)     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            int r11 = r1.intValue()     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            r12 = 2
            if (r0 == 0) goto La9
            if (r11 <= 0) goto La8
            int r2 = r0.statusCode     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            T r3 = r0.data     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            R extends com.bytedance.android.live.base.model.Extra r4 = r0.extra     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            r1 = r13
            r5 = r16
            r7 = r18
            r8 = r19
            java.lang.Object r1 = r1.a(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            if (r11 != r12) goto La8
            return r1
        La8:
            return r0
        La9:
            if (r11 <= 0) goto Lbf
            int r2 = r10.a     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            java.util.List<T> r3 = r10.b     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            R extends com.bytedance.android.live.base.model.Extra r4 = r10.c     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            r1 = r13
            r5 = r16
            r7 = r18
            r8 = r19
            java.lang.Object r0 = r1.a(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> Lc0 java.io.IOException -> Lc7
            if (r11 != r12) goto Lbf
            return r0
        Lbf:
            return r10
        Lc0:
            r0 = move-exception
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r0)
            throw r1
        Lc7:
            r0 = move-exception
            throw r0
        Lc9:
            r0 = r18
            r2 = r19
            com.bytedance.retrofit2.Converter r0 = r13.a(r6, r0, r2)
            java.lang.Object r0 = r0.convert(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.network.impl.a.a.a(java.lang.Class, java.lang.Class[], java.lang.String, java.lang.reflect.Type, java.lang.annotation.Annotation[], com.bytedance.retrofit2.Retrofit, com.bytedance.retrofit2.mime.TypedInput):java.lang.Object");
    }

    public Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return this.b.requestBodyConverter((Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), annotationArr, annotationArr2, retrofit);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [R extends com.bytedance.android.live.base.model.Extra, com.bytedance.android.live.base.model.Extra] */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [T, java.lang.Object] */
    private d a(Class cls, g gVar, com.bytedance.android.live.network.response.a_.a aVar) throws Exception {
        d dVar = new d();
        dVar.statusCode = aVar.a;
        var extra = new Extra();
        a((Extra) extra, aVar);
        dVar.extra = extra;
        if (aVar.a != 0) {
            dVar.error = a(aVar);
        } else if (gVar != null) {
            long a = gVar.a();
            while (true) {
                int b = gVar.b();
                if (b == -1) {
                    break;
                }
                if (b == 1) {
                    dVar.data = ((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(cls).decode(gVar);
                } else {
                    h.f(gVar);
                }
            }
            gVar.a(a);
            if (dVar.data == 0) {
                dVar.data = a(cls);
            }
        } else {
            dVar.data = a(cls);
        }
        return dVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [R extends com.bytedance.android.live.base.model.Extra, com.bytedance.android.live.base.model.Extra] */
    private c b(Class cls, g gVar, com.bytedance.android.live.network.response.a_.a aVar) throws Exception {
        c cVar = new c();
        cVar.a = aVar.a;
        var extra = new Extra();
        a((Extra) extra, aVar);
        cVar.c = extra;
        if (aVar.a == 0) {
            cVar.b = new ArrayList();
            if (gVar != null) {
                long a = gVar.a();
                while (true) {
                    int b = gVar.b();
                    if (b == -1) {
                        break;
                    }
                    if (b == 1) {
                        cVar.b.add(((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(cls).decode(gVar));
                    } else {
                        h.f(gVar);
                    }
                }
                gVar.a(a);
            }
        } else {
            cVar.d = a(aVar);
        }
        return cVar;
    }

    /* JADX WARN: Type inference failed for: r4v15, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [R extends com.bytedance.android.live.base.model.Extra, com.bytedance.android.live.base.model.Extra] */
    /* JADX WARN: Type inference failed for: r7v3, types: [T, java.lang.Object] */
    private b a(Class cls, Class cls2, g gVar, com.bytedance.android.live.network.response.a_.a aVar) throws Exception {
        b bVar = new b();
        bVar.statusCode = aVar.a;
        if (aVar.a != 0) {
            bVar.error = a(aVar);
            bVar.extra = a(aVar, cls2);
        } else if (gVar != null) {
            long a = gVar.a();
            while (true) {
                int b = gVar.b();
                if (b == -1) {
                    break;
                }
                if (b == 1) {
                    bVar.data = ((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(cls).decode(gVar);
                } else if (b == 2) {
                    bVar.extra = (R) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(cls2).decode(gVar), Extra.class, "com.byted.broadcast.lite");
                    a(bVar.extra, aVar);
                } else {
                    h.f(gVar);
                }
            }
            gVar.a(a);
            if (bVar.data == 0) {
                bVar.data = a(cls);
            }
            if (bVar.extra == 0) {
                bVar.extra = (R) ZeusTransformUtils.preCheckCast(a(cls2), Extra.class, "com.byted.broadcast.lite");
            }
        } else {
            bVar.data = a(cls);
            bVar.extra = (R) ZeusTransformUtils.preCheckCast(a(cls2), Extra.class, "com.byted.broadcast.lite");
        }
        return bVar;
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [R extends com.bytedance.android.live.base.model.Extra, com.bytedance.android.live.base.model.Extra] */
    private com.bytedance.android.live.network.response.a b(Class cls, Class cls2, g gVar, com.bytedance.android.live.network.response.a_.a aVar) throws Exception {
        com.bytedance.android.live.network.response.a aVar2 = new com.bytedance.android.live.network.response.a();
        aVar2.a = aVar.a;
        if (aVar.a == 0) {
            aVar2.b = new ArrayList();
            if (gVar != null) {
                long a = gVar.a();
                while (true) {
                    int b = gVar.b();
                    if (b == -1) {
                        break;
                    }
                    if (b == 1) {
                        aVar2.b.add(((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(cls).decode(gVar));
                    } else if (b == 2) {
                        aVar2.c = (R) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getProtoDecoder(cls2).decode(gVar), Extra.class, "com.byted.broadcast.lite");
                        a(aVar2.c, aVar);
                    } else {
                        h.f(gVar);
                    }
                }
                gVar.a(a);
                if (aVar2.c == 0) {
                    aVar2.c = (R) ZeusTransformUtils.preCheckCast(a(cls2), Extra.class, "com.byted.broadcast.lite");
                }
            } else {
                aVar2.c = (R) ZeusTransformUtils.preCheckCast(a(cls2), Extra.class, "com.byted.broadcast.lite");
            }
        } else {
            aVar2.d = a(aVar);
            aVar2.c = a(aVar, cls2);
        }
        return aVar2;
    }

    private <T, S> Object a(int i, T t, S s, String str, Type type, Annotation[] annotationArr, Retrofit retrofit) throws Exception {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("status_code", Integer.valueOf(i));
        jsonObject.add("data", NetworkGson.a.a().toJsonTree(t));
        jsonObject.add("extra", NetworkGson.a.a().toJsonTree(s));
        final ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(new String(((HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).post("https://board.bytedance.net/api/json/" + str, new ArrayList(), "application/json", NetworkGson.a.a().toJson(jsonObject).getBytes()).execute(), HttpResponse.class, "com.byted.broadcast.lite")).getBody()).getBytes(Charset.forName("UTF-8")));
        return a(type2, annotationArr, retrofit).convert(new TypedInput() { // from class: com.bytedance.android.live.network.impl.a.a.1
            public String mimeType() {
                return "application/json";
            }

            public long length() throws IOException {
                return byteArrayInputStream.available();
            }

            public InputStream in() {
                return byteArrayInputStream;
            }
        });
    }

    private g a(InputStream inputStream) {
        g gVar = (g) ZeusTransformUtils.preCheckCast(this.a.get(), g.class, "com.byted.broadcast.lite");
        if (gVar == null) {
            gVar = new g();
            this.a.set(gVar);
        }
        gVar.a(com.bytedance.android.tools.pbadapter.a.d.a(inputStream));
        return gVar;
    }

    private Converter<TypedInput, ?> a(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return this.b.responseBodyConverter((Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite"), annotationArr, retrofit);
    }

    private static void a(Extra extra, com.bytedance.android.live.network.response.a_.a aVar) {
        extra.now = aVar.e;
    }

    private static RequestError a(com.bytedance.android.live.network.response.a_.a aVar) {
        RequestError requestError = new RequestError();
        requestError.message = aVar.b;
        requestError.prompts = aVar.c;
        requestError.alert = aVar.d;
        return requestError;
    }

    private static <T extends Extra> T a(com.bytedance.android.live.network.response.a_.a aVar, Class<T> cls) {
        if (TextUtils.isEmpty(aVar.f)) {
            return null;
        }
        return (T) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(aVar.f, cls), Extra.class, "com.byted.broadcast.lite");
    }

    private static <T> T a(Class<T> cls) {
        try {
            return cls.newInstance();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
