package glide.d_.b.t;

import com.bytedance.apm.common.utility.NetworkUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class l extends b {

    /* renamed from: f, reason: collision with root package name */
    public final HttpURLConnection f960f;

    public l(String str, String str2, Map<String, String> map, boolean z) {
        super(str, str2, map, z);
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        this.f960f = httpURLConnection;
        NetworkUtils.j(httpURLConnection);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + this.a);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.f960f.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        if (!z) {
            this.f940d = new f(this.f960f.getOutputStream());
        } else {
            this.f960f.setRequestProperty("Content-Encoding", "gzip");
            this.f941e = new p(this.f960f.getOutputStream());
        }
    }

    @Override // glide.d_.b.t.b, glide.d_.b.t.i
    public String a() {
        super.a();
        ArrayList arrayList = new ArrayList();
        int responseCode = this.f960f.getResponseCode();
        if (responseCode != 200) {
            throw new IOException("Server returned non-OK status: " + responseCode);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f960f.getInputStream()));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            arrayList.add(readLine);
        }
        bufferedReader.close();
        this.f960f.disconnect();
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        return sb.toString();
    }
}
