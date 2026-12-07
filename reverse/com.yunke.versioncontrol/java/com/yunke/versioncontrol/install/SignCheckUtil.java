package com.yunke.versioncontrol.install;
public class SignCheckUtil {
    private static final String TAG = "sign";
    private String cer;
    private android.content.Context context;
    private String md5RealCer;
    private String sha1RealCer;
    private String type;

    public SignCheckUtil(android.content.Context p2, String p3)
    {
        this.cer = 0;
        this.sha1RealCer = "签名SHA1值";
        this.md5RealCer = "签名MD5";
        this.context = p2;
        this.type = p3;
        return;
    }

    private String byte2HexFormatted(byte[] p8)
    {
        StringBuilder v0_1 = new StringBuilder((p8.length * 2));
        int v1_2 = 0;
        while (v1_2 < p8.length) {
            int v3_1 = Integer.toHexString(p8[v1_2]);
            int v4 = v3_1.length();
            if (v4 == 1) {
                v3_1 = "0".concat(v3_1);
            }
            if (v4 > 2) {
                v3_1 = v3_1.substring((v4 - 2), v4);
            }
            v0_1.append(v3_1.toUpperCase());
            if (v1_2 < (p8.length - 1)) {
                v0_1.append(58);
            }
            v1_2++;
        }
        return v0_1.toString();
    }

    public boolean check()
    {
        if ((this.sha1RealCer != null) || (this.md5RealCer != null)) {
            this.cer = this.getCertificateSHA1Fingerprint();
            if (((android.text.TextUtils.equals(this.type, "SHA1")) && (this.cer.equals(this.sha1RealCer))) || ((android.text.TextUtils.equals(this.type, "MD5")) && (this.cer.equals(this.md5RealCer)))) {
                return 1;
            }
        }
        return 0;
    }

    public String getCertificateSHA1Fingerprint()
    {
        String v0_5 = this.context.getPackageManager();
        String vtmp2 = this.context.getPackageName();
        String v0_2;
        if (android.os.Build$VERSION.SDK_INT <= 28) {
            v0_2 = v0_5.getPackageInfo(vtmp2, 64).signatures;
            String v0_12 = this.byte2HexFormatted(java.security.MessageDigest.getInstance(this.type).digest(((java.security.cert.X509Certificate) java.security.cert.CertificateFactory.getInstance("X509").generateCertificate(new java.io.ByteArrayInputStream(v0_2[0].toByteArray()))).getEncoded()));
        } else {
            v0_2 = com.bumptech.glide.load.resource.a.s(com.bumptech.glide.load.resource.a.d(this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 134217728)));
        }
        return v0_12.trim();
    }
}
