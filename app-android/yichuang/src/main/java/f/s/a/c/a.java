package f.s.a.c;

import com.meicam.effect.sdk.NvsEffect;
import f.s.a.l.d;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: EffectController.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {
    public static final String a = "a";

    /* compiled from: EffectController.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
        public static final a a = new a();
    }

    public static a a() {
        return b.a;
    }

    public final void b(NvsEffect nvsEffect, String str, Object obj, boolean z) {
        if (nvsEffect == null) {
            d.c(a, "setValue: arSceneFx is NULL!");
            return;
        }
        if (obj instanceof String) {
            d.b("applyParam ", "key = " + str + " value =" + File.separator + obj);
            nvsEffect.setStringVal(str, z ? "" : (String) obj);
            return;
        }
        if (obj instanceof Float) {
            float parseFloat = Float.parseFloat(obj.toString());
            d.b("applyParam ", "key = " + str + " value =" + obj);
            nvsEffect.setFloatVal(str, z ? 0.0d : parseFloat);
            return;
        }
        if (obj instanceof Double) {
            StringBuilder sb = new StringBuilder();
            sb.append("key = ");
            sb.append(str);
            sb.append(" value =");
            Double d = (Double) obj;
            sb.append(d.doubleValue());
            d.b("applyParam ", sb.toString());
            nvsEffect.setFloatVal(str, z ? 0.0d : d.doubleValue());
            return;
        }
        if (obj instanceof Integer) {
            int round = (int) Math.round(Double.parseDouble(String.valueOf(obj)));
            d.b("applyParam ", "key = " + str + " value =" + round);
            if (z) {
                round = 0;
            }
            nvsEffect.setIntVal(str, round);
            return;
        }
        if (obj instanceof Boolean) {
            d.b("applyParam ", "key = " + str + " value =" + obj);
            nvsEffect.setBooleanVal(str, ((Boolean) obj).booleanValue());
        }
    }

    public void c(NvsEffect nvsEffect, String str, Object obj) {
        b(nvsEffect, str, obj, false);
    }

    public void d(NvsEffect nvsEffect, HashMap<String, Object> hashMap) {
        e(nvsEffect, hashMap, false);
    }

    public void e(NvsEffect nvsEffect, HashMap<String, Object> hashMap, boolean z) {
        for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
            b(nvsEffect, entry.getKey(), entry.getValue(), z);
        }
    }

    public a() {
    }
}
