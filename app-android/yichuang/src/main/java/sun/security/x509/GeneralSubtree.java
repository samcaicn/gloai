package sun.security.x509;

import java.io.IOException;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class GeneralSubtree {
    private static final int MIN_DEFAULT = 0;
    private static final byte TAG_MAX = 1;
    private static final byte TAG_MIN = 0;
    private int maximum;
    private int minimum;
    private int myhash = -1;
    private GeneralName name;

    public GeneralSubtree(GeneralName name, int min, int max) {
        this.minimum = 0;
        this.maximum = -1;
        this.name = name;
        this.minimum = min;
        this.maximum = max;
    }

    public GeneralSubtree(DerValue val) throws IOException {
        this.minimum = 0;
        this.maximum = -1;
        if (val.tag != 48) {
            throw new IOException("Invalid encoding for GeneralSubtree.");
        }
        this.name = new GeneralName(val.data.getDerValue(), true);
        while (val.data.available() != 0) {
            DerValue opt = val.data.getDerValue();
            if (opt.isContextSpecific((byte) 0) && !opt.isConstructed()) {
                opt.resetTag((byte) 2);
                this.minimum = opt.getInteger();
            } else if (opt.isContextSpecific((byte) 1) && !opt.isConstructed()) {
                opt.resetTag((byte) 2);
                this.maximum = opt.getInteger();
            } else {
                throw new IOException("Invalid encoding of GeneralSubtree.");
            }
        }
    }

    public GeneralName getName() {
        return this.name;
    }

    public int getMinimum() {
        return this.minimum;
    }

    public int getMaximum() {
        return this.maximum;
    }

    public String toString() {
        String s;
        String s2 = "\n   GeneralSubtree: [\n    GeneralName: " + (this.name == null ? String.EMPTY : this.name.toString()) + "\n    Minimum: " + this.minimum;
        if (this.maximum == -1) {
            s = s2 + "\t    Maximum: undefined";
        } else {
            s = s2 + "\t    Maximum: " + this.maximum;
        }
        return s + "    ]\n";
    }

    public boolean equals(Object other) {
        if (!(other instanceof GeneralSubtree)) {
            return false;
        }
        GeneralSubtree otherGS = (GeneralSubtree) other;
        if (this.name == null) {
            if (otherGS.name != null) {
                return false;
            }
        } else if (!this.name.equals(otherGS.name)) {
            return false;
        }
        return this.minimum == otherGS.minimum && this.maximum == otherGS.maximum;
    }

    public int hashCode() {
        if (this.myhash == -1) {
            this.myhash = 17;
            if (this.name != null) {
                this.myhash = (this.myhash * 37) + this.name.hashCode();
            }
            if (this.minimum != 0) {
                this.myhash = (this.myhash * 37) + this.minimum;
            }
            if (this.maximum != -1) {
                this.myhash = (this.myhash * 37) + this.maximum;
            }
        }
        return this.myhash;
    }

    public void encode(DerOutputStream out) throws IOException {
        DerOutputStream seq = new DerOutputStream();
        this.name.encode(seq);
        if (this.minimum != 0) {
            DerOutputStream tmp = new DerOutputStream();
            tmp.putInteger(this.minimum);
            seq.writeImplicit(DerValue.createTag(Byte.MIN_VALUE, false, (byte) 0), tmp);
        }
        if (this.maximum != -1) {
            DerOutputStream tmp2 = new DerOutputStream();
            tmp2.putInteger(this.maximum);
            seq.writeImplicit(DerValue.createTag(Byte.MIN_VALUE, false, (byte) 1), tmp2);
        }
        out.write((byte) 48, seq);
    }
}
