package com.bytedance.android.live.network;

import com.bytedance.android.tools.pbadapter.a.d;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.mime.TypedInput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* compiled from: PbByteArraySourceConverterFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d extends Converter.Factory {
    private d() {
    }

    public Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (((Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite")) != d.b.class) {
            return null;
        }
        return new Converter() { // from class: com.bytedance.android.live.network.-$$Lambda$d$Scz46s_nFyWgNIdU9_yMGgyMRHs
            public final Object convert(Object obj) {
                Object a;
                a = d.a((TypedInput) obj);
                return a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(TypedInput typedInput) throws IOException {
        return com.bytedance.android.tools.pbadapter.a.d.a(((TypedInput) ZeusTransformUtils.wrapperContextForParams(typedInput, TypedInput.class, "com.byted.broadcast.lite")).in());
    }

    public static d a() {
        return new d();
    }
}
