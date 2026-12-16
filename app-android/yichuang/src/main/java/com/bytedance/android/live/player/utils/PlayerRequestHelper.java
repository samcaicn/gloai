package com.bytedance.android.live.player.utils;

import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.host.ILivePlayerNetwork;
import com.bytedance.android.livesdkapi.model.PlayerNameValuePair;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerApi;
import com.bytedance.android.livesdkapi.roomplayer.PlayerCall;
import com.bytedance.android.livesdkapi.roomplayer.PlayerHttpResponse;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: PlayerRequestHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0011H\u0007JD\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/live/player/utils/PlayerRequestHelper;", "", "()V", "BUFFER_SIZE", "", "playerApi", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerApi;", "getPlayerApi", "()Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerApi;", "playerApi$delegate", "Lkotlin/Lazy;", "get", "Lcom/bytedance/android/livesdkapi/roomplayer/PlayerCall;", "Lcom/bytedance/android/livesdkapi/roomplayer/PlayerHttpResponse;", IHostAction.BUNDLE_URL, "", "map", "", "post", "headers", "mediaType", "body", "", "LiveCallImpl", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PlayerRequestHelper {
    public static final int BUFFER_SIZE = 4096;
    public static final PlayerRequestHelper INSTANCE = new PlayerRequestHelper();
    private static final g playerApi$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));

    private final ILivePlayerApi getPlayerApi() {
        return (ILivePlayerApi) ZeusTransformUtils.preCheckCast(playerApi$delegate.a(), ILivePlayerApi.class, "com.byted.broadcast.lite");
    }

    private PlayerRequestHelper() {
    }

    /* compiled from: PlayerRequestHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdkapi/roomplayer/ILivePlayerApi;", "invoke"}, k = 3, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<ILivePlayerApi> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ILivePlayerApi invoke() {
            ILivePlayerHostService hostService = LivePlayer.playerService().hostService();
            ILivePlayerNetwork livePlayerNetwork = hostService != null ? hostService.livePlayerNetwork() : null;
            if (livePlayerNetwork == null) {
                PlayerALogger.d("create playerApi failed! Null playerNetwork");
            }
            if (livePlayerNetwork != null) {
                return livePlayerNetwork.createLivePlayerAPI();
            }
            return null;
        }
    }

    @JvmStatic
    public static final PlayerCall<PlayerHttpResponse> get(String url, Map<String, String> map) {
        Call call;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.e(url, IHostAction.BUNDLE_URL);
        l.e(map2, "map");
        StringBuilder sb = new StringBuilder();
        sb.append("playerApi@");
        PlayerRequestHelper playerRequestHelper = INSTANCE;
        sb.append(playerRequestHelper.getPlayerApi());
        sb.append(" execute ");
        sb.append(url);
        PlayerALogger.d(sb.toString());
        ILivePlayerApi playerApi = playerRequestHelper.getPlayerApi();
        kotlin.jvm.internal.g gVar = null;
        if (playerApi == null || (call = playerApi.get(url, map2)) == null) {
            return null;
        }
        return (PlayerCall) ZeusTransformUtils.preCheckCast(new a(call, false, 2, gVar), PlayerCall.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final PlayerCall<PlayerHttpResponse> post(String url, Map<String, String> headers, String mediaType, byte[] body) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(headers, Map.class, "com.byted.broadcast.lite");
        ILivePlayerApi playerApi = INSTANCE.getPlayerApi();
        kotlin.jvm.internal.g gVar = null;
        if (playerApi != null) {
            boolean z = false;
            Call post = playerApi.post(url, new TypedByteArray(mediaType, body, new String[0]), map);
            if (post != null) {
                return (PlayerCall) ZeusTransformUtils.preCheckCast(new a(post, z, 2, gVar), PlayerCall.class, "com.byted.broadcast.lite");
            }
        }
        return null;
    }

    /* compiled from: PlayerRequestHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0016J\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/live/player/utils/PlayerRequestHelper$LiveCallImpl;", "Lcom/bytedance/android/livesdkapi/roomplayer/PlayerCall;", "Lcom/bytedance/android/livesdkapi/roomplayer/PlayerHttpResponse;", "call", "Lcom/bytedance/retrofit2/Call;", "Lcom/bytedance/retrofit2/mime/TypedInput;", "streaming", "", "(Lcom/bytedance/retrofit2/Call;Z)V", "getCall", "()Lcom/bytedance/retrofit2/Call;", "getStreaming", "()Z", "cancel", "", "execute", "streamToBytes", "", "stream", "Ljava/io/InputStream;", "live-player-api_saasCnRelease"}, k = 1, mv = {1, 4, 1})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a implements PlayerCall<PlayerHttpResponse> {
        private final Call<TypedInput> a;
        private final boolean b;

        public a(Call<TypedInput> call, boolean z) {
            Call<TypedInput> call2 = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, "com.byted.broadcast.lite");
            l.e(call2, "call");
            this.a = call2;
            this.b = z;
        }

        public /* synthetic */ a(Call call, boolean z, int i, kotlin.jvm.internal.g gVar) {
            this((Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? false : z);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlayerHttpResponse execute() {
            String str;
            String str2;
            try {
                SsResponse execute = this.a.execute();
                l.c(execute, "call.execute()");
                byte[] bArr = (byte[]) null;
                InputStream inputStream = (InputStream) ZeusTransformUtils.preCheckCast((Object) null, InputStream.class, "com.byted.broadcast.lite");
                TypedInput typedInput = (TypedInput) ZeusTransformUtils.preCheckCast(execute.body(), TypedInput.class, "com.byted.broadcast.lite");
                if (typedInput != null) {
                    if (this.b) {
                        inputStream = typedInput.in();
                    } else {
                        bArr = ZeusTransformUtils.instanceOf(typedInput, TypedByteArray.class) ? ((TypedByteArray) ZeusTransformUtils.preCheckCast(typedInput, TypedByteArray.class, "com.byted.broadcast.lite")).getBytes() : a(typedInput.in());
                    }
                }
                if (execute.raw() != null) {
                    Response raw = execute.raw();
                    l.c(raw, "execute.raw()");
                    str = raw.getReason();
                    l.c(str, "execute.raw().reason");
                    Response raw2 = execute.raw();
                    l.c(raw2, "execute.raw()");
                    str2 = raw2.getUrl();
                } else {
                    str = "no reason";
                    str2 = "";
                }
                List headers = execute.headers();
                List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                Iterator it = headers.iterator();
                while (it.hasNext()) {
                    Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, "com.byted.broadcast.lite");
                    l.c(header, "h");
                    list.add(new PlayerNameValuePair(header.getName(), header.getValue()));
                }
                PlayerHttpResponse stream = new PlayerHttpResponse().setUrl(str2).setStatusCode(execute.code()).setReason(str).setHeaders(list).setBody(bArr).setStream(inputStream);
                l.c(stream, "PlayerHttpResponse()\n   …  .setStream(inputStream)");
                if (typedInput != null) {
                    stream.setMimeType(typedInput.mimeType());
                }
                return stream;
            } catch (Exception e) {
                PlayerALogger.d(e.toString());
                return null;
            }
        }

        public void cancel() {
            this.a.cancel();
        }

        private final byte[] a(InputStream inputStream) throws IOException {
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
            }
            return byteArrayOutputStream.toByteArray();
        }
    }
}
