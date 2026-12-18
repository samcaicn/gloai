package com.mob.mcl;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.mob.mcl.a_;
import com.mob.mcl.b.b;
import com.mob.tools.network.HttpConnection;
import com.mob.tools.network.HttpResponseCallback;
import com.mob.tools.utils.ActivityTracker;
import com.mob.tools.utils.HashonHelper;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class a {

    /* renamed from: com.mob.mcl.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class C0145a {
        public void a() {
        }

        public void b() {
        }
    }

    public static HttpConnection a(final b bVar) {
        return new HttpConnection() { // from class: com.mob.mcl.Tmpc$1
            @Override // com.mob.tools.network.HttpConnection
            public InputStream getErrorStream() {
                return b.this.d();
            }

            @Override // com.mob.tools.network.HttpConnection
            public Map<String, List<String>> getHeaderFields() {
                return b.this.e();
            }

            @Override // com.mob.tools.network.HttpConnection
            public InputStream getInputStream() {
                return b.this.c();
            }

            @Override // com.mob.tools.network.HttpConnection
            public int getResponseCode() {
                return b.this.b();
            }
        };
    }

    public static HttpResponseCallback a(String str, final com.mob.apc.a aVar) {
        return new HttpResponseCallback() { // from class: com.mob.mcl.Tmpc$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.mob.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) {
                if (httpConnection instanceof b) {
                    Bundle bundle = new Bundle();
                    new HashonHelper();
                    bundle.putString("data", HashonHelper.fromHashMap(((b) httpConnection).a()));
                    com.mob.apc.a_.this.e = bundle;
                }
            }
        };
    }

    public static ActivityTracker.Tracker a(final C0145a c0145a) {
        return new ActivityTracker.Tracker() { // from class: com.mob.mcl.Tmpc$3
            private long b;
            private String c;

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onCreated(Activity activity, Bundle bundle) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onDestroyed(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onPaused(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onResumed(Activity activity) {
                try {
                    if (this.b == 0) {
                        this.b = SystemClock.elapsedRealtime();
                        a.C0145a.this.a();
                    }
                    this.c = activity == null ? null : activity.toString();
                } catch (Throwable unused) {
                }
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onSaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onStarted(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onStopped(Activity activity) {
                try {
                    String str = this.c;
                    if (str != null) {
                        if (!str.equals(activity == null ? null : activity.toString())) {
                            return;
                        }
                    }
                    this.b = 0L;
                    this.c = null;
                    a.C0145a.this.b();
                } catch (Throwable unused) {
                }
            }
        };
    }
}
