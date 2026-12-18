package glide.d_.b.w;

import android.content.Context;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.apm.insight.ICommonParams;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class k {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements ICommonParams {
        @Override // com.apm.insight.ICommonParams
        public Map<String, Object> getCommonParams() {
            return new HashMap();
        }

        @Override // com.apm.insight.ICommonParams
        public String getDeviceId() {
            glide.d_.a.a i = glide.d_.a.a.i(glide.d_.b.n.b().g());
            return i != null ? i.f() : BuildConfig.FLAVOR;
        }

        @Override // com.apm.insight.ICommonParams
        public List<String> getPatchInfo() {
            return null;
        }

        @Override // com.apm.insight.ICommonParams
        public Map<String, Integer> getPluginInfo() {
            return null;
        }

        @Override // com.apm.insight.ICommonParams
        public String getSessionId() {
            return null;
        }

        @Override // com.apm.insight.ICommonParams
        public long getUserId() {
            return 0L;
        }
    }

    public static e a(Context context) {
        return new e(context, new a());
    }
}
