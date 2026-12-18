package com.bytedance.retrofit2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.http.ext.QueryParamObject;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.ab;
import glide.s_;
import glide.w_;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class ParameterHandler<T> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void apply(RequestBuilder requestBuilder, T t) throws IOException;

    ParameterHandler() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ParameterHandler<Iterable<T>> iterable() {
        return new ParameterHandler<Iterable<T>>() { // from class: com.bytedance.retrofit2.ParameterHandler.1
            @Override // com.bytedance.retrofit2.ParameterHandler
            /* synthetic */ void apply(RequestBuilder requestBuilder, Object obj) throws IOException {
                apply(requestBuilder, (Iterable) ZeusTransformUtils.preCheckCast(obj, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            void apply(RequestBuilder requestBuilder, Iterable<T> iterable) throws IOException {
                Iterable iterable2 = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (iterable2 == null) {
                    return;
                }
                Iterator<T> it = iterable2.iterator();
                while (it.hasNext()) {
                    ParameterHandler.this.apply(requestBuilder, it.next());
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final ParameterHandler<Object> array() {
        return new ParameterHandler<Object>() { // from class: com.bytedance.retrofit2.ParameterHandler.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.retrofit2.ParameterHandler
            void apply(RequestBuilder requestBuilder, Object obj) throws IOException {
                if (obj == null) {
                    return;
                }
                int length = Array.getLength(obj);
                for (int i = 0; i < length; i++) {
                    ParameterHandler.this.apply(requestBuilder, Array.get(obj, i));
                }
            }
        };
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class RelativeUrl extends ParameterHandler<Object> {
        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, Object obj) {
            requestBuilder.setRelativeUrl(obj);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class Header<T> extends ParameterHandler<T> {
        private final String name;
        private final Converter<T, String> valueConverter;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Header(String str, Converter<T, String> converter) {
            Converter<T, String> converter2 = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.name = (String) ZeusTransformUtils.preCheckCast(Utils.checkNotNull(str, "name == null"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.valueConverter = converter2;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) throws IOException {
            if (t == null) {
                return;
            }
            requestBuilder.addHeader(this.name, (String) ZeusTransformUtils.preCheckCast(this.valueConverter.convert(t), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class HeaderList<T> extends ParameterHandler<List<T>> {
        private final Converter<T, com.bytedance.retrofit2.client.Header> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        /* synthetic */ void apply(RequestBuilder requestBuilder, Object obj) throws IOException {
            apply(requestBuilder, (List) ZeusTransformUtils.preCheckCast(obj, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public HeaderList(Converter<T, com.bytedance.retrofit2.client.Header> converter) {
            this.valueConverter = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        void apply(RequestBuilder requestBuilder, List<T> list) throws IOException {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (list2 == null) {
                return;
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                com.bytedance.retrofit2.client.Header header = (com.bytedance.retrofit2.client.Header) ZeusTransformUtils.preCheckCast(this.valueConverter.convert(it.next()), com.bytedance.retrofit2.client.Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                requestBuilder.addHeader(header.getName(), header.getValue());
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class Path<T> extends ParameterHandler<T> {
        private final boolean encode;
        private final String name;
        private final Converter<T, String> valueConverter;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Path(String str, Converter<T, String> converter, boolean z) {
            Converter<T, String> converter2 = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.name = (String) ZeusTransformUtils.preCheckCast(Utils.checkNotNull(str, "name == null"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.valueConverter = converter2;
            this.encode = z;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) throws IOException {
            if (t == null) {
                throw new IllegalArgumentException("Path parameter \"" + this.name + "\" value must not be null.");
            }
            requestBuilder.addPathParam(this.name, (String) ZeusTransformUtils.preCheckCast(this.valueConverter.convert(t), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.encode);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class Method<T> extends ParameterHandler<T> {
        private final String name;
        private final Converter<T, String> valueConverter;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Method(String str, Converter<T, String> converter) {
            Converter<T, String> converter2 = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.name = (String) ZeusTransformUtils.preCheckCast(Utils.checkNotNull(str, "name == null"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.valueConverter = converter2;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) throws IOException {
            if (t == null) {
                throw new IllegalArgumentException("Method parameter \"" + this.name + "\" value must not be null.");
            }
            requestBuilder.setMethod(this.name, (String) ZeusTransformUtils.preCheckCast(this.valueConverter.convert(t), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class Query<T> extends ParameterHandler<T> {
        private final boolean encode;
        private final String name;
        private final Converter<T, String> valueConverter;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Query(String str, Converter<T, String> converter, boolean z) {
            Converter<T, String> converter2 = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.name = (String) ZeusTransformUtils.preCheckCast(Utils.checkNotNull(str, "name == null"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.valueConverter = converter2;
            this.encode = z;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) throws IOException {
            if (t == null) {
                return;
            }
            requestBuilder.addQueryParam(this.name, (String) ZeusTransformUtils.preCheckCast(this.valueConverter.convert(t), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.encode);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class QueryName<T> extends ParameterHandler<T> {
        private final boolean encoded;
        private final Converter<T, String> nameConverter;

        /* JADX INFO: Access modifiers changed from: package-private */
        public QueryName(Converter<T, String> converter, boolean z) {
            this.nameConverter = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.encoded = z;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) throws IOException {
            if (t == null) {
                return;
            }
            requestBuilder.addQueryParam((String) ZeusTransformUtils.preCheckCast(this.nameConverter.convert(t), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null, this.encoded);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class QueryMap<T> extends ParameterHandler<Map<String, T>> {
        private final boolean encode;
        private final Converter<T, String> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        /* synthetic */ void apply(RequestBuilder requestBuilder, Object obj) throws IOException {
            apply(requestBuilder, (Map) ZeusTransformUtils.preCheckCast(obj, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public QueryMap(Converter<T, String> converter, boolean z) {
            this.valueConverter = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.encode = z;
        }

        void apply(RequestBuilder requestBuilder, Map<String, T> map) throws IOException {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map2 == null) {
                return;
            }
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str == null) {
                    throw new IllegalArgumentException("Query map contained null key.");
                }
                Object value = entry.getValue();
                if (value != null) {
                    requestBuilder.addQueryParam(str, (String) ZeusTransformUtils.preCheckCast(this.valueConverter.convert(value), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.encode);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class HeaderMap<T> extends ParameterHandler<Map<String, T>> {
        private final Converter<T, String> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        /* synthetic */ void apply(RequestBuilder requestBuilder, Object obj) throws IOException {
            apply(requestBuilder, (Map) ZeusTransformUtils.preCheckCast(obj, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public HeaderMap(Converter<T, String> converter) {
            this.valueConverter = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        void apply(RequestBuilder requestBuilder, Map<String, T> map) throws IOException {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map2 == null) {
                throw new IllegalArgumentException("Header map was null.");
            }
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str == null) {
                    throw new IllegalArgumentException("Header map contained null key.");
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw new IllegalArgumentException("Header map contained null value for key '" + str + "'.");
                }
                requestBuilder.addHeader(str, (String) ZeusTransformUtils.preCheckCast(this.valueConverter.convert(value), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class Field<T> extends ParameterHandler<T> {
        private final boolean encode;
        private final String name;
        private final Converter<T, String> valueConverter;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Field(String str, Converter<T, String> converter, boolean z) {
            Converter<T, String> converter2 = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.name = (String) ZeusTransformUtils.preCheckCast(Utils.checkNotNull(str, "name == null"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.valueConverter = converter2;
            this.encode = z;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) throws IOException {
            if (t == null) {
                return;
            }
            requestBuilder.addFormField(this.name, (String) ZeusTransformUtils.preCheckCast(this.valueConverter.convert(t), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.encode);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class FieldMap<T> extends ParameterHandler<Map<String, T>> {
        private final boolean encode;
        private final Converter<T, String> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        /* synthetic */ void apply(RequestBuilder requestBuilder, Object obj) throws IOException {
            apply(requestBuilder, (Map) ZeusTransformUtils.preCheckCast(obj, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public FieldMap(Converter<T, String> converter, boolean z) {
            this.valueConverter = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.encode = z;
        }

        void apply(RequestBuilder requestBuilder, Map<String, T> map) throws IOException {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map2 == null) {
                throw new IllegalArgumentException("Field map was null.");
            }
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str == null) {
                    throw new IllegalArgumentException("Field map contained null key.");
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw new IllegalArgumentException("Field map contained null value for key '" + str + "'.");
                }
                requestBuilder.addFormField(str, (String) ZeusTransformUtils.preCheckCast(this.valueConverter.convert(value), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.encode);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class Part<T> extends ParameterHandler<T> {
        private final Converter<T, TypedOutput> converter;
        private final String name;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Part(String str, Converter<T, TypedOutput> converter) {
            Converter<T, TypedOutput> converter2 = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.name = str;
            this.converter = converter2;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) {
            if (t == null) {
                return;
            }
            try {
                requestBuilder.addPart(this.name, (TypedOutput) ZeusTransformUtils.preCheckCast(this.converter.convert(t), TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } catch (IOException e) {
                throw new RuntimeException("Unable to convert " + t + " to RequestBody", e);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class PartMap<T> extends ParameterHandler<Map<String, T>> {
        private final String transferEncoding;
        private final Converter<T, TypedOutput> valueConverter;

        @Override // com.bytedance.retrofit2.ParameterHandler
        /* synthetic */ void apply(RequestBuilder requestBuilder, Object obj) throws IOException {
            apply(requestBuilder, (Map) ZeusTransformUtils.preCheckCast(obj, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public PartMap(Converter<T, TypedOutput> converter, String str) {
            this.valueConverter = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.transferEncoding = str;
        }

        void apply(RequestBuilder requestBuilder, Map<String, T> map) throws IOException {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map2 == null) {
                throw new IllegalArgumentException("Part map was null.");
            }
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str == null) {
                    throw new IllegalArgumentException("Part map contained null key.");
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw new IllegalArgumentException("Part map contained null value for key '" + str + "'.");
                }
                requestBuilder.addPart(str, this.transferEncoding, (TypedOutput) ZeusTransformUtils.preCheckCast(this.valueConverter.convert(value), TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class Body<T> extends ParameterHandler<T> {
        private final Converter<T, TypedOutput> converter;
        private final boolean isCustomMethod;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Body(boolean z, Converter<T, TypedOutput> converter) {
            Converter<T, TypedOutput> converter2 = (Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.isCustomMethod = z;
            this.converter = converter2;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) {
            if (t == null) {
                if (!this.isCustomMethod) {
                    throw new IllegalArgumentException("Body parameter value must not be null.");
                }
                return;
            }
            try {
                requestBuilder.setBody((TypedOutput) ZeusTransformUtils.preCheckCast(this.converter.convert(t), TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } catch (IOException e) {
                throw new RuntimeException("Unable to convert " + t + " to TypedOutput", e);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class MaxLength<T> extends ParameterHandler<T> {
        private final Converter<T, String> converter;

        /* JADX INFO: Access modifiers changed from: package-private */
        public MaxLength(Converter<T, String> converter) {
            this.converter = (Converter) ZeusTransformUtils.preCheckCast(Utils.checkNotNull((Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "converter == null"), Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) throws IOException {
            if (t == null) {
                return;
            }
            try {
                requestBuilder.setMaxLength(Integer.parseInt((String) ZeusTransformUtils.preCheckCast(this.converter.convert(t), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            } catch (IOException e) {
                throw new RuntimeException("Unable to convert " + t + " to MaxLength", e);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class AddCommonParam<T> extends ParameterHandler<T> {
        private final Converter<T, String> converter;

        /* JADX INFO: Access modifiers changed from: package-private */
        public AddCommonParam(Converter<T, String> converter) {
            this.converter = (Converter) ZeusTransformUtils.preCheckCast(Utils.checkNotNull((Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "converter == null"), Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) throws IOException {
            if (t == null) {
                return;
            }
            try {
                requestBuilder.setAddCommonParam(Boolean.parseBoolean((String) ZeusTransformUtils.preCheckCast(this.converter.convert(t), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
            } catch (IOException e) {
                throw new RuntimeException("Unable to convert " + t + " to AddCommonParam", e);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ExtraInfo<T> extends ParameterHandler<T> {
        private final Converter<T, Object> converter;

        /* JADX INFO: Access modifiers changed from: package-private */
        public ExtraInfo(Converter<T, Object> converter) {
            this.converter = (Converter) ZeusTransformUtils.preCheckCast(Utils.checkNotNull((Converter) ZeusTransformUtils.wrapperContextForParams(converter, Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "converter == null"), Converter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) throws IOException {
            if (t == null) {
                return;
            }
            try {
                requestBuilder.setExtraInfo(this.converter.convert(t));
            } catch (IOException e) {
                throw new RuntimeException("Unable to convert " + t + " to ExtraInfo", e);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class QueryObject<T> extends ParameterHandler<T> {
        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) throws IOException {
            if (t == null) {
                return;
            }
            if (!ZeusTransformUtils.instanceOf(t, QueryParamObject.class)) {
                throw new RuntimeException("wrong type:" + t.getClass() + ",not implement QueryParamObject");
            }
            requestBuilder.setQueryObjectParams(((QueryParamObject) ZeusTransformUtils.preCheckCast(t, QueryParamObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).toQuery());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ConverterRawPart extends ParameterHandler<w.b> {
        static final ConverterRawPart INSTANCE = new ConverterRawPart();

        ConverterRawPart() {
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        /* synthetic */ void apply(RequestBuilder requestBuilder, w.b bVar) throws IOException {
            apply2(requestBuilder, (w.b) ZeusTransformUtils.preCheckCast(bVar, w.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* renamed from: apply, reason: avoid collision after fix types in other method */
        void apply2(RequestBuilder requestBuilder, w.b bVar) throws IOException {
            if (bVar != null) {
                requestBuilder.addPart(bVar);
            }
            requestBuilder.useRequestBody();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ConverterPart extends ParameterHandler<ab> {
        private final s headers;

        @Override // com.bytedance.retrofit2.ParameterHandler
        /* synthetic */ void apply(RequestBuilder requestBuilder, ab abVar) throws IOException {
            apply2(requestBuilder, (ab) ZeusTransformUtils.preCheckCast(abVar, ab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public ConverterPart(s sVar) {
            this.headers = sVar;
        }

        /* renamed from: apply, reason: avoid collision after fix types in other method */
        void apply2(RequestBuilder requestBuilder, ab abVar) {
            if (abVar == null) {
                return;
            }
            requestBuilder.addPart(this.headers, abVar);
            requestBuilder.useRequestBody();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ConverterPartMap extends ParameterHandler<Map<String, ab>> {
        private final String transferEncoding;

        @Override // com.bytedance.retrofit2.ParameterHandler
        /* synthetic */ void apply(RequestBuilder requestBuilder, Map<String, ab> map) throws IOException {
            apply2(requestBuilder, (Map<String, ab>) ZeusTransformUtils.preCheckCast(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public ConverterPartMap(String str) {
            this.transferEncoding = str;
        }

        /* renamed from: apply, reason: avoid collision after fix types in other method */
        void apply2(RequestBuilder requestBuilder, Map<String, ab> map) throws IOException {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (map2 == null) {
                throw new IllegalArgumentException("Part map was null.");
            }
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str == null) {
                    throw new IllegalArgumentException("Part map contained null key.");
                }
                ab abVar = (ab) ZeusTransformUtils.preCheckCast(entry.getValue(), ab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (abVar == null) {
                    throw new IllegalArgumentException("Part map contained null value for key '" + str + "'.");
                }
                requestBuilder.addPart(s.a(new String[]{"Content-Disposition", "form-data; name=\"" + str + "\"", "Content-Transfer-Encoding", this.transferEncoding}), abVar);
            }
            requestBuilder.useRequestBody();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class ConverterBody extends ParameterHandler<ab> {
        static final ConverterBody INSTANCE = new ConverterBody();

        ConverterBody() {
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        /* synthetic */ void apply(RequestBuilder requestBuilder, ab abVar) throws IOException {
            apply2(requestBuilder, (ab) ZeusTransformUtils.preCheckCast(abVar, ab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* renamed from: apply, reason: avoid collision after fix types in other method */
        void apply2(RequestBuilder requestBuilder, ab abVar) {
            if (abVar == null) {
                throw new IllegalArgumentException("Body parameter value must not be null.");
            }
            requestBuilder.setBody(abVar);
            requestBuilder.useRequestBody();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class Tag<T> extends ParameterHandler<T> {
        final Class<T> cls;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Tag(Class<T> cls) {
            this.cls = cls;
        }

        @Override // com.bytedance.retrofit2.ParameterHandler
        void apply(RequestBuilder requestBuilder, T t) {
            requestBuilder.addTag(this.cls, t);
        }
    }
}
