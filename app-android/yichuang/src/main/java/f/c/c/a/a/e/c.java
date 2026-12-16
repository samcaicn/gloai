package f.c.c.a.a.e;

import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c implements Runnable {
    public final /* synthetic */ DataReportRequest a;
    public final /* synthetic */ b b;

    public c(b bVar, DataReportRequest dataReportRequest) {
        this.b = bVar;
        this.a = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        DataReportResult dataReportResult;
        DataReportResult dataReportResult2;
        DataReportService dataReportService;
        try {
            dataReportService = this.b.f829c;
            DataReportResult unused = b.f828e = dataReportService.reportData(this.a);
        } catch (Throwable th) {
            DataReportResult unused2 = b.f828e = new DataReportResult();
            dataReportResult = b.f828e;
            dataReportResult.success = false;
            dataReportResult2 = b.f828e;
            dataReportResult2.resultCode = "static data rpc upload error, " + f.c.c.a.a.a.b.b(th);
            new StringBuilder("rpc failed:").append(f.c.c.a.a.a.b.b(th));
        }
    }
}
