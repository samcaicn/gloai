package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.ICommonParams;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class j {
    public static d a(Context context) {
        return new d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), new ICommonParams() { // from class: com.apm.insight.runtime.j.1
            @Override // com.apm.insight.ICommonParams
            public Map<String, Object> getCommonParams() {
                return new HashMap();
            }

            @Override // com.apm.insight.ICommonParams
            public String getDeviceId() {
                com.apm.applog.a a2 = com.apm.applog.a.a(com.apm.insight.g.a().e());
                return a2 != null ? a2.j() : "";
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
        });
    }
}
