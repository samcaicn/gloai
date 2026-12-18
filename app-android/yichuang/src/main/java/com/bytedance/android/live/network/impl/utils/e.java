package com.bytedance.android.live.network.impl.utils;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.b;
import com.bytedance.android.live.network.NetworkSettingKeys;
import com.bytedance.android.live.network.PbAnnotationCallAdapterFactory;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.d;
import com.bytedance.android.live.network.impl.a.a;
import com.bytedance.android.live.network.impl.interceptor.f;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.depend.LiveCall;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RetrofitProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e implements b {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Client a(Client client) {
        return (Client) ZeusTransformUtils.wrapperContextForParams(client, Client.class, "com.byted.broadcast.lite");
    }

    public Retrofit a() {
        return a("https://" + ((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).getHostDomain());
    }

    public Retrofit a(String str) {
        Interceptor b;
        final IHostNetwork iHostNetwork = (IHostNetwork) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), IHostNetwork.class, "com.byted.broadcast.lite");
        final Client client = new Client() { // from class: com.bytedance.android.live.network.impl.c.-$$Lambda$e$B3knQA6OFwhSg6OFGRnmoSnXSak
            public final SsCall newSsCall(Request request) {
                SsCall a;
                a = e.this.a(iHostNetwork, request);
                return a;
            }
        };
        Retrofit.Builder httpExecutor = new Retrofit.Builder().setEndpoint(str).client(new Client.Provider() { // from class: com.bytedance.android.live.network.impl.c.-$$Lambda$e$OwIcvJLWH0z7Z3mkKeLYfTeMU44
            public final Client get() {
                Client a;
                a = e.a(client);
                return a;
            }
        }).addCallAdapterFactory(PbAnnotationCallAdapterFactory.a.a(RxJava2CallAdapterFactory.createAsync())).addConverterFactory(d.a()).addConverterFactory(a.a(GsonConverterFactory.create(NetworkGson.a.a()))).addInterceptor(glide.a()).httpExecutor(new SsHttpExecutor());
        if (com.bytedance.android.livesdk.b_.a.a().c() && com.bytedance.android.livesdk.b_.a.a().b() != null && (b = com.bytedance.android.livesdk.b_.a.a().b()) != null) {
            httpExecutor.addInterceptor(b);
        }
        return httpExecutor.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SsCall a(IHostNetwork iHostNetwork, Request request) throws IOException {
        return new a(this, request, (IHostNetwork) ZeusTransformUtils.wrapperContextForParams(iHostNetwork, IHostNetwork.class, "com.byted.broadcast.lite")) { // from class: com.bytedance.android.live.network.impl.c.e.1
            final /* synthetic */ Request a;
            final /* synthetic */ IHostNetwork b;
            final /* synthetic */ e c;
            private LiveCall d;

            {
                IHostNetwork iHostNetwork2 = (IHostNetwork) ZeusTransformUtils.wrapperContextForParams(r5, IHostNetwork.class, "com.byted.broadcast.lite");
                this.c = this;
                this.b = iHostNetwork2;
            }

            public Response execute() throws IOException {
                TypedInput typedByteArray;
                Log.i("RetrofitProvider", "execute: " + this.a.getPath());
                String method = this.a.getMethod();
                if (!"GET".equals(method) && !"POST".equals(method)) {
                    com.bytedance.android.live.core.b_.a.e("RetrofitProvider", "REQUEST NOT GET OR POST");
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                List headers = this.a.getHeaders();
                if (headers != null) {
                    Iterator it = headers.iterator();
                    while (it.hasNext()) {
                        Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, "com.byted.broadcast.lite");
                        if (((Boolean) ZeusTransformUtils.preCheckCast(NetworkSettingKeys.ENABLE_PB_REQUESTS.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || !TextUtils.equals(header.getName(), "response-format")) {
                            arrayList.add(new com.bytedance.android.live.base.model.e(header.getName(), header.getValue()));
                        }
                    }
                }
                if (TextUtils.equals("GET", method)) {
                    this.d = this.b.get(this.a.getUrl(), arrayList);
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    if (this.a.getBody() != null) {
                        this.a.getBody().writeTo(byteArrayOutputStream);
                    }
                    if (ZeusTransformUtils.instanceOf(this.a.getBody(), MultipartTypedOutput.class)) {
                        this.d = this.b.uploadFile(this.a.getMaxLength(), this.a.getUrl(), arrayList, this.a.getBody().mimeType(), byteArrayOutputStream.toByteArray(), this.a.getBody().length(), this.a.getBody().md5Stub());
                    } else {
                        this.d = this.b.post(this.a.getUrl(), arrayList, this.a.getBody().mimeType(), byteArrayOutputStream.toByteArray());
                    }
                }
                final HttpResponse httpResponse = (HttpResponse) ZeusTransformUtils.preCheckCast(this.d.execute(), HttpResponse.class, "com.byted.broadcast.lite");
                if (httpResponse == null) {
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                if (httpResponse.getHeaders() != null) {
                    Iterator it2 = httpResponse.getHeaders().iterator();
                    while (it2.hasNext()) {
                        com.bytedance.android.live.base.model.e eVar = (com.bytedance.android.live.base.model.e) ZeusTransformUtils.preCheckCast(it2.next(), com.bytedance.android.live.base.model.e.class, "com.byted.broadcast.lite");
                        arrayList2.add(new Header(eVar.a(), eVar.b()));
                    }
                }
                if (this.a.isResponseStreaming()) {
                    typedByteArray = new TypedInput() { // from class: com.bytedance.android.live.network.impl.c.e.1.1
                        public String mimeType() {
                            return httpResponse.getMimeType();
                        }

                        public long length() throws IOException {
                            return httpResponse.getBody().length;
                        }

                        public InputStream in() throws IOException {
                            return new ByteArrayInputStream(httpResponse.getBody());
                        }
                    };
                } else {
                    typedByteArray = new TypedByteArray(httpResponse.getMimeType(), httpResponse.getBody(), new String[0]);
                }
                return new Response(httpResponse.getUrl(), httpResponse.getStatusCode(), httpResponse.getReason(), arrayList2, typedByteArray);
            }

            public void cancel() {
                LiveCall liveCall = this.d;
                if (liveCall != null) {
                    try {
                        liveCall.cancel();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }

            public Request getRequest() {
                return this.a;
            }
        };
    }
}
