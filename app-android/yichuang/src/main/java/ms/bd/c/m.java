package ms.bd.c;

import com.bytedance.mobsec.metasec.ml.MSConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class m {
    private static final m a = new m();
    private MSConfig.Builder.b b;

    public static m a() {
        return a;
    }

    public void a(MSConfig.Builder.b bVar) {
        this.b = (MSConfig.Builder.b) ZeusTransformUtils.wrapperContextForParams(bVar, MSConfig.Builder.b.class, "com.byted.broadcast.lite");
    }

    public boolean a(String str) {
        MSConfig.Builder.b bVar = this.b;
        if (bVar == null) {
            return true;
        }
        try {
            return bVar.a(str);
        } catch (Throwable unused) {
            return true;
        }
    }
}
