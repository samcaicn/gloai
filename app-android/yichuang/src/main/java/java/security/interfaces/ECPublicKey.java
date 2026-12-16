package java.security.interfaces;

import java.security.PublicKey;
import java.security.spec.ECPoint;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface ECPublicKey extends PublicKey, ECKey {

    @Deprecated
    public static final long serialVersionUID = -3314988629879632826L;

    ECPoint getW();
}
