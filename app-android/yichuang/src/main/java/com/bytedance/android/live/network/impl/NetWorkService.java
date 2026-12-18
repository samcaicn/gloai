package com.bytedance.android.live.network.impl;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.a_;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.impl.utils.NinePatchUtil;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.depend.LiveCall;
import com.bytedance.android.livesdk.performance.LiveSdkInitHelper;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.livesdkapi.ws.LiveWsBridge;
import com.bytedance.android.livesdkapi.ws.OnLiveWsMessageReceiveListener;
import com.bytedance.android.tools.pbadapter.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
class NetWorkService implements INetworkService {
    private static final String TAG = "NetWorkService";
    private a mCommonParamsInterceptor;
    private IHostNetwork mIHostNetwork;
    private Map<Class, b> protoDecoderMap;

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public InputStream doPost(String str, String str2, Map<String, String> map, Map<String, Object> map2) {
        return null;
    }

    public NetWorkService(IHostNetwork iHostNetwork) {
        IHostNetwork iHostNetwork2 = (IHostNetwork) ZeusTransformUtils.wrapperContextForParams(iHostNetwork, IHostNetwork.class, "com.byted.broadcast.lite");
        this.protoDecoderMap = new ConcurrentHashMap();
        if (e.a(INetworkService.class) == null) {
            e.a((Class<NetWorkService>) INetworkService.class, this);
            e.a((Class<NetWorkService>) IHostNetwork.class, this);
            com.bytedance.android.live.network.b_.a(new com.bytedance.android.live.network.impl.utils.e());
            this.mIHostNetwork = iHostNetwork2;
            this.mCommonParamsInterceptor = com.bytedance.android.live.network.impl.interceptor.b.a();
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> get(String str, List<com.bytedance.android.live.base.model.e> list) throws IOException {
        List<com.bytedance.android.live.base.model.e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Log.i(TAG, "get: " + str);
        a aVar = this.mCommonParamsInterceptor;
        if (aVar != null) {
            a.C0017a a = aVar.a(new a.C0017a(str, list2));
            return this.mIHostNetwork.get(a.a(), a.c());
        }
        return this.mIHostNetwork.get(str, list2);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> post(String str, List<com.bytedance.android.live.base.model.e> list, String str2, byte[] bArr) throws IOException {
        List<com.bytedance.android.live.base.model.e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Log.i(TAG, "post: ");
        a aVar = this.mCommonParamsInterceptor;
        if (aVar != null) {
            a.C0017a a = aVar.a(new a.C0017a(str, list2));
            return this.mIHostNetwork.post(a.a(), a.c(), str2, bArr);
        }
        return this.mIHostNetwork.post(str, list2, str2, bArr);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> get(String str, List<com.bytedance.android.live.base.model.e> list, Boolean bool) throws IOException {
        return this.mIHostNetwork.get(str, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), bool);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> post(String str, List<com.bytedance.android.live.base.model.e> list, String str2, byte[] bArr, Boolean bool) throws IOException {
        return this.mIHostNetwork.post(str, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), str2, bArr, bool);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> downloadFile(boolean z, int i, String str, List<com.bytedance.android.live.base.model.e> list, Object obj) throws IOException {
        List<com.bytedance.android.live.base.model.e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        a aVar = this.mCommonParamsInterceptor;
        if (aVar != null) {
            a.C0017a a = aVar.a(new a.C0017a(str, list2));
            return this.mIHostNetwork.downloadFile(z, i, a.a(), a.c(), obj);
        }
        return this.mIHostNetwork.downloadFile(z, i, str, list2, obj);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> downloadFileStreaming(boolean z, int i, String str, List<com.bytedance.android.live.base.model.e> list, Object obj) throws IOException {
        List<com.bytedance.android.live.base.model.e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        a aVar = this.mCommonParamsInterceptor;
        if (aVar != null) {
            a.C0017a a = aVar.a(new a.C0017a(str, list2));
            return this.mIHostNetwork.downloadFileStreaming(z, i, a.a(), a.c(), obj);
        }
        return this.mIHostNetwork.downloadFileStreaming(z, i, str, list2, obj);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> uploadFile(int i, String str, List<com.bytedance.android.live.base.model.e> list, String str2, byte[] bArr, long j, String str3) throws IOException {
        List<com.bytedance.android.live.base.model.e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        a aVar = this.mCommonParamsInterceptor;
        if (aVar != null) {
            a.C0017a a = aVar.a(new a.C0017a(str, list2));
            return this.mIHostNetwork.uploadFile(i, a.a(), a.c(), str2, bArr, j, str3);
        }
        return this.mIHostNetwork.uploadFile(i, str, list2, str2, bArr, j, str3);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public Map<String, String> getCommonParams() {
        IHostNetwork iHostNetwork = this.mIHostNetwork;
        if (iHostNetwork == null || iHostNetwork.getCommonParams() == null) {
            return new HashMap();
        }
        Map<String, String> commonParams = this.mIHostNetwork.getCommonParams();
        a aVar = this.mCommonParamsInterceptor;
        if (aVar != null) {
            aVar.a(commonParams);
        }
        return commonParams;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public String getHostDomain() {
        IHostNetwork iHostNetwork = this.mIHostNetwork;
        return iHostNetwork == null ? "" : iHostNetwork.getHostDomain();
    }

    @Override // com.bytedance.android.live.network.api.INetworkService
    public void injectProtoDecoders(Map<Class, b> map) {
        this.protoDecoderMap.putAll((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.network.api.INetworkService
    public <T> b<T> getProtoDecoder(Class<T> cls) {
        if (LiveSdkInitHelper.isEnableLauncherOpt()) {
            com.bytedance.android.live.core.b_.a.c(TAG, "getProtoDecoder awaitLock start");
            com.bytedance.android.livesdk.launch.b.a().b();
            com.bytedance.android.live.core.b_.a.c(TAG, "getProtoDecoder awaitLock task finish");
            if (LiveSdkInitHelper.getLiveFeedProtoDecodersLock() != null) {
                try {
                    LiveSdkInitHelper.getLiveFeedProtoDecodersLock().await();
                } catch (Exception unused) {
                }
            }
            com.bytedance.android.live.core.b_.a.c(TAG, "getProtoDecoder awaitLock finish");
        }
        b<T> bVar = (b) ZeusTransformUtils.preCheckCast(this.protoDecoderMap.get(cls), b.class, "com.byted.broadcast.lite");
        if (bVar != null) {
            return bVar;
        }
        return null;
    }

    @Override // com.bytedance.android.live.network.api.INetworkService
    public void putCommonParams(Map<String, String> map) {
        com.bytedance.android.live.network.impl.interceptor.b.a().a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.network.api.INetworkService
    public void loadNinePatchDrawable(ImageModel imageModel, View view, boolean z, Runnable runnable) {
        NinePatchUtil.a.a(imageModel, view, z, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveWsBridge registerWsChannel(Context context, String str, Map<String, String> map, OnLiveWsMessageReceiveListener onLiveWsMessageReceiveListener) {
        return this.mIHostNetwork.registerWsChannel((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (OnLiveWsMessageReceiveListener) ZeusTransformUtils.wrapperContextForParams(onLiveWsMessageReceiveListener, OnLiveWsMessageReceiveListener.class, "com.byted.broadcast.lite"));
    }
}
