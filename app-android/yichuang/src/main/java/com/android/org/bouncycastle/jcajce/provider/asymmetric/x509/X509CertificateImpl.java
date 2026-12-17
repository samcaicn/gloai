package com.android.org.bouncycastle.jcajce.provider.asymmetric.x509;

import com.android.org.bouncycastle.asn1.ASN1BitString;
import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1InputStream;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1String;
import com.android.org.bouncycastle.asn1.DERBitString;
import com.android.org.bouncycastle.asn1.DERIA5String;
import com.android.org.bouncycastle.asn1.misc.MiscObjectIdentifiers;
import com.android.org.bouncycastle.asn1.util.ASN1Dump;
import com.android.org.bouncycastle.asn1.x500.X500Name;
import com.android.org.bouncycastle.asn1.x500.style.BCStyle;
import com.android.org.bouncycastle.asn1.x500.style.RFC4519Style;
import com.android.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import com.android.org.bouncycastle.asn1.x509.BasicConstraints;
import com.android.org.bouncycastle.asn1.x509.Certificate;
import com.android.org.bouncycastle.asn1.x509.Extension;
import com.android.org.bouncycastle.asn1.x509.Extensions;
import com.android.org.bouncycastle.asn1.x509.GeneralName;
import com.android.org.bouncycastle.asn1.x509.KeyUsage;
import com.android.org.bouncycastle.jcajce.util.JcaJceHelper;
import com.android.org.bouncycastle.jce.X509Principal;
import com.android.org.bouncycastle.jce.provider.BouncyCastleProvider;
import com.android.org.bouncycastle.math.ec.ECCurve;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.Integers;
import com.android.org.bouncycastle.util.Strings;
import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
abstract class X509CertificateImpl extends X509Certificate {
    protected BasicConstraints basicConstraints;
    protected JcaJceHelper bcHelper;
    protected Certificate c;
    protected boolean[] keyUsage;
    protected String sigAlgName;
    protected byte[] sigAlgParams;

    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* renamed from: com.android.org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public final class AnonymousClass1 implements SignatureCreator {
        public final /* synthetic */ int $r8$classId = 0;
        public final /* synthetic */ Object this$0;

        public AnonymousClass1(X509CertificateImpl x509CertificateImpl) {
            this.this$0 = x509CertificateImpl;
        }

        @Override // com.android.org.bouncycastle.jcajce.provider.asymmetric.x509.SignatureCreator
        public final Signature createSignature(String str) {
            switch (this.$r8$classId) {
                case ECCurve.COORD_AFFINE /* 0 */:
                    try {
                        return ((X509CertificateImpl) this.this$0).bcHelper.createSignature(str);
                    } catch (Exception unused) {
                        return Signature.getInstance(str);
                    }
                case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                    String str2 = (String) this.this$0;
                    if (str2 != null) {
                        return Signature.getInstance(str, str2);
                    }
                    return Signature.getInstance(str);
                default:
                    Provider provider = (Provider) this.this$0;
                    if (provider != null) {
                        return Signature.getInstance(str, provider);
                    }
                    return Signature.getInstance(str);
            }
        }

        public AnonymousClass1(String str) {
            this.this$0 = str;
        }

        public AnonymousClass1(Provider provider) {
            this.this$0 = provider;
        }
    }

    public X509CertificateImpl(JcaJceHelper jcaJceHelper, Certificate certificate, BasicConstraints basicConstraints, boolean[] zArr, String str, byte[] bArr) {
        this.bcHelper = jcaJceHelper;
        this.c = certificate;
        this.basicConstraints = basicConstraints;
        this.keyUsage = zArr;
        this.sigAlgName = str;
        this.sigAlgParams = bArr;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x004c. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object, com.android.org.bouncycastle.asn1.x500.X500Name] */
    public static Collection getAlternativeNames(Certificate certificate, String str) {
        ASN1OctetString aSN1OctetString;
        byte[] bArr;
        X500Name x500Name;
        Extension extension;
        Extensions extensions = certificate.tbsCert.extensions;
        if (extensions != null && (extension = extensions.getExtension(new ASN1ObjectIdentifier(str))) != null) {
            aSN1OctetString = extension.value;
        } else {
            aSN1OctetString = null;
        }
        if (aSN1OctetString != null) {
            bArr = aSN1OctetString.string;
        } else {
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Enumeration objects = ASN1Sequence.getInstance(bArr).getObjects();
            while (objects.hasMoreElements()) {
                GeneralName generalName = GeneralName.getInstance(objects.nextElement());
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integers.valueOf(generalName.tag));
                int i = generalName.tag;
                ASN1Encodable aSN1Encodable = generalName.obj;
                switch (i) {
                    case ECCurve.COORD_AFFINE /* 0 */:
                    case ECCurve.COORD_JACOBIAN_CHUDNOVSKY /* 3 */:
                    case ECCurve.COORD_LAMBDA_AFFINE /* 5 */:
                        arrayList2.add(generalName.getEncoded());
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                    case ECCurve.COORD_HOMOGENEOUS /* 1 */:
                    case ECCurve.COORD_JACOBIAN /* 2 */:
                    case ECCurve.COORD_LAMBDA_PROJECTIVE /* 6 */:
                        arrayList2.add(((ASN1String) aSN1Encodable).getString());
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                    case ECCurve.COORD_JACOBIAN_MODIFIED /* 4 */:
                        RFC4519Style rFC4519Style = RFC4519Style.INSTANCE;
                        BCStyle bCStyle = X500Name.defaultStyle;
                        if (aSN1Encodable instanceof X500Name) {
                            X500Name x500Name2 = (X500Name) aSN1Encodable;
                            var obj = new Object();
                            obj.style = rFC4519Style;
                            obj.rdns = x500Name2.rdns;
                            obj.rdnSeq = x500Name2.rdnSeq;
                            x500Name = obj;
                        } else if (aSN1Encodable != null) {
                            x500Name = new X500Name(rFC4519Style, ASN1Sequence.getInstance(aSN1Encodable));
                        } else {
                            x500Name = null;
                        }
                        arrayList2.add(x500Name.style.toString(x500Name));
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                    case ECCurve.COORD_SKEWED /* 7 */:
                        try {
                            arrayList2.add(InetAddress.getByAddress(ASN1OctetString.getInstance(aSN1Encodable).string).getHostAddress());
                            arrayList.add(Collections.unmodifiableList(arrayList2));
                        } catch (UnknownHostException unused) {
                        }
                    case 8:
                        arrayList2.add(ASN1ObjectIdentifier.getInstance(aSN1Encodable).identifier);
                        arrayList.add(Collections.unmodifiableList(arrayList2));
                    default:
                        throw new IOException("Bad tag number: " + i);
                }
            }
            if (arrayList.size() == 0) {
                return null;
            }
            return Collections.unmodifiableCollection(arrayList);
        } catch (Exception e) {
            throw new CertificateParsingException(e.getMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r1.equals(r2) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002b, code lost:
    
        if (r0.equals(r2) == false) goto L22;
     */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.OutputStream, com.android.org.bouncycastle.jcajce.io.SignatureUpdatingOutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkSignature(java.security.PublicKey r6, java.security.Signature r7, com.android.org.bouncycastle.asn1.ASN1Encodable r8, byte[] r9) {
        /*
            r5 = this;
            com.android.org.bouncycastle.asn1.x509.Certificate r0 = r5.c
            com.android.org.bouncycastle.asn1.x509.AlgorithmIdentifier r1 = r0.sigAlgId
            com.android.org.bouncycastle.asn1.x509.TBSCertificate r0 = r0.tbsCert
            com.android.org.bouncycastle.asn1.x509.AlgorithmIdentifier r0 = r0.signature
            com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier r2 = r1.algorithm
            com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier r3 = r0.algorithm
            boolean r2 = r2.equals(r3)
            r3 = 0
            if (r2 != 0) goto L14
            goto L46
        L14:
            java.lang.String r2 = "com.android.org.bouncycastle.x509.allow_absent_equiv_NULL"
            boolean r2 = com.android.org.bouncycastle.util.Properties.isOverrideSet(r2)
            com.android.org.bouncycastle.asn1.ASN1Encodable r1 = r1.parameters
            com.android.org.bouncycastle.asn1.ASN1Encodable r0 = r0.parameters
            r4 = 1
            if (r2 == 0) goto L39
            com.android.org.bouncycastle.asn1.DERNull r2 = com.android.org.bouncycastle.asn1.DERNull.INSTANCE
            if (r1 != 0) goto L30
            if (r0 == 0) goto L2e
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2e
            goto L46
        L2e:
            r3 = r4
            goto L46
        L30:
            if (r0 != 0) goto L39
            boolean r0 = r1.equals(r2)
            if (r0 != 0) goto L2e
            goto L46
        L39:
            if (r1 == 0) goto L40
            boolean r3 = r1.equals(r0)
            goto L46
        L40:
            if (r0 == 0) goto L2e
            boolean r3 = r0.equals(r1)
        L46:
            if (r3 == 0) goto L82
            com.android.org.bouncycastle.jcajce.provider.asymmetric.x509.X509SignatureUtil.setSignatureParameters(r7, r8)
            r7.initVerify(r6)
            java.io.BufferedOutputStream r6 = new java.io.BufferedOutputStream     // Catch: java.io.IOException -> L77
            com.android.org.bouncycastle.jcajce.io.SignatureUpdatingOutputStream r8 = new com.android.org.bouncycastle.jcajce.io.SignatureUpdatingOutputStream     // Catch: java.io.IOException -> L77
            r8.<init>()     // Catch: java.io.IOException -> L77
            r8.sig = r7     // Catch: java.io.IOException -> L77
            r0 = 512(0x200, float:7.175E-43)
            r6.<init>(r8, r0)     // Catch: java.io.IOException -> L77
            com.android.org.bouncycastle.asn1.x509.Certificate r5 = r5.c     // Catch: java.io.IOException -> L77
            com.android.org.bouncycastle.asn1.x509.TBSCertificate r5 = r5.tbsCert     // Catch: java.io.IOException -> L77
            java.lang.String r8 = "DER"
            r5.encodeTo(r6, r8)     // Catch: java.io.IOException -> L77
            r6.close()     // Catch: java.io.IOException -> L77
            boolean r5 = r7.verify(r9)
            if (r5 == 0) goto L6f
            return
        L6f:
            java.security.SignatureException r5 = new java.security.SignatureException
            java.lang.String r6 = "certificate does not verify with supplied key"
            r5.<init>(r6)
            throw r5
        L77:
            r5 = move-exception
            java.security.cert.CertificateEncodingException r6 = new java.security.cert.CertificateEncodingException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L82:
            java.security.cert.CertificateException r5 = new java.security.cert.CertificateException
            java.lang.String r6 = "signature algorithm in TBS cert not same as outer cert"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateImpl.checkSignature(java.security.PublicKey, java.security.Signature, com.android.org.bouncycastle.asn1.ASN1Encodable, byte[]):void");
    }

    @Override // java.security.cert.X509Certificate
    public final void checkValidity() {
        checkValidity(new Date());
    }

    public final void doVerify(PublicKey publicKey, SignatureCreator signatureCreator) {
        AlgorithmIdentifier algorithmIdentifier = this.c.sigAlgId;
        Map map = X509SignatureUtil.algNames;
        if (MiscObjectIdentifiers.id_alg_composite.equals((ASN1Primitive) algorithmIdentifier.algorithm)) {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(this.c.sigAlgId.parameters);
            ASN1Sequence aSN1Sequence2 = ASN1Sequence.getInstance(DERBitString.getInstance(this.c.sig).getBytes());
            boolean z = false;
            for (int i = 0; i != aSN1Sequence2.size(); i++) {
                AlgorithmIdentifier algorithmIdentifier2 = AlgorithmIdentifier.getInstance(aSN1Sequence.getObjectAt(i));
                SignatureException signatureException = null;
                try {
                    checkSignature(publicKey, signatureCreator.createSignature(X509SignatureUtil.getSignatureName(algorithmIdentifier2)), algorithmIdentifier2.parameters, DERBitString.getInstance(aSN1Sequence2.getObjectAt(i)).getBytes());
                    z = true;
                } catch (InvalidKeyException | NoSuchAlgorithmException unused) {
                } catch (SignatureException e) {
                    signatureException = e;
                }
                if (signatureException != null) {
                    throw signatureException;
                }
            }
            if (!z) {
                throw new InvalidKeyException("no matching key found");
            }
            return;
        }
        checkSignature(publicKey, signatureCreator.createSignature(X509SignatureUtil.getSignatureName(this.c.sigAlgId)), this.c.sigAlgId.parameters, getSignature());
    }

    @Override // java.security.cert.X509Certificate
    public final int getBasicConstraints() {
        BigInteger bigInteger;
        BasicConstraints basicConstraints = this.basicConstraints;
        if (basicConstraints == null || !basicConstraints.isCA()) {
            return -1;
        }
        ASN1Integer aSN1Integer = this.basicConstraints.pathLenConstraint;
        BigInteger bigInteger2 = null;
        if (aSN1Integer != null) {
            bigInteger = aSN1Integer.getValue();
        } else {
            bigInteger = null;
        }
        if (bigInteger == null) {
            return Integer.MAX_VALUE;
        }
        ASN1Integer aSN1Integer2 = this.basicConstraints.pathLenConstraint;
        if (aSN1Integer2 != null) {
            bigInteger2 = aSN1Integer2.getValue();
        }
        return bigInteger2.intValue();
    }

    @Override // java.security.cert.X509Extension
    public final Set getCriticalExtensionOIDs() {
        if (getVersion() == 3) {
            HashSet hashSet = new HashSet();
            Extensions extensions = this.c.tbsCert.extensions;
            if (extensions != null) {
                Enumeration elements = extensions.ordering.elements();
                while (elements.hasMoreElements()) {
                    ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) elements.nextElement();
                    if (extensions.getExtension(aSN1ObjectIdentifier).critical) {
                        hashSet.add(aSN1ObjectIdentifier.identifier);
                    }
                }
                return hashSet;
            }
            return null;
        }
        return null;
    }

    @Override // java.security.cert.X509Certificate
    public final List getExtendedKeyUsage() {
        ASN1OctetString aSN1OctetString;
        byte[] bArr;
        Extension extension;
        Extensions extensions = this.c.tbsCert.extensions;
        if (extensions != null && (extension = extensions.getExtension(new ASN1ObjectIdentifier("2.5.29.37"))) != null) {
            aSN1OctetString = extension.value;
        } else {
            aSN1OctetString = null;
        }
        if (aSN1OctetString != null) {
            bArr = aSN1OctetString.string;
        } else {
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        try {
            ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(ASN1Primitive.fromByteArray(bArr));
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i != aSN1Sequence.size(); i++) {
                arrayList.add(((ASN1ObjectIdentifier) aSN1Sequence.getObjectAt(i)).identifier);
            }
            return Collections.unmodifiableList(arrayList);
        } catch (Exception unused) {
            throw new CertificateParsingException("error processing extended key usage extension");
        }
    }

    @Override // java.security.cert.X509Extension
    public final byte[] getExtensionValue(String str) {
        ASN1OctetString aSN1OctetString;
        Extension extension;
        Extensions extensions = this.c.tbsCert.extensions;
        if (extensions != null && (extension = extensions.getExtension(new ASN1ObjectIdentifier(str))) != null) {
            aSN1OctetString = extension.value;
        } else {
            aSN1OctetString = null;
        }
        if (aSN1OctetString == null) {
            return null;
        }
        try {
            return aSN1OctetString.getEncoded();
        } catch (Exception e) {
            throw new IllegalStateException("error parsing " + e.toString());
        }
    }

    @Override // java.security.cert.X509Certificate
    public final Collection getIssuerAlternativeNames() {
        return getAlternativeNames(this.c, Extension.issuerAlternativeName.identifier);
    }

    @Override // java.security.cert.X509Certificate
    public final Principal getIssuerDN() {
        return new X509Principal(this.c.tbsCert.issuer);
    }

    @Override // java.security.cert.X509Certificate
    public final boolean[] getIssuerUniqueID() {
        boolean z;
        DERBitString dERBitString = this.c.tbsCert.issuerUniqueId;
        if (dERBitString != null) {
            byte[] bytes = dERBitString.getBytes();
            int length = (bytes.length * 8) - dERBitString.padBits;
            boolean[] zArr = new boolean[length];
            for (int i = 0; i != length; i++) {
                if ((bytes[i / 8] & (128 >>> (i % 8))) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[i] = z;
            }
            return zArr;
        }
        return null;
    }

    @Override // java.security.cert.X509Certificate
    public X500Principal getIssuerX500Principal() {
        try {
            return new X500Principal(this.c.tbsCert.issuer.getEncoded("DER"));
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode issuer DN");
        }
    }

    @Override // java.security.cert.X509Certificate
    public final boolean[] getKeyUsage() {
        return Arrays.clone(this.keyUsage);
    }

    @Override // java.security.cert.X509Extension
    public final Set getNonCriticalExtensionOIDs() {
        if (getVersion() == 3) {
            HashSet hashSet = new HashSet();
            Extensions extensions = this.c.tbsCert.extensions;
            if (extensions != null) {
                Enumeration elements = extensions.ordering.elements();
                while (elements.hasMoreElements()) {
                    ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) elements.nextElement();
                    if (!extensions.getExtension(aSN1ObjectIdentifier).critical) {
                        hashSet.add(aSN1ObjectIdentifier.identifier);
                    }
                }
                return hashSet;
            }
            return null;
        }
        return null;
    }

    @Override // java.security.cert.X509Certificate
    public final Date getNotAfter() {
        return this.c.tbsCert.endDate.getDate();
    }

    @Override // java.security.cert.X509Certificate
    public final Date getNotBefore() {
        return this.c.tbsCert.startDate.getDate();
    }

    @Override // java.security.cert.Certificate
    public PublicKey getPublicKey() {
        try {
            return BouncyCastleProvider.getPublicKey(this.c.tbsCert.subjectPublicKeyInfo);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.cert.X509Certificate
    public final BigInteger getSerialNumber() {
        return this.c.tbsCert.serialNumber.getValue();
    }

    @Override // java.security.cert.X509Certificate
    public final String getSigAlgName() {
        return this.sigAlgName;
    }

    @Override // java.security.cert.X509Certificate
    public final String getSigAlgOID() {
        return this.c.sigAlgId.algorithm.identifier;
    }

    @Override // java.security.cert.X509Certificate
    public final byte[] getSigAlgParams() {
        return Arrays.clone(this.sigAlgParams);
    }

    @Override // java.security.cert.X509Certificate
    public final byte[] getSignature() {
        return this.c.sig.getOctets();
    }

    @Override // java.security.cert.X509Certificate
    public final Collection getSubjectAlternativeNames() {
        return getAlternativeNames(this.c, Extension.subjectAlternativeName.identifier);
    }

    @Override // java.security.cert.X509Certificate
    public final Principal getSubjectDN() {
        return new X509Principal(this.c.tbsCert.subject);
    }

    @Override // java.security.cert.X509Certificate
    public final boolean[] getSubjectUniqueID() {
        boolean z;
        DERBitString dERBitString = this.c.tbsCert.subjectUniqueId;
        if (dERBitString != null) {
            byte[] bytes = dERBitString.getBytes();
            int length = (bytes.length * 8) - dERBitString.padBits;
            boolean[] zArr = new boolean[length];
            for (int i = 0; i != length; i++) {
                if ((bytes[i / 8] & (128 >>> (i % 8))) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                zArr[i] = z;
            }
            return zArr;
        }
        return null;
    }

    @Override // java.security.cert.X509Certificate
    public X500Principal getSubjectX500Principal() {
        try {
            return new X500Principal(this.c.tbsCert.subject.getEncoded("DER"));
        } catch (IOException unused) {
            throw new IllegalStateException("can't encode subject DN");
        }
    }

    @Override // java.security.cert.X509Certificate
    public final byte[] getTBSCertificate() {
        try {
            return this.c.tbsCert.getEncoded("DER");
        } catch (IOException e) {
            throw new CertificateEncodingException(e.toString());
        }
    }

    @Override // java.security.cert.X509Certificate
    public final int getVersion() {
        return this.c.tbsCert.version.intValueExact() + 1;
    }

    @Override // java.security.cert.X509Extension
    public final boolean hasUnsupportedCriticalExtension() {
        Extensions extensions;
        if (getVersion() == 3 && (extensions = this.c.tbsCert.extensions) != null) {
            Enumeration elements = extensions.ordering.elements();
            while (elements.hasMoreElements()) {
                ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) elements.nextElement();
                if (!aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.keyUsage) && !aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.certificatePolicies) && !aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.policyMappings) && !aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.inhibitAnyPolicy) && !aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.cRLDistributionPoints) && !aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.issuingDistributionPoint) && !aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.deltaCRLIndicator) && !aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.policyConstraints) && !aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.basicConstraints) && !aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.subjectAlternativeName) && !aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.nameConstraints) && extensions.getExtension(aSN1ObjectIdentifier).critical) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r6v4, types: [com.android.org.bouncycastle.asn1.x509.KeyUsage, java.lang.Object] */
    @Override // java.security.cert.Certificate
    public final String toString() {
        KeyUsage keyUsage;
        StringBuffer stringBuffer = new StringBuffer();
        String str = Strings.LINE_SEPARATOR;
        stringBuffer.append("  [0]         Version: ");
        stringBuffer.append(getVersion());
        stringBuffer.append(str);
        stringBuffer.append("         SerialNumber: ");
        stringBuffer.append(getSerialNumber());
        stringBuffer.append(str);
        stringBuffer.append("             IssuerDN: ");
        stringBuffer.append(getIssuerDN());
        stringBuffer.append(str);
        stringBuffer.append("           Start Date: ");
        stringBuffer.append(getNotBefore());
        stringBuffer.append(str);
        stringBuffer.append("           Final Date: ");
        stringBuffer.append(getNotAfter());
        stringBuffer.append(str);
        stringBuffer.append("            SubjectDN: ");
        stringBuffer.append(getSubjectDN());
        stringBuffer.append(str);
        stringBuffer.append("           Public Key: ");
        stringBuffer.append(getPublicKey());
        stringBuffer.append(str);
        stringBuffer.append("  Signature Algorithm: ");
        stringBuffer.append(this.sigAlgName);
        stringBuffer.append(str);
        X509SignatureUtil.prettyPrintSignature(getSignature(), stringBuffer, str);
        Extensions extensions = this.c.tbsCert.extensions;
        if (extensions != null) {
            Enumeration elements = extensions.ordering.elements();
            if (elements.hasMoreElements()) {
                stringBuffer.append("       Extensions: \n");
            }
            while (elements.hasMoreElements()) {
                ASN1ObjectIdentifier aSN1ObjectIdentifier = (ASN1ObjectIdentifier) elements.nextElement();
                Extension extension = extensions.getExtension(aSN1ObjectIdentifier);
                ASN1OctetString aSN1OctetString = extension.value;
                if (aSN1OctetString != null) {
                    ASN1InputStream aSN1InputStream = new ASN1InputStream(aSN1OctetString.string);
                    stringBuffer.append("                       critical(");
                    stringBuffer.append(extension.critical);
                    stringBuffer.append(") ");
                    try {
                        if (aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.basicConstraints)) {
                            stringBuffer.append(BasicConstraints.getInstance(aSN1InputStream.readObject()));
                            stringBuffer.append(str);
                        } else if (aSN1ObjectIdentifier.equals((ASN1Primitive) Extension.keyUsage)) {
                            Object readObject = aSN1InputStream.readObject();
                            if (readObject instanceof KeyUsage) {
                                keyUsage = (KeyUsage) readObject;
                            } else if (readObject != null) {
                                DERBitString dERBitString = DERBitString.getInstance(readObject);
                                var obj = new Object();
                                obj.bitString = dERBitString;
                                keyUsage = obj;
                            } else {
                                keyUsage = null;
                            }
                            stringBuffer.append(keyUsage);
                            stringBuffer.append(str);
                        } else if (aSN1ObjectIdentifier.equals((ASN1Primitive) MiscObjectIdentifiers.netscapeCertType)) {
                            DERBitString dERBitString2 = DERBitString.getInstance(aSN1InputStream.readObject());
                            stringBuffer.append(new ASN1BitString(dERBitString2.getBytes(), dERBitString2.padBits));
                            stringBuffer.append(str);
                        } else if (aSN1ObjectIdentifier.equals((ASN1Primitive) MiscObjectIdentifiers.netscapeRevocationURL)) {
                            stringBuffer.append(new DERIA5String(Strings.fromByteArray(DERIA5String.getInstance(aSN1InputStream.readObject()).string)));
                            stringBuffer.append(str);
                        } else if (aSN1ObjectIdentifier.equals((ASN1Primitive) MiscObjectIdentifiers.verisignCzagExtension)) {
                            stringBuffer.append(new DERIA5String(Strings.fromByteArray(DERIA5String.getInstance(aSN1InputStream.readObject()).string)));
                            stringBuffer.append(str);
                        } else {
                            stringBuffer.append(aSN1ObjectIdentifier.identifier);
                            stringBuffer.append(" value = ");
                            stringBuffer.append(ASN1Dump.dumpAsString(aSN1InputStream.readObject()));
                            stringBuffer.append(str);
                        }
                    } catch (Exception unused) {
                        stringBuffer.append(aSN1ObjectIdentifier.identifier);
                        stringBuffer.append(" value = ");
                        stringBuffer.append("*****");
                        stringBuffer.append(str);
                    }
                } else {
                    stringBuffer.append(str);
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey) {
        doVerify(publicKey, new AnonymousClass1(this));
    }

    @Override // java.security.cert.X509Certificate
    public void checkValidity(Date date) {
        if (date.getTime() > getNotAfter().getTime()) {
            throw new CertificateExpiredException("certificate expired on " + this.c.tbsCert.endDate.getTime());
        }
        if (date.getTime() >= getNotBefore().getTime()) {
            return;
        }
        throw new CertificateNotYetValidException("certificate not valid till " + this.c.tbsCert.startDate.getTime());
    }

    @Override // java.security.cert.Certificate
    public final void verify(PublicKey publicKey, String str) {
        doVerify(publicKey, new AnonymousClass1(str));
    }

    @Override // java.security.cert.X509Certificate, java.security.cert.Certificate
    public final void verify(PublicKey publicKey, Provider provider) {
        try {
            doVerify(publicKey, new AnonymousClass1(provider));
        } catch (NoSuchProviderException e) {
            throw new NoSuchAlgorithmException("provider issue: " + e.getMessage());
        }
    }
}
