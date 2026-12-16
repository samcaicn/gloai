package java.security;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Vector;

@Deprecated(forRemoval = true, since = "1.2")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public abstract class Identity implements Principal, Serializable {
    private static final long serialVersionUID = 3609922007826600659L;
    Vector<Certificate> certificates;
    String info;
    private String name;
    private PublicKey publicKey;
    IdentityScope scope;

    /* JADX INFO: Access modifiers changed from: protected */
    public Identity() {
        this("restoring...");
    }

    public Identity(String name, IdentityScope scope) throws KeyManagementException {
        this(name);
        if (scope != null) {
            scope.addIdentity(this);
        }
        this.scope = scope;
    }

    public Identity(String name) {
        this.info = "No further information available.";
        this.name = name;
    }

    @Override // java.security.Principal
    public final String getName() {
        return this.name;
    }

    public final IdentityScope getScope() {
        return this.scope;
    }

    public PublicKey getPublicKey() {
        return this.publicKey;
    }

    public void setPublicKey(PublicKey key) throws KeyManagementException {
        check("setIdentityPublicKey");
        this.publicKey = key;
        this.certificates = new Vector<>();
    }

    public void setInfo(String info) {
        check("setIdentityInfo");
        this.info = info;
    }

    public String getInfo() {
        return this.info;
    }

    public void addCertificate(Certificate certificate) throws KeyManagementException {
        check("addIdentityCertificate");
        if (this.certificates == null) {
            this.certificates = new Vector<>();
        }
        if (this.publicKey != null) {
            if (!keyEquals(this.publicKey, certificate.getPublicKey())) {
                throw new KeyManagementException("public key different from cert public key");
            }
        } else {
            this.publicKey = certificate.getPublicKey();
        }
        this.certificates.addElement(certificate);
    }

    private boolean keyEquals(PublicKey aKey, PublicKey anotherKey) {
        String aKeyFormat = aKey.getFormat();
        String anotherKeyFormat = anotherKey.getFormat();
        if ((anotherKeyFormat == null) ^ (aKeyFormat == null)) {
            return false;
        }
        if (aKeyFormat == null || anotherKeyFormat == null || aKeyFormat.equalsIgnoreCase(anotherKeyFormat)) {
            return Arrays.equals(aKey.getEncoded(), anotherKey.getEncoded());
        }
        return false;
    }

    public void removeCertificate(Certificate certificate) throws KeyManagementException {
        check("removeIdentityCertificate");
        if (this.certificates != null) {
            if (certificate == null || !this.certificates.contains(certificate)) {
                throw new KeyManagementException();
            }
            this.certificates.removeElement(certificate);
        }
    }

    public Certificate[] certificates() {
        if (this.certificates == null) {
            return new Certificate[0];
        }
        int len = this.certificates.size();
        Certificate[] certs = new Certificate[len];
        this.certificates.copyInto(certs);
        return certs;
    }

    @Override // java.security.Principal
    public final boolean equals(Object identity) {
        if (identity == this) {
            return true;
        }
        if (identity instanceof Identity) {
            Identity i = (Identity) identity;
            if (fullName().equals(i.fullName())) {
                return true;
            }
            return identityEquals(i);
        }
        return false;
    }

    protected boolean identityEquals(Identity identity) {
        if (!this.name.equalsIgnoreCase(identity.name)) {
            return false;
        }
        if ((this.publicKey == null) ^ (identity.publicKey == null)) {
            return false;
        }
        return this.publicKey == null || identity.publicKey == null || this.publicKey.equals(identity.publicKey);
    }

    String fullName() {
        String parsable = this.name;
        if (this.scope != null) {
            return parsable + "." + this.scope.getName();
        }
        return parsable;
    }

    @Override // java.security.Principal
    public String toString() {
        check("printIdentity");
        String printable = this.name;
        if (this.scope != null) {
            return printable + "[" + this.scope.getName() + "]";
        }
        return printable;
    }

    public String toString(boolean detailed) {
        String out = toString();
        if (detailed) {
            String out2 = ((out + "\n") + printKeys()) + "\n" + printCertificates();
            if (this.info != null) {
                return out2 + "\n\t" + this.info;
            }
            return out2 + "\n\tno additional information available.";
        }
        return out;
    }

    String printKeys() {
        if (this.publicKey != null) {
            return "\tpublic key initialized";
        }
        return "\tno public key";
    }

    String printCertificates() {
        if (this.certificates != null) {
            String out = String.EMPTY + "\tcertificates: \n";
            int i = 1;
            Iterator<Certificate> it = this.certificates.iterator();
            while (it.hasNext()) {
                Certificate cert = it.next();
                out = (out + "\tcertificate " + i + "\tfor  : " + ((Object) cert.getPrincipal()) + "\n") + "\t\t\tfrom : " + ((Object) cert.getGuarantor()) + "\n";
                i++;
            }
            return out;
        }
        return "\tno certificates";
    }

    @Override // java.security.Principal
    public int hashCode() {
        return this.name.hashCode();
    }

    private static void check(String directive) {
        SecurityManager security = System.getSecurityManager();
        if (security != null) {
            security.checkSecurityAccess(directive);
        }
    }
}
