package glide.q_.b.i;

import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: TestWriteFile.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    public FileOutputStream a = null;
    public BufferedOutputStream b = null;

    public c(String str) {
        a(str);
    }

    public boolean a(String str) {
        if (str != null) {
            try {
                this.a = new FileOutputStream(new File(str));
                this.b = new BufferedOutputStream(this.a);
                this.a = null;
                return true;
            } catch (IOException e) {
                Log.e("WriteFile ", "video yuvEncoder cannot open write file: " + e.toString());
            }
        }
        return false;
    }

    public void b(ByteBuffer byteBuffer) {
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.remaining()];
        if (this.b == null) {
            Log.e("WriteFile ", "video encoder write file error bos is null");
            return;
        }
        byteBuffer.get(bArr);
        try {
            this.b.write(bArr);
        } catch (IOException e) {
            Log.e("WriteFile ", e.toString());
        }
    }
}
