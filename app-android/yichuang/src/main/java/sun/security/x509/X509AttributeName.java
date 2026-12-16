package sun.security.x509;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class X509AttributeName {
    private static final char SEPARATOR = '.';
    private String prefix;
    private String suffix;

    public X509AttributeName(String name) {
        this.prefix = null;
        this.suffix = null;
        int i = name.indexOf(46);
        if (i < 0) {
            this.prefix = name;
        } else {
            this.prefix = name.substring(0, i);
            this.suffix = name.substring(i + 1);
        }
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getSuffix() {
        return this.suffix;
    }
}
