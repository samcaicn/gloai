package sun.security.x509;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import sun.security.util.DerInputStream;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;
import sun.security.util.ObjectIdentifier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class OtherName implements GeneralNameInterface {
    private static final byte TAG_VALUE = 0;
    private GeneralNameInterface gni;
    private int myhash = -1;
    private String name;
    private byte[] nameValue;
    private ObjectIdentifier oid;

    public OtherName(ObjectIdentifier oid, byte[] value) throws IOException {
        this.nameValue = null;
        this.gni = null;
        if (oid == null || value == null) {
            throw new NullPointerException("parameters may not be null");
        }
        this.oid = oid;
        this.nameValue = value;
        this.gni = getGNI(oid, value);
        if (this.gni != null) {
            this.name = this.gni.toString();
        } else {
            this.name = "Unrecognized ObjectIdentifier: " + oid.toString();
        }
    }

    public OtherName(DerValue derValue) throws IOException {
        this.nameValue = null;
        this.gni = null;
        DerInputStream in = derValue.toDerInputStream();
        this.oid = in.getOID();
        DerValue val = in.getDerValue();
        this.nameValue = val.toByteArray();
        this.gni = getGNI(this.oid, this.nameValue);
        if (this.gni != null) {
            this.name = this.gni.toString();
        } else {
            this.name = "Unrecognized ObjectIdentifier: " + this.oid.toString();
        }
    }

    public ObjectIdentifier getOID() {
        return this.oid;
    }

    public byte[] getNameValue() {
        return (byte[]) this.nameValue.clone();
    }

    private GeneralNameInterface getGNI(ObjectIdentifier oid, byte[] nameValue) throws IOException {
        try {
            Class<?> extClass = OIDMap.getClass(oid);
            if (extClass == null) {
                return null;
            }
            Class<?>[] params = {Object.class};
            Constructor<?> cons = extClass.getConstructor(params);
            Object[] passed = {nameValue};
            GeneralNameInterface gni = (GeneralNameInterface) cons.newInstance(passed);
            return gni;
        } catch (Exception e) {
            throw new IOException("Instantiation error: " + ((Object) e), e);
        }
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int getType() {
        return 0;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public void encode(DerOutputStream out) throws IOException {
        if (this.gni != null) {
            this.gni.encode(out);
            return;
        }
        DerOutputStream tmp = new DerOutputStream();
        tmp.putOID(this.oid);
        tmp.write(DerValue.createTag(Byte.MIN_VALUE, true, (byte) 0), this.nameValue);
        out.write((byte) 48, tmp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OtherName)) {
            return false;
        }
        OtherName otherOther = (OtherName) other;
        if (!otherOther.oid.equals((Object) this.oid)) {
            return false;
        }
        try {
            GeneralNameInterface otherGNI = getGNI(otherOther.oid, otherOther.nameValue);
            if (otherGNI != null) {
                try {
                    return otherGNI.constrains(this) == 0;
                } catch (UnsupportedOperationException e) {
                    return false;
                }
            }
            boolean result = Arrays.equals(this.nameValue, otherOther.nameValue);
            return result;
        } catch (IOException e2) {
            return false;
        }
    }

    public int hashCode() {
        if (this.myhash == -1) {
            this.myhash = this.oid.hashCode() + 37;
            for (int i = 0; i < this.nameValue.length; i++) {
                this.myhash = (this.myhash * 37) + this.nameValue[i];
            }
        }
        int i2 = this.myhash;
        return i2;
    }

    public String toString() {
        return "Other-Name: " + this.name;
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int constrains(GeneralNameInterface inputName) {
        if (inputName == null) {
            return -1;
        }
        int constraintType = inputName.getType();
        if (constraintType != 0) {
            return -1;
        }
        throw new UnsupportedOperationException("Narrowing, widening, and matching are not supported for OtherName.");
    }

    @Override // sun.security.x509.GeneralNameInterface
    public int subtreeDepth() {
        throw new UnsupportedOperationException("subtreeDepth() not supported for generic OtherName");
    }
}
