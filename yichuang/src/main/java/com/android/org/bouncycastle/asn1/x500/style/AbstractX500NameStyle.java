package com.android.org.bouncycastle.asn1.x500.style;

import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.x500.RDN;
import com.android.org.bouncycastle.asn1.x500.X500Name;
import java.util.Enumeration;
import java.util.Hashtable;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class AbstractX500NameStyle {
    public static boolean areEqual(X500Name x500Name, X500Name x500Name2) {
        RDN[] rDNs = x500Name.getRDNs();
        RDN[] rDNs2 = x500Name2.getRDNs();
        if (rDNs.length != rDNs2.length) {
            return false;
        }
        boolean z = (rDNs[0].getFirst() != null && rDNs2[0].getFirst() != null) ? !rDNs[0].getFirst().type.equals((ASN1Primitive) rDNs2[0].getFirst().type) : false;
        for (int i = 0; i != rDNs.length; i++) {
            RDN rdn = rDNs[i];
            if (z) {
                for (int length = rDNs2.length - 1; length >= 0; length--) {
                    RDN rdn2 = rDNs2[length];
                    if (rdn2 != null && IETFUtils.rDNAreEqual(rdn, rdn2)) {
                        rDNs2[length] = null;
                    }
                }
                return false;
            }
            for (int i2 = 0; i2 != rDNs2.length; i2++) {
                RDN rdn3 = rDNs2[i2];
                if (rdn3 != null && IETFUtils.rDNAreEqual(rdn, rdn3)) {
                    rDNs2[i2] = null;
                }
            }
            return false;
        }
        return true;
    }

    public static Hashtable copyHashTable(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            Object nextElement = keys.nextElement();
            hashtable2.put(nextElement, hashtable.get(nextElement));
        }
        return hashtable2;
    }

    public abstract String toString(X500Name x500Name);
}
