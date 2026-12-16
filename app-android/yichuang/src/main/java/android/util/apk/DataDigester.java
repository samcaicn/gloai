package android.util.apk;

import java.nio.ByteBuffer;
import java.security.DigestException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
interface DataDigester {
    void consume(ByteBuffer byteBuffer) throws DigestException;
}
