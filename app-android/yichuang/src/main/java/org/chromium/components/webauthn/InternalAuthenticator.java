package org.chromium.components.webauthn;

import J.N;
import WV.AbstractC1742qZ;
import WV.AbstractC1925tR;
import WV.AbstractC2283z1;
import WV.C0008Ai;
import WV.C0013An;
import WV.C0178Gw;
import WV.C0294Li;
import WV.C0695aH;
import WV.C1436ln;
import WV.C1564nn;
import WV.C1756qn;
import WV.C2107wH;
import WV.C2171xH;
import WV.C2235yH;
import WV.GJ;
import WV.I00;
import WV.KJ;
import WV.Lr;
import WV.NC;
import WV.R4;
import WV.U4;
import WV.V4;
import android.content.Context;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.WindowAndroid;
import org.chromium.url.Origin;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class InternalAuthenticator {
    public long a;
    public final V4 b;

    public InternalAuthenticator(long j, Context context, WebContents webContents, U4 u4, RenderFrameHost renderFrameHost, Origin origin) {
        this.a = j;
        I00.b().a = 3;
        this.b = new V4(context, webContents, u4, renderFrameHost, origin);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InternalAuthenticator create(long j, RenderFrameHost renderFrameHost) {
        WebContents a = AbstractC1742qZ.a(renderFrameHost);
        WindowAndroid O = a.O();
        return new InternalAuthenticator(j, (Context) O.a().get(), a, new U4(O), renderFrameHost, a.b().h());
    }

    public final void cancel() {
        this.b.b();
    }

    public final void clearNativePtr() {
        this.a = 0L;
    }

    public final void getAssertion(ByteBuffer byteBuffer) {
        C0008Ai[] c0008AiArr = KJ.l;
        this.b.i(KJ.d(new C0294Li(new NC(byteBuffer, new ArrayList()))), new C0178Gw(this));
    }

    public final void getMatchingCredentialIds(String str, byte[][] bArr, boolean z) {
        C0178Gw c0178Gw = new C0178Gw(this);
        V4 v4 = this.b;
        v4.getClass();
        if (Lr.a() >= 223300000) {
            C0013An m = v4.m();
            m.e = new R4(v4);
            if (!m.a) {
                Log.e("cr_Fido2Request", "Google Play Services' Fido2PrivilegedApi is not available.");
                m.l(29);
                return;
            }
            C1436ln b = C1436ln.b();
            C1564nn c1564nn = new C1564nn(m, bArr, z, c0178Gw);
            C1756qn c1756qn = new C1756qn(m);
            V4 v42 = m.b;
            b.getClass();
            C1436ln.c(v42, str, c1564nn, c1756qn);
            return;
        }
        ArrayList arrayList = new ArrayList();
        long j = this.a;
        if (j != 0) {
            N.VJO(70, j, (byte[][]) arrayList.toArray(new byte[0]));
        }
    }

    public final boolean isGetMatchingCredentialIdsSupported() {
        if (Lr.a() >= 223300000) {
            return true;
        }
        return false;
    }

    public final void isUserVerifyingPlatformAuthenticatorAvailable() {
        this.b.n(new C0178Gw(this));
    }

    public final void makeCredential(ByteBuffer byteBuffer) {
        C0008Ai[] c0008AiArr = GJ.A;
        this.b.s(GJ.d(new C0294Li(new NC(byteBuffer, new ArrayList()))), new C0178Gw(this));
    }

    public final void setEffectiveOrigin(Origin origin) {
        this.b.f = origin;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [WV.tR, WV.yH] */
    /* JADX WARN: Type inference failed for: r6v1, types: [WV.tR, WV.xH] */
    public final void setPaymentOptions(ByteBuffer byteBuffer) {
        C2171xH c2171xH;
        C0008Ai[] c0008AiArr = C2235yH.g;
        C0294Li b = AbstractC2283z1.b(new NC(byteBuffer, new ArrayList()));
        try {
            b.c(C2235yH.g);
            ?? abstractC1925tR = new AbstractC1925tR(48);
            C0294Li p = b.p(8, false);
            C0008Ai[] c0008AiArr2 = C2171xH.d;
            if (p == null) {
                c2171xH = null;
            } else {
                p.b();
                try {
                    p.c(C2171xH.d);
                    ?? abstractC1925tR2 = new AbstractC1925tR(24);
                    abstractC1925tR2.b = p.q(8, false);
                    abstractC1925tR2.c = p.q(16, false);
                    p.a();
                    c2171xH = abstractC1925tR2;
                } catch (Throwable th) {
                    p.a();
                    throw th;
                }
            }
            abstractC1925tR.b = c2171xH;
            abstractC1925tR.c = C2107wH.d(b.p(16, false));
            abstractC1925tR.d = b.q(24, true);
            abstractC1925tR.e = C0695aH.d(b.p(32, true));
            abstractC1925tR.f = b.e(40, 1, -1);
            b.a();
            this.b.h = abstractC1925tR;
        } catch (Throwable th2) {
            b.a();
            throw th2;
        }
    }
}
