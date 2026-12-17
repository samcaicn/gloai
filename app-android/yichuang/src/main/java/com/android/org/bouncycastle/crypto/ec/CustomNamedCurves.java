package com.android.org.bouncycastle.crypto.ec;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.sec.SECObjectIdentifiers;
import com.android.org.bouncycastle.asn1.x9.X9ECParameters;
import com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder;
import com.android.org.bouncycastle.asn1.x9.X9ECPoint;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.WNafUtil;
import com.android.org.bouncycastle.math.ec.custom.sec.SecP192K1Curve;
import com.android.org.bouncycastle.math.ec.custom.sec.SecP192R1Curve;
import com.android.org.bouncycastle.math.ec.custom.sec.SecP224K1Curve;
import com.android.org.bouncycastle.math.ec.custom.sec.SecP224R1Curve;
import com.android.org.bouncycastle.math.ec.custom.sec.SecP256K1Curve;
import com.android.org.bouncycastle.math.ec.custom.sec.SecP256R1Curve;
import com.android.org.bouncycastle.math.ec.custom.sec.SecP384R1Curve;
import com.android.org.bouncycastle.math.ec.custom.sec.SecP521R1Curve;
import com.android.org.bouncycastle.math.ec.endo.GLVTypeBEndomorphism;
import com.android.org.bouncycastle.math.ec.endo.GLVTypeBParameters;
import com.android.org.bouncycastle.math.ec.endo.ScalarSplitParameters;
import com.android.org.bouncycastle.util.Strings;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class CustomNamedCurves {
    public static final Hashtable nameToCurve;
    public static final Hashtable nameToOID;
    public static final Vector names;
    public static final Hashtable oidToCurve;
    public static final Hashtable oidToName;
    public static final AnonymousClass1 secp192k1 = null;
    public static final AnonymousClass1 secp192r1 = null;
    public static final AnonymousClass1 secp224k1 = null;
    public static final AnonymousClass1 secp224r1 = null;
    public static final AnonymousClass1 secp256k1 = null;
    public static final AnonymousClass1 secp256r1 = null;
    public static final AnonymousClass1 secp384r1 = null;
    public static final AnonymousClass1 secp521r1 = null;

    /* renamed from: -$$Nest$smconfigureBasepoint, reason: not valid java name */
    public static X9ECPoint m5$$Nest$smconfigureBasepoint(ECCurve eCCurve, String str) {
        X9ECPoint x9ECPoint = new X9ECPoint(eCCurve, Hex.decodeStrict(str));
        WNafUtil.configureBasepoint(x9ECPoint.getPoint());
        return x9ECPoint;
    }

    static {
        final int i = 0;
        X9ECParametersHolder x9ECParametersHolder = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.crypto.ec.CustomNamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger bigInteger = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                        new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                        GLVTypeBParameters gLVTypeBParameters = new GLVTypeBParameters(bigInteger, new ScalarSplitParameters(new BigInteger[]{new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)}, new BigInteger[]{new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)}, new BigInteger("71169be7330b3038edb025f1d0f9", 16), new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16), 208));
                        SecP192K1Curve secP192K1Curve = new SecP192K1Curve();
                        AnonymousClass1 anonymousClass1 = CustomNamedCurves.secp192k1;
                        ECCurve create = secP192K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP192K1Curve, gLVTypeBParameters)).create();
                        return new X9ECParameters(create, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create, "04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D"), create.getOrder(), create.getCofactor(), null);
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        byte[] decodeStrict = Hex.decodeStrict("3045AE6FC8422F64ED579528D38120EAE12196D5");
                        SecP192R1Curve secP192R1Curve = new SecP192R1Curve();
                        return new X9ECParameters(secP192R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP192R1Curve, "04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811"), secP192R1Curve.getOrder(), secP192R1Curve.getCofactor(), decodeStrict);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger bigInteger2 = new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16);
                        new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16);
                        GLVTypeBParameters gLVTypeBParameters2 = new GLVTypeBParameters(bigInteger2, new ScalarSplitParameters(new BigInteger[]{new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)}, new BigInteger[]{new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)}, new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16), new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16), 240));
                        SecP224K1Curve secP224K1Curve = new SecP224K1Curve();
                        AnonymousClass1 anonymousClass12 = CustomNamedCurves.secp192k1;
                        ECCurve create2 = secP224K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP224K1Curve, gLVTypeBParameters2)).create();
                        return new X9ECParameters(create2, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create2, "04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5"), create2.getOrder(), create2.getCofactor(), null);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        byte[] decodeStrict2 = Hex.decodeStrict("BD71344799D5C7FCDC45B59FA3B9AB8F6A948BC5");
                        SecP224R1Curve secP224R1Curve = new SecP224R1Curve();
                        return new X9ECParameters(secP224R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP224R1Curve, "04B70E0CBD6BB4BF7F321390B94A03C1D356C21122343280D6115C1D21BD376388B5F723FB4C22DFE6CD4375A05A07476444D5819985007E34"), secP224R1Curve.getOrder(), secP224R1Curve.getCofactor(), decodeStrict2);
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger bigInteger3 = new BigInteger("7ae96a2b657c07106e64479eac3434e99cf0497512f58995c1396c28719501ee", 16);
                        new BigInteger("5363ad4cc05c30e0a5261c028812645a122e22ea20816678df02967c1b23bd72", 16);
                        GLVTypeBParameters gLVTypeBParameters3 = new GLVTypeBParameters(bigInteger3, new ScalarSplitParameters(new BigInteger[]{new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16), new BigInteger("-e4437ed6010e88286f547fa90abfe4c3", 16)}, new BigInteger[]{new BigInteger("114ca50f7a8e2f3f657c1108d9d44cfd8", 16), new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16)}, new BigInteger("3086d221a7d46bcde86c90e49284eb153dab", 16), new BigInteger("e4437ed6010e88286f547fa90abfe4c42212", 16), 272));
                        SecP256K1Curve secP256K1Curve = new SecP256K1Curve();
                        AnonymousClass1 anonymousClass13 = CustomNamedCurves.secp192k1;
                        ECCurve create3 = secP256K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP256K1Curve, gLVTypeBParameters3)).create();
                        return new X9ECParameters(create3, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create3, "0479BE667EF9DCBBAC55A06295CE870B07029BFCDB2DCE28D959F2815B16F81798483ADA7726A3C4655DA4FBFC0E1108A8FD17B448A68554199C47D08FFB10D4B8"), create3.getOrder(), create3.getCofactor(), null);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        byte[] decodeStrict3 = Hex.decodeStrict("C49D360886E704936A6678E1139D26B7819F7E90");
                        SecP256R1Curve secP256R1Curve = new SecP256R1Curve();
                        return new X9ECParameters(secP256R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP256R1Curve, "046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5"), secP256R1Curve.getOrder(), secP256R1Curve.getCofactor(), decodeStrict3);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        byte[] decodeStrict4 = Hex.decodeStrict("A335926AA319A27A1D00896A6773A4827ACDAC73");
                        SecP384R1Curve secP384R1Curve = new SecP384R1Curve();
                        return new X9ECParameters(secP384R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP384R1Curve, "04AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB73617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F"), secP384R1Curve.getOrder(), secP384R1Curve.getCofactor(), decodeStrict4);
                    default:
                        byte[] decodeStrict5 = Hex.decodeStrict("D09E8800291CB85396CC6717393284AAA0DA64BA");
                        SecP521R1Curve secP521R1Curve = new SecP521R1Curve();
                        return new X9ECParameters(secP521R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP521R1Curve, "0400C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650"), secP521R1Curve.getOrder(), secP521R1Curve.getCofactor(), decodeStrict5);
                }
            }
        };
        final int i2 = 1;
        X9ECParametersHolder x9ECParametersHolder2 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.crypto.ec.CustomNamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i2) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger bigInteger = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                        new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                        GLVTypeBParameters gLVTypeBParameters = new GLVTypeBParameters(bigInteger, new ScalarSplitParameters(new BigInteger[]{new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)}, new BigInteger[]{new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)}, new BigInteger("71169be7330b3038edb025f1d0f9", 16), new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16), 208));
                        SecP192K1Curve secP192K1Curve = new SecP192K1Curve();
                        AnonymousClass1 anonymousClass1 = CustomNamedCurves.secp192k1;
                        ECCurve create = secP192K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP192K1Curve, gLVTypeBParameters)).create();
                        return new X9ECParameters(create, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create, "04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D"), create.getOrder(), create.getCofactor(), null);
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        byte[] decodeStrict = Hex.decodeStrict("3045AE6FC8422F64ED579528D38120EAE12196D5");
                        SecP192R1Curve secP192R1Curve = new SecP192R1Curve();
                        return new X9ECParameters(secP192R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP192R1Curve, "04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811"), secP192R1Curve.getOrder(), secP192R1Curve.getCofactor(), decodeStrict);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger bigInteger2 = new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16);
                        new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16);
                        GLVTypeBParameters gLVTypeBParameters2 = new GLVTypeBParameters(bigInteger2, new ScalarSplitParameters(new BigInteger[]{new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)}, new BigInteger[]{new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)}, new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16), new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16), 240));
                        SecP224K1Curve secP224K1Curve = new SecP224K1Curve();
                        AnonymousClass1 anonymousClass12 = CustomNamedCurves.secp192k1;
                        ECCurve create2 = secP224K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP224K1Curve, gLVTypeBParameters2)).create();
                        return new X9ECParameters(create2, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create2, "04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5"), create2.getOrder(), create2.getCofactor(), null);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        byte[] decodeStrict2 = Hex.decodeStrict("BD71344799D5C7FCDC45B59FA3B9AB8F6A948BC5");
                        SecP224R1Curve secP224R1Curve = new SecP224R1Curve();
                        return new X9ECParameters(secP224R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP224R1Curve, "04B70E0CBD6BB4BF7F321390B94A03C1D356C21122343280D6115C1D21BD376388B5F723FB4C22DFE6CD4375A05A07476444D5819985007E34"), secP224R1Curve.getOrder(), secP224R1Curve.getCofactor(), decodeStrict2);
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger bigInteger3 = new BigInteger("7ae96a2b657c07106e64479eac3434e99cf0497512f58995c1396c28719501ee", 16);
                        new BigInteger("5363ad4cc05c30e0a5261c028812645a122e22ea20816678df02967c1b23bd72", 16);
                        GLVTypeBParameters gLVTypeBParameters3 = new GLVTypeBParameters(bigInteger3, new ScalarSplitParameters(new BigInteger[]{new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16), new BigInteger("-e4437ed6010e88286f547fa90abfe4c3", 16)}, new BigInteger[]{new BigInteger("114ca50f7a8e2f3f657c1108d9d44cfd8", 16), new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16)}, new BigInteger("3086d221a7d46bcde86c90e49284eb153dab", 16), new BigInteger("e4437ed6010e88286f547fa90abfe4c42212", 16), 272));
                        SecP256K1Curve secP256K1Curve = new SecP256K1Curve();
                        AnonymousClass1 anonymousClass13 = CustomNamedCurves.secp192k1;
                        ECCurve create3 = secP256K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP256K1Curve, gLVTypeBParameters3)).create();
                        return new X9ECParameters(create3, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create3, "0479BE667EF9DCBBAC55A06295CE870B07029BFCDB2DCE28D959F2815B16F81798483ADA7726A3C4655DA4FBFC0E1108A8FD17B448A68554199C47D08FFB10D4B8"), create3.getOrder(), create3.getCofactor(), null);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        byte[] decodeStrict3 = Hex.decodeStrict("C49D360886E704936A6678E1139D26B7819F7E90");
                        SecP256R1Curve secP256R1Curve = new SecP256R1Curve();
                        return new X9ECParameters(secP256R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP256R1Curve, "046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5"), secP256R1Curve.getOrder(), secP256R1Curve.getCofactor(), decodeStrict3);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        byte[] decodeStrict4 = Hex.decodeStrict("A335926AA319A27A1D00896A6773A4827ACDAC73");
                        SecP384R1Curve secP384R1Curve = new SecP384R1Curve();
                        return new X9ECParameters(secP384R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP384R1Curve, "04AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB73617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F"), secP384R1Curve.getOrder(), secP384R1Curve.getCofactor(), decodeStrict4);
                    default:
                        byte[] decodeStrict5 = Hex.decodeStrict("D09E8800291CB85396CC6717393284AAA0DA64BA");
                        SecP521R1Curve secP521R1Curve = new SecP521R1Curve();
                        return new X9ECParameters(secP521R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP521R1Curve, "0400C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650"), secP521R1Curve.getOrder(), secP521R1Curve.getCofactor(), decodeStrict5);
                }
            }
        };
        final int i3 = 2;
        X9ECParametersHolder x9ECParametersHolder3 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.crypto.ec.CustomNamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i3) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger bigInteger = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                        new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                        GLVTypeBParameters gLVTypeBParameters = new GLVTypeBParameters(bigInteger, new ScalarSplitParameters(new BigInteger[]{new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)}, new BigInteger[]{new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)}, new BigInteger("71169be7330b3038edb025f1d0f9", 16), new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16), 208));
                        SecP192K1Curve secP192K1Curve = new SecP192K1Curve();
                        AnonymousClass1 anonymousClass1 = CustomNamedCurves.secp192k1;
                        ECCurve create = secP192K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP192K1Curve, gLVTypeBParameters)).create();
                        return new X9ECParameters(create, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create, "04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D"), create.getOrder(), create.getCofactor(), null);
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        byte[] decodeStrict = Hex.decodeStrict("3045AE6FC8422F64ED579528D38120EAE12196D5");
                        SecP192R1Curve secP192R1Curve = new SecP192R1Curve();
                        return new X9ECParameters(secP192R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP192R1Curve, "04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811"), secP192R1Curve.getOrder(), secP192R1Curve.getCofactor(), decodeStrict);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger bigInteger2 = new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16);
                        new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16);
                        GLVTypeBParameters gLVTypeBParameters2 = new GLVTypeBParameters(bigInteger2, new ScalarSplitParameters(new BigInteger[]{new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)}, new BigInteger[]{new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)}, new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16), new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16), 240));
                        SecP224K1Curve secP224K1Curve = new SecP224K1Curve();
                        AnonymousClass1 anonymousClass12 = CustomNamedCurves.secp192k1;
                        ECCurve create2 = secP224K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP224K1Curve, gLVTypeBParameters2)).create();
                        return new X9ECParameters(create2, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create2, "04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5"), create2.getOrder(), create2.getCofactor(), null);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        byte[] decodeStrict2 = Hex.decodeStrict("BD71344799D5C7FCDC45B59FA3B9AB8F6A948BC5");
                        SecP224R1Curve secP224R1Curve = new SecP224R1Curve();
                        return new X9ECParameters(secP224R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP224R1Curve, "04B70E0CBD6BB4BF7F321390B94A03C1D356C21122343280D6115C1D21BD376388B5F723FB4C22DFE6CD4375A05A07476444D5819985007E34"), secP224R1Curve.getOrder(), secP224R1Curve.getCofactor(), decodeStrict2);
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger bigInteger3 = new BigInteger("7ae96a2b657c07106e64479eac3434e99cf0497512f58995c1396c28719501ee", 16);
                        new BigInteger("5363ad4cc05c30e0a5261c028812645a122e22ea20816678df02967c1b23bd72", 16);
                        GLVTypeBParameters gLVTypeBParameters3 = new GLVTypeBParameters(bigInteger3, new ScalarSplitParameters(new BigInteger[]{new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16), new BigInteger("-e4437ed6010e88286f547fa90abfe4c3", 16)}, new BigInteger[]{new BigInteger("114ca50f7a8e2f3f657c1108d9d44cfd8", 16), new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16)}, new BigInteger("3086d221a7d46bcde86c90e49284eb153dab", 16), new BigInteger("e4437ed6010e88286f547fa90abfe4c42212", 16), 272));
                        SecP256K1Curve secP256K1Curve = new SecP256K1Curve();
                        AnonymousClass1 anonymousClass13 = CustomNamedCurves.secp192k1;
                        ECCurve create3 = secP256K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP256K1Curve, gLVTypeBParameters3)).create();
                        return new X9ECParameters(create3, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create3, "0479BE667EF9DCBBAC55A06295CE870B07029BFCDB2DCE28D959F2815B16F81798483ADA7726A3C4655DA4FBFC0E1108A8FD17B448A68554199C47D08FFB10D4B8"), create3.getOrder(), create3.getCofactor(), null);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        byte[] decodeStrict3 = Hex.decodeStrict("C49D360886E704936A6678E1139D26B7819F7E90");
                        SecP256R1Curve secP256R1Curve = new SecP256R1Curve();
                        return new X9ECParameters(secP256R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP256R1Curve, "046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5"), secP256R1Curve.getOrder(), secP256R1Curve.getCofactor(), decodeStrict3);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        byte[] decodeStrict4 = Hex.decodeStrict("A335926AA319A27A1D00896A6773A4827ACDAC73");
                        SecP384R1Curve secP384R1Curve = new SecP384R1Curve();
                        return new X9ECParameters(secP384R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP384R1Curve, "04AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB73617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F"), secP384R1Curve.getOrder(), secP384R1Curve.getCofactor(), decodeStrict4);
                    default:
                        byte[] decodeStrict5 = Hex.decodeStrict("D09E8800291CB85396CC6717393284AAA0DA64BA");
                        SecP521R1Curve secP521R1Curve = new SecP521R1Curve();
                        return new X9ECParameters(secP521R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP521R1Curve, "0400C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650"), secP521R1Curve.getOrder(), secP521R1Curve.getCofactor(), decodeStrict5);
                }
            }
        };
        final int i4 = 3;
        X9ECParametersHolder x9ECParametersHolder4 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.crypto.ec.CustomNamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i4) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger bigInteger = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                        new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                        GLVTypeBParameters gLVTypeBParameters = new GLVTypeBParameters(bigInteger, new ScalarSplitParameters(new BigInteger[]{new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)}, new BigInteger[]{new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)}, new BigInteger("71169be7330b3038edb025f1d0f9", 16), new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16), 208));
                        SecP192K1Curve secP192K1Curve = new SecP192K1Curve();
                        AnonymousClass1 anonymousClass1 = CustomNamedCurves.secp192k1;
                        ECCurve create = secP192K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP192K1Curve, gLVTypeBParameters)).create();
                        return new X9ECParameters(create, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create, "04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D"), create.getOrder(), create.getCofactor(), null);
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        byte[] decodeStrict = Hex.decodeStrict("3045AE6FC8422F64ED579528D38120EAE12196D5");
                        SecP192R1Curve secP192R1Curve = new SecP192R1Curve();
                        return new X9ECParameters(secP192R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP192R1Curve, "04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811"), secP192R1Curve.getOrder(), secP192R1Curve.getCofactor(), decodeStrict);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger bigInteger2 = new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16);
                        new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16);
                        GLVTypeBParameters gLVTypeBParameters2 = new GLVTypeBParameters(bigInteger2, new ScalarSplitParameters(new BigInteger[]{new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)}, new BigInteger[]{new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)}, new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16), new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16), 240));
                        SecP224K1Curve secP224K1Curve = new SecP224K1Curve();
                        AnonymousClass1 anonymousClass12 = CustomNamedCurves.secp192k1;
                        ECCurve create2 = secP224K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP224K1Curve, gLVTypeBParameters2)).create();
                        return new X9ECParameters(create2, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create2, "04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5"), create2.getOrder(), create2.getCofactor(), null);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        byte[] decodeStrict2 = Hex.decodeStrict("BD71344799D5C7FCDC45B59FA3B9AB8F6A948BC5");
                        SecP224R1Curve secP224R1Curve = new SecP224R1Curve();
                        return new X9ECParameters(secP224R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP224R1Curve, "04B70E0CBD6BB4BF7F321390B94A03C1D356C21122343280D6115C1D21BD376388B5F723FB4C22DFE6CD4375A05A07476444D5819985007E34"), secP224R1Curve.getOrder(), secP224R1Curve.getCofactor(), decodeStrict2);
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger bigInteger3 = new BigInteger("7ae96a2b657c07106e64479eac3434e99cf0497512f58995c1396c28719501ee", 16);
                        new BigInteger("5363ad4cc05c30e0a5261c028812645a122e22ea20816678df02967c1b23bd72", 16);
                        GLVTypeBParameters gLVTypeBParameters3 = new GLVTypeBParameters(bigInteger3, new ScalarSplitParameters(new BigInteger[]{new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16), new BigInteger("-e4437ed6010e88286f547fa90abfe4c3", 16)}, new BigInteger[]{new BigInteger("114ca50f7a8e2f3f657c1108d9d44cfd8", 16), new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16)}, new BigInteger("3086d221a7d46bcde86c90e49284eb153dab", 16), new BigInteger("e4437ed6010e88286f547fa90abfe4c42212", 16), 272));
                        SecP256K1Curve secP256K1Curve = new SecP256K1Curve();
                        AnonymousClass1 anonymousClass13 = CustomNamedCurves.secp192k1;
                        ECCurve create3 = secP256K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP256K1Curve, gLVTypeBParameters3)).create();
                        return new X9ECParameters(create3, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create3, "0479BE667EF9DCBBAC55A06295CE870B07029BFCDB2DCE28D959F2815B16F81798483ADA7726A3C4655DA4FBFC0E1108A8FD17B448A68554199C47D08FFB10D4B8"), create3.getOrder(), create3.getCofactor(), null);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        byte[] decodeStrict3 = Hex.decodeStrict("C49D360886E704936A6678E1139D26B7819F7E90");
                        SecP256R1Curve secP256R1Curve = new SecP256R1Curve();
                        return new X9ECParameters(secP256R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP256R1Curve, "046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5"), secP256R1Curve.getOrder(), secP256R1Curve.getCofactor(), decodeStrict3);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        byte[] decodeStrict4 = Hex.decodeStrict("A335926AA319A27A1D00896A6773A4827ACDAC73");
                        SecP384R1Curve secP384R1Curve = new SecP384R1Curve();
                        return new X9ECParameters(secP384R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP384R1Curve, "04AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB73617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F"), secP384R1Curve.getOrder(), secP384R1Curve.getCofactor(), decodeStrict4);
                    default:
                        byte[] decodeStrict5 = Hex.decodeStrict("D09E8800291CB85396CC6717393284AAA0DA64BA");
                        SecP521R1Curve secP521R1Curve = new SecP521R1Curve();
                        return new X9ECParameters(secP521R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP521R1Curve, "0400C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650"), secP521R1Curve.getOrder(), secP521R1Curve.getCofactor(), decodeStrict5);
                }
            }
        };
        final int i5 = 4;
        X9ECParametersHolder x9ECParametersHolder5 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.crypto.ec.CustomNamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i5) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger bigInteger = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                        new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                        GLVTypeBParameters gLVTypeBParameters = new GLVTypeBParameters(bigInteger, new ScalarSplitParameters(new BigInteger[]{new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)}, new BigInteger[]{new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)}, new BigInteger("71169be7330b3038edb025f1d0f9", 16), new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16), 208));
                        SecP192K1Curve secP192K1Curve = new SecP192K1Curve();
                        AnonymousClass1 anonymousClass1 = CustomNamedCurves.secp192k1;
                        ECCurve create = secP192K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP192K1Curve, gLVTypeBParameters)).create();
                        return new X9ECParameters(create, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create, "04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D"), create.getOrder(), create.getCofactor(), null);
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        byte[] decodeStrict = Hex.decodeStrict("3045AE6FC8422F64ED579528D38120EAE12196D5");
                        SecP192R1Curve secP192R1Curve = new SecP192R1Curve();
                        return new X9ECParameters(secP192R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP192R1Curve, "04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811"), secP192R1Curve.getOrder(), secP192R1Curve.getCofactor(), decodeStrict);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger bigInteger2 = new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16);
                        new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16);
                        GLVTypeBParameters gLVTypeBParameters2 = new GLVTypeBParameters(bigInteger2, new ScalarSplitParameters(new BigInteger[]{new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)}, new BigInteger[]{new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)}, new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16), new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16), 240));
                        SecP224K1Curve secP224K1Curve = new SecP224K1Curve();
                        AnonymousClass1 anonymousClass12 = CustomNamedCurves.secp192k1;
                        ECCurve create2 = secP224K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP224K1Curve, gLVTypeBParameters2)).create();
                        return new X9ECParameters(create2, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create2, "04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5"), create2.getOrder(), create2.getCofactor(), null);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        byte[] decodeStrict2 = Hex.decodeStrict("BD71344799D5C7FCDC45B59FA3B9AB8F6A948BC5");
                        SecP224R1Curve secP224R1Curve = new SecP224R1Curve();
                        return new X9ECParameters(secP224R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP224R1Curve, "04B70E0CBD6BB4BF7F321390B94A03C1D356C21122343280D6115C1D21BD376388B5F723FB4C22DFE6CD4375A05A07476444D5819985007E34"), secP224R1Curve.getOrder(), secP224R1Curve.getCofactor(), decodeStrict2);
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger bigInteger3 = new BigInteger("7ae96a2b657c07106e64479eac3434e99cf0497512f58995c1396c28719501ee", 16);
                        new BigInteger("5363ad4cc05c30e0a5261c028812645a122e22ea20816678df02967c1b23bd72", 16);
                        GLVTypeBParameters gLVTypeBParameters3 = new GLVTypeBParameters(bigInteger3, new ScalarSplitParameters(new BigInteger[]{new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16), new BigInteger("-e4437ed6010e88286f547fa90abfe4c3", 16)}, new BigInteger[]{new BigInteger("114ca50f7a8e2f3f657c1108d9d44cfd8", 16), new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16)}, new BigInteger("3086d221a7d46bcde86c90e49284eb153dab", 16), new BigInteger("e4437ed6010e88286f547fa90abfe4c42212", 16), 272));
                        SecP256K1Curve secP256K1Curve = new SecP256K1Curve();
                        AnonymousClass1 anonymousClass13 = CustomNamedCurves.secp192k1;
                        ECCurve create3 = secP256K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP256K1Curve, gLVTypeBParameters3)).create();
                        return new X9ECParameters(create3, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create3, "0479BE667EF9DCBBAC55A06295CE870B07029BFCDB2DCE28D959F2815B16F81798483ADA7726A3C4655DA4FBFC0E1108A8FD17B448A68554199C47D08FFB10D4B8"), create3.getOrder(), create3.getCofactor(), null);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        byte[] decodeStrict3 = Hex.decodeStrict("C49D360886E704936A6678E1139D26B7819F7E90");
                        SecP256R1Curve secP256R1Curve = new SecP256R1Curve();
                        return new X9ECParameters(secP256R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP256R1Curve, "046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5"), secP256R1Curve.getOrder(), secP256R1Curve.getCofactor(), decodeStrict3);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        byte[] decodeStrict4 = Hex.decodeStrict("A335926AA319A27A1D00896A6773A4827ACDAC73");
                        SecP384R1Curve secP384R1Curve = new SecP384R1Curve();
                        return new X9ECParameters(secP384R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP384R1Curve, "04AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB73617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F"), secP384R1Curve.getOrder(), secP384R1Curve.getCofactor(), decodeStrict4);
                    default:
                        byte[] decodeStrict5 = Hex.decodeStrict("D09E8800291CB85396CC6717393284AAA0DA64BA");
                        SecP521R1Curve secP521R1Curve = new SecP521R1Curve();
                        return new X9ECParameters(secP521R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP521R1Curve, "0400C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650"), secP521R1Curve.getOrder(), secP521R1Curve.getCofactor(), decodeStrict5);
                }
            }
        };
        final int i6 = 5;
        X9ECParametersHolder x9ECParametersHolder6 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.crypto.ec.CustomNamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i6) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger bigInteger = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                        new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                        GLVTypeBParameters gLVTypeBParameters = new GLVTypeBParameters(bigInteger, new ScalarSplitParameters(new BigInteger[]{new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)}, new BigInteger[]{new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)}, new BigInteger("71169be7330b3038edb025f1d0f9", 16), new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16), 208));
                        SecP192K1Curve secP192K1Curve = new SecP192K1Curve();
                        AnonymousClass1 anonymousClass1 = CustomNamedCurves.secp192k1;
                        ECCurve create = secP192K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP192K1Curve, gLVTypeBParameters)).create();
                        return new X9ECParameters(create, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create, "04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D"), create.getOrder(), create.getCofactor(), null);
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        byte[] decodeStrict = Hex.decodeStrict("3045AE6FC8422F64ED579528D38120EAE12196D5");
                        SecP192R1Curve secP192R1Curve = new SecP192R1Curve();
                        return new X9ECParameters(secP192R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP192R1Curve, "04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811"), secP192R1Curve.getOrder(), secP192R1Curve.getCofactor(), decodeStrict);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger bigInteger2 = new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16);
                        new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16);
                        GLVTypeBParameters gLVTypeBParameters2 = new GLVTypeBParameters(bigInteger2, new ScalarSplitParameters(new BigInteger[]{new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)}, new BigInteger[]{new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)}, new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16), new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16), 240));
                        SecP224K1Curve secP224K1Curve = new SecP224K1Curve();
                        AnonymousClass1 anonymousClass12 = CustomNamedCurves.secp192k1;
                        ECCurve create2 = secP224K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP224K1Curve, gLVTypeBParameters2)).create();
                        return new X9ECParameters(create2, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create2, "04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5"), create2.getOrder(), create2.getCofactor(), null);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        byte[] decodeStrict2 = Hex.decodeStrict("BD71344799D5C7FCDC45B59FA3B9AB8F6A948BC5");
                        SecP224R1Curve secP224R1Curve = new SecP224R1Curve();
                        return new X9ECParameters(secP224R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP224R1Curve, "04B70E0CBD6BB4BF7F321390B94A03C1D356C21122343280D6115C1D21BD376388B5F723FB4C22DFE6CD4375A05A07476444D5819985007E34"), secP224R1Curve.getOrder(), secP224R1Curve.getCofactor(), decodeStrict2);
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger bigInteger3 = new BigInteger("7ae96a2b657c07106e64479eac3434e99cf0497512f58995c1396c28719501ee", 16);
                        new BigInteger("5363ad4cc05c30e0a5261c028812645a122e22ea20816678df02967c1b23bd72", 16);
                        GLVTypeBParameters gLVTypeBParameters3 = new GLVTypeBParameters(bigInteger3, new ScalarSplitParameters(new BigInteger[]{new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16), new BigInteger("-e4437ed6010e88286f547fa90abfe4c3", 16)}, new BigInteger[]{new BigInteger("114ca50f7a8e2f3f657c1108d9d44cfd8", 16), new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16)}, new BigInteger("3086d221a7d46bcde86c90e49284eb153dab", 16), new BigInteger("e4437ed6010e88286f547fa90abfe4c42212", 16), 272));
                        SecP256K1Curve secP256K1Curve = new SecP256K1Curve();
                        AnonymousClass1 anonymousClass13 = CustomNamedCurves.secp192k1;
                        ECCurve create3 = secP256K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP256K1Curve, gLVTypeBParameters3)).create();
                        return new X9ECParameters(create3, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create3, "0479BE667EF9DCBBAC55A06295CE870B07029BFCDB2DCE28D959F2815B16F81798483ADA7726A3C4655DA4FBFC0E1108A8FD17B448A68554199C47D08FFB10D4B8"), create3.getOrder(), create3.getCofactor(), null);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        byte[] decodeStrict3 = Hex.decodeStrict("C49D360886E704936A6678E1139D26B7819F7E90");
                        SecP256R1Curve secP256R1Curve = new SecP256R1Curve();
                        return new X9ECParameters(secP256R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP256R1Curve, "046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5"), secP256R1Curve.getOrder(), secP256R1Curve.getCofactor(), decodeStrict3);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        byte[] decodeStrict4 = Hex.decodeStrict("A335926AA319A27A1D00896A6773A4827ACDAC73");
                        SecP384R1Curve secP384R1Curve = new SecP384R1Curve();
                        return new X9ECParameters(secP384R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP384R1Curve, "04AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB73617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F"), secP384R1Curve.getOrder(), secP384R1Curve.getCofactor(), decodeStrict4);
                    default:
                        byte[] decodeStrict5 = Hex.decodeStrict("D09E8800291CB85396CC6717393284AAA0DA64BA");
                        SecP521R1Curve secP521R1Curve = new SecP521R1Curve();
                        return new X9ECParameters(secP521R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP521R1Curve, "0400C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650"), secP521R1Curve.getOrder(), secP521R1Curve.getCofactor(), decodeStrict5);
                }
            }
        };
        final int i7 = 6;
        X9ECParametersHolder x9ECParametersHolder7 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.crypto.ec.CustomNamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i7) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger bigInteger = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                        new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                        GLVTypeBParameters gLVTypeBParameters = new GLVTypeBParameters(bigInteger, new ScalarSplitParameters(new BigInteger[]{new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)}, new BigInteger[]{new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)}, new BigInteger("71169be7330b3038edb025f1d0f9", 16), new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16), 208));
                        SecP192K1Curve secP192K1Curve = new SecP192K1Curve();
                        AnonymousClass1 anonymousClass1 = CustomNamedCurves.secp192k1;
                        ECCurve create = secP192K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP192K1Curve, gLVTypeBParameters)).create();
                        return new X9ECParameters(create, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create, "04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D"), create.getOrder(), create.getCofactor(), null);
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        byte[] decodeStrict = Hex.decodeStrict("3045AE6FC8422F64ED579528D38120EAE12196D5");
                        SecP192R1Curve secP192R1Curve = new SecP192R1Curve();
                        return new X9ECParameters(secP192R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP192R1Curve, "04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811"), secP192R1Curve.getOrder(), secP192R1Curve.getCofactor(), decodeStrict);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger bigInteger2 = new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16);
                        new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16);
                        GLVTypeBParameters gLVTypeBParameters2 = new GLVTypeBParameters(bigInteger2, new ScalarSplitParameters(new BigInteger[]{new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)}, new BigInteger[]{new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)}, new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16), new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16), 240));
                        SecP224K1Curve secP224K1Curve = new SecP224K1Curve();
                        AnonymousClass1 anonymousClass12 = CustomNamedCurves.secp192k1;
                        ECCurve create2 = secP224K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP224K1Curve, gLVTypeBParameters2)).create();
                        return new X9ECParameters(create2, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create2, "04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5"), create2.getOrder(), create2.getCofactor(), null);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        byte[] decodeStrict2 = Hex.decodeStrict("BD71344799D5C7FCDC45B59FA3B9AB8F6A948BC5");
                        SecP224R1Curve secP224R1Curve = new SecP224R1Curve();
                        return new X9ECParameters(secP224R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP224R1Curve, "04B70E0CBD6BB4BF7F321390B94A03C1D356C21122343280D6115C1D21BD376388B5F723FB4C22DFE6CD4375A05A07476444D5819985007E34"), secP224R1Curve.getOrder(), secP224R1Curve.getCofactor(), decodeStrict2);
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger bigInteger3 = new BigInteger("7ae96a2b657c07106e64479eac3434e99cf0497512f58995c1396c28719501ee", 16);
                        new BigInteger("5363ad4cc05c30e0a5261c028812645a122e22ea20816678df02967c1b23bd72", 16);
                        GLVTypeBParameters gLVTypeBParameters3 = new GLVTypeBParameters(bigInteger3, new ScalarSplitParameters(new BigInteger[]{new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16), new BigInteger("-e4437ed6010e88286f547fa90abfe4c3", 16)}, new BigInteger[]{new BigInteger("114ca50f7a8e2f3f657c1108d9d44cfd8", 16), new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16)}, new BigInteger("3086d221a7d46bcde86c90e49284eb153dab", 16), new BigInteger("e4437ed6010e88286f547fa90abfe4c42212", 16), 272));
                        SecP256K1Curve secP256K1Curve = new SecP256K1Curve();
                        AnonymousClass1 anonymousClass13 = CustomNamedCurves.secp192k1;
                        ECCurve create3 = secP256K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP256K1Curve, gLVTypeBParameters3)).create();
                        return new X9ECParameters(create3, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create3, "0479BE667EF9DCBBAC55A06295CE870B07029BFCDB2DCE28D959F2815B16F81798483ADA7726A3C4655DA4FBFC0E1108A8FD17B448A68554199C47D08FFB10D4B8"), create3.getOrder(), create3.getCofactor(), null);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        byte[] decodeStrict3 = Hex.decodeStrict("C49D360886E704936A6678E1139D26B7819F7E90");
                        SecP256R1Curve secP256R1Curve = new SecP256R1Curve();
                        return new X9ECParameters(secP256R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP256R1Curve, "046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5"), secP256R1Curve.getOrder(), secP256R1Curve.getCofactor(), decodeStrict3);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        byte[] decodeStrict4 = Hex.decodeStrict("A335926AA319A27A1D00896A6773A4827ACDAC73");
                        SecP384R1Curve secP384R1Curve = new SecP384R1Curve();
                        return new X9ECParameters(secP384R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP384R1Curve, "04AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB73617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F"), secP384R1Curve.getOrder(), secP384R1Curve.getCofactor(), decodeStrict4);
                    default:
                        byte[] decodeStrict5 = Hex.decodeStrict("D09E8800291CB85396CC6717393284AAA0DA64BA");
                        SecP521R1Curve secP521R1Curve = new SecP521R1Curve();
                        return new X9ECParameters(secP521R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP521R1Curve, "0400C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650"), secP521R1Curve.getOrder(), secP521R1Curve.getCofactor(), decodeStrict5);
                }
            }
        };
        final int i8 = 7;
        X9ECParametersHolder x9ECParametersHolder8 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.crypto.ec.CustomNamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i8) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger bigInteger = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                        new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                        GLVTypeBParameters gLVTypeBParameters = new GLVTypeBParameters(bigInteger, new ScalarSplitParameters(new BigInteger[]{new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)}, new BigInteger[]{new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)}, new BigInteger("71169be7330b3038edb025f1d0f9", 16), new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16), 208));
                        SecP192K1Curve secP192K1Curve = new SecP192K1Curve();
                        AnonymousClass1 anonymousClass1 = CustomNamedCurves.secp192k1;
                        ECCurve create = secP192K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP192K1Curve, gLVTypeBParameters)).create();
                        return new X9ECParameters(create, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create, "04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D"), create.getOrder(), create.getCofactor(), null);
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        byte[] decodeStrict = Hex.decodeStrict("3045AE6FC8422F64ED579528D38120EAE12196D5");
                        SecP192R1Curve secP192R1Curve = new SecP192R1Curve();
                        return new X9ECParameters(secP192R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP192R1Curve, "04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811"), secP192R1Curve.getOrder(), secP192R1Curve.getCofactor(), decodeStrict);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger bigInteger2 = new BigInteger("fe0e87005b4e83761908c5131d552a850b3f58b749c37cf5b84d6768", 16);
                        new BigInteger("60dcd2104c4cbc0be6eeefc2bdd610739ec34e317f9b33046c9e4788", 16);
                        GLVTypeBParameters gLVTypeBParameters2 = new GLVTypeBParameters(bigInteger2, new ScalarSplitParameters(new BigInteger[]{new BigInteger("6b8cf07d4ca75c88957d9d670591", 16), new BigInteger("-b8adf1378a6eb73409fa6c9c637d", 16)}, new BigInteger[]{new BigInteger("1243ae1b4d71613bc9f780a03690e", 16), new BigInteger("6b8cf07d4ca75c88957d9d670591", 16)}, new BigInteger("6b8cf07d4ca75c88957d9d67059037a4", 16), new BigInteger("b8adf1378a6eb73409fa6c9c637ba7f5", 16), 240));
                        SecP224K1Curve secP224K1Curve = new SecP224K1Curve();
                        AnonymousClass1 anonymousClass12 = CustomNamedCurves.secp192k1;
                        ECCurve create2 = secP224K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP224K1Curve, gLVTypeBParameters2)).create();
                        return new X9ECParameters(create2, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create2, "04A1455B334DF099DF30FC28A169A467E9E47075A90F7E650EB6B7A45C7E089FED7FBA344282CAFBD6F7E319F7C0B0BD59E2CA4BDB556D61A5"), create2.getOrder(), create2.getCofactor(), null);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        byte[] decodeStrict2 = Hex.decodeStrict("BD71344799D5C7FCDC45B59FA3B9AB8F6A948BC5");
                        SecP224R1Curve secP224R1Curve = new SecP224R1Curve();
                        return new X9ECParameters(secP224R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP224R1Curve, "04B70E0CBD6BB4BF7F321390B94A03C1D356C21122343280D6115C1D21BD376388B5F723FB4C22DFE6CD4375A05A07476444D5819985007E34"), secP224R1Curve.getOrder(), secP224R1Curve.getCofactor(), decodeStrict2);
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger bigInteger3 = new BigInteger("7ae96a2b657c07106e64479eac3434e99cf0497512f58995c1396c28719501ee", 16);
                        new BigInteger("5363ad4cc05c30e0a5261c028812645a122e22ea20816678df02967c1b23bd72", 16);
                        GLVTypeBParameters gLVTypeBParameters3 = new GLVTypeBParameters(bigInteger3, new ScalarSplitParameters(new BigInteger[]{new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16), new BigInteger("-e4437ed6010e88286f547fa90abfe4c3", 16)}, new BigInteger[]{new BigInteger("114ca50f7a8e2f3f657c1108d9d44cfd8", 16), new BigInteger("3086d221a7d46bcde86c90e49284eb15", 16)}, new BigInteger("3086d221a7d46bcde86c90e49284eb153dab", 16), new BigInteger("e4437ed6010e88286f547fa90abfe4c42212", 16), 272));
                        SecP256K1Curve secP256K1Curve = new SecP256K1Curve();
                        AnonymousClass1 anonymousClass13 = CustomNamedCurves.secp192k1;
                        ECCurve create3 = secP256K1Curve.configure().setEndomorphism(new GLVTypeBEndomorphism(secP256K1Curve, gLVTypeBParameters3)).create();
                        return new X9ECParameters(create3, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(create3, "0479BE667EF9DCBBAC55A06295CE870B07029BFCDB2DCE28D959F2815B16F81798483ADA7726A3C4655DA4FBFC0E1108A8FD17B448A68554199C47D08FFB10D4B8"), create3.getOrder(), create3.getCofactor(), null);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        byte[] decodeStrict3 = Hex.decodeStrict("C49D360886E704936A6678E1139D26B7819F7E90");
                        SecP256R1Curve secP256R1Curve = new SecP256R1Curve();
                        return new X9ECParameters(secP256R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP256R1Curve, "046B17D1F2E12C4247F8BCE6E563A440F277037D812DEB33A0F4A13945D898C2964FE342E2FE1A7F9B8EE7EB4A7C0F9E162BCE33576B315ECECBB6406837BF51F5"), secP256R1Curve.getOrder(), secP256R1Curve.getCofactor(), decodeStrict3);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        byte[] decodeStrict4 = Hex.decodeStrict("A335926AA319A27A1D00896A6773A4827ACDAC73");
                        SecP384R1Curve secP384R1Curve = new SecP384R1Curve();
                        return new X9ECParameters(secP384R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP384R1Curve, "04AA87CA22BE8B05378EB1C71EF320AD746E1D3B628BA79B9859F741E082542A385502F25DBF55296C3A545E3872760AB73617DE4A96262C6F5D9E98BF9292DC29F8F41DBD289A147CE9DA3113B5F0B8C00A60B1CE1D7E819D7A431D7C90EA0E5F"), secP384R1Curve.getOrder(), secP384R1Curve.getCofactor(), decodeStrict4);
                    default:
                        byte[] decodeStrict5 = Hex.decodeStrict("D09E8800291CB85396CC6717393284AAA0DA64BA");
                        SecP521R1Curve secP521R1Curve = new SecP521R1Curve();
                        return new X9ECParameters(secP521R1Curve, CustomNamedCurves.m5$$Nest$smconfigureBasepoint(secP521R1Curve, "0400C6858E06B70404E9CD9E3ECB662395B4429C648139053FB521F828AF606B4D3DBAA14B5E77EFE75928FE1DC127A2FFA8DE3348B3C1856A429BF97E7E31C2E5BD66011839296A789A3BC0045C8A5FB42C7D1BD998F54449579B446817AFBD17273E662C97EE72995EF42640C550B9013FAD0761353C7086A272C24088BE94769FD16650"), secP521R1Curve.getOrder(), secP521R1Curve.getCofactor(), decodeStrict5);
                }
            }
        };
        nameToCurve = new Hashtable();
        nameToOID = new Hashtable();
        oidToCurve = new Hashtable();
        oidToName = new Hashtable();
        names = new Vector();
        defineCurveWithOID("secp192k1", SECObjectIdentifiers.secp192k1, x9ECParametersHolder);
        ASN1ObjectIdentifier aSN1ObjectIdentifier = SECObjectIdentifiers.secp192r1;
        defineCurveWithOID("secp192r1", aSN1ObjectIdentifier, x9ECParametersHolder2);
        defineCurveWithOID("secp224k1", SECObjectIdentifiers.secp224k1, x9ECParametersHolder3);
        ASN1ObjectIdentifier aSN1ObjectIdentifier2 = SECObjectIdentifiers.secp224r1;
        defineCurveWithOID("secp224r1", aSN1ObjectIdentifier2, x9ECParametersHolder4);
        defineCurveWithOID("secp256k1", SECObjectIdentifiers.secp256k1, x9ECParametersHolder5);
        ASN1ObjectIdentifier aSN1ObjectIdentifier3 = SECObjectIdentifiers.secp256r1;
        defineCurveWithOID("secp256r1", aSN1ObjectIdentifier3, x9ECParametersHolder6);
        ASN1ObjectIdentifier aSN1ObjectIdentifier4 = SECObjectIdentifiers.secp384r1;
        defineCurveWithOID("secp384r1", aSN1ObjectIdentifier4, x9ECParametersHolder7);
        ASN1ObjectIdentifier aSN1ObjectIdentifier5 = SECObjectIdentifiers.secp521r1;
        defineCurveWithOID("secp521r1", aSN1ObjectIdentifier5, x9ECParametersHolder8);
        defineCurveAlias(aSN1ObjectIdentifier, "P-192");
        defineCurveAlias(aSN1ObjectIdentifier2, "P-224");
        defineCurveAlias(aSN1ObjectIdentifier3, "P-256");
        defineCurveAlias(aSN1ObjectIdentifier4, "P-384");
        defineCurveAlias(aSN1ObjectIdentifier5, "P-521");
    }

    public static void defineCurveAlias(ASN1ObjectIdentifier aSN1ObjectIdentifier, String str) {
        Object obj = oidToCurve.get(aSN1ObjectIdentifier);
        if (obj != null) {
            String lowerCase = Strings.toLowerCase(str);
            nameToOID.put(lowerCase, aSN1ObjectIdentifier);
            nameToCurve.put(lowerCase, obj);
            return;
        }
        throw new IllegalStateException();
    }

    public static void defineCurveWithOID(String str, ASN1ObjectIdentifier aSN1ObjectIdentifier, X9ECParametersHolder x9ECParametersHolder) {
        names.addElement(str);
        oidToName.put(aSN1ObjectIdentifier, str);
        oidToCurve.put(aSN1ObjectIdentifier, x9ECParametersHolder);
        String lowerCase = Strings.toLowerCase(str);
        nameToOID.put(lowerCase, aSN1ObjectIdentifier);
        nameToCurve.put(lowerCase, x9ECParametersHolder);
    }

    public static X9ECParameters getByName(String str) {
        X9ECParametersHolder x9ECParametersHolder = (X9ECParametersHolder) nameToCurve.get(Strings.toLowerCase(str));
        if (x9ECParametersHolder == null) {
            return null;
        }
        return x9ECParametersHolder.getParameters();
    }

    public static X9ECParameters getByOID(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        X9ECParametersHolder x9ECParametersHolder = (X9ECParametersHolder) oidToCurve.get(aSN1ObjectIdentifier);
        if (x9ECParametersHolder == null) {
            return null;
        }
        return x9ECParametersHolder.getParameters();
    }

    public static String getName(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return (String) oidToName.get(aSN1ObjectIdentifier);
    }

    public static Enumeration getNames() {
        return names.elements();
    }

    public static ASN1ObjectIdentifier getOID(String str) {
        return (ASN1ObjectIdentifier) nameToOID.get(Strings.toLowerCase(str));
    }
}
