package com.android.org.bouncycastle.jcajce.provider.asymmetric.x509;

import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1InputStream;
import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1Set;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.asn1.StreamUtil;
import com.android.org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import com.android.org.bouncycastle.asn1.pkcs.SignedData;
import com.android.org.bouncycastle.asn1.x509.CertificateList;
import com.android.org.bouncycastle.jcajce.util.BCJcaJceHelper;
import com.android.org.bouncycastle.util.io.Streams;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.PushbackInputStream;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactorySpi;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class CertificateFactory extends CertificateFactorySpi {
    public static final PEMUtil PEM_CERT_PARSER = new PEMUtil("CERTIFICATE");
    public static final PEMUtil PEM_CRL_PARSER = new PEMUtil("CRL");
    public final BCJcaJceHelper bcHelper = new BCJcaJceHelper();
    public ASN1Set sData = null;
    public int sDataObjectCount = 0;
    public InputStream currentStream = null;
    public ASN1Set sCrlData = null;
    public int sCrlDataObjectCount = 0;
    public InputStream currentCrlStream = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
    public class ExCertificateException extends CertificateException {
        private Throwable cause;

        public ExCertificateException(String str, Throwable th) {
            super(str);
            this.cause = th;
        }

        @Override // java.lang.Throwable
        public final Throwable getCause() {
            return this.cause;
        }
    }

    static {
        new PEMUtil("PKCS7");
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final CRL engineGenerateCRL(InputStream inputStream) {
        InputStream inputStream2 = this.currentCrlStream;
        if (inputStream2 == null) {
            this.currentCrlStream = inputStream;
            this.sCrlData = null;
            this.sCrlDataObjectCount = 0;
        } else if (inputStream2 != inputStream) {
            this.currentCrlStream = inputStream;
            this.sCrlData = null;
            this.sCrlDataObjectCount = 0;
        }
        try {
            ASN1Set aSN1Set = this.sCrlData;
            if (aSN1Set != null) {
                int i = this.sCrlDataObjectCount;
                ASN1Encodable[] aSN1EncodableArr = aSN1Set.elements;
                if (i != aSN1EncodableArr.length) {
                    if (aSN1Set != null && i < aSN1EncodableArr.length) {
                        this.sCrlDataObjectCount = i + 1;
                        return new X509CRLObject(this.bcHelper, CertificateList.getInstance(aSN1EncodableArr[i]));
                    }
                    return null;
                }
                this.sCrlData = null;
                this.sCrlDataObjectCount = 0;
                return null;
            }
            if (!inputStream.markSupported()) {
                inputStream = new ByteArrayInputStream(Streams.readAll(inputStream));
            }
            inputStream.mark(1);
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            inputStream.reset();
            if (read != 48) {
                return getCRL(PEM_CRL_PARSER.readPEMObject(inputStream));
            }
            return getCRL(ASN1Sequence.getInstance(new ASN1InputStream(inputStream, StreamUtil.findLimit(inputStream), true).readObject()));
        } catch (CRLException e) {
            throw e;
        } catch (Exception e2) {
            throw new CRLException(e2.toString());
        }
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final Collection engineGenerateCRLs(InputStream inputStream) {
        ArrayList arrayList = new ArrayList();
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        while (true) {
            CRL engineGenerateCRL = engineGenerateCRL(bufferedInputStream);
            if (engineGenerateCRL != null) {
                arrayList.add(engineGenerateCRL);
            } else {
                return arrayList;
            }
        }
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final CertPath engineGenerateCertPath(InputStream inputStream) {
        return new PKIXCertPath(inputStream, "PkiPath");
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final Certificate engineGenerateCertificate(InputStream inputStream) {
        InputStream pushbackInputStream;
        InputStream inputStream2 = this.currentStream;
        if (inputStream2 == null) {
            this.currentStream = inputStream;
            this.sData = null;
            this.sDataObjectCount = 0;
        } else if (inputStream2 != inputStream) {
            this.currentStream = inputStream;
            this.sData = null;
            this.sDataObjectCount = 0;
        }
        try {
            ASN1Set aSN1Set = this.sData;
            if (aSN1Set != null) {
                if (this.sDataObjectCount != aSN1Set.elements.length) {
                    return getCertificate();
                }
                this.sData = null;
                this.sDataObjectCount = 0;
                return null;
            }
            if (inputStream.markSupported()) {
                pushbackInputStream = inputStream;
            } else {
                pushbackInputStream = new PushbackInputStream(inputStream);
            }
            if (inputStream.markSupported()) {
                pushbackInputStream.mark(1);
            }
            int read = pushbackInputStream.read();
            if (read == -1) {
                return null;
            }
            if (inputStream.markSupported()) {
                pushbackInputStream.reset();
            } else {
                ((PushbackInputStream) pushbackInputStream).unread(read);
            }
            if (read != 48) {
                return getCertificate(PEM_CERT_PARSER.readPEMObject(pushbackInputStream));
            }
            return getCertificate(ASN1Sequence.getInstance(new ASN1InputStream(pushbackInputStream).readObject()));
        } catch (Exception e) {
            throw new ExCertificateException("parsing issue: " + e.getMessage(), e);
        }
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final Collection engineGenerateCertificates(InputStream inputStream) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            Certificate engineGenerateCertificate = engineGenerateCertificate(inputStream);
            if (engineGenerateCertificate != null) {
                arrayList.add(engineGenerateCertificate);
            } else {
                return arrayList;
            }
        }
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final Iterator engineGetCertPathEncodings() {
        return PKIXCertPath.certPathEncodings.iterator();
    }

    public final X509CRLObject getCRL(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence == null) {
            return null;
        }
        if (aSN1Sequence.size() > 1 && (aSN1Sequence.getObjectAt(0) instanceof ASN1ObjectIdentifier) && aSN1Sequence.getObjectAt(0).equals(PKCSObjectIdentifiers.signedData)) {
            ASN1Set aSN1Set = SignedData.getInstance(ASN1Sequence.getInstance((ASN1TaggedObject) aSN1Sequence.getObjectAt(1), true)).crls;
            this.sCrlData = aSN1Set;
            if (aSN1Set == null) {
                return null;
            }
            int i = this.sCrlDataObjectCount;
            ASN1Encodable[] aSN1EncodableArr = aSN1Set.elements;
            if (i >= aSN1EncodableArr.length) {
                return null;
            }
            this.sCrlDataObjectCount = i + 1;
            return new X509CRLObject(this.bcHelper, CertificateList.getInstance(aSN1EncodableArr[i]));
        }
        return new X509CRLObject(this.bcHelper, CertificateList.getInstance(aSN1Sequence));
    }

    public final Certificate getCertificate(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence == null) {
            return null;
        }
        if (aSN1Sequence.size() > 1 && (aSN1Sequence.getObjectAt(0) instanceof ASN1ObjectIdentifier) && aSN1Sequence.getObjectAt(0).equals(PKCSObjectIdentifiers.signedData)) {
            this.sData = SignedData.getInstance(ASN1Sequence.getInstance((ASN1TaggedObject) aSN1Sequence.getObjectAt(1), true)).certificates;
            return getCertificate();
        }
        return new X509CertificateObject(this.bcHelper, com.android.org.bouncycastle.asn1.x509.Certificate.getInstance(aSN1Sequence));
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final CertPath engineGenerateCertPath(InputStream inputStream, String str) {
        return new PKIXCertPath(inputStream, str);
    }

    @Override // java.security.cert.CertificateFactorySpi
    public final CertPath engineGenerateCertPath(List list) {
        for (Object obj : list) {
            if (obj != null && !(obj instanceof X509Certificate)) {
                throw new CertificateException("list contains non X509Certificate object while creating CertPath\n" + obj.toString());
            }
        }
        return new PKIXCertPath(list);
    }

    public final Certificate getCertificate() {
        ASN1Encodable aSN1Encodable;
        if (this.sData == null) {
            return null;
        }
        do {
            int i = this.sDataObjectCount;
            ASN1Encodable[] aSN1EncodableArr = this.sData.elements;
            if (i >= aSN1EncodableArr.length) {
                return null;
            }
            this.sDataObjectCount = i + 1;
            aSN1Encodable = aSN1EncodableArr[i];
        } while (!(aSN1Encodable instanceof ASN1Sequence));
        return new X509CertificateObject(this.bcHelper, com.android.org.bouncycastle.asn1.x509.Certificate.getInstance(aSN1Encodable));
    }
}
