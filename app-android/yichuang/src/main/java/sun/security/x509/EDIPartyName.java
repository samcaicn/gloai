package sun.security.x509;

import java.io.IOException;
import sun.security.util.DerInputStream;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class EDIPartyName implements GeneralNameInterface {
    private static final byte TAG_ASSIGNER = 0;
    private static final byte TAG_PARTYNAME = 1;
    private String assigner;
    private int myhash;
    private String party;

    public EDIPartyName(String assignerName, String partyName) {
        this.assigner = null;
        this.party = null;
        this.myhash = -1;
        this.assigner = assignerName;
        this.party = partyName;
    }

    public EDIPartyName(String partyName) {
        this.assigner = null;
        this.party = null;
        this.myhash = -1;
        this.party = partyName;
    }

    public EDIPartyName(DerValue derValue) throws IOException {
        this.assigner = null;
        this.party = null;
        this.myhash = -1;
        DerInputStream in = new DerInputStream(derValue.toByteArray());
        DerValue[] seq = in.getSequence(2);
        int len = seq.length;
        if (len < 1 || len > 2) {
            throw new IOException("Invalid encoding of EDIPartyName");
        }
        for (int i = 0; i < len; i++) {
            DerValue opt = seq[i];
            if (opt.isContextSpecific((byte) 0) && !opt.isConstructed()) {
                if (this.assigner != null) {
                    throw new IOException("Duplicate nameAssigner found in EDIPartyName");
                }
                opt = opt.data.getDerValue();
                this.assigner = opt.getAsString();
            }
            if (opt.isContextSpecific((byte) 1) && !opt.isConstructed()) {
                if (this.party != null) {
                    throw new IOException("Duplicate partyName found in EDIPartyName");
                }
                this.party = opt.data.getDerValue().getAsString();
            }
        }
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int getType() {
        return 5;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public void encode(DerOutputStream out) throws IOException {
        DerOutputStream tagged = new DerOutputStream();
        DerOutputStream tmp = new DerOutputStream();
        if (this.assigner != null) {
            DerOutputStream tmp2 = new DerOutputStream();
            tmp2.putPrintableString(this.assigner);
            tagged.write(DerValue.createTag(Byte.MIN_VALUE, false, (byte) 0), tmp2);
        }
        if (this.party == null) {
            throw new IOException("Cannot have null partyName");
        }
        tmp.putPrintableString(this.party);
        tagged.write(DerValue.createTag(Byte.MIN_VALUE, false, (byte) 1), tmp);
        out.write((byte) 48, tagged);
    }

    public String getAssignerName() {
        return this.assigner;
    }

    public String getPartyName() {
        return this.party;
    }

    public boolean equals(Object other) {
        if (!(other instanceof EDIPartyName)) {
            return false;
        }
        String otherAssigner = ((EDIPartyName) other).assigner;
        if (this.assigner == null) {
            if (otherAssigner != null) {
                return false;
            }
        } else if (!this.assigner.equals(otherAssigner)) {
            return false;
        }
        String otherParty = ((EDIPartyName) other).party;
        return this.party == null ? otherParty == null : this.party.equals(otherParty);
    }

    public int hashCode() {
        if (this.myhash == -1) {
            this.myhash = (this.party == null ? 1 : this.party.hashCode()) + 37;
            if (this.assigner != null) {
                this.myhash = (this.myhash * 37) + this.assigner.hashCode();
            }
        }
        return this.myhash;
    }

    public String toString() {
        return "EDIPartyName: " + (this.assigner == null ? String.EMPTY : "  nameAssigner = " + this.assigner + ",") + "  partyName = " + this.party;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int constrains(GeneralNameInterface inputName) throws UnsupportedOperationException {
        if (inputName == null) {
            return -1;
        }
        int constraintType = inputName.getType();
        if (constraintType != 5) {
            return -1;
        }
        throw new UnsupportedOperationException("Narrowing, widening, and matching of names not supported for EDIPartyName");
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int subtreeDepth() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("subtreeDepth() not supported for EDIPartyName");
    }
}
