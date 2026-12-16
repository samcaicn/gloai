package f.a.c;

import android.media.AudioRecord;
import android.os.Process;
import cn.sharesdk.onekeyshare.themes.classic.PlatformPageAdapter;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class i6 extends Thread {
    public /* synthetic */ g6 a;

    public i6(g6 g6Var) {
        this.a = g6Var;
    }

    public /* synthetic */ i6(g6 g6Var, byte b) {
        this(g6Var);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(-19);
        g6 g6Var = this.a;
        int i = g6Var.l;
        int i2 = (i * 40) / PlatformPageAdapter.MIN_CLICK_INTERVAL;
        if (i != 44100) {
            g6Var.f450e = new AudioRecord(5, this.a.l, 16, 2, i2);
            s.f("audio  recorder sample rate is " + this.a.l + " mono");
        } else {
            int minBufferSize = AudioRecord.getMinBufferSize(44100, 16, 2);
            if (minBufferSize <= 6114) {
                minBufferSize = 6114;
            }
            this.a.f450e = new AudioRecord(1, 44100, 2, 2, minBufferSize);
            i2 = minBufferSize;
        }
        while (this.a.f450e.getState() == 0) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
        ByteBuffer allocate = ByteBuffer.allocate(i2);
        this.a.f450e.startRecording();
        while (this.a.f448c.get()) {
            allocate.position(0).limit(0);
            int read = this.a.f450e.read(allocate.array(), 0, i2);
            this.a.a++;
            this.a.b = System.nanoTime();
            if (read < 0 || read > i2) {
                s.d("audioRecorder read data result length error");
            } else {
                allocate.limit(read);
                long currentTimeMillis = System.currentTimeMillis();
                byte[] bArr = new byte[read << 1];
                g6.b(bArr, allocate.array(), read);
                this.a.f449d.add(new s6(currentTimeMillis, bArr));
            }
        }
        AudioRecord audioRecord = this.a.f450e;
        if (audioRecord != null) {
            try {
                audioRecord.release();
                this.a.f450e = null;
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }
}
