package com.bytedance.retrofit2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BuiltInConverters extends Converter.Factory {
    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<TypedInput, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (type2 == TypedInput.class) {
            if (Utils.isAnnotationPresent(annotationArr, Streaming.class)) {
                return StreamingResponseBodyConverter.INSTANCE;
            }
            return BufferingResponseBodyConverter.INSTANCE;
        }
        if (type2 == String.class) {
            return StringResponseBodyConverter.INSTANCE;
        }
        if (type2 == Void.class) {
            return VoidResponseBodyConverter.INSTANCE;
        }
        return null;
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<?, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        if (TypedOutput.class.isAssignableFrom(Utils.getRawType((Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)))) {
            return RequestBodyConverter.INSTANCE;
        }
        return null;
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<?, Object> objectConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (((Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == Object.class) {
            return ObjectConverter.INSTANCE;
        }
        return null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ObjectConverter implements Converter<Object, Object> {
        static final ObjectConverter INSTANCE = new ObjectConverter();

        @Override // com.bytedance.retrofit2.Converter
        public Object convert(Object obj) throws IOException {
            return obj;
        }

        ObjectConverter() {
        }
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<?, String> stringConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (((Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == String.class) {
            return StringConverter.INSTANCE;
        }
        return null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class StringConverter implements Converter<String, String> {
        static final StringConverter INSTANCE = new StringConverter();

        /* renamed from: convert, reason: avoid collision after fix types in other method */
        public String convert2(String str) throws IOException {
            return str;
        }

        StringConverter() {
        }

        @Override // com.bytedance.retrofit2.Converter
        public /* synthetic */ String convert(String str) throws IOException {
            return convert2((String) ZeusTransformUtils.preCheckCast(str, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    @Override // com.bytedance.retrofit2.Converter.Factory
    public Converter<?, Header> headerConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        if (((Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == Header.class) {
            return HeaderConverter.INSTANCE;
        }
        return null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class HeaderConverter implements Converter<Header, Header> {
        static final HeaderConverter INSTANCE = new HeaderConverter();

        /* renamed from: convert, reason: avoid collision after fix types in other method */
        public Header convert2(Header header) throws IOException {
            return header;
        }

        HeaderConverter() {
        }

        @Override // com.bytedance.retrofit2.Converter
        public /* synthetic */ Header convert(Header header) throws IOException {
            return convert2((Header) ZeusTransformUtils.preCheckCast(header, Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class VoidResponseBodyConverter implements Converter<TypedInput, Void> {
        static final VoidResponseBodyConverter INSTANCE = new VoidResponseBodyConverter();

        VoidResponseBodyConverter() {
        }

        @Override // com.bytedance.retrofit2.Converter
        public /* synthetic */ Void convert(TypedInput typedInput) throws IOException {
            return convert2((TypedInput) ZeusTransformUtils.preCheckCast(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* renamed from: convert, reason: avoid collision after fix types in other method */
        public Void convert2(TypedInput typedInput) throws IOException {
            InputStream in = ((TypedInput) ZeusTransformUtils.wrapperContextForParams(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).in();
            if (in == null) {
                return null;
            }
            in.close();
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class StringResponseBodyConverter implements Converter<TypedInput, String> {
        static final StringResponseBodyConverter INSTANCE = new StringResponseBodyConverter();

        StringResponseBodyConverter() {
        }

        @Override // com.bytedance.retrofit2.Converter
        public /* synthetic */ String convert(TypedInput typedInput) throws IOException {
            return convert2((TypedInput) ZeusTransformUtils.preCheckCast(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* renamed from: convert, reason: avoid collision after fix types in other method */
        public String convert2(TypedInput typedInput) throws IOException {
            TypedInput typedInput2 = (TypedInput) ZeusTransformUtils.wrapperContextForParams(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(typedInput2, TypedByteArray.class)) {
                return new String(((TypedByteArray) ZeusTransformUtils.preCheckCast(typedInput2, TypedByteArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBytes(), typedInput2.mimeType() != null ? MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8") : "UTF-8");
            }
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class RequestBodyConverter implements Converter<TypedOutput, TypedOutput> {
        static final RequestBodyConverter INSTANCE = new RequestBodyConverter();

        /* renamed from: convert, reason: avoid collision after fix types in other method */
        public TypedOutput convert2(TypedOutput typedOutput) throws IOException {
            return (TypedOutput) ZeusTransformUtils.wrapperContextForParams(typedOutput, TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        RequestBodyConverter() {
        }

        @Override // com.bytedance.retrofit2.Converter
        public /* synthetic */ TypedOutput convert(TypedOutput typedOutput) throws IOException {
            return convert2((TypedOutput) ZeusTransformUtils.preCheckCast(typedOutput, TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class StreamingResponseBodyConverter implements Converter<TypedInput, TypedInput> {
        static final StreamingResponseBodyConverter INSTANCE = new StreamingResponseBodyConverter();

        /* renamed from: convert, reason: avoid collision after fix types in other method */
        public TypedInput convert2(TypedInput typedInput) throws IOException {
            return (TypedInput) ZeusTransformUtils.wrapperContextForParams(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        StreamingResponseBodyConverter() {
        }

        @Override // com.bytedance.retrofit2.Converter
        public /* synthetic */ TypedInput convert(TypedInput typedInput) throws IOException {
            return convert2((TypedInput) ZeusTransformUtils.preCheckCast(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class BufferingResponseBodyConverter implements Converter<TypedInput, TypedInput> {
        static final BufferingResponseBodyConverter INSTANCE = new BufferingResponseBodyConverter();

        BufferingResponseBodyConverter() {
        }

        @Override // com.bytedance.retrofit2.Converter
        public /* synthetic */ TypedInput convert(TypedInput typedInput) throws IOException {
            return convert2((TypedInput) ZeusTransformUtils.preCheckCast(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* renamed from: convert, reason: avoid collision after fix types in other method */
        public TypedInput convert2(TypedInput typedInput) throws IOException {
            TypedInput typedInput2 = (TypedInput) ZeusTransformUtils.wrapperContextForParams(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (typedInput2 == null || ZeusTransformUtils.instanceOf(typedInput2, TypedByteArray.class)) {
                return typedInput2;
            }
            String mimeType = typedInput2.mimeType();
            InputStream in = typedInput2.in();
            try {
                TypedByteArray typedByteArray = new TypedByteArray(mimeType, Utils.streamToBytes(in), new String[0]);
                if (in != null) {
                    try {
                        in.close();
                    } catch (IOException unused) {
                    }
                }
                return typedByteArray;
            } catch (Throwable th) {
                if (in != null) {
                    try {
                        in.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class ToStringConverter implements Converter<Object, String> {
        static final ToStringConverter INSTANCE = new ToStringConverter();

        ToStringConverter() {
        }

        @Override // com.bytedance.retrofit2.Converter
        public String convert(Object obj) {
            return String.valueOf(obj);
        }
    }
}
