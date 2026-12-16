package f.h.b.a.b.f;

import java.util.List;
import org.json.JSONObject;

/* compiled from: DefaultMonitorConfigure.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a implements b {
    @Override // f.h.b.a.b.f.b
    public boolean getRemoveSwitch() {
        return false;
    }

    @Override // f.h.b.a.b.f.b
    public int reportCount() {
        return 100;
    }

    @Override // f.h.b.a.b.f.b
    public int reportFailRepeatBaseTime() {
        return 15;
    }

    @Override // f.h.b.a.b.f.b
    public int reportFailRepeatCount() {
        return 4;
    }

    @Override // f.h.b.a.b.f.b
    public int reportInterval() {
        return 120;
    }

    @Override // f.h.b.a.b.f.b
    public JSONObject reportJsonHeaderInfo() {
        return null;
    }

    @Override // f.h.b.a.b.f.b
    public List<String> reportUrl(String str) {
        return null;
    }
}
