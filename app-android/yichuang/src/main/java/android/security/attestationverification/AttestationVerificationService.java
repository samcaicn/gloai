package android.security.attestationverification;

import android.app.Service;
import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public abstract class AttestationVerificationService extends Service {
    public static final String SERVICE_INTERFACE = "android.security.attestationverification.AttestationVerificationService";

    public abstract int onVerifyPeerDeviceAttestation(Bundle bundle, byte[] bArr);
}
