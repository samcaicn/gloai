package com.android.org.bouncycastle.jcajce.util;

import com.android.org.bouncycastle.asn1.nist.NISTObjectIdentifiers;
import com.android.org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import com.android.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class MessageDigestUtils {
    public static final Map digestOidMap;

    static {
        HashMap hashMap = new HashMap();
        digestOidMap = hashMap;
        hashMap.put(PKCSObjectIdentifiers.md5, "MD5");
        hashMap.put(OIWObjectIdentifiers.idSHA1, "SHA-1");
        hashMap.put(NISTObjectIdentifiers.id_sha224, "SHA-224");
        hashMap.put(NISTObjectIdentifiers.id_sha256, "SHA-256");
        hashMap.put(NISTObjectIdentifiers.id_sha384, "SHA-384");
        hashMap.put(NISTObjectIdentifiers.id_sha512, "SHA-512");
    }
}
