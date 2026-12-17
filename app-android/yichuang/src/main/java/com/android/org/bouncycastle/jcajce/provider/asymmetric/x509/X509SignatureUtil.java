package com.android.org.bouncycastle.jcajce.provider.asymmetric.x509;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.DERNull;
import com.android.org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import com.android.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import com.android.org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import com.android.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import com.android.org.bouncycastle.asn1.x9.X9ObjectIdentifiers;
import com.android.org.bouncycastle.jcajce.util.MessageDigestUtils;
import com.android.org.bouncycastle.jce.provider.BouncyCastleProvider;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class X509SignatureUtil {
    public static final Map algNames;
    public static final DERNull derNull;

    static {
        HashMap hashMap = new HashMap();
        algNames = hashMap;
        hashMap.put(OIWObjectIdentifiers.dsaWithSHA1, "SHA1withDSA");
        hashMap.put(X9ObjectIdentifiers.id_dsa_with_sha1, "SHA1withDSA");
        derNull = DERNull.INSTANCE;
    }

    public static String getDigestAlgName(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        String str = (String) ((HashMap) MessageDigestUtils.digestOidMap).get(aSN1ObjectIdentifier);
        if (str == null) {
            str = aSN1ObjectIdentifier.identifier;
        }
        int indexOf = str.indexOf(45);
        if (indexOf > 0 && !str.startsWith("SHA3")) {
            return str.substring(0, indexOf) + str.substring(indexOf + 1);
        }
        return str;
    }

    public static String getSignatureName(AlgorithmIdentifier algorithmIdentifier) {
        String lookupAlg;
        String lookupAlg2;
        ASN1Encodable aSN1Encodable = algorithmIdentifier.parameters;
        ASN1ObjectIdentifier aSN1ObjectIdentifier = algorithmIdentifier.algorithm;
        if (aSN1Encodable != null) {
            DERNull dERNull = derNull;
            dERNull.getClass();
            if (dERNull != aSN1Encodable && !dERNull.asn1Equals(aSN1Encodable.toASN1Primitive())) {
                if (aSN1ObjectIdentifier.equals((ASN1Primitive) PKCSObjectIdentifiers.id_RSASSA_PSS)) {
                    return getDigestAlgName(RSASSAPSSparams.getInstance(aSN1Encodable).hashAlgorithm.algorithm) + "withRSAandMGF1";
                }
                if (aSN1ObjectIdentifier.equals((ASN1Primitive) X9ObjectIdentifiers.ecdsa_with_SHA2)) {
                    return getDigestAlgName((ASN1ObjectIdentifier) ASN1Sequence.getInstance(aSN1Encodable).getObjectAt(0)) + "withECDSA";
                }
            }
        }
        String str = (String) ((HashMap) algNames).get(aSN1ObjectIdentifier);
        if (str != null) {
            return str;
        }
        Provider provider = Security.getProvider(BouncyCastleProvider.PROVIDER_NAME);
        if (provider == null || (lookupAlg2 = lookupAlg(provider, aSN1ObjectIdentifier)) == null) {
            Provider[] providers = Security.getProviders();
            for (int i = 0; i != providers.length; i++) {
                Provider provider2 = providers[i];
                if (provider != provider2 && (lookupAlg = lookupAlg(provider2, aSN1ObjectIdentifier)) != null) {
                    return lookupAlg;
                }
            }
            return aSN1ObjectIdentifier.identifier;
        }
        return lookupAlg2;
    }

    public static String lookupAlg(Provider provider, ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        String property = provider.getProperty("Alg.Alias.Signature." + aSN1ObjectIdentifier);
        if (property != null) {
            return property;
        }
        String property2 = provider.getProperty("Alg.Alias.Signature.OID." + aSN1ObjectIdentifier);
        if (property2 != null) {
            return property2;
        }
        return null;
    }

    public static void prettyPrintSignature(byte[] bArr, StringBuffer stringBuffer, String str) {
        if (bArr.length > 20) {
            stringBuffer.append("            Signature: ");
            stringBuffer.append(Hex.toHexString(bArr, 0, 20));
            stringBuffer.append(str);
            for (int i = 20; i < bArr.length; i += 20) {
                if (i < bArr.length - 20) {
                    stringBuffer.append("                       ");
                    stringBuffer.append(Hex.toHexString(bArr, i, 20));
                    stringBuffer.append(str);
                } else {
                    stringBuffer.append("                       ");
                    stringBuffer.append(Hex.toHexString(bArr, i, bArr.length - i));
                    stringBuffer.append(str);
                }
            }
            return;
        }
        stringBuffer.append("            Signature: ");
        stringBuffer.append(Hex.toHexString(bArr));
        stringBuffer.append(str);
    }

    public static void setSignatureParameters(Signature signature, ASN1Encodable aSN1Encodable) {
        if (aSN1Encodable != null) {
            DERNull dERNull = derNull;
            dERNull.getClass();
            if (dERNull != aSN1Encodable && !dERNull.asn1Equals(aSN1Encodable.toASN1Primitive())) {
                AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());
                try {
                    algorithmParameters.init(aSN1Encodable.toASN1Primitive().getEncoded());
                    if (signature.getAlgorithm().endsWith("MGF1")) {
                        try {
                            signature.setParameter(algorithmParameters.getParameterSpec(PSSParameterSpec.class));
                        } catch (GeneralSecurityException e) {
                            throw new SignatureException("Exception extracting parameters: " + e.getMessage());
                        }
                    }
                } catch (IOException e2) {
                    throw new SignatureException("IOException decoding parameters: " + e2.getMessage());
                }
            }
        }
    }
}
