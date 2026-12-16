package f;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;

/* compiled from: Protocol.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum y {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    QUIC("quic");


    /* renamed from: f, reason: collision with root package name */
    private final String f1613f;

    public static y valueOf(String str) {
        return (y) ZeusTransformUtils.preCheckCast(Enum.valueOf(y.class, str), y.class, "com.byted.broadcast.lite");
    }

    y(String str) {
        this.f1613f = str;
    }

    public static y a(String str) throws IOException {
        y yVar = HTTP_1_0;
        if (str.equals(yVar.f1613f)) {
            return yVar;
        }
        y yVar2 = HTTP_1_1;
        if (str.equals(yVar2.f1613f)) {
            return yVar2;
        }
        y yVar3 = HTTP_2;
        if (str.equals(yVar3.f1613f)) {
            return yVar3;
        }
        y yVar4 = SPDY_3;
        if (str.equals(yVar4.f1613f)) {
            return yVar4;
        }
        y yVar5 = QUIC;
        if (str.equals(yVar5.f1613f)) {
            return yVar5;
        }
        throw new IOException("Unexpected protocol: " + str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f1613f;
    }
}
