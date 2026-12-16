package com.lynx.tasm.base;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Process;
import android.os.Trace;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import android.widget.Toast;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TraceController {
    private Context a;
    private List<a> b;
    private b c;
    private boolean d;
    private long e;
    private int f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(String str);
    }

    private native long nativeCreateTraceController();

    private native void nativeRecordClockSyncMarker(long j, String str);

    private native int nativeStartTracing(long j, int i, int i2, String[] strArr, String[] strArr2, String str);

    private native void nativeStopTracing(long j, int i);

    private TraceController() {
        this.b = new ArrayList();
        this.d = false;
        this.e = 0L;
        this.f = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c {
        private static final TraceController a = new TraceController();
    }

    public static TraceController a() {
        return c.a;
    }

    public void a(Context context) {
        this.a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (this.e == 0) {
                this.e = nativeCreateTraceController();
            }
        } catch (Exception e) {
            Log.w("Lynx startup trace", "failed to create NativeTraceController", e);
        } catch (UnsatisfiedLinkError e2) {
            Log.w("Lynx startup trace", "failed to create NativeTraceController", e2);
        }
        if (this.e == 0) {
            Log.w("Lynx startup trace", "failed to create NativeTraceController");
            return;
        }
        b bVar = new b();
        this.c = bVar;
        ZeusTransformUtils.registerReceiver(this.a, bVar, new d(this.a), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void b() {
        File file = new File("/data/local/tmp/trace-config.json");
        if (file.exists()) {
            a(file);
        }
    }

    public void c() {
        long j = this.e;
        if (j == 0 || !this.d) {
            return;
        }
        this.d = false;
        nativeStopTracing(j, this.f);
    }

    public void onTracingComplete(String str) {
        Iterator<a> it = this.b.iterator();
        while (it.hasNext()) {
            ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str);
        }
        this.b.clear();
    }

    private void a(File file) {
        try {
            String str = "";
            int i = 10;
            JsonReader jsonReader = new JsonReader(new InputStreamReader(new FileInputStream(file)));
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if (nextName.equals("startup_duration")) {
                    i = jsonReader.nextInt();
                } else if (nextName.equals("result_file")) {
                    str = jsonReader.nextString();
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            jsonReader.close();
            if (str == null || TextUtils.isEmpty(str)) {
                str = generateTracingFilename();
            }
            Log.i("Lynx startup trace", "Starting tracing (" + i + " seconds)");
            a(40960, null, null, str);
            if (i < 0) {
                return;
            }
            new PthreadTimer("TraceController").schedule(new TimerTask() { // from class: com.lynx.tasm.base.TraceController.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    TraceController.this.c();
                    Log.i("Lynx startup trace", "Tracing completed.");
                }
            }, i * 1000);
        } catch (Exception e) {
            Log.e("Lynx startup trace", e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String generateTracingFilename() {
        return d().getPath();
    }

    private File d() {
        int myPid = Process.myPid();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmss", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return new File(this.a.getExternalFilesDir(null), "lynx-profile-trace-" + myPid + Constants.KEY_SEPARATOR + simpleDateFormat.format(new Date()));
    }

    private boolean registerTraceBackend(long j) {
        return TraceEvent.a(j);
    }

    private void flushTraceEvent() {
        TraceEvent.b();
    }

    private void refreshATraceTags() {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                Field declaredField = Trace.class.getDeclaredField("sEnabledTags");
                declaredField.setAccessible(true);
                declaredField.setLong(null, 134217727L);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private void a(int i, String[] strArr, String[] strArr2, String str) {
        a(0, i, strArr, strArr2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, String[] strArr, String[] strArr2, String str) {
        if (this.d) {
            Toast.makeText(this.a, "Trace already started, please stop it first", 0).show();
            return;
        }
        long j = this.e;
        if (j == 0) {
            Log.w("Lynx startup trace", "tracing not enabled");
        } else {
            this.d = true;
            this.f = nativeStartTracing(j, i, i2, strArr, strArr2, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class d extends IntentFilter {
        public d(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            addAction(context2.getPackageName() + ".LYNX_TRACE_START");
            addAction(context2.getPackageName() + ".LYNX_TRACE_STOP");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b extends PluginBroadcastReceiver {
        b() {
        }

        public void onReceive(Context context, Intent intent) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (intent.getAction().endsWith("LYNX_TRACE_START")) {
                String stringExtra = intent.getStringExtra("categories");
                String stringExtra2 = intent.getStringExtra("file");
                int intExtra = intent.getIntExtra("buffer", 40960);
                boolean booleanExtra = intent.getBooleanExtra("system", false);
                if (stringExtra2 == null) {
                    stringExtra2 = TraceController.this.generateTracingFilename();
                }
                TraceController.this.a(booleanExtra ? 1 : 0, intExtra, stringExtra != null ? stringExtra.split(",") : null, null, stringExtra2);
                String str = "Trace started at: " + stringExtra2;
                Toast.makeText(context2, str, 0).show();
                Log.i("Lynx startup trace", str);
                return;
            }
            if (intent.getAction().endsWith("LYNX_TRACE_STOP")) {
                TraceController.this.c();
                Toast.makeText(context2, "Trace stopped", 0).show();
                Log.i("Lynx startup trace", "Trace stopped");
            }
        }
    }
}
