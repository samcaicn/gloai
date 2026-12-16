package WV;

import android.content.Intent;
import android.net.Uri;
import android.os.Parcel;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.chromium.components.webauthn.Fido2CredentialRequest$1;
import org.chromium.mojo.bindings.DeserializationException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.an, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0727an {
    public static final boolean a;

    static {
        boolean z;
        Parcel obtain = Parcel.obtain();
        obtain.writeValue(new ArrayList());
        if (obtain.dataPosition() == 12) {
            z = true;
        } else {
            z = false;
        }
        obtain.recycle();
        a = z;
    }

    public static int a(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition() + i;
        if (i >= 0 && dataPosition >= i && dataPosition <= parcel.dataSize()) {
            return dataPosition;
        }
        throw new IllegalArgumentException();
    }

    public static void b(KJ kj, Uri uri, byte[] bArr, Fido2CredentialRequest$1 fido2CredentialRequest$1, Parcel parcel) {
        int j = j(parcel, 20293);
        int j2 = j(parcel, 2);
        d(kj, null, fido2CredentialRequest$1, parcel);
        k(parcel, j2);
        int j3 = j(parcel, 3);
        uri.writeToParcel(parcel, 0);
        k(parcel, j3);
        if (bArr != null) {
            int j4 = j(parcel, 4);
            parcel.writeByteArray(bArr);
            k(parcel, j4);
        }
        k(parcel, j);
    }

    public static void c(HJ[] hjArr, Parcel parcel) {
        String str;
        parcel.writeInt(hjArr.length);
        for (HJ hj : hjArr) {
            int dataPosition = parcel.dataPosition();
            int i = -572662307;
            parcel.writeInt(-572662307);
            int j = j(parcel, 20293);
            int j2 = j(parcel, 2);
            int i2 = hj.b;
            parcel.writeString("public-key");
            k(parcel, j2);
            int j3 = j(parcel, 3);
            parcel.writeByteArray(hj.c);
            k(parcel, j3);
            int j4 = j(parcel, 4);
            parcel.writeInt(hj.d.length);
            int[] iArr = hj.d;
            int length = iArr.length;
            int i3 = 0;
            while (i3 < length) {
                int i4 = iArr[i3];
                int dataPosition2 = parcel.dataPosition();
                parcel.writeInt(i);
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                str = "usb";
                            } else {
                                str = "internal";
                            }
                        } else {
                            str = "cable";
                        }
                    } else {
                        str = "ble";
                    }
                } else {
                    str = "nfc";
                }
                parcel.writeString(str);
                k(parcel, dataPosition2);
                i3++;
                i = -572662307;
            }
            k(parcel, j4);
            k(parcel, j);
            k(parcel, dataPosition);
        }
    }

    public static void d(KJ kj, byte[] bArr, Fido2CredentialRequest$1 fido2CredentialRequest$1, Parcel parcel) {
        String str;
        int j = j(parcel, 20293);
        int j2 = j(parcel, 2);
        parcel.writeByteArray(kj.d);
        k(parcel, j2);
        if (kj.f != null) {
            int j3 = j(parcel, 3);
            double d = 600.0d;
            if (kj.f != null) {
                d = Math.max(10.0d, Math.min(600.0d, TimeUnit.MICROSECONDS.toSeconds(r8.b)));
            }
            parcel.writeDouble(d);
            k(parcel, j3);
        }
        int j4 = j(parcel, 4);
        parcel.writeString(kj.g);
        k(parcel, j4);
        if (kj.h != null) {
            int j5 = j(parcel, 5);
            c(kj.h, parcel);
            k(parcel, j5);
        }
        int j6 = j(parcel, 8);
        int i = kj.j;
        if (i != 0) {
            if (i != 2) {
                str = "preferred";
            } else {
                str = "discouraged";
            }
        } else {
            str = "required";
        }
        parcel.writeString(str);
        k(parcel, j6);
        int j7 = j(parcel, 9);
        int j8 = j(parcel, 20293);
        if (kj.k.b != null) {
            int j9 = j(parcel, 2);
            int j10 = j(parcel, 20293);
            int j11 = j(parcel, 2);
            parcel.writeString(kj.k.b);
            k(parcel, j11);
            k(parcel, j10);
            k(parcel, j9);
        }
        if (kj.k.d) {
            int j12 = j(parcel, 4);
            int j13 = j(parcel, 20293);
            int j14 = j(parcel, 1);
            parcel.writeInt(1);
            k(parcel, j14);
            k(parcel, j13);
            k(parcel, j12);
        }
        if (kj.k.e) {
            int j15 = j(parcel, 11);
            int j16 = j(parcel, 20293);
            int j17 = j(parcel, 1);
            parcel.writeInt(kj.k.f.length * 2);
            for (NI ni : kj.k.f) {
                l(ni, parcel);
            }
            k(parcel, j17);
            k(parcel, j16);
            k(parcel, j15);
        }
        if (bArr != null) {
            int j18 = j(parcel, 9);
            int j19 = j(parcel, 20293);
            int j20 = j(parcel, 1);
            parcel.writeString(Base64.encodeToString(bArr, 2));
            k(parcel, j20);
            k(parcel, j19);
            k(parcel, j18);
        }
        k(parcel, j8);
        k(parcel, j7);
        int j21 = j(parcel, 11);
        parcel.writeString((String) J.N.OO(19, kj.b()));
        k(parcel, j21);
        if (fido2CredentialRequest$1 != null) {
            int j22 = j(parcel, 12);
            fido2CredentialRequest$1.writeToParcel(parcel, 0);
            k(parcel, j22);
        }
        k(parcel, j);
    }

    public static void e(GJ gj, Fido2CredentialRequest$1 fido2CredentialRequest$1, Parcel parcel) {
        boolean z;
        String str;
        String str2;
        int i;
        String str3;
        int j = j(parcel, 20293);
        int j2 = j(parcel, 2);
        int j3 = j(parcel, 20293);
        int j4 = j(parcel, 2);
        parcel.writeString(gj.b.b);
        k(parcel, j4);
        int j5 = j(parcel, 3);
        parcel.writeString(gj.b.c);
        k(parcel, j5);
        k(parcel, j3);
        k(parcel, j2);
        int j6 = j(parcel, 3);
        int j7 = j(parcel, 20293);
        int j8 = j(parcel, 2);
        parcel.writeByteArray(gj.c.b);
        k(parcel, j8);
        int j9 = j(parcel, 3);
        parcel.writeString(gj.c.c);
        k(parcel, j9);
        int j10 = j(parcel, 5);
        parcel.writeString(gj.c.d);
        k(parcel, j10);
        k(parcel, j7);
        k(parcel, j6);
        int j11 = j(parcel, 4);
        parcel.writeByteArray(gj.d);
        k(parcel, j11);
        int j12 = j(parcel, 5);
        IJ[] ijArr = gj.e;
        int length = ijArr.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                IJ ij = ijArr[i2];
                if (ij.c == -7 && ij.b == 0) {
                    z = true;
                    break;
                }
                i2++;
            } else {
                z = false;
                break;
            }
        }
        if (!z && gj.e.length != 0) {
            throw new NoSuchAlgorithmException();
        }
        if (!z) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int dataPosition = parcel.dataPosition();
            parcel.writeInt(-572662307);
            int j13 = j(parcel, 20293);
            int j14 = j(parcel, 2);
            parcel.writeString("public-key");
            k(parcel, j14);
            int j15 = j(parcel, 3);
            parcel.writeInt(-7);
            k(parcel, j15);
            k(parcel, j13);
            k(parcel, dataPosition);
        }
        k(parcel, j12);
        if (gj.f != null) {
            int j16 = j(parcel, 6);
            double d = 600.0d;
            if (gj.f != null) {
                d = Math.max(10.0d, Math.min(600.0d, TimeUnit.MICROSECONDS.toSeconds(r7.b)));
            }
            parcel.writeDouble(d);
            k(parcel, j16);
        }
        HJ[] hjArr = gj.g;
        if (hjArr != null && hjArr.length != 0) {
            int j17 = j(parcel, 7);
            c(gj.g, parcel);
            k(parcel, j17);
        }
        if (gj.h != null) {
            int j18 = j(parcel, 8);
            int j19 = j(parcel, 20293);
            int i3 = gj.h.b;
            if (i3 != 1) {
                if (i3 != 2) {
                    str2 = null;
                } else {
                    str2 = "cross-platform";
                }
            } else {
                str2 = "platform";
            }
            if (str2 != null) {
                int j20 = j(parcel, 2);
                parcel.writeString(str2);
                k(parcel, j20);
            }
            int j21 = j(parcel, 3);
            if (gj.h.c == 2) {
                i = 1;
            } else {
                i = 0;
            }
            parcel.writeInt(i);
            k(parcel, j21);
            int j22 = j(parcel, 4);
            int i4 = gj.h.d;
            String str4 = "required";
            if (i4 == 0) {
                str3 = "required";
            } else if (i4 == 2) {
                str3 = "discouraged";
            } else {
                str3 = "preferred";
            }
            parcel.writeString(str3);
            k(parcel, j22);
            int j23 = j(parcel, 5);
            int i5 = gj.h.c;
            if (i5 == 1) {
                str4 = "preferred";
            } else if (i5 != 2) {
                str4 = "discouraged";
            }
            parcel.writeString(str4);
            k(parcel, j23);
            k(parcel, j19);
            k(parcel, j18);
        }
        int j24 = j(parcel, 11);
        int i6 = gj.j;
        if (i6 != 1) {
            str = "direct";
            if (i6 != 2 && i6 != 3) {
                str = "none";
            }
        } else {
            str = "indirect";
        }
        parcel.writeString(str);
        k(parcel, j24);
        if (gj.s || gj.l) {
            int j25 = j(parcel, 12);
            int j26 = j(parcel, 20293);
            if (gj.s) {
                int j27 = j(parcel, 10);
                int j28 = j(parcel, 20293);
                int j29 = j(parcel, 1);
                parcel.writeInt(1);
                k(parcel, j29);
                k(parcel, j28);
                k(parcel, j27);
            }
            if (gj.l) {
                int j30 = j(parcel, 11);
                int j31 = j(parcel, 20293);
                int j32 = j(parcel, 1);
                if (gj.m != null) {
                    parcel.writeInt(2);
                    l(gj.m, parcel);
                } else {
                    parcel.writeInt(0);
                }
                k(parcel, j32);
                k(parcel, j31);
                k(parcel, j30);
            }
            k(parcel, j26);
            k(parcel, j25);
        }
        int j33 = j(parcel, 13);
        parcel.writeString((String) J.N.OO(17, gj.b()));
        k(parcel, j33);
        if (fido2CredentialRequest$1 != null) {
            int j34 = j(parcel, 14);
            fido2CredentialRequest$1.writeToParcel(parcel, 0);
            k(parcel, j34);
        }
        k(parcel, j);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [org.chromium.components.webauthn.WebauthnCredentialDetails, java.lang.Object] */
    public static ArrayList f(Parcel parcel) {
        boolean z;
        boolean z2;
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < readInt; i++) {
            ?? obj = new Object();
            if (parcel.readInt() == 4) {
                if (a) {
                    parcel.readInt();
                }
                parcel.readString();
                Pair i2 = i(parcel);
                if (((Integer) i2.first).intValue() == 20293) {
                    int a2 = a(parcel, ((Integer) i2.second).intValue());
                    obj.e = true;
                    obj.f = false;
                    while (parcel.dataPosition() < a2) {
                        Pair i3 = i(parcel);
                        switch (((Integer) i3.first).intValue()) {
                            case 1:
                                obj.a = parcel.readString();
                                break;
                            case 2:
                                obj.b = parcel.readString();
                                break;
                            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                                obj.c = parcel.createByteArray();
                                break;
                            case 4:
                                obj.d = parcel.createByteArray();
                                break;
                            case 5:
                                if (parcel.readInt() != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                obj.e = z;
                                break;
                            case 6:
                                if (parcel.readInt() != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                obj.f = z2;
                                break;
                            default:
                                parcel.setDataPosition(a(parcel, ((Integer) i3.second).intValue()));
                                break;
                        }
                    }
                    if (obj.d != null) {
                        if (obj.e && (obj.a == null || obj.b == null || obj.c == null)) {
                            throw new IllegalArgumentException();
                        }
                        arrayList.add(obj);
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            } else {
                throw new IllegalArgumentException();
            }
        }
        return arrayList;
    }

    public static Object g(Intent intent) {
        byte[] byteArrayExtra = intent.getByteArrayExtra("FIDO2_CREDENTIAL_EXTRA");
        if (byteArrayExtra != null) {
            Object h = h(byteArrayExtra);
            if (h != null) {
                return h;
            }
            Log.e("cr_Fido2Api", "Failed to parse FIDO2 API response");
            throw new IllegalArgumentException();
        }
        Log.e("cr_Fido2Api", "FIDO2 PendingIntent missing response");
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0048. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [WV.Zm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v38, types: [org.chromium.components.webauthn.Fido2Api$AttestationObjectParts, java.lang.Object] */
    public static Object h(byte[] bArr) {
        ArrayList arrayList;
        boolean z;
        int i;
        int i2;
        boolean z2 = 1;
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        Pair i3 = i(obtain);
        int i4 = 20293;
        if (((Integer) i3.first).intValue() == 20293) {
            int a2 = a(obtain, ((Integer) i3.second).intValue());
            C0754bB c0754bB = null;
            C0017Ar c0017Ar = null;
            String str = null;
            int i5 = -1;
            C0661Zm c0661Zm = null;
            while (obtain.dataPosition() < a2) {
                Pair i6 = i(obtain);
                int i7 = 4;
                int i8 = 3;
                int i9 = 2;
                switch (((Integer) i6.first).intValue()) {
                    case 4:
                        i = a2;
                        Pair i10 = i(obtain);
                        if (((Integer) i10.first).intValue() == 20293) {
                            int a3 = a(obtain, ((Integer) i10.second).intValue());
                            int[] iArr = new int[0];
                            byte[] bArr2 = null;
                            byte[] bArr3 = null;
                            byte[] bArr4 = null;
                            while (obtain.dataPosition() < a3) {
                                Pair i11 = i(obtain);
                                int intValue = ((Integer) i11.first).intValue();
                                if (intValue != 2) {
                                    if (intValue != 3) {
                                        if (intValue != 4) {
                                            if (intValue != 5) {
                                                obtain.setDataPosition(a(obtain, ((Integer) i11.second).intValue()));
                                            } else {
                                                int readInt = obtain.readInt();
                                                int[] iArr2 = new int[readInt];
                                                int i12 = 0;
                                                for (int i13 = 0; i13 < readInt; i13++) {
                                                    String readString = obtain.readString();
                                                    if (readString.equals("usb")) {
                                                        i2 = i12 + 1;
                                                        iArr2[i12] = 0;
                                                    } else if (readString.equals("nfc")) {
                                                        i2 = i12 + 1;
                                                        iArr2[i12] = 1;
                                                    } else {
                                                        if (readString.equals("ble")) {
                                                            iArr2[i12] = 2;
                                                            i12++;
                                                        } else if (!readString.equals("cable") && !readString.equals("hybrid")) {
                                                            if (readString.equals("internal")) {
                                                                iArr2[i12] = 4;
                                                                i12++;
                                                            }
                                                        } else {
                                                            iArr2[i12] = 3;
                                                            i12++;
                                                        }
                                                    }
                                                    i12 = i2;
                                                }
                                                if (i12 == readInt) {
                                                    iArr = iArr2;
                                                } else {
                                                    int[] iArr3 = new int[i12];
                                                    System.arraycopy(iArr2, 0, iArr3, 0, i12);
                                                    iArr = iArr3;
                                                }
                                            }
                                        } else {
                                            bArr4 = obtain.createByteArray();
                                        }
                                    } else {
                                        bArr3 = obtain.createByteArray();
                                    }
                                } else {
                                    bArr2 = obtain.createByteArray();
                                }
                            }
                            if (bArr2 != null && bArr3 != null && bArr4 != null) {
                                c0754bB = new C0754bB();
                                C0161Gf c0161Gf = new C0161Gf();
                                ?? obj = new Object();
                                if (J.N.ZOO(5, bArr4, obj)) {
                                    c0754bB.n = obj.c;
                                    c0161Gf.e = obj.a;
                                    c0754bB.m = obj.b;
                                    c0754bB.d = obj.d;
                                    c0754bB.e = iArr;
                                    c0161Gf.b = Base64.encodeToString(bArr2, 11);
                                    c0161Gf.c = bArr2;
                                    c0161Gf.d = bArr3;
                                    c0754bB.b = c0161Gf;
                                    a2 = i;
                                    z2 = 1;
                                    i4 = 20293;
                                } else {
                                    throw new IllegalArgumentException();
                                }
                            } else {
                                throw new IllegalArgumentException();
                            }
                        } else {
                            throw new IllegalArgumentException();
                        }
                        break;
                    case 5:
                        i = a2;
                        Pair i14 = i(obtain);
                        if (((Integer) i14.first).intValue() == 20293) {
                            int a4 = a(obtain, ((Integer) i14.second).intValue());
                            byte[] bArr5 = null;
                            byte[] bArr6 = null;
                            byte[] bArr7 = null;
                            byte[] bArr8 = null;
                            byte[] bArr9 = null;
                            while (obtain.dataPosition() < a4) {
                                Pair i15 = i(obtain);
                                int intValue2 = ((Integer) i15.first).intValue();
                                if (intValue2 != 2) {
                                    if (intValue2 != 3) {
                                        if (intValue2 != 4) {
                                            if (intValue2 != 5) {
                                                if (intValue2 != 6) {
                                                    obtain.setDataPosition(a(obtain, ((Integer) i15.second).intValue()));
                                                } else {
                                                    bArr9 = obtain.createByteArray();
                                                }
                                            } else {
                                                bArr8 = obtain.createByteArray();
                                            }
                                        } else {
                                            bArr7 = obtain.createByteArray();
                                        }
                                    } else {
                                        bArr6 = obtain.createByteArray();
                                    }
                                } else {
                                    bArr5 = obtain.createByteArray();
                                }
                            }
                            if (bArr5 != null && bArr6 != null && bArr7 != null && bArr8 != null) {
                                C0161Gf c0161Gf2 = new C0161Gf();
                                c0161Gf2.e = bArr7;
                                c0161Gf2.b = Base64.encodeToString(bArr5, 11);
                                c0161Gf2.c = bArr5;
                                c0161Gf2.d = bArr6;
                                c0017Ar = new C0017Ar();
                                c0017Ar.b = c0161Gf2;
                                c0017Ar.d = bArr8;
                                c0017Ar.e = bArr9;
                                c0017Ar.f = new J4();
                                a2 = i;
                                z2 = 1;
                                i4 = 20293;
                            } else {
                                throw new IllegalArgumentException();
                            }
                        } else {
                            throw new IllegalArgumentException();
                        }
                        break;
                    case 6:
                        Pair i16 = i(obtain);
                        if (((Integer) i16.first).intValue() == 20293) {
                            int a5 = a(obtain, ((Integer) i16.second).intValue());
                            String str2 = null;
                            Integer num = null;
                            while (obtain.dataPosition() < a5) {
                                Pair i17 = i(obtain);
                                int intValue3 = ((Integer) i17.first).intValue();
                                if (intValue3 != 2) {
                                    if (intValue3 != 3) {
                                        obtain.setDataPosition(a(obtain, ((Integer) i17.second).intValue()));
                                    } else {
                                        str2 = obtain.readString();
                                    }
                                } else {
                                    num = Integer.valueOf(obtain.readInt());
                                }
                            }
                            if (num != null) {
                                return new Pair(num, str2);
                            }
                            throw new IllegalArgumentException();
                        }
                        throw new IllegalArgumentException();
                    case 7:
                        Pair i18 = i(obtain);
                        if (((Integer) i18.first).intValue() == i4) {
                            int a6 = a(obtain, ((Integer) i18.second).intValue());
                            ?? obj2 = new Object();
                            while (obtain.dataPosition() < a6) {
                                Pair i19 = i(obtain);
                                int intValue4 = ((Integer) i19.first).intValue();
                                if (intValue4 != z2) {
                                    if (intValue4 != i8) {
                                        if (intValue4 != i7) {
                                            obtain.setDataPosition(a(obtain, ((Integer) i19.second).intValue()));
                                        } else {
                                            Pair i20 = i(obtain);
                                            if (((Integer) i20.first).intValue() == i4) {
                                                int a7 = a(obtain, ((Integer) i20.second).intValue());
                                                boolean z3 = false;
                                                byte[] bArr10 = null;
                                                while (obtain.dataPosition() < a7) {
                                                    Pair i21 = i(obtain);
                                                    int intValue5 = ((Integer) i21.first).intValue();
                                                    if (intValue5 != z2) {
                                                        if (intValue5 != i9) {
                                                            obtain.setDataPosition(a(obtain, ((Integer) i21.second).intValue()));
                                                        } else {
                                                            bArr10 = obtain.createByteArray();
                                                            if (bArr10.length != 32 && bArr10.length != 64) {
                                                                throw new IllegalArgumentException("bad PRF output length");
                                                            }
                                                        }
                                                    } else if (obtain.readInt() != 0) {
                                                        z3 = z2 ? 1 : 0;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                }
                                                obj2.d = Pair.create(Boolean.valueOf(z3), bArr10);
                                            } else {
                                                throw new IllegalArgumentException();
                                            }
                                        }
                                    } else {
                                        obj2.b = z2;
                                        Pair i22 = i(obtain);
                                        if (((Integer) i22.first).intValue() == i4) {
                                            int a8 = a(obtain, ((Integer) i22.second).intValue());
                                            while (true) {
                                                boolean z4 = false;
                                                while (obtain.dataPosition() < a8) {
                                                    Pair i23 = i(obtain);
                                                    if (((Integer) i23.first).intValue() != z2) {
                                                        obtain.setDataPosition(a(obtain, ((Integer) i23.second).intValue()));
                                                    } else if (obtain.readInt() != 0) {
                                                        z4 = z2 ? 1 : 0;
                                                    }
                                                }
                                                obj2.c = z4;
                                            }
                                        } else {
                                            throw new IllegalArgumentException();
                                        }
                                    }
                                    i7 = 4;
                                    z2 = z2;
                                } else {
                                    Pair i24 = i(obtain);
                                    if (((Integer) i24.first).intValue() == i4) {
                                        int a9 = a(obtain, ((Integer) i24.second).intValue());
                                        ArrayList arrayList2 = new ArrayList();
                                        while (obtain.dataPosition() < a9) {
                                            Pair i25 = i(obtain);
                                            if (((Integer) i25.first).intValue() != z2) {
                                                obtain.setDataPosition(a(obtain, ((Integer) i25.second).intValue()));
                                            } else {
                                                int readInt2 = obtain.readInt();
                                                int i26 = 0;
                                                z2 = z2;
                                                while (i26 < readInt2) {
                                                    obtain.readInt();
                                                    Pair i27 = i(obtain);
                                                    if (((Integer) i27.first).intValue() == i4) {
                                                        int a10 = a(obtain, ((Integer) i27.second).intValue());
                                                        C2251yX c2251yX = new C2251yX();
                                                        while (obtain.dataPosition() < a10) {
                                                            Pair i28 = i(obtain);
                                                            int intValue6 = ((Integer) i28.first).intValue();
                                                            int i29 = a2;
                                                            if (intValue6 != 1) {
                                                                if (intValue6 != 2) {
                                                                    if (intValue6 != 3) {
                                                                        obtain.setDataPosition(a(obtain, ((Integer) i28.second).intValue()));
                                                                    } else {
                                                                        c2251yX.d = (short) obtain.readInt();
                                                                    }
                                                                } else {
                                                                    c2251yX.c = (short) obtain.readInt();
                                                                }
                                                            } else {
                                                                c2251yX.b = obtain.readInt();
                                                            }
                                                            a2 = i29;
                                                        }
                                                        arrayList2.add(c2251yX);
                                                        i26++;
                                                        z2 = 1;
                                                        i4 = 20293;
                                                    } else {
                                                        throw new IllegalArgumentException();
                                                    }
                                                }
                                            }
                                        }
                                        obj2.a = arrayList2;
                                        a2 = a2;
                                        z2 = 1;
                                        i7 = 4;
                                        i9 = 2;
                                        i4 = 20293;
                                    } else {
                                        throw new IllegalArgumentException();
                                    }
                                }
                                i8 = 3;
                            }
                            c0661Zm = obj2;
                            z2 = z2;
                        } else {
                            throw new IllegalArgumentException();
                        }
                        break;
                    case 8:
                        String readString2 = obtain.readString();
                        if (readString2.equals("platform")) {
                            i5 = z2;
                            z2 = z2;
                        } else if (readString2.equals("cross-platform")) {
                            i5 = 2;
                            z2 = z2;
                        } else {
                            i5 = -1;
                            z2 = z2;
                        }
                    case 9:
                        str = obtain.readString();
                        z2 = z2;
                    default:
                        obtain.setDataPosition(a(obtain, ((Integer) i6.second).intValue()));
                        z2 = z2;
                }
            }
            if (c0754bB != null) {
                if (str != null) {
                    byte[] bArr11 = (byte[]) J.N.OO(20, str);
                    if (bArr11 != null) {
                        try {
                            ByteBuffer wrap = ByteBuffer.wrap(bArr11);
                            C0008Ai[] c0008AiArr = C0754bB.v;
                            return C0754bB.d(new C0294Li(new NC(wrap, new ArrayList())));
                        } catch (DeserializationException e) {
                            throw new IllegalArgumentException(e);
                        }
                    }
                    Log.e("cr_Fido2Api", "Failed to convert response from JSON to Mojo object: ".concat(str));
                    throw new IllegalArgumentException();
                }
                if (i5 >= 0) {
                    c0754bB.c = i5;
                }
                if (c0661Zm != null) {
                    if (c0661Zm.b) {
                        z = true;
                        c0754bB.p = true;
                        c0754bB.q = c0661Zm.c;
                    } else {
                        z = true;
                    }
                    Pair pair = c0661Zm.d;
                    if (pair != null) {
                        c0754bB.h = z;
                        c0754bB.i = ((Boolean) pair.first).booleanValue();
                        c0754bB.j = c0661Zm.a();
                    }
                }
                return c0754bB;
            }
            if (c0017Ar != null) {
                if (str != null) {
                    byte[] bArr12 = (byte[]) J.N.OO(18, str);
                    if (bArr12 != null) {
                        try {
                            ByteBuffer wrap2 = ByteBuffer.wrap(bArr12);
                            C0008Ai[] c0008AiArr2 = C0017Ar.g;
                            return C0017Ar.d(new C0294Li(new NC(wrap2, new ArrayList())));
                        } catch (DeserializationException e2) {
                            throw new IllegalArgumentException(e2);
                        }
                    }
                    Log.e("cr_Fido2Api", "Failed to convert response from JSON to Mojo object: ".concat(str));
                    throw new IllegalArgumentException();
                }
                if (c0661Zm != null && (arrayList = c0661Zm.a) != null) {
                    J4 j4 = c0017Ar.f;
                    j4.d = true;
                    C2251yX[] c2251yXArr = new C2251yX[0];
                    j4.e = c2251yXArr;
                    j4.e = (C2251yX[]) arrayList.toArray(c2251yXArr);
                }
                if (c0661Zm != null && c0661Zm.d != null) {
                    J4 j42 = c0017Ar.f;
                    j42.f = true;
                    j42.g = c0661Zm.a();
                }
                if (i5 >= 0) {
                    c0017Ar.c = i5;
                }
                return c0017Ar;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public static Pair i(Parcel parcel) {
        int readInt = parcel.readInt();
        int i = readInt & 65535;
        int i2 = (readInt >> 16) & 65535;
        if (i2 == 65535) {
            i2 = parcel.readInt();
        }
        return new Pair(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static int j(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        int dataPosition = parcel.dataPosition();
        parcel.writeInt(-572662307);
        return dataPosition;
    }

    public static void k(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i);
        parcel.writeInt((dataPosition - i) - 4);
        parcel.setDataPosition(dataPosition);
    }

    public static void l(NI ni, Parcel parcel) {
        parcel.writeByteArray(ni.b);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
            byte[] bArr = ni.c;
            messageDigest.reset();
            Charset charset = StandardCharsets.UTF_8;
            messageDigest.update("WebAuthn PRF\u0000".getBytes(charset));
            byte[] digest = messageDigest.digest(bArr);
            byte[] bArr2 = ni.d;
            if (bArr2 != null) {
                messageDigest.reset();
                messageDigest.update("WebAuthn PRF\u0000".getBytes(charset));
                byte[] digest2 = messageDigest.digest(bArr2);
                byte[] bArr3 = new byte[digest.length + digest2.length];
                System.arraycopy(digest, 0, bArr3, 0, digest.length);
                System.arraycopy(digest2, 0, bArr3, digest.length, digest2.length);
                digest = bArr3;
            }
            parcel.writeByteArray(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}
