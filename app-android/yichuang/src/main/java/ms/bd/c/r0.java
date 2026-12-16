package ms.bd.c;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import ms.bd.c.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class r0 extends b.a {
    @Override // ms.bd.c.b.a
    public Object a(int i, long j, String str, Object obj) throws Throwable {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        if (str == null || str.isEmpty()) {
            str = packageName;
        }
        Signature[] signatureArr = packageManager.getPackageInfo(str, 64).signatures;
        if (signatureArr == null || signatureArr.length <= 0) {
            return null;
        }
        return signatureArr[0].toByteArray();
    }
}
