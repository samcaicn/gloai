package com.bytedance.retrofit2;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.ParameterHandler;
import com.bytedance.retrofit2.cache.ICacheServer;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.DELETE;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HEAD;
import com.bytedance.retrofit2.http.HTTP;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.OPTIONS;
import com.bytedance.retrofit2.http.PATCH;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.PUT;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.PartMap;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.QueryName;
import com.bytedance.retrofit2.http.RequestPriority;
import com.bytedance.retrofit2.http.ServiceType;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Tag;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.http.ext.QueryObject;
import com.bytedance.retrofit2.http.ext.QueryParamObject;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.ab;
import glide.s_;
import glide.w_;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ServiceMethod<T> {
    final boolean addCommonParam;
    final ICacheServer cacheServer;
    final CallAdapter<?> callAdapter;
    final Client.Provider clientProvider;
    private String contentTypeHeader;
    final Object extraInfo;
    private final boolean hasBody;
    private List<Header> headers;
    final Executor httpExecutor;
    private final String httpMethod;
    final List<Interceptor> interceptors;
    private final boolean isCustomMethod;
    private final boolean isFormEncoded;
    private final boolean isMultipart;
    final boolean isResponseStreaming;
    final int maxLength;
    final Method method;
    private final ParameterHandler<?>[] parameterHandlers;
    final int priorityLevel;
    private final String relativeUrl;
    final int requestPriorityLevel;
    private final Converter<TypedInput, T> responseConverter;
    private RetrofitMetrics retrofitMetrics;
    private final Endpoint server;
    final String serviceType;
    static final Pattern PARAM_URL_REGEX = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
    static final String PARAM = "[a-zA-Z][a-zA-Z0-9_-]*";
    static final Pattern PARAM_NAME_REGEX = Pattern.compile(PARAM);

    ServiceMethod(Builder<T> builder) {
        this.clientProvider = builder.retrofit.clientProvider();
        this.callAdapter = builder.callAdapter;
        this.interceptors = builder.retrofit.interceptors();
        this.httpExecutor = builder.retrofit.httpExecutor();
        this.server = builder.retrofit.server();
        this.responseConverter = builder.responseConverter;
        this.httpMethod = builder.httpMethod;
        this.relativeUrl = builder.relativeUrl;
        this.hasBody = builder.hasBody;
        this.isFormEncoded = builder.isFormEncoded;
        this.isMultipart = builder.isMultipart;
        this.parameterHandlers = builder.parameterHandlers;
        this.headers = builder.headers;
        this.contentTypeHeader = builder.contentTypeHeader;
        this.priorityLevel = builder.priorityLevel;
        this.requestPriorityLevel = builder.requestPriorityLevel;
        this.serviceType = builder.serviceType;
        this.isResponseStreaming = builder.isResponseStreaming;
        this.maxLength = builder.maxLength;
        this.addCommonParam = builder.addCommonParam;
        this.isCustomMethod = builder.isCustomMethod;
        this.extraInfo = builder.extraInfo;
        this.method = builder.method;
        this.cacheServer = builder.retrofit.cacheServer();
    }

    public RetrofitMetrics getRetrofitMetrics() {
        return this.retrofitMetrics;
    }

    public void setRetrofitMetrics(RetrofitMetrics retrofitMetrics) {
        this.retrofitMetrics = retrofitMetrics;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Request toRequest(ExpandCallback expandCallback, Object... objArr) throws IOException {
        ExpandCallback expandCallback2 = (ExpandCallback) ZeusTransformUtils.wrapperContextForParams(expandCallback, ExpandCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        RequestBuilder requestBuilder = new RequestBuilder(this.httpMethod, this.server, this.relativeUrl, this.headers, this.contentTypeHeader, this.priorityLevel, this.requestPriorityLevel, this.isResponseStreaming, this.maxLength, this.addCommonParam, this.extraInfo, this.hasBody, this.isFormEncoded, this.isMultipart, this.serviceType);
        ParameterHandler<?>[] parameterHandlerArr = this.parameterHandlers;
        int length = objArr != null ? objArr.length : 0;
        if (length != parameterHandlerArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + parameterHandlerArr.length + ")");
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            parameterHandlerArr[i].apply(requestBuilder, objArr[i]);
        }
        requestBuilder.addTag(Invocation.class, new Invocation(this.method, arrayList));
        return requestBuilder.build(expandCallback2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public T toResponse(TypedInput typedInput) throws IOException {
        return this.responseConverter.convert((TypedInput) ZeusTransformUtils.wrapperContextForParams(typedInput, TypedInput.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Builder<T> {
        CallAdapter<?> callAdapter;
        String contentTypeHeader;
        boolean gotBody;
        boolean gotField;
        boolean gotMethod;
        boolean gotPart;
        boolean gotPath;
        boolean gotQuery;
        boolean gotUrl;
        boolean hasBody;
        List<Header> headers;
        String httpMethod;
        boolean isFormEncoded;
        boolean isMultipart;
        final Method method;
        final Annotation[] methodAnnotations;
        String methodParamName;
        final Annotation[][] parameterAnnotationsArray;
        ParameterHandler<?>[] parameterHandlers;
        final Type[] parameterTypes;
        String relativeUrl;
        Set<String> relativeUrlParamNames;
        Converter<TypedInput, T> responseConverter;
        Type responseType;
        final Retrofit retrofit;
        int priorityLevel = 1;
        String serviceType = "";
        boolean isResponseStreaming = false;
        int maxLength = -1;
        boolean addCommonParam = true;
        boolean isCustomMethod = false;
        Object extraInfo = null;
        int requestPriorityLevel = 3;

        public Builder(Retrofit retrofit, Method method) {
            this.retrofit = retrofit;
            this.method = method;
            this.methodAnnotations = method.getAnnotations();
            this.parameterTypes = method.getGenericParameterTypes();
            this.parameterAnnotationsArray = method.getParameterAnnotations();
        }

        public ServiceMethod build() {
            CallAdapter<?> createCallAdapter = createCallAdapter();
            this.callAdapter = createCallAdapter;
            Type responseType = createCallAdapter.responseType();
            this.responseType = responseType;
            if (responseType == Response.class) {
                throw methodError("'" + Utils.getRawType(this.responseType).getName() + "' is not a valid response body type.", new Object[0]);
            }
            this.responseConverter = createResponseConverter();
            for (Annotation annotation : this.methodAnnotations) {
                parseMethodAnnotation(annotation);
                if (Platform.squareRetrofitExists()) {
                    parseSquareMethodAnnotation(annotation);
                }
            }
            if (this.httpMethod == null) {
                throw methodError("HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.hasBody && !this.isCustomMethod) {
                if (this.isMultipart) {
                    throw methodError("Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.isFormEncoded) {
                    throw methodError("FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.parameterAnnotationsArray.length;
            this.parameterHandlers = new ParameterHandler[length];
            for (int i = 0; i < length; i++) {
                Type type = this.parameterTypes[i];
                if (Utils.hasUnresolvableType(type)) {
                    throw parameterError(i, "Parameter type must not include a type variable or wildcard: %s", type);
                }
                Annotation[] annotationArr = this.parameterAnnotationsArray[i];
                if (annotationArr == null) {
                    throw parameterError(i, "No Retrofit annotation found.", new Object[0]);
                }
                this.parameterHandlers[i] = parseParameter(i, type, annotationArr);
            }
            if (this.relativeUrl == null && !this.gotUrl) {
                throw methodError("Missing either @%s URL or @Url parameter.", this.httpMethod);
            }
            boolean z = this.isFormEncoded;
            if (!z && !this.isMultipart && !this.hasBody && !this.isCustomMethod && this.gotBody) {
                throw methodError("Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z && !this.gotField) {
                throw methodError("Form-encode method must contain at least one @Field.", new Object[0]);
            }
            if (this.isMultipart && !this.gotPart) {
                throw methodError("Multipart method must contain at least one @Part.", new Object[0]);
            }
            return new ServiceMethod(this);
        }

        private CallAdapter<?> createCallAdapter() {
            Type genericReturnType = this.method.getGenericReturnType();
            if (Utils.hasUnresolvableType(genericReturnType)) {
                throw methodError("Method return type must not include a type variable or wildcard: %s", genericReturnType);
            }
            if (genericReturnType == Void.TYPE) {
                throw methodError("Service methods cannot return void.", new Object[0]);
            }
            try {
                return this.retrofit.callAdapter(genericReturnType, this.method.getAnnotations());
            } catch (RuntimeException e) {
                throw methodError(e, "Unable to create call adapter for %s", genericReturnType);
            }
        }

        private void parseMethodAnnotation(Annotation annotation) {
            Annotation annotation2 = (Annotation) ZeusTransformUtils.wrapperContextForParams(annotation, Annotation.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(annotation2, DELETE.class)) {
                parseHttpMethodAndPath("DELETE", ((DELETE) ZeusTransformUtils.preCheckCast(annotation2, DELETE.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), false);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, GET.class)) {
                parseHttpMethodAndPath("GET", ((GET) ZeusTransformUtils.preCheckCast(annotation2, GET.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), false);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, HEAD.class)) {
                parseHttpMethodAndPath("HEAD", ((HEAD) ZeusTransformUtils.preCheckCast(annotation2, HEAD.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), false);
                if (!Void.class.equals(this.responseType)) {
                    throw methodError("HEAD method must use Void as response type.", new Object[0]);
                }
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, PATCH.class)) {
                parseHttpMethodAndPath("PATCH", ((PATCH) ZeusTransformUtils.preCheckCast(annotation2, PATCH.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), true);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, POST.class)) {
                parseHttpMethodAndPath("POST", ((POST) ZeusTransformUtils.preCheckCast(annotation2, POST.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), true);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, PUT.class)) {
                parseHttpMethodAndPath("PUT", ((PUT) ZeusTransformUtils.preCheckCast(annotation2, PUT.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), true);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, OPTIONS.class)) {
                parseHttpMethodAndPath("OPTIONS", ((OPTIONS) ZeusTransformUtils.preCheckCast(annotation2, OPTIONS.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), false);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, HTTP.class)) {
                HTTP http = (HTTP) ZeusTransformUtils.preCheckCast(annotation2, HTTP.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                parseHttpMethodAndPath(http.method(), http.path(), http.hasBody());
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, Headers.class)) {
                String[] value = ((Headers) ZeusTransformUtils.preCheckCast(annotation2, Headers.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value();
                if (value.length == 0) {
                    throw methodError("@Headers annotation is empty.", new Object[0]);
                }
                this.headers = parseHeaders(value);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, Multipart.class)) {
                if (this.isFormEncoded) {
                    throw methodError("Only one encoding annotation is allowed.", new Object[0]);
                }
                this.isMultipart = true;
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, FormUrlEncoded.class)) {
                if (this.isMultipart) {
                    throw methodError("Only one encoding annotation is allowed.", new Object[0]);
                }
                this.isFormEncoded = true;
            } else {
                if (ZeusTransformUtils.instanceOf(annotation2, Streaming.class)) {
                    this.isResponseStreaming = true;
                    return;
                }
                if (ZeusTransformUtils.instanceOf(annotation2, Priority.class)) {
                    this.priorityLevel = ((Priority) ZeusTransformUtils.preCheckCast(annotation2, Priority.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value();
                } else if (ZeusTransformUtils.instanceOf(annotation2, ServiceType.class)) {
                    this.serviceType = ((ServiceType) ZeusTransformUtils.preCheckCast(annotation2, ServiceType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value();
                } else if (ZeusTransformUtils.instanceOf(annotation2, RequestPriority.class)) {
                    this.requestPriorityLevel = ((RequestPriority) ZeusTransformUtils.preCheckCast(annotation2, RequestPriority.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value();
                }
            }
        }

        private void parseSquareMethodAnnotation(Annotation annotation) {
            Annotation annotation2 = (Annotation) ZeusTransformUtils.wrapperContextForParams(annotation, Annotation.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.DELETE.class)) {
                parseHttpMethodAndPath("DELETE", ((retrofit2.http.DELETE) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.DELETE.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), false);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.GET.class)) {
                parseHttpMethodAndPath("GET", ((retrofit2.http.GET) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.GET.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), false);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.HEAD.class)) {
                parseHttpMethodAndPath("HEAD", ((retrofit2.http.HEAD) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.HEAD.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), false);
                if (!Void.class.equals(this.responseType)) {
                    throw methodError("HEAD method must use Void as response type.", new Object[0]);
                }
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.PATCH.class)) {
                parseHttpMethodAndPath("PATCH", ((retrofit2.http.PATCH) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.PATCH.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), true);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.POST.class)) {
                parseHttpMethodAndPath("POST", ((retrofit2.http.POST) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.POST.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), true);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.PUT.class)) {
                parseHttpMethodAndPath("PUT", ((retrofit2.http.PUT) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.PUT.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), true);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.OPTIONS.class)) {
                parseHttpMethodAndPath("OPTIONS", ((retrofit2.http.OPTIONS) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.OPTIONS.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value(), false);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.HTTP.class)) {
                retrofit2.http.HTTP http = (retrofit2.http.HTTP) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.HTTP.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                parseHttpMethodAndPath(http.method(), http.path(), http.hasBody());
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.Headers.class)) {
                String[] value = ((retrofit2.http.Headers) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.Headers.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value();
                if (value.length == 0) {
                    throw methodError("@Headers annotation is empty.", new Object[0]);
                }
                this.headers = parseHeaders(value);
                return;
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.Multipart.class)) {
                if (this.isFormEncoded) {
                    throw methodError("Only one encoding annotation is allowed.", new Object[0]);
                }
                this.isMultipart = true;
            } else if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.FormUrlEncoded.class)) {
                if (this.isMultipart) {
                    throw methodError("Only one encoding annotation is allowed.", new Object[0]);
                }
                this.isFormEncoded = true;
            } else if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.Streaming.class)) {
                this.isResponseStreaming = true;
            }
        }

        private void parseHttpMethodAndPath(String str, String str2, boolean z) {
            String str3 = this.httpMethod;
            if (str3 != null) {
                throw methodError("Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.httpMethod = str;
            if (str != null) {
                this.methodParamName = ServiceMethod.parseMethodParameters(str);
            }
            if (this.methodParamName != null) {
                this.isCustomMethod = true;
            }
            this.hasBody = z;
            if (str2.isEmpty()) {
                return;
            }
            int indexOf = str2.indexOf(63);
            if (indexOf != -1 && indexOf < str2.length() - 1) {
                String substring = str2.substring(indexOf + 1);
                if (ServiceMethod.PARAM_URL_REGEX.matcher(substring).find()) {
                    throw methodError("URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
                }
            }
            this.relativeUrl = str2;
            this.relativeUrlParamNames = ServiceMethod.parsePathParameters(str2);
        }

        private List<Header> parseHeaders(String[] strArr) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                int indexOf = str.indexOf(58);
                if (indexOf == -1 || indexOf == 0 || indexOf == str.length() - 1) {
                    throw methodError("@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String substring = str.substring(0, indexOf);
                String trim = str.substring(indexOf + 1).trim();
                if (UrlUtils.CONTENT_TYPE.equalsIgnoreCase(substring)) {
                    this.contentTypeHeader = trim;
                } else {
                    arrayList.add(new Header(substring, trim));
                }
            }
            return arrayList;
        }

        private ParameterHandler<?> parseParameter(int i, Type type, Annotation[] annotationArr) {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ParameterHandler<?> parameterHandler = null;
            for (Annotation annotation : annotationArr) {
                ParameterHandler<?> parseParameterAnnotation = parseParameterAnnotation(i, type2, annotationArr, annotation);
                if (parseParameterAnnotation == null && Platform.squareRetrofitExists()) {
                    parseParameterAnnotation = parseSquareParameterAnnotation(i, type2, annotationArr, annotation);
                }
                if (parseParameterAnnotation != null) {
                    if (parameterHandler != null) {
                        throw parameterError(i, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                    }
                    parameterHandler = parseParameterAnnotation;
                }
            }
            if (parameterHandler != null) {
                return parameterHandler;
            }
            throw parameterError(i, "No Retrofit annotation found.", new Object[0]);
        }

        private ParameterHandler<?> parseParameterAnnotation(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Annotation annotation2 = (Annotation) ZeusTransformUtils.wrapperContextForParams(annotation, Annotation.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(annotation2, Url.class)) {
                if (this.gotUrl) {
                    throw parameterError(i, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.gotPath) {
                    throw parameterError(i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.gotQuery) {
                    throw parameterError(i, "A @Url parameter must not come after a @Query", new Object[0]);
                }
                if (this.relativeUrl != null) {
                    throw parameterError(i, "@Url cannot be used with @%s URL", this.httpMethod);
                }
                this.gotUrl = true;
                if (type2 == String.class || type2 == URI.class || (ZeusTransformUtils.instanceOf(type2, Class.class) && "android.net.Uri".equals(((Class) ZeusTransformUtils.preCheckCast(type2, Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getName()))) {
                    return new ParameterHandler.RelativeUrl();
                }
                throw parameterError(i, "@Url must be String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (ZeusTransformUtils.instanceOf(annotation2, Path.class)) {
                if (this.gotQuery) {
                    throw parameterError(i, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.gotUrl) {
                    throw parameterError(i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.relativeUrl == null) {
                    throw parameterError(i, "@Path can only be used with relative url on @%s", this.httpMethod);
                }
                this.gotPath = true;
                Path path = (Path) ZeusTransformUtils.preCheckCast(annotation2, Path.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String value = path.value();
                validatePathName(i, value);
                return new ParameterHandler.Path(value, this.retrofit.stringConverter(type2, annotationArr), path.encode());
            }
            if (ZeusTransformUtils.instanceOf(annotation2, Query.class)) {
                Query query = (Query) ZeusTransformUtils.preCheckCast(annotation2, Query.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return generateQueryParameterHandler(i, type2, annotationArr, false, query.value(), query.encode());
            }
            if (ZeusTransformUtils.instanceOf(annotation2, QueryName.class)) {
                return generateQueryParameterHandler(i, type2, annotationArr, true, null, ((QueryName) ZeusTransformUtils.preCheckCast(annotation2, QueryName.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).encoded());
            }
            if (ZeusTransformUtils.instanceOf(annotation2, QueryMap.class)) {
                Class<?> rawType = Utils.getRawType(type2);
                if (!Map.class.isAssignableFrom(rawType)) {
                    throw parameterError(i, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type supertype = Utils.getSupertype(type2, rawType, Map.class);
                if (!ZeusTransformUtils.instanceOf(supertype, ParameterizedType.class)) {
                    throw parameterError(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) ZeusTransformUtils.preCheckCast(supertype, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Type parameterUpperBound = Utils.getParameterUpperBound(0, parameterizedType);
                if (String.class != parameterUpperBound) {
                    throw parameterError(i, "@QueryMap keys must be of type String: " + parameterUpperBound, new Object[0]);
                }
                return new ParameterHandler.QueryMap(this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType), annotationArr), ((QueryMap) ZeusTransformUtils.preCheckCast(annotation2, QueryMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).encode());
            }
            if (ZeusTransformUtils.instanceOf(annotation2, com.bytedance.retrofit2.http.Header.class)) {
                String value2 = ((com.bytedance.retrofit2.http.Header) ZeusTransformUtils.preCheckCast(annotation2, com.bytedance.retrofit2.http.Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value();
                Class<?> rawType2 = Utils.getRawType(type2);
                if (Iterable.class.isAssignableFrom(rawType2)) {
                    if (!ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
                        throw parameterError(i, rawType2.getSimpleName() + " must include generic type (e.g., " + rawType2.getSimpleName() + "<String>)", new Object[0]);
                    }
                    return new ParameterHandler.Header(value2, this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), annotationArr)).iterable();
                }
                if (rawType2.isArray()) {
                    return new ParameterHandler.Header(value2, this.retrofit.stringConverter(ServiceMethod.boxIfPrimitive(rawType2.getComponentType()), annotationArr)).array();
                }
                return new ParameterHandler.Header(value2, this.retrofit.stringConverter(type2, annotationArr));
            }
            if (ZeusTransformUtils.instanceOf(annotation2, HeaderList.class)) {
                Class<?> rawType3 = Utils.getRawType(type2);
                if (!List.class.isAssignableFrom(rawType3)) {
                    throw parameterError(i, "@HeaderList parameter type must be List.", new Object[0]);
                }
                Type supertype2 = Utils.getSupertype(type2, rawType3, List.class);
                if (!ZeusTransformUtils.instanceOf(supertype2, ParameterizedType.class)) {
                    throw parameterError(i, "List must include generic types (e.g., List<Header>)", new Object[0]);
                }
                Type parameterUpperBound2 = Utils.getParameterUpperBound(0, (ParameterizedType) ZeusTransformUtils.preCheckCast(supertype2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                if (Header.class != parameterUpperBound2) {
                    throw parameterError(i, "@HeaderList keys must be of type retrofit.client.Header: " + parameterUpperBound2, new Object[0]);
                }
                return new ParameterHandler.HeaderList(this.retrofit.headerConverter(parameterUpperBound2, annotationArr));
            }
            if (ZeusTransformUtils.instanceOf(annotation2, HeaderMap.class)) {
                Class<?> rawType4 = Utils.getRawType(type2);
                if (!Map.class.isAssignableFrom(rawType4)) {
                    throw parameterError(i, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type supertype3 = Utils.getSupertype(type2, rawType4, Map.class);
                if (!ZeusTransformUtils.instanceOf(supertype3, ParameterizedType.class)) {
                    throw parameterError(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) ZeusTransformUtils.preCheckCast(supertype3, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Type parameterUpperBound3 = Utils.getParameterUpperBound(0, parameterizedType2);
                if (String.class != parameterUpperBound3) {
                    throw parameterError(i, "@HeaderMap keys must be of type String: " + parameterUpperBound3, new Object[0]);
                }
                return new ParameterHandler.HeaderMap(this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType2), annotationArr));
            }
            if (ZeusTransformUtils.instanceOf(annotation2, Field.class)) {
                if (!this.isFormEncoded) {
                    throw parameterError(i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                Field field = (Field) ZeusTransformUtils.preCheckCast(annotation2, Field.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String value3 = field.value();
                boolean encode = field.encode();
                this.gotField = true;
                Class<?> rawType5 = Utils.getRawType(type2);
                if (Iterable.class.isAssignableFrom(rawType5)) {
                    if (!ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
                        throw parameterError(i, rawType5.getSimpleName() + " must include generic type (e.g., " + rawType5.getSimpleName() + "<String>)", new Object[0]);
                    }
                    return new ParameterHandler.Field(value3, this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), annotationArr), encode).iterable();
                }
                if (rawType5.isArray()) {
                    return new ParameterHandler.Field(value3, this.retrofit.stringConverter(ServiceMethod.boxIfPrimitive(rawType5.getComponentType()), annotationArr), encode).array();
                }
                return new ParameterHandler.Field(value3, this.retrofit.stringConverter(type2, annotationArr), encode);
            }
            if (ZeusTransformUtils.instanceOf(annotation2, FieldMap.class)) {
                if (!this.isFormEncoded) {
                    throw parameterError(i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> rawType6 = Utils.getRawType(type2);
                if (!Map.class.isAssignableFrom(rawType6)) {
                    throw parameterError(i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type supertype4 = Utils.getSupertype(type2, rawType6, Map.class);
                if (!ZeusTransformUtils.instanceOf(supertype4, ParameterizedType.class)) {
                    throw parameterError(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) ZeusTransformUtils.preCheckCast(supertype4, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Type parameterUpperBound4 = Utils.getParameterUpperBound(0, parameterizedType3);
                if (String.class != parameterUpperBound4) {
                    throw parameterError(i, "@FieldMap keys must be of type String: " + parameterUpperBound4, new Object[0]);
                }
                Converter<T, String> stringConverter = this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType3), annotationArr);
                this.gotField = true;
                return new ParameterHandler.FieldMap(stringConverter, ((FieldMap) ZeusTransformUtils.preCheckCast(annotation2, FieldMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).encode());
            }
            if (ZeusTransformUtils.instanceOf(annotation2, Part.class)) {
                if (!this.isMultipart) {
                    throw parameterError(i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                Part part = (Part) ZeusTransformUtils.preCheckCast(annotation2, Part.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.gotPart = true;
                ParameterHandler<?> partAdapt = partAdapt(type2, part.value(), part.encoding());
                return partAdapt != null ? partAdapt : new ParameterHandler.Part(part.value(), this.retrofit.requestBodyConverter(type2, annotationArr, this.methodAnnotations));
            }
            if (ZeusTransformUtils.instanceOf(annotation2, PartMap.class)) {
                if (!this.isMultipart) {
                    throw parameterError(i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.gotPart = true;
                Class<?> rawType7 = Utils.getRawType(type2);
                if (!Map.class.isAssignableFrom(rawType7)) {
                    throw parameterError(i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type supertype5 = Utils.getSupertype(type2, rawType7, Map.class);
                if (!ZeusTransformUtils.instanceOf(supertype5, ParameterizedType.class)) {
                    throw parameterError(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) ZeusTransformUtils.preCheckCast(supertype5, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Type parameterUpperBound5 = Utils.getParameterUpperBound(0, parameterizedType4);
                if (String.class != parameterUpperBound5) {
                    throw parameterError(i, "@PartMap keys must be of type String: " + parameterUpperBound5, new Object[0]);
                }
                ParameterHandler<?> partMapAdapt = partMapAdapt(parameterizedType4, annotation2);
                return partMapAdapt != null ? partMapAdapt : new ParameterHandler.PartMap(this.retrofit.requestBodyConverter(Utils.getParameterUpperBound(1, parameterizedType4), annotationArr, this.methodAnnotations), ((PartMap) ZeusTransformUtils.preCheckCast(annotation2, PartMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).encoding());
            }
            if (ZeusTransformUtils.instanceOf(annotation2, Body.class)) {
                if (this.isFormEncoded || this.isMultipart) {
                    throw parameterError(i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.gotBody) {
                    throw parameterError(i, "Multiple @Body method annotations found.", new Object[0]);
                }
                ParameterHandler<?> bodyAdapt = bodyAdapt(type2);
                if (bodyAdapt != null) {
                    this.gotBody = true;
                    return bodyAdapt;
                }
                try {
                    Converter<T, TypedOutput> requestBodyConverter = this.retrofit.requestBodyConverter(type2, annotationArr, this.methodAnnotations);
                    this.gotBody = true;
                    return new ParameterHandler.Body(this.isCustomMethod, requestBodyConverter);
                } catch (RuntimeException e) {
                    throw parameterError(e, i, "Unable to create @Body converter for %s", type2);
                }
            }
            if (ZeusTransformUtils.instanceOf(annotation2, com.bytedance.retrofit2.http.Method.class)) {
                if (this.gotMethod) {
                    throw parameterError(i, "Multiple @Method method annotations found.", new Object[0]);
                }
                this.gotMethod = true;
                String value4 = ((com.bytedance.retrofit2.http.Method) ZeusTransformUtils.preCheckCast(annotation2, com.bytedance.retrofit2.http.Method.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value();
                validateMethodName(i, value4);
                return new ParameterHandler.Method(value4, this.retrofit.stringConverter(type2, annotationArr));
            }
            if (ZeusTransformUtils.instanceOf(annotation2, MaxLength.class)) {
                try {
                    return new ParameterHandler.MaxLength(this.retrofit.stringConverter(type2, annotationArr));
                } catch (RuntimeException e2) {
                    throw parameterError(e2, i, "Unable to create @MaxLength converter for %s", type2);
                }
            }
            if (ZeusTransformUtils.instanceOf(annotation2, AddCommonParam.class)) {
                try {
                    return new ParameterHandler.AddCommonParam(this.retrofit.stringConverter(type2, annotationArr));
                } catch (RuntimeException e3) {
                    throw parameterError(e3, i, "Unable to create @AddCommonParam converter for %s", type2);
                }
            }
            if (ZeusTransformUtils.instanceOf(annotation2, ExtraInfo.class)) {
                try {
                    return new ParameterHandler.ExtraInfo(this.retrofit.objectConverter(type2, annotationArr));
                } catch (RuntimeException e4) {
                    throw parameterError(e4, i, "Unable to create @ExtraInfo converter for %s", type2);
                }
            }
            if (ZeusTransformUtils.instanceOf(annotation2, QueryObject.class)) {
                if (QueryParamObject.class.isAssignableFrom(Utils.getRawType(type2))) {
                    return new ParameterHandler.QueryObject();
                }
                throw parameterError(i, "Unable to create @QueryObject for %s not QueryParamObject type", type2);
            }
            if (!ZeusTransformUtils.instanceOf(annotation2, Tag.class)) {
                return null;
            }
            Class<?> rawType8 = Utils.getRawType(type2);
            for (int i2 = i - 1; i2 >= 0; i2--) {
                ParameterHandler<?> parameterHandler = this.parameterHandlers[i2];
                if (ZeusTransformUtils.instanceOf(parameterHandler, ParameterHandler.Tag.class) && ((ParameterHandler.Tag) ZeusTransformUtils.preCheckCast(parameterHandler, ParameterHandler.Tag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).cls.equals(rawType8)) {
                    throw parameterError(i, "@Tag type " + rawType8.getName() + " is duplicate of parameter #" + (i2 + 1) + " and would always overwrite its value.", new Object[0]);
                }
            }
            return new ParameterHandler.Tag(rawType8);
        }

        private ParameterHandler<?> parseSquareParameterAnnotation(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Annotation annotation2 = (Annotation) ZeusTransformUtils.wrapperContextForParams(annotation, Annotation.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.Url.class)) {
                if (this.gotUrl) {
                    throw parameterError(i, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.gotPath) {
                    throw parameterError(i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.gotQuery) {
                    throw parameterError(i, "A @Url parameter must not come after a @Query", new Object[0]);
                }
                if (this.relativeUrl != null) {
                    throw parameterError(i, "@Url cannot be used with @%s URL", this.httpMethod);
                }
                this.gotUrl = true;
                if (type2 == String.class || type2 == URI.class || (ZeusTransformUtils.instanceOf(type2, Class.class) && "android.net.Uri".equals(((Class) ZeusTransformUtils.preCheckCast(type2, Class.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getName()))) {
                    return new ParameterHandler.RelativeUrl();
                }
                throw parameterError(i, "@Url must be String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.Path.class)) {
                if (this.gotQuery) {
                    throw parameterError(i, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.gotUrl) {
                    throw parameterError(i, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.relativeUrl == null) {
                    throw parameterError(i, "@Path can only be used with relative url on @%s", this.httpMethod);
                }
                this.gotPath = true;
                String value = ((retrofit2.http.Path) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.Path.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value();
                validatePathName(i, value);
                return new ParameterHandler.Path(value, this.retrofit.stringConverter(type2, annotationArr), !r12.encoded());
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.Query.class)) {
                retrofit2.http.Query query = (retrofit2.http.Query) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.Query.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String value2 = query.value();
                boolean encoded = query.encoded();
                Class<?> rawType = Utils.getRawType(type2);
                this.gotQuery = true;
                if (Iterable.class.isAssignableFrom(rawType)) {
                    if (!ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
                        throw parameterError(i, rawType.getSimpleName() + " must include generic type (e.g., " + rawType.getSimpleName() + "<String>)", new Object[0]);
                    }
                    return new ParameterHandler.Query(value2, this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), annotationArr), !encoded).iterable();
                }
                if (rawType.isArray()) {
                    return new ParameterHandler.Query(value2, this.retrofit.stringConverter(ServiceMethod.boxIfPrimitive(rawType.getComponentType()), annotationArr), !encoded).array();
                }
                return new ParameterHandler.Query(value2, this.retrofit.stringConverter(type2, annotationArr), !encoded);
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.QueryName.class)) {
                boolean encoded2 = ((retrofit2.http.QueryName) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.QueryName.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).encoded();
                Class<?> rawType2 = Utils.getRawType(type2);
                this.gotQuery = true;
                if (Iterable.class.isAssignableFrom(rawType2)) {
                    if (!ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
                        throw parameterError(i, rawType2.getSimpleName() + " must include generic type (e.g., " + rawType2.getSimpleName() + "<String>)", new Object[0]);
                    }
                    return new ParameterHandler.QueryName(this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), annotationArr), encoded2).iterable();
                }
                if (rawType2.isArray()) {
                    return new ParameterHandler.QueryName(this.retrofit.stringConverter(ServiceMethod.boxIfPrimitive(rawType2.getComponentType()), annotationArr), encoded2).array();
                }
                return new ParameterHandler.QueryName(this.retrofit.stringConverter(type2, annotationArr), encoded2);
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.QueryMap.class)) {
                Class<?> rawType3 = Utils.getRawType(type2);
                if (!Map.class.isAssignableFrom(rawType3)) {
                    throw parameterError(i, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type supertype = Utils.getSupertype(type2, rawType3, Map.class);
                if (!ZeusTransformUtils.instanceOf(supertype, ParameterizedType.class)) {
                    throw parameterError(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) ZeusTransformUtils.preCheckCast(supertype, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Type parameterUpperBound = Utils.getParameterUpperBound(0, parameterizedType);
                if (String.class != parameterUpperBound) {
                    throw parameterError(i, "@QueryMap keys must be of type String: " + parameterUpperBound, new Object[0]);
                }
                return new ParameterHandler.QueryMap(this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType), annotationArr), !((retrofit2.http.QueryMap) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.QueryMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).encoded());
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.Header.class)) {
                String value3 = ((retrofit2.http.Header) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).value();
                Class<?> rawType4 = Utils.getRawType(type2);
                if (Iterable.class.isAssignableFrom(rawType4)) {
                    if (!ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
                        throw parameterError(i, rawType4.getSimpleName() + " must include generic type (e.g., " + rawType4.getSimpleName() + "<String>)", new Object[0]);
                    }
                    return new ParameterHandler.Header(value3, this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), annotationArr)).iterable();
                }
                if (rawType4.isArray()) {
                    return new ParameterHandler.Header(value3, this.retrofit.stringConverter(ServiceMethod.boxIfPrimitive(rawType4.getComponentType()), annotationArr)).array();
                }
                return new ParameterHandler.Header(value3, this.retrofit.stringConverter(type2, annotationArr));
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.HeaderMap.class)) {
                Class<?> rawType5 = Utils.getRawType(type2);
                if (!Map.class.isAssignableFrom(rawType5)) {
                    throw parameterError(i, "@HeaderMap parameter type must be Map.", new Object[0]);
                }
                Type supertype2 = Utils.getSupertype(type2, rawType5, Map.class);
                if (!ZeusTransformUtils.instanceOf(supertype2, ParameterizedType.class)) {
                    throw parameterError(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) ZeusTransformUtils.preCheckCast(supertype2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Type parameterUpperBound2 = Utils.getParameterUpperBound(0, parameterizedType2);
                if (String.class != parameterUpperBound2) {
                    throw parameterError(i, "@HeaderMap keys must be of type String: " + parameterUpperBound2, new Object[0]);
                }
                return new ParameterHandler.HeaderMap(this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType2), annotationArr));
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.Field.class)) {
                if (!this.isFormEncoded) {
                    throw parameterError(i, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                retrofit2.http.Field field = (retrofit2.http.Field) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.Field.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String value4 = field.value();
                boolean encoded3 = field.encoded();
                this.gotField = true;
                Class<?> rawType6 = Utils.getRawType(type2);
                if (Iterable.class.isAssignableFrom(rawType6)) {
                    if (!ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
                        throw parameterError(i, rawType6.getSimpleName() + " must include generic type (e.g., " + rawType6.getSimpleName() + "<String>)", new Object[0]);
                    }
                    return new ParameterHandler.Field(value4, this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), annotationArr), !encoded3).iterable();
                }
                if (rawType6.isArray()) {
                    return new ParameterHandler.Field(value4, this.retrofit.stringConverter(ServiceMethod.boxIfPrimitive(rawType6.getComponentType()), annotationArr), !encoded3).array();
                }
                return new ParameterHandler.Field(value4, this.retrofit.stringConverter(type2, annotationArr), !encoded3);
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.FieldMap.class)) {
                if (!this.isFormEncoded) {
                    throw parameterError(i, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class<?> rawType7 = Utils.getRawType(type2);
                if (!Map.class.isAssignableFrom(rawType7)) {
                    throw parameterError(i, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type supertype3 = Utils.getSupertype(type2, rawType7, Map.class);
                if (!ZeusTransformUtils.instanceOf(supertype3, ParameterizedType.class)) {
                    throw parameterError(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) ZeusTransformUtils.preCheckCast(supertype3, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Type parameterUpperBound3 = Utils.getParameterUpperBound(0, parameterizedType3);
                if (String.class != parameterUpperBound3) {
                    throw parameterError(i, "@FieldMap keys must be of type String: " + parameterUpperBound3, new Object[0]);
                }
                Converter<T, String> stringConverter = this.retrofit.stringConverter(Utils.getParameterUpperBound(1, parameterizedType3), annotationArr);
                this.gotField = true;
                return new ParameterHandler.FieldMap(stringConverter, !((retrofit2.http.FieldMap) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.FieldMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).encoded());
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.Part.class)) {
                if (!this.isMultipart) {
                    throw parameterError(i, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                retrofit2.http.Part part = (retrofit2.http.Part) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.Part.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.gotPart = true;
                ParameterHandler<?> partAdapt = partAdapt(type2, part.value(), part.encoding());
                return partAdapt != null ? partAdapt : new ParameterHandler.Part(part.value(), this.retrofit.requestBodyConverter(type2, annotationArr, this.methodAnnotations));
            }
            if (ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.PartMap.class)) {
                if (!this.isMultipart) {
                    throw parameterError(i, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.gotPart = true;
                Class<?> rawType8 = Utils.getRawType(type2);
                if (!Map.class.isAssignableFrom(rawType8)) {
                    throw parameterError(i, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type supertype4 = Utils.getSupertype(type2, rawType8, Map.class);
                if (!ZeusTransformUtils.instanceOf(supertype4, ParameterizedType.class)) {
                    throw parameterError(i, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) ZeusTransformUtils.preCheckCast(supertype4, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Type parameterUpperBound4 = Utils.getParameterUpperBound(0, parameterizedType4);
                if (String.class != parameterUpperBound4) {
                    throw parameterError(i, "@PartMap keys must be of type String: " + parameterUpperBound4, new Object[0]);
                }
                ParameterHandler<?> partMapAdapt = partMapAdapt(parameterizedType4, annotation2);
                return partMapAdapt != null ? partMapAdapt : new ParameterHandler.PartMap(this.retrofit.requestBodyConverter(Utils.getParameterUpperBound(1, parameterizedType4), annotationArr, this.methodAnnotations), ((retrofit2.http.PartMap) ZeusTransformUtils.preCheckCast(annotation2, retrofit2.http.PartMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).encoding());
            }
            if (!ZeusTransformUtils.instanceOf(annotation2, retrofit2.http.Body.class)) {
                return null;
            }
            if (this.isFormEncoded || this.isMultipart) {
                throw parameterError(i, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
            }
            if (this.gotBody) {
                throw parameterError(i, "Multiple @Body method annotations found.", new Object[0]);
            }
            ParameterHandler<?> bodyAdapt = bodyAdapt(type2);
            if (bodyAdapt != null) {
                this.gotBody = true;
                return bodyAdapt;
            }
            try {
                Converter<T, TypedOutput> requestBodyConverter = this.retrofit.requestBodyConverter(type2, annotationArr, this.methodAnnotations);
                this.gotBody = true;
                return new ParameterHandler.Body(this.isCustomMethod, requestBodyConverter);
            } catch (RuntimeException e) {
                throw parameterError(e, i, "Unable to create @Body converter for %s", type2);
            }
        }

        private ParameterHandler generateQueryParameterHandler(int i, Type type, Annotation[] annotationArr, boolean z, String str, boolean z2) {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Class<?> rawType = Utils.getRawType(type2);
            this.gotQuery = true;
            if (Iterable.class.isAssignableFrom(rawType)) {
                if (!ZeusTransformUtils.instanceOf(type2, ParameterizedType.class)) {
                    throw parameterError(i, rawType.getSimpleName() + " must include generic type (e.g., " + rawType.getSimpleName() + "<String>)", new Object[0]);
                }
                Converter<T, String> stringConverter = this.retrofit.stringConverter(Utils.getParameterUpperBound(0, (ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), annotationArr);
                if (z) {
                    return new ParameterHandler.QueryName(stringConverter, z2).iterable();
                }
                return new ParameterHandler.Query(str, stringConverter, z2).iterable();
            }
            if (rawType.isArray()) {
                Converter<T, String> stringConverter2 = this.retrofit.stringConverter(ServiceMethod.boxIfPrimitive(rawType.getComponentType()), annotationArr);
                if (z) {
                    return new ParameterHandler.QueryName(stringConverter2, z2).array();
                }
                return new ParameterHandler.Query(str, stringConverter2, z2).array();
            }
            Converter<T, String> stringConverter3 = this.retrofit.stringConverter(type2, annotationArr);
            if (z) {
                return new ParameterHandler.QueryName(stringConverter3, z2);
            }
            return new ParameterHandler.Query(str, stringConverter3, z2);
        }

        private ParameterHandler<?> partAdapt(Type type, String str, String str2) {
            Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Class<?> rawType = Utils.getRawType(type2);
            if (TextUtils.isEmpty(str)) {
                if (Iterable.class.isAssignableFrom(rawType)) {
                    if (ZeusTransformUtils.instanceOf(type2, ParameterizedType.class) && w.b.class.isAssignableFrom(Utils.getRawType(Utils.getParameterUpperBound(0, (ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))))) {
                        return ParameterHandler.ConverterRawPart.INSTANCE.iterable();
                    }
                } else if (rawType.isArray()) {
                    if (w.b.class.isAssignableFrom(rawType.getComponentType())) {
                        return ParameterHandler.ConverterRawPart.INSTANCE.array();
                    }
                } else if (w.b.class.isAssignableFrom(rawType)) {
                    return ParameterHandler.ConverterRawPart.INSTANCE;
                }
            } else if (Iterable.class.isAssignableFrom(rawType)) {
                if (ZeusTransformUtils.instanceOf(type2, ParameterizedType.class) && ab.class.isAssignableFrom(Utils.getRawType(Utils.getParameterUpperBound(0, (ParameterizedType) ZeusTransformUtils.preCheckCast(type2, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))))) {
                    return new ParameterHandler.ConverterPart(getRequestBodyHeader(str, str2)).iterable();
                }
            } else if (rawType.isArray()) {
                if (ab.class.isAssignableFrom(ServiceMethod.boxIfPrimitive(rawType.getComponentType()))) {
                    return new ParameterHandler.ConverterPart(getRequestBodyHeader(str, str2)).array();
                }
            } else if (ab.class.isAssignableFrom(rawType)) {
                return new ParameterHandler.ConverterPart(getRequestBodyHeader(str, str2));
            }
            return null;
        }

        private ParameterHandler<?> partMapAdapt(ParameterizedType parameterizedType, Annotation annotation) {
            ParameterizedType parameterizedType2 = (ParameterizedType) ZeusTransformUtils.wrapperContextForParams(parameterizedType, ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Annotation annotation2 = (Annotation) ZeusTransformUtils.wrapperContextForParams(annotation, Annotation.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ab.class.isAssignableFrom(Utils.getRawType(Utils.getParameterUpperBound(1, parameterizedType2)))) {
                return new ParameterHandler.ConverterPartMap(((PartMap) ZeusTransformUtils.preCheckCast(annotation2, PartMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).encoding());
            }
            return null;
        }

        private ParameterHandler<?> bodyAdapt(Type type) {
            if (ab.class.isAssignableFrom(Utils.getRawType((Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)))) {
                return ParameterHandler.ConverterBody.INSTANCE;
            }
            return null;
        }

        private s getRequestBodyHeader(String str, String str2) {
            return s.a(new String[]{"Content-Disposition", "form-data; name=\"" + str + "\"", "Content-Transfer-Encoding", str2});
        }

        private void validateMethodName(int i, String str) {
            if (!ServiceMethod.PARAM_NAME_REGEX.matcher(str).matches()) {
                throw parameterError(i, "@Method parameter name must match %s. Found: %s", ServiceMethod.PARAM_URL_REGEX.pattern(), str);
            }
            String str2 = this.methodParamName;
            if (str2 != null && !str2.equals(str)) {
                throw parameterError(i, "Method \"%s\" does not contain \"{%s}\".", this.httpMethod, str);
            }
        }

        private void validatePathName(int i, String str) {
            if (!ServiceMethod.PARAM_NAME_REGEX.matcher(str).matches()) {
                throw parameterError(i, "@Path parameter name must match %s. Found: %s", ServiceMethod.PARAM_URL_REGEX.pattern(), str);
            }
            if (!this.relativeUrlParamNames.contains(str)) {
                throw parameterError(i, "URL \"%s\" does not contain \"{%s}\".", this.relativeUrl, str);
            }
        }

        private Converter<TypedInput, T> createResponseConverter() {
            try {
                return this.retrofit.responseBodyConverter(this.responseType, this.method.getAnnotations());
            } catch (RuntimeException e) {
                throw methodError(e, "Unable to create converter for %s", this.responseType);
            }
        }

        private RuntimeException methodError(String str, Object... objArr) {
            return methodError(null, str, objArr);
        }

        private RuntimeException methodError(Throwable th, String str, Object... objArr) {
            return new IllegalArgumentException(String.format(str, objArr) + "\n    for method " + this.method.getDeclaringClass().getSimpleName() + "." + this.method.getName(), th);
        }

        private RuntimeException parameterError(Throwable th, int i, String str, Object... objArr) {
            return methodError(th, str + " (parameter #" + (i + 1) + ")", objArr);
        }

        private RuntimeException parameterError(int i, String str, Object... objArr) {
            return methodError(str + " (parameter #" + (i + 1) + ")", objArr);
        }
    }

    static Set<String> parsePathParameters(String str) {
        Matcher matcher = PARAM_URL_REGEX.matcher(str);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (matcher.find()) {
            linkedHashSet.add(matcher.group(1));
        }
        return linkedHashSet;
    }

    static String parseMethodParameters(String str) {
        Matcher matcher = PARAM_URL_REGEX.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    static Class<?> boxIfPrimitive(Class<?> cls) {
        if (Boolean.TYPE == cls) {
            return Boolean.class;
        }
        if (Byte.TYPE == cls) {
            return Byte.class;
        }
        if (Character.TYPE == cls) {
            return Character.class;
        }
        if (Double.TYPE == cls) {
            return Double.class;
        }
        if (Float.TYPE == cls) {
            return Float.class;
        }
        if (Integer.TYPE == cls) {
            return Integer.class;
        }
        if (Long.TYPE == cls) {
            return Long.class;
        }
        return Short.TYPE == cls ? Short.class : cls;
    }
}
