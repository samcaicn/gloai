package java.security.interfaces;

import java.security.PrivateKey;
import java.util.Optional;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface EdECPrivateKey extends EdECKey, PrivateKey {
    Optional<byte[]> getBytes();
}
