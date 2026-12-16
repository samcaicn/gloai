package com.ss.android.ugc.effectmanager.knadapt;

import c.a.e.b;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.EmptyByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.text.Regex;

/* compiled from: KNNetworkClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/ss/android/ugc/effectmanager/knadapt/KNNetworkClient;", "Lcom/ss/ugc/effectplatform/bridge/network/INetworkClient;", "effectNetWrapper", "Lcom/ss/android/ugc/effectmanager/common/listener/IEffectNetWorker;", "(Lcom/ss/android/ugc/effectmanager/common/listener/IEffectNetWorker;)V", "fetchFromNetwork", "Lcom/ss/ugc/effectplatform/bridge/network/NetResponse;", "netRequest", "Lcom/ss/ugc/effectplatform/bridge/network/NetRequest;", "logRequestedUrl", "", "effectRequest", "Companion", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class KNNetworkClient implements INetworkClient {
    public static final a a = new a(null);
    private final com.ss.android.ugc.effectmanager.common.a.a b;

    public KNNetworkClient(com.ss.android.ugc.effectmanager.common.a.a aVar) {
        com.ss.android.ugc.effectmanager.common.a.a effectNetWrapper = (com.ss.android.ugc.effectmanager.common.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.android.ugc.effectmanager.common.a.a.class, "com.byted.broadcast.lite");
        l.d(effectNetWrapper, "effectNetWrapper");
        this.b = effectNetWrapper;
    }

    /* compiled from: KNNetworkClient.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/android/ugc/effectmanager/knadapt/KNNetworkClient$Companion;", "", "()V", "TAG", "", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.android.ugc.effectmanager.a.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    @Override // com.ss.ugc.effectplatform.bridge.network.INetworkClient
    public NetResponse a(NetRequest netRequest) {
        l.d(netRequest, "netRequest");
        String str = netRequest.getB() == HTTPMethod.POST ? "POST" : "GET";
        b(netRequest);
        com.ss.android.ugc.effectmanager.common.a aVar = new com.ss.android.ugc.effectmanager.common.a(str, netRequest.getA(), netRequest.getF1080f());
        aVar.a(netRequest.getF1079e());
        if (netRequest.c() != null) {
            aVar.a(netRequest.c());
        }
        if (netRequest.d() != null) {
            aVar.b(netRequest.d());
        }
        try {
            InputStream a2 = this.b.a(aVar);
            if (a2 != null) {
                return new NetResponse(MediaPlayer.MEDIA_PLAYER_OPTION_LOADER_TYPE, (ByteReadStream) ZeusTransformUtils.preCheckCast(new InputStreamByteRead(a2), ByteReadStream.class, "com.byted.broadcast.lite"), aVar.g(), aVar.f());
            }
            return new NetResponse(400, (ByteReadStream) ZeusTransformUtils.preCheckCast(new EmptyByteReadStream(), ByteReadStream.class, "com.byted.broadcast.lite"), 0L, aVar.f());
        } catch (Exception e2) {
            e2.printStackTrace();
            ByteReadStream byteReadStream = (ByteReadStream) ZeusTransformUtils.preCheckCast(new EmptyByteReadStream(), ByteReadStream.class, "com.byted.broadcast.lite");
            String f2 = aVar.f();
            return new NetResponse(400, byteReadStream, 0L, f2 != null ? f2 : e2.getMessage());
        }
    }

    private final void b(NetRequest netRequest) {
        try {
            String a2 = new Regex("&?device_info=[^&]*").a((CharSequence) ZeusTransformUtils.preCheckCast(netRequest.getA(), CharSequence.class, "com.byted.broadcast.lite"), "");
            b.a.a("KNNetworker", "request url: " + a2);
        } catch (Exception e2) {
            b.a.a("KNNetworker", "error in print url", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
        }
    }
}
