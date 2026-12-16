package WV;

import android.util.Log;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zD, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2295zD implements J1 {
    public final J1 a;
    public final C0433Qs b;

    public C2295zD(J1 j1) {
        this.a = j1;
        InputStream openRawResource = AbstractC0721ah.a.getResources().openRawResource(AbstractC0698aK.b);
        HashSet hashSet = new HashSet();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openRawResource));
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    try {
                        hashSet.add(Long.valueOf(ByteBuffer.wrap(Arrays.copyOfRange(MessageDigest.getInstance("MD5").digest(readLine.getBytes(StandardCharsets.UTF_8)), 0, 8)).getLong()));
                    } catch (NoSuchAlgorithmException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    bufferedReader.close();
                    this.b = new C0433Qs(hashSet);
                    return;
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable unused) {
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [WV.kr, WV.fe] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, WV.q, WV.ge, WV.rr] */
    @Override // WV.J1
    public final int a(byte[] bArr) {
        byte[] bArr2;
        byte[] bArr3;
        C1106ge c1106ge;
        boolean z;
        C1030fT c1030fT;
        try {
            c1106ge = C1106ge.i;
            int length = bArr.length;
            C0984em c0984em = C0984em.b;
            C2109wJ c2109wJ = C2109wJ.c;
            z = false;
            try {
                if (length == 0) {
                    bArr2 = bArr;
                } else {
                    c1106ge.getClass();
                    ?? obj = new Object();
                    obj.a = 0;
                    obj.b = -1;
                    obj.c = NW.f;
                    C2173xJ c2173xJ = C2173xJ.e;
                    obj.g = c2173xJ;
                    obj.h = c2173xJ;
                    try {
                        C2109wJ c2109wJ2 = C2109wJ.c;
                        c2109wJ2.getClass();
                        InterfaceC1154hN a = c2109wJ2.a(C1106ge.class);
                        bArr2 = bArr;
                        try {
                            a.j(obj, bArr2, 0, length, new P3());
                            a.i(obj);
                            c1106ge = obj;
                        } catch (InvalidProtocolBufferException e) {
                            e = e;
                            InvalidProtocolBufferException invalidProtocolBufferException = e;
                            if (invalidProtocolBufferException.a) {
                                throw new IOException(invalidProtocolBufferException.getMessage(), invalidProtocolBufferException);
                            }
                            throw invalidProtocolBufferException;
                        } catch (UninitializedMessageException e2) {
                            e = e2;
                            throw e.a();
                        } catch (IOException e3) {
                            e = e3;
                            IOException iOException = e;
                            if (iOException.getCause() instanceof InvalidProtocolBufferException) {
                                throw ((InvalidProtocolBufferException) iOException.getCause());
                            }
                            throw new IOException(iOException.getMessage(), iOException);
                        } catch (IndexOutOfBoundsException unused) {
                            throw InvalidProtocolBufferException.h();
                        }
                    } catch (InvalidProtocolBufferException e4) {
                        e = e4;
                    } catch (UninitializedMessageException e5) {
                        e = e5;
                    } catch (IOException e6) {
                        e = e6;
                    } catch (IndexOutOfBoundsException unused2) {
                    }
                }
                AbstractC1823rr.e(c1106ge);
            } catch (InvalidProtocolBufferException e7) {
                e = e7;
                Log.w("cr_MetricsFiltering", "Failed to parse ChromeUserMetricsExtension proto, uploading regardless", e);
                bArr3 = bArr2;
                return this.a.a(bArr3);
            }
        } catch (InvalidProtocolBufferException e8) {
            e = e8;
            bArr2 = bArr;
        }
        if ((c1106ge.e & 256) != 0) {
            C1030fT c1030fT2 = c1106ge.f;
            if (c1030fT2 == null) {
                c1030fT = C1030fT.n;
            } else {
                c1030fT = c1030fT2;
            }
            if ((c1030fT.e & Integer.MIN_VALUE) != 0) {
                if (c1030fT2 == null) {
                    c1030fT2 = C1030fT.n;
                }
                int i = c1030fT2.m;
                boolean z2 = 1;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            z = 3;
                        }
                    } else {
                        z = 2;
                    }
                } else {
                    z = true;
                }
                if (z) {
                    z2 = z;
                }
                if (z2 == 3) {
                    ArrayList arrayList = new ArrayList();
                    for (C0407Ps c0407Ps : c1106ge.h) {
                        C0433Qs c0433Qs = this.b;
                        c0433Qs.getClass();
                        if (c0433Qs.a.contains(Long.valueOf(c0407Ps.f))) {
                            arrayList.add(c0407Ps);
                        }
                    }
                    ?? c1376kr = new C1376kr(C1106ge.i);
                    c1376kr.g(c1106ge);
                    if (!c1376kr.b.k()) {
                        c1376kr.f();
                    }
                    C1106ge c1106ge2 = (C1106ge) c1376kr.b;
                    c1106ge2.getClass();
                    C2173xJ c2173xJ2 = C2173xJ.e;
                    c1106ge2.g = c2173xJ2;
                    if (!c1376kr.b.k()) {
                        c1376kr.f();
                    }
                    C1106ge c1106ge3 = (C1106ge) c1376kr.b;
                    c1106ge3.getClass();
                    c1106ge3.h = c2173xJ2;
                    c1376kr.h(arrayList);
                    bArr3 = ((C1106ge) c1376kr.c()).b();
                    return this.a.a(bArr3);
                }
            }
        }
        bArr3 = bArr2;
        return this.a.a(bArr3);
    }
}
