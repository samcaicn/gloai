package com.mob.commons;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobHandlerThread;
import com.mob.tools.MobLog;
import com.mob.tools.utils.ActivityTracker;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class l {
    private static l a;
    private volatile Handler c;

    /* renamed from: f, reason: collision with root package name */
    private volatile long f267f;
    private final HashSet<k> b = new HashSet<>();
    private String d = null;
    private volatile long e = -1;

    private l() {
        String str = null;
        this.f267f = 0L;
        this.f267f = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty("M-")) {
            str = z.a + a("004+iehljmjh");
        }
        this.c = MobHandlerThread.newHandler(str, new Handler.Callback() { // from class: com.mob.commons.l.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i = message.what;
                if (i == 0) {
                    l.this.e = SystemClock.elapsedRealtime();
                    l.this.a(false);
                    l.this.d();
                } else if (i == 1) {
                    l.this.a(true);
                } else if (i == 2) {
                    l.this.a(((Long) message.obj).longValue(), true);
                } else if (i == 3) {
                    try {
                        k kVar = (k) message.obj;
                        if (kVar != null) {
                            l.this.b.add(kVar);
                            kVar.a(l.this.e > 0, true, 0L);
                        }
                    } catch (Throwable th) {
                        MobLog.getInstance().d(th);
                    }
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        ActivityTracker.getInstance(MobSDK.getContext()).addTracker(new ActivityTracker.Tracker() { // from class: com.mob.commons.FBManager$2
            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onCreated(Activity activity, Bundle bundle) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onDestroyed(Activity activity) {
                if (l.this.e > 0) {
                    onStopped(activity);
                }
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onPaused(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onResumed(Activity activity) {
                Handler handler;
                Handler handler2;
                try {
                    l.this.f267f = SystemClock.elapsedRealtime();
                    if (l.this.e == 0) {
                        l.this.e = SystemClock.elapsedRealtime();
                        handler = l.this.c;
                        if (handler != null) {
                            handler2 = l.this.c;
                            handler2.sendEmptyMessage(1);
                        }
                    }
                    l.this.d = activity == null ? null : activity.toString();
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
                String str;
                Handler handler;
                Handler handler2;
                String str2;
                try {
                    str = l.this.d;
                    if (str != null) {
                        str2 = l.this.d;
                        if (!str2.equals(activity == null ? null : activity.toString())) {
                            return;
                        }
                    }
                    handler = l.this.c;
                    if (handler != null) {
                        long elapsedRealtime = l.this.e > 0 ? SystemClock.elapsedRealtime() - l.this.e : 0L;
                        Message message = new Message();
                        message.what = 2;
                        message.obj = Long.valueOf(elapsedRealtime);
                        handler2 = l.this.c;
                        handler2.sendMessage(message);
                    }
                    l.this.e = 0L;
                    l.this.d = null;
                } catch (Throwable unused) {
                }
            }
        });
    }

    public long c() {
        return this.f267f;
    }

    public boolean b() {
        return this.e == 0;
    }

    public static synchronized l a() {
        l lVar;
        synchronized (l.class) {
            if (a == null) {
                l lVar2 = new l();
                a = lVar2;
                if (lVar2.c != null) {
                    a.c.sendEmptyMessage(0);
                }
            }
            lVar = a;
        }
        return lVar;
    }

    public void a(k kVar) {
        if (kVar == null) {
            return;
        }
        synchronized (this.b) {
            if (this.b.contains(kVar)) {
                return;
            }
            if (this.c != null) {
                Message message = new Message();
                message.what = 3;
                message.obj = kVar;
                this.c.sendMessage(message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        if (z) {
            a(true, false, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, boolean z) {
        if (z) {
            a(false, false, j);
        }
    }

    private void a(boolean z, boolean z2, long j) {
        synchronized (this.b) {
            Iterator<k> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().a(z, z2, j);
            }
        }
    }

    public static String a(String str) {
        return v.a(str, 101);
    }
}
