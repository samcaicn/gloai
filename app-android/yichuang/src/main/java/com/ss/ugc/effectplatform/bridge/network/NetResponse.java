package com.ss.ugc.effectplatform.bridge.network;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: INetworkClient.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/ss/ugc/effectplatform/bridge/network/NetResponse;", "", "statusCode", "", "bodyStream", "Lcom/ss/ugc/effectplatform/bridge/network/ByteReadStream;", "contentLength", "", "errorMsg", "", "(ILcom/ss/ugc/effectplatform/bridge/network/ByteReadStream;JLjava/lang/String;)V", "getBodyStream", "()Lcom/ss/ugc/effectplatform/bridge/network/ByteReadStream;", "setBodyStream", "(Lcom/ss/ugc/effectplatform/bridge/network/ByteReadStream;)V", "getContentLength", "()J", "setContentLength", "(J)V", "getErrorMsg", "()Ljava/lang/String;", "setErrorMsg", "(Ljava/lang/String;)V", "getStatusCode", "()I", "setStatusCode", "(I)V", "effect_bridge_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.a.c.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class NetResponse {
    private int a;
    private ByteReadStream b;
    private long c;

    /* renamed from: d, reason: collision with root package name */
    private String f1081d;

    public NetResponse(int i, ByteReadStream byteReadStream, long j, String str) {
        ByteReadStream bodyStream = (ByteReadStream) ZeusTransformUtils.wrapperContextForParams(byteReadStream, ByteReadStream.class, "com.byted.broadcast.lite");
        l.d(bodyStream, "bodyStream");
        this.a = i;
        this.b = bodyStream;
        this.c = j;
        this.f1081d = str;
    }

    /* renamed from: a, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* renamed from: b, reason: from getter */
    public final ByteReadStream getB() {
        return this.b;
    }

    /* renamed from: c, reason: from getter */
    public final long getC() {
        return this.c;
    }

    /* renamed from: d, reason: from getter */
    public final String getF1081d() {
        return this.f1081d;
    }
}
