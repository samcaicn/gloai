package com.bytedance.retrofit2.client;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.Utils;
import com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.ab;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Request {
    private final boolean addCommonParam;
    private final TypedOutput body;
    private Object extraInfo;
    private final List<Header> headers;
    private final int maxLength;
    private final String method;
    private RetrofitMetrics metrics;
    private final int priorityLevel;
    private int queryFilterPriority;
    private final ab requestBody;
    private final int requestPriorityLevel;
    private final boolean responseStreaming;
    private String serviceType;
    private Map<Class<?>, Object> tags;
    private final String url;

    public Request(String str, String str2, List<Header> list, TypedOutput typedOutput, int i, boolean z, int i2, boolean z2, Object obj) {
        this(str, str2, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (TypedOutput) ZeusTransformUtils.wrapperContextForParams(typedOutput, TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null, i, 3, z, i2, z2, obj, "", null);
    }

    public Request(String str, String str2, List<Header> list, TypedOutput typedOutput, ab abVar, int i, int i2, boolean z, int i3, boolean z2, Object obj, String str3, Map<Class<?>, Object> map) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TypedOutput typedOutput2 = (TypedOutput) ZeusTransformUtils.wrapperContextForParams(typedOutput, TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<Class<?>, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.queryFilterPriority = 0;
        Objects.requireNonNull(str, "Method must not be null.");
        Objects.requireNonNull(str2, "URL must not be null.");
        this.method = str;
        this.url = str2;
        if (list2 == null) {
            this.headers = Collections.emptyList();
        } else {
            this.headers = Collections.unmodifiableList(new ArrayList(list2));
        }
        this.body = typedOutput2;
        this.requestBody = abVar;
        this.priorityLevel = i;
        this.requestPriorityLevel = i2;
        this.responseStreaming = z;
        this.maxLength = i3;
        this.addCommonParam = z2;
        this.extraInfo = obj;
        this.serviceType = str3;
        this.tags = map2;
    }

    Request(Builder builder) {
        this.queryFilterPriority = 0;
        Objects.requireNonNull(builder.url, "URL must not be null.");
        this.url = builder.url;
        Objects.requireNonNull(builder.method, "Method must not be null.");
        this.method = builder.method;
        if (builder.headers == null) {
            this.headers = Collections.emptyList();
        } else {
            this.headers = Collections.unmodifiableList(new ArrayList(builder.headers));
        }
        this.body = builder.body;
        this.requestBody = builder.requestBody;
        this.priorityLevel = builder.priorityLevel;
        this.requestPriorityLevel = builder.requestPriorityLevel;
        this.responseStreaming = builder.responseStreaming;
        this.maxLength = builder.maxLength;
        this.addCommonParam = builder.addCommonParam;
        this.extraInfo = builder.extraInfo;
        this.serviceType = builder.serviceType;
        this.metrics = builder.metrics;
        this.tags = builder.tags;
    }

    public String getMethod() {
        return this.method;
    }

    public String getUrl() {
        return this.url;
    }

    public List<Header> getHeaders() {
        return this.headers;
    }

    public Header getFirstHeader(String str) {
        List<Header> list;
        if (str != null && (list = this.headers) != null) {
            Iterator<Header> it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str.equalsIgnoreCase(header.getName())) {
                    return header;
                }
            }
        }
        return null;
    }

    public List<Header> headers(String str) {
        List<Header> list;
        ArrayList arrayList = null;
        if (str != null && (list = this.headers) != null) {
            Iterator<Header> it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str.equalsIgnoreCase(header.getName())) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(header);
                }
            }
        }
        return arrayList;
    }

    public TypedOutput getBody() {
        ab abVar = this.requestBody;
        if (abVar != null) {
            return Utils.convert(abVar);
        }
        return this.body;
    }

    public ab getRequestBody() {
        return this.requestBody;
    }

    public int getPriorityLevel() {
        return this.priorityLevel;
    }

    public int getRequestPriorityLevel() {
        return this.requestPriorityLevel;
    }

    public boolean isResponseStreaming() {
        return this.responseStreaming;
    }

    public boolean isAddCommonParam() {
        return this.addCommonParam;
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    public void setExtraInfo(Object obj) {
        this.extraInfo = obj;
    }

    public Object getExtraInfo() {
        return this.extraInfo;
    }

    public String getServiceType() {
        return this.serviceType;
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    public String getHost() {
        URI safeCreateUri = safeCreateUri(this.url);
        if (safeCreateUri == null) {
            return null;
        }
        return safeCreateUri.getHost();
    }

    public String getPath() {
        URI safeCreateUri = safeCreateUri(this.url);
        if (safeCreateUri == null) {
            return null;
        }
        return safeCreateUri.getPath();
    }

    public RetrofitMetrics getMetrics() {
        return this.metrics;
    }

    public void setMetrics(RetrofitMetrics retrofitMetrics) {
        this.metrics = retrofitMetrics;
    }

    public int getQueryFilterPriority() {
        return this.queryFilterPriority;
    }

    public void setQueryFilterPriority(int i) {
        this.queryFilterPriority = i;
    }

    private static URI safeCreateUri(String str) throws RuntimeException {
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            try {
                return new URI(str);
            } catch (URISyntaxException unused) {
                return URI.create(str.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            }
        } catch (Exception unused2) {
            return createUriWithOutQuery(str);
        }
    }

    private static URI createUriWithOutQuery(String str) throws RuntimeException {
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            int indexOf = str.indexOf("?");
            if (indexOf > 0) {
                str = str.substring(0, indexOf);
            }
            return URI.create(str);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public Object tag() {
        return tag(Object.class);
    }

    public <T> T tag(Class<? extends T> cls) {
        return cls.cast(this.tags.get(cls));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        boolean addCommonParam;
        TypedOutput body;
        Object extraInfo;
        List<Header> headers;
        int maxLength;
        String method;
        RetrofitMetrics metrics;
        int priorityLevel;
        ab requestBody;
        int requestPriorityLevel;
        boolean responseStreaming;
        String serviceType;
        Map<Class<?>, Object> tags;
        String url;

        public Builder() {
            this.method = "GET";
        }

        Builder(Request request) {
            this.method = request.method;
            this.url = request.url;
            LinkedList linkedList = new LinkedList();
            this.headers = linkedList;
            linkedList.addAll(request.headers);
            this.body = request.body;
            this.requestBody = request.requestBody;
            this.priorityLevel = request.priorityLevel;
            this.requestPriorityLevel = request.requestPriorityLevel;
            this.responseStreaming = request.responseStreaming;
            this.maxLength = request.maxLength;
            this.addCommonParam = request.addCommonParam;
            this.extraInfo = request.extraInfo;
            this.serviceType = request.serviceType;
            this.metrics = request.metrics;
            this.tags = request.tags;
        }

        public Builder get() {
            return method("GET", null);
        }

        public Builder head() {
            return method("HEAD", null);
        }

        public Builder post(TypedOutput typedOutput) {
            return method("POST", (TypedOutput) ZeusTransformUtils.wrapperContextForParams(typedOutput, TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public Builder delete(TypedOutput typedOutput) {
            return method("DELETE", (TypedOutput) ZeusTransformUtils.wrapperContextForParams(typedOutput, TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public Builder put(TypedOutput typedOutput) {
            return method("PUT", (TypedOutput) ZeusTransformUtils.wrapperContextForParams(typedOutput, TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public Builder patch(TypedOutput typedOutput) {
            return method("PATCH", (TypedOutput) ZeusTransformUtils.wrapperContextForParams(typedOutput, TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v2, types: [com.bytedance.retrofit2.mime.TypedOutput] */
        /* JADX WARN: Type inference failed for: r4v4, types: [com.bytedance.retrofit2.mime.TypedOutput] */
        /* JADX WARN: Type inference failed for: r4v5, types: [com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput] */
        public Builder method(String str, TypedOutput typedOutput) {
            var r4 = (TypedOutput) ZeusTransformUtils.wrapperContextForParams(typedOutput, TypedOutput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Objects.requireNonNull(str, "method == null");
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (r4 != 0 && !Utils.permitsRequestBody(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (r4 == 0 && Utils.requiresRequestBody(str)) {
                r4 = new FormUrlEncodedTypedOutput();
                r4.addField("body", "null");
            }
            this.method = str;
            this.body = r4;
            return this;
        }

        public Builder url(String str) {
            Objects.requireNonNull(str, "url == null");
            this.url = str;
            return this;
        }

        public Builder headers(List<Header> list) {
            this.headers = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder priorityLevel(int i) {
            this.priorityLevel = i;
            return this;
        }

        public Builder requestPriorityLevel(int i) {
            this.requestPriorityLevel = i;
            return this;
        }

        public Builder serviceType(String str) {
            this.serviceType = str;
            return this;
        }

        public Builder responseStreaming(boolean z) {
            this.responseStreaming = z;
            return this;
        }

        public Builder maxLength(int i) {
            this.maxLength = i;
            return this;
        }

        public Builder setExtraInfo(Object obj) {
            this.extraInfo = obj;
            return this;
        }

        public Builder tag(Object obj) {
            return tag(Object.class, obj);
        }

        public <T> Builder tag(Class<? super T> cls, T t) {
            Objects.requireNonNull(cls, "type == null");
            if (this.tags == null) {
                this.tags = new HashMap();
            }
            if (t == null) {
                this.tags.remove(cls);
            } else {
                this.tags.put(cls, cls.cast(t));
            }
            return this;
        }

        public Request build() {
            if (this.url == null) {
                throw new IllegalStateException("url == null");
            }
            return new Request(this);
        }
    }
}
