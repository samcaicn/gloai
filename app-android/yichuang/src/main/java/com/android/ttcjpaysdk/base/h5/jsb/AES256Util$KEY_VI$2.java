package com.android.ttcjpaysdk.base.h5.jsb;

import java.security.SecureRandom;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: JSBMediaUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljavax/crypto/spec/IvParameterSpec;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class AES256Util$KEY_VI$2 extends m implements Function0<IvParameterSpec> {
    public static final AES256Util$KEY_VI$2 INSTANCE = new AES256Util$KEY_VI$2();

    AES256Util$KEY_VI$2() {
        super(0);
    }

    public final IvParameterSpec invoke() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return new IvParameterSpec(bArr);
    }
}
