package java.security.interfaces;

import java.security.PublicKey;
import java.security.spec.EdECPoint;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface EdECPublicKey extends EdECKey, PublicKey {
    EdECPoint getPoint();
}
