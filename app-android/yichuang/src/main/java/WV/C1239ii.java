package WV;

import android.credentials.CreateCredentialException;
import android.credentials.Credential;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.chromium.components.webauthn.WebauthnBrowserBridge;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.mojo.bindings.DeserializationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ii, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1239ii implements OutcomeReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ C1495mi b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ AbstractC1925tR d;
    public final /* synthetic */ Object e;

    public /* synthetic */ C1239ii(C1495mi c1495mi, Object obj, AbstractC1925tR abstractC1925tR, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.d = abstractC1925tR;
        this.e = obj2;
        this.b = c1495mi;
    }

    public final void onError(Throwable th) {
        String type;
        String message;
        String type2;
        String message2;
        switch (this.a) {
            case 0:
                CreateCredentialException a = AbstractC1175hi.a(th);
                type = a.getType();
                message = a.getMessage();
                Log.e("cr_CredManHelper", "CredMan CreateCredential call failed: " + (type + " (" + message + ")"));
                if (type.equals("android.credentials.CreateCredentialException.TYPE_USER_CANCELED")) {
                    ((C1756qn) this.c).a(2, 2);
                    C1559ni c1559ni = this.b.j;
                    C1559ni.a(4);
                    return;
                } else if (type.equals("androidx.credentials.TYPE_CREATE_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/androidx.credentials.TYPE_INVALID_STATE_ERROR")) {
                    ((C1756qn) this.c).a(4, 3);
                    C1559ni c1559ni2 = this.b.j;
                    C1559ni.a(2);
                    return;
                } else {
                    ((C1756qn) this.c).a(29, null);
                    C1559ni c1559ni3 = this.b.j;
                    C1559ni.a(3);
                    return;
                }
            default:
                GetCredentialException e = AbstractC1175hi.e(th);
                type2 = e.getType();
                message2 = e.getMessage();
                Log.e("cr_CredManHelper", "CredMan getCredential call failed: " + (type2 + " (" + message2 + ")"));
                C1495mi.a(this.b, false);
                C1495mi c1495mi = this.b;
                int i = 1;
                if (c1495mi.h == 6) {
                    c1495mi.h = 1;
                    J.N.VJO(71, c1495mi.f.g().a, (RenderFrameHost) this.c);
                    this.b.b.a();
                    return;
                }
                if (type2.equals("android.credentials.GetCredentialException.TYPE_USER_CANCELED")) {
                    C1495mi c1495mi2 = this.b;
                    if (c1495mi2.h == 1) {
                        c1495mi2.a.a(2, 2);
                    }
                    C1495mi c1495mi3 = this.b;
                    C1559ni c1559ni4 = c1495mi3.j;
                    C1559ni.b(5, c1495mi3.h);
                } else if (type2.equals("android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL")) {
                    C1495mi c1495mi4 = this.b;
                    C1559ni c1559ni5 = c1495mi4.j;
                    C1559ni.b(6, c1495mi4.h);
                    C1495mi c1495mi5 = this.b;
                    Runnable runnable = c1495mi5.k;
                    if (runnable != null) {
                        runnable.run();
                    } else if (c1495mi5.h == 1) {
                        c1495mi5.a.a(2, 3);
                    }
                } else {
                    this.b.a.a(29, null);
                    C1495mi c1495mi6 = this.b;
                    C1559ni c1559ni6 = c1495mi6.j;
                    C1559ni.b(4, c1495mi6.h);
                }
                C1495mi c1495mi7 = this.b;
                if (((KJ) this.d).b) {
                    i = 4;
                }
                c1495mi7.h = i;
                return;
        }
    }

    public final void onResult(Object obj) {
        Bundle data;
        Credential credential;
        Bundle data2;
        Credential credential2;
        String type;
        boolean z;
        Object obj2 = this.e;
        AbstractC1925tR abstractC1925tR = this.d;
        Object obj3 = this.c;
        C1495mi c1495mi = this.b;
        switch (this.a) {
            case 0:
                data = AbstractC1175hi.b(obj).getData();
                String string = data.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON");
                byte[] bArr = (byte[]) J.N.OO(20, string);
                if (bArr == null) {
                    Log.e("cr_CredManHelper", "Failed to convert response from CredMan to Mojo object: " + string);
                    ((C1756qn) obj3).a(29, null);
                    C1559ni c1559ni = c1495mi.j;
                    C1559ni.a(3);
                    return;
                }
                try {
                    ByteBuffer wrap = ByteBuffer.wrap(bArr);
                    C0008Ai[] c0008AiArr = C0754bB.v;
                    C0754bB d = C0754bB.d(new C0294Li(new NC(wrap, new ArrayList())));
                    byte[] bArr2 = c1495mi.g;
                    if (bArr2 != null) {
                        d.b.d = bArr2;
                    }
                    d.o = ((GJ) abstractC1925tR).q;
                    V4 v4 = ((R4) obj2).a;
                    if (v4.e) {
                        v4.i.a(0, d, null);
                        v4.e = false;
                        v4.i = null;
                        v4.j = null;
                        v4.k = null;
                    }
                    C1559ni c1559ni2 = c1495mi.j;
                    C1559ni.a(2);
                    return;
                } catch (DeserializationException e) {
                    Log.e("cr_CredManHelper", "Failed to parse Mojo object. If this is happening in a test, and authenticator.mojom was updated, then you'll need to update the fake Mojo structures in Fido2ApiTestHelper. Robolectric doesn't support JNI calls so the JNI calls to translate from JSON -> serialized Mojo are mocked out and the responses are hard-coded. If the Mojo structure is updated then the responses also need to be updated. Flip `kUpdateRobolectricTests` in `value_conversions_unittest.cc`, run `component_unittests --gtest_filter=\"WebAuthnentication*\"` and it'll print out updated Java literals for `Fido2ApiTestHelper.java`. Run against an Android target otherwise decoding may still fail in tests.", e);
                    ((C1756qn) obj3).a(29, null);
                    C1559ni c1559ni3 = c1495mi.j;
                    C1559ni.a(3);
                    return;
                }
            default:
                GetCredentialResponse f = AbstractC1175hi.f(obj);
                int i = 1;
                if (c1495mi.h != 6) {
                    credential = f.getCredential();
                    data2 = credential.getData();
                    credential2 = f.getCredential();
                    type = credential2.getType();
                    if (!"androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL".equals(type)) {
                        WebauthnBrowserBridge g = c1495mi.f.g();
                        String string2 = data2.getString("androidx.credentials.BUNDLE_KEY_ID");
                        String string3 = data2.getString("androidx.credentials.BUNDLE_KEY_PASSWORD");
                        g.a();
                        J.N.VJOOO(5, g.a, (RenderFrameHost) obj3, string2, string3);
                        C1559ni c1559ni4 = c1495mi.j;
                        C1559ni.b(3, c1495mi.h);
                        return;
                    }
                    String string4 = data2.getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON");
                    byte[] bArr3 = (byte[]) J.N.OO(18, string4);
                    int i2 = 4;
                    if (bArr3 == null) {
                        Log.e("cr_CredManHelper", "Failed to convert response from CredMan to Mojo object: " + string4);
                        C1559ni c1559ni5 = c1495mi.j;
                        C1559ni.b(4, c1495mi.h);
                        if (((KJ) abstractC1925tR).b) {
                            i = 4;
                        }
                        c1495mi.h = i;
                        C1495mi.a(c1495mi, false);
                        c1495mi.a.a(29, null);
                        return;
                    }
                    try {
                        ByteBuffer wrap2 = ByteBuffer.wrap(bArr3);
                        C0008Ai[] c0008AiArr2 = C0017Ar.g;
                        C0017Ar d2 = C0017Ar.d(new C0294Li(new NC(wrap2, new ArrayList())));
                        byte[] bArr4 = c1495mi.g;
                        if (bArr4 != null) {
                            d2.b.d = bArr4;
                        }
                        J4 j4 = d2.f;
                        KJ kj = (KJ) abstractC1925tR;
                        if (kj.k.b != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        j4.b = z;
                        if (!kj.b) {
                            i2 = 1;
                        }
                        c1495mi.h = i2;
                        C1495mi.a(c1495mi, true);
                        C1559ni c1559ni6 = c1495mi.j;
                        C1559ni.b(2, c1495mi.h);
                        RenderFrameHost renderFrameHost = (RenderFrameHost) obj3;
                        if (renderFrameHost != null) {
                            renderFrameHost.c();
                        }
                        V4 v42 = ((R4) obj2).a;
                        if (v42.e) {
                            v42.j.c(0, d2, null);
                            v42.e = false;
                            v42.i = null;
                            v42.j = null;
                            v42.k = null;
                            return;
                        }
                        return;
                    } catch (DeserializationException e2) {
                        Log.e("cr_CredManHelper", "Failed to parse Mojo object. If this is happening in a test, and authenticator.mojom was updated, then you'll need to update the fake Mojo structures in Fido2ApiTestHelper. Robolectric doesn't support JNI calls so the JNI calls to translate from JSON -> serialized Mojo are mocked out and the responses are hard-coded. If the Mojo structure is updated then the responses also need to be updated. Flip `kUpdateRobolectricTests` in `value_conversions_unittest.cc`, run `component_unittests --gtest_filter=\"WebAuthnentication*\"` and it'll print out updated Java literals for `Fido2ApiTestHelper.java`. Run against an Android target otherwise decoding may still fail in tests.", e2);
                        C1559ni c1559ni7 = c1495mi.j;
                        C1559ni.b(4, c1495mi.h);
                        if (((KJ) abstractC1925tR).b) {
                            i = 4;
                        }
                        c1495mi.h = i;
                        C1495mi.a(c1495mi, false);
                        c1495mi.a.a(29, null);
                        return;
                    }
                }
                C1495mi.a(c1495mi, false);
                c1495mi.h = 1;
                J.N.VJO(71, c1495mi.f.g().a, (RenderFrameHost) obj3);
                c1495mi.b.a();
                return;
        }
    }
}
