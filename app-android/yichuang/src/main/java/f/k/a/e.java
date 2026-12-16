package f.k.a;

import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

/* compiled from: HttpProxyCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e extends l {
    public final h j;
    public final f.k.a.q.b k;
    public b l;

    public e(h hVar, f.k.a.q.b bVar) {
        super(hVar, bVar);
        this.k = bVar;
        this.j = hVar;
    }

    @Override // f.k.a.l
    public void g(int i) {
        b bVar = this.l;
        if (bVar != null) {
            bVar.a(this.k.b, this.j.e(), i);
        }
    }

    public final String p(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public final boolean q(d dVar) {
        long length = this.j.length();
        return (((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) && dVar.f1393c && ((float) dVar.b) > ((float) this.k.available()) + (((float) length) * 0.2f)) ? false : true;
    }

    public final String r(d dVar) {
        String d2 = this.j.d();
        boolean z = !TextUtils.isEmpty(d2);
        long available = this.k.isCompleted() ? this.k.available() : this.j.length();
        boolean z2 = available >= 0;
        boolean z3 = dVar.f1393c;
        long j = z3 ? available - dVar.b : available;
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(dVar.f1393c ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = BuildConfig.FLAVOR;
        sb.append(z2 ? p("Content-Length: %d\n", Long.valueOf(j)) : BuildConfig.FLAVOR);
        sb.append(z4 ? p("Content-Range: bytes %d-%d/%d\n", Long.valueOf(dVar.b), Long.valueOf(available - 1), Long.valueOf(available)) : BuildConfig.FLAVOR);
        if (z) {
            str = p("Content-Type: %s\n", d2);
        }
        sb.append(str);
        sb.append("\n");
        return sb.toString();
    }

    public void s(d dVar, Socket socket) {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(r(dVar).getBytes("UTF-8"));
        long j = dVar.b;
        if (q(dVar)) {
            u(bufferedOutputStream, j);
        } else {
            v(bufferedOutputStream, j);
        }
    }

    public void t(b bVar) {
        this.l = bVar;
    }

    public final void u(OutputStream outputStream, long j) {
        byte[] bArr = new byte[8192];
        while (true) {
            int j2 = j(bArr, j, 8192);
            if (j2 != -1) {
                outputStream.write(bArr, 0, j2);
                j += j2;
            } else {
                outputStream.flush();
                return;
            }
        }
    }

    public final void v(OutputStream outputStream, long j) {
        h hVar = new h(this.j);
        try {
            hVar.a((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int read = hVar.read(bArr);
                if (read != -1) {
                    outputStream.write(bArr, 0, read);
                } else {
                    outputStream.flush();
                    return;
                }
            }
        } finally {
            hVar.close();
        }
    }
}
