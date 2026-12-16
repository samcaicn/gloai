package javax.crypto;

import java.io.IOException;
import java.io.Reader;
import java.security.GeneralSecurityException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
final class CryptoPolicyParser {
    CryptoPolicyParser() {
    }

    void read(Reader policy) throws ParsingException, IOException {
    }

    CryptoPermission[] getPermissions() {
        return null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class ParsingException extends GeneralSecurityException {
        ParsingException(String msg) {
            super(String.EMPTY);
        }

        ParsingException(int line, String msg) {
            super(String.EMPTY);
        }

        ParsingException(int line, String expect, String actual) {
            super(String.EMPTY);
        }
    }
}
