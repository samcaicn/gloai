package com.bytedance.retrofit2;

import android.os.SystemClock;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.BuiltInConverters;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.ServiceMethod;
import com.bytedance.retrofit2.cache.ICacheServer;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Retrofit {
    private static volatile CopyOnWriteArrayList<Interceptor> sCommonInterceptors;
    private final List<CallAdapter.Factory> adapterFactories;
    private final ICacheServer cacheServer;
    private final Executor callbackExecutor;
    private final Client.Provider clientProvider;
    private final List<Converter.Factory> converterFactories;
    private final Executor httpExecutor;
    private final List<Interceptor> interceptors;
    private final Endpoint server;
    private final Map<Method, ServiceMethod> serviceMethodCache;
    private final boolean validateEagerly;

    Retrofit(Endpoint endpoint, Client.Provider provider, List<Interceptor> list, List<Converter.Factory> list2, List<CallAdapter.Factory> list3, Executor executor, Executor executor2, boolean z) {
        this((Endpoint) ZeusTransformUtils.wrapperContextForParams(endpoint, Endpoint.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Client.Provider) ZeusTransformUtils.wrapperContextForParams(provider, Client.Provider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Executor) ZeusTransformUtils.wrapperContextForParams(executor2, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z, null);
    }

    Retrofit(Endpoint endpoint, Client.Provider provider, List<Interceptor> list, List<Converter.Factory> list2, List<CallAdapter.Factory> list3, Executor executor, Executor executor2, boolean z, ICacheServer iCacheServer) {
        Endpoint endpoint2 = (Endpoint) ZeusTransformUtils.wrapperContextForParams(endpoint, Endpoint.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Client.Provider provider2 = (Client.Provider) ZeusTransformUtils.wrapperContextForParams(provider, Client.Provider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<Interceptor> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list6 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Executor executor3 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Executor executor4 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor2, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ICacheServer iCacheServer2 = (ICacheServer) ZeusTransformUtils.wrapperContextForParams(iCacheServer, ICacheServer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.serviceMethodCache = new ConcurrentHashMap();
        this.server = endpoint2;
        this.clientProvider = provider2;
        this.interceptors = list4;
        this.converterFactories = Collections.unmodifiableList(list5);
        this.adapterFactories = Collections.unmodifiableList(list6);
        this.httpExecutor = executor3;
        this.callbackExecutor = executor4;
        this.validateEagerly = z;
        this.cacheServer = iCacheServer2;
    }

    public static void setCommonInterceptor(CopyOnWriteArrayList<Interceptor> copyOnWriteArrayList) {
        sCommonInterceptors = copyOnWriteArrayList;
    }

    public <T> T create(final Class<T> cls) {
        Utils.validateServiceInterface(cls);
        if (this.validateEagerly) {
            eagerlyValidateMethods(cls);
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.bytedance.retrofit2.Retrofit.1
            private final Platform platform = Platform.get();

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object... objArr) throws Throwable {
                RetrofitMetrics retrofitMetrics = new RetrofitMetrics();
                retrofitMetrics.appCreateRetrofitStart = System.currentTimeMillis();
                if (method.getDeclaringClass() == Object.class) {
                    return method.invoke(this, objArr);
                }
                if (this.platform.isDefaultMethod(method)) {
                    return this.platform.invokeDefaultMethod(method, cls, obj, objArr);
                }
                retrofitMetrics.retrofitMethodInvokeTime = SystemClock.uptimeMillis();
                ServiceMethod loadServiceMethod = Retrofit.this.loadServiceMethod(method);
                retrofitMetrics.createSsHttpCallTime = SystemClock.uptimeMillis();
                loadServiceMethod.setRetrofitMetrics(retrofitMetrics);
                return loadServiceMethod.callAdapter.adapt(new SsHttpCall(loadServiceMethod, objArr));
            }
        });
    }

    private void eagerlyValidateMethods(Class<?> cls) {
        Platform platform = Platform.get();
        for (Method method : cls.getDeclaredMethods()) {
            if (!platform.isDefaultMethod(method)) {
                loadServiceMethod(method);
            }
        }
    }

    ServiceMethod loadServiceMethod(Method method) {
        ServiceMethod serviceMethod;
        ServiceMethod serviceMethod2 = (ServiceMethod) ZeusTransformUtils.preCheckCast(this.serviceMethodCache.get(method), ServiceMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (serviceMethod2 != null) {
            return serviceMethod2;
        }
        synchronized (this.serviceMethodCache) {
            serviceMethod = (ServiceMethod) ZeusTransformUtils.preCheckCast(this.serviceMethodCache.get(method), ServiceMethod.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (serviceMethod == null) {
                serviceMethod = new ServiceMethod.Builder(this, method).build();
                this.serviceMethodCache.put(method, serviceMethod);
            }
        }
        return serviceMethod;
    }

    public Client.Provider clientProvider() {
        return this.clientProvider;
    }

    public Executor httpExecutor() {
        return this.httpExecutor;
    }

    public List<Interceptor> interceptors() {
        return this.interceptors;
    }

    public ICacheServer cacheServer() {
        return this.cacheServer;
    }

    public Endpoint server() {
        return this.server;
    }

    public List<CallAdapter.Factory> callAdapterFactories() {
        return this.adapterFactories;
    }

    public CallAdapter<?> callAdapter(Type type, Annotation[] annotationArr) {
        return nextCallAdapter(null, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), annotationArr);
    }

    public CallAdapter<?> nextCallAdapter(CallAdapter.Factory factory, Type type, Annotation[] annotationArr) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Utils.checkNotNull(type2, "returnType == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        int indexOf = this.adapterFactories.indexOf(factory) + 1;
        int size = this.adapterFactories.size();
        for (int i = indexOf; i < size; i++) {
            CallAdapter<?> callAdapter = ((CallAdapter.Factory) ZeusTransformUtils.preCheckCast(this.adapterFactories.get(i), CallAdapter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get(type2, annotationArr, this);
            if (callAdapter != null) {
                return callAdapter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate call adapter for ");
        sb.append(type2);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(((CallAdapter.Factory) ZeusTransformUtils.preCheckCast(this.adapterFactories.get(i2), CallAdapter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.adapterFactories.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((CallAdapter.Factory) ZeusTransformUtils.preCheckCast(this.adapterFactories.get(indexOf), CallAdapter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public List<Converter.Factory> converterFactories() {
        return this.converterFactories;
    }

    public <T> Converter<T, TypedOutput> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        return nextRequestBodyConverter(null, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), annotationArr, annotationArr2);
    }

    public <T> Converter<T, TypedOutput> nextRequestBodyConverter(Converter.Factory factory, Type type, Annotation[] annotationArr, Annotation[] annotationArr2) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Utils.checkNotNull(type2, "type == null");
        Utils.checkNotNull(annotationArr, "parameterAnnotations == null");
        Utils.checkNotNull(annotationArr2, "methodAnnotations == null");
        int indexOf = this.converterFactories.indexOf(factory) + 1;
        int size = this.converterFactories.size();
        for (int i = indexOf; i < size; i++) {
            Converter<T, TypedOutput> converter = (Converter<T, TypedOutput>) ((Converter.Factory) ZeusTransformUtils.preCheckCast(this.converterFactories.get(i), Converter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).requestBodyConverter(type2, annotationArr, annotationArr2, this);
            if (converter != null) {
                return converter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate RequestBody converter for ");
        sb.append(type2);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(((Converter.Factory) ZeusTransformUtils.preCheckCast(this.converterFactories.get(i2), Converter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.converterFactories.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((Converter.Factory) ZeusTransformUtils.preCheckCast(this.converterFactories.get(indexOf), Converter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> Converter<TypedInput, T> responseBodyConverter(Type type, Annotation[] annotationArr) {
        return nextResponseBodyConverter(null, (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), annotationArr);
    }

    public <T> Converter<TypedInput, T> nextResponseBodyConverter(Converter.Factory factory, Type type, Annotation[] annotationArr) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Utils.checkNotNull(type2, "type == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        int indexOf = this.converterFactories.indexOf(factory) + 1;
        int size = this.converterFactories.size();
        for (int i = indexOf; i < size; i++) {
            Converter<TypedInput, T> converter = (Converter<TypedInput, T>) ((Converter.Factory) ZeusTransformUtils.preCheckCast(this.converterFactories.get(i), Converter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).responseBodyConverter(type2, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        StringBuilder sb = new StringBuilder("Could not locate TypeInput converter for ");
        sb.append(type2);
        sb.append(".\n");
        if (factory != null) {
            sb.append("  Skipped:");
            for (int i2 = 0; i2 < indexOf; i2++) {
                sb.append("\n   * ");
                sb.append(((Converter.Factory) ZeusTransformUtils.preCheckCast(this.converterFactories.get(i2), Converter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getClass().getName());
            }
            sb.append('\n');
        }
        sb.append("  Tried:");
        int size2 = this.converterFactories.size();
        while (indexOf < size2) {
            sb.append("\n   * ");
            sb.append(((Converter.Factory) ZeusTransformUtils.preCheckCast(this.converterFactories.get(indexOf), Converter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getClass().getName());
            indexOf++;
        }
        throw new IllegalArgumentException(sb.toString());
    }

    public <T> Converter<T, Object> objectConverter(Type type, Annotation[] annotationArr) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Utils.checkNotNull(type2, "type == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        int size = this.converterFactories.size();
        for (int i = 0; i < size; i++) {
            Converter<T, Object> converter = (Converter<T, Object>) ((Converter.Factory) ZeusTransformUtils.preCheckCast(this.converterFactories.get(i), Converter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).objectConverter(type2, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        throw new IllegalArgumentException("Could not locate object converter");
    }

    public <T> Converter<T, String> stringConverter(Type type, Annotation[] annotationArr) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Utils.checkNotNull(type2, "type == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        int size = this.converterFactories.size();
        for (int i = 0; i < size; i++) {
            Converter<T, String> converter = (Converter<T, String>) ((Converter.Factory) ZeusTransformUtils.preCheckCast(this.converterFactories.get(i), Converter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).stringConverter(type2, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        return BuiltInConverters.ToStringConverter.INSTANCE;
    }

    public <T> Converter<T, Header> headerConverter(Type type, Annotation[] annotationArr) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Utils.checkNotNull(type2, "type == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        int size = this.converterFactories.size();
        for (int i = 0; i < size; i++) {
            Converter<T, Header> converter = (Converter<T, Header>) ((Converter.Factory) ZeusTransformUtils.preCheckCast(this.converterFactories.get(i), Converter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).headerConverter(type2, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        throw new IllegalArgumentException("Could not locate header converter");
    }

    public Executor callbackExecutor() {
        return this.callbackExecutor;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Builder {
        private List<CallAdapter.Factory> adapterFactories;
        private ICacheServer cacheServer;
        private Executor callbackExecutor;
        private Client.Provider clientProvider;
        private List<Converter.Factory> converterFactories;
        private Endpoint endpoint;
        private Executor httpExecutor;
        private List<Interceptor> interceptors;
        private Platform platform;
        private boolean validateEagerly;

        Builder(Platform platform) {
            this.interceptors = new CopyOnWriteArrayList();
            this.converterFactories = new ArrayList();
            this.adapterFactories = new ArrayList();
            this.platform = platform;
            this.converterFactories.add(new BuiltInConverters());
        }

        public Builder() {
            this(Platform.get());
        }

        public Builder client(Client.Provider provider) {
            return provider((Client.Provider) ZeusTransformUtils.preCheckCast(Utils.checkNotNull((Client.Provider) ZeusTransformUtils.wrapperContextForParams(provider, Client.Provider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "provider == null"), Client.Provider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public Builder provider(Client.Provider provider) {
            this.clientProvider = (Client.Provider) ZeusTransformUtils.preCheckCast(Utils.checkNotNull((Client.Provider) ZeusTransformUtils.wrapperContextForParams(provider, Client.Provider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "provider == null"), Client.Provider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder addInterceptor(Interceptor interceptor) {
            this.interceptors.add((Interceptor) ZeusTransformUtils.preCheckCast(Utils.checkNotNull((Interceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "interceptor == null"), Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return this;
        }

        public Builder removeInterceptor(Interceptor interceptor) {
            this.interceptors.remove((Interceptor) ZeusTransformUtils.preCheckCast(Utils.checkNotNull((Interceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "interceptor == null"), Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return this;
        }

        public Builder setEndpoint(String str) {
            if (str == null || str.trim().length() == 0) {
                throw new NullPointerException("Endpoint may not be blank.");
            }
            this.endpoint = Endpoints.newFixedEndpoint(str);
            return this;
        }

        public Builder setEndpoint(Endpoint endpoint) {
            Endpoint endpoint2 = (Endpoint) ZeusTransformUtils.wrapperContextForParams(endpoint, Endpoint.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Objects.requireNonNull(endpoint2, "Endpoint may not be null.");
            this.endpoint = endpoint2;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Builder addConverterFactory(Converter.Factory factory) {
            this.converterFactories.add(Utils.checkNotNull(factory, "factory == null"));
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Builder addCallAdapterFactory(CallAdapter.Factory factory) {
            this.adapterFactories.add(Utils.checkNotNull(factory, "factory == null"));
            return this;
        }

        public Builder callbackExecutor(Executor executor) {
            this.callbackExecutor = (Executor) ZeusTransformUtils.preCheckCast(Utils.checkNotNull((Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "callbackExecutor == null"), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder httpExecutor(Executor executor) {
            this.httpExecutor = (Executor) ZeusTransformUtils.preCheckCast(Utils.checkNotNull((Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "httpExecutor == null"), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder validateEagerly(boolean z) {
            this.validateEagerly = z;
            return this;
        }

        public Builder cacheServer(ICacheServer iCacheServer) {
            this.cacheServer = (ICacheServer) ZeusTransformUtils.wrapperContextForParams(iCacheServer, ICacheServer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Retrofit build() {
            if (this.endpoint == null) {
                throw new IllegalStateException("Endpoint may not be null.");
            }
            if (this.clientProvider == null) {
                throw new IllegalStateException("ClientProvider may not be null.");
            }
            if (this.httpExecutor == null) {
                throw new IllegalStateException("HttpExecutor may not be null.");
            }
            Executor executor = this.callbackExecutor;
            if (executor == null) {
                executor = this.platform.defaultCallbackExecutor();
            }
            Executor executor2 = executor;
            ArrayList arrayList = new ArrayList(this.adapterFactories);
            arrayList.add(this.platform.defaultCallAdapterFactory(executor2));
            ArrayList arrayList2 = new ArrayList(this.converterFactories);
            if (Retrofit.sCommonInterceptors != null) {
                Iterator it = Retrofit.sCommonInterceptors.iterator();
                while (it.hasNext()) {
                    Interceptor interceptor = (Interceptor) ZeusTransformUtils.preCheckCast(it.next(), Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (!this.interceptors.contains(interceptor)) {
                        this.interceptors.add(interceptor);
                    }
                }
            }
            return new Retrofit(this.endpoint, this.clientProvider, this.interceptors, arrayList2, arrayList, this.httpExecutor, executor2, this.validateEagerly);
        }
    }
}
