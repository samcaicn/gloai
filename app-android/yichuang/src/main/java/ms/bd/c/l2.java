package ms.bd.c;

import android.content.Context;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import ms.bd.c.e3;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class l2 extends z2 {
    private Interceptor a;
    private long b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a implements Interceptor {
        a() {
        }

        public SsResponse intercept(Interceptor.Chain chain) throws Exception {
            Interceptor.Chain chain2 = (Interceptor.Chain) ZeusTransformUtils.wrapperContextForParams(chain, Interceptor.Chain.class, "com.byted.broadcast.lite");
            SsResponse proceed = chain2.proceed(l2.a(l2.this, chain2.request()));
            Iterator it = proceed.headers().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, "com.byted.broadcast.lite");
                if ("x-t-zhg".equals(header.getName()) && header.getValue() != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("rep_data");
                    arrayList.add(header.getValue());
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    long j = l2.this.b;
                    int i = b.a;
                    l.a(117440513, 0, j, "report", strArr);
                    break;
                }
                int i2 = b.a;
                Object a = l.a(33554445, 4, 0L, null, null);
                if (a != null && ((Integer) ZeusTransformUtils.preCheckCast(a, Integer.class, "com.byted.broadcast.lite")).intValue() == 1 && "x-bdms-ctrl".equals(header.getName()) && header.getValue() != null && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    e3.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(new String(c0.c(c0.b(header.getValue()))), true);
                }
            }
            return proceed;
        }
    }

    static Request a(l2 l2Var, Request request) {
        e3.a a2;
        String str;
        long j = l2Var.b;
        if (j == -1) {
            return request;
        }
        int i = b.a;
        Object a3 = l.a(50331651, 0, j, null, null);
        if (a3 == null || (a2 = e3.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(request.getUrl())) == null || "off".equals(a2.b())) {
            return request;
        }
        if ("async".equals(a2.b())) {
            l.a(33554433, 0, ((Long) ZeusTransformUtils.preCheckCast(a3, Long.class, "com.byted.broadcast.lite")).longValue(), "report-async_" + (System.currentTimeMillis() / 1000), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(ms.bd.c.a.a().b(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            return request;
        }
        if (!"sync".equals(a2.b())) {
            return request;
        }
        HashMap hashMap = new HashMap();
        Long l = (Long) ZeusTransformUtils.preCheckCast(a3, Long.class, "com.byted.broadcast.lite");
        String str2 = ((String) ZeusTransformUtils.preCheckCast(l.a(33554444, 0, l.longValue(), null, null), String.class, "com.byted.broadcast.lite")) + "&cdi=0.3&sh=report_sync";
        Object a4 = l.a(33554440, g0.COLLECT_MODE_DEFAULT, l.longValue(), "report_sync", null);
        if (a4 != null && (a4 instanceof Object[])) {
            Object[] objArr = (Object[]) a4;
            if (objArr.length >= 2 && objArr[0] != null && objArr[1] != null) {
                str = objArr[1].toString();
                hashMap.put("x-bdms-payload", c0.a(c0.a(str2.getBytes())) + ";;" + c0.a(str));
                return a3.a(request, hashMap);
            }
        }
        str = "";
        hashMap.put("x-bdms-payload", c0.a(c0.a(str2.getBytes())) + ";;" + c0.a(str));
        return a3.a(request, hashMap);
    }

    public void finalize() throws Throwable {
        RetrofitUtils.removeInterceptor(this.a);
        super.finalize();
    }

    @Override // ms.bd.c.z2
    public Object a(long j) {
        this.b = j;
        a aVar = new a();
        this.a = aVar;
        RetrofitUtils.addInterceptor(aVar);
        return Boolean.TRUE;
    }
}
