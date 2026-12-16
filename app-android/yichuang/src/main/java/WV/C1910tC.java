package WV;

import android.net.Uri;
import android.util.Base64InputStream;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.chromium.media.MediaPlayerBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1910tC extends AbstractC1455m4 {
    public final String g;
    public File h;
    public final /* synthetic */ MediaPlayerBridge i;

    public C1910tC(MediaPlayerBridge mediaPlayerBridge, String str) {
        this.i = mediaPlayerBridge;
        this.g = str;
    }

    @Override // WV.AbstractC1455m4
    public final Object b() {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                this.h = File.createTempFile("decoded", "mediadata");
                fileOutputStream = new FileOutputStream(this.h);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException unused) {
        }
        try {
            Base64InputStream base64InputStream = new Base64InputStream(new ByteArrayInputStream(this.g.getBytes(StandardCharsets.UTF_8)), 0);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = base64InputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    base64InputStream.close();
                    Boolean bool = Boolean.TRUE;
                    AbstractC1606oR.a(fileOutputStream);
                    return bool;
                }
            }
        } catch (IOException unused2) {
            fileOutputStream2 = fileOutputStream;
            Boolean bool2 = Boolean.FALSE;
            AbstractC1606oR.a(fileOutputStream2);
            return bool2;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            AbstractC1606oR.a(fileOutputStream2);
            throw th;
        }
    }

    @Override // WV.AbstractC1455m4
    public final void g(Object obj) {
        Boolean bool = (Boolean) obj;
        if (this.c.get()) {
            File file = this.h;
            if (file != null && !file.delete()) {
                Log.e("cr_media", "Failed to delete temporary file: ".concat(String.valueOf(this.h)));
                return;
            }
            return;
        }
        boolean booleanValue = bool.booleanValue();
        MediaPlayerBridge mediaPlayerBridge = this.i;
        if (booleanValue) {
            try {
                mediaPlayerBridge.a().setDataSource(AbstractC0721ah.a, Uri.fromFile(this.h));
            } catch (IOException unused) {
                bool = Boolean.FALSE;
            }
        }
        File file2 = this.h;
        if (file2 != null && !file2.delete()) {
            Log.e("cr_media", "Failed to delete temporary file: ".concat(String.valueOf(this.h)));
        }
        J.N.VJOZ(22, mediaPlayerBridge.c, mediaPlayerBridge, bool.booleanValue());
    }
}
