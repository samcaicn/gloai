package glide.a0.a.z;

import android.text.TextUtils;
import com.volcengine.zeus.GlobalParam;
import com.volcengine.zeus.apm.ApmUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class g {
    public static String a() {
        String did = GlobalParam.getInstance().getDid();
        return !TextUtils.isEmpty(did) ? did : ApmUtils.getApmInstance().getDid();
    }
}
