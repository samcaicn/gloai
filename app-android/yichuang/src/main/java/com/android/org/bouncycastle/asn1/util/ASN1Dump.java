package com.android.org.bouncycastle.asn1.util;

import com.android.org.bouncycastle.asn1.ASN1ApplicationSpecific;
import com.android.org.bouncycastle.asn1.ASN1Boolean;
import com.android.org.bouncycastle.asn1.ASN1Encodable;
import com.android.org.bouncycastle.asn1.ASN1Enumerated;
import com.android.org.bouncycastle.asn1.ASN1External;
import com.android.org.bouncycastle.asn1.ASN1GeneralizedTime;
import com.android.org.bouncycastle.asn1.ASN1Integer;
import com.android.org.bouncycastle.asn1.ASN1Object;
import com.android.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import com.android.org.bouncycastle.asn1.ASN1OctetString;
import com.android.org.bouncycastle.asn1.ASN1Primitive;
import com.android.org.bouncycastle.asn1.ASN1Sequence;
import com.android.org.bouncycastle.asn1.ASN1Set;
import com.android.org.bouncycastle.asn1.ASN1TaggedObject;
import com.android.org.bouncycastle.asn1.ASN1UTCTime;
import com.android.org.bouncycastle.asn1.BERApplicationSpecific;
import com.android.org.bouncycastle.asn1.BEROctetString;
import com.android.org.bouncycastle.asn1.BERSequence;
import com.android.org.bouncycastle.asn1.BERSet;
import com.android.org.bouncycastle.asn1.BERTaggedObject;
import com.android.org.bouncycastle.asn1.DERBMPString;
import com.android.org.bouncycastle.asn1.DERBitString;
import com.android.org.bouncycastle.asn1.DERGraphicString;
import com.android.org.bouncycastle.asn1.DERIA5String;
import com.android.org.bouncycastle.asn1.DERNull;
import com.android.org.bouncycastle.asn1.DERPrintableString;
import com.android.org.bouncycastle.asn1.DERSequence;
import com.android.org.bouncycastle.asn1.DERSet;
import com.android.org.bouncycastle.asn1.DERT61String;
import com.android.org.bouncycastle.asn1.DERUTF8String;
import com.android.org.bouncycastle.asn1.DERVideotexString;
import com.android.org.bouncycastle.asn1.DERVisibleString;
import com.android.org.bouncycastle.asn1.DLApplicationSpecific;
import com.android.org.bouncycastle.util.Arrays;
import com.android.org.bouncycastle.util.Strings;
import com.android.org.bouncycastle.util.encoders.Hex;
import java.io.IOException;
import java.math.BigInteger;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* compiled from: go/retraceme 7406640bb967e6ad70c621869a45840fd121cfa15708e837ed12d8805d611dd1 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/extr/yc_dex_3_039__off1202940_739576.dex */
public abstract class ASN1Dump {
    public static void _dumpAsString(String str, ASN1Primitive aSN1Primitive, StringBuffer stringBuffer) {
        String str2 = Strings.LINE_SEPARATOR;
        if (aSN1Primitive instanceof ASN1Sequence) {
            Enumeration objects = ((ASN1Sequence) aSN1Primitive).getObjects();
            String str3 = str + "    ";
            stringBuffer.append(str);
            if (aSN1Primitive instanceof BERSequence) {
                stringBuffer.append("BER Sequence");
            } else if (aSN1Primitive instanceof DERSequence) {
                stringBuffer.append("DER Sequence");
            } else {
                stringBuffer.append("Sequence");
            }
            stringBuffer.append(str2);
            while (objects.hasMoreElements()) {
                Object nextElement = objects.nextElement();
                if (nextElement != null && !nextElement.equals(DERNull.INSTANCE)) {
                    if (nextElement instanceof ASN1Primitive) {
                        _dumpAsString(str3, (ASN1Primitive) nextElement, stringBuffer);
                    } else {
                        _dumpAsString(str3, ((ASN1Encodable) nextElement).toASN1Primitive(), stringBuffer);
                    }
                } else {
                    stringBuffer.append(str3);
                    stringBuffer.append("NULL");
                    stringBuffer.append(str2);
                }
            }
            return;
        }
        if (aSN1Primitive instanceof ASN1TaggedObject) {
            String str4 = str + "    ";
            stringBuffer.append(str);
            if (aSN1Primitive instanceof BERTaggedObject) {
                stringBuffer.append("BER Tagged [");
            } else {
                stringBuffer.append("Tagged [");
            }
            ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Primitive;
            stringBuffer.append(Integer.toString(aSN1TaggedObject.tagNo));
            stringBuffer.append(']');
            if (!aSN1TaggedObject.explicit) {
                stringBuffer.append(" IMPLICIT ");
            }
            stringBuffer.append(str2);
            _dumpAsString(str4, aSN1TaggedObject.obj.toASN1Primitive(), stringBuffer);
            return;
        }
        if (aSN1Primitive instanceof ASN1Set) {
            ASN1Set aSN1Set = (ASN1Set) aSN1Primitive;
            aSN1Set.getClass();
            String str5 = str + "    ";
            stringBuffer.append(str);
            if (aSN1Primitive instanceof BERSet) {
                stringBuffer.append("BER Set");
            } else if (aSN1Primitive instanceof DERSet) {
                stringBuffer.append("DER Set");
            } else {
                stringBuffer.append("Set");
            }
            stringBuffer.append(str2);
            int i = 0;
            while (true) {
                ASN1Encodable[] aSN1EncodableArr = aSN1Set.elements;
                if (i < aSN1EncodableArr.length) {
                    if (i < aSN1EncodableArr.length) {
                        int i2 = i + 1;
                        ASN1Encodable aSN1Encodable = aSN1EncodableArr[i];
                        if (aSN1Encodable == null) {
                            stringBuffer.append(str5);
                            stringBuffer.append("NULL");
                            stringBuffer.append(str2);
                        } else if (aSN1Encodable instanceof ASN1Primitive) {
                            _dumpAsString(str5, (ASN1Primitive) aSN1Encodable, stringBuffer);
                        } else {
                            _dumpAsString(str5, aSN1Encodable.toASN1Primitive(), stringBuffer);
                        }
                        i = i2;
                    } else {
                        throw new NoSuchElementException();
                    }
                } else {
                    return;
                }
            }
        } else {
            if (aSN1Primitive instanceof ASN1OctetString) {
                ASN1OctetString aSN1OctetString = (ASN1OctetString) aSN1Primitive;
                if (aSN1Primitive instanceof BEROctetString) {
                    StringBuilder m = ASN1Dump$$ExternalSyntheticOutline0.m(str, "BER Constructed Octet String[");
                    m.append(aSN1OctetString.string.length);
                    m.append("] ");
                    stringBuffer.append(m.toString());
                } else {
                    StringBuilder m2 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "DER Octet String[");
                    m2.append(aSN1OctetString.string.length);
                    m2.append("] ");
                    stringBuffer.append(m2.toString());
                }
                stringBuffer.append(str2);
                return;
            }
            if (aSN1Primitive instanceof ASN1ObjectIdentifier) {
                StringBuilder m3 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "ObjectIdentifier(");
                m3.append(((ASN1ObjectIdentifier) aSN1Primitive).identifier);
                m3.append(")");
                m3.append(str2);
                stringBuffer.append(m3.toString());
                return;
            }
            if (aSN1Primitive instanceof ASN1Boolean) {
                StringBuilder m4 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "Boolean(");
                m4.append(((ASN1Boolean) aSN1Primitive).isTrue());
                m4.append(")");
                m4.append(str2);
                stringBuffer.append(m4.toString());
                return;
            }
            if (aSN1Primitive instanceof ASN1Integer) {
                StringBuilder m5 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "Integer(");
                m5.append(((ASN1Integer) aSN1Primitive).getValue());
                m5.append(")");
                m5.append(str2);
                stringBuffer.append(m5.toString());
                return;
            }
            if (aSN1Primitive instanceof DERBitString) {
                DERBitString dERBitString = (DERBitString) aSN1Primitive;
                StringBuilder m6 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "DER Bit String[");
                m6.append(dERBitString.getBytes().length);
                m6.append(", ");
                m6.append(dERBitString.padBits);
                m6.append("] ");
                stringBuffer.append(m6.toString());
                stringBuffer.append(str2);
                return;
            }
            if (aSN1Primitive instanceof DERIA5String) {
                StringBuilder m7 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "IA5String(");
                m7.append(Strings.fromByteArray(((DERIA5String) aSN1Primitive).string));
                m7.append(") ");
                m7.append(str2);
                stringBuffer.append(m7.toString());
                return;
            }
            if (aSN1Primitive instanceof DERUTF8String) {
                StringBuilder m8 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "UTF8String(");
                m8.append(((DERUTF8String) aSN1Primitive).getString());
                m8.append(") ");
                m8.append(str2);
                stringBuffer.append(m8.toString());
                return;
            }
            if (aSN1Primitive instanceof DERPrintableString) {
                StringBuilder m9 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "PrintableString(");
                m9.append(Strings.fromByteArray(((DERPrintableString) aSN1Primitive).string));
                m9.append(") ");
                m9.append(str2);
                stringBuffer.append(m9.toString());
                return;
            }
            if (aSN1Primitive instanceof DERVisibleString) {
                StringBuilder m10 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "VisibleString(");
                m10.append(Strings.fromByteArray(((DERVisibleString) aSN1Primitive).string));
                m10.append(") ");
                m10.append(str2);
                stringBuffer.append(m10.toString());
                return;
            }
            if (aSN1Primitive instanceof DERBMPString) {
                StringBuilder m11 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "BMPString(");
                m11.append(((DERBMPString) aSN1Primitive).getString());
                m11.append(") ");
                m11.append(str2);
                stringBuffer.append(m11.toString());
                return;
            }
            if (aSN1Primitive instanceof DERT61String) {
                StringBuilder m12 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "T61String(");
                m12.append(Strings.fromByteArray(((DERT61String) aSN1Primitive).string));
                m12.append(") ");
                m12.append(str2);
                stringBuffer.append(m12.toString());
                return;
            }
            if (aSN1Primitive instanceof DERGraphicString) {
                StringBuilder m13 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "GraphicString(");
                m13.append(Strings.fromByteArray(((DERGraphicString) aSN1Primitive).string));
                m13.append(") ");
                m13.append(str2);
                stringBuffer.append(m13.toString());
                return;
            }
            if (aSN1Primitive instanceof DERVideotexString) {
                StringBuilder m14 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "VideotexString(");
                m14.append(Strings.fromByteArray(((DERVideotexString) aSN1Primitive).string));
                m14.append(") ");
                m14.append(str2);
                stringBuffer.append(m14.toString());
                return;
            }
            if (aSN1Primitive instanceof ASN1UTCTime) {
                StringBuilder m15 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "UTCTime(");
                m15.append(((ASN1UTCTime) aSN1Primitive).getTime());
                m15.append(") ");
                m15.append(str2);
                stringBuffer.append(m15.toString());
                return;
            }
            if (aSN1Primitive instanceof ASN1GeneralizedTime) {
                StringBuilder m16 = ASN1Dump$$ExternalSyntheticOutline0.m(str, "GeneralizedTime(");
                m16.append(((ASN1GeneralizedTime) aSN1Primitive).getTime());
                m16.append(") ");
                m16.append(str2);
                stringBuffer.append(m16.toString());
                return;
            }
            if (aSN1Primitive instanceof BERApplicationSpecific) {
                stringBuffer.append(outputApplicationSpecific("BER", str, aSN1Primitive, str2));
                return;
            }
            if (aSN1Primitive instanceof DLApplicationSpecific) {
                stringBuffer.append(outputApplicationSpecific("", str, aSN1Primitive, str2));
                return;
            }
            if (aSN1Primitive instanceof ASN1Enumerated) {
                ASN1Enumerated aSN1Enumerated = (ASN1Enumerated) aSN1Primitive;
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("DER Enumerated(");
                aSN1Enumerated.getClass();
                sb.append(new BigInteger(aSN1Enumerated.bytes));
                sb.append(")");
                sb.append(str2);
                stringBuffer.append(sb.toString());
                return;
            }
            if (aSN1Primitive instanceof ASN1External) {
                ASN1External aSN1External = (ASN1External) aSN1Primitive;
                stringBuffer.append(str + "External " + str2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("    ");
                String sb3 = sb2.toString();
                if (aSN1External.directReference != null) {
                    StringBuilder m17 = ASN1Dump$$ExternalSyntheticOutline0.m(sb3, "Direct Reference: ");
                    m17.append(aSN1External.directReference.identifier);
                    m17.append(str2);
                    stringBuffer.append(m17.toString());
                }
                if (aSN1External.indirectReference != null) {
                    StringBuilder m18 = ASN1Dump$$ExternalSyntheticOutline0.m(sb3, "Indirect Reference: ");
                    m18.append(aSN1External.indirectReference.toString());
                    m18.append(str2);
                    stringBuffer.append(m18.toString());
                }
                ASN1Primitive aSN1Primitive2 = aSN1External.dataValueDescriptor;
                if (aSN1Primitive2 != null) {
                    _dumpAsString(sb3, aSN1Primitive2, stringBuffer);
                }
                StringBuilder m19 = ASN1Dump$$ExternalSyntheticOutline0.m(sb3, "Encoding: ");
                m19.append(aSN1External.encoding);
                m19.append(str2);
                stringBuffer.append(m19.toString());
                _dumpAsString(sb3, aSN1External.externalContent, stringBuffer);
                return;
            }
            stringBuffer.append(str + aSN1Primitive.toString() + str2);
        }
    }

    public static String dumpAsString(ASN1Object aSN1Object) {
        StringBuffer stringBuffer = new StringBuffer();
        if (aSN1Object instanceof ASN1Primitive) {
            _dumpAsString("", (ASN1Primitive) aSN1Object, stringBuffer);
        } else if (aSN1Object instanceof ASN1Encodable) {
            _dumpAsString("", aSN1Object.toASN1Primitive(), stringBuffer);
        } else {
            return "unknown object type " + aSN1Object.toString();
        }
        return stringBuffer.toString();
    }

    public static String outputApplicationSpecific(String str, String str2, ASN1Primitive aSN1Primitive, String str3) {
        ASN1ApplicationSpecific aSN1ApplicationSpecific = ASN1ApplicationSpecific.getInstance(aSN1Primitive);
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = aSN1ApplicationSpecific.isConstructed;
        int i = aSN1ApplicationSpecific.tag;
        if (z) {
            try {
                ASN1Sequence aSN1Sequence = ASN1Sequence.getInstance(aSN1ApplicationSpecific.getObject());
                stringBuffer.append(str2 + str + " ApplicationSpecific[" + i + "]" + str3);
                Enumeration objects = aSN1Sequence.getObjects();
                while (objects.hasMoreElements()) {
                    _dumpAsString(str2 + "    ", (ASN1Primitive) objects.nextElement(), stringBuffer);
                }
            } catch (IOException e) {
                stringBuffer.append(e);
            }
            return stringBuffer.toString();
        }
        return str2 + str + " ApplicationSpecific[" + i + "] (" + Strings.fromByteArray(Hex.encode(Arrays.clone(aSN1ApplicationSpecific.octets))) + ")" + str3;
    }
}
