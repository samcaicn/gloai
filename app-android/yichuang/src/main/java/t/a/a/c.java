package t.a.a;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Luban.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class c implements Handler.Callback {
    public String a;
    public List<String> b;
    public int c;
    public d d;
    public Handler e;

    /* compiled from: Luban.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;

        public a(String str, Context context) {
            this.a = str;
            this.b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            File file;
            try {
                c.this.e.sendMessage(c.this.e.obtainMessage(1));
                if (t.a.a.a.d(c.this.c, this.a)) {
                    String str = this.a;
                    file = new t.a.a.b(str, c.this.g(this.b, t.a.a.a.a(str))).a();
                } else {
                    file = new File(this.a);
                }
                c.this.e.sendMessage(c.this.e.obtainMessage(0, file));
            } catch (IOException e) {
                c.this.e.sendMessage(c.this.e.obtainMessage(2, e));
            }
        }
    }

    /* compiled from: Luban.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static class b {
        public Context a;
        public String b;
        public d e;
        public int d = 100;
        public List<String> c = new ArrayList();

        public b(Context context) {
            this.a = context;
        }

        public final c e() {
            return new c(this, null);
        }

        public b f(int i2) {
            this.d = i2;
            return this;
        }

        public void g() {
            e().h(this.a);
        }

        public b h(String str) {
            this.c.add(str);
            return this;
        }

        public b i(d dVar) {
            this.e = dVar;
            return this;
        }

        public b j(String str) {
            this.b = str;
            return this;
        }
    }

    public /* synthetic */ c(b bVar, a aVar) {
        this(bVar);
    }

    public static b i(Context context) {
        return new b(context);
    }

    @Nullable
    public final File e(Context context) {
        return f(context, "luban_disk_cache");
    }

    @Nullable
    public final File f(Context context, String str) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            File file = new File(externalCacheDir, str);
            if (file.mkdirs() || (file.exists() && file.isDirectory())) {
                return file;
            }
            return null;
        }
        if (Log.isLoggable("Luban", 6)) {
            Log.e("Luban", "default disk cache dir is null");
        }
        return null;
    }

    public final File g(Context context, String str) {
        if (TextUtils.isEmpty(this.a)) {
            this.a = e(context).getAbsolutePath();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("/");
        sb.append(System.currentTimeMillis());
        sb.append((int) (Math.random() * 1000.0d));
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        sb.append(str);
        return new File(sb.toString());
    }

    @UiThread
    public final void h(Context context) {
        List<String> list = this.b;
        if (list == null || (list.size() == 0 && this.d != null)) {
            this.d.onError(new NullPointerException("image file cannot be null"));
        }
        Iterator<String> it = this.b.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (t.a.a.a.b(next)) {
                AsyncTask.SERIAL_EXECUTOR.execute(new a(next, context));
            } else {
                Log.e("Luban", "can not read the path : " + next);
            }
            it.remove();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        d dVar = this.d;
        if (dVar == null) {
            return false;
        }
        int i2 = message.what;
        if (i2 == 0) {
            dVar.a((File) message.obj);
        } else if (i2 == 1) {
            dVar.onStart();
        } else if (i2 == 2) {
            dVar.onError((Throwable) message.obj);
        }
        return false;
    }

    public c(b bVar) {
        this.b = bVar.c;
        this.a = bVar.b;
        this.d = bVar.e;
        this.c = bVar.d;
        this.e = new Handler(Looper.getMainLooper(), this);
    }
}
