package com.ss.ugc.live.a.a.d;

import com.ss.ugc.live.a.a.b.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* compiled from: NetworkProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements d<String> {
    private com.ss.ugc.live.a.a.b.b a;
    private com.ss.ugc.live.a.a.a<String> b;
    private com.ss.ugc.live.a.a.a.b c;

    public c(com.ss.ugc.live.a.a.b.b bVar, com.ss.ugc.live.a.a.a.b bVar2) {
        com.ss.ugc.live.a.a.b.b bVar3 = (com.ss.ugc.live.a.a.b.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.a.a.b.b.class, "com.byted.broadcast.lite");
        com.ss.ugc.live.a.a.a.b bVar4 = (com.ss.ugc.live.a.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.ss.ugc.live.a.a.a.b.class, "com.byted.broadcast.lite");
        this.a = bVar3;
        this.c = bVar4;
    }

    @Override // com.ss.ugc.live.a.a.d.d
    public void a(final com.ss.ugc.live.a.a.c cVar, com.ss.ugc.live.a.a.a<String> aVar) {
        this.b = (com.ss.ugc.live.a.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.ugc.live.a.a.a.class, "com.byted.broadcast.lite");
        final com.ss.ugc.live.a.a.b.a aVar2 = new com.ss.ugc.live.a.a.b.a(cVar.c());
        try {
            File b = com.ss.ugc.live.a.a.e.b.b(a(cVar));
            if (b.exists()) {
                aVar2.a(b.length());
            }
        } catch (Exception unused) {
        }
        this.a.a(aVar2, new b.a() { // from class: com.ss.ugc.live.a.a.d.c.1
            @Override // com.ss.ugc.live.a.a.b.b.a
            public void a(InputStream inputStream, long j) {
                try {
                    String a = c.this.a(cVar);
                    File b2 = com.ss.ugc.live.a.a.e.b.b(a);
                    c.this.a(cVar, inputStream, j, b2);
                    if (b2.renameTo(new File(a))) {
                        c.this.b.a(cVar, (com.ss.ugc.live.a.a.c) a);
                    } else {
                        b2.delete();
                        throw new Exception("rename file failed");
                    }
                } catch (Exception e2) {
                    c.this.b.a(cVar, (com.ss.ugc.live.a.a.c.a) new com.ss.ugc.live.a.a.c.e("write storage failed.", e2, cVar));
                }
            }

            @Override // com.ss.ugc.live.a.a.b.b.a
            public void a(Throwable th, int i) {
                if (i == 416) {
                    try {
                        File b2 = com.ss.ugc.live.a.a.e.b.b(c.this.a(cVar));
                        if (b2.exists()) {
                            b2.delete();
                        }
                    } catch (Exception unused2) {
                    }
                }
                c.this.b.a(cVar, (com.ss.ugc.live.a.a.c.a) new com.ss.ugc.live.a.a.c.c("download failed", th, cVar, i, aVar2));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.ss.ugc.live.a.a.c cVar, InputStream inputStream, long j, File file) throws Exception {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
            try {
                long length = randomAccessFile2.length();
                if (length > 0) {
                    randomAccessFile2.seek(length);
                }
                byte[] bArr = new byte[2048];
                long j2 = j + length;
                int i = 0;
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read >= 0) {
                        randomAccessFile2.write(bArr, 0, read);
                        length += read;
                        int a = a(length, j2);
                        if (a != i) {
                            this.b.a(cVar, a);
                            i = a;
                        }
                    } else {
                        try {
                            randomAccessFile2.close();
                            inputStream.close();
                            return;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                        inputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private int a(long j, long j2) {
        if (j2 > 0) {
            return (int) ((j * 100) / j2);
        }
        return (int) ((1.0d - Math.exp((-j) / 50000.0d)) * 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(com.ss.ugc.live.a.a.c cVar) throws Exception {
        String a = com.ss.ugc.live.a.a.e.b.a(this.c.a(cVar));
        File file = new File(a);
        if (!file.exists() && !file.mkdirs()) {
            throw new IOException("mkdirs return false, dir=" + file);
        }
        return a + com.ss.ugc.live.a.a.e.a.a(cVar.b());
    }
}
