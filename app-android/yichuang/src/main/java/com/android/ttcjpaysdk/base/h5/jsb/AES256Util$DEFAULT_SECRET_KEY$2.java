package com.android.ttcjpaysdk.base.h5.jsb;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: JSBMediaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class AES256Util$DEFAULT_SECRET_KEY$2 extends m implements Function0<byte[]> {
    public static final AES256Util$DEFAULT_SECRET_KEY$2 INSTANCE = new AES256Util$DEFAULT_SECRET_KEY$2();

    AES256Util$DEFAULT_SECRET_KEY$2() {
        super(0);
    }

    public final byte[] invoke() {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(256);
        SecretKey generateKey = keyGenerator.generateKey();
        l.b(generateKey, "key");
        return generateKey.getEncoded();
    }
}
