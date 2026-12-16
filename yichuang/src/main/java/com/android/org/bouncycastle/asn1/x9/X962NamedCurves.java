package com.android.org.bouncycastle.asn1.x9;

import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.math.ec.WNafUtil;
import com.android.org.bouncycastle.util.Strings;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.math.BigInteger;
import java.util.Enumeration;
import java.util.Hashtable;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public class X962NamedCurves {
    public static final AnonymousClass1 c2pnb163v1 = null;
    public static final AnonymousClass1 c2pnb163v2 = null;
    public static final AnonymousClass1 c2pnb163v3 = null;
    public static final AnonymousClass1 c2pnb176w1 = null;
    public static final AnonymousClass1 c2pnb208w1 = null;
    public static final AnonymousClass1 c2pnb272w1 = null;
    public static final AnonymousClass1 c2pnb304w1 = null;
    public static final AnonymousClass1 c2pnb368w1 = null;
    public static final AnonymousClass1 c2tnb191v1 = null;
    public static final AnonymousClass1 c2tnb191v2 = null;
    public static final AnonymousClass1 c2tnb191v3 = null;
    public static final AnonymousClass1 c2tnb239v1 = null;
    public static final AnonymousClass1 c2tnb239v2 = null;
    public static final AnonymousClass1 c2tnb239v3 = null;
    public static final AnonymousClass1 c2tnb359v1 = null;
    public static final AnonymousClass1 c2tnb431r1 = null;
    public static final Hashtable curves;
    public static final Hashtable names;
    public static final Hashtable objIds;
    public static final AnonymousClass1 prime192v1 = null;
    public static final AnonymousClass1 prime192v2 = null;
    public static final AnonymousClass1 prime192v3 = null;
    public static final AnonymousClass1 prime239v1 = null;
    public static final AnonymousClass1 prime239v2 = null;
    public static final AnonymousClass1 prime239v3 = null;
    public static final AnonymousClass1 prime256v1 = null;

    /* renamed from: -$$Nest$smconfigureBasepoint, reason: not valid java name */
    public static X9ECPoint m3$$Nest$smconfigureBasepoint(ECCurve eCCurve, String str) {
        X9ECPoint x9ECPoint = new X9ECPoint(eCCurve, Hex.decodeStrict(str));
        WNafUtil.configureBasepoint(x9ECPoint.getPoint());
        return x9ECPoint;
    }

    /* renamed from: -$$Nest$smfromHex, reason: not valid java name */
    public static BigInteger m4$$Nest$smfromHex(String str) {
        return new BigInteger(1, Hex.decodeStrict(str));
    }

    static {
        final int i = 0;
        X9ECParametersHolder x9ECParametersHolder = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i2 = 15;
        X9ECParametersHolder x9ECParametersHolder2 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i2) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i3 = 16;
        X9ECParametersHolder x9ECParametersHolder3 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i3) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i4 = 17;
        X9ECParametersHolder x9ECParametersHolder4 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i4) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i5 = 18;
        X9ECParametersHolder x9ECParametersHolder5 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i5) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i6 = 19;
        X9ECParametersHolder x9ECParametersHolder6 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i6) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i7 = 20;
        X9ECParametersHolder x9ECParametersHolder7 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i7) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i8 = 21;
        X9ECParametersHolder x9ECParametersHolder8 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i8) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i9 = 22;
        X9ECParametersHolder x9ECParametersHolder9 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i9) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i10 = 1;
        X9ECParametersHolder x9ECParametersHolder10 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i10) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i11 = 2;
        X9ECParametersHolder x9ECParametersHolder11 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i11) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i12 = 3;
        X9ECParametersHolder x9ECParametersHolder12 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i12) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i13 = 4;
        X9ECParametersHolder x9ECParametersHolder13 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i13) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i14 = 5;
        X9ECParametersHolder x9ECParametersHolder14 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i14) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i15 = 6;
        X9ECParametersHolder x9ECParametersHolder15 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i15) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i16 = 7;
        X9ECParametersHolder x9ECParametersHolder16 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i16) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i17 = 8;
        X9ECParametersHolder x9ECParametersHolder17 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i17) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i18 = 9;
        X9ECParametersHolder x9ECParametersHolder18 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i18) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i19 = 10;
        X9ECParametersHolder x9ECParametersHolder19 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i19) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i20 = 11;
        X9ECParametersHolder x9ECParametersHolder20 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i20) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i21 = 12;
        X9ECParametersHolder x9ECParametersHolder21 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i21) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i22 = 13;
        X9ECParametersHolder x9ECParametersHolder22 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i22) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        final int i23 = 14;
        X9ECParametersHolder x9ECParametersHolder23 = new X9ECParametersHolder() { // from class: com.android.org.bouncycastle.asn1.x9.X962NamedCurves.1
            @Override // com.android.org.bouncycastle.asn1.x9.X9ECParametersHolder
            public final X9ECParameters createParameters() {
                switch (i23) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                        BigInteger m4$$Nest$smfromHex = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff99def836146bc9b1b4d22831");
                        BigInteger valueOf = BigInteger.valueOf(1L);
                        ECCurve.Fp fp = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1"), m4$$Nest$smfromHex, valueOf);
                        return new X9ECParameters(fp, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp, "03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012"), m4$$Nest$smfromHex, valueOf, Hex.decodeStrict("3045AE6FC8422f64ED579528D38120EAE12196D5"));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                        BigInteger m4$$Nest$smfromHex2 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309");
                        BigInteger valueOf2 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("07A526C63D3E25A256A007699F5447E32AE456B50E"), X962NamedCurves.m4$$Nest$smfromHex("03F7061798EB99E238FD6F1BF95B48FEEB4854252B"), m4$$Nest$smfromHex2, valueOf2);
                        return new X9ECParameters(f2m, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m, "0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB"), m4$$Nest$smfromHex2, valueOf2);
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                        BigInteger m4$$Nest$smfromHex3 = X962NamedCurves.m4$$Nest$smfromHex("010092537397ECA4F6145799D62B0A19CE06FE26AD");
                        BigInteger valueOf3 = BigInteger.valueOf(65390L);
                        ECCurve.F2m f2m2 = new ECCurve.F2m(176, 1, 2, 43, X962NamedCurves.m4$$Nest$smfromHex("E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B"), X962NamedCurves.m4$$Nest$smfromHex("5DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2"), m4$$Nest$smfromHex3, valueOf3);
                        return new X9ECParameters(f2m2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m2, "038D16C2866798B600F9F08BB4A8E860F3298CE04A5798"), m4$$Nest$smfromHex3, valueOf3);
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                        BigInteger m4$$Nest$smfromHex4 = X962NamedCurves.m4$$Nest$smfromHex("40000000000000000000000004A20E90C39067C893BBB9A5");
                        BigInteger valueOf4 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m3 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("2866537B676752636A68F56554E12640276B649EF7526267"), X962NamedCurves.m4$$Nest$smfromHex("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC"), m4$$Nest$smfromHex4, valueOf4);
                        return new X9ECParameters(f2m3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m3, "0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D"), m4$$Nest$smfromHex4, valueOf4, Hex.decodeStrict("4E13CA542744D696E67687561517552F279A8C84"));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        BigInteger m4$$Nest$smfromHex5 = X962NamedCurves.m4$$Nest$smfromHex("20000000000000000000000050508CB89F652824E06B8173");
                        BigInteger valueOf5 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m4 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("401028774D7777C7B7666D1366EA432071274F89FF01E718"), X962NamedCurves.m4$$Nest$smfromHex("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01"), m4$$Nest$smfromHex5, valueOf5);
                        return new X9ECParameters(f2m4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m4, "023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10"), m4$$Nest$smfromHex5, valueOf5);
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        BigInteger m4$$Nest$smfromHex6 = X962NamedCurves.m4$$Nest$smfromHex("155555555555555555555555610C0B196812BFB6288A3EA3");
                        BigInteger valueOf6 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m5 = new ECCurve.F2m(191, 9, X962NamedCurves.m4$$Nest$smfromHex("6C01074756099122221056911C77D77E77A777E7E7E77FCB"), X962NamedCurves.m4$$Nest$smfromHex("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8"), m4$$Nest$smfromHex6, valueOf6);
                        return new X9ECParameters(f2m5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m5, "03375D4CE24FDE434489DE8746E71786015009E66E38A926DD"), m4$$Nest$smfromHex6, valueOf6);
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        BigInteger m4$$Nest$smfromHex7 = X962NamedCurves.m4$$Nest$smfromHex("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D");
                        BigInteger valueOf7 = BigInteger.valueOf(65096L);
                        ECCurve.F2m f2m6 = new ECCurve.F2m(208, 1, 2, 83, BigInteger.valueOf(0L), X962NamedCurves.m4$$Nest$smfromHex("C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E"), m4$$Nest$smfromHex7, valueOf7);
                        return new X9ECParameters(f2m6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m6, "0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A"), m4$$Nest$smfromHex7, valueOf7);
                    case ECCurve.COORD_SKEWED /* 7 */:
                        BigInteger m4$$Nest$smfromHex8 = X962NamedCurves.m4$$Nest$smfromHex("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447");
                        BigInteger valueOf8 = BigInteger.valueOf(4L);
                        ECCurve.F2m f2m7 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("32010857077C5431123A46B808906756F543423E8D27877578125778AC76"), X962NamedCurves.m4$$Nest$smfromHex("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16"), m4$$Nest$smfromHex8, valueOf8);
                        return new X9ECParameters(f2m7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m7, "0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D"), m4$$Nest$smfromHex8, valueOf8);
                    case 8:
                        BigInteger m4$$Nest$smfromHex9 = X962NamedCurves.m4$$Nest$smfromHex("1555555555555555555555555555553C6F2885259C31E3FCDF154624522D");
                        BigInteger valueOf9 = BigInteger.valueOf(6L);
                        ECCurve.F2m f2m8 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("4230017757A767FAE42398569B746325D45313AF0766266479B75654E65F"), X962NamedCurves.m4$$Nest$smfromHex("5037EA654196CFF0CD82B2C14A2FCF2E3FF8775285B545722F03EACDB74B"), m4$$Nest$smfromHex9, valueOf9);
                        return new X9ECParameters(f2m8, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m8, "0228F9D04E900069C8DC47A08534FE76D2B900B7D7EF31F5709F200C4CA205"), m4$$Nest$smfromHex9, valueOf9);
                    case 9:
                        BigInteger m4$$Nest$smfromHex10 = X962NamedCurves.m4$$Nest$smfromHex("0CCCCCCCCCCCCCCCCCCCCCCCCCCCCCAC4912D2D9DF903EF9888B8A0E4CFF");
                        BigInteger valueOf10 = BigInteger.valueOf(10L);
                        ECCurve.F2m f2m9 = new ECCurve.F2m(239, 36, X962NamedCurves.m4$$Nest$smfromHex("01238774666A67766D6676F778E676B66999176666E687666D8766C66A9F"), X962NamedCurves.m4$$Nest$smfromHex("6A941977BA9F6A435199ACFC51067ED587F519C5ECB541B8E44111DE1D40"), m4$$Nest$smfromHex10, valueOf10);
                        return new X9ECParameters(f2m9, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m9, "0370F6E9D04D289C4E89913CE3530BFDE903977D42B146D539BF1BDE4E9C92"), m4$$Nest$smfromHex10, valueOf10);
                    case 10:
                        BigInteger m4$$Nest$smfromHex11 = X962NamedCurves.m4$$Nest$smfromHex("0100FAF51354E0E39E4892DF6E319C72C8161603FA45AA7B998A167B8F1E629521");
                        BigInteger valueOf11 = BigInteger.valueOf(65286L);
                        ECCurve.F2m f2m10 = new ECCurve.F2m(272, 1, 3, 56, X962NamedCurves.m4$$Nest$smfromHex("91A091F03B5FBA4AB2CCF49C4EDD220FB028712D42BE752B2C40094DBACDB586FB20"), X962NamedCurves.m4$$Nest$smfromHex("7167EFC92BB2E3CE7C8AAAFF34E12A9C557003D7C73A6FAF003F99F6CC8482E540F7"), m4$$Nest$smfromHex11, valueOf11);
                        return new X9ECParameters(f2m10, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m10, "026108BABB2CEEBCF787058A056CBE0CFE622D7723A289E08A07AE13EF0D10D171DD8D"), m4$$Nest$smfromHex11, valueOf11);
                    case 11:
                        BigInteger m4$$Nest$smfromHex12 = X962NamedCurves.m4$$Nest$smfromHex("0101D556572AABAC800101D556572AABAC8001022D5C91DD173F8FB561DA6899164443051D");
                        BigInteger valueOf12 = BigInteger.valueOf(65070L);
                        ECCurve.F2m f2m11 = new ECCurve.F2m(304, 1, 2, 11, X962NamedCurves.m4$$Nest$smfromHex("FD0D693149A118F651E6DCE6802085377E5F882D1B510B44160074C1288078365A0396C8E681"), X962NamedCurves.m4$$Nest$smfromHex("BDDB97E555A50A908E43B01C798EA5DAA6788F1EA2794EFCF57166B8C14039601E55827340BE"), m4$$Nest$smfromHex12, valueOf12);
                        return new X9ECParameters(f2m11, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m11, "02197B07845E9BE2D96ADB0F5F3C7F2CFFBD7A3EB8B6FEC35C7FD67F26DDF6285A644F740A2614"), m4$$Nest$smfromHex12, valueOf12);
                    case 12:
                        BigInteger m4$$Nest$smfromHex13 = X962NamedCurves.m4$$Nest$smfromHex("01AF286BCA1AF286BCA1AF286BCA1AF286BCA1AF286BC9FB8F6B85C556892C20A7EB964FE7719E74F490758D3B");
                        BigInteger valueOf13 = BigInteger.valueOf(76L);
                        ECCurve.F2m f2m12 = new ECCurve.F2m(359, 68, X962NamedCurves.m4$$Nest$smfromHex("5667676A654B20754F356EA92017D946567C46675556F19556A04616B567D223A5E05656FB549016A96656A557"), X962NamedCurves.m4$$Nest$smfromHex("2472E2D0197C49363F1FE7F5B6DB075D52B6947D135D8CA445805D39BC345626089687742B6329E70680231988"), m4$$Nest$smfromHex13, valueOf13);
                        return new X9ECParameters(f2m12, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m12, "033C258EF3047767E7EDE0F1FDAA79DAEE3841366A132E163ACED4ED2401DF9C6BDCDE98E8E707C07A2239B1B097"), m4$$Nest$smfromHex13, valueOf13);
                    case 13:
                        BigInteger m4$$Nest$smfromHex14 = X962NamedCurves.m4$$Nest$smfromHex("010090512DA9AF72B08349D98A5DD4C7B0532ECA51CE03E2D10F3B7AC579BD87E909AE40A6F131E9CFCE5BD967");
                        BigInteger valueOf14 = BigInteger.valueOf(65392L);
                        ECCurve.F2m f2m13 = new ECCurve.F2m(368, 1, 2, 85, X962NamedCurves.m4$$Nest$smfromHex("E0D2EE25095206F5E2A4F9ED229F1F256E79A0E2B455970D8D0D865BD94778C576D62F0AB7519CCD2A1A906AE30D"), X962NamedCurves.m4$$Nest$smfromHex("FC1217D4320A90452C760A58EDCD30C8DD069B3C34453837A34ED50CB54917E1C2112D84D164F444F8F74786046A"), m4$$Nest$smfromHex14, valueOf14);
                        return new X9ECParameters(f2m13, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m13, "021085E2755381DCCCE3C1557AFA10C2F0C0C2825646C5B34A394CBCFA8BC16B22E7E789E927BE216F02E1FB136A5F"), m4$$Nest$smfromHex14, valueOf14);
                    case 14:
                        BigInteger m4$$Nest$smfromHex15 = X962NamedCurves.m4$$Nest$smfromHex("0340340340340340340340340340340340340340340340340340340323C313FAB50589703B5EC68D3587FEC60D161CC149C1AD4A91");
                        BigInteger valueOf15 = BigInteger.valueOf(10080L);
                        ECCurve.F2m f2m14 = new ECCurve.F2m(431, 120, X962NamedCurves.m4$$Nest$smfromHex("1A827EF00DD6FC0E234CAF046C6A5D8A85395B236CC4AD2CF32A0CADBDC9DDF620B0EB9906D0957F6C6FEACD615468DF104DE296CD8F"), X962NamedCurves.m4$$Nest$smfromHex("10D9B4A3D9047D8B154359ABFB1B7F5485B04CEB868237DDC9DEDA982A679A5A919B626D4E50A8DD731B107A9962381FB5D807BF2618"), m4$$Nest$smfromHex15, valueOf15);
                        return new X9ECParameters(f2m14, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m14, "02120FC05D3C67A99DE161D2F4092622FECA701BE4F50F4758714E8A87BBF2A658EF8C21E7C5EFE965361F6C2999C0C247B0DBD70CE6B7"), m4$$Nest$smfromHex15, valueOf15);
                    case 15:
                        BigInteger m4$$Nest$smfromHex16 = X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffe5fb1a724dc80418648d8dd31");
                        BigInteger valueOf16 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp2 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("cc22d6dfb95c6b25e49c0d6364a4e5980c393aa21668d953"), m4$$Nest$smfromHex16, valueOf16);
                        return new X9ECParameters(fp2, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp2, "03eea2bae7e1497842f2de7769cfe9c989c072ad696f48034a"), m4$$Nest$smfromHex16, valueOf16, Hex.decodeStrict("31a92ee2029fd10d901b113e990710f0d21ac6b6"));
                    case 16:
                        BigInteger m4$$Nest$smfromHex17 = X962NamedCurves.m4$$Nest$smfromHex("ffffffffffffffffffffffff7a62d031c83f4294f640ec13");
                        BigInteger valueOf17 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp3 = new ECCurve.Fp(X962NamedCurves.m4$$Nest$smfromHex("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF"), X962NamedCurves.m4$$Nest$smfromHex("fffffffffffffffffffffffffffffffefffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("22123dc2395a05caa7423daeccc94760a7d462256bd56916"), m4$$Nest$smfromHex17, valueOf17);
                        return new X9ECParameters(fp3, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp3, "027d29778100c65a1da1783716588dce2b8b4aee8e228f1896"), m4$$Nest$smfromHex17, valueOf17, Hex.decodeStrict("c469684435deb378c4b65ca9591e2a5763059a2e"));
                    case 17:
                        BigInteger m4$$Nest$smfromHex18 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff9e5e9a9f5d9071fbd1522688909d0b");
                        BigInteger valueOf18 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp4 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("6b016c3bdcf18941d0d654921475ca71a9db2fb27d1d37796185c2942c0a"), m4$$Nest$smfromHex18, valueOf18);
                        return new X9ECParameters(fp4, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp4, "020ffa963cdca8816ccc33b8642bedf905c3d358573d3f27fbbd3b3cb9aaaf"), m4$$Nest$smfromHex18, valueOf18, Hex.decodeStrict("e43bb460f0b80cc0c0b075798e948060f8321b7d"));
                    case 18:
                        BigInteger m4$$Nest$smfromHex19 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff800000cfa7e8594377d414c03821bc582063");
                        BigInteger valueOf19 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp5 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("617fab6832576cbbfed50d99f0249c3fee58b94ba0038c7ae84c8c832f2c"), m4$$Nest$smfromHex19, valueOf19);
                        return new X9ECParameters(fp5, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp5, "0238af09d98727705120c921bb5e9e26296a3cdcf2f35757a0eafd87b830e7"), m4$$Nest$smfromHex19, valueOf19, Hex.decodeStrict("e8b4011604095303ca3b8099982be09fcb9ae616"));
                    case 19:
                        BigInteger m4$$Nest$smfromHex20 = X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffff975deb41b3a6057c3c432146526551");
                        BigInteger valueOf20 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp6 = new ECCurve.Fp(new BigInteger("883423532389192164791648750360308885314476597252960362792450860609699839"), X962NamedCurves.m4$$Nest$smfromHex("7fffffffffffffffffffffff7fffffffffff8000000000007ffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("255705fa2a306654b1f4cb03d6a750a30c250102d4988717d9ba15ab6d3e"), m4$$Nest$smfromHex20, valueOf20);
                        return new X9ECParameters(fp6, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp6, "036768ae8e18bb92cfcf005c949aa2c6d94853d0e660bbf854b1c9505fe95a"), m4$$Nest$smfromHex20, valueOf20, Hex.decodeStrict("7d7374168ffe3471b60a857686a19475d3bfa2ff"));
                    case 20:
                        BigInteger m4$$Nest$smfromHex21 = X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000000ffffffffffffffffbce6faada7179e84f3b9cac2fc632551");
                        BigInteger valueOf21 = BigInteger.valueOf(1L);
                        ECCurve.Fp fp7 = new ECCurve.Fp(new BigInteger("115792089210356248762697446949407573530086143415290314195533631308867097853951"), X962NamedCurves.m4$$Nest$smfromHex("ffffffff00000001000000000000000000000000fffffffffffffffffffffffc"), X962NamedCurves.m4$$Nest$smfromHex("5ac635d8aa3a93e7b3ebbd55769886bc651d06b0cc53b0f63bce3c3e27d2604b"), m4$$Nest$smfromHex21, valueOf21);
                        return new X9ECParameters(fp7, X962NamedCurves.m3$$Nest$smconfigureBasepoint(fp7, "036b17d1f2e12c4247f8bce6e563a440f277037d812deb33a0f4a13945d898c296"), m4$$Nest$smfromHex21, valueOf21, Hex.decodeStrict("c49d360886e704936a6678e1139d26b7819f7e90"));
                    case 21:
                        BigInteger m4$$Nest$smfromHex22 = X962NamedCurves.m4$$Nest$smfromHex("0400000000000000000001E60FC8821CC74DAEAFC1");
                        BigInteger valueOf22 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m15 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("072546B5435234A422E0789675F432C89435DE5242"), X962NamedCurves.m4$$Nest$smfromHex("00C9517D06D5240D3CFF38C74B20B6CD4D6F9DD4D9"), m4$$Nest$smfromHex22, valueOf22);
                        return new X9ECParameters(f2m15, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m15, "0307AF69989546103D79329FCC3D74880F33BBE803CB"), m4$$Nest$smfromHex22, valueOf22, Hex.decodeStrict("D2C0FB15760860DEF1EEF4D696E6768756151754"));
                    default:
                        BigInteger m4$$Nest$smfromHex23 = X962NamedCurves.m4$$Nest$smfromHex("03FFFFFFFFFFFFFFFFFFFDF64DE1151ADBB78F10A7");
                        BigInteger valueOf23 = BigInteger.valueOf(2L);
                        ECCurve.F2m f2m16 = new ECCurve.F2m(163, 1, 2, 8, X962NamedCurves.m4$$Nest$smfromHex("0108B39E77C4B108BED981ED0E890E117C511CF072"), X962NamedCurves.m4$$Nest$smfromHex("0667ACEB38AF4E488C407433FFAE4F1C811638DF20"), m4$$Nest$smfromHex23, valueOf23);
                        return new X9ECParameters(f2m16, X962NamedCurves.m3$$Nest$smconfigureBasepoint(f2m16, "030024266E4EB5106D0A964D92C4860E2671DB9B6CC5"), m4$$Nest$smfromHex23, valueOf23);
                }
            }
        };
        objIds = new Hashtable();
        curves = new Hashtable();
        names = new Hashtable();
        defineCurve("prime192v1", X9ObjectIdentifiers.prime192v1, x9ECParametersHolder);
        defineCurve("prime192v2", X9ObjectIdentifiers.prime192v2, x9ECParametersHolder2);
        defineCurve("prime192v3", X9ObjectIdentifiers.prime192v3, x9ECParametersHolder3);
        defineCurve("prime239v1", X9ObjectIdentifiers.prime239v1, x9ECParametersHolder4);
        defineCurve("prime239v2", X9ObjectIdentifiers.prime239v2, x9ECParametersHolder5);
        defineCurve("prime239v3", X9ObjectIdentifiers.prime239v3, x9ECParametersHolder6);
        defineCurve("prime256v1", X9ObjectIdentifiers.prime256v1, x9ECParametersHolder7);
        defineCurve("c2pnb163v1", X9ObjectIdentifiers.c2pnb163v1, x9ECParametersHolder8);
        defineCurve("c2pnb163v2", X9ObjectIdentifiers.c2pnb163v2, x9ECParametersHolder9);
        defineCurve("c2pnb163v3", X9ObjectIdentifiers.c2pnb163v3, x9ECParametersHolder10);
        defineCurve("c2pnb176w1", X9ObjectIdentifiers.c2pnb176w1, x9ECParametersHolder11);
        defineCurve("c2tnb191v1", X9ObjectIdentifiers.c2tnb191v1, x9ECParametersHolder12);
        defineCurve("c2tnb191v2", X9ObjectIdentifiers.c2tnb191v2, x9ECParametersHolder13);
        defineCurve("c2tnb191v3", X9ObjectIdentifiers.c2tnb191v3, x9ECParametersHolder14);
        defineCurve("c2pnb208w1", X9ObjectIdentifiers.c2pnb208w1, x9ECParametersHolder15);
        defineCurve("c2tnb239v1", X9ObjectIdentifiers.c2tnb239v1, x9ECParametersHolder16);
        defineCurve("c2tnb239v2", X9ObjectIdentifiers.c2tnb239v2, x9ECParametersHolder17);
        defineCurve("c2tnb239v3", X9ObjectIdentifiers.c2tnb239v3, x9ECParametersHolder18);
        defineCurve("c2pnb272w1", X9ObjectIdentifiers.c2pnb272w1, x9ECParametersHolder19);
        defineCurve("c2pnb304w1", X9ObjectIdentifiers.c2pnb304w1, x9ECParametersHolder20);
        defineCurve("c2tnb359v1", X9ObjectIdentifiers.c2tnb359v1, x9ECParametersHolder21);
        defineCurve("c2pnb368w1", X9ObjectIdentifiers.c2pnb368w1, x9ECParametersHolder22);
        defineCurve("c2tnb431r1", X9ObjectIdentifiers.c2tnb431r1, x9ECParametersHolder23);
    }

    public static void defineCurve(String str, ASN1ObjectIdentifier aSN1ObjectIdentifier, X9ECParametersHolder x9ECParametersHolder) {
        objIds.put(str, aSN1ObjectIdentifier);
        names.put(aSN1ObjectIdentifier, str);
        curves.put(aSN1ObjectIdentifier, x9ECParametersHolder);
    }

    public static X9ECParameters getByName(String str) {
        ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) objIds.get(Strings.toLowerCase(str));
        if (aSN1ObjectIdentifier != null) {
            return getByOID(aSN1ObjectIdentifier);
        }
        return null;
    }

    public static X9ECParameters getByOID(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        X9ECParametersHolder x9ECParametersHolder = (X9ECParametersHolder) curves.get(aSN1ObjectIdentifier);
        if (x9ECParametersHolder != null) {
            return x9ECParametersHolder.getParameters();
        }
        return null;
    }

    public static String getName(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return (String) names.get(aSN1ObjectIdentifier);
    }

    public static Enumeration getNames() {
        return objIds.keys();
    }

    public static ASN1ObjectIdentifier getOID(String str) {
        return (ASN1ObjectIdentifier) objIds.get(Strings.toLowerCase(str));
    }
}
