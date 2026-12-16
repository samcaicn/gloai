package com.ss.ugc.effectplatform.download;

import c.a.d.a.c;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ByteReadFileInputStream.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/ss/ugc/effectplatform/download/ByteReadFileInputStream;", "Lbytekn/foundation/io/file/FileInputStream;", "byteReadStream", "Lcom/ss/ugc/effectplatform/bridge/network/ByteReadStream;", "(Lcom/ss/ugc/effectplatform/bridge/network/ByteReadStream;)V", "available", "", "close", "", "read", "", "b", "", "offset", "len", "effect_base_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.d.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ByteReadFileInputStream extends c {
    private final ByteReadStream b;

    public ByteReadFileInputStream(ByteReadStream byteReadStream) {
        ByteReadStream byteReadStream2 = (ByteReadStream) ZeusTransformUtils.wrapperContextForParams(byteReadStream, ByteReadStream.class, "com.byted.broadcast.lite");
        l.d(byteReadStream2, "byteReadStream");
        this.b = byteReadStream2;
    }

    public int a(byte[] b, int i, int i2) {
        l.d(b, "b");
        return this.b.a(b, i, i2);
    }

    public void b() {
        this.b.a();
    }
}
