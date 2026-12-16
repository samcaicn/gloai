package sun.security.pkcs;

import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.Hashtable;
import sun.security.util.DerEncoder;
import sun.security.util.DerInputStream;
import sun.security.util.DerOutputStream;
import sun.security.util.DerValue;
import sun.security.util.ObjectIdentifier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class PKCS9Attributes {
    private final Hashtable<ObjectIdentifier, PKCS9Attribute> attributes;
    private final byte[] derEncoding;
    private boolean ignoreUnsupportedAttributes;
    private final Hashtable<ObjectIdentifier, ObjectIdentifier> permittedAttributes;

    public PKCS9Attributes(ObjectIdentifier[] permittedAttributes, DerInputStream in) throws IOException {
        this.attributes = new Hashtable<>(3);
        this.ignoreUnsupportedAttributes = false;
        if (permittedAttributes != null) {
            this.permittedAttributes = new Hashtable<>(permittedAttributes.length);
            for (int i = 0; i < permittedAttributes.length; i++) {
                this.permittedAttributes.put(permittedAttributes[i], permittedAttributes[i]);
            }
        } else {
            this.permittedAttributes = null;
        }
        this.derEncoding = decode(in);
    }

    public PKCS9Attributes(DerInputStream in) throws IOException {
        this(in, false);
    }

    public PKCS9Attributes(DerInputStream in, boolean ignoreUnsupportedAttributes) throws IOException {
        this.attributes = new Hashtable<>(3);
        this.ignoreUnsupportedAttributes = false;
        this.ignoreUnsupportedAttributes = ignoreUnsupportedAttributes;
        this.derEncoding = decode(in);
        this.permittedAttributes = null;
    }

    public PKCS9Attributes(PKCS9Attribute[] attribs) throws IllegalArgumentException, IOException {
        this.attributes = new Hashtable<>(3);
        this.ignoreUnsupportedAttributes = false;
        for (int i = 0; i < attribs.length; i++) {
            ObjectIdentifier oid = attribs[i].getOID();
            if (this.attributes.containsKey(oid)) {
                throw new IllegalArgumentException("PKCSAttribute " + ((Object) attribs[i].getOID()) + " duplicated while constructing PKCS9Attributes.");
            }
            this.attributes.put(oid, attribs[i]);
        }
        this.derEncoding = generateDerEncoding();
        this.permittedAttributes = null;
    }

    private byte[] decode(DerInputStream in) throws IOException {
        PKCS9Attribute attrib;
        ObjectIdentifier oid;
        DerValue val = in.getDerValue();
        byte[] derEncoding = val.toByteArray();
        derEncoding[0] = 49;
        DerInputStream derIn = new DerInputStream(derEncoding);
        DerValue[] derVals = derIn.getSet(3, true);
        boolean reuseEncoding = true;
        for (DerValue derValue : derVals) {
            try {
                attrib = new PKCS9Attribute(derValue);
                oid = attrib.getOID();
            } catch (ParsingException e) {
                if (this.ignoreUnsupportedAttributes) {
                    reuseEncoding = false;
                } else {
                    throw e;
                }
            }
            if (this.attributes.get(oid) != null) {
                throw new IOException("Duplicate PKCS9 attribute: " + ((Object) oid));
            }
            if (this.permittedAttributes != null && !this.permittedAttributes.containsKey(oid)) {
                throw new IOException("Attribute " + ((Object) oid) + " not permitted in this attribute set");
            }
            this.attributes.put(oid, attrib);
        }
        return reuseEncoding ? derEncoding : generateDerEncoding();
    }

    public void encode(byte tag, OutputStream out) throws IOException {
        out.write(tag);
        out.write(this.derEncoding, 1, this.derEncoding.length - 1);
    }

    private byte[] generateDerEncoding() throws IOException {
        DerOutputStream out = new DerOutputStream();
        Object[] attribVals = this.attributes.values().toArray();
        out.putOrderedSetOf((byte) 49, castToDerEncoder(attribVals));
        return out.toByteArray();
    }

    public byte[] getDerEncoding() throws IOException {
        return (byte[]) this.derEncoding.clone();
    }

    public PKCS9Attribute getAttribute(ObjectIdentifier oid) {
        return this.attributes.get(oid);
    }

    public PKCS9Attribute getAttribute(String name) {
        return this.attributes.get(PKCS9Attribute.getOID(name));
    }

    public PKCS9Attribute[] getAttributes() {
        PKCS9Attribute[] attribs = new PKCS9Attribute[this.attributes.size()];
        int j = 0;
        for (int i = 1; i < PKCS9Attribute.PKCS9_OIDS.length && j < attribs.length; i++) {
            if (PKCS9Attribute.PKCS9_OIDS[i] != null) {
                attribs[j] = getAttribute(PKCS9Attribute.PKCS9_OIDS[i]);
                if (attribs[j] != null) {
                    j++;
                }
            }
        }
        return attribs;
    }

    public Object getAttributeValue(ObjectIdentifier oid) throws IOException {
        try {
            Object value = getAttribute(oid).getValue();
            return value;
        } catch (NullPointerException e) {
            throw new IOException("No value found for attribute " + ((Object) oid));
        }
    }

    public Object getAttributeValue(String name) throws IOException {
        ObjectIdentifier oid = PKCS9Attribute.getOID(name);
        if (oid == null) {
            throw new IOException("Attribute name " + name + " not recognized or not supported.");
        }
        return getAttributeValue(oid);
    }

    public String toString() {
        PKCS9Attribute value;
        StringBuilder sb = new StringBuilder(HttpURLConnection.HTTP_OK);
        sb.append("PKCS9 Attributes: [\n\t");
        boolean first = true;
        for (int i = 1; i < PKCS9Attribute.PKCS9_OIDS.length; i++) {
            if (PKCS9Attribute.PKCS9_OIDS[i] != null && (value = getAttribute(PKCS9Attribute.PKCS9_OIDS[i])) != null) {
                if (first) {
                    first = false;
                } else {
                    sb.append(";\n\t");
                }
                sb.append((Object) value);
            }
        }
        sb.append("\n\t] (end PKCS9 Attributes)");
        return sb.toString();
    }

    static DerEncoder[] castToDerEncoder(Object[] objs) {
        DerEncoder[] encoders = new DerEncoder[objs.length];
        for (int i = 0; i < encoders.length; i++) {
            encoders[i] = (DerEncoder) objs[i];
        }
        return encoders;
    }
}
