package f.a0.a.p;

import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import com.volcengine.zeus.Zeus;
import com.volcengine.zeus.g.q;
import com.volcengine.zeus.log.ZeusLogger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class d {
    public static boolean a(String str, String str2) {
        m a;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (f.a0.a.z.l.a()) {
                a = c.a(str);
            } else {
                a = a.a(str);
            }
            Signature[] signatureArr = a != null ? a.a : null;
            byte[] decode = Base64.decode(Zeus.getPlugin(str2).mSignature, 0);
            if (decode != null && decode.length != 0) {
                int i2 = 0;
                for (Signature signature : signatureArr) {
                    i2 += signature.toByteArray().length;
                }
                byte[] bArr = new byte[i2];
                int i3 = 0;
                for (Signature signature2 : signatureArr) {
                    System.arraycopy(signature2.toByteArray(), 0, bArr, i3, signature2.toByteArray().length);
                    i3 += signature2.toByteArray().length;
                }
                boolean b = m.b(bArr, decode);
                if (!b) {
                    ZeusLogger.w(ZeusLogger.TAG_INSTALL, "ApkSignatureVerify verify plugin signature error : ".concat(String.valueOf(str)));
                }
                return b;
            }
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "ApkSignatureVerify get hostSignature error : ".concat(String.valueOf(str)));
            return false;
        } catch (q e) {
            ZeusLogger.w(ZeusLogger.TAG_INSTALL, "ApkSignatureVerify verify plugin signature error : ".concat(String.valueOf(str)), e);
            return false;
        }
    }
}
