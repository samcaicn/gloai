package f.c.c.a.a.e.e;

import cn.sharesdk.onekeyshare.BuildConfig;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b {
    public static c a(DataReportResult dataReportResult) {
        c cVar = new c();
        if (dataReportResult == null) {
            return null;
        }
        cVar.a = dataReportResult.success;
        cVar.b = dataReportResult.resultCode;
        Map map = dataReportResult.resultData;
        if (map != null) {
            cVar.f830c = (String) map.get("apdid");
            cVar.f831d = (String) map.get("apdidToken");
            cVar.g = (String) map.get("dynamicKey");
            cVar.h = (String) map.get("timeInterval");
            cVar.i = (String) map.get("webrtcUrl");
            cVar.j = BuildConfig.FLAVOR;
            String str = (String) map.get("drmSwitch");
            if (f.c.c.a.a.a.b.g(str)) {
                if (str.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str.charAt(0));
                    cVar.f832e = sb.toString();
                }
                if (str.length() >= 3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str.charAt(2));
                    cVar.f833f = sb2.toString();
                }
            }
            if (map.containsKey("apse_degrade")) {
                cVar.k = (String) map.get("apse_degrade");
            }
        }
        return cVar;
    }

    public static DataReportRequest b(d dVar) {
        DataReportRequest dataReportRequest = new DataReportRequest();
        if (dVar == null) {
            return null;
        }
        dataReportRequest.os = dVar.a;
        dataReportRequest.rpcVersion = dVar.g;
        dataReportRequest.bizType = "1";
        HashMap hashMap = new HashMap();
        dataReportRequest.bizData = hashMap;
        hashMap.put("apdid", dVar.b);
        dataReportRequest.bizData.put("apdidToken", dVar.f834c);
        dataReportRequest.bizData.put("umidToken", dVar.f835d);
        dataReportRequest.bizData.put("dynamicKey", dVar.f836e);
        dataReportRequest.deviceData = dVar.f837f;
        return dataReportRequest;
    }
}
