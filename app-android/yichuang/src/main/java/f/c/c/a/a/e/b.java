package f.c.c.a.a.e;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.aa;
import com.alipay.android.phone.mrpc.core.h;
import com.alipay.android.phone.mrpc.core.w;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements a {

    /* renamed from: d, reason: collision with root package name */
    public static b f827d;

    /* renamed from: e, reason: collision with root package name */
    public static DataReportResult f828e;
    public w a;
    public BugTrackMessageService b;

    /* renamed from: c, reason: collision with root package name */
    public DataReportService f829c;

    public b(Context context, String str) {
        this.a = null;
        this.b = null;
        this.f829c = null;
        aa aaVar = new aa();
        aaVar.a(str);
        h hVar = new h(context);
        this.a = hVar;
        this.b = (BugTrackMessageService) hVar.a(BugTrackMessageService.class, aaVar);
        this.f829c = (DataReportService) this.a.a(DataReportService.class, aaVar);
    }

    public static synchronized b b(Context context, String str) {
        b bVar;
        synchronized (b.class) {
            if (f827d == null) {
                f827d = new b(context, str);
            }
            bVar = f827d;
        }
        return bVar;
    }

    @Override // f.c.c.a.a.e.a
    public DataReportResult a(DataReportRequest dataReportRequest) {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.f829c != null) {
            f828e = null;
            new Thread(new c(this, dataReportRequest)).start();
            for (int i = 300000; f828e == null && i >= 0; i -= 50) {
                Thread.sleep(50L);
            }
        }
        return f828e;
    }

    @Override // f.c.c.a.a.e.a
    public boolean a(String str) {
        BugTrackMessageService bugTrackMessageService;
        if (f.c.c.a.a.a.b.d(str) || (bugTrackMessageService = this.b) == null) {
            return false;
        }
        String str2 = null;
        try {
            str2 = bugTrackMessageService.logCollect(f.c.c.a.a.a.b.k(str));
        } catch (Throwable unused) {
        }
        if (f.c.c.a.a.a.b.d(str2)) {
            return false;
        }
        return ((Boolean) new JSONObject(str2).get("success")).booleanValue();
    }
}
