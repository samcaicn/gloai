package ca.da.ca.ja;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DeprecatedFileCleaner.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f376a;

    public d(e eVar) {
        this.f376a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (int i = 0; i < this.f376a.f377a.size(); i++) {
            try {
                String[] strArr = {"openudid", "clientudid", "serial_number", "sim_serial_number", "udid", "device_id"};
                for (int i2 = 0; i2 < 6; i2++) {
                    String str = strArr[i2];
                    try {
                        e eVar = this.f376a;
                        eVar.a((String) ZeusTransformUtils.preCheckCast(eVar.f377a.get(i), String.class, "com.byted.broadcast.lite"), str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            } catch (Exception unused) {
                return;
            }
        }
    }
}
