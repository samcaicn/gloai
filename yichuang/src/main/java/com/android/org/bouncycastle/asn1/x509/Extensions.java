package com.android.org.bouncycastle.asn1.x509;

import com.android.org.bouncycastle.asn1.ASN1Boolean;
import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1EncodableVector;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public final class Extensions extends ASN1Object {
    public Hashtable extensions;
    public Vector ordering;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.android.org.bouncycastle.asn1.x509.Extensions, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.android.org.bouncycastle.asn1.x509.Extension, java.lang.Object] */
    public static Extensions getInstance(ASN1Encodable aSN1Encodable) {
        Extension extension;
        if (aSN1Encodable instanceof Extensions) {
            return (Extensions) aSN1Encodable;
        }
        if (aSN1Encodable == null) {
            return null;
        }
        ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(aSN1Encodable);
        var obj = new Object();
        obj.extensions = new Hashtable();
        obj.ordering = new Vector();
        Enumeration objects = aSN1Sequence.getObjects();
        while (objects.hasMoreElements()) {
            Object nextElement = objects.nextElement();
            ASN1ObjectIdentifier aSN1ObjectIdentifier = Extension.keyUsage;
            if (nextElement instanceof Extension) {
                extension = (Extension) nextElement;
            } else if (nextElement != null) {
                ASN1Sequence aSN1Sequence2 = ASN1Sequence.getInstance(nextElement);
                var obj2 = new Object();
                if (aSN1Sequence2.size() == 2) {
                    obj2.extnId = ASN1ObjectIdentifier.getInstance(aSN1Sequence2.getObjectAt(0));
                    obj2.critical = false;
                    obj2.value = ASN1OctetString.getInstance(aSN1Sequence2.getObjectAt(1));
                } else if (aSN1Sequence2.size() == 3) {
                    obj2.extnId = ASN1ObjectIdentifier.getInstance(aSN1Sequence2.getObjectAt(0));
                    obj2.critical = ASN1Boolean.getInstance(aSN1Sequence2.getObjectAt(1)).isTrue();
                    obj2.value = ASN1OctetString.getInstance(aSN1Sequence2.getObjectAt(2));
                } else {
                    throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence2.size());
                }
                extension = obj2;
            } else {
                extension = null;
            }
            boolean containsKey = obj.extensions.containsKey(extension.extnId);
            ASN1ObjectIdentifier aSN1ObjectIdentifier2 = extension.extnId;
            if (!containsKey) {
                obj.extensions.put(aSN1ObjectIdentifier2, extension);
                obj.ordering.addElement(aSN1ObjectIdentifier2);
            } else {
                throw new IllegalArgumentException("repeated extension found: " + aSN1ObjectIdentifier2);
            }
        }
        return obj;
    }

    public final Extension getExtension(ASN1ObjectIdentifier aSN1ObjectIdentifier) {
        return (Extension) this.extensions.get(aSN1ObjectIdentifier);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.android.org.bouncycastle.asn1.ASN1Sequence, com.android.org.bouncycastle.asn1.DERSequence, com.android.org.bouncycastle.asn1.ASN1Primitive] */
    @Override // com.android.org.bouncycastle.asn1.ASN1Encodable
    public final ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(this.ordering.size());
        Enumeration elements = this.ordering.elements();
        while (elements.hasMoreElements()) {
            aSN1EncodableVector.add((Extension) this.extensions.get((ASN1ObjectIdentifier) elements.nextElement()));
        }
        var aSN1Sequence = new ASN1Sequence(aSN1EncodableVector);
        aSN1Sequence.bodyLength = -1;
        return aSN1Sequence;
    }
}
