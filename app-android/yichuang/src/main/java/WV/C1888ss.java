package WV;

import android.content.ComponentName;
import android.credentials.CreateCredentialRequest;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialRequest;
import android.os.Bundle;
import android.util.Base64;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ss, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1888ss implements InterfaceC1623oi {
    public static final ComponentName a = ComponentName.createRelative("com.google.android.gms", ".auth.api.credentials.credman.service.PasswordAndPasskeyService");
    public static C1888ss b;

    @Override // WV.InterfaceC1623oi
    public final void a(Bundle bundle, C0980ei c0980ei) {
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", Base64.encodeToString(c0980ei.d, 11));
        bundle2.putString("androidx.credentials.BUNDLE_KEY_DEFAULT_PROVIDER", a.flattenToString());
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        bundle.putString("com.android.chrome.CHANNEL", "stable");
    }

    @Override // WV.InterfaceC1623oi
    public final void b(GetCredentialRequest.Builder builder, C1110gi c1110gi) {
        builder.setOrigin(c1110gi.f);
    }

    @Override // WV.InterfaceC1623oi
    public final void c(Bundle bundle, C1110gi c1110gi) {
        boolean z;
        if (!c1110gi.h) {
            bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", a);
        }
        if (c1110gi.c && c1110gi.g) {
            z = true;
        } else {
            z = false;
        }
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
    }

    @Override // WV.InterfaceC1623oi
    public final void d(CredentialOption.Builder builder) {
        Object[] objArr = {a};
        HashSet hashSet = new HashSet(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        if (hashSet.add(obj)) {
            builder.setAllowedProviders(Collections.unmodifiableSet(hashSet));
        } else {
            throw new IllegalArgumentException("duplicate element: " + obj);
        }
    }

    @Override // WV.InterfaceC1623oi
    public final void e(Bundle bundle, C1110gi c1110gi) {
        bundle.putString("com.android.chrome.CHANNEL", "stable");
        AbstractC1761qs.a(bundle, c1110gi.i);
        bundle.putBoolean("com.android.chrome.PASSWORDS_ONLY_FOR_THE_CHANNEL", true);
        bundle.putBoolean("com.android.chrome.PASSWORDS_WITH_NO_USERNAME_INCLUDED", true);
        bundle.putBoolean("com.android.chrome.GPM_IGNORE", c1110gi.h);
    }

    @Override // WV.InterfaceC1623oi
    public final void f(Bundle bundle, C1110gi c1110gi) {
        bundle.putString("com.android.chrome.CHANNEL", "stable");
        AbstractC1761qs.a(bundle, c1110gi.i);
        bundle.putBoolean("com.android.chrome.GPM_IGNORE", c1110gi.h);
    }

    @Override // WV.InterfaceC1623oi
    public final void g(CreateCredentialRequest.Builder builder, C0980ei c0980ei) {
        builder.setOrigin(c0980ei.c);
    }
}
