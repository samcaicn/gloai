package sun.security.provider.certpath;

import java.security.cert.X509Certificate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class BuildStep {
    public static final int BACK = 2;
    public static final int FAIL = 4;
    public static final int FOLLOW = 3;
    public static final int POSSIBLE = 1;
    public static final int SUCCEED = 5;
    private X509Certificate cert;
    private int result;
    private Throwable throwable;
    private Vertex vertex;

    public BuildStep(Vertex vtx, int res) {
        this.vertex = vtx;
        if (this.vertex != null) {
            this.cert = this.vertex.getCertificate();
            this.throwable = this.vertex.getThrowable();
        }
        this.result = res;
    }

    public Vertex getVertex() {
        return this.vertex;
    }

    public X509Certificate getCertificate() {
        return this.cert;
    }

    public String getIssuerName() {
        return getIssuerName(null);
    }

    public String getIssuerName(String defaultName) {
        return this.cert == null ? defaultName : this.cert.getIssuerX500Principal().toString();
    }

    public String getSubjectName() {
        return getSubjectName(null);
    }

    public String getSubjectName(String defaultName) {
        return this.cert == null ? defaultName : this.cert.getSubjectX500Principal().toString();
    }

    public Throwable getThrowable() {
        return this.throwable;
    }

    public int getResult() {
        return this.result;
    }

    public String resultToString(int res) {
        switch (res) {
            case 1:
                return "Certificate to be tried.\n";
            case 2:
                return "Certificate backed out since path does not satisfy build requirements.\n";
            case 3:
                return "Certificate satisfies conditions.\n";
            case 4:
                return "Certificate backed out since path does not satisfy conditions.\n";
            case 5:
                return "Certificate satisfies conditions.\n";
            default:
                return "Internal error: Invalid step result value.\n";
        }
    }

    public String toString() {
        switch (this.result) {
            case 1:
            case 3:
            case 5:
                String out = resultToString(this.result);
                return out;
            case 2:
            case 4:
                String out2 = resultToString(this.result);
                return out2 + this.vertex.throwableToString();
            default:
                return "Internal Error: Invalid step result\n";
        }
    }

    public String verboseToString() {
        String out = resultToString(getResult());
        switch (this.result) {
            case 2:
            case 4:
                out = out + this.vertex.throwableToString();
                break;
            case 3:
            case 5:
                out = out + this.vertex.moreToString();
                break;
        }
        return out + "Certificate contains:\n" + this.vertex.certToString();
    }

    public String fullToString() {
        return resultToString(getResult()) + this.vertex.toString();
    }
}
