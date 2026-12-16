package com.bytedance.android.livehostapi.foundation;

import android.content.Context;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.hostadapter.network.live.ILiveApi;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.livehostapi.foundation.depend.LiveCall;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.livesdkapi.ws.LiveWsBridge;
import com.bytedance.android.livesdkapi.ws.OnLiveWsMessageReceiveListener;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHostNetwork implements IHostNetwork {
    public static final int BUFFER_SIZE = 4096;
    private ILiveApi mLiveApi = (ILiveApi) ZeusTransformUtils.preCheckCast(RetrofitUtils.createSsService("https://" + getHostDomain(), ILiveApi.class), ILiveApi.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveWsBridge registerWsChannel(Context context, String str, Map<String, String> map, OnLiveWsMessageReceiveListener onLiveWsMessageReceiveListener) {
        return null;
    }

    public LiveHostNetwork() {
        if (e.a(IHostNetwork.class) == null) {
            e.a((Class<LiveHostNetwork>) IHostNetwork.class, this);
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public InputStream doPost(String str, String str2, Map<String, String> map, Map<String, Object> map2) {
        TypedInput typedInput;
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        if (str2 != null && str2.length() > 0) {
            arrayList.add(new Header("Content-Type", str2));
        }
        if (map3 != null && !map3.isEmpty()) {
            Iterator it = map3.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (entry != null) {
                    arrayList.add(new Header((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
                }
            }
        }
        HashMap hashMap = new HashMap();
        if (map4 != null && !map4.isEmpty()) {
            Iterator it2 = map4.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (entry2 != null) {
                    hashMap.put(entry2.getKey(), GsonHelper.get().toJson(entry2.getValue()));
                }
            }
        }
        NetworkParams.putCommonParams(hashMap, true);
        try {
            Call doPost = this.mLiveApi.doPost(str, arrayList, hashMap);
            if (doPost == null || (typedInput = (TypedInput) ZeusTransformUtils.preCheckCast(doPost.execute().body(), TypedInput.class, "com.byted.broadcast.lite")) == null) {
                return null;
            }
            return typedInput.in();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> get(String str, List<com.bytedance.android.live.base.model.e> list) throws IOException {
        return new LiveCallImpl(this.mLiveApi.get(str, convertHeaderMapToList((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"))));
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> post(String str, List<com.bytedance.android.live.base.model.e> list, String str2, byte[] bArr) throws IOException {
        return new LiveCallImpl(this.mLiveApi.post(str, new TypedByteArray(str2, bArr, new String[0]), convertHeaderMapToList((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"))));
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> get(String str, List<com.bytedance.android.live.base.model.e> list, Boolean bool) throws IOException {
        return new LiveCallImpl(this.mLiveApi.get(str, convertHeaderMapToList((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"))));
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> post(String str, List<com.bytedance.android.live.base.model.e> list, String str2, byte[] bArr, Boolean bool) throws IOException {
        return new LiveCallImpl(this.mLiveApi.post(str, new TypedByteArray(str2, bArr, new String[0]), convertHeaderMapToList((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"))));
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> downloadFile(boolean z, int i, String str, List<com.bytedance.android.live.base.model.e> list, Object obj) throws IOException {
        return new LiveCallImpl(this.mLiveApi.downloadFile(z, i, str, convertHeaderMapToList((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")), obj));
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> downloadFileStreaming(boolean z, int i, String str, List<com.bytedance.android.live.base.model.e> list, Object obj) throws IOException {
        return new LiveCallImpl(this.mLiveApi.downloadFile(z, i, str, convertHeaderMapToList((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")), obj), true);
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public LiveCall<HttpResponse> uploadFile(int i, String str, List<com.bytedance.android.live.base.model.e> list, final String str2, final byte[] bArr, final long j, final String str3) throws IOException {
        return new LiveCallImpl(this.mLiveApi.postMultiPart(i, str, convertHeaderMapToList((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite")), new TypedOutput() { // from class: com.bytedance.android.livehostapi.foundation.LiveHostNetwork.1
            public String fileName() {
                return null;
            }

            public String mimeType() {
                return str2;
            }

            public long length() {
                return j;
            }

            public void writeTo(OutputStream outputStream) throws IOException {
                outputStream.write(bArr);
            }

            public String md5Stub() {
                return str3;
            }
        }));
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public Map<String, String> getCommonParams() {
        HashMap hashMap = new HashMap();
        IAppLog appLog = BDLiveSdk.appLog();
        if (appLog != null) {
            appLog.putCommonParams(hashMap, false);
        }
        return hashMap;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostNetwork
    public String getHostDomain() {
        return BDLiveSdk.getAppInfo().apiHost();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static class LiveCallImpl implements LiveCall<HttpResponse> {
        private final Call<TypedInput> t;
        private boolean useStream;

        LiveCallImpl(Call<TypedInput> call) {
            this((Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, "com.byted.broadcast.lite"), false);
        }

        LiveCallImpl(Call<TypedInput> call, boolean z) {
            this.t = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, "com.byted.broadcast.lite");
            this.useStream = z;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bytedance.android.livehostapi.foundation.depend.LiveCall
        public HttpResponse execute() throws IOException {
            TypedInput typedInput;
            InputStream inputStream;
            byte[] bArr;
            String str;
            String str2;
            byte[] streamToBytes;
            try {
                SsResponse execute = this.t.execute();
                if (execute.body() != null) {
                    typedInput = (TypedInput) ZeusTransformUtils.preCheckCast(execute.body(), TypedInput.class, "com.byted.broadcast.lite");
                } else {
                    typedInput = execute.errorBody() != null ? (TypedInput) ZeusTransformUtils.preCheckCast(execute.body(), TypedInput.class, "com.byted.broadcast.lite") : null;
                }
                if (typedInput == null) {
                    inputStream = null;
                    bArr = null;
                } else if (this.useStream) {
                    inputStream = typedInput.in();
                    bArr = null;
                } else {
                    if (!ZeusTransformUtils.instanceOf(typedInput, TypedByteArray.class)) {
                        streamToBytes = LiveHostNetwork.streamToBytes(typedInput.in());
                    } else {
                        streamToBytes = ((TypedByteArray) ZeusTransformUtils.preCheckCast(typedInput, TypedByteArray.class, "com.byted.broadcast.lite")).getBytes();
                    }
                    bArr = streamToBytes;
                    inputStream = null;
                }
                if (execute.raw() != null) {
                    str2 = execute.raw().getReason();
                    str = execute.raw().getUrl();
                } else {
                    str = "";
                    str2 = "no reason";
                }
                List headers = execute.headers();
                ArrayList arrayList = new ArrayList();
                Iterator it = headers.iterator();
                while (it.hasNext()) {
                    Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, "com.byted.broadcast.lite");
                    arrayList.add(new com.bytedance.android.live.base.model.e(header.getName(), header.getValue()));
                }
                HttpResponse stream = new HttpResponse().setUrl(str).setStatusCode(execute.code()).setReason(str2).setHeaders(arrayList).setBody(bArr).setStream(inputStream);
                if (typedInput != null) {
                    stream.setMimeType(typedInput.mimeType());
                }
                return stream;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        @Override // com.bytedance.android.livehostapi.foundation.depend.LiveCall
        public void cancel() {
            this.t.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] streamToBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (inputStream != null) {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            inputStream.close();
        }
        return byteArrayOutputStream.toByteArray();
    }

    private List<Header> convertHeaderMapToList(List<com.bytedance.android.live.base.model.e> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        ArrayList arrayList = new ArrayList();
        if (list2 != null && !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                com.bytedance.android.live.base.model.e eVar = (com.bytedance.android.live.base.model.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.e.class, "com.byted.broadcast.lite");
                arrayList.add(new Header(eVar.a(), eVar.b()));
            }
        }
        return arrayList;
    }
}
