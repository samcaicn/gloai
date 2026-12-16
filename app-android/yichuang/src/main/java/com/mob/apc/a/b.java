package com.mob.apc.a;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.RemoteException;
import com.mob.MobACService;
import com.mob.apc.APCException;
import com.mob.apc.b;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b implements ServiceConnection {
    private static final ThreadPoolExecutor a;
    private final ConcurrentHashMap<String, d> b = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, byte[]> c = new ConcurrentHashMap<>();

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(8, 8, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque());
        a = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable unused) {
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            String packageName = componentName.getPackageName();
            f.a().b("[AIDLMessager][onServiceConnected] pkg: %s", packageName);
            this.b.put(packageName, d.a(iBinder));
            byte[] remove = this.c.remove(packageName);
            if (remove != null) {
                synchronized (remove) {
                    remove.notifyAll();
                }
            }
        } catch (Throwable th) {
            f.a().b("[AIDLMessager][onServiceConnected] exception: %s", th.getMessage());
            f.a().a(th);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        try {
            String packageName = componentName.getPackageName();
            f.a().b("[AIDLMessager][onServiceDisconnected] pkg: %s", packageName);
            this.b.remove(packageName);
        } catch (Throwable th) {
            f.a().a(th);
            f.a().b("[AIDLMessager][onServiceDisconnected] exception: %s", th.getMessage());
        }
    }

    public com.mob.apc.a a(String str, String str2, com.mob.apc.a aVar, long j) {
        e eVar;
        f.a().b("[sendAIDLMessage] pkg: %s, businessID: %s, apcMessage: %s, timeout: %s", str, str2, aVar, Long.valueOf(j));
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        try {
            Runnable a2 = a(str, new e(aVar, str2, j), j, linkedBlockingQueue);
            if (j <= 0) {
                eVar = linkedBlockingQueue.take();
            } else {
                e poll = linkedBlockingQueue.poll(j, TimeUnit.MILLISECONDS);
                if (poll == null) {
                    a.remove(a2);
                }
                eVar = poll;
            }
            if (eVar != null) {
                com.mob.apc.a aVar2 = eVar.a;
                if (aVar2 != null) {
                    return aVar2;
                }
                APCException aPCException = eVar.d;
                if (aPCException != null) {
                    throw aPCException;
                }
            }
            throw new APCException("[sendAIDLMessage] callback is null or timeout.");
        } catch (Throwable th) {
            f.a().b("[sendAIDLMessage] exception: %s", th.getMessage());
            throw new APCException(th);
        }
    }

    private Runnable a(final String str, final e eVar, final long j, final BlockingQueue<e> blockingQueue) {
        Runnable runnable = new Runnable() { // from class: com.mob.apc.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        b.this.a(str, eVar);
                        blockingQueue.offer(b.this.a(str, eVar, j));
                    } catch (Throwable th) {
                        f.a().a(th);
                    }
                } catch (Throwable th2) {
                    e eVar2 = null;
                    try {
                        e eVar3 = new e(null, eVar.b, j);
                        try {
                            if (th2 instanceof APCException) {
                                eVar3.d = th2;
                            }
                            blockingQueue.offer(eVar3);
                        } catch (Throwable th3) {
                            th = th3;
                            eVar2 = eVar3;
                            blockingQueue.offer(eVar2);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            }
        };
        a.execute(runnable);
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public e a(String str, e eVar, long j) {
        boolean z;
        boolean z2;
        f.a().b("[realSendAIDLMessage] pkg: %s, InnerMessage: %s, timeout: %s", str, eVar, Long.valueOf(j));
        d dVar = this.b.get(str);
        if (dVar != null) {
            try {
                if (dVar.isBinderAlive()) {
                    f.a().b("[realSendAIDLMessage] serverBinder %s is alive.", str);
                    return dVar.a(eVar);
                }
            } catch (RemoteException e) {
                f.a().b("[realSendAIDLMessage] serverBinder send error: %s %s", str, e.getMessage());
                f.a().a(e);
            }
        }
        Intent intent = new Intent();
        intent.setClassName(str, MobACService.class.getName());
        try {
            f.a().a("check alive, pkg: " + str, new Object[0]);
            b.a b = c.a().b();
            if (b != null) {
                z = b.a(str);
            } else {
                f.a().a("WARNING: mgsRequestListener null, can not check alive", new Object[0]);
                z = false;
            }
            f.a().a("is tgt alv: " + z, new Object[0]);
            if (z) {
                if (Build.VERSION.SDK_INT >= 34) {
                    z2 = com.mob.apc.b.a().bindService(intent, this, 513);
                } else {
                    z2 = com.mob.apc.b.a().bindService(intent, this, 1);
                }
            } else {
                f.a().a("can not rebnd acSvc, msg can not be send ", new Object[0]);
                z2 = false;
            }
            f.a().b("[realSendAIDLMessage] rebind service: %s %s", str, Boolean.valueOf(z2));
            if (z2) {
                try {
                    byte[] bArr = this.c.get(str);
                    if (bArr == null) {
                        bArr = new byte[0];
                        this.c.put(str, bArr);
                    }
                    synchronized (bArr) {
                        bArr.wait(j);
                    }
                    d dVar2 = this.b.get(str);
                    f.a().b("[realSendAIDLMessage] rebind service binder: %s %s", str, dVar2);
                    if (dVar2 != null) {
                        try {
                            return dVar2.a(eVar);
                        } catch (RemoteException e2) {
                            throw new APCException(1004, String.format("service binder %s send message RemoteException: %s", str, e2.getMessage()));
                        }
                    }
                    throw new APCException(1001, String.format("service binder %s is null or timeout", str));
                } catch (Throwable th) {
                    f.a().b("[realSendAIDLMessage] service binder %s send exception: %s", str, th.getMessage());
                    throw new APCException(th);
                }
            }
            throw new APCException(1003, String.format("service %s bind failed", str));
        } catch (Throwable th2) {
            throw new APCException(1002, "service bind exception: " + th2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, e eVar) {
        com.mob.apc.a aVar;
        if (eVar == null || (aVar = eVar.a) == null) {
            return;
        }
        b.a b = c.a().b();
        int i = aVar.a;
        f.a().a("APCMessageType: " + i, new Object[0]);
        if (i != 1 && i != 2) {
            if (i == 1001) {
                f.a().a("Need GD. busType: 1", new Object[0]);
                if (b != null) {
                    b.a(1, str);
                    return;
                }
                return;
            }
            if (i != 1003) {
                if (i != 9004) {
                    return;
                }
                f.a().a("Need GD. busType: 2", new Object[0]);
                if (b != null) {
                    b.a(2, str);
                    return;
                }
                return;
            }
        }
        f.a().a("No need to call GD.", new Object[0]);
    }
}
