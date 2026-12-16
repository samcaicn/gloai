package WV;

import android.net.Uri;
import android.nfc.FormatException;
import android.nfc.NdefMessage;
import android.nfc.NdefRecord;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import org.chromium.device.nfc.InvalidNdefMessageException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qE, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1721qE {
    public static final String[] a = {"", "http://www.", "https://www.", "http://", "https://", "tel:", "mailto:", "ftp://anonymous:anonymous@", "ftp://ftp.", "ftps://", "sftp://", "smb://", "nfs://", "ftp://", "dav://", "news:", "telnet://", "imap:", "rtsp://", "urn:", "pop:", "sip:", "sips:", "tftp:", "btspp://", "btl2cap://", "btgoep://", "tcpobex://", "irdaobex://", "file://", "urn:epc:id:", "urn:epc:tag:", "urn:epc:pat:", "urn:epc:raw:", "urn:epc:", "urn:nfc:"};

    public static NdefRecord a(byte[] bArr, String str, boolean z) {
        byte[] bytes;
        byte b;
        String uri = Uri.parse(new String(bArr, "UTF-8")).normalizeScheme().toString();
        if (uri.length() != 0) {
            Charset charset = StandardCharsets.UTF_8;
            if (str == null) {
                bytes = null;
            } else {
                bytes = str.getBytes(charset);
            }
            if (z) {
                return new NdefRecord((short) 3, uri.getBytes(charset), bytes, null);
            }
            int i = 1;
            while (true) {
                if (i < 36) {
                    String[] strArr = a;
                    if (uri.startsWith(strArr[i])) {
                        b = (byte) i;
                        uri = uri.substring(strArr[i].length());
                        break;
                    }
                    i++;
                } else {
                    b = 0;
                    break;
                }
            }
            byte[] bytes2 = uri.getBytes(charset);
            byte[] bArr2 = new byte[bytes2.length + 1];
            bArr2[0] = b;
            System.arraycopy(bytes2, 0, bArr2, 1, bytes2.length);
            return new NdefRecord((short) 1, NdefRecord.RTD_URI, bytes, bArr2);
        }
        throw new IllegalArgumentException("uri is empty");
    }

    public static C1784rE b(Uri uri, boolean z) {
        if (uri == null) {
            return null;
        }
        C1784rE c1784rE = new C1784rE();
        c1784rE.b = 0;
        if (z) {
            c1784rE.c = "absolute-url";
        } else {
            c1784rE.c = "url";
        }
        c1784rE.h = uri.toString().getBytes(StandardCharsets.UTF_8);
        return c1784rE;
    }

    public static C1657pE c(byte[] bArr) {
        try {
            return e(new NdefMessage(bArr));
        } catch (FormatException | UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static boolean d(String str) {
        if (!Charset.forName("US-ASCII").newEncoder().canEncode(str) || str.length() < 2 || str.length() > 256 || str.charAt(0) != ':') {
            return false;
        }
        if (!Character.isLowerCase(str.charAt(1)) && !Character.isDigit(str.charAt(1))) {
            return false;
        }
        return true;
    }

    public static C1657pE e(NdefMessage ndefMessage) {
        C1784rE c1784rE;
        String str;
        NdefRecord[] records = ndefMessage.getRecords();
        C1657pE c1657pE = new C1657pE();
        ArrayList arrayList = new ArrayList();
        for (NdefRecord ndefRecord : records) {
            short tnf = ndefRecord.getTnf();
            if (tnf != 0) {
                c1784rE = null;
                if (tnf != 1) {
                    if (tnf != 2) {
                        if (tnf != 3) {
                            if (tnf != 4) {
                                if (tnf == 5) {
                                    byte[] payload = ndefRecord.getPayload();
                                    c1784rE = new C1784rE();
                                    c1784rE.b = 0;
                                    c1784rE.c = "unknown";
                                    c1784rE.h = payload;
                                }
                            } else {
                                String str2 = new String(ndefRecord.getType(), "UTF-8");
                                byte[] payload2 = ndefRecord.getPayload();
                                c1784rE = new C1784rE();
                                c1784rE.b = 1;
                                c1784rE.c = str2;
                                c1784rE.h = payload2;
                                c1784rE.i = c(payload2);
                            }
                        } else {
                            c1784rE = b(ndefRecord.toUri(), true);
                        }
                    } else {
                        String str3 = new String(ndefRecord.getType(), "UTF-8");
                        byte[] payload3 = ndefRecord.getPayload();
                        c1784rE = new C1784rE();
                        c1784rE.b = 0;
                        c1784rE.c = "mime";
                        c1784rE.d = str3;
                        c1784rE.h = payload3;
                    }
                } else if (Arrays.equals(ndefRecord.getType(), NdefRecord.RTD_URI)) {
                    c1784rE = b(ndefRecord.toUri(), false);
                } else if (Arrays.equals(ndefRecord.getType(), NdefRecord.RTD_TEXT)) {
                    byte[] payload4 = ndefRecord.getPayload();
                    if (payload4.length != 0) {
                        C1784rE c1784rE2 = new C1784rE();
                        c1784rE2.b = 0;
                        c1784rE2.c = "text";
                        byte b = payload4[0];
                        if ((b & 128) == 0) {
                            str = "utf-8";
                        } else {
                            str = "utf-16";
                        }
                        c1784rE2.f = str;
                        int i = b & 63;
                        c1784rE2.g = new String(payload4, 1, i, "US-ASCII");
                        int i2 = i + 1;
                        if (i2 <= payload4.length) {
                            c1784rE2.h = Arrays.copyOfRange(payload4, i2, payload4.length);
                            c1784rE = c1784rE2;
                        }
                    }
                } else if (Arrays.equals(ndefRecord.getType(), NdefRecord.RTD_SMART_POSTER)) {
                    byte[] payload5 = ndefRecord.getPayload();
                    c1784rE = new C1784rE();
                    c1784rE.b = 0;
                    c1784rE.c = "smart-poster";
                    c1784rE.h = payload5;
                    c1784rE.i = c(payload5);
                } else {
                    String concat = ":".concat(new String(ndefRecord.getType(), "UTF-8"));
                    if (d(concat)) {
                        byte[] payload6 = ndefRecord.getPayload();
                        c1784rE = new C1784rE();
                        c1784rE.b = 2;
                        c1784rE.c = concat;
                        c1784rE.h = payload6;
                        c1784rE.i = c(payload6);
                    }
                }
            } else {
                c1784rE = new C1784rE();
                c1784rE.b = 0;
                c1784rE.c = "empty";
                c1784rE.h = new byte[0];
            }
            if (c1784rE != null && ndefRecord.getTnf() != 0) {
                c1784rE.e = new String(ndefRecord.getId(), "UTF-8");
            }
            if (c1784rE != null) {
                arrayList.add(c1784rE);
            }
        }
        C1784rE[] c1784rEArr = new C1784rE[arrayList.size()];
        c1657pE.b = c1784rEArr;
        arrayList.toArray(c1784rEArr);
        return c1657pE;
    }

    public static NdefMessage f(C1657pE c1657pE) {
        try {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (true) {
                C1784rE[] c1784rEArr = c1657pE.b;
                if (i < c1784rEArr.length) {
                    arrayList.add(g(c1784rEArr[i]));
                    i++;
                } else {
                    NdefRecord[] ndefRecordArr = new NdefRecord[arrayList.size()];
                    arrayList.toArray(ndefRecordArr);
                    return new NdefMessage(ndefRecordArr);
                }
            }
        } catch (UnsupportedEncodingException | IllegalArgumentException | InvalidNdefMessageException unused) {
            throw new InvalidNdefMessageException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x01ba, code lost:
    
        throw new org.chromium.device.nfc.InvalidNdefMessageException();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.nfc.NdefRecord g(WV.C1784rE r15) {
        /*
            Method dump skipped, instructions count: 766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AbstractC1721qE.g(WV.rE):android.nfc.NdefRecord");
    }
}
